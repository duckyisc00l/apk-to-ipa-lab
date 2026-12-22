// The converter's offline switch for engine apps whose iPhone binary is prebuilt (Godot, LÖVE): the app runs as a
// phone in airplane mode. pack.py --dylib puts this library in the app and adds a weak load command for it; it does
// nothing unless the app's Info.plist has LabOffline = true.
//
// Off the phone: host names don't resolve (getaddrinfo, gethostbyname), and connecting or sending to an address that
// isn't this device fails with "network is unreachable" (connect, sendto), through dyld's interposing, which reaches
// the engine's own code. Apple's URL loading (NSURLSession, NSURLConnection) answers http(s) and ws(s) requests to
// other hosts with "The Internet connection appears to be offline" (NSURLErrorNotConnectedToInternet).
// Games with an offline mode then use it. Licence, sign-in and anti-cheat checks are not skipped or faked: they fail,
// as they would offline.
#import <Foundation/Foundation.h>
#import <objc/runtime.h>
#include <arpa/inet.h>
#include <errno.h>
#include <netdb.h>
#include <netinet/in.h>
#include <string.h>
#include <sys/socket.h>

static int lab_on;

static int local_name(const char *h) {
    return h == NULL || !strcmp(h, "localhost") || !strncmp(h, "127.", 4) || !strcmp(h, "::1") || !strcmp(h, "0.0.0.0") || !strcmp(h, "::");
}
static int local_addr(const struct sockaddr *a) {
    if (a == NULL) return 1;
    if (a->sa_family == AF_INET) { uint32_t ip = ntohl(((const struct sockaddr_in *)a)->sin_addr.s_addr); return (ip >> 24) == 127 || ip == 0; }
    if (a->sa_family == AF_INET6) {
        const struct in6_addr *x = &((const struct sockaddr_in6 *)a)->sin6_addr;
        return IN6_IS_ADDR_LOOPBACK(x) || IN6_IS_ADDR_UNSPECIFIED(x) || (IN6_IS_ADDR_V4MAPPED(x) && x->s6_addr[12] == 127);
    }
    return 1;   // local (Unix) sockets and the like
}

static int lab_getaddrinfo(const char *n, const char *s, const struct addrinfo *h, struct addrinfo **r) {
    if (lab_on && !local_name(n)) return EAI_NONAME;
    return getaddrinfo(n, s, h, r);
}
static struct hostent *lab_gethostbyname(const char *n) {
    if (lab_on && !local_name(n)) { h_errno = HOST_NOT_FOUND; return NULL; }
    return gethostbyname(n);
}
static int lab_connect(int fd, const struct sockaddr *a, socklen_t l) {
    if (lab_on && !local_addr(a)) { errno = ENETUNREACH; return -1; }
    return connect(fd, a, l);
}
static ssize_t lab_sendto(int fd, const void *b, size_t n, int f, const struct sockaddr *a, socklen_t l) {
    if (lab_on && a != NULL && !local_addr(a)) { errno = ENETUNREACH; return -1; }
    return sendto(fd, b, n, f, a, l);
}

typedef struct { const void *replacement; const void *original; } lab_interpose_t;
#define LAB_INTERPOSE(r, o) __attribute__((used)) static const lab_interpose_t lab_ip_##o __attribute__((section("__DATA,__interpose"))) = { (const void *)&r, (const void *)&o }
LAB_INTERPOSE(lab_getaddrinfo, getaddrinfo);
LAB_INTERPOSE(lab_gethostbyname, gethostbyname);
LAB_INTERPOSE(lab_connect, connect);
LAB_INTERPOSE(lab_sendto, sendto);

@interface LabOfflineProtocol : NSURLProtocol
@end
@implementation LabOfflineProtocol
+ (BOOL)canInitWithRequest:(NSURLRequest *)r {
    NSString *s = r.URL.scheme.lowercaseString, *h = r.URL.host.lowercaseString;
    if (!([s isEqualToString:@"http"] || [s isEqualToString:@"https"] || [s isEqualToString:@"ws"] || [s isEqualToString:@"wss"])) return NO;
    return !local_name(h.UTF8String);
}
+ (NSURLRequest *)canonicalRequestForRequest:(NSURLRequest *)r { return r; }
- (void)startLoading {
    NSError *e = [NSError errorWithDomain:NSURLErrorDomain code:NSURLErrorNotConnectedToInternet
                                 userInfo:@{ NSLocalizedDescriptionKey: @"The Internet connection appears to be offline.", NSURLErrorFailingURLErrorKey: self.request.URL ?: [NSURL URLWithString:@"about:blank"] }];
    [self.client URLProtocol:self didFailWithError:e];
}
- (void)stopLoading {}
@end

// every session the app makes asks LabOfflineProtocol first
static NSURLSessionConfiguration *lab_first(NSURLSessionConfiguration *c) {
    NSMutableArray *p = [NSMutableArray arrayWithObject:[LabOfflineProtocol class]];
    if (c.protocolClasses) [p addObjectsFromArray:c.protocolClasses];
    c.protocolClasses = p;
    return c;
}
static IMP lab_def, lab_eph;
static NSURLSessionConfiguration *lab_default(id self, SEL _cmd) { return lab_first(((NSURLSessionConfiguration *(*)(id, SEL))lab_def)(self, _cmd)); }
static NSURLSessionConfiguration *lab_ephemeral(id self, SEL _cmd) { return lab_first(((NSURLSessionConfiguration *(*)(id, SEL))lab_eph)(self, _cmd)); }

__attribute__((constructor)) static void lab_offline_start(void) {
    @autoreleasepool {
        lab_on = [[[NSBundle mainBundle] objectForInfoDictionaryKey:@"LabOffline"] boolValue];
        if (!lab_on) return;
        [NSURLProtocol registerClass:[LabOfflineProtocol class]];
        Class meta = object_getClass([NSURLSessionConfiguration class]);
        Method d = class_getInstanceMethod(meta, @selector(defaultSessionConfiguration));
        Method e = class_getInstanceMethod(meta, @selector(ephemeralSessionConfiguration));
        if (d) lab_def = method_setImplementation(d, (IMP)lab_default);
        if (e) lab_eph = method_setImplementation(e, (IMP)lab_ephemeral);
        NSLog(@"lab: offline (airplane mode): no network for this app");
    }
}

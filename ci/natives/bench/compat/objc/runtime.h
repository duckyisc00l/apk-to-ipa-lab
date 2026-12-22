#pragma once
/* no Objective-C here: every class is missing, so the shim takes its "not there" paths */
typedef struct objc_object *id; typedef struct objc_class *Class; typedef const char *SEL;
static inline Class objc_getClass(const char *n) { (void)n; return (Class)0; }
static inline SEL sel_registerName(const char *n) { return n; }

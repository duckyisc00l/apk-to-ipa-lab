package android.os;

/** Android's hidden registry of system services, which some libraries (Shizuku, root tools) look up by reflection.
 *  An iPhone app can reach no other process's services, so every lookup finds none, as for a service that isn't running. */
public final class ServiceManager {
    private ServiceManager() {}
    public static IBinder getService(String name) { return null; }
    public static IBinder checkService(String name) { return null; }
    public static IBinder getServiceOrThrow(String name) throws ServiceNotFoundException { throw new ServiceNotFoundException(name); }
    public static IBinder waitForService(String name) { return null; }
    public static void addService(String name, IBinder service) {}
    public static void addService(String name, IBinder service, boolean allowIsolated) {}
    public static String[] listServices() { return new String[0]; }
    public static boolean isDeclared(String name) { return false; }
    public static final class ServiceNotFoundException extends Exception {
        public ServiceNotFoundException(String name) { super("No service published for: " + name); }
    }
}

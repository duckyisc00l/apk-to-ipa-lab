package lab.nio.file.attribute;

/** java.nio.file.attribute.UserPrincipalLookupService, which MobiVM's runtime lacks (Rewrite points apps here). */
public abstract class UserPrincipalLookupService {
    protected UserPrincipalLookupService() {}
    public abstract UserPrincipal lookupPrincipalByName(String name) throws java.io.IOException;
    public abstract GroupPrincipal lookupPrincipalByGroupName(String group) throws java.io.IOException;
}

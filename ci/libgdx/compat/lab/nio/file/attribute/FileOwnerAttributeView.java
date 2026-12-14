package lab.nio.file.attribute;

/** java.nio.file.attribute.FileOwnerAttributeView, which MobiVM's runtime lacks (Rewrite points apps here). */
public interface FileOwnerAttributeView extends FileAttributeView {
    UserPrincipal getOwner() throws java.io.IOException;
    void setOwner(UserPrincipal owner) throws java.io.IOException;
}

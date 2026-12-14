package lab.nio.file;

/** java.nio.file.LinkOption, which MobiVM's runtime lacks (Rewrite points apps here). */
public enum LinkOption implements OpenOption, CopyOption { NOFOLLOW_LINKS }

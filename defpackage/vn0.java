package defpackage;

/* JADX INFO: compiled from: r8-map-id-222123c4e899011637d6828f85df930feca526faa50e92a44205e4efedb4bb19 */
/* JADX INFO: loaded from: classes.dex */
@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
public @interface vn0 {
    boolean canOverrideExistingModule() default false;

    boolean isCxxModule() default false;

    java.lang.String name();

    boolean needsEagerInit() default false;
}

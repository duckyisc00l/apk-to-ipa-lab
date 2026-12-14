package android.app.job;
public final class JobWorkItem {
    private final android.content.Intent intent;
    public JobWorkItem(android.content.Intent i) { intent = i; }
    public android.content.Intent getIntent() { return intent; }
    public int getDeliveryCount() { return 1; }
}

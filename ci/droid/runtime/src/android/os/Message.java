package android.os;

public final class Message implements Parcelable {
    public static final android.os.Parcelable.Creator<Message> CREATOR = new android.os.Parcel.lab$Ref<Message>(Message.class);
    public int what, arg1, arg2, sendingUid = -1, workSourceUid;
    public Object obj;
    public Messenger replyTo;
    Handler target;
    Runnable callback;
    long when;
    private Bundle data;
    public Message() {}
    public static Message obtain() { return new Message(); }
    public static Message obtain(Message o) { Message m = new Message(); m.what = o.what; m.arg1 = o.arg1; m.arg2 = o.arg2; m.obj = o.obj; m.target = o.target; m.callback = o.callback; m.data = o.data == null ? null : new Bundle(o.data); m.replyTo = o.replyTo; m.sendingUid = o.sendingUid; return m; }
    public static Message obtain(Handler h) { Message m = new Message(); m.target = h; return m; }
    public static Message obtain(Handler h, Runnable cb) { Message m = obtain(h); m.callback = cb; return m; }
    public static Message obtain(Handler h, int what) { Message m = obtain(h); m.what = what; return m; }
    public static Message obtain(Handler h, int what, Object obj) { Message m = obtain(h, what); m.obj = obj; return m; }
    public static Message obtain(Handler h, int what, int a1, int a2) { Message m = obtain(h, what); m.arg1 = a1; m.arg2 = a2; return m; }
    public static Message obtain(Handler h, int what, int a1, int a2, Object obj) { Message m = obtain(h, what, a1, a2); m.obj = obj; return m; }
    public void recycle() {}
    public void copyFrom(Message o) { what = o.what; arg1 = o.arg1; arg2 = o.arg2; obj = o.obj; data = o.data; }
    public long getWhen() { return when; }
    public void setTarget(Handler h) { target = h; }
    public Handler getTarget() { return target; }
    public Runnable getCallback() { return callback; }
    public Bundle getData() { if (data == null) data = new Bundle(); return data; }
    public Bundle peekData() { return data; }
    public void setData(Bundle d) { data = d; }
    public void sendToTarget() { target.sendMessage(this); }
    public boolean isAsynchronous() { return false; }
    public void setAsynchronous(boolean a) {}
    public int describeContents() { return 0; }
    public void writeToParcel(Parcel p, int f) { p.lab$put(this); }
    public String toString() { return "{ what=" + what + " arg1=" + arg1 + " arg2=" + arg2 + " obj=" + obj + " }"; }
}

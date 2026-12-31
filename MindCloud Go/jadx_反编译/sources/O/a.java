package O;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f1307b;

    public /* synthetic */ a(String str, int i4) {
        this.f1306a = i4;
        this.f1307b = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f1306a) {
            case 0:
                Thread thread = new Thread(runnable, this.f1307b);
                thread.setPriority(10);
                return thread;
            default:
                return new Thread(runnable, this.f1307b);
        }
    }
}

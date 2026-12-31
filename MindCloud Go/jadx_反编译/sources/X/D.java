package X;

import android.os.Handler;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class D {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ArrayList f2725b = new ArrayList(50);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f2726a;

    public D(Handler handler) {
        this.f2726a = handler;
    }

    public static C b() {
        C c5;
        ArrayList arrayList = f2725b;
        synchronized (arrayList) {
            try {
                c5 = arrayList.isEmpty() ? new C() : (C) arrayList.remove(arrayList.size() - 1);
            } catch (Throwable th) {
                throw th;
            }
        }
        return c5;
    }

    public final C a(int i4, Object obj) {
        C cB = b();
        cB.f2724a = this.f2726a.obtainMessage(i4, obj);
        return cB;
    }

    public final boolean c(Runnable runnable) {
        return this.f2726a.post(runnable);
    }

    public final void d(int i4) {
        p000a.a.i(i4 != 0);
        this.f2726a.removeMessages(i4);
    }

    public final boolean e(int i4) {
        return this.f2726a.sendEmptyMessage(i4);
    }
}

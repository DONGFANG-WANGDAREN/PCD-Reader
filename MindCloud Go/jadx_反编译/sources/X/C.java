package X;

import android.os.Message;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Message f2724a;

    public final void a() {
        this.f2724a = null;
        ArrayList arrayList = D.f2725b;
        synchronized (arrayList) {
            try {
                if (arrayList.size() < 50) {
                    arrayList.add(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        Message message = this.f2724a;
        message.getClass();
        message.sendToTarget();
        a();
    }
}

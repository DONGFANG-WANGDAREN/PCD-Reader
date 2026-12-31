package B1;

import K3.i;
import android.content.Context;
import androidx.window.extensions.core.util.function.Consumer;
import androidx.window.extensions.layout.WindowLayoutInfo;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.locks.ReentrantLock;
import z1.k;

/* JADX INFO: loaded from: classes.dex */
public final class f implements D.a, Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f157a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public k f159c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ReentrantLock f158b = new ReentrantLock();
    public final LinkedHashSet d = new LinkedHashSet();

    public f(Context context) {
        this.f157a = context;
    }

    @Override // D.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void accept(WindowLayoutInfo windowLayoutInfo) {
        i.e(windowLayoutInfo, "value");
        ReentrantLock reentrantLock = this.f158b;
        reentrantLock.lock();
        try {
            this.f159c = e.b(this.f157a, windowLayoutInfo);
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                ((D.a) it.next()).accept(this.f159c);
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void b(W2.k kVar) {
        ReentrantLock reentrantLock = this.f158b;
        reentrantLock.lock();
        try {
            k kVar2 = this.f159c;
            if (kVar2 != null) {
                kVar.accept(kVar2);
            }
            this.d.add(kVar);
        } finally {
            reentrantLock.unlock();
        }
    }
}

package X;

import L2.RunnableC0051b;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Thread f2776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final D f2777b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f2778c;
    public final CopyOnWriteArraySet d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayDeque f2779e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayDeque f2780f;
    public final Object g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2781h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2782i;

    public n(Thread thread) {
        this(new CopyOnWriteArraySet(), null, thread, null, null, true);
    }

    public final void a(Object obj) {
        obj.getClass();
        synchronized (this.g) {
            try {
                if (this.f2781h) {
                    return;
                }
                this.d.add(new m(obj));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        f();
        ArrayDeque arrayDeque = this.f2780f;
        if (arrayDeque.isEmpty()) {
            return;
        }
        if (this.f2778c != null) {
            D d = this.f2777b;
            d.getClass();
            Handler handler = d.f2726a;
            if (!handler.hasMessages(1)) {
                C cB = D.b();
                Message messageObtainMessage = handler.obtainMessage(1);
                cB.f2724a = messageObtainMessage;
                messageObtainMessage.getClass();
                handler.sendMessageAtFrontOfQueue(messageObtainMessage);
                cB.a();
            }
        }
        ArrayDeque arrayDeque2 = this.f2779e;
        boolean zIsEmpty = arrayDeque2.isEmpty();
        arrayDeque2.addAll(arrayDeque);
        arrayDeque.clear();
        if (zIsEmpty) {
            while (!arrayDeque2.isEmpty()) {
                ((Runnable) arrayDeque2.peekFirst()).run();
                arrayDeque2.removeFirst();
            }
        }
    }

    public final void c(int i4, k kVar) {
        f();
        this.f2780f.add(new RunnableC0051b(new CopyOnWriteArraySet(this.d), i4, kVar, 2));
    }

    public final void d() {
        f();
        synchronized (this.g) {
            this.f2781h = true;
        }
        for (m mVar : this.d) {
            l lVar = this.f2778c;
            mVar.d = true;
            if (lVar != null && mVar.f2775c) {
                mVar.f2775c = false;
                lVar.a(mVar.f2773a, mVar.f2774b.b());
            }
        }
        this.d.clear();
    }

    public final void e(int i4, k kVar) {
        c(i4, kVar);
        b();
    }

    public final void f() {
        if (this.f2782i) {
            p000a.a.u(Thread.currentThread() == this.f2776a);
        }
    }

    public n(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, Thread thread, B b5, l lVar, boolean z4) {
        this.f2776a = thread;
        this.d = copyOnWriteArraySet;
        this.f2778c = lVar;
        this.g = new Object();
        this.f2779e = new ArrayDeque();
        this.f2780f = new ArrayDeque();
        if (looper == null || b5 == null || lVar == null) {
            this.f2777b = null;
        } else {
            this.f2777b = b5.a(looper, new j(0, this));
        }
        this.f2782i = z4;
    }
}

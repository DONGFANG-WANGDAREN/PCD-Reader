package B1;

import K3.s;
import W2.k;
import android.app.Activity;
import android.content.Context;
import androidx.window.extensions.layout.WindowLayoutComponent;
import androidx.window.extensions.layout.WindowLayoutInfo;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.locks.ReentrantLock;
import p097w3.h;
import p100x3.o;

/* JADX INFO: loaded from: classes.dex */
public final class c implements A1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WindowLayoutComponent f149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p090v1.b f150b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ReentrantLock f151c = new ReentrantLock();
    public final LinkedHashMap d = new LinkedHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashMap f152e = new LinkedHashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedHashMap f153f = new LinkedHashMap();

    public c(WindowLayoutComponent windowLayoutComponent, p090v1.b bVar) {
        this.f149a = windowLayoutComponent;
        this.f150b = bVar;
    }

    @Override // A1.a
    public final void a(Context context, p047l1.b bVar, k kVar) {
        h hVar;
        LinkedHashMap linkedHashMap = this.d;
        ReentrantLock reentrantLock = this.f151c;
        reentrantLock.lock();
        try {
            f fVar = (f) linkedHashMap.get(context);
            LinkedHashMap linkedHashMap2 = this.f152e;
            if (fVar != null) {
                fVar.b(kVar);
                linkedHashMap2.put(kVar, context);
                hVar = h.f9088a;
            } else {
                hVar = null;
            }
            if (hVar == null) {
                f fVar2 = new f(context);
                linkedHashMap.put(context, fVar2);
                linkedHashMap2.put(kVar, context);
                fVar2.b(kVar);
                if (!(context instanceof Activity)) {
                    fVar2.accept(new WindowLayoutInfo(o.f9257k));
                } else {
                    this.f153f.put(fVar2, this.f150b.a(this.f149a, s.a(WindowLayoutInfo.class), (Activity) context, new b(1, fVar2, f.class, "accept", "accept(Landroidx/window/extensions/layout/WindowLayoutInfo;)V", 0, 0)));
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // A1.a
    public final void b(k kVar) {
        LinkedHashMap linkedHashMap = this.d;
        LinkedHashMap linkedHashMap2 = this.f152e;
        ReentrantLock reentrantLock = this.f151c;
        reentrantLock.lock();
        try {
            Context context = (Context) linkedHashMap2.get(kVar);
            if (context == null) {
                reentrantLock.unlock();
                return;
            }
            f fVar = (f) linkedHashMap.get(context);
            if (fVar == null) {
                reentrantLock.unlock();
                return;
            }
            LinkedHashSet linkedHashSet = fVar.d;
            ReentrantLock reentrantLock2 = fVar.f158b;
            reentrantLock2.lock();
            try {
                linkedHashSet.remove(kVar);
                reentrantLock2.unlock();
                linkedHashMap2.remove(kVar);
                if (linkedHashSet.isEmpty()) {
                    linkedHashMap.remove(context);
                    p095w1.d dVar = (p095w1.d) this.f153f.remove(fVar);
                    if (dVar != null) {
                        dVar.f9052a.invoke(dVar.f9053b, dVar.f9054c);
                    }
                }
                reentrantLock.unlock();
            } catch (Throwable th) {
                reentrantLock2.unlock();
                throw th;
            }
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }
}

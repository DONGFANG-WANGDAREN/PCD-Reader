package B1;

import W2.k;
import android.content.Context;
import androidx.window.extensions.layout.WindowLayoutComponent;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.locks.ReentrantLock;
import p097w3.h;

/* JADX INFO: loaded from: classes.dex */
public final class d implements A1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WindowLayoutComponent f154a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ReentrantLock f155b = new ReentrantLock();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f156c = new LinkedHashMap();
    public final LinkedHashMap d = new LinkedHashMap();

    public d(WindowLayoutComponent windowLayoutComponent) {
        this.f154a = windowLayoutComponent;
    }

    @Override // A1.a
    public final void a(Context context, p047l1.b bVar, k kVar) {
        h hVar;
        LinkedHashMap linkedHashMap = this.f156c;
        ReentrantLock reentrantLock = this.f155b;
        reentrantLock.lock();
        try {
            f fVar = (f) linkedHashMap.get(context);
            LinkedHashMap linkedHashMap2 = this.d;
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
                this.f154a.addWindowLayoutInfoListener(context, fVar2);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // A1.a
    public final void b(k kVar) {
        LinkedHashMap linkedHashMap = this.f156c;
        LinkedHashMap linkedHashMap2 = this.d;
        ReentrantLock reentrantLock = this.f155b;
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
                    this.f154a.removeWindowLayoutInfoListener(fVar);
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

package C1;

import android.app.Activity;
import android.content.Context;
import android.os.IBinder;
import android.view.Window;
import android.view.WindowManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantLock;
import p100x3.o;

/* JADX INFO: loaded from: classes.dex */
public final class n implements A1.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile n f219c;
    public static final ReentrantLock d = new ReentrantLock();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList f221b = new CopyOnWriteArrayList();

    public n(k kVar) {
        this.f220a = kVar;
        if (kVar != null) {
            kVar.d(new l(0, this));
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // A1.a
    public final void a(Context context, p047l1.b bVar, W2.k kVar) {
        Object next;
        WindowManager.LayoutParams attributes;
        p097w3.h hVar = null;
        iBinder = null;
        IBinder iBinder = null;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        o oVar = o.f9257k;
        if (activity != null) {
            ReentrantLock reentrantLock = d;
            reentrantLock.lock();
            try {
                a aVar = this.f220a;
                if (aVar == null) {
                    kVar.accept(new z1.k(oVar));
                    reentrantLock.unlock();
                    return;
                }
                CopyOnWriteArrayList copyOnWriteArrayList = this.f221b;
                boolean z4 = false;
                if (copyOnWriteArrayList == null || !copyOnWriteArrayList.isEmpty()) {
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        if (((m) it.next()).f216a.equals(activity)) {
                            z4 = true;
                            break;
                        }
                    }
                }
                m mVar = new m(activity, bVar, kVar);
                copyOnWriteArrayList.add(mVar);
                if (z4) {
                    Iterator it2 = copyOnWriteArrayList.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (!activity.equals(((m) next).f216a));
                    m mVar2 = (m) next;
                    z1.k kVar2 = mVar2 != null ? mVar2.f218c : null;
                    if (kVar2 != null) {
                        mVar.f218c = kVar2;
                        mVar.f217b.accept(kVar2);
                    }
                } else {
                    k kVar3 = (k) aVar;
                    Window window = activity.getWindow();
                    if (window != null && (attributes = window.getAttributes()) != null) {
                        iBinder = attributes.token;
                    }
                    if (iBinder != null) {
                        kVar3.c(iBinder, activity);
                    } else {
                        activity.getWindow().getDecorView().addOnAttachStateChangeListener(new j(kVar3, activity));
                    }
                }
                reentrantLock.unlock();
                hVar = p097w3.h.f9088a;
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
        if (hVar == null) {
            kVar.accept(new z1.k(oVar));
        }
    }

    @Override // A1.a
    public final void b(W2.k kVar) {
        synchronized (d) {
            try {
                if (this.f220a == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                for (m mVar : this.f221b) {
                    if (mVar.f217b == kVar) {
                        arrayList.add(mVar);
                    }
                }
                this.f221b.removeAll(arrayList);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Activity activity = ((m) it.next()).f216a;
                    CopyOnWriteArrayList copyOnWriteArrayList = this.f221b;
                    if (copyOnWriteArrayList == null || !copyOnWriteArrayList.isEmpty()) {
                        Iterator it2 = copyOnWriteArrayList.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (((m) it2.next()).f216a.equals(activity)) {
                                }
                            }
                        }
                    }
                    a aVar = this.f220a;
                    if (aVar != null) {
                        ((k) aVar).b(activity);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

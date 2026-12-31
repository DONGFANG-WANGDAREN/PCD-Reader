package p088u3;

import K3.i;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: u3.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0343b extends WeakReference {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8733a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0343b(Object obj) {
        this(obj, null);
        i.e(obj, "instance");
    }

    public final boolean equals(Object obj) {
        T t4 = get();
        if (t4 != 0) {
            return (obj instanceof C0343b) && ((C0343b) obj).get() == t4;
        }
        return obj == this;
    }

    public final int hashCode() {
        return this.f8733a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0343b(Object obj, ReferenceQueue referenceQueue) {
        super(obj, referenceQueue);
        i.e(obj, "instance");
        this.f8733a = System.identityHashCode(obj);
    }
}

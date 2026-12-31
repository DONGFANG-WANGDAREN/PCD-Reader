package p057o;

import K3.i;
import java.util.ConcurrentModificationException;
import p062p.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f7668a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f7669b = new Object();

    public static final void a(f fVar, int i4) {
        fVar.f7662k = new int[i4];
        fVar.f7663l = new Object[i4];
    }

    public static final int b(f fVar, Object obj, int i4) {
        int i5 = fVar.f7664m;
        if (i5 == 0) {
            return -1;
        }
        try {
            int iA = a.a(i5, i4, fVar.f7662k);
            if (iA < 0 || i.a(obj, fVar.f7663l[iA])) {
                return iA;
            }
            int i6 = iA + 1;
            while (i6 < i5 && fVar.f7662k[i6] == i4) {
                if (i.a(obj, fVar.f7663l[i6])) {
                    return i6;
                }
                i6++;
            }
            for (int i7 = iA - 1; i7 >= 0 && fVar.f7662k[i7] == i4; i7--) {
                if (i.a(obj, fVar.f7663l[i7])) {
                    return i7;
                }
            }
            return ~i6;
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }
}

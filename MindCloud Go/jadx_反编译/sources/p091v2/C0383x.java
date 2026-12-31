package p091v2;

import java.util.Comparator;

/* JADX INFO: renamed from: v2.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0383x extends AbstractC0385z {
    public static AbstractC0385z f(int i4) {
        if (i4 < 0) {
            return AbstractC0385z.f9015b;
        }
        return i4 > 0 ? AbstractC0385z.f9016c : AbstractC0385z.f9014a;
    }

    @Override // p091v2.AbstractC0385z
    public final AbstractC0385z a(int i4, int i5) {
        return f(Integer.compare(i4, i5));
    }

    @Override // p091v2.AbstractC0385z
    public final AbstractC0385z b(Object obj, Object obj2, Comparator comparator) {
        return f(comparator.compare(obj, obj2));
    }

    @Override // p091v2.AbstractC0385z
    public final AbstractC0385z c(boolean z4, boolean z5) {
        return f(Boolean.compare(z4, z5));
    }

    @Override // p091v2.AbstractC0385z
    public final AbstractC0385z d(boolean z4, boolean z5) {
        return f(Boolean.compare(z5, z4));
    }

    @Override // p091v2.AbstractC0385z
    public final int e() {
        return 0;
    }
}

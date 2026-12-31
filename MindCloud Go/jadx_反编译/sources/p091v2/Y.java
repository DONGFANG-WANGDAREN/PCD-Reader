package p091v2;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class Y extends Z implements Serializable {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Y f8935l = new Y(0);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Y f8936m = new Y(1);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f8937k;

    public /* synthetic */ Y(int i4) {
        this.f8937k = i4;
    }

    @Override // p091v2.Z
    public final Z a() {
        switch (this.f8937k) {
            case 0:
                return f8936m;
            default:
                return f8935l;
        }
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f8937k) {
            case 0:
                Comparable comparable = (Comparable) obj;
                Comparable comparable2 = (Comparable) obj2;
                comparable.getClass();
                comparable2.getClass();
                return comparable.compareTo(comparable2);
            default:
                Comparable comparable3 = (Comparable) obj;
                Comparable comparable4 = (Comparable) obj2;
                comparable3.getClass();
                if (comparable3 == comparable4) {
                    return 0;
                }
                return comparable4.compareTo(comparable3);
        }
    }

    public final String toString() {
        switch (this.f8937k) {
            case 0:
                return "Ordering.natural()";
            default:
                return "Ordering.natural().reverse()";
        }
    }
}

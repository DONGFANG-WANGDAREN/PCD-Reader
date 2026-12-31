package androidx.datastore.preferences.protobuf;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class f0 extends h0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f3715b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f0(Unsafe unsafe, int i4) {
        super(unsafe);
        this.f3715b = i4;
    }

    @Override // androidx.datastore.preferences.protobuf.h0
    public final boolean c(long j4, Object obj) {
        switch (this.f3715b) {
            case 0:
                return i0.g ? i0.b(j4, obj) : i0.c(j4, obj);
            default:
                return i0.g ? i0.b(j4, obj) : i0.c(j4, obj);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.h0
    public final double d(long j4, Object obj) {
        switch (this.f3715b) {
            case 0:
                break;
        }
        return Double.longBitsToDouble(g(j4, obj));
    }

    @Override // androidx.datastore.preferences.protobuf.h0
    public final float e(long j4, Object obj) {
        switch (this.f3715b) {
            case 0:
                break;
        }
        return Float.intBitsToFloat(f(j4, obj));
    }

    @Override // androidx.datastore.preferences.protobuf.h0
    public final void j(Object obj, long j4, boolean z4) {
        switch (this.f3715b) {
            case 0:
                if (!i0.g) {
                    i0.l(obj, j4, z4 ? (byte) 1 : (byte) 0);
                } else {
                    i0.k(obj, j4, z4 ? (byte) 1 : (byte) 0);
                }
                break;
            default:
                if (!i0.g) {
                    i0.l(obj, j4, z4 ? (byte) 1 : (byte) 0);
                } else {
                    i0.k(obj, j4, z4 ? (byte) 1 : (byte) 0);
                }
                break;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.h0
    public final void k(Object obj, long j4, byte b5) {
        switch (this.f3715b) {
            case 0:
                if (!i0.g) {
                    i0.l(obj, j4, b5);
                } else {
                    i0.k(obj, j4, b5);
                }
                break;
            default:
                if (!i0.g) {
                    i0.l(obj, j4, b5);
                } else {
                    i0.k(obj, j4, b5);
                }
                break;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.h0
    public final void l(Object obj, long j4, double d) {
        switch (this.f3715b) {
            case 0:
                o(obj, j4, Double.doubleToLongBits(d));
                break;
            default:
                o(obj, j4, Double.doubleToLongBits(d));
                break;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.h0
    public final void m(Object obj, long j4, float f3) {
        switch (this.f3715b) {
            case 0:
                n(j4, obj, Float.floatToIntBits(f3));
                break;
            default:
                n(j4, obj, Float.floatToIntBits(f3));
                break;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.h0
    public final boolean r() {
        switch (this.f3715b) {
        }
        return false;
    }
}

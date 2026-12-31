package androidx.datastore.preferences.protobuf;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class c0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c0 f3704f = new c0(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f3706b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f3707c;
    public int d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f3708e;

    public c0(int i4, int[] iArr, Object[] objArr, boolean z4) {
        this.f3705a = i4;
        this.f3706b = iArr;
        this.f3707c = objArr;
        this.f3708e = z4;
    }

    public final void a(int i4) {
        int[] iArr = this.f3706b;
        if (i4 > iArr.length) {
            int i5 = this.f3705a;
            int i6 = (i5 / 2) + i5;
            if (i6 >= i4) {
                i4 = i6;
            }
            if (i4 < 8) {
                i4 = 8;
            }
            this.f3706b = Arrays.copyOf(iArr, i4);
            this.f3707c = Arrays.copyOf(this.f3707c, i4);
        }
    }

    public final int b() {
        int iJ0;
        int iL0;
        int iJ1;
        int i4 = this.d;
        if (i4 != -1) {
            return i4;
        }
        int i5 = 0;
        for (int i6 = 0; i6 < this.f3705a; i6++) {
            int i7 = this.f3706b[i6];
            int i8 = i7 >>> 3;
            int i9 = i7 & 7;
            if (i9 != 0) {
                if (i9 == 1) {
                    ((Long) this.f3707c[i6]).getClass();
                    iJ1 = C0148l.j0(i8) + 8;
                } else if (i9 == 2) {
                    iJ1 = C0148l.h0(i8, (C0143g) this.f3707c[i6]);
                } else if (i9 == 3) {
                    iJ0 = C0148l.j0(i8) * 2;
                    iL0 = ((c0) this.f3707c[i6]).b();
                } else {
                    if (i9 != 5) {
                        throw new IllegalStateException(C0161z.b());
                    }
                    ((Integer) this.f3707c[i6]).getClass();
                    iJ1 = C0148l.j0(i8) + 4;
                }
                i5 = iJ1 + i5;
            } else {
                long jLongValue = ((Long) this.f3707c[i6]).longValue();
                iJ0 = C0148l.j0(i8);
                iL0 = C0148l.l0(jLongValue);
            }
            i5 = iL0 + iJ0 + i5;
        }
        this.d = i5;
        return i5;
    }

    public final void c(int i4, Object obj) {
        if (!this.f3708e) {
            throw new UnsupportedOperationException();
        }
        a(this.f3705a + 1);
        int[] iArr = this.f3706b;
        int i5 = this.f3705a;
        iArr[i5] = i4;
        this.f3707c[i5] = obj;
        this.f3705a = i5 + 1;
    }

    public final void d(E e5) {
        if (this.f3705a == 0) {
            return;
        }
        e5.getClass();
        C0148l c0148l = (C0148l) e5.f3649a;
        for (int i4 = 0; i4 < this.f3705a; i4++) {
            int i5 = this.f3706b[i4];
            Object obj = this.f3707c[i4];
            int i6 = i5 >>> 3;
            int i7 = i5 & 7;
            if (i7 == 0) {
                c0148l.F0(((Long) obj).longValue(), i6);
            } else if (i7 == 1) {
                c0148l.v0(((Long) obj).longValue(), i6);
            } else if (i7 == 2) {
                c0148l.r0(i6, (C0143g) obj);
            } else if (i7 == 3) {
                c0148l.C0(i6, 3);
                ((c0) obj).d(e5);
                c0148l.C0(i6, 4);
            } else {
                if (i7 != 5) {
                    throw new RuntimeException(C0161z.b());
                }
                c0148l.t0(i6, ((Integer) obj).intValue());
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        int i4 = this.f3705a;
        if (i4 == c0Var.f3705a) {
            int[] iArr = this.f3706b;
            int[] iArr2 = c0Var.f3706b;
            for (int i5 = 0; i5 < i4; i5++) {
                if (iArr[i5] == iArr2[i5]) {
                }
            }
            Object[] objArr = this.f3707c;
            Object[] objArr2 = c0Var.f3707c;
            int i6 = this.f3705a;
            for (int i7 = 0; i7 < i6; i7++) {
                if (objArr[i7].equals(objArr2[i7])) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i4 = this.f3705a;
        int i5 = (527 + i4) * 31;
        int[] iArr = this.f3706b;
        int iHashCode = 17;
        int i6 = 17;
        for (int i7 = 0; i7 < i4; i7++) {
            i6 = (i6 * 31) + iArr[i7];
        }
        int i8 = (i5 + i6) * 31;
        Object[] objArr = this.f3707c;
        int i9 = this.f3705a;
        for (int i10 = 0; i10 < i9; i10++) {
            iHashCode = (iHashCode * 31) + objArr[i10].hashCode();
        }
        return i8 + iHashCode;
    }
}

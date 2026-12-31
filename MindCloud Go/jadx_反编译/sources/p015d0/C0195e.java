package p015d0;

import T0.f;

/* JADX INFO: renamed from: d0.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0195e {
    public static final C0195e d = new f().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f4828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f4829b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f4830c;

    public C0195e(f fVar) {
        this.f4828a = fVar.f1850a;
        this.f4829b = fVar.f1851b;
        this.f4830c = fVar.f1852c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0195e.class != obj.getClass()) {
            return false;
        }
        C0195e c0195e = (C0195e) obj;
        return this.f4828a == c0195e.f4828a && this.f4829b == c0195e.f4829b && this.f4830c == c0195e.f4830c;
    }

    public final int hashCode() {
        return ((this.f4828a ? 1 : 0) << 2) + ((this.f4829b ? 1 : 0) << 1) + (this.f4830c ? 1 : 0);
    }
}

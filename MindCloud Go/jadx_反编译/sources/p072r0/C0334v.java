package p072r0;

import U.Q;
import U.S;
import U.T;
import java.util.Objects;

/* JADX INFO: renamed from: r0.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0334v extends r {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f8294e = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f8295c;
    public final Object d;

    public C0334v(T t4, Object obj, Object obj2) {
        super(t4);
        this.f8295c = obj;
        this.d = obj2;
    }

    @Override // p072r0.r, U.T
    public final int b(Object obj) {
        Object obj2;
        if (f8294e.equals(obj) && (obj2 = this.d) != null) {
            obj = obj2;
        }
        return this.f8281b.b(obj);
    }

    @Override // p072r0.r, U.T
    public final Q f(int i4, Q q4, boolean z4) {
        this.f8281b.f(i4, q4, z4);
        if (Objects.equals(q4.f2097b, this.d) && z4) {
            q4.f2097b = f8294e;
        }
        return q4;
    }

    @Override // p072r0.r, U.T
    public final Object l(int i4) {
        Object objL = this.f8281b.l(i4);
        return Objects.equals(objL, this.d) ? f8294e : objL;
    }

    @Override // p072r0.r, U.T
    public final S m(int i4, S s4, long j4) {
        this.f8281b.m(i4, s4, j4);
        if (Objects.equals(s4.f2103a, this.f8295c)) {
            s4.f2103a = S.f2101q;
        }
        return s4;
    }
}

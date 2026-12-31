package p027g0;

import L1.c;
import U.C0091p;
import X.InterfaceC0132g;
import io.sentry.android.ndk.a;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;
import p011c0.b;
import p058o0.g;
import p072r0.B;
import p072r0.C0332t;
import p072r0.D;
import p072r0.E;
import p072r0.F;
import p072r0.G;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B f5376b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CopyOnWriteArrayList f5377c;

    public /* synthetic */ e(CopyOnWriteArrayList copyOnWriteArrayList, int i4, B b5) {
        this.f5377c = copyOnWriteArrayList;
        this.f5375a = i4;
        this.f5376b = b5;
    }

    public void a(InterfaceC0132g interfaceC0132g) {
        for (G g : this.f5377c) {
            X.G.Q(g.f8072a, new a(19, interfaceC0132g, g.f8073b));
        }
    }

    public void b(int i4, C0091p c0091p, int i5, Object obj, long j4) {
        a(new b(this, new g(1, i4, c0091p, i5, obj, X.G.Z(j4), -9223372036854775807L)));
    }

    public void c(C0332t c0332t, int i4, int i5, C0091p c0091p, int i6, Object obj, long j4, long j5) {
        a(new E(this, c0332t, new g(i4, i5, c0091p, i6, obj, X.G.Z(j4), X.G.Z(j5)), 1));
    }

    public void d(C0332t c0332t, int i4) {
        e(c0332t, i4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public void e(C0332t c0332t, int i4, int i5, C0091p c0091p, int i6, Object obj, long j4, long j5) {
        a(new E(this, c0332t, new g(i4, i5, c0091p, i6, obj, X.G.Z(j4), X.G.Z(j5)), 0));
    }

    public void f(C0332t c0332t, int i4, int i5, C0091p c0091p, int i6, Object obj, long j4, long j5, IOException iOException, boolean z4) {
        a(new F(this, c0332t, new g(i4, i5, c0091p, i6, obj, X.G.Z(j4), X.G.Z(j5)), iOException, z4));
    }

    public void g(C0332t c0332t, int i4, IOException iOException, boolean z4) {
        f(c0332t, i4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z4);
    }

    public void h(C0332t c0332t, int i4, int i5, C0091p c0091p, int i6, Object obj, long j4, long j5, int i7) {
        a(new D(this, c0332t, new g(i4, i5, c0091p, i6, obj, X.G.Z(j4), X.G.Z(j5)), i7));
    }

    public void i(int i4, long j4, long j5) {
        g gVar = new g(1, i4, null, 3, null, X.G.Z(j4), X.G.Z(j5));
        B b5 = this.f5376b;
        b5.getClass();
        a(new c(this, b5, gVar));
    }
}

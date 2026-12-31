package p072r0;

import L1.c;
import U.C0091p;
import java.io.IOException;
import java.util.Objects;
import p011c0.b;
import p027g0.e;
import p027g0.f;
import p058o0.g;

/* JADX INFO: renamed from: r0.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0323j implements H, f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f8253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e f8254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e f8255c;
    public final /* synthetic */ AbstractC0325l d;

    public C0323j(AbstractC0325l abstractC0325l, Object obj) {
        this.d = abstractC0325l;
        this.f8254b = abstractC0325l.a(null);
        this.f8255c = new e(abstractC0325l.n.f5377c, 0, null);
        this.f8253a = obj;
    }

    @Override // p072r0.H
    public final void C(int i4, B b5, g gVar) {
        if (a(i4, b5)) {
            e eVar = this.f8254b;
            g gVarB = b(gVar, b5);
            eVar.getClass();
            eVar.a(new b(eVar, gVarB));
        }
    }

    public final boolean a(int i4, B b5) {
        B bX;
        Object obj = this.f8253a;
        AbstractC0325l abstractC0325l = this.d;
        if (b5 != null) {
            bX = abstractC0325l.x(obj, b5);
            if (bX == null) {
                return false;
            }
        } else {
            bX = null;
        }
        int iZ = abstractC0325l.z(i4, obj);
        e eVar = this.f8254b;
        if (eVar.f5375a != iZ || !Objects.equals(eVar.f5376b, bX)) {
            this.f8254b = new e(abstractC0325l.f8180m.f5377c, iZ, bX);
        }
        e eVar2 = this.f8255c;
        if (eVar2.f5375a == iZ && Objects.equals(eVar2.f5376b, bX)) {
            return true;
        }
        this.f8255c = new e(abstractC0325l.n.f5377c, iZ, bX);
        return true;
    }

    public final g b(g gVar, B b5) {
        long j4 = gVar.n;
        AbstractC0325l abstractC0325l = this.d;
        Object obj = this.f8253a;
        long jY = abstractC0325l.y(j4, obj);
        long j5 = gVar.f7733o;
        long jY2 = abstractC0325l.y(j5, obj);
        return (jY == j4 && jY2 == j5) ? gVar : new g(gVar.f7730k, gVar.f7731l, (C0091p) gVar.f7734p, gVar.f7732m, gVar.f7735q, jY, jY2);
    }

    @Override // p072r0.H
    public final void e(int i4, B b5, C0332t c0332t, g gVar, IOException iOException, boolean z4) {
        if (a(i4, b5)) {
            e eVar = this.f8254b;
            g gVarB = b(gVar, b5);
            eVar.getClass();
            eVar.a(new F(eVar, c0332t, gVarB, iOException, z4));
        }
    }

    @Override // p072r0.H
    public final void f(int i4, B b5, C0332t c0332t, g gVar) {
        if (a(i4, b5)) {
            e eVar = this.f8254b;
            g gVarB = b(gVar, b5);
            eVar.getClass();
            eVar.a(new E(eVar, c0332t, gVarB, 0));
        }
    }

    @Override // p072r0.H
    public final void h(int i4, B b5, g gVar) {
        if (a(i4, b5)) {
            e eVar = this.f8254b;
            g gVarB = b(gVar, b5);
            B b6 = eVar.f5376b;
            b6.getClass();
            eVar.a(new c(eVar, b6, gVarB));
        }
    }

    @Override // p072r0.H
    public final void o(int i4, B b5, C0332t c0332t, g gVar) {
        if (a(i4, b5)) {
            e eVar = this.f8254b;
            g gVarB = b(gVar, b5);
            eVar.getClass();
            eVar.a(new E(eVar, c0332t, gVarB, 1));
        }
    }

    @Override // p072r0.H
    public final void y(int i4, B b5, C0332t c0332t, g gVar, int i5) {
        if (a(i4, b5)) {
            e eVar = this.f8254b;
            g gVarB = b(gVar, b5);
            eVar.getClass();
            eVar.a(new D(eVar, c0332t, gVarB, i5));
        }
    }
}

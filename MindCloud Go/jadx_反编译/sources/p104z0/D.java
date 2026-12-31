package p104z0;

import H0.c;

/* JADX INFO: loaded from: classes.dex */
public final class D extends t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y f9280b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c f9281c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(c cVar, y yVar, y yVar2) {
        super(yVar);
        this.f9281c = cVar;
        this.f9280b = yVar2;
    }

    @Override // p104z0.t, p104z0.y
    public final x e(long j4) {
        x xVarE = this.f9280b.e(j4);
        z zVar = xVarE.f9395a;
        long j5 = zVar.f9398a;
        long j6 = zVar.f9399b;
        long j7 = this.f9281c.f541l;
        z zVar2 = new z(j5, j6 + j7);
        z zVar3 = xVarE.f9396b;
        return new x(zVar2, new z(zVar3.f9398a, zVar3.f9399b + j7));
    }
}

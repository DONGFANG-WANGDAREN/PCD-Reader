package B2;

import C1.i;
import android.content.Context;
import p097w3.h;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements J3.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f170k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ g f171l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ I2.c f172m;
    public final /* synthetic */ M2.f n;

    public /* synthetic */ e(g gVar, I2.c cVar, M2.f fVar, int i4) {
        this.f170k = i4;
        this.f171l = gVar;
        this.f172m = cVar;
        this.n = fVar;
    }

    @Override // J3.a
    public final Object invoke() {
        switch (this.f170k) {
            case 0:
                g gVar = this.f171l;
                i iVar = gVar.f178c;
                Context context = gVar.f176a;
                I2.c cVar = this.f172m;
                gVar.g = cVar.f616i ? new J2.d(context, iVar) : new J2.b(iVar, gVar.f179e, context);
                gVar.b(cVar, this.n);
                break;
            case 1:
                this.f171l.b(this.f172m, this.n);
                break;
            default:
                this.f171l.b(this.f172m, this.n);
                break;
        }
        return h.f9088a;
    }
}

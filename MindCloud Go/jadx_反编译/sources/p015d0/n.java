package p015d0;

import A0.a;
import M.j;
import U.C0091p;
import X.G;
import p006b0.C0169d;
import p006b0.SurfaceHolderCallbackC0190z;
import p011c0.c;
import p011c0.d;
import p011c0.f;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f4863k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ o f4864l;

    public /* synthetic */ n(o oVar, int i4, long j4, long j5) {
        this.f4863k = 1;
        this.f4864l = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i4 = this.f4863k;
        o oVar = this.f4864l;
        switch (i4) {
            case 0:
                SurfaceHolderCallbackC0190z surfaceHolderCallbackC0190z = oVar.f4866b;
                String str = G.f2730a;
                f fVar = surfaceHolderCallbackC0190z.f4322k.f4003t;
                fVar.L(fVar.K(), 1032, new c(9));
                break;
            case 1:
                SurfaceHolderCallbackC0190z surfaceHolderCallbackC0190z2 = oVar.f4866b;
                String str2 = G.f2730a;
                f fVar2 = surfaceHolderCallbackC0190z2.f4322k.f4003t;
                fVar2.L(fVar2.K(), 1011, new a(20));
                break;
            case 2:
                SurfaceHolderCallbackC0190z surfaceHolderCallbackC0190z3 = oVar.f4866b;
                String str3 = G.f2730a;
                f fVar3 = surfaceHolderCallbackC0190z3.f4322k.f4003t;
                fVar3.L(fVar3.K(), 1010, new c(0));
                break;
            case 3:
                SurfaceHolderCallbackC0190z surfaceHolderCallbackC0190z4 = oVar.f4866b;
                String str4 = G.f2730a;
                f fVar4 = surfaceHolderCallbackC0190z4.f4322k.f4003t;
                fVar4.L(fVar4.K(), 1029, new c(10));
                break;
            case 4:
                SurfaceHolderCallbackC0190z surfaceHolderCallbackC0190z5 = oVar.f4866b;
                String str5 = G.f2730a;
                f fVar5 = surfaceHolderCallbackC0190z5.f4322k.f4003t;
                fVar5.L(fVar5.K(), 1008, new a(28));
                break;
            case j.STRING_FIELD_NUMBER /* 5 */:
                SurfaceHolderCallbackC0190z surfaceHolderCallbackC0190z6 = oVar.f4866b;
                String str6 = G.f2730a;
                f fVar6 = surfaceHolderCallbackC0190z6.f4322k.f4003t;
                fVar6.L(fVar6.K(), 1012, new d(6));
                break;
            case j.STRING_SET_FIELD_NUMBER /* 6 */:
                SurfaceHolderCallbackC0190z surfaceHolderCallbackC0190z7 = oVar.f4866b;
                String str7 = G.f2730a;
                f fVar7 = surfaceHolderCallbackC0190z7.f4322k.f4003t;
                fVar7.L(fVar7.K(), 1007, new c(15));
                break;
            case j.DOUBLE_FIELD_NUMBER /* 7 */:
                SurfaceHolderCallbackC0190z surfaceHolderCallbackC0190z8 = oVar.f4866b;
                String str8 = G.f2730a;
                f fVar8 = surfaceHolderCallbackC0190z8.f4322k.f4003t;
                fVar8.L(fVar8.K(), 1031, new c(24));
                break;
            case 8:
                SurfaceHolderCallbackC0190z surfaceHolderCallbackC0190z9 = oVar.f4866b;
                String str9 = G.f2730a;
                f fVar9 = surfaceHolderCallbackC0190z9.f4322k.f4003t;
                fVar9.L(fVar9.K(), 1014, new d(1));
                break;
            default:
                SurfaceHolderCallbackC0190z surfaceHolderCallbackC0190z10 = oVar.f4866b;
                String str10 = G.f2730a;
                f fVar10 = surfaceHolderCallbackC0190z10.f4322k.f4003t;
                fVar10.L(fVar10.K(), 1009, new c(27));
                break;
        }
    }

    public /* synthetic */ n(o oVar, long j4) {
        this.f4863k = 2;
        this.f4864l = oVar;
    }

    public /* synthetic */ n(o oVar, C0091p c0091p, C0169d c0169d) {
        this.f4863k = 9;
        this.f4864l = oVar;
    }

    public /* synthetic */ n(o oVar, Object obj, int i4) {
        this.f4863k = i4;
        this.f4864l = oVar;
    }

    public /* synthetic */ n(o oVar, String str, long j4, long j5) {
        this.f4863k = 4;
        this.f4864l = oVar;
    }
}

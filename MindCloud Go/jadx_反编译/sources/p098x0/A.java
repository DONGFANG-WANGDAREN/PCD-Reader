package p098x0;

import A0.a;
import X.G;
import p006b0.SurfaceHolderCallbackC0190z;
import p011c0.c;
import p011c0.f;
import p015d0.o;
import p072r0.B;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class A implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f9091k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ o f9092l;

    public /* synthetic */ A(o oVar, int i4, long j4) {
        this.f9091k = 3;
        this.f9092l = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i4 = this.f9091k;
        o oVar = this.f9092l;
        switch (i4) {
            case 0:
                SurfaceHolderCallbackC0190z surfaceHolderCallbackC0190z = oVar.f4866b;
                String str = G.f2730a;
                f fVar = surfaceHolderCallbackC0190z.f4322k.f4003t;
                fVar.L(fVar.K(), 1016, new c(11));
                break;
            case 1:
                SurfaceHolderCallbackC0190z surfaceHolderCallbackC0190z2 = oVar.f4866b;
                String str2 = G.f2730a;
                f fVar2 = surfaceHolderCallbackC0190z2.f4322k.f4003t;
                fVar2.L(fVar2.K(), 1030, new a(23));
                break;
            case 2:
                SurfaceHolderCallbackC0190z surfaceHolderCallbackC0190z3 = oVar.f4866b;
                String str3 = G.f2730a;
                f fVar3 = surfaceHolderCallbackC0190z3.f4322k.f4003t;
                fVar3.L(fVar3.K(), 1019, new c(1));
                break;
            case 3:
                SurfaceHolderCallbackC0190z surfaceHolderCallbackC0190z4 = oVar.f4866b;
                String str4 = G.f2730a;
                f fVar4 = surfaceHolderCallbackC0190z4.f4322k.f4003t;
                fVar4.L(fVar4.I((B) fVar4.d.f4420e), 1018, new c(18));
                break;
            case 4:
                SurfaceHolderCallbackC0190z surfaceHolderCallbackC0190z5 = oVar.f4866b;
                String str5 = G.f2730a;
                f fVar5 = surfaceHolderCallbackC0190z5.f4322k.f4003t;
                fVar5.L(fVar5.I((B) fVar5.d.f4420e), 1021, new c(19));
                break;
            default:
                SurfaceHolderCallbackC0190z surfaceHolderCallbackC0190z6 = oVar.f4866b;
                String str6 = G.f2730a;
                f fVar6 = surfaceHolderCallbackC0190z6.f4322k.f4003t;
                fVar6.L(fVar6.K(), 1015, new c(28));
                break;
        }
    }

    public /* synthetic */ A(o oVar, long j4, int i4) {
        this.f9091k = 4;
        this.f9092l = oVar;
    }

    public /* synthetic */ A(o oVar, Object obj, int i4) {
        this.f9091k = i4;
        this.f9092l = oVar;
    }

    public /* synthetic */ A(o oVar, String str, long j4, long j5) {
        this.f9091k = 0;
        this.f9092l = oVar;
    }
}

package L2;

import X.C0128c;
import android.os.Looper;
import io.flutter.plugin.platform.ViewOnSystemUiVisibilityChangeListenerC0218e;
import java.util.Arrays;
import p006b0.C0185u;
import p006b0.SurfaceHolderCallbackC0190z;
import p042k.W0;

/* JADX INFO: renamed from: L2.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0052c implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f1047k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f1048l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f1049m;

    public /* synthetic */ RunnableC0052c(int i4, int i5, Object obj) {
        this.f1047k = i5;
        this.f1049m = obj;
        this.f1048l = i4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i4 = this.f1047k;
        int i5 = 4;
        int i6 = this.f1048l;
        Object obj = this.f1049m;
        switch (i4) {
            case 0:
                h3.g gVar = (h3.g) ((W0) obj).f7008q;
                if (gVar != null) {
                    gVar.c(p100x3.r.q(new p097w3.c("socketId", Integer.valueOf(i6)), new p097w3.c("closed", Boolean.TRUE)));
                }
                break;
            case 1:
                ((V.g) obj).f2431b.onAudioFocusChange(i6);
                break;
            case 2:
                p006b0.L l3 = (p006b0.L) obj;
                p011c0.f fVar = l3.f4032G;
                int i7 = l3.f4061k[i6].f4284a.f4140l;
                fVar.L(fVar.K(), 1033, new p011c0.c(i5));
                break;
            case 3:
                SurfaceHolderCallbackC0190z surfaceHolderCallbackC0190z = ((p015d0.o) obj).f4866b;
                String str = X.G.f2730a;
                C0128c c0128c = surfaceHolderCallbackC0190z.f4322k.f3956D;
                C0185u c0185u = new C0185u(i6, 2);
                c0128c.getClass();
                p000a.a.u(Looper.myLooper() == ((X.D) c0128c.f2754c).f2726a.getLooper());
                c0128c.f2752a++;
                c0128c.f(new G2.b(9, c0128c, c0185u));
                c0128c.k(Integer.valueOf(i6));
                break;
            default:
                p017d2.j jVar = (p017d2.j) ((ViewOnSystemUiVisibilityChangeListenerC0218e) obj).f6327b.n;
                if ((4 & i6) != 0) {
                    ((h3.p) jVar.f4965l).a("SystemChrome.systemUIChange", Arrays.asList(Boolean.FALSE), null);
                } else {
                    ((h3.p) jVar.f4965l).a("SystemChrome.systemUIChange", Arrays.asList(Boolean.TRUE), null);
                }
                break;
        }
    }

    public /* synthetic */ RunnableC0052c(p006b0.L l3, int i4, boolean z4) {
        this.f1047k = 2;
        this.f1049m = l3;
        this.f1048l = i4;
    }
}

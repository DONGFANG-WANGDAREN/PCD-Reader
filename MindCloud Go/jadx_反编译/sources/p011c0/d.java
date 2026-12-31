package p011c0;

import X.E;
import X.k;
import android.os.Handler;
import android.os.SystemClock;
import io.flutter.view.j;
import io.sentry.IScope;
import io.sentry.ScopeCallback;
import io.sentry.SentryLockReason;
import io.sentry.android.replay.capture.SessionCaptureStrategy;
import io.sentry.util.HintUtils;
import io.sentry.util.TracingUtils;
import io.sentry.vendor.Base64;
import p004a3.b;
import p015d0.A;
import p015d0.B;
import p015d0.C0203m;
import p015d0.D;
import p015d0.H;
import p015d0.n;
import p015d0.w;
import p028g1.C;
import p028g1.C0208a;
import p028g1.C0210c;
import p028g1.C0211d;
import p028g1.y;
import p072r0.InterfaceC0338z;
import p072r0.Y;
import p077s0.i;
import p086u0.p;
import p091v2.G;
import p091v2.I;
import p091v2.a0;
import p104z0.o;
import p104z0.r;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements k, p087u2.d, r, j, ScopeCallback, HintUtils.SentryHintFallback, HintUtils.SentryConsumer {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f4416k;

    public /* synthetic */ d(int i4) {
        this.f4416k = i4;
    }

    @Override // io.sentry.util.HintUtils.SentryConsumer
    public void accept(Object obj) {
        HintUtils.lambda$runIfDoesNotHaveType$0(obj);
    }

    @Override // p087u2.d
    public Object apply(Object obj) {
        switch (this.f4416k) {
            case 13:
                return I.n(Integer.valueOf(((i) obj).f8448k));
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                p032h0.r rVar = (p032h0.r) obj;
                rVar.k();
                return I.j(p091v2.r.u(rVar.f5891S.f8261b, new Y(1)));
            case 27:
                return I.n(Integer.valueOf(((i) obj).f8448k));
            case 28:
                o oVar = (o) obj;
                oVar.getClass();
                return oVar.getClass().getSimpleName();
            default:
                return I.j(p091v2.r.u(((InterfaceC0338z) obj).l().f8261b, new Y(1)));
        }
    }

    @Override // p104z0.r
    public o[] b() {
        switch (this.f4416k) {
            case 14:
                return new o[]{new C0208a()};
            case SentryLockReason.ANY /* 15 */:
                return new o[]{new C0210c()};
            case 16:
                return new o[]{new C0211d(0)};
            case 17:
                return new o[]{new y()};
            case 18:
                E e5 = new E(0L);
                G g = I.f8912l;
                return new o[]{new C(1, 1, W0.j.f2583a, e5, new B.k(0, a0.f8942o))};
            default:
                return new o[]{new h1.d()};
        }
    }

    @Override // X.k
    public void invoke(Object obj) {
        long jS;
        b bVar;
        p006b0.G g;
        p pVar;
        switch (this.f4416k) {
            case 0:
                ((l) obj).getClass();
                return;
            case 1:
                ((l) obj).getClass();
                return;
            case 2:
                ((l) obj).getClass();
                return;
            case 3:
                ((l) obj).getClass();
                return;
            case 4:
                ((l) obj).getClass();
                return;
            case M.j.STRING_FIELD_NUMBER /* 5 */:
                ((l) obj).getClass();
                return;
            case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                ((l) obj).getClass();
                return;
            case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                ((l) obj).getClass();
                return;
            case 8:
                B b5 = (B) obj;
                b5.getClass();
                p015d0.G.f4723c0.getAndDecrement();
                b bVar2 = b5.f4706b.n;
                if (bVar2 != null) {
                    int i4 = b5.f4705a.f4854a;
                    H h5 = new H();
                    p015d0.o oVar = ((p015d0.I) bVar2.f3376l).f4773S0;
                    Handler handler = oVar.f4865a;
                    if (handler != null) {
                        handler.post(new n(oVar, h5, 0));
                        return;
                    }
                    return;
                }
                return;
            case 9:
                B b6 = (B) obj;
                p015d0.G g5 = b6.f4706b;
                if (b6.equals(g5.f4758j) && g5.n != null) {
                    D d = g5.f4763p;
                    int i5 = d.f4713l;
                    if (i5 != -1) {
                        long j4 = ((C0203m) d.f4715o).f4858f / i5;
                        w wVar = g5.f4767t;
                        wVar.getClass();
                        jS = X.G.S(j4, wVar.f4889a.getSampleRate());
                    } else {
                        jS = -9223372036854775807L;
                    }
                    long jElapsedRealtime = SystemClock.elapsedRealtime() - g5.f4745W;
                    b bVar3 = g5.n;
                    int i6 = ((C0203m) g5.f4763p.f4715o).f4858f;
                    long jZ = X.G.Z(jS);
                    p015d0.o oVar2 = ((p015d0.I) bVar3.f3376l).f4773S0;
                    Handler handler2 = oVar2.f4865a;
                    if (handler2 != null) {
                        handler2.post(new n(oVar2, i6, jZ, jElapsedRealtime));
                        return;
                    }
                    return;
                }
                return;
            case 10:
                B b7 = (B) obj;
                p015d0.G g6 = b7.f4706b;
                if (b7.equals(g6.f4758j) && (bVar = g6.n) != null && g6.f4737O && (g = ((p015d0.I) bVar.f3376l).f7213S) != null) {
                    g.a();
                    return;
                }
                return;
            case 11:
                B b8 = (B) obj;
                p015d0.G g7 = b8.f4706b;
                if (b8.equals(g7.f4758j)) {
                    g7.f4736N = true;
                    return;
                }
                return;
            default:
                b bVar4 = ((A) obj).f4704a.n;
                if (bVar4 != null) {
                    p015d0.I i7 = (p015d0.I) bVar4.f3376l;
                    synchronized (i7.f4139k) {
                        pVar = i7.f4138B;
                        break;
                    }
                    if (pVar != null) {
                        synchronized (pVar.f8626c) {
                            pVar.f8628f.getClass();
                            break;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override // io.sentry.ScopeCallback
    public void run(IScope iScope) {
        switch (this.f4416k) {
            case 23:
                SessionCaptureStrategy.stop$lambda$1(iScope);
                break;
            default:
                TracingUtils.lambda$startNewTrace$1(iScope);
                break;
        }
    }

    @Override // io.sentry.util.HintUtils.SentryHintFallback
    public void accept(Object obj, Class cls) {
        HintUtils.lambda$runIfHasType$2(obj, cls);
    }
}

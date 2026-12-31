package E0;

import A2.j;
import C1.l;
import K3.o;
import M2.f;
import U.C0079d;
import U.C0088m;
import U.D;
import U.F;
import U.I;
import U.L;
import X.G;
import X.InterfaceC0132g;
import X.k;
import X.s;
import Y.v;
import android.util.Log;
import io.sentry.ILogger;
import io.sentry.IScope;
import io.sentry.ScopeCallback;
import io.sentry.SentryLockReason;
import io.sentry.android.core.internal.gestures.SentryGestureListener;
import io.sentry.android.replay.capture.BufferCaptureStrategy;
import io.sentry.android.replay.capture.SessionCaptureStrategy;
import io.sentry.flutter.SentryFlutterReplayRecorder;
import io.sentry.protocol.Mechanism;
import io.sentry.util.HintUtils;
import io.sentry.util.LogUtils;
import java.io.IOException;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import p006b0.C0168c;
import p006b0.SurfaceHolderCallbackC0190z;
import p028g1.B;
import p058o0.g;
import p072r0.C0332t;
import p084t2.i;
import p104z0.AbstractC0392b;
import p104z0.h;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements h, p084t2.a, p084t2.b, InterfaceC0132g, k, v, h3.c, ScopeCallback, HintUtils.SentryHintFallback {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f325k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f326l;

    public /* synthetic */ a(int i4, Object obj) {
        this.f325k = i4;
        this.f326l = obj;
    }

    @Override // p084t2.a
    public void K(i iVar) {
        l lVar = (l) this.f326l;
        if (!iVar.b()) {
            ((f) lVar.f215l).b(j.e(3), j.d(3), null);
        }
        p069q2.d dVar = (p069q2.d) iVar.a();
        if (dVar == null) {
            ((f) lVar.f215l).b(j.e(3), j.d(3), null);
        } else {
            p069q2.f fVar = dVar.f8029a.f8031l;
            ((f) lVar.f215l).c(Boolean.valueOf((fVar != null && fVar.f8032k) || (fVar != null && fVar.f8033l)));
        }
    }

    @Override // h3.c
    public void V(Object obj) {
        a aVar = (a) this.f326l;
        boolean z4 = false;
        if (obj != null) {
            try {
                z4 = ((JSONObject) obj).getBoolean(Mechanism.JsonKeys.HANDLED);
            } catch (JSONException e5) {
                Log.e("KeyEventChannel", "Unable to unpack JSON message: " + e5);
            }
        }
        ((C0088m) aVar.f326l).c(z4);
    }

    @Override // Y.v
    public void a(long j4, s sVar) {
        switch (this.f325k) {
            case 21:
                AbstractC0392b.f(j4, sVar, ((B) this.f326l).f5388c);
                break;
            default:
                AbstractC0392b.g(j4, sVar, ((B) this.f326l).f5388c);
                break;
        }
    }

    @Override // io.sentry.util.HintUtils.SentryHintFallback
    public void accept(Object obj, Class cls) {
        switch (this.f325k) {
            case 28:
                LogUtils.logNotInstanceOf(cls, obj, (ILogger) this.f326l);
                break;
            default:
                ((HintUtils.SentryNullableConsumer) this.f326l).accept(obj);
                break;
        }
    }

    @Override // p104z0.h
    public long b(long j4) {
        p104z0.s sVar = (p104z0.s) this.f326l;
        return G.k((j4 * ((long) sVar.f9369e)) / 1000000, 0L, sVar.f9373j - 1);
    }

    @Override // p084t2.b
    public void c(Exception exc) {
        J1.f fVar = (J1.f) this.f326l;
        Log.e("Geolocator", "Error trying to get last the last known GPS location");
        fVar.onError(2);
    }

    @Override // X.k
    public void invoke(Object obj) {
        switch (this.f325k) {
            case 9:
                ((L) obj).D((D) this.f326l);
                break;
            case 10:
                ((L) obj).z((C0079d) this.f326l);
                break;
            case 11:
                ((L) obj).v((W.c) this.f326l);
                break;
            case 12:
                ((L) obj).D(((SurfaceHolderCallbackC0190z) this.f326l).f4322k.f3969R);
                break;
            case 13:
                ((L) obj).x((F) this.f326l);
                break;
            case 14:
                ((L) obj).l((List) this.f326l);
                break;
            case SentryLockReason.ANY /* 15 */:
            default:
                ((p011c0.l) obj).getClass();
                break;
            case 16:
                ((p011c0.l) obj).f4457o = (I) this.f326l;
                break;
            case 17:
                C0168c c0168c = (C0168c) this.f326l;
                p011c0.l lVar = (p011c0.l) obj;
                lVar.y += c0168c.g;
                lVar.f4465z += c0168c.f4161e;
                break;
            case 18:
                g gVar = (g) this.f326l;
                p011c0.l lVar2 = (p011c0.l) obj;
                lVar2.getClass();
                lVar2.f4464w = gVar.f7730k;
                break;
        }
    }

    @Override // io.sentry.ScopeCallback
    public void run(IScope iScope) {
        switch (this.f325k) {
            case 24:
                ((SentryGestureListener) this.f326l).lambda$stopTracing$1(iScope);
                break;
            case 25:
                BufferCaptureStrategy.captureReplay$lambda$1((BufferCaptureStrategy) this.f326l, iScope);
                break;
            case 26:
                SessionCaptureStrategy.start$lambda$0((SessionCaptureStrategy) this.f326l, iScope);
                break;
            default:
                SentryFlutterReplayRecorder.start$lambda$0$0((o) this.f326l, iScope);
                break;
        }
    }

    public /* synthetic */ a(p011c0.a aVar, Object obj, int i4) {
        this.f325k = i4;
        this.f326l = obj;
    }

    @Override // X.InterfaceC0132g
    public void accept(Object obj) {
        switch (this.f325k) {
            case M.j.STRING_FIELD_NUMBER /* 5 */:
                W0.h hVar = (W0.h) this.f326l;
                W0.a aVar = (W0.a) obj;
                W0.g gVar = new W0.g(aVar.f2563b, p008b2.g.q(aVar.f2564c, aVar.f2562a));
                hVar.f2576c.add(gVar);
                long j4 = hVar.f2581j;
                if (j4 == -9223372036854775807L || aVar.d >= j4) {
                    hVar.f(gVar);
                }
                break;
            default:
                ((p091v2.F) this.f326l).b((W0.a) obj);
                break;
        }
    }

    public /* synthetic */ a(p011c0.a aVar, Object obj, long j4) {
        this.f325k = 19;
        this.f326l = obj;
    }

    public /* synthetic */ a(p011c0.a aVar, C0332t c0332t, g gVar, IOException iOException, boolean z4) {
        this.f325k = 18;
        this.f326l = gVar;
    }
}

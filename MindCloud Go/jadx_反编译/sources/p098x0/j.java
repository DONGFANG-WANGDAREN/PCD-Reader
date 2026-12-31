package p098x0;

import U.e0;
import X.G;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.Surface;
import io.sentry.android.core.m;
import p006b0.C0175j;
import p015d0.o;
import p043k0.k;

/* JADX INFO: loaded from: classes.dex */
public final class j implements Handler.Callback {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Handler f9124k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ k f9125l;

    public j(k kVar, k kVar2) {
        this.f9125l = kVar;
        Handler handlerO = G.o(this);
        this.f9124k = handlerO;
        kVar2.j(this, handlerO);
    }

    public final void a(long j4) {
        Surface surface;
        k kVar = this.f9125l;
        o oVar = kVar.f9138T0;
        if (this != kVar.f9132D1 || kVar.f7218X == null) {
            return;
        }
        if (j4 == Long.MAX_VALUE) {
            kVar.f7189E0 = true;
            return;
        }
        try {
            kVar.C0(j4);
            e0 e0Var = kVar.y1;
            if (!e0Var.equals(e0.d) && !e0Var.equals(kVar.f9166z1)) {
                kVar.f9166z1 = e0Var;
                oVar.b(e0Var);
            }
            kVar.f7193G0.f4161e++;
            t tVar = kVar.f9140W0;
            boolean z4 = tVar.f9199e != 3;
            tVar.f9199e = 3;
            tVar.f9205l.getClass();
            tVar.g = G.M(SystemClock.elapsedRealtime());
            if (z4 && (surface = kVar.i1) != null) {
                Handler handler = oVar.f4865a;
                if (handler != null) {
                    handler.post(new m(oVar, surface, SystemClock.elapsedRealtime(), 2));
                }
                kVar.f9153l1 = true;
            }
            kVar.h0(j4);
        } catch (C0175j e5) {
            kVar.f7191F0 = e5;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 0) {
            return false;
        }
        int i4 = message.arg1;
        int i5 = message.arg2;
        String str = G.f2730a;
        a(((((long) i4) & 4294967295L) << 32) | (4294967295L & ((long) i5)));
        return true;
    }
}

package p021e2;

import A2.j;
import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.a;
import p013c2.g;
import p052m2.f;

/* JADX INFO: loaded from: classes.dex */
public final class t extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f5215a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(a aVar, Looper looper) {
        super(looper, 1);
        this.f5215a = aVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Boolean bool;
        if (this.f5215a.f4592F.get() != message.arg1) {
            int i4 = message.what;
            if (i4 == 2 || i4 == 1 || i4 == 7) {
                p pVar = (p) message.obj;
                pVar.getClass();
                pVar.c();
                return;
            }
            return;
        }
        int i5 = message.what;
        if ((i5 == 1 || i5 == 7 || i5 == 4 || i5 == 5) && !this.f5215a.f()) {
            p pVar2 = (p) message.obj;
            pVar2.getClass();
            pVar2.c();
            return;
        }
        int i6 = message.what;
        if (i6 == 4) {
            a aVar = this.f5215a;
            aVar.f4589C = new p008b2.a(message.arg2);
            if (!aVar.f4590D && !TextUtils.isEmpty(aVar.q()) && !TextUtils.isEmpty(null)) {
                try {
                    Class.forName(aVar.q());
                    a aVar2 = this.f5215a;
                    if (!aVar2.f4590D) {
                        aVar2.v(3, null);
                        return;
                    }
                } catch (ClassNotFoundException unused) {
                }
            }
            a aVar3 = this.f5215a;
            p008b2.a aVar4 = aVar3.f4589C;
            if (aVar4 == null) {
                aVar4 = new p008b2.a(8);
            }
            aVar3.f4601s.a(aVar4);
            System.currentTimeMillis();
            return;
        }
        if (i6 == 5) {
            a aVar5 = this.f5215a;
            p008b2.a aVar6 = aVar5.f4589C;
            if (aVar6 == null) {
                aVar6 = new p008b2.a(8);
            }
            aVar5.f4601s.a(aVar6);
            System.currentTimeMillis();
            return;
        }
        if (i6 == 3) {
            Object obj = message.obj;
            this.f5215a.f4601s.a(new p008b2.a(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null));
            System.currentTimeMillis();
            return;
        }
        if (i6 == 6) {
            this.f5215a.v(5, null);
            h hVar = this.f5215a.x;
            if (hVar != null) {
                ((g) hVar.f5186a).b(message.arg2);
            }
            this.f5215a.t();
            a.u(this.f5215a, 5, 1, null);
            return;
        }
        if (i6 == 2 && !this.f5215a.isConnected()) {
            p pVar3 = (p) message.obj;
            pVar3.getClass();
            pVar3.c();
            return;
        }
        int i7 = message.what;
        if (i7 != 2 && i7 != 1 && i7 != 7) {
            Log.wtf("GmsClient", j.i(i7, "Don't know how to handle message: "), new Exception());
            return;
        }
        p pVar4 = (p) message.obj;
        synchronized (pVar4) {
            try {
                bool = pVar4.f5206a;
                if (pVar4.f5207b) {
                    Log.w("GmsClient", "Callback proxy " + pVar4.toString() + " being reused. This is not safe.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (bool != null) {
            a aVar7 = pVar4.f5210f;
            int i8 = pVar4.d;
            if (i8 != 0) {
                aVar7.v(1, null);
                Bundle bundle = pVar4.f5209e;
                pVar4.a(new p008b2.a(i8, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null));
            } else if (!pVar4.b()) {
                aVar7.v(1, null);
                pVar4.a(new p008b2.a(8, null));
            }
        }
        synchronized (pVar4) {
            pVar4.f5207b = true;
        }
        pVar4.c();
    }
}

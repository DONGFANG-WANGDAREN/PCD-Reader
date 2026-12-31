package X;

import U.C0088m;
import U.C0089n;
import android.os.Handler;
import android.os.Message;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements Handler.Callback {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f2771k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f2772l;

    public /* synthetic */ j(int i4, Object obj) {
        this.f2771k = i4;
        this.f2772l = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        switch (this.f2771k) {
            case 0:
                n nVar = (n) this.f2772l;
                l lVar = nVar.f2778c;
                lVar.getClass();
                for (m mVar : nVar.d) {
                    if (!mVar.d && mVar.f2775c) {
                        C0089n c0089nB = mVar.f2774b.b();
                        mVar.f2774b = new C0088m();
                        mVar.f2775c = false;
                        lVar.a(mVar.f2773a, c0089nB);
                    }
                    D d = nVar.f2777b;
                    d.getClass();
                    if (d.f2726a.hasMessages(1)) {
                        return true;
                    }
                }
                return true;
            default:
                z zVar = (z) this.f2772l;
                zVar.getClass();
                int i4 = message.what;
                if (i4 == 1) {
                    zVar.g.a();
                    return true;
                }
                if (i4 == 2) {
                    zVar.f2832h.a();
                    return true;
                }
                if (i4 == 3) {
                    zVar.f2833i.a();
                    return true;
                }
                if (i4 != 4) {
                    return false;
                }
                zVar.f2834j.a();
                return true;
        }
    }
}

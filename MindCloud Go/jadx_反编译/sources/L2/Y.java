package L2;

import com.mindcloudgo.go.MainActivity;
import io.sentry.SentryLockReason;
import p042k.W0;

/* JADX INFO: loaded from: classes.dex */
public final class Y implements h3.h {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f1030k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ MainActivity f1031l;

    public /* synthetic */ Y(MainActivity mainActivity, int i4) {
        this.f1030k = i4;
        this.f1031l = mainActivity;
    }

    @Override // h3.h
    public final void onCancel() {
        switch (this.f1030k) {
            case 0:
                this.f1031l.f4644V = null;
                break;
            case 1:
                this.f1031l.f4645W = null;
                break;
            case 2:
                this.f1031l.f4646X = null;
                break;
            case 3:
                this.f1031l.f4647Y = null;
                break;
            case 4:
                this.f1031l.f4648Z = null;
                break;
            case M.j.STRING_FIELD_NUMBER /* 5 */:
                this.f1031l.f4649a0 = null;
                break;
            case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                this.f1031l.f4650b0 = null;
                break;
            case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                this.f1031l.f4651c0 = null;
                break;
            case 8:
                this.f1031l.f4652d0 = null;
                break;
            case 9:
                this.f1031l.f4653e0 = null;
                break;
            case 10:
                this.f1031l.f4654f0 = null;
                break;
            case 11:
                this.f1031l.f4655g0 = null;
                break;
            case 12:
                this.f1031l.f4656h0 = null;
                break;
            case 13:
                W0 w4 = this.f1031l.f4635M;
                if (w4 != null) {
                    w4.f7008q = null;
                }
                break;
            case 14:
                this.f1031l.f4642T = null;
                break;
            case SentryLockReason.ANY /* 15 */:
                this.f1031l.getClass();
                break;
            case 16:
                this.f1031l.getClass();
                break;
            case 17:
                this.f1031l.getClass();
                break;
            default:
                this.f1031l.f4643U = null;
                break;
        }
    }

    @Override // h3.h
    public final void s(Object obj, h3.g gVar) {
        switch (this.f1030k) {
            case 0:
                this.f1031l.f4644V = gVar;
                break;
            case 1:
                this.f1031l.f4645W = gVar;
                break;
            case 2:
                this.f1031l.f4646X = gVar;
                break;
            case 3:
                this.f1031l.f4647Y = gVar;
                break;
            case 4:
                this.f1031l.f4648Z = gVar;
                break;
            case M.j.STRING_FIELD_NUMBER /* 5 */:
                this.f1031l.f4649a0 = gVar;
                break;
            case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                this.f1031l.f4650b0 = gVar;
                break;
            case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                this.f1031l.f4651c0 = gVar;
                break;
            case 8:
                this.f1031l.f4652d0 = gVar;
                break;
            case 9:
                this.f1031l.f4653e0 = gVar;
                break;
            case 10:
                this.f1031l.f4654f0 = gVar;
                break;
            case 11:
                this.f1031l.f4655g0 = gVar;
                break;
            case 12:
                this.f1031l.f4656h0 = gVar;
                break;
            case 13:
                W0 w4 = this.f1031l.f4635M;
                if (w4 != null) {
                    w4.f7008q = gVar;
                }
                break;
            case 14:
                this.f1031l.f4642T = gVar;
                break;
            case SentryLockReason.ANY /* 15 */:
                this.f1031l.getClass();
                break;
            case 16:
                this.f1031l.getClass();
                break;
            case 17:
                this.f1031l.getClass();
                break;
            default:
                this.f1031l.f4643U = gVar;
                break;
        }
    }
}

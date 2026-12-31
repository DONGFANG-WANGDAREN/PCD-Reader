package I;

import W2.n;
import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;
import p042k.D0;

/* JADX INFO: loaded from: classes.dex */
public final class a extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f549a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f550b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(n nVar, Handler handler) {
        super(handler);
        this.f550b = nVar;
    }

    @Override // android.database.ContentObserver
    public final boolean deliverSelfNotifications() {
        switch (this.f549a) {
        }
        return true;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z4) {
        Cursor cursor;
        switch (this.f549a) {
            case 0:
                D0 d5 = (D0) this.f550b;
                if (d5.f554l && (cursor = d5.f555m) != null && !cursor.isClosed()) {
                    d5.f553k = d5.f555m.requery();
                    break;
                }
                break;
            default:
                super.onChange(z4);
                n nVar = (n) this.f550b;
                if (nVar.f2651q != null) {
                    nVar.c();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(D0 d5) {
        super(new Handler());
        this.f550b = d5;
    }
}

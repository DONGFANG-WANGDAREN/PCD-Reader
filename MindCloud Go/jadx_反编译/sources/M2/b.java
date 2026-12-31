package M2;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes.dex */
public final class b extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f1212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f1213b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, Looper looper, boolean z4) {
        super(looper);
        this.f1213b = cVar;
        this.f1212a = z4;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        this.f1213b.f1222s.c(Boolean.valueOf(this.f1212a));
    }
}

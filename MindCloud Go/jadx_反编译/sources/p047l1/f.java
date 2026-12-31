package p047l1;

import android.content.Context;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f7303k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Context f7304l;

    public /* synthetic */ f(Context context, int i4) {
        this.f7303k = i4;
        this.f7304l = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f7303k) {
            case 0:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new f(this.f7304l, 1));
                break;
            default:
                d.t(this.f7304l, new b(0), d.f7294a, false);
                break;
        }
    }
}

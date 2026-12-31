package X;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final B f2723a = new B();

    public final D a(Looper looper, Handler.Callback callback) {
        return new D(new Handler(looper, callback));
    }
}

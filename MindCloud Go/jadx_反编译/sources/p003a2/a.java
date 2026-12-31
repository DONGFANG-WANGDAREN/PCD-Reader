package p003a2;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ReentrantLock f3371c = new ReentrantLock();
    public static a d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ReentrantLock f3372a = new ReentrantLock();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SharedPreferences f3373b;

    public a(Context context) {
        this.f3373b = context.getSharedPreferences("com.google.android.gms.signin", 0);
    }

    public final String a(String str) {
        ReentrantLock reentrantLock = this.f3372a;
        reentrantLock.lock();
        try {
            return this.f3373b.getString(str, null);
        } finally {
            reentrantLock.unlock();
        }
    }
}

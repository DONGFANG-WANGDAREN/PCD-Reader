package p017d2;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import p008b2.c;

/* JADX INFO: loaded from: classes.dex */
public abstract class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4985a;

    public q(int i4) {
        this.f4985a = i4;
    }

    public static Status g(RemoteException remoteException) {
        return new Status(19, remoteException.getClass().getSimpleName() + ": " + remoteException.getLocalizedMessage(), null, null);
    }

    public abstract boolean a(m mVar);

    public abstract c[] b(m mVar);

    public abstract void c(Status status);

    public abstract void d(Exception exc);

    public abstract void e(m mVar);

    public abstract void f(j jVar, boolean z4);
}

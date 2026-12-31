package L2;

import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g0 implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f1083k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ long f1084l;

    public /* synthetic */ g0(long j4, int i4) {
        this.f1083k = i4;
        this.f1084l = j4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1083k) {
            case 0:
                long j4 = this.f1084l;
                ReentrantReadWriteLock.ReadLock lock = i0.d.readLock();
                lock.lock();
                try {
                    if (j4 == i0.y) {
                        i0 i0Var = i0.f1096a;
                        if (i0.c()) {
                            i0.b("", "");
                        }
                        break;
                    }
                    return;
                } finally {
                    lock.unlock();
                }
            default:
                long j5 = this.f1084l;
                i0 i0Var2 = i0.f1096a;
                synchronized (i0Var2) {
                    if (j5 == i0.y && K3.i.a(i0.f1101h, "starting") && !i0.f1111s) {
                        i0.f1115z = true;
                        i0Var2.h("");
                        i0.f1103j = "初始化超时，正在清理连接，请稍候";
                    }
                    break;
                }
                return;
        }
    }
}

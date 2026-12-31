package p001a0;

import J3.a;

/* JADX INFO: loaded from: classes.dex */
public final class h extends Thread {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f3332k = 1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f3333l;

    public h(a aVar) {
        this.f3333l = aVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        switch (this.f3332k) {
            case 0:
                do {
                    try {
                    } catch (InterruptedException e5) {
                        throw new IllegalStateException(e5);
                    }
                    break;
                } while (((i) this.f3333l).j());
                return;
            default:
                ((a) this.f3333l).invoke();
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar) {
        super("ExoPlayer:SimpleDecoder");
        this.f3333l = iVar;
    }
}

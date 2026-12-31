package p043k0;

import android.os.HandlerThread;
import io.flutter.plugin.platform.f;
import p087u2.m;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements m {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f7131k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f7132l;

    public /* synthetic */ b(int i4, int i5) {
        this.f7131k = i5;
        this.f7132l = i4;
    }

    @Override // p087u2.m
    public final Object get() {
        switch (this.f7131k) {
            case 0:
                return new HandlerThread(f.b(this.f7132l, "ExoPlayer:MediaCodecAsyncAdapter:"));
            default:
                return new HandlerThread(f.b(this.f7132l, "ExoPlayer:MediaCodecQueueingThread:"));
        }
    }
}

package p043k0;

import android.media.MediaCodec;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import p098x0.j;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements MediaCodec.OnFrameRenderedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f7130b;

    public /* synthetic */ a(k kVar, j jVar, int i4) {
        this.f7129a = i4;
        this.f7130b = jVar;
    }

    @Override // android.media.MediaCodec.OnFrameRenderedListener
    public final void onFrameRendered(MediaCodec mediaCodec, long j4, long j5) {
        switch (this.f7129a) {
            case 0:
                j jVar = this.f7130b;
                Handler handler = jVar.f9124k;
                if (Build.VERSION.SDK_INT >= 30) {
                    jVar.a(j4);
                } else {
                    handler.sendMessageAtFrontOfQueue(Message.obtain(handler, 0, (int) (j4 >> 32), (int) j4));
                }
                break;
            default:
                j jVar2 = this.f7130b;
                Handler handler2 = jVar2.f9124k;
                if (Build.VERSION.SDK_INT >= 30) {
                    jVar2.a(j4);
                } else {
                    handler2.sendMessageAtFrontOfQueue(Message.obtain(handler2, 0, (int) (j4 >> 32), (int) j4));
                }
                break;
        }
    }
}

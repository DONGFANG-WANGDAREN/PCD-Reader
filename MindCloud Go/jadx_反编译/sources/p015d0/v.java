package p015d0;

import C1.i;
import android.media.AudioTrack;
import android.media.AudioTrack$StreamEventCallback;
import p011c0.d;

/* JADX INFO: loaded from: classes.dex */
public final class v extends AudioTrack$StreamEventCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f4885a;

    public v(i iVar) {
        this.f4885a = iVar;
    }

    public final void onDataRequest(AudioTrack audioTrack, int i4) {
        ((w) this.f4885a.n).f4895i.e(-1, new d(10));
    }

    public final void onPresentationEnded(AudioTrack audioTrack) {
        ((w) this.f4885a.n).f4895i.e(-1, new d(11));
    }

    public final void onTearDown(AudioTrack audioTrack) {
        ((w) this.f4885a.n).f4895i.e(-1, new d(10));
    }
}

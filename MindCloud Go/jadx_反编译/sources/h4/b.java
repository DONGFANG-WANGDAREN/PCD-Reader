package h4;

import K3.i;
import android.media.MediaPlayer;
import g4.k;

/* JADX INFO: loaded from: classes.dex */
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f5989a;

    public b(byte[] bArr) {
        this.f5989a = new a(bArr);
    }

    @Override // h4.c
    public final void a(MediaPlayer mediaPlayer) {
        i.e(mediaPlayer, "mediaPlayer");
        mediaPlayer.setDataSource(this.f5989a);
    }

    @Override // h4.c
    public final void b(k kVar) {
        throw new IllegalStateException("Bytes sources are not supported on LOW_LATENCY mode yet.");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && i.a(this.f5989a, ((b) obj).f5989a);
    }

    public final int hashCode() {
        return this.f5989a.hashCode();
    }

    public final String toString() {
        return "BytesSource(dataSource=" + this.f5989a + ')';
    }
}

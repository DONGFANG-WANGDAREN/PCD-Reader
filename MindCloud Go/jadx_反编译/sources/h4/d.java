package h4;

import K3.i;
import android.media.MediaPlayer;
import g4.k;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class d implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f5991b;

    public d(String str, boolean z4) {
        this.f5990a = str;
        this.f5991b = z4;
    }

    @Override // h4.c
    public final void a(MediaPlayer mediaPlayer) throws IOException {
        i.e(mediaPlayer, "mediaPlayer");
        mediaPlayer.setDataSource(this.f5990a);
    }

    @Override // h4.c
    public final void b(k kVar) throws Throwable {
        kVar.release();
        kVar.b(this);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return i.a(this.f5990a, dVar.f5990a) && this.f5991b == dVar.f5991b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f5991b) + (this.f5990a.hashCode() * 31);
    }

    public final String toString() {
        return "UrlSource(url=" + this.f5990a + ", isLocal=" + this.f5991b + ')';
    }
}

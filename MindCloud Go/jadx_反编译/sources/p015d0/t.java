package p015d0;

import android.media.AudioTrack;
import p004a3.b;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f4877a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4878b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f4879c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f4880e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f4881f;
    public long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f4882h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f4883i;

    public t(AudioTrack audioTrack, b bVar) {
        this.f4877a = new s(audioTrack);
        this.f4878b = audioTrack.getSampleRate();
        this.f4879c = bVar;
        a(0);
    }

    public final void a(int i4) {
        this.d = i4;
        if (i4 == 0) {
            this.g = 0L;
            this.f4882h = -1L;
            this.f4883i = -9223372036854775807L;
            this.f4880e = System.nanoTime() / 1000;
            this.f4881f = 10000L;
            return;
        }
        if (i4 == 1) {
            this.f4881f = 10000L;
            return;
        }
        if (i4 == 2 || i4 == 3) {
            this.f4881f = 10000000L;
        } else {
            if (i4 != 4) {
                throw new IllegalStateException();
            }
            this.f4881f = 500000L;
        }
    }
}

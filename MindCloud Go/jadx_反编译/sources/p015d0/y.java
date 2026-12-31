package p015d0;

import X.B;
import X.G;
import X2.k;
import android.media.AudioTrack;
import android.os.Build;
import android.os.SystemClock;
import java.lang.reflect.Method;
import java.math.RoundingMode;
import p004a3.b;

/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public boolean f4911A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public long f4912B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f4913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B f4914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long[] f4915c;
    public final AudioTrack d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4916e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f4917f;
    public final boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final t f4918h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f4919i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f4920j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f4921k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f4922l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Method f4923m;
    public long n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f4924o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f4925p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f4926q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f4927r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f4928s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f4929t;
    public long u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f4930v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f4931w;
    public long x;
    public long y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f4932z;

    public y(b bVar, B b5, AudioTrack audioTrack, int i4, int i5, int i6) {
        this.f4913a = bVar;
        this.f4914b = b5;
        this.d = audioTrack;
        try {
            this.f4923m = AudioTrack.class.getMethod("getLatency", null);
        } catch (NoSuchMethodException unused) {
        }
        this.f4915c = new long[10];
        this.f4932z = -9223372036854775807L;
        this.y = -9223372036854775807L;
        this.f4918h = new t(audioTrack, bVar);
        int sampleRate = audioTrack.getSampleRate();
        this.f4916e = sampleRate;
        boolean zH = G.H(i4);
        this.g = zH;
        this.f4917f = zH ? G.S(i6 / i5, sampleRate) : -9223372036854775807L;
        this.f4926q = 0L;
        this.f4927r = 0L;
        this.f4911A = false;
        this.f4912B = 0L;
        this.u = -9223372036854775807L;
        this.f4930v = -9223372036854775807L;
        this.f4924o = 0L;
        this.n = 0L;
        this.f4919i = 1.0f;
        this.f4920j = -9223372036854775807L;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0064  */
    /* JADX WARN: Code duplicated, block: B:27:0x0068  */
    /* JADX WARN: Code duplicated, block: B:28:0x0071  */
    public final long a() {
        long j4;
        if (this.u != -9223372036854775807L) {
            return Math.min(this.x, c());
        }
        this.f4914b.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - this.f4925p >= 5) {
            AudioTrack audioTrack = this.d;
            int playState = audioTrack.getPlayState();
            if (playState != 1) {
                long playbackHeadPosition = ((long) audioTrack.getPlaybackHeadPosition()) & 4294967295L;
                if (Build.VERSION.SDK_INT > 29) {
                    j4 = this.f4926q;
                    if (j4 > playbackHeadPosition) {
                        if (this.f4911A) {
                            this.f4912B += j4;
                            this.f4911A = false;
                        } else {
                            this.f4927r++;
                        }
                    }
                    this.f4926q = playbackHeadPosition;
                } else if (playbackHeadPosition != 0 || this.f4926q <= 0 || playState != 3) {
                    this.f4930v = -9223372036854775807L;
                    j4 = this.f4926q;
                    if (j4 > playbackHeadPosition) {
                        if (this.f4911A) {
                            this.f4912B += j4;
                            this.f4911A = false;
                        } else {
                            this.f4927r++;
                        }
                    }
                    this.f4926q = playbackHeadPosition;
                } else if (this.f4930v == -9223372036854775807L) {
                    this.f4930v = jElapsedRealtime;
                }
            }
            this.f4925p = jElapsedRealtime;
        }
        return this.f4926q + this.f4912B + (this.f4927r << 32);
    }

    public final long b(long j4) {
        long jZ;
        int i4 = this.f4929t;
        int i5 = this.f4916e;
        if (i4 == 0) {
            jZ = this.u != -9223372036854775807L ? G.S(c(), i5) : G.S(a(), i5);
        } else {
            jZ = G.z(j4 + this.f4921k, this.f4919i);
        }
        long jMax = Math.max(0L, jZ - this.n);
        return this.u != -9223372036854775807L ? Math.min(G.S(this.x, i5), jMax) : jMax;
    }

    public final long c() {
        if (this.d.getPlayState() == 2) {
            return this.f4931w;
        }
        this.f4914b.getClass();
        return this.f4931w + G.U(G.z(G.M(SystemClock.elapsedRealtime()) - this.u, this.f4919i), this.f4916e, 1000000L, RoundingMode.UP);
    }

    public final void d(long j4) {
        long j5 = this.f4920j;
        if (j5 == -9223372036854775807L || j4 < j5) {
            return;
        }
        long jC = G.C(j4 - j5, this.f4919i);
        this.f4914b.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis() - G.Z(jC);
        this.f4920j = -9223372036854775807L;
        ((w) this.f4913a.f3376l).f4895i.e(-1, new k(jCurrentTimeMillis));
    }
}

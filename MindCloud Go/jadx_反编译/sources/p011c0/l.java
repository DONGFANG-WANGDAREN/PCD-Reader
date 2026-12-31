package p011c0;

import E.AbstractC0003d;
import G2.b;
import U.C0091p;
import U.C0098x;
import U.I;
import U.Q;
import U.S;
import U.T;
import X.AbstractC0126a;
import X.G;
import android.content.Context;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackSession;
import android.media.metrics.TrackChangeEvent;
import android.os.SystemClock;
import android.util.Pair;
import java.util.HashMap;
import java.util.concurrent.Executor;
import p072r0.B;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public int f4444A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f4445B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f4446a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f4448c;
    public final PlaybackSession d;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f4453j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public PlaybackMetrics.Builder f4454k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f4455l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public I f4457o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public k f4458p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public k f4459q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public k f4460r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public C0091p f4461s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public C0091p f4462t;
    public C0091p u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f4463v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f4464w;
    public boolean x;
    public int y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f4465z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f4447b = AbstractC0126a.g();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final S f4450f = new S();
    public final Q g = new Q();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashMap f4452i = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap f4451h = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f4449e = SystemClock.elapsedRealtime();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f4456m = 0;
    public int n = 0;

    public l(Context context, PlaybackSession playbackSession) {
        this.f4446a = context.getApplicationContext();
        this.d = playbackSession;
        h hVar = new h();
        this.f4448c = hVar;
        hVar.d = this;
    }

    public final boolean a(k kVar) {
        String str;
        if (kVar == null) {
            return false;
        }
        String str2 = (String) kVar.f4443m;
        h hVar = this.f4448c;
        synchronized (hVar) {
            str = hVar.f4440f;
        }
        return str2.equals(str);
    }

    public final void b() {
        PlaybackMetrics.Builder builder = this.f4454k;
        if (builder != null && this.f4445B) {
            builder.setAudioUnderrunCount(this.f4444A);
            this.f4454k.setVideoFramesDropped(this.y);
            this.f4454k.setVideoFramesPlayed(this.f4465z);
            Long l3 = (Long) this.f4451h.get(this.f4453j);
            this.f4454k.setNetworkTransferDurationMillis(l3 == null ? 0L : l3.longValue());
            Long l4 = (Long) this.f4452i.get(this.f4453j);
            this.f4454k.setNetworkBytesRead(l4 == null ? 0L : l4.longValue());
            this.f4454k.setStreamSource((l4 == null || l4.longValue() <= 0) ? 0 : 1);
            this.f4447b.execute(new b(20, this, this.f4454k.build()));
        }
        this.f4454k = null;
        this.f4453j = null;
        this.f4444A = 0;
        this.y = 0;
        this.f4465z = 0;
        this.f4461s = null;
        this.f4462t = null;
        this.u = null;
        this.f4445B = false;
    }

    public final void c(T t4, B b5) {
        int iB;
        PlaybackMetrics.Builder builder = this.f4454k;
        if (b5 == null || (iB = t4.b(b5.f8058a)) == -1) {
            return;
        }
        Q q4 = this.g;
        int i4 = 0;
        t4.f(iB, q4, false);
        int i5 = q4.f2098c;
        S s4 = this.f4450f;
        t4.n(i5, s4);
        C0098x c0098x = s4.f2105c.f2026b;
        if (c0098x != null) {
            int iF = G.F(c0098x.f2288a, c0098x.f2289b);
            if (iF == 0) {
                i4 = 3;
            } else if (iF != 1) {
                i4 = iF != 2 ? 1 : 4;
            } else {
                i4 = 5;
            }
        }
        builder.setStreamType(i4);
        if (s4.f2113m != -9223372036854775807L && !s4.f2111k && !s4.f2109i && !s4.a()) {
            builder.setMediaDurationMillis(G.Z(s4.f2113m));
        }
        builder.setPlaybackType(s4.a() ? 2 : 1);
        this.f4445B = true;
    }

    public final void d(a aVar, String str) {
        B b5 = aVar.d;
        if ((b5 == null || !b5.b()) && str.equals(this.f4453j)) {
            b();
        }
        this.f4451h.remove(str);
        this.f4452i.remove(str);
    }

    public final void e(int i4, long j4, C0091p c0091p, int i5) {
        int i6;
        TrackChangeEvent.Builder timeSinceCreatedMillis = AbstractC0003d.e(i4).setTimeSinceCreatedMillis(j4 - this.f4449e);
        if (c0091p != null) {
            timeSinceCreatedMillis.setTrackState(1);
            if (i5 != 1) {
                i6 = 3;
                if (i5 != 2) {
                    i6 = i5 != 3 ? 1 : 4;
                }
            } else {
                i6 = 2;
            }
            timeSinceCreatedMillis.setTrackChangeReason(i6);
            String str = c0091p.f2265m;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = c0091p.n;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = c0091p.f2263k;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i7 = c0091p.f2262j;
            if (i7 != -1) {
                timeSinceCreatedMillis.setBitrate(i7);
            }
            int i8 = c0091p.u;
            if (i8 != -1) {
                timeSinceCreatedMillis.setWidth(i8);
            }
            int i9 = c0091p.f2272v;
            if (i9 != -1) {
                timeSinceCreatedMillis.setHeight(i9);
            }
            int i10 = c0091p.f2245F;
            if (i10 != -1) {
                timeSinceCreatedMillis.setChannelCount(i10);
            }
            int i11 = c0091p.f2246G;
            if (i11 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i11);
            }
            String str4 = c0091p.d;
            if (str4 != null) {
                String str5 = G.f2730a;
                String[] strArrSplit = str4.split("-", -1);
                Pair pairCreate = Pair.create(strArrSplit[0], strArrSplit.length >= 2 ? strArrSplit[1] : null);
                timeSinceCreatedMillis.setLanguage((String) pairCreate.first);
                Object obj = pairCreate.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f3 = c0091p.y;
            if (f3 != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f3);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.f4445B = true;
        this.f4447b.execute(new b(17, this, timeSinceCreatedMillis.build()));
    }
}

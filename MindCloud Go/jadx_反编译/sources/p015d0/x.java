package p015d0;

import T2.d;
import U.C0079d;
import U.C0091p;
import U.G;
import V.i;
import X.B;
import X.n;
import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import java.math.RoundingMode;
import java.util.Objects;
import p000a.a;
import p004a3.b;
import p095w1.g;
import p104z0.AbstractC0392b;

/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f4903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final H f4904b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f4905c;
    public final b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public n f4906e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public B f4907f;
    public C0192b g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C0194d f4908h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Looper f4909i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Context f4910j;

    public x(B2.b bVar) {
        Context context = (Context) bVar.n;
        this.f4903a = context;
        d dVar = (d) bVar.f162l;
        dVar.getClass();
        this.f4905c = dVar;
        this.f4904b = (H) bVar.f163m;
        this.g = (C0192b) bVar.f164o;
        this.d = context == null ? null : new b(5, this);
        this.f4907f = B.f2723a;
    }

    public final w a(C0203m c0203m) throws C0201k {
        Context context;
        Context context2;
        try {
            int i4 = c0203m.f4859h;
            int i5 = c0203m.f4860i;
            if (i5 == -1 || (context2 = this.f4903a) == null || Build.VERSION.SDK_INT < 34) {
                context = null;
            } else {
                Context context3 = this.f4910j;
                if (context3 == null || context3.getDeviceId() != i5) {
                    this.f4910j = context2.createDeviceContext(i5);
                }
                context = this.f4910j;
                i4 = 0;
            }
            AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes(c0203m.d ? new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build() : c0203m.g.a()).setAudioFormat(new AudioFormat.Builder().setSampleRate(c0203m.f4855b).setChannelMask(c0203m.f4856c).setEncoding(c0203m.f4854a).build()).setTransferMode(1).setBufferSizeInBytes(c0203m.f4858f).setSessionId(i4);
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 29) {
                sessionId.setOffloadedPlayback(c0203m.f4857e);
            }
            if (i6 >= 34 && context != null) {
                sessionId.setContext(context);
            }
            AudioTrack audioTrackBuild = sessionId.build();
            if (audioTrackBuild.getState() == 1) {
                return new w(audioTrackBuild, c0203m, this.d, this.f4907f);
            }
            try {
                audioTrackBuild.release();
            } catch (Exception unused) {
            }
            throw new C0201k();
        } catch (IllegalArgumentException e5) {
            e = e5;
            throw new C0201k(e);
        } catch (UnsupportedOperationException e6) {
            e = e6;
            throw new C0201k(e);
        }
    }

    public final C0200j b(C0198h c0198h) {
        e(c0198h);
        C0091p c0091p = c0198h.f4833a;
        C0079d c0079d = c0198h.f4834b;
        C0195e c0195eK = this.f4905c.k(c0091p, c0079d);
        C0199i c0199i = new C0199i();
        String str = c0091p.n;
        int i4 = c0091p.f2247H;
        int i5 = 0;
        if (!Objects.equals(str, "audio/raw") ? this.g.d(c0091p, c0079d) != null : i4 == 2) {
            i5 = 2;
        }
        c0199i.d = i5;
        c0199i.f4839a = c0195eK.f4828a;
        c0199i.f4840b = c0195eK.f4829b;
        c0199i.f4841c = c0195eK.f4830c;
        return c0199i.a();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x008b  */
    /* JADX WARN: Code duplicated, block: B:23:0x0090  */
    /* JADX WARN: Code duplicated, block: B:25:0x0097  */
    /* JADX WARN: Code duplicated, block: B:26:0x0099  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:46:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:49:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:50:0x00df  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:56:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:58:0x0101  */
    /* JADX WARN: Code duplicated, block: B:59:0x0104  */
    /* JADX WARN: Code duplicated, block: B:61:0x0118  */
    /* JADX WARN: Code duplicated, block: B:65:0x016f  */
    /* JADX WARN: Code duplicated, block: B:66:0x0171  */
    public final C0203m c(C0198h c0198h) throws C0197g {
        int iIntValue;
        char c5;
        int iS;
        boolean z4;
        boolean z5;
        int i4;
        int iMax;
        int minBufferSize;
        boolean z6;
        double d;
        boolean z7;
        int iJ;
        int iM;
        boolean z8;
        int i5;
        int iM2;
        boolean z9;
        boolean z10;
        boolean z11;
        C0091p c0091p = c0198h.f4833a;
        boolean z12 = c0198h.d;
        C0079d c0079d = c0198h.f4834b;
        e(c0198h);
        String str = c0091p.n;
        int i6 = c0091p.f2246G;
        int iIntValue2 = c0091p.f2247H;
        int i7 = c0091p.f2245F;
        if (!Objects.equals(str, "audio/raw")) {
            C0195e c0195eK = z12 ? this.f4905c.k(c0091p, c0079d) : C0195e.d;
            if (z12 && c0195eK.f4828a) {
                str.getClass();
                int iC = G.c(str, c0091p.f2263k);
                int iR = X.G.r(i7);
                boolean z13 = c0195eK.f4829b;
                iIntValue2 = iC;
                iIntValue = iR;
                z4 = z13;
                iS = -1;
                c5 = 1;
                z5 = true;
            } else {
                Pair pairD = this.g.d(c0091p, c0079d);
                if (pairD == null) {
                    String str2 = "Unable to configure passthrough for: " + c0091p;
                    str2.getClass();
                    throw new C0197g(str2);
                }
                iIntValue2 = ((Integer) pairD.first).intValue();
                iIntValue = ((Integer) pairD.second).intValue();
                c5 = 2;
                iS = -1;
                z4 = false;
            }
            i4 = c0091p.f2262j;
            if (Objects.equals(str, "audio/vnd.dts.hd;profile=lbr") && i4 == -1) {
                i4 = 768000;
            }
            iMax = c0198h.f4838h;
            if (iMax != -1) {
                z7 = true;
                c5 = c5;
            } else {
                minBufferSize = AudioTrack.getMinBufferSize(i6, iIntValue, iIntValue2);
                if (minBufferSize != -2) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                a.u(z6);
                if (iS == -1) {
                    iS = 1;
                }
                if (z5) {
                    d = 8.0d;
                } else {
                    d = 1.0d;
                }
                this.f4904b.getClass();
                if (c5 != 0) {
                    z7 = true;
                    long j4 = i6;
                    long j5 = iS;
                    iJ = X.G.j(minBufferSize * 4, g.c(((((long) 250000) * j4) * j5) / 1000000), g.c(((((long) 750000) * j4) * j5) / 1000000));
                } else if (c5 != 1) {
                    z7 = true;
                    iM = AbstractC0392b.m(iIntValue2);
                    if (iM != -2147483647) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    a.u(z8);
                    iJ = g.c((((long) 50000000) * ((long) iM)) / 1000000);
                } else {
                    if (c5 == 2) {
                        throw new IllegalArgumentException();
                    }
                    z7 = true;
                    if (iIntValue2 == 5) {
                        i5 = 500000;
                    } else if (iIntValue2 == 8) {
                        i5 = 1000000;
                    } else {
                        i5 = 250000;
                    }
                    if (i4 != -1) {
                        RoundingMode roundingMode = RoundingMode.CEILING;
                        iM2 = g.g(i4, 8);
                    } else {
                        iM2 = AbstractC0392b.m(iIntValue2);
                        if (iM2 != -2147483647) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        a.u(z9);
                    }
                    iJ = g.c((((long) i5) * ((long) iM2)) / 1000000);
                }
                iMax = (((Math.max(minBufferSize, (int) (((double) iJ) * d)) + iS) - 1) / iS) * iS;
            }
            C0202l c0202l = new C0202l();
            C0079d c0079d2 = C0079d.f2176c;
            c0202l.f4851i = -1;
            c0202l.f4846b = i6;
            c0202l.f4847c = iIntValue;
            c0202l.f4845a = iIntValue2;
            c0202l.f4849f = iMax;
            c0202l.f4850h = c0198h.f4836e;
            c0202l.g = c0079d;
            z10 = z7;
            if (c5 == z10) {
                z11 = z10;
            } else {
                z11 = false;
            }
            c0202l.f4848e = z11;
            c0202l.d = c0198h.g;
            c0202l.f4852j = z5;
            c0202l.f4853k = z4;
            c0202l.f4851i = c0198h.f4837f;
            return new C0203m(c0202l);
        }
        a.i(X.G.H(iIntValue2));
        iIntValue = X.G.r(i7);
        iS = X.G.s(iIntValue2) * i7;
        z4 = false;
        c5 = 0;
        z5 = false;
        i4 = c0091p.f2262j;
        if (Objects.equals(str, "audio/vnd.dts.hd;profile=lbr")) {
            i4 = 768000;
        }
        iMax = c0198h.f4838h;
        if (iMax != -1) {
            z7 = true;
            c5 = c5;
        } else {
            minBufferSize = AudioTrack.getMinBufferSize(i6, iIntValue, iIntValue2);
            if (minBufferSize != -2) {
                z6 = true;
            } else {
                z6 = false;
            }
            a.u(z6);
            if (iS == -1) {
                iS = 1;
            }
            if (z5) {
                d = 8.0d;
            } else {
                d = 1.0d;
            }
            this.f4904b.getClass();
            if (c5 != 0) {
                z7 = true;
                long j6 = i6;
                long j7 = iS;
                iJ = X.G.j(minBufferSize * 4, g.c(((((long) 250000) * j6) * j7) / 1000000), g.c(((((long) 750000) * j6) * j7) / 1000000));
            } else if (c5 != 1) {
                z7 = true;
                iM = AbstractC0392b.m(iIntValue2);
                if (iM != -2147483647) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                a.u(z8);
                iJ = g.c((((long) 50000000) * ((long) iM)) / 1000000);
            } else {
                if (c5 == 2) {
                    throw new IllegalArgumentException();
                }
                z7 = true;
                if (iIntValue2 == 5) {
                    i5 = 500000;
                } else if (iIntValue2 == 8) {
                    i5 = 1000000;
                } else {
                    i5 = 250000;
                }
                if (i4 != -1) {
                    RoundingMode roundingMode2 = RoundingMode.CEILING;
                    iM2 = g.g(i4, 8);
                } else {
                    iM2 = AbstractC0392b.m(iIntValue2);
                    if (iM2 != -2147483647) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    a.u(z9);
                }
                iJ = g.c((((long) i5) * ((long) iM2)) / 1000000);
            }
            iMax = (((Math.max(minBufferSize, (int) (((double) iJ) * d)) + iS) - 1) / iS) * iS;
        }
        C0202l c0202l2 = new C0202l();
        C0079d c0079d3 = C0079d.f2176c;
        c0202l2.f4851i = -1;
        c0202l2.f4846b = i6;
        c0202l2.f4847c = iIntValue;
        c0202l2.f4845a = iIntValue2;
        c0202l2.f4849f = iMax;
        c0202l2.f4850h = c0198h.f4836e;
        c0202l2.g = c0079d;
        z10 = z7;
        if (c5 == z10) {
            z11 = z10;
        } else {
            z11 = false;
        }
        c0202l2.f4848e = z11;
        c0202l2.d = c0198h.g;
        c0202l2.f4852j = z5;
        c0202l2.f4853k = z4;
        c0202l2.f4851i = c0198h.f4837f;
        return new C0203m(c0202l2);
    }

    public final void d() {
        n nVar = this.f4906e;
        if (nVar != null) {
            nVar.d();
        }
        C0194d c0194d = this.f4908h;
        if (c0194d != null) {
            Context context = c0194d.f4820a;
            if (c0194d.f4827j) {
                c0194d.g = null;
                i.j(context).unregisterAudioDeviceCallback(c0194d.d);
                context.unregisterReceiver(c0194d.f4823e);
                C0193c c0193c = c0194d.f4824f;
                if (c0193c != null) {
                    c0193c.f4817a.unregisterContentObserver(c0193c);
                }
                c0194d.f4827j = false;
            }
        }
    }

    public final void e(C0198h c0198h) {
        Context context;
        C0192b c0192bC;
        AudioDeviceInfo audioDeviceInfo = c0198h.f4835c;
        C0079d c0079d = c0198h.f4834b;
        f();
        C0194d c0194d = this.f4908h;
        if (c0194d == null && (context = this.f4903a) != null) {
            C0194d c0194d2 = new C0194d(context, new E0.a(20, this), c0079d, audioDeviceInfo);
            this.f4908h = c0194d2;
            if (c0194d2.f4827j) {
                c0192bC = c0194d2.g;
                c0192bC.getClass();
            } else {
                c0194d2.f4827j = true;
                C0193c c0193c = c0194d2.f4824f;
                if (c0193c != null) {
                    c0193c.f4817a.registerContentObserver(c0193c.f4818b, false, c0193c);
                }
                Context context2 = c0194d2.f4820a;
                AudioManager audioManagerJ = i.j(context2);
                E2.a aVar = c0194d2.d;
                Handler handler = c0194d2.f4822c;
                audioManagerJ.registerAudioDeviceCallback(aVar, handler);
                c0192bC = C0192b.c(context2, context2.registerReceiver(c0194d2.f4823e, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, handler), c0194d2.f4826i, c0194d2.f4825h);
                c0194d2.g = c0192bC;
            }
            this.g = c0192bC;
        } else if (c0194d != null) {
            if (audioDeviceInfo != null && !audioDeviceInfo.equals(c0194d.f4825h)) {
                c0194d.f4825h = audioDeviceInfo;
                c0194d.a(C0192b.b(c0194d.f4820a, c0194d.f4826i, audioDeviceInfo));
            }
            C0194d c0194d3 = this.f4908h;
            if (!Objects.equals(c0079d, c0194d3.f4826i)) {
                c0194d3.f4826i = c0079d;
                c0194d3.a(C0192b.b(c0194d3.f4820a, c0079d, c0194d3.f4825h));
            }
        }
        this.g.getClass();
    }

    public final void f() {
        if (this.f4903a == null) {
            return;
        }
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.f4909i;
        boolean z4 = looper == null || looper == looperMyLooper;
        String name = looper == null ? "null" : looper.getThread().getName();
        String name2 = looperMyLooper != null ? looperMyLooper.getThread().getName() : "null";
        if (!z4) {
            throw new IllegalStateException(d4.a.A("AudioTrackAudioOutputProvider accessed on multiple threads: %s and %s", name, name2));
        }
        this.f4909i = looperMyLooper;
    }
}

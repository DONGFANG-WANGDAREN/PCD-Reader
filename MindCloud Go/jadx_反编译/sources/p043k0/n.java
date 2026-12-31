package p043k0;

import B0.c;
import U.C0082g;
import U.C0091p;
import U.G;
import X.AbstractC0126a;
import X.AbstractC0129d;
import X.r;
import Y.j;
import Y.q;
import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.os.Build;
import android.util.Pair;
import android.util.Range;
import d4.a;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import p006b0.C0169d;
import p091v2.F;
import p091v2.I;
import p091v2.a0;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7163a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7164b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f7165c;
    public final MediaCodecInfo.CodecCapabilities d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f7166e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f7167f;
    public final boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f7168h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f7169i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f7170j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f7171k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f7172l;

    public n(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9) {
        str.getClass();
        this.f7163a = str;
        this.f7164b = str2;
        this.f7165c = str3;
        this.d = codecCapabilities;
        this.g = z4;
        this.f7166e = z7;
        this.f7167f = z8;
        this.f7168h = z9;
        this.f7169i = G.m(str2);
        this.f7172l = -3.4028235E38f;
        this.f7170j = -1;
        this.f7171k = -1;
    }

    public static boolean a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i4, int i5, double d) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        Point point = new Point(X.G.g(i4, widthAlignment) * widthAlignment, X.G.g(i5, heightAlignment) * heightAlignment);
        int i6 = point.x;
        int i7 = point.y;
        if (d == -1.0d || d < 1.0d) {
            return videoCapabilities.isSizeSupported(i6, i7);
        }
        double dFloor = Math.floor(d);
        if (!videoCapabilities.areSizeAndRateSupported(i6, i7, dFloor)) {
            return false;
        }
        Range<Double> achievableFrameRatesFor = videoCapabilities.getAchievableFrameRatesFor(i6, i7);
        return achievableFrameRatesFor == null || dFloor <= ((Double) achievableFrameRatesFor.getUpper()).doubleValue();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x006f  */
    public static n i(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z4, boolean z5, boolean z6, boolean z7) {
        boolean z8;
        boolean z9 = codecCapabilities != null && codecCapabilities.isFeatureSupported("adaptive-playback");
        if (codecCapabilities != null) {
            codecCapabilities.isFeatureSupported("tunneled-playback");
        }
        boolean z10 = z7 || (codecCapabilities != null && codecCapabilities.isFeatureSupported("secure-playback"));
        if (Build.VERSION.SDK_INT < 35 || codecCapabilities == null || !codecCapabilities.isFeatureSupported("detached-surface")) {
            z8 = false;
        } else {
            String str4 = Build.MANUFACTURER;
            if (str4.equals("Xiaomi") || str4.equals("OPPO") || str4.equals("realme") || str4.equals("motorola") || str4.equals("LENOVO")) {
                z8 = false;
            } else {
                z8 = true;
            }
        }
        return new n(str, str2, str3, codecCapabilities, z4, z5, z6, z9, z10, z8);
    }

    public final C0169d b(C0091p c0091p, C0091p c0091p2) {
        C0091p c0091p3;
        C0091p c0091p4;
        int i4;
        String str = c0091p.n;
        C0082g c0082g = c0091p.f2243D;
        String str2 = c0091p2.n;
        C0082g c0082g2 = c0091p2.f2243D;
        int i5 = !Objects.equals(str, str2) ? 8 : 0;
        if (this.f7169i) {
            if (c0091p.f2274z != c0091p2.f2274z) {
                i5 |= 1024;
            }
            boolean z4 = (c0091p.u == c0091p2.u && c0091p.f2272v == c0091p2.f2272v) ? false : true;
            if (!this.f7166e && z4) {
                i5 |= 512;
            }
            if ((!C0082g.e(c0082g) || !C0082g.e(c0082g2)) && !Objects.equals(c0082g, c0082g2)) {
                i5 |= 2048;
            }
            if (Build.MODEL.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(this.f7163a) && !c0091p.b(c0091p2)) {
                i5 |= 2;
            }
            int i6 = c0091p.f2273w;
            if (i6 != -1 && (i4 = c0091p.x) != -1 && i6 == c0091p2.f2273w && i4 == c0091p2.x && z4) {
                i5 |= 2;
            }
            if (i5 == 0 && Objects.equals(c0091p2.n, "video/dolby-vision")) {
                Pair pairC = AbstractC0129d.c(c0091p);
                Pair pairC2 = AbstractC0129d.c(c0091p2);
                if (pairC == null || pairC2 == null || !((Integer) pairC.first).equals(pairC2.first)) {
                    i5 |= 2;
                }
            }
            if (i5 == 0) {
                return new C0169d(this.f7163a, c0091p, c0091p2, c0091p.b(c0091p2) ? 3 : 2, 0);
            }
            c0091p3 = c0091p;
            c0091p4 = c0091p2;
        } else {
            c0091p3 = c0091p;
            c0091p4 = c0091p2;
            if (c0091p3.f2245F != c0091p4.f2245F) {
                i5 |= 4096;
            }
            if (c0091p3.f2246G != c0091p4.f2246G) {
                i5 |= 8192;
            }
            if (c0091p3.f2247H != c0091p4.f2247H) {
                i5 |= 16384;
            }
            String str3 = this.f7164b;
            if (i5 == 0 && (str3.equals("audio/mp4a-latm") || str3.equals("audio/ac4"))) {
                Pair pairC3 = AbstractC0129d.c(c0091p3);
                Pair pairC4 = AbstractC0129d.c(c0091p4);
                if (pairC3 != null && pairC4 != null) {
                    int iIntValue = ((Integer) pairC3.first).intValue();
                    int iIntValue2 = ((Integer) pairC4.first).intValue();
                    if (iIntValue == 42 && iIntValue2 == 42) {
                        return new C0169d(this.f7163a, c0091p3, c0091p4, 3, 0);
                    }
                    if (str3.equals("audio/ac4") && pairC3.equals(pairC4)) {
                        return new C0169d(this.f7163a, c0091p3, c0091p4, 3, 0);
                    }
                }
            }
            if (i5 == 0 && (str3.equals("audio/eac3-joc") || str3.equals("audio/eac3"))) {
                return new C0169d(this.f7163a, c0091p3, c0091p4, 3, 0);
            }
            if (!c0091p3.b(c0091p4)) {
                i5 |= 32;
            }
            if ("audio/opus".equals(str3)) {
                i5 |= 2;
            }
            if (i5 == 0) {
                return new C0169d(this.f7163a, c0091p3, c0091p4, 1, 0);
            }
        }
        return new C0169d(this.f7163a, c0091p3, c0091p4, 0, i5);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00c0 A[PHI: r2
      0x00c0: PHI (r2v1 android.util.Pair) = (r2v0 android.util.Pair), (r2v0 android.util.Pair), (r2v0 android.util.Pair), (r2v14 android.util.Pair) binds: [B:3:0x000e, B:5:0x0016, B:10:0x002a, B:37:0x00bf] A[DONT_GENERATE, DONT_INLINE]] */
    public final boolean c(Context context, C0091p c0091p, boolean z4) {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        MediaCodecInfo.AudioCapabilities audioCapabilities;
        Pair pair;
        String strB;
        Pair pairC = AbstractC0129d.c(c0091p);
        String str = c0091p.n;
        String str2 = this.f7165c;
        if (str != null && str.equals("video/mv-hevc")) {
            String strN = G.n(str2);
            if (strN.equals("video/mv-hevc")) {
                return true;
            }
            if (strN.equals("video/hevc")) {
                HashMap map = w.f7251a;
                List list = c0091p.f2268q;
                int i4 = 0;
                loop0: while (true) {
                    if (i4 >= list.size()) {
                        pair = null;
                        strB = null;
                        break;
                    }
                    byte[] bArr = (byte[]) list.get(i4);
                    int length = bArr.length;
                    if (length > 3) {
                        boolean[] zArr = new boolean[3];
                        F fI = I.i();
                        int i5 = 0;
                        while (i5 < bArr.length) {
                            int iB = q.b(bArr, i5, bArr.length, zArr);
                            if (iB != bArr.length) {
                                fI.b(Integer.valueOf(iB));
                            }
                            i5 = iB + 3;
                        }
                        a0 a0VarF = fI.f();
                        for (int i6 = 0; i6 < a0VarF.n; i6++) {
                            if (((Integer) a0VarF.get(i6)).intValue() + 3 < length) {
                                r rVar = new r(bArr, ((Integer) a0VarF.get(i6)).intValue() + 3, length);
                                c cVarF = q.f(rVar);
                                if (cVarF.f110a == 33 && cVarF.f111b == 0) {
                                    rVar.t(4);
                                    int i7 = rVar.i(3);
                                    rVar.s();
                                    pair = null;
                                    j jVarG = q.g(rVar, true, i7, null);
                                    strB = AbstractC0129d.b(jVarG.f3032a, jVarG.f3033b, jVarG.f3034c, jVarG.d, jVarG.f3035e, jVarG.f3036f);
                                    break loop0;
                                }
                            }
                        }
                    }
                    i4++;
                }
                if (strB == null) {
                    pairC = pair;
                } else {
                    String strTrim = strB.trim();
                    String str3 = X.G.f2730a;
                    pairC = AbstractC0129d.d(strB, strTrim.split("\\.", -1), c0091p.f2243D);
                }
            }
        }
        if (pairC == null) {
            return true;
        }
        int iIntValue = ((Integer) pairC.first).intValue();
        int iIntValue2 = ((Integer) pairC.second).intValue();
        boolean zEquals = "video/dolby-vision".equals(str);
        String str4 = this.f7164b;
        if (zEquals) {
            str4.getClass();
            switch (str4) {
                case "video/av01":
                case "video/hevc":
                    iIntValue = 2;
                    break;
                case "video/avc":
                    iIntValue = 8;
                    break;
            }
            iIntValue2 = 0;
        }
        if (!this.f7169i && !str4.equals("audio/ac4") && iIntValue != 42) {
            return true;
        }
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
        if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
            codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
        }
        if (str4.equals("audio/ac4") && codecProfileLevelArr.length == 0) {
            int i8 = ((codecCapabilities == null || (audioCapabilities = codecCapabilities.getAudioCapabilities()) == null) ? 2 : audioCapabilities.getMaxInputChannelCount()) > 18 ? 16 : 8;
            codecProfileLevelArr = context.getPackageManager().hasSystemFeature("android.hardware.type.automotive") ? new MediaCodecInfo.CodecProfileLevel[]{w.b(1026, i8)} : new MediaCodecInfo.CodecProfileLevel[]{w.b(257, i8), w.b(513, i8), w.b(514, i8), w.b(1026, i8), w.b(1028, i8)};
        }
        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecProfileLevelArr) {
            if (codecProfileLevel.profile == iIntValue && (codecProfileLevel.level >= iIntValue2 || !z4)) {
                if (!"video/hevc".equals(str4) || 2 != iIntValue) {
                    return true;
                }
                String str5 = Build.DEVICE;
                if (!"sailfish".equals(str5) && !"marlin".equals(str5)) {
                    return true;
                }
            }
        }
        h("codec.profileLevel, " + c0091p.f2263k + ", " + str2);
        return false;
    }

    public final boolean d(C0091p c0091p) {
        return (Objects.equals(c0091p.n, "audio/flac") && c0091p.f2247H == 22 && Build.VERSION.SDK_INT < 34 && this.f7163a.equals("c2.android.flac.decoder")) ? false : true;
    }

    public final boolean e(Context context, C0091p c0091p) {
        int i4;
        int i5;
        String str = c0091p.n;
        String str2 = this.f7164b;
        if ((!str2.equals(str) && !str2.equals(w.c(c0091p))) || !c(context, c0091p, true) || !d(c0091p)) {
            return false;
        }
        if (this.f7169i) {
            int i6 = c0091p.u;
            if (i6 > 0 && (i5 = c0091p.f2272v) > 0) {
                return g(i6, i5, c0091p.y);
            }
        } else {
            int i7 = c0091p.f2246G;
            MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
            if (i7 != -1) {
                if (codecCapabilities == null) {
                    h("sampleRate.caps");
                    return false;
                }
                MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
                if (audioCapabilities == null) {
                    h("sampleRate.aCaps");
                    return false;
                }
                if (!audioCapabilities.isSampleRateSupported(i7)) {
                    h("sampleRate.support, " + i7);
                    return false;
                }
            }
            int i8 = c0091p.f2245F;
            if (i8 != -1) {
                if (codecCapabilities == null) {
                    h("channelCount.caps");
                    return false;
                }
                MediaCodecInfo.AudioCapabilities audioCapabilities2 = codecCapabilities.getAudioCapabilities();
                if (audioCapabilities2 == null) {
                    h("channelCount.aCaps");
                    return false;
                }
                int maxInputChannelCount = audioCapabilities2.getMaxInputChannelCount();
                if (maxInputChannelCount <= 1 && ((Build.VERSION.SDK_INT < 26 || maxInputChannelCount <= 0) && !"audio/mpeg".equals(str2) && !"audio/3gpp".equals(str2) && !"audio/amr-wb".equals(str2) && !"audio/mp4a-latm".equals(str2) && !"audio/vorbis".equals(str2) && !"audio/opus".equals(str2) && !"audio/raw".equals(str2) && !"audio/flac".equals(str2) && !"audio/g711-alaw".equals(str2) && !"audio/g711-mlaw".equals(str2) && !"audio/gsm".equals(str2))) {
                    if ("audio/ac3".equals(str2)) {
                        i4 = 6;
                    } else {
                        i4 = "audio/eac3".equals(str2) ? 16 : 30;
                    }
                    AbstractC0126a.s("MediaCodecInfo", "AssumedMaxChannelAdjustment: " + this.f7163a + ", [" + maxInputChannelCount + " to " + i4 + "]");
                    maxInputChannelCount = i4;
                }
                if (maxInputChannelCount < i8) {
                    h("channelCount.support, " + i8);
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean f(C0091p c0091p) {
        if (this.f7169i) {
            return this.f7166e;
        }
        Pair pairC = AbstractC0129d.c(c0091p);
        return pairC != null && ((Integer) pairC.first).intValue() == 42;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x008d  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00ba  */
    public final boolean g(int i4, int i5, double d) {
        String str;
        char c5;
        Boolean bool;
        List supportedPerformancePoints;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
        if (codecCapabilities == null) {
            h("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            h("sizeAndRate.vCaps");
            return false;
        }
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 29) {
            if (i6 < 29 || (((bool = a.f5014a) != null && bool.booleanValue()) || (supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints()) == null || supportedPerformancePoints.isEmpty())) {
                c5 = 0;
            } else {
                o.k();
                MediaCodecInfo.VideoCapabilities.PerformancePoint performancePointH = o.h(i4, i5, (int) d);
                int i7 = 0;
                while (true) {
                    if (i7 >= supportedPerformancePoints.size()) {
                        c5 = 1;
                        break;
                    }
                    if (o.i(supportedPerformancePoints.get(i7)).covers(performancePointH)) {
                        c5 = 2;
                        break;
                    }
                    i7++;
                }
                if (c5 == 1 && a.f5014a == null) {
                    int I4 = i6 >= 35 ? 2 : p000a.a.I(false);
                    int I5 = p000a.a.I(true);
                    boolean z4 = I4 == 0 || (I5 != 0 ? !(I4 == 2 && I5 == 2) : I4 != 2);
                    a.f5014a = Boolean.valueOf(z4);
                    if (z4) {
                        c5 = 0;
                    }
                }
            }
            if (c5 != 2) {
                if (c5 == 1) {
                    h("sizeAndRate.cover, " + i4 + "x" + i5 + "@" + d);
                    return false;
                }
                if (!a(videoCapabilities, i4, i5, d)) {
                    if (i4 < i5) {
                        str = this.f7163a;
                        if ("OMX.MTK.VIDEO.DECODER.HEVC".equals(str)) {
                            AbstractC0126a.d("MediaCodecInfo", "AssumedSupport [" + ("sizeAndRate.rotated, " + i4 + "x" + i5 + "@" + d) + "] [" + str + ", " + this.f7164b + "] [" + X.G.f2730a + "]");
                            return true;
                        }
                        AbstractC0126a.d("MediaCodecInfo", "AssumedSupport [" + ("sizeAndRate.rotated, " + i4 + "x" + i5 + "@" + d) + "] [" + str + ", " + this.f7164b + "] [" + X.G.f2730a + "]");
                        return true;
                    }
                    h("sizeAndRate.support, " + i4 + "x" + i5 + "@" + d);
                    return false;
                }
            }
        } else if (!a(videoCapabilities, i4, i5, d)) {
            if (i4 < i5) {
                str = this.f7163a;
                if (("OMX.MTK.VIDEO.DECODER.HEVC".equals(str) || !"mcv5a".equals(Build.DEVICE)) && a(videoCapabilities, i5, i4, d)) {
                    AbstractC0126a.d("MediaCodecInfo", "AssumedSupport [" + ("sizeAndRate.rotated, " + i4 + "x" + i5 + "@" + d) + "] [" + str + ", " + this.f7164b + "] [" + X.G.f2730a + "]");
                    return true;
                }
            }
            h("sizeAndRate.support, " + i4 + "x" + i5 + "@" + d);
            return false;
        }
        return true;
    }

    public final void h(String str) {
        AbstractC0126a.d("MediaCodecInfo", "NoSupport [" + str + "] [" + this.f7163a + ", " + this.f7164b + "] [" + X.G.f2730a + "]");
    }

    public final String toString() {
        return this.f7163a;
    }
}

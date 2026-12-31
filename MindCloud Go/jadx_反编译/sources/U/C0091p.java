package U;

import android.text.TextUtils;
import io.sentry.protocol.SentryThread;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: renamed from: U.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0091p {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final float f2240A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final byte[] f2241B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final int f2242C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final C0082g f2243D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final int f2244E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final int f2245F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final int f2246G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final int f2247H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final int f2248I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final int f2249J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final int f2250K;
    public final int L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final int f2251M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public final int f2252N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public final int f2253O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public int f2254P;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2256b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p091v2.I f2257c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2258e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f2259f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f2260h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f2261i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f2262j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f2263k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final F f2264l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f2265m;
    public final String n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f2266o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f2267p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final List f2268q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final C0087l f2269r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final long f2270s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f2271t;
    public final int u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f2272v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f2273w;
    public final int x;
    public final float y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f2274z;

    static {
        new C0090o().a();
        X.G.G(0);
        X.G.G(1);
        X.G.G(2);
        X.G.G(3);
        X.G.G(4);
        A2.j.m(5, 6, 7, 8, 9);
        A2.j.m(10, 11, 12, 13, 14);
        A2.j.m(15, 16, 17, 18, 19);
        A2.j.m(20, 21, 22, 23, 24);
        A2.j.m(25, 26, 27, 28, 29);
        A2.j.m(30, 31, 32, 33, 34);
        X.G.G(35);
        X.G.G(36);
    }

    public C0091p(C0090o c0090o) {
        boolean z4;
        String str;
        this.f2255a = c0090o.f2220a;
        String strN = X.G.N(c0090o.d);
        this.d = strN;
        if (c0090o.f2222c.isEmpty() && c0090o.f2221b != null) {
            this.f2257c = p091v2.I.n(new r(strN, c0090o.f2221b));
            this.f2256b = c0090o.f2221b;
        } else if (c0090o.f2222c.isEmpty() || c0090o.f2221b != null) {
            if (!c0090o.f2222c.isEmpty() || c0090o.f2221b != null) {
                int i4 = 0;
                while (true) {
                    if (i4 >= c0090o.f2222c.size()) {
                        z4 = false;
                        break;
                    } else {
                        if (((r) c0090o.f2222c.get(i4)).f2277b.equals(c0090o.f2221b)) {
                            z4 = true;
                            break;
                        }
                        i4++;
                    }
                }
            } else {
                z4 = true;
                break;
            }
            p000a.a.u(z4);
            this.f2257c = c0090o.f2222c;
            this.f2256b = c0090o.f2221b;
        } else {
            p091v2.I i5 = c0090o.f2222c;
            this.f2257c = i5;
            Iterator it = i5.iterator();
            while (true) {
                if (!it.hasNext()) {
                    str = ((r) i5.get(0)).f2277b;
                    break;
                }
                r rVar = (r) it.next();
                if (TextUtils.equals(rVar.f2276a, strN)) {
                    str = rVar.f2277b;
                    break;
                }
            }
            this.f2256b = str;
        }
        this.f2258e = c0090o.f2223e;
        p000a.a.t("Auxiliary track type must only be set to a value other than AUXILIARY_TRACK_TYPE_UNDEFINED only when ROLE_FLAG_AUXILIARY is set", c0090o.g == 0 || (c0090o.f2224f & 32768) != 0);
        this.f2259f = c0090o.f2224f;
        this.g = c0090o.g;
        int i6 = c0090o.f2225h;
        this.f2260h = i6;
        int i7 = c0090o.f2226i;
        this.f2261i = i7;
        this.f2262j = i7 != -1 ? i7 : i6;
        this.f2263k = c0090o.f2227j;
        this.f2264l = c0090o.f2228k;
        this.f2265m = c0090o.f2229l;
        this.n = c0090o.f2230m;
        this.f2266o = c0090o.n;
        this.f2267p = c0090o.f2231o;
        List list = c0090o.f2232p;
        this.f2268q = list == null ? Collections.EMPTY_LIST : list;
        C0087l c0087l = c0090o.f2233q;
        this.f2269r = c0087l;
        this.f2270s = c0090o.f2234r;
        this.f2271t = c0090o.f2235s;
        this.u = c0090o.f2236t;
        this.f2272v = c0090o.u;
        this.f2273w = c0090o.f2237v;
        this.x = c0090o.f2238w;
        this.y = c0090o.x;
        int i8 = c0090o.y;
        this.f2274z = i8 == -1 ? 0 : i8;
        float f3 = c0090o.f2239z;
        this.f2240A = f3 == -1.0f ? 1.0f : f3;
        this.f2241B = c0090o.f2207A;
        this.f2242C = c0090o.f2208B;
        this.f2243D = c0090o.f2209C;
        this.f2244E = c0090o.f2210D;
        this.f2245F = c0090o.f2211E;
        this.f2246G = c0090o.f2212F;
        this.f2247H = c0090o.f2213G;
        int i9 = c0090o.f2214H;
        this.f2248I = i9 == -1 ? 0 : i9;
        int i10 = c0090o.f2215I;
        this.f2249J = i10 != -1 ? i10 : 0;
        this.f2250K = c0090o.f2216J;
        this.L = c0090o.f2217K;
        this.f2251M = c0090o.L;
        this.f2252N = c0090o.f2218M;
        int i11 = c0090o.f2219N;
        if (i11 != 0 || c0087l == null) {
            this.f2253O = i11;
        } else {
            this.f2253O = 1;
        }
    }

    public static String c(C0091p c0091p) {
        int i4;
        String str;
        String str2;
        if (c0091p == null) {
            return "null";
        }
        int i5 = c0091p.f2258e;
        p091v2.I i6 = c0091p.f2257c;
        String str3 = c0091p.d;
        int i7 = c0091p.f2246G;
        int i8 = c0091p.f2245F;
        int i9 = c0091p.f2244E;
        float f3 = c0091p.y;
        C0082g c0082g = c0091p.f2243D;
        float f5 = c0091p.f2240A;
        int i10 = c0091p.x;
        int i11 = c0091p.f2273w;
        int i12 = c0091p.f2272v;
        int i13 = c0091p.u;
        C0087l c0087l = c0091p.f2269r;
        String str4 = c0091p.f2263k;
        int i14 = c0091p.f2262j;
        String str5 = c0091p.f2265m;
        int i15 = c0091p.f2259f;
        Y.a aVar = new Y.a(String.valueOf(','));
        StringBuilder sb = new StringBuilder();
        sb.append("id=");
        sb.append(c0091p.f2255a);
        sb.append(", mimeType=");
        sb.append(c0091p.n);
        if (str5 != null) {
            sb.append(", container=");
            sb.append(str5);
        }
        if (i14 != -1) {
            sb.append(", bitrate=");
            sb.append(i14);
        }
        if (str4 != null) {
            sb.append(", codecs=");
            sb.append(str4);
        }
        if (c0087l != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (int i16 = 0; i16 < c0087l.n; i16++) {
                UUID uuid = c0087l.f2201k[i16].f2198l;
                if (uuid.equals(AbstractC0081f.f2184b)) {
                    linkedHashSet.add("cenc");
                } else if (uuid.equals(AbstractC0081f.f2185c)) {
                    linkedHashSet.add("clearkey");
                } else if (uuid.equals(AbstractC0081f.f2186e)) {
                    linkedHashSet.add("playready");
                } else if (uuid.equals(AbstractC0081f.d)) {
                    linkedHashSet.add("widevine");
                } else {
                    if (uuid.equals(AbstractC0081f.f2183a)) {
                        linkedHashSet.add("universal");
                    } else {
                        linkedHashSet.add("unknown (" + uuid + ")");
                    }
                }
            }
            sb.append(", drm=[");
            aVar.a(sb, linkedHashSet.iterator());
            sb.append(']');
        }
        if (i13 != -1 && i12 != -1) {
            sb.append(", res=");
            sb.append(i13);
            sb.append("x");
            sb.append(i12);
        }
        if (i11 != -1 && i10 != -1) {
            sb.append(", decRes=");
            sb.append(i11);
            sb.append("x");
            sb.append(i10);
        }
        double d = f5;
        int i17 = p099x2.c.f9245a;
        if (Math.copySign(d - 1.0d, 1.0d) > 0.001d && d != 1.0d && (!Double.isNaN(d) || !Double.isNaN(1.0d))) {
            sb.append(", par=");
            Object[] objArr = {Float.valueOf(f5)};
            String str6 = X.G.f2730a;
            sb.append(String.format(Locale.US, "%.3f", objArr));
        }
        if (c0082g != null) {
            int i18 = c0082g.f2192f;
            int i19 = c0082g.f2191e;
            if ((i19 != -1 && i18 != -1) || c0082g.d()) {
                sb.append(", color=");
                if (c0082g.d()) {
                    String strB = C0082g.b(c0082g.f2188a);
                    String strA = C0082g.a(c0082g.f2189b);
                    String strC = C0082g.c(c0082g.f2190c);
                    Locale locale = Locale.US;
                    str2 = strB + "/" + strA + "/" + strC;
                } else {
                    str2 = "NA/NA/NA";
                }
                sb.append(str2 + "/" + ((i19 == -1 || i18 == -1) ? "NA/NA" : i19 + "/" + i18));
            }
        }
        if (f3 != -1.0f) {
            sb.append(", fps=");
            sb.append(f3);
        }
        if (i9 != -1) {
            sb.append(", maxSubLayers=");
            sb.append(i9);
        }
        if (i8 != -1) {
            sb.append(", channels=");
            sb.append(i8);
        }
        if (i7 != -1) {
            sb.append(", sample_rate=");
            sb.append(i7);
        }
        if (str3 != null) {
            sb.append(", language=");
            sb.append(str3);
        }
        if (!i6.isEmpty()) {
            sb.append(", labels=[");
            aVar.a(sb, p091v2.r.u(i6, new A0.a(9)).iterator());
            sb.append("]");
        }
        if (i5 != 0) {
            sb.append(", selectionFlags=[");
            String str7 = X.G.f2730a;
            ArrayList arrayList = new ArrayList();
            if ((i5 & 4) != 0) {
                arrayList.add("auto");
            }
            if ((i5 & 1) != 0) {
                arrayList.add("default");
            }
            if ((i5 & 2) != 0) {
                arrayList.add("forced");
            }
            aVar.a(sb, arrayList.iterator());
            sb.append("]");
        }
        if (i15 != 0) {
            sb.append(", roleFlags=[");
            String str8 = X.G.f2730a;
            ArrayList arrayList2 = new ArrayList();
            if ((i15 & 1) != 0) {
                arrayList2.add(SentryThread.JsonKeys.MAIN);
            }
            if ((i15 & 2) != 0) {
                arrayList2.add("alt");
            }
            if ((i15 & 4) != 0) {
                arrayList2.add("supplementary");
            }
            if ((i15 & 8) != 0) {
                arrayList2.add("commentary");
            }
            if ((i15 & 16) != 0) {
                arrayList2.add("dub");
            }
            if ((i15 & 32) != 0) {
                arrayList2.add("emergency");
            }
            if ((i15 & 64) != 0) {
                arrayList2.add("caption");
            }
            i4 = i15;
            if ((i4 & 128) != 0) {
                arrayList2.add("subtitle");
            }
            if ((i4 & 256) != 0) {
                arrayList2.add("sign");
            }
            if ((i4 & 512) != 0) {
                arrayList2.add("describes-video");
            }
            if ((i4 & 1024) != 0) {
                arrayList2.add("describes-music");
            }
            if ((i4 & 2048) != 0) {
                arrayList2.add("enhanced-intelligibility");
            }
            if ((i4 & 4096) != 0) {
                arrayList2.add("transcribes-dialog");
            }
            if ((i4 & 8192) != 0) {
                arrayList2.add("easy-read");
            }
            if ((i4 & 16384) != 0) {
                arrayList2.add("trick-play");
            }
            if ((i4 & 32768) != 0) {
                arrayList2.add("auxiliary");
            }
            aVar.a(sb, arrayList2.iterator());
            sb.append("]");
        } else {
            i4 = i15;
        }
        if ((i4 & 32768) != 0) {
            sb.append(", auxiliaryTrackType=");
            int i20 = c0091p.g;
            String str9 = X.G.f2730a;
            if (i20 == 0) {
                str = "undefined";
            } else if (i20 == 1) {
                str = "original";
            } else if (i20 == 2) {
                str = "depth-linear";
            } else if (i20 == 3) {
                str = "depth-inverse";
            } else {
                if (i20 != 4) {
                    throw new IllegalStateException("Unsupported auxiliary track type");
                }
                str = "depth metadata";
            }
            sb.append(str);
        }
        return sb.toString();
    }

    public final C0090o a() {
        C0090o c0090o = new C0090o();
        c0090o.f2220a = this.f2255a;
        c0090o.f2221b = this.f2256b;
        c0090o.f2222c = this.f2257c;
        c0090o.d = this.d;
        c0090o.f2223e = this.f2258e;
        c0090o.f2224f = this.f2259f;
        c0090o.f2225h = this.f2260h;
        c0090o.f2226i = this.f2261i;
        c0090o.f2227j = this.f2263k;
        c0090o.f2228k = this.f2264l;
        c0090o.f2229l = this.f2265m;
        c0090o.f2230m = this.n;
        c0090o.n = this.f2266o;
        c0090o.f2231o = this.f2267p;
        c0090o.f2232p = this.f2268q;
        c0090o.f2233q = this.f2269r;
        c0090o.f2234r = this.f2270s;
        c0090o.f2235s = this.f2271t;
        c0090o.f2236t = this.u;
        c0090o.u = this.f2272v;
        c0090o.f2237v = this.f2273w;
        c0090o.f2238w = this.x;
        c0090o.x = this.y;
        c0090o.y = this.f2274z;
        c0090o.f2239z = this.f2240A;
        c0090o.f2207A = this.f2241B;
        c0090o.f2208B = this.f2242C;
        c0090o.f2209C = this.f2243D;
        c0090o.f2210D = this.f2244E;
        c0090o.f2211E = this.f2245F;
        c0090o.f2212F = this.f2246G;
        c0090o.f2213G = this.f2247H;
        c0090o.f2214H = this.f2248I;
        c0090o.f2215I = this.f2249J;
        c0090o.f2216J = this.f2250K;
        c0090o.f2217K = this.L;
        c0090o.L = this.f2251M;
        c0090o.f2218M = this.f2252N;
        c0090o.f2219N = this.f2253O;
        return c0090o;
    }

    public final boolean b(C0091p c0091p) {
        List list = this.f2268q;
        if (list.size() != c0091p.f2268q.size()) {
            return false;
        }
        for (int i4 = 0; i4 < list.size(); i4++) {
            if (!Arrays.equals((byte[]) list.get(i4), (byte[]) c0091p.f2268q.get(i4))) {
                return false;
            }
        }
        return true;
    }

    public final C0091p d(C0091p c0091p) {
        String str;
        String str2;
        int i4;
        int i5;
        if (this == c0091p) {
            return this;
        }
        int iH = G.h(this.n);
        String str3 = c0091p.f2255a;
        F fB = c0091p.f2264l;
        p091v2.I i6 = c0091p.f2257c;
        int i7 = c0091p.f2251M;
        int i8 = c0091p.f2252N;
        String str4 = c0091p.f2256b;
        if (str4 == null) {
            str4 = this.f2256b;
        }
        if (i6.isEmpty()) {
            i6 = this.f2257c;
        }
        if ((iH != 3 && iH != 1) || (str = c0091p.d) == null) {
            str = this.d;
        }
        int i9 = this.f2260h;
        if (i9 == -1) {
            i9 = c0091p.f2260h;
        }
        int i10 = this.f2261i;
        if (i10 == -1) {
            i10 = c0091p.f2261i;
        }
        String str5 = this.f2263k;
        if (str5 == null) {
            String strV = X.G.v(iH, c0091p.f2263k);
            if (X.G.W(strV).length == 1) {
                str5 = strV;
            }
        }
        F f3 = this.f2264l;
        if (f3 != null) {
            fB = f3.b(fB);
        }
        float f5 = this.y;
        if (f5 == -1.0f && iH == 2) {
            f5 = c0091p.y;
        }
        int i11 = this.f2258e | c0091p.f2258e;
        int i12 = this.f2259f | c0091p.f2259f;
        C0087l c0087l = c0091p.f2269r;
        ArrayList arrayList = new ArrayList();
        p091v2.I i13 = i6;
        if (c0087l != null) {
            String str6 = c0087l.f2203m;
            C0086k[] c0086kArr = c0087l.f2201k;
            int length = c0086kArr.length;
            int i14 = 0;
            while (i14 < length) {
                int i15 = i14;
                C0086k c0086k = c0086kArr[i15];
                int i16 = length;
                if (c0086k.f2200o != null) {
                    arrayList.add(c0086k);
                }
                i14 = i15 + 1;
                length = i16;
            }
            str2 = str6;
        } else {
            str2 = null;
        }
        C0087l c0087l2 = this.f2269r;
        if (c0087l2 != null) {
            if (str2 == null) {
                str2 = c0087l2.f2203m;
            }
            int size = arrayList.size();
            C0086k[] c0086kArr2 = c0087l2.f2201k;
            String str7 = str2;
            int length2 = c0086kArr2.length;
            int i17 = 0;
            while (i17 < length2) {
                int i18 = i17;
                C0086k c0086k2 = c0086kArr2[i18];
                int i19 = length2;
                if (c0086k2.f2200o != null) {
                    UUID uuid = c0086k2.f2198l;
                    i5 = i8;
                    int i20 = 0;
                    while (true) {
                        if (i20 >= size) {
                            i4 = size;
                            arrayList.add(c0086k2);
                            break;
                        }
                        i4 = size;
                        if (((C0086k) arrayList.get(i20)).f2198l.equals(uuid)) {
                            break;
                        }
                        i20++;
                        size = i4;
                    }
                } else {
                    i4 = size;
                    i5 = i8;
                }
                i17 = i18 + 1;
                length2 = i19;
                i8 = i5;
                size = i4;
            }
            str2 = str7;
        }
        int i21 = i8;
        C0087l c0087l3 = arrayList.isEmpty() ? null : new C0087l(str2, arrayList);
        C0090o c0090oA = a();
        c0090oA.f2220a = str3;
        c0090oA.f2221b = str4;
        c0090oA.f2222c = p091v2.I.j(i13);
        c0090oA.d = str;
        c0090oA.f2223e = i11;
        c0090oA.f2224f = i12;
        c0090oA.f2225h = i9;
        c0090oA.f2226i = i10;
        c0090oA.f2227j = str5;
        c0090oA.f2228k = fB;
        c0090oA.f2233q = c0087l3;
        c0090oA.x = f5;
        c0090oA.L = i7;
        c0090oA.f2218M = i21;
        return new C0091p(c0090oA);
    }

    public final boolean equals(Object obj) {
        int i4;
        if (this == obj) {
            return true;
        }
        if (obj == null || C0091p.class != obj.getClass()) {
            return false;
        }
        C0091p c0091p = (C0091p) obj;
        int i5 = this.f2254P;
        return (i5 == 0 || (i4 = c0091p.f2254P) == 0 || i5 == i4) && this.f2258e == c0091p.f2258e && this.f2259f == c0091p.f2259f && this.g == c0091p.g && this.f2260h == c0091p.f2260h && this.f2261i == c0091p.f2261i && this.f2266o == c0091p.f2266o && this.f2270s == c0091p.f2270s && this.u == c0091p.u && this.f2272v == c0091p.f2272v && this.f2273w == c0091p.f2273w && this.x == c0091p.x && this.f2274z == c0091p.f2274z && this.f2242C == c0091p.f2242C && this.f2244E == c0091p.f2244E && this.f2245F == c0091p.f2245F && this.f2246G == c0091p.f2246G && this.f2247H == c0091p.f2247H && this.f2248I == c0091p.f2248I && this.f2249J == c0091p.f2249J && this.f2250K == c0091p.f2250K && this.f2251M == c0091p.f2251M && this.f2252N == c0091p.f2252N && this.f2253O == c0091p.f2253O && Float.compare(this.y, c0091p.y) == 0 && Float.compare(this.f2240A, c0091p.f2240A) == 0 && Objects.equals(this.f2255a, c0091p.f2255a) && Objects.equals(this.f2256b, c0091p.f2256b) && this.f2257c.equals(c0091p.f2257c) && Objects.equals(this.f2263k, c0091p.f2263k) && Objects.equals(this.f2265m, c0091p.f2265m) && Objects.equals(this.n, c0091p.n) && Objects.equals(this.d, c0091p.d) && Arrays.equals(this.f2241B, c0091p.f2241B) && Objects.equals(this.f2264l, c0091p.f2264l) && Objects.equals(this.f2243D, c0091p.f2243D) && Objects.equals(this.f2269r, c0091p.f2269r) && b(c0091p);
    }

    public final int hashCode() {
        if (this.f2254P == 0) {
            String str = this.f2255a;
            int iHashCode = (527 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f2256b;
            int iHashCode2 = (this.f2257c.hashCode() + ((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
            String str3 = this.d;
            int iHashCode3 = (((((((((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.f2258e) * 31) + this.f2259f) * 31) + this.g) * 31) + this.f2260h) * 31) + this.f2261i) * 31;
            String str4 = this.f2263k;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            F f3 = this.f2264l;
            int iHashCode5 = (iHashCode4 + (f3 == null ? 0 : f3.hashCode())) * 961;
            String str5 = this.f2265m;
            int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.n;
            this.f2254P = ((((((((((((((((((((((Float.floatToIntBits(this.f2240A) + ((((Float.floatToIntBits(this.y) + ((((((((((((((iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.f2266o) * 31) + ((int) this.f2270s)) * 31) + this.u) * 31) + this.f2272v) * 31) + this.f2273w) * 31) + this.x) * 31)) * 31) + this.f2274z) * 31)) * 31) + this.f2242C) * 31) + this.f2244E) * 31) + this.f2245F) * 31) + this.f2246G) * 31) + this.f2247H) * 31) + this.f2248I) * 31) + this.f2249J) * 31) + this.f2250K) * 31) + this.f2251M) * 31) + this.f2252N) * 31) + this.f2253O;
        }
        return this.f2254P;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Format(");
        sb.append(this.f2255a);
        sb.append(", ");
        sb.append(this.f2256b);
        sb.append(", ");
        sb.append(this.f2265m);
        sb.append(", ");
        sb.append(this.n);
        sb.append(", ");
        sb.append(this.f2263k);
        sb.append(", ");
        sb.append(this.f2262j);
        sb.append(", ");
        sb.append(this.d);
        sb.append(", [");
        sb.append(this.u);
        sb.append(", ");
        sb.append(this.f2272v);
        sb.append(", ");
        sb.append(this.y);
        sb.append(", ");
        sb.append(this.f2243D);
        sb.append("], [");
        sb.append(this.f2245F);
        sb.append(", ");
        return p066q.a.e(sb, this.f2246G, "])");
    }
}

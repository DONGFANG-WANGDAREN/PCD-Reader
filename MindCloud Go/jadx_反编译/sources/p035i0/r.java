package p035i0;

import C1.i;
import M.j;
import T0.w;
import U.AbstractC0081f;
import U.C0086k;
import U.C0087l;
import U.C0090o;
import U.C0091p;
import U.F;
import U.H;
import X.AbstractC0126a;
import X.G;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p000a.a;
import p032h0.s;
import p032h0.t;
import p091v2.I;
import v0.p;

/* JADX INFO: loaded from: classes.dex */
public final class r implements p {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final o f6207k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final l f6208l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Pattern f6183m = Pattern.compile("AVERAGE-BANDWIDTH=(\\d+)\\b");
    public static final Pattern n = Pattern.compile("VIDEO=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Pattern f6186o = Pattern.compile("AUDIO=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Pattern f6188p = Pattern.compile("SUBTITLES=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Pattern f6190q = Pattern.compile("CLOSED-CAPTIONS=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Pattern f6192r = Pattern.compile("[^-]BANDWIDTH=(\\d+)\\b");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final Pattern f6194s = Pattern.compile("CHANNELS=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final Pattern f6196t = Pattern.compile("VIDEO-RANGE=(SDR|PQ|HLG)");
    public static final Pattern u = Pattern.compile("CODECS=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final Pattern f6199v = Pattern.compile("SUPPLEMENTAL-CODECS=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final Pattern f6201w = Pattern.compile("RESOLUTION=(\\d+x\\d+)");
    public static final Pattern x = Pattern.compile("FRAME-RATE=([\\d\\.]+)\\b");
    public static final Pattern y = Pattern.compile("#EXT-X-TARGETDURATION:(\\d+)\\b");

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final Pattern f6205z = Pattern.compile("DURATION=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final Pattern f6137A = Pattern.compile("[:,]DURATION=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final Pattern f6139B = Pattern.compile("PART-TARGET=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final Pattern f6141C = Pattern.compile("#EXT-X-VERSION:(\\d+)\\b");

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final Pattern f6143D = Pattern.compile("#EXT-X-PLAYLIST-TYPE:(.+)\\b");

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final Pattern f6145E = Pattern.compile("CAN-SKIP-UNTIL=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final Pattern f6147F = a("CAN-SKIP-DATERANGES");

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final Pattern f6149G = Pattern.compile("SKIPPED-SEGMENTS=(\\d+)\\b");

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final Pattern f6151H = Pattern.compile("[:|,]HOLD-BACK=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final Pattern f6153I = Pattern.compile("PART-HOLD-BACK=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final Pattern f6155J = a("CAN-BLOCK-RELOAD");

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final Pattern f6156K = Pattern.compile("#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b");
    public static final Pattern L = Pattern.compile("#EXTINF:([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final Pattern f6157M = Pattern.compile("#EXTINF:[\\d\\.]+\\b,(.+)");

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final Pattern f6158N = Pattern.compile("LAST-MSN=(\\d+)\\b");

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public static final Pattern f6159O = Pattern.compile("LAST-PART=(\\d+)\\b");

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public static final Pattern f6160P = Pattern.compile("TIME-OFFSET=(-?[\\d\\.]+)\\b");

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final Pattern f6161Q = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public static final Pattern f6162R = Pattern.compile("BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\"");

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public static final Pattern f6163S = Pattern.compile("BYTERANGE-START=(\\d+)\\b");

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static final Pattern f6164T = Pattern.compile("BYTERANGE-LENGTH=(\\d+)\\b");

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final Pattern f6165U = Pattern.compile("METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(?:,|$)");

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final Pattern f6166V = Pattern.compile("KEYFORMAT=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final Pattern f6167W = Pattern.compile("KEYFORMATVERSIONS=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public static final Pattern f6168X = Pattern.compile("URI=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final Pattern f6169Y = Pattern.compile("IV=([^,.*]+)");

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final Pattern f6170Z = Pattern.compile("TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)");

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final Pattern f6171a0 = Pattern.compile("TYPE=(PART|MAP)");

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final Pattern f6172b0 = Pattern.compile("LANGUAGE=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final Pattern f6173c0 = Pattern.compile("NAME=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final Pattern f6174d0 = Pattern.compile("GROUP-ID=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final Pattern f6175e0 = Pattern.compile("CHARACTERISTICS=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final Pattern f6176f0 = Pattern.compile("INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\"");

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final Pattern f6177g0 = a("AUTOSELECT");

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final Pattern f6178h0 = a("DEFAULT");

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final Pattern f6179i0 = a("FORCED");

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final Pattern f6180j0 = a("INDEPENDENT");

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final Pattern f6181k0 = a("GAP");

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final Pattern f6182l0 = a("PRECISE");

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final Pattern f6184m0 = Pattern.compile("VALUE=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final Pattern f6185n0 = Pattern.compile("IMPORT=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final Pattern f6187o0 = Pattern.compile("[:,]ID=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final Pattern f6189p0 = Pattern.compile("CLASS=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final Pattern f6191q0 = Pattern.compile("START-DATE=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static final Pattern f6193r0 = Pattern.compile("CUE=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public static final Pattern f6195s0 = Pattern.compile("END-DATE=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public static final Pattern f6197t0 = Pattern.compile("PLANNED-DURATION=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public static final Pattern f6198u0 = a("END-ON-NEXT");

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public static final Pattern f6200v0 = Pattern.compile("X-ASSET-URI=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public static final Pattern f6202w0 = Pattern.compile("X-ASSET-LIST=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public static final Pattern f6203x0 = Pattern.compile("X-RESUME-OFFSET=(-?[\\d\\.]+)\\b");

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public static final Pattern f6204y0 = Pattern.compile("X-PLAYOUT-LIMIT=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public static final Pattern f6206z0 = Pattern.compile("X-SNAP=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public static final Pattern f6138A0 = Pattern.compile("X-RESTRICT=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public static final Pattern f6140B0 = Pattern.compile("X-CONTENT-MAY-VARY=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public static final Pattern f6142C0 = Pattern.compile("X-TIMELINE-OCCUPIES=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public static final Pattern f6144D0 = Pattern.compile("X-TIMELINE-STYLE=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public static final Pattern f6146E0 = Pattern.compile("X-SKIP-CONTROL-OFFSET=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public static final Pattern f6148F0 = Pattern.compile("X-SKIP-CONTROL-DURATION=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public static final Pattern f6150G0 = Pattern.compile("X-SKIP-CONTROL-LABEL-ID=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public static final Pattern f6152H0 = Pattern.compile("\\{\\$([a-zA-Z0-9\\-_]+)\\}");

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public static final Pattern f6154I0 = Pattern.compile("\\b(X-[A-Z0-9-]+)=");

    public r(o oVar, l lVar) {
        this.f6207k = oVar;
        this.f6208l = lVar;
    }

    public static Pattern a(String str) {
        return Pattern.compile(str.concat("=(NO|YES)"));
    }

    public static C0087l b(String str, C0086k[] c0086kArr) {
        C0086k[] c0086kArr2 = new C0086k[c0086kArr.length];
        for (int i4 = 0; i4 < c0086kArr.length; i4++) {
            C0086k c0086k = c0086kArr[i4];
            c0086kArr2[i4] = new C0086k(c0086k.f2198l, c0086k.f2199m, c0086k.n, null);
        }
        return new C0087l(str, true, c0086kArr2);
    }

    public static C0086k c(String str, String str2, HashMap map) throws H {
        String strI = i(str, f6167W, "1", map);
        boolean zEquals = "urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed".equals(str2);
        Pattern pattern = f6168X;
        if (zEquals) {
            String strJ = j(str, pattern, map);
            return new C0086k(AbstractC0081f.d, null, "video/mp4", Base64.decode(strJ.substring(strJ.indexOf(44)), 0));
        }
        if ("com.widevine".equals(str2)) {
            UUID uuid = AbstractC0081f.d;
            String str3 = G.f2730a;
            return new C0086k(uuid, null, "hls", str.getBytes(StandardCharsets.UTF_8));
        }
        if (!"com.microsoft.playready".equals(str2) || !"1".equals(strI)) {
            return null;
        }
        String strJ2 = j(str, pattern, map);
        byte[] bArrDecode = Base64.decode(strJ2.substring(strJ2.indexOf(44)), 0);
        UUID uuid2 = AbstractC0081f.f2186e;
        return new C0086k(uuid2, null, "video/mp4", w.a(uuid2, null, bArrDecode));
    }

    /* JADX WARN: Code duplicated, block: B:274:0x07a3 A[PHI: r51
      0x07a3: PHI (r51v18 int) = (r51v14 int), (r51v15 int), (r51v16 int), (r51v19 int) binds: [B:284:0x07c8, B:280:0x07bb, B:276:0x07ad, B:273:0x07a1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:344:0x08f2  */
    /* JADX WARN: Code duplicated, block: B:353:0x090e  */
    /* JADX WARN: Code duplicated, block: B:368:0x0969 A[PHI: r29
      0x0969: PHI (r29v17 java.util.regex.Matcher) = 
      (r29v4 java.util.regex.Matcher)
      (r29v5 java.util.regex.Matcher)
      (r29v6 java.util.regex.Matcher)
      (r29v7 java.util.regex.Matcher)
      (r29v8 java.util.regex.Matcher)
      (r29v9 java.util.regex.Matcher)
      (r29v10 java.util.regex.Matcher)
      (r29v11 java.util.regex.Matcher)
      (r29v12 java.util.regex.Matcher)
      (r29v13 java.util.regex.Matcher)
      (r29v14 java.util.regex.Matcher)
      (r29v15 java.util.regex.Matcher)
      (r29v18 java.util.regex.Matcher)
     binds: [B:414:0x0a12, B:410:0x0a05, B:406:0x09f7, B:402:0x09ea, B:398:0x09dd, B:394:0x09d0, B:390:0x09c3, B:386:0x09b4, B:382:0x09a4, B:378:0x0994, B:374:0x0984, B:370:0x0974, B:367:0x0967] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:662:0x0f10  */
    /* JADX WARN: Code duplicated, block: B:664:0x0f29  */
    /* JADX WARN: Code duplicated, block: B:667:0x0f41  */
    /* JADX WARN: Code duplicated, block: B:668:0x0f44  */
    /* JADX WARN: Code duplicated, block: B:719:0x10a7  */
    /* JADX WARN: Multi-variable type inference failed */
    public static l d(o oVar, l lVar, i iVar, String str) throws q, H {
        f fVar;
        ArrayList arrayList;
        ArrayList arrayList2;
        TreeMap treeMap;
        String str2;
        i iVar2;
        int i4;
        int i5;
        LinkedHashMap linkedHashMap;
        int i6;
        int i7;
        C0087l c0087l;
        int i8;
        ArrayList arrayList3;
        String str3;
        i iVar3;
        int i9;
        C0087l c0087lB;
        i iVar4;
        long j4;
        String str4;
        String str5;
        Matcher matcher;
        byte b5;
        d dVar;
        int i10;
        byte b6;
        long j5;
        C0087l c0087l2;
        o oVar2 = oVar;
        l lVar2 = lVar;
        boolean z4 = oVar2.f6136c;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        k kVar = new k(-9223372036854775807L, false, -9223372036854775807L, -9223372036854775807L, false);
        TreeMap treeMap2 = new TreeMap();
        String str6 = "";
        boolean z5 = z4;
        String strI = "";
        long j6 = -9223372036854775807L;
        long j7 = 0;
        long j8 = 0;
        long j9 = 0;
        long jM = 0;
        long j10 = 0;
        long jLongValue = 0;
        long j11 = 0;
        long j12 = -1;
        g gVar = null;
        String str7 = null;
        C0087l c0087lB2 = null;
        String str8 = null;
        C0087l c0087l3 = null;
        int i11 = 0;
        int i12 = 1;
        boolean z6 = false;
        boolean z7 = false;
        int i13 = 0;
        i iVar5 = null;
        int i14 = 0;
        String strJ = null;
        int i15 = 0;
        boolean z8 = false;
        int i16 = 0;
        long j13 = -9223372036854775807L;
        long j14 = -9223372036854775807L;
        long j15 = 0;
        boolean zF = false;
        while (true) {
            kVar = kVar;
            if (!iVar.M()) {
                g gVar2 = gVar;
                ArrayList arrayList8 = arrayList4;
                ArrayList arrayList9 = arrayList6;
                ArrayList arrayList10 = arrayList7;
                LinkedHashMap linkedHashMap3 = linkedHashMap2;
                HashMap map3 = new HashMap();
                int i17 = i15;
                while (i17 < arrayList9.size()) {
                    ArrayList arrayList11 = arrayList9;
                    h hVar = (h) arrayList11.get(i17);
                    long size = hVar.f6086b;
                    if (size == -1) {
                        size = (j15 + ((long) arrayList8.size())) - (arrayList5.isEmpty() ? 1L : 0L);
                    }
                    int size2 = hVar.f6087c;
                    if (size2 == -1 && j14 != -9223372036854775807L) {
                        size2 = (arrayList5.isEmpty() ? ((i) p091v2.r.j(arrayList8)).f6089w : arrayList5).size() - 1;
                    }
                    Uri uri = hVar.f6085a;
                    map3.put(uri, new h(size2, size, uri));
                    i17++;
                    arrayList9 = arrayList11;
                }
                if (gVar2 != null) {
                    arrayList5.add(gVar2);
                }
                ArrayList arrayList12 = new ArrayList();
                Iterator it = linkedHashMap3.values().iterator();
                while (it.hasNext()) {
                    e eVar = (e) it.next();
                    Uri uri2 = eVar.d;
                    if ((uri2 != null || eVar.f6051c == null) && (uri2 == null || eVar.f6051c != null)) {
                        fVar = null;
                    } else {
                        long j16 = eVar.f6052e;
                        if (j16 != -9223372036854775807L) {
                            String str9 = eVar.f6049a;
                            Uri uri3 = eVar.f6051c;
                            long j17 = eVar.f6053f;
                            long j18 = eVar.g;
                            long j19 = eVar.f6054h;
                            ArrayList arrayList13 = eVar.f6055i;
                            boolean z9 = eVar.f6056j;
                            long j20 = eVar.f6057k;
                            long j21 = eVar.f6058l;
                            ArrayList arrayList14 = eVar.f6059m;
                            ArrayList arrayList15 = eVar.n;
                            ArrayList arrayList16 = new ArrayList(eVar.f6050b.values());
                            Boolean bool = eVar.f6060o;
                            boolean z10 = bool == null || bool.booleanValue();
                            String str10 = eVar.f6061p;
                            String str11 = str10 != null ? str10 : "POINT";
                            String str12 = eVar.f6062q;
                            fVar = new f(str9, uri3, uri2, j16, j17, j18, j19, arrayList13, z9, j20, j21, arrayList14, arrayList15, arrayList16, z10, str11, str12 != null ? str12 : "HIGHLIGHT", eVar.f6063r, eVar.f6064s, eVar.f6065t);
                        } else {
                            fVar = null;
                        }
                    }
                    if (fVar != null) {
                        arrayList12.add(fVar);
                    }
                    it = it;
                    map3 = map3;
                    arrayList8 = arrayList8;
                }
                HashMap map4 = map3;
                ArrayList arrayList17 = arrayList8;
                long j22 = (jM == 0 && lVar != null && lVar.f6112p) ? lVar.f6105h : jM;
                return new l(i11, str, arrayList10, j6, zF, j22, z7, i13, j15, i12, j13, j14, z5, z6, j22 != 0, c0087lB2, arrayList17, arrayList5, kVar, map4, arrayList12);
            }
            String strQ = iVar.Q();
            gVar = gVar;
            if (strQ.startsWith("#EXT")) {
                arrayList7.add(strQ);
            }
            if (strQ.startsWith("#EXT-X-PLAYLIST-TYPE")) {
                String strJ2 = j(strQ, f6143D, map);
                if ("VOD".equals(strJ2)) {
                    i11 = 1;
                } else if ("EVENT".equals(strJ2)) {
                    i11 = 2;
                }
            } else if (strQ.equals("#EXT-X-I-FRAMES-ONLY")) {
                kVar = kVar;
                gVar = gVar;
                z8 = true;
            } else if (strQ.startsWith("#EXT-X-START")) {
                long j23 = (long) (Double.parseDouble(j(strQ, f6160P, Collections.EMPTY_MAP)) * 1000000.0d);
                zF = f(strQ, f6182l0);
                j6 = j23;
            } else if (strQ.startsWith("#EXT-X-SERVER-CONTROL")) {
                double dG = g(strQ, f6145E, -9.223372036854776E18d);
                long j24 = dG == -9.223372036854776E18d ? -9223372036854775807L : (long) (dG * 1000000.0d);
                boolean zF2 = f(strQ, f6147F);
                double dG2 = g(strQ, f6151H, -9.223372036854776E18d);
                long j25 = dG2 == -9.223372036854776E18d ? -9223372036854775807L : (long) (dG2 * 1000000.0d);
                double dG3 = g(strQ, f6153I, -9.223372036854776E18d);
                gVar = gVar;
                kVar = new k(j24, zF2, j25, dG3 == -9.223372036854776E18d ? -9223372036854775807L : (long) (dG3 * 1000000.0d), f(strQ, f6155J));
            } else if (strQ.startsWith("#EXT-X-PART-INF")) {
                j14 = (long) (Double.parseDouble(j(strQ, f6139B, Collections.EMPTY_MAP)) * 1000000.0d);
            } else {
                boolean zStartsWith = strQ.startsWith("#EXT-X-MAP");
                Pattern pattern = f6162R;
                arrayList7 = arrayList7;
                map2 = map2;
                Pattern pattern2 = f6168X;
                if (zStartsWith) {
                    String strJ3 = j(strQ, pattern2, map);
                    String strI2 = i(strQ, pattern, null, map);
                    if (strI2 != null) {
                        String str13 = G.f2730a;
                        String[] strArrSplit = strI2.split("@", -1);
                        j12 = Long.parseLong(strArrSplit[i15]);
                        if (strArrSplit.length > 1) {
                            j7 = Long.parseLong(strArrSplit[1]);
                        }
                    }
                    long j26 = j12;
                    long j27 = j26 == -1 ? 0L : j7;
                    if (strJ != null && str8 == null) {
                        throw H.b("The encryption IV attribute must be present when an initialization segment is encrypted with METHOD=AES-128.", null);
                    }
                    i iVar6 = new i(strJ3, j27, j26, strJ, str8);
                    String str14 = str8;
                    if (j26 != -1) {
                        j27 += j26;
                    }
                    j7 = j27;
                    iVar5 = iVar6;
                    j12 = -1;
                    kVar = kVar;
                    gVar = gVar;
                    arrayList7 = arrayList7;
                    map2 = map2;
                    str8 = str14;
                } else {
                    LinkedHashMap linkedHashMap4 = linkedHashMap2;
                    String str15 = str8;
                    if (strQ.startsWith("#EXT-X-TARGETDURATION")) {
                        j13 = ((long) Integer.parseInt(j(strQ, y, Collections.EMPTY_MAP))) * 1000000;
                    } else if (strQ.startsWith("#EXT-X-MEDIA-SEQUENCE")) {
                        j9 = Long.parseLong(j(strQ, f6156K, Collections.EMPTY_MAP));
                        j15 = j9;
                    } else if (strQ.startsWith("#EXT-X-VERSION")) {
                        i12 = Integer.parseInt(j(strQ, f6141C, Collections.EMPTY_MAP));
                    } else {
                        if (strQ.startsWith("#EXT-X-DEFINE")) {
                            String strI3 = i(strQ, f6185n0, null, map);
                            if (strI3 != null) {
                                String str16 = (String) oVar2.f6132j.get(strI3);
                                if (str16 != null) {
                                    map.put(strI3, str16);
                                }
                            } else {
                                map.put(j(strQ, f6173c0, map), j(strQ, f6184m0, map));
                            }
                        } else if (strQ.startsWith("#EXTINF")) {
                            jLongValue = new BigDecimal(j(strQ, L, Collections.EMPTY_MAP)).multiply(new BigDecimal(1000000L)).longValue();
                            strI = i(strQ, f6157M, str6, map);
                        } else {
                            if (strQ.startsWith("#EXT-X-SKIP")) {
                                int i18 = Integer.parseInt(j(strQ, f6149G, Collections.EMPTY_MAP));
                                a.u((lVar2 == null || !arrayList4.isEmpty()) ? i15 : 1);
                                String str17 = G.f2730a;
                                long j28 = lVar2.f6108k;
                                I i19 = lVar2.f6114r;
                                int i20 = (int) (j15 - j28);
                                int i21 = i18 + i20;
                                if (i20 < 0 || i21 > i19.size()) {
                                    throw new q();
                                }
                                long j29 = j10;
                                str8 = str15;
                                long j30 = j8;
                                while (i20 < i21) {
                                    i iVar7 = (i) i19.get(i20);
                                    if (j15 != lVar2.f6108k) {
                                        int i22 = (lVar2.f6107j - i13) + iVar7.n;
                                        I i23 = iVar7.f6089w;
                                        ArrayList arrayList18 = new ArrayList();
                                        long j31 = j30;
                                        int i24 = i15;
                                        while (i24 < i23.size()) {
                                            g gVar3 = (g) i23.get(i24);
                                            arrayList18.add(new g(gVar3.f6090k, gVar3.f6091l, gVar3.f6092m, i22, j31, gVar3.f6094p, gVar3.f6095q, gVar3.f6096r, gVar3.f6097s, gVar3.f6098t, gVar3.u, gVar3.f6083v, gVar3.f6084w));
                                            j31 += gVar3.f6092m;
                                            i24++;
                                            i21 = i21;
                                        }
                                        i6 = i21;
                                        iVar7 = new i(iVar7.f6090k, iVar7.f6091l, iVar7.f6088v, iVar7.f6092m, i22, j30, iVar7.f6094p, iVar7.f6095q, iVar7.f6096r, iVar7.f6097s, iVar7.f6098t, iVar7.u, arrayList18);
                                    } else {
                                        i6 = i21;
                                    }
                                    arrayList4.add(iVar7);
                                    long j32 = iVar7.f6092m;
                                    String str18 = iVar7.f6096r;
                                    long j33 = j30 + j32;
                                    long j34 = iVar7.f6098t;
                                    if (j34 != -1) {
                                        j7 = iVar7.f6097s + j34;
                                    }
                                    int i25 = iVar7.n;
                                    i iVar8 = iVar7.f6091l;
                                    C0087l c0087l4 = iVar7.f6094p;
                                    String str19 = iVar7.f6095q;
                                    if (str18 == null || !str18.equals(Long.toHexString(j9))) {
                                        str8 = str18;
                                    }
                                    j9++;
                                    i20++;
                                    i14 = i25;
                                    iVar5 = iVar8;
                                    strJ = str19;
                                    c0087l3 = c0087l4;
                                    i21 = i6;
                                    j29 = j33;
                                    j30 = j29;
                                    lVar2 = lVar;
                                }
                                oVar2 = oVar;
                                lVar2 = lVar;
                                j8 = j30;
                                j10 = j29;
                            } else if (strQ.startsWith("#EXT-X-KEY")) {
                                String strJ4 = j(strQ, f6165U, map);
                                String strI4 = i(strQ, f6166V, "identity", map);
                                if ("NONE".equals(strJ4)) {
                                    treeMap2.clear();
                                    str8 = null;
                                } else {
                                    String strI5 = i(strQ, f6169Y, null, map);
                                    if ("identity".equals(strI4)) {
                                        if ("AES-128".equals(strJ4)) {
                                            strJ = j(strQ, pattern2, map);
                                            str8 = strI5;
                                        }
                                        oVar2 = oVar;
                                        lVar2 = lVar;
                                    } else {
                                        if (str7 == null) {
                                            str7 = ("SAMPLE-AES-CENC".equals(strJ4) || "SAMPLE-AES-CTR".equals(strJ4)) ? "cenc" : "cbcs";
                                        }
                                        C0086k c0086kC = c(strQ, strI4, map);
                                        if (c0086kC != null) {
                                            treeMap2.put(strI4, c0086kC);
                                            str8 = strI5;
                                        }
                                        strJ = null;
                                        oVar2 = oVar;
                                        lVar2 = lVar;
                                    }
                                    str8 = strI5;
                                    strJ = null;
                                    oVar2 = oVar;
                                    lVar2 = lVar;
                                }
                                c0087l3 = null;
                                strJ = null;
                                oVar2 = oVar;
                                lVar2 = lVar;
                            } else {
                                if (strQ.startsWith("#EXT-X-BYTERANGE")) {
                                    String strJ5 = j(strQ, f6161Q, map);
                                    String str20 = G.f2730a;
                                    String[] strArrSplit2 = strJ5.split("@", -1);
                                    j12 = Long.parseLong(strArrSplit2[i15]);
                                    if (strArrSplit2.length > 1) {
                                        j7 = Long.parseLong(strArrSplit2[1]);
                                    }
                                } else if (strQ.startsWith("#EXT-X-DISCONTINUITY-SEQUENCE")) {
                                    i13 = Integer.parseInt(strQ.substring(strQ.indexOf(58) + 1));
                                    oVar2 = oVar;
                                    lVar2 = lVar;
                                    kVar = kVar;
                                    gVar = gVar;
                                    arrayList7 = arrayList7;
                                    map2 = map2;
                                    str8 = str15;
                                    linkedHashMap2 = linkedHashMap4;
                                    z7 = true;
                                } else if (strQ.equals("#EXT-X-DISCONTINUITY")) {
                                    i14++;
                                } else if (strQ.startsWith("#EXT-X-PROGRAM-DATE-TIME")) {
                                    if (jM == 0) {
                                        jM = G.M(G.P(strQ.substring(strQ.indexOf(58) + 1))) - j8;
                                    }
                                } else if (strQ.equals("#EXT-X-GAP")) {
                                    oVar2 = oVar;
                                    lVar2 = lVar;
                                    kVar = kVar;
                                    gVar = gVar;
                                    arrayList7 = arrayList7;
                                    map2 = map2;
                                    str8 = str15;
                                    linkedHashMap2 = linkedHashMap4;
                                    i16 = 1;
                                } else if (strQ.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                                    oVar2 = oVar;
                                    lVar2 = lVar;
                                    kVar = kVar;
                                    gVar = gVar;
                                    arrayList7 = arrayList7;
                                    map2 = map2;
                                    str8 = str15;
                                    linkedHashMap2 = linkedHashMap4;
                                    z5 = true;
                                } else if (strQ.equals("#EXT-X-ENDLIST")) {
                                    oVar2 = oVar;
                                    lVar2 = lVar;
                                    kVar = kVar;
                                    gVar = gVar;
                                    arrayList7 = arrayList7;
                                    map2 = map2;
                                    str8 = str15;
                                    linkedHashMap2 = linkedHashMap4;
                                    z6 = true;
                                } else if (strQ.startsWith("#EXT-X-RENDITION-REPORT")) {
                                    long jH = h(strQ, f6158N);
                                    Matcher matcher2 = f6159O.matcher(strQ);
                                    if (matcher2.find()) {
                                        String strGroup = matcher2.group(1);
                                        strGroup.getClass();
                                        i7 = Integer.parseInt(strGroup);
                                    } else {
                                        i7 = -1;
                                    }
                                    arrayList6.add(new h(i7, jH, Uri.parse(AbstractC0126a.p(str, j(strQ, pattern2, map)))));
                                } else if (strQ.startsWith("#EXT-X-PRELOAD-HINT")) {
                                    if (gVar == null && "PART".equals(j(strQ, f6171a0, map))) {
                                        String strJ6 = j(strQ, pattern2, map);
                                        long jH2 = h(strQ, f6163S);
                                        long jH3 = h(strQ, f6164T);
                                        String hexString = strJ == null ? null : str15 != null ? str15 : Long.toHexString(j9);
                                        if (c0087l3 != null || treeMap2.isEmpty()) {
                                            c0087l = c0087l3;
                                        } else {
                                            C0086k[] c0086kArr = (C0086k[]) treeMap2.values().toArray(new C0086k[i15]);
                                            C0087l c0087l5 = new C0087l(str7, true, c0086kArr);
                                            if (c0087lB2 == null) {
                                                c0087lB2 = b(str7, c0086kArr);
                                            }
                                            c0087l = c0087l5;
                                        }
                                        gVar = (jH2 == -1 || jH3 != -1) ? new g(strJ6, iVar5, 0L, i14, j10, c0087l, strJ, hexString, jH2 != -1 ? jH2 : 0L, jH3, false, false, true) : gVar;
                                        oVar2 = oVar;
                                        lVar2 = lVar;
                                        c0087l3 = c0087l;
                                        kVar = kVar;
                                        arrayList7 = arrayList7;
                                        map2 = map2;
                                        str8 = str15;
                                        linkedHashMap2 = linkedHashMap4;
                                        i15 = 0;
                                    }
                                } else if (strQ.startsWith("#EXT-X-PART")) {
                                    String hexString2 = strJ == null ? null : str15 != null ? str15 : Long.toHexString(j9);
                                    String strJ7 = j(strQ, pattern2, map);
                                    long j35 = (long) (Double.parseDouble(j(strQ, f6205z, Collections.EMPTY_MAP)) * 1000000.0d);
                                    boolean zF3 = f(strQ, f6180j0) | (z5 && arrayList5.isEmpty());
                                    boolean zF4 = f(strQ, f6181k0);
                                    String strI6 = i(strQ, pattern, null, map);
                                    if (strI6 != null) {
                                        String str21 = G.f2730a;
                                        String[] strArrSplit3 = strI6.split("@", -1);
                                        long j36 = Long.parseLong(strArrSplit3[0]);
                                        if (strArrSplit3.length > 1) {
                                            j11 = Long.parseLong(strArrSplit3[1]);
                                        }
                                        j5 = j36;
                                    } else {
                                        j5 = -1;
                                    }
                                    long j37 = j5 == -1 ? 0L : j11;
                                    if (c0087l3 != null || treeMap2.isEmpty()) {
                                        c0087l2 = c0087l3;
                                    } else {
                                        C0086k[] c0086kArr2 = (C0086k[]) treeMap2.values().toArray(new C0086k[0]);
                                        C0087l c0087l6 = new C0087l(str7, true, c0086kArr2);
                                        if (c0087lB2 == null) {
                                            c0087lB2 = b(str7, c0086kArr2);
                                        }
                                        c0087l2 = c0087l6;
                                    }
                                    g gVar4 = new g(strJ7, iVar5, j35, i14, j10, c0087l2, strJ, hexString2, j37, j5, zF4, zF3, false);
                                    i iVar9 = iVar5;
                                    int i26 = i14;
                                    arrayList5.add(gVar4);
                                    j10 += j35;
                                    if (j5 != -1) {
                                        j37 += j5;
                                    }
                                    j11 = j37;
                                    lVar2 = lVar;
                                    i14 = i26;
                                    iVar5 = iVar9;
                                    c0087l3 = c0087l2;
                                    kVar = kVar;
                                    gVar = gVar;
                                    arrayList7 = arrayList7;
                                    map2 = map2;
                                    str8 = str15;
                                    linkedHashMap2 = linkedHashMap4;
                                    i15 = 0;
                                    oVar2 = oVar;
                                } else {
                                    i iVar10 = iVar5;
                                    int i27 = i14;
                                    if (strQ.startsWith("#EXT-X-DATERANGE") && i(strQ, f6189p0, str6, map).equals("com.apple.hls.interstitial")) {
                                        String strJ8 = j(strQ, f6187o0, map);
                                        String strI7 = i(strQ, f6200v0, null, map);
                                        Uri uri4 = strI7 != null ? Uri.parse(strI7) : null;
                                        String strI8 = i(strQ, f6202w0, null, map);
                                        Uri uri5 = strI8 != null ? Uri.parse(strI8) : null;
                                        String strI9 = i(strQ, f6191q0, null, map);
                                        long jM2 = strI9 != null ? G.M(G.P(strI9)) : -9223372036854775807L;
                                        String strI10 = i(strQ, f6195s0, null, map);
                                        long jM3 = strI10 != null ? G.M(G.P(strI10)) : -9223372036854775807L;
                                        ArrayList arrayList19 = new ArrayList();
                                        i8 = i27;
                                        String strI11 = i(strQ, f6193r0, null, map);
                                        if (strI11 != null) {
                                            String str22 = G.f2730a;
                                            String[] strArrSplit4 = strI11.split(",", -1);
                                            int length = strArrSplit4.length;
                                            int i28 = 0;
                                            while (i28 < length) {
                                                int i29 = i28;
                                                String strTrim = strArrSplit4[i28].trim();
                                                strTrim.getClass();
                                                switch (strTrim.hashCode()) {
                                                    case 79491:
                                                        i10 = length;
                                                        if (strTrim.equals("PRE")) {
                                                            b6 = 0;
                                                        } else {
                                                            b6 = -1;
                                                        }
                                                        break;
                                                    case 2430593:
                                                        i10 = length;
                                                        if (strTrim.equals("ONCE")) {
                                                            b6 = 1;
                                                        } else {
                                                            b6 = -1;
                                                        }
                                                        break;
                                                    case 2461856:
                                                        i10 = length;
                                                        if (strTrim.equals("POST")) {
                                                            b6 = 2;
                                                        } else {
                                                            b6 = -1;
                                                        }
                                                        break;
                                                    default:
                                                        i10 = length;
                                                        b6 = -1;
                                                        break;
                                                }
                                                switch (b6) {
                                                    case 0:
                                                    case 1:
                                                    case 2:
                                                        arrayList19.add(strTrim);
                                                        break;
                                                }
                                                i28 = i29 + 1;
                                                length = i10;
                                            }
                                        }
                                        iVar2 = iVar10;
                                        String str23 = str6;
                                        double dG4 = g(strQ, f6137A, -1.0d);
                                        long j38 = dG4 >= 0.0d ? (long) (dG4 * 1000000.0d) : -9223372036854775807L;
                                        double dG5 = g(strQ, f6197t0, -1.0d);
                                        long j39 = dG5 >= 0.0d ? (long) (dG5 * 1000000.0d) : -9223372036854775807L;
                                        boolean zF5 = f(strQ, f6198u0);
                                        str2 = str23;
                                        ArrayList arrayList20 = arrayList6;
                                        double dG6 = g(strQ, f6203x0, Double.MIN_VALUE);
                                        long j40 = dG6 != Double.MIN_VALUE ? (long) (dG6 * 1000000.0d) : -9223372036854775807L;
                                        ArrayList arrayList21 = arrayList20;
                                        double dG7 = g(strQ, f6204y0, -1.0d);
                                        long j41 = dG7 >= 0.0d ? (long) (dG7 * 1000000.0d) : -9223372036854775807L;
                                        ArrayList arrayList22 = new ArrayList();
                                        String strI12 = i(strQ, f6206z0, null, map);
                                        if (strI12 != null) {
                                            String str24 = G.f2730a;
                                            String[] strArrSplit5 = strI12.split(",", -1);
                                            int length2 = strArrSplit5.length;
                                            int i30 = 0;
                                            while (i30 < length2) {
                                                int i31 = i30;
                                                String strTrim2 = strArrSplit5[i30].trim();
                                                strTrim2.getClass();
                                                ArrayList arrayList23 = arrayList21;
                                                if (strTrim2.equals("IN") || strTrim2.equals("OUT")) {
                                                    arrayList22.add(strTrim2);
                                                }
                                                i30 = i31 + 1;
                                                arrayList21 = arrayList23;
                                            }
                                        }
                                        arrayList2 = arrayList21;
                                        ArrayList arrayList24 = new ArrayList();
                                        String strI13 = i(strQ, f6138A0, null, map);
                                        if (strI13 != null) {
                                            String str25 = G.f2730a;
                                            String[] strArrSplit6 = strI13.split(",", -1);
                                            int length3 = strArrSplit6.length;
                                            int i32 = 0;
                                            while (i32 < length3) {
                                                String strTrim3 = strArrSplit6[i32].trim();
                                                strTrim3.getClass();
                                                String[] strArr = strArrSplit6;
                                                if (strTrim3.equals("JUMP") || strTrim3.equals("SKIP")) {
                                                    arrayList24.add(strTrim3);
                                                }
                                                i32++;
                                                strArrSplit6 = strArr;
                                            }
                                        }
                                        String strI14 = i(strQ, f6140B0, null, map);
                                        Boolean boolValueOf = strI14 != null ? Boolean.valueOf(!strI14.equals("NO")) : null;
                                        String strI15 = i(strQ, f6142C0, null, map);
                                        if (strI15 != null) {
                                            str4 = "RANGE";
                                            if (!strI15.equals("RANGE")) {
                                                str4 = "POINT";
                                                if (!strI15.equals(str4)) {
                                                    str4 = null;
                                                }
                                            }
                                        } else {
                                            str4 = null;
                                        }
                                        String strI16 = i(strQ, f6144D0, null, map);
                                        if (strI16 != null) {
                                            str5 = "PRIMARY";
                                            if (!strI16.equals("PRIMARY")) {
                                                str5 = "HIGHLIGHT";
                                                if (!strI16.equals(str5)) {
                                                    str5 = null;
                                                }
                                            }
                                        } else {
                                            str5 = null;
                                        }
                                        treeMap = treeMap2;
                                        str3 = str7;
                                        double dG8 = g(strQ, f6146E0, -1.0d);
                                        long j42 = dG8 >= 0.0d ? (long) (dG8 * 1000000.0d) : -9223372036854775807L;
                                        double dG9 = g(strQ, f6148F0, -1.0d);
                                        long j43 = dG9 >= 0.0d ? (long) (dG9 * 1000000.0d) : -9223372036854775807L;
                                        String strI17 = i(strQ, f6150G0, null, map);
                                        ArrayList arrayList25 = new ArrayList();
                                        String strSubstring = strQ.substring(17);
                                        Matcher matcher3 = f6154I0.matcher(strSubstring);
                                        while (matcher3.find()) {
                                            String strGroup2 = matcher3.group();
                                            strGroup2.getClass();
                                            switch (strGroup2.hashCode()) {
                                                case -2136701954:
                                                    matcher = matcher3;
                                                    if (strGroup2.equals("X-SNAP=")) {
                                                        b5 = 0;
                                                    } else {
                                                        b5 = -1;
                                                    }
                                                    break;
                                                case -1843050726:
                                                    matcher = matcher3;
                                                    if (strGroup2.equals("X-CONTENT-MAY-VARY=")) {
                                                        b5 = 1;
                                                    } else {
                                                        b5 = -1;
                                                    }
                                                    break;
                                                case -148960310:
                                                    matcher = matcher3;
                                                    if (strGroup2.equals("X-PLAYOUT-LIMIT=")) {
                                                        b5 = 2;
                                                    } else {
                                                        b5 = -1;
                                                    }
                                                    break;
                                                case -36345757:
                                                    matcher = matcher3;
                                                    if (strGroup2.equals("X-TIMELINE-STYLE=")) {
                                                        b5 = 3;
                                                    } else {
                                                        b5 = -1;
                                                    }
                                                    break;
                                                case 397239341:
                                                    matcher = matcher3;
                                                    if (strGroup2.equals("X-ASSET-LIST=")) {
                                                        b5 = 4;
                                                    } else {
                                                        b5 = -1;
                                                    }
                                                    break;
                                                case 850193465:
                                                    matcher = matcher3;
                                                    if (strGroup2.equals("X-TIMELINE-OCCUPIES=")) {
                                                        b5 = 5;
                                                    } else {
                                                        b5 = -1;
                                                    }
                                                    break;
                                                case 1065650400:
                                                    matcher = matcher3;
                                                    if (strGroup2.equals("X-SKIP-CONTROL-DURATION=")) {
                                                        b5 = 6;
                                                    } else {
                                                        b5 = -1;
                                                    }
                                                    break;
                                                case 1274498945:
                                                    matcher = matcher3;
                                                    if (strGroup2.equals("X-SKIP-CONTROL-OFFSET=")) {
                                                        b5 = 7;
                                                    } else {
                                                        b5 = -1;
                                                    }
                                                    break;
                                                case 1472528844:
                                                    matcher = matcher3;
                                                    if (strGroup2.equals("X-RESTRICT=")) {
                                                        b5 = 8;
                                                    } else {
                                                        b5 = -1;
                                                    }
                                                    break;
                                                case 1748487807:
                                                    matcher = matcher3;
                                                    if (strGroup2.equals("X-RESUME-OFFSET=")) {
                                                        b5 = 9;
                                                    } else {
                                                        b5 = -1;
                                                    }
                                                    break;
                                                case 1814205923:
                                                    matcher = matcher3;
                                                    if (strGroup2.equals("X-ASSET-URI=")) {
                                                        b5 = 10;
                                                    } else {
                                                        b5 = -1;
                                                    }
                                                    break;
                                                case 2080546752:
                                                    matcher = matcher3;
                                                    if (strGroup2.equals("X-SKIP-CONTROL-LABEL-ID=")) {
                                                        b5 = 11;
                                                    } else {
                                                        b5 = -1;
                                                    }
                                                    break;
                                                default:
                                                    matcher = matcher3;
                                                    b5 = -1;
                                                    break;
                                            }
                                            switch (b5) {
                                                case 0:
                                                case 1:
                                                case 2:
                                                case 3:
                                                case 4:
                                                case j.STRING_FIELD_NUMBER /* 5 */:
                                                case j.STRING_SET_FIELD_NUMBER /* 6 */:
                                                case j.DOUBLE_FIELD_NUMBER /* 7 */:
                                                case 8:
                                                case 9:
                                                case 10:
                                                case 11:
                                                    str4 = str4;
                                                    str5 = str5;
                                                    break;
                                                default:
                                                    String strSubstring2 = strGroup2.substring(0, strGroup2.length() - 1);
                                                    String strC = p066q.a.c(strSubstring2, "=");
                                                    int length4 = strC.length() + strSubstring.indexOf(strC);
                                                    String strSubstring3 = strSubstring.substring(length4, (strSubstring.length() == length4 + 1 ? 1 : 2) + length4);
                                                    if (strSubstring3.startsWith("\"")) {
                                                        dVar = new d(strSubstring2, 0, j(strSubstring, Pattern.compile(strSubstring2 + "=\"((?:.|\f)+?)\""), map));
                                                    } else if (strSubstring3.equals("0x") || strSubstring3.equals("0X")) {
                                                        dVar = new d(strSubstring2, 1, j(strSubstring, Pattern.compile(strSubstring2 + "=(0[xX][A-F0-9]+)"), map));
                                                    } else {
                                                        dVar = new d(strSubstring2, Double.parseDouble(j(strSubstring, Pattern.compile(strSubstring2 + "=([\\d\\.]+)\\b"), Collections.EMPTY_MAP)));
                                                    }
                                                    arrayList25.add(dVar);
                                                    break;
                                            }
                                            str4 = str4;
                                            matcher3 = matcher;
                                            strI17 = strI17;
                                            str5 = str5;
                                            arrayList4 = arrayList4;
                                        }
                                        arrayList3 = arrayList4;
                                        String str26 = strI17;
                                        String str27 = str4;
                                        String str28 = str5;
                                        linkedHashMap = linkedHashMap4;
                                        e eVar2 = linkedHashMap.containsKey(strJ8) ? (e) linkedHashMap.get(strJ8) : new e(strJ8);
                                        if (uri4 == null) {
                                            eVar2.getClass();
                                        } else {
                                            Uri uri6 = eVar2.f6051c;
                                            if (uri6 != null) {
                                                a.n(uri6.equals(uri4), "Can't change assetUri from %s to %s", eVar2.f6051c, uri4);
                                            }
                                            eVar2.f6051c = uri4;
                                        }
                                        if (uri5 != null) {
                                            Uri uri7 = eVar2.d;
                                            if (uri7 != null) {
                                                a.n(uri7.equals(uri5), "Can't change assetListUri from %s to %s", eVar2.d, uri5);
                                            }
                                            eVar2.d = uri5;
                                        }
                                        if (jM2 != -9223372036854775807L) {
                                            long j44 = eVar2.f6052e;
                                            if (j44 != -9223372036854775807L) {
                                                a.l(j44 == jM2, "Can't change startDateUnixUs from %s to %s", j44, jM2);
                                            }
                                            eVar2.f6052e = jM2;
                                        }
                                        if (jM3 != -9223372036854775807L) {
                                            long j45 = eVar2.f6053f;
                                            if (j45 != -9223372036854775807L) {
                                                a.l(j45 == jM3, "Can't change endDateUnixUs from %s to %s", j45, jM3);
                                            }
                                            eVar2.f6053f = jM3;
                                        }
                                        if (j38 != -9223372036854775807L) {
                                            long j46 = eVar2.g;
                                            if (j46 != -9223372036854775807L) {
                                                a.l(j46 == j38, "Can't change durationUs from %s to %s", j46, j38);
                                            }
                                            eVar2.g = j38;
                                        }
                                        if (j39 != -9223372036854775807L) {
                                            long j47 = eVar2.f6054h;
                                            if (j47 != -9223372036854775807L) {
                                                a.l(j47 == j39, "Can't change plannedDurationUs from %s to %s", j47, j39);
                                            }
                                            eVar2.f6054h = j39;
                                        }
                                        if (arrayList19.isEmpty()) {
                                            str27 = str27;
                                        } else {
                                            if (eVar2.f6055i.isEmpty()) {
                                                str27 = str27;
                                            } else {
                                                boolean zEquals = eVar2.f6055i.equals(arrayList19);
                                                StringBuilder sb = new StringBuilder("Can't change cue from ");
                                                ArrayList arrayList26 = eVar2.f6055i;
                                                StringBuilder sb2 = new StringBuilder();
                                                Iterator it2 = arrayList26.iterator();
                                                if (it2.hasNext()) {
                                                    Object next = it2.next();
                                                    while (true) {
                                                        sb2.append((CharSequence) next);
                                                        if (it2.hasNext()) {
                                                            sb2.append((CharSequence) ", ");
                                                            next = it2.next();
                                                        }
                                                    }
                                                }
                                                sb.append(sb2.toString());
                                                sb.append(" to ");
                                                StringBuilder sb3 = new StringBuilder();
                                                Iterator it3 = arrayList19.iterator();
                                                if (it3.hasNext()) {
                                                    while (true) {
                                                        sb3.append((CharSequence) it3.next());
                                                        if (it3.hasNext()) {
                                                            sb3.append((CharSequence) ", ");
                                                        }
                                                    }
                                                }
                                                sb.append(sb3.toString());
                                                a.h(sb.toString(), zEquals);
                                            }
                                            eVar2.f6055i = arrayList19;
                                        }
                                        if (zF5) {
                                            eVar2.f6056j = true;
                                        }
                                        if (j40 != -9223372036854775807L) {
                                            long j48 = eVar2.f6057k;
                                            if (j48 != -9223372036854775807L) {
                                                a.l(j48 == j40, "Can't change resumeOffsetUs from %s to %s", j48, j40);
                                            }
                                            eVar2.f6057k = j40;
                                        }
                                        if (j41 != -9223372036854775807L) {
                                            long j49 = eVar2.f6058l;
                                            if (j49 != -9223372036854775807L) {
                                                a.l(j49 == j41, "Can't change playoutLimitUs from %s to %s", j49, j41);
                                            }
                                            eVar2.f6058l = j41;
                                        }
                                        if (!arrayList22.isEmpty()) {
                                            if (!eVar2.f6059m.isEmpty()) {
                                                boolean zEquals2 = eVar2.f6059m.equals(arrayList22);
                                                StringBuilder sb4 = new StringBuilder("Can't change snapTypes from ");
                                                ArrayList arrayList27 = eVar2.f6059m;
                                                StringBuilder sb5 = new StringBuilder();
                                                Iterator it4 = arrayList27.iterator();
                                                if (it4.hasNext()) {
                                                    while (true) {
                                                        sb5.append((CharSequence) it4.next());
                                                        if (it4.hasNext()) {
                                                            sb5.append((CharSequence) ", ");
                                                        }
                                                    }
                                                }
                                                sb4.append(sb5.toString());
                                                sb4.append(" to ");
                                                StringBuilder sb6 = new StringBuilder();
                                                Iterator it5 = arrayList22.iterator();
                                                if (it5.hasNext()) {
                                                    while (true) {
                                                        sb6.append((CharSequence) it5.next());
                                                        if (it5.hasNext()) {
                                                            sb6.append((CharSequence) ", ");
                                                        }
                                                    }
                                                }
                                                sb4.append(sb6.toString());
                                                a.h(sb4.toString(), zEquals2);
                                            }
                                            eVar2.f6059m = arrayList22;
                                        }
                                        eVar2.getClass();
                                        if (!arrayList24.isEmpty()) {
                                            if (!eVar2.n.isEmpty()) {
                                                boolean zEquals3 = eVar2.n.equals(arrayList24);
                                                StringBuilder sb7 = new StringBuilder("Can't change restrictions from ");
                                                ArrayList arrayList28 = eVar2.n;
                                                StringBuilder sb8 = new StringBuilder();
                                                Iterator it6 = arrayList28.iterator();
                                                if (it6.hasNext()) {
                                                    while (true) {
                                                        sb8.append((CharSequence) it6.next());
                                                        if (it6.hasNext()) {
                                                            sb8.append((CharSequence) ", ");
                                                        }
                                                    }
                                                }
                                                sb7.append(sb8.toString());
                                                sb7.append(" to ");
                                                StringBuilder sb9 = new StringBuilder();
                                                Iterator it7 = arrayList24.iterator();
                                                if (it7.hasNext()) {
                                                    while (true) {
                                                        sb9.append((CharSequence) it7.next());
                                                        if (it7.hasNext()) {
                                                            sb9.append((CharSequence) ", ");
                                                        }
                                                    }
                                                }
                                                sb7.append(sb9.toString());
                                                a.h(sb7.toString(), zEquals3);
                                            }
                                            eVar2.n = arrayList24;
                                        }
                                        HashMap map5 = eVar2.f6050b;
                                        if (!arrayList25.isEmpty()) {
                                            for (int i33 = 0; i33 < arrayList25.size(); i33++) {
                                                d dVar2 = (d) arrayList25.get(i33);
                                                String str29 = dVar2.f6046a;
                                                d dVar3 = (d) map5.get(str29);
                                                if (dVar3 != null) {
                                                    boolean zEquals4 = dVar3.equals(dVar2);
                                                    Object[] objArr = {str29, dVar3.d, Double.valueOf(dVar3.f6048c), dVar2.d, Double.valueOf(dVar2.f6048c)};
                                                    if (!zEquals4) {
                                                        throw new IllegalArgumentException(d4.a.A("Can't change %s from %s %s to %s %s", objArr));
                                                    }
                                                }
                                                map5.put(str29, dVar2);
                                            }
                                        }
                                        if (boolValueOf != null) {
                                            Boolean bool2 = eVar2.f6060o;
                                            if (bool2 != null) {
                                                a.n(bool2.equals(boolValueOf), "Can't change contentMayVary from %s to %s", eVar2.f6060o, boolValueOf);
                                            }
                                            eVar2.f6060o = boolValueOf;
                                        }
                                        if (str27 != null) {
                                            String str30 = eVar2.f6061p;
                                            String str31 = str27;
                                            if (str30 != null) {
                                                a.n(str30.equals(str31), "Can't change timelineOccupies from %s to %s", eVar2.f6061p, str31);
                                            }
                                            eVar2.f6061p = str31;
                                        }
                                        if (str28 != null) {
                                            String str32 = eVar2.f6062q;
                                            if (str32 != null) {
                                                a.n(str32.equals(str28), "Can't change timelineStyle from %s to %s", eVar2.f6062q, str28);
                                            }
                                            eVar2.f6062q = str28;
                                        }
                                        if (j42 != -9223372036854775807L) {
                                            long j50 = eVar2.f6063r;
                                            if (j50 != -9223372036854775807L) {
                                                a.l(j50 == j42, "Can't change skipControlOffsetUs from %s to %s", j50, j42);
                                            }
                                            eVar2.f6063r = j42;
                                        }
                                        if (j43 != -9223372036854775807L) {
                                            long j51 = eVar2.f6064s;
                                            if (j51 != -9223372036854775807L) {
                                                a.l(j51 == j43, "Can't change skipControlDurationUs from %s to %s", j51, j43);
                                            }
                                            eVar2.f6064s = j43;
                                        }
                                        if (str26 != null) {
                                            String str33 = eVar2.f6065t;
                                            if (str33 != null) {
                                                a.n(str33.equals(str26), "Can't change skipControlLabelId from %s to %s", eVar2.f6065t, str26);
                                            }
                                            eVar2.f6065t = str26;
                                        }
                                        linkedHashMap.put(strJ8, eVar2);
                                    } else {
                                        i8 = i27;
                                        arrayList3 = arrayList4;
                                        arrayList5 = arrayList5;
                                        arrayList2 = arrayList6;
                                        treeMap = treeMap2;
                                        str3 = str7;
                                        iVar2 = iVar10;
                                        str2 = str6;
                                        linkedHashMap = linkedHashMap4;
                                        if (!strQ.startsWith("#")) {
                                            String hexString3 = strJ == null ? null : str15 != null ? str15 : Long.toHexString(j9);
                                            long j52 = j9 + 1;
                                            String strK = k(strQ, map);
                                            map2 = map2;
                                            i iVar11 = (i) map2.get(strK);
                                            if (j12 == -1) {
                                                iVar3 = iVar11;
                                                j7 = 0;
                                            } else if (z8 && iVar2 == null && iVar11 == null) {
                                                i iVar12 = new i(strK, 0L, j7, null, null);
                                                map2.put(strK, iVar12);
                                                iVar3 = iVar12;
                                            } else {
                                                iVar3 = iVar11;
                                                j7 = j7;
                                            }
                                            if (c0087l3 != null || treeMap.isEmpty()) {
                                                str7 = str3;
                                                i9 = 0;
                                            } else {
                                                i9 = 0;
                                                C0086k[] c0086kArr3 = (C0086k[]) treeMap.values().toArray(new C0086k[0]);
                                                str7 = str3;
                                                C0087l c0087l7 = new C0087l(str7, true, c0086kArr3);
                                                if (c0087lB2 == null) {
                                                    c0087lB = b(str7, c0086kArr3);
                                                    c0087l3 = c0087l7;
                                                } else {
                                                    c0087l3 = c0087l7;
                                                }
                                                if (iVar2 != null) {
                                                    iVar4 = iVar2;
                                                } else {
                                                    iVar4 = iVar3;
                                                }
                                                long j53 = j8;
                                                C0087l c0087l8 = c0087l3;
                                                j4 = j7;
                                                long j54 = jLongValue;
                                                String str34 = hexString3;
                                                String str35 = strJ;
                                                strJ = str35;
                                                arrayList3.add(new i(strK, iVar4, strI, j54, i8, j53, c0087l8, str35, str34, j4, j12, i16, arrayList5));
                                                j10 = j53 + j54;
                                                ArrayList arrayList29 = new ArrayList();
                                                if (j12 != -1) {
                                                    j7 = j4 + j12;
                                                } else {
                                                    j7 = j4;
                                                }
                                                j9 = j52;
                                                c0087lB2 = c0087lB;
                                                i15 = i9;
                                                i16 = i15;
                                                arrayList5 = arrayList29;
                                                i14 = i8;
                                                c0087l3 = c0087l8;
                                                j8 = j10;
                                                iVar5 = iVar2;
                                                str6 = str2;
                                                strI = str6;
                                                jLongValue = 0;
                                                j12 = -1;
                                                arrayList7 = arrayList7;
                                                str8 = str15;
                                                arrayList6 = arrayList2;
                                                treeMap2 = treeMap;
                                                oVar2 = oVar;
                                                lVar2 = lVar;
                                                linkedHashMap2 = linkedHashMap;
                                                arrayList4 = arrayList3;
                                            }
                                            c0087lB = c0087lB2;
                                            if (iVar2 != null) {
                                                iVar4 = iVar2;
                                            } else {
                                                iVar4 = iVar3;
                                            }
                                            long j55 = j8;
                                            C0087l c0087l9 = c0087l3;
                                            j4 = j7;
                                            long j56 = jLongValue;
                                            String str36 = hexString3;
                                            String str37 = strJ;
                                            strJ = str37;
                                            arrayList3.add(new i(strK, iVar4, strI, j56, i8, j55, c0087l9, str37, str36, j4, j12, i16, arrayList5));
                                            j10 = j55 + j56;
                                            ArrayList arrayList210 = new ArrayList();
                                            if (j12 != -1) {
                                                j7 = j4 + j12;
                                            } else {
                                                j7 = j4;
                                            }
                                            j9 = j52;
                                            c0087lB2 = c0087lB;
                                            i15 = i9;
                                            i16 = i15;
                                            arrayList5 = arrayList210;
                                            i14 = i8;
                                            c0087l3 = c0087l9;
                                            j8 = j10;
                                            iVar5 = iVar2;
                                            str6 = str2;
                                            strI = str6;
                                            jLongValue = 0;
                                            j12 = -1;
                                            arrayList7 = arrayList7;
                                            str8 = str15;
                                            arrayList6 = arrayList2;
                                            treeMap2 = treeMap;
                                            oVar2 = oVar;
                                            lVar2 = lVar;
                                            linkedHashMap2 = linkedHashMap;
                                            arrayList4 = arrayList3;
                                        }
                                        gVar = gVar;
                                    }
                                    i4 = i8;
                                    arrayList5 = arrayList5;
                                    str7 = str3;
                                    arrayList = arrayList3;
                                    i5 = 0;
                                    oVar2 = oVar;
                                    lVar2 = lVar;
                                    linkedHashMap2 = linkedHashMap;
                                    i15 = i5;
                                    strI = strI;
                                    jLongValue = jLongValue;
                                    j8 = j8;
                                    j7 = j7;
                                    iVar5 = iVar2;
                                    str6 = str2;
                                    arrayList7 = arrayList7;
                                    str8 = str15;
                                    arrayList6 = arrayList2;
                                    treeMap2 = treeMap;
                                    arrayList4 = arrayList;
                                    i14 = i4;
                                    gVar = gVar;
                                }
                                oVar2 = oVar;
                                lVar2 = lVar;
                            }
                            linkedHashMap2 = linkedHashMap4;
                        }
                        arrayList = arrayList4;
                        arrayList2 = arrayList6;
                        treeMap = treeMap2;
                        str2 = str6;
                        iVar2 = iVar5;
                        i4 = i14;
                        i5 = i15;
                        linkedHashMap = linkedHashMap4;
                        oVar2 = oVar;
                        lVar2 = lVar;
                        linkedHashMap2 = linkedHashMap;
                        i15 = i5;
                        strI = strI;
                        jLongValue = jLongValue;
                        j8 = j8;
                        j7 = j7;
                        iVar5 = iVar2;
                        str6 = str2;
                        arrayList7 = arrayList7;
                        str8 = str15;
                        arrayList6 = arrayList2;
                        treeMap2 = treeMap;
                        arrayList4 = arrayList;
                        i14 = i4;
                        gVar = gVar;
                    }
                    str8 = str15;
                    linkedHashMap2 = linkedHashMap4;
                }
            }
            gVar = gVar;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:102:0x024c  */
    /* JADX WARN: Code duplicated, block: B:103:0x0251  */
    /* JADX WARN: Code duplicated, block: B:106:0x026d  */
    /* JADX WARN: Code duplicated, block: B:108:0x0278  */
    /* JADX WARN: Code duplicated, block: B:110:0x027e  */
    /* JADX WARN: Code duplicated, block: B:113:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:162:0x046b  */
    /* JADX WARN: Code duplicated, block: B:251:0x02f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:256:0x01f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:78:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:79:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:81:0x01da  */
    /* JADX WARN: Code duplicated, block: B:83:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:85:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:90:0x0204  */
    /* JADX WARN: Code duplicated, block: B:92:0x020a  */
    /* JADX WARN: Code duplicated, block: B:93:0x021e  */
    /* JADX WARN: Code duplicated, block: B:96:0x0228  */
    /* JADX WARN: Code duplicated, block: B:99:0x0241  */
    /* JADX WARN: Instruction removed from duplicated block: B:92:0x020a, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v44 */
    /* JADX WARN: Type inference failed for: r0v45 */
    public static o e(i iVar, String str) throws IOException {
        int i4;
        ArrayList arrayList;
        n nVar;
        String strD;
        ArrayList arrayList2;
        int i5;
        String str2;
        n nVar2;
        String strD2;
        n nVar3;
        int i6;
        int i7;
        String str3;
        String str4;
        String strV;
        String strI;
        int i8;
        int i9;
        String strI2;
        float f3;
        Uri uriQ;
        Uri uri;
        ArrayList arrayList3;
        String[] strArrW;
        StringBuilder sb;
        int length;
        int i10;
        String string;
        String str5;
        String str6 = str;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        ArrayList arrayList10 = new ArrayList();
        ArrayList arrayList11 = new ArrayList();
        boolean z4 = false;
        boolean z5 = false;
        while (true) {
            boolean zM = iVar.M();
            Pattern pattern = f6168X;
            ArrayList arrayList12 = arrayList8;
            boolean z6 = z4;
            Pattern pattern2 = f6173c0;
            boolean z7 = z5;
            if (!zM) {
                ArrayList arrayList13 = arrayList9;
                ArrayList arrayList14 = arrayList5;
                ArrayList arrayList15 = arrayList6;
                ArrayList arrayList16 = arrayList7;
                ArrayList arrayList17 = arrayList11;
                ArrayList arrayList18 = arrayList10;
                ArrayList arrayList19 = new ArrayList();
                HashSet hashSet = new HashSet();
                int i11 = 0;
                HashMap map3 = map;
                while (i11 < arrayList4.size()) {
                    n nVar4 = (n) arrayList4.get(i11);
                    Uri uri2 = nVar4.f6122a;
                    C0091p c0091p = nVar4.f6123b;
                    if (hashSet.add(uri2)) {
                        a.u(c0091p.f2264l == null);
                        ArrayList arrayList20 = (ArrayList) map3.get(nVar4.f6122a);
                        arrayList20.getClass();
                        F f5 = new F(new t(null, null, arrayList20));
                        C0090o c0090oA = c0091p.a();
                        c0090oA.f2228k = f5;
                        arrayList19.add(new n(nVar4.f6122a, new C0091p(c0090oA), nVar4.f6124c, nVar4.d, nVar4.f6125e, nVar4.f6126f));
                    }
                    i11++;
                    map3 = map3;
                }
                int i12 = 0;
                List arrayList21 = null;
                C0091p c0091p2 = null;
                while (i12 < arrayList13.size()) {
                    ArrayList arrayList22 = arrayList13;
                    String str7 = (String) arrayList22.get(i12);
                    String strJ = j(str7, f6174d0, map2);
                    String strJ2 = j(str7, pattern2, map2);
                    C0090o c0090o = new C0090o();
                    int i13 = i12;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(strJ);
                    ArrayList arrayList23 = arrayList19;
                    sb2.append(":");
                    sb2.append(strJ2);
                    c0090o.f2220a = sb2.toString();
                    c0090o.f2221b = strJ2;
                    c0090o.f2229l = U.G.n("application/x-mpegURL");
                    boolean zF = f(str7, f6178h0);
                    ?? r4 = zF;
                    if (f(str7, f6179i0)) {
                        r4 = (zF ? 1 : 0) | 2;
                    }
                    int i14 = r4;
                    if (f(str7, f6177g0)) {
                        i14 = (r4 == true ? 1 : 0) | 4;
                    }
                    c0090o.f2223e = i14;
                    String strI3 = i(str7, f6175e0, null, map2);
                    if (TextUtils.isEmpty(strI3)) {
                        arrayList13 = arrayList22;
                        i4 = 0;
                    } else {
                        String str8 = G.f2730a;
                        String[] strArrSplit = strI3.split(",", -1);
                        i4 = G.m(strArrSplit, "public.accessibility.describes-video") ? 512 : 0;
                        arrayList13 = arrayList22;
                        if (G.m(strArrSplit, "public.accessibility.transcribes-spoken-dialog")) {
                            i4 |= 4096;
                        }
                        if (G.m(strArrSplit, "public.accessibility.describes-music-and-sound")) {
                            i4 |= 1024;
                        }
                        if (G.m(strArrSplit, "public.easy-to-read")) {
                            i4 |= 8192;
                        }
                    }
                    c0090o.f2224f = i4;
                    c0090o.d = i(str7, f6172b0, null, map2);
                    String strI4 = i(str7, pattern, null, map2);
                    Uri uriQ2 = strI4 == null ? null : AbstractC0126a.q(str6, strI4);
                    F f6 = new F(new t(strJ, strJ2, Collections.EMPTY_LIST));
                    switch (j(str7, f6170Z, map2)) {
                        case "SUBTITLES":
                            int i15 = 0;
                            while (true) {
                                if (i15 < arrayList4.size()) {
                                    nVar = (n) arrayList4.get(i15);
                                    if (!strJ.equals(nVar.f6125e)) {
                                        i15++;
                                    }
                                } else {
                                    nVar = null;
                                }
                            }
                            if (nVar != null) {
                                String strV2 = G.v(3, nVar.f6123b.f2263k);
                                c0090o.f2227j = strV2;
                                strD = U.G.d(strV2);
                            } else {
                                strD = null;
                            }
                            if (strD == null) {
                                strD = "text/vtt";
                            }
                            c0090o.f2230m = U.G.n(strD);
                            c0090o.f2228k = f6;
                            if (uriQ2 == null) {
                                arrayList = arrayList16;
                                AbstractC0126a.s("HlsPlaylistParser", "EXT-X-MEDIA tag with missing mandatory URI attribute: skipping");
                                break;
                            } else {
                                m mVar = new m(uriQ2, new C0091p(c0090o), strJ2);
                                arrayList = arrayList16;
                                arrayList.add(mVar);
                                break;
                            }
                            break;
                        case "CLOSED-CAPTIONS":
                            arrayList2 = arrayList15;
                            String strJ3 = j(str7, f6176f0, map2);
                            if (strJ3.startsWith("CC")) {
                                i5 = Integer.parseInt(strJ3.substring(2));
                                str2 = "application/cea-608";
                            } else {
                                i5 = Integer.parseInt(strJ3.substring(7));
                                str2 = "application/cea-708";
                            }
                            if (arrayList21 == null) {
                                arrayList21 = new ArrayList();
                            }
                            c0090o.f2230m = U.G.n(str2);
                            c0090o.f2216J = i5;
                            arrayList21.add(new C0091p(c0090o));
                            arrayList15 = arrayList2;
                            arrayList = arrayList16;
                            break;
                        case "AUDIO":
                            int i16 = 0;
                            while (true) {
                                if (i16 < arrayList4.size()) {
                                    nVar2 = (n) arrayList4.get(i16);
                                    int i17 = i16;
                                    if (!strJ.equals(nVar2.d)) {
                                        i16 = i17 + 1;
                                    }
                                } else {
                                    nVar2 = null;
                                }
                            }
                            if (nVar2 != null) {
                                String strV3 = G.v(1, nVar2.f6123b.f2263k);
                                c0090o.f2227j = strV3;
                                strD2 = U.G.d(strV3);
                            } else {
                                strD2 = null;
                            }
                            n nVar5 = nVar2;
                            String strI5 = i(str7, f6194s, null, map2);
                            if (strI5 != null) {
                                String str9 = G.f2730a;
                                c0090o.f2211E = Integer.parseInt(strI5.split("/", 2)[0]);
                                if ("audio/eac3".equals(strD2) && strI5.endsWith("/JOC")) {
                                    c0090o.f2227j = "ec+3";
                                    strD2 = "audio/eac3-joc";
                                }
                            }
                            c0090o.f2230m = U.G.n(strD2);
                            if (uriQ2 != null) {
                                c0090o.f2228k = f6;
                                arrayList15.add(new m(uriQ2, new C0091p(c0090o), strJ2));
                            } else {
                                arrayList2 = arrayList15;
                                if (nVar5 != null) {
                                    arrayList15 = arrayList2;
                                    c0091p2 = new C0091p(c0090o);
                                } else {
                                    arrayList15 = arrayList2;
                                }
                            }
                            arrayList = arrayList16;
                            break;
                        case "VIDEO":
                            int i18 = 0;
                            while (true) {
                                if (i18 < arrayList4.size()) {
                                    nVar3 = (n) arrayList4.get(i18);
                                    if (!strJ.equals(nVar3.f6124c)) {
                                        i18++;
                                    }
                                } else {
                                    nVar3 = null;
                                }
                            }
                            if (nVar3 != null) {
                                C0091p c0091p3 = nVar3.f6123b;
                                String strV4 = G.v(2, c0091p3.f2263k);
                                c0090o.f2227j = strV4;
                                c0090o.f2230m = U.G.n(U.G.d(strV4));
                                c0090o.f2236t = c0091p3.u;
                                c0090o.u = c0091p3.f2272v;
                                c0090o.x = c0091p3.y;
                            }
                            if (uriQ2 != null) {
                                c0090o.f2228k = f6;
                                arrayList14.add(new m(uriQ2, new C0091p(c0090o), strJ2));
                            }
                            arrayList = arrayList16;
                            break;
                        default:
                            arrayList = arrayList16;
                            break;
                    }
                    arrayList19 = arrayList23;
                    arrayList16 = arrayList;
                    i12 = i13 + 1;
                    str6 = str;
                }
                ArrayList arrayList24 = arrayList19;
                ArrayList arrayList25 = arrayList16;
                if (z6) {
                    arrayList21 = Collections.EMPTY_LIST;
                }
                return new o(str, arrayList17, arrayList24, arrayList14, arrayList15, arrayList25, arrayList12, c0091p2, arrayList21, z7, map2, arrayList18);
            }
            String strQ = iVar.Q();
            if (strQ.startsWith("#EXT")) {
                arrayList11.add(strQ);
            }
            boolean zStartsWith = strQ.startsWith("#EXT-X-I-FRAME-STREAM-INF");
            ArrayList arrayList26 = arrayList11;
            if (strQ.startsWith("#EXT-X-DEFINE")) {
                map2.put(j(strQ, pattern2, map2), j(strQ, f6184m0, map2));
            } else {
                if (strQ.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                    arrayList9 = arrayList9;
                    arrayList5 = arrayList5;
                    arrayList6 = arrayList6;
                    arrayList7 = arrayList7;
                    arrayList10 = arrayList10;
                    z4 = z6;
                    z5 = true;
                } else if (strQ.startsWith("#EXT-X-MEDIA")) {
                    arrayList9.add(strQ);
                } else if (strQ.startsWith("#EXT-X-SESSION-KEY")) {
                    C0086k c0086kC = c(strQ, i(strQ, f6166V, "identity", map2), map2);
                    if (c0086kC != null) {
                        String strJ4 = j(strQ, f6165U, map2);
                        arrayList10.add(new C0087l(("SAMPLE-AES-CENC".equals(strJ4) || "SAMPLE-AES-CTR".equals(strJ4)) ? "cenc" : "cbcs", true, c0086kC));
                    }
                } else {
                    if (strQ.startsWith("#EXT-X-STREAM-INF") || zStartsWith) {
                        boolean zContains = z6 | strQ.contains("CLOSED-CAPTIONS=NONE");
                        int i19 = zStartsWith ? 16384 : 0;
                        z6 = zContains;
                        int i20 = Integer.parseInt(j(strQ, f6192r, Collections.EMPTY_MAP));
                        Matcher matcher = f6183m.matcher(strQ);
                        if (matcher.find()) {
                            String strGroup = matcher.group(1);
                            strGroup.getClass();
                            i6 = Integer.parseInt(strGroup);
                        } else {
                            i6 = -1;
                        }
                        String strI6 = i(strQ, f6196t, null, map2);
                        String strI7 = i(strQ, u, null, map2);
                        String strI8 = i(strQ, f6199v, null, map2);
                        if (strI8 != null) {
                            String str10 = G.f2730a;
                            String[] strArrSplit2 = strI8.split(",", 2)[0].split("/", -1);
                            str3 = strArrSplit2[0];
                            if (strArrSplit2.length > 1) {
                                str4 = strArrSplit2[1];
                                arrayList9 = arrayList9;
                                i7 = 2;
                            } else {
                                i7 = 2;
                            }
                            strV = G.v(i7, strI7);
                            if (U.G.j(strV, str3) && (str3 == null || (strI6 != null && str4 != null && ((!strI6.equals("PQ") || str4.equals("db1p")) && ((!strI6.equals("SDR") || str4.equals("db2g")) && (!strI6.equals("HLG") || str4.startsWith("db4"))))))) {
                                if (str3 == null) {
                                    str3 = strV;
                                }
                                strArrW = G.W(strI7);
                                if (strArrW.length == 0) {
                                    string = null;
                                } else {
                                    sb = new StringBuilder();
                                    length = strArrW.length;
                                    i10 = 0;
                                    while (i10 < length) {
                                        str5 = strArrW[i10];
                                        String[] strArr = strArrW;
                                        int i21 = length;
                                        if (2 == U.G.h(U.G.d(str5))) {
                                            if (sb.length() > 0) {
                                                sb.append(",");
                                            }
                                            sb.append(str5);
                                        }
                                        i10++;
                                        length = i21;
                                        strArrW = strArr;
                                    }
                                    if (sb.length() > 0) {
                                        string = sb.toString();
                                    } else {
                                        string = null;
                                    }
                                }
                                if (string != null) {
                                    strI7 = str3 + "," + string;
                                } else {
                                    strI7 = str3;
                                }
                            }
                            strI = i(strQ, f6201w, null, map2);
                            if (strI != null) {
                                String[] strArrSplit3 = strI.split("x", -1);
                                i9 = Integer.parseInt(strArrSplit3[0]);
                                i8 = Integer.parseInt(strArrSplit3[1]);
                                if (i9 > 0 || i8 <= 0) {
                                    i8 = -1;
                                    i9 = -1;
                                }
                            } else {
                                i8 = -1;
                                i9 = -1;
                            }
                            strI2 = i(strQ, x, null, map2);
                            if (strI2 != null) {
                                f3 = Float.parseFloat(strI2);
                            } else {
                                f3 = -1.0f;
                            }
                            String strI9 = i(strQ, n, null, map2);
                            String strI10 = i(strQ, f6186o, null, map2);
                            String strI11 = i(strQ, f6188p, null, map2);
                            String strI12 = i(strQ, f6190q, null, map2);
                            if (zStartsWith) {
                                uriQ = AbstractC0126a.q(str6, j(strQ, pattern, map2));
                            } else {
                                if (iVar.M()) {
                                    throw H.b("#EXT-X-STREAM-INF must be followed by another line", null);
                                }
                                uriQ = AbstractC0126a.q(str6, k(iVar.Q(), map2));
                            }
                            uri = uriQ;
                            C0090o c0090o2 = new C0090o();
                            c0090o2.f2220a = Integer.toString(arrayList4.size());
                            c0090o2.f2229l = U.G.n("application/x-mpegURL");
                            c0090o2.f2227j = strI7;
                            c0090o2.f2225h = i6;
                            c0090o2.f2226i = i20;
                            c0090o2.f2236t = i9;
                            c0090o2.u = i8;
                            c0090o2.x = f3;
                            c0090o2.f2224f = i19;
                            arrayList4.add(new n(uri, new C0091p(c0090o2), strI9, strI10, strI11, strI12));
                            arrayList3 = (ArrayList) map.get(uri);
                            if (arrayList3 == null) {
                                arrayList3 = new ArrayList();
                                map.put(uri, arrayList3);
                            }
                            arrayList3.add(new s(i6, i20, strI9, strI10, strI11, strI12));
                        } else {
                            i7 = 2;
                            str3 = null;
                        }
                        str4 = null;
                        strV = G.v(i7, strI7);
                        if (U.G.j(strV, str3)) {
                            if (str3 == null) {
                                str3 = strV;
                            }
                            strArrW = G.W(strI7);
                            if (strArrW.length == 0) {
                                string = null;
                            } else {
                                sb = new StringBuilder();
                                length = strArrW.length;
                                i10 = 0;
                                while (i10 < length) {
                                    str5 = strArrW[i10];
                                    String[] strArr2 = strArrW;
                                    int i22 = length;
                                    if (2 == U.G.h(U.G.d(str5))) {
                                        if (sb.length() > 0) {
                                            sb.append(",");
                                        }
                                        sb.append(str5);
                                    }
                                    i10++;
                                    length = i22;
                                    strArrW = strArr2;
                                }
                                if (sb.length() > 0) {
                                    string = sb.toString();
                                } else {
                                    string = null;
                                }
                            }
                            if (string != null) {
                                strI7 = str3 + "," + string;
                            } else {
                                strI7 = str3;
                            }
                        }
                        strI = i(strQ, f6201w, null, map2);
                        if (strI != null) {
                            String[] strArrSplit4 = strI.split("x", -1);
                            i9 = Integer.parseInt(strArrSplit4[0]);
                            i8 = Integer.parseInt(strArrSplit4[1]);
                            if (i9 > 0) {
                                i8 = -1;
                                i9 = -1;
                            } else {
                                i8 = -1;
                                i9 = -1;
                            }
                        } else {
                            i8 = -1;
                            i9 = -1;
                        }
                        strI2 = i(strQ, x, null, map2);
                        if (strI2 != null) {
                            f3 = Float.parseFloat(strI2);
                        } else {
                            f3 = -1.0f;
                        }
                        String strI13 = i(strQ, n, null, map2);
                        String strI14 = i(strQ, f6186o, null, map2);
                        String strI15 = i(strQ, f6188p, null, map2);
                        String strI16 = i(strQ, f6190q, null, map2);
                        if (zStartsWith) {
                            uriQ = AbstractC0126a.q(str6, j(strQ, pattern, map2));
                        } else {
                            if (iVar.M()) {
                                throw H.b("#EXT-X-STREAM-INF must be followed by another line", null);
                            }
                            uriQ = AbstractC0126a.q(str6, k(iVar.Q(), map2));
                        }
                        uri = uriQ;
                        C0090o c0090o3 = new C0090o();
                        c0090o3.f2220a = Integer.toString(arrayList4.size());
                        c0090o3.f2229l = U.G.n("application/x-mpegURL");
                        c0090o3.f2227j = strI7;
                        c0090o3.f2225h = i6;
                        c0090o3.f2226i = i20;
                        c0090o3.f2236t = i9;
                        c0090o3.u = i8;
                        c0090o3.x = f3;
                        c0090o3.f2224f = i19;
                        arrayList4.add(new n(uri, new C0091p(c0090o3), strI13, strI14, strI15, strI16));
                        arrayList3 = (ArrayList) map.get(uri);
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                            map.put(uri, arrayList3);
                        }
                        arrayList3.add(new s(i6, i20, strI13, strI14, strI15, strI16));
                    }
                    z4 = z6;
                    z5 = z7;
                }
                arrayList8 = arrayList12;
                arrayList11 = arrayList26;
                arrayList10 = arrayList10;
                arrayList7 = arrayList7;
                arrayList6 = arrayList6;
                arrayList5 = arrayList5;
                arrayList9 = arrayList9;
            }
            arrayList9 = arrayList9;
            z4 = z6;
            z5 = z7;
            arrayList8 = arrayList12;
            arrayList11 = arrayList26;
            arrayList10 = arrayList10;
            arrayList7 = arrayList7;
            arrayList6 = arrayList6;
            arrayList5 = arrayList5;
            arrayList9 = arrayList9;
        }
    }

    public static boolean f(String str, Pattern pattern) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            return "YES".equals(matcher.group(1));
        }
        return false;
    }

    public static double g(String str, Pattern pattern, double d) {
        Matcher matcher = pattern.matcher(str);
        if (!matcher.find()) {
            return d;
        }
        String strGroup = matcher.group(1);
        strGroup.getClass();
        return Double.parseDouble(strGroup);
    }

    public static long h(String str, Pattern pattern) {
        Matcher matcher = pattern.matcher(str);
        if (!matcher.find()) {
            return -1L;
        }
        String strGroup = matcher.group(1);
        strGroup.getClass();
        return Long.parseLong(strGroup);
    }

    public static String i(String str, Pattern pattern, String str2, Map map) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            str2 = matcher.group(1);
            str2.getClass();
        }
        return (map.isEmpty() || str2 == null) ? str2 : k(str2, map);
    }

    public static String j(String str, Pattern pattern, Map map) throws H {
        String strI = i(str, pattern, null, map);
        if (strI != null) {
            return strI;
        }
        throw H.b("Couldn't match " + pattern.pattern() + " in " + str, null);
    }

    public static String k(String str, Map map) {
        Matcher matcher = f6152H0.matcher(str);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            String strGroup = matcher.group(1);
            if (map.containsKey(strGroup)) {
                matcher.appendReplacement(stringBuffer, Matcher.quoteReplacement((String) map.get(strGroup)));
            }
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003f A[Catch: all -> 0x0096, TryCatch #0 {all -> 0x0096, blocks: (B:3:0x000f, B:5:0x0018, B:7:0x0020, B:10:0x0029, B:32:0x0069, B:34:0x006f, B:37:0x007a, B:39:0x0082, B:44:0x0098, B:46:0x00a0, B:48:0x00a8, B:50:0x00b0, B:52:0x00b8, B:54:0x00c0, B:56:0x00c8, B:58:0x00d0, B:61:0x00d9, B:62:0x00dd, B:67:0x00ff, B:68:0x0105, B:13:0x0030, B:15:0x0036, B:19:0x003f, B:22:0x0048, B:24:0x0051, B:26:0x0057, B:28:0x005d, B:29:0x0062), top: B:71:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0048 A[Catch: all -> 0x0096, LOOP:2: B:17:0x003c->B:22:0x0048, LOOP_END, TryCatch #0 {all -> 0x0096, blocks: (B:3:0x000f, B:5:0x0018, B:7:0x0020, B:10:0x0029, B:32:0x0069, B:34:0x006f, B:37:0x007a, B:39:0x0082, B:44:0x0098, B:46:0x00a0, B:48:0x00a8, B:50:0x00b0, B:52:0x00b8, B:54:0x00c0, B:56:0x00c8, B:58:0x00d0, B:61:0x00d9, B:62:0x00dd, B:67:0x00ff, B:68:0x0105, B:13:0x0030, B:15:0x0036, B:19:0x003f, B:22:0x0048, B:24:0x0051, B:26:0x0057, B:28:0x005d, B:29:0x0062), top: B:71:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:90:0x004f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x0047 A[SYNTHETIC] */
    @Override // v0.p
    public final Object q(Uri uri, Z.j jVar) throws H {
        int i4;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(jVar));
        ArrayDeque arrayDeque = new ArrayDeque();
        try {
            int i5 = bufferedReader.read();
            boolean zJ = false;
            if (i5 == 239) {
                if (bufferedReader.read() == 187 && bufferedReader.read() == 191) {
                    i5 = bufferedReader.read();
                    while (i5 != -1) {
                        i5 = bufferedReader.read();
                    }
                    i4 = 0;
                    while (true) {
                        if (i4 < 7) {
                            while (i5 != -1) {
                                i5 = bufferedReader.read();
                            }
                            zJ = G.J(i5);
                            break;
                        }
                        if (i5 != "#EXTM3U".charAt(i4)) {
                            break;
                            break;
                        }
                        i5 = bufferedReader.read();
                        i4++;
                    }
                }
            } else {
                while (i5 != -1 && Character.isWhitespace(i5)) {
                    i5 = bufferedReader.read();
                }
                i4 = 0;
                while (true) {
                    if (i4 < 7) {
                        while (i5 != -1 && Character.isWhitespace(i5) && !G.J(i5)) {
                            i5 = bufferedReader.read();
                        }
                        zJ = G.J(i5);
                        break;
                    }
                    if (i5 != "#EXTM3U".charAt(i4)) {
                        break;
                    }
                    i5 = bufferedReader.read();
                    i4++;
                }
            }
            if (!zJ) {
                throw H.b("Input does not start with the #EXTM3U header.", null);
            }
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    G.h(bufferedReader);
                    throw H.b("Failed to parse the playlist, could not identify any tags.", null);
                }
                String strTrim = line.trim();
                if (!strTrim.isEmpty()) {
                    if (strTrim.startsWith("#EXT-X-STREAM-INF")) {
                        arrayDeque.add(strTrim);
                        o oVarE = e(new i(arrayDeque, bufferedReader), uri.toString());
                        G.h(bufferedReader);
                        return oVarE;
                    }
                    if (!strTrim.startsWith("#EXT-X-TARGETDURATION") && !strTrim.startsWith("#EXT-X-MEDIA-SEQUENCE") && !strTrim.startsWith("#EXTINF") && !strTrim.startsWith("#EXT-X-KEY") && !strTrim.startsWith("#EXT-X-BYTERANGE") && !strTrim.equals("#EXT-X-DISCONTINUITY") && !strTrim.equals("#EXT-X-DISCONTINUITY-SEQUENCE") && !strTrim.equals("#EXT-X-ENDLIST")) {
                        arrayDeque.add(strTrim);
                    }
                    arrayDeque.add(strTrim);
                    l lVarD = d(this.f6207k, this.f6208l, new i(arrayDeque, bufferedReader), uri.toString());
                    G.h(bufferedReader);
                    return lVarD;
                }
            }
        } catch (Throwable th) {
            G.h(bufferedReader);
            throw th;
        }
    }
}

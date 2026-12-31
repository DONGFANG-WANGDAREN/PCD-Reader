package p067q0;

import F0.d;
import U.C0086k;
import U.C0087l;
import U.C0090o;
import U.C0091p;
import U.H;
import X.G;
import java.math.RoundingMode;
import java.util.LinkedList;
import org.xmlpull.v1.XmlPullParser;
import p000a.a;

/* JADX INFO: loaded from: classes.dex */
public final class g extends d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedList f8002e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8003f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f8004h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f8005i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f8006j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f8007k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f8008l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public a f8009m;

    public g(String str) {
        super(null, str, "SmoothStreamingMedia");
        this.f8007k = -1;
        this.f8009m = null;
        this.f8002e = new LinkedList();
    }

    @Override // p067q0.d
    public final void a(Object obj) {
        if (obj instanceof b) {
            this.f8002e.add((b) obj);
        } else if (obj instanceof a) {
            a.u(this.f8009m == null);
            this.f8009m = (a) obj;
        }
    }

    @Override // p067q0.d
    public final Object b() {
        long jU;
        LinkedList linkedList = this.f8002e;
        int size = linkedList.size();
        b[] bVarArr = new b[size];
        linkedList.toArray(bVarArr);
        a aVar = this.f8009m;
        if (aVar != null) {
            C0087l c0087l = new C0087l(new C0086k(aVar.f7974a, null, "video/mp4", aVar.f7975b));
            for (int i4 = 0; i4 < size; i4++) {
                b bVar = bVarArr[i4];
                int i5 = bVar.f7977a;
                if (i5 == 2 || i5 == 1) {
                    C0091p[] c0091pArr = bVar.f7984j;
                    for (int i6 = 0; i6 < c0091pArr.length; i6++) {
                        C0090o c0090oA = c0091pArr[i6].a();
                        c0090oA.f2233q = c0087l;
                        c0091pArr[i6] = new C0091p(c0090oA);
                    }
                }
            }
        }
        int i7 = this.f8003f;
        int i8 = this.g;
        long j4 = this.f8004h;
        long j5 = this.f8005i;
        long j6 = this.f8006j;
        int i9 = this.f8007k;
        boolean z4 = this.f8008l;
        a aVar2 = this.f8009m;
        long jU2 = -9223372036854775807L;
        if (j5 == 0) {
            jU = -9223372036854775807L;
        } else {
            String str = G.f2730a;
            jU = G.U(j5, 1000000L, j4, RoundingMode.DOWN);
        }
        if (j6 != 0) {
            String str2 = G.f2730a;
            jU2 = G.U(j6, 1000000L, j4, RoundingMode.DOWN);
        }
        return new c(i7, i8, jU, jU2, i9, z4, aVar2, bVarArr);
    }

    @Override // p067q0.d
    public final void j(XmlPullParser xmlPullParser) throws H {
        this.f8003f = d.i(xmlPullParser, "MajorVersion");
        this.g = d.i(xmlPullParser, "MinorVersion");
        this.f8004h = d.h(xmlPullParser, "TimeScale", 10000000L);
        String attributeValue = xmlPullParser.getAttributeValue(null, "Duration");
        if (attributeValue == null) {
            throw new d("Duration", 1);
        }
        try {
            this.f8005i = Long.parseLong(attributeValue);
            this.f8006j = d.h(xmlPullParser, "DVRWindowLength", 0L);
            this.f8007k = d.g(xmlPullParser, "LookaheadCount");
            String attributeValue2 = xmlPullParser.getAttributeValue(null, "IsLive");
            this.f8008l = attributeValue2 != null ? Boolean.parseBoolean(attributeValue2) : false;
            l(Long.valueOf(this.f8004h), "TimeScale");
        } catch (NumberFormatException e5) {
            throw H.b(null, e5);
        }
    }
}

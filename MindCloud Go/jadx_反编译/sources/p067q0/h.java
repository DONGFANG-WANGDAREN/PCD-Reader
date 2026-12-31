package p067q0;

import U.C0091p;
import U.H;
import X.G;
import io.sentry.rrweb.RRWebVideoEvent;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.LinkedList;
import org.xmlpull.v1.XmlPullParser;
import p092v3.d;

/* JADX INFO: loaded from: classes.dex */
public final class h extends d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f8010e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedList f8011f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f8012h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f8013i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f8014j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f8015k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f8016l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f8017m;
    public int n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f8018o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f8019p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ArrayList f8020q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f8021r;

    public h(d dVar, String str) {
        super(dVar, str, "StreamIndex");
        this.f8010e = str;
        this.f8011f = new LinkedList();
    }

    @Override // p067q0.d
    public final void a(Object obj) {
        if (obj instanceof C0091p) {
            this.f8011f.add((C0091p) obj);
        }
    }

    @Override // p067q0.d
    public final Object b() {
        int i4;
        int i5;
        long j4;
        long j5;
        int i6;
        long[] jArr;
        long j6;
        String str;
        long j7;
        int i7;
        int i8;
        ArrayList arrayList;
        LinkedList linkedList = this.f8011f;
        C0091p[] c0091pArr = new C0091p[linkedList.size()];
        linkedList.toArray(c0091pArr);
        String str2 = this.f8015k;
        int i9 = this.g;
        String str3 = this.f8012h;
        long j8 = this.f8013i;
        String str4 = this.f8014j;
        int i10 = this.f8016l;
        int i11 = this.f8017m;
        int i12 = this.n;
        int i13 = this.f8018o;
        String str5 = this.f8019p;
        ArrayList arrayList2 = this.f8020q;
        long j9 = this.f8021r;
        String str6 = G.f2730a;
        RoundingMode roundingMode = RoundingMode.DOWN;
        int size = arrayList2.size();
        long[] jArr2 = new long[size];
        if (j8 < 1000000 || j8 % 1000000 != 0) {
            i4 = i9;
            long j10 = j8;
            String str7 = str2;
            if (j8 >= 1000000 || 1000000 % j10 != 0) {
                int i14 = 0;
                while (i14 < size) {
                    long jLongValue = ((Long) arrayList2.get(i14)).longValue();
                    if (jLongValue == 0) {
                        j5 = j10;
                        i6 = i14;
                        str = str7;
                        jArr = jArr2;
                        j6 = 1000000;
                    } else {
                        if (j10 < jLongValue || j10 % jLongValue != 0) {
                            i5 = i14;
                            j4 = 1000000;
                            if (j10 >= jLongValue || jLongValue % j10 != 0) {
                                j5 = j10;
                                i6 = i5;
                                String str8 = str7;
                                jArr = jArr2;
                                j6 = 1000000;
                                str = str8;
                                jArr[i6] = G.V(jLongValue, 1000000L, j5, roundingMode);
                            } else {
                                jArr2[i5] = d.j(1000000L, d.d(jLongValue, j10, RoundingMode.UNNECESSARY));
                            }
                        } else {
                            i5 = i14;
                            j4 = 1000000;
                            jArr2[i5] = d.d(1000000L, d.d(j10, jLongValue, RoundingMode.UNNECESSARY), roundingMode);
                        }
                        j5 = j10;
                        i6 = i5;
                        String str9 = str7;
                        jArr = jArr2;
                        j6 = j4;
                        str = str9;
                    }
                    i12 = i12;
                    i13 = i13;
                    arrayList2 = arrayList2;
                    jArr2 = jArr;
                    str7 = str;
                    i14 = i6 + 1;
                    size = size;
                    j10 = j5;
                }
            } else {
                long jD = d.d(1000000L, j10, RoundingMode.UNNECESSARY);
                int i15 = 0;
                while (i15 < size) {
                    int i16 = i15;
                    jArr2[i16] = d.j(((Long) arrayList2.get(i15)).longValue(), jD);
                    i15 = i16 + 1;
                }
            }
            j7 = j10;
            i7 = i12;
            i8 = i13;
            arrayList = arrayList2;
            str2 = str7;
        } else {
            long jD2 = d.d(j8, 1000000L, RoundingMode.UNNECESSARY);
            int i17 = 0;
            while (i17 < size) {
                jArr2[i17] = d.d(((Long) arrayList2.get(i17)).longValue(), jD2, roundingMode);
                i17++;
                str2 = str2;
                i9 = i9;
            }
            i4 = i9;
            j7 = j8;
            i7 = i12;
            i8 = i13;
            arrayList = arrayList2;
        }
        return new b(this.f8010e, str2, i4, str3, j7, str4, i10, i11, i7, i8, str5, c0091pArr, arrayList, jArr2, G.U(j9, 1000000L, j7, RoundingMode.DOWN));
    }

    @Override // p067q0.d
    public final boolean d(String str) {
        return "c".equals(str);
    }

    @Override // p067q0.d
    public final void j(XmlPullParser xmlPullParser) throws H {
        int i4 = 1;
        if (!"c".equals(xmlPullParser.getName())) {
            String attributeValue = xmlPullParser.getAttributeValue(null, "Type");
            if (attributeValue == null) {
                throw new F0.d("Type", 1);
            }
            if (!"audio".equalsIgnoreCase(attributeValue)) {
                if (RRWebVideoEvent.EVENT_TAG.equalsIgnoreCase(attributeValue)) {
                    i4 = 2;
                } else {
                    if (!"text".equalsIgnoreCase(attributeValue)) {
                        throw H.b("Invalid key value[" + attributeValue + "]", null);
                    }
                    i4 = 3;
                }
            }
            this.g = i4;
            l(Integer.valueOf(i4), "Type");
            if (this.g == 3) {
                String attributeValue2 = xmlPullParser.getAttributeValue(null, "Subtype");
                if (attributeValue2 == null) {
                    throw new F0.d("Subtype", 1);
                }
                this.f8012h = attributeValue2;
            } else {
                this.f8012h = xmlPullParser.getAttributeValue(null, "Subtype");
            }
            l(this.f8012h, "Subtype");
            String attributeValue3 = xmlPullParser.getAttributeValue(null, "Name");
            this.f8014j = attributeValue3;
            l(attributeValue3, "Name");
            String attributeValue4 = xmlPullParser.getAttributeValue(null, "Url");
            if (attributeValue4 == null) {
                throw new F0.d("Url", 1);
            }
            this.f8015k = attributeValue4;
            this.f8016l = d.g(xmlPullParser, "MaxWidth");
            this.f8017m = d.g(xmlPullParser, "MaxHeight");
            this.n = d.g(xmlPullParser, "DisplayWidth");
            this.f8018o = d.g(xmlPullParser, "DisplayHeight");
            String attributeValue5 = xmlPullParser.getAttributeValue(null, "Language");
            this.f8019p = attributeValue5;
            l(attributeValue5, "Language");
            long jG = d.g(xmlPullParser, "TimeScale");
            this.f8013i = jG;
            if (jG == -1) {
                this.f8013i = ((Long) c("TimeScale")).longValue();
            }
            this.f8020q = new ArrayList();
            return;
        }
        int size = this.f8020q.size();
        long jH = d.h(xmlPullParser, "t", -9223372036854775807L);
        if (jH == -9223372036854775807L) {
            if (size == 0) {
                jH = 0;
            } else {
                if (this.f8021r == -1) {
                    throw H.b("Unable to infer start time", null);
                }
                jH = this.f8021r + ((Long) this.f8020q.get(size - 1)).longValue();
            }
        }
        this.f8020q.add(Long.valueOf(jH));
        this.f8021r = d.h(xmlPullParser, "d", -9223372036854775807L);
        long jH2 = d.h(xmlPullParser, "r", 1L);
        if (jH2 > 1 && this.f8021r == -9223372036854775807L) {
            throw H.b("Repeated chunk with unspecified duration", null);
        }
        while (true) {
            long j4 = i4;
            if (j4 >= jH2) {
                return;
            }
            this.f8020q.add(Long.valueOf((this.f8021r * j4) + jH));
            i4++;
        }
    }
}

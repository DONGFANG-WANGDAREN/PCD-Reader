package H0;

import U.H;
import X.AbstractC0126a;
import java.io.IOException;
import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import p091v2.F;
import p091v2.G;
import p091v2.I;
import p091v2.a0;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f543a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f544b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f545c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    public static c a(String str) throws XmlPullParserException, IOException {
        XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
        xmlPullParserNewPullParser.setInput(new StringReader(str));
        xmlPullParserNewPullParser.next();
        if (!AbstractC0126a.m(xmlPullParserNewPullParser, "x:xmpmeta")) {
            throw H.a(null, "Couldn't find xmp metadata");
        }
        G g = I.f8912l;
        a0 a0VarB = a0.f8942o;
        long j4 = -9223372036854775807L;
        loop0: do {
            xmlPullParserNewPullParser.next();
            if (AbstractC0126a.m(xmlPullParserNewPullParser, "rdf:Description")) {
                for (int i4 = 0; i4 < 4; i4++) {
                    String strH = AbstractC0126a.h(xmlPullParserNewPullParser, f543a[i4]);
                    if (strH != null) {
                        if (Integer.parseInt(strH) != 1) {
                            break loop0;
                        }
                        int i5 = 0;
                        while (true) {
                            if (i5 < 4) {
                                String strH2 = AbstractC0126a.h(xmlPullParserNewPullParser, f544b[i5]);
                                if (strH2 != null) {
                                    j4 = Long.parseLong(strH2);
                                    if (j4 != -1) {
                                        break;
                                    }
                                    break;
                                }
                                i5++;
                            }
                            j4 = -9223372036854775807L;
                            break;
                        }
                        int i6 = 0;
                        while (true) {
                            if (i6 >= 2) {
                                G g5 = I.f8912l;
                                a0VarB = a0.f8942o;
                                break;
                            }
                            String strH3 = AbstractC0126a.h(xmlPullParserNewPullParser, f545c[i6]);
                            if (strH3 != null) {
                                a0VarB = I.o(new b(0L, 0L, "image/jpeg"), new b(Long.parseLong(strH3), 0L, "video/mp4"));
                                break;
                            }
                            i6++;
                        }
                    }
                }
                return null;
            }
            if (AbstractC0126a.m(xmlPullParserNewPullParser, "Container:Directory")) {
                a0VarB = b(xmlPullParserNewPullParser, "Container", "Item");
            } else if (AbstractC0126a.m(xmlPullParserNewPullParser, "GContainer:Directory")) {
                a0VarB = b(xmlPullParserNewPullParser, "GContainer", "GContainerItem");
            }
        } while (!AbstractC0126a.k(xmlPullParserNewPullParser, "x:xmpmeta"));
        if (a0VarB.isEmpty()) {
            break loop0;
        }
        return new c(j4, a0VarB, 0);
        return null;
    }

    public static a0 b(XmlPullParser xmlPullParser, String str, String str2) throws XmlPullParserException, IOException {
        F fI = I.i();
        String strConcat = str.concat(":Item");
        String strConcat2 = str.concat(":Directory");
        do {
            xmlPullParser.next();
            if (AbstractC0126a.m(xmlPullParser, strConcat)) {
                String strConcat3 = str2.concat(":Mime");
                String strConcat4 = str2.concat(":Semantic");
                String strConcat5 = str2.concat(":Length");
                String strConcat6 = str2.concat(":Padding");
                String strH = AbstractC0126a.h(xmlPullParser, strConcat3);
                String strH2 = AbstractC0126a.h(xmlPullParser, strConcat4);
                String strH3 = AbstractC0126a.h(xmlPullParser, strConcat5);
                String strH4 = AbstractC0126a.h(xmlPullParser, strConcat6);
                if (strH == null || strH2 == null) {
                    return a0.f8942o;
                }
                fI.b(new b(strH3 != null ? Long.parseLong(strH3) : 0L, strH4 != null ? Long.parseLong(strH4) : 0L, strH));
            }
        } while (!AbstractC0126a.k(xmlPullParser, strConcat2));
        return fI.f();
    }
}

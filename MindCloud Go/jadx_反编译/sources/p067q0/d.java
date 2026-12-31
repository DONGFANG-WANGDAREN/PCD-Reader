package p067q0;

import U.H;
import android.util.Pair;
import java.io.IOException;
import java.util.LinkedList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7997b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f7998c;
    public final LinkedList d = new LinkedList();

    public d(d dVar, String str, String str2) {
        this.f7998c = dVar;
        this.f7996a = str;
        this.f7997b = str2;
    }

    public static int g(XmlPullParser xmlPullParser, String str) throws H {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        if (attributeValue == null) {
            return -1;
        }
        try {
            return Integer.parseInt(attributeValue);
        } catch (NumberFormatException e5) {
            throw H.b(null, e5);
        }
    }

    public static long h(XmlPullParser xmlPullParser, String str, long j4) throws H {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        if (attributeValue == null) {
            return j4;
        }
        try {
            return Long.parseLong(attributeValue);
        } catch (NumberFormatException e5) {
            throw H.b(null, e5);
        }
    }

    public static int i(XmlPullParser xmlPullParser, String str) throws H {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        if (attributeValue == null) {
            throw new F0.d(str, 1);
        }
        try {
            return Integer.parseInt(attributeValue);
        } catch (NumberFormatException e5) {
            throw H.b(null, e5);
        }
    }

    public abstract Object b();

    public final Object c(String str) {
        int i4 = 0;
        while (true) {
            LinkedList linkedList = this.d;
            if (i4 >= linkedList.size()) {
                d dVar = this.f7998c;
                if (dVar == null) {
                    return null;
                }
                return dVar.c(str);
            }
            Pair pair = (Pair) linkedList.get(i4);
            if (((String) pair.first).equals(str)) {
                return pair.second;
            }
            i4++;
        }
    }

    public boolean d(String str) {
        return false;
    }

    public final Object e(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        boolean z4 = false;
        int i4 = 0;
        while (true) {
            int eventType = xmlPullParser.getEventType();
            d hVar = null;
            if (eventType == 1) {
                return null;
            }
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (this.f7997b.equals(name)) {
                    j(xmlPullParser);
                    z4 = true;
                } else if (z4) {
                    if (i4 > 0) {
                        i4++;
                    } else if (d(name)) {
                        j(xmlPullParser);
                    } else {
                        boolean zEquals = "QualityLevel".equals(name);
                        String str = this.f7996a;
                        if (zEquals) {
                            hVar = new f(this, str, "QualityLevel");
                        } else if ("Protection".equals(name)) {
                            hVar = new e(this, str, "Protection");
                        } else if ("StreamIndex".equals(name)) {
                            hVar = new h(this, str);
                        }
                        if (hVar == null) {
                            i4 = 1;
                        } else {
                            a(hVar.e(xmlPullParser));
                        }
                    }
                }
            } else if (eventType != 3) {
                if (eventType == 4 && z4 && i4 == 0) {
                    k(xmlPullParser);
                }
            } else if (!z4) {
                continue;
            } else if (i4 > 0) {
                i4--;
            } else {
                String name2 = xmlPullParser.getName();
                f(xmlPullParser);
                if (!d(name2)) {
                    return b();
                }
            }
            xmlPullParser.next();
        }
    }

    public abstract void j(XmlPullParser xmlPullParser);

    public final void l(Object obj, String str) {
        this.d.add(Pair.create(str, obj));
    }

    public void a(Object obj) {
    }

    public void f(XmlPullParser xmlPullParser) {
    }

    public void k(XmlPullParser xmlPullParser) {
    }
}

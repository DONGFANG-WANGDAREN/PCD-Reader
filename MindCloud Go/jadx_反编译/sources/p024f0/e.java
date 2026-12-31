package p024f0;

import C1.i;
import C1.l;
import M.j;
import T0.w;
import U.AbstractC0081f;
import U.C0086k;
import U.C0087l;
import U.C0090o;
import U.C0091p;
import U.C0096v;
import U.H;
import X.AbstractC0126a;
import X.G;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import android.util.Xml;
import io.sentry.rrweb.RRWebVideoEvent;
import io.sentry.util.StringUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import k2.a;
import org.xml.sax.helpers.DefaultHandler;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import org.xmlpull.v1.XmlSerializer;
import p011c0.k;
import p087u2.b;
import p091v2.I;
import p091v2.a0;
import p091v2.r;
import u1.n;
import v0.p;

/* JADX INFO: loaded from: classes.dex */
public final class e extends DefaultHandler implements p {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Pattern f5269l = Pattern.compile("(\\d+)(?:/(\\d+))?");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Pattern f5270m = Pattern.compile("CC([1-4])=.*");
    public static final Pattern n = Pattern.compile("([1-9]|[1-5][0-9]|6[0-3])=.*");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int[] f5271o = {2, 1, 2, 2, 2, 2, 1, 2, 2, 1, 1, 1, 1, 2, 1, 1, 2, 2, 2};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int[] f5272p = {-1, 1, 2, 3, 4, 5, 6, 8, 2, 3, 4, 7, 8, 24, 8, 12, 10, 12, 14, 12, 14};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final XmlPullParserFactory f5273k;

    public e() {
        try {
            this.f5273k = XmlPullParserFactory.newInstance();
        } catch (XmlPullParserException e5) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e5);
        }
    }

    public static long a(ArrayList arrayList, long j4, long j5, int i4, long j6) {
        int i5;
        if (i4 >= 0) {
            i5 = i4 + 1;
        } else {
            String str = G.f2730a;
            i5 = (int) ((((j6 - j4) + j5) - 1) / j5);
        }
        for (int i6 = 0; i6 < i5; i6++) {
            arrayList.add(new q(j4, j5));
            j4 += j5;
        }
        return j4;
    }

    public static void b(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        if (xmlPullParser.getEventType() == 2) {
            int i4 = 1;
            while (i4 != 0) {
                xmlPullParser.next();
                if (xmlPullParser.getEventType() == 2) {
                    i4++;
                } else if (xmlPullParser.getEventType() == 3) {
                    i4--;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0093 A[PHI: r13
      0x0093: PHI (r13v30 int) = (r13v5 int), (r13v8 int), (r13v33 int) binds: [B:128:0x01ae, B:120:0x019b, B:47:0x008f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:60:0x00b3  */
    public static int c(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        int iBitCount;
        String attributeValue = xmlPullParser.getAttributeValue(null, "schemeIdUri");
        if (attributeValue == null) {
            attributeValue = null;
        }
        attributeValue.getClass();
        int i4 = 5;
        byte b5 = 4;
        int i5 = 0;
        int i6 = -1;
        switch (attributeValue) {
            case "urn:dts:dash:audio_channel_configuration:2012":
            case "tag:dts.com,2014:dash:audio_channel_configuration:2012":
                String attributeValue2 = xmlPullParser.getAttributeValue(null, "value");
                iBitCount = attributeValue2 == null ? -1 : Integer.parseInt(attributeValue2);
                if (iBitCount > 0 && iBitCount < 33) {
                    i6 = iBitCount;
                    break;
                }
                break;
            case "tag:dolby.com,2015:dash:audio_channel_configuration:2015":
                String attributeValue3 = xmlPullParser.getAttributeValue(null, "value");
                if (attributeValue3 != null && attributeValue3.length() == 6) {
                    int i7 = Integer.parseInt(attributeValue3, 16);
                    if ((8388608 & i7) == 0) {
                        iBitCount = 0;
                        while (true) {
                            int[] iArr = f5271o;
                            if (i5 < iArr.length) {
                                iBitCount += ((i7 >> i5) & 1) * iArr[i5];
                                i5++;
                            } else if (iBitCount != 0) {
                                i6 = iBitCount;
                            }
                        }
                    } else {
                        String[] strArrW = G.W(str);
                        if (strArrW.length != 0) {
                            List listL = new k(new n(new b('.'))).l(a.R(strArrW[0].trim()));
                            if (listL.size() == 4 && ((String) listL.get(0)).equals("ac-4")) {
                                String str2 = (String) listL.get(3);
                                str2.getClass();
                                if (str2.equals("03")) {
                                    i6 = 18;
                                } else if (str2.equals("04")) {
                                    i6 = 21;
                                }
                            }
                        }
                    }
                    break;
                }
                break;
            case "urn:mpeg:dash:23003:3:audio_channel_configuration:2011":
                String attributeValue4 = xmlPullParser.getAttributeValue(null, "value");
                if (attributeValue4 != null) {
                    i6 = Integer.parseInt(attributeValue4);
                    break;
                }
                break;
            case "tag:dolby.com,2014:dash:audio_channel_configuration:2011":
            case "urn:dolby:dash:audio_channel_configuration:2011":
                String attributeValue5 = xmlPullParser.getAttributeValue(null, "value");
                if (attributeValue5 != null) {
                    String strR = a.R(attributeValue5);
                    strR.getClass();
                    switch (strR.hashCode()) {
                        case 1596796:
                            b5 = !strR.equals("4000") ? (byte) -1 : (byte) 0;
                            break;
                        case 2937391:
                            b5 = !strR.equals("a000") ? (byte) -1 : (byte) 1;
                            break;
                        case 3094034:
                            b5 = !strR.equals("f800") ? (byte) -1 : (byte) 2;
                            break;
                        case 3094035:
                            b5 = !strR.equals("f801") ? (byte) -1 : (byte) 3;
                            break;
                        case 3133436:
                            if (!strR.equals("fa01")) {
                                b5 = -1;
                            }
                            break;
                        default:
                            b5 = -1;
                            break;
                    }
                    switch (b5) {
                        case 0:
                            i4 = 1;
                            break;
                        case 1:
                            i4 = 2;
                            break;
                        case 2:
                            break;
                        case 3:
                            i4 = 6;
                            break;
                        case 4:
                            i4 = 8;
                            break;
                        default:
                            i4 = -1;
                            break;
                    }
                } else {
                    i4 = -1;
                }
                i6 = i4;
                break;
            case "urn:mpeg:mpegB:cicp:ChannelConfiguration":
                String attributeValue6 = xmlPullParser.getAttributeValue(null, "value");
                int i8 = attributeValue6 == null ? -1 : Integer.parseInt(attributeValue6);
                if (i8 >= 0) {
                    int[] iArr2 = f5272p;
                    if (i8 < iArr2.length) {
                        i6 = iArr2[i8];
                    }
                    break;
                }
                break;
            case "tag:dts.com,2018:uhd:audio_channel_configuration":
                String attributeValue7 = xmlPullParser.getAttributeValue(null, "value");
                if (attributeValue7 != null && (iBitCount = Integer.bitCount(Integer.parseInt(attributeValue7, 16))) != 0) {
                    i6 = iBitCount;
                    break;
                }
                break;
        }
        do {
            xmlPullParser.next();
        } while (!AbstractC0126a.k(xmlPullParser, "AudioChannelConfiguration"));
        return i6;
    }

    public static long d(XmlPullParser xmlPullParser, long j4) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "availabilityTimeOffset");
        if (attributeValue == null) {
            return j4;
        }
        if ("INF".equals(attributeValue)) {
            return Long.MAX_VALUE;
        }
        return (long) (Float.parseFloat(attributeValue) * 1000000.0f);
    }

    public static ArrayList e(XmlPullParser xmlPullParser, ArrayList arrayList, boolean z4) throws XmlPullParserException, IOException {
        String attributeValue = xmlPullParser.getAttributeValue(null, "dvb:priority");
        int i4 = attributeValue != null ? Integer.parseInt(attributeValue) : z4 ? 1 : Integer.MIN_VALUE;
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "dvb:weight");
        int i5 = attributeValue2 != null ? Integer.parseInt(attributeValue2) : 1;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "serviceLocation");
        String text = "";
        do {
            xmlPullParser.next();
            if (xmlPullParser.getEventType() == 4) {
                text = xmlPullParser.getText();
            } else {
                b(xmlPullParser);
            }
        } while (!AbstractC0126a.k(xmlPullParser, "BaseURL"));
        if (text != null && AbstractC0126a.i(text)[0] != -1) {
            if (attributeValue3 == null) {
                attributeValue3 = text;
            }
            return r.n(new b(i4, i5, text, attributeValue3));
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            b bVar = (b) arrayList.get(i6);
            String strP = AbstractC0126a.p(bVar.f5250a, text);
            String str = attributeValue3 == null ? strP : attributeValue3;
            if (z4) {
                i4 = bVar.f5252c;
                i5 = bVar.d;
                str = bVar.f5251b;
            }
            arrayList2.add(new b(i4, i5, strP, str));
        }
        return arrayList2;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:81:0x013d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x013f  */
    /* JADX WARN: Code duplicated, block: B:89:0x0162  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v4, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v9 */
    public static Pair f(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String attributeValue;
        UUID uuid;
        UUID uuid2;
        ?? text;
        ?? A4;
        UUID uuid3;
        String attributeValue2;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "schemeIdUri");
        if (attributeValue3 != null) {
            String strR = a.R(attributeValue3);
            strR.getClass();
            switch (strR) {
                case "urn:uuid:e2719d58-a985-b3c9-781a-b030af78d30e":
                    uuid = AbstractC0081f.f2185c;
                    attributeValue = null;
                    uuid2 = null;
                    text = uuid2;
                    A4 = uuid2;
                    break;
                case "urn:uuid:9a04f079-9840-4286-ab92-e65be0885f95":
                    uuid = AbstractC0081f.f2186e;
                    attributeValue = null;
                    uuid2 = null;
                    text = uuid2;
                    A4 = uuid2;
                    break;
                case "urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed":
                    uuid = AbstractC0081f.d;
                    attributeValue = null;
                    uuid2 = null;
                    text = uuid2;
                    A4 = uuid2;
                    break;
                case "urn:mpeg:dash:mp4protection:2011":
                    attributeValue = xmlPullParser.getAttributeValue(null, "value");
                    int attributeCount = xmlPullParser.getAttributeCount();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= attributeCount) {
                            attributeValue2 = null;
                        } else {
                            String attributeName = xmlPullParser.getAttributeName(i4);
                            int iIndexOf = attributeName.indexOf(58);
                            if (iIndexOf != -1) {
                                attributeName = attributeName.substring(iIndexOf + 1);
                            }
                            if (attributeName.equals("default_KID")) {
                                attributeValue2 = xmlPullParser.getAttributeValue(i4);
                            } else {
                                i4++;
                            }
                        }
                    }
                    if (!TextUtils.isEmpty(attributeValue2) && !StringUtils.PROPER_NIL_UUID.equals(attributeValue2)) {
                        String[] strArrSplit = attributeValue2.split("\\s+");
                        UUID[] uuidArr = new UUID[strArrSplit.length];
                        for (int i5 = 0; i5 < strArrSplit.length; i5++) {
                            uuidArr[i5] = UUID.fromString(strArrSplit[i5]);
                        }
                        uuid = AbstractC0081f.f2184b;
                        text = 0;
                        A4 = w.a(uuid, uuidArr, null);
                        break;
                    } else {
                        AbstractC0126a.s("MpdParser", "Ignoring <ContentProtection> with schemeIdUri=\"urn:mpeg:dash:mp4protection:2011\" (ClearKey) due to missing required default_KID attribute.");
                        uuid = null;
                        uuid2 = uuid;
                        text = uuid2;
                        A4 = uuid2;
                        break;
                    }
                    break;
                default:
                    attributeValue = null;
                    uuid = null;
                    uuid2 = uuid;
                    text = uuid2;
                    A4 = uuid2;
                    break;
            }
        } else {
            attributeValue = null;
            uuid = null;
            uuid2 = uuid;
            text = uuid2;
            A4 = uuid2;
        }
        do {
            xmlPullParser.next();
            if ((AbstractC0126a.m(xmlPullParser, "clearkey:Laurl") || AbstractC0126a.m(xmlPullParser, "dashif:Laurl")) && xmlPullParser.next() == 4) {
                A4 = A4;
                text = xmlPullParser.getText();
            } else if (AbstractC0126a.m(xmlPullParser, "ms:laurl")) {
                A4 = A4;
                text = xmlPullParser.getAttributeValue(null, "licenseUrl");
            } else if (A4 == 0 && xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                int iIndexOf2 = name.indexOf(58);
                if (iIndexOf2 != -1) {
                    name = name.substring(iIndexOf2 + 1);
                }
                if (name.equals("pssh") && xmlPullParser.next() == 4) {
                    byte[] bArrDecode = Base64.decode(xmlPullParser.getText(), 0);
                    l lVarI = w.i(bArrDecode);
                    UUID uuid4 = lVarI == null ? null : (UUID) lVarI.f215l;
                    if (uuid4 == null) {
                        AbstractC0126a.s("MpdParser", "Skipping malformed cenc:pssh data");
                        uuid = uuid4;
                        A4 = 0;
                        text = text;
                    } else {
                        UUID uuid5 = uuid4;
                        A4 = bArrDecode;
                        uuid = uuid5;
                        text = text;
                    }
                } else if (A4 == 0) {
                    uuid3 = AbstractC0081f.f2186e;
                    if (!uuid3.equals(uuid)) {
                        b(xmlPullParser);
                        A4 = A4;
                        text = text;
                    } else {
                        b(xmlPullParser);
                        A4 = A4;
                        text = text;
                    }
                } else {
                    b(xmlPullParser);
                    A4 = A4;
                    text = text;
                }
            } else if (A4 == 0) {
                uuid3 = AbstractC0081f.f2186e;
                if (!uuid3.equals(uuid) && AbstractC0126a.m(xmlPullParser, "mspr:pro") && xmlPullParser.next() == 4) {
                    A4 = w.a(uuid3, null, Base64.decode(xmlPullParser.getText(), 0));
                    text = text;
                } else {
                    b(xmlPullParser);
                    A4 = A4;
                    text = text;
                }
            } else {
                b(xmlPullParser);
                A4 = A4;
                text = text;
            }
        } while (!AbstractC0126a.k(xmlPullParser, "ContentProtection"));
        return Pair.create(attributeValue, uuid != null ? new C0086k(uuid, text, "video/mp4", A4) : null);
    }

    public static int g(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "contentType");
        if (TextUtils.isEmpty(attributeValue)) {
            return -1;
        }
        if ("audio".equals(attributeValue)) {
            return 1;
        }
        if (RRWebVideoEvent.EVENT_TAG.equals(attributeValue)) {
            return 2;
        }
        if ("text".equals(attributeValue)) {
            return 3;
        }
        return "image".equals(attributeValue) ? 4 : -1;
    }

    public static f h(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        String attributeValue = xmlPullParser.getAttributeValue(null, "schemeIdUri");
        if (attributeValue == null) {
            attributeValue = "";
        }
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "value");
        if (attributeValue2 == null) {
            attributeValue2 = null;
        }
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "id");
        String str2 = attributeValue3 != null ? attributeValue3 : null;
        do {
            xmlPullParser.next();
        } while (!AbstractC0126a.k(xmlPullParser, str));
        return new f(attributeValue, attributeValue2, str2);
    }

    public static long i(XmlPullParser xmlPullParser, String str, long j4) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        if (attributeValue == null) {
            return j4;
        }
        Matcher matcher = G.f2733e.matcher(attributeValue);
        if (!matcher.matches()) {
            return (long) (Double.parseDouble(attributeValue) * 3600.0d * 1000.0d);
        }
        boolean zIsEmpty = TextUtils.isEmpty(matcher.group(1));
        String strGroup = matcher.group(3);
        double d = strGroup != null ? Double.parseDouble(strGroup) * 3.1556908E7d : 0.0d;
        String strGroup2 = matcher.group(5);
        double d5 = d + (strGroup2 != null ? Double.parseDouble(strGroup2) * 2629739.0d : 0.0d);
        String strGroup3 = matcher.group(7);
        double d6 = d5 + (strGroup3 != null ? Double.parseDouble(strGroup3) * 86400.0d : 0.0d);
        String strGroup4 = matcher.group(10);
        double d7 = d6 + (strGroup4 != null ? Double.parseDouble(strGroup4) * 3600.0d : 0.0d);
        String strGroup5 = matcher.group(12);
        double d8 = d7 + (strGroup5 != null ? Double.parseDouble(strGroup5) * 60.0d : 0.0d);
        String strGroup6 = matcher.group(14);
        long j5 = (long) ((d8 + (strGroup6 != null ? Double.parseDouble(strGroup6) : 0.0d)) * 1000.0d);
        return !zIsEmpty ? -j5 : j5;
    }

    public static float j(XmlPullParser xmlPullParser, float f3) {
        String attributeValue = xmlPullParser.getAttributeValue(null, RRWebVideoEvent.JsonKeys.FRAME_RATE);
        if (attributeValue != null) {
            Matcher matcher = f5269l.matcher(attributeValue);
            if (matcher.matches()) {
                int i4 = Integer.parseInt(matcher.group(1));
                String strGroup = matcher.group(2);
                return !TextUtils.isEmpty(strGroup) ? i4 / Integer.parseInt(strGroup) : i4;
            }
        }
        return f3;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:291:0x08ef A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:292:0x08f1  */
    /* JADX WARN: Code duplicated, block: B:293:0x08f3  */
    /* JADX WARN: Code duplicated, block: B:295:0x08fc  */
    /* JADX WARN: Code duplicated, block: B:302:0x0912  */
    /* JADX WARN: Code duplicated, block: B:304:0x0918 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:306:0x091b  */
    /* JADX WARN: Code duplicated, block: B:308:0x0924  */
    /* JADX WARN: Code duplicated, block: B:314:0x0936  */
    /* JADX WARN: Code duplicated, block: B:319:0x0943  */
    /* JADX WARN: Code duplicated, block: B:322:0x0951  */
    /* JADX WARN: Code duplicated, block: B:324:0x095d  */
    /* JADX WARN: Code duplicated, block: B:325:0x0960  */
    /* JADX WARN: Code duplicated, block: B:328:0x0969  */
    /* JADX WARN: Code duplicated, block: B:331:0x0975  */
    /* JADX WARN: Code duplicated, block: B:346:0x09b7  */
    /* JADX WARN: Code duplicated, block: B:349:0x09c0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:350:0x09c2  */
    /* JADX WARN: Code duplicated, block: B:351:0x09c5  */
    /* JADX WARN: Code duplicated, block: B:356:0x09d6  */
    /* JADX WARN: Code duplicated, block: B:358:0x09ec  */
    /* JADX WARN: Code duplicated, block: B:360:0x09f0  */
    /* JADX WARN: Code duplicated, block: B:361:0x09f3  */
    /* JADX WARN: Code duplicated, block: B:372:0x0a1a  */
    /* JADX WARN: Code duplicated, block: B:374:0x0a2a  */
    /* JADX WARN: Code duplicated, block: B:379:0x0a3f  */
    /* JADX WARN: Code duplicated, block: B:381:0x0a59  */
    /* JADX WARN: Code duplicated, block: B:383:0x0a61  */
    /* JADX WARN: Code duplicated, block: B:385:0x0a6b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:386:0x0a6d  */
    /* JADX WARN: Code duplicated, block: B:387:0x0a70  */
    /* JADX WARN: Code duplicated, block: B:389:0x0a77  */
    /* JADX WARN: Code duplicated, block: B:390:0x0a79  */
    /* JADX WARN: Code duplicated, block: B:393:0x0a82  */
    /* JADX WARN: Code duplicated, block: B:394:0x0a84  */
    /* JADX WARN: Code duplicated, block: B:397:0x0a8d  */
    /* JADX WARN: Code duplicated, block: B:398:0x0a8f  */
    /* JADX WARN: Code duplicated, block: B:401:0x0a98  */
    /* JADX WARN: Code duplicated, block: B:402:0x0a9a  */
    /* JADX WARN: Code duplicated, block: B:405:0x0aa3  */
    /* JADX WARN: Code duplicated, block: B:406:0x0aa5  */
    /* JADX WARN: Code duplicated, block: B:409:0x0aae  */
    /* JADX WARN: Code duplicated, block: B:412:0x0ab4  */
    /* JADX WARN: Code duplicated, block: B:413:0x0ab6  */
    /* JADX WARN: Code duplicated, block: B:414:0x0ab9  */
    /* JADX WARN: Code duplicated, block: B:415:0x0abb  */
    /* JADX WARN: Code duplicated, block: B:416:0x0abe  */
    /* JADX WARN: Code duplicated, block: B:417:0x0ac1  */
    /* JADX WARN: Code duplicated, block: B:422:0x0ae5  */
    /* JADX WARN: Code duplicated, block: B:424:0x0af7  */
    /* JADX WARN: Code duplicated, block: B:426:0x0b01  */
    /* JADX WARN: Code duplicated, block: B:437:0x0b57  */
    /* JADX WARN: Code duplicated, block: B:438:0x0b60  */
    /* JADX WARN: Code duplicated, block: B:441:0x0b65  */
    /* JADX WARN: Code duplicated, block: B:442:0x0b6e  */
    /* JADX WARN: Code duplicated, block: B:445:0x0b77  */
    /* JADX WARN: Code duplicated, block: B:446:0x0b85  */
    /* JADX WARN: Code duplicated, block: B:448:0x0b8f  */
    /* JADX WARN: Code duplicated, block: B:449:0x0b97  */
    /* JADX WARN: Code duplicated, block: B:451:0x0b9d  */
    /* JADX WARN: Code duplicated, block: B:453:0x0ba7  */
    /* JADX WARN: Code duplicated, block: B:456:0x0baf  */
    /* JADX WARN: Code duplicated, block: B:458:0x0bc1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:464:0x0be5  */
    /* JADX WARN: Code duplicated, block: B:466:0x0bed  */
    /* JADX WARN: Code duplicated, block: B:469:0x0bf5  */
    /* JADX WARN: Code duplicated, block: B:471:0x0c07 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:477:0x0c2b  */
    /* JADX WARN: Code duplicated, block: B:479:0x0c2f  */
    /* JADX WARN: Code duplicated, block: B:481:0x0c35  */
    /* JADX WARN: Code duplicated, block: B:484:0x0c40  */
    /* JADX WARN: Code duplicated, block: B:485:0x0c43  */
    /* JADX WARN: Code duplicated, block: B:488:0x0c5c  */
    /* JADX WARN: Code duplicated, block: B:490:0x0c67  */
    /* JADX WARN: Code duplicated, block: B:494:0x0c7f  */
    /* JADX WARN: Code duplicated, block: B:496:0x0c83 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:497:0x0c85  */
    /* JADX WARN: Code duplicated, block: B:498:0x0c87  */
    /* JADX WARN: Code duplicated, block: B:501:0x0cb0 A[LOOP:11: B:246:0x069d->B:501:0x0cb0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:535:0x0e8a  */
    /* JADX WARN: Code duplicated, block: B:540:0x0ea5  */
    /* JADX WARN: Code duplicated, block: B:543:0x0eb1  */
    /* JADX WARN: Code duplicated, block: B:546:0x0ec0  */
    /* JADX WARN: Code duplicated, block: B:549:0x0ecc  */
    /* JADX WARN: Code duplicated, block: B:558:0x0ef5  */
    /* JADX WARN: Code duplicated, block: B:561:0x0efd  */
    /* JADX WARN: Code duplicated, block: B:566:0x0f24  */
    /* JADX WARN: Code duplicated, block: B:570:0x0f37  */
    /* JADX WARN: Code duplicated, block: B:573:0x0f42  */
    /* JADX WARN: Code duplicated, block: B:576:0x0f4a  */
    /* JADX WARN: Code duplicated, block: B:593:0x0f88  */
    /* JADX WARN: Code duplicated, block: B:596:0x0fa6  */
    /* JADX WARN: Code duplicated, block: B:597:0x0fae  */
    /* JADX WARN: Code duplicated, block: B:599:0x0fb2  */
    /* JADX WARN: Code duplicated, block: B:605:0x0ff5 A[LOOP:5: B:158:0x040d->B:605:0x0ff5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:717:0x13d0  */
    /* JADX WARN: Code duplicated, block: B:719:0x13d4  */
    /* JADX WARN: Code duplicated, block: B:721:0x13d8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:723:0x13db  */
    /* JADX WARN: Code duplicated, block: B:727:0x13e9  */
    /* JADX WARN: Code duplicated, block: B:729:0x13f9  */
    /* JADX WARN: Code duplicated, block: B:731:0x1400 A[LOOP:1: B:45:0x00cd->B:731:0x1400, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:733:0x0b13 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:737:0x0fc8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:739:0x13cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:743:0x0e79 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:747:0x0eeb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:754:0x0f7d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:762:0x08e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:764:0x09a8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:770:0x0a06 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:773:0x0a31 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:777:0x0b31 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:781:0x0b2e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:782:0x0c2b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:785:0x0be2 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:787:0x0c2b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:790:0x0c28 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:792:0x08f1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:796:0x08f1 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public static c k(XmlPullParser xmlPullParser, Uri uri) throws XmlPullParserException, IOException {
        boolean z4;
        boolean z5;
        int i4;
        long j4;
        long j5;
        boolean z6;
        long j6;
        long j7;
        ArrayList arrayList;
        String str;
        ArrayList arrayList2;
        String str2;
        String str3;
        long j8;
        long j9;
        String str4;
        long j10;
        String str5;
        String str6;
        String str7;
        long j11;
        ArrayList arrayList3;
        long j12;
        String str8;
        ArrayList arrayList4;
        ArrayList arrayList5;
        long j13;
        long j14;
        String str9;
        String text;
        int i5;
        String str10;
        int i6;
        String str11;
        float f3;
        String str12;
        float f5;
        long j15;
        ArrayList arrayList6;
        long j16;
        ArrayList arrayList7;
        int i7;
        String strD;
        String str13;
        String[] strArrW;
        int length;
        int i8;
        String strD2;
        ArrayList arrayList8;
        String str14;
        String str15;
        int i9;
        int i10;
        ArrayList arrayList9;
        int i11;
        int iM;
        int i12;
        int i13;
        ArrayList arrayList10;
        int i14;
        Pair pairCreate;
        C0090o c0090o;
        int iIntValue;
        int iIntValue2;
        int i15;
        int i16;
        int i17;
        String str16;
        int i18;
        int i19;
        String str17;
        s rVar;
        ArrayList arrayList11;
        int iH;
        int i20;
        boolean z7;
        f fVar;
        String str18;
        String[] strArrSplit;
        f fVar2;
        int i21;
        String str19;
        String str20;
        int i22;
        int iM2;
        f fVar3;
        f fVar4;
        String str21;
        int i23;
        String str22;
        int i24;
        String str23;
        int i25;
        String[] strArrW2;
        int length2;
        int i26;
        ArrayList arrayList12;
        int i27;
        C0090o c0090oA;
        String str24;
        String str25;
        ArrayList arrayList13;
        long j17;
        String str26;
        ArrayList arrayList14;
        C0091p c0091p;
        I i28;
        s sVar;
        m kVar;
        int i29;
        String str27;
        int i30;
        C0086k c0086k;
        int size;
        C0086k c0086k2;
        int i31;
        C0086k c0086k3;
        C0086k c0086k4;
        int i32 = 0;
        String[] strArrSplit2 = new String[0];
        String str28 = null;
        String attributeValue = xmlPullParser.getAttributeValue(null, "profiles");
        if (attributeValue != null) {
            strArrSplit2 = attributeValue.split(",");
        }
        int length3 = strArrSplit2.length;
        int i33 = 0;
        while (true) {
            z4 = true;
            if (i33 >= length3) {
                z5 = false;
                break;
            }
            if (strArrSplit2[i33].startsWith("urn:dvb:dash:profile:dvb-dash:")) {
                z5 = true;
                break;
            }
            i33++;
        }
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "availabilityStartTime");
        long j18 = -9223372036854775807L;
        long jP = attributeValue2 == null ? -9223372036854775807L : G.P(attributeValue2);
        long jI = i(xmlPullParser, "mediaPresentationDuration", -9223372036854775807L);
        long jI2 = i(xmlPullParser, "minBufferTime", -9223372036854775807L);
        boolean zEquals = "dynamic".equals(xmlPullParser.getAttributeValue(null, "type"));
        long jI3 = zEquals ? i(xmlPullParser, "minimumUpdatePeriod", -9223372036854775807L) : -9223372036854775807L;
        long jI4 = zEquals ? i(xmlPullParser, "timeShiftBufferDepth", -9223372036854775807L) : -9223372036854775807L;
        long jI5 = zEquals ? i(xmlPullParser, "suggestedPresentationDelay", -9223372036854775807L) : -9223372036854775807L;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "publishTime");
        long jP2 = attributeValue3 == null ? -9223372036854775807L : G.P(attributeValue3);
        long jD = zEquals ? 0L : -9223372036854775807L;
        ArrayList arrayListN = r.n(new b(z5 ? 1 : Integer.MIN_VALUE, 1, uri.toString(), uri.toString()));
        ArrayList arrayList15 = new ArrayList();
        ArrayList arrayList16 = new ArrayList();
        long j19 = zEquals ? -9223372036854775807L : 0L;
        boolean z8 = false;
        boolean z9 = false;
        i iVar = null;
        L1.a aVar = null;
        Uri uriQ = null;
        C0096v c0096v = null;
        while (true) {
            xmlPullParser.next();
            String str29 = "BaseURL";
            if (AbstractC0126a.m(xmlPullParser, "BaseURL")) {
                if (!z8) {
                    jD = d(xmlPullParser, jD);
                    z8 = z4;
                }
                arrayList16.addAll(e(xmlPullParser, arrayListN, z5));
                arrayListN = arrayListN;
                j4 = j18;
                arrayList16 = arrayList16;
                z5 = z5;
                i4 = i32;
                z6 = z4;
                arrayList15 = arrayList15;
            } else {
                i4 = i32;
                j4 = j18;
                String str30 = "lang";
                if (AbstractC0126a.m(xmlPullParser, "ProgramInformation")) {
                    String attributeValue4 = xmlPullParser.getAttributeValue(str28, "moreInformationURL");
                    String str31 = attributeValue4 == null ? str28 : attributeValue4;
                    String attributeValue5 = xmlPullParser.getAttributeValue(str28, "lang");
                    String str32 = attributeValue5 == null ? str28 : attributeValue5;
                    String strNextText = str28;
                    String strNextText2 = strNextText;
                    String strNextText3 = strNextText2;
                    while (true) {
                        xmlPullParser.next();
                        if (AbstractC0126a.m(xmlPullParser, "Title")) {
                            strNextText = xmlPullParser.nextText();
                        } else if (AbstractC0126a.m(xmlPullParser, "Source")) {
                            strNextText2 = xmlPullParser.nextText();
                        } else if (AbstractC0126a.m(xmlPullParser, "Copyright")) {
                            strNextText3 = xmlPullParser.nextText();
                        } else {
                            b(xmlPullParser);
                        }
                        String str33 = strNextText;
                        String str34 = strNextText2;
                        String str35 = strNextText3;
                        if (AbstractC0126a.k(xmlPullParser, "ProgramInformation")) {
                            iVar = new i(str33, str34, str35, str31, str32);
                        } else {
                            strNextText = str33;
                            strNextText2 = str34;
                            strNextText3 = str35;
                        }
                    }
                } else {
                    String str36 = "schemeIdUri";
                    if (AbstractC0126a.m(xmlPullParser, "UTCTiming")) {
                        arrayListN = arrayListN;
                        arrayList16 = arrayList16;
                        aVar = new L1.a(xmlPullParser.getAttributeValue(str28, "schemeIdUri"), 1, xmlPullParser.getAttributeValue(str28, "value"));
                        z5 = z5;
                        z6 = true;
                        arrayList15 = arrayList15;
                        j4 = j4;
                    } else if (AbstractC0126a.m(xmlPullParser, "Location")) {
                        uriQ = AbstractC0126a.q(uri.toString(), xmlPullParser.nextText());
                    } else if (AbstractC0126a.m(xmlPullParser, "ServiceDescription")) {
                        long j20 = j4;
                        long j21 = j20;
                        long j22 = j21;
                        float f6 = -3.4028235E38f;
                        float f7 = -3.4028235E38f;
                        while (true) {
                            xmlPullParser.next();
                            if (AbstractC0126a.m(xmlPullParser, "Latency")) {
                                arrayListN = arrayListN;
                                String attributeValue6 = xmlPullParser.getAttributeValue(null, "target");
                                j20 = attributeValue6 == null ? j4 : Long.parseLong(attributeValue6);
                                String attributeValue7 = xmlPullParser.getAttributeValue(null, "min");
                                j21 = attributeValue7 == null ? j4 : Long.parseLong(attributeValue7);
                                String attributeValue8 = xmlPullParser.getAttributeValue(null, "max");
                                j22 = attributeValue8 == null ? j4 : Long.parseLong(attributeValue8);
                            } else {
                                arrayListN = arrayListN;
                                if (AbstractC0126a.m(xmlPullParser, "PlaybackRate")) {
                                    String attributeValue9 = xmlPullParser.getAttributeValue(null, "min");
                                    f6 = attributeValue9 == null ? -3.4028235E38f : Float.parseFloat(attributeValue9);
                                    String attributeValue10 = xmlPullParser.getAttributeValue(null, "max");
                                    f7 = attributeValue10 == null ? -3.4028235E38f : Float.parseFloat(attributeValue10);
                                }
                            }
                            long j23 = j20;
                            long j24 = jD;
                            long j25 = j21;
                            long j26 = jI4;
                            long j27 = j22;
                            if (AbstractC0126a.k(xmlPullParser, "ServiceDescription")) {
                                C0096v c0096v2 = new C0096v();
                                c0096v2.f2280a = j23;
                                c0096v2.f2281b = j25;
                                c0096v2.f2282c = j27;
                                c0096v2.d = f6;
                                c0096v2.f2283e = f7;
                                c0096v = c0096v2;
                                z5 = z5;
                                j4 = j4;
                                jD = j24;
                                j5 = j26;
                                z6 = true;
                                arrayList16 = arrayList16;
                                arrayList15 = arrayList15;
                            } else {
                                j22 = j27;
                                jI4 = j26;
                                arrayListN = arrayListN;
                                j21 = j25;
                                jD = j24;
                                j20 = j23;
                            }
                        }
                    } else {
                        arrayListN = arrayListN;
                        long j28 = jD;
                        long j29 = jI4;
                        if (!AbstractC0126a.m(xmlPullParser, "Period") || z9) {
                            z5 = z5;
                            j4 = j4;
                            j5 = j29;
                            z6 = true;
                            j6 = j19;
                            j7 = j28;
                            arrayList16 = arrayList16;
                            b(xmlPullParser);
                        } else {
                            ArrayList arrayList17 = !arrayList16.isEmpty() ? arrayList16 : arrayListN;
                            String str37 = "id";
                            String attributeValue11 = xmlPullParser.getAttributeValue(null, "id");
                            long jI6 = i(xmlPullParser, "start", j19);
                            String str38 = "duration";
                            long j30 = jP != j4 ? jP + jI6 : j4;
                            long jI7 = i(xmlPullParser, "duration", j4);
                            ArrayList arrayList18 = new ArrayList();
                            ArrayList arrayList19 = new ArrayList();
                            ArrayList arrayList20 = new ArrayList();
                            long j31 = j4;
                            String str39 = "value";
                            Object obj = "Period";
                            int i34 = i4;
                            long jD2 = j28;
                            s sVarR = null;
                            while (true) {
                                xmlPullParser.next();
                                if (AbstractC0126a.m(xmlPullParser, str29)) {
                                    if (i34 == 0) {
                                        jD2 = d(xmlPullParser, jD2);
                                        i34 = 1;
                                    }
                                    arrayList20.addAll(e(xmlPullParser, arrayList17, z5));
                                    arrayList = arrayList17;
                                    str = str30;
                                    str3 = str37;
                                    str29 = str29;
                                    str4 = str38;
                                    arrayList2 = arrayList20;
                                    z5 = z5;
                                    j8 = jI7;
                                    j5 = j29;
                                    j9 = j30;
                                    arrayList18 = arrayList18;
                                    arrayList19 = arrayList19;
                                    z6 = true;
                                    j4 = -9223372036854775807L;
                                    j6 = j19;
                                    str2 = str36;
                                    j7 = j28;
                                    arrayList16 = arrayList16;
                                } else {
                                    long j32 = jD2;
                                    String str40 = str36;
                                    if (AbstractC0126a.m(xmlPullParser, "AdaptationSet")) {
                                        if (arrayList20.isEmpty()) {
                                            arrayList3 = arrayList17;
                                            arrayList = arrayList3;
                                        } else {
                                            arrayList = arrayList17;
                                            arrayList3 = arrayList20;
                                        }
                                        String attributeValue12 = xmlPullParser.getAttributeValue(null, str37);
                                        long j33 = attributeValue12 == null ? -1L : Long.parseLong(attributeValue12);
                                        int iG = g(xmlPullParser);
                                        String str41 = "SegmentTemplate";
                                        String attributeValue13 = xmlPullParser.getAttributeValue(null, "mimeType");
                                        String str42 = "AdaptationSet";
                                        ArrayList arrayList21 = arrayList16;
                                        String attributeValue14 = xmlPullParser.getAttributeValue(null, "codecs");
                                        j6 = j19;
                                        String attributeValue15 = xmlPullParser.getAttributeValue(null, "scte214:supplementalCodecs");
                                        xmlPullParser.getAttributeValue(null, "scte214:supplementalProfiles");
                                        String str43 = str38;
                                        String attributeValue16 = xmlPullParser.getAttributeValue(null, "width");
                                        int i35 = attributeValue16 == null ? -1 : Integer.parseInt(attributeValue16);
                                        arrayList2 = arrayList20;
                                        String attributeValue17 = xmlPullParser.getAttributeValue(null, "height");
                                        int i36 = attributeValue17 == null ? -1 : Integer.parseInt(attributeValue17);
                                        float fJ = j(xmlPullParser, -1.0f);
                                        String str44 = "SegmentList";
                                        String str45 = "SegmentBase";
                                        String attributeValue18 = xmlPullParser.getAttributeValue(null, "audioSamplingRate");
                                        int i37 = attributeValue18 == null ? -1 : Integer.parseInt(attributeValue18);
                                        String attributeValue19 = xmlPullParser.getAttributeValue(null, str30);
                                        String str46 = "audioSamplingRate";
                                        String attributeValue20 = xmlPullParser.getAttributeValue(null, "label");
                                        ArrayList arrayList22 = new ArrayList();
                                        String str47 = attributeValue20;
                                        ArrayList arrayList23 = new ArrayList();
                                        ArrayList arrayList24 = new ArrayList();
                                        ArrayList arrayList25 = new ArrayList();
                                        float f8 = fJ;
                                        ArrayList arrayList26 = new ArrayList();
                                        String str48 = "height";
                                        ArrayList arrayList27 = new ArrayList();
                                        String str49 = "width";
                                        ArrayList arrayList28 = new ArrayList();
                                        String str50 = "scte214:supplementalProfiles";
                                        ArrayList arrayList29 = new ArrayList();
                                        ArrayList arrayList30 = new ArrayList();
                                        String str51 = "codecs";
                                        String str52 = "mimeType";
                                        ArrayList arrayList31 = arrayList25;
                                        int i38 = i4;
                                        s sVarR2 = sVarR;
                                        long j34 = j31;
                                        long jD3 = j32;
                                        String str53 = attributeValue19;
                                        int iC = -1;
                                        String str54 = "scte214:supplementalCodecs";
                                        int i39 = iG;
                                        String str55 = null;
                                        while (true) {
                                            xmlPullParser.next();
                                            if (AbstractC0126a.m(xmlPullParser, str29)) {
                                                if (i38 == 0) {
                                                    jD3 = d(xmlPullParser, jD3);
                                                    i38 = 1;
                                                }
                                                j12 = jD3;
                                                arrayList30.addAll(e(xmlPullParser, arrayList3, z5));
                                            } else {
                                                j12 = jD3;
                                                if (AbstractC0126a.m(xmlPullParser, "ContentProtection")) {
                                                    Pair pairF = f(xmlPullParser);
                                                    Object obj2 = pairF.first;
                                                    if (obj2 != null) {
                                                        str55 = (String) obj2;
                                                    }
                                                    Object obj3 = pairF.second;
                                                    if (obj3 != null) {
                                                        arrayList23.add((C0086k) obj3);
                                                    }
                                                } else {
                                                    if (AbstractC0126a.m(xmlPullParser, "ContentComponent")) {
                                                        String attributeValue21 = xmlPullParser.getAttributeValue(null, str30);
                                                        if (str53 == null) {
                                                            str53 = attributeValue21;
                                                        } else if (attributeValue21 != null) {
                                                            p000a.a.u(str53.equals(attributeValue21));
                                                        }
                                                        int iG2 = g(xmlPullParser);
                                                        if (i39 == -1) {
                                                            i39 = iG2;
                                                        } else if (iG2 != -1) {
                                                            p000a.a.u(i39 == iG2 ? 1 : i4);
                                                        }
                                                    } else {
                                                        if (AbstractC0126a.m(xmlPullParser, "Role")) {
                                                            arrayList26.add(h(xmlPullParser, "Role"));
                                                            str37 = str37;
                                                            str53 = str53;
                                                            i39 = i39;
                                                            str29 = str29;
                                                            z5 = z5;
                                                            arrayList23 = arrayList23;
                                                            str9 = str30;
                                                        } else {
                                                            String str56 = "AudioChannelConfiguration";
                                                            if (AbstractC0126a.m(xmlPullParser, "AudioChannelConfiguration")) {
                                                                str53 = str53;
                                                                iC = c(xmlPullParser, attributeValue14);
                                                                arrayList18 = arrayList18;
                                                                arrayList19 = arrayList19;
                                                                str41 = str41;
                                                                attributeValue15 = attributeValue15;
                                                                str43 = str43;
                                                                str44 = str44;
                                                                str45 = str45;
                                                                str46 = str46;
                                                                arrayList24 = arrayList24;
                                                                f8 = f8;
                                                                str50 = str50;
                                                                arrayList29 = arrayList29;
                                                                str52 = str52;
                                                                arrayList30 = arrayList30;
                                                                arrayList28 = arrayList28;
                                                                jI7 = jI7;
                                                                j6 = j6;
                                                                str54 = str54;
                                                                arrayList27 = arrayList27;
                                                                str9 = str30;
                                                                str10 = str42;
                                                                i5 = i39;
                                                                arrayList5 = arrayList3;
                                                                j7 = j28;
                                                                j9 = j30;
                                                                arrayList16 = arrayList21;
                                                                str8 = attributeValue14;
                                                                arrayList4 = arrayList26;
                                                                j5 = j29;
                                                            } else {
                                                                String str57 = str30;
                                                                if (AbstractC0126a.m(xmlPullParser, "Accessibility")) {
                                                                    arrayList31.add(h(xmlPullParser, "Accessibility"));
                                                                } else if (AbstractC0126a.m(xmlPullParser, "EssentialProperty")) {
                                                                    arrayList27.add(h(xmlPullParser, "EssentialProperty"));
                                                                } else {
                                                                    arrayList23 = arrayList23;
                                                                    if (AbstractC0126a.m(xmlPullParser, "SupplementalProperty")) {
                                                                        arrayList28.add(h(xmlPullParser, "SupplementalProperty"));
                                                                        str9 = str57;
                                                                    } else {
                                                                        String str58 = "SupplementalProperty";
                                                                        Object obj4 = "Representation";
                                                                        String str59 = "InbandEventStream";
                                                                        if (AbstractC0126a.m(xmlPullParser, "Representation")) {
                                                                            ArrayList arrayList32 = !arrayList30.isEmpty() ? arrayList30 : arrayList3;
                                                                            String str60 = "EssentialProperty";
                                                                            String str61 = "ContentProtection";
                                                                            String attributeValue22 = xmlPullParser.getAttributeValue(null, str37);
                                                                            str37 = str37;
                                                                            String attributeValue23 = xmlPullParser.getAttributeValue(null, "bandwidth");
                                                                            if (attributeValue23 == null) {
                                                                                str11 = str52;
                                                                                i6 = -1;
                                                                            } else {
                                                                                i6 = Integer.parseInt(attributeValue23);
                                                                                str11 = str52;
                                                                            }
                                                                            String attributeValue24 = xmlPullParser.getAttributeValue(null, str11);
                                                                            String str62 = str51;
                                                                            int i40 = i6;
                                                                            String str63 = attributeValue24 == null ? attributeValue13 : attributeValue24;
                                                                            String attributeValue25 = xmlPullParser.getAttributeValue(null, str62);
                                                                            String str64 = str54;
                                                                            str51 = str62;
                                                                            str52 = str11;
                                                                            String str65 = attributeValue25 == null ? attributeValue14 : attributeValue25;
                                                                            String attributeValue26 = xmlPullParser.getAttributeValue(null, str64);
                                                                            String str66 = str50;
                                                                            str54 = str64;
                                                                            String str67 = attributeValue26 == null ? attributeValue15 : attributeValue26;
                                                                            xmlPullParser.getAttributeValue(null, str66);
                                                                            str50 = str66;
                                                                            String str68 = str49;
                                                                            String attributeValue27 = xmlPullParser.getAttributeValue(null, str68);
                                                                            int i41 = attributeValue27 == null ? i35 : Integer.parseInt(attributeValue27);
                                                                            str49 = str68;
                                                                            String str69 = str48;
                                                                            String attributeValue28 = xmlPullParser.getAttributeValue(null, str69);
                                                                            int i42 = attributeValue28 == null ? i36 : Integer.parseInt(attributeValue28);
                                                                            str48 = str69;
                                                                            float f9 = f8;
                                                                            String str70 = str53;
                                                                            float fJ2 = j(xmlPullParser, f9);
                                                                            f8 = f9;
                                                                            String str71 = str46;
                                                                            String attributeValue29 = xmlPullParser.getAttributeValue(null, str71);
                                                                            int i43 = attributeValue29 == null ? i37 : Integer.parseInt(attributeValue29);
                                                                            ArrayList arrayList33 = new ArrayList();
                                                                            ArrayList arrayList34 = new ArrayList();
                                                                            ArrayList arrayList35 = new ArrayList(arrayList27);
                                                                            ArrayList arrayList36 = arrayList27;
                                                                            ArrayList arrayList37 = new ArrayList(arrayList28);
                                                                            ArrayList arrayList38 = new ArrayList();
                                                                            ArrayList arrayList39 = arrayList35;
                                                                            str46 = str71;
                                                                            String str72 = attributeValue14;
                                                                            int i44 = i39;
                                                                            int i45 = i4;
                                                                            s sVarR3 = sVarR2;
                                                                            long j35 = j34;
                                                                            int iC2 = iC;
                                                                            long jD4 = j12;
                                                                            String str73 = null;
                                                                            while (true) {
                                                                                xmlPullParser.next();
                                                                                if (AbstractC0126a.m(xmlPullParser, str29)) {
                                                                                    if (i45 == 0) {
                                                                                        jD4 = d(xmlPullParser, jD4);
                                                                                        i45 = 1;
                                                                                    }
                                                                                    f3 = fJ2;
                                                                                    arrayList38.addAll(e(xmlPullParser, arrayList32, z5));
                                                                                } else {
                                                                                    f3 = fJ2;
                                                                                    if (AbstractC0126a.m(xmlPullParser, str56)) {
                                                                                        iC2 = c(xmlPullParser, str65);
                                                                                    } else {
                                                                                        String str74 = str45;
                                                                                        if (AbstractC0126a.m(xmlPullParser, str74)) {
                                                                                            sVarR3 = o(xmlPullParser, (r) sVarR3);
                                                                                            str12 = str74;
                                                                                            i7 = iC2;
                                                                                            f5 = f3;
                                                                                            j35 = j35;
                                                                                            arrayList7 = arrayList37;
                                                                                            arrayList5 = arrayList3;
                                                                                            j7 = j28;
                                                                                            j15 = j30;
                                                                                            arrayList16 = arrayList21;
                                                                                            str8 = str72;
                                                                                            arrayList6 = arrayList26;
                                                                                            j16 = jI7;
                                                                                            j5 = j29;
                                                                                            j6 = j6;
                                                                                            arrayList27 = arrayList36;
                                                                                        } else {
                                                                                            arrayList38 = arrayList38;
                                                                                            String str75 = str44;
                                                                                            if (AbstractC0126a.m(xmlPullParser, str75)) {
                                                                                                arrayList30 = arrayList30;
                                                                                                str29 = str29;
                                                                                                long jD5 = d(xmlPullParser, j35);
                                                                                                str44 = str75;
                                                                                                str12 = str74;
                                                                                                arrayList32 = arrayList32;
                                                                                                str56 = str56;
                                                                                                long j36 = j30;
                                                                                                arrayList18 = arrayList18;
                                                                                                arrayList19 = arrayList19;
                                                                                                str42 = str42;
                                                                                                str43 = str43;
                                                                                                i43 = i43;
                                                                                                str70 = str70;
                                                                                                arrayList29 = arrayList29;
                                                                                                i40 = i40;
                                                                                                str57 = str57;
                                                                                                str60 = str60;
                                                                                                str37 = str37;
                                                                                                str8 = str72;
                                                                                                i44 = i44;
                                                                                                arrayList33 = arrayList33;
                                                                                                f5 = f3;
                                                                                                arrayList28 = arrayList28;
                                                                                                arrayList6 = arrayList26;
                                                                                                str65 = str65;
                                                                                                long j37 = j29;
                                                                                                str51 = str51;
                                                                                                arrayList34 = arrayList34;
                                                                                                arrayList5 = arrayList3;
                                                                                                long j38 = jI7;
                                                                                                j7 = j28;
                                                                                                arrayList16 = arrayList21;
                                                                                                j6 = j6;
                                                                                                arrayList27 = arrayList36;
                                                                                                sVarR3 = p(xmlPullParser, (o) sVarR3, j36, j38, jD4, jD5, j37);
                                                                                                j16 = j38;
                                                                                                j15 = j36;
                                                                                                j35 = jD5;
                                                                                                z5 = z5;
                                                                                                str41 = str41;
                                                                                                str58 = str58;
                                                                                                str59 = str59;
                                                                                                str73 = str73;
                                                                                                i7 = iC2;
                                                                                                arrayList7 = arrayList37;
                                                                                                j5 = j37;
                                                                                                arrayList39 = arrayList39;
                                                                                            } else {
                                                                                                str44 = str75;
                                                                                                str12 = str74;
                                                                                                arrayList30 = arrayList30;
                                                                                                str29 = str29;
                                                                                                arrayList32 = arrayList32;
                                                                                                str56 = str56;
                                                                                                arrayList18 = arrayList18;
                                                                                                arrayList19 = arrayList19;
                                                                                                String str76 = str41;
                                                                                                str42 = str42;
                                                                                                str43 = str43;
                                                                                                i43 = i43;
                                                                                                str70 = str70;
                                                                                                arrayList29 = arrayList29;
                                                                                                i40 = i40;
                                                                                                str57 = str57;
                                                                                                str60 = str60;
                                                                                                str37 = str37;
                                                                                                i44 = i44;
                                                                                                arrayList33 = arrayList33;
                                                                                                ArrayList arrayList40 = arrayList37;
                                                                                                f5 = f3;
                                                                                                arrayList28 = arrayList28;
                                                                                                str65 = str65;
                                                                                                str51 = str51;
                                                                                                arrayList34 = arrayList34;
                                                                                                long j39 = j29;
                                                                                                arrayList5 = arrayList3;
                                                                                                j7 = j28;
                                                                                                j15 = j30;
                                                                                                arrayList16 = arrayList21;
                                                                                                str8 = str72;
                                                                                                arrayList6 = arrayList26;
                                                                                                j16 = jI7;
                                                                                                j6 = j6;
                                                                                                arrayList27 = arrayList36;
                                                                                                if (AbstractC0126a.m(xmlPullParser, str76)) {
                                                                                                    j5 = j39;
                                                                                                    long jD6 = d(xmlPullParser, j35);
                                                                                                    str41 = str76;
                                                                                                    z5 = z5;
                                                                                                    long j40 = jD4;
                                                                                                    sVarR3 = r(xmlPullParser, (p) sVarR3, arrayList28, j15, j16, j40, jD6, j5);
                                                                                                    jD4 = j40;
                                                                                                    j15 = j15;
                                                                                                    j35 = jD6;
                                                                                                } else {
                                                                                                    str41 = str76;
                                                                                                    z5 = z5;
                                                                                                    str61 = str61;
                                                                                                    j5 = j39;
                                                                                                    if (AbstractC0126a.m(xmlPullParser, str61)) {
                                                                                                        Pair pairF2 = f(xmlPullParser);
                                                                                                        Object obj5 = pairF2.first;
                                                                                                        if (obj5 != null) {
                                                                                                            str73 = (String) obj5;
                                                                                                        }
                                                                                                        Object obj6 = pairF2.second;
                                                                                                        if (obj6 != null) {
                                                                                                            arrayList33.add((C0086k) obj6);
                                                                                                        }
                                                                                                        str61 = str61;
                                                                                                        j35 = j35;
                                                                                                    } else {
                                                                                                        str59 = str59;
                                                                                                        if (AbstractC0126a.m(xmlPullParser, str59)) {
                                                                                                            arrayList34.add(h(xmlPullParser, str59));
                                                                                                            arrayList39 = arrayList39;
                                                                                                        } else {
                                                                                                            if (AbstractC0126a.m(xmlPullParser, str60)) {
                                                                                                                arrayList39 = arrayList39;
                                                                                                                arrayList39.add(h(xmlPullParser, str60));
                                                                                                            } else {
                                                                                                                str58 = str58;
                                                                                                                arrayList39 = arrayList39;
                                                                                                                if (AbstractC0126a.m(xmlPullParser, str58)) {
                                                                                                                    str61 = str61;
                                                                                                                    j35 = j35;
                                                                                                                    arrayList7 = arrayList40;
                                                                                                                    arrayList7.add(h(xmlPullParser, str58));
                                                                                                                } else {
                                                                                                                    str61 = str61;
                                                                                                                    j35 = j35;
                                                                                                                    arrayList7 = arrayList40;
                                                                                                                    b(xmlPullParser);
                                                                                                                }
                                                                                                            }
                                                                                                            str73 = str73;
                                                                                                            i7 = iC2;
                                                                                                        }
                                                                                                        arrayList7 = arrayList40;
                                                                                                        str73 = str73;
                                                                                                        i7 = iC2;
                                                                                                    }
                                                                                                }
                                                                                                str58 = str58;
                                                                                                str59 = str59;
                                                                                                str73 = str73;
                                                                                                arrayList39 = arrayList39;
                                                                                                i7 = iC2;
                                                                                                arrayList7 = arrayList40;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    if (AbstractC0126a.k(xmlPullParser, obj4)) {
                                                                                        if (U.G.i(str63)) {
                                                                                            if (str65 == null) {
                                                                                                strD2 = null;
                                                                                            } else {
                                                                                                strArrW2 = G.W(str65);
                                                                                                length2 = strArrW2.length;
                                                                                                i26 = i4;
                                                                                                while (true) {
                                                                                                    if (i26 >= length2) {
                                                                                                        strD2 = null;
                                                                                                    } else {
                                                                                                        strD2 = U.G.d(strArrW2[i26]);
                                                                                                        if (strD2 != null || !U.G.i(strD2)) {
                                                                                                            i26++;
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            strD = strD2;
                                                                                            str13 = str63;
                                                                                        } else if (U.G.m(str63)) {
                                                                                            if (str65 == null) {
                                                                                                strD2 = null;
                                                                                            } else {
                                                                                                strArrW = G.W(str65);
                                                                                                length = strArrW.length;
                                                                                                i8 = i4;
                                                                                                while (true) {
                                                                                                    if (i8 >= length) {
                                                                                                        strD2 = null;
                                                                                                    } else {
                                                                                                        strD2 = U.G.d(strArrW[i8]);
                                                                                                        if (strD2 != null || !U.G.m(strD2)) {
                                                                                                            i8++;
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            strD = strD2;
                                                                                            str13 = str63;
                                                                                        } else if (U.G.l(str63) && !U.G.k(str63)) {
                                                                                            str13 = str63;
                                                                                            if ("application/mp4".equals(str13)) {
                                                                                                strD = U.G.d(str65);
                                                                                                if ("text/vtt".equals(strD)) {
                                                                                                    strD = "application/x-mp4-vtt";
                                                                                                }
                                                                                            } else {
                                                                                                strD = null;
                                                                                            }
                                                                                        } else {
                                                                                            strD = str63;
                                                                                            str13 = strD;
                                                                                        }
                                                                                        if ("audio/eac3".equals(strD)) {
                                                                                            i24 = i4;
                                                                                            while (true) {
                                                                                                str14 = "ec+3";
                                                                                                if (i24 < arrayList7.size()) {
                                                                                                    f fVar5 = (f) arrayList7.get(i24);
                                                                                                    arrayList8 = arrayList7;
                                                                                                    str23 = fVar5.f5274a;
                                                                                                    String str77 = fVar5.f5275b;
                                                                                                    i25 = i24;
                                                                                                    if (("tag:dolby.com,2018:dash:EC3_ExtensionType:2018".equals(str23) || !"JOC".equals(str77)) && !("tag:dolby.com,2014:dash:DolbyDigitalPlusExtensionType:2014".equals(str23) && "ec+3".equals(str77))) {
                                                                                                        i24 = i25 + 1;
                                                                                                        arrayList7 = arrayList8;
                                                                                                    } else {
                                                                                                        strD = "audio/eac3-joc";
                                                                                                    }
                                                                                                } else {
                                                                                                    arrayList8 = arrayList7;
                                                                                                    strD = "audio/eac3";
                                                                                                }
                                                                                            }
                                                                                            if (!"audio/eac3-joc".equals(strD)) {
                                                                                            }
                                                                                            str15 = str67;
                                                                                            if (U.G.j(str14, str15)) {
                                                                                                if (str15 != null) {
                                                                                                    str22 = str15;
                                                                                                } else {
                                                                                                    str22 = str14;
                                                                                                }
                                                                                                strD = "video/dolby-vision";
                                                                                                str14 = str22;
                                                                                            }
                                                                                            i9 = i4;
                                                                                            i10 = i9;
                                                                                            while (i9 < arrayList6.size()) {
                                                                                                ArrayList arrayList41 = arrayList6;
                                                                                                int i46 = i9;
                                                                                                fVar4 = (f) arrayList41.get(i9);
                                                                                                long j41 = j15;
                                                                                                if (!a.p("urn:mpeg:dash:role:2011", fVar4.f5274a)) {
                                                                                                    str21 = fVar4.f5275b;
                                                                                                    if (str21 == null && (str21.equals("forced_subtitle") || str21.equals("forced-subtitle"))) {
                                                                                                        i23 = 2;
                                                                                                    } else {
                                                                                                        i23 = i4;
                                                                                                    }
                                                                                                    i10 |= i23;
                                                                                                }
                                                                                                i9 = i46 + 1;
                                                                                                arrayList6 = arrayList41;
                                                                                                j15 = j41;
                                                                                            }
                                                                                            long j42 = j15;
                                                                                            arrayList9 = arrayList6;
                                                                                            i11 = i4;
                                                                                            iM = i11;
                                                                                            while (i11 < arrayList9.size()) {
                                                                                                fVar3 = (f) arrayList9.get(i11);
                                                                                                int i47 = i11;
                                                                                                if (a.p("urn:mpeg:dash:role:2011", fVar3.f5274a)) {
                                                                                                    iM |= m(fVar3.f5275b);
                                                                                                }
                                                                                                i11 = i47 + 1;
                                                                                            }
                                                                                            int i48 = iM;
                                                                                            i12 = i4;
                                                                                            i13 = i12;
                                                                                            while (i12 < arrayList31.size()) {
                                                                                                ArrayList arrayList42 = arrayList31;
                                                                                                int i49 = i12;
                                                                                                fVar2 = (f) arrayList42.get(i12);
                                                                                                i21 = i13;
                                                                                                str19 = fVar2.f5274a;
                                                                                                String str78 = str13;
                                                                                                str20 = fVar2.f5275b;
                                                                                                if (a.p("urn:mpeg:dash:role:2011", str19)) {
                                                                                                    iM2 = m(str20);
                                                                                                } else {
                                                                                                    if (a.p("urn:tva:metadata:cs:AudioPurposeCS:2007", fVar2.f5274a)) {
                                                                                                        i13 = i21;
                                                                                                    } else if (str20 == null) {
                                                                                                        switch (str20.hashCode()) {
                                                                                                            case 49:
                                                                                                                if (str20.equals("1")) {
                                                                                                                    i22 = i4;
                                                                                                                } else {
                                                                                                                    i22 = -1;
                                                                                                                }
                                                                                                                break;
                                                                                                            case 50:
                                                                                                                if (str20.equals("2")) {
                                                                                                                    i22 = 1;
                                                                                                                } else {
                                                                                                                    i22 = -1;
                                                                                                                }
                                                                                                                break;
                                                                                                            case 51:
                                                                                                                if (str20.equals("3")) {
                                                                                                                    i22 = 2;
                                                                                                                } else {
                                                                                                                    i22 = -1;
                                                                                                                }
                                                                                                                break;
                                                                                                            case 52:
                                                                                                                if (str20.equals("4")) {
                                                                                                                    i22 = 3;
                                                                                                                } else {
                                                                                                                    i22 = -1;
                                                                                                                }
                                                                                                                break;
                                                                                                            case 53:
                                                                                                            default:
                                                                                                                i22 = -1;
                                                                                                                break;
                                                                                                            case 54:
                                                                                                                if (str20.equals("6")) {
                                                                                                                    i22 = 4;
                                                                                                                } else {
                                                                                                                    i22 = -1;
                                                                                                                }
                                                                                                                break;
                                                                                                        }
                                                                                                        switch (i22) {
                                                                                                            case 0:
                                                                                                                iM2 = 512;
                                                                                                                break;
                                                                                                            case 1:
                                                                                                                iM2 = 2048;
                                                                                                                break;
                                                                                                            case 2:
                                                                                                                iM2 = 4;
                                                                                                                break;
                                                                                                            case 3:
                                                                                                                iM2 = 8;
                                                                                                                break;
                                                                                                            case 4:
                                                                                                                iM2 = 1;
                                                                                                                break;
                                                                                                            default:
                                                                                                                iM2 = i4;
                                                                                                                break;
                                                                                                        }
                                                                                                    } else {
                                                                                                        iM2 = i4;
                                                                                                    }
                                                                                                    i12 = i49 + 1;
                                                                                                    arrayList31 = arrayList42;
                                                                                                    str13 = str78;
                                                                                                }
                                                                                                i13 = i21 | iM2;
                                                                                                i12 = i49 + 1;
                                                                                                arrayList31 = arrayList42;
                                                                                                str13 = str78;
                                                                                            }
                                                                                            String str79 = str13;
                                                                                            arrayList10 = arrayList31;
                                                                                            int iN = i48 | i13 | n(arrayList39) | n(arrayList8);
                                                                                            i14 = i4;
                                                                                            while (true) {
                                                                                                if (i14 < arrayList39.size()) {
                                                                                                    fVar = (f) arrayList39.get(i14);
                                                                                                    int i50 = i14;
                                                                                                    if ((a.p("http://dashif.org/thumbnail_tile", fVar.f5274a) || a.p("http://dashif.org/guidelines/thumbnail_tile", fVar.f5274a)) && (str18 = fVar.f5275b) != null) {
                                                                                                        String str80 = G.f2730a;
                                                                                                        strArrSplit = str18.split("x", -1);
                                                                                                        if (strArrSplit.length != 2) {
                                                                                                            continue;
                                                                                                        } else {
                                                                                                            try {
                                                                                                                pairCreate = Pair.create(Integer.valueOf(Integer.parseInt(strArrSplit[i4])), Integer.valueOf(Integer.parseInt(strArrSplit[1])));
                                                                                                            } catch (NumberFormatException unused) {
                                                                                                                continue;
                                                                                                                i14 = i50 + 1;
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                    i14 = i50 + 1;
                                                                                                } else {
                                                                                                    pairCreate = null;
                                                                                                }
                                                                                            }
                                                                                            c0090o = new C0090o();
                                                                                            c0090o.f2220a = attributeValue22;
                                                                                            c0090o.f2229l = U.G.n(str79);
                                                                                            c0090o.f2230m = U.G.n(strD);
                                                                                            c0090o.f2227j = str14;
                                                                                            c0090o.f2226i = i40;
                                                                                            c0090o.f2223e = i10;
                                                                                            c0090o.f2224f = iN;
                                                                                            String str81 = str70;
                                                                                            c0090o.d = str81;
                                                                                            if (pairCreate != null) {
                                                                                                iIntValue = ((Integer) pairCreate.first).intValue();
                                                                                            } else {
                                                                                                iIntValue = -1;
                                                                                            }
                                                                                            c0090o.L = iIntValue;
                                                                                            if (pairCreate != null) {
                                                                                                iIntValue2 = ((Integer) pairCreate.second).intValue();
                                                                                            } else {
                                                                                                iIntValue2 = -1;
                                                                                            }
                                                                                            c0090o.f2218M = iIntValue2;
                                                                                            if (U.G.m(strD)) {
                                                                                                c0090o.f2236t = i41;
                                                                                                c0090o.u = i42;
                                                                                                c0090o.x = f5;
                                                                                            } else {
                                                                                                i15 = i41;
                                                                                                i16 = i42;
                                                                                                if (U.G.i(strD)) {
                                                                                                    c0090o.f2211E = i7;
                                                                                                    c0090o.f2212F = i43;
                                                                                                } else if (U.G.l(strD)) {
                                                                                                    if ("application/cea-608".equals(strD)) {
                                                                                                        i19 = i4;
                                                                                                        while (true) {
                                                                                                            if (i19 < arrayList10.size()) {
                                                                                                                f fVar6 = (f) arrayList10.get(i19);
                                                                                                                str17 = fVar6.f5274a;
                                                                                                                String str82 = fVar6.f5275b;
                                                                                                                if (!"urn:scte:dash:cc:cea-608:2015".equals(str17) && str82 != null) {
                                                                                                                    Matcher matcher = f5270m.matcher(str82);
                                                                                                                    if (matcher.matches()) {
                                                                                                                        i18 = Integer.parseInt(matcher.group(1));
                                                                                                                    } else {
                                                                                                                        AbstractC0126a.s("MpdParser", "Unable to parse CEA-608 channel number from: ".concat(str82));
                                                                                                                    }
                                                                                                                }
                                                                                                                i19++;
                                                                                                            } else {
                                                                                                                i18 = -1;
                                                                                                            }
                                                                                                        }
                                                                                                    } else if ("application/cea-708".equals(strD)) {
                                                                                                        i17 = i4;
                                                                                                        while (true) {
                                                                                                            if (i17 < arrayList10.size()) {
                                                                                                                f fVar7 = (f) arrayList10.get(i17);
                                                                                                                str16 = fVar7.f5274a;
                                                                                                                String str83 = fVar7.f5275b;
                                                                                                                if (!"urn:scte:dash:cc:cea-708:2015".equals(str16) && str83 != null) {
                                                                                                                    Matcher matcher2 = n.matcher(str83);
                                                                                                                    if (matcher2.matches()) {
                                                                                                                        i18 = Integer.parseInt(matcher2.group(1));
                                                                                                                    } else {
                                                                                                                        AbstractC0126a.s("MpdParser", "Unable to parse CEA-708 service block number from: ".concat(str83));
                                                                                                                    }
                                                                                                                }
                                                                                                                i17++;
                                                                                                            } else {
                                                                                                                i18 = -1;
                                                                                                            }
                                                                                                        }
                                                                                                    } else {
                                                                                                        i18 = -1;
                                                                                                    }
                                                                                                    c0090o.f2216J = i18;
                                                                                                } else if (U.G.k(strD)) {
                                                                                                    c0090o.f2236t = i15;
                                                                                                    c0090o.u = i16;
                                                                                                }
                                                                                            }
                                                                                            C0091p c0091p2 = new C0091p(c0090o);
                                                                                            if (sVarR3 != null) {
                                                                                                rVar = sVarR3;
                                                                                            } else {
                                                                                                rVar = new r(null, 1L, 0L, 0L, 0L);
                                                                                            }
                                                                                            if (arrayList38.isEmpty()) {
                                                                                                arrayList11 = arrayList32;
                                                                                            } else {
                                                                                                arrayList11 = arrayList38;
                                                                                            }
                                                                                            d dVar = new d(c0091p2, arrayList11, rVar, str73, arrayList33, arrayList34, arrayList39, arrayList8);
                                                                                            iH = U.G.h(c0091p2.n);
                                                                                            i20 = i44;
                                                                                            if (i20 != -1) {
                                                                                                if (iH != -1) {
                                                                                                    if (i20 == iH) {
                                                                                                        z7 = 1;
                                                                                                    } else {
                                                                                                        z7 = i4;
                                                                                                    }
                                                                                                    p000a.a.u(z7);
                                                                                                }
                                                                                                iH = i20;
                                                                                            }
                                                                                            ArrayList arrayList43 = arrayList29;
                                                                                            arrayList43.add(dVar);
                                                                                            str53 = str81;
                                                                                            arrayList31 = arrayList10;
                                                                                            arrayList4 = arrayList9;
                                                                                            arrayList29 = arrayList43;
                                                                                            attributeValue15 = attributeValue15;
                                                                                            arrayList24 = arrayList24;
                                                                                            j9 = j42;
                                                                                            str9 = str57;
                                                                                            str10 = str42;
                                                                                            str44 = str44;
                                                                                            str45 = str12;
                                                                                            str41 = str41;
                                                                                            arrayList28 = arrayList28;
                                                                                            jI7 = j16;
                                                                                            i5 = iH;
                                                                                        } else {
                                                                                            arrayList8 = arrayList7;
                                                                                        }
                                                                                        str14 = str65;
                                                                                        str15 = str67;
                                                                                        if (U.G.j(str14, str15)) {
                                                                                            if (str15 != null) {
                                                                                                str22 = str15;
                                                                                            } else {
                                                                                                str22 = str14;
                                                                                            }
                                                                                            strD = "video/dolby-vision";
                                                                                            str14 = str22;
                                                                                        }
                                                                                        i9 = i4;
                                                                                        i10 = i9;
                                                                                        while (i9 < arrayList6.size()) {
                                                                                            ArrayList arrayList44 = arrayList6;
                                                                                            int i410 = i9;
                                                                                            fVar4 = (f) arrayList44.get(i9);
                                                                                            long j43 = j15;
                                                                                            if (!a.p("urn:mpeg:dash:role:2011", fVar4.f5274a)) {
                                                                                                str21 = fVar4.f5275b;
                                                                                                if (str21 == null) {
                                                                                                    i23 = i4;
                                                                                                } else {
                                                                                                    i23 = 2;
                                                                                                }
                                                                                                i10 |= i23;
                                                                                            }
                                                                                            i9 = i410 + 1;
                                                                                            arrayList6 = arrayList44;
                                                                                            j15 = j43;
                                                                                        }
                                                                                        long j44 = j15;
                                                                                        arrayList9 = arrayList6;
                                                                                        i11 = i4;
                                                                                        iM = i11;
                                                                                        while (i11 < arrayList9.size()) {
                                                                                            fVar3 = (f) arrayList9.get(i11);
                                                                                            int i411 = i11;
                                                                                            if (a.p("urn:mpeg:dash:role:2011", fVar3.f5274a)) {
                                                                                                iM |= m(fVar3.f5275b);
                                                                                            }
                                                                                            i11 = i411 + 1;
                                                                                        }
                                                                                        int i412 = iM;
                                                                                        i12 = i4;
                                                                                        i13 = i12;
                                                                                        while (i12 < arrayList31.size()) {
                                                                                            ArrayList arrayList45 = arrayList31;
                                                                                            int i413 = i12;
                                                                                            fVar2 = (f) arrayList45.get(i12);
                                                                                            i21 = i13;
                                                                                            str19 = fVar2.f5274a;
                                                                                            String str710 = str13;
                                                                                            str20 = fVar2.f5275b;
                                                                                            if (a.p("urn:mpeg:dash:role:2011", str19)) {
                                                                                                iM2 = m(str20);
                                                                                            } else {
                                                                                                if (a.p("urn:tva:metadata:cs:AudioPurposeCS:2007", fVar2.f5274a)) {
                                                                                                    i13 = i21;
                                                                                                } else if (str20 == null) {
                                                                                                    switch (str20.hashCode()) {
                                                                                                        case 49:
                                                                                                            if (str20.equals("1")) {
                                                                                                                i22 = -1;
                                                                                                            } else {
                                                                                                                i22 = i4;
                                                                                                            }
                                                                                                            break;
                                                                                                        case 50:
                                                                                                            if (str20.equals("2")) {
                                                                                                                i22 = -1;
                                                                                                            } else {
                                                                                                                i22 = 1;
                                                                                                            }
                                                                                                            break;
                                                                                                        case 51:
                                                                                                            if (str20.equals("3")) {
                                                                                                                i22 = -1;
                                                                                                            } else {
                                                                                                                i22 = 2;
                                                                                                            }
                                                                                                            break;
                                                                                                        case 52:
                                                                                                            if (str20.equals("4")) {
                                                                                                                i22 = -1;
                                                                                                            } else {
                                                                                                                i22 = 3;
                                                                                                            }
                                                                                                            break;
                                                                                                        case 53:
                                                                                                        default:
                                                                                                            i22 = -1;
                                                                                                            break;
                                                                                                        case 54:
                                                                                                            if (str20.equals("6")) {
                                                                                                                i22 = -1;
                                                                                                            } else {
                                                                                                                i22 = 4;
                                                                                                            }
                                                                                                            break;
                                                                                                    }
                                                                                                    switch (i22) {
                                                                                                        case 0:
                                                                                                            iM2 = 512;
                                                                                                            break;
                                                                                                        case 1:
                                                                                                            iM2 = 2048;
                                                                                                            break;
                                                                                                        case 2:
                                                                                                            iM2 = 4;
                                                                                                            break;
                                                                                                        case 3:
                                                                                                            iM2 = 8;
                                                                                                            break;
                                                                                                        case 4:
                                                                                                            iM2 = 1;
                                                                                                            break;
                                                                                                        default:
                                                                                                            iM2 = i4;
                                                                                                            break;
                                                                                                    }
                                                                                                } else {
                                                                                                    iM2 = i4;
                                                                                                }
                                                                                                i12 = i413 + 1;
                                                                                                arrayList31 = arrayList45;
                                                                                                str13 = str710;
                                                                                            }
                                                                                            i13 = i21 | iM2;
                                                                                            i12 = i413 + 1;
                                                                                            arrayList31 = arrayList45;
                                                                                            str13 = str710;
                                                                                        }
                                                                                        String str711 = str13;
                                                                                        arrayList10 = arrayList31;
                                                                                        int iN2 = i412 | i13 | n(arrayList39) | n(arrayList8);
                                                                                        i14 = i4;
                                                                                        while (true) {
                                                                                            if (i14 < arrayList39.size()) {
                                                                                                fVar = (f) arrayList39.get(i14);
                                                                                                int i51 = i14;
                                                                                                if (a.p("http://dashif.org/thumbnail_tile", fVar.f5274a)) {
                                                                                                    String str84 = G.f2730a;
                                                                                                    strArrSplit = str18.split("x", -1);
                                                                                                    if (strArrSplit.length != 2) {
                                                                                                        continue;
                                                                                                    } else {
                                                                                                        pairCreate = Pair.create(Integer.valueOf(Integer.parseInt(strArrSplit[i4])), Integer.valueOf(Integer.parseInt(strArrSplit[1])));
                                                                                                    }
                                                                                                } else {
                                                                                                    String str85 = G.f2730a;
                                                                                                    strArrSplit = str18.split("x", -1);
                                                                                                    if (strArrSplit.length != 2) {
                                                                                                        continue;
                                                                                                    } else {
                                                                                                        pairCreate = Pair.create(Integer.valueOf(Integer.parseInt(strArrSplit[i4])), Integer.valueOf(Integer.parseInt(strArrSplit[1])));
                                                                                                    }
                                                                                                }
                                                                                                i14 = i51 + 1;
                                                                                            } else {
                                                                                                pairCreate = null;
                                                                                            }
                                                                                        }
                                                                                        c0090o = new C0090o();
                                                                                        c0090o.f2220a = attributeValue22;
                                                                                        c0090o.f2229l = U.G.n(str711);
                                                                                        c0090o.f2230m = U.G.n(strD);
                                                                                        c0090o.f2227j = str14;
                                                                                        c0090o.f2226i = i40;
                                                                                        c0090o.f2223e = i10;
                                                                                        c0090o.f2224f = iN2;
                                                                                        String str86 = str70;
                                                                                        c0090o.d = str86;
                                                                                        if (pairCreate != null) {
                                                                                            iIntValue = ((Integer) pairCreate.first).intValue();
                                                                                        } else {
                                                                                            iIntValue = -1;
                                                                                        }
                                                                                        c0090o.L = iIntValue;
                                                                                        if (pairCreate != null) {
                                                                                            iIntValue2 = ((Integer) pairCreate.second).intValue();
                                                                                        } else {
                                                                                            iIntValue2 = -1;
                                                                                        }
                                                                                        c0090o.f2218M = iIntValue2;
                                                                                        if (U.G.m(strD)) {
                                                                                            c0090o.f2236t = i41;
                                                                                            c0090o.u = i42;
                                                                                            c0090o.x = f5;
                                                                                        } else {
                                                                                            i15 = i41;
                                                                                            i16 = i42;
                                                                                            if (U.G.i(strD)) {
                                                                                                c0090o.f2211E = i7;
                                                                                                c0090o.f2212F = i43;
                                                                                            } else if (U.G.l(strD)) {
                                                                                                if ("application/cea-608".equals(strD)) {
                                                                                                    i19 = i4;
                                                                                                    while (true) {
                                                                                                        if (i19 < arrayList10.size()) {
                                                                                                            f fVar8 = (f) arrayList10.get(i19);
                                                                                                            str17 = fVar8.f5274a;
                                                                                                            String str87 = fVar8.f5275b;
                                                                                                            if (!"urn:scte:dash:cc:cea-608:2015".equals(str17)) {
                                                                                                            }
                                                                                                            i19++;
                                                                                                        } else {
                                                                                                            i18 = -1;
                                                                                                        }
                                                                                                    }
                                                                                                } else if ("application/cea-708".equals(strD)) {
                                                                                                    i17 = i4;
                                                                                                    while (true) {
                                                                                                        if (i17 < arrayList10.size()) {
                                                                                                            f fVar9 = (f) arrayList10.get(i17);
                                                                                                            str16 = fVar9.f5274a;
                                                                                                            String str88 = fVar9.f5275b;
                                                                                                            if (!"urn:scte:dash:cc:cea-708:2015".equals(str16)) {
                                                                                                            }
                                                                                                            i17++;
                                                                                                        } else {
                                                                                                            i18 = -1;
                                                                                                        }
                                                                                                    }
                                                                                                } else {
                                                                                                    i18 = -1;
                                                                                                }
                                                                                                c0090o.f2216J = i18;
                                                                                            } else if (U.G.k(strD)) {
                                                                                                c0090o.f2236t = i15;
                                                                                                c0090o.u = i16;
                                                                                            }
                                                                                        }
                                                                                        C0091p c0091p3 = new C0091p(c0090o);
                                                                                        if (sVarR3 != null) {
                                                                                            rVar = sVarR3;
                                                                                        } else {
                                                                                            rVar = new r(null, 1L, 0L, 0L, 0L);
                                                                                        }
                                                                                        if (arrayList38.isEmpty()) {
                                                                                            arrayList11 = arrayList38;
                                                                                        } else {
                                                                                            arrayList11 = arrayList32;
                                                                                        }
                                                                                        d dVar2 = new d(c0091p3, arrayList11, rVar, str73, arrayList33, arrayList34, arrayList39, arrayList8);
                                                                                        iH = U.G.h(c0091p3.n);
                                                                                        i20 = i44;
                                                                                        if (i20 != -1) {
                                                                                            if (iH != -1) {
                                                                                                if (i20 == iH) {
                                                                                                    z7 = 1;
                                                                                                } else {
                                                                                                    z7 = i4;
                                                                                                }
                                                                                                p000a.a.u(z7);
                                                                                            }
                                                                                            iH = i20;
                                                                                        }
                                                                                        ArrayList arrayList46 = arrayList29;
                                                                                        arrayList46.add(dVar2);
                                                                                        str53 = str86;
                                                                                        arrayList31 = arrayList10;
                                                                                        arrayList4 = arrayList9;
                                                                                        arrayList29 = arrayList46;
                                                                                        attributeValue15 = attributeValue15;
                                                                                        arrayList24 = arrayList24;
                                                                                        j9 = j44;
                                                                                        str9 = str57;
                                                                                        str10 = str42;
                                                                                        str44 = str44;
                                                                                        str45 = str12;
                                                                                        str41 = str41;
                                                                                        arrayList28 = arrayList28;
                                                                                        jI7 = j16;
                                                                                        i5 = iH;
                                                                                    } else {
                                                                                        arrayList37 = arrayList7;
                                                                                        iC2 = i7;
                                                                                        obj4 = obj4;
                                                                                        str59 = str59;
                                                                                        str58 = str58;
                                                                                        arrayList39 = arrayList39;
                                                                                        arrayList33 = arrayList33;
                                                                                        arrayList34 = arrayList34;
                                                                                        str60 = str60;
                                                                                        str72 = str8;
                                                                                        arrayList28 = arrayList28;
                                                                                        str65 = str65;
                                                                                        str56 = str56;
                                                                                        arrayList36 = arrayList27;
                                                                                        arrayList30 = arrayList30;
                                                                                        arrayList38 = arrayList38;
                                                                                        j35 = j35;
                                                                                        str51 = str51;
                                                                                        str73 = str73;
                                                                                        str29 = str29;
                                                                                        arrayList32 = arrayList32;
                                                                                        i44 = i44;
                                                                                        arrayList18 = arrayList18;
                                                                                        arrayList19 = arrayList19;
                                                                                        arrayList29 = arrayList29;
                                                                                        str70 = str70;
                                                                                        i40 = i40;
                                                                                        i43 = i43;
                                                                                        str57 = str57;
                                                                                        str43 = str43;
                                                                                        str44 = str44;
                                                                                        str45 = str12;
                                                                                        str37 = str37;
                                                                                        str41 = str41;
                                                                                        j6 = j6;
                                                                                        jI7 = j16;
                                                                                        str42 = str42;
                                                                                        arrayList21 = arrayList16;
                                                                                        j28 = j7;
                                                                                        long j45 = j15;
                                                                                        arrayList3 = arrayList5;
                                                                                        j29 = j5;
                                                                                        arrayList26 = arrayList6;
                                                                                        z5 = z5;
                                                                                        fJ2 = f5;
                                                                                        j30 = j45;
                                                                                    }
                                                                                }
                                                                                str12 = str45;
                                                                                f5 = f3;
                                                                                i7 = iC2;
                                                                                j35 = j35;
                                                                                arrayList7 = arrayList37;
                                                                                arrayList5 = arrayList3;
                                                                                j7 = j28;
                                                                                j15 = j30;
                                                                                arrayList16 = arrayList21;
                                                                                str8 = str72;
                                                                                arrayList6 = arrayList26;
                                                                                j16 = jI7;
                                                                                j5 = j29;
                                                                                j6 = j6;
                                                                                arrayList27 = arrayList36;
                                                                                if (AbstractC0126a.k(xmlPullParser, obj4)) {
                                                                                    if (U.G.i(str63)) {
                                                                                        if (str65 == null) {
                                                                                            strD2 = null;
                                                                                        } else {
                                                                                            strArrW2 = G.W(str65);
                                                                                            length2 = strArrW2.length;
                                                                                            i26 = i4;
                                                                                            while (true) {
                                                                                                if (i26 >= length2) {
                                                                                                    strD2 = null;
                                                                                                } else {
                                                                                                    strD2 = U.G.d(strArrW2[i26]);
                                                                                                    if (strD2 != null) {
                                                                                                    }
                                                                                                    i26++;
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        strD = strD2;
                                                                                        str13 = str63;
                                                                                    } else if (U.G.m(str63)) {
                                                                                        if (str65 == null) {
                                                                                            strD2 = null;
                                                                                        } else {
                                                                                            strArrW = G.W(str65);
                                                                                            length = strArrW.length;
                                                                                            i8 = i4;
                                                                                            while (true) {
                                                                                                if (i8 >= length) {
                                                                                                    strD2 = null;
                                                                                                } else {
                                                                                                    strD2 = U.G.d(strArrW[i8]);
                                                                                                    if (strD2 != null) {
                                                                                                    }
                                                                                                    i8++;
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        strD = strD2;
                                                                                        str13 = str63;
                                                                                    } else if (U.G.l(str63)) {
                                                                                        strD = str63;
                                                                                        str13 = strD;
                                                                                    } else {
                                                                                        str13 = str63;
                                                                                        if ("application/mp4".equals(str13)) {
                                                                                            strD = U.G.d(str65);
                                                                                            if ("text/vtt".equals(strD)) {
                                                                                                strD = "application/x-mp4-vtt";
                                                                                            }
                                                                                        } else {
                                                                                            strD = null;
                                                                                        }
                                                                                    }
                                                                                    if ("audio/eac3".equals(strD)) {
                                                                                        i24 = i4;
                                                                                        while (true) {
                                                                                            str14 = "ec+3";
                                                                                            if (i24 < arrayList7.size()) {
                                                                                                f fVar10 = (f) arrayList7.get(i24);
                                                                                                arrayList8 = arrayList7;
                                                                                                str23 = fVar10.f5274a;
                                                                                                String str712 = fVar10.f5275b;
                                                                                                i25 = i24;
                                                                                                if ("tag:dolby.com,2018:dash:EC3_ExtensionType:2018".equals(str23)) {
                                                                                                    i24 = i25 + 1;
                                                                                                    arrayList7 = arrayList8;
                                                                                                } else {
                                                                                                    i24 = i25 + 1;
                                                                                                    arrayList7 = arrayList8;
                                                                                                }
                                                                                                strD = "audio/eac3-joc";
                                                                                            } else {
                                                                                                arrayList8 = arrayList7;
                                                                                                strD = "audio/eac3";
                                                                                            }
                                                                                        }
                                                                                        if (!"audio/eac3-joc".equals(strD)) {
                                                                                        }
                                                                                        str15 = str67;
                                                                                        if (U.G.j(str14, str15)) {
                                                                                            if (str15 != null) {
                                                                                                str22 = str15;
                                                                                            } else {
                                                                                                str22 = str14;
                                                                                            }
                                                                                            strD = "video/dolby-vision";
                                                                                            str14 = str22;
                                                                                        }
                                                                                        i9 = i4;
                                                                                        i10 = i9;
                                                                                        while (i9 < arrayList6.size()) {
                                                                                            ArrayList arrayList47 = arrayList6;
                                                                                            int i414 = i9;
                                                                                            fVar4 = (f) arrayList47.get(i9);
                                                                                            long j46 = j15;
                                                                                            if (!a.p("urn:mpeg:dash:role:2011", fVar4.f5274a)) {
                                                                                                str21 = fVar4.f5275b;
                                                                                                if (str21 == null) {
                                                                                                    i23 = i4;
                                                                                                } else {
                                                                                                    i23 = 2;
                                                                                                }
                                                                                                i10 |= i23;
                                                                                            }
                                                                                            i9 = i414 + 1;
                                                                                            arrayList6 = arrayList47;
                                                                                            j15 = j46;
                                                                                        }
                                                                                        long j47 = j15;
                                                                                        arrayList9 = arrayList6;
                                                                                        i11 = i4;
                                                                                        iM = i11;
                                                                                        while (i11 < arrayList9.size()) {
                                                                                            fVar3 = (f) arrayList9.get(i11);
                                                                                            int i415 = i11;
                                                                                            if (a.p("urn:mpeg:dash:role:2011", fVar3.f5274a)) {
                                                                                                iM |= m(fVar3.f5275b);
                                                                                            }
                                                                                            i11 = i415 + 1;
                                                                                        }
                                                                                        int i416 = iM;
                                                                                        i12 = i4;
                                                                                        i13 = i12;
                                                                                        while (i12 < arrayList31.size()) {
                                                                                            ArrayList arrayList48 = arrayList31;
                                                                                            int i417 = i12;
                                                                                            fVar2 = (f) arrayList48.get(i12);
                                                                                            i21 = i13;
                                                                                            str19 = fVar2.f5274a;
                                                                                            String str713 = str13;
                                                                                            str20 = fVar2.f5275b;
                                                                                            if (a.p("urn:mpeg:dash:role:2011", str19)) {
                                                                                                iM2 = m(str20);
                                                                                            } else {
                                                                                                if (a.p("urn:tva:metadata:cs:AudioPurposeCS:2007", fVar2.f5274a)) {
                                                                                                    i13 = i21;
                                                                                                } else if (str20 == null) {
                                                                                                    switch (str20.hashCode()) {
                                                                                                        case 49:
                                                                                                            if (str20.equals("1")) {
                                                                                                                i22 = -1;
                                                                                                            } else {
                                                                                                                i22 = i4;
                                                                                                            }
                                                                                                            break;
                                                                                                        case 50:
                                                                                                            if (str20.equals("2")) {
                                                                                                                i22 = -1;
                                                                                                            } else {
                                                                                                                i22 = 1;
                                                                                                            }
                                                                                                            break;
                                                                                                        case 51:
                                                                                                            if (str20.equals("3")) {
                                                                                                                i22 = -1;
                                                                                                            } else {
                                                                                                                i22 = 2;
                                                                                                            }
                                                                                                            break;
                                                                                                        case 52:
                                                                                                            if (str20.equals("4")) {
                                                                                                                i22 = -1;
                                                                                                            } else {
                                                                                                                i22 = 3;
                                                                                                            }
                                                                                                            break;
                                                                                                        case 53:
                                                                                                        default:
                                                                                                            i22 = -1;
                                                                                                            break;
                                                                                                        case 54:
                                                                                                            if (str20.equals("6")) {
                                                                                                                i22 = -1;
                                                                                                            } else {
                                                                                                                i22 = 4;
                                                                                                            }
                                                                                                            break;
                                                                                                    }
                                                                                                    switch (i22) {
                                                                                                        case 0:
                                                                                                            iM2 = 512;
                                                                                                            break;
                                                                                                        case 1:
                                                                                                            iM2 = 2048;
                                                                                                            break;
                                                                                                        case 2:
                                                                                                            iM2 = 4;
                                                                                                            break;
                                                                                                        case 3:
                                                                                                            iM2 = 8;
                                                                                                            break;
                                                                                                        case 4:
                                                                                                            iM2 = 1;
                                                                                                            break;
                                                                                                        default:
                                                                                                            iM2 = i4;
                                                                                                            break;
                                                                                                    }
                                                                                                } else {
                                                                                                    iM2 = i4;
                                                                                                }
                                                                                                i12 = i417 + 1;
                                                                                                arrayList31 = arrayList48;
                                                                                                str13 = str713;
                                                                                            }
                                                                                            i13 = i21 | iM2;
                                                                                            i12 = i417 + 1;
                                                                                            arrayList31 = arrayList48;
                                                                                            str13 = str713;
                                                                                        }
                                                                                        String str714 = str13;
                                                                                        arrayList10 = arrayList31;
                                                                                        int iN3 = i416 | i13 | n(arrayList39) | n(arrayList8);
                                                                                        i14 = i4;
                                                                                        while (true) {
                                                                                            if (i14 < arrayList39.size()) {
                                                                                                fVar = (f) arrayList39.get(i14);
                                                                                                int i52 = i14;
                                                                                                if (a.p("http://dashif.org/thumbnail_tile", fVar.f5274a)) {
                                                                                                    String str89 = G.f2730a;
                                                                                                    strArrSplit = str18.split("x", -1);
                                                                                                    if (strArrSplit.length != 2) {
                                                                                                        continue;
                                                                                                    } else {
                                                                                                        pairCreate = Pair.create(Integer.valueOf(Integer.parseInt(strArrSplit[i4])), Integer.valueOf(Integer.parseInt(strArrSplit[1])));
                                                                                                    }
                                                                                                } else {
                                                                                                    String str810 = G.f2730a;
                                                                                                    strArrSplit = str18.split("x", -1);
                                                                                                    if (strArrSplit.length != 2) {
                                                                                                        continue;
                                                                                                    } else {
                                                                                                        pairCreate = Pair.create(Integer.valueOf(Integer.parseInt(strArrSplit[i4])), Integer.valueOf(Integer.parseInt(strArrSplit[1])));
                                                                                                    }
                                                                                                }
                                                                                                i14 = i52 + 1;
                                                                                            } else {
                                                                                                pairCreate = null;
                                                                                            }
                                                                                        }
                                                                                        c0090o = new C0090o();
                                                                                        c0090o.f2220a = attributeValue22;
                                                                                        c0090o.f2229l = U.G.n(str714);
                                                                                        c0090o.f2230m = U.G.n(strD);
                                                                                        c0090o.f2227j = str14;
                                                                                        c0090o.f2226i = i40;
                                                                                        c0090o.f2223e = i10;
                                                                                        c0090o.f2224f = iN3;
                                                                                        String str811 = str70;
                                                                                        c0090o.d = str811;
                                                                                        if (pairCreate != null) {
                                                                                            iIntValue = ((Integer) pairCreate.first).intValue();
                                                                                        } else {
                                                                                            iIntValue = -1;
                                                                                        }
                                                                                        c0090o.L = iIntValue;
                                                                                        if (pairCreate != null) {
                                                                                            iIntValue2 = ((Integer) pairCreate.second).intValue();
                                                                                        } else {
                                                                                            iIntValue2 = -1;
                                                                                        }
                                                                                        c0090o.f2218M = iIntValue2;
                                                                                        if (U.G.m(strD)) {
                                                                                            c0090o.f2236t = i41;
                                                                                            c0090o.u = i42;
                                                                                            c0090o.x = f5;
                                                                                        } else {
                                                                                            i15 = i41;
                                                                                            i16 = i42;
                                                                                            if (U.G.i(strD)) {
                                                                                                c0090o.f2211E = i7;
                                                                                                c0090o.f2212F = i43;
                                                                                            } else if (U.G.l(strD)) {
                                                                                                if ("application/cea-608".equals(strD)) {
                                                                                                    i19 = i4;
                                                                                                    while (true) {
                                                                                                        if (i19 < arrayList10.size()) {
                                                                                                            f fVar11 = (f) arrayList10.get(i19);
                                                                                                            str17 = fVar11.f5274a;
                                                                                                            String str812 = fVar11.f5275b;
                                                                                                            if (!"urn:scte:dash:cc:cea-608:2015".equals(str17)) {
                                                                                                            }
                                                                                                            i19++;
                                                                                                        } else {
                                                                                                            i18 = -1;
                                                                                                        }
                                                                                                    }
                                                                                                } else if ("application/cea-708".equals(strD)) {
                                                                                                    i17 = i4;
                                                                                                    while (true) {
                                                                                                        if (i17 < arrayList10.size()) {
                                                                                                            f fVar12 = (f) arrayList10.get(i17);
                                                                                                            str16 = fVar12.f5274a;
                                                                                                            String str813 = fVar12.f5275b;
                                                                                                            if (!"urn:scte:dash:cc:cea-708:2015".equals(str16)) {
                                                                                                            }
                                                                                                            i17++;
                                                                                                        } else {
                                                                                                            i18 = -1;
                                                                                                        }
                                                                                                    }
                                                                                                } else {
                                                                                                    i18 = -1;
                                                                                                }
                                                                                                c0090o.f2216J = i18;
                                                                                            } else if (U.G.k(strD)) {
                                                                                                c0090o.f2236t = i15;
                                                                                                c0090o.u = i16;
                                                                                            }
                                                                                        }
                                                                                        C0091p c0091p4 = new C0091p(c0090o);
                                                                                        if (sVarR3 != null) {
                                                                                            rVar = sVarR3;
                                                                                        } else {
                                                                                            rVar = new r(null, 1L, 0L, 0L, 0L);
                                                                                        }
                                                                                        if (arrayList38.isEmpty()) {
                                                                                            arrayList11 = arrayList38;
                                                                                        } else {
                                                                                            arrayList11 = arrayList32;
                                                                                        }
                                                                                        d dVar3 = new d(c0091p4, arrayList11, rVar, str73, arrayList33, arrayList34, arrayList39, arrayList8);
                                                                                        iH = U.G.h(c0091p4.n);
                                                                                        i20 = i44;
                                                                                        if (i20 != -1) {
                                                                                            if (iH != -1) {
                                                                                                if (i20 == iH) {
                                                                                                    z7 = 1;
                                                                                                } else {
                                                                                                    z7 = i4;
                                                                                                }
                                                                                                p000a.a.u(z7);
                                                                                            }
                                                                                            iH = i20;
                                                                                        }
                                                                                        ArrayList arrayList49 = arrayList29;
                                                                                        arrayList49.add(dVar3);
                                                                                        str53 = str811;
                                                                                        arrayList31 = arrayList10;
                                                                                        arrayList4 = arrayList9;
                                                                                        arrayList29 = arrayList49;
                                                                                        attributeValue15 = attributeValue15;
                                                                                        arrayList24 = arrayList24;
                                                                                        j9 = j47;
                                                                                        str9 = str57;
                                                                                        str10 = str42;
                                                                                        str44 = str44;
                                                                                        str45 = str12;
                                                                                        str41 = str41;
                                                                                        arrayList28 = arrayList28;
                                                                                        jI7 = j16;
                                                                                        i5 = iH;
                                                                                    } else {
                                                                                        arrayList8 = arrayList7;
                                                                                    }
                                                                                    str14 = str65;
                                                                                    str15 = str67;
                                                                                    if (U.G.j(str14, str15)) {
                                                                                        if (str15 != null) {
                                                                                            str22 = str15;
                                                                                        } else {
                                                                                            str22 = str14;
                                                                                        }
                                                                                        strD = "video/dolby-vision";
                                                                                        str14 = str22;
                                                                                    }
                                                                                    i9 = i4;
                                                                                    i10 = i9;
                                                                                    while (i9 < arrayList6.size()) {
                                                                                        ArrayList arrayList410 = arrayList6;
                                                                                        int i418 = i9;
                                                                                        fVar4 = (f) arrayList410.get(i9);
                                                                                        long j48 = j15;
                                                                                        if (!a.p("urn:mpeg:dash:role:2011", fVar4.f5274a)) {
                                                                                            str21 = fVar4.f5275b;
                                                                                            if (str21 == null) {
                                                                                                i23 = i4;
                                                                                            } else {
                                                                                                i23 = 2;
                                                                                            }
                                                                                            i10 |= i23;
                                                                                        }
                                                                                        i9 = i418 + 1;
                                                                                        arrayList6 = arrayList410;
                                                                                        j15 = j48;
                                                                                    }
                                                                                    long j49 = j15;
                                                                                    arrayList9 = arrayList6;
                                                                                    i11 = i4;
                                                                                    iM = i11;
                                                                                    while (i11 < arrayList9.size()) {
                                                                                        fVar3 = (f) arrayList9.get(i11);
                                                                                        int i419 = i11;
                                                                                        if (a.p("urn:mpeg:dash:role:2011", fVar3.f5274a)) {
                                                                                            iM |= m(fVar3.f5275b);
                                                                                        }
                                                                                        i11 = i419 + 1;
                                                                                    }
                                                                                    int i4110 = iM;
                                                                                    i12 = i4;
                                                                                    i13 = i12;
                                                                                    while (i12 < arrayList31.size()) {
                                                                                        ArrayList arrayList411 = arrayList31;
                                                                                        int i4111 = i12;
                                                                                        fVar2 = (f) arrayList411.get(i12);
                                                                                        i21 = i13;
                                                                                        str19 = fVar2.f5274a;
                                                                                        String str715 = str13;
                                                                                        str20 = fVar2.f5275b;
                                                                                        if (a.p("urn:mpeg:dash:role:2011", str19)) {
                                                                                            iM2 = m(str20);
                                                                                        } else {
                                                                                            if (a.p("urn:tva:metadata:cs:AudioPurposeCS:2007", fVar2.f5274a)) {
                                                                                                i13 = i21;
                                                                                            } else if (str20 == null) {
                                                                                                switch (str20.hashCode()) {
                                                                                                    case 49:
                                                                                                        if (str20.equals("1")) {
                                                                                                            i22 = -1;
                                                                                                        } else {
                                                                                                            i22 = i4;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 50:
                                                                                                        if (str20.equals("2")) {
                                                                                                            i22 = -1;
                                                                                                        } else {
                                                                                                            i22 = 1;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 51:
                                                                                                        if (str20.equals("3")) {
                                                                                                            i22 = -1;
                                                                                                        } else {
                                                                                                            i22 = 2;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 52:
                                                                                                        if (str20.equals("4")) {
                                                                                                            i22 = -1;
                                                                                                        } else {
                                                                                                            i22 = 3;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 53:
                                                                                                    default:
                                                                                                        i22 = -1;
                                                                                                        break;
                                                                                                    case 54:
                                                                                                        if (str20.equals("6")) {
                                                                                                            i22 = -1;
                                                                                                        } else {
                                                                                                            i22 = 4;
                                                                                                        }
                                                                                                        break;
                                                                                                }
                                                                                                switch (i22) {
                                                                                                    case 0:
                                                                                                        iM2 = 512;
                                                                                                        break;
                                                                                                    case 1:
                                                                                                        iM2 = 2048;
                                                                                                        break;
                                                                                                    case 2:
                                                                                                        iM2 = 4;
                                                                                                        break;
                                                                                                    case 3:
                                                                                                        iM2 = 8;
                                                                                                        break;
                                                                                                    case 4:
                                                                                                        iM2 = 1;
                                                                                                        break;
                                                                                                    default:
                                                                                                        iM2 = i4;
                                                                                                        break;
                                                                                                }
                                                                                            } else {
                                                                                                iM2 = i4;
                                                                                            }
                                                                                            i12 = i4111 + 1;
                                                                                            arrayList31 = arrayList411;
                                                                                            str13 = str715;
                                                                                        }
                                                                                        i13 = i21 | iM2;
                                                                                        i12 = i4111 + 1;
                                                                                        arrayList31 = arrayList411;
                                                                                        str13 = str715;
                                                                                    }
                                                                                    String str716 = str13;
                                                                                    arrayList10 = arrayList31;
                                                                                    int iN4 = i4110 | i13 | n(arrayList39) | n(arrayList8);
                                                                                    i14 = i4;
                                                                                    while (true) {
                                                                                        if (i14 < arrayList39.size()) {
                                                                                            fVar = (f) arrayList39.get(i14);
                                                                                            int i53 = i14;
                                                                                            if (a.p("http://dashif.org/thumbnail_tile", fVar.f5274a)) {
                                                                                                String str814 = G.f2730a;
                                                                                                strArrSplit = str18.split("x", -1);
                                                                                                if (strArrSplit.length != 2) {
                                                                                                    continue;
                                                                                                } else {
                                                                                                    pairCreate = Pair.create(Integer.valueOf(Integer.parseInt(strArrSplit[i4])), Integer.valueOf(Integer.parseInt(strArrSplit[1])));
                                                                                                }
                                                                                            } else {
                                                                                                String str815 = G.f2730a;
                                                                                                strArrSplit = str18.split("x", -1);
                                                                                                if (strArrSplit.length != 2) {
                                                                                                    continue;
                                                                                                } else {
                                                                                                    pairCreate = Pair.create(Integer.valueOf(Integer.parseInt(strArrSplit[i4])), Integer.valueOf(Integer.parseInt(strArrSplit[1])));
                                                                                                }
                                                                                            }
                                                                                            i14 = i53 + 1;
                                                                                        } else {
                                                                                            pairCreate = null;
                                                                                        }
                                                                                    }
                                                                                    c0090o = new C0090o();
                                                                                    c0090o.f2220a = attributeValue22;
                                                                                    c0090o.f2229l = U.G.n(str716);
                                                                                    c0090o.f2230m = U.G.n(strD);
                                                                                    c0090o.f2227j = str14;
                                                                                    c0090o.f2226i = i40;
                                                                                    c0090o.f2223e = i10;
                                                                                    c0090o.f2224f = iN4;
                                                                                    String str816 = str70;
                                                                                    c0090o.d = str816;
                                                                                    if (pairCreate != null) {
                                                                                        iIntValue = ((Integer) pairCreate.first).intValue();
                                                                                    } else {
                                                                                        iIntValue = -1;
                                                                                    }
                                                                                    c0090o.L = iIntValue;
                                                                                    if (pairCreate != null) {
                                                                                        iIntValue2 = ((Integer) pairCreate.second).intValue();
                                                                                    } else {
                                                                                        iIntValue2 = -1;
                                                                                    }
                                                                                    c0090o.f2218M = iIntValue2;
                                                                                    if (U.G.m(strD)) {
                                                                                        c0090o.f2236t = i41;
                                                                                        c0090o.u = i42;
                                                                                        c0090o.x = f5;
                                                                                    } else {
                                                                                        i15 = i41;
                                                                                        i16 = i42;
                                                                                        if (U.G.i(strD)) {
                                                                                            c0090o.f2211E = i7;
                                                                                            c0090o.f2212F = i43;
                                                                                        } else if (U.G.l(strD)) {
                                                                                            if ("application/cea-608".equals(strD)) {
                                                                                                i19 = i4;
                                                                                                while (true) {
                                                                                                    if (i19 < arrayList10.size()) {
                                                                                                        f fVar13 = (f) arrayList10.get(i19);
                                                                                                        str17 = fVar13.f5274a;
                                                                                                        String str817 = fVar13.f5275b;
                                                                                                        if (!"urn:scte:dash:cc:cea-608:2015".equals(str17)) {
                                                                                                        }
                                                                                                        i19++;
                                                                                                    } else {
                                                                                                        i18 = -1;
                                                                                                    }
                                                                                                }
                                                                                            } else if ("application/cea-708".equals(strD)) {
                                                                                                i17 = i4;
                                                                                                while (true) {
                                                                                                    if (i17 < arrayList10.size()) {
                                                                                                        f fVar14 = (f) arrayList10.get(i17);
                                                                                                        str16 = fVar14.f5274a;
                                                                                                        String str818 = fVar14.f5275b;
                                                                                                        if (!"urn:scte:dash:cc:cea-708:2015".equals(str16)) {
                                                                                                        }
                                                                                                        i17++;
                                                                                                    } else {
                                                                                                        i18 = -1;
                                                                                                    }
                                                                                                }
                                                                                            } else {
                                                                                                i18 = -1;
                                                                                            }
                                                                                            c0090o.f2216J = i18;
                                                                                        } else if (U.G.k(strD)) {
                                                                                            c0090o.f2236t = i15;
                                                                                            c0090o.u = i16;
                                                                                        }
                                                                                    }
                                                                                    C0091p c0091p5 = new C0091p(c0090o);
                                                                                    if (sVarR3 != null) {
                                                                                        rVar = sVarR3;
                                                                                    } else {
                                                                                        rVar = new r(null, 1L, 0L, 0L, 0L);
                                                                                    }
                                                                                    if (arrayList38.isEmpty()) {
                                                                                        arrayList11 = arrayList38;
                                                                                    } else {
                                                                                        arrayList11 = arrayList32;
                                                                                    }
                                                                                    d dVar4 = new d(c0091p5, arrayList11, rVar, str73, arrayList33, arrayList34, arrayList39, arrayList8);
                                                                                    iH = U.G.h(c0091p5.n);
                                                                                    i20 = i44;
                                                                                    if (i20 != -1) {
                                                                                        if (iH != -1) {
                                                                                            if (i20 == iH) {
                                                                                                z7 = 1;
                                                                                            } else {
                                                                                                z7 = i4;
                                                                                            }
                                                                                            p000a.a.u(z7);
                                                                                        }
                                                                                        iH = i20;
                                                                                    }
                                                                                    ArrayList arrayList412 = arrayList29;
                                                                                    arrayList412.add(dVar4);
                                                                                    str53 = str816;
                                                                                    arrayList31 = arrayList10;
                                                                                    arrayList4 = arrayList9;
                                                                                    arrayList29 = arrayList412;
                                                                                    attributeValue15 = attributeValue15;
                                                                                    arrayList24 = arrayList24;
                                                                                    j9 = j49;
                                                                                    str9 = str57;
                                                                                    str10 = str42;
                                                                                    str44 = str44;
                                                                                    str45 = str12;
                                                                                    str41 = str41;
                                                                                    arrayList28 = arrayList28;
                                                                                    jI7 = j16;
                                                                                    i5 = iH;
                                                                                } else {
                                                                                    arrayList37 = arrayList7;
                                                                                    iC2 = i7;
                                                                                    obj4 = obj4;
                                                                                    str59 = str59;
                                                                                    str58 = str58;
                                                                                    arrayList39 = arrayList39;
                                                                                    arrayList33 = arrayList33;
                                                                                    arrayList34 = arrayList34;
                                                                                    str60 = str60;
                                                                                    str72 = str8;
                                                                                    arrayList28 = arrayList28;
                                                                                    str65 = str65;
                                                                                    str56 = str56;
                                                                                    arrayList36 = arrayList27;
                                                                                    arrayList30 = arrayList30;
                                                                                    arrayList38 = arrayList38;
                                                                                    j35 = j35;
                                                                                    str51 = str51;
                                                                                    str73 = str73;
                                                                                    str29 = str29;
                                                                                    arrayList32 = arrayList32;
                                                                                    i44 = i44;
                                                                                    arrayList18 = arrayList18;
                                                                                    arrayList19 = arrayList19;
                                                                                    arrayList29 = arrayList29;
                                                                                    str70 = str70;
                                                                                    i40 = i40;
                                                                                    i43 = i43;
                                                                                    str57 = str57;
                                                                                    str43 = str43;
                                                                                    str44 = str44;
                                                                                    str45 = str12;
                                                                                    str37 = str37;
                                                                                    str41 = str41;
                                                                                    j6 = j6;
                                                                                    jI7 = j16;
                                                                                    str42 = str42;
                                                                                    arrayList21 = arrayList16;
                                                                                    j28 = j7;
                                                                                    long j410 = j15;
                                                                                    arrayList3 = arrayList5;
                                                                                    j29 = j5;
                                                                                    arrayList26 = arrayList6;
                                                                                    z5 = z5;
                                                                                    fJ2 = f5;
                                                                                    j30 = j410;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            str37 = str37;
                                                                            str53 = str53;
                                                                            str29 = str29;
                                                                            z5 = z5;
                                                                            long j50 = j30;
                                                                            arrayList18 = arrayList18;
                                                                            arrayList19 = arrayList19;
                                                                            String str90 = str41;
                                                                            str42 = str42;
                                                                            str43 = str43;
                                                                            String str91 = str44;
                                                                            str46 = str46;
                                                                            f8 = f8;
                                                                            str50 = str50;
                                                                            str52 = str52;
                                                                            ArrayList arrayList50 = arrayList31;
                                                                            str8 = attributeValue14;
                                                                            arrayList30 = arrayList30;
                                                                            ArrayList arrayList51 = arrayList28;
                                                                            arrayList4 = arrayList26;
                                                                            j5 = j29;
                                                                            str54 = str54;
                                                                            ArrayList arrayList52 = arrayList29;
                                                                            arrayList5 = arrayList3;
                                                                            int i54 = i39;
                                                                            j7 = j28;
                                                                            arrayList16 = arrayList21;
                                                                            long j51 = jI7;
                                                                            j6 = j6;
                                                                            arrayList27 = arrayList27;
                                                                            String str92 = str45;
                                                                            if (AbstractC0126a.m(xmlPullParser, str92)) {
                                                                                sVarR2 = o(xmlPullParser, (r) sVarR2);
                                                                                arrayList31 = arrayList50;
                                                                                arrayList29 = arrayList52;
                                                                                attributeValue15 = attributeValue15;
                                                                                arrayList24 = arrayList24;
                                                                                j9 = j50;
                                                                                str9 = str57;
                                                                                str44 = str91;
                                                                                str41 = str90;
                                                                                arrayList28 = arrayList51;
                                                                                jI7 = j51;
                                                                                i5 = i54;
                                                                                str45 = str92;
                                                                            } else {
                                                                                str44 = str91;
                                                                                if (AbstractC0126a.m(xmlPullParser, str44)) {
                                                                                    long jD7 = d(xmlPullParser, j34);
                                                                                    arrayList31 = arrayList50;
                                                                                    sVarR2 = p(xmlPullParser, (o) sVarR2, j50, j51, j12, jD7, j5);
                                                                                    j5 = j5;
                                                                                    j9 = j50;
                                                                                    j34 = jD7;
                                                                                    attributeValue15 = attributeValue15;
                                                                                    arrayList24 = arrayList24;
                                                                                    arrayList29 = arrayList52;
                                                                                    str9 = str57;
                                                                                    str10 = str42;
                                                                                    str41 = str90;
                                                                                    arrayList28 = arrayList51;
                                                                                    jI7 = j51;
                                                                                    i5 = i54;
                                                                                    str45 = str92;
                                                                                } else {
                                                                                    arrayList31 = arrayList50;
                                                                                    long j52 = j34;
                                                                                    j13 = j12;
                                                                                    j9 = j50;
                                                                                    if (AbstractC0126a.m(xmlPullParser, str90)) {
                                                                                        long jD8 = d(xmlPullParser, j52);
                                                                                        str41 = str90;
                                                                                        str45 = str92;
                                                                                        arrayList29 = arrayList52;
                                                                                        sVarR2 = r(xmlPullParser, (p) sVarR2, arrayList51, j9, j51, j13, jD8, j5);
                                                                                        jI7 = j51;
                                                                                        String str93 = attributeValue15;
                                                                                        arrayList28 = arrayList51;
                                                                                        j9 = j9;
                                                                                        attributeValue15 = str93;
                                                                                        j12 = j13;
                                                                                        j34 = jD8;
                                                                                        arrayList24 = arrayList24;
                                                                                        i5 = i54;
                                                                                        str9 = str57;
                                                                                    } else {
                                                                                        str41 = str90;
                                                                                        i39 = i54;
                                                                                        String str94 = attributeValue15;
                                                                                        str45 = str92;
                                                                                        arrayList29 = arrayList52;
                                                                                        arrayList28 = arrayList51;
                                                                                        jI7 = j51;
                                                                                        if (AbstractC0126a.m(xmlPullParser, "InbandEventStream")) {
                                                                                            arrayList24 = arrayList24;
                                                                                            arrayList24.add(h(xmlPullParser, "InbandEventStream"));
                                                                                            attributeValue15 = str94;
                                                                                            j14 = j52;
                                                                                            str9 = str57;
                                                                                        } else {
                                                                                            arrayList24 = arrayList24;
                                                                                            if (AbstractC0126a.m(xmlPullParser, "Label")) {
                                                                                                attributeValue15 = str94;
                                                                                                j14 = j52;
                                                                                                str9 = str57;
                                                                                                String attributeValue30 = xmlPullParser.getAttributeValue(null, str9);
                                                                                                String str95 = "";
                                                                                                while (true) {
                                                                                                    xmlPullParser.next();
                                                                                                    String str96 = str95;
                                                                                                    if (xmlPullParser.getEventType() == 4) {
                                                                                                        text = xmlPullParser.getText();
                                                                                                    } else {
                                                                                                        b(xmlPullParser);
                                                                                                        text = str96;
                                                                                                    }
                                                                                                    if (AbstractC0126a.k(xmlPullParser, "Label")) {
                                                                                                        arrayList22.add(new U.r(attributeValue30, text));
                                                                                                    } else {
                                                                                                        str95 = text;
                                                                                                    }
                                                                                                }
                                                                                            } else {
                                                                                                attributeValue15 = str94;
                                                                                                j14 = j52;
                                                                                                str9 = str57;
                                                                                                if (xmlPullParser.getEventType() == 2) {
                                                                                                    b(xmlPullParser);
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        j12 = j13;
                                                                                        j34 = j14;
                                                                                        i5 = i39;
                                                                                    }
                                                                                }
                                                                            }
                                                                            str10 = str42;
                                                                        }
                                                                    }
                                                                }
                                                                arrayList23 = arrayList23;
                                                                str9 = str57;
                                                            }
                                                        }
                                                        arrayList5 = arrayList3;
                                                        j7 = j28;
                                                        j9 = j30;
                                                        arrayList16 = arrayList21;
                                                        j14 = j34;
                                                        str8 = attributeValue14;
                                                        arrayList4 = arrayList26;
                                                        j5 = j29;
                                                        j13 = j12;
                                                        j12 = j13;
                                                        j34 = j14;
                                                        i5 = i39;
                                                        str10 = str42;
                                                    }
                                                    if (AbstractC0126a.k(xmlPullParser, str10)) {
                                                        arrayList12 = new ArrayList(arrayList29.size());
                                                        i27 = i4;
                                                        while (i27 < arrayList29.size()) {
                                                            ArrayList arrayList53 = arrayList29;
                                                            d dVar5 = (d) arrayList53.get(i27);
                                                            c0090oA = dVar5.f5264a.a();
                                                            if (str47 == null && arrayList22.isEmpty()) {
                                                                str24 = str47;
                                                                c0090oA.f2221b = str24;
                                                            } else {
                                                                str24 = str47;
                                                                c0090oA.f2222c = I.j(arrayList22);
                                                            }
                                                            str25 = dVar5.d;
                                                            if (str25 == null) {
                                                                str25 = str55;
                                                            }
                                                            arrayList13 = dVar5.f5267e;
                                                            ArrayList arrayList54 = arrayList23;
                                                            arrayList13.addAll(arrayList54);
                                                            if (arrayList13.isEmpty()) {
                                                                j17 = j9;
                                                                str47 = str24;
                                                                str26 = str9;
                                                            } else {
                                                                i29 = i4;
                                                                while (true) {
                                                                    if (i29 < arrayList13.size()) {
                                                                        c0086k4 = (C0086k) arrayList13.get(i29);
                                                                        j17 = j9;
                                                                        if (AbstractC0081f.f2185c.equals(c0086k4.f2198l) || (str27 = c0086k4.f2199m) == null) {
                                                                            i29++;
                                                                            j9 = j17;
                                                                        } else {
                                                                            arrayList13.remove(i29);
                                                                        }
                                                                    } else {
                                                                        j17 = j9;
                                                                        str27 = null;
                                                                    }
                                                                }
                                                                if (str27 != null) {
                                                                    i30 = i4;
                                                                    while (i30 < arrayList13.size()) {
                                                                        c0086k = (C0086k) arrayList13.get(i30);
                                                                        String str97 = str24;
                                                                        if (!AbstractC0081f.f2184b.equals(c0086k.f2198l) && c0086k.f2199m == null) {
                                                                            arrayList13.set(i30, new C0086k(AbstractC0081f.f2185c, str27, c0086k.n, c0086k.f2200o));
                                                                        }
                                                                        i30++;
                                                                        str24 = str97;
                                                                        str9 = str9;
                                                                    }
                                                                }
                                                                str47 = str24;
                                                                str26 = str9;
                                                                for (size = arrayList13.size() - 1; size >= 0; size--) {
                                                                    c0086k2 = (C0086k) arrayList13.get(size);
                                                                    if (c0086k2.f2200o != null) {
                                                                        for (i31 = i4; i31 < arrayList13.size(); i31++) {
                                                                            c0086k3 = (C0086k) arrayList13.get(i31);
                                                                            if (c0086k3.f2200o == null && c0086k2.f2200o == null) {
                                                                                UUID uuid = c0086k2.f2198l;
                                                                                c0086k3.getClass();
                                                                                UUID uuid2 = AbstractC0081f.f2183a;
                                                                                UUID uuid3 = c0086k3.f2198l;
                                                                                if (((uuid2.equals(uuid3) || uuid.equals(uuid3)) ? 1 : i4) != 0) {
                                                                                    arrayList13.remove(size);
                                                                                    break;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                c0090oA.f2233q = new C0087l(str25, arrayList13);
                                                            }
                                                            arrayList14 = dVar5.f5268f;
                                                            arrayList14.addAll(arrayList24);
                                                            c0091p = new C0091p(c0090oA);
                                                            i28 = dVar5.f5265b;
                                                            sVar = dVar5.f5266c;
                                                            if (sVar instanceof r) {
                                                                kVar = new l(c0091p, i28, (r) sVar, arrayList14);
                                                            } else {
                                                                if (sVar instanceof n) {
                                                                    throw new IllegalArgumentException("segmentBase must be of type SingleSegmentBase or MultiSegmentBase");
                                                                }
                                                                kVar = new k(c0091p, i28, (n) sVar, arrayList14);
                                                            }
                                                            arrayList12.add(kVar);
                                                            i27++;
                                                            arrayList23 = arrayList54;
                                                            arrayList29 = arrayList53;
                                                            str9 = str26;
                                                            j9 = j17;
                                                        }
                                                        str = str9;
                                                        z6 = true;
                                                        arrayList18.add(new a(j33, i5, arrayList12, arrayList31, arrayList27, arrayList28));
                                                        j8 = jI7;
                                                        str2 = str40;
                                                        str4 = str43;
                                                        str3 = str37;
                                                    } else {
                                                        arrayList24 = arrayList24;
                                                        str30 = str9;
                                                        str45 = str45;
                                                        str41 = str41;
                                                        arrayList21 = arrayList16;
                                                        j28 = j7;
                                                        attributeValue14 = str8;
                                                        i39 = i5;
                                                        arrayList28 = arrayList28;
                                                        arrayList30 = arrayList30;
                                                        str54 = str54;
                                                        arrayList23 = arrayList23;
                                                        str52 = str52;
                                                        str50 = str50;
                                                        f8 = f8;
                                                        str46 = str46;
                                                        str29 = str29;
                                                        arrayList29 = arrayList29;
                                                        str43 = str43;
                                                        str37 = str37;
                                                        str42 = str10;
                                                        str44 = str44;
                                                        attributeValue15 = attributeValue15;
                                                        arrayList27 = arrayList27;
                                                        jD3 = j12;
                                                        j6 = j6;
                                                        jI7 = jI7;
                                                        arrayList18 = arrayList18;
                                                        arrayList19 = arrayList19;
                                                        long j53 = j9;
                                                        arrayList3 = arrayList5;
                                                        j29 = j5;
                                                        arrayList26 = arrayList4;
                                                        z5 = z5;
                                                        str53 = str53;
                                                        j30 = j53;
                                                    }
                                                }
                                            }
                                            str53 = str53;
                                            arrayList18 = arrayList18;
                                            arrayList19 = arrayList19;
                                            str41 = str41;
                                            attributeValue15 = attributeValue15;
                                            str43 = str43;
                                            str44 = str44;
                                            str45 = str45;
                                            str46 = str46;
                                            arrayList24 = arrayList24;
                                            f8 = f8;
                                            str50 = str50;
                                            arrayList29 = arrayList29;
                                            str52 = str52;
                                            arrayList30 = arrayList30;
                                            arrayList28 = arrayList28;
                                            jI7 = jI7;
                                            j6 = j6;
                                            str54 = str54;
                                            arrayList27 = arrayList27;
                                            str9 = str30;
                                            str10 = str42;
                                            i5 = i39;
                                            arrayList5 = arrayList3;
                                            j7 = j28;
                                            j9 = j30;
                                            arrayList16 = arrayList21;
                                            str8 = attributeValue14;
                                            arrayList4 = arrayList26;
                                            j5 = j29;
                                            if (AbstractC0126a.k(xmlPullParser, str10)) {
                                                arrayList12 = new ArrayList(arrayList29.size());
                                                i27 = i4;
                                                while (i27 < arrayList29.size()) {
                                                    ArrayList arrayList55 = arrayList29;
                                                    d dVar6 = (d) arrayList55.get(i27);
                                                    c0090oA = dVar6.f5264a.a();
                                                    if (str47 == null) {
                                                        str24 = str47;
                                                        c0090oA.f2222c = I.j(arrayList22);
                                                    } else {
                                                        str24 = str47;
                                                        c0090oA.f2222c = I.j(arrayList22);
                                                    }
                                                    str25 = dVar6.d;
                                                    if (str25 == null) {
                                                        str25 = str55;
                                                    }
                                                    arrayList13 = dVar6.f5267e;
                                                    ArrayList arrayList56 = arrayList23;
                                                    arrayList13.addAll(arrayList56);
                                                    if (arrayList13.isEmpty()) {
                                                        i29 = i4;
                                                        while (true) {
                                                            if (i29 < arrayList13.size()) {
                                                                c0086k4 = (C0086k) arrayList13.get(i29);
                                                                j17 = j9;
                                                                if (AbstractC0081f.f2185c.equals(c0086k4.f2198l)) {
                                                                }
                                                                i29++;
                                                                j9 = j17;
                                                            } else {
                                                                j17 = j9;
                                                                str27 = null;
                                                            }
                                                        }
                                                        if (str27 != null) {
                                                            i30 = i4;
                                                            while (i30 < arrayList13.size()) {
                                                                c0086k = (C0086k) arrayList13.get(i30);
                                                                String str98 = str24;
                                                                if (!AbstractC0081f.f2184b.equals(c0086k.f2198l)) {
                                                                }
                                                                i30++;
                                                                str24 = str98;
                                                                str9 = str9;
                                                            }
                                                        }
                                                        str47 = str24;
                                                        str26 = str9;
                                                        while (size >= 0) {
                                                            c0086k2 = (C0086k) arrayList13.get(size);
                                                            if (c0086k2.f2200o != null) {
                                                                while (i31 < arrayList13.size()) {
                                                                    c0086k3 = (C0086k) arrayList13.get(i31);
                                                                    if (c0086k3.f2200o == null) {
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        c0090oA.f2233q = new C0087l(str25, arrayList13);
                                                    } else {
                                                        j17 = j9;
                                                        str47 = str24;
                                                        str26 = str9;
                                                    }
                                                    arrayList14 = dVar6.f5268f;
                                                    arrayList14.addAll(arrayList24);
                                                    c0091p = new C0091p(c0090oA);
                                                    i28 = dVar6.f5265b;
                                                    sVar = dVar6.f5266c;
                                                    if (sVar instanceof r) {
                                                        kVar = new l(c0091p, i28, (r) sVar, arrayList14);
                                                    } else {
                                                        if (sVar instanceof n) {
                                                            throw new IllegalArgumentException("segmentBase must be of type SingleSegmentBase or MultiSegmentBase");
                                                        }
                                                        kVar = new k(c0091p, i28, (n) sVar, arrayList14);
                                                    }
                                                    arrayList12.add(kVar);
                                                    i27++;
                                                    arrayList23 = arrayList56;
                                                    arrayList29 = arrayList55;
                                                    str9 = str26;
                                                    j9 = j17;
                                                }
                                                str = str9;
                                                z6 = true;
                                                arrayList18.add(new a(j33, i5, arrayList12, arrayList31, arrayList27, arrayList28));
                                                j8 = jI7;
                                                str2 = str40;
                                                str4 = str43;
                                                str3 = str37;
                                            } else {
                                                arrayList24 = arrayList24;
                                                str30 = str9;
                                                str45 = str45;
                                                str41 = str41;
                                                arrayList21 = arrayList16;
                                                j28 = j7;
                                                attributeValue14 = str8;
                                                i39 = i5;
                                                arrayList28 = arrayList28;
                                                arrayList30 = arrayList30;
                                                str54 = str54;
                                                arrayList23 = arrayList23;
                                                str52 = str52;
                                                str50 = str50;
                                                f8 = f8;
                                                str46 = str46;
                                                str29 = str29;
                                                arrayList29 = arrayList29;
                                                str43 = str43;
                                                str37 = str37;
                                                str42 = str10;
                                                str44 = str44;
                                                attributeValue15 = attributeValue15;
                                                arrayList27 = arrayList27;
                                                jD3 = j12;
                                                j6 = j6;
                                                jI7 = jI7;
                                                arrayList18 = arrayList18;
                                                arrayList19 = arrayList19;
                                                long j54 = j9;
                                                arrayList3 = arrayList5;
                                                j29 = j5;
                                                arrayList26 = arrayList4;
                                                z5 = z5;
                                                str53 = str53;
                                                j30 = j54;
                                            }
                                        }
                                    } else {
                                        arrayList = arrayList17;
                                        str = str30;
                                        String str99 = str37;
                                        str29 = str29;
                                        String str100 = str38;
                                        arrayList2 = arrayList20;
                                        z5 = z5;
                                        long j55 = j29;
                                        long j56 = j30;
                                        arrayList18 = arrayList18;
                                        arrayList19 = arrayList19;
                                        z6 = true;
                                        long j57 = jI7;
                                        j7 = j28;
                                        arrayList16 = arrayList16;
                                        j6 = j19;
                                        if (AbstractC0126a.m(xmlPullParser, "EventStream")) {
                                            String str101 = str40;
                                            String attributeValue31 = xmlPullParser.getAttributeValue(null, str101);
                                            String str102 = attributeValue31 == null ? "" : attributeValue31;
                                            String str103 = str39;
                                            String attributeValue32 = xmlPullParser.getAttributeValue(null, str103);
                                            String str104 = attributeValue32 == null ? "" : attributeValue32;
                                            String attributeValue33 = xmlPullParser.getAttributeValue(null, "timescale");
                                            long j58 = attributeValue33 == null ? 1L : Long.parseLong(attributeValue33);
                                            String attributeValue34 = xmlPullParser.getAttributeValue(null, "presentationTimeOffset");
                                            long j59 = attributeValue34 == null ? 0L : Long.parseLong(attributeValue34);
                                            ArrayList arrayList57 = new ArrayList();
                                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
                                            while (true) {
                                                xmlPullParser.next();
                                                if (AbstractC0126a.m(xmlPullParser, "Event")) {
                                                    str6 = str99;
                                                    String attributeValue35 = xmlPullParser.getAttributeValue(null, str6);
                                                    long j60 = attributeValue35 == null ? 0L : Long.parseLong(attributeValue35);
                                                    str5 = str100;
                                                    String attributeValue36 = xmlPullParser.getAttributeValue(null, str5);
                                                    long j61 = attributeValue36 == null ? -9223372036854775807L : Long.parseLong(attributeValue36);
                                                    String attributeValue37 = xmlPullParser.getAttributeValue(null, "presentationTime");
                                                    long j62 = attributeValue37 == null ? 0L : Long.parseLong(attributeValue37);
                                                    String str105 = G.f2730a;
                                                    RoundingMode roundingMode = RoundingMode.DOWN;
                                                    long jU = G.U(j61, 1000L, j58, roundingMode);
                                                    long jU2 = G.U(j62 - j59, 1000000L, j58, roundingMode);
                                                    String attributeValue38 = xmlPullParser.getAttributeValue(null, "messageData");
                                                    if (attributeValue38 == null) {
                                                        attributeValue38 = null;
                                                    }
                                                    byteArrayOutputStream.reset();
                                                    XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
                                                    xmlSerializerNewSerializer.setOutput(byteArrayOutputStream, StandardCharsets.UTF_8.name());
                                                    xmlPullParser.nextToken();
                                                    while (!AbstractC0126a.k(xmlPullParser, "Event")) {
                                                        switch (xmlPullParser.getEventType()) {
                                                            case 0:
                                                                str101 = str101;
                                                                str7 = str103;
                                                                j11 = j59;
                                                                xmlSerializerNewSerializer.startDocument(null, Boolean.FALSE);
                                                                break;
                                                            case 1:
                                                                str101 = str101;
                                                                str7 = str103;
                                                                j11 = j59;
                                                                xmlSerializerNewSerializer.endDocument();
                                                                break;
                                                            case 2:
                                                                xmlSerializerNewSerializer.startTag(xmlPullParser.getNamespace(), xmlPullParser.getName());
                                                                int i55 = i4;
                                                                while (i55 < xmlPullParser.getAttributeCount()) {
                                                                    xmlSerializerNewSerializer.attribute(xmlPullParser.getAttributeNamespace(i55), xmlPullParser.getAttributeName(i55), xmlPullParser.getAttributeValue(i55));
                                                                    i55++;
                                                                    str103 = str103;
                                                                    j59 = j59;
                                                                }
                                                                str7 = str103;
                                                                j11 = j59;
                                                                break;
                                                            case 3:
                                                                xmlSerializerNewSerializer.endTag(xmlPullParser.getNamespace(), xmlPullParser.getName());
                                                                str7 = str103;
                                                                j11 = j59;
                                                                break;
                                                            case 4:
                                                                xmlSerializerNewSerializer.text(xmlPullParser.getText());
                                                                str7 = str103;
                                                                j11 = j59;
                                                                break;
                                                            case j.STRING_FIELD_NUMBER /* 5 */:
                                                                xmlSerializerNewSerializer.cdsect(xmlPullParser.getText());
                                                                str7 = str103;
                                                                j11 = j59;
                                                                break;
                                                            case j.STRING_SET_FIELD_NUMBER /* 6 */:
                                                                xmlSerializerNewSerializer.entityRef(xmlPullParser.getText());
                                                                str7 = str103;
                                                                j11 = j59;
                                                                break;
                                                            case j.DOUBLE_FIELD_NUMBER /* 7 */:
                                                                xmlSerializerNewSerializer.ignorableWhitespace(xmlPullParser.getText());
                                                                str7 = str103;
                                                                j11 = j59;
                                                                break;
                                                            case 8:
                                                                xmlSerializerNewSerializer.processingInstruction(xmlPullParser.getText());
                                                                str7 = str103;
                                                                j11 = j59;
                                                                break;
                                                            case 9:
                                                                xmlSerializerNewSerializer.comment(xmlPullParser.getText());
                                                                str7 = str103;
                                                                j11 = j59;
                                                                break;
                                                            case 10:
                                                                xmlSerializerNewSerializer.docdecl(xmlPullParser.getText());
                                                                str7 = str103;
                                                                j11 = j59;
                                                                break;
                                                            default:
                                                                str7 = str103;
                                                                j11 = j59;
                                                                break;
                                                        }
                                                        xmlPullParser.nextToken();
                                                        str101 = str101;
                                                        str103 = str7;
                                                        j59 = j11;
                                                    }
                                                    str2 = str101;
                                                    str39 = str103;
                                                    j10 = j59;
                                                    xmlSerializerNewSerializer.flush();
                                                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                                                    Long lValueOf = Long.valueOf(jU2);
                                                    if (attributeValue38 != null) {
                                                        byteArray = attributeValue38.getBytes(StandardCharsets.UTF_8);
                                                    }
                                                    arrayList57.add(Pair.create(lValueOf, new K0.a(str102, str104, jU, j60, byteArray)));
                                                } else {
                                                    str2 = str101;
                                                    str39 = str103;
                                                    j10 = j59;
                                                    str5 = str100;
                                                    str6 = str99;
                                                    b(xmlPullParser);
                                                }
                                                if (AbstractC0126a.k(xmlPullParser, "EventStream")) {
                                                    long[] jArr = new long[arrayList57.size()];
                                                    K0.a[] aVarArr = new K0.a[arrayList57.size()];
                                                    for (int i56 = i4; i56 < arrayList57.size(); i56++) {
                                                        Pair pair = (Pair) arrayList57.get(i56);
                                                        jArr[i56] = ((Long) pair.first).longValue();
                                                        aVarArr[i56] = (K0.a) pair.second;
                                                    }
                                                    arrayList19.add(new g(str102, str104, jArr, aVarArr));
                                                    str3 = str6;
                                                    str4 = str5;
                                                    j5 = j55;
                                                    j8 = j57;
                                                    j9 = j56;
                                                } else {
                                                    str102 = str102;
                                                    str104 = str104;
                                                    str99 = str6;
                                                    str100 = str5;
                                                    j55 = j55;
                                                    str101 = str2;
                                                    str103 = str39;
                                                    j58 = j58;
                                                    j59 = j10;
                                                    arrayList18 = arrayList18;
                                                }
                                            }
                                        } else {
                                            arrayList18 = arrayList18;
                                            str2 = str40;
                                            if (AbstractC0126a.m(xmlPullParser, "SegmentBase")) {
                                                sVarR = o(xmlPullParser, null);
                                                arrayList19 = arrayList19;
                                                str3 = str99;
                                                str4 = str100;
                                                j5 = j55;
                                                j8 = j57;
                                                jD2 = j32;
                                                j9 = j56;
                                                j4 = -9223372036854775807L;
                                            } else if (AbstractC0126a.m(xmlPullParser, "SegmentList")) {
                                                long jD9 = d(xmlPullParser, -9223372036854775807L);
                                                arrayList19 = arrayList19;
                                                j4 = -9223372036854775807L;
                                                str3 = str99;
                                                sVarR = p(xmlPullParser, null, j56, j57, j32, jD9, j55);
                                                j8 = j57;
                                                j9 = j56;
                                                j31 = jD9;
                                                str4 = str100;
                                                jD2 = j32;
                                                j5 = j55;
                                            } else {
                                                arrayList19 = arrayList19;
                                                str3 = str99;
                                                j8 = j57;
                                                j9 = j56;
                                                if (AbstractC0126a.m(xmlPullParser, "SegmentTemplate")) {
                                                    long jD10 = d(xmlPullParser, -9223372036854775807L);
                                                    p091v2.G g = I.f8912l;
                                                    j4 = -9223372036854775807L;
                                                    str4 = str100;
                                                    j5 = j55;
                                                    sVarR = r(xmlPullParser, null, a0.f8942o, j9, j8, j32, jD10, j5);
                                                    j9 = j9;
                                                    j31 = jD10;
                                                } else {
                                                    j4 = -9223372036854775807L;
                                                    str4 = str100;
                                                    j5 = j55;
                                                    if (AbstractC0126a.m(xmlPullParser, "AssetIdentifier")) {
                                                        h(xmlPullParser, "AssetIdentifier");
                                                    } else {
                                                        b(xmlPullParser);
                                                    }
                                                }
                                                jD2 = j32;
                                            }
                                        }
                                    }
                                    j4 = -9223372036854775807L;
                                    jD2 = j32;
                                }
                                if (AbstractC0126a.k(xmlPullParser, obj)) {
                                    Pair pairCreate2 = Pair.create(new h(attributeValue11, jI6, arrayList18, arrayList19), Long.valueOf(j8));
                                    h hVar = (h) pairCreate2.first;
                                    if (hVar.f5281b != j4) {
                                        long jLongValue = ((Long) pairCreate2.second).longValue();
                                        long j63 = jLongValue == j4 ? j4 : jLongValue + hVar.f5281b;
                                        arrayList15 = arrayList15;
                                        arrayList15.add(hVar);
                                        j19 = j63;
                                    } else {
                                        if (!zEquals) {
                                            throw H.b("Unable to determine start of period " + arrayList15.size(), null);
                                        }
                                        z9 = z6;
                                    }
                                } else {
                                    obj = obj;
                                    j19 = j6;
                                    arrayList16 = arrayList16;
                                    j28 = j7;
                                    str36 = str2;
                                    arrayList17 = arrayList;
                                    jI7 = j8;
                                    str38 = str4;
                                    str30 = str;
                                    str37 = str3;
                                    str29 = str29;
                                    arrayList18 = arrayList18;
                                    arrayList19 = arrayList19;
                                    j30 = j9;
                                    j29 = j5;
                                    z5 = z5;
                                    arrayList20 = arrayList2;
                                }
                            }
                            jD = j7;
                        }
                        j19 = j6;
                        jD = j7;
                    }
                    if (AbstractC0126a.k(xmlPullParser, "MPD")) {
                        if (jI == j4) {
                            if (j19 != j4) {
                                jI = j19;
                            } else if (!zEquals) {
                                throw H.b("Unable to determine duration of static manifest.", null);
                            }
                        }
                        if (arrayList15.isEmpty()) {
                            throw H.b("No periods found.", null);
                        }
                        return new c(jP, jI, jI2, zEquals, jI3, j5, jI5, jP2, iVar, aVar, c0096v, uriQ, arrayList15);
                    }
                    arrayList15 = arrayList15;
                    jI4 = j5;
                    i32 = i4;
                    z4 = z6;
                    arrayList16 = arrayList16;
                    arrayListN = arrayListN;
                    z5 = z5;
                    j18 = j4;
                    str28 = null;
                }
                z6 = true;
            }
            j5 = jI4;
            if (AbstractC0126a.k(xmlPullParser, "MPD")) {
                if (jI == j4) {
                    if (j19 != j4) {
                        jI = j19;
                    } else if (!zEquals) {
                        throw H.b("Unable to determine duration of static manifest.", null);
                    }
                }
                if (arrayList15.isEmpty()) {
                    return new c(jP, jI, jI2, zEquals, jI3, j5, jI5, jP2, iVar, aVar, c0096v, uriQ, arrayList15);
                }
                throw H.b("No periods found.", null);
            }
            arrayList15 = arrayList15;
            jI4 = j5;
            i32 = i4;
            z4 = z6;
            arrayList16 = arrayList16;
            arrayListN = arrayListN;
            z5 = z5;
            j18 = j4;
            str28 = null;
        }
    }

    public static j l(XmlPullParser xmlPullParser, String str, String str2) {
        long j4;
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        String attributeValue2 = xmlPullParser.getAttributeValue(null, str2);
        long j5 = -1;
        if (attributeValue2 != null) {
            String[] strArrSplit = attributeValue2.split("-");
            j4 = Long.parseLong(strArrSplit[0]);
            if (strArrSplit.length == 2) {
                j5 = (Long.parseLong(strArrSplit[1]) - j4) + 1;
            }
        } else {
            j4 = 0;
        }
        return new j(j4, j5, attributeValue);
    }

    public static int m(String str) {
        if (str != null) {
            switch (str) {
                case "subtitle":
                case "forced_subtitle":
                case "forced-subtitle":
                    return 128;
                case "description":
                    return 512;
                case "enhanced-audio-intelligibility":
                    return 2048;
                case "alternate":
                    return 2;
                case "dub":
                    return 16;
                case "main":
                    return 1;
                case "sign":
                    return 256;
                case "caption":
                    return 64;
                case "commentary":
                    return 8;
                case "emergency":
                    return 32;
                case "supplementary":
                    return 4;
            }
        }
        return 0;
    }

    public static int n(ArrayList arrayList) {
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            if (a.p("http://dashif.org/guidelines/trickmode", ((f) arrayList.get(i5)).f5274a)) {
                i4 = 16384;
            }
        }
        return i4;
    }

    public static r o(XmlPullParser xmlPullParser, r rVar) throws XmlPullParserException, IOException {
        long j4 = rVar != null ? rVar.f5309b : 1L;
        String attributeValue = xmlPullParser.getAttributeValue(null, "timescale");
        if (attributeValue != null) {
            j4 = Long.parseLong(attributeValue);
        }
        long j5 = j4;
        long j6 = rVar != null ? rVar.f5310c : 0L;
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "presentationTimeOffset");
        if (attributeValue2 != null) {
            j6 = Long.parseLong(attributeValue2);
        }
        long j7 = j6;
        long j8 = rVar != null ? rVar.d : 0L;
        long j9 = rVar != null ? rVar.f5307e : 0L;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "indexRange");
        if (attributeValue3 != null) {
            String[] strArrSplit = attributeValue3.split("-");
            j8 = Long.parseLong(strArrSplit[0]);
            j9 = (Long.parseLong(strArrSplit[1]) - j8) + 1;
        }
        long j10 = j9;
        long j11 = j8;
        j jVarL = rVar != null ? rVar.f5308a : null;
        while (true) {
            xmlPullParser.next();
            if (AbstractC0126a.m(xmlPullParser, "Initialization")) {
                jVarL = l(xmlPullParser, "sourceURL", "range");
            } else {
                b(xmlPullParser);
            }
            j jVar = jVarL;
            if (AbstractC0126a.k(xmlPullParser, "SegmentBase")) {
                return new r(jVar, j5, j7, j11, j10);
            }
            jVarL = jVar;
        }
    }

    public static o p(XmlPullParser xmlPullParser, o oVar, long j4, long j5, long j6, long j7, long j8) throws XmlPullParserException, IOException {
        long j9 = oVar != null ? oVar.f5309b : 1L;
        List arrayList = null;
        String attributeValue = xmlPullParser.getAttributeValue(null, "timescale");
        if (attributeValue != null) {
            j9 = Long.parseLong(attributeValue);
        }
        long j10 = j9;
        long j11 = oVar != null ? oVar.f5310c : 0L;
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "presentationTimeOffset");
        if (attributeValue2 != null) {
            j11 = Long.parseLong(attributeValue2);
        }
        long j12 = j11;
        long j13 = oVar != null ? oVar.f5297e : -9223372036854775807L;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "duration");
        if (attributeValue3 != null) {
            j13 = Long.parseLong(attributeValue3);
        }
        long j14 = j13;
        long j15 = oVar != null ? oVar.d : 1L;
        String attributeValue4 = xmlPullParser.getAttributeValue(null, "startNumber");
        if (attributeValue4 != null) {
            j15 = Long.parseLong(attributeValue4);
        }
        long j16 = j15;
        long j17 = j7 == -9223372036854775807L ? j6 : j7;
        long j18 = j17 == Long.MAX_VALUE ? -9223372036854775807L : j17;
        j jVarL = null;
        List listS = null;
        do {
            xmlPullParser.next();
            if (AbstractC0126a.m(xmlPullParser, "Initialization")) {
                jVarL = l(xmlPullParser, "sourceURL", "range");
            } else if (AbstractC0126a.m(xmlPullParser, "SegmentTimeline")) {
                listS = s(xmlPullParser, j10, j5);
            } else if (AbstractC0126a.m(xmlPullParser, "SegmentURL")) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(l(xmlPullParser, "media", "mediaRange"));
            } else {
                b(xmlPullParser);
            }
        } while (!AbstractC0126a.k(xmlPullParser, "SegmentList"));
        if (oVar != null) {
            if (jVarL == null) {
                jVarL = oVar.f5308a;
            }
            if (listS == null) {
                listS = oVar.f5298f;
            }
            if (arrayList == null) {
                arrayList = oVar.f5301j;
            }
        }
        return new o(jVarL, j10, j12, j16, j14, listS, j18, arrayList, G.M(j8), G.M(j4));
    }

    public static p r(XmlPullParser xmlPullParser, p pVar, List list, long j4, long j5, long j6, long j7, long j8) throws XmlPullParserException, IOException {
        long j9;
        long j10 = pVar != null ? pVar.f5309b : 1L;
        j jVarL = null;
        String attributeValue = xmlPullParser.getAttributeValue(null, "timescale");
        if (attributeValue != null) {
            j10 = Long.parseLong(attributeValue);
        }
        long j11 = j10;
        long j12 = pVar != null ? pVar.f5310c : 0L;
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "presentationTimeOffset");
        if (attributeValue2 != null) {
            j12 = Long.parseLong(attributeValue2);
        }
        long j13 = j12;
        long j14 = pVar != null ? pVar.f5297e : -9223372036854775807L;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "duration");
        if (attributeValue3 != null) {
            j14 = Long.parseLong(attributeValue3);
        }
        long j15 = j14;
        long j16 = pVar != null ? pVar.d : 1L;
        String attributeValue4 = xmlPullParser.getAttributeValue(null, "startNumber");
        if (attributeValue4 != null) {
            j16 = Long.parseLong(attributeValue4);
        }
        long j17 = j16;
        int i4 = 0;
        while (true) {
            if (i4 >= list.size()) {
                j9 = -1;
                break;
            }
            f fVar = (f) list.get(i4);
            if (a.p("http://dashif.org/guidelines/last-segment-number", fVar.f5274a)) {
                j9 = Long.parseLong(fVar.f5275b);
                break;
            }
            i4++;
        }
        long j18 = j9;
        long j19 = j7 == -9223372036854775807L ? j6 : j7;
        long j20 = j19 == Long.MAX_VALUE ? -9223372036854775807L : j19;
        i iVarT = t(xmlPullParser, "media", pVar != null ? pVar.f5303k : null);
        i iVarT2 = t(xmlPullParser, "initialization", pVar != null ? pVar.f5302j : null);
        List listS = null;
        do {
            xmlPullParser.next();
            if (AbstractC0126a.m(xmlPullParser, "Initialization")) {
                jVarL = l(xmlPullParser, "sourceURL", "range");
            } else if (AbstractC0126a.m(xmlPullParser, "SegmentTimeline")) {
                listS = s(xmlPullParser, j11, j5);
            } else {
                b(xmlPullParser);
            }
        } while (!AbstractC0126a.k(xmlPullParser, "SegmentTemplate"));
        if (pVar != null) {
            if (jVarL == null) {
                jVarL = pVar.f5308a;
            }
            if (listS == null) {
                listS = pVar.f5298f;
            }
        }
        return new p(jVarL, j11, j13, j17, j18, j15, listS, j20, iVarT2, iVarT, G.M(j8), G.M(j4));
    }

    public static ArrayList s(XmlPullParser xmlPullParser, long j4, long j5) throws XmlPullParserException, IOException {
        long j6;
        ArrayList arrayList = new ArrayList();
        long jA = 0;
        long j7 = -9223372036854775807L;
        boolean z4 = false;
        int i4 = 0;
        do {
            xmlPullParser.next();
            if (AbstractC0126a.m(xmlPullParser, "S")) {
                String attributeValue = xmlPullParser.getAttributeValue(null, "t");
                long j8 = attributeValue == null ? -9223372036854775807L : Long.parseLong(attributeValue);
                if (z4) {
                    int i5 = i4;
                    j6 = j8;
                    jA = a(arrayList, jA, j7, i5, j6);
                } else {
                    j6 = j8;
                }
                if (j6 != -9223372036854775807L) {
                    jA = j6;
                }
                String attributeValue2 = xmlPullParser.getAttributeValue(null, "d");
                j7 = attributeValue2 == null ? -9223372036854775807L : Long.parseLong(attributeValue2);
                String attributeValue3 = xmlPullParser.getAttributeValue(null, "r");
                i4 = attributeValue3 == null ? 0 : Integer.parseInt(attributeValue3);
                z4 = true;
            } else {
                b(xmlPullParser);
            }
        } while (!AbstractC0126a.k(xmlPullParser, "SegmentTimeline"));
        if (z4) {
            String str = G.f2730a;
            a(arrayList, jA, j7, i4, G.U(j5, j4, 1000L, RoundingMode.DOWN));
        }
        return arrayList;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:30:0x00ff. Please report as an issue. */
    public static i t(XmlPullParser xmlPullParser, String str, i iVar) {
        String strSubstring;
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        if (attributeValue == null) {
            return iVar;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        arrayList.add("");
        int length = 0;
        while (length < attributeValue.length()) {
            int iIndexOf = attributeValue.indexOf("$", length);
            if (iIndexOf == -1) {
                arrayList.set(arrayList2.size(), ((String) arrayList.get(arrayList2.size())) + attributeValue.substring(length));
                length = attributeValue.length();
            } else if (iIndexOf != length) {
                arrayList.set(arrayList2.size(), ((String) arrayList.get(arrayList2.size())) + attributeValue.substring(length, iIndexOf));
                length = iIndexOf;
            } else if (attributeValue.startsWith("$$", length)) {
                arrayList.set(arrayList2.size(), ((String) arrayList.get(arrayList2.size())) + "$");
                length += 2;
            } else {
                arrayList3.add("");
                int i4 = length + 1;
                int iIndexOf2 = attributeValue.indexOf("$", i4);
                String strSubstring2 = attributeValue.substring(i4, iIndexOf2);
                if (strSubstring2.equals("RepresentationID")) {
                    arrayList2.add(1);
                } else {
                    int iIndexOf3 = strSubstring2.indexOf("%0");
                    if (iIndexOf3 != -1) {
                        strSubstring = strSubstring2.substring(iIndexOf3);
                        if (!strSubstring.endsWith("d") && !strSubstring.endsWith("x") && !strSubstring.endsWith("X")) {
                            strSubstring = strSubstring.concat("d");
                        }
                        strSubstring2 = strSubstring2.substring(0, iIndexOf3);
                    } else {
                        strSubstring = "%01d";
                    }
                    strSubstring2.getClass();
                    switch (strSubstring2) {
                        case "Number":
                            arrayList2.add(2);
                            break;
                        case "Time":
                            arrayList2.add(4);
                            break;
                        case "Bandwidth":
                            arrayList2.add(3);
                            break;
                        default:
                            throw new IllegalArgumentException("Invalid template: ".concat(attributeValue));
                    }
                    arrayList3.set(arrayList2.size() - 1, strSubstring);
                }
                arrayList.add("");
                length = iIndexOf2 + 1;
            }
        }
        return new i(arrayList, arrayList2, arrayList3, 11);
    }

    @Override // v0.p
    public final Object q(Uri uri, Z.j jVar) throws IOException {
        try {
            XmlPullParser xmlPullParserNewPullParser = this.f5273k.newPullParser();
            xmlPullParserNewPullParser.setInput(jVar, null);
            if (xmlPullParserNewPullParser.next() == 2 && "MPD".equals(xmlPullParserNewPullParser.getName())) {
                return k(xmlPullParserNewPullParser, uri);
            }
            throw H.b("inputStream does not contain a valid media presentation description", null);
        } catch (XmlPullParserException e5) {
            if (e5.getDetail() instanceof IOException) {
                throw ((IOException) e5.getDetail());
            }
            throw H.b(null, e5);
        }
    }
}

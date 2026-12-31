package p012c1;

import E.C0013n;
import M.j;
import Q2.b;
import V.i;
import W0.d;
import W0.f;
import W0.k;
import W0.l;
import X.AbstractC0126a;
import X.AbstractC0130e;
import X.G;
import X.InterfaceC0132g;
import android.text.Layout;
import android.text.TextUtils;
import io.sentry.MeasurementUnit;
import io.sentry.SentryLockReason;
import io.sentry.SentryLogEvent;
import io.sentry.protocol.Geo;
import io.sentry.rrweb.RRWebVideoEvent;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import p000a.a;
import p091v2.M;
import p091v2.N;
import p091v2.h0;
import p091v2.j0;
import p091v2.n0;
import p091v2.r;

/* JADX INFO: loaded from: classes.dex */
public final class e implements l {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Pattern f4489l = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Pattern f4490m = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");
    public static final Pattern n = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Pattern f4491o = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Pattern f4492p = Pattern.compile("^([-+]?\\d+\\.?\\d*?)% ([-+]?\\d+\\.?\\d*?)%$");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Pattern f4493q = Pattern.compile("^([-+]?\\d+\\.?\\d*?)px ([-+]?\\d+\\.?\\d*?)px$");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Pattern f4494r = Pattern.compile("^(\\d+) (\\d+)$");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final d f4495s = new d(30.0f, 1, 1);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final XmlPullParserFactory f4496k;

    public e() {
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            this.f4496k = xmlPullParserFactoryNewInstance;
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e5) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e5);
        }
    }

    public static g d(g gVar) {
        return gVar == null ? new g() : gVar;
    }

    public static boolean e(String str) {
        return str.equals("tt") || str.equals("head") || str.equals(SentryLogEvent.JsonKeys.BODY) || str.equals("div") || str.equals("p") || str.equals("span") || str.equals("br") || str.equals("style") || str.equals("styling") || str.equals("layout") || str.equals(Geo.JsonKeys.REGION) || str.equals("metadata") || str.equals("image") || str.equals("data") || str.equals("information");
    }

    public static int f(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
        if (attributeValue == null) {
            return 15;
        }
        Matcher matcher = f4494r.matcher(attributeValue);
        if (!matcher.matches()) {
            AbstractC0126a.s("TtmlParser", "Ignoring malformed cell resolution: ".concat(attributeValue));
            return 15;
        }
        boolean z4 = true;
        try {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            int i4 = Integer.parseInt(strGroup);
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            int i5 = Integer.parseInt(strGroup2);
            if (i4 == 0 || i5 == 0) {
                z4 = false;
            }
            a.j(z4, "Invalid cell resolution %s %s", i4, i5);
            return i5;
        } catch (NumberFormatException unused) {
            AbstractC0126a.s("TtmlParser", "Ignoring malformed cell resolution: ".concat(attributeValue));
            return 15;
        }
    }

    public static void g(String str, g gVar) throws f {
        Matcher matcher;
        String str2 = G.f2730a;
        String[] strArrSplit = str.split("\\s+", -1);
        int length = strArrSplit.length;
        Pattern pattern = n;
        if (length == 1) {
            matcher = pattern.matcher(str);
        } else {
            if (strArrSplit.length != 2) {
                throw new f(p066q.a.e(new StringBuilder("Invalid number of entries for fontSize: "), strArrSplit.length, "."));
            }
            matcher = pattern.matcher(strArrSplit[1]);
            AbstractC0126a.s("TtmlParser", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        }
        if (!matcher.matches()) {
            throw new f(p066q.a.d("Invalid expression for fontSize: '", str, "'."));
        }
        String strGroup = matcher.group(3);
        strGroup.getClass();
        switch (strGroup) {
            case "%":
                gVar.f4512j = 3;
                break;
            case "em":
                gVar.f4512j = 2;
                break;
            case "px":
                gVar.f4512j = 1;
                break;
            default:
                throw new f(p066q.a.d("Invalid unit for fontSize: '", strGroup, "'."));
        }
        String strGroup2 = matcher.group(1);
        strGroup2.getClass();
        gVar.f4513k = Float.parseFloat(strGroup2);
    }

    public static d h(XmlPullParser xmlPullParser) {
        float f3;
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", RRWebVideoEvent.JsonKeys.FRAME_RATE);
        int i4 = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        String attributeValue2 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if (attributeValue2 != null) {
            String str = G.f2730a;
            String[] strArrSplit = attributeValue2.split(" ", -1);
            a.h("frameRateMultiplier doesn't have 2 parts", strArrSplit.length == 2);
            f3 = Integer.parseInt(strArrSplit[0]) / Integer.parseInt(strArrSplit[1]);
        } else {
            f3 = 1.0f;
        }
        d dVar = f4495s;
        int i5 = dVar.f4487b;
        String attributeValue3 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if (attributeValue3 != null) {
            i5 = Integer.parseInt(attributeValue3);
        }
        int i6 = dVar.f4488c;
        String attributeValue4 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        if (attributeValue4 != null) {
            i6 = Integer.parseInt(attributeValue4);
        }
        return new d(i4 * f3, i5, i6);
    }

    /* JADX WARN: Failed to calculate best type for var: r11v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v8 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r11v9 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v9 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r12v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v5 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r14v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v1 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r14v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v1 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r14v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v2 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r14v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v4 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r6v24 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v24 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r6v25 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v25 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r6v30 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v30 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v1 ??, new type: float
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    public static void i(org.xmlpull.v1.XmlPullParser r20, java.util.HashMap r21, int r22, E.C0013n r23, java.util.HashMap r24, java.util.HashMap r25) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instruction units count: 638
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p012c1.e.i(org.xmlpull.v1.XmlPullParser, java.util.HashMap, int, E.n, java.util.HashMap, java.util.HashMap):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:6:0x003c  */
    public static c j(XmlPullParser xmlPullParser, c cVar, HashMap map, d dVar) throws f {
        long j4;
        String[] strArrSplit;
        int attributeCount = xmlPullParser.getAttributeCount();
        String[] strArr = null;
        g gVarK = k(xmlPullParser, null);
        String strSubstring = null;
        String str = "";
        long jL = -9223372036854775807L;
        long jL2 = -9223372036854775807L;
        long jL3 = -9223372036854775807L;
        for (int i4 = 0; i4 < attributeCount; i4++) {
            String attributeName = xmlPullParser.getAttributeName(i4);
            String attributeValue = xmlPullParser.getAttributeValue(i4);
            attributeName.getClass();
            switch (attributeName) {
                case "region":
                    if (map.containsKey(attributeValue)) {
                        str = attributeValue;
                        continue;
                    }
                    break;
                case "dur":
                    jL3 = l(attributeValue, dVar);
                    break;
                case "end":
                    jL2 = l(attributeValue, dVar);
                    break;
                case "begin":
                    jL = l(attributeValue, dVar);
                    break;
                case "style":
                    String strTrim = attributeValue.trim();
                    if (strTrim.isEmpty()) {
                        strArrSplit = new String[0];
                    } else {
                        String str2 = G.f2730a;
                        strArrSplit = strTrim.split("\\s+", -1);
                    }
                    if (strArrSplit.length > 0) {
                        strArr = strArrSplit;
                        break;
                    }
                    break;
                case "backgroundImage":
                    if (attributeValue.startsWith("#")) {
                        strSubstring = attributeValue.substring(1);
                        break;
                    }
                    break;
            }
        }
        if (cVar != null) {
            long j5 = cVar.d;
            if (j5 != -9223372036854775807L) {
                if (jL != -9223372036854775807L) {
                    jL += j5;
                }
                if (jL2 != -9223372036854775807L) {
                    jL2 += j5;
                }
            }
        }
        if (jL2 != -9223372036854775807L) {
            j4 = jL2;
        } else {
            if (jL3 != -9223372036854775807L) {
                jL2 = jL + jL3;
            } else if (cVar != null) {
                long j6 = cVar.f4478e;
                if (j6 != -9223372036854775807L) {
                    j4 = j6;
                }
            }
            j4 = jL2;
        }
        return new c(xmlPullParser.getName(), null, jL, j4, gVarK, strArr, str, strSubstring, cVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:120:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:147:0x0216  */
    /* JADX WARN: Code duplicated, block: B:184:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:186:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:192:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:194:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:195:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:197:0x02da  */
    /* JADX WARN: Code duplicated, block: B:198:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:200:0x02df  */
    /* JADX WARN: Code duplicated, block: B:202:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:203:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:204:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:6:0x001e  */
    /* JADX WARN: Code duplicated, block: B:80:0x0120  */
    public static g k(XmlPullParser xmlPullParser, g gVar) {
        byte b5;
        byte b6;
        String str;
        int iHashCode;
        byte b7;
        int i4;
        b bVar;
        int attributeCount = xmlPullParser.getAttributeCount();
        g gVarD = gVar;
        for (int i5 = 0; i5 < attributeCount; i5++) {
            String attributeValue = xmlPullParser.getAttributeValue(i5);
            String attributeName = xmlPullParser.getAttributeName(i5);
            attributeName.getClass();
            switch (attributeName) {
                case "fontStyle":
                    b5 = 0;
                    break;
                case "extent":
                    b5 = 1;
                    break;
                case "fontFamily":
                    b5 = 2;
                    break;
                case "textAlign":
                    b5 = 3;
                    break;
                case "origin":
                    b5 = 4;
                    break;
                case "textDecoration":
                    b5 = 5;
                    break;
                case "fontWeight":
                    b5 = 6;
                    break;
                case "id":
                    b5 = 7;
                    break;
                case "ruby":
                    b5 = 8;
                    break;
                case "color":
                    b5 = 9;
                    break;
                case "shear":
                    b5 = 10;
                    break;
                case "textCombine":
                    b5 = 11;
                    break;
                case "fontSize":
                    b5 = 12;
                    break;
                case "textEmphasis":
                    b5 = 13;
                    break;
                case "rubyPosition":
                    b5 = 14;
                    break;
                case "backgroundColor":
                    b5 = 15;
                    break;
                case "multiRowAlign":
                    b5 = 16;
                    break;
                default:
                    b5 = -1;
                    break;
            }
            Layout.Alignment alignment = null;
            switch (b5) {
                case 0:
                    gVarD = d(gVarD);
                    gVarD.f4511i = "italic".equalsIgnoreCase(attributeValue) ? 1 : 0;
                    break;
                case 1:
                    gVarD = d(gVarD);
                    gVarD.u = attributeValue;
                    break;
                case 2:
                    gVarD = d(gVarD);
                    gVarD.f4505a = attributeValue;
                    break;
                case 3:
                    gVarD = d(gVarD);
                    String strR = k2.a.R(attributeValue);
                    strR.getClass();
                    switch (strR) {
                        case "center":
                            alignment = Layout.Alignment.ALIGN_CENTER;
                            break;
                        case "end":
                        case "right":
                            alignment = Layout.Alignment.ALIGN_OPPOSITE;
                            break;
                        case "left":
                        case "start":
                            alignment = Layout.Alignment.ALIGN_NORMAL;
                            break;
                    }
                    gVarD.f4516o = alignment;
                    break;
                case 4:
                    gVarD = d(gVarD);
                    gVarD.f4521t = attributeValue;
                    break;
                case j.STRING_FIELD_NUMBER /* 5 */:
                    String strR2 = k2.a.R(attributeValue);
                    strR2.getClass();
                    switch (strR2) {
                        case "nounderline":
                            gVarD = d(gVarD);
                            gVarD.g = 0;
                            break;
                        case "underline":
                            gVarD = d(gVarD);
                            gVarD.g = 1;
                            break;
                        case "nolinethrough":
                            gVarD = d(gVarD);
                            gVarD.f4509f = 0;
                            break;
                        case "linethrough":
                            gVarD = d(gVarD);
                            gVarD.f4509f = 1;
                            break;
                    }
                    break;
                case j.STRING_SET_FIELD_NUMBER /* 6 */:
                    gVarD = d(gVarD);
                    gVarD.f4510h = "bold".equalsIgnoreCase(attributeValue) ? 1 : 0;
                    break;
                case j.DOUBLE_FIELD_NUMBER /* 7 */:
                    if ("style".equals(xmlPullParser.getName())) {
                        gVarD = d(gVarD);
                        gVarD.f4514l = attributeValue;
                    }
                    break;
                case 8:
                    String strR3 = k2.a.R(attributeValue);
                    strR3.getClass();
                    switch (strR3) {
                        case "baseContainer":
                        case "base":
                            gVarD = d(gVarD);
                            gVarD.f4515m = 2;
                            break;
                        case "container":
                            gVarD = d(gVarD);
                            gVarD.f4515m = 1;
                            break;
                        case "delimiter":
                            gVarD = d(gVarD);
                            gVarD.f4515m = 4;
                            break;
                        case "textContainer":
                        case "text":
                            gVarD = d(gVarD);
                            gVarD.f4515m = 3;
                            break;
                    }
                    break;
                case 9:
                    gVarD = d(gVarD);
                    try {
                        gVarD.f4506b = AbstractC0130e.a(attributeValue, false);
                        gVarD.f4507c = true;
                    } catch (IllegalArgumentException unused) {
                        A2.j.t("Failed parsing color value: ", attributeValue, "TtmlParser");
                    }
                    break;
                case 10:
                    g gVarD2 = d(gVarD);
                    Matcher matcher = f4491o.matcher(attributeValue);
                    float fMin = Float.MAX_VALUE;
                    if (matcher.matches()) {
                        try {
                            String strGroup = matcher.group(1);
                            strGroup.getClass();
                            fMin = Math.min(100.0f, Math.max(-100.0f, Float.parseFloat(strGroup)));
                        } catch (NumberFormatException e5) {
                            AbstractC0126a.t("TtmlParser", "Failed to parse shear: " + attributeValue, e5);
                        }
                    } else {
                        A2.j.t("Invalid value for shear: ", attributeValue, "TtmlParser");
                    }
                    gVarD2.f4520s = fMin;
                    gVarD = gVarD2;
                    break;
                case 11:
                    String strR4 = k2.a.R(attributeValue);
                    strR4.getClass();
                    if (strR4.equals("all")) {
                        gVarD = d(gVarD);
                        gVarD.f4518q = 1;
                    } else if (strR4.equals(MeasurementUnit.NONE)) {
                        gVarD = d(gVarD);
                        gVarD.f4518q = 0;
                    }
                    break;
                case 12:
                    try {
                        gVarD = d(gVarD);
                        g(attributeValue, gVarD);
                    } catch (f unused2) {
                        A2.j.t("Failed parsing fontSize value: ", attributeValue, "TtmlParser");
                    }
                    break;
                case 13:
                    gVarD = d(gVarD);
                    Pattern pattern = b.d;
                    if (attributeValue == null) {
                        bVar = null;
                    } else {
                        String strR5 = k2.a.R(attributeValue.trim());
                        if (strR5.isEmpty()) {
                            bVar = null;
                        } else {
                            String[] strArrSplit = TextUtils.split(strR5, b.d);
                            int length = strArrSplit.length;
                            M mI = length != 0 ? length != 1 ? M.i(strArrSplit.length, (Object[]) strArrSplit.clone()) : new n0(strArrSplit[0]) : h0.f8967t;
                            String str2 = (String) r.i(r.l(b.f4471h, mI), "outside");
                            int iHashCode2 = str2.hashCode();
                            if (iHashCode2 != -1392885889) {
                                if (iHashCode2 != -1106037339) {
                                    if (iHashCode2 == 92734940 && str2.equals("after")) {
                                        b6 = 0;
                                    } else {
                                        b6 = -1;
                                    }
                                } else if (str2.equals("outside")) {
                                    b6 = 1;
                                } else {
                                    b6 = -1;
                                }
                            } else if (str2.equals("before")) {
                                b6 = 2;
                            } else {
                                b6 = -1;
                            }
                            int i6 = b6 != 0 ? b6 != 1 ? 1 : -2 : 2;
                            j0 j0VarL = r.l(b.f4469e, mI);
                            if (j0VarL.isEmpty()) {
                                j0 j0VarL2 = r.l(b.g, mI);
                                j0 j0VarL3 = r.l(b.f4470f, mI);
                                if (j0VarL2.isEmpty() && j0VarL3.isEmpty()) {
                                    bVar = new b(-1, 0, i6);
                                } else {
                                    String str3 = (String) r.i(j0VarL2, "filled");
                                    int iHashCode3 = str3.hashCode();
                                    if (iHashCode3 != -1274499742) {
                                        int i7 = (iHashCode3 == 3417674 && str3.equals("open")) ? 2 : 1;
                                        str = (String) r.i(j0VarL3, "circle");
                                        iHashCode = str.hashCode();
                                        if (iHashCode != -1360216880) {
                                            if (iHashCode != -905816648) {
                                                if (iHashCode != 99657 && str.equals("dot")) {
                                                    b7 = 0;
                                                } else {
                                                    b7 = -1;
                                                }
                                            } else if (str.equals("sesame")) {
                                                b7 = 1;
                                            } else {
                                                b7 = -1;
                                            }
                                        } else if (str.equals("circle")) {
                                            b7 = 2;
                                        } else {
                                            b7 = -1;
                                        }
                                        if (b7 != 0) {
                                            i4 = 2;
                                        } else if (b7 != 1) {
                                            i4 = 1;
                                        } else {
                                            i4 = 3;
                                        }
                                        bVar = new b(i4, i7, i6);
                                    } else {
                                        str3.equals("filled");
                                    }
                                    str = (String) r.i(j0VarL3, "circle");
                                    iHashCode = str.hashCode();
                                    if (iHashCode != -1360216880) {
                                        if (iHashCode != -905816648) {
                                            if (iHashCode != 99657) {
                                                b7 = -1;
                                            } else {
                                                b7 = 0;
                                            }
                                        } else if (str.equals("sesame")) {
                                            b7 = 1;
                                        } else {
                                            b7 = -1;
                                        }
                                    } else if (str.equals("circle")) {
                                        b7 = 2;
                                    } else {
                                        b7 = -1;
                                    }
                                    if (b7 != 0) {
                                        i4 = 2;
                                    } else if (b7 != 1) {
                                        i4 = 1;
                                    } else {
                                        i4 = 3;
                                    }
                                    bVar = new b(i4, i7, i6);
                                }
                            } else {
                                String str4 = (String) new N(j0VarL).next();
                                int iHashCode4 = str4.hashCode();
                                if (iHashCode4 != 3005871) {
                                    int i8 = (iHashCode4 == 3387192 && str4.equals(MeasurementUnit.NONE)) ? 0 : -1;
                                    bVar = new b(i8, 0, i6);
                                } else {
                                    str4.equals("auto");
                                }
                                bVar = new b(i8, 0, i6);
                            }
                        }
                    }
                    gVarD.f4519r = bVar;
                    break;
                case 14:
                    String strR6 = k2.a.R(attributeValue);
                    strR6.getClass();
                    if (strR6.equals("before")) {
                        gVarD = d(gVarD);
                        gVarD.n = 1;
                    } else if (strR6.equals("after")) {
                        gVarD = d(gVarD);
                        gVarD.n = 2;
                    }
                    break;
                case SentryLockReason.ANY /* 15 */:
                    gVarD = d(gVarD);
                    try {
                        gVarD.d = AbstractC0130e.a(attributeValue, false);
                        gVarD.f4508e = true;
                    } catch (IllegalArgumentException unused3) {
                        A2.j.t("Failed parsing background value: ", attributeValue, "TtmlParser");
                    }
                    break;
                case 16:
                    gVarD = d(gVarD);
                    String strR7 = k2.a.R(attributeValue);
                    strR7.getClass();
                    switch (strR7) {
                        case "center":
                            alignment = Layout.Alignment.ALIGN_CENTER;
                            break;
                        case "end":
                        case "right":
                            alignment = Layout.Alignment.ALIGN_OPPOSITE;
                            break;
                        case "left":
                        case "start":
                            alignment = Layout.Alignment.ALIGN_NORMAL;
                            break;
                    }
                    gVarD.f4517p = alignment;
                    break;
            }
        }
        return gVarD;
    }

    public static long l(String str, d dVar) throws f {
        double d;
        double d5;
        Matcher matcher = f4489l.matcher(str);
        if (matcher.matches()) {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            double d6 = Long.parseLong(strGroup) * 3600;
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            double d7 = d6 + (Long.parseLong(strGroup2) * 60);
            String strGroup3 = matcher.group(3);
            strGroup3.getClass();
            double d8 = d7 + Long.parseLong(strGroup3);
            String strGroup4 = matcher.group(4);
            double d9 = d8 + (strGroup4 != null ? Double.parseDouble(strGroup4) : 0.0d);
            String strGroup5 = matcher.group(5);
            double d10 = d9 + (strGroup5 != null ? Long.parseLong(strGroup5) / dVar.f4486a : 0.0d);
            String strGroup6 = matcher.group(6);
            return (long) ((d10 + (strGroup6 != null ? (Long.parseLong(strGroup6) / ((double) dVar.f4487b)) / ((double) dVar.f4486a) : 0.0d)) * 1000000.0d);
        }
        Matcher matcher2 = f4490m.matcher(str);
        if (!matcher2.matches()) {
            throw new f(A2.j.k("Malformed time expression: ", str));
        }
        String strGroup7 = matcher2.group(1);
        strGroup7.getClass();
        double d11 = Double.parseDouble(strGroup7);
        String strGroup8 = matcher2.group(2);
        strGroup8.getClass();
        switch (strGroup8) {
            case "f":
                d = dVar.f4486a;
                d11 /= d;
                return (long) (d11 * 1000000.0d);
            case "h":
                d5 = 3600.0d;
                break;
            case "m":
                d5 = 60.0d;
                break;
            case "t":
                d = dVar.f4488c;
                d11 /= d;
                return (long) (d11 * 1000000.0d);
            case "ms":
                d = 1000.0d;
                d11 /= d;
                return (long) (d11 * 1000000.0d);
            default:
                return (long) (d11 * 1000000.0d);
        }
        d11 *= d5;
        return (long) (d11 * 1000000.0d);
    }

    public static C0013n m(XmlPullParser xmlPullParser) {
        String strH = AbstractC0126a.h(xmlPullParser, "extent");
        if (strH == null) {
            return null;
        }
        Matcher matcher = f4493q.matcher(strH);
        if (!matcher.matches()) {
            AbstractC0126a.s("TtmlParser", "Ignoring non-pixel tts extent: ".concat(strH));
            return null;
        }
        try {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            int i4 = Integer.parseInt(strGroup);
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            return new C0013n(i4, Integer.parseInt(strGroup2), 5);
        } catch (NumberFormatException unused) {
            AbstractC0126a.s("TtmlParser", "Ignoring malformed tts extent: ".concat(strH));
            return null;
        }
    }

    @Override // W0.l
    public final void a(byte[] bArr, int i4, int i5, k kVar, InterfaceC0132g interfaceC0132g) {
        i.K(b(bArr, i4, i5), kVar, interfaceC0132g);
    }

    @Override // W0.l
    public final d b(byte[] bArr, int i4, int i5) {
        try {
            XmlPullParser xmlPullParserNewPullParser = this.f4496k.newPullParser();
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            map2.put("", new f("", -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE));
            C0013n c0013nM = null;
            xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(bArr, i4, i5), null);
            ArrayDeque arrayDeque = new ArrayDeque();
            d dVarH = f4495s;
            int i6 = 0;
            int iF = 15;
            b bVar = null;
            for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.getEventType()) {
                c cVar = (c) arrayDeque.peek();
                if (i6 == 0) {
                    String name = xmlPullParserNewPullParser.getName();
                    if (eventType == 2) {
                        if ("tt".equals(name)) {
                            dVarH = h(xmlPullParserNewPullParser);
                            iF = f(xmlPullParserNewPullParser);
                            c0013nM = m(xmlPullParserNewPullParser);
                        }
                        d dVar = dVarH;
                        C0013n c0013n = c0013nM;
                        int i7 = iF;
                        if (e(name)) {
                            if ("head".equals(name)) {
                                i(xmlPullParserNewPullParser, map, i7, c0013n, map2, map3);
                            } else {
                                try {
                                    c cVarJ = j(xmlPullParserNewPullParser, cVar, map2, dVar);
                                    arrayDeque.push(cVarJ);
                                    if (cVar != null) {
                                        if (cVar.f4485m == null) {
                                            cVar.f4485m = new ArrayList();
                                        }
                                        cVar.f4485m.add(cVarJ);
                                    }
                                } catch (f e5) {
                                    AbstractC0126a.t("TtmlParser", "Suppressing parser error", e5);
                                    i6++;
                                }
                            }
                            iF = i7;
                            c0013nM = c0013n;
                            dVarH = dVar;
                        } else {
                            AbstractC0126a.j("TtmlParser", "Ignoring unsupported tag: " + xmlPullParserNewPullParser.getName());
                        }
                        i6++;
                        iF = i7;
                        c0013nM = c0013n;
                        dVarH = dVar;
                    } else if (eventType == 4) {
                        cVar.getClass();
                        c cVarA = c.a(xmlPullParserNewPullParser.getText());
                        if (cVar.f4485m == null) {
                            cVar.f4485m = new ArrayList();
                        }
                        cVar.f4485m.add(cVarA);
                    } else if (eventType == 3) {
                        if (xmlPullParserNewPullParser.getName().equals("tt")) {
                            c cVar2 = (c) arrayDeque.peek();
                            cVar2.getClass();
                            bVar = new b(cVar2, map, map2, map3);
                        }
                        arrayDeque.pop();
                    }
                } else if (eventType == 2) {
                    i6++;
                } else if (eventType == 3) {
                    i6--;
                }
                xmlPullParserNewPullParser.next();
            }
            bVar.getClass();
            return bVar;
        } catch (IOException e6) {
            throw new IllegalStateException("Unexpected error when reading input.", e6);
        } catch (XmlPullParserException e7) {
            throw new IllegalStateException("Unable to decode source", e7);
        }
    }

    @Override // W0.l
    public final int c() {
        return 1;
    }
}

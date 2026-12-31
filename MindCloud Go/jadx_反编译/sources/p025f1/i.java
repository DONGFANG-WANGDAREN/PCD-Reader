package p025f1;

import W.e;
import W.f;
import W.h;
import X.AbstractC0126a;
import X.G;
import X.s;
import android.graphics.Color;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import io.sentry.rrweb.RRWebVideoEvent;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import k2.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f5349a = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)((?:.|\\f)*+)?$");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Pattern f5350b = Pattern.compile("(\\S+?):(\\S+)");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Map f5351c;
    public static final Map d;

    static {
        HashMap map = new HashMap();
        map.put("white", Integer.valueOf(Color.rgb(255, 255, 255)));
        map.put("lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        map.put("cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        map.put("red", Integer.valueOf(Color.rgb(255, 0, 0)));
        map.put("yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        map.put("magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        map.put("blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        map.put("black", Integer.valueOf(Color.rgb(0, 0, 0)));
        f5351c = Collections.unmodifiableMap(map);
        HashMap map2 = new HashMap();
        map2.put("bg_white", Integer.valueOf(Color.rgb(255, 255, 255)));
        map2.put("bg_lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        map2.put("bg_cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        map2.put("bg_red", Integer.valueOf(Color.rgb(255, 0, 0)));
        map2.put("bg_yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        map2.put("bg_magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        map2.put("bg_blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        map2.put("bg_black", Integer.valueOf(Color.rgb(0, 0, 0)));
        d = Collections.unmodifiableMap(map2);
    }

    public static void a(String str, f fVar, List list, SpannableStringBuilder spannableStringBuilder, List list2) {
        int i4;
        int i5;
        int i6;
        int i7 = fVar.f5336b;
        int length = spannableStringBuilder.length();
        String str2 = fVar.f5335a;
        str2.getClass();
        int i8 = -1;
        switch (str2) {
            case "":
            case "lang":
                break;
            case "b":
                spannableStringBuilder.setSpan(new StyleSpan(1), i7, length, 33);
                break;
            case "c":
                for (String str3 : fVar.d) {
                    Map map = f5351c;
                    if (map.containsKey(str3)) {
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(((Integer) map.get(str3)).intValue()), i7, length, 33);
                    } else {
                        Map map2 = d;
                        if (map2.containsKey(str3)) {
                            spannableStringBuilder.setSpan(new BackgroundColorSpan(((Integer) map2.get(str3)).intValue()), i7, length, 33);
                        }
                    }
                }
                break;
            case "i":
                spannableStringBuilder.setSpan(new StyleSpan(2), i7, length, 33);
                break;
            case "u":
                spannableStringBuilder.setSpan(new UnderlineSpan(), i7, length, 33);
                break;
            case "v":
                spannableStringBuilder.setSpan(new h(fVar.f5337c), i7, length, 33);
                break;
            case "ruby":
                int iC = c(list2, str, fVar);
                ArrayList arrayList = new ArrayList(list.size());
                arrayList.addAll(list);
                Collections.sort(arrayList, e.f5332c);
                int i9 = fVar.f5336b;
                int i10 = 0;
                int length2 = 0;
                while (i10 < arrayList.size()) {
                    if ("rt".equals(((e) arrayList.get(i10)).f5333a.f5335a)) {
                        e eVar = (e) arrayList.get(i10);
                        int iC2 = c(list2, str, eVar.f5333a);
                        if (iC2 == i8) {
                            iC2 = iC != i8 ? iC : 1;
                        }
                        int i11 = eVar.f5333a.f5336b - length2;
                        int i12 = eVar.f5334b - length2;
                        CharSequence charSequenceSubSequence = spannableStringBuilder.subSequence(i11, i12);
                        spannableStringBuilder.delete(i11, i12);
                        spannableStringBuilder.setSpan(new f(charSequenceSubSequence.toString(), iC2), i9, i11, 33);
                        length2 = charSequenceSubSequence.length() + length2;
                        i9 = i11;
                    }
                    i10++;
                    i8 = -1;
                }
                break;
            default:
                return;
        }
        ArrayList arrayListB = b(list2, str, fVar);
        for (int i13 = 0; i13 < arrayListB.size(); i13++) {
            c cVar = ((g) arrayListB.get(i13)).f5339l;
            int i14 = cVar.f5324l;
            if (i14 == -1 && cVar.f5325m == -1) {
                i4 = -1;
            } else {
                i4 = (cVar.f5325m == 1 ? (char) 2 : (char) 0) | (i14 == 1 ? (char) 1 : (char) 0);
            }
            if (i4 != -1) {
                int i15 = cVar.f5324l;
                if (i15 == -1 && cVar.f5325m == -1) {
                    i6 = -1;
                    i5 = 1;
                } else {
                    i5 = 1;
                    i6 = (i15 == 1 ? 1 : 0) | (cVar.f5325m == 1 ? 2 : 0);
                }
                a.a(spannableStringBuilder, new StyleSpan(i6), i7, length);
            } else {
                i5 = 1;
            }
            if (cVar.f5322j == i5) {
                spannableStringBuilder.setSpan(new StrikethroughSpan(), i7, length, 33);
            }
            if (cVar.f5323k == i5) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i7, length, 33);
            }
            if (cVar.g) {
                if (!cVar.g) {
                    throw new IllegalStateException("Font color not defined");
                }
                a.a(spannableStringBuilder, new ForegroundColorSpan(cVar.f5319f), i7, length);
            }
            if (cVar.f5321i) {
                if (!cVar.f5321i) {
                    throw new IllegalStateException("Background color not defined.");
                }
                a.a(spannableStringBuilder, new BackgroundColorSpan(cVar.f5320h), i7, length);
            }
            if (cVar.f5318e != null) {
                a.a(spannableStringBuilder, new TypefaceSpan(cVar.f5318e), i7, length);
            }
            int i16 = cVar.n;
            if (i16 == 1) {
                a.a(spannableStringBuilder, new AbsoluteSizeSpan((int) cVar.f5326o, true), i7, length);
            } else if (i16 == 2) {
                a.a(spannableStringBuilder, new RelativeSizeSpan(cVar.f5326o), i7, length);
            } else if (i16 == 3) {
                a.a(spannableStringBuilder, new RelativeSizeSpan(cVar.f5326o / 100.0f), i7, length);
            }
            if (cVar.f5328q) {
                spannableStringBuilder.setSpan(new e(), i7, length, 33);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v5, types: [int] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    public static ArrayList b(List list, String str, f fVar) {
        ?? size;
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < list.size(); i4++) {
            c cVar = (c) list.get(i4);
            String str2 = fVar.f5335a;
            Set set = fVar.d;
            String str3 = fVar.f5337c;
            if (cVar.f5315a.isEmpty() && cVar.f5316b.isEmpty() && cVar.f5317c.isEmpty() && cVar.d.isEmpty()) {
                size = TextUtils.isEmpty(str2);
            } else {
                int iA = c.a(c.a(c.a(0, 1073741824, cVar.f5315a, str), 2, cVar.f5316b, str2), 4, cVar.d, str3);
                size = (iA == -1 || !set.containsAll(cVar.f5317c)) ? 0 : iA + (cVar.f5317c.size() * 4);
            }
            if (size > 0) {
                arrayList.add(new g(size, cVar));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public static int c(List list, String str, f fVar) {
        ArrayList arrayListB = b(list, str, fVar);
        for (int i4 = 0; i4 < arrayListB.size(); i4++) {
            int i5 = ((g) arrayListB.get(i4)).f5339l.f5327p;
            if (i5 != -1) {
                return i5;
            }
        }
        return -1;
    }

    public static d d(String str, Matcher matcher, s sVar, ArrayList arrayList) {
        h hVar = new h();
        try {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            hVar.f5340a = k.c(strGroup);
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            hVar.f5341b = k.c(strGroup2);
            String strGroup3 = matcher.group(3);
            strGroup3.getClass();
            e(strGroup3, hVar);
            StringBuilder sb = new StringBuilder();
            sVar.getClass();
            String strN = sVar.n(StandardCharsets.UTF_8);
            while (!TextUtils.isEmpty(strN)) {
                if (sb.length() > 0) {
                    sb.append("\n");
                }
                sb.append(strN.trim());
                strN = sVar.n(StandardCharsets.UTF_8);
            }
            hVar.f5342c = f(str, sb.toString(), arrayList);
            return new d(hVar.a().a(), hVar.f5340a, hVar.f5341b);
        } catch (IllegalArgumentException unused) {
            AbstractC0126a.s("WebvttCueParser", "Skipping cue with bad header: " + matcher.group());
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static void e(String str, h hVar) {
        int i4;
        int i5;
        int i6;
        Matcher matcher = f5350b.matcher(str);
        while (matcher.find()) {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            try {
                if ("line".equals(strGroup)) {
                    g(strGroup2, hVar);
                } else {
                    if ("align".equals(strGroup)) {
                        switch (strGroup2) {
                            case "center":
                            case "middle":
                                i4 = 2;
                                break;
                            case "end":
                                i4 = 3;
                                break;
                            case "left":
                                i4 = 4;
                                break;
                            case "right":
                                i4 = 5;
                                break;
                            case "start":
                                i4 = 1;
                                break;
                            default:
                                AbstractC0126a.s("WebvttCueParser", "Invalid alignment value: ".concat(strGroup2));
                                i4 = 2;
                                break;
                        }
                        hVar.d = i4;
                    } else if ("position".equals(strGroup)) {
                        int iIndexOf = strGroup2.indexOf(44);
                        if (iIndexOf != -1) {
                            String strSubstring = strGroup2.substring(iIndexOf + 1);
                            strSubstring.getClass();
                            switch (strSubstring) {
                                case "line-left":
                                case "start":
                                    i5 = 0;
                                    break;
                                case "center":
                                case "middle":
                                    i5 = 1;
                                    break;
                                case "line-right":
                                case "end":
                                    i5 = 2;
                                    break;
                                default:
                                    AbstractC0126a.s("WebvttCueParser", "Invalid anchor value: ".concat(strSubstring));
                                    i5 = Integer.MIN_VALUE;
                                    break;
                            }
                            hVar.f5346i = i5;
                            strGroup2 = strGroup2.substring(0, iIndexOf);
                        }
                        hVar.f5345h = k.b(strGroup2);
                    } else if (RRWebVideoEvent.JsonKeys.SIZE.equals(strGroup)) {
                        hVar.f5347j = k.b(strGroup2);
                    } else if ("vertical".equals(strGroup)) {
                        if (strGroup2.equals("lr")) {
                            i6 = 2;
                        } else if (strGroup2.equals("rl")) {
                            i6 = 1;
                        } else {
                            AbstractC0126a.s("WebvttCueParser", "Invalid 'vertical' value: ".concat(strGroup2));
                            i6 = Integer.MIN_VALUE;
                        }
                        hVar.f5348k = i6;
                    } else {
                        AbstractC0126a.s("WebvttCueParser", "Unknown cue setting " + strGroup + ":" + strGroup2);
                    }
                }
            } catch (NumberFormatException unused) {
                AbstractC0126a.s("WebvttCueParser", "Skipping bad cue setting: " + matcher.group());
            }
        }
    }

    public static SpannedString f(String str, String str2, List list) {
        char c5;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList = new ArrayList();
        int i4 = 0;
        while (true) {
            String strTrim = "";
            if (i4 >= str2.length()) {
                while (!arrayDeque.isEmpty()) {
                    a(str, (f) arrayDeque.pop(), arrayList, spannableStringBuilder, list);
                }
                a(str, new f("", 0, "", Collections.EMPTY_SET), Collections.EMPTY_LIST, spannableStringBuilder, list);
                return SpannedString.valueOf(spannableStringBuilder);
            }
            char cCharAt = str2.charAt(i4);
            if (cCharAt == '&') {
                i4++;
                int iIndexOf = str2.indexOf(59, i4);
                int iIndexOf2 = str2.indexOf(32, i4);
                if (iIndexOf == -1) {
                    iIndexOf = iIndexOf2;
                } else if (iIndexOf2 != -1) {
                    iIndexOf = Math.min(iIndexOf, iIndexOf2);
                }
                if (iIndexOf != -1) {
                    String strSubstring = str2.substring(i4, iIndexOf);
                    strSubstring.getClass();
                    switch (strSubstring) {
                        case "gt":
                            spannableStringBuilder.append('>');
                            break;
                        case "lt":
                            spannableStringBuilder.append('<');
                            break;
                        case "amp":
                            spannableStringBuilder.append('&');
                            break;
                        case "nbsp":
                            spannableStringBuilder.append(' ');
                            break;
                        default:
                            AbstractC0126a.s("WebvttCueParser", "ignoring unsupported entity: '&" + strSubstring + ";'");
                            break;
                    }
                    if (iIndexOf == iIndexOf2) {
                        spannableStringBuilder.append((CharSequence) " ");
                    }
                    i4 = iIndexOf + 1;
                } else {
                    spannableStringBuilder.append(cCharAt);
                }
            } else if (cCharAt != '<') {
                spannableStringBuilder.append(cCharAt);
                i4++;
            } else {
                int length = i4 + 1;
                if (length < str2.length()) {
                    boolean z4 = str2.charAt(length) == '/';
                    int iIndexOf3 = str2.indexOf(62, length);
                    length = iIndexOf3 == -1 ? str2.length() : iIndexOf3 + 1;
                    int i5 = length - 2;
                    boolean z5 = str2.charAt(i5) == '/';
                    int i6 = i4 + (z4 ? 2 : 1);
                    if (!z5) {
                        i5 = length - 1;
                    }
                    String strSubstring2 = str2.substring(i6, i5);
                    if (!strSubstring2.trim().isEmpty()) {
                        String strTrim2 = strSubstring2.trim();
                        p000a.a.i(!strTrim2.isEmpty());
                        String str3 = G.f2730a;
                        String str4 = strTrim2.split("[ \\.]", 2)[0];
                        str4.getClass();
                        switch (str4) {
                            case "b":
                            case "c":
                            case "i":
                            case "u":
                            case "v":
                            case "rt":
                            case "lang":
                            case "ruby":
                                if (!z4) {
                                    if (!z5) {
                                        int length2 = spannableStringBuilder.length();
                                        String strTrim3 = strSubstring2.trim();
                                        p000a.a.i(!strTrim3.isEmpty());
                                        int iIndexOf4 = strTrim3.indexOf(" ");
                                        if (iIndexOf4 == -1) {
                                            c5 = 0;
                                        } else {
                                            strTrim = strTrim3.substring(iIndexOf4).trim();
                                            c5 = 0;
                                            strTrim3 = strTrim3.substring(0, iIndexOf4);
                                        }
                                        String[] strArrSplit = strTrim3.split("\\.", -1);
                                        String str5 = strArrSplit[c5];
                                        HashSet hashSet = new HashSet();
                                        for (int i7 = 1; i7 < strArrSplit.length; i7++) {
                                            hashSet.add(strArrSplit[i7]);
                                        }
                                        arrayDeque.push(new f(str5, length2, strTrim, hashSet));
                                    }
                                    break;
                                } else {
                                    while (!arrayDeque.isEmpty()) {
                                        f fVar = (f) arrayDeque.pop();
                                        a(str, fVar, arrayList, spannableStringBuilder, list);
                                        if (arrayDeque.isEmpty()) {
                                            arrayList.clear();
                                        } else {
                                            arrayList.add(new e(fVar, spannableStringBuilder.length()));
                                        }
                                        if (fVar.f5335a.equals(str4)) {
                                            break;
                                        }
                                    }
                                    break;
                                }
                                break;
                        }
                    }
                }
                i4 = length;
            }
        }
    }

    public static void g(String str, h hVar) {
        int iIndexOf = str.indexOf(44);
        if (iIndexOf != -1) {
            String strSubstring = str.substring(iIndexOf + 1);
            strSubstring.getClass();
            int i4 = 2;
            switch (strSubstring) {
                case "center":
                case "middle":
                    i4 = 1;
                    break;
                case "end":
                    break;
                case "start":
                    i4 = 0;
                    break;
                default:
                    AbstractC0126a.s("WebvttCueParser", "Invalid anchor value: ".concat(strSubstring));
                    i4 = Integer.MIN_VALUE;
                    break;
            }
            hVar.g = i4;
            str = str.substring(0, iIndexOf);
        }
        if (str.endsWith("%")) {
            hVar.f5343e = k.b(str);
            hVar.f5344f = 0;
        } else {
            hVar.f5343e = Integer.parseInt(str);
            hVar.f5344f = 1;
        }
    }
}

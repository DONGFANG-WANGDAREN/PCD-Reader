package p012c1;

import V.i;
import W.a;
import W.e;
import W.f;
import W.g;
import X.AbstractC0126a;
import X.G;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.Pair;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4476b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f4477c;
    public final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f4478e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f4479f;
    public final String[] g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f4480h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f4481i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final c f4482j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HashMap f4483k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final HashMap f4484l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ArrayList f4485m;

    public c(String str, String str2, long j4, long j5, g gVar, String[] strArr, String str3, String str4, c cVar) {
        this.f4475a = str;
        this.f4476b = str2;
        this.f4481i = str4;
        this.f4479f = gVar;
        this.g = strArr;
        this.f4477c = str2 != null;
        this.d = j4;
        this.f4478e = j5;
        str3.getClass();
        this.f4480h = str3;
        this.f4482j = cVar;
        this.f4483k = new HashMap();
        this.f4484l = new HashMap();
    }

    public static c a(String str) {
        return new c(null, str.replaceAll("\r\n", "\n").replaceAll(" *\n *", "\n").replaceAll("\n", " ").replaceAll("[ \t\\x0B\f\r]+", " "), -9223372036854775807L, -9223372036854775807L, null, null, "", null, null);
    }

    public static SpannableStringBuilder e(String str, TreeMap treeMap) {
        if (!treeMap.containsKey(str)) {
            a aVar = new a();
            aVar.f2501a = new SpannableStringBuilder();
            aVar.f2502b = null;
            treeMap.put(str, aVar);
        }
        CharSequence charSequence = ((a) treeMap.get(str)).f2501a;
        charSequence.getClass();
        return (SpannableStringBuilder) charSequence;
    }

    public final c b(int i4) {
        ArrayList arrayList = this.f4485m;
        if (arrayList != null) {
            return (c) arrayList.get(i4);
        }
        throw new IndexOutOfBoundsException();
    }

    public final int c() {
        ArrayList arrayList = this.f4485m;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public final void d(TreeSet treeSet, boolean z4) {
        String str = this.f4475a;
        boolean zEquals = "p".equals(str);
        boolean zEquals2 = "div".equals(str);
        if (z4 || zEquals || (zEquals2 && this.f4481i != null)) {
            long j4 = this.d;
            if (j4 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j4));
            }
            long j5 = this.f4478e;
            if (j5 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j5));
            }
        }
        if (this.f4485m == null) {
            return;
        }
        for (int i4 = 0; i4 < this.f4485m.size(); i4++) {
            ((c) this.f4485m.get(i4)).d(treeSet, z4 || zEquals);
        }
    }

    public final boolean f(long j4) {
        long j5 = this.d;
        long j6 = this.f4478e;
        if (j5 == -9223372036854775807L && j6 == -9223372036854775807L) {
            return true;
        }
        if (j5 <= j4 && j6 == -9223372036854775807L) {
            return true;
        }
        if (j5 != -9223372036854775807L || j4 >= j6) {
            return j5 <= j4 && j4 < j6;
        }
        return true;
    }

    public final void g(long j4, String str, ArrayList arrayList) {
        String str2;
        String str3 = this.f4480h;
        if (!"".equals(str3)) {
            str = str3;
        }
        if (f(j4) && "div".equals(this.f4475a) && (str2 = this.f4481i) != null) {
            arrayList.add(new Pair(str, str2));
            return;
        }
        for (int i4 = 0; i4 < c(); i4++) {
            b(i4).g(j4, str, arrayList);
        }
    }

    /* JADX WARN: Code duplicated, block: B:143:0x020e  */
    /* JADX WARN: Code duplicated, block: B:146:0x021c  */
    /* JADX WARN: Code duplicated, block: B:148:0x021f  */
    /* JADX WARN: Code duplicated, block: B:150:0x0222  */
    /* JADX WARN: Code duplicated, block: B:151:0x0228  */
    /* JADX WARN: Code duplicated, block: B:153:0x023b  */
    /* JADX WARN: Code duplicated, block: B:165:0x026d  */
    /* JADX WARN: Code duplicated, block: B:168:0x0285  */
    /* JADX WARN: Code duplicated, block: B:169:0x0294  */
    /* JADX WARN: Code duplicated, block: B:172:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:174:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:177:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:180:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:193:0x02d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:0x02d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:47:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:48:0x00be  */
    public final void h(long j4, Map map, HashMap map2, String str, TreeMap treeMap) {
        Iterator it;
        int i4;
        c cVar;
        int i5;
        g gVarB;
        int i6;
        float f3;
        float f5;
        float f6;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        RelativeSizeSpan[] relativeSizeSpanArr;
        int length;
        float sizeChange;
        int i7;
        RelativeSizeSpan relativeSizeSpan;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        Map map3 = map;
        if (f(j4)) {
            String str2 = this.f4480h;
            String str3 = "".equals(str2) ? str : str2;
            Iterator it2 = this.f4484l.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                String str4 = (String) entry.getKey();
                HashMap map4 = this.f4483k;
                int iIntValue = map4.containsKey(str4) ? ((Integer) map4.get(str4)).intValue() : 0;
                int iIntValue2 = ((Integer) entry.getValue()).intValue();
                if (iIntValue != iIntValue2) {
                    a aVar = (a) treeMap.get(str4);
                    aVar.getClass();
                    f fVar = (f) map2.get(str3);
                    fVar.getClass();
                    int i13 = fVar.f4504j;
                    g gVarB2 = i.B(this.f4479f, this.g, map3);
                    SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) aVar.f2501a;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder();
                        aVar.f2501a = spannableStringBuilder;
                        aVar.f2502b = null;
                    }
                    if (gVarB2 != null) {
                        int i14 = gVarB2.f4510h;
                        int i15 = 1;
                        if (((i14 == -1 && gVarB2.f4511i == -1) ? -1 : (i14 == 1 ? (char) 1 : (char) 0) | (gVarB2.f4511i == 1 ? (char) 2 : (char) 0)) != -1) {
                            int i16 = gVarB2.f4510h;
                            if (i16 != -1) {
                                if (i16 == i15) {
                                    i10 = i15;
                                } else {
                                    i10 = 0;
                                }
                                if (gVarB2.f4511i == i15) {
                                    i11 = 2;
                                } else {
                                    i11 = 0;
                                }
                                i12 = i10 | i11;
                            } else if (gVarB2.f4511i == -1) {
                                i12 = -1;
                                i15 = 1;
                            } else {
                                i15 = 1;
                                if (i16 == i15) {
                                    i10 = i15;
                                } else {
                                    i10 = 0;
                                }
                                if (gVarB2.f4511i == i15) {
                                    i11 = 2;
                                } else {
                                    i11 = 0;
                                }
                                i12 = i10 | i11;
                            }
                            StyleSpan styleSpan = new StyleSpan(i12);
                            i4 = 33;
                            spannableStringBuilder.setSpan(styleSpan, iIntValue, iIntValue2, 33);
                        } else {
                            i4 = 33;
                        }
                        if (gVarB2.f4509f == i15) {
                            spannableStringBuilder.setSpan(new StrikethroughSpan(), iIntValue, iIntValue2, i4);
                        }
                        if (gVarB2.g == i15) {
                            spannableStringBuilder.setSpan(new UnderlineSpan(), iIntValue, iIntValue2, i4);
                        }
                        if (gVarB2.f4507c) {
                            if (!gVarB2.f4507c) {
                                throw new IllegalStateException("Font color has not been defined.");
                            }
                            k2.a.a(spannableStringBuilder, new ForegroundColorSpan(gVarB2.f4506b), iIntValue, iIntValue2);
                        }
                        if (gVarB2.f4508e) {
                            if (!gVarB2.f4508e) {
                                throw new IllegalStateException("Background color has not been defined.");
                            }
                            k2.a.a(spannableStringBuilder, new BackgroundColorSpan(gVarB2.d), iIntValue, iIntValue2);
                        }
                        if (gVarB2.f4505a != null) {
                            k2.a.a(spannableStringBuilder, new TypefaceSpan(gVarB2.f4505a), iIntValue, iIntValue2);
                        }
                        b bVar = gVarB2.f4519r;
                        if (bVar != null) {
                            int i17 = bVar.f4472a;
                            if (i17 == -1) {
                                i17 = (i13 == 2 || i13 == 1) ? 3 : 1;
                                i9 = 1;
                            } else {
                                i9 = bVar.f4473b;
                            }
                            int i18 = bVar.f4474c;
                            if (i18 == -2) {
                                i18 = 1;
                            }
                            k2.a.a(spannableStringBuilder, new g(i17, i9, i18), iIntValue, iIntValue2);
                        }
                        int i19 = gVarB2.f4515m;
                        if (i19 == 2) {
                            c cVar2 = this.f4482j;
                            while (true) {
                                if (cVar2 == null) {
                                    cVar2 = null;
                                    break;
                                }
                                g gVarB3 = i.B(cVar2.f4479f, cVar2.g, map3);
                                if (gVarB3 != null && gVarB3.f4515m == 1) {
                                    break;
                                } else {
                                    cVar2 = cVar2.f4482j;
                                }
                            }
                            if (cVar2 != null) {
                                ArrayDeque arrayDeque = new ArrayDeque();
                                arrayDeque.push(cVar2);
                                while (true) {
                                    if (arrayDeque.isEmpty()) {
                                        cVar = null;
                                        break;
                                    }
                                    c cVar3 = (c) arrayDeque.pop();
                                    g gVarB4 = i.B(cVar3.f4479f, cVar3.g, map3);
                                    if (gVarB4 != null && gVarB4.f4515m == 3) {
                                        cVar = cVar3;
                                        break;
                                    }
                                    for (int iC = cVar3.c() - 1; iC >= 0; iC--) {
                                        arrayDeque.push(cVar3.b(iC));
                                    }
                                }
                                if (cVar != null) {
                                    if (cVar.c() == 1) {
                                        i5 = 0;
                                        if (cVar.b(0).f4476b != null) {
                                            String str5 = cVar.b(0).f4476b;
                                            String str6 = G.f2730a;
                                            g gVarB5 = i.B(cVar.f4479f, cVar.g, map3);
                                            int i20 = gVarB5 != null ? gVarB5.n : -1;
                                            if (i20 == -1 && (gVarB = i.B(cVar2.f4479f, cVar2.g, map3)) != null) {
                                                i20 = gVarB.n;
                                            }
                                            spannableStringBuilder.setSpan(new f(str5, i20), iIntValue, iIntValue2, 33);
                                        }
                                    } else {
                                        i5 = 0;
                                    }
                                    AbstractC0126a.j("TtmlRenderUtil", "Skipping rubyText node without exactly one text child.");
                                }
                            }
                            if (gVarB2.f4518q == 1) {
                                k2.a.a(spannableStringBuilder, new e(), iIntValue, iIntValue2);
                            }
                            i6 = gVarB2.f4512j;
                            f3 = 100.0f;
                            if (i6 != 1) {
                                it = it2;
                                f5 = 100.0f;
                                k2.a.a(spannableStringBuilder, new AbsoluteSizeSpan((int) gVarB2.f4513k, true), iIntValue, iIntValue2);
                            } else if (i6 != 2) {
                                it = it2;
                                f5 = 100.0f;
                                k2.a.a(spannableStringBuilder, new RelativeSizeSpan(gVarB2.f4513k), iIntValue, iIntValue2);
                            } else if (i6 != 3) {
                                it = it2;
                                f5 = 100.0f;
                            } else {
                                float f7 = gVarB2.f4513k / 100.0f;
                                relativeSizeSpanArr = (RelativeSizeSpan[]) spannableStringBuilder.getSpans(iIntValue, iIntValue2, RelativeSizeSpan.class);
                                length = relativeSizeSpanArr.length;
                                int i21 = i5;
                                sizeChange = f7;
                                i7 = i21;
                                while (i7 < length) {
                                    float f8 = f3;
                                    relativeSizeSpan = relativeSizeSpanArr[i7];
                                    Iterator it3 = it2;
                                    if (spannableStringBuilder.getSpanStart(relativeSizeSpan) <= iIntValue && spannableStringBuilder.getSpanEnd(relativeSizeSpan) >= iIntValue2) {
                                        sizeChange = relativeSizeSpan.getSizeChange() * sizeChange;
                                    }
                                    if (spannableStringBuilder.getSpanStart(relativeSizeSpan) == iIntValue || spannableStringBuilder.getSpanEnd(relativeSizeSpan) != iIntValue2) {
                                        i8 = i7;
                                    } else {
                                        i8 = i7;
                                        if (spannableStringBuilder.getSpanFlags(relativeSizeSpan) == 33) {
                                            spannableStringBuilder.removeSpan(relativeSizeSpan);
                                        }
                                    }
                                    i7 = i8 + 1;
                                    f3 = f8;
                                    it2 = it3;
                                }
                                it = it2;
                                f5 = f3;
                                spannableStringBuilder.setSpan(new RelativeSizeSpan(sizeChange), iIntValue, iIntValue2, 33);
                            }
                            if ("p".equals(this.f4475a)) {
                                f6 = gVarB2.f4520s;
                                if (f6 != Float.MAX_VALUE) {
                                    aVar.f2514q = (f6 * (-90.0f)) / f5;
                                }
                                alignment = gVarB2.f4516o;
                                if (alignment != null) {
                                    aVar.f2503c = alignment;
                                }
                                alignment2 = gVarB2.f4517p;
                                if (alignment2 != null) {
                                    aVar.d = alignment2;
                                }
                            }
                        } else if (i19 == 3 || i19 == 4) {
                            spannableStringBuilder.setSpan(new a(), iIntValue, iIntValue2, 33);
                        }
                        i5 = 0;
                        if (gVarB2.f4518q == 1) {
                            k2.a.a(spannableStringBuilder, new e(), iIntValue, iIntValue2);
                        }
                        i6 = gVarB2.f4512j;
                        f3 = 100.0f;
                        if (i6 != 1) {
                            it = it2;
                            f5 = 100.0f;
                            k2.a.a(spannableStringBuilder, new AbsoluteSizeSpan((int) gVarB2.f4513k, true), iIntValue, iIntValue2);
                        } else if (i6 != 2) {
                            it = it2;
                            f5 = 100.0f;
                            k2.a.a(spannableStringBuilder, new RelativeSizeSpan(gVarB2.f4513k), iIntValue, iIntValue2);
                        } else if (i6 != 3) {
                            it = it2;
                            f5 = 100.0f;
                        } else {
                            float f9 = gVarB2.f4513k / 100.0f;
                            relativeSizeSpanArr = (RelativeSizeSpan[]) spannableStringBuilder.getSpans(iIntValue, iIntValue2, RelativeSizeSpan.class);
                            length = relativeSizeSpanArr.length;
                            int i22 = i5;
                            sizeChange = f9;
                            i7 = i22;
                            while (i7 < length) {
                                float f10 = f3;
                                relativeSizeSpan = relativeSizeSpanArr[i7];
                                Iterator it4 = it2;
                                if (spannableStringBuilder.getSpanStart(relativeSizeSpan) <= iIntValue) {
                                    sizeChange = relativeSizeSpan.getSizeChange() * sizeChange;
                                }
                                if (spannableStringBuilder.getSpanStart(relativeSizeSpan) == iIntValue) {
                                    i8 = i7;
                                } else {
                                    i8 = i7;
                                }
                                i7 = i8 + 1;
                                f3 = f10;
                                it2 = it4;
                            }
                            it = it2;
                            f5 = f3;
                            spannableStringBuilder.setSpan(new RelativeSizeSpan(sizeChange), iIntValue, iIntValue2, 33);
                        }
                        if ("p".equals(this.f4475a)) {
                            f6 = gVarB2.f4520s;
                            if (f6 != Float.MAX_VALUE) {
                                aVar.f2514q = (f6 * (-90.0f)) / f5;
                            }
                            alignment = gVarB2.f4516o;
                            if (alignment != null) {
                                aVar.f2503c = alignment;
                            }
                            alignment2 = gVarB2.f4517p;
                            if (alignment2 != null) {
                                aVar.d = alignment2;
                            }
                        }
                    }
                    it2 = it;
                }
                it = it2;
                it2 = it;
            }
            int i23 = 0;
            while (i23 < c()) {
                b(i23).h(j4, map3, map2, str3, treeMap);
                i23++;
                map3 = map;
            }
        }
    }

    public final void i(long j4, boolean z4, String str, TreeMap treeMap) {
        HashMap map = this.f4483k;
        map.clear();
        HashMap map2 = this.f4484l;
        map2.clear();
        String str2 = this.f4475a;
        if ("metadata".equals(str2)) {
            return;
        }
        String str3 = this.f4480h;
        String str4 = "".equals(str3) ? str : str3;
        if (this.f4477c && z4) {
            SpannableStringBuilder spannableStringBuilderE = e(str4, treeMap);
            String str5 = this.f4476b;
            str5.getClass();
            spannableStringBuilderE.append((CharSequence) str5);
            return;
        }
        if ("br".equals(str2) && z4) {
            e(str4, treeMap).append('\n');
            return;
        }
        if (f(j4)) {
            for (Map.Entry entry : treeMap.entrySet()) {
                String str6 = (String) entry.getKey();
                CharSequence charSequence = ((a) entry.getValue()).f2501a;
                charSequence.getClass();
                map.put(str6, Integer.valueOf(charSequence.length()));
            }
            boolean zEquals = "p".equals(str2);
            for (int i4 = 0; i4 < c(); i4++) {
                b(i4).i(j4, z4 || zEquals, str4, treeMap);
            }
            if (zEquals) {
                SpannableStringBuilder spannableStringBuilderE2 = e(str4, treeMap);
                int length = spannableStringBuilderE2.length() - 1;
                while (length >= 0 && spannableStringBuilderE2.charAt(length) == ' ') {
                    length--;
                }
                if (length >= 0 && spannableStringBuilderE2.charAt(length) != '\n') {
                    spannableStringBuilderE2.append('\n');
                }
            }
            for (Map.Entry entry2 : treeMap.entrySet()) {
                String str7 = (String) entry2.getKey();
                CharSequence charSequence2 = ((a) entry2.getValue()).f2501a;
                charSequence2.getClass();
                map2.put(str7, Integer.valueOf(charSequence2.length()));
            }
        }
    }
}

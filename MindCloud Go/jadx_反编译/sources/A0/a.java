package A0;

import M.j;
import T0.s;
import T0.x;
import U.C0089n;
import U.L;
import W.e;
import W.g;
import W.h;
import X.B;
import X.k;
import X.l;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import io.sentry.vendor.Base64;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import p006b0.C0175j;
import p006b0.E;
import p011c0.f;
import p087u2.d;
import p104z0.o;
import p104z0.r;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements r, d, k, l {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f4k;

    public /* synthetic */ a(int i4) {
        this.f4k = i4;
    }

    @Override // X.l
    public void a(Object obj, C0089n c0089n) {
        ((L) obj).d();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x031c  */
    /* JADX WARN: Code duplicated, block: B:104:0x032a  */
    /* JADX WARN: Code duplicated, block: B:106:0x0332  */
    /* JADX WARN: Code duplicated, block: B:109:0x033e  */
    /* JADX WARN: Code duplicated, block: B:110:0x0341  */
    /* JADX WARN: Code duplicated, block: B:113:0x034b  */
    /* JADX WARN: Code duplicated, block: B:116:0x0359  */
    /* JADX WARN: Code duplicated, block: B:118:0x0360  */
    /* JADX WARN: Code duplicated, block: B:121:0x036a  */
    /* JADX WARN: Code duplicated, block: B:73:0x0296  */
    /* JADX WARN: Code duplicated, block: B:75:0x029e  */
    /* JADX WARN: Code duplicated, block: B:76:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:79:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:80:0x02be  */
    /* JADX WARN: Code duplicated, block: B:83:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:84:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:87:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:88:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:91:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:93:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:94:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:97:0x030b  */
    /* JADX WARN: Code duplicated, block: B:98:0x0312  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v32, types: [android.text.Spannable, android.text.SpannableString] */
    /* JADX WARN: Type inference failed for: r2v4 */
    @Override // p087u2.d
    public Object apply(Object obj) {
        ?? r17;
        Bitmap bitmapDecodeByteArray;
        String str;
        float f3;
        int i4;
        String str2;
        int i5;
        String str3;
        float f5;
        String str4;
        int i6;
        String str5;
        float f6;
        int i7;
        String str6;
        float f7;
        String str7;
        int i8;
        boolean z4;
        boolean z5;
        String str8;
        float f8;
        String str9;
        String str10;
        int i9 = 2;
        int i10 = 1;
        switch (this.f4k) {
            case j.DOUBLE_FIELD_NUMBER /* 7 */:
                return (x) obj;
            case 8:
            case 10:
            default:
                return new f((B) obj);
            case 9:
                U.r rVar = (U.r) obj;
                return rVar.f2276a + ": " + rVar.f2277b;
            case 11:
                return Integer.valueOf(((W.b) obj).f2545r);
            case 12:
                Bundle bundle = (Bundle) obj;
                ?? charSequence = bundle.getCharSequence(W.b.f2526s);
                if (charSequence != 0) {
                    ArrayList<Bundle> parcelableArrayList = bundle.getParcelableArrayList(W.b.f2527t);
                    if (parcelableArrayList != null) {
                        charSequence = SpannableString.valueOf(charSequence);
                        for (Bundle bundle2 : parcelableArrayList) {
                            int i11 = bundle2.getInt(W.d.f2548a);
                            int i12 = bundle2.getInt(W.d.f2549b);
                            int i13 = bundle2.getInt(W.d.f2550c);
                            int i14 = bundle2.getInt(W.d.d, -1);
                            Bundle bundle3 = bundle2.getBundle(W.d.f2551e);
                            if (i14 == i10) {
                                bundle3.getClass();
                                String string = bundle3.getString(W.f.f2552c);
                                string.getClass();
                                charSequence.setSpan(new W.f(string, bundle3.getInt(W.f.d)), i11, i12, i13);
                            } else if (i14 == i9) {
                                bundle3.getClass();
                                charSequence.setSpan(new g(bundle3.getInt(g.d), bundle3.getInt(g.f2555e), bundle3.getInt(g.f2556f)), i11, i12, i13);
                            } else if (i14 == 3) {
                                charSequence.setSpan(new e(), i11, i12, i13);
                            } else if (i14 == 4) {
                                bundle3.getClass();
                                String string2 = bundle3.getString(h.f2560b);
                                string2.getClass();
                                charSequence.setSpan(new h(string2), i11, i12, i13);
                            }
                            i9 = 2;
                            i10 = 1;
                        }
                    }
                } else {
                    charSequence = 0;
                }
                Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(W.b.u);
                Layout.Alignment alignment2 = alignment != null ? alignment : null;
                Layout.Alignment alignment3 = (Layout.Alignment) bundle.getSerializable(W.b.f2528v);
                Layout.Alignment alignment4 = alignment3 != null ? alignment3 : null;
                Bitmap bitmap = (Bitmap) bundle.getParcelable(W.b.f2529w);
                if (bitmap == null) {
                    byte[] byteArray = bundle.getByteArray(W.b.x);
                    if (byteArray != null) {
                        bitmapDecodeByteArray = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
                    } else {
                        r17 = charSequence;
                        bitmapDecodeByteArray = null;
                    }
                    str = W.b.y;
                    if (bundle.containsKey(str)) {
                        str10 = W.b.f2530z;
                        if (bundle.containsKey(str10)) {
                            f3 = bundle.getFloat(str);
                            i4 = bundle.getInt(str10);
                        } else {
                            f3 = -3.4028235E38f;
                            i4 = Integer.MIN_VALUE;
                        }
                    } else {
                        f3 = -3.4028235E38f;
                        i4 = Integer.MIN_VALUE;
                    }
                    str2 = W.b.f2515A;
                    if (bundle.containsKey(str2)) {
                        i5 = bundle.getInt(str2);
                    } else {
                        i5 = Integer.MIN_VALUE;
                    }
                    str3 = W.b.f2516B;
                    if (bundle.containsKey(str3)) {
                        f5 = bundle.getFloat(str3);
                    } else {
                        f5 = -3.4028235E38f;
                    }
                    str4 = W.b.f2517C;
                    if (bundle.containsKey(str4)) {
                        i6 = bundle.getInt(str4);
                    } else {
                        i6 = Integer.MIN_VALUE;
                    }
                    str5 = W.b.f2519E;
                    if (bundle.containsKey(str5)) {
                        str9 = W.b.f2518D;
                        if (bundle.containsKey(str9)) {
                            f6 = bundle.getFloat(str5);
                            i7 = bundle.getInt(str9);
                        } else {
                            f6 = -3.4028235E38f;
                            i7 = Integer.MIN_VALUE;
                        }
                    } else {
                        f6 = -3.4028235E38f;
                        i7 = Integer.MIN_VALUE;
                    }
                    str6 = W.b.f2520F;
                    if (bundle.containsKey(str6)) {
                        f7 = bundle.getFloat(str6);
                    } else {
                        f7 = -3.4028235E38f;
                    }
                    String str11 = W.b.f2521G;
                    float f9 = bundle.containsKey(str11) ? bundle.getFloat(str11) : -3.4028235E38f;
                    str7 = W.b.f2522H;
                    if (bundle.containsKey(str7)) {
                        i8 = bundle.getInt(str7);
                        z4 = true;
                    } else {
                        i8 = -16777216;
                        z4 = false;
                    }
                    int i15 = i8;
                    if (bundle.getBoolean(W.b.f2523I, false)) {
                        z5 = z4;
                    } else {
                        z5 = false;
                    }
                    String str12 = W.b.f2524J;
                    int i16 = bundle.containsKey(str12) ? bundle.getInt(str12) : Integer.MIN_VALUE;
                    str8 = W.b.f2525K;
                    if (bundle.containsKey(str8)) {
                        f8 = bundle.getFloat(str8);
                    } else {
                        f8 = 0.0f;
                    }
                    float f10 = f8;
                    String str13 = W.b.L;
                    return new W.b(r17, alignment2, alignment4, bitmapDecodeByteArray, f3, i4, i5, f5, i6, i7, f6, f7, f9, z5, i15, i16, f10, bundle.containsKey(str13) ? bundle.getInt(str13) : 0);
                }
                bitmapDecodeByteArray = bitmap;
                r17 = 0;
                str = W.b.y;
                if (bundle.containsKey(str)) {
                    str10 = W.b.f2530z;
                    if (bundle.containsKey(str10)) {
                        f3 = bundle.getFloat(str);
                        i4 = bundle.getInt(str10);
                    } else {
                        f3 = -3.4028235E38f;
                        i4 = Integer.MIN_VALUE;
                    }
                } else {
                    f3 = -3.4028235E38f;
                    i4 = Integer.MIN_VALUE;
                }
                str2 = W.b.f2515A;
                if (bundle.containsKey(str2)) {
                    i5 = bundle.getInt(str2);
                } else {
                    i5 = Integer.MIN_VALUE;
                }
                str3 = W.b.f2516B;
                if (bundle.containsKey(str3)) {
                    f5 = bundle.getFloat(str3);
                } else {
                    f5 = -3.4028235E38f;
                }
                str4 = W.b.f2517C;
                if (bundle.containsKey(str4)) {
                    i6 = bundle.getInt(str4);
                } else {
                    i6 = Integer.MIN_VALUE;
                }
                str5 = W.b.f2519E;
                if (bundle.containsKey(str5)) {
                    str9 = W.b.f2518D;
                    if (bundle.containsKey(str9)) {
                        f6 = bundle.getFloat(str5);
                        i7 = bundle.getInt(str9);
                    } else {
                        f6 = -3.4028235E38f;
                        i7 = Integer.MIN_VALUE;
                    }
                } else {
                    f6 = -3.4028235E38f;
                    i7 = Integer.MIN_VALUE;
                }
                str6 = W.b.f2520F;
                if (bundle.containsKey(str6)) {
                    f7 = bundle.getFloat(str6);
                } else {
                    f7 = -3.4028235E38f;
                }
                String str14 = W.b.f2521G;
                float f11 = bundle.containsKey(str14) ? bundle.getFloat(str14) : -3.4028235E38f;
                str7 = W.b.f2522H;
                if (bundle.containsKey(str7)) {
                    i8 = bundle.getInt(str7);
                    z4 = true;
                } else {
                    i8 = -16777216;
                    z4 = false;
                }
                int i17 = i8;
                if (bundle.getBoolean(W.b.f2523I, false)) {
                    z5 = false;
                } else {
                    z5 = z4;
                }
                String str15 = W.b.f2524J;
                int i18 = bundle.containsKey(str15) ? bundle.getInt(str15) : Integer.MIN_VALUE;
                str8 = W.b.f2525K;
                if (bundle.containsKey(str8)) {
                    f8 = bundle.getFloat(str8);
                } else {
                    f8 = 0.0f;
                }
                float f12 = f8;
                String str16 = W.b.L;
                return new W.b(r17, alignment2, alignment4, bitmapDecodeByteArray, f3, i4, i5, f5, i6, i7, f6, f7, f11, z5, i17, i18, f12, bundle.containsKey(str16) ? bundle.getInt(str16) : 0);
            case 13:
                W.b bVar = (W.b) obj;
                Bitmap bitmap2 = bVar.d;
                Bundle bundle4 = new Bundle();
                CharSequence charSequence2 = bVar.f2531a;
                if (charSequence2 != null) {
                    bundle4.putCharSequence(W.b.f2526s, charSequence2);
                    if (charSequence2 instanceof Spanned) {
                        Spanned spanned = (Spanned) charSequence2;
                        String str17 = W.d.f2548a;
                        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                        for (W.f fVar : (W.f[]) spanned.getSpans(0, spanned.length(), W.f.class)) {
                            fVar.getClass();
                            Bundle bundle5 = new Bundle();
                            bundle5.putString(W.f.f2552c, fVar.f2553a);
                            bundle5.putInt(W.f.d, fVar.f2554b);
                            arrayList.add(W.d.a(spanned, fVar, 1, bundle5));
                        }
                        for (g gVar : (g[]) spanned.getSpans(0, spanned.length(), g.class)) {
                            gVar.getClass();
                            Bundle bundle6 = new Bundle();
                            bundle6.putInt(g.d, gVar.f2557a);
                            bundle6.putInt(g.f2555e, gVar.f2558b);
                            bundle6.putInt(g.f2556f, gVar.f2559c);
                            arrayList.add(W.d.a(spanned, gVar, 2, bundle6));
                        }
                        for (e eVar : (e[]) spanned.getSpans(0, spanned.length(), e.class)) {
                            arrayList.add(W.d.a(spanned, eVar, 3, null));
                        }
                        for (h hVar : (h[]) spanned.getSpans(0, spanned.length(), h.class)) {
                            hVar.getClass();
                            Bundle bundle7 = new Bundle();
                            bundle7.putString(h.f2560b, hVar.f2561a);
                            arrayList.add(W.d.a(spanned, hVar, 4, bundle7));
                        }
                        if (!arrayList.isEmpty()) {
                            bundle4.putParcelableArrayList(W.b.f2527t, arrayList);
                        }
                    }
                }
                bundle4.putSerializable(W.b.u, bVar.f2532b);
                bundle4.putSerializable(W.b.f2528v, bVar.f2533c);
                bundle4.putFloat(W.b.y, bVar.f2534e);
                bundle4.putInt(W.b.f2530z, bVar.f2535f);
                bundle4.putInt(W.b.f2515A, bVar.g);
                bundle4.putFloat(W.b.f2516B, bVar.f2536h);
                bundle4.putInt(W.b.f2517C, bVar.f2537i);
                bundle4.putInt(W.b.f2518D, bVar.n);
                bundle4.putFloat(W.b.f2519E, bVar.f2542o);
                bundle4.putFloat(W.b.f2520F, bVar.f2538j);
                bundle4.putFloat(W.b.f2521G, bVar.f2539k);
                bundle4.putBoolean(W.b.f2523I, bVar.f2540l);
                bundle4.putInt(W.b.f2522H, bVar.f2541m);
                bundle4.putInt(W.b.f2524J, bVar.f2543p);
                bundle4.putFloat(W.b.f2525K, bVar.f2544q);
                bundle4.putInt(W.b.L, bVar.f2545r);
                if (bitmap2 != null) {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    p000a.a.u(bitmap2.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
                    bundle4.putByteArray(W.b.x, byteArrayOutputStream.toByteArray());
                }
                return bundle4;
            case 14:
                long j4 = ((W0.a) obj).f2563b;
                if (j4 == -9223372036854775807L) {
                    j4 = 0;
                }
                return Long.valueOf(j4);
        }
    }

    @Override // p104z0.r
    public o[] b() {
        switch (this.f4k) {
            case 0:
                return new o[]{new b()};
            case 3:
                return new o[]{new E0.d()};
            case 4:
                return new o[]{new F0.b()};
            case 8:
                return new o[]{new s(W0.j.f2583a, 16)};
            default:
                return new o[]{new U0.d()};
        }
    }

    @Override // X.k
    public void invoke(Object obj) {
        switch (this.f4k) {
            case 17:
                ((L) obj).r(new C0175j(2, new Q1.a("Player release timed out."), 1003));
                break;
            case 18:
            default:
                ((p011c0.l) obj).getClass();
                break;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                ((L) obj).getClass();
                break;
            case 20:
                ((p011c0.l) obj).getClass();
                break;
            case 21:
                ((p011c0.l) obj).getClass();
                break;
            case 22:
                ((p011c0.l) obj).getClass();
                break;
            case 23:
                ((p011c0.l) obj).getClass();
                break;
            case 24:
                ((p011c0.l) obj).getClass();
                break;
            case 25:
                ((p011c0.l) obj).getClass();
                break;
            case 26:
                ((p011c0.l) obj).getClass();
                break;
            case 27:
                ((p011c0.l) obj).getClass();
                break;
            case 28:
                ((p011c0.l) obj).getClass();
                break;
        }
    }

    public /* synthetic */ a(E e5) {
        this.f4k = 18;
    }
}

package Y0;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3087b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3088c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3089e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f3090f;

    public /* synthetic */ b(int i4, int i5, int i6, int i7, int i8, int i9) {
        this.f3086a = i4;
        this.f3087b = i5;
        this.f3088c = i6;
        this.d = i7;
        this.f3089e = i8;
        this.f3090f = i9;
    }

    public static b a(String str) {
        p000a.a.i(str.startsWith("Format:"));
        String[] strArrSplit = TextUtils.split(str.substring(7), ",");
        int i4 = -1;
        int i5 = -1;
        int i6 = -1;
        int i7 = -1;
        int i8 = -1;
        for (int i9 = 0; i9 < strArrSplit.length; i9++) {
            String strR = k2.a.R(strArrSplit[i9].trim());
            strR.getClass();
            switch (strR) {
                case "end":
                    i6 = i9;
                    break;
                case "text":
                    i8 = i9;
                    break;
                case "layer":
                    i4 = i9;
                    break;
                case "start":
                    i5 = i9;
                    break;
                case "style":
                    i7 = i9;
                    break;
            }
        }
        if (i5 == -1 || i6 == -1 || i8 == -1) {
            return null;
        }
        return new b(i4, i5, i6, i7, i8, strArrSplit.length);
    }
}

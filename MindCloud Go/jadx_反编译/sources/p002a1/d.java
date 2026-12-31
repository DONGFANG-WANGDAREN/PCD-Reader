package p002a1;

import M.j;
import X.AbstractC0126a;
import android.graphics.Color;
import p000a.a;
import p095w1.g;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3364b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f3365c;
    public final Integer d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f3366e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f3367f;
    public final boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f3368h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f3369i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f3370j;

    public d(String str, int i4, Integer num, Integer num2, float f3, boolean z4, boolean z5, boolean z6, boolean z7, int i5) {
        this.f3363a = str;
        this.f3364b = i4;
        this.f3365c = num;
        this.d = num2;
        this.f3366e = f3;
        this.f3367f = z4;
        this.g = z5;
        this.f3368h = z6;
        this.f3369i = z7;
        this.f3370j = i5;
    }

    public static int a(String str) {
        boolean z4;
        try {
            int i4 = Integer.parseInt(str.trim());
            switch (i4) {
                case 1:
                case 2:
                case 3:
                case 4:
                case j.STRING_FIELD_NUMBER /* 5 */:
                case j.STRING_SET_FIELD_NUMBER /* 6 */:
                case j.DOUBLE_FIELD_NUMBER /* 7 */:
                case 8:
                case 9:
                    z4 = true;
                    break;
                default:
                    z4 = false;
                    break;
            }
            if (z4) {
                return i4;
            }
        } catch (NumberFormatException unused) {
        }
        A2.j.t("Ignoring unknown alignment: ", str, "SsaStyle");
        return -1;
    }

    public static boolean b(String str) {
        try {
            int i4 = Integer.parseInt(str);
            return i4 == 1 || i4 == -1;
        } catch (NumberFormatException e5) {
            AbstractC0126a.t("SsaStyle", "Failed to parse boolean value: '" + str + "'", e5);
            return false;
        }
    }

    public static Integer c(String str) {
        try {
            long j4 = str.startsWith("&H") ? Long.parseLong(str.substring(2), 16) : Long.parseLong(str);
            a.i(j4 <= 4294967295L);
            return Integer.valueOf(Color.argb(g.c(((j4 >> 24) & 255) ^ 255), g.c(j4 & 255), g.c((j4 >> 8) & 255), g.c((j4 >> 16) & 255)));
        } catch (IllegalArgumentException e5) {
            AbstractC0126a.t("SsaStyle", "Failed to parse color expression: '" + str + "'", e5);
            return null;
        }
    }
}

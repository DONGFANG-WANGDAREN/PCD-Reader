package U;

import X.AbstractC0126a;
import android.text.TextUtils;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2118b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2119c;
    public final C0091p[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2120e;

    static {
        X.G.G(0);
        X.G.G(1);
    }

    public U(String str, C0091p... c0091pArr) {
        p000a.a.i(c0091pArr.length > 0);
        this.f2118b = str;
        this.d = c0091pArr;
        this.f2117a = c0091pArr.length;
        String str2 = c0091pArr[0].n;
        this.f2119c = TextUtils.isEmpty(str2) ? G.h(c0091pArr[0].f2265m) : G.h(str2);
        String str3 = c0091pArr[0].d;
        str3 = (str3 == null || str3.equals("und")) ? "" : str3;
        int i4 = c0091pArr[0].f2259f | 16384;
        for (int i5 = 1; i5 < c0091pArr.length; i5++) {
            String str4 = c0091pArr[i5].d;
            if (!str3.equals((str4 == null || str4.equals("und")) ? "" : str4)) {
                b(i5, "languages", c0091pArr[0].d, c0091pArr[i5].d);
                return;
            } else {
                if (i4 != (c0091pArr[i5].f2259f | 16384)) {
                    b(i5, "role flags", Integer.toBinaryString(c0091pArr[0].f2259f), Integer.toBinaryString(c0091pArr[i5].f2259f));
                    return;
                }
            }
        }
    }

    public static void b(int i4, String str, String str2, String str3) {
        AbstractC0126a.f("TrackGroup", "", new IllegalStateException("Different " + str + " combined in one TrackGroup: '" + str2 + "' (track 0) and '" + str3 + "' (track " + i4 + ")"));
    }

    public final int a(C0091p c0091p) {
        int i4 = 0;
        while (true) {
            C0091p[] c0091pArr = this.d;
            if (i4 >= c0091pArr.length) {
                return -1;
            }
            if (c0091p == c0091pArr[i4]) {
                return i4;
            }
            i4++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && U.class == obj.getClass()) {
            U u = (U) obj;
            if (this.f2118b.equals(u.f2118b) && Arrays.equals(this.d, u.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.f2120e == 0) {
            this.f2120e = Arrays.hashCode(this.d) + ((this.f2118b.hashCode() + 527) * 31);
        }
        return this.f2120e;
    }

    public final String toString() {
        return this.f2118b + ": " + Arrays.toString(this.d);
    }
}

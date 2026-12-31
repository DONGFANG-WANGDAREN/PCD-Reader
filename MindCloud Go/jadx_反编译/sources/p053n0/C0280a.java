package p053n0;

import A2.j;
import U.H;
import X.G;
import java.util.HashMap;
import java.util.Locale;
import p000a.a;
import p091v2.f0;

/* JADX INFO: renamed from: n0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0280a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7382b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f7383c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f7384e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f7385f = -1;
    public String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f7386h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f7387i;

    public C0280a(int i4, int i5, String str, String str2) {
        this.f7381a = str;
        this.f7382b = i4;
        this.f7383c = str2;
        this.d = i5;
    }

    public static String b(int i4, int i5, int i6, String str) {
        String str2 = G.f2730a;
        Locale locale = Locale.US;
        return i4 + " " + str + "/" + i5 + "/" + i6;
    }

    public final C0282c a() {
        String strB;
        C0281b c0281bA;
        HashMap map = this.f7384e;
        try {
            if (map.containsKey("rtpmap")) {
                String str = (String) map.get("rtpmap");
                String str2 = G.f2730a;
                c0281bA = C0281b.a(str);
            } else {
                int i4 = this.d;
                a.i(i4 < 96);
                if (i4 == 0) {
                    strB = b(0, 8000, 1, "PCMU");
                } else if (i4 == 8) {
                    strB = b(8, 8000, 1, "PCMA");
                } else if (i4 == 10) {
                    strB = b(10, 44100, 2, "L16");
                } else {
                    if (i4 != 11) {
                        throw new IllegalStateException(j.i(i4, "Unsupported static paylod type "));
                    }
                    strB = b(11, 44100, 1, "L16");
                }
                c0281bA = C0281b.a(strB);
            }
            return new C0282c(this, f0.a(map), c0281bA);
        } catch (H e5) {
            throw new IllegalStateException(e5);
        }
    }
}

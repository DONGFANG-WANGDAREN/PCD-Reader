package p053n0;

import U.H;
import X.G;
import java.util.regex.Pattern;
import p000a.a;

/* JADX INFO: renamed from: n0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0281b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7389b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7390c;
    public final int d;

    public C0281b(int i4, int i5, int i6, String str) {
        this.f7388a = i4;
        this.f7389b = str;
        this.f7390c = i5;
        this.d = i6;
    }

    public static C0281b a(String str) throws H {
        String str2 = G.f2730a;
        String[] strArrSplit = str.split(" ", 2);
        a.i(strArrSplit.length == 2);
        String str3 = strArrSplit[0];
        Pattern pattern = A.f7336a;
        try {
            int i4 = Integer.parseInt(str3);
            int i5 = -1;
            String[] strArrSplit2 = strArrSplit[1].trim().split("/", -1);
            a.i(strArrSplit2.length >= 2);
            String str4 = strArrSplit2[1];
            try {
                int i6 = Integer.parseInt(str4);
                if (strArrSplit2.length == 3) {
                    String str5 = strArrSplit2[2];
                    try {
                        i5 = Integer.parseInt(str5);
                    } catch (NumberFormatException e5) {
                        throw H.b(str5, e5);
                    }
                }
                return new C0281b(i4, i6, i5, strArrSplit2[0]);
            } catch (NumberFormatException e6) {
                throw H.b(str4, e6);
            }
        } catch (NumberFormatException e7) {
            throw H.b(str3, e7);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0281b.class == obj.getClass()) {
            C0281b c0281b = (C0281b) obj;
            if (this.f7388a == c0281b.f7388a && this.f7389b.equals(c0281b.f7389b) && this.f7390c == c0281b.f7390c && this.d == c0281b.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f7389b.hashCode() + ((217 + this.f7388a) * 31)) * 31) + this.f7390c) * 31) + this.d;
    }
}

package Y;

import U.E;
import X.G;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class b implements E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3016a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f3017b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3018c;
    public final int d;

    public b(String str, byte[] bArr, int i4, int i5) {
        byte b5;
        str.getClass();
        boolean z4 = false;
        switch (str) {
            case "com.android.capture.fps":
                if (i5 == 23 && bArr.length == 4) {
                    z4 = true;
                }
                p000a.a.i(z4);
                break;
            case "auxiliary.tracks.interleaved":
                if (i5 == 75 && bArr.length == 1 && ((b5 = bArr[0]) == 0 || b5 == 1)) {
                    z4 = true;
                }
                p000a.a.i(z4);
                break;
            case "auxiliary.tracks.length":
            case "auxiliary.tracks.offset":
                if (i5 == 78 && bArr.length == 8) {
                    z4 = true;
                }
                p000a.a.i(z4);
                break;
            case "auxiliary.tracks.map":
                p000a.a.i(i5 == 0);
                break;
        }
        this.f3016a = str;
        this.f3017b = bArr;
        this.f3018c = i4;
        this.d = i5;
    }

    public final ArrayList d() {
        p000a.a.t("Metadata is not an auxiliary tracks map", this.f3016a.equals("auxiliary.tracks.map"));
        byte[] bArr = this.f3017b;
        byte b5 = bArr[1];
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < b5; i4++) {
            arrayList.add(Integer.valueOf(bArr[i4 + 2]));
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b.class == obj.getClass()) {
            b bVar = (b) obj;
            if (this.f3016a.equals(bVar.f3016a) && Arrays.equals(this.f3017b, bVar.f3017b) && this.f3018c == bVar.f3018c && this.d == bVar.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.f3017b) + ((this.f3016a.hashCode() + 527) * 31)) * 31) + this.f3018c) * 31) + this.d;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00a8  */
    public final String toString() {
        String string;
        String str = this.f3016a;
        byte[] bArr = this.f3017b;
        int i4 = this.d;
        if (i4 != 0) {
            if (i4 == 1) {
                string = G.p(bArr);
            } else if (i4 == 23) {
                p000a.a.j(bArr.length >= 4, "array too small: %s < %s", bArr.length, 4);
                string = String.valueOf(Float.intBitsToFloat(p095w1.g.h(bArr[0], bArr[1], bArr[2], bArr[3])));
            } else if (i4 == 67) {
                p000a.a.j(bArr.length >= 4, "array too small: %s < %s", bArr.length, 4);
                string = String.valueOf(p095w1.g.h(bArr[0], bArr[1], bArr[2], bArr[3]));
            } else if (i4 == 75) {
                string = String.valueOf(bArr[0] & 255);
            } else if (i4 != 78) {
                string = G.Y(bArr);
            } else {
                string = String.valueOf(new X.s(bArr).F());
            }
        } else if (str.equals("auxiliary.tracks.map")) {
            ArrayList arrayListD = d();
            StringBuilder sb = new StringBuilder();
            sb.append("track types = ");
            new a(String.valueOf(',')).a(sb, arrayListD.iterator());
            string = sb.toString();
        } else {
            string = G.Y(bArr);
        }
        return "mdta: key=" + str + ", value=" + string;
    }
}

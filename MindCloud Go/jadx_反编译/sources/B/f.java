package B;

import android.util.Base64;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f80a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f81b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f82c;
    public final List d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f83e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f84f;
    public final String g;

    public f(String str, String str2, String str3, List list, String str4, String str5) {
        str.getClass();
        this.f80a = str;
        str2.getClass();
        this.f81b = str2;
        this.f82c = str3;
        list.getClass();
        this.d = list;
        this.f83e = str4;
        this.f84f = str5;
        this.g = str + "-" + str2 + "-" + str3 + "-" + str4 + "-" + str5;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FontRequest {mProviderAuthority: " + this.f80a + ", mProviderPackage: " + this.f81b + ", mQuery: " + this.f82c + ", mSystemFont: " + this.f83e + ", mVariationSettings: " + this.f84f + ", mCertificates:");
        int i4 = 0;
        while (true) {
            List list = this.d;
            if (i4 >= list.size()) {
                sb.append("}mCertificatesArray: 0");
                return sb.toString();
            }
            sb.append(" [");
            List list2 = (List) list.get(i4);
            for (int i5 = 0; i5 < list2.size(); i5++) {
                sb.append(" \"");
                sb.append(Base64.encodeToString((byte[]) list2.get(i5), 0));
                sb.append("\"");
            }
            sb.append(" ]");
            i4++;
        }
    }
}

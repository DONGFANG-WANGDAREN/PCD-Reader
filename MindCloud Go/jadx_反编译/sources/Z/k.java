package Z;

import android.net.Uri;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f3228i = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f3229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3230b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f3231c;
    public final Map d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f3232e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f3233f;
    public final String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f3234h;

    static {
        U.B.a("media3.datasource");
    }

    public k(Uri uri, int i4, byte[] bArr, Map map, long j4, long j5, String str, int i5) {
        p000a.a.i(j4 >= 0);
        p000a.a.i(j4 >= 0);
        p000a.a.i(j5 > 0 || j5 == -1);
        uri.getClass();
        this.f3229a = uri;
        this.f3230b = i4;
        this.f3231c = (bArr == null || bArr.length == 0) ? null : bArr;
        this.d = Collections.unmodifiableMap(new HashMap(map));
        this.f3232e = j4;
        this.f3233f = j5;
        this.g = str;
        this.f3234h = i5;
    }

    public final k a(long j4) {
        long j5 = this.f3233f;
        long j6 = j5 != -1 ? j5 - j4 : -1L;
        if (j4 == 0 && j5 == j6) {
            return this;
        }
        return new k(this.f3229a, this.f3230b, this.f3231c, this.d, this.f3232e + j4, j6, this.g, this.f3234h);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("DataSpec[");
        int i4 = this.f3230b;
        if (i4 == 1) {
            str = "GET";
        } else if (i4 == 2) {
            str = "POST";
        } else {
            if (i4 != 3) {
                throw new IllegalStateException();
            }
            str = "HEAD";
        }
        sb.append(str);
        sb.append(" ");
        sb.append(this.f3229a);
        sb.append(", ");
        sb.append(this.f3232e);
        sb.append(", ");
        sb.append(this.f3233f);
        sb.append(", ");
        sb.append(this.g);
        sb.append(", ");
        return p066q.a.e(sb, this.f3234h, "]");
    }
}

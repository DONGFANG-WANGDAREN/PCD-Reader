package N0;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class c extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1260b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1261c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f1262e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f1263f;
    public final i[] g;

    public c(String str, int i4, int i5, long j4, long j5, i[] iVarArr) {
        super("CHAP");
        this.f1260b = str;
        this.f1261c = i4;
        this.d = i5;
        this.f1262e = j4;
        this.f1263f = j5;
        this.g = iVarArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c.class == obj.getClass()) {
            c cVar = (c) obj;
            if (this.f1261c == cVar.f1261c && this.d == cVar.d && this.f1262e == cVar.f1262e && this.f1263f == cVar.f1263f && Objects.equals(this.f1260b, cVar.f1260b) && Arrays.equals(this.g, cVar.g)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i4 = (((((((527 + this.f1261c) * 31) + this.d) * 31) + ((int) this.f1262e)) * 31) + ((int) this.f1263f)) * 31;
        String str = this.f1260b;
        return i4 + (str != null ? str.hashCode() : 0);
    }
}

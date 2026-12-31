package N0;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class d extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1264b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f1265c;
    public final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String[] f1266e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i[] f1267f;

    public d(String str, boolean z4, boolean z5, String[] strArr, i[] iVarArr) {
        super("CTOC");
        this.f1264b = str;
        this.f1265c = z4;
        this.d = z5;
        this.f1266e = strArr;
        this.f1267f = iVarArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && d.class == obj.getClass()) {
            d dVar = (d) obj;
            if (this.f1265c == dVar.f1265c && this.d == dVar.d && Objects.equals(this.f1264b, dVar.f1264b) && Arrays.equals(this.f1266e, dVar.f1266e) && Arrays.equals(this.f1267f, dVar.f1267f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i4 = (((527 + (this.f1265c ? 1 : 0)) * 31) + (this.d ? 1 : 0)) * 31;
        String str = this.f1264b;
        return i4 + (str != null ? str.hashCode() : 0);
    }
}

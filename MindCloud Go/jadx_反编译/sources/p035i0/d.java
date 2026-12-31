package p035i0;

import java.util.Objects;
import p000a.a;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6046a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6047b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f6048c;
    public final String d;

    public d(String str, double d) {
        this.f6046a = str;
        this.f6047b = 2;
        this.f6048c = d;
        this.d = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f6047b == dVar.f6047b && Double.compare(this.f6048c, dVar.f6048c) == 0 && Objects.equals(this.f6046a, dVar.f6046a) && Objects.equals(this.d, dVar.d);
    }

    public final int hashCode() {
        return Objects.hash(this.f6046a, Integer.valueOf(this.f6047b), Double.valueOf(this.f6048c), this.d);
    }

    public d(String str, int i4, String str2) {
        boolean z4 = true;
        if (i4 == 1 && !str2.startsWith("0x") && !str2.startsWith("0X")) {
            z4 = false;
        }
        a.u(z4);
        this.f6046a = str;
        this.f6047b = i4;
        this.d = str2;
        this.f6048c = 0.0d;
    }
}

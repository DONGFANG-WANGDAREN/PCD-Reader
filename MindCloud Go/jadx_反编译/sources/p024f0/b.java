package p024f0;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5251b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5252c;
    public final int d;

    public b(int i4, int i5, String str, String str2) {
        this.f5250a = str;
        this.f5251b = str2;
        this.f5252c = i4;
        this.d = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f5252c == bVar.f5252c && this.d == bVar.d && Objects.equals(this.f5250a, bVar.f5250a) && Objects.equals(this.f5251b, bVar.f5251b);
    }

    public final int hashCode() {
        return Objects.hash(this.f5250a, this.f5251b, Integer.valueOf(this.f5252c), Integer.valueOf(this.d));
    }
}

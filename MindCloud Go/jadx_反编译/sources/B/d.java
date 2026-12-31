package B;

import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f75a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f76b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List f77c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Objects.equals(this.f75a, dVar.f75a) && Objects.equals(this.f76b, dVar.f76b) && Objects.equals(this.f77c, dVar.f77c);
    }

    public final int hashCode() {
        return Objects.hash(this.f75a, this.f76b, this.f77c);
    }
}

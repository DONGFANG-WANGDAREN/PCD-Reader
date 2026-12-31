package p070q3;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Boolean f8049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Boolean f8050b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map f8051c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && e.class == obj.getClass()) {
            e eVar = (e) obj;
            if (this.f8049a.equals(eVar.f8049a) && this.f8050b.equals(eVar.f8050b) && this.f8051c.equals(eVar.f8051c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f8049a, this.f8050b, this.f8051c);
    }
}

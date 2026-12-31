package O0;

import U.E;

/* JADX INFO: loaded from: classes.dex */
public final class c implements E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f1359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1360b;

    public c(float f3, int i4) {
        this.f1359a = f3;
        this.f1360b = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c.class == obj.getClass()) {
            c cVar = (c) obj;
            if (this.f1359a == cVar.f1359a && this.f1360b == cVar.f1360b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((Float.valueOf(this.f1359a).hashCode() + 527) * 31) + this.f1360b;
    }

    public final String toString() {
        return "smta: captureFrameRate=" + this.f1359a + ", svcTemporalLayerCount=" + this.f1360b;
    }
}

package L2;

import android.net.Network;

/* JADX INFO: loaded from: classes.dex */
public final class X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Network f1029b;

    public X(int i4, Network network) {
        this.f1028a = i4;
        this.f1029b = network;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof X)) {
            return false;
        }
        X x = (X) obj;
        return this.f1028a == x.f1028a && K3.i.a(this.f1029b, x.f1029b);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f1028a) * 31;
        Network network = this.f1029b;
        return iHashCode + (network == null ? 0 : network.hashCode());
    }

    public final String toString() {
        return "UploadNetworkBinding(id=" + this.f1028a + ", previous=" + this.f1029b + ")";
    }
}

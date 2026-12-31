package p015d0;

import X.G;
import android.os.Build;
import java.util.Objects;
import java.util.Set;
import p091v2.L;
import p091v2.M;
import p091v2.p0;

/* JADX INFO: renamed from: d0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0191a {
    public static final C0191a d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4811b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final M f4812c;

    static {
        C0191a c0191a;
        if (Build.VERSION.SDK_INT >= 33) {
            L l3 = new L(4);
            for (int i4 = 1; i4 <= 10; i4++) {
                l3.b(Integer.valueOf(G.r(i4)));
            }
            c0191a = new C0191a(2, l3.f());
        } else {
            c0191a = new C0191a(2, 10);
        }
        d = c0191a;
    }

    public C0191a(int i4, Set set) {
        this.f4810a = i4;
        M mJ = M.j(set);
        this.f4812c = mJ;
        p0 it = mJ.iterator();
        int iMax = 0;
        while (it.hasNext()) {
            iMax = Math.max(iMax, Integer.bitCount(((Integer) it.next()).intValue()));
        }
        this.f4811b = iMax;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0191a)) {
            return false;
        }
        C0191a c0191a = (C0191a) obj;
        return this.f4810a == c0191a.f4810a && this.f4811b == c0191a.f4811b && Objects.equals(this.f4812c, c0191a.f4812c);
    }

    public final int hashCode() {
        int i4 = ((this.f4810a * 31) + this.f4811b) * 31;
        M m4 = this.f4812c;
        return i4 + (m4 == null ? 0 : m4.hashCode());
    }

    public final String toString() {
        return "AudioProfile[format=" + this.f4810a + ", maxChannelCount=" + this.f4811b + ", channelMasks=" + this.f4812c + "]";
    }

    public C0191a(int i4, int i5) {
        this.f4810a = i4;
        this.f4811b = i5;
        this.f4812c = null;
    }
}

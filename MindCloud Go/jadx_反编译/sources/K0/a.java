package K0;

import U.C0090o;
import U.C0091p;
import U.E;
import U.G;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class a implements E {
    public static final C0091p g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0091p f875h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f876a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f877b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f878c;
    public final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f879e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f880f;

    static {
        C0090o c0090o = new C0090o();
        c0090o.f2230m = G.n("application/id3");
        g = new C0091p(c0090o);
        C0090o c0090o2 = new C0090o();
        c0090o2.f2230m = G.n("application/x-scte35");
        f875h = new C0091p(c0090o2);
    }

    public a(String str, String str2, long j4, long j5, byte[] bArr) {
        this.f876a = str;
        this.f877b = str2;
        this.f878c = j4;
        this.d = j5;
        this.f879e = bArr;
    }

    @Override // U.E
    public final C0091p a() {
        String str = this.f876a;
        str.getClass();
        switch (str) {
            case "urn:scte:scte35:2014:bin":
                return f875h;
            case "https://aomedia.org/emsg/ID3":
            case "https://developer.apple.com/streaming/emsg-id3":
                return g;
            default:
                return null;
        }
    }

    @Override // U.E
    public final byte[] b() {
        if (a() != null) {
            return this.f879e;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a.class == obj.getClass()) {
            a aVar = (a) obj;
            if (this.f878c == aVar.f878c && this.d == aVar.d && Objects.equals(this.f876a, aVar.f876a) && Objects.equals(this.f877b, aVar.f877b) && Arrays.equals(this.f879e, aVar.f879e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.f880f == 0) {
            String str = this.f876a;
            int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f877b;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            long j4 = this.f878c;
            int i4 = (iHashCode2 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
            long j5 = this.d;
            this.f880f = Arrays.hashCode(this.f879e) + ((i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31);
        }
        return this.f880f;
    }

    public final String toString() {
        return "EMSG: scheme=" + this.f876a + ", id=" + this.d + ", durationMs=" + this.f878c + ", value=" + this.f877b;
    }
}

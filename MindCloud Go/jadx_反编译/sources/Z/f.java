package Z;

import U.H;
import X.G;
import android.net.Uri;
import android.util.Base64;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes.dex */
public final class f extends c {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public k f3219o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public byte[] f3220p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f3221q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f3222r;

    @Override // Z.h
    public final void close() {
        if (this.f3220p != null) {
            this.f3220p = null;
            b();
        }
        this.f3219o = null;
    }

    @Override // Z.h
    public final long g(k kVar) throws i, H {
        e();
        this.f3219o = kVar;
        Uri uri = kVar.f3229a;
        long j4 = kVar.f3233f;
        Uri uriNormalizeScheme = uri.normalizeScheme();
        String scheme = uriNormalizeScheme.getScheme();
        p000a.a.m("data".equals(scheme), "Unsupported scheme: %s", scheme);
        String schemeSpecificPart = uriNormalizeScheme.getSchemeSpecificPart();
        String str = G.f2730a;
        String[] strArrSplit = schemeSpecificPart.split(",", -1);
        if (strArrSplit.length != 2) {
            throw new H("Unexpected URI format: " + uriNormalizeScheme, null, true, 0);
        }
        String str2 = strArrSplit[1];
        if (strArrSplit[0].contains(";base64")) {
            try {
                this.f3220p = Base64.decode(str2, 0);
            } catch (IllegalArgumentException e5) {
                throw new H(A2.j.k("Error while parsing Base64 encoded string: ", str2), e5, true, 0);
            }
        } else {
            this.f3220p = URLDecoder.decode(str2, StandardCharsets.US_ASCII.name()).getBytes(StandardCharsets.UTF_8);
        }
        long j5 = kVar.f3232e;
        byte[] bArr = this.f3220p;
        if (j5 > bArr.length) {
            this.f3220p = null;
            throw new i(2008);
        }
        int i4 = (int) j5;
        this.f3221q = i4;
        int length = bArr.length - i4;
        this.f3222r = length;
        if (j4 != -1) {
            this.f3222r = (int) Math.min(length, j4);
        }
        f(kVar);
        return j4 != -1 ? j4 : this.f3222r;
    }

    @Override // U.InterfaceC0083h
    public final int read(byte[] bArr, int i4, int i5) {
        if (i5 == 0) {
            return 0;
        }
        int i6 = this.f3222r;
        if (i6 == 0) {
            return -1;
        }
        int iMin = Math.min(i5, i6);
        byte[] bArr2 = this.f3220p;
        String str = G.f2730a;
        System.arraycopy(bArr2, this.f3221q, bArr, i4, iMin);
        this.f3221q += iMin;
        this.f3222r -= iMin;
        a(iMin);
        return iMin;
    }

    @Override // Z.h
    public final Uri x() {
        k kVar = this.f3219o;
        if (kVar != null) {
            return kVar.f3229a;
        }
        return null;
    }
}

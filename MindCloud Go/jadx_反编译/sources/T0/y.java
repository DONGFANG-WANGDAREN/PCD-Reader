package T0;

import X.AbstractC0126a;
import p104z0.E;

/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f1974a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1975b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final E f1976c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f1977e;

    public y(boolean z4, String str, int i4, byte[] bArr, int i5, int i6, byte[] bArr2) {
        byte b5 = 0;
        int i7 = 1;
        p000a.a.i((i4 == 0) ^ (bArr2 == null));
        this.f1974a = z4;
        this.f1975b = str;
        this.d = i4;
        this.f1977e = bArr2;
        if (str != null) {
            switch (str.hashCode()) {
                case 3046605:
                    if (!str.equals("cbc1")) {
                        b5 = -1;
                    }
                    break;
                case 3046671:
                    b5 = !str.equals("cbcs") ? (byte) -1 : (byte) 1;
                    break;
                case 3049879:
                    b5 = !str.equals("cenc") ? (byte) -1 : (byte) 2;
                    break;
                case 3049895:
                    b5 = !str.equals("cens") ? (byte) -1 : (byte) 3;
                    break;
                default:
                    b5 = -1;
                    break;
            }
            switch (b5) {
                case 0:
                case 1:
                    i7 = 2;
                    break;
                case 2:
                case 3:
                    break;
                default:
                    AbstractC0126a.s("TrackEncryptionBox", "Unsupported protection scheme type '" + str + "'. Assuming AES-CTR crypto mode.");
                    break;
            }
        }
        this.f1976c = new E(bArr, i7, i5, i6);
    }
}

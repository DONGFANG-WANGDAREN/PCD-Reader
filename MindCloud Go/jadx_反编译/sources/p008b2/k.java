package p008b2;

import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import p021e2.q;
import p048l2.a;
import p052m2.b;

/* JADX INFO: loaded from: classes.dex */
public abstract class k extends b implements q {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4350c;

    public k(byte[] bArr) {
        super("com.google.android.gms.common.internal.ICertData", 1);
        if (bArr.length != 25) {
            throw new IllegalArgumentException();
        }
        this.f4350c = Arrays.hashCode(bArr);
    }

    public static byte[] i(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e5) {
            throw new AssertionError(e5);
        }
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof q)) {
            try {
                q qVar = (q) obj;
                if (((k) qVar).f4350c == this.f4350c) {
                    return Arrays.equals(j(), (byte[]) new a(((k) qVar).j()).f7314c);
                }
            } catch (RemoteException e5) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e5);
            }
        }
        return false;
    }

    @Override // p052m2.b
    public final boolean g(int i4, Parcel parcel, Parcel parcel2) {
        if (i4 != 1) {
            if (i4 != 2) {
                return false;
            }
            parcel2.writeNoException();
            parcel2.writeInt(this.f4350c);
            return true;
        }
        a aVar = new a(j());
        parcel2.writeNoException();
        int i5 = p055n2.a.f7592a;
        parcel2.writeStrongBinder(aVar);
        return true;
    }

    public final int hashCode() {
        return this.f4350c;
    }

    public abstract byte[] j();
}

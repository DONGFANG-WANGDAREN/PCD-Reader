package p032h0;

import Z.h;
import Z.j;
import Z.k;
import Z.z;
import android.net.Uri;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public final class a implements h {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final h f5772k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final byte[] f5773l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final byte[] f5774m;
    public CipherInputStream n;

    public a(h hVar, byte[] bArr, byte[] bArr2) {
        this.f5772k = hVar;
        this.f5773l = bArr;
        this.f5774m = bArr2;
    }

    @Override // Z.h
    public final void close() {
        if (this.n != null) {
            this.n = null;
            this.f5772k.close();
        }
    }

    @Override // Z.h
    public final long g(k kVar) {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            try {
                cipher.init(2, new SecretKeySpec(this.f5773l, "AES"), new IvParameterSpec(this.f5774m));
                j jVar = new j(this.f5772k, kVar);
                this.n = new CipherInputStream(jVar, cipher);
                if (jVar.n) {
                    return -1L;
                }
                jVar.f3224k.g(jVar.f3225l);
                jVar.n = true;
                return -1L;
            } catch (InvalidAlgorithmParameterException | InvalidKeyException e5) {
                throw new RuntimeException(e5);
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // Z.h
    public final Map l() {
        return this.f5772k.l();
    }

    @Override // Z.h
    public final void r(z zVar) {
        zVar.getClass();
        this.f5772k.r(zVar);
    }

    @Override // U.InterfaceC0083h
    public final int read(byte[] bArr, int i4, int i5) throws IOException {
        this.n.getClass();
        int i6 = this.n.read(bArr, i4, i5);
        if (i6 < 0) {
            return -1;
        }
        return i6;
    }

    @Override // Z.h
    public final Uri x() {
        return this.f5772k.x();
    }
}

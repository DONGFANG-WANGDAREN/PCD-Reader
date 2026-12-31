package p006b0;

import A2.j;
import L1.a;
import U.H;
import X.G;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Base64;
import android.util.SparseIntArray;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import p053n0.A;
import p053n0.z;

/* JADX INFO: loaded from: classes.dex */
public final class f0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static HandlerThread f4217e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Handler f4218f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f4220b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f4221c;
    public Object d;

    public f0(int i4, String str, String str2, String str3) {
        this.f4219a = i4;
        this.f4220b = str;
        this.f4221c = str2;
        this.d = str3;
    }

    public static void a(SparseIntArray sparseIntArray, long j4) {
        if (sparseIntArray != null) {
            int i4 = (int) ((500000 + j4) / 1000000);
            if (j4 >= 0) {
                sparseIntArray.put(i4, sparseIntArray.get(i4) + 1);
            }
        }
    }

    public String b(a aVar, Uri uri, int i4) throws H {
        String str = (String) this.d;
        String str2 = (String) this.f4220b;
        String str3 = (String) this.f4221c;
        int i5 = this.f4219a;
        if (i5 == 1) {
            String strEncodeToString = Base64.encodeToString((aVar.f909b + ":" + aVar.f910c).getBytes(z.f7500q), 0);
            String str4 = G.f2730a;
            Locale locale = Locale.US;
            return j.k("Basic ", strEncodeToString);
        }
        if (i5 != 2) {
            throw new H(null, new UnsupportedOperationException(), false, 4);
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            String strG = A.g(i4);
            String str5 = aVar.f909b + ":" + str2 + ":" + aVar.f910c;
            Charset charset = z.f7500q;
            String strY = G.Y(messageDigest.digest((G.Y(messageDigest.digest(str5.getBytes(charset))) + ":" + str3 + ":" + G.Y(messageDigest.digest((strG + ":" + uri).getBytes(charset)))).getBytes(charset)));
            if (str.isEmpty()) {
                return String.format(Locale.US, "Digest username=\"%s\", realm=\"%s\", nonce=\"%s\", uri=\"%s\", response=\"%s\"", aVar.f909b, str2, str3, uri, strY);
            }
            return String.format(Locale.US, "Digest username=\"%s\", realm=\"%s\", nonce=\"%s\", uri=\"%s\", response=\"%s\", opaque=\"%s\"", aVar.f909b, str2, str3, uri, strY, str);
        } catch (NoSuchAlgorithmException e5) {
            throw new H(null, e5, false, 4);
        }
    }

    public int c() {
        int i4 = this.f4219a;
        if (i4 != 2) {
            return i4 != 3 ? 0 : 512;
        }
        return 2048;
    }

    public void d() {
        HandlerThread handlerThread;
        synchronized (this.f4220b) {
            try {
                p000a.a.u(this.f4219a > 0);
                int i4 = this.f4219a - 1;
                this.f4219a = i4;
                if (i4 == 0 && (handlerThread = (HandlerThread) this.d) != null) {
                    handlerThread.quit();
                    this.d = null;
                    this.f4221c = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public f0(int i4, String str, int i5, ArrayList arrayList, byte[] bArr) {
        List listUnmodifiableList;
        this.f4220b = str;
        this.f4219a = i5;
        if (arrayList == null) {
            listUnmodifiableList = Collections.EMPTY_LIST;
        } else {
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
        }
        this.f4221c = listUnmodifiableList;
        this.d = bArr;
    }
}

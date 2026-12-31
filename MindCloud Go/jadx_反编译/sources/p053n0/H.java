package p053n0;

import A2.j;
import X.G;
import Z.c;
import Z.k;
import android.net.Uri;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import p000a.a;

/* JADX INFO: loaded from: classes.dex */
public final class H extends c implements InterfaceC0284e {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final LinkedBlockingQueue f7374o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final long f7375p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public byte[] f7376q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f7377r;

    public H() {
        super(true);
        this.f7375p = 8000L;
        this.f7374o = new LinkedBlockingQueue();
        this.f7376q = new byte[0];
        this.f7377r = -1;
    }

    @Override // p053n0.InterfaceC0284e
    public final String c() {
        a.u(this.f7377r != -1);
        int i4 = this.f7377r;
        int i5 = this.f7377r + 1;
        String str = G.f2730a;
        Locale locale = Locale.US;
        return j.h(i4, i5, "RTP/AVP/TCP;unicast;interleaved=", "-");
    }

    @Override // Z.h
    public final long g(k kVar) {
        this.f7377r = kVar.f3229a.getPort();
        return -1L;
    }

    @Override // p053n0.InterfaceC0284e
    public final int i() {
        return this.f7377r;
    }

    @Override // U.InterfaceC0083h
    public final int read(byte[] bArr, int i4, int i5) {
        if (i5 == 0) {
            return 0;
        }
        int iMin = Math.min(i5, this.f7376q.length);
        System.arraycopy(this.f7376q, 0, bArr, i4, iMin);
        byte[] bArr2 = this.f7376q;
        this.f7376q = Arrays.copyOfRange(bArr2, iMin, bArr2.length);
        if (iMin == i5) {
            return iMin;
        }
        try {
            byte[] bArr3 = (byte[]) this.f7374o.poll(this.f7375p, TimeUnit.MILLISECONDS);
            if (bArr3 == null) {
                return -1;
            }
            int iMin2 = Math.min(i5 - iMin, bArr3.length);
            System.arraycopy(bArr3, 0, bArr, i4 + iMin, iMin2);
            if (iMin2 < bArr3.length) {
                this.f7376q = Arrays.copyOfRange(bArr3, iMin2, bArr3.length);
            }
            return iMin + iMin2;
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            return -1;
        }
    }

    @Override // p053n0.InterfaceC0284e
    public final boolean t() {
        return false;
    }

    @Override // Z.h
    public final Uri x() {
        return null;
    }

    @Override // p053n0.InterfaceC0284e
    public final H C() {
        return this;
    }

    @Override // Z.h
    public final void close() {
    }
}

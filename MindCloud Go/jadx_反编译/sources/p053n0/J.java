package p053n0;

import A2.j;
import X.G;
import Z.A;
import Z.B;
import Z.k;
import Z.z;
import android.net.Uri;
import java.net.DatagramSocket;
import java.util.Locale;
import p000a.a;
import p095w1.g;

/* JADX INFO: loaded from: classes.dex */
public final class J implements InterfaceC0284e {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final B f7378k = new B(g.c(8000));

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public J f7379l;

    @Override // p053n0.InterfaceC0284e
    public final H C() {
        return null;
    }

    @Override // p053n0.InterfaceC0284e
    public final String c() {
        int i4 = i();
        a.u(i4 != -1);
        String str = G.f2730a;
        Locale locale = Locale.US;
        return j.h(i4, i4 + 1, "RTP/AVP;unicast;client_port=", "-");
    }

    @Override // Z.h
    public final void close() {
        this.f7378k.close();
        J j4 = this.f7379l;
        if (j4 != null) {
            j4.close();
        }
    }

    @Override // Z.h
    public final long g(k kVar) {
        this.f7378k.g(kVar);
        return -1L;
    }

    @Override // p053n0.InterfaceC0284e
    public final int i() {
        DatagramSocket datagramSocket = this.f7378k.f3201s;
        int localPort = datagramSocket == null ? -1 : datagramSocket.getLocalPort();
        if (localPort == -1) {
            return -1;
        }
        return localPort;
    }

    @Override // Z.h
    public final void r(z zVar) {
        this.f7378k.r(zVar);
    }

    @Override // U.InterfaceC0083h
    public final int read(byte[] bArr, int i4, int i5) throws A {
        try {
            return this.f7378k.read(bArr, i4, i5);
        } catch (A e5) {
            if (e5.f3223k == 2002) {
                return -1;
            }
            throw e5;
        }
    }

    @Override // p053n0.InterfaceC0284e
    public final boolean t() {
        return true;
    }

    @Override // Z.h
    public final Uri x() {
        return this.f7378k.f3200r;
    }
}

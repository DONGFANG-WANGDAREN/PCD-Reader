package Z;

import android.net.Uri;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: classes.dex */
public final class B extends c {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f3197o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final byte[] f3198p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final DatagramPacket f3199q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Uri f3200r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public DatagramSocket f3201s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public MulticastSocket f3202t;
    public InetAddress u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f3203v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f3204w;

    public B(int i4) {
        super(true);
        this.f3197o = i4;
        byte[] bArr = new byte[2000];
        this.f3198p = bArr;
        this.f3199q = new DatagramPacket(bArr, 0, 2000);
    }

    @Override // Z.h
    public final void close() {
        this.f3200r = null;
        MulticastSocket multicastSocket = this.f3202t;
        if (multicastSocket != null) {
            try {
                InetAddress inetAddress = this.u;
                inetAddress.getClass();
                multicastSocket.leaveGroup(inetAddress);
            } catch (IOException unused) {
            }
            this.f3202t = null;
        }
        DatagramSocket datagramSocket = this.f3201s;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.f3201s = null;
        }
        this.u = null;
        this.f3204w = 0;
        if (this.f3203v) {
            this.f3203v = false;
            b();
        }
    }

    @Override // Z.h
    public final long g(k kVar) {
        Uri uri = kVar.f3229a;
        this.f3200r = uri;
        String host = uri.getHost();
        host.getClass();
        int port = this.f3200r.getPort();
        e();
        try {
            this.u = InetAddress.getByName(host);
            InetSocketAddress inetSocketAddress = new InetSocketAddress(this.u, port);
            if (this.u.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(inetSocketAddress);
                this.f3202t = multicastSocket;
                multicastSocket.joinGroup(this.u);
                this.f3201s = this.f3202t;
            } else {
                this.f3201s = new DatagramSocket(inetSocketAddress);
            }
            this.f3201s.setSoTimeout(this.f3197o);
            this.f3203v = true;
            f(kVar);
            return -1L;
        } catch (IOException e5) {
            throw new A(2001, e5);
        } catch (SecurityException e6) {
            throw new A(2006, e6);
        }
    }

    @Override // U.InterfaceC0083h
    public final int read(byte[] bArr, int i4, int i5) throws A {
        if (i5 == 0) {
            return 0;
        }
        int i6 = this.f3204w;
        DatagramPacket datagramPacket = this.f3199q;
        if (i6 == 0) {
            try {
                DatagramSocket datagramSocket = this.f3201s;
                datagramSocket.getClass();
                datagramSocket.receive(datagramPacket);
                int length = datagramPacket.getLength();
                this.f3204w = length;
                a(length);
            } catch (SocketTimeoutException e5) {
                throw new A(2002, e5);
            } catch (IOException e6) {
                throw new A(2001, e6);
            }
        }
        int length2 = datagramPacket.getLength();
        int i7 = this.f3204w;
        int iMin = Math.min(i7, i5);
        System.arraycopy(this.f3198p, length2 - i7, bArr, i4, iMin);
        this.f3204w -= iMin;
        return iMin;
    }

    @Override // Z.h
    public final Uri x() {
        return this.f3200r;
    }
}

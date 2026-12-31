package L2;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

/* JADX INFO: renamed from: L2.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0055f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Socket f1078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InputStream f1079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final OutputStream f1080c;
    public p001a0.h d = null;

    public C0055f(Socket socket, InputStream inputStream, OutputStream outputStream) {
        this.f1078a = socket;
        this.f1079b = inputStream;
        this.f1080c = outputStream;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0055f)) {
            return false;
        }
        C0055f c0055f = (C0055f) obj;
        return this.f1078a.equals(c0055f.f1078a) && this.f1079b.equals(c0055f.f1079b) && this.f1080c.equals(c0055f.f1080c) && K3.i.a(this.d, c0055f.d);
    }

    public final int hashCode() {
        int iHashCode = (this.f1080c.hashCode() + ((this.f1079b.hashCode() + (this.f1078a.hashCode() * 31)) * 31)) * 31;
        p001a0.h hVar = this.d;
        return iHashCode + (hVar == null ? 0 : hVar.hashCode());
    }

    public final String toString() {
        return "SocketHolder(socket=" + this.f1078a + ", input=" + this.f1079b + ", output=" + this.f1080c + ", readThread=" + this.d + ")";
    }
}

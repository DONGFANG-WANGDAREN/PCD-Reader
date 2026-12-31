package p053n0;

import io.sentry.android.ndk.a;
import java.io.Closeable;
import java.net.Socket;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p008b2.g;
import p017d2.j;
import p091v2.a0;
import v0.n;

/* JADX INFO: loaded from: classes.dex */
public final class z implements Closeable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Charset f7500q = StandardCharsets.UTF_8;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final j f7501k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final n f7502l = new n("ExoPlayer:RtspMessageChannel:ReceiverLoader");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Map f7503m = Collections.synchronizedMap(new HashMap());
    public y n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Socket f7504o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public volatile boolean f7505p;

    public z(j jVar) {
        this.f7501k = jVar;
    }

    public final void a(Socket socket) {
        this.f7504o = socket;
        this.n = new y(this, socket.getOutputStream());
        this.f7502l.f(new x(this, socket.getInputStream()), new g(29, this), 0);
    }

    public final void b(a0 a0Var) {
        this.n.getClass();
        y yVar = this.n;
        yVar.getClass();
        yVar.f7499m.post(new a(yVar, new Y.a(A.f7341h).b(a0Var).getBytes(f7500q), a0Var, 18));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f7505p) {
            return;
        }
        try {
            y yVar = this.n;
            if (yVar != null) {
                yVar.close();
            }
            this.f7502l.e(null);
            Socket socket = this.f7504o;
            if (socket != null) {
                socket.close();
            }
        } finally {
            this.f7505p = true;
        }
    }
}

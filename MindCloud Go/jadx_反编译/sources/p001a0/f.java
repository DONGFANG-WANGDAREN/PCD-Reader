package p001a0;

import U.B;
import U.C0091p;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class f extends Y.f {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public C0091p f3325m;
    public final b n = new b();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ByteBuffer f3326o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f3327p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f3328q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ByteBuffer f3329r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f3330s;

    static {
        B.a("media3.decoder");
    }

    public f(int i4) {
        this.f3330s = i4;
    }

    public void e() {
        this.f3024l = 0;
        ByteBuffer byteBuffer = this.f3326o;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.f3329r;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.f3327p = false;
    }

    public final ByteBuffer f(int i4) {
        int i5 = this.f3330s;
        if (i5 == 1) {
            return ByteBuffer.allocate(i4);
        }
        if (i5 == 2) {
            return ByteBuffer.allocateDirect(i4);
        }
        ByteBuffer byteBuffer = this.f3326o;
        throw new e("Buffer too small (" + (byteBuffer == null ? 0 : byteBuffer.capacity()) + " < " + i4 + ")");
    }

    public final void h(int i4) {
        ByteBuffer byteBuffer = this.f3326o;
        if (byteBuffer == null) {
            this.f3326o = f(i4);
            return;
        }
        int iCapacity = byteBuffer.capacity();
        int iPosition = byteBuffer.position();
        int i5 = i4 + iPosition;
        if (iCapacity >= i5) {
            this.f3326o = byteBuffer;
            return;
        }
        ByteBuffer byteBufferF = f(i5);
        byteBufferF.order(byteBuffer.order());
        if (iPosition > 0) {
            byteBuffer.flip();
            byteBufferF.put(byteBuffer);
        }
        this.f3326o = byteBufferF;
    }

    public final void i() {
        ByteBuffer byteBuffer = this.f3326o;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.f3329r;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }
}

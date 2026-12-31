package p043k0;

import java.nio.ByteBuffer;
import p000a.a;
import p001a0.f;

/* JADX INFO: loaded from: classes.dex */
public final class g extends f {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f7157t;
    public int u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f7158v;

    @Override // p001a0.f
    public final void e() {
        super.e();
        this.u = 0;
    }

    public final boolean j(f fVar) {
        ByteBuffer byteBuffer;
        a.i(!fVar.d(1073741824));
        a.i(!fVar.d(268435456));
        a.i(!fVar.d(4));
        if (k()) {
            if (this.u >= this.f7158v) {
                return false;
            }
            ByteBuffer byteBuffer2 = fVar.f3326o;
            if (byteBuffer2 != null && (byteBuffer = this.f3326o) != null) {
                if (byteBuffer2.remaining() + byteBuffer.position() > 3072000) {
                    return false;
                }
            }
        }
        int i4 = this.u;
        this.u = i4 + 1;
        if (i4 == 0) {
            this.f3328q = fVar.f3328q;
            if (fVar.d(1)) {
                this.f3024l = 1;
            }
        }
        ByteBuffer byteBuffer3 = fVar.f3326o;
        if (byteBuffer3 != null) {
            h(byteBuffer3.remaining());
            this.f3326o.put(byteBuffer3);
        }
        this.f7157t = fVar.f3328q;
        return true;
    }

    public final boolean k() {
        return this.u > 0;
    }
}

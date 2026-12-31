package p101y0;

import T2.d;
import U.C0091p;
import X.G;
import X.s;
import java.nio.ByteBuffer;
import p001a0.f;
import p006b0.A;
import p006b0.AbstractC0166a;

/* JADX INFO: loaded from: classes.dex */
public final class a extends AbstractC0166a {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final f f9260C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final s f9261D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public A f9262E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public long f9263F;

    public a() {
        super(6);
        this.f9260C = new f(1);
        this.f9261D = new s();
    }

    @Override // p006b0.AbstractC0166a
    public final int D(C0091p c0091p) {
        return "application/x-camera-motion".equals(c0091p.n) ? AbstractC0166a.f(4, 0, 0, 0) : AbstractC0166a.f(0, 0, 0, 0);
    }

    @Override // p006b0.AbstractC0166a, p006b0.h0
    public final void b(int i4, Object obj) {
        if (i4 == 8) {
            this.f9262E = (A) obj;
        }
    }

    @Override // p006b0.AbstractC0166a
    public final String k() {
        return "CameraMotionRenderer";
    }

    @Override // p006b0.AbstractC0166a
    public final boolean m() {
        return l();
    }

    @Override // p006b0.AbstractC0166a
    public final boolean o() {
        return true;
    }

    @Override // p006b0.AbstractC0166a
    public final void p() {
        A a4 = this.f9262E;
        if (a4 != null) {
            a4.d();
        }
    }

    @Override // p006b0.AbstractC0166a
    public final void r(long j4, boolean z4, boolean z5) {
        this.f9263F = Long.MIN_VALUE;
        A a4 = this.f9262E;
        if (a4 != null) {
            a4.d();
        }
    }

    @Override // p006b0.AbstractC0166a
    public final void z(long j4, long j5) {
        float[] fArr;
        while (!l() && this.f9263F < 100000 + j4) {
            f fVar = this.f9260C;
            fVar.e();
            d dVar = this.f4141m;
            dVar.e();
            if (y(dVar, fVar, 0) != -4 || fVar.d(4)) {
                return;
            }
            long j6 = fVar.f3328q;
            this.f9263F = j6;
            boolean z4 = j6 < this.f4148v;
            if (this.f9262E != null && !z4) {
                fVar.i();
                ByteBuffer byteBuffer = fVar.f3326o;
                String str = G.f2730a;
                if (byteBuffer.remaining() != 16) {
                    fArr = null;
                } else {
                    byte[] bArrArray = byteBuffer.array();
                    int iLimit = byteBuffer.limit();
                    s sVar = this.f9261D;
                    sVar.K(bArrArray, iLimit);
                    sVar.M(byteBuffer.arrayOffset() + 4);
                    float[] fArr2 = new float[3];
                    for (int i4 = 0; i4 < 3; i4++) {
                        fArr2[i4] = Float.intBitsToFloat(sVar.o());
                    }
                    fArr = fArr2;
                }
                if (fArr != null) {
                    this.f9262E.c();
                }
            }
        }
    }
}

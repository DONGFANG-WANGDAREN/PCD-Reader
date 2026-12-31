package Y;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f3078a;

    public r(q qVar, t tVar) throws s {
        int i4 = tVar.f3079a;
        ByteBuffer byteBuffer = tVar.f3080b;
        p000a.a.i(i4 == 6 || i4 == 3);
        int iMin = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[iMin];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        X.r rVar = new X.r(bArr, iMin);
        qVar.getClass();
        if (rVar.h()) {
            this.f3078a = false;
            return;
        }
        int i5 = rVar.i(2);
        if (!rVar.h()) {
            this.f3078a = true;
            return;
        }
        if (i5 != 3 && i5 != 0) {
            rVar.h();
        }
        rVar.s();
        throw new s();
    }
}

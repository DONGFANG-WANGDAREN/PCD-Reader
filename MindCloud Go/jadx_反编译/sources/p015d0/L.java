package p015d0;

import V.k;
import V.m;
import V.o;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class L extends o {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f4803i = Float.floatToIntBits(Float.NaN);

    public static void m(int i4, ByteBuffer byteBuffer) {
        int iFloatToIntBits = Float.floatToIntBits((float) (((double) i4) * 4.656612875245797E-10d));
        if (iFloatToIntBits == f4803i) {
            iFloatToIntBits = Float.floatToIntBits(0.0f);
        }
        byteBuffer.putInt(iFloatToIntBits);
    }

    @Override // V.n
    public final void f(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferL;
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i4 = iLimit - iPosition;
        int i5 = this.f2451b.f2447c;
        if (i5 == 2) {
            byteBufferL = l(i4 * 2);
            while (iPosition < iLimit) {
                m(((byteBuffer.get(iPosition) & 255) << 16) | ((byteBuffer.get(iPosition + 1) & 255) << 24), byteBufferL);
                iPosition += 2;
            }
        } else if (i5 == 1342177280) {
            byteBufferL = l((i4 / 3) * 4);
            while (iPosition < iLimit) {
                m(((byteBuffer.get(iPosition + 2) & 255) << 8) | ((byteBuffer.get(iPosition + 1) & 255) << 16) | ((byteBuffer.get(iPosition) & 255) << 24), byteBufferL);
                iPosition += 3;
            }
        } else if (i5 == 1610612736) {
            byteBufferL = l(i4);
            while (iPosition < iLimit) {
                m((byteBuffer.get(iPosition + 3) & 255) | ((byteBuffer.get(iPosition + 2) & 255) << 8) | ((byteBuffer.get(iPosition + 1) & 255) << 16) | ((byteBuffer.get(iPosition) & 255) << 24), byteBufferL);
                iPosition += 4;
            }
        } else if (i5 == 21) {
            byteBufferL = l((i4 / 3) * 4);
            while (iPosition < iLimit) {
                m(((byteBuffer.get(iPosition) & 255) << 8) | ((byteBuffer.get(iPosition + 1) & 255) << 16) | ((byteBuffer.get(iPosition + 2) & 255) << 24), byteBufferL);
                iPosition += 3;
            }
        } else {
            if (i5 != 22) {
                throw new IllegalStateException();
            }
            byteBufferL = l(i4);
            while (iPosition < iLimit) {
                m((byteBuffer.get(iPosition) & 255) | ((byteBuffer.get(iPosition + 1) & 255) << 8) | ((byteBuffer.get(iPosition + 2) & 255) << 16) | ((byteBuffer.get(iPosition + 3) & 255) << 24), byteBufferL);
                iPosition += 4;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferL.flip();
    }

    @Override // V.o
    public final k h(k kVar) throws m {
        int i4 = kVar.f2447c;
        if (i4 == 21 || i4 == 1342177280 || i4 == 22 || i4 == 1610612736 || i4 == 4 || i4 == 2) {
            return i4 != 4 ? new k(kVar.f2445a, kVar.f2446b, 4) : k.f2444e;
        }
        throw new m(kVar);
    }
}

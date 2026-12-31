package V;

import X.G;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class u extends o {
    /* JADX WARN: Code duplicated, block: B:15:0x0034  */
    @Override // V.n
    public final void f(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i4 = iLimit - iPosition;
        int i5 = this.f2451b.f2447c;
        if (i5 == 3) {
            i4 *= 2;
        } else if (i5 == 4) {
            i4 /= 2;
        } else {
            if (i5 != 21) {
                if (i5 == 22) {
                    i4 /= 2;
                } else if (i5 != 268435456) {
                    if (i5 != 1342177280) {
                        if (i5 != 1610612736) {
                            throw new IllegalStateException();
                        }
                        i4 /= 2;
                    }
                }
            }
            i4 /= 3;
            i4 *= 2;
        }
        ByteBuffer byteBufferL = l(i4);
        int i6 = this.f2451b.f2447c;
        if (i6 == 3) {
            while (iPosition < iLimit) {
                byteBufferL.put((byte) 0);
                byteBufferL.put((byte) ((byteBuffer.get(iPosition) & 255) - 128));
                iPosition++;
            }
        } else if (i6 == 4) {
            while (iPosition < iLimit) {
                short sI = (short) (G.i(byteBuffer.getFloat(iPosition), -1.0f, 1.0f) * 32767.0f);
                byteBufferL.put((byte) (sI & 255));
                byteBufferL.put((byte) ((sI >> 8) & 255));
                iPosition += 4;
            }
        } else if (i6 == 21) {
            while (iPosition < iLimit) {
                byteBufferL.put(byteBuffer.get(iPosition + 1));
                byteBufferL.put(byteBuffer.get(iPosition + 2));
                iPosition += 3;
            }
        } else if (i6 == 22) {
            while (iPosition < iLimit) {
                byteBufferL.put(byteBuffer.get(iPosition + 2));
                byteBufferL.put(byteBuffer.get(iPosition + 3));
                iPosition += 4;
            }
        } else if (i6 == 268435456) {
            while (iPosition < iLimit) {
                byteBufferL.put(byteBuffer.get(iPosition + 1));
                byteBufferL.put(byteBuffer.get(iPosition));
                iPosition += 2;
            }
        } else if (i6 == 1342177280) {
            while (iPosition < iLimit) {
                byteBufferL.put(byteBuffer.get(iPosition + 1));
                byteBufferL.put(byteBuffer.get(iPosition));
                iPosition += 3;
            }
        } else {
            if (i6 != 1610612736) {
                throw new IllegalStateException();
            }
            while (iPosition < iLimit) {
                byteBufferL.put(byteBuffer.get(iPosition + 1));
                byteBufferL.put(byteBuffer.get(iPosition));
                iPosition += 4;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferL.flip();
    }

    @Override // V.o
    public final k h(k kVar) throws m {
        int i4 = kVar.f2447c;
        if (i4 == 3 || i4 == 2 || i4 == 268435456 || i4 == 21 || i4 == 1342177280 || i4 == 22 || i4 == 1610612736 || i4 == 4) {
            return i4 != 2 ? new k(kVar.f2445a, kVar.f2446b, 2) : k.f2444e;
        }
        throw new m(kVar);
    }
}

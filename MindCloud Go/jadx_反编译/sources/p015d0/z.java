package p015d0;

import V.k;
import V.m;
import V.o;
import X.G;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import p000a.a;

/* JADX INFO: loaded from: classes.dex */
public final class z extends o {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f4933i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int[] f4934j;

    /* JADX WARN: Code duplicated, block: B:26:0x0076  */
    /* JADX WARN: Code duplicated, block: B:28:0x007e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0080  */
    /* JADX WARN: Code duplicated, block: B:32:0x0092  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:43:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:48:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:51:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:57:0x010f  */
    @Override // V.n
    public final void f(ByteBuffer byteBuffer) {
        ByteOrder byteOrderOrder;
        ByteOrder byteOrder;
        int i4;
        int i5;
        boolean z4;
        int i6;
        int i7;
        int[] iArr = this.f4934j;
        iArr.getClass();
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        ByteBuffer byteBufferL = l(((iLimit - iPosition) / this.f2451b.d) * this.f2452c.d);
        while (iPosition < iLimit) {
            for (int i8 : iArr) {
                int iS = (G.s(this.f2451b.f2447c) * i8) + iPosition;
                int i9 = this.f2451b.f2447c;
                if (i9 == 2) {
                    byteBufferL.putShort(byteBuffer.getShort(iS));
                } else if (i9 == 3) {
                    byteBufferL.put(byteBuffer.get(iS));
                } else if (i9 == 4) {
                    byteBufferL.putFloat(byteBuffer.getFloat(iS));
                } else if (i9 == 21) {
                    byteOrderOrder = byteBuffer.order();
                    byteOrder = ByteOrder.BIG_ENDIAN;
                    if (byteOrderOrder == byteOrder) {
                        i4 = iS;
                    } else {
                        i4 = iS + 2;
                    }
                    byte b5 = byteBuffer.get(i4);
                    byte b6 = byteBuffer.get(iS + 1);
                    if (byteBuffer.order() == byteOrder) {
                        iS += 2;
                    }
                    i5 = ((((b5 << 24) & (-16777216)) | ((b6 << 16) & 16711680)) | ((byteBuffer.get(iS) << 8) & 65280)) >> 8;
                    if ((i5 & (-16777216)) != 0 || (i5 & (-8388608)) == -8388608) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    a.m(z4, "Value out of range of 24-bit integer: %s", Integer.toHexString(i5));
                    a.i(byteBufferL.remaining() >= 3);
                    if (byteBufferL.order() == byteOrder) {
                        i6 = (i5 & 16711680) >> 16;
                    } else {
                        i6 = i5 & 255;
                    }
                    byte b7 = (byte) i6;
                    byte b8 = (byte) ((i5 & 65280) >> 8);
                    if (byteBufferL.order() == byteOrder) {
                        i7 = i5 & 255;
                    } else {
                        i7 = (i5 & 16711680) >> 16;
                    }
                    byteBufferL.put(b7).put(b8).put((byte) i7);
                } else {
                    if (i9 != 22) {
                        if (i9 == 268435456) {
                            byteBufferL.putShort(byteBuffer.getShort(iS));
                        } else if (i9 == 1342177280) {
                            byteOrderOrder = byteBuffer.order();
                            byteOrder = ByteOrder.BIG_ENDIAN;
                            if (byteOrderOrder == byteOrder) {
                                i4 = iS;
                            } else {
                                i4 = iS + 2;
                            }
                            byte b9 = byteBuffer.get(i4);
                            byte b10 = byteBuffer.get(iS + 1);
                            if (byteBuffer.order() == byteOrder) {
                                iS += 2;
                            }
                            i5 = ((((b9 << 24) & (-16777216)) | ((b10 << 16) & 16711680)) | ((byteBuffer.get(iS) << 8) & 65280)) >> 8;
                            if ((i5 & (-16777216)) != 0) {
                                z4 = true;
                            } else {
                                z4 = true;
                            }
                            a.m(z4, "Value out of range of 24-bit integer: %s", Integer.toHexString(i5));
                            a.i(byteBufferL.remaining() >= 3);
                            if (byteBufferL.order() == byteOrder) {
                                i6 = (i5 & 16711680) >> 16;
                            } else {
                                i6 = i5 & 255;
                            }
                            byte b11 = (byte) i6;
                            byte b12 = (byte) ((i5 & 65280) >> 8);
                            if (byteBufferL.order() == byteOrder) {
                                i7 = i5 & 255;
                            } else {
                                i7 = (i5 & 16711680) >> 16;
                            }
                            byteBufferL.put(b11).put(b12).put((byte) i7);
                        } else if (i9 != 1610612736) {
                            throw new IllegalStateException("Unexpected encoding: " + this.f2451b.f2447c);
                        }
                    }
                    byteBufferL.putInt(byteBuffer.getInt(iS));
                }
            }
            iPosition += this.f2451b.d;
        }
        byteBuffer.position(iLimit);
        byteBufferL.flip();
    }

    @Override // V.o
    public final k h(k kVar) throws m {
        int i4 = kVar.f2447c;
        int[] iArr = this.f4933i;
        if (iArr == null) {
            return k.f2444e;
        }
        int i5 = kVar.f2446b;
        if (!G.H(i4)) {
            throw new m(kVar);
        }
        boolean z4 = i5 != iArr.length;
        int i6 = 0;
        while (i6 < iArr.length) {
            int i7 = iArr[i6];
            if (i7 >= i5) {
                throw new m("Channel map (" + Arrays.toString(iArr) + ") trying to access non-existent input channel.", kVar);
            }
            z4 |= i7 != i6;
            i6++;
        }
        return z4 ? new k(kVar.f2445a, iArr.length, i4) : k.f2444e;
    }

    @Override // V.o
    public final void i() {
        this.f4934j = this.f4933i;
    }

    @Override // V.o
    public final void k() {
        this.f4934j = null;
        this.f4933i = null;
    }
}

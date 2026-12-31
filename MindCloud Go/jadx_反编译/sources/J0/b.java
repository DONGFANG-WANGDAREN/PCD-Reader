package J0;

import U.F;
import X.r;
import X.s;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class b extends d4.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f634b;

    public static K0.a c0(s sVar) {
        String strU = sVar.u();
        strU.getClass();
        String strU2 = sVar.u();
        strU2.getClass();
        return new K0.a(strU, strU2, sVar.t(), sVar.t(), Arrays.copyOfRange(sVar.f2798a, sVar.f2799b, sVar.f2800c));
    }

    @Override // d4.a
    public final F k(I0.a aVar, ByteBuffer byteBuffer) {
        switch (this.f634b) {
            case 0:
                if (byteBuffer.get() != 116) {
                    return null;
                }
                r rVar = new r(byteBuffer.array(), byteBuffer.limit());
                int i4 = 12;
                rVar.t(12);
                int iF = (rVar.f() + rVar.i(12)) - 4;
                rVar.t(44);
                rVar.u(rVar.i(12));
                rVar.t(16);
                ArrayList arrayList = new ArrayList();
                while (rVar.f() < iF) {
                    rVar.t(48);
                    int i5 = rVar.i(8);
                    rVar.t(4);
                    int iF2 = rVar.f() + rVar.i(i4);
                    String str = null;
                    String str2 = null;
                    while (rVar.f() < iF2) {
                        int i6 = rVar.i(8);
                        int i7 = rVar.i(8);
                        int iF3 = rVar.f() + i7;
                        if (i6 == 2) {
                            int i8 = rVar.i(16);
                            rVar.t(8);
                            if (i8 == 3) {
                                while (rVar.f() < iF3) {
                                    int i9 = rVar.i(8);
                                    Charset charset = StandardCharsets.US_ASCII;
                                    byte[] bArr = new byte[i9];
                                    rVar.l(bArr, i9);
                                    String str3 = new String(bArr, charset);
                                    int i10 = rVar.i(8);
                                    for (int i11 = 0; i11 < i10; i11++) {
                                        rVar.u(rVar.i(8));
                                    }
                                    str = str3;
                                }
                            }
                        } else if (i6 == 21) {
                            Charset charset2 = StandardCharsets.US_ASCII;
                            byte[] bArr2 = new byte[i7];
                            rVar.l(bArr2, i7);
                            str2 = new String(bArr2, charset2);
                        }
                        rVar.q(iF3 * 8);
                    }
                    rVar.q(iF2 * 8);
                    if (str != null && str2 != null) {
                        arrayList.add(new a(i5, str.concat(str2)));
                    }
                    i4 = 12;
                }
                if (arrayList.isEmpty()) {
                    return null;
                }
                return new F(arrayList);
            default:
                return new F(c0(new s(byteBuffer.array(), byteBuffer.limit())));
        }
    }
}

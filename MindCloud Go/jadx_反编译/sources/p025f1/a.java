package p025f1;

import N0.h;
import U.F;
import W.b;
import W0.k;
import W0.l;
import X.G;
import X.InterfaceC0132g;
import X.s;
import java.io.EOFException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.regex.Pattern;
import p104z0.AbstractC0392b;
import p104z0.p;

/* JADX INFO: loaded from: classes.dex */
public final class a implements l {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final s f5311k;

    public a(int i4) {
        switch (i4) {
            case 1:
                this.f5311k = new s(10);
                break;
            default:
                this.f5311k = new s();
                break;
        }
    }

    @Override // W0.l
    public void a(byte[] bArr, int i4, int i5, k kVar, InterfaceC0132g interfaceC0132g) {
        b bVarA;
        s sVar = this.f5311k;
        sVar.K(bArr, i4 + i5);
        sVar.M(i4);
        ArrayList arrayList = new ArrayList();
        while (sVar.a() > 0) {
            p000a.a.h("Incomplete Mp4Webvtt Top Level box header found.", sVar.a() >= 8);
            int iM = sVar.m();
            if (sVar.m() == 1987343459) {
                int i6 = iM - 8;
                CharSequence charSequenceF = null;
                W.a aVarA = null;
                while (i6 > 0) {
                    p000a.a.h("Incomplete vtt cue box header found.", i6 >= 8);
                    int iM2 = sVar.m();
                    int iM3 = sVar.m();
                    int i7 = iM2 - 8;
                    byte[] bArr2 = sVar.f2798a;
                    int i8 = sVar.f2799b;
                    String str = G.f2730a;
                    String str2 = new String(bArr2, i8, i7, StandardCharsets.UTF_8);
                    sVar.N(i7);
                    i6 = (i6 - 8) - i7;
                    if (iM3 == 1937011815) {
                        h hVar = new h();
                        i.e(str2, hVar);
                        aVarA = hVar.a();
                    } else if (iM3 == 1885436268) {
                        charSequenceF = i.f(null, str2.trim(), Collections.EMPTY_LIST);
                    }
                }
                if (charSequenceF == null) {
                    charSequenceF = "";
                }
                if (aVarA != null) {
                    aVarA.f2501a = charSequenceF;
                    aVarA.f2502b = null;
                    bVarA = aVarA.a();
                } else {
                    Pattern pattern = i.f5349a;
                    h hVar2 = new h();
                    hVar2.f5342c = charSequenceF;
                    bVarA = hVar2.a().a();
                }
                arrayList.add(bVarA);
            } else {
                sVar.N(iM - 8);
            }
        }
        interfaceC0132g.accept(new W0.a(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    @Override // W0.l
    public int c() {
        return 2;
    }

    public F d(p pVar, A0.a aVar, int i4) {
        s sVar;
        int i5;
        F fC0 = null;
        int i6 = 0;
        while (true) {
            int i7 = 0;
            while (true) {
                int i8 = i7 % 10;
                int i9 = i8 + 10;
                sVar = this.f5311k;
                if (i8 == 0 && i7 != 0) {
                    byte[] bArr = sVar.f2798a;
                    System.arraycopy(bArr, 10, bArr, 0, 9);
                }
                int i10 = i7 == 0 ? 10 : 1;
                try {
                    pVar.D(sVar.f2798a, i9 - i10, i10);
                    sVar.M(i8);
                    sVar.L(i9);
                    if (sVar.a() < 3) {
                        throw new IndexOutOfBoundsException("position=" + sVar.f2799b + ", limit=" + sVar.f2800c);
                    }
                    int iC = sVar.C();
                    i5 = sVar.f2799b - 3;
                    sVar.f2799b = i5;
                    if (iC == 4801587) {
                        break;
                    }
                    if (AbstractC0392b.k(sVar.i()) == -1) {
                        if (i7 == 0) {
                            sVar.c(20);
                        }
                        i7++;
                        if (i7 > i4) {
                        }
                    }
                    pVar.p();
                    pVar.E(i6);
                    return fC0;
                } catch (EOFException unused) {
                }
            }
            sVar.N(6);
            int iY = sVar.y();
            int i11 = iY + 10;
            if (fC0 == null) {
                byte[] bArr2 = new byte[i11];
                System.arraycopy(sVar.f2798a, i5, bArr2, 0, 10);
                pVar.D(bArr2, 10, iY);
                fC0 = new h(aVar).c0(bArr2, i11);
            } else {
                pVar.E(iY);
            }
            i6 += i11;
        }
    }
}

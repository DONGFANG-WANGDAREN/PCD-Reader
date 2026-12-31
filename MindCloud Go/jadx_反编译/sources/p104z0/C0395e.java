package p104z0;

import U.H;
import X.AbstractC0129d;
import X.s;
import Y.p;
import Y.q;
import java.util.ArrayList;

/* JADX INFO: renamed from: z0.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0395e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f9322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9323b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9324c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f9325e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f9326f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f9327h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f9328i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f9329j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f9330k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f9331l;

    public C0395e(ArrayList arrayList, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, float f3, String str) {
        this.f9322a = arrayList;
        this.f9323b = i4;
        this.f9324c = i5;
        this.d = i6;
        this.f9325e = i7;
        this.f9326f = i8;
        this.g = i9;
        this.f9327h = i10;
        this.f9328i = i11;
        this.f9329j = i12;
        this.f9330k = f3;
        this.f9331l = str;
    }

    public static C0395e a(s sVar) throws H {
        String strA;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        float f3;
        int i10;
        int i11;
        try {
            sVar.N(4);
            int iZ = (sVar.z() & 3) + 1;
            if (iZ == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int iZ2 = sVar.z() & 31;
            for (int i12 = 0; i12 < iZ2; i12++) {
                int iG = sVar.G();
                int i13 = sVar.f2799b;
                sVar.N(iG);
                byte[] bArr = sVar.f2798a;
                byte[] bArr2 = new byte[iG + 4];
                System.arraycopy(AbstractC0129d.f2757a, 0, bArr2, 0, 4);
                System.arraycopy(bArr, i13, bArr2, 4, iG);
                arrayList.add(bArr2);
            }
            int iZ3 = sVar.z();
            for (int i14 = 0; i14 < iZ3; i14++) {
                int iG2 = sVar.G();
                int i15 = sVar.f2799b;
                sVar.N(iG2);
                byte[] bArr3 = sVar.f2798a;
                byte[] bArr4 = new byte[iG2 + 4];
                System.arraycopy(AbstractC0129d.f2757a, 0, bArr4, 0, 4);
                System.arraycopy(bArr3, i15, bArr4, 4, iG2);
                arrayList.add(bArr4);
            }
            if (iZ2 > 0) {
                p pVarK = q.k((byte[]) arrayList.get(0), 4, ((byte[]) arrayList.get(0)).length);
                int i16 = pVarK.f3062e;
                int i17 = pVarK.f3063f;
                int i18 = pVarK.f3064h + 8;
                int i19 = pVarK.f3065i + 8;
                int i20 = pVarK.f3071p;
                int i21 = pVarK.f3072q;
                int i22 = pVarK.f3073r;
                int i23 = pVarK.f3074s;
                float f5 = pVarK.g;
                strA = AbstractC0129d.a(pVarK.f3059a, pVarK.f3060b, pVarK.f3061c);
                i7 = i21;
                i8 = i22;
                i9 = i23;
                f3 = f5;
                i5 = i17;
                i6 = i18;
                i10 = i19;
                i11 = i20;
                i4 = i16;
            } else {
                strA = null;
                i4 = -1;
                i5 = -1;
                i6 = -1;
                i7 = -1;
                i8 = -1;
                i9 = 16;
                f3 = 1.0f;
                i10 = -1;
                i11 = -1;
            }
            return new C0395e(arrayList, iZ, i4, i5, i6, i10, i11, i7, i8, i9, f3, strA);
        } catch (ArrayIndexOutOfBoundsException e5) {
            throw H.a(e5, "Error parsing AVC config");
        }
    }
}

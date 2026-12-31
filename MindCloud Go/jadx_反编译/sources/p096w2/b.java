package p096w2;

import p000a.a;

/* JADX INFO: loaded from: classes.dex */
public final class b extends e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final char[] f9074f;

    public b(a aVar) {
        super(aVar, (Character) null);
        this.f9074f = new char[512];
        char[] cArr = aVar.f9068b;
        a.i(cArr.length == 16);
        for (int i4 = 0; i4 < 256; i4++) {
            char[] cArr2 = this.f9074f;
            cArr2[i4] = cArr[i4 >>> 4];
            cArr2[i4 | 256] = cArr[i4 & 15];
        }
    }

    @Override // p096w2.e
    public final int a(byte[] bArr, CharSequence charSequence) throws d {
        if (charSequence.length() % 2 == 1) {
            throw new d("Invalid input length " + charSequence.length());
        }
        int i4 = 0;
        int i5 = 0;
        while (i4 < charSequence.length()) {
            char cCharAt = charSequence.charAt(i4);
            a aVar = this.f9076a;
            bArr[i5] = (byte) ((aVar.a(cCharAt) << 4) | aVar.a(charSequence.charAt(i4 + 1)));
            i4 += 2;
            i5++;
        }
        return i5;
    }

    @Override // p096w2.e
    public final void c(StringBuilder sb, byte[] bArr, int i4) {
        a.s(0, i4, bArr.length);
        for (int i5 = 0; i5 < i4; i5++) {
            int i6 = bArr[i5] & 255;
            char[] cArr = this.f9074f;
            sb.append(cArr[i6]);
            sb.append(cArr[i6 | 256]);
        }
    }
}

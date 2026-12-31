package p096w2;

import p000a.a;

/* JADX INFO: loaded from: classes.dex */
public final class c extends e {
    /* JADX WARN: Illegal instructions before constructor call */
    public c(String str, String str2) {
        char[] charArray = str2.toCharArray();
        super(new a(str, charArray), (Character) '=');
        a.i(charArray.length == 64);
    }

    @Override // p096w2.e
    public final int a(byte[] bArr, CharSequence charSequence) throws d {
        CharSequence charSequenceD = d(charSequence);
        int length = charSequenceD.length();
        a aVar = this.f9076a;
        if (!aVar.f9072h[length % aVar.f9070e]) {
            throw new d("Invalid input length " + charSequenceD.length());
        }
        int i4 = 0;
        int i5 = 0;
        while (i4 < charSequenceD.length()) {
            int i6 = i4 + 2;
            int iA = (aVar.a(charSequenceD.charAt(i4 + 1)) << 12) | (aVar.a(charSequenceD.charAt(i4)) << 18);
            int i7 = i5 + 1;
            bArr[i5] = (byte) (iA >>> 16);
            if (i6 < charSequenceD.length()) {
                int i8 = i4 + 3;
                int iA2 = iA | (aVar.a(charSequenceD.charAt(i6)) << 6);
                int i9 = i5 + 2;
                bArr[i7] = (byte) ((iA2 >>> 8) & 255);
                if (i8 < charSequenceD.length()) {
                    i4 += 4;
                    i5 += 3;
                    bArr[i9] = (byte) ((iA2 | aVar.a(charSequenceD.charAt(i8))) & 255);
                } else {
                    i5 = i9;
                    i4 = i8;
                }
            } else {
                i5 = i7;
                i4 = i6;
            }
        }
        return i5;
    }

    @Override // p096w2.e
    public final void c(StringBuilder sb, byte[] bArr, int i4) {
        int i5 = 0;
        a.s(0, i4, bArr.length);
        for (int i6 = i4; i6 >= 3; i6 -= 3) {
            int i7 = i5 + 2;
            int i8 = ((bArr[i5 + 1] & 255) << 8) | ((bArr[i5] & 255) << 16);
            i5 += 3;
            int i9 = i8 | (bArr[i7] & 255);
            a aVar = this.f9076a;
            char[] cArr = aVar.f9068b;
            char[] cArr2 = aVar.f9068b;
            sb.append(cArr[i9 >>> 18]);
            sb.append(cArr2[(i9 >>> 12) & 63]);
            sb.append(cArr2[(i9 >>> 6) & 63]);
            sb.append(cArr2[i9 & 63]);
        }
        if (i5 < i4) {
            b(sb, bArr, i5, i4 - i5);
        }
    }
}

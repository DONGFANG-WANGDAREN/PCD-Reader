package p096w2;

import java.util.Objects;
import p000a.a;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f9075e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f9076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Character f9077b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile e f9078c;
    public volatile e d;

    static {
        new c("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        new c("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
        new e("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new e("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        f9075e = new b(new a("base16()", "0123456789ABCDEF".toCharArray()));
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0017  */
    public e(a aVar, Character ch) {
        boolean z4;
        this.f9076a = aVar;
        if (ch != null) {
            char cCharValue = ch.charValue();
            byte[] bArr = aVar.g;
            if (cCharValue >= bArr.length || bArr[cCharValue] == -1) {
                z4 = true;
            } else {
                z4 = false;
            }
        } else {
            z4 = true;
        }
        a.m(z4, "Padding character %s was already in alphabet", ch);
        this.f9077b = ch;
    }

    public int a(byte[] bArr, CharSequence charSequence) {
        CharSequence charSequenceD = d(charSequence);
        int length = charSequenceD.length();
        a aVar = this.f9076a;
        boolean[] zArr = aVar.f9072h;
        int i4 = aVar.d;
        int i5 = aVar.f9070e;
        if (!zArr[length % i5]) {
            throw new d("Invalid input length " + charSequenceD.length());
        }
        int i6 = 0;
        for (int i7 = 0; i7 < charSequenceD.length(); i7 += i5) {
            long jA = 0;
            int i8 = 0;
            for (int i9 = 0; i9 < i5; i9++) {
                jA <<= i4;
                if (i7 + i9 < charSequenceD.length()) {
                    jA |= (long) aVar.a(charSequenceD.charAt(i8 + i7));
                    i8++;
                }
            }
            int i10 = aVar.f9071f;
            int i11 = (i10 * 8) - (i8 * i4);
            int i12 = (i10 - 1) * 8;
            while (i12 >= i11) {
                bArr[i6] = (byte) ((jA >>> i12) & 255);
                i12 -= 8;
                i6++;
            }
        }
        return i6;
    }

    public final void b(StringBuilder sb, byte[] bArr, int i4, int i5) {
        a.s(i4, i4 + i5, bArr.length);
        a aVar = this.f9076a;
        int i6 = aVar.f9071f;
        int i7 = aVar.d;
        int i8 = 0;
        a.i(i5 <= i6);
        long j4 = 0;
        for (int i9 = 0; i9 < i5; i9++) {
            j4 = (j4 | ((long) (bArr[i4 + i9] & 255))) << 8;
        }
        int i10 = ((i5 + 1) * 8) - i7;
        while (i8 < i5 * 8) {
            sb.append(aVar.f9068b[((int) (j4 >>> (i10 - i8))) & aVar.f9069c]);
            i8 += i7;
        }
        Character ch = this.f9077b;
        if (ch != null) {
            while (i8 < aVar.f9071f * 8) {
                sb.append(ch.charValue());
                i8 += i7;
            }
        }
    }

    public void c(StringBuilder sb, byte[] bArr, int i4) {
        int i5 = 0;
        a.s(0, i4, bArr.length);
        while (i5 < i4) {
            a aVar = this.f9076a;
            b(sb, bArr, i5, Math.min(aVar.f9071f, i4 - i5));
            i5 += aVar.f9071f;
        }
    }

    public final CharSequence d(CharSequence charSequence) {
        charSequence.getClass();
        Character ch = this.f9077b;
        if (ch == null) {
            return charSequence;
        }
        char cCharValue = ch.charValue();
        int length = charSequence.length() - 1;
        while (length >= 0 && charSequence.charAt(length) == cCharValue) {
            length--;
        }
        return charSequence.subSequence(0, length + 1);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (this.f9076a.equals(eVar.f9076a) && Objects.equals(this.f9077b, eVar.f9077b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f9076a.hashCode() ^ Objects.hashCode(this.f9077b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BaseEncoding.");
        a aVar = this.f9076a;
        sb.append(aVar);
        if (8 % aVar.d != 0) {
            Character ch = this.f9077b;
            if (ch == null) {
                sb.append(".omitPadding()");
            } else {
                sb.append(".withPadChar('");
                sb.append(ch);
                sb.append("')");
            }
        }
        return sb.toString();
    }

    public e(String str, String str2) {
        this(new a(str, str2.toCharArray()), (Character) '=');
    }
}

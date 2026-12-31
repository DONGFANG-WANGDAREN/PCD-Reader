package p025f1;

import X.s;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f5312c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");
    public static final Pattern d = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f5313a = new s();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final StringBuilder f5314b = new StringBuilder();

    public static String a(s sVar, StringBuilder sb) {
        boolean z4 = false;
        sb.setLength(0);
        int i4 = sVar.f2799b;
        int i5 = sVar.f2800c;
        while (i4 < i5 && !z4) {
            char c5 = (char) sVar.f2798a[i4];
            if ((c5 < 'A' || c5 > 'Z') && ((c5 < 'a' || c5 > 'z') && !((c5 >= '0' && c5 <= '9') || c5 == '#' || c5 == '-' || c5 == '.' || c5 == '_'))) {
                z4 = true;
            } else {
                i4++;
                sb.append(c5);
            }
        }
        sVar.N(i4 - sVar.f2799b);
        return sb.toString();
    }

    public static String b(s sVar, StringBuilder sb) {
        c(sVar);
        if (sVar.a() == 0) {
            return null;
        }
        String strA = a(sVar, sb);
        if (!strA.isEmpty()) {
            return strA;
        }
        return "" + ((char) sVar.z());
    }

    public static void c(s sVar) {
        while (true) {
            for (boolean z4 = true; sVar.a() > 0 && z4; z4 = false) {
                int i4 = sVar.f2799b;
                byte[] bArr = sVar.f2798a;
                byte b5 = bArr[i4];
                char c5 = (char) b5;
                if (c5 == '\t' || c5 == '\n' || c5 == '\f' || c5 == '\r' || c5 == ' ') {
                    sVar.N(1);
                } else {
                    int i5 = sVar.f2800c;
                    int i6 = i4 + 2;
                    if (i6 <= i5) {
                        int i7 = i4 + 1;
                        if (b5 == 47 && bArr[i7] == 42) {
                            while (true) {
                                int i8 = i6 + 1;
                                if (i8 >= i5) {
                                    break;
                                }
                                if (((char) bArr[i6]) == '*' && ((char) bArr[i8]) == '/') {
                                    i6 += 2;
                                    i5 = i6;
                                } else {
                                    i6 = i8;
                                }
                            }
                            sVar.N(i5 - sVar.f2799b);
                        }
                    }
                }
            }
            return;
        }
    }
}

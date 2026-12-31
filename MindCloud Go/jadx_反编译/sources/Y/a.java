package Y;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3015b;

    public /* synthetic */ a(String str, int i4) {
        this.f3014a = i4;
        this.f3015b = str;
    }

    public static a c(X.s sVar) {
        String str;
        sVar.N(2);
        int iZ = sVar.z();
        int i4 = iZ >> 1;
        int iZ2 = ((sVar.z() >> 3) & 31) | ((iZ & 1) << 5);
        if (i4 == 4 || i4 == 5 || i4 == 7 || i4 == 8) {
            str = "dvhe";
        } else if (i4 == 9) {
            str = "dvav";
        } else {
            if (i4 != 10) {
                return null;
            }
            str = "dav1";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(i4 < 10 ? ".0" : ".");
        sb.append(i4);
        sb.append(iZ2 < 10 ? ".0" : ".");
        sb.append(iZ2);
        return new a(sb.toString(), 0);
    }

    public static CharSequence d(Object obj) {
        Objects.requireNonNull(obj);
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }

    public void a(StringBuilder sb, Iterator it) {
        try {
            if (it.hasNext()) {
                sb.append(d(it.next()));
                while (it.hasNext()) {
                    sb.append((CharSequence) this.f3015b);
                    sb.append(d(it.next()));
                }
            }
        } catch (IOException e5) {
            throw new AssertionError(e5);
        }
    }

    public String b(List list) {
        Iterator it = list.iterator();
        StringBuilder sb = new StringBuilder();
        a(sb, it);
        return sb.toString();
    }

    public String toString() {
        switch (this.f3014a) {
            case 1:
                return "<" + this.f3015b + '>';
            default:
                return super.toString();
        }
    }

    public a(String str) {
        this.f3014a = 2;
        str.getClass();
        this.f3015b = str;
    }
}

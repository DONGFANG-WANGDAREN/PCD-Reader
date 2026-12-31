package p104z0;

import N0.e;
import N0.k;
import U.E;
import U.F;
import X.G;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p091v2.I;

/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f9377c = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9378a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9379b = -1;

    public final boolean a(String str) {
        Matcher matcher = f9377c.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            String strGroup = matcher.group(1);
            String str2 = G.f2730a;
            int i4 = Integer.parseInt(strGroup, 16);
            int i5 = Integer.parseInt(matcher.group(2), 16);
            if (i4 <= 0 && i5 <= 0) {
                return false;
            }
            this.f9378a = i4;
            this.f9379b = i5;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x008d  */
    public final void b(F f3) {
        E e5;
        f3.getClass();
        p091v2.F fI = I.i();
        E[] eArr = f3.f2074a;
        int length = eArr.length;
        int i4 = 0;
        while (true) {
            E e6 = null;
            if (i4 >= length) {
                break;
            }
            E e7 = eArr[i4];
            if (e.class.isAssignableFrom(e7.getClass())) {
                E e8 = (E) e.class.cast(e7);
                if (((e) e8).f1269c.equals("iTunSMPB")) {
                    e6 = e8;
                }
            }
            if (e6 != null) {
                fI.b(e6);
            }
            i4++;
        }
        p091v2.G gListIterator = fI.f().listIterator(0);
        while (gListIterator.hasNext()) {
            if (a(((e) gListIterator.next()).d)) {
                return;
            }
        }
        p091v2.F fI2 = I.i();
        for (E e9 : eArr) {
            if (k.class.isAssignableFrom(e9.getClass())) {
                e5 = (E) k.class.cast(e9);
                k kVar = (k) e5;
                if (!(kVar.f1280b.equals("com.apple.iTunes") && kVar.f1281c.equals("iTunSMPB"))) {
                    e5 = null;
                }
            } else {
                e5 = null;
            }
            if (e5 != null) {
                fI2.b(e5);
            }
        }
        p091v2.G gListIterator2 = fI2.f().listIterator(0);
        while (gListIterator2.hasNext() && !a(((k) gListIterator2.next()).d)) {
        }
    }
}

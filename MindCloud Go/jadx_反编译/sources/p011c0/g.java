package p011c0;

import U.S;
import U.T;
import p072r0.B;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f4431c;
    public final B d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4432e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f4433f;
    public final /* synthetic */ h g;

    public g(h hVar, String str, int i4, B b5) {
        this.g = hVar;
        this.f4429a = str;
        this.f4430b = i4;
        this.f4431c = b5 == null ? -1L : b5.d;
        if (b5 == null || !b5.b()) {
            return;
        }
        this.d = b5;
    }

    public final boolean a(a aVar) {
        B b5 = aVar.d;
        T t4 = aVar.f4406b;
        if (b5 == null) {
            return this.f4430b != aVar.f4407c;
        }
        long j4 = this.f4431c;
        if (j4 == -1) {
            return false;
        }
        if (b5.d > j4) {
            return true;
        }
        B b6 = this.d;
        if (b6 == null) {
            return false;
        }
        int i4 = b6.f8059b;
        int iB = t4.b(b5.f8058a);
        int iB2 = t4.b(b6.f8058a);
        if (b5.d < b6.d || iB < iB2) {
            return false;
        }
        if (iB > iB2) {
            return true;
        }
        if (!b5.b()) {
            int i5 = b5.f8061e;
            return i5 == -1 || i5 > i4;
        }
        int i6 = b5.f8059b;
        int i7 = b5.f8060c;
        if (i6 <= i4) {
            return i6 == i4 && i7 > b6.f8060c;
        }
        return true;
    }

    public final boolean b(T t4, T t5) {
        B b5;
        int i4 = this.f4430b;
        if (i4 < t4.o()) {
            h hVar = this.g;
            S s4 = hVar.f4436a;
            t4.n(i4, s4);
            int i5 = s4.n;
            while (true) {
                if (i5 > s4.f2114o) {
                    i4 = -1;
                    break;
                }
                int iB = t5.b(t4.l(i5));
                if (iB != -1) {
                    i4 = t5.f(iB, hVar.f4437b, false).f2098c;
                    break;
                }
                i5++;
            }
        } else if (i4 >= t5.o()) {
            i4 = -1;
            break;
        }
        this.f4430b = i4;
        return i4 != -1 && ((b5 = this.d) == null || t5.b(b5.f8058a) != -1);
    }
}

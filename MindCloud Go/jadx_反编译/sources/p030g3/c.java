package p030g3;

import L1.g;
import M.i;
import Y2.b;
import h3.w;
import java.util.Locale;
import java.util.TreeSet;
import p053n0.C0288i;
import p053n0.C0289j;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5661b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f5662c;
    public final Object d;

    public c(b bVar) {
        B2.b bVar2 = new B2.b(bVar, "flutter/lifecycle", w.f5987b, (g) null);
        this.f5660a = 0;
        this.f5661b = 0;
        this.f5662c = true;
        this.d = bVar2;
    }

    public static int b(int i4, int i5) {
        int iMin;
        int i6 = i4 - i5;
        if (Math.abs(i6) <= 1000 || (iMin = (Math.min(i4, i5) - Math.max(i4, i5)) + 65535) >= 1000) {
            return i6;
        }
        return i4 < i5 ? iMin : -iMin;
    }

    public synchronized void a(C0289j c0289j) {
        this.f5660a = c0289j.f7430a.f7427c;
        ((TreeSet) this.d).add(c0289j);
    }

    public synchronized C0288i c(long j4) {
        if (((TreeSet) this.d).isEmpty()) {
            return null;
        }
        C0289j c0289j = (C0289j) ((TreeSet) this.d).first();
        int i4 = c0289j.f7430a.f7427c;
        if (i4 != C0288i.a(this.f5661b) && j4 < c0289j.f7431b) {
            return null;
        }
        ((TreeSet) this.d).pollFirst();
        this.f5661b = i4;
        return c0289j.f7430a;
    }

    public synchronized void d() {
        ((TreeSet) this.d).clear();
        this.f5662c = false;
        this.f5661b = -1;
        this.f5660a = -1;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0029  */
    public void e(int i4, boolean z4) {
        int i5;
        String str;
        int i6 = this.f5660a;
        if (i6 == i4 && z4 == this.f5662c) {
            return;
        }
        if (i4 == 0 && i6 == 0) {
            this.f5662c = z4;
            return;
        }
        int iA = i.a(i4);
        if (iA != 0) {
            if (iA == 1) {
                i5 = z4 ? 2 : 3;
            } else if (iA == 2 || iA == 3 || iA == 4) {
                i5 = i4;
            } else {
                i5 = 0;
            }
        } else {
            i5 = i4;
        }
        this.f5660a = i4;
        this.f5662c = z4;
        if (i5 == this.f5661b) {
            return;
        }
        StringBuilder sb = new StringBuilder("AppLifecycleState.");
        if (i5 == 1) {
            str = "DETACHED";
        } else if (i5 == 2) {
            str = "RESUMED";
        } else if (i5 == 3) {
            str = "INACTIVE";
        } else if (i5 == 4) {
            str = "HIDDEN";
        } else {
            if (i5 != 5) {
                throw null;
            }
            str = "PAUSED";
        }
        sb.append(str.toLowerCase(Locale.ROOT));
        ((B2.b) this.d).n(sb.toString(), null);
        this.f5661b = i5;
    }

    public c() {
        this.d = new TreeSet(new B.c(7));
        d();
    }
}

package p006b0;

import U.C0091p;
import android.text.TextUtils;
import p000a.a;

/* JADX INFO: renamed from: b0.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0169d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0091p f4173b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0091p f4174c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4175e;

    public C0169d(String str, C0091p c0091p, C0091p c0091p2, int i4, int i5) {
        a.i(i4 == 0 || i5 == 0);
        a.i(true ^ TextUtils.isEmpty(str));
        this.f4172a = str;
        c0091p.getClass();
        this.f4173b = c0091p;
        c0091p2.getClass();
        this.f4174c = c0091p2;
        this.d = i4;
        this.f4175e = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0169d.class == obj.getClass()) {
            C0169d c0169d = (C0169d) obj;
            if (this.d == c0169d.d && this.f4175e == c0169d.f4175e && this.f4172a.equals(c0169d.f4172a) && this.f4173b.equals(c0169d.f4173b) && this.f4174c.equals(c0169d.f4174c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f4174c.hashCode() + ((this.f4173b.hashCode() + ((this.f4172a.hashCode() + ((((527 + this.d) * 31) + this.f4175e) * 31)) * 31)) * 31);
    }
}

package p015d0;

import U.C0079d;
import java.util.Objects;

/* JADX INFO: renamed from: d0.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0203m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4855b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4856c;
    public final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f4857e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4858f;
    public final C0079d g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f4859h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f4860i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f4861j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f4862k;

    public C0203m(C0202l c0202l) {
        this.f4854a = c0202l.f4845a;
        this.f4855b = c0202l.f4846b;
        this.f4856c = c0202l.f4847c;
        this.d = c0202l.d;
        this.f4857e = c0202l.f4848e;
        this.f4858f = c0202l.f4849f;
        this.g = c0202l.g;
        this.f4859h = c0202l.f4850h;
        this.f4860i = c0202l.f4851i;
        this.f4861j = c0202l.f4852j;
        this.f4862k = c0202l.f4853k;
    }

    public final C0202l a() {
        C0202l c0202l = new C0202l();
        c0202l.f4845a = this.f4854a;
        c0202l.f4846b = this.f4855b;
        c0202l.f4847c = this.f4856c;
        c0202l.d = this.d;
        c0202l.f4848e = this.f4857e;
        c0202l.f4849f = this.f4858f;
        c0202l.g = this.g;
        c0202l.f4850h = this.f4859h;
        c0202l.f4851i = this.f4860i;
        c0202l.f4852j = this.f4861j;
        c0202l.f4853k = this.f4862k;
        return c0202l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0203m.class != obj.getClass()) {
            return false;
        }
        C0203m c0203m = (C0203m) obj;
        return this.f4854a == c0203m.f4854a && this.f4855b == c0203m.f4855b && this.f4856c == c0203m.f4856c && this.d == c0203m.d && this.f4857e == c0203m.f4857e && this.f4858f == c0203m.f4858f && this.f4859h == c0203m.f4859h && this.f4860i == c0203m.f4860i && this.f4861j == c0203m.f4861j && this.f4862k == c0203m.f4862k && this.g.equals(c0203m.g);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f4854a), Integer.valueOf(this.f4855b), Integer.valueOf(this.f4856c), Boolean.valueOf(this.d), Boolean.valueOf(this.f4857e), Integer.valueOf(this.f4858f), this.g, Integer.valueOf(this.f4859h), Integer.valueOf(this.f4860i), Boolean.valueOf(this.f4862k), Boolean.valueOf(this.f4861j));
    }
}

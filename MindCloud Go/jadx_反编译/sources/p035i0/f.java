package p035i0;

import B.c;
import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import p000a.a;
import p091v2.I;
import p091v2.a0;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uri f6067b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Uri f6068c;
    public final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f6069e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f6070f;
    public final long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f6071h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f6072i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f6073j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f6074k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final I f6075l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final I f6076m;
    public final a0 n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f6077o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final String f6078p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final String f6079q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final long f6080r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final long f6081s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final String f6082t;

    public f(String str, Uri uri, Uri uri2, long j4, long j5, long j6, long j7, ArrayList arrayList, boolean z4, long j8, long j9, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, boolean z5, String str2, String str3, long j10, long j11, String str4) {
        a.i((uri == null || uri2 == null) && !(uri == null && uri2 == null));
        this.f6066a = str;
        this.f6067b = uri;
        this.f6068c = uri2;
        this.d = j4;
        this.f6069e = j5;
        this.f6070f = j6;
        this.g = j7;
        this.f6071h = arrayList;
        this.f6072i = z4;
        this.f6073j = j8;
        this.f6074k = j9;
        this.f6075l = I.j(arrayList2);
        this.f6076m = I.j(arrayList3);
        this.n = I.p(new c(5), arrayList4);
        this.f6077o = z5;
        this.f6078p = str2;
        this.f6079q = str3;
        this.f6080r = j10;
        this.f6081s = j11;
        this.f6082t = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.d == fVar.d && this.f6069e == fVar.f6069e && this.f6070f == fVar.f6070f && this.g == fVar.g && this.f6072i == fVar.f6072i && this.f6073j == fVar.f6073j && this.f6074k == fVar.f6074k && this.f6077o == fVar.f6077o && this.f6080r == fVar.f6080r && this.f6081s == fVar.f6081s && Objects.equals(this.f6066a, fVar.f6066a) && Objects.equals(this.f6067b, fVar.f6067b) && Objects.equals(this.f6068c, fVar.f6068c) && Objects.equals(this.f6071h, fVar.f6071h) && Objects.equals(this.f6075l, fVar.f6075l) && Objects.equals(this.f6076m, fVar.f6076m) && Objects.equals(this.n, fVar.n) && Objects.equals(this.f6078p, fVar.f6078p) && Objects.equals(this.f6079q, fVar.f6079q) && Objects.equals(this.f6082t, fVar.f6082t);
    }

    public final int hashCode() {
        return Objects.hash(this.f6066a, this.f6067b, this.f6068c, Long.valueOf(this.d), Long.valueOf(this.f6069e), Long.valueOf(this.f6070f), Long.valueOf(this.g), this.f6071h, Boolean.valueOf(this.f6072i), Long.valueOf(this.f6073j), Long.valueOf(this.f6074k), this.f6075l, this.f6076m, this.n, Boolean.valueOf(this.f6077o), this.f6078p, this.f6079q, Long.valueOf(this.f6080r), Long.valueOf(this.f6081s), this.f6082t);
    }
}

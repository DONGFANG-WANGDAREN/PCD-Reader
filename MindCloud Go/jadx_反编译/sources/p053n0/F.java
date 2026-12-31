package p053n0;

import X.G;
import android.net.Uri;
import java.util.Objects;
import p091v2.a0;
import p091v2.f0;
import p091v2.r;

/* JADX INFO: loaded from: classes.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f0 f7361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a0 f7362b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f7363c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f7364e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f7365f;
    public final Uri g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f7366h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f7367i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f7368j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f7369k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f7370l;

    public F(E e5) {
        this.f7361a = f0.a(e5.f7351a);
        this.f7362b = e5.f7352b.f();
        String str = e5.d;
        String str2 = G.f2730a;
        this.f7363c = str;
        this.d = e5.f7354e;
        this.f7364e = e5.f7355f;
        this.g = e5.g;
        this.f7366h = e5.f7356h;
        this.f7365f = e5.f7353c;
        this.f7367i = e5.f7357i;
        this.f7368j = e5.f7359k;
        this.f7369k = e5.f7360l;
        this.f7370l = e5.f7358j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || F.class != obj.getClass()) {
            return false;
        }
        F f3 = (F) obj;
        if (this.f7365f != f3.f7365f) {
            return false;
        }
        f0 f0Var = f3.f7361a;
        f0 f0Var2 = this.f7361a;
        f0Var2.getClass();
        return r.f(f0Var2, f0Var) && this.f7362b.equals(f3.f7362b) && Objects.equals(this.d, f3.d) && Objects.equals(this.f7363c, f3.f7363c) && Objects.equals(this.f7364e, f3.f7364e) && Objects.equals(this.f7370l, f3.f7370l) && Objects.equals(this.g, f3.g) && Objects.equals(this.f7368j, f3.f7368j) && Objects.equals(this.f7369k, f3.f7369k) && Objects.equals(this.f7366h, f3.f7366h) && Objects.equals(this.f7367i, f3.f7367i);
    }

    public final int hashCode() {
        int iHashCode = (this.f7362b.hashCode() + ((this.f7361a.hashCode() + 217) * 31)) * 31;
        String str = this.d;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f7363c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f7364e;
        int iHashCode4 = (((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.f7365f) * 31;
        String str4 = this.f7370l;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Uri uri = this.g;
        int iHashCode6 = (iHashCode5 + (uri == null ? 0 : uri.hashCode())) * 31;
        String str5 = this.f7368j;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f7369k;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f7366h;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.f7367i;
        return iHashCode9 + (str8 != null ? str8.hashCode() : 0);
    }
}

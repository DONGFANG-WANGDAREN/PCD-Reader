package p053n0;

import java.util.Objects;
import p091v2.f0;
import p091v2.r;

/* JADX INFO: renamed from: n0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0282c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7392b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f7393c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f7394e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f7395f;
    public final String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f7396h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final f0 f7397i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C0281b f7398j;

    public C0282c(C0280a c0280a, f0 f0Var, C0281b c0281b) {
        this.f7391a = c0280a.f7381a;
        this.f7392b = c0280a.f7382b;
        this.f7393c = c0280a.f7383c;
        this.d = c0280a.d;
        this.f7395f = c0280a.g;
        this.g = c0280a.f7386h;
        this.f7394e = c0280a.f7385f;
        this.f7396h = c0280a.f7387i;
        this.f7397i = f0Var;
        this.f7398j = c0281b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0282c.class == obj.getClass()) {
            C0282c c0282c = (C0282c) obj;
            if (this.f7391a.equals(c0282c.f7391a) && this.f7392b == c0282c.f7392b && this.f7393c.equals(c0282c.f7393c) && this.d == c0282c.d && this.f7394e == c0282c.f7394e) {
                f0 f0Var = c0282c.f7397i;
                f0 f0Var2 = this.f7397i;
                f0Var2.getClass();
                if (r.f(f0Var2, f0Var) && this.f7398j.equals(c0282c.f7398j) && Objects.equals(this.f7395f, c0282c.f7395f) && Objects.equals(this.g, c0282c.g) && Objects.equals(this.f7396h, c0282c.f7396h)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f7398j.hashCode() + ((this.f7397i.hashCode() + ((((((this.f7393c.hashCode() + ((((this.f7391a.hashCode() + 217) * 31) + this.f7392b) * 31)) * 31) + this.d) * 31) + this.f7394e) * 31)) * 31)) * 31;
        String str = this.f7395f;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.g;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f7396h;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }
}

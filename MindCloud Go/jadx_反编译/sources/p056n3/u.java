package p056n3;

import k2.a;

/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f7645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t f7646b;

    public u(v vVar, t tVar) {
        this.f7645a = vVar;
        this.f7646b = tVar;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !obj.getClass().equals(u.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        u uVar = (u) obj;
        return a.k(this.f7645a, uVar.f7645a) && a.k(this.f7646b, uVar.f7646b);
    }

    public final int hashCode() {
        return a.l(this.f7646b) + ((a.l(this.f7645a) + (u.class.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SourceSpecification(type=" + this.f7645a + ", camera=" + this.f7646b + ")";
    }
}

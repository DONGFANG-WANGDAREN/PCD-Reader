package B0;

import X.AbstractC0126a;

/* JADX INFO: loaded from: classes.dex */
public final class f implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f130b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f131c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f132e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f133f;

    public f(int i4, int i5, int i6, int i7, int i8, int i9) {
        this.f129a = i4;
        this.f130b = i5;
        this.f131c = i6;
        this.d = i7;
        this.f132e = i8;
        this.f133f = i9;
    }

    public final int a() {
        int i4 = this.f129a;
        if (i4 == 1935960438) {
            return 2;
        }
        if (i4 == 1935963489) {
            return 1;
        }
        if (i4 == 1937012852) {
            return 3;
        }
        AbstractC0126a.s("AviStreamHeaderChunk", "Found unsupported streamType fourCC: " + Integer.toHexString(i4));
        return -1;
    }

    @Override // B0.a
    public final int getType() {
        return 1752331379;
    }
}

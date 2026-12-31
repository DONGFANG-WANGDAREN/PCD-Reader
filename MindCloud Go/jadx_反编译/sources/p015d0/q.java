package p015d0;

import U.C0091p;

/* JADX INFO: loaded from: classes.dex */
public final class q extends Exception {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f4868k;

    public q(int i4, int i5, int i6, int i7, C0091p c0091p, boolean z4, C0201k c0201k) {
        StringBuilder sb = new StringBuilder("AudioTrack init failed 0 Config(");
        sb.append(i4);
        sb.append(", ");
        sb.append(i5);
        sb.append(", ");
        sb.append(i6);
        sb.append(", ");
        sb.append(i7);
        sb.append(") ");
        sb.append(c0091p);
        sb.append(z4 ? " (recoverable)" : "");
        super(sb.toString(), c0201k);
        this.f4868k = z4;
    }
}

package p043k0;

import U.C0091p;

/* JADX INFO: loaded from: classes.dex */
public final class p extends Exception {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f7173k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f7174l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final n f7175m;
    public final String n;

    public p(C0091p c0091p, u uVar, boolean z4, int i4) {
        this("Decoder init failed: [" + i4 + "], " + c0091p, uVar, c0091p.n, z4, null, "androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_" + (i4 < 0 ? "neg_" : "") + Math.abs(i4));
    }

    public p(String str, Throwable th, String str2, boolean z4, n nVar, String str3) {
        super(str, th);
        this.f7173k = str2;
        this.f7174l = z4;
        this.f7175m = nVar;
        this.n = str3;
    }
}

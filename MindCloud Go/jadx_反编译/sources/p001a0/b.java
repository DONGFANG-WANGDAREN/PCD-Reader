package p001a0;

import T2.d;
import android.media.MediaCodec;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f3317a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f3318b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3319c;
    public int[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f3320e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3321f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3322h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MediaCodec.CryptoInfo f3323i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final d f3324j;

    public b() {
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.f3323i = cryptoInfo;
        this.f3324j = new d(cryptoInfo);
    }
}

package p006b0;

import android.util.Base64;
import p011c0.h;
import p087u2.m;

/* JADX INFO: renamed from: b0.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0177l implements m {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f4261k;

    @Override // p087u2.m
    public final Object get() {
        switch (this.f4261k) {
            case 0:
                return new C0172g();
            case 1:
                byte[] bArr = new byte[12];
                h.f4435i.nextBytes(bArr);
                return Base64.encodeToString(bArr, 10);
            case 2:
                throw new IllegalStateException();
            default:
                try {
                    return Class.forName("androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder");
                } catch (Exception e5) {
                    throw new IllegalStateException(e5);
                }
        }
    }
}

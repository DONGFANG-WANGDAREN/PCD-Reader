package p043k0;

import android.os.Build;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements v {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final i f7160k = new i();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final i f7161l = new i();

    public List a(String str, boolean z4, boolean z5) {
        return w.e(str, z4, z5);
    }

    @Override // p043k0.v
    public int b(Object obj) {
        String str = ((n) obj).f7163a;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (Build.VERSION.SDK_INT >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }
}

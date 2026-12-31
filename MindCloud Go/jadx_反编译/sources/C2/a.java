package C2;

import K3.i;
import android.app.Activity;
import h3.s;
import io.sentry.protocol.App;

/* JADX INFO: loaded from: classes.dex */
public final class a implements s {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public B2.a f222k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Activity f223l;

    @Override // h3.s
    public final boolean b(int i4, String[] strArr, int[] iArr) {
        B2.a aVar;
        i.e(strArr, App.JsonKeys.APP_PERMISSIONS);
        i.e(iArr, "grantResults");
        boolean z4 = false;
        if (i4 != 1001 || (aVar = this.f222k) == null) {
            return false;
        }
        if (iArr.length != 0 && iArr[0] == 0) {
            z4 = true;
        }
        aVar.f160a.c(Boolean.valueOf(z4));
        this.f222k = null;
        return true;
    }
}

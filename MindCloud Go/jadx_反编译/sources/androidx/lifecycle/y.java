package androidx.lifecycle;

import android.app.Activity;

/* JADX INFO: loaded from: classes.dex */
public abstract class y {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Activity activity, j jVar) {
        s sVarB;
        K3.i.e(jVar, "event");
        if (!(activity instanceof q) || (sVarB = ((q) activity).b()) == null) {
            return;
        }
        sVarB.e(jVar);
    }
}

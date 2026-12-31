package p042k;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class I0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f6940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f6941b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f6942c;
    public Object d;

    public Bundle a(String str) {
        if (!this.f6941b) {
            throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        }
        Bundle bundle = (Bundle) this.d;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle.getBundle(str);
        Bundle bundle3 = (Bundle) this.d;
        if (bundle3 != null) {
            bundle3.remove(str);
        }
        Bundle bundle4 = (Bundle) this.d;
        if (bundle4 != null && !bundle4.isEmpty()) {
            return bundle2;
        }
        this.d = null;
        return bundle2;
    }
}

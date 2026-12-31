package W;

import X.G;
import android.os.Bundle;
import android.text.Spanned;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f2548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f2549b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f2550c;
    public static final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f2551e;

    static {
        String str = G.f2730a;
        f2548a = Integer.toString(0, 36);
        f2549b = Integer.toString(1, 36);
        f2550c = Integer.toString(2, 36);
        d = Integer.toString(3, 36);
        f2551e = Integer.toString(4, 36);
    }

    public static Bundle a(Spanned spanned, Object obj, int i4, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putInt(f2548a, spanned.getSpanStart(obj));
        bundle2.putInt(f2549b, spanned.getSpanEnd(obj));
        bundle2.putInt(f2550c, spanned.getSpanFlags(obj));
        bundle2.putInt(d, i4);
        if (bundle != null) {
            bundle2.putBundle(f2551e, bundle);
        }
        return bundle2;
    }
}

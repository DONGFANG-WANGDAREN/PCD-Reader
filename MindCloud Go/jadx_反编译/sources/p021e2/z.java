package p021e2;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class z {
    public static final Uri d = new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").build();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f5225c;

    public z(String str, boolean z4) {
        s.c(str);
        this.f5223a = str;
        s.c("com.google.android.gms");
        this.f5224b = "com.google.android.gms";
        this.f5225c = z4;
    }

    public final Intent a(Context context) {
        Bundle bundleCall;
        Intent intent = null;
        String str = this.f5223a;
        if (str == null) {
            return new Intent().setComponent(null);
        }
        if (this.f5225c) {
            Bundle bundle = new Bundle();
            bundle.putString("serviceActionBundleKey", str);
            try {
                bundleCall = context.getContentResolver().call(d, "serviceIntentCall", (String) null, bundle);
            } catch (IllegalArgumentException e5) {
                Log.w("ConnectionStatusConfig", "Dynamic intent resolution failed: ".concat(e5.toString()));
                bundleCall = null;
            }
            intent = bundleCall != null ? (Intent) bundleCall.getParcelable("serviceResponseIntentKey") : null;
            if (intent == null) {
                Log.w("ConnectionStatusConfig", "Dynamic lookup for intent failed for action: ".concat(String.valueOf(str)));
            }
        }
        return intent == null ? new Intent(str).setPackage(this.f5224b) : intent;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return s.f(this.f5223a, zVar.f5223a) && s.f(this.f5224b, zVar.f5224b) && s.f(null, null) && this.f5225c == zVar.f5225c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f5223a, this.f5224b, null, 4225, Boolean.valueOf(this.f5225c)});
    }

    public final String toString() {
        String str = this.f5223a;
        if (str != null) {
            return str;
        }
        s.d(null);
        throw null;
    }
}

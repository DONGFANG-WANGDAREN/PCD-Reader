package L2;

import android.app.NotificationChannel;
import android.media.AudioFocusRequest;
import android.net.NetworkSpecifier;
import java.util.Locale;

/* JADX INFO: renamed from: L2.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0061l {
    public static /* synthetic */ NotificationChannel C(String str) {
        return new NotificationChannel("com.google.android.gms.availability", str, 4);
    }

    public static /* synthetic */ void D() {
    }

    public static /* synthetic */ NotificationChannel d(String str) {
        return new NotificationChannel("odin_capture", str, 2);
    }

    public static /* synthetic */ AudioFocusRequest.Builder g(int i4) {
        return new AudioFocusRequest.Builder(i4);
    }

    public static /* bridge */ /* synthetic */ AudioFocusRequest m(Object obj) {
        return (AudioFocusRequest) obj;
    }

    public static /* bridge */ /* synthetic */ NetworkSpecifier n(Object obj) {
        return (NetworkSpecifier) obj;
    }

    public static /* synthetic */ Locale.LanguageRange p(String str) {
        return new Locale.LanguageRange(str);
    }

    public static /* synthetic */ void r() {
    }
}

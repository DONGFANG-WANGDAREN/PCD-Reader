package E;

import android.net.wifi.WifiNetworkSpecifier;
import android.net.wifi.WifiNetworkSuggestion;
import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class L {
    public static /* synthetic */ WifiNetworkSpecifier.Builder c() {
        return new WifiNetworkSpecifier.Builder();
    }

    public static /* synthetic */ WifiNetworkSuggestion.Builder e() {
        return new WifiNetworkSuggestion.Builder();
    }

    public static /* bridge */ /* synthetic */ WifiNetworkSuggestion f(Object obj) {
        return (WifiNetworkSuggestion) obj;
    }

    public static /* synthetic */ WindowInsets.Builder g() {
        return new WindowInsets.Builder();
    }

    public static /* synthetic */ WindowInsets.Builder h(WindowInsets windowInsets) {
        return new WindowInsets.Builder(windowInsets);
    }
}

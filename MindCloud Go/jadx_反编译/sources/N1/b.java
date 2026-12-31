package N1;

import android.app.ApplicationExitInfo;
import android.media.RouteDiscoveryPreference;
import android.view.WindowInsetsAnimation;
import android.view.accessibility.AccessibilityNodeInfo;
import p091v2.a0;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class b {
    public static /* synthetic */ AccessibilityNodeInfo.CollectionInfo C(int i4) {
        return new AccessibilityNodeInfo.CollectionInfo(1, i4, false);
    }

    public static /* synthetic */ AccessibilityNodeInfo.CollectionItemInfo D(int i4, boolean z4) {
        return new AccessibilityNodeInfo.CollectionItemInfo(0, 1, i4, 1, z4);
    }

    public static /* bridge */ /* synthetic */ ApplicationExitInfo g(Object obj) {
        return (ApplicationExitInfo) obj;
    }

    public static /* synthetic */ RouteDiscoveryPreference.Builder j(a0 a0Var) {
        return new RouteDiscoveryPreference.Builder(a0Var, false);
    }

    public static /* bridge */ /* synthetic */ WindowInsetsAnimation m(Object obj) {
        return (WindowInsetsAnimation) obj;
    }

    public static /* synthetic */ AccessibilityNodeInfo.CollectionInfo n(int i4) {
        return new AccessibilityNodeInfo.CollectionInfo(i4, 1, false);
    }

    public static /* synthetic */ AccessibilityNodeInfo.CollectionItemInfo o(int i4, boolean z4) {
        return new AccessibilityNodeInfo.CollectionItemInfo(i4, 1, 0, 1, z4);
    }

    public static /* synthetic */ void v() {
    }
}

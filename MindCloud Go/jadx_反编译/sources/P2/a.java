package P2;

import android.app.ActivityManager;
import android.view.DisplayCutout;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class a {
    public static /* synthetic */ ActivityManager.TaskDescription a(int i4, String str) {
        return new ActivityManager.TaskDescription(str, 0, i4);
    }

    public static /* bridge */ /* synthetic */ DisplayCutout f(Object obj) {
        return (DisplayCutout) obj;
    }

    public static /* bridge */ /* synthetic */ boolean o(Object obj) {
        return obj instanceof DisplayCutout;
    }
}

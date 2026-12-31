package io.flutter.view;

import android.os.Build;
import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: loaded from: classes.dex */
public final class v extends L1.g {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f6540m;

    public /* synthetic */ v(int i4) {
        this.f6540m = i4;
    }

    @Override // L1.g
    public final void f(AccessibilityNodeInfo accessibilityNodeInfo, n nVar) {
        float f3;
        float f5;
        switch (this.f6540m) {
            case 0:
                accessibilityNodeInfo.setClassName("android.widget.Spinner");
                accessibilityNodeInfo.setCanOpenPopup(true);
                break;
            case 1:
                accessibilityNodeInfo.setClassName("android.widget.Spinner");
                accessibilityNodeInfo.setCanOpenPopup(true);
                break;
            default:
                accessibilityNodeInfo.setClassName("android.widget.ProgressBar");
                if (nVar.f6500r != null) {
                    String str = nVar.f6457C;
                    if (str != null) {
                        try {
                            f3 = Float.parseFloat(str);
                        } catch (NumberFormatException unused) {
                            f3 = Float.NEGATIVE_INFINITY;
                        }
                    } else {
                        f3 = Float.NEGATIVE_INFINITY;
                    }
                    String str2 = nVar.f6458D;
                    if (str2 != null) {
                        try {
                            f5 = Float.parseFloat(str2);
                        } catch (NumberFormatException unused2) {
                            f5 = Float.POSITIVE_INFINITY;
                        }
                    } else {
                        f5 = Float.POSITIVE_INFINITY;
                    }
                    try {
                        accessibilityNodeInfo.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, f3, f5, Float.parseFloat(nVar.f6500r)));
                        break;
                    } catch (NumberFormatException unused3) {
                        if (Build.VERSION.SDK_INT >= 36) {
                            accessibilityNodeInfo.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(3, 0.0f, 0.0f, 0.0f));
                            return;
                        }
                        accessibilityNodeInfo.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, 0.0f, 0.0f, 0.0f));
                    }
                }
                break;
        }
    }
}

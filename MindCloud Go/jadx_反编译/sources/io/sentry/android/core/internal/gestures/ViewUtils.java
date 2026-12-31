package io.sentry.android.core.internal.gestures;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.internal.gestures.GestureTargetLocator;
import io.sentry.internal.gestures.UiElement;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ViewUtils {
    private static final int[] coordinates = new int[2];

    public static UiElement findTarget(SentryAndroidOptions sentryAndroidOptions, View view, float f3, float f5, UiElement.Type type) {
        List<GestureTargetLocator> gestureTargetLocators = sentryAndroidOptions.getGestureTargetLocators();
        LinkedList linkedList = new LinkedList();
        linkedList.add(view);
        UiElement uiElement = null;
        while (linkedList.size() > 0) {
            View view2 = (View) linkedList.poll();
            if (touchWithinBounds(view2, f3, f5)) {
                if (view2 instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view2;
                    for (int i4 = 0; i4 < viewGroup.getChildCount(); i4++) {
                        linkedList.add(viewGroup.getChildAt(i4));
                    }
                }
                for (int i5 = 0; i5 < gestureTargetLocators.size(); i5++) {
                    UiElement uiElementLocate = gestureTargetLocators.get(i5).locate(view2, f3, f5, type);
                    if (uiElementLocate != null) {
                        if (type == UiElement.Type.CLICKABLE) {
                            uiElement = uiElementLocate;
                        } else if (type == UiElement.Type.SCROLLABLE) {
                            return uiElementLocate;
                        }
                    }
                }
            }
        }
        return uiElement;
    }

    public static String getResourceId(View view) {
        int id = view.getId();
        if (id == -1 || isViewIdGenerated(id)) {
            throw new Resources.NotFoundException();
        }
        Resources resources = view.getContext().getResources();
        return resources != null ? resources.getResourceEntryName(id) : "";
    }

    public static String getResourceIdWithFallback(View view) {
        try {
            return getResourceId(view);
        } catch (Resources.NotFoundException unused) {
            return "0x" + Integer.toString(view.getId(), 16);
        }
    }

    private static boolean isViewIdGenerated(int i4) {
        return ((-16777216) & i4) == 0 && (i4 & 16777215) != 0;
    }

    private static boolean touchWithinBounds(View view, float f3, float f5) {
        if (view == null) {
            return false;
        }
        int[] iArr = coordinates;
        view.getLocationOnScreen(iArr);
        int i4 = iArr[0];
        int i5 = iArr[1];
        return f3 >= ((float) i4) && f3 <= ((float) (i4 + view.getWidth())) && f5 >= ((float) i5) && f5 <= ((float) (i5 + view.getHeight()));
    }
}

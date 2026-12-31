package io.sentry.android.replay.util;

import K3.i;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.VectorDrawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import io.sentry.ILogger;
import io.sentry.SentryEvent;
import io.sentry.SentryMaskingOptions;
import io.sentry.android.replay.viewhierarchy.ComposeViewHierarchyNode;
import io.sentry.android.replay.viewhierarchy.ViewHierarchyNode;
import io.sentry.rrweb.RRWebOptionsEvent;
import java.util.ArrayList;
import java.util.List;
import p092v3.d;
import p097w3.c;

/* JADX INFO: loaded from: classes.dex */
public final class ViewsKt {
    public static final void addOnDrawListenerSafe(View view, ViewTreeObserver.OnDrawListener onDrawListener) {
        i.e(onDrawListener, "listener");
        if (view == null || view.getViewTreeObserver() == null || !view.getViewTreeObserver().isAlive()) {
            return;
        }
        try {
            view.getViewTreeObserver().addOnDrawListener(onDrawListener);
        } catch (IllegalStateException unused) {
        }
    }

    public static final void addOnPreDrawListenerSafe(View view, ViewTreeObserver.OnPreDrawListener onPreDrawListener) {
        i.e(onPreDrawListener, "listener");
        if (view == null || view.getViewTreeObserver() == null || !view.getViewTreeObserver().isAlive()) {
            return;
        }
        try {
            view.getViewTreeObserver().addOnPreDrawListener(onPreDrawListener);
        } catch (IllegalStateException unused) {
        }
    }

    public static final int getTotalPaddingTopSafe(TextView textView) {
        i.e(textView, "<this>");
        try {
            return textView.getTotalPaddingTop();
        } catch (NullPointerException unused) {
            return textView.getExtendedPaddingTop();
        }
    }

    public static final List<Rect> getVisibleRects(TextLayout textLayout, Rect rect, int i4, int i5) {
        i.e(rect, "globalRect");
        if (textLayout == null) {
            return d.h(rect);
        }
        ArrayList arrayList = new ArrayList();
        int lineCount = textLayout.getLineCount();
        for (int i6 = 0; i6 < lineCount; i6++) {
            int lineLeft = (int) textLayout.getLineLeft(i6);
            int lineRight = (int) textLayout.getLineRight(i6);
            int lineTop = textLayout.getLineTop(i6);
            int lineBottom = textLayout.getLineBottom(i6);
            Rect rect2 = new Rect();
            rect2.left = rect.left + i4 + lineLeft;
            rect2.right = rect.left + i4 + lineRight;
            int i7 = rect.top + i5 + lineTop;
            rect2.top = i7;
            rect2.bottom = (lineBottom - lineTop) + i7;
            arrayList.add(rect2);
        }
        return arrayList;
    }

    public static final boolean hasSize(View view) {
        i.e(view, "<this>");
        return view.getWidth() > 0 && view.getHeight() > 0;
    }

    @SuppressLint({"ObsoleteSdkInt", "UseRequiresApi"})
    @TargetApi(21)
    public static final boolean isMaskable(Drawable drawable) {
        if (drawable instanceof InsetDrawable ? true : drawable instanceof ColorDrawable ? true : drawable instanceof VectorDrawable ? true : drawable instanceof GradientDrawable) {
            return false;
        }
        if (!(drawable instanceof BitmapDrawable)) {
            return true;
        }
        Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
        return bitmap != null && !bitmap.isRecycled() && bitmap.getHeight() > 10 && bitmap.getWidth() > 10;
    }

    public static final c isVisibleToUser(View view) {
        i.e(view, "<this>");
        if (!view.isAttachedToWindow()) {
            return new c(Boolean.FALSE, null);
        }
        if (view.getWindowVisibility() != 0) {
            return new c(Boolean.FALSE, null);
        }
        Object parent = view;
        while (parent instanceof View) {
            float transitionAlpha = Build.VERSION.SDK_INT >= 29 ? ((View) parent).getTransitionAlpha() : 1.0f;
            View view2 = (View) parent;
            if (view2.getAlpha() <= 0.0f || transitionAlpha <= 0.0f || view2.getVisibility() != 0) {
                return new c(Boolean.FALSE, null);
            }
            parent = view2.getParent();
        }
        Rect rect = new Rect();
        return new c(Boolean.valueOf(view.getGlobalVisibleRect(rect, new Point())), rect);
    }

    public static final void removeOnDrawListenerSafe(View view, ViewTreeObserver.OnDrawListener onDrawListener) {
        i.e(onDrawListener, "listener");
        if (view == null || view.getViewTreeObserver() == null || !view.getViewTreeObserver().isAlive()) {
            return;
        }
        try {
            view.getViewTreeObserver().removeOnDrawListener(onDrawListener);
        } catch (IllegalStateException unused) {
        }
    }

    public static final void removeOnPreDrawListenerSafe(View view, ViewTreeObserver.OnPreDrawListener onPreDrawListener) {
        i.e(onPreDrawListener, "listener");
        if (view == null || view.getViewTreeObserver() == null || !view.getViewTreeObserver().isAlive()) {
            return;
        }
        try {
            view.getViewTreeObserver().removeOnPreDrawListener(onPreDrawListener);
        } catch (IllegalStateException unused) {
        }
    }

    public static final int toOpaque(int i4) {
        return i4 | (-16777216);
    }

    @SuppressLint({"UseKtx"})
    public static final void traverse(View view, ViewHierarchyNode viewHierarchyNode, SentryMaskingOptions sentryMaskingOptions, ILogger iLogger) {
        i.e(view, "<this>");
        i.e(viewHierarchyNode, "parentNode");
        i.e(sentryMaskingOptions, RRWebOptionsEvent.EVENT_TAG);
        i.e(iLogger, SentryEvent.JsonKeys.LOGGER);
        if ((view instanceof ViewGroup) && !ComposeViewHierarchyNode.INSTANCE.fromView(view, viewHierarchyNode, sentryMaskingOptions, iLogger)) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (viewGroup.getChildCount() == 0) {
                return;
            }
            ArrayList arrayList = new ArrayList(viewGroup.getChildCount());
            int childCount = viewGroup.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = viewGroup.getChildAt(i4);
                if (childAt != null) {
                    ViewHierarchyNode viewHierarchyNodeFromView = ViewHierarchyNode.Companion.fromView(childAt, viewHierarchyNode, viewGroup.indexOfChild(childAt), sentryMaskingOptions);
                    arrayList.add(viewHierarchyNodeFromView);
                    traverse(childAt, viewHierarchyNodeFromView, sentryMaskingOptions, iLogger);
                }
            }
            viewHierarchyNode.setChildren(arrayList);
        }
    }
}

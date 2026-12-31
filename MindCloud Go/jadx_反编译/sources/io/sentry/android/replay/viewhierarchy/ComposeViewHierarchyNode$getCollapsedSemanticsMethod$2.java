package io.sentry.android.replay.viewhierarchy;

import J3.a;
import K3.j;
import androidx.compose.ui.node.LayoutNode;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class ComposeViewHierarchyNode$getCollapsedSemanticsMethod$2 extends j implements a {
    public static final ComposeViewHierarchyNode$getCollapsedSemanticsMethod$2 INSTANCE = new ComposeViewHierarchyNode$getCollapsedSemanticsMethod$2();

    public ComposeViewHierarchyNode$getCollapsedSemanticsMethod$2() {
        super(0);
    }

    @Override // J3.a
    public final Method invoke() {
        try {
            Method declaredMethod = LayoutNode.class.getDeclaredMethod("getCollapsedSemantics$ui_release", null);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }
}

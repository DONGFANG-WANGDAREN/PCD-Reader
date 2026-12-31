package io.sentry.android.replay.viewhierarchy;

import K3.i;
import Q1.a;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeCoordinator;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class SentryLayoutNodeHelper {
    private static Fallback fallback;
    private static Boolean useFallback;
    public static final SentryLayoutNodeHelper INSTANCE = new SentryLayoutNodeHelper();
    public static final int $stable = 8;

    public static final class Fallback {
        private final Method getChildren;
        private final Method getOuterCoordinator;

        public Fallback(Method method, Method method2) {
            this.getChildren = method;
            this.getOuterCoordinator = method2;
        }

        public final Method getGetChildren() {
            return this.getChildren;
        }

        public final Method getGetOuterCoordinator() {
            return this.getOuterCoordinator;
        }
    }

    private SentryLayoutNodeHelper() {
    }

    private final Fallback getFallback() {
        Fallback fallback2 = fallback;
        if (fallback2 != null) {
            return fallback2;
        }
        Fallback fallback3 = new Fallback(tryResolve(LayoutNode.class, "getChildren$ui_release"), tryResolve(LayoutNode.class, "getOuterCoordinator$ui_release"));
        fallback = fallback3;
        return fallback3;
    }

    private final Method tryResolve(Class<?> cls, String str) {
        try {
            Method declaredMethod = cls.getDeclaredMethod(str, null);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    public final List<LayoutNode> getChildren(LayoutNode layoutNode) throws IllegalAccessException, InvocationTargetException {
        i.e(layoutNode, "node");
        Boolean bool = useFallback;
        Boolean bool2 = Boolean.FALSE;
        if (i.a(bool, bool2)) {
            return layoutNode.getChildren$ui();
        }
        if (i.a(bool, Boolean.TRUE)) {
            Method getChildren = getFallback().getGetChildren();
            i.b(getChildren);
            Object objInvoke = getChildren.invoke(layoutNode, null);
            i.c(objInvoke, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.node.LayoutNode>");
            return (List) objInvoke;
        }
        if (bool != null) {
            throw new a();
        }
        try {
            List<LayoutNode> children$ui = layoutNode.getChildren$ui();
            useFallback = bool2;
            return children$ui;
        } catch (NoSuchMethodError unused) {
            useFallback = Boolean.TRUE;
            Method getChildren2 = getFallback().getGetChildren();
            i.b(getChildren2);
            Object objInvoke2 = getChildren2.invoke(layoutNode, null);
            i.c(objInvoke2, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.node.LayoutNode>");
            return (List) objInvoke2;
        }
    }

    public final boolean isTransparent(LayoutNode layoutNode) throws IllegalAccessException, InvocationTargetException {
        i.e(layoutNode, "node");
        Boolean bool = useFallback;
        Boolean bool2 = Boolean.FALSE;
        if (i.a(bool, bool2)) {
            return layoutNode.getOuterCoordinator$ui().isTransparent();
        }
        if (i.a(bool, Boolean.TRUE)) {
            Method getOuterCoordinator = getFallback().getGetOuterCoordinator();
            i.b(getOuterCoordinator);
            Object objInvoke = getOuterCoordinator.invoke(layoutNode, null);
            i.c(objInvoke, "null cannot be cast to non-null type androidx.compose.ui.node.NodeCoordinator");
            return ((NodeCoordinator) objInvoke).isTransparent();
        }
        if (bool != null) {
            throw new a();
        }
        try {
            boolean zIsTransparent = layoutNode.getOuterCoordinator$ui().isTransparent();
            useFallback = bool2;
            return zIsTransparent;
        } catch (NoSuchMethodError unused) {
            useFallback = Boolean.TRUE;
            Method getOuterCoordinator2 = getFallback().getGetOuterCoordinator();
            i.b(getOuterCoordinator2);
            Object objInvoke2 = getOuterCoordinator2.invoke(layoutNode, null);
            i.c(objInvoke2, "null cannot be cast to non-null type androidx.compose.ui.node.NodeCoordinator");
            return ((NodeCoordinator) objInvoke2).isTransparent();
        }
    }
}

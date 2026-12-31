package io.sentry.android.replay;

import K3.i;
import android.annotation.SuppressLint;
import android.util.Log;
import androidx.compose.runtime.internal.StabilityInferred;
import java.lang.reflect.Field;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import p093w.k;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class WindowManagerSpy {
    public static final int $stable;
    public static final WindowManagerSpy INSTANCE = new WindowManagerSpy();
    private static final p097w3.a mViewsField$delegate;
    private static final p097w3.a windowManagerClass$delegate;
    private static final p097w3.a windowManagerInstance$delegate;

    static {
        p097w3.b[] bVarArr = p097w3.b.f9079k;
        windowManagerClass$delegate = k.g(WindowManagerSpy$windowManagerClass$2.INSTANCE);
        windowManagerInstance$delegate = k.g(WindowManagerSpy$windowManagerInstance$2.INSTANCE);
        mViewsField$delegate = k.g(WindowManagerSpy$mViewsField$2.INSTANCE);
        $stable = 8;
    }

    private WindowManagerSpy() {
    }

    private final Field getMViewsField() {
        return (Field) mViewsField$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Class<?> getWindowManagerClass() {
        return (Class) windowManagerClass$delegate.getValue();
    }

    private final Object getWindowManagerInstance() {
        return windowManagerInstance$delegate.getValue();
    }

    @SuppressLint({"PrivateApi", "ObsoleteSdkInt", "DiscouragedPrivateApi"})
    public final void swapWindowManagerGlobalMViews(Function1 function1) {
        Field mViewsField;
        i.e(function1, "swap");
        try {
            Object windowManagerInstance = getWindowManagerInstance();
            if (windowManagerInstance == null || (mViewsField = INSTANCE.getMViewsField()) == null) {
                return;
            }
            Object obj = mViewsField.get(windowManagerInstance);
            i.c(obj, "null cannot be cast to non-null type java.util.ArrayList<android.view.View>{ kotlin.collections.TypeAliasesKt.ArrayList<android.view.View> }");
            mViewsField.set(windowManagerInstance, function1.invoke((ArrayList) obj));
        } catch (Throwable th) {
            Log.w("WindowManagerSpy", th);
        }
    }
}

package io.sentry.android.replay;

import K3.i;
import android.annotation.SuppressLint;
import android.view.View;
import android.view.Window;
import androidx.compose.runtime.internal.StabilityInferred;
import java.lang.reflect.Field;
import p093w.k;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
@SuppressLint({"PrivateApi"})
public final class WindowSpy {
    public static final int $stable;
    public static final WindowSpy INSTANCE = new WindowSpy();
    private static final p097w3.a decorViewClass$delegate;
    private static final p097w3.a windowField$delegate;

    static {
        p097w3.b[] bVarArr = p097w3.b.f9079k;
        decorViewClass$delegate = k.g(WindowSpy$decorViewClass$2.INSTANCE);
        windowField$delegate = k.g(WindowSpy$windowField$2.INSTANCE);
        $stable = 8;
    }

    private WindowSpy() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Class<?> getDecorViewClass() {
        return (Class) decorViewClass$delegate.getValue();
    }

    private final Field getWindowField() {
        return (Field) windowField$delegate.getValue();
    }

    public final Window pullWindow(View view) throws IllegalAccessException {
        Field windowField;
        i.e(view, "maybeDecorView");
        Class<?> decorViewClass = getDecorViewClass();
        if (decorViewClass == null || !decorViewClass.isInstance(view) || (windowField = INSTANCE.getWindowField()) == null) {
            return null;
        }
        Object obj = windowField.get(view);
        i.c(obj, "null cannot be cast to non-null type android.view.Window");
        return (Window) obj;
    }
}

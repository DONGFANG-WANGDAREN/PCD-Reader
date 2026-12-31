package io.flutter.view;

import android.hardware.display.DisplayManager;
import io.flutter.embedding.engine.FlutterJNI;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class C {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static C f6414e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static A f6415f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FlutterJNI f6417b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f6416a = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public B f6418c = new B(this, 0);
    public final C0221c d = new C0221c(this);

    public C(FlutterJNI flutterJNI) {
        this.f6417b = flutterJNI;
    }

    public static C a(DisplayManager displayManager, FlutterJNI flutterJNI) {
        if (f6414e == null) {
            f6414e = new C(flutterJNI);
        }
        if (f6415f == null) {
            C c5 = f6414e;
            Objects.requireNonNull(c5);
            A a4 = new A(c5, displayManager, 0);
            f6415f = a4;
            displayManager.registerDisplayListener(a4, null);
        }
        if (f6414e.f6416a == -1) {
            float refreshRate = displayManager.getDisplay(0).getRefreshRate();
            f6414e.f6416a = (long) (1.0E9d / ((double) refreshRate));
            flutterJNI.setRefreshRateFPS(refreshRate);
        }
        return f6414e;
    }
}

package io.flutter.view;

import android.hardware.display.DisplayManager;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class A implements DisplayManager.DisplayListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final DisplayManager f6410b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6411c;

    public /* synthetic */ A(Object obj, DisplayManager displayManager, int i4) {
        this.f6409a = i4;
        this.f6411c = obj;
        this.f6410b = displayManager;
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i4) {
        switch (this.f6409a) {
            case 0:
                break;
            default:
                Iterator it = ((ArrayList) this.f6411c).iterator();
                while (it.hasNext()) {
                    ((DisplayManager.DisplayListener) it.next()).onDisplayAdded(i4);
                }
                break;
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i4) {
        switch (this.f6409a) {
            case 0:
                if (i4 == 0) {
                    float refreshRate = this.f6410b.getDisplay(0).getRefreshRate();
                    C c5 = (C) this.f6411c;
                    c5.f6416a = (long) (1.0E9d / ((double) refreshRate));
                    c5.f6417b.setRefreshRateFPS(refreshRate);
                }
                break;
            default:
                if (this.f6410b.getDisplay(i4) != null) {
                    Iterator it = ((ArrayList) this.f6411c).iterator();
                    while (it.hasNext()) {
                        ((DisplayManager.DisplayListener) it.next()).onDisplayChanged(i4);
                    }
                    break;
                }
                break;
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i4) {
        switch (this.f6409a) {
            case 0:
                break;
            default:
                Iterator it = ((ArrayList) this.f6411c).iterator();
                while (it.hasNext()) {
                    ((DisplayManager.DisplayListener) it.next()).onDisplayRemoved(i4);
                }
                break;
        }
    }

    private final void a(int i4) {
    }

    private final void b(int i4) {
    }
}

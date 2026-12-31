package io.flutter.plugin.platform;

import android.content.Context;
import android.hardware.display.VirtualDisplay;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class D {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final A f6314i = new A();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SingleViewPresentation f6315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f6316b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0214a f6317c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f6318e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i f6319f;
    public final m g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public VirtualDisplay f6320h;

    public D(W2.d dVar, C0214a c0214a, VirtualDisplay virtualDisplay, g gVar, i iVar, m mVar, int i4) {
        this.f6316b = dVar;
        this.f6317c = c0214a;
        this.f6319f = iVar;
        this.g = mVar;
        this.f6318e = i4;
        this.f6320h = virtualDisplay;
        this.d = dVar.getResources().getDisplayMetrics().densityDpi;
        SingleViewPresentation singleViewPresentation = new SingleViewPresentation(dVar, this.f6320h.getDisplay(), gVar, c0214a, i4, mVar);
        this.f6315a = singleViewPresentation;
        singleViewPresentation.show();
    }

    public final View a() {
        SingleViewPresentation singleViewPresentation = this.f6315a;
        if (singleViewPresentation == null) {
            return null;
        }
        return singleViewPresentation.getView().getView();
    }
}

package io.flutter.plugin.platform;

import android.graphics.Rect;
import android.view.SurfaceControl;
import android.view.SurfaceHolder;
import android.view.SurfaceView;

/* JADX INFO: loaded from: classes.dex */
public final class q implements SurfaceHolder.Callback {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ SurfaceView f6351k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ float f6352l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Rect f6353m;
    public final /* synthetic */ int n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ r f6354o;

    public q(r rVar, SurfaceView surfaceView, float f3, Rect rect, int i4) {
        this.f6354o = rVar;
        this.f6351k = surfaceView;
        this.f6352l = f3;
        this.f6353m = rect;
        this.n = i4;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i4, int i5, int i6) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        SurfaceView surfaceView = this.f6351k;
        SurfaceControl surfaceControl = surfaceView.getSurfaceControl();
        r rVar = this.f6354o;
        if (surfaceControl == null || !surfaceControl.isValid()) {
            surfaceView.getId();
        } else {
            rVar.getClass();
            SurfaceControl.Transaction transactionH = p.h();
            rVar.f6365v.add(transactionH);
            transactionH.setAlpha(surfaceControl, this.f6352l).setCrop(surfaceControl, this.f6353m);
        }
        rVar.f6359o.scheduleFrame();
        rVar.f6367z.remove(Integer.valueOf(this.n));
        surfaceView.getHolder().removeCallback(this);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.f6354o.f6367z.remove(Integer.valueOf(this.n));
        this.f6351k.getHolder().removeCallback(this);
    }
}

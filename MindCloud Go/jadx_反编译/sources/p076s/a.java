package p076s;

import android.util.SparseIntArray;
import android.view.FrameMetrics;
import android.view.Window;
import p006b0.f0;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Window.OnFrameMetricsAvailableListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f0 f8370a;

    public a(f0 f0Var) {
        this.f8370a = f0Var;
    }

    @Override // android.view.Window.OnFrameMetricsAvailableListener
    public final void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i4) {
        f0 f0Var = this.f8370a;
        if ((f0Var.f4219a & 1) != 0) {
            f0.a(((SparseIntArray[]) f0Var.f4220b)[0], frameMetrics.getMetric(8));
        }
        if ((f0Var.f4219a & 2) != 0) {
            f0.a(((SparseIntArray[]) f0Var.f4220b)[1], frameMetrics.getMetric(1));
        }
        if ((f0Var.f4219a & 4) != 0) {
            f0.a(((SparseIntArray[]) f0Var.f4220b)[2], frameMetrics.getMetric(3));
        }
        if ((f0Var.f4219a & 8) != 0) {
            f0.a(((SparseIntArray[]) f0Var.f4220b)[3], frameMetrics.getMetric(4));
        }
        if ((f0Var.f4219a & 16) != 0) {
            f0.a(((SparseIntArray[]) f0Var.f4220b)[4], frameMetrics.getMetric(5));
        }
        if ((f0Var.f4219a & 64) != 0) {
            f0.a(((SparseIntArray[]) f0Var.f4220b)[6], frameMetrics.getMetric(7));
        }
        if ((f0Var.f4219a & 32) != 0) {
            f0.a(((SparseIntArray[]) f0Var.f4220b)[5], frameMetrics.getMetric(6));
        }
        if ((f0Var.f4219a & 128) != 0) {
            f0.a(((SparseIntArray[]) f0Var.f4220b)[7], frameMetrics.getMetric(0));
        }
        if ((f0Var.f4219a & 256) != 0) {
            f0.a(((SparseIntArray[]) f0Var.f4220b)[8], frameMetrics.getMetric(2));
        }
    }
}

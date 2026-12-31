package androidx.core.app;

import android.util.SparseIntArray;
import java.util.ArrayList;
import p006b0.f0;
import p076s.a;

/* JADX INFO: loaded from: classes.dex */
public class FrameMetricsAggregator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f0 f3594a;

    public FrameMetricsAggregator() {
        this(1);
    }

    public FrameMetricsAggregator(int i4) {
        f0 f0Var = new f0();
        f0Var.f4220b = new SparseIntArray[9];
        f0Var.f4221c = new ArrayList();
        f0Var.d = new a(f0Var);
        f0Var.f4219a = i4;
        this.f3594a = f0Var;
    }
}

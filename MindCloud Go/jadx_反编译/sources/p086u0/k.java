package p086u0;

import android.media.Spatializer;
import android.media.Spatializer$OnSpatializerStateChangedListener;
import p091v2.Z;

/* JADX INFO: loaded from: classes.dex */
public final class k implements Spatializer$OnSpatializerStateChangedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f8597a;

    public k(p pVar) {
        this.f8597a = pVar;
    }

    public final void onSpatializerAvailableChanged(Spatializer spatializer, boolean z4) {
        Z z5 = p.f8625k;
        this.f8597a.e();
    }

    public final void onSpatializerEnabledChanged(Spatializer spatializer, boolean z4) {
        Z z5 = p.f8625k;
        this.f8597a.e();
    }
}

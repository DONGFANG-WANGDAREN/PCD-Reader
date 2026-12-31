package io.flutter.view;

import android.provider.Settings;

/* JADX INFO: loaded from: classes.dex */
public final class l extends f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f6452c;
    public final float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f6453e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(o oVar) {
        super(oVar, 3);
        this.f6453e = oVar;
        this.f6452c = "transition_animation_scale";
        this.d = 1.0f;
    }

    @Override // io.flutter.view.f
    public final boolean a() {
        return Settings.Global.getFloat(this.f6453e.f6513f, this.f6452c, this.d) == 0.0f;
    }
}

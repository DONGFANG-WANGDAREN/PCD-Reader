package io.flutter.view;

import android.provider.Settings;

/* JADX INFO: loaded from: classes.dex */
public final class m extends f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f6454c;
    public final /* synthetic */ o d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(o oVar) {
        super(oVar, 2);
        this.d = oVar;
        this.f6454c = "accessibility_display_inversion_enabled";
    }

    @Override // io.flutter.view.f
    public final boolean a() {
        try {
            return Settings.Secure.getInt(this.d.f6513f, this.f6454c) == 1;
        } catch (Settings.SettingNotFoundException unused) {
        }
    }
}

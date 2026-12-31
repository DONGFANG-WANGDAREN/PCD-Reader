package p089v;

import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ColorStateList f8814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Configuration f8815b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8816c;

    public h(ColorStateList colorStateList, Configuration configuration, Resources.Theme theme) {
        this.f8814a = colorStateList;
        this.f8815b = configuration;
        this.f8816c = theme == null ? 0 : theme.hashCode();
    }
}

package io.flutter.view;

import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public abstract class f extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f6425b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(o oVar, int i4) {
        super(new Handler());
        this.f6425b = oVar;
        this.f6424a = i4;
    }

    public abstract boolean a();

    @Override // android.database.ContentObserver
    public final void onChange(boolean z4, Uri uri) {
        o oVar = this.f6425b;
        if (oVar.u) {
            return;
        }
        oVar.n(this.f6424a, a());
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z4) {
        onChange(z4, null);
    }
}

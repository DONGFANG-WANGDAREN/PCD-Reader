package F;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class a extends ClickableSpan {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f353k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final g f354l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f355m;

    public a(int i4, g gVar, int i5) {
        this.f353k = i4;
        this.f354l = gVar;
        this.f355m = i5;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f353k);
        this.f354l.f362a.performAction(this.f355m, bundle);
    }
}

package p042k;

import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class P0 extends ViewGroup.MarginLayoutParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6963b;

    public P0(P0 p2) {
        super((ViewGroup.MarginLayoutParams) p2);
        this.f6962a = 0;
        this.f6962a = p2.f6962a;
    }

    public P0(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.f6962a = 0;
    }
}

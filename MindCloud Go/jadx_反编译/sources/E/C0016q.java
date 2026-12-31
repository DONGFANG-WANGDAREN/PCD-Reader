package E;

import android.view.ScrollFeedbackProvider;
import androidx.core.widget.NestedScrollView;

/* JADX INFO: renamed from: E.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0016q implements r {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ScrollFeedbackProvider f313k;

    public C0016q(NestedScrollView nestedScrollView) {
        this.f313k = ScrollFeedbackProvider.createProvider(nestedScrollView);
    }

    @Override // E.r
    public final void onScrollLimit(int i4, int i5, int i6, boolean z4) {
        this.f313k.onScrollLimit(i4, i5, i6, z4);
    }

    @Override // E.r
    public final void onScrollProgress(int i4, int i5, int i6, int i7) {
        this.f313k.onScrollProgress(i4, i5, i6, i7);
    }
}

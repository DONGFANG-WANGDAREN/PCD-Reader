package E;

import android.text.TextUtils;
import android.view.View;

/* JADX INFO: renamed from: E.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0021w extends AbstractC0023y {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f320e;

    public C0021w(int i4, Class cls, int i5, int i6, int i7) {
        this.f320e = i7;
        this.f322a = i4;
        this.d = cls;
        this.f324c = i5;
        this.f323b = i6;
    }

    @Override // E.AbstractC0023y
    public final Object b(View view) {
        switch (this.f320e) {
            case 0:
                return E.a(view);
            default:
                return G.b(view);
        }
    }

    @Override // E.AbstractC0023y
    public final void c(View view, Object obj) {
        switch (this.f320e) {
            case 0:
                E.d(view, (CharSequence) obj);
                break;
            default:
                G.c(view, (CharSequence) obj);
                break;
        }
    }

    @Override // E.AbstractC0023y
    public final boolean e(Object obj, Object obj2) {
        boolean zEquals;
        switch (this.f320e) {
            case 0:
                zEquals = TextUtils.equals((CharSequence) obj, (CharSequence) obj2);
                break;
            default:
                zEquals = TextUtils.equals((CharSequence) obj, (CharSequence) obj2);
                break;
        }
        return !zEquals;
    }
}

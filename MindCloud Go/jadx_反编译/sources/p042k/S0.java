package p042k;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.Toolbar;

/* JADX INFO: loaded from: classes.dex */
public final class S0 implements K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Toolbar f6967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6968b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f6969c;
    public Drawable d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f6970e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Drawable f6971f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public CharSequence f6972h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public CharSequence f6973i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CharSequence f6974j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Window.Callback f6975k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f6976l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Drawable f6977m;

    public final void a(int i4) {
        View view;
        Toolbar toolbar = this.f6967a;
        int i5 = this.f6968b ^ i4;
        this.f6968b = i4;
        if (i5 != 0) {
            if ((i5 & 4) != 0) {
                if ((i4 & 4) != 0) {
                    b();
                }
                Toolbar toolbar2 = this.f6967a;
                if ((this.f6968b & 4) != 0) {
                    Drawable drawable = this.f6971f;
                    if (drawable == null) {
                        drawable = this.f6977m;
                    }
                    toolbar2.setNavigationIcon(drawable);
                } else {
                    toolbar2.setNavigationIcon((Drawable) null);
                }
            }
            if ((i5 & 3) != 0) {
                c();
            }
            if ((i5 & 8) != 0) {
                if ((i4 & 8) != 0) {
                    toolbar.setTitle(this.f6972h);
                    toolbar.setSubtitle(this.f6973i);
                } else {
                    toolbar.setTitle((CharSequence) null);
                    toolbar.setSubtitle((CharSequence) null);
                }
            }
            if ((i5 & 16) == 0 || (view = this.f6969c) == null) {
                return;
            }
            if ((i4 & 16) != 0) {
                toolbar.addView(view);
            } else {
                toolbar.removeView(view);
            }
        }
    }

    public final void b() {
        Toolbar toolbar = this.f6967a;
        if ((this.f6968b & 4) != 0) {
            if (TextUtils.isEmpty(this.f6974j)) {
                toolbar.setNavigationContentDescription(this.f6976l);
            } else {
                toolbar.setNavigationContentDescription(this.f6974j);
            }
        }
    }

    public final void c() {
        Drawable drawable;
        int i4 = this.f6968b;
        if ((i4 & 2) == 0) {
            drawable = null;
        } else if ((i4 & 1) == 0 || (drawable = this.f6970e) == null) {
            drawable = this.d;
        }
        this.f6967a.setLogo(drawable);
    }
}

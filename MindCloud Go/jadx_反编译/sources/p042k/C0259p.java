package p042k;

import X.C0128c;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.widget.ImageButton;
import android.widget.ImageView;
import com.mindcloudgo.go.R;
import d4.a;
import p011c0.k;

/* JADX INFO: renamed from: k.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0259p extends ImageButton {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C0128c f7096k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final k f7097l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f7098m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0259p(Context context) {
        super(context, null, R.attr.toolbarNavigationButtonStyle);
        H0.a(context);
        this.f7098m = false;
        G0.a(this, getContext());
        C0128c c0128c = new C0128c(this);
        this.f7096k = c0128c;
        c0128c.d(null, R.attr.toolbarNavigationButtonStyle);
        k kVar = new k(this);
        this.f7097l = kVar;
        kVar.f(R.attr.toolbarNavigationButtonStyle);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C0128c c0128c = this.f7096k;
        if (c0128c != null) {
            c0128c.b();
        }
        k kVar = this.f7097l;
        if (kVar != null) {
            kVar.a();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        I0 i1;
        C0128c c0128c = this.f7096k;
        if (c0128c == null || (i1 = (I0) c0128c.f2755e) == null) {
            return null;
        }
        return (ColorStateList) i1.f6942c;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        I0 i1;
        C0128c c0128c = this.f7096k;
        if (c0128c == null || (i1 = (I0) c0128c.f2755e) == null) {
            return null;
        }
        return (PorterDuff.Mode) i1.d;
    }

    public ColorStateList getSupportImageTintList() {
        I0 i1;
        k kVar = this.f7097l;
        if (kVar == null || (i1 = (I0) kVar.f4443m) == null) {
            return null;
        }
        return (ColorStateList) i1.f6942c;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        I0 i1;
        k kVar = this.f7097l;
        if (kVar == null || (i1 = (I0) kVar.f4443m) == null) {
            return null;
        }
        return (PorterDuff.Mode) i1.d;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return !(((ImageView) this.f7097l.f4442l).getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0128c c0128c = this.f7096k;
        if (c0128c != null) {
            c0128c.f2752a = -1;
            c0128c.g(null);
            c0128c.b();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i4) {
        super.setBackgroundResource(i4);
        C0128c c0128c = this.f7096k;
        if (c0128c != null) {
            c0128c.e(i4);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        k kVar = this.f7097l;
        if (kVar != null) {
            kVar.a();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        k kVar = this.f7097l;
        if (kVar != null && drawable != null && !this.f7098m) {
            kVar.f4441k = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (kVar != null) {
            kVar.a();
            if (this.f7098m) {
                return;
            }
            ImageView imageView = (ImageView) kVar.f4442l;
            if (imageView.getDrawable() != null) {
                imageView.getDrawable().setLevel(kVar.f4441k);
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i4) {
        super.setImageLevel(i4);
        this.f7098m = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i4) {
        k kVar = this.f7097l;
        ImageView imageView = (ImageView) kVar.f4442l;
        if (i4 != 0) {
            Drawable drawableU = a.u(imageView.getContext(), i4);
            if (drawableU != null) {
                N.a(drawableU);
            }
            imageView.setImageDrawable(drawableU);
        } else {
            imageView.setImageDrawable(null);
        }
        kVar.a();
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        k kVar = this.f7097l;
        if (kVar != null) {
            kVar.a();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0128c c0128c = this.f7096k;
        if (c0128c != null) {
            c0128c.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0128c c0128c = this.f7096k;
        if (c0128c != null) {
            c0128c.j(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        k kVar = this.f7097l;
        if (kVar != null) {
            if (((I0) kVar.f4443m) == null) {
                kVar.f4443m = new I0();
            }
            I0 i1 = (I0) kVar.f4443m;
            i1.f6942c = colorStateList;
            i1.f6941b = true;
            kVar.a();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        k kVar = this.f7097l;
        if (kVar != null) {
            if (((I0) kVar.f4443m) == null) {
                kVar.f4443m = new I0();
            }
            I0 i1 = (I0) kVar.f4443m;
            i1.d = mode;
            i1.f6940a = true;
            kVar.a();
        }
    }
}

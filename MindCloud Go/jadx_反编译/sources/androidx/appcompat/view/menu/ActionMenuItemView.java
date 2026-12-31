package androidx.appcompat.view.menu;

import V.i;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import p038j.a;
import p038j.b;
import p038j.h;
import p038j.j;
import p038j.q;
import p042k.B;
import p042k.InterfaceC0247j;

/* JADX INFO: loaded from: classes.dex */
public class ActionMenuItemView extends B implements q, View.OnClickListener, InterfaceC0247j {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public int f3384A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final int f3385B;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public j f3386r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public CharSequence f3387s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Drawable f3388t;
    public h u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public a f3389v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public b f3390w;
    public boolean x;
    public boolean y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f3391z;

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Resources resources = context.getResources();
        this.x = f();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p023f.a.f5229c, 0, 0);
        this.f3391z = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f3385B = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.f3384A = -1;
        setSaveEnabled(false);
    }

    @Override // p038j.q
    public final void a(j jVar) {
        this.f3386r = jVar;
        setIcon(jVar.getIcon());
        setTitle(jVar.getTitleCondensed());
        setId(jVar.f6814a);
        setVisibility(jVar.isVisible() ? 0 : 8);
        setEnabled(jVar.isEnabled());
        if (jVar.hasSubMenu() && this.f3389v == null) {
            this.f3389v = new a(this);
        }
    }

    @Override // p042k.InterfaceC0247j
    public final boolean b() {
        return !TextUtils.isEmpty(getText());
    }

    @Override // p042k.InterfaceC0247j
    public final boolean c() {
        return !TextUtils.isEmpty(getText()) && this.f3386r.getIcon() == null;
    }

    public final boolean f() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i4 = configuration.screenWidthDp;
        int i5 = configuration.screenHeightDp;
        if (i4 < 480) {
            return (i4 >= 640 && i5 >= 480) || configuration.orientation == 2;
        }
        return true;
    }

    public final void g() {
        boolean z4 = true;
        boolean z5 = !TextUtils.isEmpty(this.f3387s);
        if (this.f3388t != null && ((this.f3386r.y & 4) != 4 || (!this.x && !this.y))) {
            z4 = false;
        }
        boolean z6 = z5 & z4;
        setText(z6 ? this.f3387s : null);
        CharSequence charSequence = this.f3386r.f6827q;
        if (TextUtils.isEmpty(charSequence)) {
            setContentDescription(z6 ? null : this.f3386r.f6817e);
        } else {
            setContentDescription(charSequence);
        }
        CharSequence charSequence2 = this.f3386r.f6828r;
        if (TextUtils.isEmpty(charSequence2)) {
            i.F(this, z6 ? null : this.f3386r.f6817e);
        } else {
            i.F(this, charSequence2);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override // p038j.q
    public j getItemData() {
        return this.f3386r;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        h hVar = this.u;
        if (hVar != null) {
            hVar.a(this.f3386r);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.x = f();
        g();
    }

    @Override // p042k.B, android.widget.TextView, android.view.View
    public final void onMeasure(int i4, int i5) {
        int i6;
        boolean zIsEmpty = TextUtils.isEmpty(getText());
        if (!zIsEmpty && (i6 = this.f3384A) >= 0) {
            super.setPadding(i6, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i4, i5);
        int mode = View.MeasureSpec.getMode(i4);
        int size = View.MeasureSpec.getSize(i4);
        int measuredWidth = getMeasuredWidth();
        int i7 = this.f3391z;
        int iMin = mode == Integer.MIN_VALUE ? Math.min(size, i7) : i7;
        if (mode != 1073741824 && i7 > 0 && measuredWidth < iMin) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), i5);
        }
        if (!zIsEmpty || this.f3388t == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.f3388t.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (this.f3386r.hasSubMenu() && (aVar = this.f3389v) != null && aVar.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCheckable(boolean z4) {
    }

    public void setChecked(boolean z4) {
    }

    public void setExpandedFormat(boolean z4) {
        if (this.y != z4) {
            this.y = z4;
            j jVar = this.f3386r;
            if (jVar != null) {
                p038j.i iVar = jVar.n;
                iVar.f6803k = true;
                iVar.o(true);
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.f3388t = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i4 = this.f3385B;
            if (intrinsicWidth > i4) {
                intrinsicHeight = (int) (intrinsicHeight * (i4 / intrinsicWidth));
                intrinsicWidth = i4;
            }
            if (intrinsicHeight > i4) {
                intrinsicWidth = (int) (intrinsicWidth * (i4 / intrinsicHeight));
            } else {
                i4 = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i4);
        }
        setCompoundDrawables(drawable, null, null, null);
        g();
    }

    public void setItemInvoker(h hVar) {
        this.u = hVar;
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int i4, int i5, int i6, int i7) {
        this.f3384A = i4;
        super.setPadding(i4, i5, i6, i7);
    }

    public void setPopupCallback(b bVar) {
        this.f3390w = bVar;
    }

    public void setTitle(CharSequence charSequence) {
        this.f3387s = charSequence;
        g();
    }
}

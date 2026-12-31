package p042k;

import C1.i;
import C1.l;
import Q.b;
import T2.d;
import X.C0128c;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AutoCompleteTextView;
import p023f.a;
import p030g3.n;

/* JADX INFO: renamed from: k.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0253m extends AutoCompleteTextView {
    public static final int[] n = {R.attr.popupBackground};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C0128c f7082k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C0276y f7083l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final n f7084m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC0253m(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.mindcloudgo.go.R.attr.autoCompleteTextViewStyle);
        H0.a(context);
        G0.a(this, getContext());
        i iVarR = i.R(getContext(), attributeSet, n, com.mindcloudgo.go.R.attr.autoCompleteTextViewStyle);
        if (((TypedArray) iVarR.f206m).hasValue(0)) {
            setDropDownBackgroundDrawable(iVarR.H(0));
        }
        iVarR.V();
        C0128c c0128c = new C0128c(this);
        this.f7082k = c0128c;
        c0128c.d(attributeSet, com.mindcloudgo.go.R.attr.autoCompleteTextViewStyle);
        C0276y c0276y = new C0276y(this);
        this.f7083l = c0276y;
        c0276y.d(attributeSet, com.mindcloudgo.go.R.attr.autoCompleteTextViewStyle);
        c0276y.b();
        n nVar = new n(this);
        this.f7084m = nVar;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, a.g, com.mindcloudgo.go.R.attr.autoCompleteTextViewStyle, 0);
        try {
            boolean z4 = typedArrayObtainStyledAttributes.hasValue(14) ? typedArrayObtainStyledAttributes.getBoolean(14, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            nVar.z(z4);
            KeyListener keyListener = getKeyListener();
            if (keyListener instanceof NumberKeyListener) {
                return;
            }
            boolean zIsFocusable = super.isFocusable();
            boolean zIsClickable = super.isClickable();
            boolean zIsLongClickable = super.isLongClickable();
            int inputType = super.getInputType();
            KeyListener keyListenerU = nVar.u(keyListener);
            if (keyListenerU == keyListener) {
                return;
            }
            super.setKeyListener(keyListenerU);
            super.setRawInputType(inputType);
            super.setFocusable(zIsFocusable);
            super.setClickable(zIsClickable);
            super.setLongClickable(zIsLongClickable);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C0128c c0128c = this.f7082k;
        if (c0128c != null) {
            c0128c.b();
        }
        C0276y c0276y = this.f7083l;
        if (c0276y != null) {
            c0276y.b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return k2.a.T(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        I0 i1;
        C0128c c0128c = this.f7082k;
        if (c0128c == null || (i1 = (I0) c0128c.f2755e) == null) {
            return null;
        }
        return (ColorStateList) i1.f6942c;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        I0 i1;
        C0128c c0128c = this.f7082k;
        if (c0128c == null || (i1 = (I0) c0128c.f2755e) == null) {
            return null;
        }
        return (PorterDuff.Mode) i1.d;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        I0 i1 = this.f7083l.f7123h;
        if (i1 != null) {
            return (ColorStateList) i1.f6942c;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        I0 i1 = this.f7083l.f7123h;
        if (i1 != null) {
            return (PorterDuff.Mode) i1.d;
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (inputConnectionOnCreateInputConnection != null && editorInfo.hintText == null) {
            for (ViewParent parent = getParent(); parent instanceof View; parent = parent.getParent()) {
            }
        }
        l lVar = (l) this.f7084m.f5707l;
        if (inputConnectionOnCreateInputConnection == null) {
            lVar.getClass();
            return null;
        }
        d dVar = (d) lVar.f215l;
        dVar.getClass();
        return inputConnectionOnCreateInputConnection instanceof b ? inputConnectionOnCreateInputConnection : new b((AbstractC0253m) dVar.f2005l, inputConnectionOnCreateInputConnection, editorInfo);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0128c c0128c = this.f7082k;
        if (c0128c != null) {
            c0128c.f2752a = -1;
            c0128c.g(null);
            c0128c.b();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i4) {
        super.setBackgroundResource(i4);
        C0128c c0128c = this.f7082k;
        if (c0128c != null) {
            c0128c.e(i4);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C0276y c0276y = this.f7083l;
        if (c0276y != null) {
            c0276y.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C0276y c0276y = this.f7083l;
        if (c0276y != null) {
            c0276y.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(k2.a.V(callback, this));
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i4) {
        setDropDownBackgroundDrawable(d4.a.u(getContext(), i4));
    }

    public void setEmojiCompatEnabled(boolean z4) {
        this.f7084m.z(z4);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.f7084m.u(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0128c c0128c = this.f7082k;
        if (c0128c != null) {
            c0128c.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0128c c0128c = this.f7082k;
        if (c0128c != null) {
            c0128c.j(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C0276y c0276y = this.f7083l;
        if (c0276y.f7123h == null) {
            c0276y.f7123h = new I0();
        }
        I0 i1 = c0276y.f7123h;
        i1.f6942c = colorStateList;
        i1.f6941b = colorStateList != null;
        c0276y.f7119b = i1;
        c0276y.f7120c = i1;
        c0276y.d = i1;
        c0276y.f7121e = i1;
        c0276y.f7122f = i1;
        c0276y.g = i1;
        c0276y.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C0276y c0276y = this.f7083l;
        if (c0276y.f7123h == null) {
            c0276y.f7123h = new I0();
        }
        I0 i1 = c0276y.f7123h;
        i1.d = mode;
        i1.f6940a = mode != null;
        c0276y.f7119b = i1;
        c0276y.f7120c = i1;
        c0276y.d = i1;
        c0276y.f7121e = i1;
        c0276y.f7122f = i1;
        c0276y.g = i1;
        c0276y.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i4) {
        super.setTextAppearance(context, i4);
        C0276y c0276y = this.f7083l;
        if (c0276y != null) {
            c0276y.e(context, i4);
        }
    }
}

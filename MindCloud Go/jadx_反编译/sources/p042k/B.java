package p042k;

import C.b;
import C.c;
import V.i;
import X.C0128c;
import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import java.util.Arrays;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import k2.a;
import p017d2.j;
import p030g3.n;

/* JADX INFO: loaded from: classes.dex */
public class B extends TextView {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C0128c f6894k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C0276y f6895l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final j f6896m;
    public C0257o n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f6897o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public n f6898p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Future f6899q;

    public B(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    private C0257o getEmojiTextViewHelper() {
        if (this.n == null) {
            this.n = new C0257o(this);
        }
        return this.n;
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C0128c c0128c = this.f6894k;
        if (c0128c != null) {
            c0128c.b();
        }
        C0276y c0276y = this.f6895l;
        if (c0276y != null) {
            c0276y.b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (Z0.f7023a) {
            return super.getAutoSizeMaxTextSize();
        }
        C0276y c0276y = this.f6895l;
        if (c0276y != null) {
            return Math.round(c0276y.f7124i.f6934e);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (Z0.f7023a) {
            return super.getAutoSizeMinTextSize();
        }
        C0276y c0276y = this.f6895l;
        if (c0276y != null) {
            return Math.round(c0276y.f7124i.d);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (Z0.f7023a) {
            return super.getAutoSizeStepGranularity();
        }
        C0276y c0276y = this.f6895l;
        if (c0276y != null) {
            return Math.round(c0276y.f7124i.f6933c);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (Z0.f7023a) {
            return super.getAutoSizeTextAvailableSizes();
        }
        C0276y c0276y = this.f6895l;
        return c0276y != null ? c0276y.f7124i.f6935f : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (Z0.f7023a) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        C0276y c0276y = this.f6895l;
        if (c0276y != null) {
            return c0276y.f7124i.f6931a;
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return a.T(super.getCustomSelectionActionModeCallback());
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return getPaddingTop() - getPaint().getFontMetricsInt().top;
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return getPaddingBottom() + getPaint().getFontMetricsInt().bottom;
    }

    public InterfaceC0278z getSuperCaller() {
        if (this.f6898p == null) {
            int i4 = Build.VERSION.SDK_INT;
            if (i4 >= 28) {
                this.f6898p = new A(this);
            } else if (i4 >= 26) {
                this.f6898p = new n(12, this);
            }
        }
        return this.f6898p;
    }

    public ColorStateList getSupportBackgroundTintList() {
        I0 i1;
        C0128c c0128c = this.f6894k;
        if (c0128c == null || (i1 = (I0) c0128c.f2755e) == null) {
            return null;
        }
        return (ColorStateList) i1.f6942c;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        I0 i1;
        C0128c c0128c = this.f6894k;
        if (c0128c == null || (i1 = (I0) c0128c.f2755e) == null) {
            return null;
        }
        return (PorterDuff.Mode) i1.d;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        I0 i1 = this.f6895l.f7123h;
        if (i1 != null) {
            return (ColorStateList) i1.f6942c;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        I0 i1 = this.f6895l.f7123h;
        if (i1 != null) {
            return (PorterDuff.Mode) i1.d;
        }
        return null;
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        Future future = this.f6899q;
        if (future != null) {
            try {
                this.f6899q = null;
                if (future.get() != null) {
                    throw new ClassCastException();
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    throw null;
                }
                a.u(this);
                throw null;
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        j jVar;
        if (Build.VERSION.SDK_INT >= 28 || (jVar = this.f6896m) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = (TextClassifier) jVar.f4966m;
        return textClassifier == null ? AbstractC0264s.a((B) jVar.f4965l) : textClassifier;
    }

    public b getTextMetricsParamsCompat() {
        return a.u(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        int i4;
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f6895l.getClass();
        int i5 = Build.VERSION.SDK_INT;
        if (i5 < 30 && inputConnectionOnCreateInputConnection != null) {
            CharSequence text = getText();
            if (i5 >= 30) {
                A.b.f(editorInfo, text);
            } else {
                text.getClass();
                if (i5 >= 30) {
                    A.b.f(editorInfo, text);
                } else {
                    int i6 = editorInfo.initialSelStart;
                    int i7 = editorInfo.initialSelEnd;
                    int i8 = i6 > i7 ? i7 : i6;
                    if (i6 <= i7) {
                        i6 = i7;
                    }
                    int length = text.length();
                    if (i8 < 0 || i6 > length || (i4 = editorInfo.inputType & 4095) == 129 || i4 == 225 || i4 == 18) {
                        p000a.a.Z(editorInfo, null, 0, 0);
                    } else if (length <= 2048) {
                        p000a.a.Z(editorInfo, text, i8, i6);
                    } else {
                        int i9 = i6 - i8;
                        int i10 = i9 > 1024 ? 0 : i9;
                        int i11 = 2048 - i10;
                        int iMin = Math.min(text.length() - i6, i11 - Math.min(i8, (int) (((double) i11) * 0.8d)));
                        int iMin2 = Math.min(i8, i11 - iMin);
                        int i12 = i8 - iMin2;
                        if (Character.isLowSurrogate(text.charAt(i12))) {
                            i12++;
                            iMin2--;
                        }
                        if (Character.isHighSurrogate(text.charAt((i6 + iMin) - 1))) {
                            iMin--;
                        }
                        int i13 = iMin2 + i10;
                        p000a.a.Z(editorInfo, i10 != i9 ? TextUtils.concat(text.subSequence(i12, i12 + iMin2), text.subSequence(i6, iMin + i6)) : text.subSequence(i12, i13 + iMin + i12), iMin2, i13);
                    }
                }
            }
        }
        if (inputConnectionOnCreateInputConnection != null && editorInfo.hintText == null) {
            for (ViewParent parent = getParent(); parent instanceof View; parent = parent.getParent()) {
            }
        }
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z4, int i4, int i5, int i6, int i7) {
        super.onLayout(z4, i4, i5, i6, i7);
        C0276y c0276y = this.f6895l;
        if (c0276y == null || Z0.f7023a) {
            return;
        }
        c0276y.f7124i.a();
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i4, int i5) {
        Future future = this.f6899q;
        if (future != null) {
            try {
                this.f6899q = null;
                if (future.get() != null) {
                    throw new ClassCastException();
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    throw null;
                }
                a.u(this);
                throw null;
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        super.onMeasure(i4, i5);
    }

    @Override // android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i4, int i5, int i6) {
        super.onTextChanged(charSequence, i4, i5, i6);
        C0276y c0276y = this.f6895l;
        if (c0276y == null || Z0.f7023a) {
            return;
        }
        I i7 = c0276y.f7124i;
        if (i7.f6931a != 0) {
            i7.a();
        }
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z4) {
        super.setAllCaps(z4);
        ((i) getEmojiTextViewHelper().f7095b.f215l).C(z4);
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithConfiguration(int i4, int i5, int i6, int i7) {
        if (Z0.f7023a) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i4, i5, i6, i7);
            return;
        }
        C0276y c0276y = this.f6895l;
        if (c0276y != null) {
            I i8 = c0276y.f7124i;
            DisplayMetrics displayMetrics = i8.f6938j.getResources().getDisplayMetrics();
            i8.i(TypedValue.applyDimension(i7, i4, displayMetrics), TypedValue.applyDimension(i7, i5, displayMetrics), TypedValue.applyDimension(i7, i6, displayMetrics));
            if (i8.g()) {
                i8.a();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i4) {
        if (Z0.f7023a) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i4);
            return;
        }
        C0276y c0276y = this.f6895l;
        if (c0276y != null) {
            I i5 = c0276y.f7124i;
            i5.getClass();
            int length = iArr.length;
            if (length > 0) {
                int[] iArrCopyOf = new int[length];
                if (i4 == 0) {
                    iArrCopyOf = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = i5.f6938j.getResources().getDisplayMetrics();
                    for (int i6 = 0; i6 < length; i6++) {
                        iArrCopyOf[i6] = Math.round(TypedValue.applyDimension(i4, iArr[i6], displayMetrics));
                    }
                }
                i5.f6935f = I.b(iArrCopyOf);
                if (!i5.h()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                i5.g = false;
            }
            if (i5.g()) {
                i5.a();
            }
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i4) {
        if (Z0.f7023a) {
            super.setAutoSizeTextTypeWithDefaults(i4);
            return;
        }
        C0276y c0276y = this.f6895l;
        if (c0276y != null) {
            I i5 = c0276y.f7124i;
            if (i4 == 0) {
                i5.f6931a = 0;
                i5.d = -1.0f;
                i5.f6934e = -1.0f;
                i5.f6933c = -1.0f;
                i5.f6935f = new int[0];
                i5.f6932b = false;
                return;
            }
            if (i4 != 1) {
                i5.getClass();
                throw new IllegalArgumentException(A2.j.i(i4, "Unknown auto-size text type: "));
            }
            DisplayMetrics displayMetrics = i5.f6938j.getResources().getDisplayMetrics();
            i5.i(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (i5.g()) {
                i5.a();
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0128c c0128c = this.f6894k;
        if (c0128c != null) {
            c0128c.f2752a = -1;
            c0128c.g(null);
            c0128c.b();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i4) {
        super.setBackgroundResource(i4);
        C0128c c0128c = this.f6894k;
        if (c0128c != null) {
            c0128c.e(i4);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C0276y c0276y = this.f6895l;
        if (c0276y != null) {
            c0276y.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C0276y c0276y = this.f6895l;
        if (c0276y != null) {
            c0276y.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C0276y c0276y = this.f6895l;
        if (c0276y != null) {
            c0276y.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C0276y c0276y = this.f6895l;
        if (c0276y != null) {
            c0276y.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(a.V(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z4) {
        ((i) getEmojiTextViewHelper().f7095b.f215l).E(z4);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((i) getEmojiTextViewHelper().f7095b.f215l).k(inputFilterArr));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i4) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().m(i4);
        } else {
            a.H(this, i4);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i4) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().b(i4);
        } else {
            a.I(this, i4);
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i4) {
        if (i4 < 0) {
            throw new IllegalArgumentException();
        }
        int fontMetricsInt = getPaint().getFontMetricsInt(null);
        if (i4 != fontMetricsInt) {
            setLineSpacing(i4 - fontMetricsInt, 1.0f);
        }
    }

    public void setPrecomputedText(c cVar) {
        if (Build.VERSION.SDK_INT >= 29) {
            throw null;
        }
        a.u(this);
        throw null;
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0128c c0128c = this.f6894k;
        if (c0128c != null) {
            c0128c.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0128c c0128c = this.f6894k;
        if (c0128c != null) {
            c0128c.j(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C0276y c0276y = this.f6895l;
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
        C0276y c0276y = this.f6895l;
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
        C0276y c0276y = this.f6895l;
        if (c0276y != null) {
            c0276y.e(context, i4);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        j jVar;
        if (Build.VERSION.SDK_INT >= 28 || (jVar = this.f6896m) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            jVar.f4966m = textClassifier;
        }
    }

    public void setTextFuture(Future<c> future) {
        this.f6899q = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(b bVar) {
        TextDirectionHeuristic textDirectionHeuristic;
        TextDirectionHeuristic textDirectionHeuristic2 = bVar.f192b;
        TextDirectionHeuristic textDirectionHeuristic3 = TextDirectionHeuristics.FIRSTSTRONG_RTL;
        int i4 = 1;
        if (textDirectionHeuristic2 != textDirectionHeuristic3 && textDirectionHeuristic2 != (textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR)) {
            if (textDirectionHeuristic2 == TextDirectionHeuristics.ANYRTL_LTR) {
                i4 = 2;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LTR) {
                i4 = 3;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.RTL) {
                i4 = 4;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LOCALE) {
                i4 = 5;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic) {
                i4 = 6;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic3) {
                i4 = 7;
            }
        }
        setTextDirection(i4);
        getPaint().set(bVar.f191a);
        setBreakStrategy(bVar.f193c);
        setHyphenationFrequency(bVar.d);
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i4, float f3) {
        boolean z4 = Z0.f7023a;
        if (z4) {
            super.setTextSize(i4, f3);
            return;
        }
        C0276y c0276y = this.f6895l;
        if (c0276y != null) {
            I i5 = c0276y.f7124i;
            if (z4 || i5.f6931a != 0) {
                return;
            }
            i5.f(f3, i4);
        }
    }

    @Override // android.widget.TextView
    public final void setTypeface(Typeface typeface, int i4) {
        Typeface typefaceCreate;
        if (this.f6897o) {
            return;
        }
        if (typeface == null || i4 <= 0) {
            typefaceCreate = null;
        } else {
            Context context = getContext();
            p093w.j jVar = p093w.c.f9025a;
            if (context == null) {
                throw new IllegalArgumentException("Context cannot be null");
            }
            typefaceCreate = Typeface.create(typeface, i4);
        }
        this.f6897o = true;
        if (typefaceCreate != null) {
            typeface = typefaceCreate;
        }
        try {
            super.setTypeface(typeface, i4);
        } finally {
            this.f6897o = false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(Context context, AttributeSet attributeSet, int i4) {
        super(context, attributeSet, i4);
        H0.a(context);
        this.f6897o = false;
        this.f6898p = null;
        G0.a(this, getContext());
        C0128c c0128c = new C0128c(this);
        this.f6894k = c0128c;
        c0128c.d(attributeSet, i4);
        C0276y c0276y = new C0276y(this);
        this.f6895l = c0276y;
        c0276y.d(attributeSet, i4);
        c0276y.b();
        j jVar = new j(26, false);
        jVar.f4965l = this;
        this.f6896m = jVar;
        getEmojiTextViewHelper().a(attributeSet, i4);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i4, int i5, int i6, int i7) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i4 != 0 ? d4.a.u(context, i4) : null, i5 != 0 ? d4.a.u(context, i5) : null, i6 != 0 ? d4.a.u(context, i6) : null, i7 != 0 ? d4.a.u(context, i7) : null);
        C0276y c0276y = this.f6895l;
        if (c0276y != null) {
            c0276y.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i4, int i5, int i6, int i7) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i4 != 0 ? d4.a.u(context, i4) : null, i5 != 0 ? d4.a.u(context, i5) : null, i6 != 0 ? d4.a.u(context, i6) : null, i7 != 0 ? d4.a.u(context, i7) : null);
        C0276y c0276y = this.f6895l;
        if (c0276y != null) {
            c0276y.b();
        }
    }
}

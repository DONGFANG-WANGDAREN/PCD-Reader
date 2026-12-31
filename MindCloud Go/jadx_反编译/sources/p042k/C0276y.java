package p042k;

import C1.i;
import E.H;
import T0.g;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import p023f.a;

/* JADX INFO: renamed from: k.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0276y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f7118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public I0 f7119b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public I0 f7120c;
    public I0 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public I0 f7121e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public I0 f7122f;
    public I0 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public I0 f7123h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final I f7124i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f7125j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f7126k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Typeface f7127l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f7128m;

    public C0276y(TextView textView) {
        this.f7118a = textView;
        this.f7124i = new I(textView);
    }

    public static I0 c(Context context, C0255n c0255n, int i4) {
        ColorStateList colorStateListF;
        synchronized (c0255n) {
            colorStateListF = c0255n.f7087a.f(context, i4);
        }
        if (colorStateListF == null) {
            return null;
        }
        I0 i1 = new I0();
        i1.f6941b = true;
        i1.f6942c = colorStateListF;
        return i1;
    }

    public final void a(Drawable drawable, I0 i1) {
        if (drawable == null || i1 == null) {
            return;
        }
        C0255n.c(drawable, i1, this.f7118a.getDrawableState());
    }

    public final void b() {
        I0 i1 = this.f7119b;
        TextView textView = this.f7118a;
        if (i1 != null || this.f7120c != null || this.d != null || this.f7121e != null) {
            Drawable[] compoundDrawables = textView.getCompoundDrawables();
            a(compoundDrawables[0], this.f7119b);
            a(compoundDrawables[1], this.f7120c);
            a(compoundDrawables[2], this.d);
            a(compoundDrawables[3], this.f7121e);
        }
        if (this.f7122f == null && this.g == null) {
            return;
        }
        Drawable[] drawableArrA = AbstractC0268u.a(textView);
        a(drawableArrA[0], this.f7122f);
        a(drawableArrA[2], this.g);
    }

    public final void d(AttributeSet attributeSet, int i4) {
        C0255n c0255n;
        boolean z4;
        boolean z5;
        String string;
        String string2;
        float f3;
        float fApplyDimension;
        ColorStateList colorStateList;
        int resourceId;
        int i5;
        int resourceId2;
        int[] iArr = a.g;
        int[] iArr2 = a.f5242s;
        I i6 = this.f7124i;
        TextView textView = this.f7118a;
        Context context = textView.getContext();
        PorterDuff.Mode mode = C0255n.f7085b;
        synchronized (C0255n.class) {
            try {
                if (C0255n.f7086c == null) {
                    C0255n.b();
                }
                c0255n = C0255n.f7086c;
            } catch (Throwable th) {
                throw th;
            }
        }
        int[] iArr3 = a.f5231f;
        i iVarR = i.R(context, attributeSet, iArr3, i4);
        TextView textView2 = this.f7118a;
        H.c(textView2, textView2.getContext(), iArr3, attributeSet, (TypedArray) iVarR.f206m, i4);
        TypedArray typedArray = (TypedArray) iVarR.f206m;
        int resourceId3 = typedArray.getResourceId(0, -1);
        if (typedArray.hasValue(3)) {
            this.f7119b = c(context, c0255n, typedArray.getResourceId(3, 0));
        }
        if (typedArray.hasValue(1)) {
            this.f7120c = c(context, c0255n, typedArray.getResourceId(1, 0));
        }
        if (typedArray.hasValue(4)) {
            this.d = c(context, c0255n, typedArray.getResourceId(4, 0));
        }
        if (typedArray.hasValue(2)) {
            this.f7121e = c(context, c0255n, typedArray.getResourceId(2, 0));
        }
        int i7 = Build.VERSION.SDK_INT;
        if (typedArray.hasValue(5)) {
            this.f7122f = c(context, c0255n, typedArray.getResourceId(5, 0));
        }
        if (typedArray.hasValue(6)) {
            this.g = c(context, c0255n, typedArray.getResourceId(6, 0));
        }
        iVarR.V();
        boolean z6 = textView.getTransformationMethod() instanceof PasswordTransformationMethod;
        if (resourceId3 != -1) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(resourceId3, iArr2);
            i iVar = new i(context, typedArrayObtainStyledAttributes);
            if (z6 || !typedArrayObtainStyledAttributes.hasValue(14)) {
                z4 = false;
                z5 = false;
            } else {
                z4 = typedArrayObtainStyledAttributes.getBoolean(14, false);
                z5 = true;
            }
            f(context, iVar);
            string2 = typedArrayObtainStyledAttributes.hasValue(15) ? typedArrayObtainStyledAttributes.getString(15) : null;
            string = (i7 < 26 || !typedArrayObtainStyledAttributes.hasValue(13)) ? null : typedArrayObtainStyledAttributes.getString(13);
            iVar.V();
        } else {
            z4 = false;
            z5 = false;
            string = null;
            string2 = null;
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i4, 0);
        i iVar2 = new i(context, typedArrayObtainStyledAttributes2);
        if (!z6 && typedArrayObtainStyledAttributes2.hasValue(14)) {
            z4 = typedArrayObtainStyledAttributes2.getBoolean(14, false);
            z5 = true;
        }
        boolean z7 = z4;
        if (typedArrayObtainStyledAttributes2.hasValue(15)) {
            string2 = typedArrayObtainStyledAttributes2.getString(15);
        }
        if (i7 >= 26 && typedArrayObtainStyledAttributes2.hasValue(13)) {
            string = typedArrayObtainStyledAttributes2.getString(13);
        }
        if (i7 >= 28 && typedArrayObtainStyledAttributes2.hasValue(0) && typedArrayObtainStyledAttributes2.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        f(context, iVar2);
        iVar2.V();
        if (!z6 && z5) {
            this.f7118a.setAllCaps(z7);
        }
        Typeface typeface = this.f7127l;
        if (typeface != null) {
            if (this.f7126k == -1) {
                textView.setTypeface(typeface, this.f7125j);
            } else {
                textView.setTypeface(typeface);
            }
        }
        if (string != null) {
            AbstractC0272w.d(textView, string);
        }
        if (string2 != null) {
            AbstractC0270v.b(textView, AbstractC0270v.a(string2));
        }
        Context context2 = i6.f6938j;
        TypedArray typedArrayObtainStyledAttributes3 = context2.obtainStyledAttributes(attributeSet, iArr, i4, 0);
        TextView textView3 = i6.f6937i;
        H.c(textView3, textView3.getContext(), iArr, attributeSet, typedArrayObtainStyledAttributes3, i4);
        if (typedArrayObtainStyledAttributes3.hasValue(5)) {
            i6.f6931a = typedArrayObtainStyledAttributes3.getInt(5, 0);
        }
        float dimension = typedArrayObtainStyledAttributes3.hasValue(4) ? typedArrayObtainStyledAttributes3.getDimension(4, -1.0f) : -1.0f;
        float dimension2 = typedArrayObtainStyledAttributes3.hasValue(2) ? typedArrayObtainStyledAttributes3.getDimension(2, -1.0f) : -1.0f;
        if (typedArrayObtainStyledAttributes3.hasValue(1)) {
            fApplyDimension = typedArrayObtainStyledAttributes3.getDimension(1, -1.0f);
            f3 = -1.0f;
        } else {
            f3 = -1.0f;
            fApplyDimension = -1.0f;
        }
        if (typedArrayObtainStyledAttributes3.hasValue(3) && (resourceId2 = typedArrayObtainStyledAttributes3.getResourceId(3, 0)) > 0) {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes3.getResources().obtainTypedArray(resourceId2);
            int length = typedArrayObtainTypedArray.length();
            int[] iArr4 = new int[length];
            if (length > 0) {
                for (int i8 = 0; i8 < length; i8++) {
                    iArr4[i8] = typedArrayObtainTypedArray.getDimensionPixelSize(i8, -1);
                }
                i6.f6935f = I.b(iArr4);
                i6.h();
            }
            typedArrayObtainTypedArray.recycle();
        }
        typedArrayObtainStyledAttributes3.recycle();
        if (i6.f6931a == 1) {
            if (!i6.g) {
                DisplayMetrics displayMetrics = context2.getResources().getDisplayMetrics();
                if (dimension2 == f3) {
                    i5 = 2;
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                } else {
                    i5 = 2;
                }
                if (fApplyDimension == f3) {
                    fApplyDimension = TypedValue.applyDimension(i5, 112.0f, displayMetrics);
                }
                if (dimension == f3) {
                    dimension = 1.0f;
                }
                i6.i(dimension2, fApplyDimension, dimension);
            }
            i6.g();
        }
        if (Z0.f7023a && i6.f6931a != 0) {
            int[] iArr5 = i6.f6935f;
            if (iArr5.length > 0) {
                if (AbstractC0272w.a(textView) != f3) {
                    AbstractC0272w.b(textView, Math.round(i6.d), Math.round(i6.f6934e), Math.round(i6.f6933c), 0);
                } else {
                    AbstractC0272w.c(textView, iArr5, 0);
                }
            }
        }
        TypedArray typedArrayObtainStyledAttributes4 = context.obtainStyledAttributes(attributeSet, iArr);
        int resourceId4 = typedArrayObtainStyledAttributes4.getResourceId(8, -1);
        Drawable drawableA = resourceId4 != -1 ? c0255n.a(context, resourceId4) : null;
        int resourceId5 = typedArrayObtainStyledAttributes4.getResourceId(13, -1);
        Drawable drawableA2 = resourceId5 != -1 ? c0255n.a(context, resourceId5) : null;
        int resourceId6 = typedArrayObtainStyledAttributes4.getResourceId(9, -1);
        Drawable drawableA3 = resourceId6 != -1 ? c0255n.a(context, resourceId6) : null;
        int resourceId7 = typedArrayObtainStyledAttributes4.getResourceId(6, -1);
        Drawable drawableA4 = resourceId7 != -1 ? c0255n.a(context, resourceId7) : null;
        int resourceId8 = typedArrayObtainStyledAttributes4.getResourceId(10, -1);
        Drawable drawableA5 = resourceId8 != -1 ? c0255n.a(context, resourceId8) : null;
        int resourceId9 = typedArrayObtainStyledAttributes4.getResourceId(7, -1);
        Drawable drawableA6 = resourceId9 != -1 ? c0255n.a(context, resourceId9) : null;
        if (drawableA5 != null || drawableA6 != null) {
            Drawable[] drawableArrA = AbstractC0268u.a(textView);
            if (drawableA5 == null) {
                drawableA5 = drawableArrA[0];
            }
            if (drawableA2 == null) {
                drawableA2 = drawableArrA[1];
            }
            if (drawableA6 == null) {
                drawableA6 = drawableArrA[2];
            }
            if (drawableA4 == null) {
                drawableA4 = drawableArrA[r3];
            }
            AbstractC0268u.b(textView, drawableA5, drawableA2, drawableA6, drawableA4);
        } else if (drawableA != null || drawableA2 != null || drawableA3 != null || drawableA4 != null) {
            Drawable[] drawableArrA2 = AbstractC0268u.a(textView);
            Drawable drawable = drawableArrA2[0];
            if (drawable == null && drawableArrA2[2] == null) {
                Drawable[] compoundDrawables = textView.getCompoundDrawables();
                if (drawableA == null) {
                    drawableA = compoundDrawables[0];
                }
                if (drawableA2 == null) {
                    drawableA2 = compoundDrawables[1];
                }
                if (drawableA3 == null) {
                    drawableA3 = compoundDrawables[2];
                }
                if (drawableA4 == null) {
                    drawableA4 = compoundDrawables[3];
                }
                textView.setCompoundDrawablesWithIntrinsicBounds(drawableA, drawableA2, drawableA3, drawableA4);
            } else {
                if (drawableA2 == null) {
                    drawableA2 = drawableArrA2[1];
                }
                Drawable drawable2 = drawableArrA2[2];
                if (drawableA4 == null) {
                    drawableA4 = drawableArrA2[r3];
                }
                AbstractC0268u.b(textView, drawable, drawableA2, drawable2, drawableA4);
            }
        }
        if (typedArrayObtainStyledAttributes4.hasValue(11)) {
            if (!typedArrayObtainStyledAttributes4.hasValue(11) || (resourceId = typedArrayObtainStyledAttributes4.getResourceId(11, 0)) == 0 || (colorStateList = d4.a.r(context, resourceId)) == null) {
                colorStateList = typedArrayObtainStyledAttributes4.getColorStateList(11);
            }
            textView.setCompoundDrawableTintList(colorStateList);
        }
        if (typedArrayObtainStyledAttributes4.hasValue(12)) {
            textView.setCompoundDrawableTintMode(N.c(typedArrayObtainStyledAttributes4.getInt(12, -1), null));
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes4.getDimensionPixelSize(15, -1);
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes4.getDimensionPixelSize(18, -1);
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes4.getDimensionPixelSize(19, -1);
        typedArrayObtainStyledAttributes4.recycle();
        if (dimensionPixelSize != -1) {
            k2.a.H(textView, dimensionPixelSize);
        }
        if (dimensionPixelSize2 != -1) {
            k2.a.I(textView, dimensionPixelSize2);
        }
        if (dimensionPixelSize3 != -1) {
            if (dimensionPixelSize3 < 0) {
                throw new IllegalArgumentException();
            }
            int fontMetricsInt = textView.getPaint().getFontMetricsInt(null);
            if (dimensionPixelSize3 != fontMetricsInt) {
                textView.setLineSpacing(dimensionPixelSize3 - fontMetricsInt, 1.0f);
            }
        }
    }

    public final void e(Context context, int i4) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i4, a.f5242s);
        i iVar = new i(context, typedArrayObtainStyledAttributes);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(14);
        TextView textView = this.f7118a;
        if (zHasValue) {
            textView.setAllCaps(typedArrayObtainStyledAttributes.getBoolean(14, false));
        }
        int i5 = Build.VERSION.SDK_INT;
        if (typedArrayObtainStyledAttributes.hasValue(0) && typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        f(context, iVar);
        if (i5 >= 26 && typedArrayObtainStyledAttributes.hasValue(13) && (string = typedArrayObtainStyledAttributes.getString(13)) != null) {
            AbstractC0272w.d(textView, string);
        }
        iVar.V();
        Typeface typeface = this.f7127l;
        if (typeface != null) {
            textView.setTypeface(typeface, this.f7125j);
        }
    }

    public final void f(Context context, i iVar) {
        String string;
        int i4 = this.f7125j;
        TypedArray typedArray = (TypedArray) iVar.f206m;
        this.f7125j = typedArray.getInt(2, i4);
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 28) {
            int i6 = typedArray.getInt(11, -1);
            this.f7126k = i6;
            if (i6 != -1) {
                this.f7125j &= 2;
            }
        }
        if (!typedArray.hasValue(10) && !typedArray.hasValue(12)) {
            if (typedArray.hasValue(1)) {
                this.f7128m = false;
                int i7 = typedArray.getInt(1, 1);
                if (i7 == 1) {
                    this.f7127l = Typeface.SANS_SERIF;
                    return;
                } else if (i7 == 2) {
                    this.f7127l = Typeface.SERIF;
                    return;
                } else {
                    if (i7 != 3) {
                        return;
                    }
                    this.f7127l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.f7127l = null;
        int i8 = typedArray.hasValue(12) ? 12 : 10;
        int i9 = this.f7126k;
        int i10 = this.f7125j;
        if (!context.isRestricted()) {
            WeakReference weakReference = new WeakReference(this.f7118a);
            g gVar = new g();
            gVar.d = this;
            gVar.f1853a = i9;
            gVar.f1854b = i10;
            gVar.f1855c = weakReference;
            try {
                Typeface typefaceI = iVar.I(i8, this.f7125j, gVar);
                if (typefaceI != null) {
                    if (i5 < 28 || this.f7126k == -1) {
                        this.f7127l = typefaceI;
                    } else {
                        this.f7127l = AbstractC0274x.a(Typeface.create(typefaceI, 0), this.f7126k, (this.f7125j & 2) != 0);
                    }
                }
                this.f7128m = this.f7127l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f7127l != null || (string = typedArray.getString(i8)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.f7126k == -1) {
            this.f7127l = Typeface.create(string, this.f7125j);
        } else {
            this.f7127l = AbstractC0274x.a(Typeface.create(string, 0), this.f7126k, (this.f7125j & 2) != 0);
        }
    }
}

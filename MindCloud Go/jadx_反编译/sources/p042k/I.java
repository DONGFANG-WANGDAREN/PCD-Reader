package p042k;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.Log;
import android.util.TypedValue;
import android.widget.TextView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class I {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final RectF f6929l = new RectF();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final ConcurrentHashMap f6930m = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6931a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f6932b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f6933c = -1.0f;
    public float d = -1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f6934e = -1.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f6935f = new int[0];
    public boolean g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public TextPaint f6936h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextView f6937i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Context f6938j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final F f6939k;

    static {
        new ConcurrentHashMap();
    }

    public I(TextView textView) {
        this.f6937i = textView;
        this.f6938j = textView.getContext();
        if (Build.VERSION.SDK_INT >= 29) {
            this.f6939k = new G();
        } else {
            this.f6939k = new F();
        }
    }

    public static int[] b(int[] iArr) {
        int length = iArr.length;
        if (length != 0) {
            Arrays.sort(iArr);
            ArrayList arrayList = new ArrayList();
            for (int i4 : iArr) {
                if (i4 > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i4)) < 0) {
                    arrayList.add(Integer.valueOf(i4));
                }
            }
            if (length != arrayList.size()) {
                int size = arrayList.size();
                int[] iArr2 = new int[size];
                for (int i5 = 0; i5 < size; i5++) {
                    iArr2[i5] = ((Integer) arrayList.get(i5)).intValue();
                }
                return iArr2;
            }
        }
        return iArr;
    }

    public static Method d(String str) {
        try {
            ConcurrentHashMap concurrentHashMap = f6930m;
            Method declaredMethod = (Method) concurrentHashMap.get(str);
            if (declaredMethod != null || (declaredMethod = TextView.class.getDeclaredMethod(str, null)) == null) {
                return declaredMethod;
            }
            declaredMethod.setAccessible(true);
            concurrentHashMap.put(str, declaredMethod);
            return declaredMethod;
        } catch (Exception e5) {
            Log.w("ACTVAutoSizeHelper", "Failed to retrieve TextView#" + str + "() method", e5);
            return null;
        }
    }

    public static Object e(String str, Object obj, Object obj2) {
        try {
            return d(str).invoke(obj, null);
        } catch (Exception e5) {
            Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#" + str + "() method", e5);
            return obj2;
        }
    }

    public final void a() {
        if (this.f6931a != 0) {
            if (this.f6932b) {
                if (this.f6937i.getMeasuredHeight() <= 0 || this.f6937i.getMeasuredWidth() <= 0) {
                    return;
                }
                int measuredWidth = this.f6939k.b(this.f6937i) ? 1048576 : (this.f6937i.getMeasuredWidth() - this.f6937i.getTotalPaddingLeft()) - this.f6937i.getTotalPaddingRight();
                int height = (this.f6937i.getHeight() - this.f6937i.getCompoundPaddingBottom()) - this.f6937i.getCompoundPaddingTop();
                if (measuredWidth <= 0 || height <= 0) {
                    return;
                }
                RectF rectF = f6929l;
                synchronized (rectF) {
                    try {
                        rectF.setEmpty();
                        rectF.right = measuredWidth;
                        rectF.bottom = height;
                        float fC = c(rectF);
                        if (fC != this.f6937i.getTextSize()) {
                            f(fC, 0);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            this.f6932b = true;
        }
    }

    public final int c(RectF rectF) {
        CharSequence transformation;
        int length = this.f6935f.length;
        if (length == 0) {
            throw new IllegalStateException("No available text sizes to choose from.");
        }
        int i4 = length - 1;
        int i5 = 0;
        int i6 = 1;
        while (i6 <= i4) {
            int i7 = (i6 + i4) / 2;
            int i8 = this.f6935f[i7];
            TextView textView = this.f6937i;
            CharSequence text = textView.getText();
            TransformationMethod transformationMethod = textView.getTransformationMethod();
            if (transformationMethod != null && (transformation = transformationMethod.getTransformation(text, textView)) != null) {
                text = transformation;
            }
            int iB = C.b(textView);
            TextPaint textPaint = this.f6936h;
            if (textPaint == null) {
                this.f6936h = new TextPaint();
            } else {
                textPaint.reset();
            }
            this.f6936h.set(textView.getPaint());
            this.f6936h.setTextSize(i8);
            StaticLayout staticLayoutA = E.a(text, (Layout.Alignment) e("getLayoutAlignment", textView, Layout.Alignment.ALIGN_NORMAL), Math.round(rectF.right), iB, textView, this.f6936h, this.f6939k);
            if ((iB == -1 || (staticLayoutA.getLineCount() <= iB && staticLayoutA.getLineEnd(staticLayoutA.getLineCount() - 1) == text.length())) && staticLayoutA.getHeight() <= rectF.bottom) {
                int i9 = i7 + 1;
                i5 = i6;
                i6 = i9;
            } else {
                i5 = i7 - 1;
                i4 = i5;
            }
        }
        return this.f6935f[i5];
    }

    public final void f(float f3, int i4) {
        Context context = this.f6938j;
        float fApplyDimension = TypedValue.applyDimension(i4, f3, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics());
        TextView textView = this.f6937i;
        if (fApplyDimension != textView.getPaint().getTextSize()) {
            textView.getPaint().setTextSize(fApplyDimension);
            boolean zA = D.a(textView);
            if (textView.getLayout() != null) {
                this.f6932b = false;
                try {
                    Method methodD = d("nullLayouts");
                    if (methodD != null) {
                        methodD.invoke(textView, null);
                    }
                } catch (Exception e5) {
                    Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#nullLayouts() method", e5);
                }
                if (zA) {
                    textView.forceLayout();
                } else {
                    textView.requestLayout();
                }
                textView.invalidate();
            }
        }
    }

    public final boolean g() {
        if (this.f6931a == 1) {
            if (!this.g || this.f6935f.length == 0) {
                int iFloor = ((int) Math.floor((this.f6934e - this.d) / this.f6933c)) + 1;
                int[] iArr = new int[iFloor];
                for (int i4 = 0; i4 < iFloor; i4++) {
                    iArr[i4] = Math.round((i4 * this.f6933c) + this.d);
                }
                this.f6935f = b(iArr);
            }
            this.f6932b = true;
        } else {
            this.f6932b = false;
        }
        return this.f6932b;
    }

    public final boolean h() {
        int[] iArr = this.f6935f;
        int length = iArr.length;
        boolean z4 = length > 0;
        this.g = z4;
        if (z4) {
            this.f6931a = 1;
            this.d = iArr[0];
            this.f6934e = iArr[length - 1];
            this.f6933c = -1.0f;
        }
        return z4;
    }

    public final void i(float f3, float f5, float f6) {
        if (f3 <= 0.0f) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f3 + "px) is less or equal to (0px)");
        }
        if (f5 <= f3) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f5 + "px) is less or equal to minimum auto-size text size (" + f3 + "px)");
        }
        if (f6 <= 0.0f) {
            throw new IllegalArgumentException("The auto-size step granularity (" + f6 + "px) is less or equal to (0px)");
        }
        this.f6931a = 1;
        this.d = f3;
        this.f6934e = f5;
        this.f6933c = f6;
        this.g = false;
    }
}

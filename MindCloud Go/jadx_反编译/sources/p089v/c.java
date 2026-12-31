package p089v;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Color;
import android.os.Build;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.TypedValue;
import android.util.Xml;
import com.mindcloudgo.go.R;
import java.lang.reflect.Array;
import org.xmlpull.v1.XmlPullParserException;
import p071r.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f8804a = new ThreadLocal();

    /* JADX WARN: Code duplicated, block: B:40:0x00a3  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v3, types: [android.content.res.Resources] */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r36v0, types: [android.content.res.Resources] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v5, types: [android.content.res.TypedArray] */
    public static ColorStateList a(Resources resources, XmlResourceParser xmlResourceParser, Resources.Theme theme) {
        int next;
        int depth;
        int color;
        float f3;
        int i4;
        int iB;
        TypedValue typedValue;
        resources = resources;
        theme = theme;
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlResourceParser);
        do {
            next = xmlResourceParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xmlResourceParser.getName();
        if (!name.equals("selector")) {
            throw new XmlPullParserException(xmlResourceParser.getPositionDescription() + ": invalid color state list tag " + name);
        }
        ?? r4 = 1;
        int depth2 = xmlResourceParser.getDepth() + 1;
        Object[] objArr = new int[20][];
        int[] iArr = new int[20];
        int i5 = 0;
        int i6 = 0;
        while (true) {
            int next2 = xmlResourceParser.next();
            if (next2 == r4 || ((depth = xmlResourceParser.getDepth()) < depth2 && next2 == 3)) {
                break;
            }
            if (next2 == 2 && depth <= depth2 && xmlResourceParser.getName().equals("item")) {
                int[] iArr2 = a.f8055a;
                ?? ObtainAttributes = theme == null ? resources.obtainAttributes(attributeSetAsAttributeSet, iArr2) : theme.obtainStyledAttributes(attributeSetAsAttributeSet, iArr2, i5, i5);
                int resourceId = ObtainAttributes.getResourceId(i5, -1);
                if (resourceId != -1) {
                    ThreadLocal threadLocal = f8804a;
                    TypedValue typedValue2 = (TypedValue) threadLocal.get();
                    if (typedValue2 == null) {
                        typedValue = new TypedValue();
                        threadLocal.set(typedValue);
                    } else {
                        typedValue = typedValue2;
                    }
                    resources.getValue(resourceId, typedValue, r4);
                    int i7 = typedValue.type;
                    if (i7 < 28 || i7 > 31) {
                        try {
                            color = a(resources, resources.getXml(resourceId), theme).getDefaultColor();
                        } catch (Exception unused) {
                            color = ObtainAttributes.getColor(i5, -65281);
                        }
                    } else {
                        color = ObtainAttributes.getColor(i5, -65281);
                    }
                } else {
                    color = ObtainAttributes.getColor(i5, -65281);
                }
                if (ObtainAttributes.hasValue(r4)) {
                    f3 = ObtainAttributes.getFloat(r4, 1.0f);
                } else {
                    f3 = ObtainAttributes.hasValue(3) ? ObtainAttributes.getFloat(3, 1.0f) : 1.0f;
                }
                ?? r16 = r4;
                float f5 = (Build.VERSION.SDK_INT < 31 || !ObtainAttributes.hasValue(2)) ? ObtainAttributes.getFloat(4, -1.0f) : ObtainAttributes.getFloat(2, -1.0f);
                ObtainAttributes.recycle();
                int attributeCount = attributeSetAsAttributeSet.getAttributeCount();
                int[] iArr3 = new int[attributeCount];
                int i8 = i5;
                int i9 = i8;
                while (i8 < attributeCount) {
                    int attributeNameResource = attributeSetAsAttributeSet.getAttributeNameResource(i8);
                    if (attributeNameResource != 16843173 && attributeNameResource != 16843551 && attributeNameResource != R.attr.alpha && attributeNameResource != R.attr.lStar) {
                        int i10 = i9 + 1;
                        if (!attributeSetAsAttributeSet.getAttributeBooleanValue(i8, false)) {
                            attributeNameResource = -attributeNameResource;
                        }
                        iArr3[i9] = attributeNameResource;
                        i9 = i10;
                    }
                    i8++;
                }
                int[] iArrTrimStateSet = StateSet.trimStateSet(iArr3, i9);
                float f6 = 100.0f;
                boolean z4 = (f5 < 0.0f || f5 > 100.0f) ? false : r16 == true ? 1 : 0;
                if (f3 != 1.0f || z4) {
                    int iAlpha = (int) ((Color.alpha(color) * f3) + 0.5f);
                    if (iAlpha < 0) {
                        i4 = 0;
                    } else {
                        i4 = 255;
                        if (iAlpha <= 255) {
                            i4 = iAlpha;
                        }
                    }
                    if (z4) {
                        a aVarA = a.a(color);
                        float f7 = aVarA.f8796a;
                        float f8 = aVarA.f8797b;
                        l lVar = l.f8824k;
                        if (f8 >= 1.0d && Math.round(f5) > 0.0d && Math.round(f5) < 100.0d) {
                            float fMin = f7 < 0.0f ? 0.0f : Math.min(360.0f, f7);
                            float f9 = 0.0f;
                            float f10 = f8;
                            boolean z5 = r16 == true ? 1 : 0;
                            a aVar = null;
                            while (true) {
                                if (Math.abs(f9 - f8) < 0.4f) {
                                    iArrTrimStateSet = iArrTrimStateSet;
                                    attributeSetAsAttributeSet = attributeSetAsAttributeSet;
                                    depth2 = depth2;
                                    if (aVar != null) {
                                        iB = aVar.c(lVar);
                                        break;
                                    }
                                    iB = b.b(f5);
                                    break;
                                }
                                float f11 = 1000.0f;
                                float f12 = f6;
                                float f13 = 0.0f;
                                float f14 = 1000.0f;
                                a aVar2 = null;
                                while (true) {
                                    if (Math.abs(f13 - f12) <= 0.01f) {
                                        iArrTrimStateSet = iArrTrimStateSet;
                                        attributeSetAsAttributeSet = attributeSetAsAttributeSet;
                                        depth2 = depth2;
                                        f6 = f6;
                                        break;
                                    }
                                    f6 = f6;
                                    float f15 = ((f12 - f13) / 2.0f) + f13;
                                    iArrTrimStateSet = iArrTrimStateSet;
                                    int iC = a.b(f15, f10, fMin).c(l.f8824k);
                                    float fC = b.c(Color.red(iC));
                                    float fC2 = b.c(Color.green(iC));
                                    float fC3 = b.c(Color.blue(iC));
                                    float[] fArr = b.d[r16 == true ? 1 : 0];
                                    float f16 = ((fC3 * fArr[2]) + ((fC2 * fArr[r16 == true ? 1 : 0]) + (fC * fArr[0]))) / f6;
                                    float fCbrt = f16 <= 0.008856452f ? f16 * 903.2963f : (((float) Math.cbrt(f16)) * 116.0f) - 16.0f;
                                    float fAbs = Math.abs(f5 - fCbrt);
                                    if (fAbs < 0.2f) {
                                        a aVarA2 = a.a(iC);
                                        attributeSetAsAttributeSet = attributeSetAsAttributeSet;
                                        a aVarB = a.b(aVarA2.f8798c, aVarA2.f8797b, fMin);
                                        float f17 = aVarA2.d - aVarB.d;
                                        float f18 = aVarA2.f8799e - aVarB.f8799e;
                                        float f19 = aVarA2.f8800f - aVarB.f8800f;
                                        depth2 = depth2;
                                        float fPow = (float) (Math.pow(Math.sqrt((f19 * f19) + (f18 * f18) + (f17 * f17)), 0.63d) * 1.41d);
                                        if (fPow <= 1.0f) {
                                            f14 = fPow;
                                            f11 = fAbs;
                                            aVar2 = aVarA2;
                                        }
                                    } else {
                                        attributeSetAsAttributeSet = attributeSetAsAttributeSet;
                                        depth2 = depth2;
                                    }
                                    if (f11 == 0.0f && f14 == 0.0f) {
                                        break;
                                    }
                                    if (fCbrt < f5) {
                                        f13 = f15;
                                    } else {
                                        f12 = f15;
                                    }
                                    f6 = f6;
                                    iArrTrimStateSet = iArrTrimStateSet;
                                    attributeSetAsAttributeSet = attributeSetAsAttributeSet;
                                    depth2 = depth2;
                                }
                                a aVar3 = aVar2;
                                if (!z5) {
                                    if (aVar3 == null) {
                                        f8 = f10;
                                    } else {
                                        aVar = aVar3;
                                        f9 = f10;
                                    }
                                    f10 = ((f8 - f9) / 2.0f) + f9;
                                } else {
                                    if (aVar3 != null) {
                                        iB = aVar3.c(lVar);
                                        break;
                                    }
                                    f10 = ((f8 - f9) / 2.0f) + f9;
                                    z5 = false;
                                }
                            }
                        } else {
                            iArrTrimStateSet = iArrTrimStateSet;
                            attributeSetAsAttributeSet = attributeSetAsAttributeSet;
                            depth2 = depth2;
                            iB = b.b(f5);
                        }
                        color = iB;
                    } else {
                        iArrTrimStateSet = iArrTrimStateSet;
                        attributeSetAsAttributeSet = attributeSetAsAttributeSet;
                        depth2 = depth2;
                    }
                    color = (16777215 & color) | (i4 << 24);
                } else {
                    iArrTrimStateSet = iArrTrimStateSet;
                    attributeSetAsAttributeSet = attributeSetAsAttributeSet;
                    depth2 = depth2;
                }
                int i11 = i6 + 1;
                if (i11 > iArr.length) {
                    int[] iArr4 = new int[i6 <= 4 ? 8 : i6 * 2];
                    System.arraycopy(iArr, 0, iArr4, 0, i6);
                    iArr = iArr4;
                }
                iArr[i6] = color;
                if (i11 > objArr.length) {
                    Object[] objArr2 = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i6 > 4 ? i6 * 2 : 8);
                    System.arraycopy(objArr, 0, objArr2, 0, i6);
                    objArr = objArr2;
                }
                objArr[i6] = iArrTrimStateSet;
                objArr = (int[][]) objArr;
                i6 = i11;
                r4 = r16 == true ? 1 : 0;
                attributeSetAsAttributeSet = attributeSetAsAttributeSet;
                depth2 = depth2;
                i5 = 0;
            } else {
                AttributeSet attributeSet = attributeSetAsAttributeSet;
                int i12 = depth2;
                r4 = r4 == true ? 1 : 0;
                attributeSetAsAttributeSet = attributeSet;
                depth2 = i12;
                i5 = 0;
            }
        }
        int[] iArr5 = new int[i6];
        int[][] iArr6 = new int[i6][];
        System.arraycopy(iArr, 0, iArr5, 0, i6);
        System.arraycopy(objArr, 0, iArr6, 0, i6);
        return new ColorStateList(iArr6, iArr5);
    }
}

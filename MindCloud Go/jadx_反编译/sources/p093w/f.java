package p093w;

import B.l;
import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p089v.e;

/* JADX INFO: loaded from: classes.dex */
public class f extends d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Class f9035f;
    public final Constructor g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Method f9036h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Method f9037i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Method f9038j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Method f9039k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Method f9040l;

    public f() throws NoSuchMethodException {
        Method methodS;
        Constructor<?> constructor;
        Method methodR;
        Method method;
        Method method2;
        Method method3;
        Class<?> cls = null;
        try {
            Class<?> cls2 = Class.forName("android.graphics.FontFamily");
            constructor = cls2.getConstructor(null);
            methodR = r(cls2);
            Class cls3 = Integer.TYPE;
            method = cls2.getMethod("addFontFromBuffer", ByteBuffer.class, cls3, FontVariationAxis[].class, cls3, cls3);
            method2 = cls2.getMethod("freeze", null);
            method3 = cls2.getMethod("abortCreation", null);
            methodS = s(cls2);
            cls = cls2;
        } catch (ClassNotFoundException | NoSuchMethodException e5) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class ".concat(e5.getClass().getName()), e5);
            methodS = null;
            constructor = null;
            methodR = null;
            method = null;
            method2 = null;
            method3 = null;
        }
        this.f9035f = cls;
        this.g = constructor;
        this.f9036h = methodR;
        this.f9037i = method;
        this.f9038j = method2;
        this.f9039k = method3;
        this.f9040l = methodS;
    }

    public static Method r(Class cls) {
        Class cls2 = Boolean.TYPE;
        Class cls3 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls3, cls2, cls3, cls3, cls3, FontVariationAxis[].class);
    }

    @Override // p093w.d, p093w.j
    public final Typeface e(Context context, e eVar, Resources resources, int i4) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Object objNewInstance;
        Method method = this.f9036h;
        if (method == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        if (method == null) {
            return super.e(context, eVar, resources, i4);
        }
        try {
            objNewInstance = this.g.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance != null) {
            p089v.f[] fVarArr = eVar.f8805a;
            int length = fVarArr.length;
            int i5 = 0;
            while (i5 < length) {
                p089v.f fVar = fVarArr[i5];
                Context context2 = context;
                if (o(context2, objNewInstance, fVar.f8806a, fVar.f8809e, fVar.f8807b, fVar.f8808c ? 1 : 0, FontVariationAxis.fromFontVariationSettings(fVar.d))) {
                    i5++;
                    context = context2;
                } else {
                    try {
                        this.f9039k.invoke(objNewInstance, null);
                    } catch (IllegalAccessException | InvocationTargetException unused2) {
                    }
                }
            }
            if (q(objNewInstance)) {
                return p(objNewInstance);
            }
        }
        return null;
    }

    @Override // p093w.d, p093w.j
    public final Typeface f(Context context, l[] lVarArr, int i4) throws IOException {
        Object objNewInstance;
        Typeface typefaceP;
        boolean zBooleanValue;
        if (lVarArr.length >= 1) {
            Method method = this.f9036h;
            if (method == null) {
                Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
            }
            try {
                if (method != null) {
                    HashMap map = new HashMap();
                    for (l lVar : lVarArr) {
                        if (lVar.f102f == 0) {
                            Uri uri = lVar.f98a;
                            if (!map.containsKey(uri)) {
                                map.put(uri, k.i(context, uri));
                            }
                        }
                    }
                    Map mapUnmodifiableMap = Collections.unmodifiableMap(map);
                    try {
                        objNewInstance = this.g.newInstance(null);
                    } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
                        objNewInstance = null;
                    }
                    if (objNewInstance != null) {
                        int length = lVarArr.length;
                        int i5 = 0;
                        boolean z4 = false;
                        while (true) {
                            Method method2 = this.f9039k;
                            if (i5 >= length) {
                                if (!z4) {
                                    method2.invoke(objNewInstance, null);
                                    break;
                                }
                                if (!q(objNewInstance) || (typefaceP = p(objNewInstance)) == null) {
                                    break;
                                    break;
                                }
                                return Typeface.create(typefaceP, i4);
                            }
                            l lVar2 = lVarArr[i5];
                            ByteBuffer byteBuffer = (ByteBuffer) mapUnmodifiableMap.get(lVar2.f98a);
                            if (byteBuffer != null) {
                                try {
                                    zBooleanValue = ((Boolean) this.f9037i.invoke(objNewInstance, byteBuffer, Integer.valueOf(lVar2.f99b), null, Integer.valueOf(lVar2.f100c), Integer.valueOf(lVar2.d ? 1 : 0))).booleanValue();
                                } catch (IllegalAccessException | InvocationTargetException unused2) {
                                    zBooleanValue = false;
                                }
                                if (!zBooleanValue) {
                                    method2.invoke(objNewInstance, null);
                                    break;
                                }
                                z4 = true;
                            }
                            i5++;
                            z4 = z4;
                        }
                    }
                } else {
                    l lVarJ = j.j(lVarArr, i4);
                    ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(lVarJ.f98a, "r", null);
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        try {
                            Typeface typefaceBuild = new Typeface.Builder(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).setWeight(lVarJ.f100c).setItalic(lVarJ.d).build();
                            parcelFileDescriptorOpenFileDescriptor.close();
                            return typefaceBuild;
                        } catch (Throwable th) {
                            try {
                                parcelFileDescriptorOpenFileDescriptor.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    }
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                        return null;
                    }
                }
            } catch (IOException | IllegalAccessException | InvocationTargetException unused3) {
            }
        }
        return null;
    }

    @Override // p093w.j
    public final Typeface h(Context context, Resources resources, int i4, String str, int i5) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Object objNewInstance;
        Method method = this.f9036h;
        if (method == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        if (method == null) {
            return super.h(context, resources, i4, str, i5);
        }
        try {
            objNewInstance = this.g.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance != null) {
            if (!o(context, objNewInstance, str, 0, -1, -1, null)) {
                try {
                    this.f9039k.invoke(objNewInstance, null);
                } catch (IllegalAccessException | InvocationTargetException unused2) {
                }
            } else if (q(objNewInstance)) {
                return p(objNewInstance);
            }
        }
        return null;
    }

    public final boolean o(Context context, Object obj, String str, int i4, int i5, int i6, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.f9036h.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public Typeface p(Object obj) {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) this.f9035f, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.f9040l.invoke(null, objNewInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public final boolean q(Object obj) {
        try {
            return ((Boolean) this.f9038j.invoke(obj, null)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public Method s(Class cls) throws NoSuchMethodException {
        Class<?> cls2 = Array.newInstance((Class<?>) cls, 1).getClass();
        Class cls3 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", cls2, cls3, cls3);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }
}

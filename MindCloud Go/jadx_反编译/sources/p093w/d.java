package p093w;

import B.l;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p089v.e;
import p089v.f;

/* JADX INFO: loaded from: classes.dex */
public class d extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Class f9028a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Constructor f9029b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Method f9030c = null;
    public static Method d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f9031e = false;

    public static boolean m(Object obj, String str, int i4, boolean z4) throws NoSuchMethodException {
        n();
        try {
            return ((Boolean) f9030c.invoke(obj, str, Integer.valueOf(i4), Boolean.valueOf(z4))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e5) {
            throw new RuntimeException(e5);
        }
    }

    public static void n() throws NoSuchMethodException {
        Method method;
        Class<?> cls;
        Method method2;
        if (f9031e) {
            return;
        }
        f9031e = true;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e5) {
            Log.e("TypefaceCompatApi21Impl", e5.getClass().getName(), e5);
            method = null;
            cls = null;
            method2 = null;
        }
        f9029b = constructor;
        f9028a = cls;
        f9030c = method2;
        d = method;
    }

    @Override // p093w.j
    public Typeface e(Context context, e eVar, Resources resources, int i4) throws NoSuchMethodException {
        n();
        try {
            Object objNewInstance = f9029b.newInstance(null);
            for (f fVar : eVar.f8805a) {
                File fileE = k.e(context);
                if (fileE == null) {
                    return null;
                }
                try {
                    if (!k.b(fileE, resources, fVar.f8810f)) {
                        return null;
                    }
                    if (!m(objNewInstance, fileE.getPath(), fVar.f8807b, fVar.f8808c)) {
                        return null;
                    }
                    fileE.delete();
                } catch (RuntimeException unused) {
                    return null;
                } finally {
                    fileE.delete();
                }
            }
            n();
            try {
                Object objNewInstance2 = Array.newInstance((Class<?>) f9028a, 1);
                Array.set(objNewInstance2, 0, objNewInstance);
                return (Typeface) d.invoke(null, objNewInstance2);
            } catch (IllegalAccessException | InvocationTargetException e5) {
                throw new RuntimeException(e5);
            }
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // p093w.j
    public Typeface f(Context context, l[] lVarArr, int i4) {
        File file;
        Typeface typefaceCreateFromFile;
        if (lVarArr.length >= 1) {
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(j.j(lVarArr, i4).f98a, "r", null);
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    try {
                        try {
                            String str = Os.readlink("/proc/self/fd/" + parcelFileDescriptorOpenFileDescriptor.getFd());
                            file = OsConstants.S_ISREG(Os.stat(str).st_mode) ? new File(str) : null;
                        } catch (Throwable th) {
                            try {
                                parcelFileDescriptorOpenFileDescriptor.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (ErrnoException unused) {
                    }
                    if (file != null && file.canRead()) {
                        Typeface typefaceCreateFromFile2 = Typeface.createFromFile(file);
                        parcelFileDescriptorOpenFileDescriptor.close();
                        return typefaceCreateFromFile2;
                    }
                    FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                    try {
                        File fileE = k.e(context);
                        if (fileE == null) {
                            typefaceCreateFromFile = null;
                        } else {
                            try {
                                if (k.c(fileE, fileInputStream)) {
                                    typefaceCreateFromFile = Typeface.createFromFile(fileE.getPath());
                                    fileE.delete();
                                } else {
                                    fileE.delete();
                                    typefaceCreateFromFile = null;
                                }
                            } catch (RuntimeException unused2) {
                            } catch (Throwable th3) {
                                fileE.delete();
                                throw th3;
                            }
                        }
                        fileInputStream.close();
                        parcelFileDescriptorOpenFileDescriptor.close();
                        return typefaceCreateFromFile;
                    } catch (Throwable th4) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable th5) {
                            th4.addSuppressed(th5);
                        }
                        throw th4;
                    }
                }
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return null;
                }
            } catch (IOException unused3) {
            }
        }
        return null;
    }
}

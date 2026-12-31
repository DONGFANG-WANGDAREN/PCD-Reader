package p093w;

import B.l;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.List;
import p057o.j;
import p089v.f;

/* JADX INFO: loaded from: classes.dex */
public final class e extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class f9032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Constructor f9033b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Method f9034c;
    public static final Method d;

    static {
        Class<?> cls;
        Method method;
        Method method2;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            Class cls2 = Integer.TYPE;
            method2 = cls.getMethod("addFontWeightStyle", ByteBuffer.class, cls2, List.class, cls2, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e5) {
            Log.e("TypefaceCompatApi24Impl", e5.getClass().getName(), e5);
            cls = null;
            method = null;
            method2 = null;
        }
        f9033b = constructor;
        f9032a = cls;
        f9034c = method2;
        d = method;
    }

    public static boolean m(Object obj, ByteBuffer byteBuffer, int i4, int i5, boolean z4) {
        try {
            return ((Boolean) f9034c.invoke(obj, byteBuffer, Integer.valueOf(i4), null, Integer.valueOf(i5), Boolean.valueOf(z4))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public static Typeface n(Object obj) {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) f9032a, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) d.invoke(null, objNewInstance);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    @Override // p093w.j
    public final Typeface e(Context context, p089v.e eVar, Resources resources, int i4) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Object objNewInstance;
        MappedByteBuffer map;
        try {
            objNewInstance = f9033b.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance != null) {
            for (f fVar : eVar.f8805a) {
                int i5 = fVar.f8810f;
                File fileE = k.e(context);
                if (fileE != null) {
                    try {
                        if (k.b(fileE, resources, i5)) {
                            try {
                                FileInputStream fileInputStream = new FileInputStream(fileE);
                                try {
                                    FileChannel channel = fileInputStream.getChannel();
                                    map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                                    fileInputStream.close();
                                    fileE.delete();
                                } catch (Throwable th) {
                                    try {
                                        fileInputStream.close();
                                    } catch (Throwable th2) {
                                        th.addSuppressed(th2);
                                    }
                                    throw th;
                                }
                            } catch (IOException unused2) {
                                map = null;
                            }
                        } else {
                            fileE.delete();
                        }
                        if (map != null && m(objNewInstance, map, fVar.f8809e, fVar.f8807b, fVar.f8808c)) {
                        }
                    } catch (Throwable th3) {
                        fileE.delete();
                        throw th3;
                    }
                }
                map = null;
                if (map != null) {
                }
            }
            return n(objNewInstance);
        }
        return null;
    }

    @Override // p093w.j
    public final Typeface f(Context context, l[] lVarArr, int i4) {
        Object objNewInstance;
        try {
            objNewInstance = f9033b.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance != null) {
            j jVar = new j(0);
            for (l lVar : lVarArr) {
                Uri uri = lVar.f98a;
                ByteBuffer byteBufferI = (ByteBuffer) jVar.get(uri);
                if (byteBufferI == null) {
                    byteBufferI = k.i(context, uri);
                    jVar.put(uri, byteBufferI);
                }
                if (byteBufferI != null && m(objNewInstance, byteBufferI, lVar.f99b, lVar.f100c, lVar.d)) {
                }
            }
            Typeface typefaceN = n(objNewInstance);
            if (typefaceN != null) {
                return Typeface.create(typefaceN, i4);
            }
        }
        return null;
    }
}

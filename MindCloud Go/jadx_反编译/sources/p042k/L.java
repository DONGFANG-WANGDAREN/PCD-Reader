package p042k;

import android.graphics.drawable.Drawable;
import io.sentry.rrweb.RRWebVideoEvent;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public abstract class L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f6945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Method f6946b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Field f6947c;
    public static final Field d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Field f6948e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Field f6949f;

    /* JADX WARN: Code duplicated, block: B:25:0x004a  */
    /* JADX WARN: Code duplicated, block: B:26:0x0057  */
    static {
        Method method;
        Field field;
        Field field2;
        Field field3;
        Field field4;
        boolean z4;
        try {
            Class<?> cls = Class.forName("android.graphics.Insets");
            method = Drawable.class.getMethod("getOpticalInsets", null);
            try {
                field = cls.getField(RRWebVideoEvent.JsonKeys.LEFT);
                try {
                    field2 = cls.getField(RRWebVideoEvent.JsonKeys.TOP);
                    try {
                        field3 = cls.getField("right");
                        try {
                            field4 = cls.getField("bottom");
                            z4 = true;
                        } catch (ClassNotFoundException | NoSuchFieldException | NoSuchMethodException unused) {
                            field4 = null;
                            z4 = false;
                        }
                    } catch (ClassNotFoundException | NoSuchFieldException | NoSuchMethodException unused2) {
                        field3 = null;
                    }
                } catch (ClassNotFoundException unused3) {
                    field2 = null;
                    field3 = field2;
                    field4 = null;
                    z4 = false;
                    if (z4) {
                        f6946b = method;
                        f6947c = field;
                        d = field2;
                        f6948e = field3;
                        f6949f = field4;
                        f6945a = true;
                        return;
                    }
                    f6946b = null;
                    f6947c = null;
                    d = null;
                    f6948e = null;
                    f6949f = null;
                    f6945a = false;
                } catch (NoSuchFieldException unused4) {
                    field2 = null;
                    field3 = field2;
                    field4 = null;
                    z4 = false;
                    if (z4) {
                        f6946b = method;
                        f6947c = field;
                        d = field2;
                        f6948e = field3;
                        f6949f = field4;
                        f6945a = true;
                        return;
                    }
                    f6946b = null;
                    f6947c = null;
                    d = null;
                    f6948e = null;
                    f6949f = null;
                    f6945a = false;
                } catch (NoSuchMethodException unused5) {
                    field2 = null;
                    field3 = field2;
                    field4 = null;
                    z4 = false;
                    if (z4) {
                        f6946b = method;
                        f6947c = field;
                        d = field2;
                        f6948e = field3;
                        f6949f = field4;
                        f6945a = true;
                        return;
                    }
                    f6946b = null;
                    f6947c = null;
                    d = null;
                    f6948e = null;
                    f6949f = null;
                    f6945a = false;
                }
            } catch (ClassNotFoundException unused6) {
                field = null;
                field2 = field;
                field3 = field2;
                field4 = null;
                z4 = false;
                if (z4) {
                    f6946b = method;
                    f6947c = field;
                    d = field2;
                    f6948e = field3;
                    f6949f = field4;
                    f6945a = true;
                    return;
                }
                f6946b = null;
                f6947c = null;
                d = null;
                f6948e = null;
                f6949f = null;
                f6945a = false;
            } catch (NoSuchFieldException unused7) {
                field = null;
                field2 = field;
                field3 = field2;
                field4 = null;
                z4 = false;
                if (z4) {
                    f6946b = method;
                    f6947c = field;
                    d = field2;
                    f6948e = field3;
                    f6949f = field4;
                    f6945a = true;
                    return;
                }
                f6946b = null;
                f6947c = null;
                d = null;
                f6948e = null;
                f6949f = null;
                f6945a = false;
            } catch (NoSuchMethodException unused8) {
                field = null;
                field2 = field;
                field3 = field2;
                field4 = null;
                z4 = false;
                if (z4) {
                    f6946b = method;
                    f6947c = field;
                    d = field2;
                    f6948e = field3;
                    f6949f = field4;
                    f6945a = true;
                    return;
                }
                f6946b = null;
                f6947c = null;
                d = null;
                f6948e = null;
                f6949f = null;
                f6945a = false;
            }
        } catch (ClassNotFoundException unused9) {
            method = null;
            field = null;
        } catch (NoSuchFieldException unused10) {
            method = null;
            field = null;
        } catch (NoSuchMethodException unused11) {
            method = null;
            field = null;
        }
        if (z4) {
            f6946b = method;
            f6947c = field;
            d = field2;
            f6948e = field3;
            f6949f = field4;
            f6945a = true;
            return;
        }
        f6946b = null;
        f6947c = null;
        d = null;
        f6948e = null;
        f6949f = null;
        f6945a = false;
    }
}

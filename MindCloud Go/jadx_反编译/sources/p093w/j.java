package p093w;

import B.l;
import E3.a;
import K3.i;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.hardware.display.DisplayManager;
import android.view.Display;
import io.sentry.SentryEvent;
import java.io.File;
import java.lang.reflect.Method;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import p089v.e;
import p106z3.f;
import p106z3.g;
import p106z3.h;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {
    public j() {
        new ConcurrentHashMap();
    }

    public static void a(Throwable th, Throwable th2) {
        i.e(th, "<this>");
        i.e(th2, SentryEvent.JsonKeys.EXCEPTION);
        if (th != th2) {
            Integer num = a.f352a;
            if (num == null || num.intValue() >= 19) {
                th.addSuppressed(th2);
                return;
            }
            Method method = D3.a.f245a;
            if (method != null) {
                method.invoke(th, th2);
            }
        }
    }

    public static void b(long j4, String str) {
        if (j4 >= 0) {
            return;
        }
        throw new IllegalArgumentException(str + " (" + j4 + ") must be >= 0");
    }

    public static void c(boolean z4) {
        if (!z4) {
            throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
        }
    }

    public static byte d(long j4) {
        p000a.a.k((j4 >> 8) == 0, "out of range: %s", j4);
        return (byte) j4;
    }

    public static boolean i(Context context) {
        Display.HdrCapabilities hdrCapabilities;
        DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
        Display display = displayManager != null ? displayManager.getDisplay(0) : null;
        if (display != null && display.isHdr() && (hdrCapabilities = display.getHdrCapabilities()) != null) {
            for (int i4 : hdrCapabilities.getSupportedHdrTypes()) {
                if (i4 == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    public static l j(l[] lVarArr, int i4) {
        int i5 = (i4 & 1) == 0 ? 400 : 700;
        boolean z4 = (i4 & 2) != 0;
        l lVar = null;
        int i6 = Integer.MAX_VALUE;
        for (l lVar2 : lVarArr) {
            int iAbs = (Math.abs(lVar2.f100c - i5) * 2) + (lVar2.d == z4 ? 0 : 1);
            if (lVar == null || i6 > iAbs) {
                lVar = lVar2;
                i6 = iAbs;
            }
        }
        return lVar;
    }

    public static f k(f fVar, g gVar) {
        i.e(gVar, "key");
        if (i.a(fVar.getKey(), gVar)) {
            return fVar;
        }
        return null;
    }

    public static h l(f fVar, g gVar) {
        i.e(gVar, "key");
        return i.a(fVar.getKey(), gVar) ? p106z3.i.f9439k : fVar;
    }

    public abstract Typeface e(Context context, e eVar, Resources resources, int i4);

    public abstract Typeface f(Context context, l[] lVarArr, int i4);

    public Typeface g(Context context, List list, int i4) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }

    public Typeface h(Context context, Resources resources, int i4, String str, int i5) {
        File fileE = k.e(context);
        if (fileE == null) {
            return null;
        }
        try {
            if (k.b(fileE, resources, i4)) {
                return Typeface.createFromFile(fileE.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileE.delete();
        }
    }
}

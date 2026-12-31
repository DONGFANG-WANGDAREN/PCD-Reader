package A2;

import U.C0090o;
import U.C0091p;
import X.AbstractC0126a;
import X.G;
import android.content.res.TypedArray;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import io.sentry.ILogger;
import io.sentry.ISentryLifecycleToken;
import io.sentry.ObjectWriter;
import io.sentry.SentryLockReason;
import io.sentry.vendor.Base64;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import p104z0.F;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class j {
    public static int[] _values() {
        return M.i.b(6);
    }

    public static int a(String str) throws NoSuchFieldException {
        String str2;
        for (int i4 : M.i.b(2)) {
            if (i4 == 1) {
                str2 = "Brightness.light";
            } else {
                if (i4 != 2) {
                    throw null;
                }
                str2 = "Brightness.dark";
            }
            if (str2.equals(str)) {
                return i4;
            }
        }
        throw new NoSuchFieldException(k("No such Brightness: ", str));
    }

    public static int b(String str) throws NoSuchFieldException {
        for (int i4 : M.i.b(8)) {
            String str2 = null;
            switch (i4) {
                case 1:
                    break;
                case 2:
                    str2 = "HapticFeedbackType.lightImpact";
                    break;
                case 3:
                    str2 = "HapticFeedbackType.mediumImpact";
                    break;
                case 4:
                    str2 = "HapticFeedbackType.heavyImpact";
                    break;
                case M.j.STRING_FIELD_NUMBER /* 5 */:
                    str2 = "HapticFeedbackType.selectionClick";
                    break;
                case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                    str2 = "HapticFeedbackType.successNotification";
                    break;
                case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                    str2 = "HapticFeedbackType.warningNotification";
                    break;
                case 8:
                    str2 = "HapticFeedbackType.errorNotification";
                    break;
                default:
                    throw null;
            }
            if ((str2 == null && str == null) || (str2 != null && str2.equals(str))) {
                return i4;
            }
        }
        throw new NoSuchFieldException(k("No such HapticFeedbackType: ", str));
    }

    public static int c(String str) throws NoSuchFieldException {
        String str2;
        for (int i4 : M.i.b(3)) {
            if (i4 == 1) {
                str2 = "SystemSoundType.click";
            } else if (i4 == 2) {
                str2 = "SystemSoundType.tick";
            } else {
                if (i4 != 3) {
                    throw null;
                }
                str2 = "SystemSoundType.alert";
            }
            if (str2.equals(str)) {
                return i4;
            }
        }
        throw new NoSuchFieldException(k("No such SoundType: ", str));
    }

    public static final String d(int i4) {
        int iA = M.i.a(i4);
        if (iA == 0) {
            return "Activity is missing. This might happen when running a certain function from the background that requires a UI element (e.g. requesting permissions or enabling the location services).";
        }
        if (iA == 1) {
            return "An unexpected error occurred while trying to acquire the device's position.";
        }
        if (iA == 2) {
            return "Location services are disabled. To receive location updates the location services should be enabled.";
        }
        if (iA == 3) {
            return "No location permissions are defined in the manifest. Make sure at least ACCESS_FINE_LOCATION or ACCESS_COARSE_LOCATION are defined in the manifest.";
        }
        if (iA == 4) {
            return "User denied permissions to access the device's location.";
        }
        if (iA == 5) {
            return "Already listening for location updates. If you want to restart listening please cancel other subscriptions first";
        }
        throw new IndexOutOfBoundsException();
    }

    public static final String e(int i4) {
        int iA = M.i.a(i4);
        if (iA == 0) {
            return "ACTIVITY_MISSING";
        }
        if (iA == 1) {
            return "ERROR_WHILE_ACQUIRING_POSITION";
        }
        if (iA == 2) {
            return "LOCATION_SERVICES_DISABLED";
        }
        if (iA == 3) {
            return "PERMISSION_DEFINITIONS_NOT_FOUND";
        }
        if (iA == 4) {
            return "PERMISSION_DENIED";
        }
        if (iA == 5) {
            return "PERMISSION_REQUEST_IN_PROGRESS";
        }
        throw new IndexOutOfBoundsException();
    }

    public static /* synthetic */ int f(int i4) {
        switch (i4) {
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 4;
            case 4:
                return 8;
            case M.j.STRING_FIELD_NUMBER /* 5 */:
                return 16;
            case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                return 32;
            case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                return 64;
            case 8:
                return 128;
            case 9:
                return 256;
            case 10:
                return 512;
            case 11:
                return 1024;
            default:
                throw null;
        }
    }

    public static /* synthetic */ int g(int i4) {
        switch (i4) {
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 4;
            case 4:
                return 8;
            case M.j.STRING_FIELD_NUMBER /* 5 */:
                return 16;
            case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                return 32;
            case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                return 64;
            case 8:
                return 128;
            case 9:
                return 256;
            case 10:
                return 512;
            case 11:
                return 1024;
            case 12:
                return 2048;
            case 13:
                return 4096;
            case 14:
                return 8192;
            case SentryLockReason.ANY /* 15 */:
                return 16384;
            case 16:
                return 32768;
            case 17:
                return 65536;
            case 18:
                return 131072;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return 262144;
            case 20:
                return 524288;
            case 21:
                return 1048576;
            case 22:
                return 2097152;
            case 23:
                return 4194304;
            case 24:
                return 8388608;
            case 25:
                return 16777216;
            case 26:
                return 33554432;
            case 27:
                return 67108864;
            case 28:
                return 134217728;
            case 29:
                return 268435456;
            case 30:
                return 536870912;
            case 31:
                return 1073741824;
            case 32:
                return Integer.MIN_VALUE;
            default:
                throw null;
        }
    }

    public static String h(int i4, int i5, String str, String str2) {
        return str + i4 + str2 + i5;
    }

    public static String i(int i4, String str) {
        return str + i4;
    }

    public static String j(String str, int i4, String str2) {
        return str + i4 + str2;
    }

    public static String k(String str, String str2) {
        return str + str2;
    }

    public static String l(String str, Throwable th, String str2, String str3) {
        return str + th + str2 + str3;
    }

    public static void m(int i4, int i5, int i6, int i7, int i8) {
        G.G(i4);
        G.G(i5);
        G.G(i6);
        G.G(i7);
        G.G(i8);
    }

    public static /* synthetic */ void n(int i4, String str) {
        if (i4 == 0) {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            String name = K3.i.class.getName();
            int i5 = 0;
            while (!stackTrace[i5].getClassName().equals(name)) {
                i5++;
            }
            while (stackTrace[i5].getClassName().equals(name)) {
                i5++;
            }
            StackTraceElement stackTraceElement = stackTrace[i5];
            NullPointerException nullPointerException = new NullPointerException("Parameter specified as non-null is null: method " + stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName() + ", parameter " + str);
            K3.i.f(nullPointerException, K3.i.class.getName());
            throw nullPointerException;
        }
    }

    public static void o(int i4, HashMap map, String str, int i5, String str2) {
        map.put(str, Integer.valueOf(i4));
        map.put(str2, Integer.valueOf(i5));
    }

    public static void p(C0090o c0090o, F f3) {
        f3.a(new C0091p(c0090o));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void q(ISentryLifecycleToken iSentryLifecycleToken) throws Exception {
        boolean zIsTerminated;
        if (iSentryLifecycleToken instanceof AutoCloseable) {
            iSentryLifecycleToken.close();
            return;
        }
        if (!(iSentryLifecycleToken instanceof ExecutorService)) {
            if (iSentryLifecycleToken instanceof TypedArray) {
                ((TypedArray) iSentryLifecycleToken).recycle();
                return;
            } else if (iSentryLifecycleToken instanceof MediaMetadataRetriever) {
                ((MediaMetadataRetriever) iSentryLifecycleToken).release();
                return;
            } else {
                if (!(iSentryLifecycleToken instanceof MediaDrm)) {
                    throw new IllegalArgumentException();
                }
                ((MediaDrm) iSentryLifecycleToken).release();
                return;
            }
        }
        ExecutorService executorService = (ExecutorService) iSentryLifecycleToken;
        if (executorService == ForkJoinPool.commonPool() || (zIsTerminated = executorService.isTerminated())) {
            return;
        }
        executorService.shutdown();
        boolean z4 = false;
        while (!zIsTerminated) {
            try {
                zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
            } catch (InterruptedException unused) {
                if (!z4) {
                    executorService.shutdownNow();
                    z4 = true;
                }
            }
        }
        if (z4) {
            Thread.currentThread().interrupt();
        }
    }

    public static /* synthetic */ void r(Object obj) {
        if (obj != null) {
            throw new ClassCastException();
        }
    }

    public static void s(String str, int i4, String str2) {
        AbstractC0126a.s(str2, str + i4);
    }

    public static void t(String str, String str2, String str3) {
        AbstractC0126a.s(str3, str + str2);
    }

    public static void u(Map map, String str, ObjectWriter objectWriter, String str2, ILogger iLogger) {
        Object obj = map.get(str);
        objectWriter.name(str2);
        objectWriter.value(iLogger, obj);
    }
}

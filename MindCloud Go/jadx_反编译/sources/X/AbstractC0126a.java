package X;

import android.media.MediaFormat;
import android.net.Uri;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.GLES20;
import android.opengl.GLU;
import android.text.TextUtils;
import android.util.Log;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.xmlpull.v1.XmlPullParser;
import p091v2.a0;

/* JADX INFO: renamed from: X.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0126a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static ExecutorService f2747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f2748b = new Object();

    public static String a(String str, Throwable th) {
        String strReplace;
        if (th != null) {
            synchronized (f2748b) {
                Throwable cause = th;
                while (true) {
                    if (cause == null) {
                        strReplace = Log.getStackTraceString(th).trim().replace("\t", "    ");
                        break;
                    }
                    try {
                        if (cause instanceof UnknownHostException) {
                            strReplace = "UnknownHostException (no network)";
                            break;
                        }
                        cause = cause.getCause();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        } else {
            strReplace = null;
        }
        if (TextUtils.isEmpty(strReplace)) {
            return str;
        }
        return str + "\n  " + strReplace.replace("\n", "\n  ") + '\n';
    }

    public static void b() throws C0134i {
        StringBuilder sb = new StringBuilder();
        p091v2.r.d(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        boolean z4 = false;
        int i4 = 0;
        while (true) {
            int iGlGetError = GLES20.glGetError();
            if (iGlGetError == 0) {
                break;
            }
            if (z4) {
                sb.append('\n');
            }
            String strGluErrorString = GLU.gluErrorString(iGlGetError);
            if (strGluErrorString == null) {
                strGluErrorString = "error code: 0x" + Integer.toHexString(iGlGetError);
            }
            sb.append("glError: ");
            sb.append(strGluErrorString);
            Integer numValueOf = Integer.valueOf(iGlGetError);
            int i5 = i4 + 1;
            int iE = p091v2.C.e(objArrCopyOf.length, i5);
            if (iE > objArrCopyOf.length) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iE);
            }
            objArrCopyOf[i4] = numValueOf;
            z4 = true;
            i4 = i5;
        }
        if (z4) {
            throw new C0134i(sb.toString(), p091v2.I.h(i4, objArrCopyOf));
        }
    }

    public static void c(String str, boolean z4) throws C0134i {
        if (z4) {
            return;
        }
        p091v2.G g = p091v2.I.f8912l;
        throw new C0134i(str, a0.f8942o);
    }

    public static void d(String str, String str2) {
        synchronized (f2748b) {
            Log.d(str, a(str2, null));
        }
    }

    public static void e(String str, String str2) {
        synchronized (f2748b) {
            Log.e(str, a(str2, null));
        }
    }

    public static void f(String str, String str2, Throwable th) {
        synchronized (f2748b) {
            Log.e(str, a(str2, th));
        }
    }

    public static synchronized Executor g() {
        try {
            if (f2747a == null) {
                String str = G.f2730a;
                f2747a = Executors.newSingleThreadExecutor(new O.a("ExoPlayer:BackgroundExecutor", 1));
            }
        } catch (Throwable th) {
            throw th;
        }
        return f2747a;
    }

    public static String h(XmlPullParser xmlPullParser, String str) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i4 = 0; i4 < attributeCount; i4++) {
            if (xmlPullParser.getAttributeName(i4).equals(str)) {
                return xmlPullParser.getAttributeValue(i4);
            }
        }
        return null;
    }

    public static int[] i(String str) {
        int iIndexOf;
        int[] iArr = new int[4];
        if (TextUtils.isEmpty(str)) {
            iArr[0] = -1;
            return iArr;
        }
        int length = str.length();
        int iIndexOf2 = str.indexOf(35);
        if (iIndexOf2 != -1) {
            length = iIndexOf2;
        }
        int iIndexOf3 = str.indexOf(63);
        if (iIndexOf3 == -1 || iIndexOf3 > length) {
            iIndexOf3 = length;
        }
        int iIndexOf4 = str.indexOf(47);
        if (iIndexOf4 == -1 || iIndexOf4 > iIndexOf3) {
            iIndexOf4 = iIndexOf3;
        }
        int iIndexOf5 = str.indexOf(58);
        if (iIndexOf5 > iIndexOf4) {
            iIndexOf5 = -1;
        }
        int i4 = iIndexOf5 + 2;
        if (i4 < iIndexOf3 && str.charAt(iIndexOf5 + 1) == '/' && str.charAt(i4) == '/') {
            iIndexOf = str.indexOf(47, iIndexOf5 + 3);
            if (iIndexOf == -1 || iIndexOf > iIndexOf3) {
                iIndexOf = iIndexOf3;
            }
        } else {
            iIndexOf = iIndexOf5 + 1;
        }
        iArr[0] = iIndexOf5;
        iArr[1] = iIndexOf;
        iArr[2] = iIndexOf3;
        iArr[3] = length;
        return iArr;
    }

    public static void j(String str, String str2) {
        synchronized (f2748b) {
            Log.i(str, a(str2, null));
        }
    }

    public static boolean k(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getEventType() == 3 && xmlPullParser.getName().equals(str);
    }

    public static boolean l(String str) throws C0134i {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        c("No EGL display.", !eGLDisplayEglGetDisplay.equals(EGL14.EGL_NO_DISPLAY));
        c("Error in eglInitialize.", EGL14.eglInitialize(eGLDisplayEglGetDisplay, new int[1], 0, new int[1], 0));
        b();
        String strEglQueryString = EGL14.eglQueryString(eGLDisplayEglGetDisplay, 12373);
        return strEglQueryString != null && strEglQueryString.contains(str);
    }

    public static boolean m(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getEventType() == 2 && xmlPullParser.getName().equals(str);
    }

    public static void n(MediaFormat mediaFormat, String str, int i4) {
        if (i4 != -1) {
            mediaFormat.setInteger(str, i4);
        }
    }

    public static String o(StringBuilder sb, int i4, int i5) {
        int i6;
        int iLastIndexOf;
        if (i4 >= i5) {
            return sb.toString();
        }
        if (sb.charAt(i4) == '/') {
            i4++;
        }
        int i7 = i4;
        int i8 = i7;
        while (i7 <= i5) {
            if (i7 == i5) {
                i6 = i7;
            } else if (sb.charAt(i7) == '/') {
                i6 = i7 + 1;
            } else {
                i7++;
            }
            int i9 = i8 + 1;
            if (i7 == i9 && sb.charAt(i8) == '.') {
                sb.delete(i8, i6);
                i5 -= i6 - i8;
            } else {
                if (i7 == i8 + 2 && sb.charAt(i8) == '.' && sb.charAt(i9) == '.') {
                    iLastIndexOf = sb.lastIndexOf("/", i8 - 2) + 1;
                    int i10 = iLastIndexOf > i4 ? iLastIndexOf : i4;
                    sb.delete(i10, i6);
                    i5 -= i6 - i10;
                } else {
                    iLastIndexOf = i7 + 1;
                }
                i8 = iLastIndexOf;
            }
            i7 = i8;
        }
        return sb.toString();
    }

    public static String p(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        int[] iArrI = i(str2);
        if (iArrI[0] != -1) {
            sb.append(str2);
            o(sb, iArrI[1], iArrI[2]);
            return sb.toString();
        }
        int[] iArrI2 = i(str);
        if (iArrI[3] == 0) {
            sb.append((CharSequence) str, 0, iArrI2[3]);
            sb.append(str2);
            return sb.toString();
        }
        if (iArrI[2] == 0) {
            sb.append((CharSequence) str, 0, iArrI2[2]);
            sb.append(str2);
            return sb.toString();
        }
        int i4 = iArrI[1];
        if (i4 != 0) {
            int i5 = iArrI2[0] + 1;
            sb.append((CharSequence) str, 0, i5);
            sb.append(str2);
            return o(sb, iArrI[1] + i5, i5 + iArrI[2]);
        }
        if (str2.charAt(i4) == '/') {
            sb.append((CharSequence) str, 0, iArrI2[1]);
            sb.append(str2);
            int i6 = iArrI2[1];
            return o(sb, i6, iArrI[2] + i6);
        }
        int i7 = iArrI2[0] + 2;
        int i8 = iArrI2[1];
        if (i7 >= i8 || i8 != iArrI2[2]) {
            int iLastIndexOf = str.lastIndexOf(47, iArrI2[2] - 1);
            int i9 = iLastIndexOf == -1 ? iArrI2[1] : iLastIndexOf + 1;
            sb.append((CharSequence) str, 0, i9);
            sb.append(str2);
            return o(sb, iArrI2[1], i9 + iArrI[2]);
        }
        sb.append((CharSequence) str, 0, i8);
        sb.append('/');
        sb.append(str2);
        int i10 = iArrI2[1];
        return o(sb, i10, iArrI[2] + i10 + 1);
    }

    public static Uri q(String str, String str2) {
        return Uri.parse(p(str, str2));
    }

    public static void r(MediaFormat mediaFormat, List list) {
        for (int i4 = 0; i4 < list.size(); i4++) {
            mediaFormat.setByteBuffer(A2.j.i(i4, "csd-"), ByteBuffer.wrap((byte[]) list.get(i4)));
        }
    }

    public static void s(String str, String str2) {
        synchronized (f2748b) {
            Log.w(str, a(str2, null));
        }
    }

    public static void t(String str, String str2, Throwable th) {
        synchronized (f2748b) {
            Log.w(str, a(str2, th));
        }
    }
}

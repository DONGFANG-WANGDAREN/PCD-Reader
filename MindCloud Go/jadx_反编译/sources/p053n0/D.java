package p053n0;

import U.H;
import X.AbstractC0126a;
import X.G;
import android.net.Uri;
import io.sentry.Session;
import java.util.Arrays;
import p000a.a;
import p091v2.C;
import p091v2.I;
import p091v2.a0;
import p091v2.r;

/* JADX INFO: loaded from: classes.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f7348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7349b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Uri f7350c;

    public D(int i4, long j4, Uri uri) {
        this.f7348a = j4;
        this.f7349b = i4;
        this.f7350c = uri;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0079  */
    public static a0 a(Uri uri, String str) {
        byte b5;
        r.d(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        String str2 = G.f2730a;
        int i4 = -1;
        String[] strArrSplit = str.split(",", -1);
        int length = strArrSplit.length;
        int i5 = 0;
        int i6 = 0;
        while (i5 < length) {
            String str3 = strArrSplit[i5];
            String[] strArrSplit2 = str3.split(";", i4);
            int length2 = strArrSplit2.length;
            int i7 = i4;
            int i8 = i5;
            long j4 = -9223372036854775807L;
            int i9 = 0;
            Uri uriB = null;
            while (i9 < length2) {
                String str4 = strArrSplit2[i9];
                try {
                    String[] strArrSplit3 = str4.split("=", 2);
                    String str5 = strArrSplit3[0];
                    String str6 = strArrSplit3[1];
                    int iHashCode = str5.hashCode();
                    String[] strArr = strArrSplit;
                    if (iHashCode != 113759) {
                        if (iHashCode != 116079) {
                            if (iHashCode == 1524180539 && str5.equals("rtptime")) {
                                b5 = 2;
                            } else {
                                b5 = -1;
                            }
                        } else if (str5.equals("url")) {
                            b5 = 0;
                        } else {
                            b5 = -1;
                        }
                    } else if (str5.equals(Session.JsonKeys.SEQ)) {
                        b5 = 1;
                    } else {
                        b5 = -1;
                    }
                    if (b5 == 0) {
                        uriB = b(uri, str6);
                    } else if (b5 == 1) {
                        i7 = Integer.parseInt(str6);
                    } else {
                        if (b5 != 2) {
                            throw H.b(str5, null);
                        }
                        j4 = Long.parseLong(str6);
                    }
                    i9++;
                    strArrSplit = strArr;
                } catch (Exception e5) {
                    throw H.b(str4, e5);
                }
            }
            String[] strArr2 = strArrSplit;
            if (uriB != null && uriB.getScheme() != null) {
                i4 = -1;
                if (i7 != -1 || j4 != -9223372036854775807L) {
                    D d = new D(i7, j4, uriB);
                    int i10 = i6 + 1;
                    int iE = C.e(objArrCopyOf.length, i10);
                    if (iE > objArrCopyOf.length) {
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, iE);
                    }
                    objArrCopyOf[i6] = d;
                    i6 = i10;
                    strArrSplit = strArr2;
                    i5 = i8 + 1;
                }
            }
            throw H.b(str3, null);
        }
        return I.h(i6, objArrCopyOf);
    }

    public static Uri b(Uri uri, String str) {
        String scheme = uri.getScheme();
        scheme.getClass();
        a.i(scheme.equals("rtsp"));
        Uri uri2 = Uri.parse(str);
        if (uri2.isAbsolute()) {
            return uri2;
        }
        Uri uri3 = Uri.parse("rtsp://" + str);
        String string = uri.toString();
        String host = uri3.getHost();
        host.getClass();
        if (host.equals(uri.getHost())) {
            return uri3;
        }
        return string.endsWith("/") ? AbstractC0126a.q(string, str) : AbstractC0126a.q(string.concat("/"), str);
    }
}

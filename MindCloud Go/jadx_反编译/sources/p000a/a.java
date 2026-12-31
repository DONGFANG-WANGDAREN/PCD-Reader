package p000a;

import B.f;
import K.C0029e;
import K.C0031g;
import K.C0035k;
import K3.i;
import M.j;
import O.q;
import O.r;
import R.b;
import R.c;
import R.d;
import U.C0090o;
import U.C0091p;
import U.G;
import U.H;
import U3.AbstractC0121v;
import U3.C0115o;
import X.AbstractC0126a;
import Z.k;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.AudioDeviceInfo;
import android.media.AudioRecord;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaDrm;
import android.media.MediaFormat;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.net.http.SslCertificate;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.webkit.ClientCertRequest;
import android.webkit.WebSettings;
import h3.l;
import h3.m;
import io.sentry.ISentryLifecycleToken;
import io.sentry.SentryLockReason;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.io.StringWriter;
import java.math.RoundingMode;
import java.security.PrivateKey;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p006b0.S;
import p008b2.g;
import p043k0.n;
import p043k0.o;
import p043k0.u;
import p043k0.w;
import p054n1.B;
import p054n1.t;
import p088u3.C0350i;
import p091v2.F;
import p091v2.I;
import p091v2.a0;
import p091v2.f0;
import p106z3.e;
import v0.h;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static void A(b bVar, c cVar, int i4) throws IOException {
        byte[] bArr = new byte[8192];
        while (i4 > 0) {
            int iMin = Math.min(i4, 8192);
            int i5 = bVar.read(bArr, 0, iMin);
            if (i5 != iMin) {
                throw new IOException("Failed to copy the given amount of bytes from the inputstream to the output stream.");
            }
            i4 -= i5;
            cVar.write(bArr, 0, i5);
        }
    }

    public static void B(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[8192];
        while (true) {
            int i4 = inputStream.read(bArr);
            if (i4 == -1) {
                return;
            } else {
                outputStream.write(bArr, 0, i4);
            }
        }
    }

    public static r C(Context context) {
        ProviderInfo providerInfo;
        f fVar;
        ApplicationInfo applicationInfo;
        g cVar = Build.VERSION.SDK_INT >= 28 ? new O.c(7) : new g(7);
        PackageManager packageManager = context.getPackageManager();
        D.c.c(packageManager, "Package manager required to locate emoji font provider");
        Iterator<ResolveInfo> it = packageManager.queryIntentContentProviders(new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
        while (true) {
            if (!it.hasNext()) {
                providerInfo = null;
                break;
            }
            providerInfo = it.next().providerInfo;
            if (providerInfo != null && (applicationInfo = providerInfo.applicationInfo) != null && (applicationInfo.flags & 1) == 1) {
                break;
            }
        }
        if (providerInfo == null) {
            fVar = null;
        } else {
            try {
                String str = providerInfo.authority;
                String str2 = providerInfo.packageName;
                Signature[] signatureArrS = cVar.s(packageManager, str2);
                ArrayList arrayList = new ArrayList();
                for (Signature signature : signatureArrS) {
                    arrayList.add(signature.toByteArray());
                }
                fVar = new f(str, str2, "emojicompat-emoji-font", Collections.singletonList(arrayList), null, null);
            } catch (PackageManager.NameNotFoundException e5) {
                Log.wtf("emoji2.text.DefaultEmojiConfig", e5);
                fVar = null;
            }
        }
        if (fVar == null) {
            return null;
        }
        return new r(new q(context, fVar));
    }

    /* JADX WARN: Code duplicated, block: B:65:0x0144  */
    public static p097w3.c D(I2.c cVar, J2.f fVar) throws Exception {
        d4.a aVar;
        I2.c cVar2;
        J2.f fVar2;
        switch (cVar.f624r.ordinal()) {
            case 0:
            case 1:
            case 2:
                aVar = new H2.a(0);
                break;
            case 3:
                aVar = new H2.b(0);
                break;
            case 4:
                aVar = new H2.b(1);
                break;
            case j.STRING_FIELD_NUMBER /* 5 */:
                aVar = new H2.b(2);
                break;
            case j.STRING_SET_FIELD_NUMBER /* 6 */:
                aVar = new H2.a(1);
                break;
            case j.DOUBLE_FIELD_NUMBER /* 7 */:
                aVar = new H2.b(3);
                break;
            case 8:
                aVar = new H2.a(2);
                break;
            default:
                throw new Q1.a();
        }
        d4.a aVar2 = aVar;
        AudioDeviceInfo routedDevice = cVar.f613e;
        if (routedDevice == null) {
            int minBufferSize = AudioRecord.getMinBufferSize(8000, 16, 2);
            routedDevice = null;
            if (minBufferSize > 0) {
                try {
                    AudioRecord audioRecord = new AudioRecord(0, 8000, 16, 2, minBufferSize);
                    if (audioRecord.getState() != 1) {
                        audioRecord.release();
                    } else {
                        try {
                            audioRecord.startRecording();
                            routedDevice = audioRecord.getRoutedDevice();
                        } catch (Exception unused) {
                        } catch (Throwable th) {
                            try {
                                audioRecord.stop();
                            } catch (Exception unused2) {
                            }
                            audioRecord.release();
                            throw th;
                        }
                        try {
                            audioRecord.stop();
                        } catch (Exception unused3) {
                        }
                        audioRecord.release();
                    }
                } catch (Exception unused4) {
                }
            }
        }
        int i4 = 0;
        if (routedDevice != null) {
            int[] channelCounts = routedDevice.getChannelCounts();
            i.d(channelCounts, "getChannelCounts(...)");
            ArrayList arrayList = new ArrayList();
            for (int i5 : channelCounts) {
                if (i5 <= 2) {
                    arrayList.add(Integer.valueOf(i5));
                }
            }
            int size = arrayList.size();
            int[] iArr = new int[size];
            Iterator it = arrayList.iterator();
            int i6 = 0;
            while (it.hasNext()) {
                iArr[i6] = ((Number) it.next()).intValue();
                i6++;
            }
            if (size != 0) {
                cVar.d = V.i.w(iArr, cVar.d);
            }
        }
        MediaFormat mediaFormatX = aVar2.x(cVar);
        if (aVar2.y().equals("audio/raw")) {
            cVar.f612c = mediaFormatX.getInteger("sample-rate");
            cVar.d = mediaFormatX.getInteger("channel-count");
            if (mediaFormatX.containsKey("bitrate")) {
                cVar.f611b = mediaFormatX.getInteger("bitrate");
            }
            return new p097w3.c(new G2.g(cVar, aVar2, mediaFormatX, fVar), mediaFormatX);
        }
        MediaCodecInfo[] codecInfos = new MediaCodecList(0).getCodecInfos();
        i.d(codecInfos, "getCodecInfos(...)");
        int length = codecInfos.length;
        while (i4 < length) {
            MediaCodecInfo mediaCodecInfo = codecInfos[i4];
            if (mediaCodecInfo.isEncoder()) {
                try {
                    MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(aVar2.y());
                    if (capabilitiesForType == null || !k2.a.b(capabilitiesForType, cVar, mediaFormatX)) {
                        cVar2 = cVar;
                        fVar2 = fVar;
                    } else {
                        String name = mediaCodecInfo.getName();
                        i.d(name, "getName(...)");
                        cVar2 = cVar;
                        fVar2 = fVar;
                        try {
                            return new p097w3.c(new G2.f(cVar2, aVar2, mediaFormatX, fVar2, name), mediaFormatX);
                        } catch (IllegalArgumentException unused5) {
                            continue;
                        }
                    }
                } catch (IllegalArgumentException unused6) {
                }
            } else {
                cVar2 = cVar;
                fVar2 = fVar;
            }
            i4++;
            cVar = cVar2;
            fVar = fVar2;
        }
        throw new Exception("No codec found for given config " + mediaFormatX + ". You should try with other values.");
    }

    public static h E(p086u0.r rVar) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int length = rVar.length();
        int i4 = 0;
        for (int i5 = 0; i5 < length; i5++) {
            if (rVar.q(jElapsedRealtime, i5)) {
                i4++;
            }
        }
        return new h(1, 0, length, i4);
    }

    public static Bitmap F(byte[] bArr, int i4, int i5) throws IOException {
        BitmapFactory.Options options;
        int i6 = 0;
        int i7 = 1;
        if (i5 != -1) {
            options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(bArr, 0, i4, options);
            options.inJustDecodeBounds = false;
            options.inSampleSize = 1;
            for (int iMax = Math.max(options.outWidth, options.outHeight); iMax > i5; iMax /= 2) {
                options.inSampleSize *= 2;
            }
        } else {
            options = null;
        }
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, i4, options);
        if (options != null) {
            options.inSampleSize = 1;
        }
        if (bitmapDecodeByteArray == null) {
            throw H.a(new IllegalStateException(), "Could not decode image data");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            R.h hVar = new R.h(byteArrayInputStream);
            byteArrayInputStream.close();
            d dVarC = hVar.c("Orientation");
            if (dVarC != null) {
                try {
                    i7 = dVarC.i(hVar.g);
                } catch (NumberFormatException unused) {
                }
            }
            switch (i7) {
                case 3:
                case 4:
                    i6 = 180;
                    break;
                case j.STRING_FIELD_NUMBER /* 5 */:
                case 8:
                    i6 = 270;
                    break;
                case j.STRING_SET_FIELD_NUMBER /* 6 */:
                case j.DOUBLE_FIELD_NUMBER /* 7 */:
                    i6 = 90;
                    break;
            }
            if (i6 == 0) {
                return bitmapDecodeByteArray;
            }
            Matrix matrix = new Matrix();
            matrix.postRotate(i6);
            return Bitmap.createBitmap(bitmapDecodeByteArray, 0, 0, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight(), matrix, false);
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    public static int I(boolean z4) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        List supportedPerformancePoints;
        try {
            C0090o c0090o = new C0090o();
            c0090o.f2230m = G.n("video/avc");
            C0091p c0091p = new C0091p(c0090o);
            String str = c0091p.n;
            if (str != null) {
                List listE = w.e(str, z4, false);
                String strC = w.c(c0091p);
                Iterable iterableE = strC == null ? a0.f8942o : w.e(strC, z4, false);
                F fI = I.i();
                fI.c(listE);
                fI.c(iterableE);
                a0 a0VarF = fI.f();
                for (int i4 = 0; i4 < a0VarF.n; i4++) {
                    if (((n) a0VarF.get(i4)).d != null && (videoCapabilities = ((n) a0VarF.get(i4)).d.getVideoCapabilities()) != null && (supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints()) != null && !supportedPerformancePoints.isEmpty()) {
                        o.k();
                        MediaCodecInfo.VideoCapabilities.PerformancePoint performancePointG = o.g();
                        for (int i5 = 0; i5 < supportedPerformancePoints.size(); i5++) {
                            if (o.i(supportedPerformancePoints.get(i5)).covers(performancePointG)) {
                                return 2;
                            }
                        }
                        return 1;
                    }
                }
            }
        } catch (u unused) {
        }
        return 0;
    }

    public static boolean Q(Context context, String str) {
        try {
            PackageManager packageManager = context.getPackageManager();
            String packageName = context.getPackageName();
            String[] strArr = (Build.VERSION.SDK_INT < 33 ? packageManager.getPackageInfo(packageName, 4096) : packageManager.getPackageInfo(packageName, PackageManager.PackageInfoFlags.of(4096L))).requestedPermissions;
            if (strArr != null) {
                for (String str2 : strArr) {
                    if (str2.equals(str)) {
                        return true;
                    }
                }
            }
            return false;
        } catch (Exception e5) {
            e5.printStackTrace();
            return false;
        }
    }

    public static int R(int i4) {
        if (i4 == 1) {
            return 0;
        }
        if (i4 == 2) {
            return 1;
        }
        if (i4 == 4) {
            return 2;
        }
        if (i4 == 8) {
            return 3;
        }
        if (i4 == 16) {
            return 4;
        }
        if (i4 == 32) {
            return 5;
        }
        if (i4 == 64) {
            return 6;
        }
        if (i4 == 128) {
            return 7;
        }
        if (i4 == 256) {
            return 8;
        }
        if (i4 == 512) {
            return 9;
        }
        throw new IllegalArgumentException(A2.j.i(i4, "type needs to be >= FIRST and <= LAST, type="));
    }

    public static int S(String str) {
        if (str == null) {
            return -1;
        }
        String strN = G.n(str);
        strN.getClass();
        switch (strN) {
            case "audio/eac3-joc":
            case "audio/ac3":
            case "audio/eac3":
                return 0;
            case "video/mp2p":
                return 10;
            case "video/mp2t":
                return 11;
            case "video/webm":
            case "audio/x-matroska":
            case "application/webm":
            case "audio/webm":
            case "video/x-matroska":
                return 6;
            case "audio/amr-wb":
            case "audio/amr":
            case "audio/3gpp":
                return 3;
            case "image/avif":
                return 21;
            case "image/heic":
            case "image/heif":
                return 20;
            case "image/jpeg":
                return 14;
            case "image/webp":
                return 18;
            case "application/mp4":
            case "audio/mp4":
            case "video/mp4":
                return 8;
            case "video/x-msvideo":
                return 16;
            case "text/vtt":
                return 13;
            case "image/bmp":
                return 19;
            case "image/png":
                return 17;
            case "video/x-flv":
                return 5;
            case "audio/ac4":
                return 1;
            case "audio/ogg":
                return 9;
            case "audio/wav":
                return 12;
            case "audio/flac":
                return 4;
            case "audio/midi":
                return 15;
            case "audio/mpeg":
                return 7;
            default:
                return -1;
        }
    }

    public static int T(Uri uri) {
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            return -1;
        }
        if (lastPathSegment.endsWith(".ac3") || lastPathSegment.endsWith(".ec3")) {
            return 0;
        }
        if (lastPathSegment.endsWith(".ac4")) {
            return 1;
        }
        if (lastPathSegment.endsWith(".adts") || lastPathSegment.endsWith(".aac")) {
            return 2;
        }
        if (lastPathSegment.endsWith(".amr")) {
            return 3;
        }
        if (lastPathSegment.endsWith(".flac")) {
            return 4;
        }
        if (lastPathSegment.endsWith(".flv")) {
            return 5;
        }
        if (lastPathSegment.endsWith(".mid") || lastPathSegment.endsWith(".midi") || lastPathSegment.endsWith(".smf")) {
            return 15;
        }
        if (lastPathSegment.startsWith(".mk", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".webm")) {
            return 6;
        }
        if (lastPathSegment.endsWith(".mp3")) {
            return 7;
        }
        if (lastPathSegment.endsWith(".mp4") || lastPathSegment.startsWith(".m4", lastPathSegment.length() - 4) || lastPathSegment.startsWith(".mp4", lastPathSegment.length() - 5) || lastPathSegment.startsWith(".cmf", lastPathSegment.length() - 5)) {
            return 8;
        }
        if (lastPathSegment.startsWith(".og", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".opus")) {
            return 9;
        }
        if (lastPathSegment.endsWith(".ps") || lastPathSegment.endsWith(".mpeg") || lastPathSegment.endsWith(".mpg") || lastPathSegment.endsWith(".m2p")) {
            return 10;
        }
        if (lastPathSegment.endsWith(".ts") || lastPathSegment.startsWith(".ts", lastPathSegment.length() - 4)) {
            return 11;
        }
        if (lastPathSegment.endsWith(".wav") || lastPathSegment.endsWith(".wave")) {
            return 12;
        }
        if (lastPathSegment.endsWith(".vtt") || lastPathSegment.endsWith(".webvtt")) {
            return 13;
        }
        if (lastPathSegment.endsWith(".jpg") || lastPathSegment.endsWith(".jpeg")) {
            return 14;
        }
        if (lastPathSegment.endsWith(".avi")) {
            return 16;
        }
        if (lastPathSegment.endsWith(".png")) {
            return 17;
        }
        if (lastPathSegment.endsWith(".webp")) {
            return 18;
        }
        if (lastPathSegment.endsWith(".bmp") || lastPathSegment.endsWith(".dib")) {
            return 19;
        }
        if (lastPathSegment.endsWith(".heic") || lastPathSegment.endsWith(".heif")) {
            return 20;
        }
        return lastPathSegment.endsWith(".avif") ? 21 : -1;
    }

    public static p106z3.c U(p106z3.c cVar) {
        i.e(cVar, "<this>");
        B3.c cVar2 = cVar instanceof B3.c ? (B3.c) cVar : null;
        if (cVar2 == null || (cVar = cVar2.f185m) != null) {
            return cVar;
        }
        e eVar = (e) cVar2.getContext().c(p106z3.d.f9438k);
        p106z3.c fVar = eVar != null ? new Z3.f((U3.r) eVar, cVar2) : cVar2;
        cVar2.f185m = fVar;
        return fVar;
    }

    public static boolean V(Context context) {
        Bundle bundle;
        Context applicationContext = context.getApplicationContext();
        try {
            bundle = applicationContext.getPackageManager().getApplicationInfo(applicationContext.getPackageName(), 128).metaData;
        } catch (PackageManager.NameNotFoundException e5) {
            Log.e("ContentSizingFlag", "Could not get metadata", e5);
            bundle = null;
        }
        if (bundle != null) {
            return bundle.getBoolean("io.flutter.embedding.android.EnableContentSizing", false);
        }
        return false;
    }

    public static final String W(BufferedReader bufferedReader) throws IOException {
        StringWriter stringWriter = new StringWriter();
        char[] cArr = new char[8192];
        int i4 = bufferedReader.read(cArr);
        while (i4 >= 0) {
            stringWriter.write(cArr, 0, i4);
            i4 = bufferedReader.read(cArr);
        }
        String string = stringWriter.toString();
        i.d(string, "toString(...)");
        return string;
    }

    public static void Z(EditorInfo editorInfo, CharSequence charSequence, int i4, int i5) {
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        editorInfo.extras.putCharSequence("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SURROUNDING_TEXT", charSequence != null ? new SpannableStringBuilder(charSequence) : null);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_HEAD", i4);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_END", i5);
    }

    public static final f4.a a(m mVar) {
        Boolean bool = (Boolean) mVar.a("isSpeakerphoneOn");
        if (bool == null) {
            throw new IllegalStateException("isSpeakerphoneOn is required");
        }
        boolean zBooleanValue = bool.booleanValue();
        Boolean bool2 = (Boolean) mVar.a("stayAwake");
        if (bool2 == null) {
            throw new IllegalStateException("stayAwake is required");
        }
        boolean zBooleanValue2 = bool2.booleanValue();
        Integer num = (Integer) mVar.a("contentType");
        if (num == null) {
            throw new IllegalStateException("contentType is required");
        }
        int iIntValue = num.intValue();
        Integer num2 = (Integer) mVar.a("usageType");
        if (num2 == null) {
            throw new IllegalStateException("usageType is required");
        }
        int iIntValue2 = num2.intValue();
        Integer num3 = (Integer) mVar.a("audioFocus");
        if (num3 == null) {
            throw new IllegalStateException("audioFocus is required");
        }
        int iIntValue3 = num3.intValue();
        Integer num4 = (Integer) mVar.a("audioMode");
        if (num4 != null) {
            return new f4.a(zBooleanValue, zBooleanValue2, iIntValue, iIntValue2, iIntValue3, num4.intValue());
        }
        throw new IllegalStateException("audioMode is required");
    }

    public static void a0(h3.f fVar, final C0350i c0350i) {
        Q2.b bVar;
        i.e(fVar, "binaryMessenger");
        l fVar2 = (c0350i == null || (bVar = c0350i.f8751a) == null) ? new defpackage.f(3) : bVar.b();
        B2.b bVar2 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.ClientCertRequest.cancel", fVar2, (L1.g) null);
        if (c0350i != null) {
            final int i4 = 0;
            bVar2.o(new h3.b() { // from class: u3.s
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    switch (i4) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            i.c(obj2, "null cannot be cast to non-null type android.webkit.ClientCertRequest");
                            ClientCertRequest clientCertRequest = (ClientCertRequest) obj2;
                            try {
                                c0350i2.getClass();
                                clientCertRequest.cancel();
                                listQ = p092v3.d.h(null);
                                break;
                            } catch (Throwable th) {
                                if (th instanceof C0342a) {
                                    C0342a c0342a = th;
                                    listQ = p100x3.f.q(new Object[]{c0342a.f8730k, c0342a.f8731l, c0342a.f8732m});
                                } else {
                                    listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), A2.j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                                }
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj).get(0);
                            i.c(obj3, "null cannot be cast to non-null type android.webkit.ClientCertRequest");
                            ClientCertRequest clientCertRequest2 = (ClientCertRequest) obj3;
                            try {
                                c0350i3.getClass();
                                clientCertRequest2.ignore();
                                listQ2 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th2) {
                                if (th2 instanceof C0342a) {
                                    C0342a c0342a2 = th2;
                                    listQ2 = p100x3.f.q(new Object[]{c0342a2.f8730k, c0342a2.f8731l, c0342a2.f8732m});
                                } else {
                                    listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), A2.j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                                }
                            }
                            jVar.V(listQ2);
                            break;
                        default:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj4 = list.get(0);
                            i.c(obj4, "null cannot be cast to non-null type android.webkit.ClientCertRequest");
                            ClientCertRequest clientCertRequest3 = (ClientCertRequest) obj4;
                            Object obj5 = list.get(1);
                            i.c(obj5, "null cannot be cast to non-null type java.security.PrivateKey");
                            PrivateKey privateKey = (PrivateKey) obj5;
                            Object obj6 = list.get(2);
                            i.c(obj6, "null cannot be cast to non-null type kotlin.collections.List<java.security.cert.X509Certificate>");
                            List list2 = (List) obj6;
                            try {
                                c0350i4.getClass();
                                clientCertRequest3.proceed(privateKey, (X509Certificate[]) list2.toArray(new X509Certificate[0]));
                                listQ3 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th3) {
                                if (th3 instanceof C0342a) {
                                    C0342a c0342a3 = th3;
                                    listQ3 = p100x3.f.q(new Object[]{c0342a3.f8730k, c0342a3.f8731l, c0342a3.f8732m});
                                } else {
                                    listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), A2.j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                                }
                            }
                            jVar.V(listQ3);
                            break;
                    }
                }
            });
        } else {
            bVar2.o(null);
        }
        B2.b bVar3 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.ClientCertRequest.ignore", fVar2, (L1.g) null);
        if (c0350i != null) {
            final int i5 = 1;
            bVar3.o(new h3.b() { // from class: u3.s
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    switch (i5) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            i.c(obj2, "null cannot be cast to non-null type android.webkit.ClientCertRequest");
                            ClientCertRequest clientCertRequest = (ClientCertRequest) obj2;
                            try {
                                c0350i2.getClass();
                                clientCertRequest.cancel();
                                listQ = p092v3.d.h(null);
                                break;
                            } catch (Throwable th) {
                                if (th instanceof C0342a) {
                                    C0342a c0342a = th;
                                    listQ = p100x3.f.q(new Object[]{c0342a.f8730k, c0342a.f8731l, c0342a.f8732m});
                                } else {
                                    listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), A2.j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                                }
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj).get(0);
                            i.c(obj3, "null cannot be cast to non-null type android.webkit.ClientCertRequest");
                            ClientCertRequest clientCertRequest2 = (ClientCertRequest) obj3;
                            try {
                                c0350i3.getClass();
                                clientCertRequest2.ignore();
                                listQ2 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th2) {
                                if (th2 instanceof C0342a) {
                                    C0342a c0342a2 = th2;
                                    listQ2 = p100x3.f.q(new Object[]{c0342a2.f8730k, c0342a2.f8731l, c0342a2.f8732m});
                                } else {
                                    listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), A2.j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                                }
                            }
                            jVar.V(listQ2);
                            break;
                        default:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj4 = list.get(0);
                            i.c(obj4, "null cannot be cast to non-null type android.webkit.ClientCertRequest");
                            ClientCertRequest clientCertRequest3 = (ClientCertRequest) obj4;
                            Object obj5 = list.get(1);
                            i.c(obj5, "null cannot be cast to non-null type java.security.PrivateKey");
                            PrivateKey privateKey = (PrivateKey) obj5;
                            Object obj6 = list.get(2);
                            i.c(obj6, "null cannot be cast to non-null type kotlin.collections.List<java.security.cert.X509Certificate>");
                            List list2 = (List) obj6;
                            try {
                                c0350i4.getClass();
                                clientCertRequest3.proceed(privateKey, (X509Certificate[]) list2.toArray(new X509Certificate[0]));
                                listQ3 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th3) {
                                if (th3 instanceof C0342a) {
                                    C0342a c0342a3 = th3;
                                    listQ3 = p100x3.f.q(new Object[]{c0342a3.f8730k, c0342a3.f8731l, c0342a3.f8732m});
                                } else {
                                    listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), A2.j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                                }
                            }
                            jVar.V(listQ3);
                            break;
                    }
                }
            });
        } else {
            bVar3.o(null);
        }
        B2.b bVar4 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.ClientCertRequest.proceed", fVar2, (L1.g) null);
        if (c0350i == null) {
            bVar4.o(null);
        } else {
            final int i6 = 2;
            bVar4.o(new h3.b() { // from class: u3.s
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    switch (i6) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            i.c(obj2, "null cannot be cast to non-null type android.webkit.ClientCertRequest");
                            ClientCertRequest clientCertRequest = (ClientCertRequest) obj2;
                            try {
                                c0350i2.getClass();
                                clientCertRequest.cancel();
                                listQ = p092v3.d.h(null);
                                break;
                            } catch (Throwable th) {
                                if (th instanceof C0342a) {
                                    C0342a c0342a = th;
                                    listQ = p100x3.f.q(new Object[]{c0342a.f8730k, c0342a.f8731l, c0342a.f8732m});
                                } else {
                                    listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), A2.j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                                }
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj).get(0);
                            i.c(obj3, "null cannot be cast to non-null type android.webkit.ClientCertRequest");
                            ClientCertRequest clientCertRequest2 = (ClientCertRequest) obj3;
                            try {
                                c0350i3.getClass();
                                clientCertRequest2.ignore();
                                listQ2 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th2) {
                                if (th2 instanceof C0342a) {
                                    C0342a c0342a2 = th2;
                                    listQ2 = p100x3.f.q(new Object[]{c0342a2.f8730k, c0342a2.f8731l, c0342a2.f8732m});
                                } else {
                                    listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), A2.j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                                }
                            }
                            jVar.V(listQ2);
                            break;
                        default:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj4 = list.get(0);
                            i.c(obj4, "null cannot be cast to non-null type android.webkit.ClientCertRequest");
                            ClientCertRequest clientCertRequest3 = (ClientCertRequest) obj4;
                            Object obj5 = list.get(1);
                            i.c(obj5, "null cannot be cast to non-null type java.security.PrivateKey");
                            PrivateKey privateKey = (PrivateKey) obj5;
                            Object obj6 = list.get(2);
                            i.c(obj6, "null cannot be cast to non-null type kotlin.collections.List<java.security.cert.X509Certificate>");
                            List list2 = (List) obj6;
                            try {
                                c0350i4.getClass();
                                clientCertRequest3.proceed(privateKey, (X509Certificate[]) list2.toArray(new X509Certificate[0]));
                                listQ3 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th3) {
                                if (th3 instanceof C0342a) {
                                    C0342a c0342a3 = th3;
                                    listQ3 = p100x3.f.q(new Object[]{c0342a3.f8730k, c0342a3.f8731l, c0342a3.f8732m});
                                } else {
                                    listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), A2.j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                                }
                            }
                            jVar.V(listQ3);
                            break;
                    }
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0091  */
    /* JADX WARN: Code duplicated, block: B:39:0x0094  */
    /* JADX WARN: Code duplicated, block: B:43:0x0093 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:? A[LOOP:0: B:25:0x0065->B:45:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0082 -> B:25:0x0065). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0085 -> B:25:0x0065). Please report as a decompilation issue!!! */
    public static final Object b(List list, C0035k c0035k, B3.c cVar) throws Throwable {
        C0029e c0029e;
        List list2;
        K3.r rVar;
        Iterator it;
        Throwable th;
        Function1 function1;
        if (cVar instanceof C0029e) {
            c0029e = (C0029e) cVar;
            int i4 = c0029e.f788q;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c0029e.f788q = i4 - Integer.MIN_VALUE;
            } else {
                c0029e = new C0029e(cVar);
            }
        } else {
            c0029e = new C0029e(cVar);
        }
        Object obj = c0029e.f787p;
        Object obj2 = A3.a.f67k;
        int i5 = c0029e.f788q;
        if (i5 != 0) {
            if (i5 == 1) {
                list2 = (List) c0029e.n;
                p095w1.g.n(obj);
            } else {
                if (i5 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = c0029e.f786o;
                rVar = (K3.r) c0029e.n;
                try {
                    p095w1.g.n(obj);
                } catch (Throwable th2) {
                    Object obj3 = rVar.f900k;
                    if (obj3 == null) {
                        rVar.f900k = th2;
                    } else {
                        p093w.j.a((Throwable) obj3, th2);
                    }
                }
            }
            while (it.hasNext()) {
                function1 = (Function1) it.next();
                c0029e.n = rVar;
                c0029e.f786o = it;
                c0029e.f788q = 2;
                if (function1.invoke(c0029e) == obj2) {
                    return obj2;
                }
            }
            th = (Throwable) rVar.f900k;
            if (th == null) {
                return p097w3.h.f9088a;
            }
            throw th;
        }
        p095w1.g.n(obj);
        ArrayList arrayList = new ArrayList();
        C0031g c0031g = new C0031g(list, arrayList, null);
        c0029e.n = arrayList;
        c0029e.f788q = 1;
        if (c0035k.a(c0031g, c0029e) == obj2) {
            return obj2;
        }
        list2 = arrayList;
        rVar = new K3.r();
        it = list2.iterator();
        while (it.hasNext()) {
            function1 = (Function1) it.next();
            c0029e.n = rVar;
            c0029e.f786o = it;
            c0029e.f788q = 2;
            if (function1.invoke(c0029e) == obj2) {
                return obj2;
            }
        }
        th = (Throwable) rVar.f900k;
        if (th == null) {
            return p097w3.h.f9088a;
        }
        throw th;
    }

    public static void b0(h3.f fVar, final C0350i c0350i) {
        Q2.b bVar;
        i.e(fVar, "binaryMessenger");
        l fVar2 = (c0350i == null || (bVar = c0350i.f8751a) == null) ? new defpackage.f(3) : bVar.b();
        B2.b bVar2 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.SslCertificate.getIssuedBy", fVar2, (L1.g) null);
        if (c0350i != null) {
            final int i4 = 0;
            bVar2.o(new h3.b() { // from class: u3.w
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    X509Certificate x509Certificate;
                    switch (i4) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            i.c(obj2, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate = (SslCertificate) obj2;
                            try {
                                c0350i2.getClass();
                                listQ = p092v3.d.h(sslCertificate.getIssuedBy());
                                break;
                            } catch (Throwable th) {
                                if (th instanceof C0342a) {
                                    C0342a c0342a = th;
                                    listQ = p100x3.f.q(new Object[]{c0342a.f8730k, c0342a.f8731l, c0342a.f8732m});
                                } else {
                                    listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), A2.j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                                }
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj).get(0);
                            i.c(obj3, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate2 = (SslCertificate) obj3;
                            try {
                                c0350i3.getClass();
                                listQ2 = p092v3.d.h(sslCertificate2.getIssuedTo());
                                break;
                            } catch (Throwable th2) {
                                if (th2 instanceof C0342a) {
                                    C0342a c0342a2 = th2;
                                    listQ2 = p100x3.f.q(new Object[]{c0342a2.f8730k, c0342a2.f8731l, c0342a2.f8732m});
                                } else {
                                    listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), A2.j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                                }
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj).get(0);
                            i.c(obj4, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate3 = (SslCertificate) obj4;
                            try {
                                c0350i4.getClass();
                                Date validNotAfterDate = sslCertificate3.getValidNotAfterDate();
                                listQ3 = p092v3.d.h(validNotAfterDate != null ? Long.valueOf(validNotAfterDate.getTime()) : null);
                                break;
                            } catch (Throwable th3) {
                                if (th3 instanceof C0342a) {
                                    C0342a c0342a3 = th3;
                                    listQ3 = p100x3.f.q(new Object[]{c0342a3.f8730k, c0342a3.f8731l, c0342a3.f8732m});
                                } else {
                                    listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), A2.j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                                }
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            C0350i c0350i5 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj).get(0);
                            i.c(obj5, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate4 = (SslCertificate) obj5;
                            try {
                                c0350i5.getClass();
                                Date validNotBeforeDate = sslCertificate4.getValidNotBeforeDate();
                                listQ4 = p092v3.d.h(validNotBeforeDate != null ? Long.valueOf(validNotBeforeDate.getTime()) : null);
                                break;
                            } catch (Throwable th4) {
                                if (th4 instanceof C0342a) {
                                    C0342a c0342a4 = th4;
                                    listQ4 = p100x3.f.q(new Object[]{c0342a4.f8730k, c0342a4.f8731l, c0342a4.f8732m});
                                } else {
                                    listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), A2.j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                                }
                            }
                            jVar.V(listQ4);
                            break;
                        default:
                            C0350i c0350i6 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj).get(0);
                            i.c(obj6, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate5 = (SslCertificate) obj6;
                            try {
                                c0350i6.f8751a.getClass();
                                if (Build.VERSION.SDK_INT >= 29) {
                                    x509Certificate = sslCertificate5.getX509Certificate();
                                } else {
                                    Log.d("SslCertificateProxyApi", "SslCertificate.getX509Certificate requires Build.VERSION_CODES.Q.");
                                    x509Certificate = null;
                                }
                                listQ5 = p092v3.d.h(x509Certificate);
                                break;
                            } catch (Throwable th5) {
                                if (th5 instanceof C0342a) {
                                    C0342a c0342a5 = th5;
                                    listQ5 = p100x3.f.q(new Object[]{c0342a5.f8730k, c0342a5.f8731l, c0342a5.f8732m});
                                } else {
                                    listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), A2.j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                                }
                            }
                            jVar.V(listQ5);
                            break;
                    }
                }
            });
        } else {
            bVar2.o(null);
        }
        B2.b bVar3 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.SslCertificate.getIssuedTo", fVar2, (L1.g) null);
        if (c0350i != null) {
            final int i5 = 1;
            bVar3.o(new h3.b() { // from class: u3.w
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    X509Certificate x509Certificate;
                    switch (i5) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            i.c(obj2, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate = (SslCertificate) obj2;
                            try {
                                c0350i2.getClass();
                                listQ = p092v3.d.h(sslCertificate.getIssuedBy());
                                break;
                            } catch (Throwable th) {
                                if (th instanceof C0342a) {
                                    C0342a c0342a = th;
                                    listQ = p100x3.f.q(new Object[]{c0342a.f8730k, c0342a.f8731l, c0342a.f8732m});
                                } else {
                                    listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), A2.j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                                }
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj).get(0);
                            i.c(obj3, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate2 = (SslCertificate) obj3;
                            try {
                                c0350i3.getClass();
                                listQ2 = p092v3.d.h(sslCertificate2.getIssuedTo());
                                break;
                            } catch (Throwable th2) {
                                if (th2 instanceof C0342a) {
                                    C0342a c0342a2 = th2;
                                    listQ2 = p100x3.f.q(new Object[]{c0342a2.f8730k, c0342a2.f8731l, c0342a2.f8732m});
                                } else {
                                    listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), A2.j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                                }
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj).get(0);
                            i.c(obj4, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate3 = (SslCertificate) obj4;
                            try {
                                c0350i4.getClass();
                                Date validNotAfterDate = sslCertificate3.getValidNotAfterDate();
                                listQ3 = p092v3.d.h(validNotAfterDate != null ? Long.valueOf(validNotAfterDate.getTime()) : null);
                                break;
                            } catch (Throwable th3) {
                                if (th3 instanceof C0342a) {
                                    C0342a c0342a3 = th3;
                                    listQ3 = p100x3.f.q(new Object[]{c0342a3.f8730k, c0342a3.f8731l, c0342a3.f8732m});
                                } else {
                                    listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), A2.j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                                }
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            C0350i c0350i5 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj).get(0);
                            i.c(obj5, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate4 = (SslCertificate) obj5;
                            try {
                                c0350i5.getClass();
                                Date validNotBeforeDate = sslCertificate4.getValidNotBeforeDate();
                                listQ4 = p092v3.d.h(validNotBeforeDate != null ? Long.valueOf(validNotBeforeDate.getTime()) : null);
                                break;
                            } catch (Throwable th4) {
                                if (th4 instanceof C0342a) {
                                    C0342a c0342a4 = th4;
                                    listQ4 = p100x3.f.q(new Object[]{c0342a4.f8730k, c0342a4.f8731l, c0342a4.f8732m});
                                } else {
                                    listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), A2.j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                                }
                            }
                            jVar.V(listQ4);
                            break;
                        default:
                            C0350i c0350i6 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj).get(0);
                            i.c(obj6, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate5 = (SslCertificate) obj6;
                            try {
                                c0350i6.f8751a.getClass();
                                if (Build.VERSION.SDK_INT >= 29) {
                                    x509Certificate = sslCertificate5.getX509Certificate();
                                } else {
                                    Log.d("SslCertificateProxyApi", "SslCertificate.getX509Certificate requires Build.VERSION_CODES.Q.");
                                    x509Certificate = null;
                                }
                                listQ5 = p092v3.d.h(x509Certificate);
                                break;
                            } catch (Throwable th5) {
                                if (th5 instanceof C0342a) {
                                    C0342a c0342a5 = th5;
                                    listQ5 = p100x3.f.q(new Object[]{c0342a5.f8730k, c0342a5.f8731l, c0342a5.f8732m});
                                } else {
                                    listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), A2.j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                                }
                            }
                            jVar.V(listQ5);
                            break;
                    }
                }
            });
        } else {
            bVar3.o(null);
        }
        B2.b bVar4 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.SslCertificate.getValidNotAfterMsSinceEpoch", fVar2, (L1.g) null);
        if (c0350i != null) {
            final int i6 = 2;
            bVar4.o(new h3.b() { // from class: u3.w
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    X509Certificate x509Certificate;
                    switch (i6) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            i.c(obj2, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate = (SslCertificate) obj2;
                            try {
                                c0350i2.getClass();
                                listQ = p092v3.d.h(sslCertificate.getIssuedBy());
                                break;
                            } catch (Throwable th) {
                                if (th instanceof C0342a) {
                                    C0342a c0342a = th;
                                    listQ = p100x3.f.q(new Object[]{c0342a.f8730k, c0342a.f8731l, c0342a.f8732m});
                                } else {
                                    listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), A2.j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                                }
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj).get(0);
                            i.c(obj3, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate2 = (SslCertificate) obj3;
                            try {
                                c0350i3.getClass();
                                listQ2 = p092v3.d.h(sslCertificate2.getIssuedTo());
                                break;
                            } catch (Throwable th2) {
                                if (th2 instanceof C0342a) {
                                    C0342a c0342a2 = th2;
                                    listQ2 = p100x3.f.q(new Object[]{c0342a2.f8730k, c0342a2.f8731l, c0342a2.f8732m});
                                } else {
                                    listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), A2.j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                                }
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj).get(0);
                            i.c(obj4, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate3 = (SslCertificate) obj4;
                            try {
                                c0350i4.getClass();
                                Date validNotAfterDate = sslCertificate3.getValidNotAfterDate();
                                listQ3 = p092v3.d.h(validNotAfterDate != null ? Long.valueOf(validNotAfterDate.getTime()) : null);
                                break;
                            } catch (Throwable th3) {
                                if (th3 instanceof C0342a) {
                                    C0342a c0342a3 = th3;
                                    listQ3 = p100x3.f.q(new Object[]{c0342a3.f8730k, c0342a3.f8731l, c0342a3.f8732m});
                                } else {
                                    listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), A2.j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                                }
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            C0350i c0350i5 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj).get(0);
                            i.c(obj5, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate4 = (SslCertificate) obj5;
                            try {
                                c0350i5.getClass();
                                Date validNotBeforeDate = sslCertificate4.getValidNotBeforeDate();
                                listQ4 = p092v3.d.h(validNotBeforeDate != null ? Long.valueOf(validNotBeforeDate.getTime()) : null);
                                break;
                            } catch (Throwable th4) {
                                if (th4 instanceof C0342a) {
                                    C0342a c0342a4 = th4;
                                    listQ4 = p100x3.f.q(new Object[]{c0342a4.f8730k, c0342a4.f8731l, c0342a4.f8732m});
                                } else {
                                    listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), A2.j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                                }
                            }
                            jVar.V(listQ4);
                            break;
                        default:
                            C0350i c0350i6 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj).get(0);
                            i.c(obj6, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate5 = (SslCertificate) obj6;
                            try {
                                c0350i6.f8751a.getClass();
                                if (Build.VERSION.SDK_INT >= 29) {
                                    x509Certificate = sslCertificate5.getX509Certificate();
                                } else {
                                    Log.d("SslCertificateProxyApi", "SslCertificate.getX509Certificate requires Build.VERSION_CODES.Q.");
                                    x509Certificate = null;
                                }
                                listQ5 = p092v3.d.h(x509Certificate);
                                break;
                            } catch (Throwable th5) {
                                if (th5 instanceof C0342a) {
                                    C0342a c0342a5 = th5;
                                    listQ5 = p100x3.f.q(new Object[]{c0342a5.f8730k, c0342a5.f8731l, c0342a5.f8732m});
                                } else {
                                    listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), A2.j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                                }
                            }
                            jVar.V(listQ5);
                            break;
                    }
                }
            });
        } else {
            bVar4.o(null);
        }
        B2.b bVar5 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.SslCertificate.getValidNotBeforeMsSinceEpoch", fVar2, (L1.g) null);
        if (c0350i != null) {
            final int i7 = 3;
            bVar5.o(new h3.b() { // from class: u3.w
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    X509Certificate x509Certificate;
                    switch (i7) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            i.c(obj2, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate = (SslCertificate) obj2;
                            try {
                                c0350i2.getClass();
                                listQ = p092v3.d.h(sslCertificate.getIssuedBy());
                                break;
                            } catch (Throwable th) {
                                if (th instanceof C0342a) {
                                    C0342a c0342a = th;
                                    listQ = p100x3.f.q(new Object[]{c0342a.f8730k, c0342a.f8731l, c0342a.f8732m});
                                } else {
                                    listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), A2.j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                                }
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj).get(0);
                            i.c(obj3, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate2 = (SslCertificate) obj3;
                            try {
                                c0350i3.getClass();
                                listQ2 = p092v3.d.h(sslCertificate2.getIssuedTo());
                                break;
                            } catch (Throwable th2) {
                                if (th2 instanceof C0342a) {
                                    C0342a c0342a2 = th2;
                                    listQ2 = p100x3.f.q(new Object[]{c0342a2.f8730k, c0342a2.f8731l, c0342a2.f8732m});
                                } else {
                                    listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), A2.j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                                }
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj).get(0);
                            i.c(obj4, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate3 = (SslCertificate) obj4;
                            try {
                                c0350i4.getClass();
                                Date validNotAfterDate = sslCertificate3.getValidNotAfterDate();
                                listQ3 = p092v3.d.h(validNotAfterDate != null ? Long.valueOf(validNotAfterDate.getTime()) : null);
                                break;
                            } catch (Throwable th3) {
                                if (th3 instanceof C0342a) {
                                    C0342a c0342a3 = th3;
                                    listQ3 = p100x3.f.q(new Object[]{c0342a3.f8730k, c0342a3.f8731l, c0342a3.f8732m});
                                } else {
                                    listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), A2.j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                                }
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            C0350i c0350i5 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj).get(0);
                            i.c(obj5, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate4 = (SslCertificate) obj5;
                            try {
                                c0350i5.getClass();
                                Date validNotBeforeDate = sslCertificate4.getValidNotBeforeDate();
                                listQ4 = p092v3.d.h(validNotBeforeDate != null ? Long.valueOf(validNotBeforeDate.getTime()) : null);
                                break;
                            } catch (Throwable th4) {
                                if (th4 instanceof C0342a) {
                                    C0342a c0342a4 = th4;
                                    listQ4 = p100x3.f.q(new Object[]{c0342a4.f8730k, c0342a4.f8731l, c0342a4.f8732m});
                                } else {
                                    listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), A2.j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                                }
                            }
                            jVar.V(listQ4);
                            break;
                        default:
                            C0350i c0350i6 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj).get(0);
                            i.c(obj6, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate5 = (SslCertificate) obj6;
                            try {
                                c0350i6.f8751a.getClass();
                                if (Build.VERSION.SDK_INT >= 29) {
                                    x509Certificate = sslCertificate5.getX509Certificate();
                                } else {
                                    Log.d("SslCertificateProxyApi", "SslCertificate.getX509Certificate requires Build.VERSION_CODES.Q.");
                                    x509Certificate = null;
                                }
                                listQ5 = p092v3.d.h(x509Certificate);
                                break;
                            } catch (Throwable th5) {
                                if (th5 instanceof C0342a) {
                                    C0342a c0342a5 = th5;
                                    listQ5 = p100x3.f.q(new Object[]{c0342a5.f8730k, c0342a5.f8731l, c0342a5.f8732m});
                                } else {
                                    listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), A2.j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                                }
                            }
                            jVar.V(listQ5);
                            break;
                    }
                }
            });
        } else {
            bVar5.o(null);
        }
        B2.b bVar6 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.SslCertificate.getX509Certificate", fVar2, (L1.g) null);
        if (c0350i == null) {
            bVar6.o(null);
        } else {
            final int i8 = 4;
            bVar6.o(new h3.b() { // from class: u3.w
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    X509Certificate x509Certificate;
                    switch (i8) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            i.c(obj2, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate = (SslCertificate) obj2;
                            try {
                                c0350i2.getClass();
                                listQ = p092v3.d.h(sslCertificate.getIssuedBy());
                                break;
                            } catch (Throwable th) {
                                if (th instanceof C0342a) {
                                    C0342a c0342a = th;
                                    listQ = p100x3.f.q(new Object[]{c0342a.f8730k, c0342a.f8731l, c0342a.f8732m});
                                } else {
                                    listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), A2.j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                                }
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj).get(0);
                            i.c(obj3, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate2 = (SslCertificate) obj3;
                            try {
                                c0350i3.getClass();
                                listQ2 = p092v3.d.h(sslCertificate2.getIssuedTo());
                                break;
                            } catch (Throwable th2) {
                                if (th2 instanceof C0342a) {
                                    C0342a c0342a2 = th2;
                                    listQ2 = p100x3.f.q(new Object[]{c0342a2.f8730k, c0342a2.f8731l, c0342a2.f8732m});
                                } else {
                                    listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), A2.j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                                }
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj).get(0);
                            i.c(obj4, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate3 = (SslCertificate) obj4;
                            try {
                                c0350i4.getClass();
                                Date validNotAfterDate = sslCertificate3.getValidNotAfterDate();
                                listQ3 = p092v3.d.h(validNotAfterDate != null ? Long.valueOf(validNotAfterDate.getTime()) : null);
                                break;
                            } catch (Throwable th3) {
                                if (th3 instanceof C0342a) {
                                    C0342a c0342a3 = th3;
                                    listQ3 = p100x3.f.q(new Object[]{c0342a3.f8730k, c0342a3.f8731l, c0342a3.f8732m});
                                } else {
                                    listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), A2.j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                                }
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            C0350i c0350i5 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj).get(0);
                            i.c(obj5, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate4 = (SslCertificate) obj5;
                            try {
                                c0350i5.getClass();
                                Date validNotBeforeDate = sslCertificate4.getValidNotBeforeDate();
                                listQ4 = p092v3.d.h(validNotBeforeDate != null ? Long.valueOf(validNotBeforeDate.getTime()) : null);
                                break;
                            } catch (Throwable th4) {
                                if (th4 instanceof C0342a) {
                                    C0342a c0342a4 = th4;
                                    listQ4 = p100x3.f.q(new Object[]{c0342a4.f8730k, c0342a4.f8731l, c0342a4.f8732m});
                                } else {
                                    listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), A2.j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                                }
                            }
                            jVar.V(listQ4);
                            break;
                        default:
                            C0350i c0350i6 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj).get(0);
                            i.c(obj6, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate5 = (SslCertificate) obj6;
                            try {
                                c0350i6.f8751a.getClass();
                                if (Build.VERSION.SDK_INT >= 29) {
                                    x509Certificate = sslCertificate5.getX509Certificate();
                                } else {
                                    Log.d("SslCertificateProxyApi", "SslCertificate.getX509Certificate requires Build.VERSION_CODES.Q.");
                                    x509Certificate = null;
                                }
                                listQ5 = p092v3.d.h(x509Certificate);
                                break;
                            } catch (Throwable th5) {
                                if (th5 instanceof C0342a) {
                                    C0342a c0342a5 = th5;
                                    listQ5 = p100x3.f.q(new Object[]{c0342a5.f8730k, c0342a5.f8731l, c0342a5.f8732m});
                                } else {
                                    listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), A2.j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                                }
                            }
                            jVar.V(listQ5);
                            break;
                    }
                }
            });
        }
    }

    public static String c(int i4, int i5, String str) {
        if (i4 < 0) {
            return d4.a.A("%s (%s) must not be negative", str, Integer.valueOf(i4));
        }
        if (i5 >= 0) {
            return d4.a.A("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i4), Integer.valueOf(i5));
        }
        throw new IllegalArgumentException(A2.j.i(i5, "negative size: "));
    }

    public static void c0(h3.f fVar, final C0350i c0350i) {
        Q2.b bVar;
        i.e(fVar, "binaryMessenger");
        l fVar2 = (c0350i == null || (bVar = c0350i.f8751a) == null) ? new defpackage.f(3) : bVar.b();
        B2.b bVar2 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setDomStorageEnabled", fVar2, (L1.g) null);
        if (c0350i != null) {
            final int i4 = 0;
            bVar2.o(new h3.b() { // from class: u3.C
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    List listQ6;
                    List listQ7;
                    List listQ8;
                    List listQ9;
                    List listQ10;
                    List listQ11;
                    List listQ12;
                    List listQ13;
                    List listQ14;
                    List listQ15;
                    List listQ16;
                    List listQ17;
                    switch (i4) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            i.c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            i.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c0350i2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listQ = p092v3.d.h(null);
                                break;
                            } catch (Throwable th) {
                                if (th instanceof C0342a) {
                                    C0342a c0342a = th;
                                    listQ = p100x3.f.q(new Object[]{c0342a.f8730k, c0342a.f8731l, c0342a.f8732m});
                                } else {
                                    listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), A2.j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                                }
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            i.c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            Object obj5 = list2.get(1);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
                            try {
                                c0350i3.getClass();
                                webSettings2.setJavaScriptEnabled(zBooleanValue2);
                                listQ2 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th2) {
                                if (th2 instanceof C0342a) {
                                    C0342a c0342a2 = th2;
                                    listQ2 = p100x3.f.q(new Object[]{c0342a2.f8730k, c0342a2.f8731l, c0342a2.f8732m});
                                } else {
                                    listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), A2.j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                                }
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            i.c(obj6, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj6;
                            String str = (String) list3.get(1);
                            try {
                                c0350i4.getClass();
                                webSettings3.setUserAgentString(str);
                                listQ3 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th3) {
                                if (th3 instanceof C0342a) {
                                    C0342a c0342a3 = th3;
                                    listQ3 = p100x3.f.q(new Object[]{c0342a3.f8730k, c0342a3.f8731l, c0342a3.f8732m});
                                } else {
                                    listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), A2.j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                                }
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            C0350i c0350i5 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            i.c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            i.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0350i5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(zBooleanValue3);
                                listQ4 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th4) {
                                if (th4 instanceof C0342a) {
                                    C0342a c0342a4 = th4;
                                    listQ4 = p100x3.f.q(new Object[]{c0342a4.f8730k, c0342a4.f8731l, c0342a4.f8732m});
                                } else {
                                    listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), A2.j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                                }
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            C0350i c0350i6 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            i.c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            i.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0350i6.getClass();
                                webSettings5.setSupportZoom(zBooleanValue4);
                                listQ5 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th5) {
                                if (th5 instanceof C0342a) {
                                    C0342a c0342a5 = th5;
                                    listQ5 = p100x3.f.q(new Object[]{c0342a5.f8730k, c0342a5.f8731l, c0342a5.f8732m});
                                } else {
                                    listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), A2.j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                                }
                            }
                            jVar.V(listQ5);
                            break;
                        case j.STRING_FIELD_NUMBER /* 5 */:
                            C0350i c0350i7 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            i.c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            i.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0350i7.getClass();
                                webSettings6.setLoadWithOverviewMode(zBooleanValue5);
                                listQ6 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th6) {
                                if (th6 instanceof C0342a) {
                                    C0342a c0342a6 = th6;
                                    listQ6 = p100x3.f.q(new Object[]{c0342a6.f8730k, c0342a6.f8731l, c0342a6.f8732m});
                                } else {
                                    listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), A2.j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                                }
                            }
                            jVar.V(listQ6);
                            break;
                        case j.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0350i c0350i8 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            i.c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            i.c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c0350i8.getClass();
                                webSettings7.setUseWideViewPort(zBooleanValue6);
                                listQ7 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th7) {
                                if (th7 instanceof C0342a) {
                                    C0342a c0342a7 = th7;
                                    listQ7 = p100x3.f.q(new Object[]{c0342a7.f8730k, c0342a7.f8731l, c0342a7.f8732m});
                                } else {
                                    listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), A2.j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                                }
                            }
                            jVar.V(listQ7);
                            break;
                        case j.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0350i c0350i9 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            i.c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            i.c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c0350i9.getClass();
                                webSettings8.setDisplayZoomControls(zBooleanValue7);
                                listQ8 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th8) {
                                if (th8 instanceof C0342a) {
                                    C0342a c0342a8 = th8;
                                    listQ8 = p100x3.f.q(new Object[]{c0342a8.f8730k, c0342a8.f8731l, c0342a8.f8732m});
                                } else {
                                    listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), A2.j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                                }
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            C0350i c0350i10 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            i.c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            i.c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c0350i10.getClass();
                                webSettings9.setBuiltInZoomControls(zBooleanValue8);
                                listQ9 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th9) {
                                if (th9 instanceof C0342a) {
                                    C0342a c0342a9 = th9;
                                    listQ9 = p100x3.f.q(new Object[]{c0342a9.f8730k, c0342a9.f8731l, c0342a9.f8732m});
                                } else {
                                    listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), A2.j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                                }
                            }
                            jVar.V(listQ9);
                            break;
                        case 9:
                            C0350i c0350i11 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            i.c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            i.c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c0350i11.getClass();
                                webSettings10.setAllowFileAccess(zBooleanValue9);
                                listQ10 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th10) {
                                if (th10 instanceof C0342a) {
                                    C0342a c0342a10 = th10;
                                    listQ10 = p100x3.f.q(new Object[]{c0342a10.f8730k, c0342a10.f8731l, c0342a10.f8732m});
                                } else {
                                    listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), A2.j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                                }
                            }
                            jVar.V(listQ10);
                            break;
                        case 10:
                            C0350i c0350i12 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            i.c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            i.c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c0350i12.getClass();
                                webSettings11.setAllowContentAccess(zBooleanValue10);
                                listQ11 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th11) {
                                if (th11 instanceof C0342a) {
                                    C0342a c0342a11 = th11;
                                    listQ11 = p100x3.f.q(new Object[]{c0342a11.f8730k, c0342a11.f8731l, c0342a11.f8732m});
                                } else {
                                    listQ11 = p100x3.f.q(new String[]{th11.getClass().getSimpleName(), th11.toString(), A2.j.l("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                                }
                            }
                            jVar.V(listQ11);
                            break;
                        case 11:
                            C0350i c0350i13 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            i.c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            i.c(obj24, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj24).booleanValue();
                            try {
                                c0350i13.getClass();
                                webSettings12.setGeolocationEnabled(zBooleanValue11);
                                listQ12 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th12) {
                                if (th12 instanceof C0342a) {
                                    C0342a c0342a12 = th12;
                                    listQ12 = p100x3.f.q(new Object[]{c0342a12.f8730k, c0342a12.f8731l, c0342a12.f8732m});
                                } else {
                                    listQ12 = p100x3.f.q(new String[]{th12.getClass().getSimpleName(), th12.toString(), A2.j.l("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                                }
                            }
                            jVar.V(listQ12);
                            break;
                        case 12:
                            C0350i c0350i14 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj25 = list13.get(0);
                            i.c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            Object obj26 = list13.get(1);
                            i.c(obj26, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj26).longValue();
                            try {
                                c0350i14.getClass();
                                webSettings13.setTextZoom((int) jLongValue);
                                listQ13 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th13) {
                                if (th13 instanceof C0342a) {
                                    C0342a c0342a13 = th13;
                                    listQ13 = p100x3.f.q(new Object[]{c0342a13.f8730k, c0342a13.f8731l, c0342a13.f8732m});
                                } else {
                                    listQ13 = p100x3.f.q(new String[]{th13.getClass().getSimpleName(), th13.toString(), A2.j.l("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                                }
                            }
                            jVar.V(listQ13);
                            break;
                        case 13:
                            C0350i c0350i15 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj27 = ((List) obj).get(0);
                            i.c(obj27, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj27;
                            try {
                                c0350i15.getClass();
                                listQ14 = p092v3.d.h(webSettings14.getUserAgentString());
                                break;
                            } catch (Throwable th14) {
                                if (th14 instanceof C0342a) {
                                    C0342a c0342a14 = th14;
                                    listQ14 = p100x3.f.q(new Object[]{c0342a14.f8730k, c0342a14.f8731l, c0342a14.f8732m});
                                } else {
                                    listQ14 = p100x3.f.q(new String[]{th14.getClass().getSimpleName(), th14.toString(), A2.j.l("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                                }
                            }
                            jVar.V(listQ14);
                            break;
                        case 14:
                            C0350i c0350i16 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            i.c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            i.c(obj29, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC0358q enumC0358q = (EnumC0358q) obj29;
                            try {
                                c0350i16.getClass();
                                int iOrdinal = enumC0358q.ordinal();
                                if (iOrdinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (iOrdinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (iOrdinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                listQ15 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th15) {
                                if (th15 instanceof C0342a) {
                                    C0342a c0342a15 = th15;
                                    listQ15 = p100x3.f.q(new Object[]{c0342a15.f8730k, c0342a15.f8731l, c0342a15.f8732m});
                                } else {
                                    listQ15 = p100x3.f.q(new String[]{th15.getClass().getSimpleName(), th15.toString(), A2.j.l("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                                }
                            }
                            jVar.V(listQ15);
                            break;
                        case SentryLockReason.ANY /* 15 */:
                            C0350i c0350i17 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            i.c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj31).booleanValue();
                            try {
                                c0350i17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue12);
                                listQ16 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th16) {
                                if (th16 instanceof C0342a) {
                                    C0342a c0342a16 = th16;
                                    listQ16 = p100x3.f.q(new Object[]{c0342a16.f8730k, c0342a16.f8731l, c0342a16.f8732m});
                                } else {
                                    listQ16 = p100x3.f.q(new String[]{th16.getClass().getSimpleName(), th16.toString(), A2.j.l("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16))});
                                }
                            }
                            jVar.V(listQ16);
                            break;
                        default:
                            C0350i c0350i18 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj32 = list16.get(0);
                            i.c(obj32, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj32;
                            Object obj33 = list16.get(1);
                            i.c(obj33, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj33).booleanValue();
                            try {
                                c0350i18.getClass();
                                webSettings17.setSupportMultipleWindows(zBooleanValue13);
                                listQ17 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th17) {
                                if (th17 instanceof C0342a) {
                                    C0342a c0342a17 = th17;
                                    listQ17 = p100x3.f.q(new Object[]{c0342a17.f8730k, c0342a17.f8731l, c0342a17.f8732m});
                                } else {
                                    listQ17 = p100x3.f.q(new String[]{th17.getClass().getSimpleName(), th17.toString(), A2.j.l("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17))});
                                }
                            }
                            jVar.V(listQ17);
                            break;
                    }
                }
            });
        } else {
            bVar2.o(null);
        }
        B2.b bVar3 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setJavaScriptCanOpenWindowsAutomatically", fVar2, (L1.g) null);
        if (c0350i != null) {
            final int i5 = 15;
            bVar3.o(new h3.b() { // from class: u3.C
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    List listQ6;
                    List listQ7;
                    List listQ8;
                    List listQ9;
                    List listQ10;
                    List listQ11;
                    List listQ12;
                    List listQ13;
                    List listQ14;
                    List listQ15;
                    List listQ16;
                    List listQ17;
                    switch (i5) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            i.c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            i.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c0350i2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listQ = p092v3.d.h(null);
                                break;
                            } catch (Throwable th) {
                                if (th instanceof C0342a) {
                                    C0342a c0342a = th;
                                    listQ = p100x3.f.q(new Object[]{c0342a.f8730k, c0342a.f8731l, c0342a.f8732m});
                                } else {
                                    listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), A2.j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                                }
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            i.c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            Object obj5 = list2.get(1);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
                            try {
                                c0350i3.getClass();
                                webSettings2.setJavaScriptEnabled(zBooleanValue2);
                                listQ2 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th2) {
                                if (th2 instanceof C0342a) {
                                    C0342a c0342a2 = th2;
                                    listQ2 = p100x3.f.q(new Object[]{c0342a2.f8730k, c0342a2.f8731l, c0342a2.f8732m});
                                } else {
                                    listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), A2.j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                                }
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            i.c(obj6, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj6;
                            String str = (String) list3.get(1);
                            try {
                                c0350i4.getClass();
                                webSettings3.setUserAgentString(str);
                                listQ3 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th3) {
                                if (th3 instanceof C0342a) {
                                    C0342a c0342a3 = th3;
                                    listQ3 = p100x3.f.q(new Object[]{c0342a3.f8730k, c0342a3.f8731l, c0342a3.f8732m});
                                } else {
                                    listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), A2.j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                                }
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            C0350i c0350i5 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            i.c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            i.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0350i5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(zBooleanValue3);
                                listQ4 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th4) {
                                if (th4 instanceof C0342a) {
                                    C0342a c0342a4 = th4;
                                    listQ4 = p100x3.f.q(new Object[]{c0342a4.f8730k, c0342a4.f8731l, c0342a4.f8732m});
                                } else {
                                    listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), A2.j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                                }
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            C0350i c0350i6 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            i.c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            i.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0350i6.getClass();
                                webSettings5.setSupportZoom(zBooleanValue4);
                                listQ5 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th5) {
                                if (th5 instanceof C0342a) {
                                    C0342a c0342a5 = th5;
                                    listQ5 = p100x3.f.q(new Object[]{c0342a5.f8730k, c0342a5.f8731l, c0342a5.f8732m});
                                } else {
                                    listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), A2.j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                                }
                            }
                            jVar.V(listQ5);
                            break;
                        case j.STRING_FIELD_NUMBER /* 5 */:
                            C0350i c0350i7 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            i.c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            i.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0350i7.getClass();
                                webSettings6.setLoadWithOverviewMode(zBooleanValue5);
                                listQ6 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th6) {
                                if (th6 instanceof C0342a) {
                                    C0342a c0342a6 = th6;
                                    listQ6 = p100x3.f.q(new Object[]{c0342a6.f8730k, c0342a6.f8731l, c0342a6.f8732m});
                                } else {
                                    listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), A2.j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                                }
                            }
                            jVar.V(listQ6);
                            break;
                        case j.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0350i c0350i8 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            i.c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            i.c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c0350i8.getClass();
                                webSettings7.setUseWideViewPort(zBooleanValue6);
                                listQ7 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th7) {
                                if (th7 instanceof C0342a) {
                                    C0342a c0342a7 = th7;
                                    listQ7 = p100x3.f.q(new Object[]{c0342a7.f8730k, c0342a7.f8731l, c0342a7.f8732m});
                                } else {
                                    listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), A2.j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                                }
                            }
                            jVar.V(listQ7);
                            break;
                        case j.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0350i c0350i9 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            i.c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            i.c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c0350i9.getClass();
                                webSettings8.setDisplayZoomControls(zBooleanValue7);
                                listQ8 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th8) {
                                if (th8 instanceof C0342a) {
                                    C0342a c0342a8 = th8;
                                    listQ8 = p100x3.f.q(new Object[]{c0342a8.f8730k, c0342a8.f8731l, c0342a8.f8732m});
                                } else {
                                    listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), A2.j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                                }
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            C0350i c0350i10 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            i.c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            i.c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c0350i10.getClass();
                                webSettings9.setBuiltInZoomControls(zBooleanValue8);
                                listQ9 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th9) {
                                if (th9 instanceof C0342a) {
                                    C0342a c0342a9 = th9;
                                    listQ9 = p100x3.f.q(new Object[]{c0342a9.f8730k, c0342a9.f8731l, c0342a9.f8732m});
                                } else {
                                    listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), A2.j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                                }
                            }
                            jVar.V(listQ9);
                            break;
                        case 9:
                            C0350i c0350i11 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            i.c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            i.c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c0350i11.getClass();
                                webSettings10.setAllowFileAccess(zBooleanValue9);
                                listQ10 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th10) {
                                if (th10 instanceof C0342a) {
                                    C0342a c0342a10 = th10;
                                    listQ10 = p100x3.f.q(new Object[]{c0342a10.f8730k, c0342a10.f8731l, c0342a10.f8732m});
                                } else {
                                    listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), A2.j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                                }
                            }
                            jVar.V(listQ10);
                            break;
                        case 10:
                            C0350i c0350i12 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            i.c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            i.c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c0350i12.getClass();
                                webSettings11.setAllowContentAccess(zBooleanValue10);
                                listQ11 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th11) {
                                if (th11 instanceof C0342a) {
                                    C0342a c0342a11 = th11;
                                    listQ11 = p100x3.f.q(new Object[]{c0342a11.f8730k, c0342a11.f8731l, c0342a11.f8732m});
                                } else {
                                    listQ11 = p100x3.f.q(new String[]{th11.getClass().getSimpleName(), th11.toString(), A2.j.l("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                                }
                            }
                            jVar.V(listQ11);
                            break;
                        case 11:
                            C0350i c0350i13 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            i.c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            i.c(obj24, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj24).booleanValue();
                            try {
                                c0350i13.getClass();
                                webSettings12.setGeolocationEnabled(zBooleanValue11);
                                listQ12 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th12) {
                                if (th12 instanceof C0342a) {
                                    C0342a c0342a12 = th12;
                                    listQ12 = p100x3.f.q(new Object[]{c0342a12.f8730k, c0342a12.f8731l, c0342a12.f8732m});
                                } else {
                                    listQ12 = p100x3.f.q(new String[]{th12.getClass().getSimpleName(), th12.toString(), A2.j.l("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                                }
                            }
                            jVar.V(listQ12);
                            break;
                        case 12:
                            C0350i c0350i14 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj25 = list13.get(0);
                            i.c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            Object obj26 = list13.get(1);
                            i.c(obj26, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj26).longValue();
                            try {
                                c0350i14.getClass();
                                webSettings13.setTextZoom((int) jLongValue);
                                listQ13 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th13) {
                                if (th13 instanceof C0342a) {
                                    C0342a c0342a13 = th13;
                                    listQ13 = p100x3.f.q(new Object[]{c0342a13.f8730k, c0342a13.f8731l, c0342a13.f8732m});
                                } else {
                                    listQ13 = p100x3.f.q(new String[]{th13.getClass().getSimpleName(), th13.toString(), A2.j.l("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                                }
                            }
                            jVar.V(listQ13);
                            break;
                        case 13:
                            C0350i c0350i15 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj27 = ((List) obj).get(0);
                            i.c(obj27, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj27;
                            try {
                                c0350i15.getClass();
                                listQ14 = p092v3.d.h(webSettings14.getUserAgentString());
                                break;
                            } catch (Throwable th14) {
                                if (th14 instanceof C0342a) {
                                    C0342a c0342a14 = th14;
                                    listQ14 = p100x3.f.q(new Object[]{c0342a14.f8730k, c0342a14.f8731l, c0342a14.f8732m});
                                } else {
                                    listQ14 = p100x3.f.q(new String[]{th14.getClass().getSimpleName(), th14.toString(), A2.j.l("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                                }
                            }
                            jVar.V(listQ14);
                            break;
                        case 14:
                            C0350i c0350i16 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            i.c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            i.c(obj29, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC0358q enumC0358q = (EnumC0358q) obj29;
                            try {
                                c0350i16.getClass();
                                int iOrdinal = enumC0358q.ordinal();
                                if (iOrdinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (iOrdinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (iOrdinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                listQ15 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th15) {
                                if (th15 instanceof C0342a) {
                                    C0342a c0342a15 = th15;
                                    listQ15 = p100x3.f.q(new Object[]{c0342a15.f8730k, c0342a15.f8731l, c0342a15.f8732m});
                                } else {
                                    listQ15 = p100x3.f.q(new String[]{th15.getClass().getSimpleName(), th15.toString(), A2.j.l("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                                }
                            }
                            jVar.V(listQ15);
                            break;
                        case SentryLockReason.ANY /* 15 */:
                            C0350i c0350i17 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            i.c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj31).booleanValue();
                            try {
                                c0350i17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue12);
                                listQ16 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th16) {
                                if (th16 instanceof C0342a) {
                                    C0342a c0342a16 = th16;
                                    listQ16 = p100x3.f.q(new Object[]{c0342a16.f8730k, c0342a16.f8731l, c0342a16.f8732m});
                                } else {
                                    listQ16 = p100x3.f.q(new String[]{th16.getClass().getSimpleName(), th16.toString(), A2.j.l("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16))});
                                }
                            }
                            jVar.V(listQ16);
                            break;
                        default:
                            C0350i c0350i18 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj32 = list16.get(0);
                            i.c(obj32, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj32;
                            Object obj33 = list16.get(1);
                            i.c(obj33, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj33).booleanValue();
                            try {
                                c0350i18.getClass();
                                webSettings17.setSupportMultipleWindows(zBooleanValue13);
                                listQ17 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th17) {
                                if (th17 instanceof C0342a) {
                                    C0342a c0342a17 = th17;
                                    listQ17 = p100x3.f.q(new Object[]{c0342a17.f8730k, c0342a17.f8731l, c0342a17.f8732m});
                                } else {
                                    listQ17 = p100x3.f.q(new String[]{th17.getClass().getSimpleName(), th17.toString(), A2.j.l("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17))});
                                }
                            }
                            jVar.V(listQ17);
                            break;
                    }
                }
            });
        } else {
            bVar3.o(null);
        }
        B2.b bVar4 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setSupportMultipleWindows", fVar2, (L1.g) null);
        if (c0350i != null) {
            final int i6 = 16;
            bVar4.o(new h3.b() { // from class: u3.C
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    List listQ6;
                    List listQ7;
                    List listQ8;
                    List listQ9;
                    List listQ10;
                    List listQ11;
                    List listQ12;
                    List listQ13;
                    List listQ14;
                    List listQ15;
                    List listQ16;
                    List listQ17;
                    switch (i6) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            i.c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            i.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c0350i2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listQ = p092v3.d.h(null);
                                break;
                            } catch (Throwable th) {
                                if (th instanceof C0342a) {
                                    C0342a c0342a = th;
                                    listQ = p100x3.f.q(new Object[]{c0342a.f8730k, c0342a.f8731l, c0342a.f8732m});
                                } else {
                                    listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), A2.j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                                }
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            i.c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            Object obj5 = list2.get(1);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
                            try {
                                c0350i3.getClass();
                                webSettings2.setJavaScriptEnabled(zBooleanValue2);
                                listQ2 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th2) {
                                if (th2 instanceof C0342a) {
                                    C0342a c0342a2 = th2;
                                    listQ2 = p100x3.f.q(new Object[]{c0342a2.f8730k, c0342a2.f8731l, c0342a2.f8732m});
                                } else {
                                    listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), A2.j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                                }
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            i.c(obj6, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj6;
                            String str = (String) list3.get(1);
                            try {
                                c0350i4.getClass();
                                webSettings3.setUserAgentString(str);
                                listQ3 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th3) {
                                if (th3 instanceof C0342a) {
                                    C0342a c0342a3 = th3;
                                    listQ3 = p100x3.f.q(new Object[]{c0342a3.f8730k, c0342a3.f8731l, c0342a3.f8732m});
                                } else {
                                    listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), A2.j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                                }
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            C0350i c0350i5 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            i.c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            i.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0350i5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(zBooleanValue3);
                                listQ4 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th4) {
                                if (th4 instanceof C0342a) {
                                    C0342a c0342a4 = th4;
                                    listQ4 = p100x3.f.q(new Object[]{c0342a4.f8730k, c0342a4.f8731l, c0342a4.f8732m});
                                } else {
                                    listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), A2.j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                                }
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            C0350i c0350i6 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            i.c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            i.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0350i6.getClass();
                                webSettings5.setSupportZoom(zBooleanValue4);
                                listQ5 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th5) {
                                if (th5 instanceof C0342a) {
                                    C0342a c0342a5 = th5;
                                    listQ5 = p100x3.f.q(new Object[]{c0342a5.f8730k, c0342a5.f8731l, c0342a5.f8732m});
                                } else {
                                    listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), A2.j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                                }
                            }
                            jVar.V(listQ5);
                            break;
                        case j.STRING_FIELD_NUMBER /* 5 */:
                            C0350i c0350i7 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            i.c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            i.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0350i7.getClass();
                                webSettings6.setLoadWithOverviewMode(zBooleanValue5);
                                listQ6 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th6) {
                                if (th6 instanceof C0342a) {
                                    C0342a c0342a6 = th6;
                                    listQ6 = p100x3.f.q(new Object[]{c0342a6.f8730k, c0342a6.f8731l, c0342a6.f8732m});
                                } else {
                                    listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), A2.j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                                }
                            }
                            jVar.V(listQ6);
                            break;
                        case j.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0350i c0350i8 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            i.c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            i.c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c0350i8.getClass();
                                webSettings7.setUseWideViewPort(zBooleanValue6);
                                listQ7 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th7) {
                                if (th7 instanceof C0342a) {
                                    C0342a c0342a7 = th7;
                                    listQ7 = p100x3.f.q(new Object[]{c0342a7.f8730k, c0342a7.f8731l, c0342a7.f8732m});
                                } else {
                                    listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), A2.j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                                }
                            }
                            jVar.V(listQ7);
                            break;
                        case j.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0350i c0350i9 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            i.c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            i.c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c0350i9.getClass();
                                webSettings8.setDisplayZoomControls(zBooleanValue7);
                                listQ8 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th8) {
                                if (th8 instanceof C0342a) {
                                    C0342a c0342a8 = th8;
                                    listQ8 = p100x3.f.q(new Object[]{c0342a8.f8730k, c0342a8.f8731l, c0342a8.f8732m});
                                } else {
                                    listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), A2.j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                                }
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            C0350i c0350i10 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            i.c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            i.c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c0350i10.getClass();
                                webSettings9.setBuiltInZoomControls(zBooleanValue8);
                                listQ9 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th9) {
                                if (th9 instanceof C0342a) {
                                    C0342a c0342a9 = th9;
                                    listQ9 = p100x3.f.q(new Object[]{c0342a9.f8730k, c0342a9.f8731l, c0342a9.f8732m});
                                } else {
                                    listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), A2.j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                                }
                            }
                            jVar.V(listQ9);
                            break;
                        case 9:
                            C0350i c0350i11 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            i.c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            i.c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c0350i11.getClass();
                                webSettings10.setAllowFileAccess(zBooleanValue9);
                                listQ10 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th10) {
                                if (th10 instanceof C0342a) {
                                    C0342a c0342a10 = th10;
                                    listQ10 = p100x3.f.q(new Object[]{c0342a10.f8730k, c0342a10.f8731l, c0342a10.f8732m});
                                } else {
                                    listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), A2.j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                                }
                            }
                            jVar.V(listQ10);
                            break;
                        case 10:
                            C0350i c0350i12 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            i.c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            i.c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c0350i12.getClass();
                                webSettings11.setAllowContentAccess(zBooleanValue10);
                                listQ11 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th11) {
                                if (th11 instanceof C0342a) {
                                    C0342a c0342a11 = th11;
                                    listQ11 = p100x3.f.q(new Object[]{c0342a11.f8730k, c0342a11.f8731l, c0342a11.f8732m});
                                } else {
                                    listQ11 = p100x3.f.q(new String[]{th11.getClass().getSimpleName(), th11.toString(), A2.j.l("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                                }
                            }
                            jVar.V(listQ11);
                            break;
                        case 11:
                            C0350i c0350i13 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            i.c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            i.c(obj24, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj24).booleanValue();
                            try {
                                c0350i13.getClass();
                                webSettings12.setGeolocationEnabled(zBooleanValue11);
                                listQ12 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th12) {
                                if (th12 instanceof C0342a) {
                                    C0342a c0342a12 = th12;
                                    listQ12 = p100x3.f.q(new Object[]{c0342a12.f8730k, c0342a12.f8731l, c0342a12.f8732m});
                                } else {
                                    listQ12 = p100x3.f.q(new String[]{th12.getClass().getSimpleName(), th12.toString(), A2.j.l("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                                }
                            }
                            jVar.V(listQ12);
                            break;
                        case 12:
                            C0350i c0350i14 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj25 = list13.get(0);
                            i.c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            Object obj26 = list13.get(1);
                            i.c(obj26, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj26).longValue();
                            try {
                                c0350i14.getClass();
                                webSettings13.setTextZoom((int) jLongValue);
                                listQ13 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th13) {
                                if (th13 instanceof C0342a) {
                                    C0342a c0342a13 = th13;
                                    listQ13 = p100x3.f.q(new Object[]{c0342a13.f8730k, c0342a13.f8731l, c0342a13.f8732m});
                                } else {
                                    listQ13 = p100x3.f.q(new String[]{th13.getClass().getSimpleName(), th13.toString(), A2.j.l("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                                }
                            }
                            jVar.V(listQ13);
                            break;
                        case 13:
                            C0350i c0350i15 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj27 = ((List) obj).get(0);
                            i.c(obj27, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj27;
                            try {
                                c0350i15.getClass();
                                listQ14 = p092v3.d.h(webSettings14.getUserAgentString());
                                break;
                            } catch (Throwable th14) {
                                if (th14 instanceof C0342a) {
                                    C0342a c0342a14 = th14;
                                    listQ14 = p100x3.f.q(new Object[]{c0342a14.f8730k, c0342a14.f8731l, c0342a14.f8732m});
                                } else {
                                    listQ14 = p100x3.f.q(new String[]{th14.getClass().getSimpleName(), th14.toString(), A2.j.l("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                                }
                            }
                            jVar.V(listQ14);
                            break;
                        case 14:
                            C0350i c0350i16 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            i.c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            i.c(obj29, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC0358q enumC0358q = (EnumC0358q) obj29;
                            try {
                                c0350i16.getClass();
                                int iOrdinal = enumC0358q.ordinal();
                                if (iOrdinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (iOrdinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (iOrdinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                listQ15 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th15) {
                                if (th15 instanceof C0342a) {
                                    C0342a c0342a15 = th15;
                                    listQ15 = p100x3.f.q(new Object[]{c0342a15.f8730k, c0342a15.f8731l, c0342a15.f8732m});
                                } else {
                                    listQ15 = p100x3.f.q(new String[]{th15.getClass().getSimpleName(), th15.toString(), A2.j.l("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                                }
                            }
                            jVar.V(listQ15);
                            break;
                        case SentryLockReason.ANY /* 15 */:
                            C0350i c0350i17 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            i.c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj31).booleanValue();
                            try {
                                c0350i17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue12);
                                listQ16 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th16) {
                                if (th16 instanceof C0342a) {
                                    C0342a c0342a16 = th16;
                                    listQ16 = p100x3.f.q(new Object[]{c0342a16.f8730k, c0342a16.f8731l, c0342a16.f8732m});
                                } else {
                                    listQ16 = p100x3.f.q(new String[]{th16.getClass().getSimpleName(), th16.toString(), A2.j.l("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16))});
                                }
                            }
                            jVar.V(listQ16);
                            break;
                        default:
                            C0350i c0350i18 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj32 = list16.get(0);
                            i.c(obj32, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj32;
                            Object obj33 = list16.get(1);
                            i.c(obj33, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj33).booleanValue();
                            try {
                                c0350i18.getClass();
                                webSettings17.setSupportMultipleWindows(zBooleanValue13);
                                listQ17 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th17) {
                                if (th17 instanceof C0342a) {
                                    C0342a c0342a17 = th17;
                                    listQ17 = p100x3.f.q(new Object[]{c0342a17.f8730k, c0342a17.f8731l, c0342a17.f8732m});
                                } else {
                                    listQ17 = p100x3.f.q(new String[]{th17.getClass().getSimpleName(), th17.toString(), A2.j.l("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17))});
                                }
                            }
                            jVar.V(listQ17);
                            break;
                    }
                }
            });
        } else {
            bVar4.o(null);
        }
        B2.b bVar5 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setJavaScriptEnabled", fVar2, (L1.g) null);
        if (c0350i != null) {
            final int i7 = 1;
            bVar5.o(new h3.b() { // from class: u3.C
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    List listQ6;
                    List listQ7;
                    List listQ8;
                    List listQ9;
                    List listQ10;
                    List listQ11;
                    List listQ12;
                    List listQ13;
                    List listQ14;
                    List listQ15;
                    List listQ16;
                    List listQ17;
                    switch (i7) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            i.c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            i.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c0350i2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listQ = p092v3.d.h(null);
                                break;
                            } catch (Throwable th) {
                                if (th instanceof C0342a) {
                                    C0342a c0342a = th;
                                    listQ = p100x3.f.q(new Object[]{c0342a.f8730k, c0342a.f8731l, c0342a.f8732m});
                                } else {
                                    listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), A2.j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                                }
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            i.c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            Object obj5 = list2.get(1);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
                            try {
                                c0350i3.getClass();
                                webSettings2.setJavaScriptEnabled(zBooleanValue2);
                                listQ2 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th2) {
                                if (th2 instanceof C0342a) {
                                    C0342a c0342a2 = th2;
                                    listQ2 = p100x3.f.q(new Object[]{c0342a2.f8730k, c0342a2.f8731l, c0342a2.f8732m});
                                } else {
                                    listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), A2.j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                                }
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            i.c(obj6, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj6;
                            String str = (String) list3.get(1);
                            try {
                                c0350i4.getClass();
                                webSettings3.setUserAgentString(str);
                                listQ3 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th3) {
                                if (th3 instanceof C0342a) {
                                    C0342a c0342a3 = th3;
                                    listQ3 = p100x3.f.q(new Object[]{c0342a3.f8730k, c0342a3.f8731l, c0342a3.f8732m});
                                } else {
                                    listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), A2.j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                                }
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            C0350i c0350i5 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            i.c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            i.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0350i5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(zBooleanValue3);
                                listQ4 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th4) {
                                if (th4 instanceof C0342a) {
                                    C0342a c0342a4 = th4;
                                    listQ4 = p100x3.f.q(new Object[]{c0342a4.f8730k, c0342a4.f8731l, c0342a4.f8732m});
                                } else {
                                    listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), A2.j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                                }
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            C0350i c0350i6 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            i.c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            i.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0350i6.getClass();
                                webSettings5.setSupportZoom(zBooleanValue4);
                                listQ5 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th5) {
                                if (th5 instanceof C0342a) {
                                    C0342a c0342a5 = th5;
                                    listQ5 = p100x3.f.q(new Object[]{c0342a5.f8730k, c0342a5.f8731l, c0342a5.f8732m});
                                } else {
                                    listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), A2.j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                                }
                            }
                            jVar.V(listQ5);
                            break;
                        case j.STRING_FIELD_NUMBER /* 5 */:
                            C0350i c0350i7 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            i.c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            i.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0350i7.getClass();
                                webSettings6.setLoadWithOverviewMode(zBooleanValue5);
                                listQ6 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th6) {
                                if (th6 instanceof C0342a) {
                                    C0342a c0342a6 = th6;
                                    listQ6 = p100x3.f.q(new Object[]{c0342a6.f8730k, c0342a6.f8731l, c0342a6.f8732m});
                                } else {
                                    listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), A2.j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                                }
                            }
                            jVar.V(listQ6);
                            break;
                        case j.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0350i c0350i8 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            i.c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            i.c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c0350i8.getClass();
                                webSettings7.setUseWideViewPort(zBooleanValue6);
                                listQ7 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th7) {
                                if (th7 instanceof C0342a) {
                                    C0342a c0342a7 = th7;
                                    listQ7 = p100x3.f.q(new Object[]{c0342a7.f8730k, c0342a7.f8731l, c0342a7.f8732m});
                                } else {
                                    listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), A2.j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                                }
                            }
                            jVar.V(listQ7);
                            break;
                        case j.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0350i c0350i9 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            i.c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            i.c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c0350i9.getClass();
                                webSettings8.setDisplayZoomControls(zBooleanValue7);
                                listQ8 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th8) {
                                if (th8 instanceof C0342a) {
                                    C0342a c0342a8 = th8;
                                    listQ8 = p100x3.f.q(new Object[]{c0342a8.f8730k, c0342a8.f8731l, c0342a8.f8732m});
                                } else {
                                    listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), A2.j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                                }
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            C0350i c0350i10 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            i.c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            i.c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c0350i10.getClass();
                                webSettings9.setBuiltInZoomControls(zBooleanValue8);
                                listQ9 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th9) {
                                if (th9 instanceof C0342a) {
                                    C0342a c0342a9 = th9;
                                    listQ9 = p100x3.f.q(new Object[]{c0342a9.f8730k, c0342a9.f8731l, c0342a9.f8732m});
                                } else {
                                    listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), A2.j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                                }
                            }
                            jVar.V(listQ9);
                            break;
                        case 9:
                            C0350i c0350i11 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            i.c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            i.c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c0350i11.getClass();
                                webSettings10.setAllowFileAccess(zBooleanValue9);
                                listQ10 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th10) {
                                if (th10 instanceof C0342a) {
                                    C0342a c0342a10 = th10;
                                    listQ10 = p100x3.f.q(new Object[]{c0342a10.f8730k, c0342a10.f8731l, c0342a10.f8732m});
                                } else {
                                    listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), A2.j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                                }
                            }
                            jVar.V(listQ10);
                            break;
                        case 10:
                            C0350i c0350i12 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            i.c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            i.c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c0350i12.getClass();
                                webSettings11.setAllowContentAccess(zBooleanValue10);
                                listQ11 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th11) {
                                if (th11 instanceof C0342a) {
                                    C0342a c0342a11 = th11;
                                    listQ11 = p100x3.f.q(new Object[]{c0342a11.f8730k, c0342a11.f8731l, c0342a11.f8732m});
                                } else {
                                    listQ11 = p100x3.f.q(new String[]{th11.getClass().getSimpleName(), th11.toString(), A2.j.l("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                                }
                            }
                            jVar.V(listQ11);
                            break;
                        case 11:
                            C0350i c0350i13 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            i.c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            i.c(obj24, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj24).booleanValue();
                            try {
                                c0350i13.getClass();
                                webSettings12.setGeolocationEnabled(zBooleanValue11);
                                listQ12 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th12) {
                                if (th12 instanceof C0342a) {
                                    C0342a c0342a12 = th12;
                                    listQ12 = p100x3.f.q(new Object[]{c0342a12.f8730k, c0342a12.f8731l, c0342a12.f8732m});
                                } else {
                                    listQ12 = p100x3.f.q(new String[]{th12.getClass().getSimpleName(), th12.toString(), A2.j.l("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                                }
                            }
                            jVar.V(listQ12);
                            break;
                        case 12:
                            C0350i c0350i14 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj25 = list13.get(0);
                            i.c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            Object obj26 = list13.get(1);
                            i.c(obj26, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj26).longValue();
                            try {
                                c0350i14.getClass();
                                webSettings13.setTextZoom((int) jLongValue);
                                listQ13 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th13) {
                                if (th13 instanceof C0342a) {
                                    C0342a c0342a13 = th13;
                                    listQ13 = p100x3.f.q(new Object[]{c0342a13.f8730k, c0342a13.f8731l, c0342a13.f8732m});
                                } else {
                                    listQ13 = p100x3.f.q(new String[]{th13.getClass().getSimpleName(), th13.toString(), A2.j.l("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                                }
                            }
                            jVar.V(listQ13);
                            break;
                        case 13:
                            C0350i c0350i15 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj27 = ((List) obj).get(0);
                            i.c(obj27, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj27;
                            try {
                                c0350i15.getClass();
                                listQ14 = p092v3.d.h(webSettings14.getUserAgentString());
                                break;
                            } catch (Throwable th14) {
                                if (th14 instanceof C0342a) {
                                    C0342a c0342a14 = th14;
                                    listQ14 = p100x3.f.q(new Object[]{c0342a14.f8730k, c0342a14.f8731l, c0342a14.f8732m});
                                } else {
                                    listQ14 = p100x3.f.q(new String[]{th14.getClass().getSimpleName(), th14.toString(), A2.j.l("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                                }
                            }
                            jVar.V(listQ14);
                            break;
                        case 14:
                            C0350i c0350i16 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            i.c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            i.c(obj29, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC0358q enumC0358q = (EnumC0358q) obj29;
                            try {
                                c0350i16.getClass();
                                int iOrdinal = enumC0358q.ordinal();
                                if (iOrdinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (iOrdinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (iOrdinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                listQ15 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th15) {
                                if (th15 instanceof C0342a) {
                                    C0342a c0342a15 = th15;
                                    listQ15 = p100x3.f.q(new Object[]{c0342a15.f8730k, c0342a15.f8731l, c0342a15.f8732m});
                                } else {
                                    listQ15 = p100x3.f.q(new String[]{th15.getClass().getSimpleName(), th15.toString(), A2.j.l("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                                }
                            }
                            jVar.V(listQ15);
                            break;
                        case SentryLockReason.ANY /* 15 */:
                            C0350i c0350i17 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            i.c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj31).booleanValue();
                            try {
                                c0350i17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue12);
                                listQ16 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th16) {
                                if (th16 instanceof C0342a) {
                                    C0342a c0342a16 = th16;
                                    listQ16 = p100x3.f.q(new Object[]{c0342a16.f8730k, c0342a16.f8731l, c0342a16.f8732m});
                                } else {
                                    listQ16 = p100x3.f.q(new String[]{th16.getClass().getSimpleName(), th16.toString(), A2.j.l("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16))});
                                }
                            }
                            jVar.V(listQ16);
                            break;
                        default:
                            C0350i c0350i18 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj32 = list16.get(0);
                            i.c(obj32, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj32;
                            Object obj33 = list16.get(1);
                            i.c(obj33, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj33).booleanValue();
                            try {
                                c0350i18.getClass();
                                webSettings17.setSupportMultipleWindows(zBooleanValue13);
                                listQ17 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th17) {
                                if (th17 instanceof C0342a) {
                                    C0342a c0342a17 = th17;
                                    listQ17 = p100x3.f.q(new Object[]{c0342a17.f8730k, c0342a17.f8731l, c0342a17.f8732m});
                                } else {
                                    listQ17 = p100x3.f.q(new String[]{th17.getClass().getSimpleName(), th17.toString(), A2.j.l("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17))});
                                }
                            }
                            jVar.V(listQ17);
                            break;
                    }
                }
            });
        } else {
            bVar5.o(null);
        }
        B2.b bVar6 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setUserAgentString", fVar2, (L1.g) null);
        if (c0350i != null) {
            final int i8 = 2;
            bVar6.o(new h3.b() { // from class: u3.C
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    List listQ6;
                    List listQ7;
                    List listQ8;
                    List listQ9;
                    List listQ10;
                    List listQ11;
                    List listQ12;
                    List listQ13;
                    List listQ14;
                    List listQ15;
                    List listQ16;
                    List listQ17;
                    switch (i8) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            i.c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            i.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c0350i2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listQ = p092v3.d.h(null);
                                break;
                            } catch (Throwable th) {
                                if (th instanceof C0342a) {
                                    C0342a c0342a = th;
                                    listQ = p100x3.f.q(new Object[]{c0342a.f8730k, c0342a.f8731l, c0342a.f8732m});
                                } else {
                                    listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), A2.j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                                }
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            i.c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            Object obj5 = list2.get(1);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
                            try {
                                c0350i3.getClass();
                                webSettings2.setJavaScriptEnabled(zBooleanValue2);
                                listQ2 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th2) {
                                if (th2 instanceof C0342a) {
                                    C0342a c0342a2 = th2;
                                    listQ2 = p100x3.f.q(new Object[]{c0342a2.f8730k, c0342a2.f8731l, c0342a2.f8732m});
                                } else {
                                    listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), A2.j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                                }
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            i.c(obj6, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj6;
                            String str = (String) list3.get(1);
                            try {
                                c0350i4.getClass();
                                webSettings3.setUserAgentString(str);
                                listQ3 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th3) {
                                if (th3 instanceof C0342a) {
                                    C0342a c0342a3 = th3;
                                    listQ3 = p100x3.f.q(new Object[]{c0342a3.f8730k, c0342a3.f8731l, c0342a3.f8732m});
                                } else {
                                    listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), A2.j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                                }
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            C0350i c0350i5 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            i.c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            i.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0350i5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(zBooleanValue3);
                                listQ4 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th4) {
                                if (th4 instanceof C0342a) {
                                    C0342a c0342a4 = th4;
                                    listQ4 = p100x3.f.q(new Object[]{c0342a4.f8730k, c0342a4.f8731l, c0342a4.f8732m});
                                } else {
                                    listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), A2.j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                                }
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            C0350i c0350i6 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            i.c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            i.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0350i6.getClass();
                                webSettings5.setSupportZoom(zBooleanValue4);
                                listQ5 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th5) {
                                if (th5 instanceof C0342a) {
                                    C0342a c0342a5 = th5;
                                    listQ5 = p100x3.f.q(new Object[]{c0342a5.f8730k, c0342a5.f8731l, c0342a5.f8732m});
                                } else {
                                    listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), A2.j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                                }
                            }
                            jVar.V(listQ5);
                            break;
                        case j.STRING_FIELD_NUMBER /* 5 */:
                            C0350i c0350i7 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            i.c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            i.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0350i7.getClass();
                                webSettings6.setLoadWithOverviewMode(zBooleanValue5);
                                listQ6 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th6) {
                                if (th6 instanceof C0342a) {
                                    C0342a c0342a6 = th6;
                                    listQ6 = p100x3.f.q(new Object[]{c0342a6.f8730k, c0342a6.f8731l, c0342a6.f8732m});
                                } else {
                                    listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), A2.j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                                }
                            }
                            jVar.V(listQ6);
                            break;
                        case j.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0350i c0350i8 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            i.c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            i.c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c0350i8.getClass();
                                webSettings7.setUseWideViewPort(zBooleanValue6);
                                listQ7 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th7) {
                                if (th7 instanceof C0342a) {
                                    C0342a c0342a7 = th7;
                                    listQ7 = p100x3.f.q(new Object[]{c0342a7.f8730k, c0342a7.f8731l, c0342a7.f8732m});
                                } else {
                                    listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), A2.j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                                }
                            }
                            jVar.V(listQ7);
                            break;
                        case j.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0350i c0350i9 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            i.c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            i.c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c0350i9.getClass();
                                webSettings8.setDisplayZoomControls(zBooleanValue7);
                                listQ8 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th8) {
                                if (th8 instanceof C0342a) {
                                    C0342a c0342a8 = th8;
                                    listQ8 = p100x3.f.q(new Object[]{c0342a8.f8730k, c0342a8.f8731l, c0342a8.f8732m});
                                } else {
                                    listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), A2.j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                                }
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            C0350i c0350i10 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            i.c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            i.c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c0350i10.getClass();
                                webSettings9.setBuiltInZoomControls(zBooleanValue8);
                                listQ9 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th9) {
                                if (th9 instanceof C0342a) {
                                    C0342a c0342a9 = th9;
                                    listQ9 = p100x3.f.q(new Object[]{c0342a9.f8730k, c0342a9.f8731l, c0342a9.f8732m});
                                } else {
                                    listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), A2.j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                                }
                            }
                            jVar.V(listQ9);
                            break;
                        case 9:
                            C0350i c0350i11 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            i.c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            i.c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c0350i11.getClass();
                                webSettings10.setAllowFileAccess(zBooleanValue9);
                                listQ10 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th10) {
                                if (th10 instanceof C0342a) {
                                    C0342a c0342a10 = th10;
                                    listQ10 = p100x3.f.q(new Object[]{c0342a10.f8730k, c0342a10.f8731l, c0342a10.f8732m});
                                } else {
                                    listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), A2.j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                                }
                            }
                            jVar.V(listQ10);
                            break;
                        case 10:
                            C0350i c0350i12 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            i.c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            i.c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c0350i12.getClass();
                                webSettings11.setAllowContentAccess(zBooleanValue10);
                                listQ11 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th11) {
                                if (th11 instanceof C0342a) {
                                    C0342a c0342a11 = th11;
                                    listQ11 = p100x3.f.q(new Object[]{c0342a11.f8730k, c0342a11.f8731l, c0342a11.f8732m});
                                } else {
                                    listQ11 = p100x3.f.q(new String[]{th11.getClass().getSimpleName(), th11.toString(), A2.j.l("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                                }
                            }
                            jVar.V(listQ11);
                            break;
                        case 11:
                            C0350i c0350i13 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            i.c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            i.c(obj24, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj24).booleanValue();
                            try {
                                c0350i13.getClass();
                                webSettings12.setGeolocationEnabled(zBooleanValue11);
                                listQ12 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th12) {
                                if (th12 instanceof C0342a) {
                                    C0342a c0342a12 = th12;
                                    listQ12 = p100x3.f.q(new Object[]{c0342a12.f8730k, c0342a12.f8731l, c0342a12.f8732m});
                                } else {
                                    listQ12 = p100x3.f.q(new String[]{th12.getClass().getSimpleName(), th12.toString(), A2.j.l("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                                }
                            }
                            jVar.V(listQ12);
                            break;
                        case 12:
                            C0350i c0350i14 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj25 = list13.get(0);
                            i.c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            Object obj26 = list13.get(1);
                            i.c(obj26, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj26).longValue();
                            try {
                                c0350i14.getClass();
                                webSettings13.setTextZoom((int) jLongValue);
                                listQ13 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th13) {
                                if (th13 instanceof C0342a) {
                                    C0342a c0342a13 = th13;
                                    listQ13 = p100x3.f.q(new Object[]{c0342a13.f8730k, c0342a13.f8731l, c0342a13.f8732m});
                                } else {
                                    listQ13 = p100x3.f.q(new String[]{th13.getClass().getSimpleName(), th13.toString(), A2.j.l("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                                }
                            }
                            jVar.V(listQ13);
                            break;
                        case 13:
                            C0350i c0350i15 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj27 = ((List) obj).get(0);
                            i.c(obj27, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj27;
                            try {
                                c0350i15.getClass();
                                listQ14 = p092v3.d.h(webSettings14.getUserAgentString());
                                break;
                            } catch (Throwable th14) {
                                if (th14 instanceof C0342a) {
                                    C0342a c0342a14 = th14;
                                    listQ14 = p100x3.f.q(new Object[]{c0342a14.f8730k, c0342a14.f8731l, c0342a14.f8732m});
                                } else {
                                    listQ14 = p100x3.f.q(new String[]{th14.getClass().getSimpleName(), th14.toString(), A2.j.l("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                                }
                            }
                            jVar.V(listQ14);
                            break;
                        case 14:
                            C0350i c0350i16 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            i.c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            i.c(obj29, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC0358q enumC0358q = (EnumC0358q) obj29;
                            try {
                                c0350i16.getClass();
                                int iOrdinal = enumC0358q.ordinal();
                                if (iOrdinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (iOrdinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (iOrdinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                listQ15 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th15) {
                                if (th15 instanceof C0342a) {
                                    C0342a c0342a15 = th15;
                                    listQ15 = p100x3.f.q(new Object[]{c0342a15.f8730k, c0342a15.f8731l, c0342a15.f8732m});
                                } else {
                                    listQ15 = p100x3.f.q(new String[]{th15.getClass().getSimpleName(), th15.toString(), A2.j.l("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                                }
                            }
                            jVar.V(listQ15);
                            break;
                        case SentryLockReason.ANY /* 15 */:
                            C0350i c0350i17 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            i.c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj31).booleanValue();
                            try {
                                c0350i17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue12);
                                listQ16 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th16) {
                                if (th16 instanceof C0342a) {
                                    C0342a c0342a16 = th16;
                                    listQ16 = p100x3.f.q(new Object[]{c0342a16.f8730k, c0342a16.f8731l, c0342a16.f8732m});
                                } else {
                                    listQ16 = p100x3.f.q(new String[]{th16.getClass().getSimpleName(), th16.toString(), A2.j.l("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16))});
                                }
                            }
                            jVar.V(listQ16);
                            break;
                        default:
                            C0350i c0350i18 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj32 = list16.get(0);
                            i.c(obj32, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj32;
                            Object obj33 = list16.get(1);
                            i.c(obj33, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj33).booleanValue();
                            try {
                                c0350i18.getClass();
                                webSettings17.setSupportMultipleWindows(zBooleanValue13);
                                listQ17 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th17) {
                                if (th17 instanceof C0342a) {
                                    C0342a c0342a17 = th17;
                                    listQ17 = p100x3.f.q(new Object[]{c0342a17.f8730k, c0342a17.f8731l, c0342a17.f8732m});
                                } else {
                                    listQ17 = p100x3.f.q(new String[]{th17.getClass().getSimpleName(), th17.toString(), A2.j.l("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17))});
                                }
                            }
                            jVar.V(listQ17);
                            break;
                    }
                }
            });
        } else {
            bVar6.o(null);
        }
        B2.b bVar7 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setMediaPlaybackRequiresUserGesture", fVar2, (L1.g) null);
        if (c0350i != null) {
            final int i9 = 3;
            bVar7.o(new h3.b() { // from class: u3.C
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    List listQ6;
                    List listQ7;
                    List listQ8;
                    List listQ9;
                    List listQ10;
                    List listQ11;
                    List listQ12;
                    List listQ13;
                    List listQ14;
                    List listQ15;
                    List listQ16;
                    List listQ17;
                    switch (i9) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            i.c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            i.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c0350i2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listQ = p092v3.d.h(null);
                                break;
                            } catch (Throwable th) {
                                if (th instanceof C0342a) {
                                    C0342a c0342a = th;
                                    listQ = p100x3.f.q(new Object[]{c0342a.f8730k, c0342a.f8731l, c0342a.f8732m});
                                } else {
                                    listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), A2.j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                                }
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            i.c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            Object obj5 = list2.get(1);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
                            try {
                                c0350i3.getClass();
                                webSettings2.setJavaScriptEnabled(zBooleanValue2);
                                listQ2 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th2) {
                                if (th2 instanceof C0342a) {
                                    C0342a c0342a2 = th2;
                                    listQ2 = p100x3.f.q(new Object[]{c0342a2.f8730k, c0342a2.f8731l, c0342a2.f8732m});
                                } else {
                                    listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), A2.j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                                }
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            i.c(obj6, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj6;
                            String str = (String) list3.get(1);
                            try {
                                c0350i4.getClass();
                                webSettings3.setUserAgentString(str);
                                listQ3 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th3) {
                                if (th3 instanceof C0342a) {
                                    C0342a c0342a3 = th3;
                                    listQ3 = p100x3.f.q(new Object[]{c0342a3.f8730k, c0342a3.f8731l, c0342a3.f8732m});
                                } else {
                                    listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), A2.j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                                }
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            C0350i c0350i5 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            i.c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            i.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0350i5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(zBooleanValue3);
                                listQ4 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th4) {
                                if (th4 instanceof C0342a) {
                                    C0342a c0342a4 = th4;
                                    listQ4 = p100x3.f.q(new Object[]{c0342a4.f8730k, c0342a4.f8731l, c0342a4.f8732m});
                                } else {
                                    listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), A2.j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                                }
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            C0350i c0350i6 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            i.c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            i.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0350i6.getClass();
                                webSettings5.setSupportZoom(zBooleanValue4);
                                listQ5 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th5) {
                                if (th5 instanceof C0342a) {
                                    C0342a c0342a5 = th5;
                                    listQ5 = p100x3.f.q(new Object[]{c0342a5.f8730k, c0342a5.f8731l, c0342a5.f8732m});
                                } else {
                                    listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), A2.j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                                }
                            }
                            jVar.V(listQ5);
                            break;
                        case j.STRING_FIELD_NUMBER /* 5 */:
                            C0350i c0350i7 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            i.c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            i.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0350i7.getClass();
                                webSettings6.setLoadWithOverviewMode(zBooleanValue5);
                                listQ6 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th6) {
                                if (th6 instanceof C0342a) {
                                    C0342a c0342a6 = th6;
                                    listQ6 = p100x3.f.q(new Object[]{c0342a6.f8730k, c0342a6.f8731l, c0342a6.f8732m});
                                } else {
                                    listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), A2.j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                                }
                            }
                            jVar.V(listQ6);
                            break;
                        case j.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0350i c0350i8 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            i.c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            i.c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c0350i8.getClass();
                                webSettings7.setUseWideViewPort(zBooleanValue6);
                                listQ7 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th7) {
                                if (th7 instanceof C0342a) {
                                    C0342a c0342a7 = th7;
                                    listQ7 = p100x3.f.q(new Object[]{c0342a7.f8730k, c0342a7.f8731l, c0342a7.f8732m});
                                } else {
                                    listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), A2.j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                                }
                            }
                            jVar.V(listQ7);
                            break;
                        case j.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0350i c0350i9 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            i.c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            i.c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c0350i9.getClass();
                                webSettings8.setDisplayZoomControls(zBooleanValue7);
                                listQ8 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th8) {
                                if (th8 instanceof C0342a) {
                                    C0342a c0342a8 = th8;
                                    listQ8 = p100x3.f.q(new Object[]{c0342a8.f8730k, c0342a8.f8731l, c0342a8.f8732m});
                                } else {
                                    listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), A2.j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                                }
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            C0350i c0350i10 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            i.c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            i.c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c0350i10.getClass();
                                webSettings9.setBuiltInZoomControls(zBooleanValue8);
                                listQ9 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th9) {
                                if (th9 instanceof C0342a) {
                                    C0342a c0342a9 = th9;
                                    listQ9 = p100x3.f.q(new Object[]{c0342a9.f8730k, c0342a9.f8731l, c0342a9.f8732m});
                                } else {
                                    listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), A2.j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                                }
                            }
                            jVar.V(listQ9);
                            break;
                        case 9:
                            C0350i c0350i11 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            i.c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            i.c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c0350i11.getClass();
                                webSettings10.setAllowFileAccess(zBooleanValue9);
                                listQ10 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th10) {
                                if (th10 instanceof C0342a) {
                                    C0342a c0342a10 = th10;
                                    listQ10 = p100x3.f.q(new Object[]{c0342a10.f8730k, c0342a10.f8731l, c0342a10.f8732m});
                                } else {
                                    listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), A2.j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                                }
                            }
                            jVar.V(listQ10);
                            break;
                        case 10:
                            C0350i c0350i12 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            i.c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            i.c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c0350i12.getClass();
                                webSettings11.setAllowContentAccess(zBooleanValue10);
                                listQ11 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th11) {
                                if (th11 instanceof C0342a) {
                                    C0342a c0342a11 = th11;
                                    listQ11 = p100x3.f.q(new Object[]{c0342a11.f8730k, c0342a11.f8731l, c0342a11.f8732m});
                                } else {
                                    listQ11 = p100x3.f.q(new String[]{th11.getClass().getSimpleName(), th11.toString(), A2.j.l("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                                }
                            }
                            jVar.V(listQ11);
                            break;
                        case 11:
                            C0350i c0350i13 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            i.c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            i.c(obj24, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj24).booleanValue();
                            try {
                                c0350i13.getClass();
                                webSettings12.setGeolocationEnabled(zBooleanValue11);
                                listQ12 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th12) {
                                if (th12 instanceof C0342a) {
                                    C0342a c0342a12 = th12;
                                    listQ12 = p100x3.f.q(new Object[]{c0342a12.f8730k, c0342a12.f8731l, c0342a12.f8732m});
                                } else {
                                    listQ12 = p100x3.f.q(new String[]{th12.getClass().getSimpleName(), th12.toString(), A2.j.l("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                                }
                            }
                            jVar.V(listQ12);
                            break;
                        case 12:
                            C0350i c0350i14 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj25 = list13.get(0);
                            i.c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            Object obj26 = list13.get(1);
                            i.c(obj26, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj26).longValue();
                            try {
                                c0350i14.getClass();
                                webSettings13.setTextZoom((int) jLongValue);
                                listQ13 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th13) {
                                if (th13 instanceof C0342a) {
                                    C0342a c0342a13 = th13;
                                    listQ13 = p100x3.f.q(new Object[]{c0342a13.f8730k, c0342a13.f8731l, c0342a13.f8732m});
                                } else {
                                    listQ13 = p100x3.f.q(new String[]{th13.getClass().getSimpleName(), th13.toString(), A2.j.l("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                                }
                            }
                            jVar.V(listQ13);
                            break;
                        case 13:
                            C0350i c0350i15 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj27 = ((List) obj).get(0);
                            i.c(obj27, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj27;
                            try {
                                c0350i15.getClass();
                                listQ14 = p092v3.d.h(webSettings14.getUserAgentString());
                                break;
                            } catch (Throwable th14) {
                                if (th14 instanceof C0342a) {
                                    C0342a c0342a14 = th14;
                                    listQ14 = p100x3.f.q(new Object[]{c0342a14.f8730k, c0342a14.f8731l, c0342a14.f8732m});
                                } else {
                                    listQ14 = p100x3.f.q(new String[]{th14.getClass().getSimpleName(), th14.toString(), A2.j.l("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                                }
                            }
                            jVar.V(listQ14);
                            break;
                        case 14:
                            C0350i c0350i16 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            i.c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            i.c(obj29, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC0358q enumC0358q = (EnumC0358q) obj29;
                            try {
                                c0350i16.getClass();
                                int iOrdinal = enumC0358q.ordinal();
                                if (iOrdinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (iOrdinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (iOrdinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                listQ15 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th15) {
                                if (th15 instanceof C0342a) {
                                    C0342a c0342a15 = th15;
                                    listQ15 = p100x3.f.q(new Object[]{c0342a15.f8730k, c0342a15.f8731l, c0342a15.f8732m});
                                } else {
                                    listQ15 = p100x3.f.q(new String[]{th15.getClass().getSimpleName(), th15.toString(), A2.j.l("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                                }
                            }
                            jVar.V(listQ15);
                            break;
                        case SentryLockReason.ANY /* 15 */:
                            C0350i c0350i17 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            i.c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj31).booleanValue();
                            try {
                                c0350i17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue12);
                                listQ16 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th16) {
                                if (th16 instanceof C0342a) {
                                    C0342a c0342a16 = th16;
                                    listQ16 = p100x3.f.q(new Object[]{c0342a16.f8730k, c0342a16.f8731l, c0342a16.f8732m});
                                } else {
                                    listQ16 = p100x3.f.q(new String[]{th16.getClass().getSimpleName(), th16.toString(), A2.j.l("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16))});
                                }
                            }
                            jVar.V(listQ16);
                            break;
                        default:
                            C0350i c0350i18 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj32 = list16.get(0);
                            i.c(obj32, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj32;
                            Object obj33 = list16.get(1);
                            i.c(obj33, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj33).booleanValue();
                            try {
                                c0350i18.getClass();
                                webSettings17.setSupportMultipleWindows(zBooleanValue13);
                                listQ17 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th17) {
                                if (th17 instanceof C0342a) {
                                    C0342a c0342a17 = th17;
                                    listQ17 = p100x3.f.q(new Object[]{c0342a17.f8730k, c0342a17.f8731l, c0342a17.f8732m});
                                } else {
                                    listQ17 = p100x3.f.q(new String[]{th17.getClass().getSimpleName(), th17.toString(), A2.j.l("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17))});
                                }
                            }
                            jVar.V(listQ17);
                            break;
                    }
                }
            });
        } else {
            bVar7.o(null);
        }
        B2.b bVar8 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setSupportZoom", fVar2, (L1.g) null);
        if (c0350i != null) {
            final int i10 = 4;
            bVar8.o(new h3.b() { // from class: u3.C
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    List listQ6;
                    List listQ7;
                    List listQ8;
                    List listQ9;
                    List listQ10;
                    List listQ11;
                    List listQ12;
                    List listQ13;
                    List listQ14;
                    List listQ15;
                    List listQ16;
                    List listQ17;
                    switch (i10) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            i.c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            i.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c0350i2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listQ = p092v3.d.h(null);
                                break;
                            } catch (Throwable th) {
                                if (th instanceof C0342a) {
                                    C0342a c0342a = th;
                                    listQ = p100x3.f.q(new Object[]{c0342a.f8730k, c0342a.f8731l, c0342a.f8732m});
                                } else {
                                    listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), A2.j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                                }
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            i.c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            Object obj5 = list2.get(1);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
                            try {
                                c0350i3.getClass();
                                webSettings2.setJavaScriptEnabled(zBooleanValue2);
                                listQ2 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th2) {
                                if (th2 instanceof C0342a) {
                                    C0342a c0342a2 = th2;
                                    listQ2 = p100x3.f.q(new Object[]{c0342a2.f8730k, c0342a2.f8731l, c0342a2.f8732m});
                                } else {
                                    listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), A2.j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                                }
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            i.c(obj6, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj6;
                            String str = (String) list3.get(1);
                            try {
                                c0350i4.getClass();
                                webSettings3.setUserAgentString(str);
                                listQ3 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th3) {
                                if (th3 instanceof C0342a) {
                                    C0342a c0342a3 = th3;
                                    listQ3 = p100x3.f.q(new Object[]{c0342a3.f8730k, c0342a3.f8731l, c0342a3.f8732m});
                                } else {
                                    listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), A2.j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                                }
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            C0350i c0350i5 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            i.c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            i.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0350i5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(zBooleanValue3);
                                listQ4 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th4) {
                                if (th4 instanceof C0342a) {
                                    C0342a c0342a4 = th4;
                                    listQ4 = p100x3.f.q(new Object[]{c0342a4.f8730k, c0342a4.f8731l, c0342a4.f8732m});
                                } else {
                                    listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), A2.j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                                }
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            C0350i c0350i6 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            i.c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            i.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0350i6.getClass();
                                webSettings5.setSupportZoom(zBooleanValue4);
                                listQ5 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th5) {
                                if (th5 instanceof C0342a) {
                                    C0342a c0342a5 = th5;
                                    listQ5 = p100x3.f.q(new Object[]{c0342a5.f8730k, c0342a5.f8731l, c0342a5.f8732m});
                                } else {
                                    listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), A2.j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                                }
                            }
                            jVar.V(listQ5);
                            break;
                        case j.STRING_FIELD_NUMBER /* 5 */:
                            C0350i c0350i7 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            i.c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            i.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0350i7.getClass();
                                webSettings6.setLoadWithOverviewMode(zBooleanValue5);
                                listQ6 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th6) {
                                if (th6 instanceof C0342a) {
                                    C0342a c0342a6 = th6;
                                    listQ6 = p100x3.f.q(new Object[]{c0342a6.f8730k, c0342a6.f8731l, c0342a6.f8732m});
                                } else {
                                    listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), A2.j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                                }
                            }
                            jVar.V(listQ6);
                            break;
                        case j.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0350i c0350i8 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            i.c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            i.c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c0350i8.getClass();
                                webSettings7.setUseWideViewPort(zBooleanValue6);
                                listQ7 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th7) {
                                if (th7 instanceof C0342a) {
                                    C0342a c0342a7 = th7;
                                    listQ7 = p100x3.f.q(new Object[]{c0342a7.f8730k, c0342a7.f8731l, c0342a7.f8732m});
                                } else {
                                    listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), A2.j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                                }
                            }
                            jVar.V(listQ7);
                            break;
                        case j.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0350i c0350i9 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            i.c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            i.c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c0350i9.getClass();
                                webSettings8.setDisplayZoomControls(zBooleanValue7);
                                listQ8 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th8) {
                                if (th8 instanceof C0342a) {
                                    C0342a c0342a8 = th8;
                                    listQ8 = p100x3.f.q(new Object[]{c0342a8.f8730k, c0342a8.f8731l, c0342a8.f8732m});
                                } else {
                                    listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), A2.j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                                }
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            C0350i c0350i10 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            i.c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            i.c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c0350i10.getClass();
                                webSettings9.setBuiltInZoomControls(zBooleanValue8);
                                listQ9 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th9) {
                                if (th9 instanceof C0342a) {
                                    C0342a c0342a9 = th9;
                                    listQ9 = p100x3.f.q(new Object[]{c0342a9.f8730k, c0342a9.f8731l, c0342a9.f8732m});
                                } else {
                                    listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), A2.j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                                }
                            }
                            jVar.V(listQ9);
                            break;
                        case 9:
                            C0350i c0350i11 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            i.c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            i.c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c0350i11.getClass();
                                webSettings10.setAllowFileAccess(zBooleanValue9);
                                listQ10 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th10) {
                                if (th10 instanceof C0342a) {
                                    C0342a c0342a10 = th10;
                                    listQ10 = p100x3.f.q(new Object[]{c0342a10.f8730k, c0342a10.f8731l, c0342a10.f8732m});
                                } else {
                                    listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), A2.j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                                }
                            }
                            jVar.V(listQ10);
                            break;
                        case 10:
                            C0350i c0350i12 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            i.c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            i.c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c0350i12.getClass();
                                webSettings11.setAllowContentAccess(zBooleanValue10);
                                listQ11 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th11) {
                                if (th11 instanceof C0342a) {
                                    C0342a c0342a11 = th11;
                                    listQ11 = p100x3.f.q(new Object[]{c0342a11.f8730k, c0342a11.f8731l, c0342a11.f8732m});
                                } else {
                                    listQ11 = p100x3.f.q(new String[]{th11.getClass().getSimpleName(), th11.toString(), A2.j.l("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                                }
                            }
                            jVar.V(listQ11);
                            break;
                        case 11:
                            C0350i c0350i13 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            i.c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            i.c(obj24, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj24).booleanValue();
                            try {
                                c0350i13.getClass();
                                webSettings12.setGeolocationEnabled(zBooleanValue11);
                                listQ12 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th12) {
                                if (th12 instanceof C0342a) {
                                    C0342a c0342a12 = th12;
                                    listQ12 = p100x3.f.q(new Object[]{c0342a12.f8730k, c0342a12.f8731l, c0342a12.f8732m});
                                } else {
                                    listQ12 = p100x3.f.q(new String[]{th12.getClass().getSimpleName(), th12.toString(), A2.j.l("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                                }
                            }
                            jVar.V(listQ12);
                            break;
                        case 12:
                            C0350i c0350i14 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj25 = list13.get(0);
                            i.c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            Object obj26 = list13.get(1);
                            i.c(obj26, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj26).longValue();
                            try {
                                c0350i14.getClass();
                                webSettings13.setTextZoom((int) jLongValue);
                                listQ13 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th13) {
                                if (th13 instanceof C0342a) {
                                    C0342a c0342a13 = th13;
                                    listQ13 = p100x3.f.q(new Object[]{c0342a13.f8730k, c0342a13.f8731l, c0342a13.f8732m});
                                } else {
                                    listQ13 = p100x3.f.q(new String[]{th13.getClass().getSimpleName(), th13.toString(), A2.j.l("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                                }
                            }
                            jVar.V(listQ13);
                            break;
                        case 13:
                            C0350i c0350i15 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj27 = ((List) obj).get(0);
                            i.c(obj27, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj27;
                            try {
                                c0350i15.getClass();
                                listQ14 = p092v3.d.h(webSettings14.getUserAgentString());
                                break;
                            } catch (Throwable th14) {
                                if (th14 instanceof C0342a) {
                                    C0342a c0342a14 = th14;
                                    listQ14 = p100x3.f.q(new Object[]{c0342a14.f8730k, c0342a14.f8731l, c0342a14.f8732m});
                                } else {
                                    listQ14 = p100x3.f.q(new String[]{th14.getClass().getSimpleName(), th14.toString(), A2.j.l("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                                }
                            }
                            jVar.V(listQ14);
                            break;
                        case 14:
                            C0350i c0350i16 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            i.c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            i.c(obj29, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC0358q enumC0358q = (EnumC0358q) obj29;
                            try {
                                c0350i16.getClass();
                                int iOrdinal = enumC0358q.ordinal();
                                if (iOrdinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (iOrdinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (iOrdinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                listQ15 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th15) {
                                if (th15 instanceof C0342a) {
                                    C0342a c0342a15 = th15;
                                    listQ15 = p100x3.f.q(new Object[]{c0342a15.f8730k, c0342a15.f8731l, c0342a15.f8732m});
                                } else {
                                    listQ15 = p100x3.f.q(new String[]{th15.getClass().getSimpleName(), th15.toString(), A2.j.l("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                                }
                            }
                            jVar.V(listQ15);
                            break;
                        case SentryLockReason.ANY /* 15 */:
                            C0350i c0350i17 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            i.c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj31).booleanValue();
                            try {
                                c0350i17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue12);
                                listQ16 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th16) {
                                if (th16 instanceof C0342a) {
                                    C0342a c0342a16 = th16;
                                    listQ16 = p100x3.f.q(new Object[]{c0342a16.f8730k, c0342a16.f8731l, c0342a16.f8732m});
                                } else {
                                    listQ16 = p100x3.f.q(new String[]{th16.getClass().getSimpleName(), th16.toString(), A2.j.l("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16))});
                                }
                            }
                            jVar.V(listQ16);
                            break;
                        default:
                            C0350i c0350i18 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj32 = list16.get(0);
                            i.c(obj32, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj32;
                            Object obj33 = list16.get(1);
                            i.c(obj33, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj33).booleanValue();
                            try {
                                c0350i18.getClass();
                                webSettings17.setSupportMultipleWindows(zBooleanValue13);
                                listQ17 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th17) {
                                if (th17 instanceof C0342a) {
                                    C0342a c0342a17 = th17;
                                    listQ17 = p100x3.f.q(new Object[]{c0342a17.f8730k, c0342a17.f8731l, c0342a17.f8732m});
                                } else {
                                    listQ17 = p100x3.f.q(new String[]{th17.getClass().getSimpleName(), th17.toString(), A2.j.l("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17))});
                                }
                            }
                            jVar.V(listQ17);
                            break;
                    }
                }
            });
        } else {
            bVar8.o(null);
        }
        B2.b bVar9 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setLoadWithOverviewMode", fVar2, (L1.g) null);
        if (c0350i != null) {
            final int i11 = 5;
            bVar9.o(new h3.b() { // from class: u3.C
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    List listQ6;
                    List listQ7;
                    List listQ8;
                    List listQ9;
                    List listQ10;
                    List listQ11;
                    List listQ12;
                    List listQ13;
                    List listQ14;
                    List listQ15;
                    List listQ16;
                    List listQ17;
                    switch (i11) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            i.c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            i.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c0350i2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listQ = p092v3.d.h(null);
                                break;
                            } catch (Throwable th) {
                                if (th instanceof C0342a) {
                                    C0342a c0342a = th;
                                    listQ = p100x3.f.q(new Object[]{c0342a.f8730k, c0342a.f8731l, c0342a.f8732m});
                                } else {
                                    listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), A2.j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                                }
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            i.c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            Object obj5 = list2.get(1);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
                            try {
                                c0350i3.getClass();
                                webSettings2.setJavaScriptEnabled(zBooleanValue2);
                                listQ2 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th2) {
                                if (th2 instanceof C0342a) {
                                    C0342a c0342a2 = th2;
                                    listQ2 = p100x3.f.q(new Object[]{c0342a2.f8730k, c0342a2.f8731l, c0342a2.f8732m});
                                } else {
                                    listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), A2.j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                                }
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            i.c(obj6, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj6;
                            String str = (String) list3.get(1);
                            try {
                                c0350i4.getClass();
                                webSettings3.setUserAgentString(str);
                                listQ3 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th3) {
                                if (th3 instanceof C0342a) {
                                    C0342a c0342a3 = th3;
                                    listQ3 = p100x3.f.q(new Object[]{c0342a3.f8730k, c0342a3.f8731l, c0342a3.f8732m});
                                } else {
                                    listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), A2.j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                                }
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            C0350i c0350i5 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            i.c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            i.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0350i5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(zBooleanValue3);
                                listQ4 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th4) {
                                if (th4 instanceof C0342a) {
                                    C0342a c0342a4 = th4;
                                    listQ4 = p100x3.f.q(new Object[]{c0342a4.f8730k, c0342a4.f8731l, c0342a4.f8732m});
                                } else {
                                    listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), A2.j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                                }
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            C0350i c0350i6 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            i.c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            i.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0350i6.getClass();
                                webSettings5.setSupportZoom(zBooleanValue4);
                                listQ5 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th5) {
                                if (th5 instanceof C0342a) {
                                    C0342a c0342a5 = th5;
                                    listQ5 = p100x3.f.q(new Object[]{c0342a5.f8730k, c0342a5.f8731l, c0342a5.f8732m});
                                } else {
                                    listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), A2.j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                                }
                            }
                            jVar.V(listQ5);
                            break;
                        case j.STRING_FIELD_NUMBER /* 5 */:
                            C0350i c0350i7 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            i.c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            i.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0350i7.getClass();
                                webSettings6.setLoadWithOverviewMode(zBooleanValue5);
                                listQ6 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th6) {
                                if (th6 instanceof C0342a) {
                                    C0342a c0342a6 = th6;
                                    listQ6 = p100x3.f.q(new Object[]{c0342a6.f8730k, c0342a6.f8731l, c0342a6.f8732m});
                                } else {
                                    listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), A2.j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                                }
                            }
                            jVar.V(listQ6);
                            break;
                        case j.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0350i c0350i8 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            i.c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            i.c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c0350i8.getClass();
                                webSettings7.setUseWideViewPort(zBooleanValue6);
                                listQ7 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th7) {
                                if (th7 instanceof C0342a) {
                                    C0342a c0342a7 = th7;
                                    listQ7 = p100x3.f.q(new Object[]{c0342a7.f8730k, c0342a7.f8731l, c0342a7.f8732m});
                                } else {
                                    listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), A2.j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                                }
                            }
                            jVar.V(listQ7);
                            break;
                        case j.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0350i c0350i9 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            i.c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            i.c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c0350i9.getClass();
                                webSettings8.setDisplayZoomControls(zBooleanValue7);
                                listQ8 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th8) {
                                if (th8 instanceof C0342a) {
                                    C0342a c0342a8 = th8;
                                    listQ8 = p100x3.f.q(new Object[]{c0342a8.f8730k, c0342a8.f8731l, c0342a8.f8732m});
                                } else {
                                    listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), A2.j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                                }
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            C0350i c0350i10 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            i.c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            i.c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c0350i10.getClass();
                                webSettings9.setBuiltInZoomControls(zBooleanValue8);
                                listQ9 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th9) {
                                if (th9 instanceof C0342a) {
                                    C0342a c0342a9 = th9;
                                    listQ9 = p100x3.f.q(new Object[]{c0342a9.f8730k, c0342a9.f8731l, c0342a9.f8732m});
                                } else {
                                    listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), A2.j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                                }
                            }
                            jVar.V(listQ9);
                            break;
                        case 9:
                            C0350i c0350i11 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            i.c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            i.c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c0350i11.getClass();
                                webSettings10.setAllowFileAccess(zBooleanValue9);
                                listQ10 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th10) {
                                if (th10 instanceof C0342a) {
                                    C0342a c0342a10 = th10;
                                    listQ10 = p100x3.f.q(new Object[]{c0342a10.f8730k, c0342a10.f8731l, c0342a10.f8732m});
                                } else {
                                    listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), A2.j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                                }
                            }
                            jVar.V(listQ10);
                            break;
                        case 10:
                            C0350i c0350i12 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            i.c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            i.c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c0350i12.getClass();
                                webSettings11.setAllowContentAccess(zBooleanValue10);
                                listQ11 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th11) {
                                if (th11 instanceof C0342a) {
                                    C0342a c0342a11 = th11;
                                    listQ11 = p100x3.f.q(new Object[]{c0342a11.f8730k, c0342a11.f8731l, c0342a11.f8732m});
                                } else {
                                    listQ11 = p100x3.f.q(new String[]{th11.getClass().getSimpleName(), th11.toString(), A2.j.l("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                                }
                            }
                            jVar.V(listQ11);
                            break;
                        case 11:
                            C0350i c0350i13 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            i.c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            i.c(obj24, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj24).booleanValue();
                            try {
                                c0350i13.getClass();
                                webSettings12.setGeolocationEnabled(zBooleanValue11);
                                listQ12 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th12) {
                                if (th12 instanceof C0342a) {
                                    C0342a c0342a12 = th12;
                                    listQ12 = p100x3.f.q(new Object[]{c0342a12.f8730k, c0342a12.f8731l, c0342a12.f8732m});
                                } else {
                                    listQ12 = p100x3.f.q(new String[]{th12.getClass().getSimpleName(), th12.toString(), A2.j.l("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                                }
                            }
                            jVar.V(listQ12);
                            break;
                        case 12:
                            C0350i c0350i14 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj25 = list13.get(0);
                            i.c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            Object obj26 = list13.get(1);
                            i.c(obj26, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj26).longValue();
                            try {
                                c0350i14.getClass();
                                webSettings13.setTextZoom((int) jLongValue);
                                listQ13 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th13) {
                                if (th13 instanceof C0342a) {
                                    C0342a c0342a13 = th13;
                                    listQ13 = p100x3.f.q(new Object[]{c0342a13.f8730k, c0342a13.f8731l, c0342a13.f8732m});
                                } else {
                                    listQ13 = p100x3.f.q(new String[]{th13.getClass().getSimpleName(), th13.toString(), A2.j.l("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                                }
                            }
                            jVar.V(listQ13);
                            break;
                        case 13:
                            C0350i c0350i15 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj27 = ((List) obj).get(0);
                            i.c(obj27, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj27;
                            try {
                                c0350i15.getClass();
                                listQ14 = p092v3.d.h(webSettings14.getUserAgentString());
                                break;
                            } catch (Throwable th14) {
                                if (th14 instanceof C0342a) {
                                    C0342a c0342a14 = th14;
                                    listQ14 = p100x3.f.q(new Object[]{c0342a14.f8730k, c0342a14.f8731l, c0342a14.f8732m});
                                } else {
                                    listQ14 = p100x3.f.q(new String[]{th14.getClass().getSimpleName(), th14.toString(), A2.j.l("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                                }
                            }
                            jVar.V(listQ14);
                            break;
                        case 14:
                            C0350i c0350i16 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            i.c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            i.c(obj29, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC0358q enumC0358q = (EnumC0358q) obj29;
                            try {
                                c0350i16.getClass();
                                int iOrdinal = enumC0358q.ordinal();
                                if (iOrdinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (iOrdinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (iOrdinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                listQ15 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th15) {
                                if (th15 instanceof C0342a) {
                                    C0342a c0342a15 = th15;
                                    listQ15 = p100x3.f.q(new Object[]{c0342a15.f8730k, c0342a15.f8731l, c0342a15.f8732m});
                                } else {
                                    listQ15 = p100x3.f.q(new String[]{th15.getClass().getSimpleName(), th15.toString(), A2.j.l("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                                }
                            }
                            jVar.V(listQ15);
                            break;
                        case SentryLockReason.ANY /* 15 */:
                            C0350i c0350i17 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            i.c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj31).booleanValue();
                            try {
                                c0350i17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue12);
                                listQ16 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th16) {
                                if (th16 instanceof C0342a) {
                                    C0342a c0342a16 = th16;
                                    listQ16 = p100x3.f.q(new Object[]{c0342a16.f8730k, c0342a16.f8731l, c0342a16.f8732m});
                                } else {
                                    listQ16 = p100x3.f.q(new String[]{th16.getClass().getSimpleName(), th16.toString(), A2.j.l("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16))});
                                }
                            }
                            jVar.V(listQ16);
                            break;
                        default:
                            C0350i c0350i18 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj32 = list16.get(0);
                            i.c(obj32, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj32;
                            Object obj33 = list16.get(1);
                            i.c(obj33, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj33).booleanValue();
                            try {
                                c0350i18.getClass();
                                webSettings17.setSupportMultipleWindows(zBooleanValue13);
                                listQ17 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th17) {
                                if (th17 instanceof C0342a) {
                                    C0342a c0342a17 = th17;
                                    listQ17 = p100x3.f.q(new Object[]{c0342a17.f8730k, c0342a17.f8731l, c0342a17.f8732m});
                                } else {
                                    listQ17 = p100x3.f.q(new String[]{th17.getClass().getSimpleName(), th17.toString(), A2.j.l("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17))});
                                }
                            }
                            jVar.V(listQ17);
                            break;
                    }
                }
            });
        } else {
            bVar9.o(null);
        }
        B2.b bVar10 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setUseWideViewPort", fVar2, (L1.g) null);
        if (c0350i != null) {
            final int i12 = 6;
            bVar10.o(new h3.b() { // from class: u3.C
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    List listQ6;
                    List listQ7;
                    List listQ8;
                    List listQ9;
                    List listQ10;
                    List listQ11;
                    List listQ12;
                    List listQ13;
                    List listQ14;
                    List listQ15;
                    List listQ16;
                    List listQ17;
                    switch (i12) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            i.c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            i.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c0350i2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listQ = p092v3.d.h(null);
                                break;
                            } catch (Throwable th) {
                                if (th instanceof C0342a) {
                                    C0342a c0342a = th;
                                    listQ = p100x3.f.q(new Object[]{c0342a.f8730k, c0342a.f8731l, c0342a.f8732m});
                                } else {
                                    listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), A2.j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                                }
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            i.c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            Object obj5 = list2.get(1);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
                            try {
                                c0350i3.getClass();
                                webSettings2.setJavaScriptEnabled(zBooleanValue2);
                                listQ2 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th2) {
                                if (th2 instanceof C0342a) {
                                    C0342a c0342a2 = th2;
                                    listQ2 = p100x3.f.q(new Object[]{c0342a2.f8730k, c0342a2.f8731l, c0342a2.f8732m});
                                } else {
                                    listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), A2.j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                                }
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            i.c(obj6, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj6;
                            String str = (String) list3.get(1);
                            try {
                                c0350i4.getClass();
                                webSettings3.setUserAgentString(str);
                                listQ3 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th3) {
                                if (th3 instanceof C0342a) {
                                    C0342a c0342a3 = th3;
                                    listQ3 = p100x3.f.q(new Object[]{c0342a3.f8730k, c0342a3.f8731l, c0342a3.f8732m});
                                } else {
                                    listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), A2.j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                                }
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            C0350i c0350i5 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            i.c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            i.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0350i5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(zBooleanValue3);
                                listQ4 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th4) {
                                if (th4 instanceof C0342a) {
                                    C0342a c0342a4 = th4;
                                    listQ4 = p100x3.f.q(new Object[]{c0342a4.f8730k, c0342a4.f8731l, c0342a4.f8732m});
                                } else {
                                    listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), A2.j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                                }
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            C0350i c0350i6 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            i.c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            i.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0350i6.getClass();
                                webSettings5.setSupportZoom(zBooleanValue4);
                                listQ5 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th5) {
                                if (th5 instanceof C0342a) {
                                    C0342a c0342a5 = th5;
                                    listQ5 = p100x3.f.q(new Object[]{c0342a5.f8730k, c0342a5.f8731l, c0342a5.f8732m});
                                } else {
                                    listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), A2.j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                                }
                            }
                            jVar.V(listQ5);
                            break;
                        case j.STRING_FIELD_NUMBER /* 5 */:
                            C0350i c0350i7 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            i.c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            i.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0350i7.getClass();
                                webSettings6.setLoadWithOverviewMode(zBooleanValue5);
                                listQ6 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th6) {
                                if (th6 instanceof C0342a) {
                                    C0342a c0342a6 = th6;
                                    listQ6 = p100x3.f.q(new Object[]{c0342a6.f8730k, c0342a6.f8731l, c0342a6.f8732m});
                                } else {
                                    listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), A2.j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                                }
                            }
                            jVar.V(listQ6);
                            break;
                        case j.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0350i c0350i8 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            i.c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            i.c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c0350i8.getClass();
                                webSettings7.setUseWideViewPort(zBooleanValue6);
                                listQ7 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th7) {
                                if (th7 instanceof C0342a) {
                                    C0342a c0342a7 = th7;
                                    listQ7 = p100x3.f.q(new Object[]{c0342a7.f8730k, c0342a7.f8731l, c0342a7.f8732m});
                                } else {
                                    listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), A2.j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                                }
                            }
                            jVar.V(listQ7);
                            break;
                        case j.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0350i c0350i9 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            i.c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            i.c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c0350i9.getClass();
                                webSettings8.setDisplayZoomControls(zBooleanValue7);
                                listQ8 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th8) {
                                if (th8 instanceof C0342a) {
                                    C0342a c0342a8 = th8;
                                    listQ8 = p100x3.f.q(new Object[]{c0342a8.f8730k, c0342a8.f8731l, c0342a8.f8732m});
                                } else {
                                    listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), A2.j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                                }
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            C0350i c0350i10 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            i.c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            i.c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c0350i10.getClass();
                                webSettings9.setBuiltInZoomControls(zBooleanValue8);
                                listQ9 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th9) {
                                if (th9 instanceof C0342a) {
                                    C0342a c0342a9 = th9;
                                    listQ9 = p100x3.f.q(new Object[]{c0342a9.f8730k, c0342a9.f8731l, c0342a9.f8732m});
                                } else {
                                    listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), A2.j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                                }
                            }
                            jVar.V(listQ9);
                            break;
                        case 9:
                            C0350i c0350i11 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            i.c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            i.c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c0350i11.getClass();
                                webSettings10.setAllowFileAccess(zBooleanValue9);
                                listQ10 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th10) {
                                if (th10 instanceof C0342a) {
                                    C0342a c0342a10 = th10;
                                    listQ10 = p100x3.f.q(new Object[]{c0342a10.f8730k, c0342a10.f8731l, c0342a10.f8732m});
                                } else {
                                    listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), A2.j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                                }
                            }
                            jVar.V(listQ10);
                            break;
                        case 10:
                            C0350i c0350i12 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            i.c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            i.c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c0350i12.getClass();
                                webSettings11.setAllowContentAccess(zBooleanValue10);
                                listQ11 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th11) {
                                if (th11 instanceof C0342a) {
                                    C0342a c0342a11 = th11;
                                    listQ11 = p100x3.f.q(new Object[]{c0342a11.f8730k, c0342a11.f8731l, c0342a11.f8732m});
                                } else {
                                    listQ11 = p100x3.f.q(new String[]{th11.getClass().getSimpleName(), th11.toString(), A2.j.l("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                                }
                            }
                            jVar.V(listQ11);
                            break;
                        case 11:
                            C0350i c0350i13 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            i.c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            i.c(obj24, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj24).booleanValue();
                            try {
                                c0350i13.getClass();
                                webSettings12.setGeolocationEnabled(zBooleanValue11);
                                listQ12 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th12) {
                                if (th12 instanceof C0342a) {
                                    C0342a c0342a12 = th12;
                                    listQ12 = p100x3.f.q(new Object[]{c0342a12.f8730k, c0342a12.f8731l, c0342a12.f8732m});
                                } else {
                                    listQ12 = p100x3.f.q(new String[]{th12.getClass().getSimpleName(), th12.toString(), A2.j.l("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                                }
                            }
                            jVar.V(listQ12);
                            break;
                        case 12:
                            C0350i c0350i14 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj25 = list13.get(0);
                            i.c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            Object obj26 = list13.get(1);
                            i.c(obj26, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj26).longValue();
                            try {
                                c0350i14.getClass();
                                webSettings13.setTextZoom((int) jLongValue);
                                listQ13 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th13) {
                                if (th13 instanceof C0342a) {
                                    C0342a c0342a13 = th13;
                                    listQ13 = p100x3.f.q(new Object[]{c0342a13.f8730k, c0342a13.f8731l, c0342a13.f8732m});
                                } else {
                                    listQ13 = p100x3.f.q(new String[]{th13.getClass().getSimpleName(), th13.toString(), A2.j.l("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                                }
                            }
                            jVar.V(listQ13);
                            break;
                        case 13:
                            C0350i c0350i15 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj27 = ((List) obj).get(0);
                            i.c(obj27, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj27;
                            try {
                                c0350i15.getClass();
                                listQ14 = p092v3.d.h(webSettings14.getUserAgentString());
                                break;
                            } catch (Throwable th14) {
                                if (th14 instanceof C0342a) {
                                    C0342a c0342a14 = th14;
                                    listQ14 = p100x3.f.q(new Object[]{c0342a14.f8730k, c0342a14.f8731l, c0342a14.f8732m});
                                } else {
                                    listQ14 = p100x3.f.q(new String[]{th14.getClass().getSimpleName(), th14.toString(), A2.j.l("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                                }
                            }
                            jVar.V(listQ14);
                            break;
                        case 14:
                            C0350i c0350i16 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            i.c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            i.c(obj29, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC0358q enumC0358q = (EnumC0358q) obj29;
                            try {
                                c0350i16.getClass();
                                int iOrdinal = enumC0358q.ordinal();
                                if (iOrdinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (iOrdinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (iOrdinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                listQ15 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th15) {
                                if (th15 instanceof C0342a) {
                                    C0342a c0342a15 = th15;
                                    listQ15 = p100x3.f.q(new Object[]{c0342a15.f8730k, c0342a15.f8731l, c0342a15.f8732m});
                                } else {
                                    listQ15 = p100x3.f.q(new String[]{th15.getClass().getSimpleName(), th15.toString(), A2.j.l("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                                }
                            }
                            jVar.V(listQ15);
                            break;
                        case SentryLockReason.ANY /* 15 */:
                            C0350i c0350i17 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            i.c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj31).booleanValue();
                            try {
                                c0350i17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue12);
                                listQ16 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th16) {
                                if (th16 instanceof C0342a) {
                                    C0342a c0342a16 = th16;
                                    listQ16 = p100x3.f.q(new Object[]{c0342a16.f8730k, c0342a16.f8731l, c0342a16.f8732m});
                                } else {
                                    listQ16 = p100x3.f.q(new String[]{th16.getClass().getSimpleName(), th16.toString(), A2.j.l("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16))});
                                }
                            }
                            jVar.V(listQ16);
                            break;
                        default:
                            C0350i c0350i18 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj32 = list16.get(0);
                            i.c(obj32, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj32;
                            Object obj33 = list16.get(1);
                            i.c(obj33, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj33).booleanValue();
                            try {
                                c0350i18.getClass();
                                webSettings17.setSupportMultipleWindows(zBooleanValue13);
                                listQ17 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th17) {
                                if (th17 instanceof C0342a) {
                                    C0342a c0342a17 = th17;
                                    listQ17 = p100x3.f.q(new Object[]{c0342a17.f8730k, c0342a17.f8731l, c0342a17.f8732m});
                                } else {
                                    listQ17 = p100x3.f.q(new String[]{th17.getClass().getSimpleName(), th17.toString(), A2.j.l("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17))});
                                }
                            }
                            jVar.V(listQ17);
                            break;
                    }
                }
            });
        } else {
            bVar10.o(null);
        }
        B2.b bVar11 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setDisplayZoomControls", fVar2, (L1.g) null);
        if (c0350i != null) {
            final int i13 = 7;
            bVar11.o(new h3.b() { // from class: u3.C
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    List listQ6;
                    List listQ7;
                    List listQ8;
                    List listQ9;
                    List listQ10;
                    List listQ11;
                    List listQ12;
                    List listQ13;
                    List listQ14;
                    List listQ15;
                    List listQ16;
                    List listQ17;
                    switch (i13) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            i.c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            i.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c0350i2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listQ = p092v3.d.h(null);
                                break;
                            } catch (Throwable th) {
                                if (th instanceof C0342a) {
                                    C0342a c0342a = th;
                                    listQ = p100x3.f.q(new Object[]{c0342a.f8730k, c0342a.f8731l, c0342a.f8732m});
                                } else {
                                    listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), A2.j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                                }
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            i.c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            Object obj5 = list2.get(1);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
                            try {
                                c0350i3.getClass();
                                webSettings2.setJavaScriptEnabled(zBooleanValue2);
                                listQ2 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th2) {
                                if (th2 instanceof C0342a) {
                                    C0342a c0342a2 = th2;
                                    listQ2 = p100x3.f.q(new Object[]{c0342a2.f8730k, c0342a2.f8731l, c0342a2.f8732m});
                                } else {
                                    listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), A2.j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                                }
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            i.c(obj6, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj6;
                            String str = (String) list3.get(1);
                            try {
                                c0350i4.getClass();
                                webSettings3.setUserAgentString(str);
                                listQ3 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th3) {
                                if (th3 instanceof C0342a) {
                                    C0342a c0342a3 = th3;
                                    listQ3 = p100x3.f.q(new Object[]{c0342a3.f8730k, c0342a3.f8731l, c0342a3.f8732m});
                                } else {
                                    listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), A2.j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                                }
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            C0350i c0350i5 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            i.c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            i.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0350i5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(zBooleanValue3);
                                listQ4 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th4) {
                                if (th4 instanceof C0342a) {
                                    C0342a c0342a4 = th4;
                                    listQ4 = p100x3.f.q(new Object[]{c0342a4.f8730k, c0342a4.f8731l, c0342a4.f8732m});
                                } else {
                                    listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), A2.j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                                }
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            C0350i c0350i6 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            i.c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            i.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0350i6.getClass();
                                webSettings5.setSupportZoom(zBooleanValue4);
                                listQ5 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th5) {
                                if (th5 instanceof C0342a) {
                                    C0342a c0342a5 = th5;
                                    listQ5 = p100x3.f.q(new Object[]{c0342a5.f8730k, c0342a5.f8731l, c0342a5.f8732m});
                                } else {
                                    listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), A2.j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                                }
                            }
                            jVar.V(listQ5);
                            break;
                        case j.STRING_FIELD_NUMBER /* 5 */:
                            C0350i c0350i7 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            i.c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            i.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0350i7.getClass();
                                webSettings6.setLoadWithOverviewMode(zBooleanValue5);
                                listQ6 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th6) {
                                if (th6 instanceof C0342a) {
                                    C0342a c0342a6 = th6;
                                    listQ6 = p100x3.f.q(new Object[]{c0342a6.f8730k, c0342a6.f8731l, c0342a6.f8732m});
                                } else {
                                    listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), A2.j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                                }
                            }
                            jVar.V(listQ6);
                            break;
                        case j.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0350i c0350i8 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            i.c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            i.c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c0350i8.getClass();
                                webSettings7.setUseWideViewPort(zBooleanValue6);
                                listQ7 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th7) {
                                if (th7 instanceof C0342a) {
                                    C0342a c0342a7 = th7;
                                    listQ7 = p100x3.f.q(new Object[]{c0342a7.f8730k, c0342a7.f8731l, c0342a7.f8732m});
                                } else {
                                    listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), A2.j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                                }
                            }
                            jVar.V(listQ7);
                            break;
                        case j.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0350i c0350i9 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            i.c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            i.c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c0350i9.getClass();
                                webSettings8.setDisplayZoomControls(zBooleanValue7);
                                listQ8 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th8) {
                                if (th8 instanceof C0342a) {
                                    C0342a c0342a8 = th8;
                                    listQ8 = p100x3.f.q(new Object[]{c0342a8.f8730k, c0342a8.f8731l, c0342a8.f8732m});
                                } else {
                                    listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), A2.j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                                }
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            C0350i c0350i10 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            i.c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            i.c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c0350i10.getClass();
                                webSettings9.setBuiltInZoomControls(zBooleanValue8);
                                listQ9 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th9) {
                                if (th9 instanceof C0342a) {
                                    C0342a c0342a9 = th9;
                                    listQ9 = p100x3.f.q(new Object[]{c0342a9.f8730k, c0342a9.f8731l, c0342a9.f8732m});
                                } else {
                                    listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), A2.j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                                }
                            }
                            jVar.V(listQ9);
                            break;
                        case 9:
                            C0350i c0350i11 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            i.c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            i.c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c0350i11.getClass();
                                webSettings10.setAllowFileAccess(zBooleanValue9);
                                listQ10 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th10) {
                                if (th10 instanceof C0342a) {
                                    C0342a c0342a10 = th10;
                                    listQ10 = p100x3.f.q(new Object[]{c0342a10.f8730k, c0342a10.f8731l, c0342a10.f8732m});
                                } else {
                                    listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), A2.j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                                }
                            }
                            jVar.V(listQ10);
                            break;
                        case 10:
                            C0350i c0350i12 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            i.c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            i.c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c0350i12.getClass();
                                webSettings11.setAllowContentAccess(zBooleanValue10);
                                listQ11 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th11) {
                                if (th11 instanceof C0342a) {
                                    C0342a c0342a11 = th11;
                                    listQ11 = p100x3.f.q(new Object[]{c0342a11.f8730k, c0342a11.f8731l, c0342a11.f8732m});
                                } else {
                                    listQ11 = p100x3.f.q(new String[]{th11.getClass().getSimpleName(), th11.toString(), A2.j.l("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                                }
                            }
                            jVar.V(listQ11);
                            break;
                        case 11:
                            C0350i c0350i13 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            i.c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            i.c(obj24, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj24).booleanValue();
                            try {
                                c0350i13.getClass();
                                webSettings12.setGeolocationEnabled(zBooleanValue11);
                                listQ12 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th12) {
                                if (th12 instanceof C0342a) {
                                    C0342a c0342a12 = th12;
                                    listQ12 = p100x3.f.q(new Object[]{c0342a12.f8730k, c0342a12.f8731l, c0342a12.f8732m});
                                } else {
                                    listQ12 = p100x3.f.q(new String[]{th12.getClass().getSimpleName(), th12.toString(), A2.j.l("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                                }
                            }
                            jVar.V(listQ12);
                            break;
                        case 12:
                            C0350i c0350i14 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj25 = list13.get(0);
                            i.c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            Object obj26 = list13.get(1);
                            i.c(obj26, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj26).longValue();
                            try {
                                c0350i14.getClass();
                                webSettings13.setTextZoom((int) jLongValue);
                                listQ13 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th13) {
                                if (th13 instanceof C0342a) {
                                    C0342a c0342a13 = th13;
                                    listQ13 = p100x3.f.q(new Object[]{c0342a13.f8730k, c0342a13.f8731l, c0342a13.f8732m});
                                } else {
                                    listQ13 = p100x3.f.q(new String[]{th13.getClass().getSimpleName(), th13.toString(), A2.j.l("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                                }
                            }
                            jVar.V(listQ13);
                            break;
                        case 13:
                            C0350i c0350i15 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj27 = ((List) obj).get(0);
                            i.c(obj27, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj27;
                            try {
                                c0350i15.getClass();
                                listQ14 = p092v3.d.h(webSettings14.getUserAgentString());
                                break;
                            } catch (Throwable th14) {
                                if (th14 instanceof C0342a) {
                                    C0342a c0342a14 = th14;
                                    listQ14 = p100x3.f.q(new Object[]{c0342a14.f8730k, c0342a14.f8731l, c0342a14.f8732m});
                                } else {
                                    listQ14 = p100x3.f.q(new String[]{th14.getClass().getSimpleName(), th14.toString(), A2.j.l("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                                }
                            }
                            jVar.V(listQ14);
                            break;
                        case 14:
                            C0350i c0350i16 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            i.c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            i.c(obj29, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC0358q enumC0358q = (EnumC0358q) obj29;
                            try {
                                c0350i16.getClass();
                                int iOrdinal = enumC0358q.ordinal();
                                if (iOrdinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (iOrdinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (iOrdinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                listQ15 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th15) {
                                if (th15 instanceof C0342a) {
                                    C0342a c0342a15 = th15;
                                    listQ15 = p100x3.f.q(new Object[]{c0342a15.f8730k, c0342a15.f8731l, c0342a15.f8732m});
                                } else {
                                    listQ15 = p100x3.f.q(new String[]{th15.getClass().getSimpleName(), th15.toString(), A2.j.l("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                                }
                            }
                            jVar.V(listQ15);
                            break;
                        case SentryLockReason.ANY /* 15 */:
                            C0350i c0350i17 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            i.c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj31).booleanValue();
                            try {
                                c0350i17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue12);
                                listQ16 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th16) {
                                if (th16 instanceof C0342a) {
                                    C0342a c0342a16 = th16;
                                    listQ16 = p100x3.f.q(new Object[]{c0342a16.f8730k, c0342a16.f8731l, c0342a16.f8732m});
                                } else {
                                    listQ16 = p100x3.f.q(new String[]{th16.getClass().getSimpleName(), th16.toString(), A2.j.l("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16))});
                                }
                            }
                            jVar.V(listQ16);
                            break;
                        default:
                            C0350i c0350i18 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj32 = list16.get(0);
                            i.c(obj32, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj32;
                            Object obj33 = list16.get(1);
                            i.c(obj33, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj33).booleanValue();
                            try {
                                c0350i18.getClass();
                                webSettings17.setSupportMultipleWindows(zBooleanValue13);
                                listQ17 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th17) {
                                if (th17 instanceof C0342a) {
                                    C0342a c0342a17 = th17;
                                    listQ17 = p100x3.f.q(new Object[]{c0342a17.f8730k, c0342a17.f8731l, c0342a17.f8732m});
                                } else {
                                    listQ17 = p100x3.f.q(new String[]{th17.getClass().getSimpleName(), th17.toString(), A2.j.l("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17))});
                                }
                            }
                            jVar.V(listQ17);
                            break;
                    }
                }
            });
        } else {
            bVar11.o(null);
        }
        B2.b bVar12 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setBuiltInZoomControls", fVar2, (L1.g) null);
        if (c0350i != null) {
            final int i14 = 8;
            bVar12.o(new h3.b() { // from class: u3.C
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    List listQ6;
                    List listQ7;
                    List listQ8;
                    List listQ9;
                    List listQ10;
                    List listQ11;
                    List listQ12;
                    List listQ13;
                    List listQ14;
                    List listQ15;
                    List listQ16;
                    List listQ17;
                    switch (i14) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            i.c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            i.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c0350i2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listQ = p092v3.d.h(null);
                                break;
                            } catch (Throwable th) {
                                if (th instanceof C0342a) {
                                    C0342a c0342a = th;
                                    listQ = p100x3.f.q(new Object[]{c0342a.f8730k, c0342a.f8731l, c0342a.f8732m});
                                } else {
                                    listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), A2.j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                                }
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            i.c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            Object obj5 = list2.get(1);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
                            try {
                                c0350i3.getClass();
                                webSettings2.setJavaScriptEnabled(zBooleanValue2);
                                listQ2 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th2) {
                                if (th2 instanceof C0342a) {
                                    C0342a c0342a2 = th2;
                                    listQ2 = p100x3.f.q(new Object[]{c0342a2.f8730k, c0342a2.f8731l, c0342a2.f8732m});
                                } else {
                                    listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), A2.j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                                }
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            i.c(obj6, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj6;
                            String str = (String) list3.get(1);
                            try {
                                c0350i4.getClass();
                                webSettings3.setUserAgentString(str);
                                listQ3 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th3) {
                                if (th3 instanceof C0342a) {
                                    C0342a c0342a3 = th3;
                                    listQ3 = p100x3.f.q(new Object[]{c0342a3.f8730k, c0342a3.f8731l, c0342a3.f8732m});
                                } else {
                                    listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), A2.j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                                }
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            C0350i c0350i5 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            i.c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            i.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0350i5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(zBooleanValue3);
                                listQ4 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th4) {
                                if (th4 instanceof C0342a) {
                                    C0342a c0342a4 = th4;
                                    listQ4 = p100x3.f.q(new Object[]{c0342a4.f8730k, c0342a4.f8731l, c0342a4.f8732m});
                                } else {
                                    listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), A2.j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                                }
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            C0350i c0350i6 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            i.c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            i.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0350i6.getClass();
                                webSettings5.setSupportZoom(zBooleanValue4);
                                listQ5 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th5) {
                                if (th5 instanceof C0342a) {
                                    C0342a c0342a5 = th5;
                                    listQ5 = p100x3.f.q(new Object[]{c0342a5.f8730k, c0342a5.f8731l, c0342a5.f8732m});
                                } else {
                                    listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), A2.j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                                }
                            }
                            jVar.V(listQ5);
                            break;
                        case j.STRING_FIELD_NUMBER /* 5 */:
                            C0350i c0350i7 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            i.c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            i.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0350i7.getClass();
                                webSettings6.setLoadWithOverviewMode(zBooleanValue5);
                                listQ6 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th6) {
                                if (th6 instanceof C0342a) {
                                    C0342a c0342a6 = th6;
                                    listQ6 = p100x3.f.q(new Object[]{c0342a6.f8730k, c0342a6.f8731l, c0342a6.f8732m});
                                } else {
                                    listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), A2.j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                                }
                            }
                            jVar.V(listQ6);
                            break;
                        case j.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0350i c0350i8 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            i.c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            i.c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c0350i8.getClass();
                                webSettings7.setUseWideViewPort(zBooleanValue6);
                                listQ7 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th7) {
                                if (th7 instanceof C0342a) {
                                    C0342a c0342a7 = th7;
                                    listQ7 = p100x3.f.q(new Object[]{c0342a7.f8730k, c0342a7.f8731l, c0342a7.f8732m});
                                } else {
                                    listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), A2.j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                                }
                            }
                            jVar.V(listQ7);
                            break;
                        case j.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0350i c0350i9 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            i.c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            i.c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c0350i9.getClass();
                                webSettings8.setDisplayZoomControls(zBooleanValue7);
                                listQ8 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th8) {
                                if (th8 instanceof C0342a) {
                                    C0342a c0342a8 = th8;
                                    listQ8 = p100x3.f.q(new Object[]{c0342a8.f8730k, c0342a8.f8731l, c0342a8.f8732m});
                                } else {
                                    listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), A2.j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                                }
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            C0350i c0350i10 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            i.c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            i.c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c0350i10.getClass();
                                webSettings9.setBuiltInZoomControls(zBooleanValue8);
                                listQ9 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th9) {
                                if (th9 instanceof C0342a) {
                                    C0342a c0342a9 = th9;
                                    listQ9 = p100x3.f.q(new Object[]{c0342a9.f8730k, c0342a9.f8731l, c0342a9.f8732m});
                                } else {
                                    listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), A2.j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                                }
                            }
                            jVar.V(listQ9);
                            break;
                        case 9:
                            C0350i c0350i11 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            i.c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            i.c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c0350i11.getClass();
                                webSettings10.setAllowFileAccess(zBooleanValue9);
                                listQ10 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th10) {
                                if (th10 instanceof C0342a) {
                                    C0342a c0342a10 = th10;
                                    listQ10 = p100x3.f.q(new Object[]{c0342a10.f8730k, c0342a10.f8731l, c0342a10.f8732m});
                                } else {
                                    listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), A2.j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                                }
                            }
                            jVar.V(listQ10);
                            break;
                        case 10:
                            C0350i c0350i12 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            i.c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            i.c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c0350i12.getClass();
                                webSettings11.setAllowContentAccess(zBooleanValue10);
                                listQ11 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th11) {
                                if (th11 instanceof C0342a) {
                                    C0342a c0342a11 = th11;
                                    listQ11 = p100x3.f.q(new Object[]{c0342a11.f8730k, c0342a11.f8731l, c0342a11.f8732m});
                                } else {
                                    listQ11 = p100x3.f.q(new String[]{th11.getClass().getSimpleName(), th11.toString(), A2.j.l("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                                }
                            }
                            jVar.V(listQ11);
                            break;
                        case 11:
                            C0350i c0350i13 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            i.c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            i.c(obj24, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj24).booleanValue();
                            try {
                                c0350i13.getClass();
                                webSettings12.setGeolocationEnabled(zBooleanValue11);
                                listQ12 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th12) {
                                if (th12 instanceof C0342a) {
                                    C0342a c0342a12 = th12;
                                    listQ12 = p100x3.f.q(new Object[]{c0342a12.f8730k, c0342a12.f8731l, c0342a12.f8732m});
                                } else {
                                    listQ12 = p100x3.f.q(new String[]{th12.getClass().getSimpleName(), th12.toString(), A2.j.l("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                                }
                            }
                            jVar.V(listQ12);
                            break;
                        case 12:
                            C0350i c0350i14 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj25 = list13.get(0);
                            i.c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            Object obj26 = list13.get(1);
                            i.c(obj26, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj26).longValue();
                            try {
                                c0350i14.getClass();
                                webSettings13.setTextZoom((int) jLongValue);
                                listQ13 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th13) {
                                if (th13 instanceof C0342a) {
                                    C0342a c0342a13 = th13;
                                    listQ13 = p100x3.f.q(new Object[]{c0342a13.f8730k, c0342a13.f8731l, c0342a13.f8732m});
                                } else {
                                    listQ13 = p100x3.f.q(new String[]{th13.getClass().getSimpleName(), th13.toString(), A2.j.l("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                                }
                            }
                            jVar.V(listQ13);
                            break;
                        case 13:
                            C0350i c0350i15 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj27 = ((List) obj).get(0);
                            i.c(obj27, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj27;
                            try {
                                c0350i15.getClass();
                                listQ14 = p092v3.d.h(webSettings14.getUserAgentString());
                                break;
                            } catch (Throwable th14) {
                                if (th14 instanceof C0342a) {
                                    C0342a c0342a14 = th14;
                                    listQ14 = p100x3.f.q(new Object[]{c0342a14.f8730k, c0342a14.f8731l, c0342a14.f8732m});
                                } else {
                                    listQ14 = p100x3.f.q(new String[]{th14.getClass().getSimpleName(), th14.toString(), A2.j.l("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                                }
                            }
                            jVar.V(listQ14);
                            break;
                        case 14:
                            C0350i c0350i16 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            i.c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            i.c(obj29, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC0358q enumC0358q = (EnumC0358q) obj29;
                            try {
                                c0350i16.getClass();
                                int iOrdinal = enumC0358q.ordinal();
                                if (iOrdinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (iOrdinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (iOrdinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                listQ15 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th15) {
                                if (th15 instanceof C0342a) {
                                    C0342a c0342a15 = th15;
                                    listQ15 = p100x3.f.q(new Object[]{c0342a15.f8730k, c0342a15.f8731l, c0342a15.f8732m});
                                } else {
                                    listQ15 = p100x3.f.q(new String[]{th15.getClass().getSimpleName(), th15.toString(), A2.j.l("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                                }
                            }
                            jVar.V(listQ15);
                            break;
                        case SentryLockReason.ANY /* 15 */:
                            C0350i c0350i17 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            i.c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj31).booleanValue();
                            try {
                                c0350i17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue12);
                                listQ16 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th16) {
                                if (th16 instanceof C0342a) {
                                    C0342a c0342a16 = th16;
                                    listQ16 = p100x3.f.q(new Object[]{c0342a16.f8730k, c0342a16.f8731l, c0342a16.f8732m});
                                } else {
                                    listQ16 = p100x3.f.q(new String[]{th16.getClass().getSimpleName(), th16.toString(), A2.j.l("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16))});
                                }
                            }
                            jVar.V(listQ16);
                            break;
                        default:
                            C0350i c0350i18 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj32 = list16.get(0);
                            i.c(obj32, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj32;
                            Object obj33 = list16.get(1);
                            i.c(obj33, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj33).booleanValue();
                            try {
                                c0350i18.getClass();
                                webSettings17.setSupportMultipleWindows(zBooleanValue13);
                                listQ17 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th17) {
                                if (th17 instanceof C0342a) {
                                    C0342a c0342a17 = th17;
                                    listQ17 = p100x3.f.q(new Object[]{c0342a17.f8730k, c0342a17.f8731l, c0342a17.f8732m});
                                } else {
                                    listQ17 = p100x3.f.q(new String[]{th17.getClass().getSimpleName(), th17.toString(), A2.j.l("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17))});
                                }
                            }
                            jVar.V(listQ17);
                            break;
                    }
                }
            });
        } else {
            bVar12.o(null);
        }
        B2.b bVar13 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setAllowFileAccess", fVar2, (L1.g) null);
        if (c0350i != null) {
            final int i15 = 9;
            bVar13.o(new h3.b() { // from class: u3.C
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    List listQ6;
                    List listQ7;
                    List listQ8;
                    List listQ9;
                    List listQ10;
                    List listQ11;
                    List listQ12;
                    List listQ13;
                    List listQ14;
                    List listQ15;
                    List listQ16;
                    List listQ17;
                    switch (i15) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            i.c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            i.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c0350i2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listQ = p092v3.d.h(null);
                                break;
                            } catch (Throwable th) {
                                if (th instanceof C0342a) {
                                    C0342a c0342a = th;
                                    listQ = p100x3.f.q(new Object[]{c0342a.f8730k, c0342a.f8731l, c0342a.f8732m});
                                } else {
                                    listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), A2.j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                                }
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            i.c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            Object obj5 = list2.get(1);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
                            try {
                                c0350i3.getClass();
                                webSettings2.setJavaScriptEnabled(zBooleanValue2);
                                listQ2 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th2) {
                                if (th2 instanceof C0342a) {
                                    C0342a c0342a2 = th2;
                                    listQ2 = p100x3.f.q(new Object[]{c0342a2.f8730k, c0342a2.f8731l, c0342a2.f8732m});
                                } else {
                                    listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), A2.j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                                }
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            i.c(obj6, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj6;
                            String str = (String) list3.get(1);
                            try {
                                c0350i4.getClass();
                                webSettings3.setUserAgentString(str);
                                listQ3 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th3) {
                                if (th3 instanceof C0342a) {
                                    C0342a c0342a3 = th3;
                                    listQ3 = p100x3.f.q(new Object[]{c0342a3.f8730k, c0342a3.f8731l, c0342a3.f8732m});
                                } else {
                                    listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), A2.j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                                }
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            C0350i c0350i5 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            i.c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            i.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0350i5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(zBooleanValue3);
                                listQ4 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th4) {
                                if (th4 instanceof C0342a) {
                                    C0342a c0342a4 = th4;
                                    listQ4 = p100x3.f.q(new Object[]{c0342a4.f8730k, c0342a4.f8731l, c0342a4.f8732m});
                                } else {
                                    listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), A2.j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                                }
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            C0350i c0350i6 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            i.c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            i.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0350i6.getClass();
                                webSettings5.setSupportZoom(zBooleanValue4);
                                listQ5 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th5) {
                                if (th5 instanceof C0342a) {
                                    C0342a c0342a5 = th5;
                                    listQ5 = p100x3.f.q(new Object[]{c0342a5.f8730k, c0342a5.f8731l, c0342a5.f8732m});
                                } else {
                                    listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), A2.j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                                }
                            }
                            jVar.V(listQ5);
                            break;
                        case j.STRING_FIELD_NUMBER /* 5 */:
                            C0350i c0350i7 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            i.c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            i.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0350i7.getClass();
                                webSettings6.setLoadWithOverviewMode(zBooleanValue5);
                                listQ6 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th6) {
                                if (th6 instanceof C0342a) {
                                    C0342a c0342a6 = th6;
                                    listQ6 = p100x3.f.q(new Object[]{c0342a6.f8730k, c0342a6.f8731l, c0342a6.f8732m});
                                } else {
                                    listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), A2.j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                                }
                            }
                            jVar.V(listQ6);
                            break;
                        case j.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0350i c0350i8 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            i.c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            i.c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c0350i8.getClass();
                                webSettings7.setUseWideViewPort(zBooleanValue6);
                                listQ7 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th7) {
                                if (th7 instanceof C0342a) {
                                    C0342a c0342a7 = th7;
                                    listQ7 = p100x3.f.q(new Object[]{c0342a7.f8730k, c0342a7.f8731l, c0342a7.f8732m});
                                } else {
                                    listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), A2.j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                                }
                            }
                            jVar.V(listQ7);
                            break;
                        case j.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0350i c0350i9 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            i.c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            i.c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c0350i9.getClass();
                                webSettings8.setDisplayZoomControls(zBooleanValue7);
                                listQ8 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th8) {
                                if (th8 instanceof C0342a) {
                                    C0342a c0342a8 = th8;
                                    listQ8 = p100x3.f.q(new Object[]{c0342a8.f8730k, c0342a8.f8731l, c0342a8.f8732m});
                                } else {
                                    listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), A2.j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                                }
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            C0350i c0350i10 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            i.c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            i.c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c0350i10.getClass();
                                webSettings9.setBuiltInZoomControls(zBooleanValue8);
                                listQ9 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th9) {
                                if (th9 instanceof C0342a) {
                                    C0342a c0342a9 = th9;
                                    listQ9 = p100x3.f.q(new Object[]{c0342a9.f8730k, c0342a9.f8731l, c0342a9.f8732m});
                                } else {
                                    listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), A2.j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                                }
                            }
                            jVar.V(listQ9);
                            break;
                        case 9:
                            C0350i c0350i11 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            i.c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            i.c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c0350i11.getClass();
                                webSettings10.setAllowFileAccess(zBooleanValue9);
                                listQ10 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th10) {
                                if (th10 instanceof C0342a) {
                                    C0342a c0342a10 = th10;
                                    listQ10 = p100x3.f.q(new Object[]{c0342a10.f8730k, c0342a10.f8731l, c0342a10.f8732m});
                                } else {
                                    listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), A2.j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                                }
                            }
                            jVar.V(listQ10);
                            break;
                        case 10:
                            C0350i c0350i12 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            i.c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            i.c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c0350i12.getClass();
                                webSettings11.setAllowContentAccess(zBooleanValue10);
                                listQ11 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th11) {
                                if (th11 instanceof C0342a) {
                                    C0342a c0342a11 = th11;
                                    listQ11 = p100x3.f.q(new Object[]{c0342a11.f8730k, c0342a11.f8731l, c0342a11.f8732m});
                                } else {
                                    listQ11 = p100x3.f.q(new String[]{th11.getClass().getSimpleName(), th11.toString(), A2.j.l("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                                }
                            }
                            jVar.V(listQ11);
                            break;
                        case 11:
                            C0350i c0350i13 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            i.c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            i.c(obj24, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj24).booleanValue();
                            try {
                                c0350i13.getClass();
                                webSettings12.setGeolocationEnabled(zBooleanValue11);
                                listQ12 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th12) {
                                if (th12 instanceof C0342a) {
                                    C0342a c0342a12 = th12;
                                    listQ12 = p100x3.f.q(new Object[]{c0342a12.f8730k, c0342a12.f8731l, c0342a12.f8732m});
                                } else {
                                    listQ12 = p100x3.f.q(new String[]{th12.getClass().getSimpleName(), th12.toString(), A2.j.l("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                                }
                            }
                            jVar.V(listQ12);
                            break;
                        case 12:
                            C0350i c0350i14 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj25 = list13.get(0);
                            i.c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            Object obj26 = list13.get(1);
                            i.c(obj26, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj26).longValue();
                            try {
                                c0350i14.getClass();
                                webSettings13.setTextZoom((int) jLongValue);
                                listQ13 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th13) {
                                if (th13 instanceof C0342a) {
                                    C0342a c0342a13 = th13;
                                    listQ13 = p100x3.f.q(new Object[]{c0342a13.f8730k, c0342a13.f8731l, c0342a13.f8732m});
                                } else {
                                    listQ13 = p100x3.f.q(new String[]{th13.getClass().getSimpleName(), th13.toString(), A2.j.l("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                                }
                            }
                            jVar.V(listQ13);
                            break;
                        case 13:
                            C0350i c0350i15 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj27 = ((List) obj).get(0);
                            i.c(obj27, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj27;
                            try {
                                c0350i15.getClass();
                                listQ14 = p092v3.d.h(webSettings14.getUserAgentString());
                                break;
                            } catch (Throwable th14) {
                                if (th14 instanceof C0342a) {
                                    C0342a c0342a14 = th14;
                                    listQ14 = p100x3.f.q(new Object[]{c0342a14.f8730k, c0342a14.f8731l, c0342a14.f8732m});
                                } else {
                                    listQ14 = p100x3.f.q(new String[]{th14.getClass().getSimpleName(), th14.toString(), A2.j.l("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                                }
                            }
                            jVar.V(listQ14);
                            break;
                        case 14:
                            C0350i c0350i16 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            i.c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            i.c(obj29, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC0358q enumC0358q = (EnumC0358q) obj29;
                            try {
                                c0350i16.getClass();
                                int iOrdinal = enumC0358q.ordinal();
                                if (iOrdinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (iOrdinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (iOrdinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                listQ15 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th15) {
                                if (th15 instanceof C0342a) {
                                    C0342a c0342a15 = th15;
                                    listQ15 = p100x3.f.q(new Object[]{c0342a15.f8730k, c0342a15.f8731l, c0342a15.f8732m});
                                } else {
                                    listQ15 = p100x3.f.q(new String[]{th15.getClass().getSimpleName(), th15.toString(), A2.j.l("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                                }
                            }
                            jVar.V(listQ15);
                            break;
                        case SentryLockReason.ANY /* 15 */:
                            C0350i c0350i17 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            i.c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj31).booleanValue();
                            try {
                                c0350i17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue12);
                                listQ16 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th16) {
                                if (th16 instanceof C0342a) {
                                    C0342a c0342a16 = th16;
                                    listQ16 = p100x3.f.q(new Object[]{c0342a16.f8730k, c0342a16.f8731l, c0342a16.f8732m});
                                } else {
                                    listQ16 = p100x3.f.q(new String[]{th16.getClass().getSimpleName(), th16.toString(), A2.j.l("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16))});
                                }
                            }
                            jVar.V(listQ16);
                            break;
                        default:
                            C0350i c0350i18 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj32 = list16.get(0);
                            i.c(obj32, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj32;
                            Object obj33 = list16.get(1);
                            i.c(obj33, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj33).booleanValue();
                            try {
                                c0350i18.getClass();
                                webSettings17.setSupportMultipleWindows(zBooleanValue13);
                                listQ17 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th17) {
                                if (th17 instanceof C0342a) {
                                    C0342a c0342a17 = th17;
                                    listQ17 = p100x3.f.q(new Object[]{c0342a17.f8730k, c0342a17.f8731l, c0342a17.f8732m});
                                } else {
                                    listQ17 = p100x3.f.q(new String[]{th17.getClass().getSimpleName(), th17.toString(), A2.j.l("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17))});
                                }
                            }
                            jVar.V(listQ17);
                            break;
                    }
                }
            });
        } else {
            bVar13.o(null);
        }
        B2.b bVar14 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setAllowContentAccess", fVar2, (L1.g) null);
        if (c0350i != null) {
            final int i16 = 10;
            bVar14.o(new h3.b() { // from class: u3.C
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    List listQ6;
                    List listQ7;
                    List listQ8;
                    List listQ9;
                    List listQ10;
                    List listQ11;
                    List listQ12;
                    List listQ13;
                    List listQ14;
                    List listQ15;
                    List listQ16;
                    List listQ17;
                    switch (i16) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            i.c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            i.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c0350i2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listQ = p092v3.d.h(null);
                                break;
                            } catch (Throwable th) {
                                if (th instanceof C0342a) {
                                    C0342a c0342a = th;
                                    listQ = p100x3.f.q(new Object[]{c0342a.f8730k, c0342a.f8731l, c0342a.f8732m});
                                } else {
                                    listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), A2.j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                                }
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            i.c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            Object obj5 = list2.get(1);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
                            try {
                                c0350i3.getClass();
                                webSettings2.setJavaScriptEnabled(zBooleanValue2);
                                listQ2 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th2) {
                                if (th2 instanceof C0342a) {
                                    C0342a c0342a2 = th2;
                                    listQ2 = p100x3.f.q(new Object[]{c0342a2.f8730k, c0342a2.f8731l, c0342a2.f8732m});
                                } else {
                                    listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), A2.j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                                }
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            i.c(obj6, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj6;
                            String str = (String) list3.get(1);
                            try {
                                c0350i4.getClass();
                                webSettings3.setUserAgentString(str);
                                listQ3 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th3) {
                                if (th3 instanceof C0342a) {
                                    C0342a c0342a3 = th3;
                                    listQ3 = p100x3.f.q(new Object[]{c0342a3.f8730k, c0342a3.f8731l, c0342a3.f8732m});
                                } else {
                                    listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), A2.j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                                }
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            C0350i c0350i5 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            i.c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            i.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0350i5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(zBooleanValue3);
                                listQ4 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th4) {
                                if (th4 instanceof C0342a) {
                                    C0342a c0342a4 = th4;
                                    listQ4 = p100x3.f.q(new Object[]{c0342a4.f8730k, c0342a4.f8731l, c0342a4.f8732m});
                                } else {
                                    listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), A2.j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                                }
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            C0350i c0350i6 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            i.c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            i.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0350i6.getClass();
                                webSettings5.setSupportZoom(zBooleanValue4);
                                listQ5 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th5) {
                                if (th5 instanceof C0342a) {
                                    C0342a c0342a5 = th5;
                                    listQ5 = p100x3.f.q(new Object[]{c0342a5.f8730k, c0342a5.f8731l, c0342a5.f8732m});
                                } else {
                                    listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), A2.j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                                }
                            }
                            jVar.V(listQ5);
                            break;
                        case j.STRING_FIELD_NUMBER /* 5 */:
                            C0350i c0350i7 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            i.c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            i.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0350i7.getClass();
                                webSettings6.setLoadWithOverviewMode(zBooleanValue5);
                                listQ6 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th6) {
                                if (th6 instanceof C0342a) {
                                    C0342a c0342a6 = th6;
                                    listQ6 = p100x3.f.q(new Object[]{c0342a6.f8730k, c0342a6.f8731l, c0342a6.f8732m});
                                } else {
                                    listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), A2.j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                                }
                            }
                            jVar.V(listQ6);
                            break;
                        case j.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0350i c0350i8 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            i.c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            i.c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c0350i8.getClass();
                                webSettings7.setUseWideViewPort(zBooleanValue6);
                                listQ7 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th7) {
                                if (th7 instanceof C0342a) {
                                    C0342a c0342a7 = th7;
                                    listQ7 = p100x3.f.q(new Object[]{c0342a7.f8730k, c0342a7.f8731l, c0342a7.f8732m});
                                } else {
                                    listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), A2.j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                                }
                            }
                            jVar.V(listQ7);
                            break;
                        case j.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0350i c0350i9 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            i.c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            i.c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c0350i9.getClass();
                                webSettings8.setDisplayZoomControls(zBooleanValue7);
                                listQ8 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th8) {
                                if (th8 instanceof C0342a) {
                                    C0342a c0342a8 = th8;
                                    listQ8 = p100x3.f.q(new Object[]{c0342a8.f8730k, c0342a8.f8731l, c0342a8.f8732m});
                                } else {
                                    listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), A2.j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                                }
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            C0350i c0350i10 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            i.c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            i.c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c0350i10.getClass();
                                webSettings9.setBuiltInZoomControls(zBooleanValue8);
                                listQ9 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th9) {
                                if (th9 instanceof C0342a) {
                                    C0342a c0342a9 = th9;
                                    listQ9 = p100x3.f.q(new Object[]{c0342a9.f8730k, c0342a9.f8731l, c0342a9.f8732m});
                                } else {
                                    listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), A2.j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                                }
                            }
                            jVar.V(listQ9);
                            break;
                        case 9:
                            C0350i c0350i11 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            i.c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            i.c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c0350i11.getClass();
                                webSettings10.setAllowFileAccess(zBooleanValue9);
                                listQ10 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th10) {
                                if (th10 instanceof C0342a) {
                                    C0342a c0342a10 = th10;
                                    listQ10 = p100x3.f.q(new Object[]{c0342a10.f8730k, c0342a10.f8731l, c0342a10.f8732m});
                                } else {
                                    listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), A2.j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                                }
                            }
                            jVar.V(listQ10);
                            break;
                        case 10:
                            C0350i c0350i12 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            i.c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            i.c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c0350i12.getClass();
                                webSettings11.setAllowContentAccess(zBooleanValue10);
                                listQ11 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th11) {
                                if (th11 instanceof C0342a) {
                                    C0342a c0342a11 = th11;
                                    listQ11 = p100x3.f.q(new Object[]{c0342a11.f8730k, c0342a11.f8731l, c0342a11.f8732m});
                                } else {
                                    listQ11 = p100x3.f.q(new String[]{th11.getClass().getSimpleName(), th11.toString(), A2.j.l("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                                }
                            }
                            jVar.V(listQ11);
                            break;
                        case 11:
                            C0350i c0350i13 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            i.c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            i.c(obj24, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj24).booleanValue();
                            try {
                                c0350i13.getClass();
                                webSettings12.setGeolocationEnabled(zBooleanValue11);
                                listQ12 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th12) {
                                if (th12 instanceof C0342a) {
                                    C0342a c0342a12 = th12;
                                    listQ12 = p100x3.f.q(new Object[]{c0342a12.f8730k, c0342a12.f8731l, c0342a12.f8732m});
                                } else {
                                    listQ12 = p100x3.f.q(new String[]{th12.getClass().getSimpleName(), th12.toString(), A2.j.l("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                                }
                            }
                            jVar.V(listQ12);
                            break;
                        case 12:
                            C0350i c0350i14 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj25 = list13.get(0);
                            i.c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            Object obj26 = list13.get(1);
                            i.c(obj26, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj26).longValue();
                            try {
                                c0350i14.getClass();
                                webSettings13.setTextZoom((int) jLongValue);
                                listQ13 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th13) {
                                if (th13 instanceof C0342a) {
                                    C0342a c0342a13 = th13;
                                    listQ13 = p100x3.f.q(new Object[]{c0342a13.f8730k, c0342a13.f8731l, c0342a13.f8732m});
                                } else {
                                    listQ13 = p100x3.f.q(new String[]{th13.getClass().getSimpleName(), th13.toString(), A2.j.l("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                                }
                            }
                            jVar.V(listQ13);
                            break;
                        case 13:
                            C0350i c0350i15 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj27 = ((List) obj).get(0);
                            i.c(obj27, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj27;
                            try {
                                c0350i15.getClass();
                                listQ14 = p092v3.d.h(webSettings14.getUserAgentString());
                                break;
                            } catch (Throwable th14) {
                                if (th14 instanceof C0342a) {
                                    C0342a c0342a14 = th14;
                                    listQ14 = p100x3.f.q(new Object[]{c0342a14.f8730k, c0342a14.f8731l, c0342a14.f8732m});
                                } else {
                                    listQ14 = p100x3.f.q(new String[]{th14.getClass().getSimpleName(), th14.toString(), A2.j.l("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                                }
                            }
                            jVar.V(listQ14);
                            break;
                        case 14:
                            C0350i c0350i16 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            i.c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            i.c(obj29, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC0358q enumC0358q = (EnumC0358q) obj29;
                            try {
                                c0350i16.getClass();
                                int iOrdinal = enumC0358q.ordinal();
                                if (iOrdinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (iOrdinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (iOrdinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                listQ15 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th15) {
                                if (th15 instanceof C0342a) {
                                    C0342a c0342a15 = th15;
                                    listQ15 = p100x3.f.q(new Object[]{c0342a15.f8730k, c0342a15.f8731l, c0342a15.f8732m});
                                } else {
                                    listQ15 = p100x3.f.q(new String[]{th15.getClass().getSimpleName(), th15.toString(), A2.j.l("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                                }
                            }
                            jVar.V(listQ15);
                            break;
                        case SentryLockReason.ANY /* 15 */:
                            C0350i c0350i17 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            i.c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj31).booleanValue();
                            try {
                                c0350i17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue12);
                                listQ16 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th16) {
                                if (th16 instanceof C0342a) {
                                    C0342a c0342a16 = th16;
                                    listQ16 = p100x3.f.q(new Object[]{c0342a16.f8730k, c0342a16.f8731l, c0342a16.f8732m});
                                } else {
                                    listQ16 = p100x3.f.q(new String[]{th16.getClass().getSimpleName(), th16.toString(), A2.j.l("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16))});
                                }
                            }
                            jVar.V(listQ16);
                            break;
                        default:
                            C0350i c0350i18 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj32 = list16.get(0);
                            i.c(obj32, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj32;
                            Object obj33 = list16.get(1);
                            i.c(obj33, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj33).booleanValue();
                            try {
                                c0350i18.getClass();
                                webSettings17.setSupportMultipleWindows(zBooleanValue13);
                                listQ17 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th17) {
                                if (th17 instanceof C0342a) {
                                    C0342a c0342a17 = th17;
                                    listQ17 = p100x3.f.q(new Object[]{c0342a17.f8730k, c0342a17.f8731l, c0342a17.f8732m});
                                } else {
                                    listQ17 = p100x3.f.q(new String[]{th17.getClass().getSimpleName(), th17.toString(), A2.j.l("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17))});
                                }
                            }
                            jVar.V(listQ17);
                            break;
                    }
                }
            });
        } else {
            bVar14.o(null);
        }
        B2.b bVar15 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setGeolocationEnabled", fVar2, (L1.g) null);
        if (c0350i != null) {
            final int i17 = 11;
            bVar15.o(new h3.b() { // from class: u3.C
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    List listQ6;
                    List listQ7;
                    List listQ8;
                    List listQ9;
                    List listQ10;
                    List listQ11;
                    List listQ12;
                    List listQ13;
                    List listQ14;
                    List listQ15;
                    List listQ16;
                    List listQ17;
                    switch (i17) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            i.c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            i.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c0350i2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listQ = p092v3.d.h(null);
                                break;
                            } catch (Throwable th) {
                                if (th instanceof C0342a) {
                                    C0342a c0342a = th;
                                    listQ = p100x3.f.q(new Object[]{c0342a.f8730k, c0342a.f8731l, c0342a.f8732m});
                                } else {
                                    listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), A2.j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                                }
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            i.c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            Object obj5 = list2.get(1);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
                            try {
                                c0350i3.getClass();
                                webSettings2.setJavaScriptEnabled(zBooleanValue2);
                                listQ2 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th2) {
                                if (th2 instanceof C0342a) {
                                    C0342a c0342a2 = th2;
                                    listQ2 = p100x3.f.q(new Object[]{c0342a2.f8730k, c0342a2.f8731l, c0342a2.f8732m});
                                } else {
                                    listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), A2.j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                                }
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            i.c(obj6, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj6;
                            String str = (String) list3.get(1);
                            try {
                                c0350i4.getClass();
                                webSettings3.setUserAgentString(str);
                                listQ3 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th3) {
                                if (th3 instanceof C0342a) {
                                    C0342a c0342a3 = th3;
                                    listQ3 = p100x3.f.q(new Object[]{c0342a3.f8730k, c0342a3.f8731l, c0342a3.f8732m});
                                } else {
                                    listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), A2.j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                                }
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            C0350i c0350i5 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            i.c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            i.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0350i5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(zBooleanValue3);
                                listQ4 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th4) {
                                if (th4 instanceof C0342a) {
                                    C0342a c0342a4 = th4;
                                    listQ4 = p100x3.f.q(new Object[]{c0342a4.f8730k, c0342a4.f8731l, c0342a4.f8732m});
                                } else {
                                    listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), A2.j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                                }
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            C0350i c0350i6 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            i.c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            i.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0350i6.getClass();
                                webSettings5.setSupportZoom(zBooleanValue4);
                                listQ5 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th5) {
                                if (th5 instanceof C0342a) {
                                    C0342a c0342a5 = th5;
                                    listQ5 = p100x3.f.q(new Object[]{c0342a5.f8730k, c0342a5.f8731l, c0342a5.f8732m});
                                } else {
                                    listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), A2.j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                                }
                            }
                            jVar.V(listQ5);
                            break;
                        case j.STRING_FIELD_NUMBER /* 5 */:
                            C0350i c0350i7 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            i.c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            i.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0350i7.getClass();
                                webSettings6.setLoadWithOverviewMode(zBooleanValue5);
                                listQ6 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th6) {
                                if (th6 instanceof C0342a) {
                                    C0342a c0342a6 = th6;
                                    listQ6 = p100x3.f.q(new Object[]{c0342a6.f8730k, c0342a6.f8731l, c0342a6.f8732m});
                                } else {
                                    listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), A2.j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                                }
                            }
                            jVar.V(listQ6);
                            break;
                        case j.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0350i c0350i8 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            i.c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            i.c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c0350i8.getClass();
                                webSettings7.setUseWideViewPort(zBooleanValue6);
                                listQ7 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th7) {
                                if (th7 instanceof C0342a) {
                                    C0342a c0342a7 = th7;
                                    listQ7 = p100x3.f.q(new Object[]{c0342a7.f8730k, c0342a7.f8731l, c0342a7.f8732m});
                                } else {
                                    listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), A2.j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                                }
                            }
                            jVar.V(listQ7);
                            break;
                        case j.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0350i c0350i9 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            i.c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            i.c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c0350i9.getClass();
                                webSettings8.setDisplayZoomControls(zBooleanValue7);
                                listQ8 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th8) {
                                if (th8 instanceof C0342a) {
                                    C0342a c0342a8 = th8;
                                    listQ8 = p100x3.f.q(new Object[]{c0342a8.f8730k, c0342a8.f8731l, c0342a8.f8732m});
                                } else {
                                    listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), A2.j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                                }
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            C0350i c0350i10 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            i.c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            i.c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c0350i10.getClass();
                                webSettings9.setBuiltInZoomControls(zBooleanValue8);
                                listQ9 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th9) {
                                if (th9 instanceof C0342a) {
                                    C0342a c0342a9 = th9;
                                    listQ9 = p100x3.f.q(new Object[]{c0342a9.f8730k, c0342a9.f8731l, c0342a9.f8732m});
                                } else {
                                    listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), A2.j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                                }
                            }
                            jVar.V(listQ9);
                            break;
                        case 9:
                            C0350i c0350i11 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            i.c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            i.c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c0350i11.getClass();
                                webSettings10.setAllowFileAccess(zBooleanValue9);
                                listQ10 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th10) {
                                if (th10 instanceof C0342a) {
                                    C0342a c0342a10 = th10;
                                    listQ10 = p100x3.f.q(new Object[]{c0342a10.f8730k, c0342a10.f8731l, c0342a10.f8732m});
                                } else {
                                    listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), A2.j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                                }
                            }
                            jVar.V(listQ10);
                            break;
                        case 10:
                            C0350i c0350i12 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            i.c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            i.c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c0350i12.getClass();
                                webSettings11.setAllowContentAccess(zBooleanValue10);
                                listQ11 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th11) {
                                if (th11 instanceof C0342a) {
                                    C0342a c0342a11 = th11;
                                    listQ11 = p100x3.f.q(new Object[]{c0342a11.f8730k, c0342a11.f8731l, c0342a11.f8732m});
                                } else {
                                    listQ11 = p100x3.f.q(new String[]{th11.getClass().getSimpleName(), th11.toString(), A2.j.l("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                                }
                            }
                            jVar.V(listQ11);
                            break;
                        case 11:
                            C0350i c0350i13 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            i.c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            i.c(obj24, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj24).booleanValue();
                            try {
                                c0350i13.getClass();
                                webSettings12.setGeolocationEnabled(zBooleanValue11);
                                listQ12 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th12) {
                                if (th12 instanceof C0342a) {
                                    C0342a c0342a12 = th12;
                                    listQ12 = p100x3.f.q(new Object[]{c0342a12.f8730k, c0342a12.f8731l, c0342a12.f8732m});
                                } else {
                                    listQ12 = p100x3.f.q(new String[]{th12.getClass().getSimpleName(), th12.toString(), A2.j.l("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                                }
                            }
                            jVar.V(listQ12);
                            break;
                        case 12:
                            C0350i c0350i14 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj25 = list13.get(0);
                            i.c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            Object obj26 = list13.get(1);
                            i.c(obj26, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj26).longValue();
                            try {
                                c0350i14.getClass();
                                webSettings13.setTextZoom((int) jLongValue);
                                listQ13 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th13) {
                                if (th13 instanceof C0342a) {
                                    C0342a c0342a13 = th13;
                                    listQ13 = p100x3.f.q(new Object[]{c0342a13.f8730k, c0342a13.f8731l, c0342a13.f8732m});
                                } else {
                                    listQ13 = p100x3.f.q(new String[]{th13.getClass().getSimpleName(), th13.toString(), A2.j.l("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                                }
                            }
                            jVar.V(listQ13);
                            break;
                        case 13:
                            C0350i c0350i15 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj27 = ((List) obj).get(0);
                            i.c(obj27, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj27;
                            try {
                                c0350i15.getClass();
                                listQ14 = p092v3.d.h(webSettings14.getUserAgentString());
                                break;
                            } catch (Throwable th14) {
                                if (th14 instanceof C0342a) {
                                    C0342a c0342a14 = th14;
                                    listQ14 = p100x3.f.q(new Object[]{c0342a14.f8730k, c0342a14.f8731l, c0342a14.f8732m});
                                } else {
                                    listQ14 = p100x3.f.q(new String[]{th14.getClass().getSimpleName(), th14.toString(), A2.j.l("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                                }
                            }
                            jVar.V(listQ14);
                            break;
                        case 14:
                            C0350i c0350i16 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            i.c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            i.c(obj29, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC0358q enumC0358q = (EnumC0358q) obj29;
                            try {
                                c0350i16.getClass();
                                int iOrdinal = enumC0358q.ordinal();
                                if (iOrdinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (iOrdinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (iOrdinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                listQ15 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th15) {
                                if (th15 instanceof C0342a) {
                                    C0342a c0342a15 = th15;
                                    listQ15 = p100x3.f.q(new Object[]{c0342a15.f8730k, c0342a15.f8731l, c0342a15.f8732m});
                                } else {
                                    listQ15 = p100x3.f.q(new String[]{th15.getClass().getSimpleName(), th15.toString(), A2.j.l("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                                }
                            }
                            jVar.V(listQ15);
                            break;
                        case SentryLockReason.ANY /* 15 */:
                            C0350i c0350i17 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            i.c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj31).booleanValue();
                            try {
                                c0350i17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue12);
                                listQ16 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th16) {
                                if (th16 instanceof C0342a) {
                                    C0342a c0342a16 = th16;
                                    listQ16 = p100x3.f.q(new Object[]{c0342a16.f8730k, c0342a16.f8731l, c0342a16.f8732m});
                                } else {
                                    listQ16 = p100x3.f.q(new String[]{th16.getClass().getSimpleName(), th16.toString(), A2.j.l("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16))});
                                }
                            }
                            jVar.V(listQ16);
                            break;
                        default:
                            C0350i c0350i18 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj32 = list16.get(0);
                            i.c(obj32, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj32;
                            Object obj33 = list16.get(1);
                            i.c(obj33, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj33).booleanValue();
                            try {
                                c0350i18.getClass();
                                webSettings17.setSupportMultipleWindows(zBooleanValue13);
                                listQ17 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th17) {
                                if (th17 instanceof C0342a) {
                                    C0342a c0342a17 = th17;
                                    listQ17 = p100x3.f.q(new Object[]{c0342a17.f8730k, c0342a17.f8731l, c0342a17.f8732m});
                                } else {
                                    listQ17 = p100x3.f.q(new String[]{th17.getClass().getSimpleName(), th17.toString(), A2.j.l("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17))});
                                }
                            }
                            jVar.V(listQ17);
                            break;
                    }
                }
            });
        } else {
            bVar15.o(null);
        }
        B2.b bVar16 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setTextZoom", fVar2, (L1.g) null);
        if (c0350i != null) {
            final int i18 = 12;
            bVar16.o(new h3.b() { // from class: u3.C
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    List listQ6;
                    List listQ7;
                    List listQ8;
                    List listQ9;
                    List listQ10;
                    List listQ11;
                    List listQ12;
                    List listQ13;
                    List listQ14;
                    List listQ15;
                    List listQ16;
                    List listQ17;
                    switch (i18) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            i.c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            i.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c0350i2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listQ = p092v3.d.h(null);
                                break;
                            } catch (Throwable th) {
                                if (th instanceof C0342a) {
                                    C0342a c0342a = th;
                                    listQ = p100x3.f.q(new Object[]{c0342a.f8730k, c0342a.f8731l, c0342a.f8732m});
                                } else {
                                    listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), A2.j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                                }
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            i.c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            Object obj5 = list2.get(1);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
                            try {
                                c0350i3.getClass();
                                webSettings2.setJavaScriptEnabled(zBooleanValue2);
                                listQ2 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th2) {
                                if (th2 instanceof C0342a) {
                                    C0342a c0342a2 = th2;
                                    listQ2 = p100x3.f.q(new Object[]{c0342a2.f8730k, c0342a2.f8731l, c0342a2.f8732m});
                                } else {
                                    listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), A2.j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                                }
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            i.c(obj6, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj6;
                            String str = (String) list3.get(1);
                            try {
                                c0350i4.getClass();
                                webSettings3.setUserAgentString(str);
                                listQ3 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th3) {
                                if (th3 instanceof C0342a) {
                                    C0342a c0342a3 = th3;
                                    listQ3 = p100x3.f.q(new Object[]{c0342a3.f8730k, c0342a3.f8731l, c0342a3.f8732m});
                                } else {
                                    listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), A2.j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                                }
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            C0350i c0350i5 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            i.c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            i.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0350i5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(zBooleanValue3);
                                listQ4 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th4) {
                                if (th4 instanceof C0342a) {
                                    C0342a c0342a4 = th4;
                                    listQ4 = p100x3.f.q(new Object[]{c0342a4.f8730k, c0342a4.f8731l, c0342a4.f8732m});
                                } else {
                                    listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), A2.j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                                }
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            C0350i c0350i6 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            i.c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            i.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0350i6.getClass();
                                webSettings5.setSupportZoom(zBooleanValue4);
                                listQ5 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th5) {
                                if (th5 instanceof C0342a) {
                                    C0342a c0342a5 = th5;
                                    listQ5 = p100x3.f.q(new Object[]{c0342a5.f8730k, c0342a5.f8731l, c0342a5.f8732m});
                                } else {
                                    listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), A2.j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                                }
                            }
                            jVar.V(listQ5);
                            break;
                        case j.STRING_FIELD_NUMBER /* 5 */:
                            C0350i c0350i7 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            i.c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            i.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0350i7.getClass();
                                webSettings6.setLoadWithOverviewMode(zBooleanValue5);
                                listQ6 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th6) {
                                if (th6 instanceof C0342a) {
                                    C0342a c0342a6 = th6;
                                    listQ6 = p100x3.f.q(new Object[]{c0342a6.f8730k, c0342a6.f8731l, c0342a6.f8732m});
                                } else {
                                    listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), A2.j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                                }
                            }
                            jVar.V(listQ6);
                            break;
                        case j.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0350i c0350i8 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            i.c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            i.c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c0350i8.getClass();
                                webSettings7.setUseWideViewPort(zBooleanValue6);
                                listQ7 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th7) {
                                if (th7 instanceof C0342a) {
                                    C0342a c0342a7 = th7;
                                    listQ7 = p100x3.f.q(new Object[]{c0342a7.f8730k, c0342a7.f8731l, c0342a7.f8732m});
                                } else {
                                    listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), A2.j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                                }
                            }
                            jVar.V(listQ7);
                            break;
                        case j.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0350i c0350i9 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            i.c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            i.c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c0350i9.getClass();
                                webSettings8.setDisplayZoomControls(zBooleanValue7);
                                listQ8 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th8) {
                                if (th8 instanceof C0342a) {
                                    C0342a c0342a8 = th8;
                                    listQ8 = p100x3.f.q(new Object[]{c0342a8.f8730k, c0342a8.f8731l, c0342a8.f8732m});
                                } else {
                                    listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), A2.j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                                }
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            C0350i c0350i10 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            i.c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            i.c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c0350i10.getClass();
                                webSettings9.setBuiltInZoomControls(zBooleanValue8);
                                listQ9 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th9) {
                                if (th9 instanceof C0342a) {
                                    C0342a c0342a9 = th9;
                                    listQ9 = p100x3.f.q(new Object[]{c0342a9.f8730k, c0342a9.f8731l, c0342a9.f8732m});
                                } else {
                                    listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), A2.j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                                }
                            }
                            jVar.V(listQ9);
                            break;
                        case 9:
                            C0350i c0350i11 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            i.c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            i.c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c0350i11.getClass();
                                webSettings10.setAllowFileAccess(zBooleanValue9);
                                listQ10 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th10) {
                                if (th10 instanceof C0342a) {
                                    C0342a c0342a10 = th10;
                                    listQ10 = p100x3.f.q(new Object[]{c0342a10.f8730k, c0342a10.f8731l, c0342a10.f8732m});
                                } else {
                                    listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), A2.j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                                }
                            }
                            jVar.V(listQ10);
                            break;
                        case 10:
                            C0350i c0350i12 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            i.c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            i.c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c0350i12.getClass();
                                webSettings11.setAllowContentAccess(zBooleanValue10);
                                listQ11 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th11) {
                                if (th11 instanceof C0342a) {
                                    C0342a c0342a11 = th11;
                                    listQ11 = p100x3.f.q(new Object[]{c0342a11.f8730k, c0342a11.f8731l, c0342a11.f8732m});
                                } else {
                                    listQ11 = p100x3.f.q(new String[]{th11.getClass().getSimpleName(), th11.toString(), A2.j.l("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                                }
                            }
                            jVar.V(listQ11);
                            break;
                        case 11:
                            C0350i c0350i13 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            i.c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            i.c(obj24, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj24).booleanValue();
                            try {
                                c0350i13.getClass();
                                webSettings12.setGeolocationEnabled(zBooleanValue11);
                                listQ12 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th12) {
                                if (th12 instanceof C0342a) {
                                    C0342a c0342a12 = th12;
                                    listQ12 = p100x3.f.q(new Object[]{c0342a12.f8730k, c0342a12.f8731l, c0342a12.f8732m});
                                } else {
                                    listQ12 = p100x3.f.q(new String[]{th12.getClass().getSimpleName(), th12.toString(), A2.j.l("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                                }
                            }
                            jVar.V(listQ12);
                            break;
                        case 12:
                            C0350i c0350i14 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj25 = list13.get(0);
                            i.c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            Object obj26 = list13.get(1);
                            i.c(obj26, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj26).longValue();
                            try {
                                c0350i14.getClass();
                                webSettings13.setTextZoom((int) jLongValue);
                                listQ13 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th13) {
                                if (th13 instanceof C0342a) {
                                    C0342a c0342a13 = th13;
                                    listQ13 = p100x3.f.q(new Object[]{c0342a13.f8730k, c0342a13.f8731l, c0342a13.f8732m});
                                } else {
                                    listQ13 = p100x3.f.q(new String[]{th13.getClass().getSimpleName(), th13.toString(), A2.j.l("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                                }
                            }
                            jVar.V(listQ13);
                            break;
                        case 13:
                            C0350i c0350i15 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj27 = ((List) obj).get(0);
                            i.c(obj27, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj27;
                            try {
                                c0350i15.getClass();
                                listQ14 = p092v3.d.h(webSettings14.getUserAgentString());
                                break;
                            } catch (Throwable th14) {
                                if (th14 instanceof C0342a) {
                                    C0342a c0342a14 = th14;
                                    listQ14 = p100x3.f.q(new Object[]{c0342a14.f8730k, c0342a14.f8731l, c0342a14.f8732m});
                                } else {
                                    listQ14 = p100x3.f.q(new String[]{th14.getClass().getSimpleName(), th14.toString(), A2.j.l("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                                }
                            }
                            jVar.V(listQ14);
                            break;
                        case 14:
                            C0350i c0350i16 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            i.c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            i.c(obj29, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC0358q enumC0358q = (EnumC0358q) obj29;
                            try {
                                c0350i16.getClass();
                                int iOrdinal = enumC0358q.ordinal();
                                if (iOrdinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (iOrdinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (iOrdinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                listQ15 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th15) {
                                if (th15 instanceof C0342a) {
                                    C0342a c0342a15 = th15;
                                    listQ15 = p100x3.f.q(new Object[]{c0342a15.f8730k, c0342a15.f8731l, c0342a15.f8732m});
                                } else {
                                    listQ15 = p100x3.f.q(new String[]{th15.getClass().getSimpleName(), th15.toString(), A2.j.l("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                                }
                            }
                            jVar.V(listQ15);
                            break;
                        case SentryLockReason.ANY /* 15 */:
                            C0350i c0350i17 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            i.c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj31).booleanValue();
                            try {
                                c0350i17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue12);
                                listQ16 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th16) {
                                if (th16 instanceof C0342a) {
                                    C0342a c0342a16 = th16;
                                    listQ16 = p100x3.f.q(new Object[]{c0342a16.f8730k, c0342a16.f8731l, c0342a16.f8732m});
                                } else {
                                    listQ16 = p100x3.f.q(new String[]{th16.getClass().getSimpleName(), th16.toString(), A2.j.l("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16))});
                                }
                            }
                            jVar.V(listQ16);
                            break;
                        default:
                            C0350i c0350i18 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj32 = list16.get(0);
                            i.c(obj32, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj32;
                            Object obj33 = list16.get(1);
                            i.c(obj33, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj33).booleanValue();
                            try {
                                c0350i18.getClass();
                                webSettings17.setSupportMultipleWindows(zBooleanValue13);
                                listQ17 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th17) {
                                if (th17 instanceof C0342a) {
                                    C0342a c0342a17 = th17;
                                    listQ17 = p100x3.f.q(new Object[]{c0342a17.f8730k, c0342a17.f8731l, c0342a17.f8732m});
                                } else {
                                    listQ17 = p100x3.f.q(new String[]{th17.getClass().getSimpleName(), th17.toString(), A2.j.l("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17))});
                                }
                            }
                            jVar.V(listQ17);
                            break;
                    }
                }
            });
        } else {
            bVar16.o(null);
        }
        B2.b bVar17 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.WebSettings.getUserAgentString", fVar2, (L1.g) null);
        if (c0350i != null) {
            final int i19 = 13;
            bVar17.o(new h3.b() { // from class: u3.C
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    List listQ6;
                    List listQ7;
                    List listQ8;
                    List listQ9;
                    List listQ10;
                    List listQ11;
                    List listQ12;
                    List listQ13;
                    List listQ14;
                    List listQ15;
                    List listQ16;
                    List listQ17;
                    switch (i19) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            i.c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            i.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c0350i2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listQ = p092v3.d.h(null);
                                break;
                            } catch (Throwable th) {
                                if (th instanceof C0342a) {
                                    C0342a c0342a = th;
                                    listQ = p100x3.f.q(new Object[]{c0342a.f8730k, c0342a.f8731l, c0342a.f8732m});
                                } else {
                                    listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), A2.j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                                }
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            i.c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            Object obj5 = list2.get(1);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
                            try {
                                c0350i3.getClass();
                                webSettings2.setJavaScriptEnabled(zBooleanValue2);
                                listQ2 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th2) {
                                if (th2 instanceof C0342a) {
                                    C0342a c0342a2 = th2;
                                    listQ2 = p100x3.f.q(new Object[]{c0342a2.f8730k, c0342a2.f8731l, c0342a2.f8732m});
                                } else {
                                    listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), A2.j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                                }
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            i.c(obj6, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj6;
                            String str = (String) list3.get(1);
                            try {
                                c0350i4.getClass();
                                webSettings3.setUserAgentString(str);
                                listQ3 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th3) {
                                if (th3 instanceof C0342a) {
                                    C0342a c0342a3 = th3;
                                    listQ3 = p100x3.f.q(new Object[]{c0342a3.f8730k, c0342a3.f8731l, c0342a3.f8732m});
                                } else {
                                    listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), A2.j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                                }
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            C0350i c0350i5 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            i.c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            i.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0350i5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(zBooleanValue3);
                                listQ4 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th4) {
                                if (th4 instanceof C0342a) {
                                    C0342a c0342a4 = th4;
                                    listQ4 = p100x3.f.q(new Object[]{c0342a4.f8730k, c0342a4.f8731l, c0342a4.f8732m});
                                } else {
                                    listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), A2.j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                                }
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            C0350i c0350i6 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            i.c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            i.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0350i6.getClass();
                                webSettings5.setSupportZoom(zBooleanValue4);
                                listQ5 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th5) {
                                if (th5 instanceof C0342a) {
                                    C0342a c0342a5 = th5;
                                    listQ5 = p100x3.f.q(new Object[]{c0342a5.f8730k, c0342a5.f8731l, c0342a5.f8732m});
                                } else {
                                    listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), A2.j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                                }
                            }
                            jVar.V(listQ5);
                            break;
                        case j.STRING_FIELD_NUMBER /* 5 */:
                            C0350i c0350i7 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            i.c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            i.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0350i7.getClass();
                                webSettings6.setLoadWithOverviewMode(zBooleanValue5);
                                listQ6 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th6) {
                                if (th6 instanceof C0342a) {
                                    C0342a c0342a6 = th6;
                                    listQ6 = p100x3.f.q(new Object[]{c0342a6.f8730k, c0342a6.f8731l, c0342a6.f8732m});
                                } else {
                                    listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), A2.j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                                }
                            }
                            jVar.V(listQ6);
                            break;
                        case j.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0350i c0350i8 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            i.c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            i.c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c0350i8.getClass();
                                webSettings7.setUseWideViewPort(zBooleanValue6);
                                listQ7 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th7) {
                                if (th7 instanceof C0342a) {
                                    C0342a c0342a7 = th7;
                                    listQ7 = p100x3.f.q(new Object[]{c0342a7.f8730k, c0342a7.f8731l, c0342a7.f8732m});
                                } else {
                                    listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), A2.j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                                }
                            }
                            jVar.V(listQ7);
                            break;
                        case j.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0350i c0350i9 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            i.c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            i.c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c0350i9.getClass();
                                webSettings8.setDisplayZoomControls(zBooleanValue7);
                                listQ8 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th8) {
                                if (th8 instanceof C0342a) {
                                    C0342a c0342a8 = th8;
                                    listQ8 = p100x3.f.q(new Object[]{c0342a8.f8730k, c0342a8.f8731l, c0342a8.f8732m});
                                } else {
                                    listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), A2.j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                                }
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            C0350i c0350i10 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            i.c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            i.c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c0350i10.getClass();
                                webSettings9.setBuiltInZoomControls(zBooleanValue8);
                                listQ9 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th9) {
                                if (th9 instanceof C0342a) {
                                    C0342a c0342a9 = th9;
                                    listQ9 = p100x3.f.q(new Object[]{c0342a9.f8730k, c0342a9.f8731l, c0342a9.f8732m});
                                } else {
                                    listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), A2.j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                                }
                            }
                            jVar.V(listQ9);
                            break;
                        case 9:
                            C0350i c0350i11 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            i.c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            i.c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c0350i11.getClass();
                                webSettings10.setAllowFileAccess(zBooleanValue9);
                                listQ10 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th10) {
                                if (th10 instanceof C0342a) {
                                    C0342a c0342a10 = th10;
                                    listQ10 = p100x3.f.q(new Object[]{c0342a10.f8730k, c0342a10.f8731l, c0342a10.f8732m});
                                } else {
                                    listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), A2.j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                                }
                            }
                            jVar.V(listQ10);
                            break;
                        case 10:
                            C0350i c0350i12 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            i.c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            i.c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c0350i12.getClass();
                                webSettings11.setAllowContentAccess(zBooleanValue10);
                                listQ11 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th11) {
                                if (th11 instanceof C0342a) {
                                    C0342a c0342a11 = th11;
                                    listQ11 = p100x3.f.q(new Object[]{c0342a11.f8730k, c0342a11.f8731l, c0342a11.f8732m});
                                } else {
                                    listQ11 = p100x3.f.q(new String[]{th11.getClass().getSimpleName(), th11.toString(), A2.j.l("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                                }
                            }
                            jVar.V(listQ11);
                            break;
                        case 11:
                            C0350i c0350i13 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            i.c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            i.c(obj24, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj24).booleanValue();
                            try {
                                c0350i13.getClass();
                                webSettings12.setGeolocationEnabled(zBooleanValue11);
                                listQ12 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th12) {
                                if (th12 instanceof C0342a) {
                                    C0342a c0342a12 = th12;
                                    listQ12 = p100x3.f.q(new Object[]{c0342a12.f8730k, c0342a12.f8731l, c0342a12.f8732m});
                                } else {
                                    listQ12 = p100x3.f.q(new String[]{th12.getClass().getSimpleName(), th12.toString(), A2.j.l("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                                }
                            }
                            jVar.V(listQ12);
                            break;
                        case 12:
                            C0350i c0350i14 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj25 = list13.get(0);
                            i.c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            Object obj26 = list13.get(1);
                            i.c(obj26, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj26).longValue();
                            try {
                                c0350i14.getClass();
                                webSettings13.setTextZoom((int) jLongValue);
                                listQ13 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th13) {
                                if (th13 instanceof C0342a) {
                                    C0342a c0342a13 = th13;
                                    listQ13 = p100x3.f.q(new Object[]{c0342a13.f8730k, c0342a13.f8731l, c0342a13.f8732m});
                                } else {
                                    listQ13 = p100x3.f.q(new String[]{th13.getClass().getSimpleName(), th13.toString(), A2.j.l("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                                }
                            }
                            jVar.V(listQ13);
                            break;
                        case 13:
                            C0350i c0350i15 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj27 = ((List) obj).get(0);
                            i.c(obj27, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj27;
                            try {
                                c0350i15.getClass();
                                listQ14 = p092v3.d.h(webSettings14.getUserAgentString());
                                break;
                            } catch (Throwable th14) {
                                if (th14 instanceof C0342a) {
                                    C0342a c0342a14 = th14;
                                    listQ14 = p100x3.f.q(new Object[]{c0342a14.f8730k, c0342a14.f8731l, c0342a14.f8732m});
                                } else {
                                    listQ14 = p100x3.f.q(new String[]{th14.getClass().getSimpleName(), th14.toString(), A2.j.l("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                                }
                            }
                            jVar.V(listQ14);
                            break;
                        case 14:
                            C0350i c0350i16 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            i.c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            i.c(obj29, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC0358q enumC0358q = (EnumC0358q) obj29;
                            try {
                                c0350i16.getClass();
                                int iOrdinal = enumC0358q.ordinal();
                                if (iOrdinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (iOrdinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (iOrdinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                listQ15 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th15) {
                                if (th15 instanceof C0342a) {
                                    C0342a c0342a15 = th15;
                                    listQ15 = p100x3.f.q(new Object[]{c0342a15.f8730k, c0342a15.f8731l, c0342a15.f8732m});
                                } else {
                                    listQ15 = p100x3.f.q(new String[]{th15.getClass().getSimpleName(), th15.toString(), A2.j.l("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                                }
                            }
                            jVar.V(listQ15);
                            break;
                        case SentryLockReason.ANY /* 15 */:
                            C0350i c0350i17 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            i.c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj31).booleanValue();
                            try {
                                c0350i17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue12);
                                listQ16 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th16) {
                                if (th16 instanceof C0342a) {
                                    C0342a c0342a16 = th16;
                                    listQ16 = p100x3.f.q(new Object[]{c0342a16.f8730k, c0342a16.f8731l, c0342a16.f8732m});
                                } else {
                                    listQ16 = p100x3.f.q(new String[]{th16.getClass().getSimpleName(), th16.toString(), A2.j.l("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16))});
                                }
                            }
                            jVar.V(listQ16);
                            break;
                        default:
                            C0350i c0350i18 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj32 = list16.get(0);
                            i.c(obj32, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj32;
                            Object obj33 = list16.get(1);
                            i.c(obj33, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj33).booleanValue();
                            try {
                                c0350i18.getClass();
                                webSettings17.setSupportMultipleWindows(zBooleanValue13);
                                listQ17 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th17) {
                                if (th17 instanceof C0342a) {
                                    C0342a c0342a17 = th17;
                                    listQ17 = p100x3.f.q(new Object[]{c0342a17.f8730k, c0342a17.f8731l, c0342a17.f8732m});
                                } else {
                                    listQ17 = p100x3.f.q(new String[]{th17.getClass().getSimpleName(), th17.toString(), A2.j.l("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17))});
                                }
                            }
                            jVar.V(listQ17);
                            break;
                    }
                }
            });
        } else {
            bVar17.o(null);
        }
        B2.b bVar18 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setMixedContentMode", fVar2, (L1.g) null);
        if (c0350i == null) {
            bVar18.o(null);
        } else {
            final int i20 = 14;
            bVar18.o(new h3.b() { // from class: u3.C
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    List listQ6;
                    List listQ7;
                    List listQ8;
                    List listQ9;
                    List listQ10;
                    List listQ11;
                    List listQ12;
                    List listQ13;
                    List listQ14;
                    List listQ15;
                    List listQ16;
                    List listQ17;
                    switch (i20) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            i.c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            i.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c0350i2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listQ = p092v3.d.h(null);
                                break;
                            } catch (Throwable th) {
                                if (th instanceof C0342a) {
                                    C0342a c0342a = th;
                                    listQ = p100x3.f.q(new Object[]{c0342a.f8730k, c0342a.f8731l, c0342a.f8732m});
                                } else {
                                    listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), A2.j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                                }
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            i.c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            Object obj5 = list2.get(1);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
                            try {
                                c0350i3.getClass();
                                webSettings2.setJavaScriptEnabled(zBooleanValue2);
                                listQ2 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th2) {
                                if (th2 instanceof C0342a) {
                                    C0342a c0342a2 = th2;
                                    listQ2 = p100x3.f.q(new Object[]{c0342a2.f8730k, c0342a2.f8731l, c0342a2.f8732m});
                                } else {
                                    listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), A2.j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                                }
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            i.c(obj6, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj6;
                            String str = (String) list3.get(1);
                            try {
                                c0350i4.getClass();
                                webSettings3.setUserAgentString(str);
                                listQ3 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th3) {
                                if (th3 instanceof C0342a) {
                                    C0342a c0342a3 = th3;
                                    listQ3 = p100x3.f.q(new Object[]{c0342a3.f8730k, c0342a3.f8731l, c0342a3.f8732m});
                                } else {
                                    listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), A2.j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                                }
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            C0350i c0350i5 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            i.c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            i.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0350i5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(zBooleanValue3);
                                listQ4 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th4) {
                                if (th4 instanceof C0342a) {
                                    C0342a c0342a4 = th4;
                                    listQ4 = p100x3.f.q(new Object[]{c0342a4.f8730k, c0342a4.f8731l, c0342a4.f8732m});
                                } else {
                                    listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), A2.j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                                }
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            C0350i c0350i6 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            i.c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            i.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0350i6.getClass();
                                webSettings5.setSupportZoom(zBooleanValue4);
                                listQ5 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th5) {
                                if (th5 instanceof C0342a) {
                                    C0342a c0342a5 = th5;
                                    listQ5 = p100x3.f.q(new Object[]{c0342a5.f8730k, c0342a5.f8731l, c0342a5.f8732m});
                                } else {
                                    listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), A2.j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                                }
                            }
                            jVar.V(listQ5);
                            break;
                        case j.STRING_FIELD_NUMBER /* 5 */:
                            C0350i c0350i7 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            i.c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            i.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0350i7.getClass();
                                webSettings6.setLoadWithOverviewMode(zBooleanValue5);
                                listQ6 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th6) {
                                if (th6 instanceof C0342a) {
                                    C0342a c0342a6 = th6;
                                    listQ6 = p100x3.f.q(new Object[]{c0342a6.f8730k, c0342a6.f8731l, c0342a6.f8732m});
                                } else {
                                    listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), A2.j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                                }
                            }
                            jVar.V(listQ6);
                            break;
                        case j.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0350i c0350i8 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            i.c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            i.c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c0350i8.getClass();
                                webSettings7.setUseWideViewPort(zBooleanValue6);
                                listQ7 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th7) {
                                if (th7 instanceof C0342a) {
                                    C0342a c0342a7 = th7;
                                    listQ7 = p100x3.f.q(new Object[]{c0342a7.f8730k, c0342a7.f8731l, c0342a7.f8732m});
                                } else {
                                    listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), A2.j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                                }
                            }
                            jVar.V(listQ7);
                            break;
                        case j.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0350i c0350i9 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            i.c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            i.c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c0350i9.getClass();
                                webSettings8.setDisplayZoomControls(zBooleanValue7);
                                listQ8 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th8) {
                                if (th8 instanceof C0342a) {
                                    C0342a c0342a8 = th8;
                                    listQ8 = p100x3.f.q(new Object[]{c0342a8.f8730k, c0342a8.f8731l, c0342a8.f8732m});
                                } else {
                                    listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), A2.j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                                }
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            C0350i c0350i10 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            i.c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            i.c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c0350i10.getClass();
                                webSettings9.setBuiltInZoomControls(zBooleanValue8);
                                listQ9 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th9) {
                                if (th9 instanceof C0342a) {
                                    C0342a c0342a9 = th9;
                                    listQ9 = p100x3.f.q(new Object[]{c0342a9.f8730k, c0342a9.f8731l, c0342a9.f8732m});
                                } else {
                                    listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), A2.j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                                }
                            }
                            jVar.V(listQ9);
                            break;
                        case 9:
                            C0350i c0350i11 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            i.c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            i.c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c0350i11.getClass();
                                webSettings10.setAllowFileAccess(zBooleanValue9);
                                listQ10 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th10) {
                                if (th10 instanceof C0342a) {
                                    C0342a c0342a10 = th10;
                                    listQ10 = p100x3.f.q(new Object[]{c0342a10.f8730k, c0342a10.f8731l, c0342a10.f8732m});
                                } else {
                                    listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), A2.j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                                }
                            }
                            jVar.V(listQ10);
                            break;
                        case 10:
                            C0350i c0350i12 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            i.c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            i.c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c0350i12.getClass();
                                webSettings11.setAllowContentAccess(zBooleanValue10);
                                listQ11 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th11) {
                                if (th11 instanceof C0342a) {
                                    C0342a c0342a11 = th11;
                                    listQ11 = p100x3.f.q(new Object[]{c0342a11.f8730k, c0342a11.f8731l, c0342a11.f8732m});
                                } else {
                                    listQ11 = p100x3.f.q(new String[]{th11.getClass().getSimpleName(), th11.toString(), A2.j.l("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                                }
                            }
                            jVar.V(listQ11);
                            break;
                        case 11:
                            C0350i c0350i13 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            i.c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            i.c(obj24, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj24).booleanValue();
                            try {
                                c0350i13.getClass();
                                webSettings12.setGeolocationEnabled(zBooleanValue11);
                                listQ12 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th12) {
                                if (th12 instanceof C0342a) {
                                    C0342a c0342a12 = th12;
                                    listQ12 = p100x3.f.q(new Object[]{c0342a12.f8730k, c0342a12.f8731l, c0342a12.f8732m});
                                } else {
                                    listQ12 = p100x3.f.q(new String[]{th12.getClass().getSimpleName(), th12.toString(), A2.j.l("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                                }
                            }
                            jVar.V(listQ12);
                            break;
                        case 12:
                            C0350i c0350i14 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj25 = list13.get(0);
                            i.c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            Object obj26 = list13.get(1);
                            i.c(obj26, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj26).longValue();
                            try {
                                c0350i14.getClass();
                                webSettings13.setTextZoom((int) jLongValue);
                                listQ13 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th13) {
                                if (th13 instanceof C0342a) {
                                    C0342a c0342a13 = th13;
                                    listQ13 = p100x3.f.q(new Object[]{c0342a13.f8730k, c0342a13.f8731l, c0342a13.f8732m});
                                } else {
                                    listQ13 = p100x3.f.q(new String[]{th13.getClass().getSimpleName(), th13.toString(), A2.j.l("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                                }
                            }
                            jVar.V(listQ13);
                            break;
                        case 13:
                            C0350i c0350i15 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj27 = ((List) obj).get(0);
                            i.c(obj27, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj27;
                            try {
                                c0350i15.getClass();
                                listQ14 = p092v3.d.h(webSettings14.getUserAgentString());
                                break;
                            } catch (Throwable th14) {
                                if (th14 instanceof C0342a) {
                                    C0342a c0342a14 = th14;
                                    listQ14 = p100x3.f.q(new Object[]{c0342a14.f8730k, c0342a14.f8731l, c0342a14.f8732m});
                                } else {
                                    listQ14 = p100x3.f.q(new String[]{th14.getClass().getSimpleName(), th14.toString(), A2.j.l("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                                }
                            }
                            jVar.V(listQ14);
                            break;
                        case 14:
                            C0350i c0350i16 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            i.c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            i.c(obj29, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC0358q enumC0358q = (EnumC0358q) obj29;
                            try {
                                c0350i16.getClass();
                                int iOrdinal = enumC0358q.ordinal();
                                if (iOrdinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (iOrdinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (iOrdinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                listQ15 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th15) {
                                if (th15 instanceof C0342a) {
                                    C0342a c0342a15 = th15;
                                    listQ15 = p100x3.f.q(new Object[]{c0342a15.f8730k, c0342a15.f8731l, c0342a15.f8732m});
                                } else {
                                    listQ15 = p100x3.f.q(new String[]{th15.getClass().getSimpleName(), th15.toString(), A2.j.l("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                                }
                            }
                            jVar.V(listQ15);
                            break;
                        case SentryLockReason.ANY /* 15 */:
                            C0350i c0350i17 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            i.c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj31).booleanValue();
                            try {
                                c0350i17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue12);
                                listQ16 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th16) {
                                if (th16 instanceof C0342a) {
                                    C0342a c0342a16 = th16;
                                    listQ16 = p100x3.f.q(new Object[]{c0342a16.f8730k, c0342a16.f8731l, c0342a16.f8732m});
                                } else {
                                    listQ16 = p100x3.f.q(new String[]{th16.getClass().getSimpleName(), th16.toString(), A2.j.l("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16))});
                                }
                            }
                            jVar.V(listQ16);
                            break;
                        default:
                            C0350i c0350i18 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj32 = list16.get(0);
                            i.c(obj32, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj32;
                            Object obj33 = list16.get(1);
                            i.c(obj33, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj33).booleanValue();
                            try {
                                c0350i18.getClass();
                                webSettings17.setSupportMultipleWindows(zBooleanValue13);
                                listQ17 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th17) {
                                if (th17 instanceof C0342a) {
                                    C0342a c0342a17 = th17;
                                    listQ17 = p100x3.f.q(new Object[]{c0342a17.f8730k, c0342a17.f8731l, c0342a17.f8732m});
                                } else {
                                    listQ17 = p100x3.f.q(new String[]{th17.getClass().getSimpleName(), th17.toString(), A2.j.l("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17))});
                                }
                            }
                            jVar.V(listQ17);
                            break;
                    }
                }
            });
        }
    }

    public static final Object d0(Z3.q qVar, Z3.q qVar2, Function2 function2) throws Throwable {
        Object c0115o;
        Object objG;
        try {
            K3.u.a(2, function2);
            c0115o = function2.invoke(qVar2, qVar);
        } catch (Throwable th) {
            c0115o = new C0115o(th, false);
        }
        A3.a aVar = A3.a.f67k;
        if (c0115o == aVar || (objG = qVar.G(c0115o)) == AbstractC0121v.d) {
            return aVar;
        }
        if (objG instanceof C0115o) {
            throw ((C0115o) objG).f2391a;
        }
        return AbstractC0121v.l(objG);
    }

    public static boolean e0(byte[] bArr, byte[] bArr2) {
        if (bArr2 != null && bArr.length >= bArr2.length) {
            for (int i4 = 0; i4 < bArr2.length; i4++) {
                if (bArr[i4] == bArr2[i4]) {
                }
            }
            return true;
        }
        return false;
    }

    public static k f(p024f0.m mVar, String str, p024f0.j jVar, int i4) {
        Map map = Collections.EMPTY_MAP;
        Uri uriQ = AbstractC0126a.q(str, jVar.f5289c);
        long j4 = jVar.f5287a;
        long j5 = jVar.f5288b;
        String strC = mVar.c();
        if (strC == null) {
            strC = AbstractC0126a.q(((p024f0.b) mVar.f5294l.get(0)).f5250a, jVar.f5289c).toString();
        }
        String str2 = strC;
        q(uriQ, "The uri must be set.");
        return new k(uriQ, 1, null, f0.f8960q, j4, j5, str2, i4);
    }

    public static final String f0(String str) {
        i.e(str, "<this>");
        Pattern patternCompile = Pattern.compile("(.)(\\p{Upper})");
        i.d(patternCompile, "compile(...)");
        String strReplaceAll = patternCompile.matcher(str).replaceAll("$1_$2");
        i.d(strReplaceAll, "replaceAll(...)");
        Pattern patternCompile2 = Pattern.compile("(.) (.)");
        i.d(patternCompile2, "compile(...)");
        String strReplaceAll2 = patternCompile2.matcher(strReplaceAll).replaceAll("$1_$2");
        i.d(strReplaceAll2, "replaceAll(...)");
        String upperCase = strReplaceAll2.toUpperCase(Locale.ROOT);
        i.d(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        return upperCase;
    }

    public static void g(int i4, String str, boolean z4) {
        if (!z4) {
            throw new IllegalArgumentException(d4.a.A(str, Integer.valueOf(i4)));
        }
    }

    public static long g0(long j4, int i4, long j5, long j6) {
        long j7 = i4;
        String str = X.G.f2730a;
        return j4 + X.G.U((j5 - j6) & 4294967295L, 1000000L, j7, RoundingMode.DOWN);
    }

    public static void h(String str, boolean z4) {
        if (!z4) {
            throw new IllegalArgumentException(String.valueOf(str));
        }
    }

    public static void i(boolean z4) {
        if (!z4) {
            throw new IllegalArgumentException();
        }
    }

    public static ArrayList i0(Throwable th) {
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(th.toString());
        arrayList.add(th.getClass().getSimpleName());
        arrayList.add("Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th));
        return arrayList;
    }

    public static void j(boolean z4, String str, int i4, int i5) {
        if (!z4) {
            throw new IllegalArgumentException(d4.a.A(str, Integer.valueOf(i4), Integer.valueOf(i5)));
        }
    }

    public static ArrayList j0(Throwable th) {
        ArrayList arrayList = new ArrayList(3);
        if (th instanceof p070q3.b) {
            p070q3.b bVar = (p070q3.b) th;
            arrayList.add(bVar.f8046k);
            arrayList.add(bVar.getMessage());
            arrayList.add(null);
            return arrayList;
        }
        arrayList.add(th.toString());
        arrayList.add(th.getClass().getSimpleName());
        arrayList.add("Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th));
        return arrayList;
    }

    public static void k(boolean z4, String str, long j4) {
        if (!z4) {
            throw new IllegalArgumentException(d4.a.A(str, Long.valueOf(j4)));
        }
    }

    public static Object k0(Function2 function2, Object obj, p106z3.c cVar) {
        Object cVar2;
        i.e(function2, "<this>");
        p106z3.h context = cVar.getContext();
        if (context == p106z3.i.f9439k) {
            cVar2 = new A3.b(cVar);
            if (cVar.getContext() != p106z3.i.f9439k) {
                throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext");
            }
        } else {
            cVar2 = new A3.c(cVar, context);
        }
        K3.u.a(2, function2);
        return function2.invoke(obj, cVar2);
    }

    public static void l(boolean z4, String str, long j4, long j5) {
        if (!z4) {
            throw new IllegalArgumentException(d4.a.A(str, Long.valueOf(j4), Long.valueOf(j5)));
        }
    }

    public static void m(boolean z4, String str, Object obj) {
        if (!z4) {
            throw new IllegalArgumentException(d4.a.A(str, obj));
        }
    }

    public static void n(boolean z4, String str, Object obj, Comparable comparable) {
        if (!z4) {
            throw new IllegalArgumentException(d4.a.A(str, obj, comparable));
        }
    }

    public static void o(int i4, int i5) {
        String strA;
        if (i4 < 0 || i4 >= i5) {
            if (i4 < 0) {
                strA = d4.a.A("%s (%s) must not be negative", "index", Integer.valueOf(i4));
            } else {
                if (i5 < 0) {
                    throw new IllegalArgumentException(A2.j.i(i5, "negative size: "));
                }
                strA = d4.a.A("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i4), Integer.valueOf(i5));
            }
            throw new IndexOutOfBoundsException(strA);
        }
    }

    public static void p(S s4) {
        s4.getClass();
    }

    public static void q(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static void r(int i4, int i5) {
        if (i4 < 0 || i4 > i5) {
            throw new IndexOutOfBoundsException(c(i4, i5, "index"));
        }
    }

    public static void s(int i4, int i5, int i6) {
        String strC;
        if (i4 < 0 || i5 < i4 || i5 > i6) {
            if (i4 < 0 || i4 > i6) {
                strC = c(i4, i6, "start index");
            } else {
                strC = (i5 < 0 || i5 > i6) ? c(i5, i6, "end index") : d4.a.A("end index (%s) must not be less than start index (%s)", Integer.valueOf(i5), Integer.valueOf(i4));
            }
            throw new IndexOutOfBoundsException(strC);
        }
    }

    public static void t(String str, boolean z4) {
        if (!z4) {
            throw new IllegalStateException(String.valueOf(str));
        }
    }

    public static void u(boolean z4) {
        if (!z4) {
            throw new IllegalStateException();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void v(ISentryLifecycleToken iSentryLifecycleToken, Throwable th) throws Exception {
        boolean zIsTerminated;
        if (iSentryLifecycleToken != 0) {
            if (th != null) {
                try {
                    A2.j.q(iSentryLifecycleToken);
                    return;
                } catch (Throwable th2) {
                    p093w.j.a(th, th2);
                    return;
                }
            }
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
    }

    public static void w(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e5) {
                throw e5;
            } catch (Exception unused) {
            }
        }
    }

    public static int x(B b5, F0.e eVar, View view, View view2, t tVar, boolean z4) {
        if (tVar.p() == 0 || b5.a() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (z4) {
            return Math.min(eVar.h(), eVar.b(view2) - eVar.c(view));
        }
        ((p054n1.u) view.getLayoutParams()).getClass();
        throw null;
    }

    public static int y(B b5, F0.e eVar, View view, View view2, t tVar, boolean z4) {
        if (tVar.p() == 0 || b5.a() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z4) {
            return b5.a();
        }
        eVar.b(view2);
        eVar.c(view);
        ((p054n1.u) view.getLayoutParams()).getClass();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long[] z(Serializable serializable) {
        if (!(serializable instanceof int[])) {
            if (serializable instanceof long[]) {
                return (long[]) serializable;
            }
            return null;
        }
        int[] iArr = (int[]) serializable;
        long[] jArr = new long[iArr.length];
        for (int i4 = 0; i4 < iArr.length; i4++) {
            jArr[i4] = iArr[i4];
        }
        return jArr;
    }

    public abstract String G(byte[] bArr, int i4, int i5);

    public abstract int H(String str, byte[] bArr, int i4, int i5);

    public abstract f4.a J();

    public abstract J3.a K();

    public abstract Function1 L();

    public abstract g4.m M();

    public void N(int i4) {
        if (i4 == -2) {
            L().invoke(Boolean.TRUE);
        } else if (i4 == -1) {
            L().invoke(Boolean.FALSE);
        } else {
            if (i4 != 1) {
                return;
            }
            K().invoke();
        }
    }

    public abstract void O();

    public abstract boolean P();

    public abstract void X();

    public abstract void Y(f4.a aVar);

    public p013c2.c d(Context context, Looper looper, p011c0.e eVar, Object obj, p013c2.g gVar, p013c2.h hVar) {
        return e(context, looper, eVar, obj, (p017d2.m) gVar, (p017d2.m) hVar);
    }

    public p013c2.c e(Context context, Looper looper, p011c0.e eVar, Object obj, p017d2.m mVar, p017d2.m mVar2) {
        throw new UnsupportedOperationException("buildClient must be implemented");
    }

    public abstract void h0();
}

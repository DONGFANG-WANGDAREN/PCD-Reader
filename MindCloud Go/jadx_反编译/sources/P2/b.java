package P2;

import K3.i;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import h3.m;
import h3.n;
import h3.o;
import h3.p;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import p100x3.f;

/* JADX INFO: loaded from: classes.dex */
public final class b implements n, p018d3.b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Context f1375k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public p f1376l;

    public static String b(byte[] bArr) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        messageDigest.update(bArr);
        byte[] bArrDigest = messageDigest.digest();
        i.b(bArrDigest);
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        char[] cArr2 = new char[bArrDigest.length * 2];
        int length = bArrDigest.length;
        for (int i4 = 0; i4 < length; i4++) {
            byte b5 = bArrDigest[i4];
            int i5 = i4 * 2;
            cArr2[i5] = cArr[(b5 & 255) >>> 4];
            cArr2[i5 + 1] = cArr[b5 & 15];
        }
        return new String(cArr2);
    }

    public final String a(PackageManager packageManager) {
        try {
            if (Build.VERSION.SDK_INT < 28) {
                Context context = this.f1375k;
                i.b(context);
                Signature[] signatureArr = packageManager.getPackageInfo(context.getPackageName(), 64).signatures;
                if (signatureArr != null && signatureArr.length != 0 && f.u(signatureArr) != null) {
                    byte[] byteArray = ((Signature) f.u(signatureArr)).toByteArray();
                    i.d(byteArray, "toByteArray(...)");
                    return b(byteArray);
                }
                return null;
            }
            Context context2 = this.f1375k;
            i.b(context2);
            SigningInfo signingInfo = packageManager.getPackageInfo(context2.getPackageName(), 134217728).signingInfo;
            if (signingInfo == null) {
                return null;
            }
            if (signingInfo.hasMultipleSigners()) {
                Signature[] apkContentsSigners = signingInfo.getApkContentsSigners();
                i.d(apkContentsSigners, "getApkContentsSigners(...)");
                byte[] byteArray2 = ((Signature) f.u(apkContentsSigners)).toByteArray();
                i.d(byteArray2, "toByteArray(...)");
                return b(byteArray2);
            }
            Signature[] signingCertificateHistory = signingInfo.getSigningCertificateHistory();
            i.d(signingCertificateHistory, "getSigningCertificateHistory(...)");
            byte[] byteArray3 = ((Signature) f.u(signingCertificateHistory)).toByteArray();
            i.d(byteArray3, "toByteArray(...)");
            return b(byteArray3);
        } catch (PackageManager.NameNotFoundException | NoSuchAlgorithmException unused) {
            return null;
        }
    }

    @Override // p018d3.b
    public final void onAttachedToEngine(p018d3.a aVar) {
        i.e(aVar, "binding");
        this.f1375k = aVar.f5010a;
        p pVar = new p(aVar.f5011b, "dev.fluttercommunity.plus/package_info");
        this.f1376l = pVar;
        pVar.b(this);
    }

    @Override // p018d3.b
    public final void onDetachedFromEngine(p018d3.a aVar) {
        i.e(aVar, "binding");
        this.f1375k = null;
        p pVar = this.f1376l;
        i.b(pVar);
        pVar.b(null);
        this.f1376l = null;
    }

    @Override // h3.n
    public final void onMethodCall(m mVar, o oVar) {
        String string;
        CharSequence charSequenceLoadLabel;
        i.e(mVar, "call");
        try {
            if (!i.a(mVar.f5976a, "getAll")) {
                ((M2.f) oVar).a();
                return;
            }
            Context context = this.f1375k;
            i.b(context);
            PackageManager packageManager = context.getPackageManager();
            Context context2 = this.f1375k;
            i.b(context2);
            PackageInfo packageInfo = packageManager.getPackageInfo(context2.getPackageName(), 0);
            String strA = a(packageManager);
            Context context3 = this.f1375k;
            i.b(context3);
            PackageManager packageManager2 = context3.getPackageManager();
            Context context4 = this.f1375k;
            i.b(context4);
            String packageName = context4.getPackageName();
            int i4 = Build.VERSION.SDK_INT;
            String initiatingPackageName = i4 >= 30 ? packageManager2.getInstallSourceInfo(packageName).getInitiatingPackageName() : packageManager2.getInstallerPackageName(packageName);
            long j4 = packageInfo.firstInstallTime;
            long j5 = packageInfo.lastUpdateTime;
            HashMap map = new HashMap();
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            String str = "";
            if (applicationInfo == null || (charSequenceLoadLabel = applicationInfo.loadLabel(packageManager)) == null || (string = charSequenceLoadLabel.toString()) == null) {
                string = "";
            }
            map.put("appName", string);
            Context context5 = this.f1375k;
            i.b(context5);
            map.put("packageName", context5.getPackageName());
            String str2 = packageInfo.versionName;
            if (str2 != null) {
                str = str2;
            }
            map.put("version", str);
            map.put("buildNumber", String.valueOf(i4 >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode));
            if (strA != null) {
                map.put("buildSignature", strA);
            }
            if (initiatingPackageName != null) {
                map.put("installerStore", initiatingPackageName);
            }
            map.put("installTime", String.valueOf(j4));
            map.put("updateTime", String.valueOf(j5));
            ((M2.f) oVar).c(map);
        } catch (PackageManager.NameNotFoundException e5) {
            ((M2.f) oVar).b("Name not found", e5.getMessage(), null);
        }
    }
}

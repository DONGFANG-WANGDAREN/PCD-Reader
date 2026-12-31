package O;

import U.C0091p;
import U.G;
import X.AbstractC0126a;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.Build;
import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p006b0.AbstractC0166a;
import p053n0.K;

/* JADX INFO: loaded from: classes.dex */
public final class m implements i, p043k0.j {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Context f1325k;

    public /* synthetic */ m(Context context, byte b5) {
        this.f1325k = context;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0073, code lost:
    
        if (android.os.Build.VERSION.SDK_INT >= 26) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x007a, code lost:
    
        if (android.os.Build.VERSION.SDK_INT >= 34) goto L45;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int g(C0091p c0091p) {
        String str = c0091p.n;
        if (str == null || !G.k(str)) {
            return AbstractC0166a.f(0, 0, 0, 0);
        }
        String str2 = c0091p.n;
        String str3 = X.G.f2730a;
        str2.getClass();
        switch (str2) {
            case "image/avif":
                break;
            case "image/heic":
            case "image/heif":
                break;
            case "image/jpeg":
            case "image/webp":
            case "image/bmp":
            case "image/png":
                return AbstractC0166a.f(4, 0, 0, 0);
        }
        return AbstractC0166a.f(1, 0, 0, 0);
    }

    @Override // p043k0.j
    public p043k0.k a(p011c0.e eVar) {
        Context context;
        int i4 = Build.VERSION.SDK_INT;
        if (i4 < 31 && ((context = this.f1325k) == null || i4 < 28 || !context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen"))) {
            return new L1.g().a(eVar);
        }
        int iH = G.h(((C0091p) eVar.f4419c).n);
        AbstractC0126a.j("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type " + X.G.E(iH));
        p043k0.b bVar = new p043k0.b(iH, 0);
        p043k0.b bVar2 = new p043k0.b(iH, 1);
        p032h0.f fVar = new p032h0.f();
        fVar.f5786l = bVar;
        fVar.f5787m = bVar2;
        fVar.f5785k = true;
        fVar.f5785k = true;
        return fVar.a(eVar);
    }

    @Override // O.i
    public void b(d4.a aVar) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new a("EmojiCompatInitializer", 0));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new A2.c(this, aVar, threadPoolExecutor, 1));
    }

    public void c() {
        this.f1325k.getSharedPreferences("flutter_image_picker_shared_preference", 0).edit().clear().apply();
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r11v2 int, still in use, count: 2, list:
          (r11v2 int) from 0x0031: IF  (r11v2 int) < (100 int)  -> B:72:0x0036 A[HIDDEN] (LINE:50)
          (r11v2 int) from 0x0036: PHI (r11 I:??) = (r11v2 int) binds: [B:10:0x0031] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:133)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    public java.lang.String d(java.lang.String r24, java.lang.Double r25, java.lang.Double r26, int r27) {
        /*
            Method dump skipped, instruction units count: 299
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: O.m.d(java.lang.String, java.lang.Double, java.lang.Double, int):java.lang.String");
    }

    public File e(Bitmap bitmap, Double d, Double d5, int i4, String str) throws IOException {
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, d.intValue(), d5.intValue(), false);
        String strK = A2.j.k("/scaled_", str);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        boolean zHasAlpha = bitmapCreateScaledBitmap.hasAlpha();
        if (zHasAlpha) {
            Log.d("ImageResizer", "image_picker: compressing is not supported for type PNG. Returning the image with original quality");
        }
        bitmapCreateScaledBitmap.compress(zHasAlpha ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG, i4, byteArrayOutputStream);
        File file = new File(this.f1325k.getCacheDir(), strK);
        if (!file.getParentFile().exists()) {
            file.getParentFile().mkdirs();
        }
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        fileOutputStream.write(byteArrayOutputStream.toByteArray());
        fileOutputStream.close();
        return file;
    }

    public void f(ArrayList arrayList, String str, String str2) {
        SharedPreferences.Editor editorEdit = this.f1325k.getSharedPreferences("flutter_image_picker_shared_preference", 0).edit();
        if (arrayList != null) {
            editorEdit.putStringSet("flutter_image_picker_image_path", new HashSet(arrayList));
        }
        if (str != null) {
            editorEdit.putString("flutter_image_picker_error_code", str);
        }
        if (str2 != null) {
            editorEdit.putString("flutter_image_picker_error_message", str2);
        }
        editorEdit.apply();
    }

    public m(Activity activity, K k4) {
        this.f1325k = activity;
    }

    public m(Context context, int i4) {
        switch (i4) {
            case 1:
                context.getClass();
                this.f1325k = context;
                break;
            default:
                this.f1325k = context.getApplicationContext();
                break;
        }
    }
}

package Q2;

import K3.i;
import T3.o;
import X.G;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Log;
import android.util.Pair;
import dev.fluttercommunity.plus.share.SharePlusPendingIntent;
import h3.l;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import p088u3.C0348g;
import p097w3.f;
import p100x3.g;
import p100x3.h;

/* JADX INFO: loaded from: classes.dex */
public final class b implements W0.d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Object f1401k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Object f1402l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Object f1403m;
    public Object n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Object f1404o;

    public b(p012c1.c cVar, HashMap map, HashMap map2, HashMap map3) {
        this.f1401k = cVar;
        this.n = map2;
        this.f1404o = map3;
        this.f1403m = Collections.unmodifiableMap(map);
        TreeSet treeSet = new TreeSet();
        int i4 = 0;
        cVar.d(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i4] = ((Long) it.next()).longValue();
            i4++;
        }
        this.f1402l = jArr;
    }

    public static String c(String str) {
        if (str == null || !o.R(str, "/", false)) {
            return "*";
        }
        String strSubstring = str.substring(0, o.Y(str, "/", 0, false, 6));
        i.d(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static void e(Throwable th) {
        Log.e("WebChromeClientImpl", th.getClass().getSimpleName() + ", Message: " + th.getMessage() + ", Stacktrace: " + Log.getStackTraceString(th));
    }

    @Override // W0.d
    public int a(long j4) {
        long[] jArr = (long[]) this.f1402l;
        int iB = G.b(jArr, j4, false);
        if (iB < jArr.length) {
            return iB;
        }
        return -1;
    }

    public l b() {
        if (((C0348g) this.n) == null) {
            this.n = new C0348g(this);
        }
        C0348g c0348g = (C0348g) this.n;
        i.b(c0348g);
        return c0348g;
    }

    public File d() {
        Context context = (Activity) this.f1402l;
        if (context == null) {
            context = (Context) this.f1401k;
        }
        return new File(context.getCacheDir(), "share_plus");
    }

    public void f(Runnable runnable) {
        Context context = (Context) this.f1401k;
        if (context instanceof Activity) {
            ((Activity) context).runOnUiThread(runnable);
        } else {
            new Handler(Looper.getMainLooper()).post(runnable);
        }
    }

    @Override // W0.d
    public long g(int i4) {
        return ((long[]) this.f1402l)[i4];
    }

    public void h(String str, String str2, boolean z4) {
        Context context = (Context) this.f1401k;
        i.e(str, "text");
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", str);
        if (str2 != null) {
            intent.putExtra("android.intent.extra.SUBJECT", str2);
        }
        Intent intentCreateChooser = z4 ? Intent.createChooser(intent, null, PendingIntent.getBroadcast(context, 0, new Intent(context, (Class<?>) SharePlusPendingIntent.class), ((Number) ((f) this.f1404o).getValue()).intValue() | 134217728).getIntentSender()) : Intent.createChooser(intent, null);
        i.b(intentCreateChooser);
        j(intentCreateChooser, z4);
    }

    public void i(List list, List list2, String str, String str2, boolean z4) {
        boolean zI0;
        Context context = (Context) this.f1401k;
        File fileD = d();
        File[] fileArrListFiles = fileD.listFiles();
        if (fileD.exists() && fileArrListFiles != null && fileArrListFiles.length != 0) {
            for (File file : fileArrListFiles) {
                file.delete();
            }
            fileD.delete();
        }
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            File file2 = new File((String) it.next());
            try {
                String canonicalPath = file2.getCanonicalPath();
                i.b(canonicalPath);
                String canonicalPath2 = d().getCanonicalPath();
                i.d(canonicalPath2, "getCanonicalPath(...)");
                zI0 = o.i0(canonicalPath, canonicalPath2);
            } catch (IOException unused) {
                zI0 = false;
            }
            if (zI0) {
                throw new IOException("Shared file can not be located in '" + d().getCanonicalPath() + '\'');
            }
            File fileD2 = d();
            if (!fileD2.exists()) {
                fileD2.mkdirs();
            }
            File file3 = new File(fileD2, file2.getName());
            if (!file2.exists()) {
                throw new G3.a(file2, null, "The source file doesn't exist.");
            }
            if (file3.exists() && !file3.delete()) {
                throw new G3.a(file2, file3, "Tried to overwrite the destination, but failed to delete it.");
            }
            if (!file2.isDirectory()) {
                File parentFile = file3.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                FileInputStream fileInputStream = new FileInputStream(file2);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file3);
                    try {
                        byte[] bArr = new byte[8192];
                        for (int i4 = fileInputStream.read(bArr); i4 >= 0; i4 = fileInputStream.read(bArr)) {
                            fileOutputStream.write(bArr, 0, i4);
                        }
                        fileOutputStream.close();
                        fileInputStream.close();
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            k2.a.i(fileOutputStream, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        k2.a.i(fileInputStream, th3);
                        throw th4;
                    }
                }
            } else if (!file3.mkdirs()) {
                throw new G3.c(file2, file3, "Failed to create target directory.");
            }
            Context context2 = (Activity) this.f1402l;
            if (context2 == null) {
                context2 = context;
            }
            arrayList.add(p081t.b.d(context2, (String) ((f) this.n).getValue(), file3));
        }
        Intent intent = new Intent();
        if (arrayList.isEmpty()) {
            if (!(str == null || o.a0(str))) {
                h(str, str2, z4);
                return;
            }
        }
        String str3 = "*/*";
        if (arrayList.size() == 1) {
            str3 = list2 == null || list2.isEmpty() ? "*/*" : (String) g.r(list2);
            intent.setAction("android.intent.action.SEND");
            intent.setType(str3);
            intent.putExtra("android.intent.extra.STREAM", (Parcelable) g.r(arrayList));
        } else {
            intent.setAction("android.intent.action.SEND_MULTIPLE");
            if (!(list2 != null ? list2.isEmpty() : true)) {
                i.b(list2);
                if (list2.size() != 1) {
                    String strConcat = (String) g.r(list2);
                    int iN = h.n(list2);
                    if (1 > iN) {
                        str3 = strConcat;
                        break;
                    }
                    int i5 = 1;
                    while (true) {
                        if (!i.a(strConcat, list2.get(i5))) {
                            if (!c(strConcat).equals(c((String) list2.get(i5)))) {
                                break;
                            } else {
                                strConcat = c((String) list2.get(i5)).concat("/*");
                            }
                        }
                        if (i5 == iN) {
                            str3 = strConcat;
                            break;
                        }
                        i5++;
                    }
                } else {
                    str3 = (String) g.r(list2);
                }
            }
            intent.setType(str3);
            intent.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
        }
        if (str != null) {
            intent.putExtra("android.intent.extra.TEXT", str);
        }
        if (str2 != null) {
            intent.putExtra("android.intent.extra.SUBJECT", str2);
        }
        intent.addFlags(1);
        Intent intentCreateChooser = z4 ? Intent.createChooser(intent, null, PendingIntent.getBroadcast(context, 0, new Intent(context, (Class<?>) SharePlusPendingIntent.class), ((Number) ((f) this.f1404o).getValue()).intValue() | 134217728).getIntentSender()) : Intent.createChooser(intent, null);
        Context context3 = (Activity) this.f1402l;
        if (context3 == null) {
            context3 = context;
        }
        List<ResolveInfo> listQueryIntentActivities = context3.getPackageManager().queryIntentActivities(intentCreateChooser, 65536);
        i.d(listQueryIntentActivities, "queryIntentActivities(...)");
        Iterator<T> it2 = listQueryIntentActivities.iterator();
        while (it2.hasNext()) {
            String str4 = ((ResolveInfo) it2.next()).activityInfo.packageName;
            Iterator<? extends Parcelable> it3 = arrayList.iterator();
            while (it3.hasNext()) {
                Uri uri = (Uri) it3.next();
                Context context4 = (Activity) this.f1402l;
                if (context4 == null) {
                    context4 = context;
                }
                context4.grantUriPermission(str4, uri, 3);
            }
        }
        i.b(intentCreateChooser);
        j(intentCreateChooser, z4);
    }

    public void j(Intent intent, boolean z4) {
        M2.f fVar;
        Activity activity = (Activity) this.f1402l;
        if (activity != null) {
            if (z4) {
                activity.startActivityForResult(intent, 22643);
                return;
            } else {
                activity.startActivity(intent);
                return;
            }
        }
        intent.addFlags(268435456);
        if (z4) {
            d dVar = (d) this.f1403m;
            if (dVar.f1409l.compareAndSet(false, true) && (fVar = dVar.f1408k) != null) {
                fVar.c("dev.fluttercommunity.plus/share/unavailable");
                dVar.f1408k = null;
            }
        }
        ((Context) this.f1401k).startActivity(intent);
    }

    @Override // W0.d
    public List r(long j4) {
        p012c1.c cVar = (p012c1.c) this.f1401k;
        Map map = (Map) this.f1403m;
        HashMap map2 = (HashMap) this.n;
        HashMap map3 = (HashMap) this.f1404o;
        ArrayList<Pair> arrayList = new ArrayList();
        cVar.g(j4, cVar.f4480h, arrayList);
        TreeMap treeMap = new TreeMap();
        cVar.i(j4, false, cVar.f4480h, treeMap);
        cVar.h(j4, map, map2, cVar.f4480h, treeMap);
        ArrayList arrayList2 = new ArrayList();
        for (Pair pair : arrayList) {
            String str = (String) map3.get(pair.second);
            if (str != null) {
                byte[] bArrDecode = Base64.decode(str, 0);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                p012c1.f fVar = (p012c1.f) map2.get(pair.first);
                fVar.getClass();
                arrayList2.add(new W.b(null, null, null, bitmapDecodeByteArray, fVar.f4499c, 0, fVar.f4500e, fVar.f4498b, 0, Integer.MIN_VALUE, -3.4028235E38f, fVar.f4501f, fVar.g, false, -16777216, fVar.f4504j, 0.0f, 0));
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            p012c1.f fVar2 = (p012c1.f) map2.get(entry.getKey());
            fVar2.getClass();
            W.a aVar = (W.a) entry.getValue();
            CharSequence charSequence = aVar.f2501a;
            charSequence.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
            for (p012c1.a aVar2 : (p012c1.a[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), p012c1.a.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(aVar2), spannableStringBuilder.getSpanEnd(aVar2), (CharSequence) "");
            }
            for (int i4 = 0; i4 < spannableStringBuilder.length(); i4++) {
                if (spannableStringBuilder.charAt(i4) == ' ') {
                    int i5 = i4 + 1;
                    int i6 = i5;
                    while (i6 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i6) == ' ') {
                        i6++;
                    }
                    int i7 = i6 - i5;
                    if (i7 > 0) {
                        spannableStringBuilder.delete(i4, i7 + i4);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
                spannableStringBuilder.delete(0, 1);
            }
            for (int i8 = 0; i8 < spannableStringBuilder.length() - 1; i8++) {
                if (spannableStringBuilder.charAt(i8) == '\n') {
                    int i9 = i8 + 1;
                    if (spannableStringBuilder.charAt(i9) == ' ') {
                        spannableStringBuilder.delete(i9, i8 + 2);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == ' ') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            for (int i10 = 0; i10 < spannableStringBuilder.length() - 1; i10++) {
                if (spannableStringBuilder.charAt(i10) == ' ') {
                    int i11 = i10 + 1;
                    if (spannableStringBuilder.charAt(i11) == '\n') {
                        spannableStringBuilder.delete(i10, i11);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == '\n') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            float f3 = fVar2.f4499c;
            int i12 = fVar2.d;
            aVar.f2504e = f3;
            aVar.f2505f = i12;
            aVar.g = fVar2.f4500e;
            aVar.f2506h = fVar2.f4498b;
            aVar.f2510l = fVar2.f4501f;
            float f5 = fVar2.f4503i;
            int i13 = fVar2.f4502h;
            aVar.f2509k = f5;
            aVar.f2508j = i13;
            aVar.f2513p = fVar2.f4504j;
            arrayList2.add(aVar.a());
        }
        return arrayList2;
    }

    @Override // W0.d
    public int x() {
        return ((long[]) this.f1402l).length;
    }
}

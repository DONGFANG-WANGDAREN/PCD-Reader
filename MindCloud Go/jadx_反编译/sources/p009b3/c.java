package p009b3;

import C1.i;
import W2.w;
import X2.e;
import X2.f;
import android.app.ActivityManager;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import android.util.DisplayMetrics;
import android.util.Log;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.view.C;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import p008b2.g;
import p092v3.a;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f4359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4360b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f4361c;
    public Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f4362e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f4363f;
    public Object g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f4364h;

    public static String c(Context context, String str) throws IOException {
        File file = new File(str);
        try {
            String canonicalPath = file.getCanonicalPath();
            boolean zStartsWith = canonicalPath.startsWith(context.getApplicationContext().getFilesDir().getCanonicalPath() + File.separator);
            boolean zEndsWith = canonicalPath.endsWith(".so");
            if (zStartsWith && zEndsWith) {
                return canonicalPath;
            }
            Log.e("FlutterLoader", "External path " + canonicalPath + " rejected; not overriding aot-shared-library-name.");
            return null;
        } catch (IOException unused) {
            Log.e("FlutterLoader", "External path " + file.getPath() + " is not a valid path. Please ensure this shared AOT library exists.");
            return null;
        }
    }

    public static void d(Context context, String str, ArrayList arrayList) {
        String strC;
        try {
            strC = c(context, str);
        } catch (IOException e5) {
            Log.e("FlutterLoader", "Error while validating AOT shared library name flag: " + str, e5);
            strC = null;
        }
        if (strC != null) {
            arrayList.add(0, f.f2938a.f2935a + strC);
            return;
        }
        Log.e("FlutterLoader", "Skipping unsafe AOT shared library name flag: " + str + ". Please ensure that the library is vetted and placed in your application's internal storage.");
    }

    public void a(Context context, String[] strArr) {
        boolean z4;
        boolean z5;
        Iterator it;
        if (this.f4360b) {
            return;
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new IllegalStateException("ensureInitializationComplete must be called on the main thread");
        }
        if (((g) this.d) == null) {
            throw new IllegalStateException("ensureInitializationComplete must be called after startInitialization");
        }
        try {
            a.b("FlutterLoader#ensureInitializationComplete");
            try {
                b bVar = (b) ((Future) this.f4364h).get();
                ArrayList arrayList = new ArrayList();
                arrayList.add("--icu-symbol-prefix=_binary_icudtl_dat");
                arrayList.add("--icu-native-lib-path=" + ((String) ((i) this.f4362e).n) + File.separator + "libflutter.so");
                Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                if (bundle != null) {
                    z4 = false;
                    z5 = false;
                    for (Iterator it2 = f.f2946k.iterator(); it2.hasNext(); it2 = it) {
                        e eVar = (e) it2.next();
                        String str = eVar.f2936b;
                        if (!bundle.containsKey(str)) {
                            it = it2;
                        } else if (eVar == f.f2944i) {
                            Log.w("FlutterLoader", "For testing purposes only: test flag specified in the manifest was loaded by the FlutterLoader.");
                            it = it2;
                        } else {
                            if (f.f2947l.contains(eVar)) {
                                throw new IllegalArgumentException(str + " is disabled and no longer allowed. Please remove this flag from your application manifest.");
                            }
                            w wVar = f.f2948m;
                            if (((e) wVar.get(eVar)) != null) {
                                StringBuilder sb = new StringBuilder();
                                it = it2;
                                sb.append("If you are trying to specify ");
                                sb.append(str);
                                sb.append(" in your application manifest, please make sure to use the new metadata key name: ");
                                sb.append(((e) wVar.get(eVar)).f2936b);
                                Log.w("FlutterLoader", sb.toString());
                            } else {
                                it = it2;
                                if (!eVar.f2937c) {
                                    Log.e("FlutterLoader", "Flag with metadata key " + str + " is not allowed in release builds and will be ignored if specified in the application manifest or via the command line.");
                                }
                            }
                            if (eVar == f.f2941e) {
                                z4 = true;
                            } else if (eVar == f.f2945j) {
                                z5 = true;
                            } else {
                                e eVar2 = f.f2943h;
                                if (eVar == eVar2) {
                                    this.f4359a = bundle.getBoolean(eVar2.f2936b, false);
                                } else if (eVar == f.f2938a || eVar == f.f2939b) {
                                    String string = bundle.getString(str);
                                    if (string == null) {
                                        Log.e("FlutterLoader", "Flag " + str + " was specified with an empty path. Please specify a path to the desired AOT shared library.");
                                    } else {
                                        d(context, string, arrayList);
                                    }
                                }
                            }
                            String str2 = eVar.f2935a;
                            if (str2.endsWith("=")) {
                                Object obj = bundle.get(str);
                                String string2 = obj != null ? obj.toString() : null;
                                if (string2 == null) {
                                    Log.e("FlutterLoader", "Flag with metadata key " + str + " requires a value, but no value was found. Please specify a value.");
                                } else {
                                    arrayList.add(str2 + string2);
                                }
                            } else if (bundle.getBoolean(str, false)) {
                                arrayList.add(str2);
                            }
                        }
                    }
                } else {
                    z4 = false;
                    z5 = false;
                }
                if (strArr != null) {
                    for (String str3 : strArr) {
                        e eVarA = f.a(str3);
                        if (eVarA == null) {
                            arrayList.add(str3);
                        } else if (eVarA.equals(f.f2944i)) {
                            Log.w("FlutterLoader", "For testing purposes only: test flag specified on the command line was loaded by the FlutterLoader.");
                        } else {
                            e eVar3 = f.f2938a;
                            if (eVarA.equals(eVar3) || eVarA.equals(f.f2939b)) {
                                d(context, str3.substring(eVar3.f2935a.length()), arrayList);
                            } else if (eVarA.f2937c) {
                                arrayList.add(str3);
                            } else {
                                Log.e("FlutterLoader", "Command line argument " + str3 + " is not allowed in release builds and will be ignored if specified in the application manifest or via the command line.");
                            }
                        }
                    }
                }
                StringBuilder sb2 = new StringBuilder();
                e eVar4 = f.f2938a;
                sb2.append(eVar4.f2935a);
                sb2.append((String) ((i) this.f4362e).f205l);
                arrayList.add(sb2.toString());
                arrayList.add(eVar4.f2935a + ((String) ((i) this.f4362e).n) + File.separator + ((String) ((i) this.f4362e).f205l));
                StringBuilder sb3 = new StringBuilder();
                sb3.append("--cache-dir-path=");
                sb3.append(bVar.f4358b);
                arrayList.add(sb3.toString());
                Objects.requireNonNull((i) this.f4362e);
                StringBuilder sb4 = new StringBuilder();
                sb4.append("--domain-network-policy=");
                Objects.requireNonNull((i) this.f4362e);
                sb4.append("");
                arrayList.add(sb4.toString());
                ((g) this.d).getClass();
                if (!z4) {
                    ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
                    ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                    activityManager.getMemoryInfo(memoryInfo);
                    arrayList.add(f.f2941e.f2935a + ((int) ((memoryInfo.totalMem / 1000000.0d) / 2.0d)));
                }
                DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                arrayList.add("--resource-cache-max-bytes-threshold=" + (displayMetrics.widthPixels * displayMetrics.heightPixels * 48));
                arrayList.add("--prefetched-default-font-manager");
                if (!z5) {
                    arrayList.add(f.f2945j.f2935a + "true");
                }
                ((FlutterJNI) this.f4363f).init(context, (String[]) arrayList.toArray(new String[0]), null, bVar.f4357a, bVar.f4358b, SystemClock.uptimeMillis() - this.f4361c, Build.VERSION.SDK_INT);
                this.f4360b = true;
                Trace.endSection();
            } catch (Throwable th) {
                try {
                    Trace.endSection();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        } catch (Exception e5) {
            Log.e("FlutterLoader", "Flutter initialization failed.", e5);
            throw new RuntimeException(e5);
        }
    }

    public String b(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append((String) ((i) this.f4362e).f206m);
        return p066q.a.f(sb, File.separator, str);
    }

    public void e(Context context) {
        g gVar = new g(20);
        if (((g) this.d) != null) {
            return;
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new IllegalStateException("startInitialization must be called on the main thread");
        }
        a.b("FlutterLoader#startInitialization");
        try {
            Context applicationContext = context.getApplicationContext();
            this.d = gVar;
            this.f4361c = SystemClock.uptimeMillis();
            this.f4362e = k2.a.x(applicationContext);
            C cA = C.a((DisplayManager) applicationContext.getSystemService("display"), (FlutterJNI) this.f4363f);
            cA.f6417b.setAsyncWaitForVsyncDelegate(cA.d);
            this.f4364h = ((ExecutorService) this.g).submit(new a(this, applicationContext));
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}

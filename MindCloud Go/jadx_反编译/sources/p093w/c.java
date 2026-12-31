package p093w;

import B.b;
import B.f;
import B.j;
import T0.g;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.text.PositionedGlyphs;
import android.graphics.text.TextRunShaper;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Log;
import io.flutter.view.h;
import io.sentry.ProfilingTraceData;
import io.sentry.android.ndk.a;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p043k0.o;
import p057o.i;
import p089v.d;
import p089v.e;
import u1.n;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f9025a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i f9026b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Paint f9027c;

    static {
        Trace.beginSection(V.i.M("TypefaceCompat static init"));
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 31) {
            f9025a = new i();
        } else if (i4 >= 29) {
            f9025a = new h();
        } else if (i4 >= 28) {
            f9025a = new g();
        } else if (i4 >= 26) {
            f9025a = new f();
        } else {
            Method method = e.f9034c;
            if (method == null) {
                Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
            }
            if (method != null) {
                f9025a = new e();
            } else {
                f9025a = new d();
            }
        }
        f9026b = new i(16);
        f9027c = null;
        Trace.endSection();
    }

    public static Typeface a(Context context, d dVar, Resources resources, int i4, String str, int i5, int i6, g gVar) {
        Typeface typefaceE;
        Typeface typefaceBuild;
        FontFamily fontFamilyBuild;
        int i7 = 22;
        if (dVar instanceof p089v.g) {
            p089v.g gVar2 = (p089v.g) dVar;
            String str2 = gVar2.d;
            typefaceE = null;
            int i8 = 1;
            int i9 = 0;
            if (TextUtils.isEmpty(str2) || (typefaceBuild = c(str2)) == null) {
                ArrayList arrayList = gVar2.f8811a;
                if (arrayList.size() != 1) {
                    if (Build.VERSION.SDK_INT >= 31) {
                        int i10 = 0;
                        while (true) {
                            if (i10 >= arrayList.size()) {
                                Typeface.CustomFallbackBuilder customFallbackBuilderA = null;
                                int i11 = 0;
                                while (true) {
                                    if (i11 < arrayList.size()) {
                                        f fVar = (f) arrayList.get(i11);
                                        if (i11 == arrayList.size() - 1 && TextUtils.isEmpty(fVar.f84f)) {
                                            customFallbackBuilderA.setSystemFallback(fVar.f83e);
                                        } else {
                                            String str3 = fVar.f83e;
                                            String str4 = fVar.f84f;
                                            Font fontD = d(c(str3));
                                            if (fontD == null) {
                                                Log.w("TypefaceCompat", "Unable identify the primary font for " + fVar.f83e + ". Falling back to provider font.");
                                            } else {
                                                if (TextUtils.isEmpty(str4)) {
                                                    fontFamilyBuild = o.e(fontD).build();
                                                } else {
                                                    try {
                                                        o.p();
                                                        o.r();
                                                        fontFamilyBuild = o.e(h.d(fontD).setFontVariationSettings(str4).build()).build();
                                                    } catch (IOException unused) {
                                                        Log.e("TypefaceCompat", "Failed to clone Font instance. Fall back to provider font.");
                                                    }
                                                }
                                                if (customFallbackBuilderA == null) {
                                                    customFallbackBuilderA = o.a(fontFamilyBuild);
                                                } else {
                                                    customFallbackBuilderA.addCustomFallback(fontFamilyBuild);
                                                }
                                                i11++;
                                            }
                                        }
                                    }
                                    typefaceBuild = customFallbackBuilderA.build();
                                    break;
                                }
                            }
                            if (c(((f) arrayList.get(i10)).f83e) != null) {
                                i10++;
                            }
                            typefaceBuild = null;
                            break;
                        }
                    }
                    typefaceBuild = null;
                    break;
                }
                typefaceBuild = c(((f) arrayList.get(0)).f83e);
            }
            if (typefaceBuild != null) {
                new Handler(Looper.getMainLooper()).post(new a(i7, gVar, typefaceBuild));
                f9026b.b(b(resources, i4, str, i5, i6), typefaceBuild);
                return typefaceBuild;
            }
            boolean z4 = gVar2.f8813c == 0;
            int i12 = gVar2.f8812b;
            Handler handler = new Handler(Looper.getMainLooper());
            n nVar = new n();
            nVar.f8656a = gVar;
            ArrayList arrayList2 = gVar2.f8811a;
            A.d dVar2 = new A.d(handler, 1);
            T2.d dVar3 = new T2.d(2, nVar, dVar2);
            if (!z4) {
                String strA = j.a(i6, arrayList2);
                Typeface typeface = (Typeface) j.f93a.a(strA);
                if (typeface != null) {
                    dVar2.execute(new B.a(i9, nVar, typeface));
                    typefaceE = typeface;
                } else {
                    B.h hVar = new B.h(i9, dVar3);
                    synchronized (j.f95c) {
                        try {
                            p057o.j jVar = j.d;
                            ArrayList arrayList3 = (ArrayList) jVar.get(strA);
                            if (arrayList3 != null) {
                                arrayList3.add(hVar);
                            } else {
                                ArrayList arrayList4 = new ArrayList();
                                arrayList4.add(hVar);
                                jVar.put(strA, arrayList4);
                                B.g gVar3 = new B.g(strA, context, arrayList2, i6, 1);
                                ThreadPoolExecutor threadPoolExecutor = j.f94b;
                                B.h hVar2 = new B.h(i8, strA);
                                Handler handler2 = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                                B.o oVar = new B.o();
                                oVar.f104k = gVar3;
                                oVar.f105l = hVar2;
                                oVar.f106m = handler2;
                                threadPoolExecutor.execute(oVar);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } else {
                if (arrayList2.size() > 1) {
                    throw new IllegalArgumentException("Fallbacks with blocking fetches are not supported for performance reasons");
                }
                f fVar2 = (f) arrayList2.get(0);
                i iVar = j.f93a;
                ArrayList arrayList5 = new ArrayList(1);
                Object obj = new Object[]{fVar2}[0];
                Objects.requireNonNull(obj);
                arrayList5.add(obj);
                String strA2 = j.a(i6, Collections.unmodifiableList(arrayList5));
                Typeface typeface2 = (Typeface) j.f93a.a(strA2);
                if (typeface2 != null) {
                    dVar2.execute(new B.a(i9, nVar, typeface2));
                    typefaceE = typeface2;
                } else if (i12 == -1) {
                    ArrayList arrayList6 = new ArrayList(1);
                    Object obj2 = new Object[]{fVar2}[0];
                    Objects.requireNonNull(obj2);
                    arrayList6.add(obj2);
                    B.i iVarB = j.b(strA2, context, Collections.unmodifiableList(arrayList6), i6);
                    dVar3.t(iVarB);
                    typefaceE = iVarB.f91a;
                } else {
                    try {
                        try {
                            try {
                                try {
                                    B.i iVar2 = (B.i) j.f94b.submit(new B.g(strA2, context, fVar2, i6, 0)).get(i12, TimeUnit.MILLISECONDS);
                                    dVar3.t(iVar2);
                                    typefaceE = iVar2.f91a;
                                } catch (ExecutionException e5) {
                                    throw new RuntimeException(e5);
                                }
                            } catch (TimeoutException unused2) {
                                throw new InterruptedException(ProfilingTraceData.TRUNCATION_REASON_TIMEOUT);
                            }
                        } catch (InterruptedException e6) {
                            throw e6;
                        }
                    } catch (InterruptedException unused3) {
                        ((A.d) dVar3.f2006m).execute(new b((n) dVar3.f2005l, -3));
                    }
                }
            }
        } else {
            typefaceE = f9025a.e(context, (e) dVar, resources, i6);
            if (typefaceE != null) {
                new Handler(Looper.getMainLooper()).post(new a(i7, gVar, typefaceE));
            } else {
                gVar.b();
            }
        }
        if (typefaceE != null) {
            f9026b.b(b(resources, i4, str, i5, i6), typefaceE);
        }
        return typefaceE;
    }

    public static String b(Resources resources, int i4, String str, int i5, int i6) {
        return resources.getResourcePackageName(i4) + '-' + str + '-' + i5 + '-' + i4 + '-' + i6;
    }

    public static Typeface c(String str) {
        if (str != null && !str.isEmpty()) {
            Typeface typefaceCreate = Typeface.create(str, 0);
            Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
            if (typefaceCreate != null && !typefaceCreate.equals(typefaceCreate2)) {
                return typefaceCreate;
            }
        }
        return null;
    }

    public static Font d(Typeface typeface) {
        if (f9027c == null) {
            f9027c = new Paint();
        }
        f9027c.setTextSize(10.0f);
        f9027c.setTypeface(typeface);
        PositionedGlyphs positionedGlyphsShapeTextRun = TextRunShaper.shapeTextRun((CharSequence) " ", 0, 1, 0, 1, 0.0f, 0.0f, false, f9027c);
        if (positionedGlyphsShapeTextRun.glyphCount() == 0) {
            return null;
        }
        return positionedGlyphsShapeTextRun.getFont(0);
    }
}

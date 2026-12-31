package C1;

import C1.i;
import E.AbstractC0004e;
import E.AbstractC0009j;
import E.AbstractC0018t;
import U.C0088m;
import U.C0090o;
import U.C0091p;
import V.t;
import W2.u;
import W2.v;
import X.E;
import X.s;
import android.app.Activity;
import android.app.ActivityOptions;
import android.app.Notification;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.media.LoudnessCodecController;
import android.media.MediaCodec;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.LocaleList;
import android.os.Looper;
import android.text.Selection;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.core.graphics.drawable.IconCompat;
import androidx.recyclerview.widget.RecyclerView;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.plugins.urllauncher.WebViewActivity;
import io.sentry.SentryLockReason;
import java.io.BufferedReader;
import java.io.EOFException;
import java.io.IOException;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.IntConsumer;
import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;
import org.xmlpull.v1.XmlPullParserException;
import p000a.a;
import p006b0.C0171f;
import p006b0.C0172g;
import p006b0.D;
import p015d0.w;
import p017d2.j;
import p028g1.z;
import p054n1.AbstractC0291a;
import p065p3.C0305e;
import p065p3.C0307g;
import p065p3.InterfaceC0306f;
import p065p3.J;
import p065p3.K;
import p065p3.M;
import p072r0.U;
import p072r0.l0;
import p091v2.F;
import p091v2.G;
import p091v2.I;
import p104z0.o;
import p104z0.q;
import p104z0.r;

/* JADX INFO: loaded from: classes.dex */
public final class i implements h3.h, W0.d, z, h3.d, InterfaceC0306f, X3.d {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static i f203o;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f204k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Object f205l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Object f206m;
    public Object n;

    public /* synthetic */ i(int i4, boolean z4) {
        this.f204k = i4;
    }

    public static Bundle D(Map map) {
        Bundle bundle = new Bundle();
        for (String str : map.keySet()) {
            bundle.putString(str, (String) map.get(str));
        }
        return bundle;
    }

    public static i O() {
        if (f203o == null) {
            L1.g gVar = new L1.g();
            V2.a aVar = new V2.a();
            aVar.f2498a = 0;
            ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool(aVar);
            FlutterJNI flutterJNI = new FlutterJNI();
            p009b3.c cVar = new p009b3.c();
            cVar.f4359a = false;
            cVar.f4360b = false;
            cVar.f4363f = flutterJNI;
            cVar.g = executorServiceNewCachedThreadPool;
            i iVar = new i(3, false);
            iVar.f205l = cVar;
            iVar.f206m = gVar;
            iVar.n = executorServiceNewCachedThreadPool;
            f203o = iVar;
        }
        return f203o;
    }

    public static i R(Context context, AttributeSet attributeSet, int[] iArr, int i4) {
        return new i(context, context.obtainStyledAttributes(attributeSet, iArr, i4, 0));
    }

    public static void c0(h3.f fVar, final i iVar) {
        p070q3.c cVar = p070q3.c.d;
        B2.b bVar = new B2.b(fVar, "dev.flutter.pigeon.url_launcher_android.UrlLauncherApi.canLaunchUrl", cVar, (L1.g) null);
        if (iVar != null) {
            final int i4 = 0;
            bVar.o(new h3.b(iVar) { // from class: q3.d

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                public final /* synthetic */ i f8048l;

                {
                    this.f8048l = iVar;
                }

                @Override // h3.b
                public final void c(Object obj, j jVar) {
                    switch (i4) {
                        case 0:
                            i iVar2 = this.f8048l;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, iVar2.z((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th) {
                                arrayList = a.j0(th);
                            }
                            jVar.V(arrayList);
                            break;
                        case 1:
                            i iVar3 = this.f8048l;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, iVar3.P((String) arrayList3.get(0), (Map) arrayList3.get(1), (Boolean) arrayList3.get(2)));
                            } catch (Throwable th2) {
                                arrayList2 = a.j0(th2);
                            }
                            jVar.V(arrayList2);
                            break;
                        case 2:
                            i iVar4 = this.f8048l;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, iVar4.U((String) arrayList5.get(0), (Boolean) arrayList5.get(1), (e) arrayList5.get(2), (a) arrayList5.get(3)));
                            } catch (Throwable th3) {
                                arrayList4 = a.j0(th3);
                            }
                            jVar.V(arrayList4);
                            break;
                        case 3:
                            i iVar5 = this.f8048l;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, iVar5.d0());
                            } catch (Throwable th4) {
                                arrayList6 = a.j0(th4);
                            }
                            jVar.V(arrayList6);
                            break;
                        default:
                            i iVar6 = this.f8048l;
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                ((Context) iVar6.f205l).sendBroadcast(new Intent("close action"));
                                arrayList7.add(0, null);
                            } catch (Throwable th5) {
                                arrayList7 = a.j0(th5);
                            }
                            jVar.V(arrayList7);
                            break;
                    }
                }
            });
        } else {
            bVar.o(null);
        }
        B2.b bVar2 = new B2.b(fVar, "dev.flutter.pigeon.url_launcher_android.UrlLauncherApi.launchUrl", cVar, (L1.g) null);
        if (iVar != null) {
            final int i5 = 1;
            bVar2.o(new h3.b(iVar) { // from class: q3.d

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                public final /* synthetic */ i f8048l;

                {
                    this.f8048l = iVar;
                }

                @Override // h3.b
                public final void c(Object obj, j jVar) {
                    switch (i5) {
                        case 0:
                            i iVar2 = this.f8048l;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, iVar2.z((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th) {
                                arrayList = a.j0(th);
                            }
                            jVar.V(arrayList);
                            break;
                        case 1:
                            i iVar3 = this.f8048l;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, iVar3.P((String) arrayList3.get(0), (Map) arrayList3.get(1), (Boolean) arrayList3.get(2)));
                            } catch (Throwable th2) {
                                arrayList2 = a.j0(th2);
                            }
                            jVar.V(arrayList2);
                            break;
                        case 2:
                            i iVar4 = this.f8048l;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, iVar4.U((String) arrayList5.get(0), (Boolean) arrayList5.get(1), (e) arrayList5.get(2), (a) arrayList5.get(3)));
                            } catch (Throwable th3) {
                                arrayList4 = a.j0(th3);
                            }
                            jVar.V(arrayList4);
                            break;
                        case 3:
                            i iVar5 = this.f8048l;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, iVar5.d0());
                            } catch (Throwable th4) {
                                arrayList6 = a.j0(th4);
                            }
                            jVar.V(arrayList6);
                            break;
                        default:
                            i iVar6 = this.f8048l;
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                ((Context) iVar6.f205l).sendBroadcast(new Intent("close action"));
                                arrayList7.add(0, null);
                            } catch (Throwable th5) {
                                arrayList7 = a.j0(th5);
                            }
                            jVar.V(arrayList7);
                            break;
                    }
                }
            });
        } else {
            bVar2.o(null);
        }
        B2.b bVar3 = new B2.b(fVar, "dev.flutter.pigeon.url_launcher_android.UrlLauncherApi.openUrlInApp", cVar, (L1.g) null);
        if (iVar != null) {
            final int i6 = 2;
            bVar3.o(new h3.b(iVar) { // from class: q3.d

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                public final /* synthetic */ i f8048l;

                {
                    this.f8048l = iVar;
                }

                @Override // h3.b
                public final void c(Object obj, j jVar) {
                    switch (i6) {
                        case 0:
                            i iVar2 = this.f8048l;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, iVar2.z((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th) {
                                arrayList = a.j0(th);
                            }
                            jVar.V(arrayList);
                            break;
                        case 1:
                            i iVar3 = this.f8048l;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, iVar3.P((String) arrayList3.get(0), (Map) arrayList3.get(1), (Boolean) arrayList3.get(2)));
                            } catch (Throwable th2) {
                                arrayList2 = a.j0(th2);
                            }
                            jVar.V(arrayList2);
                            break;
                        case 2:
                            i iVar4 = this.f8048l;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, iVar4.U((String) arrayList5.get(0), (Boolean) arrayList5.get(1), (e) arrayList5.get(2), (a) arrayList5.get(3)));
                            } catch (Throwable th3) {
                                arrayList4 = a.j0(th3);
                            }
                            jVar.V(arrayList4);
                            break;
                        case 3:
                            i iVar5 = this.f8048l;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, iVar5.d0());
                            } catch (Throwable th4) {
                                arrayList6 = a.j0(th4);
                            }
                            jVar.V(arrayList6);
                            break;
                        default:
                            i iVar6 = this.f8048l;
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                ((Context) iVar6.f205l).sendBroadcast(new Intent("close action"));
                                arrayList7.add(0, null);
                            } catch (Throwable th5) {
                                arrayList7 = a.j0(th5);
                            }
                            jVar.V(arrayList7);
                            break;
                    }
                }
            });
        } else {
            bVar3.o(null);
        }
        B2.b bVar4 = new B2.b(fVar, "dev.flutter.pigeon.url_launcher_android.UrlLauncherApi.supportsCustomTabs", cVar, (L1.g) null);
        if (iVar != null) {
            final int i7 = 3;
            bVar4.o(new h3.b(iVar) { // from class: q3.d

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                public final /* synthetic */ i f8048l;

                {
                    this.f8048l = iVar;
                }

                @Override // h3.b
                public final void c(Object obj, j jVar) {
                    switch (i7) {
                        case 0:
                            i iVar2 = this.f8048l;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, iVar2.z((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th) {
                                arrayList = a.j0(th);
                            }
                            jVar.V(arrayList);
                            break;
                        case 1:
                            i iVar3 = this.f8048l;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, iVar3.P((String) arrayList3.get(0), (Map) arrayList3.get(1), (Boolean) arrayList3.get(2)));
                            } catch (Throwable th2) {
                                arrayList2 = a.j0(th2);
                            }
                            jVar.V(arrayList2);
                            break;
                        case 2:
                            i iVar4 = this.f8048l;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, iVar4.U((String) arrayList5.get(0), (Boolean) arrayList5.get(1), (e) arrayList5.get(2), (a) arrayList5.get(3)));
                            } catch (Throwable th3) {
                                arrayList4 = a.j0(th3);
                            }
                            jVar.V(arrayList4);
                            break;
                        case 3:
                            i iVar5 = this.f8048l;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, iVar5.d0());
                            } catch (Throwable th4) {
                                arrayList6 = a.j0(th4);
                            }
                            jVar.V(arrayList6);
                            break;
                        default:
                            i iVar6 = this.f8048l;
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                ((Context) iVar6.f205l).sendBroadcast(new Intent("close action"));
                                arrayList7.add(0, null);
                            } catch (Throwable th5) {
                                arrayList7 = a.j0(th5);
                            }
                            jVar.V(arrayList7);
                            break;
                    }
                }
            });
        } else {
            bVar4.o(null);
        }
        B2.b bVar5 = new B2.b(fVar, "dev.flutter.pigeon.url_launcher_android.UrlLauncherApi.closeWebView", cVar, (L1.g) null);
        if (iVar == null) {
            bVar5.o(null);
        } else {
            final int i8 = 4;
            bVar5.o(new h3.b(iVar) { // from class: q3.d

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                public final /* synthetic */ i f8048l;

                {
                    this.f8048l = iVar;
                }

                @Override // h3.b
                public final void c(Object obj, j jVar) {
                    switch (i8) {
                        case 0:
                            i iVar2 = this.f8048l;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, iVar2.z((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th) {
                                arrayList = a.j0(th);
                            }
                            jVar.V(arrayList);
                            break;
                        case 1:
                            i iVar3 = this.f8048l;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, iVar3.P((String) arrayList3.get(0), (Map) arrayList3.get(1), (Boolean) arrayList3.get(2)));
                            } catch (Throwable th2) {
                                arrayList2 = a.j0(th2);
                            }
                            jVar.V(arrayList2);
                            break;
                        case 2:
                            i iVar4 = this.f8048l;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, iVar4.U((String) arrayList5.get(0), (Boolean) arrayList5.get(1), (e) arrayList5.get(2), (a) arrayList5.get(3)));
                            } catch (Throwable th3) {
                                arrayList4 = a.j0(th3);
                            }
                            jVar.V(arrayList4);
                            break;
                        case 3:
                            i iVar5 = this.f8048l;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, iVar5.d0());
                            } catch (Throwable th4) {
                                arrayList6 = a.j0(th4);
                            }
                            jVar.V(arrayList6);
                            break;
                        default:
                            i iVar6 = this.f8048l;
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                ((Context) iVar6.f205l).sendBroadcast(new Intent("close action"));
                                arrayList7.add(0, null);
                            } catch (Throwable th5) {
                                arrayList7 = a.j0(th5);
                            }
                            jVar.V(arrayList7);
                            break;
                    }
                }
            });
        }
    }

    public SharedPreferences A(C0307g c0307g) {
        Context context = (Context) this.f206m;
        String str = c0307g.f7891a;
        if (str != null) {
            SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
            K3.i.b(sharedPreferences);
            return sharedPreferences;
        }
        SharedPreferences sharedPreferences2 = context.getSharedPreferences(context.getPackageName() + "_preferences", 0);
        K3.i.b(sharedPreferences2);
        return sharedPreferences2;
    }

    public void B(int i4, io.flutter.view.g gVar) {
        ((FlutterJNI) this.f206m).dispatchSemanticsAction(i4, gVar);
    }

    public void C(int i4, io.flutter.view.g gVar, Serializable serializable) {
        ((FlutterJNI) this.f206m).dispatchSemanticsAction(i4, gVar, serializable);
    }

    public int E(int i4, int i5) {
        ArrayList arrayList = (ArrayList) this.n;
        int size = arrayList.size();
        while (i5 < size) {
            ((AbstractC0291a) arrayList.get(i5)).getClass();
            i5++;
        }
        return i4;
    }

    public ColorStateList F(int i4) {
        int resourceId;
        ColorStateList colorStateListR;
        TypedArray typedArray = (TypedArray) this.f206m;
        return (!typedArray.hasValue(i4) || (resourceId = typedArray.getResourceId(i4, 0)) == 0 || (colorStateListR = d4.a.r((Context) this.f205l, resourceId)) == null) ? typedArray.getColorStateList(i4) : colorStateListR;
    }

    public long G() {
        p104z0.l lVar = (p104z0.l) this.n;
        if (lVar != null) {
            return lVar.n;
        }
        return -1L;
    }

    public Drawable H(int i4) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.f206m;
        return (!typedArray.hasValue(i4) || (resourceId = typedArray.getResourceId(i4, 0)) == 0) ? typedArray.getDrawable(i4) : d4.a.u((Context) this.f205l, resourceId);
    }

    public Typeface I(int i4, int i5, T0.g gVar) {
        T0.g gVar2;
        XmlPullParserException xmlPullParserException;
        IOException iOException;
        int resourceId = ((TypedArray) this.f206m).getResourceId(i4, 0);
        if (resourceId != 0) {
            if (((TypedValue) this.n) == null) {
                this.n = new TypedValue();
            }
            Context context = (Context) this.f205l;
            TypedValue typedValue = (TypedValue) this.n;
            ThreadLocal threadLocal = p089v.k.f8821a;
            if (!context.isRestricted()) {
                Resources resources = context.getResources();
                resources.getValue(resourceId, typedValue, true);
                CharSequence charSequence = typedValue.string;
                if (charSequence == null) {
                    throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(resourceId) + "\" (" + Integer.toHexString(resourceId) + ") is not a Font: " + typedValue);
                }
                String string = charSequence.toString();
                if (!string.startsWith("res/")) {
                    gVar.b();
                    return null;
                }
                int i6 = typedValue.assetCookie;
                p057o.i iVar = p093w.c.f9026b;
                Typeface typeface = (Typeface) iVar.a(p093w.c.b(resources, resourceId, string, i6, i5));
                int i7 = 22;
                if (typeface != null) {
                    new Handler(Looper.getMainLooper()).post(new io.sentry.android.ndk.a(i7, gVar, typeface));
                    return typeface;
                }
                try {
                    if (string.toLowerCase().endsWith(".xml")) {
                        p089v.d dVarD = p089v.b.d(resources.getXml(resourceId), resources);
                        if (dVarD == null) {
                            try {
                                Log.e("ResourcesCompat", "Failed to find font-family tag");
                                gVar.b();
                                return null;
                            } catch (IOException e5) {
                                iOException = e5;
                                gVar2 = gVar;
                            } catch (XmlPullParserException e6) {
                                xmlPullParserException = e6;
                                gVar2 = gVar;
                                Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(string), xmlPullParserException);
                                gVar2.b();
                                return null;
                            }
                        } else {
                            try {
                                return p093w.c.a(context, dVarD, resources, resourceId, string, typedValue.assetCookie, i5, gVar);
                            } catch (IOException e7) {
                                e = e7;
                                gVar2 = gVar;
                            } catch (XmlPullParserException e8) {
                                e = e8;
                                gVar2 = gVar;
                                xmlPullParserException = e;
                                Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(string), xmlPullParserException);
                                gVar2.b();
                                return null;
                            }
                        }
                        iOException = e;
                        Log.e("ResourcesCompat", "Failed to read xml resource ".concat(string), iOException);
                    } else {
                        gVar2 = gVar;
                        try {
                            int i8 = typedValue.assetCookie;
                            Typeface typefaceH = p093w.c.f9025a.h(context, resources, resourceId, string, i5);
                            if (typefaceH != null) {
                                iVar.b(p093w.c.b(resources, resourceId, string, i8, i5), typefaceH);
                            }
                            if (typefaceH != null) {
                                new Handler(Looper.getMainLooper()).post(new io.sentry.android.ndk.a(i7, gVar2, typefaceH));
                            } else {
                                gVar2.b();
                            }
                            return typefaceH;
                        } catch (IOException e9) {
                            e = e9;
                        } catch (XmlPullParserException e10) {
                            e = e10;
                            xmlPullParserException = e;
                            Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(string), xmlPullParserException);
                            gVar2.b();
                            return null;
                        }
                    }
                } catch (IOException e11) {
                    e = e11;
                    gVar2 = gVar;
                } catch (XmlPullParserException e12) {
                    e = e12;
                    gVar2 = gVar;
                }
                gVar2.b();
                return null;
            }
        }
        return null;
    }

    public View J(int i4) {
        return ((RecyclerView) ((p030g3.n) this.f205l).f5707l).getChildAt(i4);
    }

    public int K() {
        return ((RecyclerView) ((p030g3.n) this.f205l).f5707l).getChildCount();
    }

    public boolean L(KeyEvent keyEvent) {
        u[] uVarArr = (u[]) this.f205l;
        if (((HashSet) this.f206m).remove(keyEvent)) {
            return false;
        }
        if (uVarArr.length <= 0) {
            S(keyEvent);
            return true;
        }
        F2.e eVar = new F2.e(this, keyEvent);
        for (u uVar : uVarArr) {
            C0088m c0088m = new C0088m();
            c0088m.f2205b = eVar;
            c0088m.f2204a = false;
            uVar.a(keyEvent, c0088m);
        }
        return true;
    }

    public boolean M() throws IOException {
        String strTrim;
        ArrayDeque arrayDeque = (ArrayDeque) this.f206m;
        if (((String) this.n) == null) {
            if (!arrayDeque.isEmpty()) {
                String str = (String) arrayDeque.poll();
                str.getClass();
                this.n = str;
                return true;
            }
            do {
                String line = ((BufferedReader) this.f205l).readLine();
                this.n = line;
                if (line == null) {
                    return false;
                }
                strTrim = line.trim();
                this.n = strTrim;
            } while (strTrim.isEmpty());
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005b  */
    public void N(Z.h hVar, Uri uri, Map map, long j4, long j5, U u) throws l0 {
        p104z0.l lVar = new p104z0.l(hVar, j4, j5);
        this.n = lVar;
        if (((o) this.f206m) != null) {
            return;
        }
        o[] oVarArrC = ((r) this.f205l).c(uri, map);
        int length = oVarArrC.length;
        G g = I.f8912l;
        p091v2.r.d(length, "expectedSize");
        F f3 = new F(length);
        boolean z4 = true;
        if (oVarArrC.length == 1) {
            this.f206m = oVarArrC[0];
        } else {
            for (o oVar : oVarArrC) {
                try {
                    if (oVar.c(lVar)) {
                        this.f206m = oVar;
                        lVar.f9355p = 0;
                        break;
                    }
                    f3.c(oVar.b());
                    boolean z5 = ((o) this.f206m) != null || lVar.n == j4;
                    p000a.a.u(z5);
                    lVar.f9355p = 0;
                } catch (EOFException unused) {
                    if (((o) this.f206m) != null || lVar.n == j4) {
                    }
                } catch (Throwable th) {
                    if (((o) this.f206m) == null && lVar.n != j4) {
                        z4 = false;
                    }
                    p000a.a.u(z4);
                    lVar.f9355p = 0;
                    throw th;
                }
                p000a.a.u(z5);
                lVar.f9355p = 0;
            }
            if (((o) this.f206m) == null) {
                String str = "None of the available extractors (" + new Y.a(", ").b(p091v2.r.u(I.k(oVarArrC), new p011c0.d(28))) + ") could read the stream.";
                uri.getClass();
                throw new l0(str, f3.f());
            }
        }
        ((o) this.f206m).e(u);
    }

    public Boolean P(String str, Map map, Boolean bool) {
        if (((Activity) this.n) == null) {
            throw new p070q3.b();
        }
        Intent intentPutExtra = new Intent("android.intent.action.VIEW").setData(Uri.parse(str)).putExtra("com.android.browser.headers", D(map));
        if (bool.booleanValue() && Build.VERSION.SDK_INT >= 30) {
            intentPutExtra.addFlags(1024);
        }
        try {
            ((Activity) this.n).startActivity(intentPutExtra);
            return Boolean.TRUE;
        } catch (ActivityNotFoundException unused) {
            return Boolean.FALSE;
        }
    }

    public String Q() {
        if (!M()) {
            throw new NoSuchElementException();
        }
        String str = (String) this.n;
        this.n = null;
        return str;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0095  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b5  */
    public void S(KeyEvent keyEvent) {
        InputConnection inputConnection;
        int selectionStart;
        int selectionEnd;
        int unicodeChar;
        int iMin;
        int iMax;
        HashSet hashSet = (HashSet) this.f206m;
        v vVar = (v) this.n;
        if (vVar != null) {
            io.flutter.plugin.editing.k kVar = ((W2.n) vVar).f2654t;
            boolean zSendKeyEvent = false;
            if (kVar.f6298b.isAcceptingText() && (inputConnection = kVar.f6304j) != null) {
                if (inputConnection instanceof io.flutter.plugin.editing.c) {
                    io.flutter.plugin.editing.c cVar = (io.flutter.plugin.editing.c) inputConnection;
                    io.flutter.plugin.editing.f fVar = cVar.d;
                    if (keyEvent.getAction() == 0) {
                        if (keyEvent.getKeyCode() == 21) {
                            zSendKeyEvent = cVar.d(true, keyEvent.isShiftPressed());
                        } else if (keyEvent.getKeyCode() == 22) {
                            zSendKeyEvent = cVar.d(false, keyEvent.isShiftPressed());
                        } else if (keyEvent.getKeyCode() == 19) {
                            zSendKeyEvent = cVar.e(true, keyEvent.isShiftPressed());
                        } else if (keyEvent.getKeyCode() == 20) {
                            zSendKeyEvent = cVar.e(false, keyEvent.isShiftPressed());
                        } else if (keyEvent.getKeyCode() == 66 || keyEvent.getKeyCode() == 160) {
                            EditorInfo editorInfo = cVar.f6268e;
                            if ((editorInfo.inputType & 131072) == 0) {
                                cVar.performEditorAction(editorInfo.imeOptions & 255);
                            } else {
                                selectionStart = Selection.getSelectionStart(fVar);
                                selectionEnd = Selection.getSelectionEnd(fVar);
                                unicodeChar = keyEvent.getUnicodeChar();
                                if (selectionStart >= 0 && selectionEnd >= 0 && unicodeChar != 0) {
                                    iMin = Math.min(selectionStart, selectionEnd);
                                    iMax = Math.max(selectionStart, selectionEnd);
                                    cVar.beginBatchEdit();
                                    if (iMin != iMax) {
                                        fVar.delete(iMin, iMax);
                                    }
                                    fVar.insert(iMin, (CharSequence) String.valueOf((char) unicodeChar));
                                    int i4 = iMin + 1;
                                    cVar.setSelection(i4, i4);
                                    cVar.endBatchEdit();
                                }
                            }
                            zSendKeyEvent = true;
                        } else {
                            selectionStart = Selection.getSelectionStart(fVar);
                            selectionEnd = Selection.getSelectionEnd(fVar);
                            unicodeChar = keyEvent.getUnicodeChar();
                            if (selectionStart >= 0) {
                                iMin = Math.min(selectionStart, selectionEnd);
                                iMax = Math.max(selectionStart, selectionEnd);
                                cVar.beginBatchEdit();
                                if (iMin != iMax) {
                                    fVar.delete(iMin, iMax);
                                }
                                fVar.insert(iMin, (CharSequence) String.valueOf((char) unicodeChar));
                                int i5 = iMin + 1;
                                cVar.setSelection(i5, i5);
                                cVar.endBatchEdit();
                                zSendKeyEvent = true;
                            }
                        }
                    }
                } else {
                    zSendKeyEvent = inputConnection.sendKeyEvent(keyEvent);
                }
            }
            if (zSendKeyEvent) {
                return;
            }
            hashSet.add(keyEvent);
            ((W2.n) vVar).getRootView().dispatchKeyEvent(keyEvent);
            if (hashSet.remove(keyEvent)) {
                Log.w("KeyboardManager", "A redispatched key event was consumed before reaching KeyboardManager");
            }
        }
    }

    public void T(Activity activity, z1.k kVar) {
        WeakHashMap weakHashMap = (WeakHashMap) this.n;
        K3.i.e(activity, "activity");
        ReentrantLock reentrantLock = (ReentrantLock) this.f206m;
        reentrantLock.lock();
        try {
            if (kVar.equals((z1.k) weakHashMap.get(activity))) {
                reentrantLock.unlock();
                return;
            }
            reentrantLock.unlock();
            for (m mVar : ((n) ((l) this.f205l).f215l).f221b) {
                if (mVar.f216a.equals(activity)) {
                    mVar.f218c = kVar;
                    mVar.f217b.accept(kVar);
                }
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public Boolean U(String str, Boolean bool, p070q3.e eVar, p070q3.a aVar) {
        ActivityOptions activityOptionsMakeBasic;
        if (((Activity) this.n) == null) {
            throw new p070q3.b();
        }
        Bundle bundleD = D(eVar.f8051c);
        if (bool.booleanValue()) {
            Iterator it = eVar.f8051c.keySet().iterator();
            while (true) {
                byte b5 = 1;
                if (it.hasNext()) {
                    String lowerCase = ((String) it.next()).toLowerCase(Locale.US);
                    lowerCase.getClass();
                    b5 = -1;
                    switch (lowerCase.hashCode()) {
                        case -1423461112:
                            if (lowerCase.equals("accept")) {
                                b5 = 0;
                            }
                            break;
                        case -1229727188:
                            if (!lowerCase.equals("content-language")) {
                            }
                            break;
                        case 785670158:
                            if (lowerCase.equals("content-type")) {
                                b5 = 2;
                            }
                            break;
                        case 802785917:
                            if (lowerCase.equals("accept-language")) {
                                b5 = 3;
                            }
                            break;
                        default:
                            break;
                    }
                    switch (b5) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                            break;
                    }
                } else {
                    Uri uri = Uri.parse(str);
                    Activity activity = (Activity) this.n;
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.putExtra("android.support.customtabs.extra.TITLE_VISIBILITY", aVar.f8045a.booleanValue() ? 1 : 0);
                    if (!intent.hasExtra("android.support.customtabs.extra.SESSION")) {
                        Bundle bundle = new Bundle();
                        bundle.putBinder("android.support.customtabs.extra.SESSION", null);
                        intent.putExtras(bundle);
                    }
                    intent.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", true);
                    intent.putExtras(new Bundle());
                    intent.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", 0);
                    int i4 = Build.VERSION.SDK_INT;
                    LocaleList adjustedDefault = LocaleList.getAdjustedDefault();
                    String languageTag = adjustedDefault.size() > 0 ? adjustedDefault.get(0).toLanguageTag() : null;
                    if (!TextUtils.isEmpty(languageTag)) {
                        Bundle bundleExtra = intent.hasExtra("com.android.browser.headers") ? intent.getBundleExtra("com.android.browser.headers") : new Bundle();
                        if (!bundleExtra.containsKey("Accept-Language")) {
                            bundleExtra.putString("Accept-Language", languageTag);
                            intent.putExtra("com.android.browser.headers", bundleExtra);
                        }
                    }
                    if (i4 >= 34) {
                        activityOptionsMakeBasic = ActivityOptions.makeBasic();
                        AbstractC0018t.h(activityOptionsMakeBasic);
                    } else {
                        activityOptionsMakeBasic = null;
                    }
                    if (i4 >= 36) {
                        if (activityOptionsMakeBasic == null) {
                            activityOptionsMakeBasic = ActivityOptions.makeBasic();
                        }
                        F.e.e(activityOptionsMakeBasic, !intent.getBooleanExtra("androidx.browser.customtabs.extra.DISABLE_BACKGROUND_INTERACTION", false));
                    }
                    Bundle bundle2 = activityOptionsMakeBasic != null ? activityOptionsMakeBasic.toBundle() : null;
                    intent.putExtra("com.android.browser.headers", bundleD);
                    try {
                        intent.setData(uri);
                        activity.startActivity(intent, bundle2);
                        return Boolean.TRUE;
                    } catch (ActivityNotFoundException unused) {
                    }
                }
            }
        }
        Activity activity2 = (Activity) this.n;
        boolean zBooleanValue = eVar.f8049a.booleanValue();
        boolean zBooleanValue2 = eVar.f8050b.booleanValue();
        int i5 = WebViewActivity.f6405o;
        try {
            ((Activity) this.n).startActivity(new Intent(activity2, (Class<?>) WebViewActivity.class).putExtra("url", str).putExtra("enableJavaScript", zBooleanValue).putExtra("enableDomStorage", zBooleanValue2).putExtra("com.android.browser.headers", bundleD));
            return Boolean.TRUE;
        } catch (ActivityNotFoundException unused2) {
            return Boolean.FALSE;
        }
    }

    public void V() {
        ((TypedArray) this.f206m).recycle();
    }

    public void W(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            AbstractC0291a abstractC0291a = (AbstractC0291a) arrayList.get(i4);
            abstractC0291a.getClass();
            D.b bVar = (D.b) this.f205l;
            Object[] objArr = (Object[]) bVar.f227m;
            K3.i.e(abstractC0291a, "instance");
            int i5 = bVar.f226l;
            for (int i6 = 0; i6 < i5; i6++) {
                if (objArr[i6] == abstractC0291a) {
                    throw new IllegalStateException("Already in the pool!");
                }
            }
            int i7 = bVar.f226l;
            if (i7 < objArr.length) {
                objArr[i7] = abstractC0291a;
                bVar.f226l = i7 + 1;
            }
        }
        arrayList.clear();
    }

    public void X(v0.a aVar) {
        p011c0.m mVar = (p011c0.m) ((HashMap) this.f205l).remove(aVar);
        mVar.getClass();
        C0171f c0171f = (C0171f) ((C0172g) this.n).f4235p.get(mVar);
        if (c0171f != null) {
            synchronized (c0171f) {
                c0171f.d--;
            }
        }
    }

    public void Y(MediaCodec mediaCodec) {
        LoudnessCodecController loudnessCodecController;
        if (!((HashSet) this.f205l).remove(mediaCodec) || (loudnessCodecController = (LoudnessCodecController) this.n) == null) {
            return;
        }
        loudnessCodecController.removeMediaCodec(mediaCodec);
    }

    public void Z(I2.d dVar) {
        if (((I2.d) this.f206m) != dVar) {
            this.f206m = dVar;
            ((Handler) this.n).post(new G2.b(4, this, dVar));
        }
    }

    @Override // W0.d
    public int a(long j4) {
        long[] jArr = (long[]) this.n;
        int iB = X.G.b(jArr, j4, false);
        if (iB < jArr.length) {
            return iB;
        }
        return -1;
    }

    public void a0(int i4) {
        LoudnessCodecController loudnessCodecController = (LoudnessCodecController) this.n;
        if (loudnessCodecController != null) {
            loudnessCodecController.close();
            this.n = null;
        }
        LoudnessCodecController loudnessCodecControllerCreate = LoudnessCodecController.create(i4, p105z2.a.f9433k, new p043k0.h(this));
        this.n = loudnessCodecControllerCreate;
        Iterator it = ((HashSet) this.f205l).iterator();
        while (it.hasNext()) {
            if (!loudnessCodecControllerCreate.addMediaCodec((MediaCodec) it.next())) {
                it.remove();
            }
        }
    }

    @Override // p028g1.z
    public void b(E e5, q qVar, p028g1.E e6) {
        this.f206m = e5;
        e6.a();
        e6.c();
        p104z0.F fU = qVar.u(e6.f5410c, 5);
        this.n = fU;
        fU.a((C0091p) this.f205l);
    }

    public void b0(h3.h hVar) {
        ((h3.f) this.f205l).b((String) this.f206m, hVar == null ? null : new i(this, hVar));
    }

    @Override // p065p3.InterfaceC0306f
    public Double c(String str, C0307g c0307g) {
        SharedPreferences sharedPreferencesA = A(c0307g);
        if (!sharedPreferencesA.contains(str)) {
            return null;
        }
        Object objC = J.c(sharedPreferencesA.getString(str, ""), (p054n1.k) this.n);
        K3.i.c(objC, "null cannot be cast to non-null type kotlin.Double");
        return (Double) objC;
    }

    @Override // p065p3.InterfaceC0306f
    public void d(String str, boolean z4, C0307g c0307g) {
        A(c0307g).edit().putBoolean(str, z4).apply();
    }

    public Boolean d0() {
        String str;
        Context context = (Context) this.f205l;
        List list = Collections.EMPTY_LIST;
        PackageManager packageManager = context.getPackageManager();
        List arrayList = list == null ? new ArrayList() : list;
        ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(new Intent("android.intent.action.VIEW", Uri.parse("http://")), 0);
        if (resolveInfoResolveActivity != null) {
            String str2 = resolveInfoResolveActivity.activityInfo.packageName;
            ArrayList arrayList2 = new ArrayList(arrayList.size() + 1);
            arrayList2.add(str2);
            if (list != null) {
                arrayList2.addAll(list);
            }
            arrayList = arrayList2;
        }
        Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                if (Build.VERSION.SDK_INT >= 30) {
                    Log.w("CustomTabsClient", "Unable to find any Custom Tabs packages, you may need to add a <queries> element to your manifest. See the docs for CustomTabsClient#getPackageName.");
                }
                str = null;
                break;
            }
            str = (String) it.next();
            intent.setPackage(str);
        } while (packageManager.resolveService(intent, 0) == null);
        return Boolean.valueOf(str != null);
    }

    @Override // p028g1.z
    public void e(s sVar) {
        long jD;
        long j4;
        ((E) this.f206m).getClass();
        String str = X.G.f2730a;
        E e5 = (E) this.f206m;
        synchronized (e5) {
            try {
                long j5 = e5.f2729c;
                jD = j5 != -9223372036854775807L ? j5 + e5.f2728b : e5.d();
            } catch (Throwable th) {
                throw th;
            }
        }
        E e6 = (E) this.f206m;
        synchronized (e6) {
            j4 = e6.f2728b;
        }
        if (jD == -9223372036854775807L || j4 == -9223372036854775807L) {
            return;
        }
        C0091p c0091p = (C0091p) this.f205l;
        if (j4 != c0091p.f2270s) {
            C0090o c0090oA = c0091p.a();
            c0090oA.f2234r = j4;
            C0091p c0091p2 = new C0091p(c0090oA);
            this.f205l = c0091p2;
            ((p104z0.F) this.n).a(c0091p2);
        }
        int iA = sVar.a();
        ((p104z0.F) this.n).e(iA, sVar);
        ((p104z0.F) this.n).g(jD, 1, iA, 0, null);
    }

    @Override // p065p3.InterfaceC0306f
    public void f(String str, String str2, C0307g c0307g) {
        A(c0307g).edit().putString(str, str2).apply();
    }

    @Override // W0.d
    public long g(int i4) {
        long[] jArr = (long[]) this.n;
        p000a.a.i(i4 >= 0);
        p000a.a.i(i4 < jArr.length);
        return jArr[i4];
    }

    @Override // p065p3.InterfaceC0306f
    public void h(List list, C0307g c0307g) {
        SharedPreferences sharedPreferencesA = A(c0307g);
        SharedPreferences.Editor editorEdit = sharedPreferencesA.edit();
        K3.i.d(editorEdit, "edit(...)");
        Map<String, ?> all = sharedPreferencesA.getAll();
        K3.i.d(all, "getAll(...)");
        ArrayList arrayList = new ArrayList();
        for (String str : all.keySet()) {
            if (J.b(str, all.get(str), list != null ? p100x3.g.D(list) : null)) {
                arrayList.add(str);
            }
        }
        Iterator it = arrayList.iterator();
        K3.i.d(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            K3.i.d(next, "next(...)");
            editorEdit.remove((String) next);
        }
        editorEdit.apply();
    }

    @Override // p065p3.InterfaceC0306f
    public void i(String str, String str2, C0307g c0307g) {
        A(c0307g).edit().putString(str, str2).apply();
    }

    @Override // p065p3.InterfaceC0306f
    public List j(List list, C0307g c0307g) {
        Map<String, ?> all = A(c0307g).getAll();
        K3.i.d(all, "getAll(...)");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            K3.i.d(key, "<get-key>(...)");
            if (J.b(key, entry.getValue(), list != null ? p100x3.g.D(list) : null)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return p100x3.g.B(linkedHashMap.keySet());
    }

    @Override // p065p3.InterfaceC0306f
    public Long k(String str, C0307g c0307g) {
        long j4;
        SharedPreferences sharedPreferencesA = A(c0307g);
        if (!sharedPreferencesA.contains(str)) {
            return null;
        }
        try {
            j4 = sharedPreferencesA.getLong(str, 0L);
        } catch (ClassCastException unused) {
            j4 = sharedPreferencesA.getInt(str, 0);
        }
        return Long.valueOf(j4);
    }

    @Override // p065p3.InterfaceC0306f
    public void l(String str, double d, C0307g c0307g) {
        A(c0307g).edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + d).apply();
    }

    @Override // p065p3.InterfaceC0306f
    public ArrayList m(String str, C0307g c0307g) {
        List list;
        SharedPreferences sharedPreferencesA = A(c0307g);
        if (!sharedPreferencesA.contains(str)) {
            return null;
        }
        String string = sharedPreferencesA.getString(str, "");
        K3.i.b(string);
        if (!T3.o.i0(string, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu") || T3.o.i0(string, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu!") || (list = (List) J.c(sharedPreferencesA.getString(str, ""), (p054n1.k) this.n)) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof String) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // p065p3.InterfaceC0306f
    public Boolean n(String str, C0307g c0307g) {
        SharedPreferences sharedPreferencesA = A(c0307g);
        if (sharedPreferencesA.contains(str)) {
            return Boolean.valueOf(sharedPreferencesA.getBoolean(str, true));
        }
        return null;
    }

    @Override // X3.d
    public Object o(X3.e eVar, p106z3.c cVar) {
        Object objO = ((X3.d) this.f205l).o(new X3.l(eVar, (N.e) this.f206m, (p065p3.I) this.n), cVar);
        return objO == A3.a.f67k ? objO : p097w3.h.f9088a;
    }

    @Override // h3.h
    public void onCancel() {
        L1.k kVar;
        switch (this.f204k) {
            case 1:
                Context context = (Context) this.f206m;
                if (context != null && (kVar = (L1.k) this.n) != null) {
                    context.unregisterReceiver(kVar);
                    break;
                }
                break;
            default:
                this.f205l = null;
                break;
        }
    }

    @Override // h3.d
    public void p(ByteBuffer byteBuffer, Y2.g gVar) throws Throwable {
        AtomicReference atomicReference = (AtomicReference) this.f206m;
        h3.h hVar = (h3.h) this.f205l;
        i iVar = (i) this.n;
        String str = (String) iVar.f206m;
        h3.q qVar = (h3.q) iVar.n;
        h3.m mVarE = qVar.e(byteBuffer);
        String str2 = mVarE.f5976a;
        Object obj = mVarE.f5977b;
        if (!str2.equals("listen")) {
            if (!str2.equals("cancel")) {
                gVar.a(null);
                return;
            }
            if (((h3.g) atomicReference.getAndSet(null)) == null) {
                gVar.a(qVar.c("error", "No active stream to cancel", null));
                return;
            }
            try {
                hVar.onCancel();
                gVar.a(qVar.a(null));
                return;
            } catch (RuntimeException e5) {
                Log.e("EventChannel#" + str, "Failed to close event stream", e5);
                gVar.a(qVar.c("error", e5.getMessage(), null));
                return;
            }
        }
        h3.g gVar2 = new h3.g(this);
        if (((h3.g) atomicReference.getAndSet(gVar2)) != null) {
            try {
                hVar.onCancel();
            } catch (RuntimeException e6) {
                Log.e("EventChannel#" + str, "Failed to close existing event stream", e6);
            }
        }
        try {
            hVar.s(obj, gVar2);
            gVar.a(qVar.a(null));
        } catch (RuntimeException e7) {
            atomicReference.set(null);
            Log.e("EventChannel#" + str, "Failed to open event stream", e7);
            gVar.a(qVar.c("error", e7.getMessage(), null));
        }
    }

    @Override // p065p3.InterfaceC0306f
    public String q(String str, C0307g c0307g) {
        SharedPreferences sharedPreferencesA = A(c0307g);
        if (sharedPreferencesA.contains(str)) {
            return sharedPreferencesA.getString(str, "");
        }
        return null;
    }

    @Override // W0.d
    public List r(long j4) {
        List list = (List) this.f205l;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i4 = 0; i4 < list.size(); i4++) {
            long[] jArr = (long[]) this.f206m;
            int i5 = i4 * 2;
            if (jArr[i5] <= j4 && j4 < jArr[i5 + 1]) {
                p025f1.d dVar = (p025f1.d) list.get(i4);
                W.b bVar = dVar.f5329a;
                if (bVar.f2534e == -3.4028235E38f) {
                    arrayList2.add(dVar);
                } else {
                    arrayList.add(bVar);
                }
            }
        }
        Collections.sort(arrayList2, new B.c(4));
        for (int i6 = 0; i6 < arrayList2.size(); i6++) {
            W.b bVar2 = ((p025f1.d) arrayList2.get(i6)).f5329a;
            arrayList.add(new W.b(bVar2.f2531a, bVar2.f2532b, bVar2.f2533c, bVar2.d, (-1) - i6, 1, bVar2.g, bVar2.f2536h, bVar2.f2537i, bVar2.n, bVar2.f2542o, bVar2.f2538j, bVar2.f2539k, bVar2.f2540l, bVar2.f2541m, bVar2.f2543p, bVar2.f2544q, bVar2.f2545r));
        }
        return arrayList;
    }

    @Override // h3.h
    public void s(Object obj, h3.g gVar) {
        switch (this.f204k) {
            case 1:
                if (((Context) this.f206m) != null) {
                    IntentFilter intentFilter = new IntentFilter("android.location.PROVIDERS_CHANGED");
                    intentFilter.addAction("android.intent.action.PROVIDER_CHANGED");
                    L1.k kVar = new L1.k(gVar);
                    this.n = kVar;
                    k2.a.C((Context) this.f206m, kVar, intentFilter);
                    break;
                }
                break;
            default:
                this.f205l = gVar;
                break;
        }
    }

    @Override // p065p3.InterfaceC0306f
    public Map t(List list, C0307g c0307g) {
        Object value;
        Map<String, ?> all = A(c0307g).getAll();
        K3.i.d(all, "getAll(...)");
        HashMap map = new HashMap();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            if (J.b(entry.getKey(), entry.getValue(), list != null ? p100x3.g.D(list) : null) && (value = entry.getValue()) != null) {
                String key = entry.getKey();
                Object objC = J.c(value, (p054n1.k) this.n);
                K3.i.c(objC, "null cannot be cast to non-null type kotlin.Any");
                map.put(key, objC);
            }
        }
        return map;
    }

    public String toString() {
        switch (this.f204k) {
            case 22:
                return ((H0.c) this.f206m).toString() + ", hidden list:" + ((ArrayList) this.n).size();
            default:
                return super.toString();
        }
    }

    @Override // p065p3.InterfaceC0306f
    public void u(String str, long j4, C0307g c0307g) {
        A(c0307g).edit().putLong(str, j4).apply();
    }

    @Override // p065p3.InterfaceC0306f
    public M v(String str, C0307g c0307g) {
        SharedPreferences sharedPreferencesA = A(c0307g);
        if (!sharedPreferencesA.contains(str)) {
            return null;
        }
        String string = sharedPreferencesA.getString(str, "");
        K3.i.b(string);
        if (T3.o.i0(string, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu!")) {
            return new M(string, K.JSON_ENCODED);
        }
        return T3.o.i0(string, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu") ? new M(null, K.PLATFORM_ENCODED) : new M(null, K.UNEXPECTED_STRING);
    }

    @Override // p065p3.InterfaceC0306f
    public void w(String str, List list, C0307g c0307g) {
        A(c0307g).edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu".concat(((p054n1.k) this.n).c(list))).apply();
    }

    @Override // W0.d
    public int x() {
        return ((long[]) this.n).length;
    }

    public String y(String str, long j4, int i4, long j5) {
        ArrayList arrayList = (ArrayList) this.f205l;
        ArrayList arrayList2 = (ArrayList) this.n;
        ArrayList arrayList3 = (ArrayList) this.f206m;
        StringBuilder sb = new StringBuilder();
        for (int i5 = 0; i5 < arrayList3.size(); i5++) {
            sb.append((String) arrayList.get(i5));
            if (((Integer) arrayList3.get(i5)).intValue() == 1) {
                sb.append(str);
            } else if (((Integer) arrayList3.get(i5)).intValue() == 2) {
                sb.append(String.format(Locale.US, (String) arrayList2.get(i5), Long.valueOf(j4)));
            } else if (((Integer) arrayList3.get(i5)).intValue() == 3) {
                sb.append(String.format(Locale.US, (String) arrayList2.get(i5), Integer.valueOf(i4)));
            } else if (((Integer) arrayList3.get(i5)).intValue() == 4) {
                sb.append(String.format(Locale.US, (String) arrayList2.get(i5), Long.valueOf(j5)));
            }
        }
        sb.append((String) arrayList.get(arrayList3.size()));
        return sb.toString();
    }

    public Boolean z(String str) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(str));
        ComponentName componentNameResolveActivity = intent.resolveActivity(((Context) ((io.sentry.util.b) this.f206m).f6746l).getPackageManager());
        String shortString = componentNameResolveActivity == null ? null : componentNameResolveActivity.toShortString();
        return shortString == null ? Boolean.FALSE : Boolean.valueOf(!"{com.android.fallback/com.android.fallback.Fallback}".equals(shortString));
    }

    public /* synthetic */ i(Object obj, Object obj2, Object obj3, int i4) {
        this.f204k = i4;
        this.f205l = obj;
        this.f206m = obj2;
        this.n = obj3;
    }

    public i(int i4) {
        this.f204k = i4;
        switch (i4) {
            case SentryLockReason.ANY /* 15 */:
                this.f205l = new ConcurrentLinkedQueue();
                break;
            case 20:
                p043k0.i iVar = p043k0.i.f7160k;
                this.f205l = new HashSet();
                this.f206m = iVar;
                break;
            default:
                this.f206m = I2.d.STOP;
                this.n = new Handler(Looper.getMainLooper());
                break;
        }
    }

    public i(String str, String str2, String str3) {
        this.f204k = 7;
        this.f205l = str == null ? "libapp.so" : str;
        this.f206m = str2 == null ? "flutter_assets" : str2;
        this.n = str3;
    }

    public i(ArrayList arrayList) {
        this.f204k = 12;
        this.f205l = Collections.unmodifiableList(new ArrayList(arrayList));
        this.f206m = new long[arrayList.size() * 2];
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            p025f1.d dVar = (p025f1.d) arrayList.get(i4);
            int i5 = i4 * 2;
            long[] jArr = (long[]) this.f206m;
            jArr[i5] = dVar.f5330b;
            jArr[i5 + 1] = dVar.f5331c;
        }
        long[] jArr2 = (long[]) this.f206m;
        long[] jArrCopyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.n = jArrCopyOf;
        Arrays.sort(jArrCopyOf);
    }

    public i(p030g3.n nVar) {
        this.f204k = 22;
        this.f205l = nVar;
        this.f206m = new H0.c();
        this.n = new ArrayList();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public i(h3.f fVar, String str) {
        this(fVar, str, h3.v.f5984b, 17);
        this.f204k = 17;
    }

    public i(String str) {
        this.f204k = 13;
        C0090o c0090o = new C0090o();
        c0090o.f2229l = U.G.n("video/mp2t");
        c0090o.f2230m = U.G.n(str);
        this.f205l = new C0091p(c0090o);
    }

    public i(Context context) {
        this.f204k = 26;
        io.sentry.util.b bVar = new io.sentry.util.b(3, context);
        this.f205l = context;
        this.f206m = bVar;
    }

    public i(r rVar) {
        this.f204k = 27;
        this.f205l = rVar;
    }

    /* JADX WARN: Code duplicated, block: B:82:0x0294  */
    /* JADX WARN: Code duplicated, block: B:85:0x029d  */
    public i(p076s.c cVar) {
        ArrayList arrayList;
        Bundle bundle;
        int i4;
        ArrayList arrayList2;
        char c5;
        Icon iconCreateWithBitmap;
        Bundle bundle2;
        String strE;
        ColorStateList colorStateList;
        PorterDuff.Mode mode;
        int i5;
        this.f204k = 28;
        this.n = new Bundle();
        this.f206m = cVar;
        Context context = cVar.f8376a;
        ArrayList arrayList3 = cVar.f8389q;
        ArrayList arrayList4 = cVar.f8378c;
        ArrayList arrayList5 = cVar.d;
        int i6 = 26;
        if (Build.VERSION.SDK_INT >= 26) {
            this.f205l = AbstractC0009j.a(context, cVar.n);
        } else {
            this.f205l = new Notification.Builder(cVar.f8376a);
        }
        Notification notification = cVar.f8388p;
        int i7 = 0;
        ((Notification.Builder) this.f205l).setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(cVar.f8379e).setContentText(cVar.f8380f).setContentInfo(null).setContentIntent(cVar.g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(0).setProgress(0, 0, false);
        ((Notification.Builder) this.f205l).setLargeIcon((Icon) null);
        ((Notification.Builder) this.f205l).setSubText(null).setUsesChronometer(false).setPriority(cVar.f8381h);
        Iterator it = cVar.f8377b.iterator();
        while (it.hasNext()) {
            p076s.b bVar = (p076s.b) it.next();
            if (bVar.f8372b == null && (i5 = bVar.f8374e) != 0) {
                bVar.f8372b = IconCompat.a(i5);
            }
            IconCompat iconCompat = bVar.f8372b;
            int i8 = i7;
            boolean z4 = bVar.f8373c;
            Bundle bundle3 = bVar.f8371a;
            if (iconCompat != null) {
                int i9 = iconCompat.f3601a;
                switch (i9) {
                    case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                        arrayList3 = arrayList3;
                        arrayList4 = arrayList4;
                        arrayList5 = arrayList5;
                        notification = notification;
                        it = it;
                        c5 = 2;
                        iconCreateWithBitmap = (Icon) iconCompat.f3602b;
                        break;
                    case 0:
                    default:
                        throw new IllegalArgumentException("Unknown type");
                    case 1:
                        arrayList3 = arrayList3;
                        arrayList4 = arrayList4;
                        arrayList5 = arrayList5;
                        notification = notification;
                        it = it;
                        c5 = 2;
                        iconCreateWithBitmap = Icon.createWithBitmap((Bitmap) iconCompat.f3602b);
                        colorStateList = iconCompat.g;
                        if (colorStateList != null) {
                            iconCreateWithBitmap.setTintList(colorStateList);
                        }
                        mode = iconCompat.f3606h;
                        if (mode != IconCompat.f3600k) {
                            iconCreateWithBitmap.setTintMode(mode);
                        }
                        break;
                    case 2:
                        arrayList3 = arrayList3;
                        arrayList4 = arrayList4;
                        arrayList5 = arrayList5;
                        notification = notification;
                        it = it;
                        if (i9 == -1) {
                            Object obj = iconCompat.f3602b;
                            if (Build.VERSION.SDK_INT >= 28) {
                                strE = AbstractC0004e.e(obj);
                            } else {
                                try {
                                    strE = (String) obj.getClass().getMethod("getResPackage", null).invoke(obj, null);
                                } catch (IllegalAccessException e5) {
                                    Log.e("IconCompat", "Unable to get icon package", e5);
                                    strE = null;
                                } catch (NoSuchMethodException e6) {
                                    Log.e("IconCompat", "Unable to get icon package", e6);
                                    strE = null;
                                } catch (InvocationTargetException e7) {
                                    Log.e("IconCompat", "Unable to get icon package", e7);
                                    strE = null;
                                }
                            }
                            c5 = 2;
                            break;
                        } else {
                            c5 = 2;
                            if (i9 == 2) {
                                String str = iconCompat.f3608j;
                                if (str != null && !TextUtils.isEmpty(str)) {
                                    strE = iconCompat.f3608j;
                                } else {
                                    strE = ((String) iconCompat.f3602b).split(":", -1)[i8];
                                }
                            } else {
                                throw new IllegalStateException("called getResPackage() on " + iconCompat);
                            }
                        }
                        iconCreateWithBitmap = Icon.createWithResource(strE, iconCompat.f3604e);
                        colorStateList = iconCompat.g;
                        if (colorStateList != null) {
                            iconCreateWithBitmap.setTintList(colorStateList);
                        }
                        mode = iconCompat.f3606h;
                        if (mode != IconCompat.f3600k) {
                            iconCreateWithBitmap.setTintMode(mode);
                        }
                        break;
                    case 3:
                        iconCreateWithBitmap = Icon.createWithData((byte[]) iconCompat.f3602b, iconCompat.f3604e, iconCompat.f3605f);
                        c5 = 2;
                        colorStateList = iconCompat.g;
                        if (colorStateList != null) {
                            iconCreateWithBitmap.setTintList(colorStateList);
                        }
                        mode = iconCompat.f3606h;
                        if (mode != IconCompat.f3600k) {
                            iconCreateWithBitmap.setTintMode(mode);
                        }
                        break;
                    case 4:
                        iconCreateWithBitmap = Icon.createWithContentUri((String) iconCompat.f3602b);
                        c5 = 2;
                        colorStateList = iconCompat.g;
                        if (colorStateList != null) {
                            iconCreateWithBitmap.setTintList(colorStateList);
                        }
                        mode = iconCompat.f3606h;
                        if (mode != IconCompat.f3600k) {
                            iconCreateWithBitmap.setTintMode(mode);
                        }
                        break;
                    case M.j.STRING_FIELD_NUMBER /* 5 */:
                        if (Build.VERSION.SDK_INT >= i6) {
                            iconCreateWithBitmap = AbstractC0009j.c((Bitmap) iconCompat.f3602b);
                        } else {
                            Bitmap bitmap = (Bitmap) iconCompat.f3602b;
                            int iMin = (int) (Math.min(bitmap.getWidth(), bitmap.getHeight()) * 0.6666667f);
                            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMin, iMin, Bitmap.Config.ARGB_8888);
                            Canvas canvas = new Canvas(bitmapCreateBitmap);
                            Paint paint = new Paint(3);
                            float f3 = iMin * 0.5f;
                            paint.setColor(-16777216);
                            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                            BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                            Matrix matrix = new Matrix();
                            matrix.setTranslate((-(bitmap.getWidth() - iMin)) / 2.0f, (-(bitmap.getHeight() - iMin)) / 2.0f);
                            bitmapShader.setLocalMatrix(matrix);
                            paint.setShader(bitmapShader);
                            canvas.drawCircle(f3, f3, f3 * 0.9166667f, paint);
                            canvas.setBitmap(null);
                            iconCreateWithBitmap = Icon.createWithBitmap(bitmapCreateBitmap);
                        }
                        c5 = 2;
                        colorStateList = iconCompat.g;
                        if (colorStateList != null) {
                            iconCreateWithBitmap.setTintList(colorStateList);
                        }
                        mode = iconCompat.f3606h;
                        if (mode != IconCompat.f3600k) {
                            iconCreateWithBitmap.setTintMode(mode);
                        }
                        break;
                    case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                        if (Build.VERSION.SDK_INT >= 30) {
                            iconCreateWithBitmap = A.b.a(iconCompat.c());
                            c5 = 2;
                            colorStateList = iconCompat.g;
                            if (colorStateList != null) {
                                iconCreateWithBitmap.setTintList(colorStateList);
                            }
                            mode = iconCompat.f3606h;
                            if (mode != IconCompat.f3600k) {
                                iconCreateWithBitmap.setTintMode(mode);
                            }
                        } else {
                            throw new IllegalArgumentException("Context is required to resolve the file uri of the icon: " + iconCompat.c());
                        }
                        break;
                }
            } else {
                arrayList3 = arrayList3;
                arrayList4 = arrayList4;
                arrayList5 = arrayList5;
                notification = notification;
                it = it;
                c5 = 2;
                iconCreateWithBitmap = null;
            }
            Notification.Action.Builder builder = new Notification.Action.Builder(iconCreateWithBitmap, bVar.f8375f, bVar.g);
            if (bundle3 != null) {
                bundle2 = new Bundle(bundle3);
            } else {
                bundle2 = new Bundle();
            }
            bundle2.putBoolean("android.support.allowGeneratedReplies", z4);
            int i10 = Build.VERSION.SDK_INT;
            builder.setAllowGeneratedReplies(z4);
            bundle2.putInt("android.support.action.semanticAction", i8);
            if (i10 >= 28) {
                AbstractC0004e.p(builder);
            }
            if (i10 >= 29) {
                p076s.d.d(builder);
            }
            if (i10 >= 31) {
                p076s.e.c(builder);
            }
            bundle2.putBoolean("android.support.action.showsUserInterface", bVar.d);
            builder.addExtras(bundle2);
            ((Notification.Builder) this.f205l).addAction(builder.build());
            arrayList4 = arrayList4;
            it = it;
            arrayList5 = arrayList5;
            arrayList3 = arrayList3;
            notification = notification;
            i6 = 26;
            i7 = 0;
        }
        ArrayList arrayList6 = arrayList3;
        ArrayList arrayList7 = arrayList4;
        ArrayList arrayList8 = arrayList5;
        Notification notification2 = notification;
        Bundle bundle4 = cVar.f8385l;
        if (bundle4 != null) {
            ((Bundle) this.n).putAll(bundle4);
        }
        ((Notification.Builder) this.f205l).setShowWhen(cVar.f8382i);
        ((Notification.Builder) this.f205l).setLocalOnly(cVar.f8384k);
        ((Notification.Builder) this.f205l).setGroup(null);
        ((Notification.Builder) this.f205l).setSortKey(null);
        ((Notification.Builder) this.f205l).setGroupSummary(false);
        ((Notification.Builder) this.f205l).setCategory(null);
        ((Notification.Builder) this.f205l).setColor(cVar.f8386m);
        ((Notification.Builder) this.f205l).setVisibility(0);
        ((Notification.Builder) this.f205l).setPublicVersion(null);
        ((Notification.Builder) this.f205l).setSound(notification2.sound, notification2.audioAttributes);
        if (Build.VERSION.SDK_INT < 28) {
            if (arrayList7 == null) {
                arrayList2 = null;
            } else {
                arrayList2 = new ArrayList(arrayList7.size());
                Iterator it2 = arrayList7.iterator();
                if (it2.hasNext()) {
                    it2.next().getClass();
                    throw new ClassCastException();
                }
            }
            if (arrayList2 == null) {
                arrayList = arrayList6;
            } else {
                if (arrayList6 != null) {
                    p057o.f fVar = new p057o.f(arrayList6.size() + arrayList2.size());
                    fVar.addAll(arrayList2);
                    fVar.addAll(arrayList6);
                    arrayList2 = new ArrayList(fVar);
                }
                arrayList = arrayList2;
            }
        } else {
            arrayList = arrayList6;
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                ((Notification.Builder) this.f205l).addPerson((String) it3.next());
            }
        }
        if (arrayList8.size() > 0) {
            if (cVar.f8385l == null) {
                cVar.f8385l = new Bundle();
            }
            Bundle bundle5 = cVar.f8385l.getBundle("android.car.EXTENSIONS");
            bundle5 = bundle5 == null ? new Bundle() : bundle5;
            Bundle bundle6 = new Bundle(bundle5);
            Bundle bundle7 = new Bundle();
            int i11 = 0;
            while (i11 < arrayList8.size()) {
                String string = Integer.toString(i11);
                ArrayList arrayList9 = arrayList8;
                p076s.b bVar2 = (p076s.b) arrayList9.get(i11);
                Bundle bundle8 = new Bundle();
                if (bVar2.f8372b == null && (i4 = bVar2.f8374e) != 0) {
                    bVar2.f8372b = IconCompat.a(i4);
                }
                IconCompat iconCompat2 = bVar2.f8372b;
                Bundle bundle9 = bVar2.f8371a;
                bundle8.putInt("icon", iconCompat2 != null ? iconCompat2.b() : 0);
                bundle8.putCharSequence("title", bVar2.f8375f);
                bundle8.putParcelable("actionIntent", bVar2.g);
                if (bundle9 != null) {
                    bundle = new Bundle(bundle9);
                } else {
                    bundle = new Bundle();
                }
                bundle.putBoolean("android.support.allowGeneratedReplies", bVar2.f8373c);
                bundle8.putBundle("extras", bundle);
                bundle8.putParcelableArray("remoteInputs", null);
                bundle8.putBoolean("showsUserInterface", bVar2.d);
                bundle8.putInt("semanticAction", 0);
                bundle7.putBundle(string, bundle8);
                i11++;
                arrayList8 = arrayList9;
            }
            bundle5.putBundle("invisible_actions", bundle7);
            bundle6.putBundle("invisible_actions", bundle7);
            if (cVar.f8385l == null) {
                cVar.f8385l = new Bundle();
            }
            cVar.f8385l.putBundle("android.car.EXTENSIONS", bundle5);
            ((Bundle) this.n).putBundle("android.car.EXTENSIONS", bundle6);
        }
        int i12 = Build.VERSION.SDK_INT;
        ((Notification.Builder) this.f205l).setExtras(cVar.f8385l);
        ((Notification.Builder) this.f205l).setRemoteInputHistory(null);
        if (i12 >= 26) {
            AbstractC0009j.p((Notification.Builder) this.f205l);
            AbstractC0009j.v((Notification.Builder) this.f205l);
            AbstractC0009j.w((Notification.Builder) this.f205l);
            AbstractC0009j.x((Notification.Builder) this.f205l);
            AbstractC0009j.r((Notification.Builder) this.f205l);
            if (!TextUtils.isEmpty(cVar.n)) {
                ((Notification.Builder) this.f205l).setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        }
        if (i12 >= 28) {
            Iterator it4 = arrayList7.iterator();
            if (it4.hasNext()) {
                it4.next().getClass();
                throw new ClassCastException();
            }
        }
        if (i12 >= 29) {
            p076s.d.b((Notification.Builder) this.f205l, cVar.f8387o);
            p076s.d.c((Notification.Builder) this.f205l);
        }
        if (i12 >= 36) {
            F.e.f((Notification.Builder) this.f205l);
        }
    }

    public i(Context context, TypedArray typedArray) {
        this.f204k = 19;
        this.f205l = context;
        this.f206m = typedArray;
    }

    public i(p054n1.k kVar) {
        this.f204k = 21;
        this.f205l = new D.b(30, 0);
        this.f206m = new ArrayList();
        this.n = new ArrayList();
    }

    public i(Y2.b bVar, FlutterJNI flutterJNI) {
        this.f204k = 14;
        p004a3.b bVar2 = new p004a3.b(13, this);
        B2.b bVar3 = new B2.b(bVar, "flutter/accessibility", h3.u.f5981a, (L1.g) null);
        this.f205l = bVar3;
        bVar3.o(bVar2);
        this.f206m = flutterJNI;
    }

    public i(v vVar) {
        this.f204k = 4;
        this.f206m = new HashSet();
        this.n = vVar;
        W2.n nVar = (W2.n) vVar;
        this.f205l = new u[]{new W2.s(nVar.getBinaryMessenger()), new T2.d(new p030g3.b(nVar.getBinaryMessenger()))};
        new p004a3.b(nVar.getBinaryMessenger()).f3376l = this;
    }

    public i(V.n[] nVarArr) {
        this.f204k = 9;
        p015d0.K k4 = new p015d0.K();
        t tVar = new t();
        tVar.f2483c = 1.0f;
        tVar.d = 1.0f;
        V.k kVar = V.k.f2444e;
        tVar.f2484e = kVar;
        tVar.f2485f = kVar;
        tVar.g = kVar;
        tVar.f2486h = kVar;
        ByteBuffer byteBuffer = V.n.f2450a;
        tVar.f2489k = byteBuffer;
        tVar.f2490l = byteBuffer;
        tVar.f2482b = -1;
        V.n[] nVarArr2 = new V.n[nVarArr.length + 2];
        this.f205l = nVarArr2;
        System.arraycopy(nVarArr, 0, nVarArr2, 0, nVarArr.length);
        this.f206m = k4;
        this.n = tVar;
        nVarArr2[nVarArr.length] = k4;
        nVarArr2[nVarArr.length + 1] = tVar;
    }

    public i(i iVar, h3.h hVar) {
        this.f204k = 16;
        this.n = iVar;
        this.f206m = new AtomicReference(null);
        this.f205l = hVar;
    }

    public i(h3.f fVar, Context context, p054n1.k kVar) {
        this.f204k = 24;
        K3.i.e(fVar, "messenger");
        K3.i.e(context, "context");
        this.f205l = fVar;
        this.f206m = context;
        this.n = kVar;
        try {
            InterfaceC0306f.f7890e.getClass();
            C0305e.b(fVar, this, "shared_preferences");
        } catch (Exception e5) {
            Log.e("SharedPreferencesPlugin", "Received exception while setting up SharedPreferencesBackend", e5);
        }
    }

    public i(l lVar) {
        this.f204k = 0;
        this.f205l = lVar;
        this.f206m = new ReentrantLock();
        this.n = new WeakHashMap();
    }

    public i(w wVar) {
        this.f204k = 8;
        this.n = wVar;
        Handler handlerO = X.G.o(null);
        this.f205l = handlerO;
        p015d0.v vVar = new p015d0.v(this);
        this.f206m = vVar;
        wVar.f4889a.registerStreamEventCallback(new D(1, handlerO), vVar);
    }

    public i(C0172g c0172g, p011c0.m mVar) {
        this.f204k = 5;
        this.n = c0172g;
        this.f205l = new HashMap();
        this.f206m = mVar;
    }

    public i(ArrayDeque arrayDeque, BufferedReader bufferedReader) {
        this.f204k = 18;
        this.f206m = arrayDeque;
        this.f205l = bufferedReader;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [b0.C, java.lang.Object] */
    public i(p006b0.E e5, Context context) {
        this.f204k = 6;
        this.n = e5;
        this.f205l = new WeakReference(context);
        ?? r4 = new IntConsumer() { // from class: b0.C
            @Override // java.util.function.IntConsumer
            public final void accept(int i4) {
                E e6 = (E) this.f3950a.n;
                if (e6.f3986f0) {
                    return;
                }
                e6.F(1, 19, Integer.valueOf(i4));
            }
        };
        this.f206m = r4;
        context.registerDeviceIdChangeListener(new D(0, e5.f4005w.a(e5.u, null)), r4);
    }
}

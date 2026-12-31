package B;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Trace;
import io.sentry.metrics.MetricsBatchProcessor;
import java.util.List;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p057o.i f93a = new p057o.i(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ThreadPoolExecutor f94b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f95c;
    public static final p057o.j d;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, MetricsBatchProcessor.MAX_QUEUE_SIZE, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new n());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f94b = threadPoolExecutor;
        f95c = new Object();
        d = new p057o.j(0);
    }

    public static String a(int i4, List list) {
        StringBuilder sb = new StringBuilder();
        for (int i5 = 0; i5 < list.size(); i5++) {
            sb.append(((f) list.get(i5)).g);
            sb.append("-");
            sb.append(i4);
            if (i5 < list.size() - 1) {
                sb.append(";");
            }
        }
        return sb.toString();
    }

    public static i b(String str, Context context, List list, int i4) {
        int i5;
        Typeface typefaceF;
        p057o.i iVar = f93a;
        Trace.beginSection(V.i.M("getFontSync"));
        try {
            Typeface typeface = (Typeface) iVar.a(str);
            if (typeface != null) {
                i iVar2 = new i(typeface);
                Trace.endSection();
                return iVar2;
            }
            try {
                k kVarA = e.a(context, list);
                List list2 = kVarA.f97b;
                int i6 = kVarA.f96a;
                if (i6 == 0) {
                    l[] lVarArr = (l[]) list2.get(0);
                    if (lVarArr == null || lVarArr.length == 0) {
                        i5 = 1;
                    } else {
                        int length = lVarArr.length;
                        int i7 = 0;
                        while (true) {
                            if (i7 >= length) {
                                i5 = 0;
                                break;
                            }
                            int i8 = lVarArr[i7].f102f;
                            if (i8 != 0) {
                                if (i8 >= 0) {
                                    i5 = i8;
                                    break;
                                }
                                i5 = -3;
                                break;
                            }
                            i7++;
                        }
                    }
                } else {
                    if (i6 != 1) {
                        i5 = -3;
                        break;
                    }
                    i5 = -2;
                }
                if (i5 != 0) {
                    i iVar3 = new i(i5);
                    Trace.endSection();
                    return iVar3;
                }
                if (list2.size() <= 1 || Build.VERSION.SDK_INT < 29) {
                    l[] lVarArr2 = (l[]) list2.get(0);
                    p093w.j jVar = p093w.c.f9025a;
                    Trace.beginSection(V.i.M("TypefaceCompat.createFromFontInfo"));
                    try {
                        typefaceF = p093w.c.f9025a.f(context, lVarArr2, i4);
                        Trace.endSection();
                    } catch (Throwable th) {
                        Trace.endSection();
                        throw th;
                    }
                } else {
                    p093w.j jVar2 = p093w.c.f9025a;
                    Trace.beginSection(V.i.M("TypefaceCompat.createFromFontInfoWithFallback"));
                    try {
                        typefaceF = p093w.c.f9025a.g(context, list2, i4);
                        Trace.endSection();
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                }
                if (typefaceF == null) {
                    i iVar4 = new i(-3);
                    Trace.endSection();
                    return iVar4;
                }
                iVar.b(str, typefaceF);
                i iVar5 = new i(typefaceF);
                Trace.endSection();
                return iVar5;
            } catch (PackageManager.NameNotFoundException unused) {
                i iVar6 = new i(-1);
                Trace.endSection();
                return iVar6;
            }
        } catch (Throwable th3) {
            Trace.endSection();
            throw th3;
        }
    }
}

package io.sentry.android.core;

import X.G;
import android.content.res.Configuration;
import io.sentry.android.replay.capture.BufferCaptureStrategy;
import kotlin.jvm.functions.Function2;
import p006b0.E;
import p006b0.SurfaceHolderCallbackC0190z;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6591k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ long f6592l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f6593m;
    public final /* synthetic */ Object n;

    public /* synthetic */ m(AppComponentsBreadcrumbsIntegration appComponentsBreadcrumbsIntegration, long j4, Configuration configuration) {
        this.f6591k = 0;
        this.f6593m = appComponentsBreadcrumbsIntegration;
        this.f6592l = j4;
        this.n = configuration;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i4 = this.f6591k;
        long j4 = this.f6592l;
        Object obj = this.n;
        Object obj2 = this.f6593m;
        switch (i4) {
            case 0:
                ((AppComponentsBreadcrumbsIntegration) obj2).lambda$onConfigurationChanged$0(j4, (Configuration) obj);
                break;
            case 1:
                BufferCaptureStrategy.onScreenshotRecorded$lambda$2((BufferCaptureStrategy) obj2, (Function2) obj, j4);
                break;
            default:
                SurfaceHolderCallbackC0190z surfaceHolderCallbackC0190z = ((p015d0.o) obj2).f4866b;
                String str = G.f2730a;
                E e5 = surfaceHolderCallbackC0190z.f4322k;
                p011c0.f fVar = e5.f4003t;
                p011c0.a aVarK = fVar.K();
                fVar.L(aVarK, 26, new E0.a(aVarK, obj, j4));
                if (e5.f3971T == obj) {
                    e5.n.e(26, new A0.a(19));
                }
                break;
        }
    }

    public /* synthetic */ m(Object obj, Object obj2, long j4, int i4) {
        this.f6591k = i4;
        this.f6593m = obj;
        this.n = obj2;
        this.f6592l = j4;
    }
}

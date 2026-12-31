package A2;

import L2.b0;
import L2.j0;
import O.m;
import O.q;
import O.r;
import U.N;
import U.Q;
import X.n;
import android.app.PendingIntent;
import android.hardware.usb.UsbDevice;
import android.media.AudioTrack;
import android.os.Handler;
import android.view.View;
import android.webkit.ClientCertRequest;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import com.example.mindcloudgo.UsbBridge;
import h3.p;
import io.sentry.IScope;
import io.sentry.ReplayRecording;
import io.sentry.SentryOptions;
import io.sentry.SpanContext;
import io.sentry.android.ndk.NdkScopeObserver;
import io.sentry.android.replay.ReplayCache;
import io.sentry.android.replay.screenshot.PixelCopyStrategy;
import io.sentry.android.replay.util.ExecutorsKt;
import io.sentry.android.replay.util.PersistableLinkedList;
import io.sentry.android.replay.viewhierarchy.ViewHierarchyNode;
import io.sentry.cache.PersistingScopeObserver;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import p006b0.E;
import p006b0.U;
import p015d0.w;
import p053n0.C0285f;
import p053n0.H;
import p053n0.InterfaceC0284e;
import p053n0.s;
import p072r0.B;
import p072r0.Y;
import p088u3.C0344c;
import p088u3.C0350i;
import p091v2.F;
import p091v2.I;
import p091v2.a0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f22k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f23l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f24m;
    public final /* synthetic */ Object n;

    public /* synthetic */ c(Object obj, Object obj2, Object obj3, int i4) {
        this.f22k = i4;
        this.f23l = obj;
        this.f24m = obj2;
        this.n = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() throws Exception {
        switch (this.f22k) {
            case 0:
                l lVar = (l) this.f23l;
                String str = (String) this.f24m;
                HashMap map = (HashMap) this.n;
                p pVar = lVar.f56l;
                if (pVar != null) {
                    pVar.a(str, map, null);
                    return;
                } else {
                    lVar.v(3, "invokeMethodUIThread: tried to call method on closed channel: ".concat(str));
                    return;
                }
            case 1:
                m mVar = (m) this.f23l;
                d4.a aVar = (d4.a) this.f24m;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.n;
                try {
                    r rVarC = p000a.a.C(mVar.f1325k);
                    if (rVarC == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    q qVar = (q) rVarC.f1341a;
                    synchronized (qVar.n) {
                        qVar.f1338p = threadPoolExecutor;
                        break;
                    }
                    rVarC.f1341a.b(new O.l(aVar, threadPoolExecutor));
                    return;
                } catch (Throwable th) {
                    aVar.B(th);
                    threadPoolExecutor.shutdown();
                    return;
                }
            case 2:
                UsbBridge.requestPermission$lambda$2((K3.r) this.f23l, (UsbDevice) this.f24m, (PendingIntent) this.n);
                return;
            case 3:
                U u = (U) this.f23l;
                F f3 = (F) this.f24m;
                B b5 = (B) this.n;
                p011c0.f fVar = u.f4112c;
                a0 a0VarF = f3.f();
                p011c0.e eVar = fVar.d;
                N n = fVar.g;
                n.getClass();
                eVar.getClass();
                eVar.f4418b = I.j(a0VarF);
                if (!a0VarF.isEmpty()) {
                    eVar.f4420e = (B) a0VarF.get(0);
                    b5.getClass();
                    eVar.f4421f = b5;
                }
                if (((B) eVar.d) == null) {
                    eVar.d = p011c0.e.d(n, (I) eVar.f4418b, (B) eVar.f4420e, (Q) eVar.f4417a);
                }
                eVar.i(((E) n).s());
                return;
            case 4:
                AudioTrack audioTrack = (AudioTrack) this.f23l;
                Handler handler = (Handler) this.f24m;
                n nVar = (n) this.n;
                try {
                    audioTrack.flush();
                    audioTrack.release();
                    if (handler.getLooper().getThread().isAlive()) {
                        handler.post(new b0(14, nVar));
                    }
                    synchronized (w.f4886r) {
                        try {
                            int i4 = w.f4888t - 1;
                            w.f4888t = i4;
                            if (i4 == 0) {
                                ScheduledExecutorService scheduledExecutorService = w.f4887s;
                                scheduledExecutorService.getClass();
                                scheduledExecutorService.shutdown();
                                w.f4887s = null;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                        break;
                    }
                    return;
                } catch (Throwable th3) {
                    if (handler.getLooper().getThread().isAlive()) {
                        handler.post(new b0(14, nVar));
                    }
                    synchronized (w.f4886r) {
                        try {
                            int i5 = w.f4888t - 1;
                            w.f4888t = i5;
                            if (i5 == 0) {
                                ScheduledExecutorService scheduledExecutorService2 = w.f4887s;
                                scheduledExecutorService2.getClass();
                                scheduledExecutorService2.shutdown();
                                w.f4887s = null;
                            }
                            throw th3;
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                }
            case M.j.STRING_FIELD_NUMBER /* 5 */:
                ((NdkScopeObserver) this.f23l).lambda$addAttachment$8((byte[]) this.n, (String) this.f24m);
                return;
            case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                PixelCopyStrategy.capture$lambda$2$lambda$1((PixelCopyStrategy) this.f23l, (ViewHierarchyNode) this.f24m, (View) this.n);
                return;
            case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                PixelCopyStrategy.capture$lambda$2$lambda$1$lambda$0((PixelCopyStrategy) this.f23l, (View) this.f24m, (List) this.n);
                return;
            case 8:
                ExecutorsKt.submitSafely$lambda$0((Runnable) this.f23l, (SentryOptions) this.n, (String) this.f24m);
                return;
            case 9:
                PersistableLinkedList.persistRecording$lambda$1((PersistableLinkedList) this.f23l, (ReplayRecording) this.f24m, (ReplayCache) this.n);
                return;
            case 10:
                ((PersistingScopeObserver) this.f23l).lambda$setTrace$10((SpanContext) this.f24m, (IScope) this.n);
                return;
            case 11:
                C0285f c0285f = (C0285f) this.f23l;
                String str2 = (String) this.f24m;
                InterfaceC0284e interfaceC0284e = (InterfaceC0284e) this.n;
                p053n0.q qVar2 = (p053n0.q) c0285f.f7401m.f6746l;
                s sVar = qVar2.d;
                qVar2.f7461c = str2;
                H hC = interfaceC0284e.C();
                if (hC != null) {
                    sVar.n.f7449s.f7503m.put(Integer.valueOf(interfaceC0284e.i()), hC);
                    sVar.f7472F = true;
                }
                sVar.g();
                return;
            case 12:
                p088u3.N n4 = (p088u3.N) this.f23l;
                WebView webView = (WebView) this.f24m;
                ClientCertRequest clientCertRequest = (ClientCertRequest) this.n;
                C0350i c0350i = n4.f8714a;
                j0 j0Var = new j0(6);
                c0350i.getClass();
                K3.i.e(webView, "viewArg");
                K3.i.e(clientCertRequest, "requestArg");
                Q2.b bVar = c0350i.f8751a;
                bVar.getClass();
                if (((C0344c) bVar.f1403m).d(n4)) {
                    new B2.b((h3.f) bVar.f1402l, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedClientCertRequest", bVar.b(), (L1.g) null).n(p100x3.f.q(new Object[]{n4, webView, clientCertRequest}), new Y(29, j0Var));
                    return;
                } else {
                    p066q.a.h("missing-instance-error", "Callback to `WebViewClient.onReceivedClientCertRequest` failed because native instance was not in the instance manager.", "");
                    return;
                }
            default:
                p088u3.N n5 = (p088u3.N) this.f23l;
                WebView webView2 = (WebView) this.f24m;
                WebResourceRequest webResourceRequest = (WebResourceRequest) this.n;
                C0350i c0350i2 = n5.f8714a;
                j0 j0Var2 = new j0(6);
                c0350i2.getClass();
                K3.i.e(webView2, "webViewArg");
                K3.i.e(webResourceRequest, "requestArg");
                Q2.b bVar2 = c0350i2.f8751a;
                bVar2.getClass();
                if (((C0344c) bVar2.f1403m).d(n5)) {
                    new B2.b((h3.f) bVar2.f1402l, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.requestLoading", bVar2.b(), (L1.g) null).n(p100x3.f.q(new Object[]{n5, webView2, webResourceRequest}), new p088u3.E(0, j0Var2));
                    return;
                } else {
                    p066q.a.h("missing-instance-error", "Callback to `WebViewClient.requestLoading` failed because native instance was not in the instance manager.", "");
                    return;
                }
        }
    }

    public /* synthetic */ c(Object obj, Object obj2, String str, int i4) {
        this.f22k = i4;
        this.f23l = obj;
        this.n = obj2;
        this.f24m = str;
    }
}

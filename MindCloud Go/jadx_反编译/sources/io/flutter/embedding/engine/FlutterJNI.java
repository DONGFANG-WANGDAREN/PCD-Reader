package io.flutter.embedding.engine;

import L2.AbstractC0061l;
import L2.b0;
import R.h;
import V.i;
import W2.n;
import X2.b;
import X2.l;
import X2.m;
import Y2.f;
import Y2.j;
import Z2.a;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.MediaExtractor;
import android.os.Build;
import android.os.LocaleList;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.Choreographer;
import android.view.Surface;
import android.view.SurfaceControl;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.Keep;
import h3.u;
import io.flutter.embedding.engine.mutatorsstack.FlutterMutatorsStack;
import io.flutter.embedding.engine.renderer.SurfaceTextureWrapper;
import io.flutter.embedding.engine.renderer.k;
import io.flutter.plugin.platform.C0214a;
import io.flutter.plugin.platform.C0217d;
import io.flutter.plugin.platform.p;
import io.flutter.plugin.platform.q;
import io.flutter.plugin.platform.r;
import io.flutter.plugin.platform.s;
import io.flutter.view.B;
import io.flutter.view.C;
import io.flutter.view.C0221c;
import io.flutter.view.FlutterCallbackInformation;
import io.flutter.view.TextureRegistry$ImageConsumer;
import io.flutter.view.g;
import io.flutter.view.o;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import p004a3.c;
import p004a3.d;
import p004a3.e;

/* JADX INFO: loaded from: classes.dex */
@Keep
public class FlutterJNI {
    private static final String TAG = "FlutterJNI";
    private static m asyncWaitForVsyncDelegate = null;
    private static float displayDensity = -1.0f;
    private static float displayHeight = -1.0f;
    private static float displayWidth = -1.0f;
    private static boolean initCalled = false;
    private static boolean loadLibraryCalled = false;
    private static boolean prefetchDefaultFontManagerCalled = false;
    private static float refreshRateFPS = 60.0f;
    private static String vmServiceUri;
    private l accessibilityDelegate;
    private a deferredComponentManager;
    private p037i3.a localizationPlugin;
    private Long nativeShellHolderId;
    private j platformMessageHandler;
    private s platformViewsController;
    private r platformViewsController2;
    private p030g3.m settingsChannel;
    private ReentrantReadWriteLock shellHolderLock = new ReentrantReadWriteLock();
    private final Set<b> engineLifecycleListeners = new CopyOnWriteArraySet();
    private final Set<k> flutterUiDisplayListeners = new CopyOnWriteArraySet();
    private final Set<io.flutter.embedding.engine.renderer.l> flutterUiResizeListeners = new CopyOnWriteArraySet();
    private final Looper mainLooper = Looper.getMainLooper();

    private static void asyncWaitForVsync(long j4) {
        m mVar = asyncWaitForVsyncDelegate;
        if (mVar == null) {
            throw new IllegalStateException("An AsyncWaitForVsyncDelegate must be registered with FlutterJNI before asyncWaitForVsync() is invoked.");
        }
        C0221c c0221c = (C0221c) mVar;
        c0221c.getClass();
        Choreographer choreographer = Choreographer.getInstance();
        C c5 = (C) c0221c.f6420a;
        B b5 = c5.f6418c;
        if (b5 != null) {
            b5.f6412a = j4;
            c5.f6418c = null;
        } else {
            b5 = new B(c5, j4);
        }
        choreographer.postFrameCallback(b5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    public static Bitmap decodeImage(ByteBuffer byteBuffer, long j4) {
        c cVar;
        p004a3.b bVar = 0;
        bVar = 0;
        if (Build.VERSION.SDK_INT < 28) {
            return null;
        }
        X2.k kVar = new X2.k(j4);
        e eVar = new e();
        int iRemaining = byteBuffer.remaining();
        byte[] bArr = new byte[iRemaining];
        byteBuffer.get(bArr);
        byteBuffer.rewind();
        int i4 = 1;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(bArr, 0, iRemaining, options);
            eVar.f3380b = options.outMimeType;
            eVar.f3383f = options.outHeight;
            eVar.g = options.outWidth;
        } catch (Exception e5) {
            Log.e("BitmapMetadataReader", "Failed to decode image for mime type", e5);
        }
        if ("image/heif".equals((String) eVar.f3380b)) {
            try {
                d dVar = new d(bArr);
                MediaExtractor mediaExtractor = new MediaExtractor();
                mediaExtractor.setDataSource(dVar);
                i.y(eVar, mediaExtractor);
            } catch (Exception e6) {
                Log.e("MediaMetadataReader", "Failed to decode HEIF image using MediaExtractor", e6);
            }
            nativeImageHeaderCallback(kVar.f2960k, eVar.f3379a, eVar.f3381c);
            try {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                try {
                    h hVar = new h(byteArrayInputStream);
                    R.d dVarC = hVar.c("Orientation");
                    if (dVarC != null) {
                        try {
                            i4 = dVarC.i(hVar.g);
                        } catch (NumberFormatException unused) {
                        }
                    }
                    eVar.f3382e = i4;
                    byteArrayInputStream.close();
                } catch (Throwable th) {
                    try {
                        byteArrayInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException e7) {
                Log.e("ExifMetadataReader", "Failed to read EXIF metadata", e7);
            }
        }
        if ("image/heif".equals((String) eVar.f3380b)) {
            int i5 = Build.VERSION.SDK_INT;
            if (i5 == 36) {
                cVar = new c(bVar, 0);
            } else if (i5 < 36) {
                cVar = new c(bVar, 1);
            }
            bVar = cVar;
        }
        if (bVar == 0) {
            bVar = new p004a3.b(0, kVar);
        }
        return bVar.g(byteBuffer, eVar);
    }

    private void ensureAttachedToNative() {
        if (this.nativeShellHolderId == null) {
            throw new RuntimeException("Cannot execute operation because FlutterJNI is not attached to native.");
        }
    }

    private void ensureNotAttachedToNative() {
        if (this.nativeShellHolderId != null) {
            throw new RuntimeException("Cannot execute operation because FlutterJNI is attached to native.");
        }
    }

    private void ensureRunningOnMainThread() {
        if (Looper.myLooper() == this.mainLooper) {
            return;
        }
        throw new RuntimeException("Methods marked with @UiThread must be executed on the main thread. Current thread: " + Thread.currentThread().getName());
    }

    public static String getVMServiceUri() {
        return vmServiceUri;
    }

    private void handlePlatformMessageResponse(int i4, ByteBuffer byteBuffer) {
        h3.e eVar;
        j jVar = this.platformMessageHandler;
        if (jVar == null || (eVar = (h3.e) ((Y2.i) jVar).f3158p.remove(Integer.valueOf(i4))) == null) {
            return;
        }
        try {
            eVar.a(byteBuffer);
            if (byteBuffer == null || !byteBuffer.isDirect()) {
                return;
            }
            byteBuffer.limit(0);
        } catch (Error e5) {
            Thread threadCurrentThread = Thread.currentThread();
            if (threadCurrentThread.getUncaughtExceptionHandler() == null) {
                throw e5;
            }
            threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, e5);
        } catch (Exception e6) {
            Log.e("DartMessenger", "Uncaught exception in binary message reply handler", e6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$loadLibrary$0(String str) {
    }

    private native long nativeAttach(FlutterJNI flutterJNI);

    private native void nativeCleanupMessageData(long j4);

    private native void nativeDeferredComponentInstallFailure(int i4, String str, boolean z4);

    private native void nativeDestroy(long j4);

    private native void nativeDispatchEmptyPlatformMessage(long j4, String str, int i4);

    private native void nativeDispatchPlatformMessage(long j4, String str, ByteBuffer byteBuffer, int i4, int i5);

    private native void nativeDispatchPointerDataPacket(long j4, ByteBuffer byteBuffer, int i4);

    private native void nativeDispatchSemanticsAction(long j4, int i4, int i5, ByteBuffer byteBuffer, int i6);

    private native boolean nativeFlutterTextUtilsIsEmoji(int i4);

    private native boolean nativeFlutterTextUtilsIsEmojiModifier(int i4);

    private native boolean nativeFlutterTextUtilsIsEmojiModifierBase(int i4);

    private native boolean nativeFlutterTextUtilsIsRegionalIndicator(int i4);

    private native boolean nativeFlutterTextUtilsIsVariationSelector(int i4);

    private native Bitmap nativeGetBitmap(long j4);

    private native boolean nativeGetIsSoftwareRenderingEnabled();

    public static native void nativeImageHeaderCallback(long j4, int i4, int i5);

    private static native void nativeInit(Context context, String[] strArr, String str, String str2, String str3, long j4, int i4);

    private native void nativeInvokePlatformMessageEmptyResponseCallback(long j4, int i4);

    private native void nativeInvokePlatformMessageResponseCallback(long j4, int i4, ByteBuffer byteBuffer, int i5);

    private native boolean nativeIsSurfaceControlEnabled(long j4);

    private native void nativeLoadDartDeferredLibrary(long j4, int i4, String[] strArr);

    @Deprecated
    public static native FlutterCallbackInformation nativeLookupCallbackInformation(long j4);

    private native void nativeMarkTextureFrameAvailable(long j4, long j5);

    private native void nativeNotifyLowMemoryWarning(long j4);

    private native void nativeOnVsync(long j4, long j5, long j6);

    private static native void nativePrefetchDefaultFontManager();

    private native void nativeRegisterImageTexture(long j4, long j5, WeakReference<TextureRegistry$ImageConsumer> weakReference, boolean z4);

    private native void nativeRegisterTexture(long j4, long j5, WeakReference<SurfaceTextureWrapper> weakReference);

    private native void nativeRunBundleAndSnapshotFromLibrary(long j4, String str, String str2, String str3, AssetManager assetManager, List<String> list, long j5);

    private native void nativeScheduleFrame(long j4);

    private native void nativeSetAccessibilityFeatures(long j4, int i4);

    private native void nativeSetSemanticsEnabled(long j4, boolean z4);

    private native void nativeSetViewportMetrics(long j4, float f3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int[] iArr, int[] iArr2, int[] iArr3, int i19, int i20, int i21, int i22, int i23, int i24, int i25, int i26);

    private native FlutterJNI nativeSpawn(long j4, String str, String str2, String str3, List<String> list, long j5);

    private native void nativeSurfaceChanged(long j4, int i4, int i5);

    private native void nativeSurfaceCreated(long j4, Surface surface);

    private native void nativeSurfaceDestroyed(long j4);

    private native void nativeSurfaceWindowChanged(long j4, Surface surface);

    private native void nativeUnregisterTexture(long j4, long j5);

    private native void nativeUpdateDisplayMetrics(long j4);

    private native void nativeUpdateJavaAssetManager(long j4, AssetManager assetManager, String str);

    private native void nativeUpdateRefreshRate(float f3);

    private void onPreEngineRestart() {
        Iterator<b> it = this.engineLifecycleListeners.iterator();
        while (it.hasNext()) {
            it.next().b();
        }
    }

    private void setApplicationLocale(String str) {
        ensureRunningOnMainThread();
        l lVar = this.accessibilityDelegate;
        if (lVar != null) {
            ((o) ((C0221c) lVar).f6420a).f6519m = str;
        }
    }

    private void updateCustomAccessibilityActions(ByteBuffer byteBuffer, String[] strArr) {
        ensureRunningOnMainThread();
        l lVar = this.accessibilityDelegate;
        if (lVar != null) {
            C0221c c0221c = (C0221c) lVar;
            c0221c.getClass();
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            o oVar = (o) c0221c.f6420a;
            oVar.getClass();
            while (byteBuffer.hasRemaining()) {
                io.flutter.view.k kVarB = oVar.b(byteBuffer.getInt());
                kVarB.f6450c = byteBuffer.getInt();
                kVarB.d = o.d(byteBuffer, strArr);
                kVarB.f6451e = o.d(byteBuffer, strArr);
            }
        }
    }

    private void updateSemantics(ByteBuffer byteBuffer, String[] strArr, ByteBuffer[] byteBufferArr) {
        ensureRunningOnMainThread();
        l lVar = this.accessibilityDelegate;
        if (lVar != null) {
            ((C0221c) lVar).a(byteBuffer, strArr, byteBufferArr);
        }
    }

    public boolean IsSurfaceControlEnabled() {
        return nativeIsSurfaceControlEnabled(this.nativeShellHolderId.longValue());
    }

    public void addEngineLifecycleListener(b bVar) {
        ensureRunningOnMainThread();
        this.engineLifecycleListeners.add(bVar);
    }

    public void addIsDisplayingFlutterUiListener(k kVar) {
        ensureRunningOnMainThread();
        this.flutterUiDisplayListeners.add(kVar);
    }

    public void addResizingFlutterUiListener(io.flutter.embedding.engine.renderer.l lVar) {
        ensureRunningOnMainThread();
        this.flutterUiResizeListeners.add(lVar);
    }

    @SuppressLint({"NewApi"})
    public void applyTransactions() {
        r rVar = this.platformViewsController2;
        if (rVar == null) {
            throw new RuntimeException("");
        }
        ArrayList arrayList = rVar.f6365v;
        SurfaceControl.Transaction transactionH = p.h();
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            transactionH = transactionH.merge(I1.a.g(arrayList.get(i4)));
        }
        transactionH.apply();
        arrayList.clear();
    }

    public void attachToNative() {
        ensureRunningOnMainThread();
        ensureNotAttachedToNative();
        this.shellHolderLock.writeLock().lock();
        try {
            this.nativeShellHolderId = Long.valueOf(performNativeAttach(this));
        } finally {
            this.shellHolderLock.writeLock().unlock();
        }
    }

    public void cleanupMessageData(long j4) {
        nativeCleanupMessageData(j4);
    }

    public String[] computePlatformResolvedLocale(String[] strArr) {
        Locale locale;
        Locale localeLookup;
        if (this.localizationPlugin == null) {
            return new String[0];
        }
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < strArr.length; i4 += 3) {
            String str = strArr[i4];
            String str2 = strArr[i4 + 1];
            String str3 = strArr[i4 + 2];
            Locale.Builder builder = new Locale.Builder();
            if (!str.isEmpty()) {
                builder.setLanguage(str);
            }
            if (!str2.isEmpty()) {
                builder.setRegion(str2);
            }
            if (!str3.isEmpty()) {
                builder.setScript(str3);
            }
            arrayList.add(builder.build());
        }
        Context context = this.localizationPlugin.f6213b;
        if (arrayList.isEmpty()) {
            localeLookup = null;
        } else if (Build.VERSION.SDK_INT >= 26) {
            ArrayList arrayList2 = new ArrayList();
            LocaleList locales = context.getResources().getConfiguration().getLocales();
            int size = locales.size();
            for (int i5 = 0; i5 < size; i5++) {
                Locale locale2 = locales.get(i5);
                String language = locale2.getLanguage();
                if (!locale2.getScript().isEmpty()) {
                    language = language + "-" + locale2.getScript();
                }
                if (!locale2.getCountry().isEmpty()) {
                    language = language + "-" + locale2.getCountry();
                }
                arrayList2.add(AbstractC0061l.p(language));
                AbstractC0061l.D();
                arrayList2.add(AbstractC0061l.p(locale2.getLanguage()));
                AbstractC0061l.D();
                arrayList2.add(AbstractC0061l.p(locale2.getLanguage() + "-*"));
            }
            localeLookup = Locale.lookup(arrayList2, arrayList);
            if (localeLookup == null) {
                localeLookup = (Locale) arrayList.get(0);
            }
        } else {
            LocaleList locales2 = context.getResources().getConfiguration().getLocales();
            int i6 = 0;
            while (true) {
                if (i6 < locales2.size()) {
                    Locale locale3 = locales2.get(i6);
                    Iterator it = arrayList.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            locale = (Locale) it.next();
                            if (locale3.equals(locale)) {
                            }
                        } else {
                            Iterator it2 = arrayList.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    locale = (Locale) it2.next();
                                    if (locale3.getLanguage().equals(locale.toLanguageTag())) {
                                    }
                                } else {
                                    Iterator it3 = arrayList.iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            locale = (Locale) it3.next();
                                            if (locale3.getLanguage().equals(locale.getLanguage())) {
                                            }
                                        } else {
                                            i6++;
                                        }
                                    }
                                }
                            }
                        }
                        localeLookup = locale;
                    }
                } else {
                    localeLookup = (Locale) arrayList.get(0);
                }
            }
        }
        return localeLookup == null ? new String[0] : new String[]{localeLookup.getLanguage(), localeLookup.getCountry(), localeLookup.getScript()};
    }

    public FlutterOverlaySurface createOverlaySurface() {
        ensureRunningOnMainThread();
        s sVar = this.platformViewsController;
        if (sVar == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to position an overlay surface");
        }
        Context context = sVar.n.getContext();
        int width = sVar.n.getWidth();
        int height = sVar.n.getHeight();
        C0214a c0214a = sVar.f6383s;
        C0217d c0217d = new C0217d(context, width, height, 2);
        c0217d.f6325r = c0214a;
        int i4 = sVar.f6387z;
        sVar.f6387z = i4 + 1;
        sVar.x.put(i4, c0217d);
        return new FlutterOverlaySurface(i4, c0217d.getSurface());
    }

    @SuppressLint({"NewApi"})
    public FlutterOverlaySurface createOverlaySurface2() {
        r rVar = this.platformViewsController2;
        if (rVar == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to position an overlay surface");
        }
        if (rVar.x == null) {
            SurfaceControl.Builder builderG = p.g();
            builderG.setBufferSize(rVar.n.getWidth(), rVar.n.getHeight());
            builderG.setFormat(1);
            builderG.setName("Flutter Overlay Surface");
            builderG.setOpaque(false);
            builderG.setHidden(false);
            SurfaceControl surfaceControlBuild = builderG.build();
            SurfaceControl.Transaction transactionBuildReparentTransaction = rVar.n.getRootSurfaceControl().buildReparentTransaction(surfaceControlBuild);
            transactionBuildReparentTransaction.setLayer(surfaceControlBuild, 1000);
            transactionBuildReparentTransaction.apply();
            rVar.x = p.f(surfaceControlBuild);
            rVar.y = surfaceControlBuild;
        }
        return new FlutterOverlaySurface(0, rVar.x);
    }

    @SuppressLint({"NewApi"})
    public SurfaceControl.Transaction createTransaction() {
        r rVar = this.platformViewsController2;
        if (rVar == null) {
            throw new RuntimeException("");
        }
        SurfaceControl.Transaction transactionH = p.h();
        rVar.f6365v.add(transactionH);
        return transactionH;
    }

    public void deferredComponentInstallFailure(int i4, String str, boolean z4) {
        ensureRunningOnMainThread();
        nativeDeferredComponentInstallFailure(i4, str, z4);
    }

    @SuppressLint({"NewApi"})
    public void destroyOverlaySurface2() {
        ensureRunningOnMainThread();
        r rVar = this.platformViewsController2;
        if (rVar == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to destroy an overlay surface");
        }
        Surface surface = rVar.x;
        if (surface != null) {
            surface.release();
            rVar.x = null;
            rVar.y = null;
        }
    }

    public void destroyOverlaySurfaces() {
        ensureRunningOnMainThread();
        s sVar = this.platformViewsController;
        if (sVar == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to destroy an overlay surface");
        }
        sVar.c();
    }

    public void detachFromNativeAndReleaseResources() {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        this.shellHolderLock.writeLock().lock();
        try {
            nativeDestroy(this.nativeShellHolderId.longValue());
            this.nativeShellHolderId = null;
        } finally {
            this.shellHolderLock.writeLock().unlock();
        }
    }

    public void dispatchEmptyPlatformMessage(String str, int i4) {
        ensureRunningOnMainThread();
        if (isAttached()) {
            nativeDispatchEmptyPlatformMessage(this.nativeShellHolderId.longValue(), str, i4);
            return;
        }
        Log.w(TAG, "Tried to send a platform message to Flutter, but FlutterJNI was detached from native C++. Could not send. Channel: " + str + ". Response ID: " + i4);
    }

    public void dispatchPlatformMessage(String str, ByteBuffer byteBuffer, int i4, int i5) {
        ensureRunningOnMainThread();
        if (isAttached()) {
            nativeDispatchPlatformMessage(this.nativeShellHolderId.longValue(), str, byteBuffer, i4, i5);
            return;
        }
        Log.w(TAG, "Tried to send a platform message to Flutter, but FlutterJNI was detached from native C++. Could not send. Channel: " + str + ". Response ID: " + i5);
    }

    public void dispatchPointerDataPacket(ByteBuffer byteBuffer, int i4) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeDispatchPointerDataPacket(this.nativeShellHolderId.longValue(), byteBuffer, i4);
    }

    public void dispatchSemanticsAction(int i4, g gVar) {
        dispatchSemanticsAction(i4, gVar, null);
    }

    @SuppressLint({"NewApi"})
    public void endFrame2() {
        r rVar = this.platformViewsController2;
        if (rVar == null) {
            throw new RuntimeException("");
        }
        ArrayList arrayList = rVar.f6366w;
        SurfaceControl.Transaction transactionH = p.h();
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            transactionH = transactionH.merge(I1.a.g(arrayList.get(i4)));
        }
        arrayList.clear();
        rVar.n.invalidate();
        rVar.n.getRootSurfaceControl().applyTransactionOnDraw(transactionH);
    }

    public Bitmap getBitmap() {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        return nativeGetBitmap(this.nativeShellHolderId.longValue());
    }

    public boolean getIsSoftwareRenderingEnabled() {
        return nativeGetIsSoftwareRenderingEnabled();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x006e  */
    public float getScaledFontSize(float f3, int i4) {
        p030g3.l lVar;
        p030g3.m mVar = this.settingsChannel;
        DisplayMetrics displayMetrics = null;
        if (mVar != null) {
            C1.i iVar = mVar.f5704a;
            ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) iVar.f205l;
            if (((p030g3.l) iVar.f206m) == null) {
                iVar.f206m = (p030g3.l) concurrentLinkedQueue.poll();
            }
            while (true) {
                lVar = (p030g3.l) iVar.f206m;
                if (lVar == null || lVar.f5702a >= i4) {
                    break;
                }
                iVar.f206m = (p030g3.l) concurrentLinkedQueue.poll();
            }
            if (lVar == null) {
                Log.e("SettingsChannel", "Cannot find config with generation: " + i4 + ", after exhausting the queue.");
            } else if (lVar.f5702a != i4) {
                Log.e("SettingsChannel", "Cannot find config with generation: " + i4 + ", the oldest config is now: " + ((p030g3.l) iVar.f206m).f5702a);
            } else if (lVar != null) {
                displayMetrics = lVar.f5703b;
            }
            lVar = null;
            if (lVar != null) {
                displayMetrics = lVar.f5703b;
            }
        }
        if (displayMetrics != null) {
            return TypedValue.applyDimension(2, f3, displayMetrics) / displayMetrics.density;
        }
        Log.e(TAG, "getScaledFontSize called with configurationId " + i4 + ", which can't be found.");
        return -1.0f;
    }

    public void handlePlatformMessage(String str, ByteBuffer byteBuffer, int i4, long j4) {
        f fVar;
        boolean z4;
        j jVar = this.platformMessageHandler;
        if (jVar == null) {
            nativeCleanupMessageData(j4);
            return;
        }
        Y2.i iVar = (Y2.i) jVar;
        synchronized (iVar.n) {
            try {
                fVar = (f) iVar.f3155l.get(str);
                z4 = iVar.f3157o.get() && fVar == null;
                if (z4) {
                    if (!iVar.f3156m.containsKey(str)) {
                        iVar.f3156m.put(str, new LinkedList());
                    }
                    ((List) iVar.f3156m.get(str)).add(new Y2.d(j4, byteBuffer, i4));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z4) {
            return;
        }
        iVar.a(str, fVar, byteBuffer, i4, j4);
    }

    @SuppressLint({"NewApi"})
    public void hideOverlaySurface2() {
        r rVar = this.platformViewsController2;
        if (rVar == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to destroy an overlay surface");
        }
        if (rVar.y == null) {
            return;
        }
        SurfaceControl.Transaction transactionH = p.h();
        rVar.f6365v.add(transactionH);
        transactionH.setVisibility(rVar.y, false);
    }

    @SuppressLint({"NewApi"})
    public void hidePlatformView2(int i4) {
        ensureRunningOnMainThread();
        r rVar = this.platformViewsController2;
        if (rVar == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to hide a platform view");
        }
        if (rVar.a(i4)) {
            ((p014c3.b) rVar.f6364t.get(i4)).setVisibility(8);
        }
    }

    public void init(Context context, String[] strArr, String str, String str2, String str3, long j4, int i4) {
        if (initCalled) {
            Log.w(TAG, "FlutterJNI.init called more than once");
        }
        nativeInit(context, strArr, str, str2, str3, j4, i4);
        initCalled = true;
    }

    public void invokePlatformMessageEmptyResponseCallback(int i4) {
        this.shellHolderLock.readLock().lock();
        try {
            if (isAttached()) {
                nativeInvokePlatformMessageEmptyResponseCallback(this.nativeShellHolderId.longValue(), i4);
            } else {
                Log.w(TAG, "Tried to send a platform message response, but FlutterJNI was detached from native C++. Could not send. Response ID: " + i4);
            }
        } finally {
            this.shellHolderLock.readLock().unlock();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v9, types: [io.flutter.embedding.engine.FlutterJNI] */
    public void invokePlatformMessageResponseCallback(int i4, ByteBuffer byteBuffer, int i5) throws Throwable {
        FlutterJNI flutterJNIIsAttached;
        if (!byteBuffer.isDirect()) {
            throw new IllegalArgumentException("Expected a direct ByteBuffer.");
        }
        this.shellHolderLock.readLock().lock();
        try {
            flutterJNIIsAttached = isAttached();
            try {
                if (flutterJNIIsAttached != 0) {
                    FlutterJNI flutterJNI = this;
                    flutterJNI.nativeInvokePlatformMessageResponseCallback(this.nativeShellHolderId.longValue(), i4, byteBuffer, i5);
                    flutterJNIIsAttached = flutterJNI;
                } else {
                    flutterJNIIsAttached = this;
                    Log.w(TAG, "Tried to send a platform message response, but FlutterJNI was detached from native C++. Could not send. Response ID: " + i4);
                }
                flutterJNIIsAttached.shellHolderLock.readLock().unlock();
            } catch (Throwable th) {
                th = th;
                Throwable th2 = th;
                flutterJNIIsAttached.shellHolderLock.readLock().unlock();
                throw th2;
            }
        } catch (Throwable th3) {
            th = th3;
            flutterJNIIsAttached = this;
        }
    }

    public boolean isAttached() {
        return this.nativeShellHolderId != null;
    }

    public boolean isCodePointEmoji(int i4) {
        return nativeFlutterTextUtilsIsEmoji(i4);
    }

    public boolean isCodePointEmojiModifier(int i4) {
        return nativeFlutterTextUtilsIsEmojiModifier(i4);
    }

    public boolean isCodePointEmojiModifierBase(int i4) {
        return nativeFlutterTextUtilsIsEmojiModifierBase(i4);
    }

    public boolean isCodePointRegionalIndicator(int i4) {
        return nativeFlutterTextUtilsIsRegionalIndicator(i4);
    }

    public boolean isCodePointVariantSelector(int i4) {
        return nativeFlutterTextUtilsIsVariationSelector(i4);
    }

    public void loadDartDeferredLibrary(int i4, String[] strArr) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeLoadDartDeferredLibrary(this.nativeShellHolderId.longValue(), i4, strArr);
    }

    public void loadLibrary(Context context) throws Throwable {
        String[] strArrT;
        InputStream inputStream;
        InputStream inputStream2;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        if (loadLibraryCalled) {
            Log.w(TAG, "FlutterJNI.loadLibrary called more than once");
        }
        A0.a aVar = new A0.a(15);
        B2.b bVar = new B2.b(4);
        bVar.f164o = aVar;
        if (context == null) {
            throw new IllegalArgumentException("Given context is null");
        }
        bVar.i("Beginning load of %s...", "flutter");
        L1.g gVar = (L1.g) bVar.f163m;
        HashSet hashSet = (HashSet) bVar.f162l;
        if (hashSet.contains("flutter")) {
            bVar.i("%s already loaded previously!", "flutter");
        } else {
            T2.d dVar = null;
            try {
                gVar.getClass();
                System.loadLibrary("flutter");
                hashSet.add("flutter");
                bVar.i("%s (%s) was loaded normally!", "flutter", null);
            } catch (UnsatisfiedLinkError e5) {
                bVar.i("Loading the library normally failed: %s", Log.getStackTraceString(e5));
                bVar.i("%s (%s) was not loaded normally, re-linking...", "flutter", null);
                File fileH = bVar.h(context);
                if (!fileH.exists()) {
                    File dir = context.getDir("lib", 0);
                    File fileH2 = bVar.h(context);
                    gVar.getClass();
                    File[] fileArrListFiles = dir.listFiles(new Q1.b(System.mapLibraryName("flutter")));
                    if (fileArrListFiles != null) {
                        for (File file : fileArrListFiles) {
                            if (!file.getAbsolutePath().equals(fileH2.getAbsolutePath())) {
                                file.delete();
                            }
                        }
                    }
                    p008b2.g gVar2 = (p008b2.g) bVar.n;
                    String[] strArr = Build.SUPPORTED_ABIS;
                    if (strArr.length <= 0) {
                        String str = Build.CPU_ABI2;
                        strArr = (str == null || str.length() == 0) ? new String[]{Build.CPU_ABI} : new String[]{Build.CPU_ABI, str};
                    }
                    String strMapLibraryName = System.mapLibraryName("flutter");
                    gVar2.getClass();
                    try {
                        T2.d dVarR = p008b2.g.r(context, strArr, strMapLibraryName, bVar);
                        try {
                            if (dVarR == null) {
                                try {
                                    strArrT = p008b2.g.t(context, strMapLibraryName);
                                } catch (Exception e6) {
                                    strArrT = new String[]{e6.toString()};
                                }
                                StringBuilder sb = new StringBuilder("Could not find '");
                                sb.append(strMapLibraryName);
                                sb.append("'. Looked for: ");
                                sb.append(Arrays.toString(strArr));
                                sb.append(", but only found: ");
                                throw new Q1.a(p066q.a.f(sb, Arrays.toString(strArrT), "."));
                            }
                            ZipFile zipFile = (ZipFile) dVarR.f2005l;
                            int i4 = 0;
                            while (true) {
                                int i5 = i4 + 1;
                                if (i4 >= 5) {
                                    if (((A0.a) bVar.f164o) == null) {
                                        break;
                                    }
                                    lambda$loadLibrary$0("FATAL! Couldn't extract the library from the APK!");
                                    break;
                                }
                                bVar.i("Found %s! Extracting...", strMapLibraryName);
                                try {
                                    if (fileH.exists() || fileH.createNewFile()) {
                                        try {
                                            inputStream2 = zipFile.getInputStream((ZipEntry) dVarR.f2006m);
                                            try {
                                                fileOutputStream2 = new FileOutputStream(fileH);
                                                try {
                                                    byte[] bArr = new byte[4096];
                                                    long j4 = 0;
                                                    while (true) {
                                                        int i6 = inputStream2.read(bArr);
                                                        if (i6 == -1) {
                                                            break;
                                                        }
                                                        fileOutputStream2.write(bArr, 0, i6);
                                                        j4 += (long) i6;
                                                    }
                                                    fileOutputStream2.flush();
                                                    fileOutputStream2.getFD().sync();
                                                    if (j4 == fileH.length()) {
                                                        p008b2.g.o(inputStream2);
                                                        p008b2.g.o(fileOutputStream2);
                                                        fileH.setReadable(true, false);
                                                        fileH.setExecutable(true, false);
                                                        fileH.setWritable(true);
                                                        break;
                                                    }
                                                    p008b2.g.o(inputStream2);
                                                    p008b2.g.o(fileOutputStream2);
                                                } catch (FileNotFoundException unused) {
                                                    p008b2.g.o(inputStream2);
                                                    p008b2.g.o(fileOutputStream2);
                                                    i4 = i5;
                                                } catch (IOException unused2) {
                                                    p008b2.g.o(inputStream2);
                                                    p008b2.g.o(fileOutputStream2);
                                                    i4 = i5;
                                                } catch (Throwable th) {
                                                    th = th;
                                                    inputStream = inputStream2;
                                                    fileOutputStream = fileOutputStream2;
                                                    p008b2.g.o(inputStream);
                                                    p008b2.g.o(fileOutputStream);
                                                    throw th;
                                                }
                                            } catch (FileNotFoundException unused3) {
                                                fileOutputStream2 = null;
                                                p008b2.g.o(inputStream2);
                                                p008b2.g.o(fileOutputStream2);
                                                i4 = i5;
                                            } catch (IOException unused4) {
                                                fileOutputStream2 = null;
                                                p008b2.g.o(inputStream2);
                                                p008b2.g.o(fileOutputStream2);
                                                i4 = i5;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                inputStream = inputStream2;
                                                fileOutputStream = null;
                                                p008b2.g.o(inputStream);
                                                p008b2.g.o(fileOutputStream);
                                                throw th;
                                            }
                                        } catch (FileNotFoundException unused5) {
                                            inputStream2 = null;
                                        } catch (IOException unused6) {
                                            inputStream2 = null;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            inputStream = null;
                                        }
                                    }
                                } catch (IOException unused7) {
                                }
                                i4 = i5;
                            }
                            try {
                                zipFile.close();
                            } catch (IOException unused8) {
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            dVar = dVarR;
                            if (dVar != null) {
                                try {
                                    ((ZipFile) dVar.f2005l).close();
                                } catch (IOException unused9) {
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                    }
                }
                String absolutePath = fileH.getAbsolutePath();
                gVar.getClass();
                System.load(absolutePath);
                hashSet.add("flutter");
                bVar.i("%s (%s) was re-linked!", "flutter", null);
            }
        }
        loadLibraryCalled = true;
    }

    public void markTextureFrameAvailable(long j4) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeMarkTextureFrameAvailable(this.nativeShellHolderId.longValue(), j4);
    }

    public void maybeResizeSurfaceView(int i4, int i5) {
        boolean z4;
        Iterator<io.flutter.embedding.engine.renderer.l> it = this.flutterUiResizeListeners.iterator();
        while (it.hasNext()) {
            View view = ((W2.l) it.next()).f2632a.f2648m;
            if (view != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                boolean z5 = true;
                if (view.getHeight() != i5) {
                    layoutParams.height = i5;
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (view.getWidth() != i4) {
                    layoutParams.width = i4;
                } else {
                    z5 = z4;
                }
                if (z5) {
                    view.setLayoutParams(layoutParams);
                }
            } else {
                Log.e("FlutterView", "Flutter engine view not set.");
            }
        }
    }

    public void notifyLowMemoryWarning() {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeNotifyLowMemoryWarning(this.nativeShellHolderId.longValue());
    }

    public void onBeginFrame() {
        ensureRunningOnMainThread();
        s sVar = this.platformViewsController;
        if (sVar == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to begin the frame");
        }
        sVar.f6371C.clear();
        sVar.f6372D.clear();
    }

    public void onDisplayOverlaySurface(int i4, int i5, int i6, int i7, int i8) {
        ensureRunningOnMainThread();
        s sVar = this.platformViewsController;
        if (sVar == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to position an overlay surface");
        }
        SparseArray sparseArray = sVar.x;
        if (sparseArray.get(i4) == null) {
            throw new IllegalStateException(A2.j.j("The overlay surface (id:", i4, ") doesn't exist"));
        }
        sVar.f();
        View view = (C0217d) sparseArray.get(i4);
        if (view.getParent() == null) {
            sVar.n.addView(view);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i7, i8);
        layoutParams.leftMargin = i5;
        layoutParams.topMargin = i6;
        view.setLayoutParams(layoutParams);
        view.setVisibility(0);
        view.bringToFront();
        sVar.f6371C.add(Integer.valueOf(i4));
    }

    public void onDisplayPlatformView(int i4, int i5, int i6, int i7, int i8, int i9, int i10, FlutterMutatorsStack flutterMutatorsStack) {
        ensureRunningOnMainThread();
        s sVar = this.platformViewsController;
        if (sVar == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to position a platform view");
        }
        sVar.f();
        SparseArray sparseArray = sVar.f6386w;
        SparseArray sparseArray2 = sVar.f6385v;
        io.flutter.plugin.platform.g gVar = (io.flutter.plugin.platform.g) sparseArray2.get(i4);
        if (gVar == null) {
            return;
        }
        if (sparseArray.get(i4) == null) {
            View view = gVar.getView();
            if (view == null) {
                throw new IllegalStateException("PlatformView#getView() returned null, but an Android view reference was expected.");
            }
            if (view.getParent() != null) {
                throw new IllegalStateException("The Android view returned from PlatformView#getView() was already added to a parent view.");
            }
            W2.d dVar = sVar.f6378m;
            p014c3.b bVar = new p014c3.b(dVar, dVar.getResources().getDisplayMetrics().density, sVar.f6377l);
            bVar.setOnDescendantFocusChangeListener(new io.flutter.plugin.platform.l(sVar, i4, 0));
            sparseArray.put(i4, bVar);
            view.setImportantForAccessibility(4);
            bVar.addView(view);
            sVar.n.addView(bVar);
        }
        p014c3.b bVar2 = (p014c3.b) sparseArray.get(i4);
        bVar2.f4536k = flutterMutatorsStack;
        bVar2.f4538m = i5;
        bVar2.n = i6;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i7, i8, 51);
        layoutParams.leftMargin = i5;
        layoutParams.topMargin = i6;
        bVar2.setLayoutParams(layoutParams);
        bVar2.setWillNotDraw(false);
        bVar2.setVisibility(0);
        bVar2.bringToFront();
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i9, i10);
        View view2 = ((io.flutter.plugin.platform.g) sparseArray2.get(i4)).getView();
        if (view2 != null) {
            view2.setLayoutParams(layoutParams2);
            view2.bringToFront();
        }
        sVar.f6372D.add(Integer.valueOf(i4));
    }

    @SuppressLint({"NewApi"})
    public void onDisplayPlatformView2(int i4, int i5, int i6, int i7, int i8, int i9, int i10, FlutterMutatorsStack flutterMutatorsStack) {
        ensureRunningOnMainThread();
        r rVar = this.platformViewsController2;
        if (rVar == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to position a platform view");
        }
        if (rVar.a(i4)) {
            p014c3.b bVar = (p014c3.b) rVar.f6364t.get(i4);
            bVar.f4536k = flutterMutatorsStack;
            bVar.f4538m = i5;
            bVar.n = i6;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i7, i8, 51);
            layoutParams.leftMargin = i5;
            layoutParams.topMargin = i6;
            bVar.setLayoutParams(layoutParams);
            bVar.setWillNotDraw(false);
            bVar.setVisibility(0);
            bVar.bringToFront();
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i9, i10, 51);
            View view = ((io.flutter.plugin.platform.g) rVar.f6363s.get(i4)).getView();
            if (view != null) {
                view.setLayoutParams(layoutParams2);
                view.bringToFront();
                if (view instanceof SurfaceView) {
                    SurfaceView surfaceView = (SurfaceView) view;
                    HashSet hashSet = rVar.f6367z;
                    RectF rectF = new RectF(i5, i6, i7 + i5, i8 + i6);
                    Rect rect = new Rect();
                    rectF.roundOut(rect);
                    List<Path> finalClippingPaths = flutterMutatorsStack.getFinalClippingPaths();
                    if (finalClippingPaths != null && !finalClippingPaths.isEmpty()) {
                        RectF rectF2 = new RectF();
                        Iterator<Path> it = finalClippingPaths.iterator();
                        while (it.hasNext()) {
                            it.next().computeBounds(rectF2, true);
                            Rect rect2 = new Rect();
                            rectF2.roundOut(rect2);
                            if (!rect.intersect(rect2)) {
                                rect.setEmpty();
                                break;
                            }
                        }
                    }
                    rect.offset(-i5, -i6);
                    if (rect.width() < 0 || rect.height() < 0) {
                        rect.setEmpty();
                    }
                    float finalOpacity = flutterMutatorsStack.getFinalOpacity();
                    SurfaceControl surfaceControl = surfaceView.getSurfaceControl();
                    if (surfaceControl == null) {
                        if (hashSet.contains(Integer.valueOf(i4))) {
                            return;
                        }
                        hashSet.add(Integer.valueOf(i4));
                        surfaceView.getHolder().addCallback(new q(rVar, surfaceView, finalOpacity, rect, i4));
                        return;
                    }
                    if (!surfaceControl.isValid()) {
                        surfaceView.getId();
                        return;
                    }
                    SurfaceControl.Transaction transactionH = p.h();
                    rVar.f6365v.add(transactionH);
                    transactionH.setAlpha(surfaceControl, finalOpacity).setCrop(surfaceControl, rect);
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [android.view.View, io.flutter.embedding.engine.renderer.m] */
    public void onEndFrame() {
        ?? r4;
        ensureRunningOnMainThread();
        s sVar = this.platformViewsController;
        if (sVar == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to end the frame");
        }
        boolean z4 = false;
        if (!sVar.f6369A || !sVar.f6372D.isEmpty()) {
            if (sVar.f6369A) {
                W2.h hVar = sVar.n.f2647l;
                if (hVar != null ? hVar.c() : false) {
                    z4 = true;
                }
            }
            sVar.d(z4);
            return;
        }
        sVar.f6369A = false;
        n nVar = sVar.n;
        b0 b0Var = new b0(17, sVar);
        W2.h hVar2 = nVar.f2647l;
        if (hVar2 == null || (r4 = nVar.n) == 0) {
            return;
        }
        nVar.f2648m = r4;
        nVar.n = null;
        io.flutter.embedding.engine.renderer.j jVar = nVar.f2651q.f2911b;
        if (jVar != null) {
            r4.resume();
            jVar.a(new W2.m(nVar, jVar, b0Var));
            return;
        }
        hVar2.a();
        W2.h hVar3 = nVar.f2647l;
        if (hVar3 != null) {
            hVar3.f2619k.close();
            nVar.removeView(nVar.f2647l);
            nVar.f2647l = null;
        }
        b0Var.run();
    }

    public void onFirstFrame() {
        ensureRunningOnMainThread();
        Iterator<k> it = this.flutterUiDisplayListeners.iterator();
        while (it.hasNext()) {
            it.next().b();
        }
    }

    public void onRenderingStopped() {
        ensureRunningOnMainThread();
        Iterator<k> it = this.flutterUiDisplayListeners.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    public void onSurfaceChanged(int i4, int i5) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeSurfaceChanged(this.nativeShellHolderId.longValue(), i4, i5);
    }

    public void onSurfaceCreated(Surface surface) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeSurfaceCreated(this.nativeShellHolderId.longValue(), surface);
    }

    public void onSurfaceDestroyed() {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        onRenderingStopped();
        nativeSurfaceDestroyed(this.nativeShellHolderId.longValue());
    }

    public void onSurfaceWindowChanged(Surface surface) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeSurfaceWindowChanged(this.nativeShellHolderId.longValue(), surface);
    }

    public void onVsync(long j4, long j5, long j6) {
        nativeOnVsync(j4, j5, j6);
    }

    public long performNativeAttach(FlutterJNI flutterJNI) {
        return nativeAttach(flutterJNI);
    }

    public void prefetchDefaultFontManager() {
        if (prefetchDefaultFontManagerCalled) {
            Log.w(TAG, "FlutterJNI.prefetchDefaultFontManager called more than once");
        }
        nativePrefetchDefaultFontManager();
        prefetchDefaultFontManagerCalled = true;
    }

    public void registerImageTexture(long j4, TextureRegistry$ImageConsumer textureRegistry$ImageConsumer, boolean z4) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeRegisterImageTexture(this.nativeShellHolderId.longValue(), j4, new WeakReference<>(textureRegistry$ImageConsumer), z4);
    }

    public void registerTexture(long j4, SurfaceTextureWrapper surfaceTextureWrapper) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeRegisterTexture(this.nativeShellHolderId.longValue(), j4, new WeakReference<>(surfaceTextureWrapper));
    }

    public void removeEngineLifecycleListener(b bVar) {
        ensureRunningOnMainThread();
        this.engineLifecycleListeners.remove(bVar);
    }

    public void removeIsDisplayingFlutterUiListener(k kVar) {
        ensureRunningOnMainThread();
        this.flutterUiDisplayListeners.remove(kVar);
    }

    public void removeResizingFlutterUiListener(io.flutter.embedding.engine.renderer.l lVar) {
        ensureRunningOnMainThread();
        this.flutterUiResizeListeners.remove(lVar);
    }

    public void requestDartDeferredLibrary(int i4) {
        Log.e(TAG, "No DeferredComponentManager found. Android setup must be completed before using split AOT deferred components.");
    }

    public void runBundleAndSnapshotFromLibrary(String str, String str2, String str3, AssetManager assetManager, List<String> list, long j4) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeRunBundleAndSnapshotFromLibrary(this.nativeShellHolderId.longValue(), str, str2, str3, assetManager, list, j4);
    }

    public void scheduleFrame() {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeScheduleFrame(this.nativeShellHolderId.longValue());
    }

    public void setAccessibilityDelegate(l lVar) {
        ensureRunningOnMainThread();
        this.accessibilityDelegate = lVar;
    }

    public void setAccessibilityFeatures(int i4) {
        ensureRunningOnMainThread();
        if (isAttached()) {
            setAccessibilityFeaturesInNative(i4);
        }
    }

    public void setAccessibilityFeaturesInNative(int i4) {
        nativeSetAccessibilityFeatures(this.nativeShellHolderId.longValue(), i4);
    }

    public void setAsyncWaitForVsyncDelegate(m mVar) {
        asyncWaitForVsyncDelegate = mVar;
    }

    public void setDeferredComponentManager(a aVar) {
        ensureRunningOnMainThread();
        if (aVar != null) {
            aVar.a();
        }
    }

    public void setLocalizationPlugin(p037i3.a aVar) {
        ensureRunningOnMainThread();
        this.localizationPlugin = aVar;
    }

    public void setPlatformMessageHandler(j jVar) {
        ensureRunningOnMainThread();
        this.platformMessageHandler = jVar;
    }

    public void setPlatformViewsController(s sVar) {
        ensureRunningOnMainThread();
        this.platformViewsController = sVar;
    }

    public void setPlatformViewsController2(r rVar) {
        ensureRunningOnMainThread();
        this.platformViewsController2 = rVar;
    }

    public void setRefreshRateFPS(float f3) {
        refreshRateFPS = f3;
        updateRefreshRate();
    }

    public void setSemanticsEnabled(boolean z4) {
        ensureRunningOnMainThread();
        if (isAttached()) {
            setSemanticsEnabledInNative(z4);
        }
    }

    public void setSemanticsEnabledInNative(boolean z4) {
        nativeSetSemanticsEnabled(this.nativeShellHolderId.longValue(), z4);
    }

    public void setSemanticsTreeEnabled(boolean z4) {
        ensureRunningOnMainThread();
        l lVar = this.accessibilityDelegate;
        if (lVar == null || z4) {
            return;
        }
        o oVar = (o) ((C0221c) lVar).f6420a;
        oVar.g.clear();
        io.flutter.view.n nVar = oVar.f6515i;
        if (nVar != null) {
            oVar.h(nVar.f6482b, 65536);
        }
        oVar.f6515i = null;
        oVar.f6521p = null;
        oVar.j(0, 1);
    }

    public void setSettingsChannel(p030g3.m mVar) {
        ensureRunningOnMainThread();
        this.settingsChannel = mVar;
    }

    public void setViewportMetrics(float f3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int[] iArr, int[] iArr2, int[] iArr3, int i19, int i20, int i21, int i22, int i23, int i24, int i25, int i26) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeSetViewportMetrics(this.nativeShellHolderId.longValue(), f3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, i17, i18, iArr, iArr2, iArr3, i19, i20, i21, i22, i23, i24, i25, i26);
    }

    @SuppressLint({"NewApi"})
    public void showOverlaySurface2() {
        r rVar = this.platformViewsController2;
        if (rVar == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to destroy an overlay surface");
        }
        if (rVar.y == null) {
            return;
        }
        SurfaceControl.Transaction transactionH = p.h();
        rVar.f6365v.add(transactionH);
        transactionH.setVisibility(rVar.y, true);
    }

    public FlutterJNI spawn(String str, String str2, String str3, List<String> list, long j4) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        FlutterJNI flutterJNINativeSpawn = nativeSpawn(this.nativeShellHolderId.longValue(), str, str2, str3, list, j4);
        Long l3 = flutterJNINativeSpawn.nativeShellHolderId;
        if ((l3 == null || l3.longValue() == 0) ? false : true) {
            return flutterJNINativeSpawn;
        }
        throw new IllegalStateException("Failed to spawn new JNI connected shell from existing shell.");
    }

    @SuppressLint({"NewApi"})
    public void swapTransactions() {
        r rVar = this.platformViewsController2;
        if (rVar == null) {
            throw new RuntimeException("");
        }
        synchronized (rVar) {
            rVar.f6366w.clear();
            rVar.f6366w.addAll(rVar.f6365v);
            rVar.f6365v.clear();
        }
    }

    public void unregisterTexture(long j4) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeUnregisterTexture(this.nativeShellHolderId.longValue(), j4);
    }

    public void updateDisplayMetrics(int i4, float f3, float f5, float f6) {
        displayWidth = f3;
        displayHeight = f5;
        displayDensity = f6;
        if (loadLibraryCalled) {
            nativeUpdateDisplayMetrics(this.nativeShellHolderId.longValue());
        }
    }

    public void updateJavaAssetManager(AssetManager assetManager, String str) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeUpdateJavaAssetManager(this.nativeShellHolderId.longValue(), assetManager, str);
    }

    public void updateRefreshRate() {
        if (loadLibraryCalled) {
            nativeUpdateRefreshRate(refreshRateFPS);
        }
    }

    public void dispatchSemanticsAction(int i4, g gVar, Object obj) {
        ByteBuffer byteBufferA;
        int iPosition;
        ensureAttachedToNative();
        if (obj != null) {
            byteBufferA = u.f5981a.a(obj);
            iPosition = byteBufferA.position();
        } else {
            byteBufferA = null;
            iPosition = 0;
        }
        dispatchSemanticsAction(i4, gVar.f6447k, byteBufferA, iPosition);
    }

    public void dispatchSemanticsAction(int i4, int i5, ByteBuffer byteBuffer, int i6) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeDispatchSemanticsAction(this.nativeShellHolderId.longValue(), i4, i5, byteBuffer, i6);
    }
}

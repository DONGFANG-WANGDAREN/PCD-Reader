package p017d2;

import B2.b;
import K3.u;
import M.i;
import U.H;
import W2.w;
import X.E;
import X.G;
import android.content.Context;
import android.content.pm.PackageManager;
import android.media.AudioAttributes;
import android.media.LoudnessCodecController;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaPlayer;
import android.media.SoundPool;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.Surface;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.google.android.gms.common.api.Status;
import g4.g;
import h3.c;
import h3.d;
import h3.h;
import h3.n;
import h3.q;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.plugin.platform.k;
import io.flutter.plugin.platform.r;
import io.sentry.SentryLockReason;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p006b0.f0;
import p028g1.A;
import p028g1.C;
import p028g1.z;
import p030g3.e;
import p030g3.f;
import p030g3.l;
import p035i0.s;
import p053n0.C0282c;
import p053n0.F;
import p053n0.m;
import p053n0.v;
import p084t2.a;
import p091v2.I;
import p091v2.a0;
import p100x3.o;
import v0.p;

/* JADX INFO: loaded from: classes.dex */
public final class j implements a, h, p104z0.j, z, n, c, g, d, s, k, p030g3.j, p043k0.k, p {
    public static w n;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f4964k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Object f4965l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Object f4966m;

    public /* synthetic */ j(int i4, Object obj, Object obj2) {
        this.f4964k = i4;
        this.f4966m = obj;
        this.f4965l = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0080 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x0081 A[RETURN] */
    public static int b0(j jVar, JSONArray jSONArray) throws JSONException, NoSuchFieldException {
        int i4;
        String str;
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < jSONArray.length(); i7++) {
            String string = jSONArray.getString(i7);
            int[] iArrB = i.b(4);
            int length = iArrB.length;
            int i8 = 0;
            while (true) {
                if (i8 >= length) {
                    throw new NoSuchFieldException(A2.j.k("No such DeviceOrientation: ", string));
                }
                i4 = iArrB[i8];
                if (i4 == 1) {
                    str = "DeviceOrientation.portraitUp";
                } else if (i4 == 2) {
                    str = "DeviceOrientation.portraitDown";
                } else if (i4 == 3) {
                    str = "DeviceOrientation.landscapeLeft";
                } else {
                    if (i4 != 4) {
                        throw null;
                    }
                    str = "DeviceOrientation.landscapeRight";
                }
                if (str.equals(string)) {
                    break;
                }
                i8++;
            }
            int iA = i.a(i4);
            if (iA == 0) {
                i5 |= 1;
            } else if (iA == 1) {
                i5 |= 4;
            } else if (iA == 2) {
                i5 |= 2;
            } else if (iA == 3) {
                i5 |= 8;
            }
            if (i6 == 0) {
                i6 = i5;
            }
        }
        if (i5 == 0) {
            return -1;
        }
        switch (i5) {
            case 2:
                return 0;
            case 3:
            case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
            case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
            case 9:
            case 12:
            case 13:
            case 14:
                if (i6 == 2) {
                    return 0;
                }
                if (i6 != 4) {
                    if (i6 != 8) {
                        return 1;
                    }
                    return 8;
                }
                return 9;
            case 4:
                return 9;
            case M.j.STRING_FIELD_NUMBER /* 5 */:
                return 12;
            case 8:
                return 8;
            case 10:
                return 11;
            case 11:
                return 2;
            case SentryLockReason.ANY /* 15 */:
                return 13;
            default:
                return 1;
        }
    }

    public static ArrayList c0(j jVar, JSONArray jSONArray) throws JSONException, NoSuchFieldException {
        f fVar;
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < jSONArray.length(); i4++) {
            String string = jSONArray.getString(i4);
            f[] fVarArrValues = f.values();
            int length = fVarArrValues.length;
            int i5 = 0;
            while (true) {
                if (i5 >= length) {
                    throw new NoSuchFieldException(A2.j.k("No such SystemUiOverlay: ", string));
                }
                fVar = fVarArrValues[i5];
                if (fVar.f5672k.equals(string)) {
                    break;
                }
                i5++;
            }
            int iOrdinal = fVar.ordinal();
            if (iOrdinal == 0) {
                arrayList.add(f.TOP_OVERLAYS);
            } else if (iOrdinal == 1) {
                arrayList.add(f.BOTTOM_OVERLAYS);
            }
        }
        return arrayList;
    }

    public static int d0(j jVar, String str) throws NoSuchFieldException {
        String str2;
        for (int i4 : i.b(4)) {
            if (i4 == 1) {
                str2 = "SystemUiMode.leanBack";
            } else if (i4 == 2) {
                str2 = "SystemUiMode.immersive";
            } else if (i4 == 3) {
                str2 = "SystemUiMode.immersiveSticky";
            } else {
                if (i4 != 4) {
                    throw null;
                }
                str2 = "SystemUiMode.edgeToEdge";
            }
            if (str2.equals(str)) {
                int iA = i.a(i4);
                if (iA == 0) {
                    return 1;
                }
                if (iA != 1) {
                    return iA != 2 ? 4 : 3;
                }
                return 2;
            }
        }
        throw new NoSuchFieldException(A2.j.k("No such SystemUiMode: ", str));
    }

    public static e e0(j jVar, JSONObject jSONObject) {
        return new e(!jSONObject.isNull("statusBarColor") ? Integer.valueOf(jSONObject.getInt("statusBarColor")) : null, !jSONObject.isNull("statusBarIconBrightness") ? A2.j.a(jSONObject.getString("statusBarIconBrightness")) : 0, !jSONObject.isNull("systemStatusBarContrastEnforced") ? Boolean.valueOf(jSONObject.getBoolean("systemStatusBarContrastEnforced")) : null, !jSONObject.isNull("systemNavigationBarColor") ? Integer.valueOf(jSONObject.getInt("systemNavigationBarColor")) : null, jSONObject.isNull("systemNavigationBarIconBrightness") ? 0 : A2.j.a(jSONObject.getString("systemNavigationBarIconBrightness")), !jSONObject.isNull("systemNavigationBarDividerColor") ? Integer.valueOf(jSONObject.getInt("systemNavigationBarDividerColor")) : null, jSONObject.isNull("systemNavigationBarContrastEnforced") ? null : Boolean.valueOf(jSONObject.getBoolean("systemNavigationBarContrastEnforced")));
    }

    public static HashMap g0(String str, int i4, int i5, int i6, int i7) {
        HashMap map = new HashMap();
        map.put("text", str);
        A2.j.o(i4, map, "selectionBase", i5, "selectionExtent");
        A2.j.o(i6, map, "composingBase", i7, "composingExtent");
        return map;
    }

    @Override // io.flutter.plugin.platform.k
    public View A(int i4) {
        r rVar = (r) this.f4966m;
        return rVar.A(i4) != null ? rVar.A(i4) : ((io.flutter.plugin.platform.s) this.f4965l).A(i4);
    }

    @Override // p043k0.k
    public MediaFormat B() {
        return ((MediaCodec) this.f4965l).getOutputFormat();
    }

    @Override // g4.g
    public void C(h4.c cVar) {
        K3.i.e(cVar, "source");
        reset();
        cVar.a((MediaPlayer) this.f4966m);
    }

    @Override // p030g3.j
    public void D(int i4) {
        r rVar = (r) this.f4966m;
        if (rVar.A(i4) != null) {
            rVar.f6355A.D(i4);
        } else {
            ((io.flutter.plugin.platform.s) this.f4965l).f6375G.D(i4);
        }
    }

    @Override // p043k0.k
    public void E() {
        ((MediaCodec) this.f4965l).detachOutputSurface();
    }

    @Override // p043k0.k
    public ByteBuffer F(int i4) {
        return ((MediaCodec) this.f4965l).getInputBuffer(i4);
    }

    @Override // p043k0.k
    public void G(Surface surface) {
        ((MediaCodec) this.f4965l).setOutputSurface(surface);
    }

    @Override // io.flutter.plugin.platform.k
    public void H() {
        ((io.flutter.plugin.platform.s) this.f4965l).H();
        ((r) this.f4966m).H();
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:39:0x00e7
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    @Override // p104z0.j
    public p104z0.i I(p104z0.p r17, long r18) {
        /*
            Method dump skipped, instruction units count: 305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p017d2.j.I(z0.p, long):z0.i");
    }

    @Override // p043k0.k
    public ByteBuffer J(int i4) {
        return ((MediaCodec) this.f4965l).getOutputBuffer(i4);
    }

    @Override // p084t2.a
    public void K(p084t2.i iVar) {
        ((Map) ((j) this.f4966m).f4966m).remove((p084t2.d) this.f4965l);
    }

    @Override // p030g3.j
    public void L(p030g3.i iVar, J1.f fVar) {
        if (((r) this.f4966m).A(iVar.f5693a) != null) {
            return;
        }
        ((io.flutter.plugin.platform.s) this.f4965l).f6375G.L(iVar, fVar);
    }

    @Override // p035i0.s
    public p M() {
        return new j(((s) this.f4965l).M(), (List) this.f4966m, 28);
    }

    @Override // g4.g
    public boolean N() {
        Integer duration = getDuration();
        return duration == null || duration.intValue() == 0;
    }

    @Override // g4.g
    public void O(float f3) {
        MediaPlayer mediaPlayer = (MediaPlayer) this.f4966m;
        mediaPlayer.setPlaybackParams(mediaPlayer.getPlaybackParams().setSpeed(f3));
    }

    @Override // p043k0.k
    public int P() {
        return ((MediaCodec) this.f4965l).dequeueInputBuffer(0L);
    }

    @Override // g4.g
    public void Q(int i4) {
        ((MediaPlayer) this.f4966m).seekTo(i4);
    }

    @Override // p043k0.k
    public void S(ArrayList arrayList) {
        ((MediaCodec) this.f4965l).subscribeToVendorParameters(arrayList);
    }

    @Override // p030g3.j
    public void T(int i4) {
        r rVar = (r) this.f4966m;
        if (rVar.A(i4) != null) {
            rVar.f6355A.T(i4);
        } else {
            ((io.flutter.plugin.platform.s) this.f4965l).f6375G.T(i4);
        }
    }

    @Override // p104z0.j
    public void U() {
        X.s sVar = (X.s) this.f4966m;
        byte[] bArr = G.f2731b;
        sVar.getClass();
        sVar.K(bArr, bArr.length);
    }

    @Override // h3.c
    public void V(Object obj) {
        switch (this.f4964k) {
            case SentryLockReason.ANY /* 15 */:
                C1.i iVar = (C1.i) this.f4966m;
                ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) iVar.f205l;
                l lVar = (l) this.f4965l;
                concurrentLinkedQueue.remove(lVar);
                if (!((ConcurrentLinkedQueue) iVar.f205l).isEmpty()) {
                    Log.e("SettingsChannel", "The queue becomes empty after removing config generation " + lVar.f5702a);
                }
                break;
            default:
                ((Y2.g) this.f4965l).a(((h3.l) ((b) ((j) this.f4966m).f4966m).n).a(obj));
                break;
        }
    }

    @Override // g4.g
    public void W(float f3, float f5) {
        ((MediaPlayer) this.f4966m).setVolume(f3, f5);
    }

    @Override // g4.g
    public Integer X() {
        return Integer.valueOf(((MediaPlayer) this.f4966m).getCurrentPosition());
    }

    @Override // p030g3.j
    public void Y(p030g3.g gVar) {
        ((io.flutter.plugin.platform.s) this.f4965l).f6375G.Y(gVar);
    }

    @Override // p030g3.j
    public boolean Z() {
        FlutterJNI flutterJNI = ((r) this.f4966m).f6359o;
        if (flutterJNI == null) {
            return false;
        }
        return flutterJNI.IsSurfaceControlEnabled();
    }

    @Override // g4.g
    public void a() {
        ((MediaPlayer) this.f4966m).prepareAsync();
    }

    @Override // p043k0.k
    public void a0(ArrayList arrayList) {
        ((MediaCodec) this.f4965l).unsubscribeFromVendorParameters(arrayList);
    }

    @Override // p043k0.k
    public void c(int i4, p001a0.b bVar, long j4, int i5) {
        ((MediaCodec) this.f4965l).queueSecureInputBuffer(i4, 0, bVar.f3323i, j4, i5);
    }

    @Override // p043k0.k
    public void d(Bundle bundle) {
        ((MediaCodec) this.f4965l).setParameters(bundle);
    }

    @Override // p028g1.z
    public void e(X.s sVar) {
        C c5 = (C) this.f4966m;
        SparseArray sparseArray = c5.f5394h;
        X.r rVar = (X.r) this.f4965l;
        if (sVar.z() == 0 && (sVar.z() & 128) != 0) {
            sVar.N(6);
            int iA = sVar.a() / 4;
            for (int i4 = 0; i4 < iA; i4++) {
                sVar.k(rVar.d, 0, 4);
                rVar.q(0);
                int i5 = rVar.i(16);
                rVar.t(3);
                if (i5 == 0) {
                    rVar.t(13);
                } else {
                    int i6 = rVar.i(13);
                    if (sparseArray.get(i6) == null) {
                        sparseArray.put(i6, new A(new S.i(c5, i6)));
                        c5.n++;
                    }
                }
            }
            if (c5.f5389a != 2) {
                sparseArray.remove(0);
            }
        }
    }

    @Override // p043k0.k
    public void f(int i4, int i5, long j4, int i6) {
        ((MediaCodec) this.f4965l).queueInputBuffer(i4, 0, i5, j4, i6);
    }

    public void f0(Object obj, String str) {
        ((ArrayList) this.f4965l).add(str + "=" + String.valueOf(obj));
    }

    @Override // p043k0.k
    public void flush() {
        ((MediaCodec) this.f4965l).flush();
    }

    @Override // p043k0.k
    public int g(MediaCodec.BufferInfo bufferInfo) {
        int iDequeueOutputBuffer;
        do {
            iDequeueOutputBuffer = ((MediaCodec) this.f4965l).dequeueOutputBuffer(bufferInfo, 0L);
        } while (iDequeueOutputBuffer == -3);
        return iDequeueOutputBuffer;
    }

    @Override // g4.g
    public Integer getDuration() {
        Integer numValueOf = Integer.valueOf(((MediaPlayer) this.f4966m).getDuration());
        if (numValueOf.intValue() == -1) {
            return null;
        }
        return numValueOf;
    }

    @Override // g4.g
    public void h(boolean z4) {
        ((MediaPlayer) this.f4966m).setLooping(z4);
    }

    public void h0(f4.a aVar) {
        AudioAttributes audioAttributesA = aVar.a();
        HashMap map = (HashMap) this.f4966m;
        if (map.containsKey(audioAttributesA)) {
            return;
        }
        SoundPool soundPoolBuild = new SoundPool.Builder().setAudioAttributes(audioAttributesA).setMaxStreams(32).build();
        ((f4.d) this.f4965l).b("Create SoundPool with " + audioAttributesA);
        K3.i.b(soundPoolBuild);
        final g4.l lVar = new g4.l(soundPoolBuild);
        soundPoolBuild.setOnLoadCompleteListener(new SoundPool.OnLoadCompleteListener() { // from class: g4.h
            @Override // android.media.SoundPool.OnLoadCompleteListener
            public final void onLoadComplete(SoundPool soundPool, int i4, int i5) {
                p017d2.j jVar = this.f5736a;
                l lVar2 = lVar;
                ((f4.d) jVar.f4965l).b("Loaded " + i4);
                k kVar = (k) lVar2.f5756b.get(Integer.valueOf(i4));
                h4.d dVar = kVar != null ? kVar.f5754r : null;
                if (dVar != null) {
                    Map map2 = lVar2.f5756b;
                    Integer num = kVar.n;
                    if (map2 instanceof L3.a) {
                        u.e(map2, "kotlin.collections.MutableMap");
                        throw null;
                    }
                    map2.remove(num);
                    synchronized (lVar2.f5757c) {
                        try {
                            List<k> list = (List) lVar2.f5757c.get(dVar);
                            if (list == null) {
                                list = o.f9257k;
                            }
                            for (k kVar2 : list) {
                                kVar2.f5748k.c("Marking " + kVar2 + " as loaded");
                                kVar2.f5748k.h(true);
                                m mVar = kVar2.f5748k;
                                if (mVar.n) {
                                    mVar.c("Delayed start of " + kVar2);
                                    kVar2.start();
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
        });
        map.put(audioAttributesA, lVar);
    }

    @Override // p043k0.k
    public void i(long j4, int i4) {
        ((MediaCodec) this.f4965l).releaseOutputBuffer(i4, j4);
    }

    public void i0(p053n0.n nVar) {
        m mVar = (m) this.f4966m;
        p053n0.C cA = p053n0.C.f7345c;
        String str = (String) ((F) nVar.f7455l).f7361a.get("range");
        if (str != null) {
            try {
                cA = p053n0.C.a(str);
            } catch (H e5) {
                mVar.f7442k.h("SDP format error.", e5);
                return;
            }
        }
        Uri uri = mVar.f7448r;
        p020e0.g gVar = mVar.f7442k;
        p091v2.r.d(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        int i4 = 0;
        int i5 = 0;
        while (true) {
            a0 a0Var = ((F) nVar.f7455l).f7362b;
            if (i4 >= a0Var.n) {
                a0 a0VarH = I.h(i5, objArrCopyOf);
                if (a0VarH.isEmpty()) {
                    gVar.h("No playable track.", null);
                    return;
                }
                gVar.getClass();
                long j4 = cA.f7347b;
                p053n0.s sVar = (p053n0.s) gVar.f5064l;
                for (int i6 = 0; i6 < a0VarH.n; i6++) {
                    p053n0.r rVar = new p053n0.r(sVar, (p053n0.w) a0VarH.get(i6), i6, sVar.f7479r);
                    sVar.f7476o.add(rVar);
                    rVar.f7463b.f(rVar.f7462a.f7460b, sVar.f7475m, 0);
                }
                v vVar = (v) sVar.f7478q.f5707l;
                vVar.f7489v = G.M(j4 - cA.f7346a);
                vVar.f7490w = !(j4 == -9223372036854775807L);
                vVar.x = j4 == -9223372036854775807L;
                vVar.y = false;
                vVar.x();
                mVar.f7453z = true;
                return;
            }
            C0282c c0282c = (C0282c) a0Var.get(i4);
            String strS = k2.a.S(c0282c.f7398j.f7389b);
            strS.getClass();
            switch (strS) {
                case "MPEG4-GENERIC":
                case "L8":
                case "AC3":
                case "AMR":
                case "L16":
                case "VP8":
                case "VP9":
                case "H264":
                case "H265":
                case "OPUS":
                case "PCMA":
                case "PCMU":
                case "MP4A-LATM":
                case "AMR-WB":
                case "MP4V-ES":
                case "H263-1998":
                case "H263-2000":
                    p053n0.w wVar = new p053n0.w((p053n0.o) nVar.f7454k, c0282c, uri);
                    int i7 = i5 + 1;
                    int iE = p091v2.C.e(objArrCopyOf.length, i7);
                    if (iE > objArrCopyOf.length) {
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, iE);
                    }
                    objArrCopyOf[i5] = wVar;
                    i5 = i7;
                    break;
            }
            i4++;
        }
    }

    @Override // p043k0.k
    public void j(p098x0.j jVar, Handler handler) {
        ((MediaCodec) this.f4965l).setOnFrameRenderedListener(new p043k0.a(this, jVar, 1), handler);
    }

    public void j0() {
        m mVar = (m) this.f4966m;
        p000a.a.u(mVar.y == 2);
        mVar.y = 1;
        mVar.f7440B = false;
        long j4 = mVar.f7441C;
        if (j4 != -9223372036854775807L) {
            mVar.e(G.Z(j4));
        }
    }

    @Override // p030g3.j
    public long k(p030g3.g gVar) {
        return ((io.flutter.plugin.platform.s) this.f4965l).f6375G.k(gVar);
    }

    public void k0(String str, HashMap map) {
        Map mapP;
        h3.g gVar = (h3.g) this.f4966m;
        if (gVar != null) {
            p097w3.c cVar = new p097w3.c("event", str);
            if (map.isEmpty()) {
                mapP = p100x3.r.p(cVar);
            } else {
                LinkedHashMap linkedHashMap = new LinkedHashMap(map);
                linkedHashMap.put("event", str);
                mapP = linkedHashMap;
            }
            gVar.c(mapP);
        }
    }

    @Override // p043k0.k
    public void l(int i4) {
        ((MediaCodec) this.f4965l).releaseOutputBuffer(i4, false);
    }

    public void l0(boolean z4, Status status) {
        HashMap map;
        HashMap map2;
        synchronized (((Map) this.f4965l)) {
            map = new HashMap((Map) this.f4965l);
        }
        synchronized (((Map) this.f4966m)) {
            map2 = new HashMap((Map) this.f4966m);
        }
        for (Map.Entry entry : map.entrySet()) {
            if (z4 || ((Boolean) entry.getValue()).booleanValue()) {
                entry.getKey().getClass();
                throw new ClassCastException();
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            if (z4 || ((Boolean) entry2.getValue()).booleanValue()) {
                ((p084t2.d) entry2.getKey()).b(new p013c2.d(status));
            }
        }
    }

    @Override // p030g3.j
    public void m(boolean z4) {
        ((io.flutter.plugin.platform.s) ((io.flutter.plugin.platform.s) this.f4965l).f6375G.f6350l).f6370B = z4;
    }

    @Override // io.flutter.plugin.platform.k
    public void n(io.flutter.view.o oVar) {
        ((io.flutter.plugin.platform.s) this.f4965l).f6383s.f6323a = oVar;
        ((r) this.f4966m).f6362r.f6323a = oVar;
    }

    @Override // p030g3.j
    public void o(int i4, int i5) {
        r rVar = (r) this.f4966m;
        if (rVar.A(i4) != null) {
            rVar.f6355A.o(i4, i5);
        } else {
            ((io.flutter.plugin.platform.s) this.f4965l).f6375G.o(i4, i5);
        }
    }

    @Override // h3.h
    public void onCancel() {
        this.f4966m = null;
    }

    @Override // h3.n
    public void onMethodCall(h3.m mVar, h3.o oVar) {
        p004a3.b bVar = (p004a3.b) this.f4966m;
        if (((C1.i) bVar.f3376l) == null) {
            ((M2.f) oVar).c((Map) this.f4965l);
            return;
        }
        String str = mVar.f5976a;
        str.getClass();
        if (!str.equals("getKeyboardState")) {
            ((M2.f) oVar).a();
            return;
        }
        try {
            this.f4965l = Collections.unmodifiableMap(((W2.s) ((W2.u[]) ((C1.i) bVar.f3376l).f205l)[0]).f2669l);
        } catch (IllegalStateException e5) {
            ((M2.f) oVar).b("error", e5.getMessage(), null);
        }
        ((M2.f) oVar).c((Map) this.f4965l);
    }

    @Override // h3.d
    public void p(ByteBuffer byteBuffer, Y2.g gVar) throws Throwable {
        switch (this.f4964k) {
            case 20:
                b bVar = (b) this.f4966m;
                try {
                    ((h3.b) this.f4965l).c(((h3.l) bVar.n).b(byteBuffer), new j(19, this, gVar));
                } catch (RuntimeException e5) {
                    Log.e("BasicMessageChannel#" + ((String) bVar.f162l), "Failed to handle message", e5);
                    gVar.a(null);
                    return;
                }
                break;
            default:
                h3.p pVar = (h3.p) this.f4966m;
                q qVar = pVar.f5980c;
                try {
                    ((n) this.f4965l).onMethodCall(qVar.e(byteBuffer), new M2.f(2, this, gVar));
                } catch (RuntimeException e6) {
                    Log.e("MethodChannel#" + pVar.f5979b, "Failed to handle method call", e6);
                    gVar.a(qVar.b(e6.getMessage(), Log.getStackTraceString(e6)));
                }
                break;
        }
    }

    @Override // g4.g
    public void pause() {
        ((MediaPlayer) this.f4966m).pause();
    }

    @Override // v0.p
    public Object q(Uri uri, Z.j jVar) {
        p050m0.a aVar = (p050m0.a) ((p) this.f4965l).q(uri, jVar);
        List list = (List) this.f4966m;
        return (list == null || list.isEmpty()) ? aVar : (p050m0.a) aVar.a(list);
    }

    @Override // io.flutter.plugin.platform.k
    public boolean r(int i4) {
        r rVar = (r) this.f4966m;
        if (rVar.A(i4) == null) {
            return ((io.flutter.plugin.platform.s) this.f4965l).r(i4);
        }
        rVar.getClass();
        return false;
    }

    @Override // g4.g, p043k0.k
    public void release() {
        switch (this.f4964k) {
            case 17:
                MediaPlayer mediaPlayer = (MediaPlayer) this.f4966m;
                mediaPlayer.reset();
                mediaPlayer.release();
                return;
            default:
                C1.i iVar = (C1.i) this.f4966m;
                MediaCodec mediaCodec = (MediaCodec) this.f4965l;
                try {
                    int i4 = Build.VERSION.SDK_INT;
                    if (i4 >= 30 && i4 < 33) {
                        mediaCodec.stop();
                        break;
                    }
                    return;
                } finally {
                    if (Build.VERSION.SDK_INT >= 35 && iVar != null) {
                        iVar.Y(mediaCodec);
                    }
                    mediaCodec.release();
                }
        }
    }

    @Override // g4.g
    public void reset() {
        ((MediaPlayer) this.f4966m).reset();
    }

    @Override // h3.h
    public void s(Object obj, h3.g gVar) {
        this.f4966m = gVar;
    }

    @Override // g4.g
    public void start() {
        O(((g4.m) this.f4965l).f5764i);
    }

    @Override // g4.g
    public void stop() {
        ((MediaPlayer) this.f4966m).stop();
    }

    @Override // p030g3.j
    public void t(p030g3.h hVar) {
        r rVar = (r) this.f4966m;
        if (rVar.A(hVar.f5680a) != null) {
            rVar.f6355A.t(hVar);
        } else {
            ((io.flutter.plugin.platform.s) this.f4965l).f6375G.t(hVar);
        }
    }

    public String toString() {
        switch (this.f4964k) {
            case 4:
                StringBuilder sb = new StringBuilder(100);
                sb.append(this.f4966m.getClass().getSimpleName());
                sb.append('{');
                ArrayList arrayList = (ArrayList) this.f4965l;
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    sb.append((String) arrayList.get(i4));
                    if (i4 < size - 1) {
                        sb.append(", ");
                    }
                }
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    @Override // p043k0.k
    public void u(int i4) {
        ((MediaCodec) this.f4965l).setVideoScalingMode(i4);
    }

    @Override // g4.g
    public void v(f4.a aVar) {
        MediaPlayer mediaPlayer = (MediaPlayer) this.f4966m;
        K3.i.e(mediaPlayer, "player");
        mediaPlayer.setAudioAttributes(aVar.a());
        if (aVar.f5356b) {
            Context context = ((g4.m) this.f4965l).f5758a.f5364l;
            if (context == null) {
                K3.i.g("context");
                throw null;
            }
            Context applicationContext = context.getApplicationContext();
            K3.i.d(applicationContext, "getApplicationContext(...)");
            mediaPlayer.setWakeMode(applicationContext, 1);
        }
    }

    @Override // p030g3.j
    public void w(p030g3.g gVar) {
        r rVar = (r) ((r) this.f4966m).f6355A.f6350l;
        io.flutter.plugin.platform.o oVar = rVar.f6356k;
        String str = gVar.f5674b;
        int i4 = gVar.f5673a;
        io.flutter.plugin.platform.h hVar = (io.flutter.plugin.platform.h) ((HashMap) oVar.f6350l).get(str);
        if (hVar == null) {
            throw new IllegalStateException("Trying to create a platform view of unregistered type: " + str);
        }
        ByteBuffer byteBuffer = gVar.f5679i;
        io.flutter.plugin.platform.g gVarA = hVar.a(rVar.f6358m, i4, byteBuffer != null ? hVar.f6333a.b(byteBuffer) : null);
        View view = gVarA.getView();
        if (view == null) {
            throw new IllegalStateException("PlatformView#getView() returned null, but an Android view reference was expected.");
        }
        view.setLayoutDirection(gVar.g);
        rVar.f6363s.put(i4, gVarA);
    }

    @Override // p035i0.s
    public p x(p035i0.o oVar, p035i0.l lVar) {
        return new j(((s) this.f4965l).x(oVar, lVar), (List) this.f4966m, 28);
    }

    @Override // p030g3.j
    public void z(double d, double d5, int i4) {
        if (((r) this.f4966m).A(i4) != null) {
            return;
        }
        ((io.flutter.plugin.platform.s) this.f4965l).f6375G.z(d, d5, i4);
    }

    public /* synthetic */ j(int i4, boolean z4) {
        this.f4964k = i4;
    }

    public j(f0 f0Var, O.f fVar, int i4) {
        this.f4964k = 2;
        this.f4966m = f0Var;
        this.f4965l = fVar;
    }

    public /* synthetic */ j(Object obj, List list, int i4) {
        this.f4964k = i4;
        this.f4965l = obj;
        this.f4966m = list;
    }

    public j(int i4) {
        this.f4964k = i4;
        switch (i4) {
            case M.j.STRING_FIELD_NUMBER /* 5 */:
                p008b2.d dVar = p008b2.d.f4338c;
                this.f4965l = new SparseIntArray();
                this.f4966m = dVar;
                break;
            default:
                this.f4965l = Collections.synchronizedMap(new WeakHashMap());
                this.f4966m = Collections.synchronizedMap(new WeakHashMap());
                break;
        }
    }

    public /* synthetic */ j(Object obj) {
        this.f4964k = 4;
        this.f4966m = obj;
        this.f4965l = new ArrayList();
    }

    public j(final g4.m mVar) {
        this.f4964k = 17;
        this.f4965l = mVar;
        MediaPlayer mediaPlayer = new MediaPlayer();
        mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: g4.b
            @Override // android.media.MediaPlayer.OnPreparedListener
            public final void onPrepared(MediaPlayer mediaPlayer2) {
                g gVar;
                g gVar2;
                m mVar2 = mVar;
                mVar2.h(true);
                mVar2.f5758a.getClass();
                p017d2.j jVar = mVar2.f5759b;
                Integer duration = (!mVar2.f5768m || (gVar2 = mVar2.f5761e) == null) ? null : gVar2.getDuration();
                jVar.k0("audio.onDuration", p100x3.r.n(new p097w3.c("value", Integer.valueOf(duration != null ? duration.intValue() : 0))));
                if (mVar2.n) {
                    mVar2.f();
                }
                if (mVar2.f5769o >= 0) {
                    g gVar3 = mVar2.f5761e;
                    if ((gVar3 == null || !gVar3.N()) && (gVar = mVar2.f5761e) != null) {
                        gVar.Q(mVar2.f5769o);
                    }
                }
            }
        });
        mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: g4.c
            @Override // android.media.MediaPlayer.OnCompletionListener
            public final void onCompletion(MediaPlayer mediaPlayer2) {
                m mVar2 = mVar;
                if (mVar2.f5765j != f4.f.f5371l) {
                    mVar2.k();
                }
                mVar2.f5758a.getClass();
                mVar2.f5759b.k0("audio.onComplete", new HashMap());
            }
        });
        mediaPlayer.setOnSeekCompleteListener(new MediaPlayer.OnSeekCompleteListener() { // from class: g4.d
            @Override // android.media.MediaPlayer.OnSeekCompleteListener
            public final void onSeekComplete(MediaPlayer mediaPlayer2) {
                m mVar2 = mVar;
                mVar2.f5758a.getClass();
                mVar2.f5759b.k0("audio.onSeekComplete", new HashMap());
            }
        });
        mediaPlayer.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: g4.e
            @Override // android.media.MediaPlayer.OnErrorListener
            public final boolean onError(MediaPlayer mediaPlayer2, int i4, int i5) {
                String str;
                String str2;
                m mVar2 = mVar;
                p017d2.j jVar = mVar2.f5759b;
                f4.d dVar = mVar2.f5758a;
                if (i4 == 100) {
                    str = "MEDIA_ERROR_SERVER_DIED";
                } else {
                    str = "MEDIA_ERROR_UNKNOWN {what:" + i4 + '}';
                }
                if (i5 == Integer.MIN_VALUE) {
                    str2 = "MEDIA_ERROR_SYSTEM";
                } else if (i5 == -1010) {
                    str2 = "MEDIA_ERROR_UNSUPPORTED";
                } else if (i5 == -1007) {
                    str2 = "MEDIA_ERROR_MALFORMED";
                } else if (i5 == -1004) {
                    str2 = "MEDIA_ERROR_IO";
                } else if (i5 != -110) {
                    str2 = "MEDIA_ERROR_UNKNOWN {extra:" + i5 + '}';
                } else {
                    str2 = "MEDIA_ERROR_TIMED_OUT";
                }
                if (mVar2.f5768m || !K3.i.a(str2, "MEDIA_ERROR_SYSTEM")) {
                    mVar2.h(false);
                    dVar.getClass();
                    h3.g gVar = (h3.g) jVar.f4966m;
                    if (gVar != null) {
                        gVar.b("AndroidAudioError", str, str2);
                    }
                } else {
                    String str3 = str + ", " + str2;
                    dVar.getClass();
                    h3.g gVar2 = (h3.g) jVar.f4966m;
                    if (gVar2 != null) {
                        gVar2.b("AndroidAudioError", "Failed to set source. For troubleshooting, see: https://github.com/bluefireteam/audioplayers/blob/main/troubleshooting.md", str3);
                        return false;
                    }
                }
                return false;
            }
        });
        mediaPlayer.setOnBufferingUpdateListener(new MediaPlayer.OnBufferingUpdateListener() { // from class: g4.f
            @Override // android.media.MediaPlayer.OnBufferingUpdateListener
            public final void onBufferingUpdate(MediaPlayer mediaPlayer2, int i4) {
                mVar.getClass();
            }
        });
        mediaPlayer.setAudioAttributes(mVar.f5760c.a());
        this.f4966m = mediaPlayer;
    }

    public j(p041j3.a aVar, p004a3.b bVar) {
        this.f4964k = 25;
        this.f4965l = aVar;
        this.f4966m = bVar;
        bVar.f3376l = new p030g3.n(8, this);
    }

    public j(p004a3.b bVar) {
        this.f4964k = 9;
        this.f4966m = bVar;
        this.f4965l = new HashMap();
    }

    public j(View view, InputMethodManager inputMethodManager, p004a3.b bVar) {
        this.f4964k = 23;
        if (Build.VERSION.SDK_INT >= 33) {
            view.setAutoHandwritingEnabled(false);
        }
        this.f4966m = view;
        this.f4965l = inputMethodManager;
        bVar.f3376l = this;
    }

    public j(Y2.b bVar, int i4) {
        this.f4964k = i4;
        switch (i4) {
            case 11:
                p004a3.b bVar2 = new p004a3.b(19, this);
                h3.p pVar = new h3.p(bVar, "flutter/platform", h3.k.f5975a);
                this.f4965l = pVar;
                pVar.b(bVar2);
                break;
            case 12:
                p004a3.b bVar3 = new p004a3.b(21, this);
                h3.p pVar2 = new h3.p(bVar, "flutter/platform_views_2", h3.v.f5984b);
                this.f4965l = pVar2;
                pVar2.b(bVar3);
                break;
            case 13:
                p004a3.b bVar4 = new p004a3.b(20, this);
                h3.p pVar3 = new h3.p(bVar, "flutter/platform_views", h3.v.f5984b);
                this.f4965l = pVar3;
                pVar3.b(bVar4);
                break;
            case 14:
            case SentryLockReason.ANY /* 15 */:
            default:
                p004a3.b bVar5 = new p004a3.b(16, this);
                h3.p pVar4 = new h3.p(bVar, "flutter/localization", h3.k.f5975a);
                this.f4965l = pVar4;
                pVar4.b(bVar5);
                break;
            case 16:
                p030g3.n nVar = new p030g3.n(0, this);
                h3.p pVar5 = new h3.p(bVar, "flutter/textinput", h3.k.f5975a);
                this.f4965l = pVar5;
                pVar5.b(nVar);
                break;
        }
    }

    public j(E e5) {
        this.f4964k = 7;
        this.f4965l = e5;
        this.f4966m = new X.s();
    }

    public j(Y2.b bVar, PackageManager packageManager) {
        this.f4964k = 14;
        p004a3.b bVar2 = new p004a3.b(22, this);
        this.f4965l = packageManager;
        new h3.p(bVar, "flutter/processtext", h3.v.f5984b).b(bVar2);
    }

    public j(MediaCodec mediaCodec, C1.i iVar) {
        this.f4964k = 27;
        this.f4965l = mediaCodec;
        this.f4966m = iVar;
        if (Build.VERSION.SDK_INT < 35 || iVar == null) {
            return;
        }
        LoudnessCodecController loudnessCodecController = (LoudnessCodecController) iVar.n;
        if (loudnessCodecController == null || loudnessCodecController.addMediaCodec(mediaCodec)) {
            p000a.a.u(((HashSet) iVar.f205l).add(mediaCodec));
        }
    }

    public j(f4.d dVar) {
        this.f4964k = 18;
        this.f4965l = dVar;
        this.f4966m = new HashMap();
    }

    public j(C1.i iVar) {
        this.f4964k = 6;
        this.f4965l = iVar;
        iVar.b0(this);
    }

    public j(m mVar) {
        this.f4964k = 29;
        this.f4966m = mVar;
        this.f4965l = G.o(null);
    }

    public j(C c5) {
        this.f4964k = 8;
        this.f4966m = c5;
        this.f4965l = new X.r(new byte[4], 4);
    }

    @Override // p028g1.z
    public void b(E e5, p104z0.q qVar, p028g1.E e6) {
    }
}

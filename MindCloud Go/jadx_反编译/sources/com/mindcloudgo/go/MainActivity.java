package com.mindcloudgo.go;

import G3.l;
import J3.a;
import K3.i;
import L2.C0070v;
import L2.C0071w;
import L2.C0072x;
import L2.C0073y;
import L2.D;
import L2.X;
import L2.Z;
import L2.b0;
import L2.d0;
import L2.e0;
import L2.i0;
import M2.f;
import T3.o;
import W2.d;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.Network;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.Keep;
import com.example.mindcloudgo.UsbBridge;
import com.mindcloudgo.go.MainActivity;
import com.mindcloudgo.go.McgNative;
import h3.g;
import h3.m;
import io.sentry.protocol.ViewHierarchyNode;
import io.sentry.rrweb.RRWebVideoEvent;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import p042k.W0;
import p093w.k;
import p097w3.e;
import p100x3.h;

/* JADX INFO: loaded from: classes.dex */
public final class MainActivity extends d {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final Companion f4623n0 = new Companion();

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public W0 f4635M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public Z f4636N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public Network f4637O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public String f4638P;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public X f4640R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public int f4641S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public g f4642T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public g f4643U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public g f4644V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public g f4645W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public g f4646X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public g f4647Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public g f4648Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public g f4649a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public g f4650b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public g f4651c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public g f4652d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public g f4653e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public g f4654f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public g f4655g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public g f4656h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public d0 f4657i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public e0 f4658j0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public long f4661m0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public volatile boolean f4662p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final String f4663q = "com.mindcloudgo.go/osg_engine";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final String f4664r = "com.mindcloudgo.go/cellular_socket";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final String f4665s = "com.mindcloudgo.go/cellular_socket_events";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final String f4666t = "com.mindcloudgo.go/system";
    public final String u = "com.mindcloudgo.go/connectState";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final String f4667v = "com.mindcloudgo.go/error";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final String f4668w = "com.mindcloudgo.go/measure";
    public final String x = "com.mindcloudgo.go/controlPoint";
    public final String y = "com.mindcloudgo.go/projectProgress";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final String f4669z = "com.mindcloudgo.go/cropProgress";

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final String f4624A = "com.mindcloudgo.go/cadProgress";

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final String f4625B = "com.mindcloudgo.go/videoMeasureMode";

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final String f4626C = "com.mindcloudgo.go/forestMarkPick";

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final String f4627D = "com.mindcloudgo.go/forestMarkEvent";

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final String f4628E = "com.mindcloudgo.go/panoMarkPick";

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final String f4629F = "com.mindcloudgo.go/panoMarkEvent";

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final String f4630G = "com.mindcloudgo.go/panoPickResult";

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final String f4631H = "com.mindcloudgo.go/panoSubMarkPick";

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final String f4632I = "com.mindcloudgo.go/panoPickState";

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final String f4633J = "com.mindcloudgo.go/projectExportProgress";

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final String f4634K = "com.mindcloudgo.go/archiveProgress";
    public final String L = "com.mindcloudgo.go/playback";

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final Handler f4639Q = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public long f4659k0 = -1;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public long f4660l0 = -1;

    public static final class Companion {
        @Keep
        public final void onBenchmarkEventFromNative(int i4, int i5, long j4, float f3, long j5, String str) {
            C0070v c0070v = McgNative.f4670a;
        }

        @Keep
        public final void onCadProgressFromNative(int i4, String str) {
            Log.i("MCG_MainActivity", "onCadProgressFromNative: progress=" + i4 + " msg=" + str);
            C0072x c0072x = McgNative.d;
            if (c0072x != null) {
                Integer numValueOf = Integer.valueOf(i4);
                if (str == null) {
                    str = "";
                }
                c0072x.invoke(numValueOf, str);
            }
        }

        @Keep
        public final void onConnectStateFromNative(int i4, int i5, String str) {
            if (str == null) {
                str = "";
            }
            i0 i0Var = i0.f1096a;
            synchronized (i0Var) {
                try {
                    if (i0.f1113v && !i0.f1102i && i0.c() && i0.f1104k == 0) {
                        if (i4 == 0 || i4 == 3) {
                            if (i4 != 0 || i5 != 0) {
                                i0.f1104k = i5;
                                Log.e("OdinCapture", "Engine connection failed: state=" + i4 + " code=" + i5 + " " + str);
                                i0.f1092A = o.a0(str) ? "设备初始化失败" : str;
                                if (!i.a(i0.f1101h, "stopping")) {
                                    i0Var.h(i0.f1092A);
                                }
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            C0070v c0070v = McgNative.f4670a;
            if (c0070v != null) {
                c0070v.invoke(Integer.valueOf(i4), Integer.valueOf(i5), str);
            }
        }

        @Keep
        public final void onCropProgressFromNative(int i4, int i5, String str) {
            Log.i("MCG_MainActivity", "onCropProgressFromNative: state=" + i4 + " progress=" + i5 + " msg=" + str);
            C0070v c0070v = McgNative.f4672c;
            if (c0070v != null) {
                Integer numValueOf = Integer.valueOf(i4);
                Integer numValueOf2 = Integer.valueOf(i5);
                if (str == null) {
                    str = "";
                }
                c0070v.invoke(numValueOf, numValueOf2, str);
            }
        }

        @Keep
        public final void onForestMarkEventFromNative(int i4, String str) {
            C0072x c0072x = McgNative.g;
            if (c0072x != null) {
                Integer numValueOf = Integer.valueOf(i4);
                if (str == null) {
                    str = "";
                }
                c0072x.invoke(numValueOf, str);
            }
        }

        @Keep
        public final void onForestMarkPickFromNative(double d, double d5, double d6) {
            C0070v c0070v = McgNative.f4674f;
            if (c0070v != null) {
                c0070v.invoke(Double.valueOf(d), Double.valueOf(d5), Double.valueOf(d6));
            }
        }

        @Keep
        public final void onPanoMarkEventFromNative(int i4, String str) {
            C0072x c0072x = McgNative.f4676i;
            if (c0072x != null) {
                Integer numValueOf = Integer.valueOf(i4);
                if (str == null) {
                    str = "";
                }
                c0072x.invoke(numValueOf, str);
            }
        }

        @Keep
        public final void onPanoMarkPickFromNative(int i4) {
            C0071w c0071w = McgNative.f4675h;
            if (c0071w != null) {
                c0071w.invoke(Integer.valueOf(i4));
            }
        }

        @Keep
        public final void onPanoPickResultFromNative(int i4, double d, double d5, double d6) {
            C0073y c0073y = McgNative.f4677j;
            if (c0073y != null) {
                c0073y.b(Integer.valueOf(i4), Double.valueOf(d), Double.valueOf(d5), Double.valueOf(d6));
            }
        }

        @Keep
        public final void onPanoPickStateFromNative(int i4, int i5) {
            C0072x c0072x = McgNative.f4679l;
            if (c0072x != null) {
                c0072x.invoke(Integer.valueOf(i4), Integer.valueOf(i5));
            }
        }

        @Keep
        public final void onPanoSubMarkPickFromNative(int i4, int i5) {
            C0072x c0072x = McgNative.f4678k;
            if (c0072x != null) {
                c0072x.invoke(Integer.valueOf(i4), Integer.valueOf(i5));
            }
        }

        @Keep
        public final void onPlaybackEventFromNative(int i4, float f3, String str) {
            C0070v c0070v = McgNative.n;
            if (c0070v != null) {
                Integer numValueOf = Integer.valueOf(i4);
                Float fValueOf = Float.valueOf(f3);
                if (str == null) {
                    str = "";
                }
                c0070v.invoke(numValueOf, fValueOf, str);
            }
        }

        @Keep
        public final void onProjectExportProgressFromNative(int i4, String str) {
            Log.i("MCG_MainActivity", "onProjectExportProgressFromNative: progress=" + i4 + " msg=" + str);
            C0072x c0072x = McgNative.f4680m;
            if (c0072x != null) {
                Integer numValueOf = Integer.valueOf(i4);
                if (str == null) {
                    str = "";
                }
                c0072x.invoke(numValueOf, str);
            }
        }

        @Keep
        public final void onProjectProgressFromNative(int i4) {
            i0 i0Var = i0.f1096a;
            i0.f1095D = i4;
            C0071w c0071w = McgNative.f4671b;
            if (c0071w != null) {
                c0071w.invoke(Integer.valueOf(i4));
            }
        }

        @Keep
        public final void onVideoMeasureModeEventFromNative(int i4, int i5, int i6, String str) {
            Log.i("MCG_MainActivity", "onVideoMeasureModeEventFromNative: state=" + i4 + " error=" + i5 + " progress=" + i6 + " msg=" + str);
            C0073y c0073y = McgNative.f4673e;
            if (c0073y != null) {
                Integer numValueOf = Integer.valueOf(i4);
                Integer numValueOf2 = Integer.valueOf(i5);
                Integer numValueOf3 = Integer.valueOf(i6);
                if (str == null) {
                    str = "";
                }
                c0073y.b(numValueOf, numValueOf2, numValueOf3, str);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:1747:0x1cc1  */
    /* JADX WARN: Code duplicated, block: B:1749:0x1cc9  */
    /* JADX WARN: Code duplicated, block: B:1751:0x1cd3  */
    /* JADX WARN: Code duplicated, block: B:1753:0x1cdb  */
    /* JADX WARN: Code duplicated, block: B:1755:0x1ce3  */
    /* JADX WARN: Code duplicated, block: B:1756:0x1ce8  */
    /* JADX WARN: Code duplicated, block: B:1759:0x1cf6  */
    /* JADX WARN: Code duplicated, block: B:1761:0x1cfe  */
    /* JADX WARN: Code duplicated, block: B:1764:0x1d0c  */
    /* JADX WARN: Code duplicated, block: B:1765:0x1d0f  */
    /* JADX WARN: Code duplicated, block: B:1768:0x1d19  */
    /* JADX WARN: Code duplicated, block: B:1769:0x1d20  */
    /* JADX WARN: Code duplicated, block: B:1772:0x1d2a  */
    /* JADX WARN: Code duplicated, block: B:1773:0x1d31  */
    /* JADX WARN: Code duplicated, block: B:1776:0x1d3b  */
    /* JADX WARN: Code duplicated, block: B:1779:0x1d4b  */
    /* JADX WARN: Code restructure failed: missing block: B:1734:0x1c6f, code lost:
    
        if (r11.equals(r6) == false) goto L1979;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:1751:0x1cd3, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m(final MainActivity mainActivity, m mVar, final f fVar) {
        Object obj;
        Object obj2;
        d0 d0Var;
        ViewGroup.LayoutParams layoutParams;
        e0 e0Var;
        String str;
        String strNativeGetProjectPath;
        String path;
        File absoluteFile;
        String str2;
        String str3;
        String str4;
        Double d;
        double dDoubleValue;
        Double d5;
        double dDoubleValue2;
        String str5;
        Integer num;
        int iIntValue;
        Double dValueOf = Double.valueOf(0.0d);
        i.e(mVar, "call");
        i0 i0Var = i0.f1096a;
        if (i0.c() && k.j("connect", "disconnect", "createProject", "openProject", "closeProject", "deleteProject", "clearRendererScene", "exportProjectCloud", "loadLAS", "loadOctree", "startLasSimulation").contains(mVar.f5976a)) {
            fVar.b("ODIN_CAPTURE_ACTIVE", "请先结束 Odin 采集并等待保存完成", null);
            return;
        }
        String str6 = mVar.f5976a;
        if (str6 != null) {
            switch (str6.hashCode()) {
                case -2128000366:
                    if (str6.equals("getCalibFilePath")) {
                        fVar.c(mainActivity.f4662p ? McgNative.nativeGetCalibFilePath() : "");
                    }
                    break;
                case -2119983810:
                    if (str6.equals("getForestMarkList")) {
                        fVar.c(McgNative.nativeGetForestMarkList());
                    }
                    break;
                case -2091549148:
                    if (str6.equals("enterForestAnnotation")) {
                        fVar.c(Integer.valueOf(McgNative.nativeEnterForestAnnotation()));
                    }
                    break;
                case -2058337699:
                    if (str6.equals("setForestRulerAndGridColor")) {
                        Double d6 = (Double) mVar.a("r");
                        float fDoubleValue = (float) (d6 != null ? d6.doubleValue() : 0.0d);
                        Double d7 = (Double) mVar.a("g");
                        float fDoubleValue2 = (float) (d7 != null ? d7.doubleValue() : 0.0d);
                        Double d8 = (Double) mVar.a("b");
                        float fDoubleValue3 = (float) (d8 != null ? d8.doubleValue() : 0.0d);
                        Double d9 = (Double) mVar.a("a");
                        McgNative.nativeSetForestRulerAndGridColor(fDoubleValue, fDoubleValue2, fDoubleValue3, (float) (d9 != null ? d9.doubleValue() : 1.0d));
                        fVar.c(0);
                    }
                    break;
                case -2048094410:
                    if (str6.equals("getPlaybackSpeed")) {
                        fVar.c(Double.valueOf(McgNative.nativeGetPlaybackSpeed()));
                    }
                    break;
                case -2047978624:
                    if (str6.equals("getPlaybackState")) {
                        fVar.c(Integer.valueOf(McgNative.nativeGetPlaybackState()));
                    }
                    break;
                case -2034348930:
                    if (str6.equals("setVideoMeshOverlayWireframe")) {
                        McgNative.nativeSetVideoMeshOverlayWireframe(i.a(mVar.a("wireframe"), Boolean.TRUE) ? 1 : 0);
                        fVar.c(null);
                    }
                    break;
                case -2008011898:
                    if (str6.equals("setClipBoxEditMode")) {
                        Integer num2 = (Integer) mVar.a("mode");
                        fVar.c(Integer.valueOf(McgNative.nativeSetClipBoxEditMode(num2 != null ? num2.intValue() : 0)));
                    }
                    break;
                case -1995613630:
                    if (str6.equals("getCloudZRange")) {
                        float[] fArrNativeGetCloudZRange = McgNative.nativeGetCloudZRange();
                        if (fArrNativeGetCloudZRange != null) {
                            fVar.c(p100x3.f.x(fArrNativeGetCloudZRange));
                        } else {
                            fVar.c(null);
                        }
                    }
                    break;
                case -1976676583:
                    if (str6.equals("setRamOctreeMaxCount")) {
                        Integer num3 = (Integer) mVar.a("value");
                        McgNative.nativeSetRamOctreeMaxCount(num3 != null ? num3.intValue() : 0);
                        fVar.c(0);
                    }
                    break;
                case -1975666694:
                    if (str6.equals("loadTestConfig")) {
                        String str7 = (String) mVar.a("path");
                        fVar.c(Integer.valueOf(McgNative.nativeLoadTestConfig(str7 != null ? str7 : "")));
                    }
                    break;
                case -1969895214:
                    if (str6.equals("getVideoMeasureFrameList")) {
                        fVar.c(McgNative.nativeGetVideoMeasureFrameList());
                    }
                    break;
                case -1947297914:
                    if (str6.equals("setPanoMarkAlwaysOnTop")) {
                        Integer num4 = (Integer) mVar.a("value");
                        McgNative.nativeSetPanoMarkAlwaysOnTop(num4 != null ? num4.intValue() : 0);
                        fVar.c(0);
                    }
                    break;
                case -1946107893:
                    if (str6.equals("addForestMark")) {
                        Double d10 = (Double) mVar.a("x");
                        double dDoubleValue3 = d10 != null ? d10.doubleValue() : 0.0d;
                        Double d11 = (Double) mVar.a("y");
                        double dDoubleValue4 = d11 != null ? d11.doubleValue() : 0.0d;
                        Double d12 = (Double) mVar.a("z");
                        double dDoubleValue5 = d12 != null ? d12.doubleValue() : 0.0d;
                        String str8 = (String) mVar.a("name");
                        Integer num5 = (Integer) mVar.a("keep");
                        fVar.c(Integer.valueOf(McgNative.nativeAddForestMark(dDoubleValue3, dDoubleValue4, dDoubleValue5, str8, num5 != null ? num5.intValue() : 0)));
                    }
                    break;
                case -1936533807:
                    if (str6.equals("locatePanoMark")) {
                        Integer num6 = (Integer) mVar.a("id");
                        fVar.c(Integer.valueOf(McgNative.nativeLocatePanoMark(num6 != null ? num6.intValue() : 0)));
                    }
                    break;
                case -1933043206:
                    if (str6.equals("addPanoSubMark")) {
                        Integer num7 = (Integer) mVar.a("panoId");
                        int iIntValue2 = num7 != null ? num7.intValue() : 0;
                        Double d13 = (Double) mVar.a("x");
                        double dDoubleValue6 = d13 != null ? d13.doubleValue() : 0.0d;
                        Double d14 = (Double) mVar.a("y");
                        double dDoubleValue7 = d14 != null ? d14.doubleValue() : 0.0d;
                        Double d15 = (Double) mVar.a("z");
                        double dDoubleValue8 = d15 != null ? d15.doubleValue() : 0.0d;
                        String str9 = (String) mVar.a("name");
                        Double d16 = (Double) mVar.a("pixelU");
                        float fDoubleValue4 = (float) (d16 != null ? d16.doubleValue() : 0.0d);
                        Double d17 = (Double) mVar.a("pixelV");
                        fVar.c(Integer.valueOf(McgNative.nativeAddPanoSubMark(iIntValue2, dDoubleValue6, dDoubleValue7, dDoubleValue8, str9, fDoubleValue4, (float) (d17 != null ? d17.doubleValue() : 0.0d))));
                    }
                    break;
                case -1924839751:
                    if (str6.equals("getDyDOMOverlayGeneratedCount")) {
                        fVar.c(Long.valueOf(McgNative.nativeGetDyDOMOverlayGeneratedCount()));
                    }
                    break;
                case -1904991616:
                    if (str6.equals("setVideoMeshOverlayDimAlpha")) {
                        Double d18 = (Double) mVar.a("dimAlpha");
                        McgNative.nativeSetVideoMeshOverlayDimAlpha((float) (d18 != null ? d18.doubleValue() : 0.5d));
                        fVar.c(null);
                    }
                    break;
                case -1880316802:
                    if (str6.equals("isForestMarkVisible")) {
                        fVar.c(Integer.valueOf(McgNative.nativeIsForestMarkVisible()));
                    }
                    break;
                case -1859076013:
                    if (str6.equals("disableClipBox")) {
                        fVar.c(Integer.valueOf(McgNative.nativeDisableClipBox()));
                    }
                    break;
                case -1856010117:
                    if (str6.equals("setPlaybackSmoothWindow")) {
                        Integer num8 = (Integer) mVar.a("windowSize");
                        fVar.c(Integer.valueOf(McgNative.nativeSetPlaybackSmoothWindow(num8 != null ? num8.intValue() : 5)));
                    }
                    break;
                case -1846401078:
                    obj = "getPhysicalRtkMarks";
                    obj2 = "removePhysicalRtkMark";
                    break;
                case -1828495174:
                    if (str6.equals("setForestSliceHeight")) {
                        Double d19 = (Double) mVar.a("value");
                        McgNative.nativeSetForestSliceHeight((float) (d19 != null ? d19.doubleValue() : 0.0d));
                        fVar.c(0);
                    }
                    break;
                case -1808809912:
                    if (str6.equals("getVideoMeasureFrameImageSize")) {
                        String str10 = (String) mVar.a("frameName");
                        int[] iArrNativeGetVideoMeasureFrameImageSize = McgNative.nativeGetVideoMeasureFrameImageSize(str10 != null ? str10 : "");
                        if (iArrNativeGetVideoMeasureFrameImageSize != null) {
                            fVar.c(p100x3.f.y(iArrNativeGetVideoMeasureFrameImageSize));
                        } else {
                            fVar.c(null);
                        }
                    }
                    break;
                case -1781627562:
                    if (str6.equals("disableMeasure")) {
                        d0 d0Var2 = McgNative.f4681o;
                        if (d0Var2 != null) {
                            d0Var2.setMagnifierEnabled(false);
                        }
                        fVar.c(Integer.valueOf(McgNative.nativeDisableMeasure()));
                    }
                    break;
                case -1767573172:
                    if (str6.equals("setEdlStrength")) {
                        Double d20 = (Double) mVar.a("strength");
                        fVar.c(Integer.valueOf(McgNative.nativeSetEdlStrength((float) (d20 != null ? d20.doubleValue() : 100.0d))));
                    }
                    break;
                case -1749833230:
                    if (str6.equals("clearMaxDisplayHeight")) {
                        fVar.c(Integer.valueOf(McgNative.nativeClearMaxDisplayHeight()));
                    }
                    break;
                case -1740727688:
                    if (str6.equals("setSearchPaused")) {
                        Integer num9 = (Integer) mVar.a("paused");
                        McgNative.nativeSetSearchPaused(num9 != null ? num9.intValue() : 0);
                        fVar.c(0);
                    }
                    break;
                case -1739820415:
                    if (str6.equals("getRtkInfo")) {
                        fVar.c(p100x3.f.w(McgNative.nativeGetRtkInfo()));
                    }
                    break;
                case -1693350089:
                    if (str6.equals("setCadSlicePosition")) {
                        Double d21 = (Double) mVar.a("normalized");
                        fVar.c(Integer.valueOf(McgNative.nativeSetCadSlicePosition((float) (d21 != null ? d21.doubleValue() : 0.5d))));
                    }
                    break;
                case -1685545137:
                    if (str6.equals("renameVideoMeasurePoint")) {
                        Integer num10 = (Integer) mVar.a("id");
                        int iIntValue3 = num10 != null ? num10.intValue() : 0;
                        String str11 = (String) mVar.a("name");
                        fVar.c(Integer.valueOf(McgNative.nativeRenameVideoMeasurePoint(iIntValue3, str11 != null ? str11 : "")));
                    }
                    break;
                case -1674133184:
                    if (str6.equals("clearAllPanoMarks")) {
                        fVar.c(Integer.valueOf(McgNative.nativeClearAllPanoMarks()));
                    }
                    break;
                case -1670026772:
                    if (str6.equals("getBuildTakeRatio")) {
                        fVar.c(Double.valueOf(McgNative.nativeGetBuildTakeRatio()));
                    }
                    break;
                case -1654399487:
                    if (str6.equals("closeProject")) {
                        final int i4 = 1;
                        new Thread(new Runnable(mainActivity) { // from class: L2.t

                            /* JADX INFO: renamed from: l, reason: collision with root package name */
                            public final /* synthetic */ MainActivity f1169l;

                            {
                                this.f1169l = mainActivity;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                int i5 = i4;
                                M2.f fVar2 = fVar;
                                MainActivity mainActivity2 = this.f1169l;
                                switch (i5) {
                                    case 0:
                                        MainActivity.Companion companion = MainActivity.f4623n0;
                                        McgNative.nativeDisconnectDevice();
                                        mainActivity2.runOnUiThread(new K(fVar2, 1));
                                        break;
                                    default:
                                        MainActivity.Companion companion2 = MainActivity.f4623n0;
                                        mainActivity2.f4639Q.post(new H(fVar2, McgNative.nativeCloseProject(), 3));
                                        break;
                                }
                            }
                        }).start();
                    }
                    break;
                case -1652345831:
                    if (str6.equals("projectSurveyEnu")) {
                        String str12 = (String) mVar.a("projection");
                        double[] dArr = (double[]) mVar.a("values");
                        if (str12 == null || o.a0(str12) || dArr == null) {
                            fVar.b("invalid_projection_request", "Missing projection request", null);
                        } else {
                            fVar.c(p100x3.f.w(McgNative.nativeProjectSurveyEnu(str12, dArr)));
                        }
                    }
                    break;
                case -1638580071:
                    if (str6.equals("setVideoHoleVisible")) {
                        Boolean bool = (Boolean) mVar.a("visible");
                        boolean zBooleanValue = bool != null ? bool.booleanValue() : true;
                        if (zBooleanValue && (d0Var = mainActivity.f4657i0) != null && (layoutParams = d0Var.getLayoutParams()) != null && (layoutParams instanceof FrameLayout.LayoutParams) && (e0Var = mainActivity.f4658j0) != null) {
                            e0Var.setLayoutParams(new FrameLayout.LayoutParams((FrameLayout.LayoutParams) layoutParams));
                        }
                        e0 e0Var2 = mainActivity.f4658j0;
                        if (e0Var2 != null) {
                            e0Var2.setVisibility(zBooleanValue ? 0 : 8);
                        }
                        fVar.c(null);
                    }
                    break;
                case -1580255832:
                    if (str6.equals("getProjectPath")) {
                        fVar.c(McgNative.nativeGetProjectPath());
                    }
                    break;
                case -1553527906:
                    if (str6.equals("isEdlEnabled")) {
                        fVar.c(Integer.valueOf(McgNative.nativeIsEdlEnabled()));
                    }
                    break;
                case -1524029447:
                    if (str6.equals("computeCutaway")) {
                        fVar.c(Integer.valueOf(McgNative.nativeComputeCutaway()));
                    }
                    break;
                case -1506878581:
                    if (str6.equals("exitCadMode")) {
                        fVar.c(Integer.valueOf(McgNative.nativeExitCadMode()));
                    }
                    break;
                case -1489147260:
                    if (str6.equals("loadVideoMeasureFrame")) {
                        String str13 = (String) mVar.a("frameName");
                        fVar.c(Integer.valueOf(McgNative.nativeLoadVideoMeasureFrame(str13 != null ? str13 : "")));
                    }
                    break;
                case -1477662255:
                    if (str6.equals("getRamOctreeMergeCount")) {
                        fVar.c(Integer.valueOf(McgNative.nativeGetRamOctreeMergeCount()));
                    }
                    break;
                case -1429869079:
                    if (str6.equals("getOdometryData")) {
                        if (!mainActivity.f4662p) {
                            fVar.c(h.o(dValueOf, dValueOf, dValueOf));
                        } else {
                            try {
                                fVar.c(p100x3.f.w(McgNative.nativeGetOdometryData()));
                            } catch (Exception unused) {
                                fVar.c(h.o(dValueOf, dValueOf, dValueOf));
                                return;
                            }
                        }
                    }
                    break;
                case -1397415555:
                    if (str6.equals("setForestSliceHeightMode")) {
                        Integer num11 = (Integer) mVar.a("value");
                        McgNative.nativeSetForestSliceHeightMode(num11 != null ? num11.intValue() : 0);
                        fVar.c(0);
                    }
                    break;
                case -1365753179:
                    if (str6.equals("getRamOctreeMaxCount")) {
                        fVar.c(Integer.valueOf(McgNative.nativeGetRamOctreeMaxCount()));
                    }
                    break;
                case -1347170657:
                    if (str6.equals("setBuildThreshold")) {
                        Number number = (Number) mVar.a("value");
                        if (number == null) {
                            number = 0;
                        }
                        McgNative.nativeSetBuildThreshold(number.longValue());
                        fVar.c(0);
                    }
                    break;
                case -1320899489:
                    if (str6.equals("deleteVideoMeasureFrame")) {
                        String str14 = (String) mVar.a("frameName");
                        fVar.c(Integer.valueOf(McgNative.nativeDeleteVideoMeasureFrame(str14 != null ? str14 : "")));
                    }
                    break;
                case -1285492862:
                    if (str6.equals("setPanoMarkSize")) {
                        Double d22 = (Double) mVar.a(RRWebVideoEvent.JsonKeys.SIZE);
                        McgNative.nativeSetPanoMarkSize(d22 != null ? d22.doubleValue() : 0.2d);
                        fVar.c(0);
                    }
                    break;
                case -1249362537:
                    if (str6.equals("getFov")) {
                        fVar.c(Double.valueOf(McgNative.nativeGetFov()));
                    }
                    break;
                case -1234469801:
                    if (str6.equals("panoBegin")) {
                        Integer num12 = (Integer) mVar.a("id");
                        fVar.c(Integer.valueOf(McgNative.nativePanoBegin(num12 != null ? num12.intValue() : 0)));
                    }
                    break;
                case -1217571770:
                    if (str6.equals("getForestSliceHeight")) {
                        fVar.c(Double.valueOf(McgNative.nativeGetForestSliceHeight()));
                    }
                    break;
                case -1214660719:
                    if (str6.equals("exitCropMode")) {
                        fVar.c(Integer.valueOf(McgNative.nativeExitCropMode()));
                    }
                    break;
                case -1210926226:
                    if (str6.equals("setForestRingsVisible")) {
                        Integer num13 = (Integer) mVar.a("value");
                        McgNative.nativeSetForestRingsVisible(num13 != null ? num13.intValue() : 0);
                        fVar.c(0);
                    }
                    break;
                case -1197945162:
                    if (str6.equals("disableVideoMode")) {
                        fVar.c(Integer.valueOf(McgNative.nativeDisableVideoMode()));
                    }
                    break;
                case -1191079057:
                    if (str6.equals("setPointSize")) {
                        Double d23 = (Double) mVar.a(RRWebVideoEvent.JsonKeys.SIZE);
                        fVar.c(Integer.valueOf(McgNative.nativeSetPointSize((float) (d23 != null ? d23.doubleValue() : 2.0d))));
                    }
                    break;
                case -1159519683:
                    if (str6.equals("setFpvPitchAngle")) {
                        Double d24 = (Double) mVar.a("angle");
                        McgNative.nativeSetFpvPitchAngle((float) (d24 != null ? d24.doubleValue() : 15.0d));
                        fVar.c(0);
                    }
                    break;
                case -1133159472:
                    if (str6.equals("setMeasureFontPath")) {
                        String str15 = (String) mVar.a("path");
                        McgNative.nativeSetMeasureFontPath(str15 != null ? str15 : "");
                        fVar.c(0);
                    }
                    break;
                case -1133062228:
                    if (str6.equals("setMeasureFontSize")) {
                        Double d25 = (Double) mVar.a(RRWebVideoEvent.JsonKeys.SIZE);
                        McgNative.nativeSetMeasureFontSize(d25 != null ? d25.doubleValue() : 16.0d);
                        fVar.c(0);
                    }
                    break;
                case -1112144352:
                    obj2 = "removePhysicalRtkMark";
                    if (str6.equals("writePhysicalRtkMark")) {
                        obj = "getPhysicalRtkMarks";
                        str = (String) mVar.a("projectPath");
                        strNativeGetProjectPath = McgNative.nativeGetProjectPath();
                        if (str != null && str.length() != 0 && strNativeGetProjectPath.length() != 0) {
                            File absoluteFile2 = new File(str).getAbsoluteFile();
                            i.d(absoluteFile2, "getAbsoluteFile(...)");
                            path = l.R(absoluteFile2).getPath();
                            absoluteFile = new File(strNativeGetProjectPath).getAbsoluteFile();
                            i.d(absoluteFile, "getAbsoluteFile(...)");
                            if (i.a(path, l.R(absoluteFile).getPath())) {
                                str2 = mVar.f5976a;
                                if (i.a(str2, obj)) {
                                    fVar.c(McgNative.nativeReadRtkMark(0));
                                } else if (i.a(str2, obj2)) {
                                    num = (Integer) mVar.a("id");
                                    if (num != null) {
                                        iIntValue = num.intValue();
                                    } else {
                                        iIntValue = 0;
                                    }
                                    fVar.c(Integer.valueOf(McgNative.nativeRemoveRtkMark(iIntValue)));
                                } else {
                                    Integer num14 = (Integer) mVar.a("id");
                                    int iIntValue4 = num14 != null ? num14.intValue() : 0;
                                    str3 = (String) mVar.a("name");
                                    if (str3 == null) {
                                        str4 = "";
                                    } else {
                                        str4 = str3;
                                    }
                                    d = (Double) mVar.a("x");
                                    if (d != null) {
                                        dDoubleValue = d.doubleValue();
                                    } else {
                                        dDoubleValue = Double.NaN;
                                    }
                                    d5 = (Double) mVar.a("y");
                                    if (d5 != null) {
                                        dDoubleValue2 = d5.doubleValue();
                                    } else {
                                        dDoubleValue2 = Double.NaN;
                                    }
                                    Double d26 = (Double) mVar.a("z");
                                    double dDoubleValue9 = d26 != null ? d26.doubleValue() : Double.NaN;
                                    str5 = (String) mVar.a("json");
                                    if (str5 == null) {
                                        str5 = "{}";
                                    }
                                    fVar.c(Integer.valueOf(McgNative.nativeWriteRtkMark(iIntValue4, str4, dDoubleValue, dDoubleValue2, dDoubleValue9, str5)));
                                }
                            }
                        }
                        fVar.b("RTK_PROJECT", "RTK project changed", null);
                    }
                    break;
                case -1110004630:
                    if (str6.equals("setViewMode")) {
                        Integer num15 = (Integer) mVar.a("mode");
                        fVar.c(Integer.valueOf(McgNative.nativeSetViewMode(num15 != null ? num15.intValue() : 0)));
                    }
                    break;
                case -1074762763:
                    if (str6.equals("getForestSliceThickness")) {
                        fVar.c(Double.valueOf(McgNative.nativeGetForestSliceThickness()));
                    }
                    break;
                case -1031816528:
                    if (str6.equals("getFpvBackOffset")) {
                        fVar.c(Double.valueOf(McgNative.nativeGetFpvBackOffset()));
                    }
                    break;
                case -1021424802:
                    if (str6.equals("getViewMode")) {
                        fVar.c(Integer.valueOf(McgNative.nativeGetViewMode()));
                    }
                    break;
                case -983463946:
                    if (str6.equals("getForestViewRotation")) {
                        fVar.c(Double.valueOf(McgNative.nativeGetForestViewRotation()));
                    }
                    break;
                case -979752819:
                    if (str6.equals("setXRayEnabled")) {
                        Integer num16 = (Integer) mVar.a("enabled");
                        fVar.c(Integer.valueOf(McgNative.nativeSetXRayEnabled(num16 != null ? num16.intValue() : 0)));
                    }
                    break;
                case -970599995:
                    if (str6.equals("getVideoMeasurePickMarkList")) {
                        fVar.c(McgNative.nativeGetVideoMeasurePickMarkList());
                    }
                    break;
                case -956653075:
                    if (str6.equals("isVideoModeEnabled")) {
                        fVar.c(Integer.valueOf(McgNative.nativeIsVideoModeEnabled()));
                    }
                    break;
                case -950490251:
                    if (str6.equals("getVideoMeasurePointList")) {
                        fVar.c(McgNative.nativeGetVideoMeasurePointList());
                    }
                    break;
                case -950123878:
                    if (str6.equals("getMaxPreviewBuffer")) {
                        fVar.c(Long.valueOf(McgNative.nativeGetMaxPreviewBuffer()));
                    }
                    break;
                case -943237798:
                    if (str6.equals("setTrajectoryColor")) {
                        Double d27 = (Double) mVar.a("r");
                        float fDoubleValue5 = (float) (d27 != null ? d27.doubleValue() : 0.0d);
                        Double d28 = (Double) mVar.a("g");
                        float fDoubleValue6 = (float) (d28 != null ? d28.doubleValue() : 0.0d);
                        Double d29 = (Double) mVar.a("b");
                        float fDoubleValue7 = (float) (d29 != null ? d29.doubleValue() : 0.0d);
                        Double d30 = (Double) mVar.a("a");
                        McgNative.nativeSetTrajectoryColor(fDoubleValue5, fDoubleValue6, fDoubleValue7, (float) (d30 != null ? d30.doubleValue() : 1.0d));
                        fVar.c(0);
                    }
                    break;
                case -931004370:
                    if (str6.equals("removeForestMark")) {
                        Integer num17 = (Integer) mVar.a("id");
                        fVar.c(Integer.valueOf(McgNative.nativeRemoveForestMark(num17 != null ? num17.intValue() : 0)));
                    }
                    break;
                case -917982389:
                    if (str6.equals("enterCropMode")) {
                        fVar.c(Integer.valueOf(McgNative.nativeEnterCropMode()));
                    }
                    break;
                case -907004619:
                    if (str6.equals("cropPointCloud")) {
                        Integer num18 = (Integer) mVar.a("cropMode");
                        int iIntValue5 = num18 != null ? num18.intValue() : 0;
                        String str16 = (String) mVar.a("cacheDir");
                        fVar.c(Integer.valueOf(McgNative.nativeCropPointCloud(iIntValue5, str16 != null ? str16 : "")));
                    }
                    break;
                case -905812725:
                    if (str6.equals("setFov")) {
                        Number numberValueOf = (Number) mVar.a("value");
                        if (numberValueOf == null) {
                            numberValueOf = Double.valueOf(45.0d);
                        }
                        fVar.c(Integer.valueOf(McgNative.nativeSetFov(numberValueOf.floatValue())));
                    }
                    break;
                case -891581829:
                    if (str6.equals("enableVideoMode")) {
                        String str17 = (String) mVar.a("host");
                        if (str17 == null) {
                            str17 = "10.42.0.1";
                        }
                        Integer num19 = (Integer) mVar.a("videoPort");
                        int iIntValue6 = num19 != null ? num19.intValue() : 8003;
                        Integer num20 = (Integer) mVar.a("codecHint");
                        fVar.c(Integer.valueOf(McgNative.nativeEnableVideoMode(str17, iIntValue6, num20 != null ? num20.intValue() : 2)));
                    }
                    break;
                case -796811255:
                    if (str6.equals("panoEnd")) {
                        fVar.c(Integer.valueOf(McgNative.nativePanoEnd()));
                    }
                    break;
                case -772623603:
                    if (str6.equals("getVideoDecoderInfo")) {
                        fVar.c(McgNative.nativeGetVideoDecoderInfo());
                    }
                    break;
                case -753939942:
                    if (str6.equals("setDownsampleResolution")) {
                        Double d31 = (Double) mVar.a("value");
                        McgNative.nativeSetDownsampleResolution((float) (d31 != null ? d31.doubleValue() : 0.0d));
                        fVar.c(0);
                    }
                    break;
                case -746903417:
                    if (str6.equals("isClipBoxEditing")) {
                        fVar.c(Integer.valueOf(McgNative.nativeIsClipBoxEditing()));
                    }
                    break;
                case -744358080:
                    if (str6.equals("isSearchPaused")) {
                        fVar.c(Integer.valueOf(McgNative.nativeIsSearchPaused()));
                    }
                    break;
                case -696224599:
                    if (str6.equals("setTrajectoryVisible")) {
                        Integer num21 = (Integer) mVar.a("visible");
                        McgNative.nativeSetTrajectoryVisible(num21 != null ? num21.intValue() : 1);
                        fVar.c(0);
                    }
                    break;
                case -678232161:
                    if (str6.equals("getPointCloudCounts")) {
                        if (!mainActivity.f4662p) {
                            fVar.c(h.o(0L, 0L, 0L));
                        } else {
                            try {
                                fVar.c(p100x3.f.z(McgNative.nativeGetPointCloudCounts()));
                            } catch (Exception unused2) {
                                fVar.c(h.o(0L, 0L, 0L));
                                return;
                            }
                        }
                    }
                    break;
                case -647101070:
                    if (str6.equals("isMaxDisplayHeightEnabled")) {
                        fVar.c(Integer.valueOf(McgNative.nativeIsMaxDisplayHeightEnabled()));
                    }
                    break;
                case -646152787:
                    if (str6.equals("setForestGridVisible")) {
                        Integer num22 = (Integer) mVar.a("value");
                        McgNative.nativeSetForestGridVisible(num22 != null ? num22.intValue() : 0);
                        fVar.c(0);
                    }
                    break;
                case -640863058:
                    if (str6.equals("getXRayParams")) {
                        float[] fArrNativeGetXRayParams = McgNative.nativeGetXRayParams();
                        ArrayList arrayList = new ArrayList(fArrNativeGetXRayParams.length);
                        for (float f3 : fArrNativeGetXRayParams) {
                            arrayList.add(Double.valueOf(f3));
                        }
                        fVar.c(arrayList);
                    }
                    break;
                case -637530905:
                    if (str6.equals("getControlPointList")) {
                        fVar.c(McgNative.nativeGetControlPointList());
                    }
                    break;
                case -593334519:
                    if (str6.equals("getForestSliceHeightMode")) {
                        fVar.c(Integer.valueOf(McgNative.nativeGetForestSliceHeightMode()));
                    }
                    break;
                case -590391292:
                    if (str6.equals("isLasSimulationRunning")) {
                        fVar.c(Integer.valueOf(McgNative.nativeIsLasSimulationRunning()));
                    }
                    break;
                case -587509236:
                    if (str6.equals("setHoleLayout")) {
                        mainActivity.q(mVar);
                        fVar.c(null);
                    }
                    break;
                case -537302474:
                    if (str6.equals("isForestRingsVisible")) {
                        fVar.c(Integer.valueOf(McgNative.nativeIsForestRingsVisible()));
                    }
                    break;
                case -537293775:
                    if (str6.equals("getVoxelSize")) {
                        fVar.c(Double.valueOf(McgNative.nativeGetVoxelSize()));
                    }
                    break;
                case -529605065:
                    if (str6.equals("removePanoSubMark")) {
                        Integer num23 = (Integer) mVar.a("panoId");
                        int iIntValue7 = num23 != null ? num23.intValue() : 0;
                        Integer num24 = (Integer) mVar.a("subId");
                        fVar.c(Integer.valueOf(McgNative.nativeRemovePanoSubMark(iIntValue7, num24 != null ? num24.intValue() : 0)));
                    }
                    break;
                case -525570557:
                    if (str6.equals("removePanoMark")) {
                        Integer num25 = (Integer) mVar.a("id");
                        fVar.c(Integer.valueOf(McgNative.nativeRemovePanoMark(num25 != null ? num25.intValue() : 0)));
                    }
                    break;
                case -524519984:
                    if (str6.equals("setHoleVisible")) {
                        mainActivity.r(mVar);
                        fVar.c(null);
                    }
                    break;
                case -514083090:
                    if (str6.equals("deleteProject")) {
                        String str18 = (String) mVar.a("path");
                        fVar.c(Integer.valueOf(McgNative.nativeDeleteProject(str18 != null ? str18 : "")));
                    }
                    break;
                case -506137233:
                    if (str6.equals("openProject")) {
                        String str19 = (String) mVar.a("path");
                        fVar.c(Integer.valueOf(McgNative.nativeOpenProject(str19 != null ? str19 : "")));
                    }
                    break;
                case -468533712:
                    if (str6.equals("isClipBoxEnabled")) {
                        fVar.c(Integer.valueOf(McgNative.nativeIsClipBoxEnabled()));
                    }
                    break;
                case -460114262:
                    if (str6.equals("setVideoMeshOverlay")) {
                        McgNative.nativeSetVideoMeshOverlay(i.a(mVar.a("enable"), Boolean.TRUE) ? 1 : 0);
                        fVar.c(null);
                    }
                    break;
                case -452388309:
                    if (str6.equals("disableDyDOMOverlay")) {
                        McgNative.nativeDisableDyDOMOverlay();
                        fVar.c(0);
                    }
                    break;
                case -407017837:
                    if (str6.equals("getBuildThreshold")) {
                        fVar.c(Long.valueOf(McgNative.nativeGetBuildThreshold()));
                    }
                    break;
                case -387838906:
                    if (str6.equals("enableDyDOMOverlay")) {
                        Integer num26 = (Integer) mVar.a("scene");
                        int iIntValue8 = num26 != null ? num26.intValue() : 0;
                        Integer num27 = (Integer) mVar.a("highlightMode");
                        fVar.c(Integer.valueOf(McgNative.nativeEnableDyDOMOverlay(iIntValue8, num27 != null ? num27.intValue() : 0)));
                    }
                    break;
                case -387004356:
                    if (str6.equals("clearRendererScene")) {
                        fVar.c(Integer.valueOf(McgNative.nativeClearRendererScene()));
                    }
                    break;
                case -345938952:
                    if (str6.equals("loadOctree")) {
                        String str20 = (String) mVar.a("octreePath");
                        fVar.c(Integer.valueOf(McgNative.nativeLoadOctree(str20 != null ? str20 : "")));
                    }
                    break;
                case -343726992:
                    if (str6.equals("exportProjectCloud")) {
                        if (mainActivity.f4662p) {
                            final String str21 = (String) mVar.a("projectPath");
                            if (str21 == null) {
                                str21 = "";
                            }
                            final String str22 = (String) mVar.a("targetDir");
                            if (str22 == null) {
                                str22 = "";
                            }
                            Integer num28 = (Integer) mVar.a("format");
                            final int iIntValue9 = num28 != null ? num28.intValue() : 0;
                            Double d32 = (Double) mVar.a("downsampleCm");
                            final float fDoubleValue8 = (float) (d32 != null ? d32.doubleValue() : 0.0d);
                            Integer num29 = (Integer) mVar.a("bCompress");
                            final int iIntValue10 = num29 != null ? num29.intValue() : 1;
                            McgNative.nativeRegisterProjectExportCallback();
                            new Thread(new Runnable() { // from class: L2.u
                                @Override // java.lang.Runnable
                                public final void run() {
                                    MainActivity.Companion companion = MainActivity.f4623n0;
                                    mainActivity.runOnUiThread(new H(fVar, McgNative.nativeExportProjectCloud(str21, str22, iIntValue9, fDoubleValue8, iIntValue10), 0));
                                }
                            }).start();
                        } else {
                            fVar.c(-1);
                        }
                    }
                    break;
                case -339549482:
                    if (str6.equals("exportSurveyCrs")) {
                        String str23 = (String) mVar.a("projection");
                        double[] dArr2 = (double[]) mVar.a("values");
                        if (str23 == null || o.a0(str23) || dArr2 == null) {
                            fVar.b("invalid_crs_request", "Missing CRS request", null);
                        } else {
                            try {
                                fVar.c(McgNative.nativeExportSurveyCrs(str23, dArr2));
                            } catch (Exception e5) {
                                fVar.b("crs_export_failed", e5.getMessage(), null);
                                return;
                            }
                        }
                    }
                    break;
                case -335895483:
                    if (str6.equals("getPlaybackDuration")) {
                        fVar.c(Double.valueOf(McgNative.nativeGetPlaybackDuration()));
                    }
                    break;
                case -221855465:
                    if (str6.equals("debugLoadTree")) {
                        String str24 = (String) mVar.a("path");
                        fVar.c(Integer.valueOf(McgNative.nativeDebugLoadTree(str24 != null ? str24 : "")));
                    }
                    break;
                case -216791272:
                    if (str6.equals("closeCutaway")) {
                        McgNative.nativeCloseCutaway();
                        fVar.c(0);
                    }
                    break;
                case -214768121:
                    if (str6.equals("setMaxDisplayHeight")) {
                        Double d33 = (Double) mVar.a("value");
                        fVar.c(Integer.valueOf(McgNative.nativeSetMaxDisplayHeight((float) (d33 != null ? d33.doubleValue() : 0.0d))));
                    }
                    break;
                case -185132055:
                    if (str6.equals("getEdlRadius")) {
                        fVar.c(Double.valueOf(McgNative.nativeGetEdlRadius()));
                    }
                    break;
                case -164533947:
                    if (str6.equals("setRamOctreeMergeCount")) {
                        Integer num30 = (Integer) mVar.a("value");
                        McgNative.nativeSetRamOctreeMergeCount(num30 != null ? num30.intValue() : 0);
                        fVar.c(0);
                    }
                    break;
                case -132231475:
                    if (str6.equals("saveVideoMeasureFrame")) {
                        fVar.c(Integer.valueOf(McgNative.nativeSaveVideoMeasureFrame()));
                    }
                    break;
                case -111834991:
                    if (str6.equals("enterCadMode")) {
                        fVar.c(Integer.valueOf(McgNative.nativeEnterCadMode()));
                    }
                    break;
                case -106407700:
                    if (str6.equals("clearAllControlPoints")) {
                        fVar.c(Integer.valueOf(McgNative.nativeClearAllControlPoints()));
                    }
                    break;
                case -49021486:
                    if (str6.equals("getForestRingRadii")) {
                        float[] fArrNativeGetForestRingRadii = McgNative.nativeGetForestRingRadii();
                        if (fArrNativeGetForestRingRadii != null) {
                            fVar.c(p100x3.f.x(fArrNativeGetForestRingRadii));
                        } else {
                            fVar.c(null);
                        }
                    }
                    break;
                case -11046557:
                    if (str6.equals("stopLasSimulation")) {
                        McgNative.nativeStopLasSimulation();
                        fVar.c(0);
                    }
                    break;
                case -10459991:
                    if (str6.equals("getControlPoint")) {
                        Integer num31 = (Integer) mVar.a("id");
                        fVar.c(p100x3.f.w(McgNative.nativeGetControlPoint(num31 != null ? num31.intValue() : 0)));
                    }
                    break;
                case 133681:
                    if (str6.equals("pausePlayback")) {
                        fVar.c(Integer.valueOf(McgNative.nativePausePlayback()));
                    }
                    break;
                case 380736:
                    if (str6.equals("forwardTouchEvent")) {
                        mainActivity.o(mVar);
                        fVar.c(null);
                    }
                    break;
                case 4163032:
                    if (str6.equals("getEdlStrength")) {
                        fVar.c(Double.valueOf(McgNative.nativeGetEdlStrength()));
                    }
                    break;
                case 7868595:
                    if (str6.equals("seekPlayback")) {
                        Double d34 = (Double) mVar.a("progress");
                        fVar.c(Integer.valueOf(McgNative.nativeSeekPlayback((float) (d34 != null ? d34.doubleValue() : 0.0d))));
                    }
                    break;
                case 22219461:
                    if (str6.equals("isXRayEnabled")) {
                        fVar.c(Integer.valueOf(McgNative.nativeIsXRayEnabled()));
                    }
                    break;
                case 69455424:
                    if (str6.equals("setMeasureUnit")) {
                        Integer num32 = (Integer) mVar.a("unit");
                        fVar.c(Integer.valueOf(McgNative.nativeSetMeasureUnit(num32 != null ? num32.intValue() : 0)));
                    }
                    break;
                case 79744835:
                    if (str6.equals("startClipBoxEdit")) {
                        fVar.c(Integer.valueOf(McgNative.nativeStartClipBoxEdit()));
                    }
                    break;
                case 94601504:
                    if (str6.equals("addPanoMark")) {
                        Integer num33 = (Integer) mVar.a("id");
                        fVar.c(Integer.valueOf(McgNative.nativeAddPanoMark(num33 != null ? num33.intValue() : 0)));
                    }
                    break;
                case 105250597:
                    if (str6.equals("debugDumpTree")) {
                        String str25 = (String) mVar.a("path");
                        fVar.c(Integer.valueOf(McgNative.nativeDebugDumpTree(str25 != null ? str25 : "")));
                    }
                    break;
                case 133268154:
                    if (str6.equals("setXRayParams")) {
                        Double d35 = (Double) mVar.a("range");
                        float fDoubleValue9 = (float) (d35 != null ? d35.doubleValue() : 1.0d);
                        Double d36 = (Double) mVar.a("whitePoint");
                        float fDoubleValue10 = (float) (d36 != null ? d36.doubleValue() : 7.2d);
                        Double d37 = (Double) mVar.a("contrast");
                        float fDoubleValue11 = (float) (d37 != null ? d37.doubleValue() : 1.2d);
                        Double d38 = (Double) mVar.a("pointScale");
                        fVar.c(Integer.valueOf(McgNative.nativeSetXRayParams(fDoubleValue9, fDoubleValue10, fDoubleValue11, (float) (d38 != null ? d38.doubleValue() : 1.0d))));
                    }
                    break;
                case 189974720:
                    if (str6.equals("loadCalibrationFile")) {
                        String str26 = (String) mVar.a("path");
                        fVar.c(Integer.valueOf(mainActivity.f4662p ? McgNative.nativeLoadCalibrationFile(str26 != null ? str26 : "") : -1));
                    }
                    break;
                case 196984821:
                    if (str6.equals("setRtkInfo")) {
                        Double d39 = (Double) mVar.a("lon");
                        double dDoubleValue10 = d39 != null ? d39.doubleValue() : 0.0d;
                        Double d40 = (Double) mVar.a("lat");
                        double dDoubleValue11 = d40 != null ? d40.doubleValue() : 0.0d;
                        Double d41 = (Double) mVar.a("alt");
                        double dDoubleValue12 = d41 != null ? d41.doubleValue() : 0.0d;
                        if (mainActivity.f4662p) {
                            McgNative.nativeSetRtkInfo(dDoubleValue10, dDoubleValue11, dDoubleValue12);
                        }
                        fVar.c(0);
                    }
                    break;
                case 253996480:
                    if (str6.equals("clearCropPoints")) {
                        fVar.c(Integer.valueOf(McgNative.nativeClearCropPoints()));
                    }
                    break;
                case 266638348:
                    if (str6.equals("resetClipBox")) {
                        fVar.c(Integer.valueOf(McgNative.nativeResetClipBox()));
                    }
                    break;
                case 278917170:
                    if (str6.equals("getDyDOMOverlayOpacity")) {
                        fVar.c(Double.valueOf(McgNative.nativeGetDyDOMOverlayOpacity()));
                    }
                    break;
                case 296442652:
                    if (str6.equals("isForestAnnotationActive")) {
                        fVar.c(Integer.valueOf(McgNative.nativeIsForestAnnotationActive()));
                    }
                    break;
                case 336621272:
                    if (str6.equals("loadLAS")) {
                        String str27 = (String) mVar.a("lasPath");
                        if (str27 == null) {
                            str27 = "";
                        }
                        String str28 = (String) mVar.a("octreePath");
                        fVar.c(Integer.valueOf(McgNative.nativeLoadLAS(str27, str28 != null ? str28 : "")));
                    }
                    break;
                case 342977916:
                    if (str6.equals("locateForestMark")) {
                        Integer num34 = (Integer) mVar.a("id");
                        fVar.c(Integer.valueOf(McgNative.nativeLocateForestMark(num34 != null ? num34.intValue() : 0)));
                    }
                    break;
                case 359067724:
                    if (str6.equals("addVideoMeasurePoint")) {
                        String str29 = (String) mVar.a("name");
                        String str30 = str29 == null ? "" : str29;
                        double dN = n(mVar, "u");
                        double dN2 = n(mVar, "v");
                        double dN3 = n(mVar, "x");
                        double dN4 = n(mVar, "y");
                        double dN5 = n(mVar, "z");
                        double dN6 = n(mVar, "north");
                        double dN7 = n(mVar, "east");
                        double dN8 = n(mVar, "height");
                        String str31 = (String) mVar.a("crs");
                        fVar.c(Integer.valueOf(McgNative.nativeAddVideoMeasurePoint(str30, dN, dN2, dN3, dN4, dN5, dN6, dN7, dN8, str31 == null ? "" : str31)));
                    }
                    break;
                case 386685295:
                    if (str6.equals("getPlaybackSmoothWindow")) {
                        fVar.c(Integer.valueOf(McgNative.nativeGetPlaybackSmoothWindow()));
                    }
                    break;
                case 399915320:
                    if (str6.equals("getVideoMeasureFrameThumbnail")) {
                        String str32 = (String) mVar.a("frameName");
                        Object objNativeGetVideoMeasureFrameThumbnail = McgNative.nativeGetVideoMeasureFrameThumbnail(str32 != null ? str32 : "");
                        if (objNativeGetVideoMeasureFrameThumbnail != null) {
                            fVar.c(objNativeGetVideoMeasureFrameThumbnail);
                        } else {
                            fVar.c(null);
                        }
                    }
                    break;
                case 415430058:
                    if (str6.equals("setPlaybackSpeed")) {
                        Double d42 = (Double) mVar.a("speed");
                        fVar.c(Integer.valueOf(McgNative.nativeSetPlaybackSpeed((float) (d42 != null ? d42.doubleValue() : 1.0d))));
                    }
                    break;
                case 424911461:
                    if (str6.equals("getForestCloudZRange")) {
                        float[] fArrNativeGetForestCloudZRange = McgNative.nativeGetForestCloudZRange();
                        if (fArrNativeGetForestCloudZRange != null) {
                            fVar.c(p100x3.f.x(fArrNativeGetForestCloudZRange));
                        } else {
                            fVar.c(null);
                        }
                    }
                    break;
                case 439203188:
                    if (str6.equals("addControlPoint")) {
                        fVar.c(Integer.valueOf(McgNative.nativeAddControlPoint()));
                    }
                    break;
                case 466822481:
                    if (str6.equals("setPanoMarkVisible")) {
                        Integer num35 = (Integer) mVar.a("value");
                        McgNative.nativeSetPanoMarkVisible(num35 != null ? num35.intValue() : 1);
                        fVar.c(0);
                    }
                    break;
                case 510761420:
                    if (str6.equals("registerPanoMarkCallbacks")) {
                        McgNative.nativeRegisterPanoMarkCallbacks();
                        fVar.c(0);
                    }
                    break;
                case 510871407:
                    if (str6.equals("isVideoMeshOverlayEnabled")) {
                        fVar.c(Integer.valueOf(McgNative.nativeIsVideoMeshOverlayEnabled()));
                    }
                    break;
                case 528890938:
                    if (str6.equals("startCadConversion")) {
                        fVar.c(Integer.valueOf(McgNative.nativeStartCadConversion()));
                    }
                    break;
                case 530405532:
                    if (str6.equals("disconnect")) {
                        if (mainActivity.f4662p) {
                            final int i5 = 0;
                            new Thread(new Runnable(mainActivity) { // from class: L2.t

                                /* JADX INFO: renamed from: l, reason: collision with root package name */
                                public final /* synthetic */ MainActivity f1169l;

                                {
                                    this.f1169l = mainActivity;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i6 = i5;
                                    M2.f fVar2 = fVar;
                                    MainActivity mainActivity2 = this.f1169l;
                                    switch (i6) {
                                        case 0:
                                            MainActivity.Companion companion = MainActivity.f4623n0;
                                            McgNative.nativeDisconnectDevice();
                                            mainActivity2.runOnUiThread(new K(fVar2, 1));
                                            break;
                                        default:
                                            MainActivity.Companion companion2 = MainActivity.f4623n0;
                                            mainActivity2.f4639Q.post(new H(fVar2, McgNative.nativeCloseProject(), 3));
                                            break;
                                    }
                                }
                            }).start();
                        } else {
                            fVar.c(0);
                        }
                    }
                    break;
                case 599209215:
                    if (str6.equals("isConnected")) {
                        fVar.c(Integer.valueOf(mainActivity.f4662p ? McgNative.nativeIsDeviceConnected() : 0));
                    }
                    break;
                case 612937998:
                    if (str6.equals("setFollowEnabled")) {
                        Integer num36 = (Integer) mVar.a("enabled");
                        fVar.c(Integer.valueOf(McgNative.nativeSetFollowEnabled(num36 != null ? num36.intValue() : 0)));
                    }
                    break;
                case 626051878:
                    if (str6.equals("setCadSliceThickness")) {
                        Double d43 = (Double) mVar.a("meters");
                        fVar.c(Integer.valueOf(McgNative.nativeSetCadSliceThickness((float) (d43 != null ? d43.doubleValue() : 0.1d))));
                    }
                    break;
                case 635383120:
                    if (str6.equals("clearPanoPickPoint")) {
                        fVar.c(Integer.valueOf(McgNative.nativeClearPanoPickPoint()));
                    }
                    break;
                case 636061032:
                    if (str6.equals("resumePlayback")) {
                        fVar.c(Integer.valueOf(McgNative.nativeResumePlayback()));
                    }
                    break;
                case 655038686:
                    if (str6.equals("getPlaybackProgress")) {
                        fVar.c(Double.valueOf(McgNative.nativeGetPlaybackProgress()));
                    }
                    break;
                case 657157396:
                    if (str6.equals("isDyDOMOverlayEnabled")) {
                        fVar.c(Integer.valueOf(McgNative.nativeIsDyDOMOverlayEnabled()));
                    }
                    break;
                case 658620898:
                    if (str6.equals("setElevationRange")) {
                        Double d44 = (Double) mVar.a("minZ");
                        float fDoubleValue12 = (float) (d44 != null ? d44.doubleValue() : 0.0d);
                        Double d45 = (Double) mVar.a("maxZ");
                        fVar.c(Integer.valueOf(McgNative.nativeSetElevationRange(fDoubleValue12, (float) (d45 != null ? d45.doubleValue() : 100.0d))));
                    }
                    break;
                case 667692341:
                    if (str6.equals("isControlPointVisible")) {
                        fVar.c(Integer.valueOf(McgNative.nativeIsControlPointVisible()));
                    }
                    break;
                case 671923145:
                    if (str6.equals("getFpvPitchAngle")) {
                        fVar.c(Double.valueOf(McgNative.nativeGetFpvPitchAngle()));
                    }
                    break;
                case 681907524:
                    if (str6.equals("panoLookAt")) {
                        Double d46 = (Double) mVar.a("x");
                        float fDoubleValue13 = (float) (d46 != null ? d46.doubleValue() : 0.0d);
                        Double d47 = (Double) mVar.a("y");
                        fVar.c(Integer.valueOf(McgNative.nativePanoLookAt(fDoubleValue13, (float) (d47 != null ? d47.doubleValue() : 0.0d))));
                    }
                    break;
                case 690080860:
                    if (str6.equals("undoCropPoint")) {
                        fVar.c(Integer.valueOf(McgNative.nativeUndoCropPoint()));
                    }
                    break;
                case 705896509:
                    if (str6.equals("stopPlayback")) {
                        fVar.c(Integer.valueOf(McgNative.nativeStopPlayback()));
                    }
                    break;
                case 730352710:
                    if (str6.equals("setForestMarkVisible")) {
                        Integer num37 = (Integer) mVar.a("value");
                        McgNative.nativeSetForestMarkVisible(num37 != null ? num37.intValue() : 1);
                        fVar.c(0);
                    }
                    break;
                case 774698648:
                    if (str6.equals("resetOdometry")) {
                        if (mainActivity.f4662p) {
                            McgNative.nativeResetOdometry();
                        }
                        fVar.c(0);
                    }
                    break;
                case 794831753:
                    if (str6.equals("isPanoMarkVisible")) {
                        fVar.c(Integer.valueOf(McgNative.nativeIsPanoMarkVisible()));
                    }
                    break;
                case 795973749:
                    if (str6.equals("clearAllForestMarks")) {
                        fVar.c(Integer.valueOf(McgNative.nativeClearAllForestMarks()));
                    }
                    break;
                case 797247395:
                    if (str6.equals("stopClipBoxEdit")) {
                        fVar.c(Integer.valueOf(McgNative.nativeStopClipBoxEdit()));
                    }
                    break;
                case 803533544:
                    if (str6.equals("getStatus")) {
                        if (!mainActivity.f4662p) {
                            fVar.c("");
                        } else {
                            try {
                                fVar.c(McgNative.nativeGetStatus());
                            } catch (Exception unused3) {
                                fVar.c("");
                                return;
                            }
                        }
                    }
                    break;
                case 823773343:
                    if (str6.equals("getBackgroundColor")) {
                        float[] fArr = new float[4];
                        McgNative.nativeGetBackgroundColor(fArr);
                        ArrayList arrayList2 = new ArrayList(4);
                        for (int i6 = 0; i6 < 4; i6++) {
                            arrayList2.add(Double.valueOf(fArr[i6]));
                        }
                        fVar.c(arrayList2);
                    }
                    break;
                case 849163763:
                    if (str6.equals("setMaxPointBudget")) {
                        Number number2 = (Number) mVar.a("value");
                        if (number2 == null) {
                            number2 = 0;
                        }
                        McgNative.nativeSetMaxPointBudget(number2.longValue());
                        fVar.c(0);
                    }
                    break;
                case 871012166:
                    if (str6.equals("setForestRingRadii")) {
                        Double d48 = (Double) mVar.a("r0");
                        float fDoubleValue14 = (float) (d48 != null ? d48.doubleValue() : 10.0d);
                        Double d49 = (Double) mVar.a("r1");
                        float fDoubleValue15 = (float) (d49 != null ? d49.doubleValue() : 20.0d);
                        Double d50 = (Double) mVar.a("r2");
                        McgNative.nativeSetForestRingRadii(fDoubleValue14, fDoubleValue15, (float) (d50 != null ? d50.doubleValue() : 25.0d));
                        fVar.c(0);
                    }
                    break;
                case 885640796:
                    if (str6.equals("getSseThreshold")) {
                        fVar.c(Double.valueOf(McgNative.nativeGetSseThreshold()));
                    }
                    break;
                case 896134223:
                    if (str6.equals("getRenderMode")) {
                        fVar.c(Integer.valueOf(McgNative.nativeGetRenderMode()));
                    }
                    break;
                case 914507345:
                    if (str6.equals("clearMeasure")) {
                        fVar.c(Integer.valueOf(McgNative.nativeClearMeasure()));
                    }
                    break;
                case 951351530:
                    if (str6.equals("connect")) {
                        if (mainActivity.f4662p) {
                            final String str33 = (String) mVar.a("deviceType");
                            if (str33 == null) {
                                str33 = "unknown";
                            }
                            final String str34 = (String) mVar.a("host");
                            if (str34 == null) {
                                str34 = "";
                            }
                            Integer num38 = (Integer) mVar.a("pcPort");
                            final int iIntValue11 = num38 != null ? num38.intValue() : 8000;
                            Integer num39 = (Integer) mVar.a("posePort");
                            final int iIntValue12 = num39 != null ? num39.intValue() : 9000;
                            Integer num40 = (Integer) mVar.a("controlPort");
                            final int iIntValue13 = num40 != null ? num40.intValue() : 0;
                            Integer num41 = (Integer) mVar.a("protocol");
                            final int iIntValue14 = num41 != null ? num41.intValue() : 0;
                            new Thread(new Runnable() { // from class: L2.s
                                @Override // java.lang.Runnable
                                public final void run() {
                                    MainActivity.Companion companion = MainActivity.f4623n0;
                                    mainActivity.runOnUiThread(new H(fVar, McgNative.nativeConnectDeviceTyped(str33, str34, iIntValue11, iIntValue12, iIntValue13, iIntValue14), 2));
                                }
                            }).start();
                        } else {
                            fVar.c(-1);
                        }
                    }
                    break;
                case 965619547:
                    if (str6.equals("setForestRulerVisible")) {
                        Integer num42 = (Integer) mVar.a("value");
                        McgNative.nativeSetForestRulerVisible(num42 != null ? num42.intValue() : 0);
                        fVar.c(0);
                    }
                    break;
                case 968352023:
                    if (str6.equals("isForestMarkMode")) {
                        fVar.c(Integer.valueOf(McgNative.nativeIsForestMarkMode()));
                    }
                    break;
                case 977509121:
                    if (str6.equals("setForestSliceThickness")) {
                        Double d51 = (Double) mVar.a("value");
                        McgNative.nativeSetForestSliceThickness((float) (d51 != null ? d51.doubleValue() : 0.0d));
                        fVar.c(0);
                    }
                    break;
                case 981406351:
                    if (str6.equals("setForestZoomVelocity")) {
                        Double d52 = (Double) mVar.a("value");
                        McgNative.nativeSetForestZoomVelocity((float) (d52 != null ? d52.doubleValue() : 1.0d));
                        fVar.c(0);
                    }
                    break;
                case 988073185:
                    if (str6.equals("isTrajectoryVisible")) {
                        fVar.c(Integer.valueOf(McgNative.nativeIsTrajectoryVisible()));
                    }
                    break;
                case 992869860:
                    if (str6.equals("exitVideoMeasureMode")) {
                        fVar.c(Integer.valueOf(McgNative.nativeExitVideoMeasureMode()));
                    }
                    break;
                case 996112599:
                    if (str6.equals("removeControlPoint")) {
                        Integer num43 = (Integer) mVar.a("id");
                        fVar.c(Integer.valueOf(McgNative.nativeRemoveControlPoint(num43 != null ? num43.intValue() : 0)));
                    }
                    break;
                case 1011698853:
                    if (str6.equals("setVoxelSize")) {
                        Double d53 = (Double) mVar.a("value");
                        McgNative.nativeSetVoxelSize((float) (d53 != null ? d53.doubleValue() : 0.0d));
                        fVar.c(0);
                    }
                    break;
                case 1012518169:
                    if (str6.equals("undoLastPanoMark")) {
                        fVar.c(Integer.valueOf(McgNative.nativeUndoLastPanoMark()));
                    }
                    break;
                case 1038144997:
                    if (str6.equals("isForestGridVisible")) {
                        fVar.c(Integer.valueOf(McgNative.nativeIsForestGridVisible()));
                    }
                    break;
                case 1046549718:
                    if (str6.equals("setEdlEnabled")) {
                        Integer num44 = (Integer) mVar.a("enabled");
                        fVar.c(Integer.valueOf(McgNative.nativeSetEdlEnabled(num44 != null ? num44.intValue() : 0)));
                    }
                    break;
                case 1068977843:
                    if (str6.equals("panoPick")) {
                        Double d54 = (Double) mVar.a("x");
                        float fDoubleValue16 = (float) (d54 != null ? d54.doubleValue() : 0.0d);
                        Double d55 = (Double) mVar.a("y");
                        fVar.c(Integer.valueOf(McgNative.nativePanoPick(fDoubleValue16, (float) (d55 != null ? d55.doubleValue() : 0.0d))));
                    }
                    break;
                case 1222469339:
                    obj2 = "removePhysicalRtkMark";
                    if (str6.equals(obj2)) {
                        obj = "getPhysicalRtkMarks";
                        str = (String) mVar.a("projectPath");
                        strNativeGetProjectPath = McgNative.nativeGetProjectPath();
                        if (str != null) {
                            File absoluteFile3 = new File(str).getAbsoluteFile();
                            i.d(absoluteFile3, "getAbsoluteFile(...)");
                            path = l.R(absoluteFile3).getPath();
                            absoluteFile = new File(strNativeGetProjectPath).getAbsoluteFile();
                            i.d(absoluteFile, "getAbsoluteFile(...)");
                            if (i.a(path, l.R(absoluteFile).getPath())) {
                                str2 = mVar.f5976a;
                                if (i.a(str2, obj)) {
                                    fVar.c(McgNative.nativeReadRtkMark(0));
                                } else if (i.a(str2, obj2)) {
                                    num = (Integer) mVar.a("id");
                                    if (num != null) {
                                        iIntValue = num.intValue();
                                    } else {
                                        iIntValue = 0;
                                    }
                                    fVar.c(Integer.valueOf(McgNative.nativeRemoveRtkMark(iIntValue)));
                                } else {
                                    Integer num110 = (Integer) mVar.a("id");
                                    if (num110 != null) {
                                    }
                                    str3 = (String) mVar.a("name");
                                    if (str3 == null) {
                                        str4 = "";
                                    } else {
                                        str4 = str3;
                                    }
                                    d = (Double) mVar.a("x");
                                    if (d != null) {
                                        dDoubleValue = d.doubleValue();
                                    } else {
                                        dDoubleValue = Double.NaN;
                                    }
                                    d5 = (Double) mVar.a("y");
                                    if (d5 != null) {
                                        dDoubleValue2 = d5.doubleValue();
                                    } else {
                                        dDoubleValue2 = Double.NaN;
                                    }
                                    Double d210 = (Double) mVar.a("z");
                                    double dDoubleValue13 = d210 != null ? d210.doubleValue() : Double.NaN;
                                    str5 = (String) mVar.a("json");
                                    if (str5 == null) {
                                        str5 = "{}";
                                    }
                                    fVar.c(Integer.valueOf(McgNative.nativeWriteRtkMark(iIntValue4, str4, dDoubleValue, dDoubleValue2, dDoubleValue13, str5)));
                                }
                            }
                        }
                        fVar.b("RTK_PROJECT", "RTK project changed", null);
                    }
                    break;
                case 1227410085:
                    if (str6.equals("locateControlPoint")) {
                        Integer num45 = (Integer) mVar.a("id");
                        fVar.c(Integer.valueOf(McgNative.nativeLocateControlPoint(num45 != null ? num45.intValue() : 0)));
                    }
                    break;
                case 1234865743:
                    if (str6.equals("setForestMarkMode")) {
                        Integer num46 = (Integer) mVar.a("value");
                        McgNative.nativeSetForestMarkMode(num46 != null ? num46.intValue() : 0);
                        fVar.c(0);
                    }
                    break;
                case 1257939673:
                    if (str6.equals("setVideoMeshOverlayColor")) {
                        Double d56 = (Double) mVar.a("r");
                        float fDoubleValue17 = (float) (d56 != null ? d56.doubleValue() : 1.0d);
                        Double d57 = (Double) mVar.a("g");
                        float fDoubleValue18 = (float) (d57 != null ? d57.doubleValue() : 1.0d);
                        Double d58 = (Double) mVar.a("b");
                        float fDoubleValue19 = (float) (d58 != null ? d58.doubleValue() : 1.0d);
                        Double d59 = (Double) mVar.a("a");
                        McgNative.nativeSetVideoMeshOverlayColor(fDoubleValue17, fDoubleValue18, fDoubleValue19, (float) (d59 != null ? d59.doubleValue() : 0.85d));
                        fVar.c(null);
                    }
                    break;
                case 1260192509:
                    if (str6.equals("setControlPointVisible")) {
                        Integer num47 = (Integer) mVar.a("visible");
                        McgNative.nativeSetControlPointVisible(num47 != null ? num47.intValue() : 1);
                        fVar.c(0);
                    }
                    break;
                case 1271377075:
                    if (str6.equals("setVideoMeshOverlayRange")) {
                        Double d60 = (Double) mVar.a("maxDist");
                        McgNative.nativeSetVideoMeshOverlayRange((float) (d60 != null ? d60.doubleValue() : 10.0d));
                        fVar.c(null);
                    }
                    break;
                case 1273275691:
                    if (str6.equals("getCropState")) {
                        fVar.c(Integer.valueOf(McgNative.nativeGetCropState()));
                    }
                    break;
                case 1275355606:
                    if (str6.equals("undoMeasurePoint")) {
                        fVar.c(Integer.valueOf(McgNative.nativeUndoMeasurePoint()));
                    }
                    break;
                case 1328959739:
                    if (str6.equals("getMaxDisplayHeight")) {
                        fVar.c(Double.valueOf(McgNative.nativeGetMaxDisplayHeight()));
                    }
                    break;
                case 1347549805:
                    if (str6.equals("getPlaybackPoseCount")) {
                        fVar.c(Integer.valueOf(McgNative.nativeGetPlaybackPoseCount()));
                    }
                    break;
                case 1351672938:
                    if (str6.equals("exitForestAnnotation")) {
                        fVar.c(Integer.valueOf(McgNative.nativeExitForestAnnotation()));
                    }
                    break;
                case 1362241082:
                    if (str6.equals("clearPreviewCloud")) {
                        fVar.c(Integer.valueOf(McgNative.nativeClearPreviewCloud()));
                    }
                    break;
                case 1363860573:
                    if (str6.equals("setEdlRadius")) {
                        Double d61 = (Double) mVar.a("radius");
                        fVar.c(Integer.valueOf(McgNative.nativeSetEdlRadius((float) (d61 != null ? d61.doubleValue() : 3.0d))));
                    }
                    break;
                case 1366921746:
                    if (str6.equals("getClipBoxEditMode")) {
                        fVar.c(Integer.valueOf(McgNative.nativeGetClipBoxEditMode()));
                    }
                    break;
                case 1387622940:
                    if (str6.equals("setAlpha")) {
                        Double d62 = (Double) mVar.a(ViewHierarchyNode.JsonKeys.ALPHA);
                        fVar.c(Integer.valueOf(McgNative.nativeSetAlpha((float) (d62 != null ? d62.doubleValue() : 1.0d))));
                    }
                    break;
                case 1395620738:
                    if (str6.equals("isConnecting")) {
                        fVar.c(Integer.valueOf(mainActivity.f4662p ? McgNative.nativeIsDeviceConnecting() : 0));
                    }
                    break;
                case 1398615720:
                    if (str6.equals("setVideoMeshOverlayLineWidth")) {
                        Double d63 = (Double) mVar.a("lineWidth");
                        McgNative.nativeSetVideoMeshOverlayLineWidth((float) (d63 != null ? d63.doubleValue() : 1.0d));
                        fVar.c(null);
                    }
                    break;
                case 1431707940:
                    if (str6.equals("setFpvBackOffset")) {
                        Double d64 = (Double) mVar.a("offset");
                        fVar.c(Integer.valueOf(McgNative.nativeSetFpvBackOffset((float) (d64 != null ? d64.doubleValue() : 0.0d))));
                    }
                    break;
                case 1435624774:
                    if (str6.equals("isFollowEnabled")) {
                        fVar.c(Integer.valueOf(McgNative.nativeIsFollowEnabled()));
                    }
                    break;
                case 1488755470:
                    if (str6.equals("getDownsampleResolution")) {
                        fVar.c(Double.valueOf(McgNative.nativeGetDownsampleResolution()));
                    }
                    break;
                case 1509334632:
                    if (str6.equals("renameForestMark")) {
                        Integer num48 = (Integer) mVar.a("id");
                        fVar.c(Integer.valueOf(McgNative.nativeRenameForestMark(num48 != null ? num48.intValue() : 0, (String) mVar.a("name"))));
                    }
                    break;
                case 1544300663:
                    if (str6.equals("saveCroppedProject")) {
                        String str35 = (String) mVar.a("savePath");
                        fVar.c(Integer.valueOf(McgNative.nativeSaveCroppedProject(str35 != null ? str35 : "")));
                    }
                    break;
                case 1552747010:
                    if (str6.equals("setForestViewRotation")) {
                        Double d65 = (Double) mVar.a("value");
                        McgNative.nativeSetForestViewRotation((float) (d65 != null ? d65.doubleValue() : 0.0d));
                        fVar.c(0);
                    }
                    break;
                case 1554895611:
                    if (str6.equals("getPointSize")) {
                        fVar.c(Double.valueOf(McgNative.nativeGetPointSize()));
                    }
                    break;
                case 1592045478:
                    if (str6.equals("setDyDOMOverlayOpacity")) {
                        Double d66 = (Double) mVar.a("opacity");
                        McgNative.nativeSetDyDOMOverlayOpacity((float) (d66 != null ? d66.doubleValue() : 1.0d));
                        fVar.c(0);
                    }
                    break;
                case 1618637065:
                    if (str6.equals("dumpDebugData")) {
                        String str36 = (String) mVar.a("path");
                        String str37 = str36 != null ? str36 : "";
                        if (str37.length() > 0) {
                            McgNative.nativeDumpDebugData(str37);
                            fVar.c(0);
                        } else {
                            fVar.b("INVALID_PATH", "Dump path is empty", null);
                        }
                    }
                    break;
                case 1639243299:
                    if (str6.equals("isForestRulerVisible")) {
                        fVar.c(Integer.valueOf(McgNative.nativeIsForestRulerVisible()));
                    }
                    break;
                case 1670265435:
                    if (str6.equals("setRenderMode")) {
                        Integer num49 = (Integer) mVar.a("mode");
                        int iIntValue15 = num49 != null ? num49.intValue() : 0;
                        Double d67 = (Double) mVar.a("r");
                        float fDoubleValue20 = (float) (d67 != null ? d67.doubleValue() : 0.0d);
                        Double d68 = (Double) mVar.a("g");
                        float fDoubleValue21 = (float) (d68 != null ? d68.doubleValue() : 0.0d);
                        Double d69 = (Double) mVar.a("b");
                        fVar.c(Integer.valueOf(McgNative.nativeSetRenderMode(iIntValue15, fDoubleValue20, fDoubleValue21, (float) (d69 != null ? d69.doubleValue() : 0.0d))));
                    }
                    break;
                case 1676178952:
                    if (str6.equals("getVideoMeasureProjection")) {
                        Integer num50 = (Integer) mVar.a("enableMask");
                        fVar.c(McgNative.nativeGetVideoMeasureProjection(num50 != null ? num50.intValue() : 0));
                    }
                    break;
                case 1684787704:
                    if (str6.equals("setBuildTakeRatio")) {
                        Double d70 = (Double) mVar.a("value");
                        McgNative.nativeSetBuildTakeRatio(d70 != null ? d70.doubleValue() : 0.0d);
                        fVar.c(0);
                    }
                    break;
                case 1735651728:
                    if (str6.equals("setVideoMeshOverlayHalfFov")) {
                        Double d71 = (Double) mVar.a("halfFovDeg");
                        McgNative.nativeSetVideoMeshOverlayHalfFov((float) (d71 != null ? d71.doubleValue() : 60.0d));
                        fVar.c(null);
                    }
                    break;
                case 1743806995:
                    if (str6.equals("setBackgroundColor")) {
                        Double d72 = (Double) mVar.a("r");
                        float fDoubleValue22 = (float) (d72 != null ? d72.doubleValue() : 0.0d);
                        Double d73 = (Double) mVar.a("g");
                        float fDoubleValue23 = (float) (d73 != null ? d73.doubleValue() : 0.0d);
                        Double d74 = (Double) mVar.a("b");
                        float fDoubleValue24 = (float) (d74 != null ? d74.doubleValue() : 0.0d);
                        Double d75 = (Double) mVar.a("a");
                        fVar.c(Integer.valueOf(McgNative.nativeSetBackgroundColor(fDoubleValue22, fDoubleValue23, fDoubleValue24, (float) (d75 != null ? d75.doubleValue() : 1.0d))));
                    }
                    break;
                case 1755169214:
                    if (str6.equals("isPanoMarkAlwaysOnTop")) {
                        fVar.c(Integer.valueOf(McgNative.nativeIsPanoMarkAlwaysOnTop()));
                    }
                    break;
                case 1759218102:
                    if (str6.equals("isHoleRendererReady")) {
                        fVar.c(Boolean.valueOf(mainActivity.p(mVar)));
                    }
                    break;
                case 1760938112:
                    if (str6.equals("getEngineVersion")) {
                        fVar.c(McgNative.nativeGetEngineVersion());
                    }
                    break;
                case 1780241604:
                    if (str6.equals("setPanoDeviceType")) {
                        Integer num51 = (Integer) mVar.a("type");
                        int iIntValue16 = num51 != null ? num51.intValue() : 0;
                        if (mainActivity.f4662p) {
                            McgNative.nativeSetPanoDeviceType(iIntValue16);
                        }
                        fVar.c(0);
                    }
                    break;
                case 1789316583:
                    if (str6.equals("getMaxPointBudget")) {
                        fVar.c(Long.valueOf(McgNative.nativeGetMaxPointBudget()));
                    }
                    break;
                case 1796393320:
                    if (str6.equals("setSseThreshold")) {
                        Double d76 = (Double) mVar.a("value");
                        McgNative.nativeSetSseThreshold(d76 != null ? d76.doubleValue() : 0.0d);
                        fVar.c(0);
                    }
                    break;
                case 1801115558:
                    if (str6.equals("setMaxPreviewBuffer")) {
                        Number number3 = (Number) mVar.a("value");
                        if (number3 == null) {
                            number3 = 0;
                        }
                        McgNative.nativeSetMaxPreviewBuffer(number3.longValue());
                        fVar.c(0);
                    }
                    break;
                case 1844615070:
                    if (str6.equals("enterVideoMeasureMode")) {
                        fVar.c(Integer.valueOf(McgNative.nativeEnterVideoMeasureMode()));
                    }
                    break;
                case 1937206909:
                    if (str6.equals("createProject")) {
                        String str38 = (String) mVar.a("parentDir");
                        if (str38 == null) {
                            str38 = "";
                        }
                        String str39 = (String) mVar.a("projectName");
                        fVar.c(Integer.valueOf(McgNative.nativeCreateProject(str38, str39 != null ? str39 : "")));
                    }
                    break;
                case 1948735400:
                    if (str6.equals("getAlpha")) {
                        fVar.c(Double.valueOf(McgNative.nativeGetAlpha()));
                    }
                    break;
                case 1958727939:
                    if (str6.equals("startLasSimulation")) {
                        String str40 = (String) mVar.a("lasPath");
                        fVar.c(Integer.valueOf(McgNative.nativeStartLasSimulation(str40 != null ? str40 : "")));
                    }
                    break;
                case 1959187145:
                    if (str6.equals("removeVideoMeasurePoint")) {
                        Integer num52 = (Integer) mVar.a("id");
                        fVar.c(Integer.valueOf(McgNative.nativeRemoveVideoMeasurePoint(num52 != null ? num52.intValue() : 0)));
                    }
                    break;
                case 1977959204:
                    if (str6.equals("videoMeasurePick")) {
                        Number number4 = (Number) mVar.a("u");
                        double dDoubleValue14 = number4 != null ? number4.doubleValue() : Double.NaN;
                        Number number5 = (Number) mVar.a("v");
                        double dDoubleValue15 = number5 != null ? number5.doubleValue() : Double.NaN;
                        Integer num53 = (Integer) mVar.a("searchRadius");
                        fVar.c(p100x3.f.w(McgNative.nativeVideoMeasurePick(dDoubleValue14, dDoubleValue15, num53 != null ? num53.intValue() : 20)));
                    }
                    break;
                case 1980344664:
                    if (str6.equals("enableClipBox")) {
                        fVar.c(Integer.valueOf(McgNative.nativeEnableClipBox()));
                    }
                    break;
                case 2006285469:
                    if (str6.equals("startPlayback")) {
                        fVar.c(Integer.valueOf(McgNative.nativeStartPlayback()));
                    }
                    break;
                case 2023853204:
                    if (str6.equals("resetView")) {
                        McgNative.nativeResetView();
                        fVar.c(0);
                    }
                    break;
                case 2057793115:
                    if (str6.equals("enableMeasure")) {
                        Integer num54 = (Integer) mVar.a("type");
                        int iNativeEnableMeasure = McgNative.nativeEnableMeasure(num54 != null ? num54.intValue() : 0);
                        d0 d0Var3 = McgNative.f4681o;
                        if (d0Var3 != null) {
                            d0Var3.setMagnifierEnabled(true);
                        }
                        fVar.c(Integer.valueOf(iNativeEnableMeasure));
                    }
                    break;
                case 2058587665:
                    if (str6.equals("setVideoMeshOverlayFillAlpha")) {
                        Double d77 = (Double) mVar.a("fillAlpha");
                        McgNative.nativeSetVideoMeshOverlayFillAlpha((float) (d77 != null ? d77.doubleValue() : 0.0d));
                        fVar.c(null);
                    }
                    break;
                case 2075458111:
                    if (str6.equals("getVideoMeshOverlayRange")) {
                        fVar.c(Double.valueOf(McgNative.nativeGetVideoMeshOverlayRange()));
                    }
                    break;
                case 2092093925:
                    if (str6.equals("isCadModeActive")) {
                        fVar.c(Integer.valueOf(McgNative.nativeIsCadModeActive()));
                    }
                    break;
                case 2098513171:
                    if (str6.equals("getPanoMarkList")) {
                        fVar.c(McgNative.nativeGetPanoMarkList());
                    }
                    break;
                case 2098721910:
                    if (str6.equals("getPanoMarkSize")) {
                        fVar.c(Double.valueOf(McgNative.nativeGetPanoMarkSize()));
                    }
                    break;
            }
            return;
        }
        fVar.a();
    }

    public static final double n(m mVar, String str) {
        Number number = (Number) mVar.a(str);
        if (number != null) {
            return number.doubleValue();
        }
        return Double.NaN;
    }

    @Keep
    public static final void onBenchmarkEventFromNative(int i4, int i5, long j4, float f3, long j5, String str) {
        f4623n0.onBenchmarkEventFromNative(i4, i5, j4, f3, j5, str);
    }

    @Keep
    public static final void onCadProgressFromNative(int i4, String str) {
        f4623n0.onCadProgressFromNative(i4, str);
    }

    @Keep
    public static final void onConnectStateFromNative(int i4, int i5, String str) {
        f4623n0.onConnectStateFromNative(i4, i5, str);
    }

    @Keep
    public static final void onCropProgressFromNative(int i4, int i5, String str) {
        f4623n0.onCropProgressFromNative(i4, i5, str);
    }

    @Keep
    public static final void onForestMarkEventFromNative(int i4, String str) {
        f4623n0.onForestMarkEventFromNative(i4, str);
    }

    @Keep
    public static final void onForestMarkPickFromNative(double d, double d5, double d6) {
        f4623n0.onForestMarkPickFromNative(d, d5, d6);
    }

    @Keep
    public static final void onPanoMarkEventFromNative(int i4, String str) {
        f4623n0.onPanoMarkEventFromNative(i4, str);
    }

    @Keep
    public static final void onPanoMarkPickFromNative(int i4) {
        f4623n0.onPanoMarkPickFromNative(i4);
    }

    @Keep
    public static final void onPanoPickResultFromNative(int i4, double d, double d5, double d6) {
        f4623n0.onPanoPickResultFromNative(i4, d, d5, d6);
    }

    @Keep
    public static final void onPanoPickStateFromNative(int i4, int i5) {
        f4623n0.onPanoPickStateFromNative(i4, i5);
    }

    @Keep
    public static final void onPanoSubMarkPickFromNative(int i4, int i5) {
        f4623n0.onPanoSubMarkPickFromNative(i4, i5);
    }

    @Keep
    public static final void onPlaybackEventFromNative(int i4, float f3, String str) {
        f4623n0.onPlaybackEventFromNative(i4, f3, str);
    }

    @Keep
    public static final void onProjectExportProgressFromNative(int i4, String str) {
        f4623n0.onProjectExportProgressFromNative(i4, str);
    }

    @Keep
    public static final void onProjectProgressFromNative(int i4) {
        f4623n0.onProjectProgressFromNative(i4);
    }

    @Keep
    public static final void onVideoMeasureModeEventFromNative(int i4, int i5, int i6, String str) {
        f4623n0.onVideoMeasureModeEventFromNative(i4, i5, i6, str);
    }

    public final synchronized Integer l(X x, a aVar) {
        Object objE;
        try {
            if (!i.a(this.f4640R, x)) {
                return null;
            }
            try {
                objE = (Boolean) aVar.invoke();
                objE.getClass();
            } catch (Throwable th) {
                objE = p095w1.g.e(th);
            }
            Throwable thA = e.a(objE);
            if (thA != null) {
                Log.w("UploadNetworkBinding", "Unable to apply temporary binding", thA);
            }
            Boolean bool = Boolean.FALSE;
            if (objE instanceof p097w3.d) {
                objE = bool;
            }
            if (!((Boolean) objE).booleanValue()) {
                this.f4640R = null;
                return null;
            }
            Log.i("UploadNetworkBinding", "Started id=" + x.f1028a + ", previous=" + x.f1029b);
            return Integer.valueOf(x.f1028a);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:73:0x0128  */
    public final void o(m mVar) {
        List list;
        List list2;
        List list3;
        int iIndexOf;
        int i4;
        int i5;
        int i6;
        int i7;
        Number number = (Number) mVar.a("ownerId");
        if (number == null || number.longValue() != this.f4659k0) {
            return;
        }
        Integer num = (Integer) mVar.a("action");
        int iIntValue = num != null ? num.intValue() : 2;
        Integer num2 = (Integer) mVar.a("changedPointerId");
        int iIntValue2 = num2 != null ? num2.intValue() : -1;
        Integer num3 = (Integer) mVar.a("pointerCount");
        int iIntValue3 = num3 != null ? num3.intValue() : 0;
        if (iIntValue3 > 0 && (list = (List) mVar.a("ids")) != null && (list2 = (List) mVar.a("xs")) != null && (list3 = (List) mVar.a("ys")) != null && list.size() >= iIntValue3 && list2.size() >= iIntValue3 && list3.size() >= iIntValue3) {
            e0 e0Var = this.f4658j0;
            View view = (e0Var == null || e0Var.getVisibility() != 0) ? this.f4657i0 : this.f4658j0;
            if (view == null || view.getVisibility() != 0) {
                return;
            }
            MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[iIntValue3];
            MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[iIntValue3];
            int i8 = 0;
            while (i8 < iIntValue3) {
                MotionEvent.PointerProperties pointerProperties = new MotionEvent.PointerProperties();
                pointerProperties.id = ((Number) list.get(i8)).intValue();
                pointerProperties.toolType = 1;
                pointerPropertiesArr[i8] = pointerProperties;
                MotionEvent.PointerCoords pointerCoords = new MotionEvent.PointerCoords();
                pointerCoords.x = (float) ((Number) list2.get(i8)).doubleValue();
                pointerCoords.y = (float) ((Number) list3.get(i8)).doubleValue();
                pointerCoords.pressure = 1.0f;
                pointerCoords.size = 1.0f;
                pointerCoordsArr[i8] = pointerCoords;
                i8++;
                list2 = list2;
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            int i9 = iIntValue2;
            if (iIntValue == 0 || this.f4661m0 == 0) {
                this.f4661m0 = jUptimeMillis;
            }
            if (iIntValue == 5 || iIntValue == 6) {
                iIndexOf = list.indexOf(Integer.valueOf(i9));
                if (iIndexOf < 0) {
                    return;
                }
            } else {
                iIndexOf = list.indexOf(Integer.valueOf(i9));
                if (iIndexOf < 0) {
                    iIndexOf = 0;
                }
            }
            if (iIntValue == 0) {
                view = view;
                i4 = 3;
                i5 = 1;
                i6 = 0;
            } else if (iIntValue != 1) {
                if (iIntValue == 2) {
                    i6 = 2;
                    i4 = 3;
                } else if (iIntValue != 3) {
                    if (iIntValue != 5) {
                        if (iIntValue != 6) {
                            i6 = 2;
                        } else {
                            i7 = 6 | (iIndexOf << 8);
                        }
                        i4 = 3;
                    } else {
                        i7 = (iIndexOf << 8) | 5;
                    }
                    i6 = i7;
                    i4 = 3;
                } else {
                    i4 = 3;
                    i6 = 3;
                }
                i5 = 1;
            } else {
                view = view;
                i4 = 3;
                i5 = 1;
                i6 = 1;
            }
            MotionEvent motionEventObtain = MotionEvent.obtain(this.f4661m0, jUptimeMillis, i6, iIntValue3, pointerPropertiesArr, pointerCoordsArr, 0, 0, 1.0f, 1.0f, 0, 0, 4098, 0);
            try {
                view.dispatchTouchEvent(motionEventObtain);
            } finally {
                motionEventObtain.recycle();
                if (iIntValue == i5 || iIntValue == i4) {
                    this.f4661m0 = 0L;
                }
            }
        }
    }

    @Override // W2.d, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().addFlags(128);
        getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        ViewGroup viewGroup = (ViewGroup) findViewById(android.R.id.content);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        d0 d0Var = new d0(this);
        this.f4657i0 = d0Var;
        McgNative.f4681o = d0Var;
        viewGroup.addView(d0Var, 0, layoutParams);
        d0 d0Var2 = this.f4657i0;
        if (d0Var2 != null) {
            d0Var2.setHoleVisible(false);
        }
        e0 e0Var = new e0(this);
        this.f4658j0 = e0Var;
        viewGroup.addView(e0Var, 1, layoutParams);
        e0 e0Var2 = this.f4658j0;
        if (e0Var2 != null) {
            e0Var2.setVisibility(8);
        }
        UsbBridge.onActivityCreated(this);
    }

    @Override // W2.d, android.app.Activity
    public final void onDestroy() throws InterruptedException {
        d0 d0Var = this.f4657i0;
        int i4 = 0;
        if (d0Var != null && !d0Var.n) {
            d0Var.n = true;
            CountDownLatch countDownLatch = new CountDownLatch(1);
            d0Var.queueEvent(new b0(i4, countDownLatch));
            d0Var.requestRender();
            countDownLatch.await(500L, TimeUnit.MILLISECONDS);
            d0Var.onPause();
        }
        e0 e0Var = this.f4658j0;
        if (e0Var != null) {
            e0Var.onPause();
        }
        this.f4662p = false;
        McgNative.f4670a = null;
        McgNative.f4671b = null;
        McgNative.f4672c = null;
        McgNative.d = null;
        McgNative.f4673e = null;
        McgNative.f4674f = null;
        McgNative.g = null;
        McgNative.f4675h = null;
        McgNative.f4676i = null;
        McgNative.f4677j = null;
        McgNative.f4678k = null;
        McgNative.f4679l = null;
        McgNative.f4680m = null;
        McgNative.n = null;
        W0 w4 = this.f4635M;
        if (w4 != null) {
            for (Object obj : ((ConcurrentHashMap) w4.f7005m).keySet()) {
                i.d(obj, "next(...)");
                w4.d(((Number) obj).intValue());
            }
            w4.l();
            w4.f7008q = null;
        }
        this.f4635M = null;
        Z z4 = this.f4636N;
        if (z4 != null) {
            try {
                ((ConnectivityManager) getSystemService(ConnectivityManager.class)).unregisterNetworkCallback(z4);
            } catch (Throwable th) {
                p095w1.g.e(th);
            }
        }
        this.f4636N = null;
        this.f4637O = null;
        synchronized (this) {
            if (((ConnectivityManager) getSystemService(ConnectivityManager.class)).bindProcessToNetwork(null)) {
                this.f4640R = null;
            }
        }
        UsbBridge.onActivityDestroyed(this);
        i0 i0Var = i0.f1096a;
        if (i0.f1094C == this) {
            i0.f1094C = null;
        }
        if (!i0.c()) {
            stopService(new Intent(this, (Class<?>) DeviceConnectionService.class));
            UsbBridge.INSTANCE.release();
            new Thread(new D(0)).start();
        }
        ((ViewGroup) findViewById(android.R.id.content)).removeView(d0Var);
        e0 e0Var2 = this.f4658j0;
        if (e0Var2 != null) {
            ((ViewGroup) findViewById(android.R.id.content)).removeView(e0Var2);
        }
        McgNative.f4681o = null;
        this.f4657i0 = null;
        this.f4658j0 = null;
        super.onDestroy();
    }

    @Override // W2.d, android.app.Activity
    public final void onNewIntent(Intent intent) {
        i.e(intent, "intent");
        super.onNewIntent(intent);
        UsbBridge.onNewIntent(this);
    }

    @Override // W2.d, android.app.Activity
    public final void onPause() {
        d0 d0Var = this.f4657i0;
        if (d0Var != null && !d0Var.n) {
            d0Var.n = true;
            d0Var.onPause();
        }
        e0 e0Var = this.f4658j0;
        if (e0Var != null) {
            e0Var.onPause();
        }
        super.onPause();
    }

    @Override // W2.d, android.app.Activity
    public final void onResume() {
        super.onResume();
        d0 d0Var = this.f4657i0;
        if (d0Var != null && d0Var.n) {
            d0Var.n = false;
            d0Var.onResume();
            d0Var.requestRender();
        }
        e0 e0Var = this.f4658j0;
        if (e0Var != null) {
            e0Var.onResume();
        }
        UsbBridge.onResume(this);
    }

    public final boolean p(m mVar) {
        d0 d0Var;
        Number number = (Number) mVar.a("ownerId");
        return number != null && number.longValue() == this.f4659k0 && (d0Var = this.f4657i0) != null && d0Var.f1062m && d0Var.f1063o && d0Var.f1060k > 0 && d0Var.f1061l > 0;
    }

    public final void q(m mVar) {
        Number number = (Number) mVar.a("ownerId");
        if (number != null) {
            long jLongValue = number.longValue();
            Number number2 = (Number) mVar.a("revision");
            if (number2 != null) {
                long jLongValue2 = number2.longValue();
                if (jLongValue2 < this.f4660l0) {
                    return;
                }
                float f3 = getResources().getDisplayMetrics().density;
                Double d = (Double) mVar.a("x");
                double d5 = f3;
                int iF = k2.a.F((d != null ? d.doubleValue() : 0.0d) * d5);
                Double d6 = (Double) mVar.a("y");
                int iF2 = k2.a.F((d6 != null ? d6.doubleValue() : 0.0d) * d5);
                Double d7 = (Double) mVar.a("width");
                int iF3 = k2.a.F((d7 != null ? d7.doubleValue() : 0.0d) * d5);
                Double d8 = (Double) mVar.a("height");
                int iF4 = k2.a.F((d8 != null ? d8.doubleValue() : 0.0d) * d5);
                if (iF3 <= 0 || iF4 <= 0) {
                    return;
                }
                if (jLongValue != this.f4659k0) {
                    if (this.f4661m0 != 0) {
                        e0 e0Var = this.f4658j0;
                        View view = (e0Var == null || e0Var.getVisibility() != 0) ? this.f4657i0 : this.f4658j0;
                        if (view != null) {
                            MotionEvent motionEventObtain = MotionEvent.obtain(this.f4661m0, SystemClock.uptimeMillis(), 3, 0.0f, 0.0f, 0);
                            try {
                                view.dispatchTouchEvent(motionEventObtain);
                                motionEventObtain.recycle();
                                this.f4661m0 = 0L;
                            } catch (Throwable th) {
                                motionEventObtain.recycle();
                                this.f4661m0 = 0L;
                                throw th;
                            }
                        }
                    }
                    d0 d0Var = this.f4657i0;
                    if (d0Var != null) {
                        d0Var.setHoleVisible(false);
                    }
                }
                this.f4659k0 = jLongValue;
                this.f4660l0 = jLongValue2;
                d0 d0Var2 = this.f4657i0;
                if (d0Var2 != null && iF3 > 0 && iF4 > 0) {
                    ViewGroup.LayoutParams layoutParams = d0Var2.getLayoutParams();
                    if (layoutParams instanceof FrameLayout.LayoutParams) {
                        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                        if (layoutParams2.leftMargin != iF || layoutParams2.topMargin != iF2 || layoutParams2.width != iF3 || layoutParams2.height != iF4) {
                            layoutParams2.leftMargin = iF;
                            layoutParams2.topMargin = iF2;
                            layoutParams2.width = iF3;
                            layoutParams2.height = iF4;
                            d0Var2.setLayoutParams(layoutParams);
                            d0Var2.requestLayout();
                        }
                    }
                }
                e0 e0Var2 = this.f4658j0;
                if (e0Var2 == null || iF3 <= 0 || iF4 <= 0) {
                    return;
                }
                ViewGroup.LayoutParams layoutParams3 = e0Var2.getLayoutParams();
                if (layoutParams3 instanceof FrameLayout.LayoutParams) {
                    FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
                    layoutParams4.leftMargin = iF;
                    layoutParams4.topMargin = iF2;
                    layoutParams4.width = iF3;
                    layoutParams4.height = iF4;
                    e0Var2.setLayoutParams(layoutParams3);
                    e0Var2.requestLayout();
                }
            }
        }
    }

    public final void r(m mVar) {
        Number number = (Number) mVar.a("ownerId");
        if (number != null) {
            long jLongValue = number.longValue();
            Number number2 = (Number) mVar.a("revision");
            if (number2 != null) {
                long jLongValue2 = number2.longValue();
                Boolean bool = (Boolean) mVar.a("visible");
                boolean zBooleanValue = bool != null ? bool.booleanValue() : true;
                if (jLongValue != this.f4659k0 || jLongValue2 < this.f4660l0) {
                    return;
                }
                this.f4660l0 = jLongValue2;
                d0 d0Var = this.f4657i0;
                if (d0Var != null) {
                    d0Var.setHoleVisible(zBooleanValue);
                }
            }
        }
    }
}

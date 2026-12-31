package X2;

import W2.w;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f2938a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e f2939b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f2940c;
    public static final e d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e f2941e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final e f2942f;
    public static final e g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final e f2943h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final e f2944i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final e f2945j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final List f2946k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final List f2947l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final w f2948m;
    public static final Map n;

    static {
        e eVar = new e("--aot-shared-library-name=", "AOTSharedLibraryName");
        f2938a = eVar;
        e eVar2 = new e("--aot-shared-library-name=", "aot-shared-library-name", "io.flutter.embedding.engine.loader.FlutterLoader.", true);
        f2939b = eVar2;
        e eVar3 = new e("--flutter-assets-dir=", "FlutterAssetsDir");
        f2940c = eVar3;
        e eVar4 = new e("--flutter-assets-dir=", "flutter-assets-dir", "io.flutter.embedding.engine.loader.FlutterLoader.", true);
        d = eVar4;
        e eVar5 = new e("--old-gen-heap-size=", "OldGenHeapSize");
        f2941e = eVar5;
        e eVar6 = new e("--enable-impeller=", "EnableImpeller");
        e eVar7 = new e("--impeller-backend=", "ImpellerBackend");
        e eVar8 = new e("--enable-dart-profiling", "EnableDartProfiling");
        e eVar9 = new e("--profile-startup", "ProfileStartup");
        e eVar10 = new e("--trace-startup", "TraceStartup");
        e eVar11 = new e("--merged-platform-ui-thread", "MergedPlatformUIThread");
        e eVar12 = new e("--vm-snapshot-data=", "VmSnapshotData");
        f2942f = eVar12;
        e eVar13 = new e("--isolate-snapshot-data=", "IsolateSnapshotData");
        g = eVar13;
        e eVar14 = new e("--enable-hcpp-and-surface-control", "EnableHcpp");
        e eVar15 = new e("--enable-flutter-gpu", "EnableFlutterGPU");
        e eVar16 = new e("--impeller-lazy-shader-mode", "ImpellerLazyShaderInitialization");
        e eVar17 = new e("--impeller-antialias-lines", "ImpellerAntialiasLines");
        e eVar18 = new e("--enable-opengl-gpu-tracing", 0, "EnableOpenGLGPUTracing");
        e eVar19 = new e("--enable-vulkan-gpu-tracing", 0, "EnableVulkanGPUTracing");
        e eVar20 = new e("--skia-deterministic-rendering", 0, "SkiaDeterministicRendering");
        e eVar21 = new e("--enable-software-rendering", 0, "EnableSoftwareRendering");
        f2943h = eVar21;
        e eVar22 = new e("--use-test-fonts", 0, "UseTestFonts");
        e eVar23 = new e("--vm-service-port=", 0, "VMServicePort");
        e eVar24 = new e("--enable-vulkan-validation", 0, "EnableVulkanValidation");
        e eVar25 = new e("--test-flag", 0, "TestFlag");
        f2944i = eVar25;
        e eVar26 = new e("--leak-vm=", 0, "LeakVM");
        f2945j = eVar26;
        e eVar27 = new e("--start-paused", 0, "StartPaused");
        e eVar28 = new e("--disable-service-auth-codes", 0, "DisableServiceAuthCodes");
        e eVar29 = new e("--disable-service-origin-check", 0, "DisableServiceOriginCheck");
        e eVar30 = new e("--endless-trace-buffer", 0, "EndlessTraceBuffer");
        e eVar31 = new e("--trace-skia", 0, "TraceSkia");
        e eVar32 = new e("--trace-skia-allowlist=", 0, "TraceSkiaAllowList");
        e eVar33 = new e("--trace-systrace", 0, "TraceSystrace");
        e eVar34 = new e("--trace-to-file=", 0, "TraceToFile");
        e eVar35 = new e("--profile-microtasks", 0, "ProfileMicrotasks");
        e eVar36 = new e("--dump-skp-on-shader-compilation", 0, "DumpSkpOnShaderCompilation");
        e eVar37 = new e("--purge-persistent-cache", 0, "PurgePersistentCache");
        e eVar38 = new e("--verbose-logging", 0, "VerboseLogging");
        e eVar39 = new e("--dart-flags=", 0, "DartFlags");
        e eVar40 = new e("--no-enable-merged-platform-ui-thread", 0, "DisableMergedPlatformUIThread");
        List<e> listUnmodifiableList = Collections.unmodifiableList(Arrays.asList(eVar23, eVar22, eVar21, eVar20, eVar, eVar3, eVar6, eVar7, eVar24, eVar27, eVar28, eVar29, eVar30, eVar8, eVar9, eVar31, eVar32, eVar33, eVar34, eVar35, eVar36, eVar38, eVar39, eVar11, eVar40, eVar2, eVar4, eVar5, eVar12, eVar13, eVar37, eVar10, eVar26, eVar25, eVar15, eVar16, eVar17, eVar18, eVar19, eVar14));
        f2946k = listUnmodifiableList;
        f2947l = Collections.unmodifiableList(Arrays.asList(eVar40));
        w wVar = new w();
        wVar.put(eVar2, eVar);
        wVar.put(eVar4, eVar3);
        f2948m = wVar;
        HashMap map = new HashMap(listUnmodifiableList.size());
        HashMap map2 = new HashMap(listUnmodifiableList.size());
        for (e eVar41 : listUnmodifiableList) {
            map.put(eVar41.f2935a, eVar41);
            map2.put(eVar41.f2936b, eVar41);
        }
        n = Collections.unmodifiableMap(map);
        Collections.unmodifiableMap(map2);
    }

    public static e a(String str) {
        int iIndexOf = str.indexOf(61);
        if (iIndexOf != -1) {
            str = str.substring(0, iIndexOf + 1);
        }
        e eVar = (e) n.get(str);
        e eVar2 = (e) f2948m.get(eVar);
        return eVar2 != null ? eVar2 : eVar;
    }
}

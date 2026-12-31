package io.sentry.android.core.internal.tombstone;

import F1.a;
import F1.b;
import F1.c;
import F1.d;
import F1.e;
import F1.f;
import M.i;
import M.j;
import io.sentry.SentryEvent;
import io.sentry.SentryLevel;
import io.sentry.SentryLockReason;
import io.sentry.SentryStackTraceFactory;
import io.sentry.android.core.internal.util.NativeEventUtils;
import io.sentry.protocol.DebugImage;
import io.sentry.protocol.DebugMeta;
import io.sentry.protocol.Mechanism;
import io.sentry.protocol.Message;
import io.sentry.protocol.SentryException;
import io.sentry.protocol.SentryStackFrame;
import io.sentry.protocol.SentryStackTrace;
import io.sentry.protocol.SentryThread;
import io.sentry.vendor.Base64;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import p008b2.g;

/* JADX INFO: loaded from: classes.dex */
public class TombstoneParser implements Closeable {
    private final Map<String, String> excTypeValueMap;
    private final List<String> inAppExcludes;
    private final List<String> inAppIncludes;
    private final String nativeLibraryDir;
    private final InputStream tombstoneStream;

    public static class ModuleAccumulator {
        long beginAddress;
        String buildId;
        long endAddress;
        String mappingName;

        public ModuleAccumulator(b bVar) {
            this.mappingName = bVar.f392e;
            this.buildId = bVar.f393f;
            this.beginAddress = bVar.f389a;
            this.endAddress = bVar.f390b;
        }

        public void extendTo(long j4) {
            this.endAddress = j4;
        }

        public DebugImage toDebugImage() {
            if (this.buildId.isEmpty()) {
                return null;
            }
            DebugImage debugImage = new DebugImage();
            debugImage.setCodeId(this.buildId);
            debugImage.setCodeFile(this.mappingName);
            String strBuildIdToDebugId = NativeEventUtils.buildIdToDebugId(this.buildId);
            if (strBuildIdToDebugId == null) {
                strBuildIdToDebugId = this.buildId;
            }
            debugImage.setDebugId(strBuildIdToDebugId);
            debugImage.setImageAddr(TombstoneParser.formatHex(this.beginAddress));
            debugImage.setImageSize(this.endAddress - this.beginAddress);
            debugImage.setType("elf");
            return debugImage;
        }
    }

    public TombstoneParser(List<String> list, List<String> list2, String str) {
        this(null, list, list2, str);
    }

    private Message constructMessage(e eVar) {
        Message message = new Message();
        d dVar = eVar.d;
        int i4 = eVar.f399a;
        List list = eVar.f401c;
        StringBuilder sb = new StringBuilder();
        Iterator it = list.iterator();
        if (it.hasNext()) {
            while (true) {
                sb.append((CharSequence) it.next());
                if (!it.hasNext()) {
                    break;
                }
                sb.append((CharSequence) " ");
            }
        }
        String string = sb.toString();
        if (eVar.d == null) {
            Locale locale = Locale.ROOT;
            message.setFormatted("Fatal exit pid = " + i4 + " (" + string + ")");
            return message;
        }
        String str = eVar.f402e;
        Locale locale2 = Locale.ROOT;
        String strConcat = !str.isEmpty() ? str.concat(": ") : "";
        message.setFormatted(strConcat + "Fatal signal " + dVar.f397b + " (" + dVar.f396a + "), " + dVar.d + " (" + dVar.f398c + "), pid = " + i4 + " (" + string + ")");
        return message;
    }

    private DebugMeta createDebugMeta(e eVar) {
        DebugImage debugImage;
        DebugImage debugImage2;
        ArrayList arrayList = new ArrayList();
        ModuleAccumulator moduleAccumulator = null;
        for (b bVar : eVar.g) {
            boolean z4 = bVar.d;
            long j4 = bVar.f390b;
            if (z4) {
                String str = bVar.f392e;
                if (!str.isEmpty() && !str.startsWith("/dev/")) {
                    boolean zIsEmpty = bVar.f393f.isEmpty();
                    boolean z5 = bVar.f391c == 0;
                    if (zIsEmpty || !z5) {
                        if (moduleAccumulator != null && str.equals(moduleAccumulator.mappingName)) {
                            moduleAccumulator.extendTo(j4);
                        }
                    } else if (moduleAccumulator == null || !str.equals(moduleAccumulator.mappingName)) {
                        if (moduleAccumulator != null && (debugImage2 = moduleAccumulator.toDebugImage()) != null) {
                            arrayList.add(debugImage2);
                        }
                        moduleAccumulator = new ModuleAccumulator(bVar);
                    } else {
                        moduleAccumulator.extendTo(j4);
                    }
                }
            }
        }
        if (moduleAccumulator != null && (debugImage = moduleAccumulator.toDebugImage()) != null) {
            arrayList.add(debugImage);
        }
        DebugMeta debugMeta = new DebugMeta();
        debugMeta.setImages(arrayList);
        return debugMeta;
    }

    private List<SentryException> createException(e eVar) {
        SentryException sentryException = new SentryException();
        d dVar = eVar.d;
        if (dVar != null) {
            sentryException.setType(dVar.f397b);
            sentryException.setValue(this.excTypeValueMap.get(dVar.f397b));
            sentryException.setMechanism(createMechanismFromSignalInfo(dVar));
        }
        sentryException.setThreadId(Long.valueOf(eVar.f400b));
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(sentryException);
        return arrayList;
    }

    private static Mechanism createMechanismFromSignalInfo(d dVar) {
        Mechanism mechanism = new Mechanism();
        mechanism.setType(NativeExceptionMechanism.TOMBSTONE.getValue());
        mechanism.setHandled(Boolean.FALSE);
        mechanism.setSynthetic(Boolean.TRUE);
        HashMap map = new HashMap();
        map.put("number", Integer.valueOf(dVar.f396a));
        map.put("name", dVar.f397b);
        map.put("code", Integer.valueOf(dVar.f398c));
        map.put("code_name", dVar.d);
        mechanism.setMeta(map);
        return mechanism;
    }

    private SentryStackTrace createStackTrace(f fVar) {
        ArrayList arrayList = new ArrayList();
        for (a aVar : fVar.d) {
            String str = aVar.f388c;
            String str2 = aVar.f387b;
            String str3 = aVar.f388c;
            if (!str.endsWith("libart.so") && (!str3.startsWith("<anonymous") || !str2.isEmpty())) {
                SentryStackFrame sentryStackFrame = new SentryStackFrame();
                sentryStackFrame.setPackage(str3);
                sentryStackFrame.setFunction(str2);
                sentryStackFrame.setInstructionAddr(formatHex(aVar.f386a));
                Boolean boolIsInApp = str2.isEmpty() ? Boolean.FALSE : SentryStackTraceFactory.isInApp(str2, this.inAppIncludes, this.inAppExcludes);
                String str4 = this.nativeLibraryDir;
                boolean z4 = true;
                boolean z5 = str4 != null && str3.startsWith(str4);
                if ((boolIsInApp == null || !boolIsInApp.booleanValue()) && !z5) {
                    z4 = false;
                }
                sentryStackFrame.setInApp(Boolean.valueOf(z4));
                arrayList.add(0, sentryStackFrame);
            }
        }
        SentryStackTrace sentryStackTrace = new SentryStackTrace();
        sentryStackTrace.setFrames(arrayList);
        sentryStackTrace.setInstructionAddressAdjustment(SentryStackTrace.InstructionAddressAdjustment.NONE);
        HashMap map = new HashMap();
        for (c cVar : fVar.f406c) {
            map.put(cVar.f394a, formatHex(cVar.f395b));
        }
        sentryStackTrace.setRegisters(map);
        return sentryStackTrace;
    }

    private List<SentryThread> createThreads(e eVar, SentryException sentryException) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : eVar.f403f.entrySet()) {
            f fVar = (f) entry.getValue();
            SentryThread sentryThread = new SentryThread();
            sentryThread.setId(Long.valueOf(((Integer) entry.getKey()).intValue()));
            sentryThread.setName(fVar.f405b);
            SentryStackTrace sentryStackTraceCreateStackTrace = createStackTrace(fVar);
            sentryThread.setStacktrace(sentryStackTraceCreateStackTrace);
            if (eVar.f400b == fVar.f404a) {
                sentryThread.setCrashed(Boolean.TRUE);
                sentryException.setStacktrace(sentryStackTraceCreateStackTrace);
            }
            arrayList.add(sentryThread);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String formatHex(long j4) {
        return String.format("0x%x", Long.valueOf(j4));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        InputStream inputStream = this.tombstoneStream;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x0063. Please report as an issue. */
    public SentryEvent parse() throws IOException {
        G1.a aVar;
        HashMap map;
        ArrayList arrayList;
        int iJ;
        boolean z4;
        G1.a aVar2;
        HashMap map2;
        ArrayList arrayList2;
        HashMap map3;
        ArrayList arrayList3;
        G1.a aVar3;
        G1.a aVar4;
        InputStream inputStream = this.tombstoneStream;
        if (inputStream == null) {
            throw new IOException("No InputStream provided; use parse(Tombstone) instead.");
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (true) {
            int i4 = inputStream.read(bArr);
            if (i4 == -1) {
                break;
            }
            byteArrayOutputStream.write(bArr, 0, i4);
        }
        G1.a aVar5 = new G1.a(byteArrayOutputStream.toByteArray());
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        HashMap map4 = new HashMap();
        HashMap map5 = new HashMap();
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        String str = "";
        int i5 = 0;
        String strH = "";
        d dVar = null;
        int iJ2 = 0;
        while (true) {
            int i6 = aVar5.i();
            if (i6 == 0) {
                return parse(new e(iJ2, i5, arrayList4, dVar, strH, arrayList5, arrayList6, map4, map5, arrayList7, arrayList8, arrayList9));
            }
            int i7 = i6 >>> 3;
            String str2 = str;
            int i8 = i6 & 7;
            int i9 = iJ2;
            switch (i7) {
                case 1:
                    aVar = aVar5;
                    map = map5;
                    arrayList = arrayList7;
                    iJ = i5;
                    z4 = false;
                    G1.a.d(i7, 0, i8);
                    int iJ3 = (int) aVar.j();
                    int[] iArrB = i.b(6);
                    int length = iArrB.length;
                    for (int i10 = 0; i10 < length && i.a(iArrB[i10]) != iJ3; i10++) {
                    }
                    iJ2 = i9;
                    break;
                case 2:
                    aVar = aVar5;
                    map = map5;
                    arrayList = arrayList7;
                    iJ = i5;
                    G1.a.d(i7, 2, i8);
                    aVar.h();
                    iJ2 = i9;
                    z4 = false;
                    break;
                case 3:
                    aVar = aVar5;
                    map = map5;
                    arrayList = arrayList7;
                    iJ = i5;
                    G1.a.d(i7, 2, i8);
                    aVar.h();
                    iJ2 = i9;
                    z4 = false;
                    break;
                case 4:
                    aVar = aVar5;
                    map = map5;
                    arrayList = arrayList7;
                    iJ = i5;
                    G1.a.d(i7, 2, i8);
                    aVar.h();
                    iJ2 = i9;
                    z4 = false;
                    break;
                case j.STRING_FIELD_NUMBER /* 5 */:
                    aVar = aVar5;
                    map = map5;
                    arrayList = arrayList7;
                    iJ = i5;
                    G1.a.d(i7, 0, i8);
                    iJ2 = (int) aVar.j();
                    z4 = false;
                    break;
                case j.STRING_SET_FIELD_NUMBER /* 6 */:
                    aVar = aVar5;
                    map = map5;
                    arrayList = arrayList7;
                    z4 = false;
                    G1.a.d(i7, 0, i8);
                    iJ = (int) aVar.j();
                    iJ2 = i9;
                    break;
                case j.DOUBLE_FIELD_NUMBER /* 7 */:
                    aVar = aVar5;
                    map = map5;
                    arrayList = arrayList7;
                    iJ = i5;
                    z4 = false;
                    G1.a.d(i7, 0, i8);
                    aVar.j();
                    iJ2 = i9;
                    break;
                case 8:
                    aVar = aVar5;
                    map = map5;
                    arrayList = arrayList7;
                    iJ = i5;
                    G1.a.d(i7, 2, i8);
                    aVar.h();
                    iJ2 = i9;
                    z4 = false;
                    break;
                case 9:
                    aVar = aVar5;
                    map = map5;
                    arrayList = arrayList7;
                    iJ = i5;
                    G1.a.d(i7, 2, i8);
                    arrayList4.add(aVar.h());
                    iJ2 = i9;
                    z4 = false;
                    break;
                case 10:
                    aVar = aVar5;
                    map = map5;
                    arrayList = arrayList7;
                    iJ = i5;
                    G1.a.d(i7, 2, i8);
                    G1.a aVarG = aVar.g();
                    String strH2 = str2;
                    String strH3 = strH2;
                    int iJ4 = 0;
                    int iJ5 = 0;
                    while (true) {
                        int i11 = aVarG.i();
                        if (i11 == 0) {
                            dVar = new d(iJ4, iJ5, strH2, strH3);
                            iJ2 = i9;
                            z4 = false;
                            break;
                        } else {
                            int i12 = i11 >>> 3;
                            int i13 = i11 & 7;
                            switch (i12) {
                                case 1:
                                    G1.a.d(i12, 0, i13);
                                    iJ4 = (int) aVarG.j();
                                    break;
                                case 2:
                                    G1.a.d(i12, 2, i13);
                                    strH2 = aVarG.h();
                                    break;
                                case 3:
                                    G1.a.d(i12, 0, i13);
                                    iJ5 = (int) aVarG.j();
                                    break;
                                case 4:
                                    G1.a.d(i12, 2, i13);
                                    strH3 = aVarG.h();
                                    break;
                                case j.STRING_FIELD_NUMBER /* 5 */:
                                    G1.a.d(i12, 0, i13);
                                    aVarG.e();
                                    break;
                                case j.STRING_SET_FIELD_NUMBER /* 6 */:
                                    G1.a.d(i12, 0, i13);
                                    aVarG.j();
                                    break;
                                case j.DOUBLE_FIELD_NUMBER /* 7 */:
                                    G1.a.d(i12, 0, i13);
                                    aVarG.j();
                                    break;
                                case 8:
                                    G1.a.d(i12, 0, i13);
                                    aVarG.e();
                                    break;
                                case 9:
                                    G1.a.d(i12, 0, i13);
                                    aVarG.j();
                                    break;
                                case 10:
                                    G1.a.d(i12, 2, i13);
                                    V.i.d(aVarG.g());
                                    break;
                                default:
                                    aVarG.k(i13);
                                    break;
                            }
                        }
                    }
                    break;
                case 11:
                case 12:
                case 13:
                default:
                    aVar5.k(i8);
                    aVar = aVar5;
                    map = map5;
                    arrayList = arrayList7;
                    iJ = i5;
                    iJ2 = i9;
                    z4 = false;
                    break;
                case 14:
                    aVar = aVar5;
                    map = map5;
                    arrayList = arrayList7;
                    iJ = i5;
                    G1.a.d(i7, 2, i8);
                    strH = aVar.h();
                    iJ2 = i9;
                    z4 = false;
                    break;
                case SentryLockReason.ANY /* 15 */:
                    aVar = aVar5;
                    iJ = i5;
                    int i14 = 2;
                    G1.a.d(i7, 2, i8);
                    G1.a aVarG2 = aVar.g();
                    while (true) {
                        int i15 = aVarG2.i();
                        if (i15 == 0) {
                            map = map5;
                            arrayList = arrayList7;
                            arrayList6.add(new g(1));
                            iJ2 = i9;
                            z4 = false;
                        } else {
                            int i16 = i15 >>> 3;
                            int i17 = i15 & 7;
                            if (i16 != 1) {
                                if (i16 != i14) {
                                    aVarG2.k(i17);
                                } else {
                                    G1.a.d(i16, i14, i17);
                                    G1.a aVarG3 = aVarG2.g();
                                    while (true) {
                                        int i18 = aVarG3.i();
                                        if (i18 != 0) {
                                            int i19 = i18 >>> 3;
                                            int i20 = i18 & 7;
                                            G1.a aVar6 = aVarG2;
                                            if (i19 == 1) {
                                                map3 = map5;
                                                arrayList3 = arrayList7;
                                                G1.a.d(i19, 0, i20);
                                                int iJ6 = (int) aVarG3.j();
                                                int[] iArrB2 = i.b(2);
                                                int length2 = iArrB2.length;
                                                for (int i21 = 0; i21 < length2 && i.a(iArrB2[i21]) != iJ6; i21++) {
                                                }
                                            } else if (i19 == i14) {
                                                map3 = map5;
                                                arrayList3 = arrayList7;
                                                G1.a.d(i19, 0, i20);
                                                int iJ7 = (int) aVarG3.j();
                                                int[] iArrB3 = i.b(6);
                                                int length3 = iArrB3.length;
                                                for (int i22 = 0; i22 < length3 && i.a(iArrB3[i22]) != iJ7; i22++) {
                                                }
                                            } else if (i19 != 3) {
                                                aVarG3.k(i20);
                                                map3 = map5;
                                                arrayList3 = arrayList7;
                                            } else {
                                                G1.a.d(i19, i14, i20);
                                                G1.a aVarG4 = aVarG3.g();
                                                ArrayList arrayList10 = new ArrayList();
                                                ArrayList arrayList11 = new ArrayList();
                                                while (true) {
                                                    int i23 = aVarG4.i();
                                                    if (i23 != 0) {
                                                        int i24 = i23 >>> 3;
                                                        HashMap map6 = map5;
                                                        int i25 = i23 & 7;
                                                        switch (i24) {
                                                            case 1:
                                                                arrayList7 = arrayList7;
                                                                G1.a.d(i24, 0, i25);
                                                                aVarG4.j();
                                                                break;
                                                            case 2:
                                                                arrayList7 = arrayList7;
                                                                G1.a.d(i24, 0, i25);
                                                                aVarG4.j();
                                                                break;
                                                            case 3:
                                                                arrayList7 = arrayList7;
                                                                G1.a.d(i24, 0, i25);
                                                                aVarG4.j();
                                                                break;
                                                            case 4:
                                                                G1.a.d(i24, 2, i25);
                                                                arrayList10.add(V.i.c(aVarG4.g()));
                                                                break;
                                                            case j.STRING_FIELD_NUMBER /* 5 */:
                                                                arrayList7 = arrayList7;
                                                                G1.a.d(i24, 0, i25);
                                                                aVarG4.j();
                                                                break;
                                                            case j.STRING_SET_FIELD_NUMBER /* 6 */:
                                                                G1.a.d(i24, 2, i25);
                                                                arrayList11.add(V.i.c(aVarG4.g()));
                                                                break;
                                                            default:
                                                                aVarG4.k(i25);
                                                                break;
                                                        }
                                                        arrayList7 = arrayList7;
                                                        map5 = map6;
                                                    } else {
                                                        map3 = map5;
                                                        arrayList3 = arrayList7;
                                                        Collections.unmodifiableList(arrayList10);
                                                        Collections.unmodifiableList(arrayList11);
                                                    }
                                                }
                                            }
                                            arrayList7 = arrayList3;
                                            aVarG2 = aVar6;
                                            map5 = map3;
                                            i14 = 2;
                                        }
                                    }
                                }
                                aVar2 = aVarG2;
                                map2 = map5;
                                arrayList2 = arrayList7;
                            } else {
                                aVar2 = aVarG2;
                                map2 = map5;
                                arrayList2 = arrayList7;
                                G1.a.d(i16, i14, i17);
                                aVar2.h();
                            }
                            arrayList7 = arrayList2;
                            aVarG2 = aVar2;
                            map5 = map2;
                        }
                        break;
                    }
                    break;
                case 16:
                    aVar = aVar5;
                    iJ = i5;
                    G1.a.d(i7, 2, i8);
                    V.i.e(aVar.g(), map4);
                    map = map5;
                    arrayList = arrayList7;
                    iJ2 = i9;
                    z4 = false;
                    break;
                case 17:
                    aVar = aVar5;
                    iJ = i5;
                    G1.a.d(i7, 2, i8);
                    G1.a aVarG5 = aVar.g();
                    long j4 = 0;
                    long j5 = 0;
                    long j6 = 0;
                    String strH4 = str2;
                    String strH5 = strH4;
                    boolean zE = false;
                    while (true) {
                        int i26 = aVarG5.i();
                        if (i26 == 0) {
                            arrayList7.add(new b(j4, j5, j6, zE, strH4, strH5));
                            map = map5;
                            arrayList = arrayList7;
                            iJ2 = i9;
                            z4 = false;
                            break;
                        } else {
                            int i27 = i26 >>> 3;
                            int i28 = i26 & 7;
                            switch (i27) {
                                case 1:
                                    G1.a.d(i27, 0, i28);
                                    j4 = aVarG5.j();
                                    break;
                                case 2:
                                    G1.a.d(i27, 0, i28);
                                    j5 = aVarG5.j();
                                    break;
                                case 3:
                                    G1.a.d(i27, 0, i28);
                                    j6 = aVarG5.j();
                                    break;
                                case 4:
                                    G1.a.d(i27, 0, i28);
                                    zE = aVarG5.e();
                                    break;
                                case j.STRING_FIELD_NUMBER /* 5 */:
                                    G1.a.d(i27, 0, i28);
                                    aVarG5.e();
                                    break;
                                case j.STRING_SET_FIELD_NUMBER /* 6 */:
                                    G1.a.d(i27, 0, i28);
                                    aVarG5.e();
                                    break;
                                case j.DOUBLE_FIELD_NUMBER /* 7 */:
                                    G1.a.d(i27, 2, i28);
                                    strH4 = aVarG5.h();
                                    break;
                                case 8:
                                    G1.a.d(i27, 2, i28);
                                    strH5 = aVarG5.h();
                                    break;
                                case 9:
                                    G1.a.d(i27, 0, i28);
                                    aVarG5.j();
                                    break;
                                default:
                                    aVarG5.k(i28);
                                    break;
                            }
                        }
                    }
                    break;
                case 18:
                    aVar = aVar5;
                    iJ = i5;
                    G1.a.d(i7, 2, i8);
                    G1.a aVarG6 = aVar.g();
                    ArrayList arrayList12 = new ArrayList();
                    while (true) {
                        int i29 = aVarG6.i();
                        if (i29 == 0) {
                            L1.g gVar = new L1.g();
                            Collections.unmodifiableList(arrayList12);
                            arrayList8.add(gVar);
                            map = map5;
                            arrayList = arrayList7;
                            iJ2 = i9;
                            z4 = false;
                        } else {
                            int i30 = i29 >>> 3;
                            int i31 = i29 & 7;
                            if (i30 == 1) {
                                aVar3 = aVarG6;
                                G1.a.d(i30, 2, i31);
                                aVar3.h();
                            } else if (i30 != 2) {
                                aVarG6.k(i31);
                                aVar3 = aVarG6;
                            } else {
                                G1.a.d(i30, 2, i31);
                                G1.a aVarG7 = aVarG6.g();
                                while (true) {
                                    int i32 = aVarG7.i();
                                    if (i32 != 0) {
                                        int i33 = i32 >>> 3;
                                        int i34 = i32 & 7;
                                        switch (i33) {
                                            case 1:
                                                aVarG6 = aVarG6;
                                                G1.a.d(i33, 2, i34);
                                                aVarG7.h();
                                                break;
                                            case 2:
                                                G1.a.d(i33, 0, i34);
                                                aVarG7.j();
                                                break;
                                            case 3:
                                                G1.a.d(i33, 0, i34);
                                                aVarG7.j();
                                                break;
                                            case 4:
                                                G1.a.d(i33, 0, i34);
                                                aVarG7.j();
                                                break;
                                            case j.STRING_FIELD_NUMBER /* 5 */:
                                                G1.a.d(i33, 2, i34);
                                                aVarG7.h();
                                                break;
                                            case j.STRING_SET_FIELD_NUMBER /* 6 */:
                                                aVarG6 = aVarG6;
                                                G1.a.d(i33, 2, i34);
                                                aVarG7.h();
                                                break;
                                            default:
                                                aVarG7.k(i34);
                                                break;
                                        }
                                        aVarG6 = aVarG6;
                                    } else {
                                        aVar3 = aVarG6;
                                        arrayList12.add(new g(3));
                                    }
                                }
                            }
                            aVarG6 = aVar3;
                        }
                        break;
                    }
                    break;
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                    aVar = aVar5;
                    iJ = i5;
                    int i35 = 2;
                    G1.a.d(i7, 2, i8);
                    G1.a aVarG8 = aVar.g();
                    while (true) {
                        int i36 = aVarG8.i();
                        if (i36 == 0) {
                            arrayList9.add(new g(2));
                            map = map5;
                            arrayList = arrayList7;
                            iJ2 = i9;
                            z4 = false;
                        } else {
                            int i37 = i36 >>> 3;
                            int i38 = i36 & 7;
                            if (i37 == 1) {
                                G1.a.d(i37, 0, i38);
                                aVarG8.j();
                            } else if (i37 == i35) {
                                G1.a.d(i37, i35, i38);
                                aVarG8.h();
                            } else if (i37 == 3) {
                                G1.a.d(i37, i35, i38);
                                aVarG8.h();
                            } else if (i37 != 4) {
                                aVarG8.k(i38);
                            } else {
                                G1.a.d(i37, 0, i38);
                                aVarG8.j();
                            }
                            i35 = 2;
                        }
                        break;
                    }
                    break;
                case 20:
                    aVar = aVar5;
                    iJ = i5;
                    G1.a.d(i7, 0, i8);
                    aVar.j();
                    map = map5;
                    arrayList = arrayList7;
                    iJ2 = i9;
                    z4 = false;
                    break;
                case 21:
                    aVar = aVar5;
                    iJ = i5;
                    G1.a.d(i7, 2, i8);
                    G1.a aVarG9 = aVar.g();
                    while (true) {
                        int i39 = aVarG9.i();
                        if (i39 == 0) {
                            arrayList5.add(new L1.g());
                            map = map5;
                            arrayList = arrayList7;
                            iJ2 = i9;
                            z4 = false;
                            break;
                        } else {
                            int i40 = i39 >>> 3;
                            int i41 = i39 & 7;
                            if (i40 == 1) {
                                G1.a.d(i40, 2, i41);
                                aVarG9.f();
                            } else if (i40 != 2) {
                                aVarG9.k(i41);
                            } else {
                                G1.a.d(i40, 2, i41);
                                aVarG9.f();
                            }
                        }
                    }
                    break;
                case 22:
                    aVar = aVar5;
                    iJ = i5;
                    G1.a.d(i7, 0, i8);
                    aVar.j();
                    map = map5;
                    arrayList = arrayList7;
                    iJ2 = i9;
                    z4 = false;
                    break;
                case 23:
                    aVar = aVar5;
                    iJ = i5;
                    z4 = false;
                    G1.a.d(i7, 0, i8);
                    aVar.e();
                    map = map5;
                    arrayList = arrayList7;
                    iJ2 = i9;
                    break;
                case 24:
                    aVar = aVar5;
                    iJ = i5;
                    G1.a.d(i7, 0, i8);
                    int iJ8 = (int) aVar.j();
                    int[] iArrB4 = i.b(6);
                    int length4 = iArrB4.length;
                    for (int i42 = 0; i42 < length4 && i.a(iArrB4[i42]) != iJ8; i42++) {
                    }
                    map = map5;
                    arrayList = arrayList7;
                    iJ2 = i9;
                    z4 = false;
                    break;
                case 25:
                    aVar = aVar5;
                    iJ = i5;
                    G1.a.d(i7, 2, i8);
                    V.i.e(aVar.g(), map5);
                    map = map5;
                    arrayList = arrayList7;
                    iJ2 = i9;
                    z4 = false;
                    break;
                case 26:
                    G1.a.d(i7, 2, i8);
                    G1.a aVarG10 = aVar5.g();
                    ArrayList arrayList13 = new ArrayList();
                    while (true) {
                        int i43 = aVarG10.i();
                        if (i43 == 0) {
                            aVar = aVar5;
                            iJ = i5;
                            z4 = false;
                            Collections.unmodifiableList(arrayList13);
                            map = map5;
                            arrayList = arrayList7;
                            iJ2 = i9;
                        } else {
                            G1.a aVar7 = aVar5;
                            int i44 = i43 >>> 3;
                            int i45 = i43 & 7;
                            int i46 = i5;
                            if (i44 == 1) {
                                aVar4 = aVarG10;
                                G1.a.d(i44, 0, i45);
                                aVar4.j();
                            } else if (i44 != 2) {
                                aVarG10.k(i45);
                                aVar4 = aVarG10;
                            } else {
                                G1.a.d(i44, 2, i45);
                                G1.a aVarG11 = aVarG10.g();
                                while (true) {
                                    int i47 = aVarG11.i();
                                    if (i47 != 0) {
                                        int i48 = i47 >>> 3;
                                        int i49 = i47 & 7;
                                        G1.a aVar8 = aVarG10;
                                        if (i48 == 1) {
                                            G1.a.d(i48, 2, i49);
                                            V.i.c(aVarG11.g());
                                        } else if (i48 == 2) {
                                            G1.a.d(i48, 0, i49);
                                            aVarG11.j();
                                        } else if (i48 != 3) {
                                            aVarG11.k(i49);
                                        } else {
                                            G1.a.d(i48, 0, i49);
                                            aVarG11.j();
                                        }
                                        aVarG10 = aVar8;
                                    } else {
                                        aVar4 = aVarG10;
                                        arrayList13.add(new g(4));
                                    }
                                }
                            }
                            aVarG10 = aVar4;
                            aVar5 = aVar7;
                            i5 = i46;
                        }
                        break;
                    }
                    break;
            }
            str = str2;
            arrayList7 = arrayList;
            aVar5 = aVar;
            i5 = iJ;
            map5 = map;
        }
    }

    public TombstoneParser(InputStream inputStream, List<String> list, List<String> list2, String str) {
        HashMap map = new HashMap();
        this.excTypeValueMap = map;
        this.tombstoneStream = inputStream;
        this.inAppIncludes = list;
        this.inAppExcludes = list2;
        this.nativeLibraryDir = str;
        map.put("SIGILL", "IllegalInstruction");
        map.put("SIGTRAP", "Trap");
        map.put("SIGABRT", "Abort");
        map.put("SIGBUS", "BusError");
        map.put("SIGFPE", "FloatingPointException");
        map.put("SIGSEGV", "Segfault");
    }

    public SentryEvent parse(e eVar) {
        SentryEvent sentryEvent = new SentryEvent();
        sentryEvent.setLevel(SentryLevel.FATAL);
        sentryEvent.setPlatform(SentryStackFrame.JsonKeys.NATIVE);
        sentryEvent.setMessage(constructMessage(eVar));
        sentryEvent.setDebugMeta(createDebugMeta(eVar));
        sentryEvent.setExceptions(createException(eVar));
        List<SentryException> exceptions = sentryEvent.getExceptions();
        Objects.requireNonNull(exceptions);
        sentryEvent.setThreads(createThreads(eVar, exceptions.get(0)));
        return sentryEvent;
    }
}

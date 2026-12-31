package p086u0;

import U.C0079d;
import U.C0091p;
import V.b;
import X.G;
import android.media.AudioFormat;
import android.media.Spatializer;
import android.os.Build;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements p087u2.e {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ p f8558k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ j f8559l;

    public /* synthetic */ e(p pVar, j jVar) {
        this.f8558k = pVar;
        this.f8559l = jVar;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x006c A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:50:0x0089  */
    /* JADX WARN: Code duplicated, block: B:52:0x009c  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:56:0x00af  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ba A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:61:0x00be  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e7  */
    @Override // p087u2.e
    public final boolean apply(Object obj) {
        Boolean bool;
        b bVar;
        Spatializer spatializer;
        Spatializer spatializer2;
        b bVar2;
        C0079d c0079d;
        int i4;
        int iR;
        AudioFormat.Builder channelMask;
        int i5;
        boolean zCanBeSpatialized;
        b bVar3;
        C0091p c0091p = (C0091p) obj;
        p pVar = this.f8558k;
        pVar.getClass();
        if (this.f8559l.f8590A && ((bool = pVar.f8631j) == null || !bool.booleanValue())) {
            int i6 = c0091p.f2245F;
            String str = c0091p.n;
            if (i6 != -1 && i6 > 2) {
                if (str == null) {
                    if (Build.VERSION.SDK_INT >= 32 && (bVar = pVar.f8629h) != null && bVar.f2414k) {
                        spatializer = (Spatializer) bVar.f2415l;
                        spatializer.getClass();
                        if (F.b.c(spatializer).isAvailable()) {
                            spatializer2 = (Spatializer) pVar.f8629h.f2415l;
                            spatializer2.getClass();
                            if (F.b.c(spatializer2).isEnabled()) {
                                bVar2 = pVar.f8629h;
                                c0079d = pVar.f8630i;
                                bVar2.getClass();
                                i4 = c0091p.f2245F;
                                if (Objects.equals(str, "audio/eac3-joc")) {
                                    if (i4 == 16) {
                                        i4 = 12;
                                    }
                                } else if (Objects.equals(str, "audio/iamf")) {
                                    if (i4 == -1) {
                                        i4 = 6;
                                    }
                                } else if (Objects.equals(str, "audio/ac4") && (i4 == 18 || i4 == 21)) {
                                    i4 = 24;
                                }
                                iR = G.r(i4);
                                if (iR == 0) {
                                    zCanBeSpatialized = false;
                                } else {
                                    channelMask = new AudioFormat.Builder().setEncoding(2).setChannelMask(iR);
                                    i5 = c0091p.f2246G;
                                    if (i5 != -1) {
                                        channelMask.setSampleRate(i5);
                                    }
                                    Spatializer spatializer3 = (Spatializer) bVar2.f2415l;
                                    spatializer3.getClass();
                                    zCanBeSpatialized = F.b.c(spatializer3).canBeSpatialized(c0079d.a(), channelMask.build());
                                }
                                if (zCanBeSpatialized) {
                                }
                            }
                        }
                    }
                    return false;
                }
                switch (str) {
                    case "audio/eac3-joc":
                    case "audio/ac3":
                    case "audio/ac4":
                    case "audio/eac3":
                        if (Build.VERSION.SDK_INT >= 32 && (bVar3 = pVar.f8629h) != null && bVar3.f2414k) {
                        }
                    default:
                        if (Build.VERSION.SDK_INT >= 32) {
                            spatializer = (Spatializer) bVar.f2415l;
                            spatializer.getClass();
                            if (F.b.c(spatializer).isAvailable()) {
                                spatializer2 = (Spatializer) pVar.f8629h.f2415l;
                                spatializer2.getClass();
                                if (F.b.c(spatializer2).isEnabled()) {
                                    bVar2 = pVar.f8629h;
                                    c0079d = pVar.f8630i;
                                    bVar2.getClass();
                                    i4 = c0091p.f2245F;
                                    if (Objects.equals(str, "audio/eac3-joc")) {
                                        if (i4 == 16) {
                                            i4 = 12;
                                        }
                                    } else if (Objects.equals(str, "audio/iamf")) {
                                        if (i4 == -1) {
                                            i4 = 6;
                                        }
                                    } else if (Objects.equals(str, "audio/ac4")) {
                                        i4 = 24;
                                    }
                                    iR = G.r(i4);
                                    if (iR == 0) {
                                        zCanBeSpatialized = false;
                                    } else {
                                        channelMask = new AudioFormat.Builder().setEncoding(2).setChannelMask(iR);
                                        i5 = c0091p.f2246G;
                                        if (i5 != -1) {
                                            channelMask.setSampleRate(i5);
                                        }
                                        Spatializer spatializer4 = (Spatializer) bVar2.f2415l;
                                        spatializer4.getClass();
                                        zCanBeSpatialized = F.b.c(spatializer4).canBeSpatialized(c0079d.a(), channelMask.build());
                                    }
                                    if (zCanBeSpatialized) {
                                    }
                                }
                            }
                        }
                        return false;
                }
            }
        }
        return true;
    }
}

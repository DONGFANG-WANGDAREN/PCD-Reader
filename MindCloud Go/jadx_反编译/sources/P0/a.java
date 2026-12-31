package P0;

import X.s;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f1371b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f1372c;

    public a(int i4, long j4, long j5) {
        this.f1370a = i4;
        switch (i4) {
            case 2:
                this.f1371b = j4;
                this.f1372c = j5;
                break;
            default:
                this.f1371b = j5;
                this.f1372c = j4;
                break;
        }
    }

    public static long d(long j4, s sVar) {
        long jZ = sVar.z();
        if ((128 & jZ) != 0) {
            return 8589934591L & ((((jZ & 1) << 32) | sVar.B()) + j4);
        }
        return -9223372036854775807L;
    }

    @Override // P0.b
    public final String toString() {
        switch (this.f1370a) {
            case 0:
                return "SCTE-35 PrivateCommand { ptsAdjustment=" + this.f1371b + ", identifier= " + this.f1372c + " }";
            case 1:
                return "SCTE-35 SpliceInsertCommand { programSplicePts=" + this.f1371b + ", programSplicePlaybackPositionUs= " + this.f1372c + " }";
            default:
                return "SCTE-35 TimeSignalCommand { ptsTime=" + this.f1371b + ", playbackPositionUs= " + this.f1372c + " }";
        }
    }

    public a(long j4, long j5, List list) {
        this.f1370a = 1;
        this.f1371b = j4;
        this.f1372c = j5;
        Collections.unmodifiableList(list);
    }
}

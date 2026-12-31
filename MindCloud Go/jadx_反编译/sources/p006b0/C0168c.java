package p006b0;

import X.G;
import java.util.Locale;

/* JADX INFO: renamed from: b0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0168c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4159b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4160c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4161e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4162f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4163h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4164i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4165j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f4166k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f4167l;

    public final String toString() {
        int i4 = this.f4158a;
        int i5 = this.f4159b;
        int i6 = this.f4160c;
        int i7 = this.d;
        int i8 = this.f4161e;
        int i9 = this.f4162f;
        int i10 = this.g;
        int i11 = this.f4163h;
        int i12 = this.f4164i;
        int i13 = this.f4165j;
        long j4 = this.f4166k;
        int i14 = this.f4167l;
        String str = G.f2730a;
        Locale locale = Locale.US;
        return "DecoderCounters {\n decoderInits=" + i4 + ",\n decoderReleases=" + i5 + "\n queuedInputBuffers=" + i6 + "\n skippedInputBuffers=" + i7 + "\n renderedOutputBuffers=" + i8 + "\n skippedOutputBuffers=" + i9 + "\n droppedBuffers=" + i10 + "\n droppedInputBuffers=" + i11 + "\n maxConsecutiveDroppedBuffers=" + i12 + "\n droppedToKeyframeEvents=" + i13 + "\n totalVideoFrameProcessingOffsetUs=" + j4 + "\n videoFrameProcessingOffsetCount=" + i14 + "\n}";
    }
}

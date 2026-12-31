package p043k0;

import android.media.MediaCodec;
import p001a0.d;

/* JADX INFO: loaded from: classes.dex */
public class m extends d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f7162k;

    public m(IllegalStateException illegalStateException, n nVar) {
        StringBuilder sb = new StringBuilder("Decoder failed: ");
        sb.append(nVar == null ? null : nVar.f7163a);
        super(sb.toString(), illegalStateException);
        boolean z4 = illegalStateException instanceof MediaCodec.CodecException;
        if (z4) {
            ((MediaCodec.CodecException) illegalStateException).getDiagnosticInfo();
        }
        this.f7162k = z4 ? ((MediaCodec.CodecException) illegalStateException).getErrorCode() : 0;
    }
}

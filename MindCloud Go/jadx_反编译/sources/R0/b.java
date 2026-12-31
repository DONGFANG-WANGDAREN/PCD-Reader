package R0;

import C1.l;
import java.util.ArrayDeque;
import p104z0.p;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f1491a = new byte[8];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayDeque f1492b = new ArrayDeque();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f1493c = new g();
    public l d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1494e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1495f;
    public long g;

    public final long a(p pVar, int i4) {
        byte[] bArr = this.f1491a;
        pVar.readFully(bArr, 0, i4);
        long j4 = 0;
        for (int i5 = 0; i5 < i4; i5++) {
            j4 = (j4 << 8) | ((long) (bArr[i5] & 255));
        }
        return j4;
    }
}

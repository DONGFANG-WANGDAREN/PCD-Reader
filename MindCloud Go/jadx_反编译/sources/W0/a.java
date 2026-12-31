package W0;

import java.util.List;
import p091v2.I;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I f2562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f2563b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f2564c;
    public final long d;

    public a(long j4, long j5, List list) {
        this.f2562a = I.j(list);
        this.f2563b = j4;
        this.f2564c = j5;
        long j6 = -9223372036854775807L;
        if (j4 != -9223372036854775807L && j5 != -9223372036854775807L) {
            j6 = j4 + j5;
        }
        this.d = j6;
    }
}

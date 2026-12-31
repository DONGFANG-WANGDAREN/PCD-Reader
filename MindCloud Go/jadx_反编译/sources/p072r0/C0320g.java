package p072r0;

import java.io.IOException;
import p000a.a;

/* JADX INFO: renamed from: r0.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0320g extends IOException {
    public C0320g(int i4) {
        this(i4, -9223372036854775807L, -9223372036854775807L);
    }

    public C0320g(int i4, long j4, long j5) {
        String str;
        StringBuilder sb = new StringBuilder("Illegal clipping: ");
        if (i4 != 0) {
            if (i4 == 1) {
                str = "not seekable to start";
            } else if (i4 != 2) {
                str = "unknown";
            } else {
                a.u((j4 == -9223372036854775807L || j5 == -9223372036854775807L) ? false : true);
                str = "start exceeds end. Start time: " + j4 + ", End time: " + j5;
            }
        } else {
            str = "invalid period count";
        }
        sb.append(str);
        super(sb.toString());
    }
}

package p061o3;

import h3.t;
import h3.u;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class b extends u {
    public static final b d = new b();

    @Override // h3.u
    public final Object f(byte b5, ByteBuffer byteBuffer) {
        if (b5 != -127) {
            return super.f(b5, byteBuffer);
        }
        Object objE = e(byteBuffer);
        if (objE == null) {
            return null;
        }
        return c.values()[((Long) objE).intValue()];
    }

    @Override // h3.u
    public final void k(t tVar, Object obj) {
        if (!(obj instanceof c)) {
            super.k(tVar, obj);
        } else {
            tVar.write(129);
            k(tVar, obj == null ? null : Integer.valueOf(((c) obj).f7794k));
        }
    }
}

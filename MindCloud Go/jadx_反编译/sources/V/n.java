package V;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public interface n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ByteBuffer f2450a = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    boolean a();

    boolean b();

    ByteBuffer c();

    void d();

    k e(k kVar);

    void f(ByteBuffer byteBuffer);

    void flush();

    void reset();

    default long g(long j4) {
        return j4;
    }
}

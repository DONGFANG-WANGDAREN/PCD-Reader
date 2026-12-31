package p043k0;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import io.sentry.android.ndk.a;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import p001a0.b;
import p030g3.n;
import p098x0.j;

/* JADX INFO: loaded from: classes.dex */
public interface k {
    MediaFormat B();

    void E();

    ByteBuffer F(int i4);

    void G(Surface surface);

    ByteBuffer J(int i4);

    int P();

    default boolean R(n nVar) {
        return false;
    }

    void S(ArrayList arrayList);

    void a0(ArrayList arrayList);

    void c(int i4, b bVar, long j4, int i5);

    void d(Bundle bundle);

    void f(int i4, int i5, long j4, int i6);

    void flush();

    int g(MediaCodec.BufferInfo bufferInfo);

    void i(long j4, int i4);

    void j(j jVar, Handler handler);

    void l(int i4);

    void release();

    void u(int i4);

    default void y(a aVar) {
        aVar.run();
    }
}

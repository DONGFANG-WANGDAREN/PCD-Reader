package h3;

import android.util.Log;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public final class v implements q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final v f5984b = new v(u.f5981a);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f5985a;

    public v(u uVar) {
        this.f5985a = uVar;
    }

    @Override // h3.q
    public final ByteBuffer a(Object obj) throws IOException {
        t tVar = new t();
        tVar.write(0);
        this.f5985a.k(tVar, obj);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(tVar.size());
        byteBufferAllocateDirect.put(tVar.a(), 0, tVar.size());
        return byteBufferAllocateDirect;
    }

    @Override // h3.q
    public final ByteBuffer b(String str, String str2) throws IOException {
        t tVar = new t();
        tVar.write(1);
        u uVar = this.f5985a;
        uVar.k(tVar, "error");
        uVar.k(tVar, str);
        uVar.k(tVar, null);
        uVar.k(tVar, str2);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(tVar.size());
        byteBufferAllocateDirect.put(tVar.a(), 0, tVar.size());
        return byteBufferAllocateDirect;
    }

    @Override // h3.q
    public final ByteBuffer c(String str, String str2, Object obj) throws IOException {
        t tVar = new t();
        tVar.write(1);
        u uVar = this.f5985a;
        uVar.k(tVar, str);
        uVar.k(tVar, str2);
        if (obj instanceof Throwable) {
            uVar.k(tVar, Log.getStackTraceString((Throwable) obj));
        } else {
            uVar.k(tVar, obj);
        }
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(tVar.size());
        byteBufferAllocateDirect.put(tVar.a(), 0, tVar.size());
        return byteBufferAllocateDirect;
    }

    @Override // h3.q
    public final ByteBuffer d(m mVar) {
        t tVar = new t();
        String str = mVar.f5976a;
        u uVar = this.f5985a;
        uVar.k(tVar, str);
        uVar.k(tVar, mVar.f5977b);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(tVar.size());
        byteBufferAllocateDirect.put(tVar.a(), 0, tVar.size());
        return byteBufferAllocateDirect;
    }

    @Override // h3.q
    public final m e(ByteBuffer byteBuffer) {
        byteBuffer.order(ByteOrder.nativeOrder());
        u uVar = this.f5985a;
        Object objE = uVar.e(byteBuffer);
        Object objE2 = uVar.e(byteBuffer);
        if (!(objE instanceof String) || byteBuffer.hasRemaining()) {
            throw new IllegalArgumentException("Method call corrupted");
        }
        return new m((String) objE, objE2);
    }

    @Override // h3.q
    public final Object f(ByteBuffer byteBuffer) {
        byteBuffer.order(ByteOrder.nativeOrder());
        byte b5 = byteBuffer.get();
        u uVar = this.f5985a;
        if (b5 != 0) {
            if (b5 == 1) {
            }
            throw new IllegalArgumentException("Envelope corrupted");
        }
        Object objE = uVar.e(byteBuffer);
        if (!byteBuffer.hasRemaining()) {
            return objE;
        }
        Object objE2 = uVar.e(byteBuffer);
        Object objE3 = uVar.e(byteBuffer);
        Object objE4 = uVar.e(byteBuffer);
        if ((objE2 instanceof String) && ((objE3 == null || (objE3 instanceof String)) && !byteBuffer.hasRemaining())) {
            throw new i((String) objE2, (String) objE3, objE4);
        }
        throw new IllegalArgumentException("Envelope corrupted");
    }
}

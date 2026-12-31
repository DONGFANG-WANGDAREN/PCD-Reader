package V;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public abstract class o implements n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k f2451b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public k f2452c;
    public k d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public k f2453e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ByteBuffer f2454f;
    public ByteBuffer g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2455h;

    public o() {
        ByteBuffer byteBuffer = n.f2450a;
        this.f2454f = byteBuffer;
        this.g = byteBuffer;
        k kVar = k.f2444e;
        this.d = kVar;
        this.f2453e = kVar;
        this.f2451b = kVar;
        this.f2452c = kVar;
    }

    @Override // V.n
    public boolean a() {
        return this.f2453e != k.f2444e;
    }

    @Override // V.n
    public boolean b() {
        return this.f2455h && this.g == n.f2450a;
    }

    @Override // V.n
    public ByteBuffer c() {
        ByteBuffer byteBuffer = this.g;
        this.g = n.f2450a;
        return byteBuffer;
    }

    @Override // V.n
    public final void d() {
        this.f2455h = true;
        j();
    }

    @Override // V.n
    public final k e(k kVar) {
        this.d = kVar;
        this.f2453e = h(kVar);
        return a() ? this.f2453e : k.f2444e;
    }

    @Override // V.n
    public final void flush() {
        this.g = n.f2450a;
        this.f2455h = false;
        this.f2451b = this.d;
        this.f2452c = this.f2453e;
        i();
    }

    public abstract k h(k kVar);

    public final ByteBuffer l(int i4) {
        if (this.f2454f.capacity() < i4) {
            this.f2454f = ByteBuffer.allocateDirect(i4).order(ByteOrder.nativeOrder());
        } else {
            this.f2454f.clear();
        }
        ByteBuffer byteBuffer = this.f2454f;
        this.g = byteBuffer;
        return byteBuffer;
    }

    @Override // V.n
    public final void reset() {
        ByteBuffer byteBuffer = n.f2450a;
        this.g = byteBuffer;
        this.f2455h = false;
        this.f2454f = byteBuffer;
        k kVar = k.f2444e;
        this.d = kVar;
        this.f2453e = kVar;
        this.f2451b = kVar;
        this.f2452c = kVar;
        k();
    }

    public void i() {
    }

    public void j() {
    }

    public void k() {
    }
}

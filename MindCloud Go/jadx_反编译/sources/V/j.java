package V;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import p091v2.I;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I f2441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f2442b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ByteBuffer[] f2443c = new ByteBuffer[0];
    public boolean d;

    public j(I i4) {
        this.f2441a = i4;
        k kVar = k.f2444e;
        this.d = false;
    }

    public final void a() {
        l lVar = l.f2448b;
        ArrayList arrayList = this.f2442b;
        arrayList.clear();
        this.d = false;
        long jG = lVar.f2449a;
        int i4 = 0;
        while (true) {
            I i5 = this.f2441a;
            if (i4 >= i5.size()) {
                break;
            }
            n nVar = (n) i5.get(i4);
            new l(jG);
            nVar.flush();
            if (nVar.a()) {
                jG = nVar.g(jG);
                p000a.a.u(jG >= 0);
                arrayList.add(nVar);
            }
            i4++;
        }
        this.f2443c = new ByteBuffer[arrayList.size()];
        for (int i6 = 0; i6 <= b(); i6++) {
            this.f2443c[i6] = ((n) arrayList.get(i6)).c();
        }
    }

    public final int b() {
        return this.f2443c.length - 1;
    }

    public final boolean c() {
        return this.d && ((n) this.f2442b.get(b())).b() && !this.f2443c[b()].hasRemaining();
    }

    public final boolean d() {
        return !this.f2442b.isEmpty();
    }

    public final void e(ByteBuffer byteBuffer) {
        boolean z4;
        for (boolean z5 = true; z5; z5 = z4) {
            z4 = false;
            for (int i4 = 0; i4 <= b(); i4++) {
                if (!this.f2443c[i4].hasRemaining()) {
                    ArrayList arrayList = this.f2442b;
                    n nVar = (n) arrayList.get(i4);
                    if (!nVar.b()) {
                        ByteBuffer byteBuffer2 = i4 > 0 ? this.f2443c[i4 - 1] : byteBuffer.hasRemaining() ? byteBuffer : n.f2450a;
                        long jRemaining = byteBuffer2.remaining();
                        nVar.f(byteBuffer2);
                        this.f2443c[i4] = nVar.c();
                        z4 |= jRemaining - ((long) byteBuffer2.remaining()) > 0 || this.f2443c[i4].hasRemaining();
                    } else if (!this.f2443c[i4].hasRemaining() && i4 < b()) {
                        ((n) arrayList.get(i4 + 1)).d();
                    }
                }
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        I i4 = this.f2441a;
        if (i4.size() != jVar.f2441a.size()) {
            return false;
        }
        for (int i5 = 0; i5 < i4.size(); i5++) {
            if (i4.get(i5) != jVar.f2441a.get(i5)) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return this.f2441a.hashCode();
    }
}

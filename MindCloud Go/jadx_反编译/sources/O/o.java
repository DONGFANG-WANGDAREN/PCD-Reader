package O;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class o {
    public static final ThreadLocal d = new ThreadLocal();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B2.b f1327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile int f1328c = 0;

    public o(B2.b bVar, int i4) {
        this.f1327b = bVar;
        this.f1326a = i4;
    }

    public final int a(int i4) {
        P.a aVarB = b();
        int iA = aVarB.a(16);
        if (iA == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = (ByteBuffer) aVarB.d;
        int i5 = iA + aVarB.f322a;
        return byteBuffer.getInt((i4 * 4) + byteBuffer.getInt(i5) + i5 + 4);
    }

    public final P.a b() {
        ThreadLocal threadLocal = d;
        P.a aVar = (P.a) threadLocal.get();
        if (aVar == null) {
            aVar = new P.a();
            threadLocal.set(aVar);
        }
        P.b bVar = (P.b) this.f1327b.f162l;
        int iA = bVar.a(6);
        if (iA != 0) {
            int i4 = iA + bVar.f322a;
            int i5 = (this.f1326a * 4) + ((ByteBuffer) bVar.d).getInt(i4) + i4 + 4;
            int i6 = ((ByteBuffer) bVar.d).getInt(i5) + i5;
            ByteBuffer byteBuffer = (ByteBuffer) bVar.d;
            aVar.d = byteBuffer;
            if (byteBuffer != null) {
                aVar.f322a = i6;
                int i7 = i6 - byteBuffer.getInt(i6);
                aVar.f323b = i7;
                aVar.f324c = ((ByteBuffer) aVar.d).getShort(i7);
                return aVar;
            }
            aVar.f322a = 0;
            aVar.f323b = 0;
            aVar.f324c = 0;
        }
        return aVar;
    }

    public final String toString() {
        int i4;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        P.a aVarB = b();
        int iA = aVarB.a(4);
        sb.append(Integer.toHexString(iA != 0 ? ((ByteBuffer) aVarB.d).getInt(iA + aVarB.f322a) : 0));
        sb.append(", codepoints:");
        P.a aVarB2 = b();
        int iA2 = aVarB2.a(16);
        if (iA2 != 0) {
            int i5 = iA2 + aVarB2.f322a;
            i4 = ((ByteBuffer) aVarB2.d).getInt(((ByteBuffer) aVarB2.d).getInt(i5) + i5);
        } else {
            i4 = 0;
        }
        for (int i6 = 0; i6 < i4; i6++) {
            sb.append(Integer.toHexString(a(i6)));
            sb.append(" ");
        }
        return sb.toString();
    }
}

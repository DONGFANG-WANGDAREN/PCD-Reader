package K;

import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class Z extends Q {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(Object obj, B3.c cVar) throws IOException {
        Y y;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        if (cVar instanceof Y) {
            y = (Y) cVar;
            int i4 = y.f771r;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                y.f771r = i4 - Integer.MIN_VALUE;
            } else {
                y = new Y(this, cVar);
            }
        } else {
            y = new Y(this, cVar);
        }
        Object obj2 = y.f769p;
        A3.a aVar = A3.a.f67k;
        int i5 = y.f771r;
        p097w3.h hVar = p097w3.h.f9088a;
        if (i5 == 0) {
            p095w1.g.n(obj2);
            if (this.f746b.get()) {
                throw new IllegalStateException("This scope has already been closed.");
            }
            FileOutputStream fileOutputStream3 = new FileOutputStream(this.f745a);
            try {
                N.h hVar2 = N.h.f1252a;
                m0 m0Var = new m0(fileOutputStream3);
                y.n = fileOutputStream3;
                y.f768o = fileOutputStream3;
                y.f771r = 1;
                hVar2.b(obj, m0Var);
                if (hVar == aVar) {
                    return aVar;
                }
                fileOutputStream2 = fileOutputStream3;
                fileOutputStream = fileOutputStream2;
            } catch (Throwable th) {
                th = th;
                fileOutputStream = fileOutputStream3;
                throw th;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fileOutputStream2 = y.f768o;
            fileOutputStream = y.n;
            try {
                p095w1.g.n(obj2);
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    k2.a.i(fileOutputStream, th);
                    throw th3;
                }
            }
        }
        fileOutputStream2.getFD().sync();
        k2.a.i(fileOutputStream, null);
        return hVar;
    }
}

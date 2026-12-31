package K;

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class Q implements InterfaceC0025a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f746b = new AtomicBoolean(false);

    public Q(File file) {
        this.f745a = file;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v9, types: [K.Q] */
    /* JADX WARN: Type inference failed for: r9v0, types: [K.Q, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [K.Q] */
    public static Object a(Q q4, B3.c cVar) throws IOException {
        P p2;
        Throwable th;
        Closeable closeable;
        FileInputStream fileInputStream;
        Throwable th2;
        if (cVar instanceof P) {
            p2 = (P) cVar;
            int i4 = p2.f744r;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                p2.f744r = i4 - Integer.MIN_VALUE;
            } else {
                p2 = new P(q4, cVar);
            }
        } else {
            p2 = new P(q4, cVar);
        }
        Object obj = p2.f742p;
        A3.a aVar = A3.a.f67k;
        ?? r4 = p2.f744r;
        N.h hVar = N.h.f1252a;
        boolean z4 = true;
        try {
            if (r4 != 0) {
                if (r4 == 1) {
                    fileInputStream = p2.f741o;
                    r4 = (Q) p2.n;
                    try {
                        p095w1.g.n(obj);
                        k2.a.i(fileInputStream, null);
                        return obj;
                    } catch (Throwable th3) {
                        th2 = th3;
                        try {
                            throw th2;
                        } catch (Throwable th4) {
                            k2.a.i(fileInputStream, th2);
                            throw th4;
                        }
                    }
                }
                if (r4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                closeable = (Closeable) p2.n;
                try {
                    p095w1.g.n(obj);
                    k2.a.i(closeable, null);
                    return obj;
                } catch (Throwable th5) {
                    th = th5;
                    try {
                        throw th;
                    } catch (Throwable th6) {
                        k2.a.i(closeable, th);
                        throw th6;
                    }
                }
            }
            p095w1.g.n(obj);
            if (q4.f746b.get()) {
                throw new IllegalStateException("This scope has already been closed.");
            }
            try {
                FileInputStream fileInputStream2 = new FileInputStream(q4.f745a);
                try {
                    p2.n = q4;
                    p2.f741o = fileInputStream2;
                    p2.f744r = 1;
                    N.b bVarA = hVar.a(fileInputStream2);
                    if (bVarA != aVar) {
                        fileInputStream = fileInputStream2;
                        obj = bVarA;
                        k2.a.i(fileInputStream, null);
                        return obj;
                    }
                } catch (Throwable th7) {
                    r4 = q4;
                    fileInputStream = fileInputStream2;
                    th2 = th7;
                    throw th2;
                }
            } catch (FileNotFoundException unused) {
                if (!q4.f745a.exists()) {
                    return new N.b(z4);
                }
                FileInputStream fileInputStream3 = new FileInputStream(q4.f745a);
                try {
                    p2.n = fileInputStream3;
                    p2.f741o = null;
                    p2.f744r = 2;
                    N.b bVarA2 = hVar.a(fileInputStream3);
                    if (bVarA2 != aVar) {
                        obj = bVarA2;
                        closeable = fileInputStream3;
                        k2.a.i(closeable, null);
                        return obj;
                    }
                } catch (Throwable th8) {
                    th = th8;
                    closeable = fileInputStream3;
                    throw th;
                }
            }
            return aVar;
        } catch (FileNotFoundException unused2) {
            q4 = r4;
        }
    }

    @Override // K.InterfaceC0025a
    public final void close() {
        this.f746b.set(true);
    }
}

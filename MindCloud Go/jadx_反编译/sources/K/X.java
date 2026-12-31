package K;

import E.AbstractC0009j;
import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class X implements InterfaceC0025a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f764a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j0 f765b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final T f766c;
    public final AtomicBoolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c4.c f767e;

    public X(File file, j0 j0Var, T t4) {
        K3.i.e(j0Var, "coordinator");
        this.f764a = file;
        this.f765b = j0Var;
        this.f766c = t4;
        this.d = new AtomicBoolean(false);
        this.f767e = new c4.c();
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0070 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0072  */
    /* JADX WARN: Code duplicated, block: B:33:0x0078 A[Catch: all -> 0x0079, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0079, blocks: (B:33:0x0078, B:42:0x0089, B:41:0x0086, B:38:0x0081), top: B:52:0x0020, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0091  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12, types: [K.X] */
    /* JADX WARN: Type inference failed for: r0v13, types: [K.X] */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v2, types: [K.V, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [K.X] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r7v0, types: [K.q] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v15, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v8 */
    public final Object a(C0041q c0041q, B3.c cVar) throws Throwable {
        ?? v4;
        Throwable th;
        Q q4;
        ?? r7;
        ?? r4;
        if (cVar instanceof V) {
            V v5 = (V) cVar;
            int i4 = v5.f757s;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                v5.f757s = i4 - Integer.MIN_VALUE;
                v4 = v5;
            } else {
                v4 = new V(this, cVar);
            }
        } else {
            v4 = new V(this, cVar);
        }
        Object obj = v4.f755q;
        A3.a aVar = A3.a.f67k;
        int i5 = v4.f757s;
        try {
            if (i5 != 0) {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c0041q = v4.f754p;
                q4 = v4.f753o;
                v4 = v4.n;
                try {
                    p095w1.g.n(obj);
                    r4 = v4;
                    r7 = c0041q;
                    try {
                        q4.close();
                        th = null;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    if (th == null) {
                        throw th;
                    }
                    if (r7 != 0) {
                        r4.f767e.e(null);
                    }
                    return obj;
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        q4.close();
                    } catch (Throwable th4) {
                        p093w.j.a(th, th4);
                    }
                    throw th;
                }
            }
            p095w1.g.n(obj);
            if (this.d.get()) {
                throw new IllegalStateException("StorageConnection has already been disposed.");
            }
            boolean zD = this.f767e.d();
            try {
                Q q5 = new Q(this.f764a);
                try {
                    Boolean boolValueOf = Boolean.valueOf(zD);
                    v4.n = this;
                    v4.f753o = q5;
                    v4.f754p = zD;
                    v4.f757s = 1;
                    Object objInvoke = c0041q.invoke(q5, boolValueOf, v4);
                    if (objInvoke == aVar) {
                        return aVar;
                    }
                    obj = objInvoke;
                    r7 = zD;
                    r4 = this;
                    q4 = q5;
                    q4.close();
                    th = null;
                    if (th == null) {
                        throw th;
                    }
                    if (r7 != 0) {
                        r4.f767e.e(null);
                    }
                    return obj;
                } catch (Throwable th5) {
                    th = th5;
                    c0041q = zD;
                    v4 = this;
                    q4 = q5;
                    q4.close();
                    throw th;
                }
            } catch (Throwable th6) {
                th = th6;
                c0041q = zD;
                v4 = this;
                if (c0041q != 0) {
                    v4.f767e.e(null);
                }
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
            if (c0041q != 0) {
                v4.f767e.e(null);
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00db A[Catch: all -> 0x0116, IOException -> 0x0118, TRY_ENTER, TryCatch #0 {IOException -> 0x0118, blocks: (B:43:0x00db, B:45:0x00e1, B:47:0x00e9, B:51:0x00f5, B:52:0x0115, B:48:0x00ee, B:59:0x0123, B:66:0x0130, B:65:0x012d), top: B:76:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00e1 A[Catch: all -> 0x0116, IOException -> 0x0118, TryCatch #0 {IOException -> 0x0118, blocks: (B:43:0x00db, B:45:0x00e1, B:47:0x00e9, B:51:0x00f5, B:52:0x0115, B:48:0x00ee, B:59:0x0123, B:66:0x0130, B:65:0x012d), top: B:76:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00e9 A[Catch: all -> 0x0116, IOException -> 0x0118, TryCatch #0 {IOException -> 0x0118, blocks: (B:43:0x00db, B:45:0x00e1, B:47:0x00e9, B:51:0x00f5, B:52:0x0115, B:48:0x00ee, B:59:0x0123, B:66:0x0130, B:65:0x012d), top: B:76:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00ee A[Catch: all -> 0x0116, IOException -> 0x0118, TryCatch #0 {IOException -> 0x0118, blocks: (B:43:0x00db, B:45:0x00e1, B:47:0x00e9, B:51:0x00f5, B:52:0x0115, B:48:0x00ee, B:59:0x0123, B:66:0x0130, B:65:0x012d), top: B:76:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f5 A[Catch: all -> 0x0116, IOException -> 0x0118, TryCatch #0 {IOException -> 0x0118, blocks: (B:43:0x00db, B:45:0x00e1, B:47:0x00e9, B:51:0x00f5, B:52:0x0115, B:48:0x00ee, B:59:0x0123, B:66:0x0130, B:65:0x012d), top: B:76:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0123 A[Catch: all -> 0x0116, IOException -> 0x0118, TRY_ENTER, TRY_LEAVE, TryCatch #0 {IOException -> 0x0118, blocks: (B:43:0x00db, B:45:0x00e1, B:47:0x00e9, B:51:0x00f5, B:52:0x0115, B:48:0x00ee, B:59:0x0123, B:66:0x0130, B:65:0x012d), top: B:76:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Instruction removed from duplicated block: B:51:0x00f5, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    public final Object b(N n, B3.c cVar) throws IOException {
        W w4;
        File file;
        X x;
        c4.a aVar;
        Function2 function2;
        Z z4;
        Throwable th;
        Z z5;
        File file2;
        X x4;
        File file3;
        boolean zRenameTo;
        if (cVar instanceof W) {
            w4 = (W) cVar;
            int i4 = w4.f763t;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                w4.f763t = i4 - Integer.MIN_VALUE;
            } else {
                w4 = new W(this, cVar);
            }
        } else {
            w4 = new W(this, cVar);
        }
        Object obj = w4.f761r;
        A3.a aVar2 = A3.a.f67k;
        ?? r4 = w4.f763t;
        try {
            try {
                try {
                    try {
                        if (r4 == 0) {
                            p095w1.g.n(obj);
                            if (this.d.get()) {
                                throw new IllegalStateException("StorageConnection has already been disposed.");
                            }
                            File file4 = this.f764a;
                            File parentFile = file4.getCanonicalFile().getParentFile();
                            if (parentFile != null) {
                                parentFile.mkdirs();
                                if (!parentFile.isDirectory()) {
                                    throw new IOException("Unable to create parent directories of " + file4);
                                }
                            }
                            w4.n = this;
                            w4.f758o = n;
                            c4.c cVar2 = this.f767e;
                            w4.f759p = cVar2;
                            w4.f763t = 1;
                            if (cVar2.c(w4) != aVar2) {
                                x = this;
                                aVar = cVar2;
                                function2 = n;
                            }
                            return aVar2;
                        }
                        if (r4 != 1) {
                            if (r4 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            z5 = w4.f760q;
                            File file5 = (File) w4.f759p;
                            aVar = (c4.a) w4.f758o;
                            x4 = w4.n;
                            try {
                                p095w1.g.n(obj);
                                file2 = file5;
                                try {
                                    z5.close();
                                    th = null;
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                                if (th == null) {
                                    throw th;
                                }
                                if (file2.exists()) {
                                    file3 = x4.f764a;
                                    if (Build.VERSION.SDK_INT >= 26) {
                                        zRenameTo = AbstractC0009j.l(file2, file3);
                                    } else {
                                        zRenameTo = file2.renameTo(file3);
                                    }
                                    if (zRenameTo) {
                                        throw new IOException("Unable to rename " + file2 + " to " + x4.f764a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                    }
                                }
                                ((c4.c) aVar).e(null);
                                return p097w3.h.f9088a;
                            } catch (Throwable th3) {
                                th = th3;
                                try {
                                    z5.close();
                                } catch (Throwable th4) {
                                    p093w.j.a(th, th4);
                                }
                                throw th;
                            }
                        }
                        c4.a aVar3 = (c4.a) w4.f759p;
                        Function2 function3 = (Function2) w4.f758o;
                        x = w4.n;
                        p095w1.g.n(obj);
                        aVar = aVar3;
                        function2 = function3;
                        w4.n = x;
                        w4.f758o = aVar;
                        w4.f759p = file;
                        w4.f760q = z4;
                        w4.f763t = 2;
                        if (function2.invoke(z4, w4) != aVar2) {
                            file2 = file;
                            x4 = x;
                            z5 = z4;
                            z5.close();
                            th = null;
                            if (th == null) {
                                throw th;
                            }
                            if (file2.exists()) {
                                file3 = x4.f764a;
                                if (Build.VERSION.SDK_INT >= 26) {
                                    zRenameTo = AbstractC0009j.l(file2, file3);
                                } else {
                                    zRenameTo = file2.renameTo(file3);
                                }
                                if (zRenameTo) {
                                    throw new IOException("Unable to rename " + file2 + " to " + x4.f764a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                }
                            }
                            ((c4.c) aVar).e(null);
                            return p097w3.h.f9088a;
                        }
                        return aVar2;
                    } catch (Throwable th5) {
                        th = th5;
                        z5 = z4;
                        z5.close();
                        throw th;
                    }
                    z4 = new Z(file);
                } catch (IOException e5) {
                    e = e5;
                    if (file.exists()) {
                        file.delete();
                    }
                    throw e;
                }
                file = new File(x.f764a.getAbsolutePath() + ".tmp");
            } catch (IOException e6) {
                e = e6;
                file = aVar2;
            }
        } catch (Throwable th6) {
            ((c4.c) r4).e(null);
            throw th6;
        }
    }

    @Override // K.InterfaceC0025a
    public final void close() {
        this.d.set(true);
        this.f766c.invoke();
    }
}

package g4;

import T3.o;
import U3.AbstractC0121v;
import U3.B;
import U3.InterfaceC0119t;
import Z3.n;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URL;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class j extends B3.h implements Function2 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ h4.d f5744o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ k f5745p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ k f5746q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ long f5747r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(h4.d dVar, k kVar, k kVar2, long j4, p106z3.c cVar) {
        super(2, cVar);
        this.f5744o = dVar;
        this.f5745p = kVar;
        this.f5746q = kVar2;
        this.f5747r = j4;
    }

    @Override // B3.a
    public final p106z3.c c(Object obj, p106z3.c cVar) {
        return new j(this.f5744o, this.f5745p, this.f5746q, this.f5747r, cVar);
    }

    @Override // B3.a
    public final Object f(Object obj) throws IOException {
        A3.a aVar = A3.a.f67k;
        p095w1.g.n(obj);
        h4.d dVar = this.f5744o;
        String absolutePath = dVar.f5990a;
        if (!dVar.f5991b) {
            URL url = URI.create(absolutePath).toURL();
            K3.i.d(url, "toURL(...)");
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            InputStream inputStreamOpenStream = url.openStream();
            try {
                byte[] bArr = new byte[4096];
                while (true) {
                    int i4 = inputStreamOpenStream.read(bArr);
                    Integer numValueOf = Integer.valueOf(i4);
                    if (i4 <= 0) {
                        numValueOf = null;
                    }
                    if (numValueOf == null) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, numValueOf.intValue());
                }
                inputStreamOpenStream.close();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                K3.i.d(byteArray, "toByteArray(...)");
                File fileCreateTempFile = File.createTempFile("sound", "");
                FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
                try {
                    fileOutputStream.write(byteArray);
                    fileCreateTempFile.deleteOnExit();
                    fileOutputStream.close();
                    absolutePath = fileCreateTempFile.getAbsolutePath();
                    K3.i.d(absolutePath, "getAbsolutePath(...)");
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        k2.a.i(fileOutputStream, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    k2.a.i(inputStreamOpenStream, th3);
                    throw th4;
                }
            }
        } else if (o.i0(absolutePath, "file://")) {
            absolutePath = absolutePath.substring(7);
            K3.i.d(absolutePath, "substring(...)");
        }
        String str = absolutePath;
        k kVar = this.f5745p;
        Z3.c cVar = kVar.f5750m;
        b4.e eVar = B.f2342a;
        AbstractC0121v.g(cVar, n.f3308a, new i(kVar, str, this.f5746q, this.f5744o, this.f5747r, null), 2);
        return p097w3.h.f9088a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws IOException {
        j jVar = (j) c((InterfaceC0119t) obj, (p106z3.c) obj2);
        p097w3.h hVar = p097w3.h.f9088a;
        jVar.f(hVar);
        return hVar;
    }
}

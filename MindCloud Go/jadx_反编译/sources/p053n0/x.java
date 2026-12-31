package p053n0;

import android.os.Handler;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import p000a.a;
import p017d2.j;
import p039j0.f;
import p091v2.I;
import p095w1.g;
import v0.k;

/* JADX INFO: loaded from: classes.dex */
public final class x implements k {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final DataInputStream f7494k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final f f7495l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public volatile boolean f7496m;
    public final /* synthetic */ z n;

    public x(z zVar, InputStream inputStream) {
        this.n = zVar;
        this.f7494k = new DataInputStream(inputStream);
        f fVar = new f();
        fVar.f6870c = new ArrayList();
        fVar.f6868a = 1;
        this.f7495l = fVar;
    }

    @Override // v0.k
    public final void e() {
        this.f7496m = true;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00a3  */
    @Override // v0.k
    public final void load() throws IOException {
        String str;
        while (!this.f7496m) {
            byte b5 = this.f7494k.readByte();
            if (b5 == 36) {
                int unsignedByte = this.f7494k.readUnsignedByte();
                int unsignedShort = this.f7494k.readUnsignedShort();
                byte[] bArr = new byte[unsignedShort];
                this.f7494k.readFully(bArr, 0, unsignedShort);
                H h5 = (H) this.n.f7503m.get(Integer.valueOf(unsignedByte));
                if (h5 != null && !this.n.f7505p) {
                    h5.f7374o.add(bArr);
                }
            } else if (this.n.f7505p) {
                continue;
            } else {
                j jVar = this.n.f7501k;
                f fVar = this.f7495l;
                DataInputStream dataInputStream = this.f7494k;
                fVar.getClass();
                I iA = fVar.a(f.b(b5, dataInputStream));
                while (iA == null) {
                    if (fVar.f6868a == 3) {
                        long j4 = fVar.f6869b;
                        if (j4 <= 0) {
                            throw new IllegalStateException("Expects a greater than zero Content-Length.");
                        }
                        int iC = g.c(j4);
                        a.u(iC != -1);
                        byte[] bArr2 = new byte[iC];
                        dataInputStream.readFully(bArr2, 0, iC);
                        ArrayList arrayList = (ArrayList) fVar.f6870c;
                        a.u(fVar.f6868a == 3);
                        if (iC > 0) {
                            int i4 = iC - 1;
                            if (bArr2[i4] == 10) {
                                if (iC > 1) {
                                    int i5 = iC - 2;
                                    if (bArr2[i5] == 13) {
                                        str = new String(bArr2, 0, i5, z.f7500q);
                                    } else {
                                        str = new String(bArr2, 0, i4, z.f7500q);
                                    }
                                } else {
                                    str = new String(bArr2, 0, i4, z.f7500q);
                                }
                                arrayList.add(str);
                                iA = I.j(arrayList);
                                ((ArrayList) fVar.f6870c).clear();
                                fVar.f6868a = 1;
                                fVar.f6869b = 0L;
                            }
                        }
                        throw new IllegalArgumentException("Message body is empty or does not end with a LF.");
                    }
                    iA = fVar.a(f.b(dataInputStream.readByte(), dataInputStream));
                }
                ((Handler) jVar.f4965l).post(new io.sentry.android.ndk.a(17, jVar, iA));
            }
        }
    }
}

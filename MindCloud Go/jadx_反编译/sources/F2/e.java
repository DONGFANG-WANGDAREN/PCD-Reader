package F2;

import A2.j;
import K3.i;
import W2.u;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.system.ErrnoException;
import android.system.Os;
import android.view.KeyEvent;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import p021e2.s;
import p095w1.g;

/* JADX INFO: loaded from: classes.dex */
public final class e implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f425c;
    public Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f426e;

    public /* synthetic */ e() {
        this.f423a = 3;
    }

    @Override // F2.c
    public boolean a() {
        return ((String) this.d) == null;
    }

    @Override // F2.c
    public byte[] d(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        i.e(bufferInfo, "bufferInfo");
        int i4 = bufferInfo.size;
        byte[] bArr = new byte[i4];
        byteBuffer.get(bArr, bufferInfo.offset, i4);
        return bArr;
    }

    @Override // F2.c
    public int f(MediaFormat mediaFormat) {
        i.e(mediaFormat, "mediaFormat");
        if (this.f424b) {
            throw new IllegalStateException("Container already started");
        }
        if (this.f425c >= 0) {
            throw new IllegalStateException("Track already added");
        }
        this.f425c = 0;
        return 0;
    }

    @Override // F2.c
    public void g(int i4, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) throws ErrnoException, InterruptedIOException {
        i.e(bufferInfo, "bufferInfo");
        if (!this.f424b) {
            throw new IllegalStateException("Container not started");
        }
        int i5 = this.f425c;
        if (i5 < 0) {
            throw new IllegalStateException("No track has been added");
        }
        if (i5 != i4) {
            throw new IllegalStateException(j.i(i4, "Invalid track: "));
        }
        RandomAccessFile randomAccessFile = (RandomAccessFile) this.f426e;
        if (randomAccessFile != null) {
            Os.write(randomAccessFile.getFD(), byteBuffer);
        }
    }

    public e h() {
        s.a("execute parameter required", ((p017d2.i) this.d) != null);
        return new e(this, (p008b2.c[]) this.f426e, this.f424b, this.f425c);
    }

    @Override // F2.c
    public void release() throws IOException {
        RandomAccessFile randomAccessFile = (RandomAccessFile) this.f426e;
        boolean z4 = this.f424b;
        if (z4) {
            if (!z4) {
                throw new IllegalStateException("Container not started");
            }
            this.f424b = false;
            if (randomAccessFile != null) {
                randomAccessFile.close();
                return;
            }
            return;
        }
        if (randomAccessFile != null) {
            try {
                randomAccessFile.close();
            } catch (Throwable th) {
                g.e(th);
            }
        }
    }

    @Override // F2.c
    public void start() {
        if (this.f424b) {
            throw new IllegalStateException("Container already started");
        }
        this.f424b = true;
    }

    public String toString() {
        switch (this.f423a) {
            case 1:
                StringBuilder sb = new StringBuilder(128);
                sb.append("BackStackEntry{");
                sb.append(Integer.toHexString(System.identityHashCode(this)));
                if (this.f425c >= 0) {
                    sb.append(" #");
                    sb.append(this.f425c);
                }
                sb.append("}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public e(e eVar, p008b2.c[] cVarArr, boolean z4, int i4) {
        this.f423a = 4;
        this.f426e = eVar;
        this.d = cVarArr;
        boolean z5 = false;
        if (cVarArr != null && z4) {
            z5 = true;
        }
        this.f424b = z5;
        this.f425c = i4;
    }

    public e(String str) {
        this.f423a = 0;
        this.d = str;
        this.f425c = -1;
        if (str != null) {
            this.f426e = c.b(str);
        }
    }

    public e(S.i iVar) {
        this.f423a = 1;
        iVar.getClass();
        this.d = new ArrayList();
        this.f425c = -1;
        this.f426e = iVar;
    }

    public e(C1.i iVar, KeyEvent keyEvent) {
        this.f423a = 2;
        this.f426e = iVar;
        this.f425c = ((u[]) iVar.f205l).length;
        this.f424b = false;
        this.d = keyEvent;
    }
}

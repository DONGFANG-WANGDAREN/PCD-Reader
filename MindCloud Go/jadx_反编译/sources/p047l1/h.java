package p047l1;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f7307c;
    public final long d;

    public h(int i4, int i5, long j4, long j5) {
        this.f7305a = i4;
        this.f7306b = i5;
        this.f7307c = j4;
        this.d = j5;
    }

    public static h a(File file) throws IOException {
        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
        try {
            h hVar = new h(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
            dataInputStream.close();
            return hVar;
        } catch (Throwable th) {
            try {
                dataInputStream.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    public final void b(File file) throws IOException {
        file.delete();
        DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
        try {
            dataOutputStream.writeInt(this.f7305a);
            dataOutputStream.writeInt(this.f7306b);
            dataOutputStream.writeLong(this.f7307c);
            dataOutputStream.writeLong(this.d);
            dataOutputStream.close();
        } catch (Throwable th) {
            try {
                dataOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof h)) {
            h hVar = (h) obj;
            if (this.f7306b == hVar.f7306b && this.f7307c == hVar.f7307c && this.f7305a == hVar.f7305a && this.d == hVar.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f7306b), Long.valueOf(this.f7307c), Integer.valueOf(this.f7305a), Long.valueOf(this.d));
    }
}

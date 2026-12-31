package S;

import android.util.Log;
import java.io.Writer;

/* JADX INFO: loaded from: classes.dex */
public final class l extends Writer {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final StringBuilder f1754l = new StringBuilder(128);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f1753k = "FragmentManager";

    public final void a() {
        StringBuilder sb = this.f1754l;
        if (sb.length() > 0) {
            Log.d(this.f1753k, sb.toString());
            sb.delete(0, sb.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        a();
    }

    @Override // java.io.Writer, java.io.Flushable
    public final void flush() {
        a();
    }

    @Override // java.io.Writer
    public final void write(char[] cArr, int i4, int i5) {
        for (int i6 = 0; i6 < i5; i6++) {
            char c5 = cArr[i4 + i6];
            if (c5 == '\n') {
                a();
            } else {
                this.f1754l.append(c5);
            }
        }
    }
}

package O;

import android.os.Trace;

/* JADX INFO: loaded from: classes.dex */
public final class n implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        try {
            int i4 = A.f.f3a;
            Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
            if (j.f1315j != null) {
                j.a().c();
            }
        } finally {
            int i5 = A.f.f3a;
            Trace.endSection();
        }
    }
}

package Q2;

import M2.f;
import android.content.Intent;
import dev.fluttercommunity.plus.share.SharePlusPendingIntent;
import h3.r;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class d implements r {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public f f1408k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public AtomicBoolean f1409l;

    @Override // h3.r
    public final boolean a(int i4, int i5, Intent intent) {
        f fVar;
        if (i4 != 22643) {
            return false;
        }
        String str = SharePlusPendingIntent.f5015a;
        if (this.f1409l.compareAndSet(false, true) && (fVar = this.f1408k) != null) {
            fVar.c(str);
            this.f1408k = null;
        }
        return true;
    }

    public final boolean b(f fVar) {
        AtomicBoolean atomicBoolean = this.f1409l;
        if (!atomicBoolean.compareAndSet(true, false)) {
            fVar.b("Share callback error", "prior share-sheet did not call back, did you await it? Maybe use non-result variant", null);
            return false;
        }
        SharePlusPendingIntent.f5015a = "";
        atomicBoolean.set(false);
        this.f1408k = fVar;
        return true;
    }
}

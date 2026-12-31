package p043k0;

import android.media.MediaCodec;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class c extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f7133a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(e eVar, Looper looper) {
        super(looper);
        this.f7133a = eVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        e eVar = this.f7133a;
        int i4 = message.what;
        d dVar = null;
        if (i4 == 1) {
            d dVar2 = (d) message.obj;
            try {
                eVar.f7140k.queueInputBuffer(dVar2.f7134a, 0, dVar2.f7135b, dVar2.d, dVar2.f7137e);
            } catch (RuntimeException e5) {
                AtomicReference atomicReference = eVar.n;
                while (!atomicReference.compareAndSet(null, e5) && atomicReference.get() == null) {
                }
            }
            dVar = dVar2;
        } else if (i4 == 2) {
            d dVar3 = (d) message.obj;
            int i5 = dVar3.f7134a;
            MediaCodec.CryptoInfo cryptoInfo = dVar3.f7136c;
            long j4 = dVar3.d;
            int i6 = dVar3.f7137e;
            try {
                synchronized (e.f7139r) {
                    try {
                        eVar.f7140k.queueSecureInputBuffer(i5, 0, cryptoInfo, j4, i6);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (RuntimeException e6) {
                AtomicReference atomicReference2 = eVar.n;
                while (!atomicReference2.compareAndSet(null, e6) && atomicReference2.get() == null) {
                }
            }
            dVar = dVar3;
        } else if (i4 == 3) {
            eVar.f7143o.c();
        } else if (i4 != 4) {
            AtomicReference atomicReference3 = eVar.n;
            IllegalStateException illegalStateException = new IllegalStateException(String.valueOf(message.what));
            while (!atomicReference3.compareAndSet(null, illegalStateException) && atomicReference3.get() == null) {
            }
        } else {
            try {
                eVar.f7140k.setParameters((Bundle) message.obj);
            } catch (RuntimeException e7) {
                AtomicReference atomicReference4 = eVar.n;
                while (!atomicReference4.compareAndSet(null, e7) && atomicReference4.get() == null) {
                }
            }
        }
        if (dVar != null) {
            ArrayDeque arrayDeque = e.f7138q;
            synchronized (arrayDeque) {
                arrayDeque.add(dVar);
            }
        }
    }
}

package io.sentry.instrumentation.file;

import java.io.Closeable;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements FileIOSpanManager.FileIOCallable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Closeable f6685b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Serializable f6686c;

    public /* synthetic */ c(Closeable closeable, Serializable serializable, int i4) {
        this.f6684a = i4;
        this.f6685b = closeable;
        this.f6686c = serializable;
    }

    @Override // io.sentry.instrumentation.file.FileIOSpanManager.FileIOCallable
    public final Object call() {
        switch (this.f6684a) {
            case 0:
                return ((SentryFileInputStream) this.f6685b).lambda$read$1((byte[]) this.f6686c);
            case 1:
                return ((SentryFileInputStream) this.f6685b).lambda$read$0((AtomicInteger) this.f6686c);
            default:
                return ((SentryFileOutputStream) this.f6685b).lambda$write$1((byte[]) this.f6686c);
        }
    }
}

package io.sentry.instrumentation.file;

import java.io.Closeable;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements FileIOSpanManager.FileIOCallable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ byte[] f6681b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f6682c;
    public final /* synthetic */ int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Closeable f6683e;

    public /* synthetic */ b(Closeable closeable, byte[] bArr, int i4, int i5, int i6) {
        this.f6680a = i6;
        this.f6683e = closeable;
        this.f6681b = bArr;
        this.f6682c = i4;
        this.d = i5;
    }

    @Override // io.sentry.instrumentation.file.FileIOSpanManager.FileIOCallable
    public final Object call() {
        switch (this.f6680a) {
            case 0:
                return ((SentryFileInputStream) this.f6683e).lambda$read$2(this.f6681b, this.f6682c, this.d);
            default:
                return ((SentryFileOutputStream) this.f6683e).lambda$write$2(this.f6681b, this.f6682c, this.d);
        }
    }
}

package io.sentry;

import java.io.File;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6706a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f6707b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ISerializer f6708c;
    public final /* synthetic */ Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f6709e;

    public /* synthetic */ p(Attachment attachment, long j4, ISerializer iSerializer, ILogger iLogger) {
        this.d = attachment;
        this.f6707b = j4;
        this.f6708c = iSerializer;
        this.f6709e = iLogger;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f6706a) {
            case 0:
                return SentryEnvelopeItem.lambda$fromProfilingTrace$18((File) this.d, this.f6707b, (ProfilingTraceData) this.f6709e, this.f6708c);
            default:
                return SentryEnvelopeItem.lambda$fromAttachment$12((Attachment) this.d, this.f6707b, this.f6708c, (ILogger) this.f6709e);
        }
    }

    public /* synthetic */ p(File file, long j4, ProfilingTraceData profilingTraceData, ISerializer iSerializer) {
        this.d = file;
        this.f6707b = j4;
        this.f6709e = profilingTraceData;
        this.f6708c = iSerializer;
    }
}

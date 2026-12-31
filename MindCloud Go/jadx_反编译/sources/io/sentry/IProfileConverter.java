package io.sentry;

import io.sentry.protocol.profiling.SentryProfile;

/* JADX INFO: loaded from: classes.dex */
public interface IProfileConverter {
    SentryProfile convertFromFile(String str);
}

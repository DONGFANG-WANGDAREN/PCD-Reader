package io.sentry.util;

import A2.j;
import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;

/* JADX INFO: loaded from: classes.dex */
public class LoadClass {
    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$isClassAvailableLazy$0(String str, ILogger iLogger) {
        return Boolean.valueOf(isClassAvailable(str, iLogger));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$isClassAvailableLazy$1(String str, SentryOptions sentryOptions) {
        return Boolean.valueOf(isClassAvailable(str, sentryOptions));
    }

    public boolean isClassAvailable(String str, ILogger iLogger) {
        return loadClass(str, iLogger) != null;
    }

    public LazyEvaluator<Boolean> isClassAvailableLazy(String str, ILogger iLogger) {
        return new LazyEvaluator<>(new a(this, str, iLogger, 0));
    }

    public Class<?> loadClass(String str, ILogger iLogger) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            if (iLogger == null) {
                return null;
            }
            iLogger.log(SentryLevel.INFO, j.k("Class not available: ", str), new Object[0]);
            return null;
        } catch (UnsatisfiedLinkError e5) {
            if (iLogger == null) {
                return null;
            }
            iLogger.log(SentryLevel.ERROR, "Failed to load (UnsatisfiedLinkError) " + str, e5);
            return null;
        } catch (Throwable th) {
            if (iLogger == null) {
                return null;
            }
            iLogger.log(SentryLevel.ERROR, "Failed to initialize " + str, th);
            return null;
        }
    }

    public boolean isClassAvailable(String str, SentryOptions sentryOptions) {
        return isClassAvailable(str, sentryOptions != null ? sentryOptions.getLogger() : null);
    }

    public LazyEvaluator<Boolean> isClassAvailableLazy(String str, SentryOptions sentryOptions) {
        return new LazyEvaluator<>(new a(this, str, sentryOptions, 1));
    }
}

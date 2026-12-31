package io.sentry;

/* JADX INFO: loaded from: classes.dex */
public interface JsonDeserializer<T> {
    T deserialize(ObjectReader objectReader, ILogger iLogger);
}

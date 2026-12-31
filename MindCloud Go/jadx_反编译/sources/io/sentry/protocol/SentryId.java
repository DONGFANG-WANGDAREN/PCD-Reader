package io.sentry.protocol;

import A2.j;
import io.sentry.ILogger;
import io.sentry.JsonDeserializer;
import io.sentry.JsonSerializable;
import io.sentry.ObjectReader;
import io.sentry.ObjectWriter;
import io.sentry.util.LazyEvaluator;
import io.sentry.util.StringUtils;
import io.sentry.util.UUIDStringUtils;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class SentryId implements JsonSerializable {
    public static final SentryId EMPTY_ID = new SentryId(StringUtils.PROPER_NIL_UUID.replace("-", ""));
    private final LazyEvaluator<String> lazyStringValue;

    public static final class Deserializer implements JsonDeserializer<SentryId> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // io.sentry.JsonDeserializer
        public SentryId deserialize(ObjectReader objectReader, ILogger iLogger) {
            return new SentryId(objectReader.nextString());
        }
    }

    public SentryId() {
        this((UUID) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$new$0(UUID uuid) {
        return lambda$new$1(UUIDStringUtils.toSentryIdString(uuid));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$new$2(String str) {
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: normalize, reason: merged with bridge method [inline-methods] */
    public String lambda$new$1(String str) {
        return StringUtils.normalizeUUID(str).replace("-", "");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || SentryId.class != obj.getClass()) {
            return false;
        }
        return this.lazyStringValue.getValue().equals(((SentryId) obj).lazyStringValue.getValue());
    }

    public int hashCode() {
        return this.lazyStringValue.getValue().hashCode();
    }

    @Override // io.sentry.JsonSerializable
    public void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.value(toString());
    }

    public String toString() {
        return this.lazyStringValue.getValue();
    }

    public SentryId(final UUID uuid) {
        if (uuid == null) {
            this.lazyStringValue = new LazyEvaluator<>(new b());
        } else {
            final int i4 = 0;
            this.lazyStringValue = new LazyEvaluator<>(new LazyEvaluator.Evaluator(this) { // from class: io.sentry.protocol.a

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ SentryId f6713b;

                {
                    this.f6713b = this;
                }

                @Override // io.sentry.util.LazyEvaluator.Evaluator
                public final Object evaluate() {
                    switch (i4) {
                        case 0:
                            return this.f6713b.lambda$new$0((UUID) uuid);
                        default:
                            return this.f6713b.lambda$new$1((String) uuid);
                    }
                }
            });
        }
    }

    public SentryId(String str) {
        final String strNormalizeUUID = StringUtils.normalizeUUID(str);
        if (strNormalizeUUID.length() != 32 && strNormalizeUUID.length() != 36) {
            throw new IllegalArgumentException(j.k("String representation of SentryId has either 32 (UUID no dashes) or 36 characters long (completed UUID). Received: ", str));
        }
        if (strNormalizeUUID.length() == 36) {
            final int i4 = 1;
            this.lazyStringValue = new LazyEvaluator<>(new LazyEvaluator.Evaluator(this) { // from class: io.sentry.protocol.a

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ SentryId f6713b;

                {
                    this.f6713b = this;
                }

                @Override // io.sentry.util.LazyEvaluator.Evaluator
                public final Object evaluate() {
                    switch (i4) {
                        case 0:
                            return this.f6713b.lambda$new$0((UUID) strNormalizeUUID);
                        default:
                            return this.f6713b.lambda$new$1((String) strNormalizeUUID);
                    }
                }
            });
        } else {
            this.lazyStringValue = new LazyEvaluator<>(new LazyEvaluator.Evaluator() { // from class: io.sentry.protocol.c
                @Override // io.sentry.util.LazyEvaluator.Evaluator
                public final Object evaluate() {
                    return SentryId.lambda$new$2(strNormalizeUUID);
                }
            });
        }
    }
}

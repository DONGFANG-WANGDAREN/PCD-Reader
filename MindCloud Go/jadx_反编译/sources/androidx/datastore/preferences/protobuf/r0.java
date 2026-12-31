package androidx.datastore.preferences.protobuf;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public enum r0 {
    INT(0),
    LONG(0L),
    FLOAT(Float.valueOf(0.0f)),
    DOUBLE(Double.valueOf(0.0d)),
    BOOLEAN(Boolean.FALSE),
    STRING(""),
    BYTE_STRING(C0143g.f3716m),
    ENUM(null),
    MESSAGE(null);


    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f3773k;

    r0(Serializable serializable) {
        this.f3773k = serializable;
    }
}

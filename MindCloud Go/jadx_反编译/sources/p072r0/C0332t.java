package p072r0;

import Z.k;
import android.net.Uri;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: r0.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0332t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AtomicLong f8286b = new AtomicLong();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f8287a;

    public C0332t(k kVar, long j4) {
        this(kVar, kVar.f3229a, Collections.EMPTY_MAP, j4, 0L, 0L);
    }

    public C0332t(k kVar, Uri uri, Map map, long j4, long j5, long j6) {
        this.f8287a = j5;
    }
}

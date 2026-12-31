package p030g3;

import M2.f;
import Y2.b;
import h3.p;
import h3.v;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f5696a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f5697b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p f5698c;
    public f d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f5699e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f5700f;

    public k(b bVar, boolean z4) {
        p pVar = new p(bVar, "flutter/restoration", v.f5984b);
        this.f5699e = false;
        this.f5700f = false;
        p004a3.b bVar2 = new p004a3.b(23, this);
        this.f5698c = pVar;
        this.f5696a = z4;
        pVar.b(bVar2);
    }

    public static HashMap a(byte[] bArr) {
        HashMap map = new HashMap();
        map.put("enabled", Boolean.TRUE);
        map.put("data", bArr);
        return map;
    }
}

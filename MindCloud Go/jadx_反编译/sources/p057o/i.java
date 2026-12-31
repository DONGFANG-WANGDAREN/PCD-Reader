package p057o;

import java.util.Map;
import java.util.Set;
import p054n1.k;
import p062p.b;
import p100x3.g;

/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f7671b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f7672c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7673e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f7674f;

    public i(int i4) {
        this.f7670a = i4;
        if (i4 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.f7671b = new b(0);
        this.f7672c = new k();
    }

    public final Object a(Object obj) {
        K3.i.e(obj, "key");
        synchronized (this.f7672c) {
            b bVar = this.f7671b;
            bVar.getClass();
            Object obj2 = bVar.f7801a.get(obj);
            if (obj2 != null) {
                this.f7673e++;
                return obj2;
            }
            this.f7674f++;
            return null;
        }
    }

    public final Object b(Object obj, Object obj2) {
        Object objPut;
        K3.i.e(obj, "key");
        synchronized (this.f7672c) {
            this.d++;
            b bVar = this.f7671b;
            bVar.getClass();
            objPut = bVar.f7801a.put(obj, obj2);
            if (objPut != null) {
                this.d--;
            }
        }
        int i4 = this.f7670a;
        while (true) {
            synchronized (this.f7672c) {
                try {
                    if (this.d < 0 || (this.f7671b.f7801a.isEmpty() && this.d != 0)) {
                        break;
                    }
                    if (this.d > i4 && !this.f7671b.f7801a.isEmpty()) {
                        Set setEntrySet = this.f7671b.f7801a.entrySet();
                        K3.i.d(setEntrySet, "map.entries");
                        Map.Entry entry = (Map.Entry) g.s(setEntrySet);
                        if (entry == null) {
                            return objPut;
                        }
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        b bVar2 = this.f7671b;
                        bVar2.getClass();
                        K3.i.e(key, "key");
                        bVar2.f7801a.remove(key);
                        int i5 = this.d;
                        K3.i.e(value, "value");
                        this.d = i5 - 1;
                    }
                    return objPut;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        throw new IllegalStateException("LruCache.sizeOf() is reporting inconsistent results!");
    }

    public final String toString() {
        String str;
        synchronized (this.f7672c) {
            try {
                int i4 = this.f7673e;
                int i5 = this.f7674f + i4;
                str = "LruCache[maxSize=" + this.f7670a + ",hits=" + this.f7673e + ",misses=" + this.f7674f + ",hitRate=" + (i5 != 0 ? (i4 * 100) / i5 : 0) + "%]";
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}

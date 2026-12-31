package p064p1;

import V.i;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import com.mindcloudgo.go.R;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static volatile a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f7835e = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f7838c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashSet f7837b = new HashSet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f7836a = new HashMap();

    public a(Context context) {
        this.f7838c = context.getApplicationContext();
    }

    public static a c(Context context) {
        if (d == null) {
            synchronized (f7835e) {
                try {
                    if (d == null) {
                        d = new a(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return d;
    }

    public final void a(Bundle bundle) {
        HashSet hashSet;
        String string = this.f7838c.getString(R.string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                Iterator<String> it = bundle.keySet().iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    hashSet = this.f7837b;
                    if (!zHasNext) {
                        break;
                    }
                    String next = it.next();
                    if (string.equals(bundle.getString(next, null))) {
                        Class<?> cls = Class.forName(next);
                        if (b.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    b((Class) it2.next(), hashSet2);
                }
            } catch (ClassNotFoundException e5) {
                throw new Q1.a(e5);
            }
        }
    }

    public final Object b(Class cls, HashSet hashSet) {
        boolean zBooleanValue;
        Object objB;
        HashMap map = this.f7836a;
        if (Build.VERSION.SDK_INT >= 29) {
            zBooleanValue = p068q1.a.c();
        } else {
            try {
                if (i.f2439c == null) {
                    i.f2438b = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                    i.f2439c = Trace.class.getMethod("isTagEnabled", Long.TYPE);
                }
                zBooleanValue = ((Boolean) i.f2439c.invoke(null, Long.valueOf(i.f2438b))).booleanValue();
            } catch (Exception e5) {
                i.r("isTagEnabled", e5);
                zBooleanValue = false;
            }
        }
        if (zBooleanValue) {
            try {
                Trace.beginSection(i.M(cls.getSimpleName()));
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        if (hashSet.contains(cls)) {
            throw new IllegalStateException("Cannot initialize " + cls.getName() + ". Cycle detected.");
        }
        if (map.containsKey(cls)) {
            objB = map.get(cls);
        } else {
            hashSet.add(cls);
            try {
                b bVar = (b) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> listA = bVar.a();
                if (!listA.isEmpty()) {
                    for (Class cls2 : listA) {
                        if (!map.containsKey(cls2)) {
                            b(cls2, hashSet);
                        }
                    }
                }
                objB = bVar.b(this.f7838c);
                hashSet.remove(cls);
                map.put(cls, objB);
            } catch (Throwable th2) {
                throw new Q1.a(th2);
            }
        }
        Trace.endSection();
        return objB;
    }
}

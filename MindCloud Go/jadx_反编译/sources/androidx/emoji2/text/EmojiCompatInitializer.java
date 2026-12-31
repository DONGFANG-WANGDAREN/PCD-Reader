package androidx.emoji2.text;

import O.j;
import O.k;
import O.m;
import O.r;
import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import androidx.lifecycle.q;
import androidx.lifecycle.s;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import p064p1.a;
import p064p1.b;

/* JADX INFO: loaded from: classes.dex */
public class EmojiCompatInitializer implements b {
    @Override // p064p1.b
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // p064p1.b
    public final Object b(Context context) {
        Object objB;
        r rVar = new r(new m(context, 0));
        rVar.f1342b = 1;
        if (j.f1315j == null) {
            synchronized (j.f1314i) {
                try {
                    if (j.f1315j == null) {
                        j.f1315j = new j(rVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        a aVarC = a.c(context);
        aVarC.getClass();
        synchronized (a.f7835e) {
            try {
                objB = aVarC.f7836a.get(ProcessLifecycleInitializer.class);
                if (objB == null) {
                    objB = aVarC.b(ProcessLifecycleInitializer.class, new HashSet());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        s sVarB = ((q) objB).b();
        sVarB.a(new k(this, sVarB));
        return Boolean.TRUE;
    }
}

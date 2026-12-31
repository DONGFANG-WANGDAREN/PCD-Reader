package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements p064p1.b {
    @Override // p064p1.b
    public final List a() {
        return p100x3.o.f9257k;
    }

    @Override // p064p1.b
    public final Object b(Context context) {
        K3.i.e(context, "context");
        p064p1.a aVarC = p064p1.a.c(context);
        K3.i.d(aVarC, "getInstance(context)");
        if (!aVarC.f7837b.contains(ProcessLifecycleInitializer.class)) {
            throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
        }
        if (!n.f3812a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            K3.i.c(applicationContext, "null cannot be cast to non-null type android.app.Application");
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new m());
        }
        ProcessLifecycleOwner processLifecycleOwner = ProcessLifecycleOwner.f3787s;
        processLifecycleOwner.getClass();
        processLifecycleOwner.f3791o = new Handler();
        processLifecycleOwner.f3792p.e(j.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        K3.i.c(applicationContext2, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new x(processLifecycleOwner));
        return processLifecycleOwner;
    }
}

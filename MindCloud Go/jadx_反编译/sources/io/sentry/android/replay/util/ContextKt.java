package io.sentry.android.replay.util;

import K3.i;
import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class ContextKt {
    public static final Context appContext(Context context) {
        i.e(context, "<this>");
        Context applicationContext = context.getApplicationContext();
        return applicationContext == null ? context : applicationContext;
    }
}

package io.flutter.plugin.platform;

import android.app.AlertDialog;
import android.content.Context;
import android.content.ContextWrapper;

/* JADX INFO: loaded from: classes.dex */
public final class w extends ContextWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E f6393a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public E f6394b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f6395c;

    public w(Context context, E e5, Context context2) {
        super(context);
        this.f6393a = e5;
        this.f6395c = context2;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        if (!"window".equals(str)) {
            return super.getSystemService(str);
        }
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        for (int i4 = 0; i4 < stackTrace.length && i4 < 11; i4++) {
            if (stackTrace[i4].getClassName().equals(AlertDialog.class.getCanonicalName()) && stackTrace[i4].getMethodName().equals("<init>")) {
                return this.f6395c.getSystemService(str);
            }
        }
        if (this.f6394b == null) {
            this.f6394b = this.f6393a;
        }
        return this.f6394b;
    }
}

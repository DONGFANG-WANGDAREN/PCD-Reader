package com.github.dart_lang.jni;

import android.app.Activity;
import android.content.Context;
import p018d3.b;
import p042k.W0;

/* JADX INFO: loaded from: classes.dex */
public class JniPlugin implements b, p022e3.a {
    static {
        System.loadLibrary("dartjni");
    }

    private void setup(Context context) {
        initializeJni(context, getClass().getClassLoader());
    }

    public native void initializeJni(Context context, ClassLoader classLoader);

    @Override // p022e3.a
    public void onAttachedToActivity(p022e3.b bVar) {
        Activity activity = (Activity) ((W0) bVar).f7003k;
        setJniActivity(activity, activity.getApplicationContext());
    }

    @Override // p018d3.b
    public void onAttachedToEngine(p018d3.a aVar) {
        setup(aVar.f5010a);
    }

    @Override // p022e3.a
    public void onDetachedFromActivity() {
    }

    @Override // p022e3.a
    public void onDetachedFromActivityForConfigChanges() {
    }

    @Override // p022e3.a
    public void onReattachedToActivityForConfigChanges(p022e3.b bVar) {
        Activity activity = (Activity) ((W0) bVar).f7003k;
        setJniActivity(activity, activity.getApplicationContext());
    }

    public native void setJniActivity(Activity activity, Context context);

    @Override // p018d3.b
    public void onDetachedFromEngine(p018d3.a aVar) {
    }
}

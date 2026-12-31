package com.github.dart_lang.jni;

import U3.B;
import b4.d;
import b4.e;
import p106z3.c;
import p106z3.h;

/* JADX INFO: loaded from: classes.dex */
public class PortContinuation<T> implements c {
    private final long port;

    static {
        System.loadLibrary("dartjni");
    }

    public PortContinuation(long j4) {
        this.port = j4;
    }

    private native void _resumeWith(long j4, Object obj);

    @Override // p106z3.c
    public h getContext() {
        e eVar = B.f2342a;
        return d.f4387m;
    }

    @Override // p106z3.c
    public void resumeWith(Object obj) {
        _resumeWith(this.port, obj);
    }
}

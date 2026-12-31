package io.sentry.android.replay.capture;

import J3.o;
import K3.j;
import p097w3.h;

/* JADX INFO: loaded from: classes.dex */
public final class BaseCaptureStrategy$persistableAtomicNullable$2$setValue$1 extends j implements J3.a {
    final /* synthetic */ T $oldValue;
    final /* synthetic */ o $onChange;
    final /* synthetic */ String $propertyName;
    final /* synthetic */ T $value;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseCaptureStrategy$persistableAtomicNullable$2$setValue$1(o oVar, String str, T t4, T t5) {
        super(0);
        this.$onChange = oVar;
        this.$propertyName = str;
        this.$oldValue = t4;
        this.$value = t5;
    }

    @Override // J3.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m10invoke();
        return h.f9088a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m10invoke() {
        this.$onChange.invoke(this.$propertyName, this.$oldValue, this.$value);
    }
}

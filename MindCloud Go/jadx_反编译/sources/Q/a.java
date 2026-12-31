package Q;

import O.u;
import android.text.Editable;

/* JADX INFO: loaded from: classes.dex */
public final class a extends Editable.Factory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f1377a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile a f1378b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Class f1379c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = f1379c;
        return cls != null ? new u(cls, charSequence) : super.newEditable(charSequence);
    }
}

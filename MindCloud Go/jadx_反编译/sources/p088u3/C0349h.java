package p088u3;

import android.util.Log;
import kotlin.jvm.functions.Function1;
import p097w3.d;
import p097w3.e;
import p097w3.h;

/* JADX INFO: renamed from: u3.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0349h implements Function1 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ long f8750k;

    public /* synthetic */ C0349h(long j4) {
        this.f8750k = j4;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        if (((e) obj).f9083k instanceof d) {
            Log.e("PigeonProxyApiRegistrar", "Failed to remove Dart strong reference with identifier: " + this.f8750k);
        }
        return h.f9088a;
    }
}

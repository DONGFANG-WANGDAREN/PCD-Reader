package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public interface DefaultLifecycleObserver extends p {
    default void onCreate(q qVar) {
        K3.i.e(qVar, "owner");
    }

    default void onDestroy(q qVar) {
        K3.i.e(qVar, "owner");
    }

    default void onPause(q qVar) {
        K3.i.e(qVar, "owner");
    }

    default void onResume(q qVar) {
        K3.i.e(qVar, "owner");
    }

    default void onStart(q qVar) {
        K3.i.e(qVar, "owner");
    }

    default void onStop(q qVar) {
        K3.i.e(qVar, "owner");
    }
}

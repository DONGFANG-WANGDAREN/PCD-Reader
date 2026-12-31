package p015d0;

/* JADX INFO: renamed from: d0.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0199i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f4839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4840b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4841c;
    public int d = 0;

    public final C0200j a() {
        if (this.f4839a || !(this.f4840b || this.f4841c)) {
            return new C0200j(this);
        }
        throw new IllegalStateException("Secondary offload attribute fields are true but primary isFormatSupportedForOffload is false");
    }
}

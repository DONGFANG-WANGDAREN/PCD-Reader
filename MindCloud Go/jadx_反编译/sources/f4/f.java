package f4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final f f5370k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final f f5371l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ f[] f5372m;

    static {
        f fVar = new f("RELEASE", 0);
        f5370k = fVar;
        f fVar2 = new f("LOOP", 1);
        f5371l = fVar2;
        f[] fVarArr = {fVar, fVar2, new f("STOP", 2)};
        f5372m = fVarArr;
        d4.a.p(fVarArr);
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f5372m.clone();
    }
}

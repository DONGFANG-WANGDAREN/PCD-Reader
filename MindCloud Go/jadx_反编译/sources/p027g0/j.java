package p027g0;

import android.os.Build;
import p001a0.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class j implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f5380a;

    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    static {
        boolean z4;
        if ("Amazon".equals(Build.MANUFACTURER)) {
            String str = Build.MODEL;
            if ("AFTM".equals(str) || "AFTB".equals(str)) {
                z4 = true;
            } else {
                z4 = false;
            }
        } else {
            z4 = false;
        }
        f5380a = z4;
    }
}

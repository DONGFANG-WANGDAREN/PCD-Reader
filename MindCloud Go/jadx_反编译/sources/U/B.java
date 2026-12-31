package U;

import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public abstract class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashSet f2030a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f2031b = "media3.common";

    public static synchronized void a(String str) {
        if (f2030a.add(str)) {
            f2031b += ", " + str;
        }
    }
}

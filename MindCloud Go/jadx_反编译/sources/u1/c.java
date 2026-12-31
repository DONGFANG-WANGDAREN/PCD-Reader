package u1;

import android.os.Build;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public abstract class c implements d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HashSet f8646c = new HashSet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8648b;

    public c(String str, String str2) {
        this.f8647a = str;
        this.f8648b = str2;
        f8646c.add(this);
    }

    public abstract boolean a();

    public boolean b() {
        HashSet hashSet = a.f8645a;
        String str = this.f8648b;
        if (hashSet.contains(str)) {
            return true;
        }
        String str2 = Build.TYPE;
        if (!"eng".equals(str2) && !"userdebug".equals(str2)) {
            return false;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(":dev");
        return hashSet.contains(sb.toString());
    }
}

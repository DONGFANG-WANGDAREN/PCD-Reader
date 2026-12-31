package T3;

import java.io.Serializable;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Serializable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Pattern f2022k;

    public g() {
        Pattern patternCompile = Pattern.compile("_[a-z]");
        K3.i.d(patternCompile, "compile(...)");
        this.f2022k = patternCompile;
    }

    public final String toString() {
        String string = this.f2022k.toString();
        K3.i.d(string, "toString(...)");
        return string;
    }
}

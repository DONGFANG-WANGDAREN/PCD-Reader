package K3;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public abstract class j implements g, Serializable {
    private final int arity;

    public j(int i4) {
        this.arity = i4;
    }

    @Override // K3.g
    public int getArity() {
        return this.arity;
    }

    public String toString() {
        s.f901a.getClass();
        String string = getClass().getGenericInterfaces()[0].toString();
        if (string.startsWith("kotlin.jvm.functions.")) {
            string = string.substring(21);
        }
        i.d(string, "renderLambdaToString(...)");
        return string;
    }
}

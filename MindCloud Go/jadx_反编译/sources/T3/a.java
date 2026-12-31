package T3;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f2007a;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        K3.i.d(charsetForName, "forName(...)");
        f2007a = charsetForName;
        K3.i.d(Charset.forName("UTF-16"), "forName(...)");
        K3.i.d(Charset.forName("UTF-16BE"), "forName(...)");
        K3.i.d(Charset.forName("UTF-16LE"), "forName(...)");
        K3.i.d(Charset.forName("US-ASCII"), "forName(...)");
        K3.i.d(Charset.forName("ISO-8859-1"), "forName(...)");
    }
}

package p087u2;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements e {
    public abstract boolean a(char c5);

    @Override // p087u2.e
    public final boolean apply(Object obj) {
        return a(((Character) obj).charValue());
    }
}

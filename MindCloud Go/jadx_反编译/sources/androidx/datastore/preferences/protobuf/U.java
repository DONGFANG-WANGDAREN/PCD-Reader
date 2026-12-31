package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
public final class U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0137a f3682a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3683b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object[] f3684c;
    public final int d;

    public U(AbstractC0157v abstractC0157v, String str, Object[] objArr) {
        this.f3682a = abstractC0157v;
        this.f3683b = str;
        this.f3684c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.d = cCharAt;
            return;
        }
        int i4 = cCharAt & 8191;
        int i5 = 13;
        int i6 = 1;
        while (true) {
            int i7 = i6 + 1;
            char cCharAt2 = str.charAt(i6);
            if (cCharAt2 < 55296) {
                this.d = i4 | (cCharAt2 << i5);
                return;
            } else {
                i4 |= (cCharAt2 & 8191) << i5;
                i5 += 13;
                i6 = i7;
            }
        }
    }

    public final int a() {
        int i4 = this.d;
        if ((i4 & 1) != 0) {
            return 1;
        }
        return (i4 & 4) == 4 ? 3 : 2;
    }
}

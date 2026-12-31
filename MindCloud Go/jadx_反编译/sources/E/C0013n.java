package E;

/* JADX INFO: renamed from: E.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0013n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f308b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f309c;

    public int a() {
        int i4 = this.f309c;
        if (i4 == 2) {
            return 10;
        }
        if (i4 == 5) {
            return 11;
        }
        if (i4 == 29) {
            return 12;
        }
        if (i4 == 42) {
            return 16;
        }
        if (i4 != 22) {
            return i4 != 23 ? 0 : 15;
        }
        return 1073741824;
    }

    public String toString() {
        switch (this.f307a) {
            case 1:
                return "GridSize{rows=" + this.f308b + ", cols=" + this.f309c + '}';
            case 2:
                return "Holder{row=" + this.f308b + ", col=" + this.f309c + '}';
            case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                return "LayoutState{mAvailable=0, mCurrentPosition=0, mItemDirection=0, mLayoutDirection=0, mStartLine=" + this.f308b + ", mEndLine=" + this.f309c + '}';
            default:
                return super.toString();
        }
    }

    public /* synthetic */ C0013n(int i4, int i5, int i6) {
        this.f307a = i6;
        this.f308b = i4;
        this.f309c = i5;
    }
}

package W2;

import android.view.KeyCharacterMap;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2671a = 0;

    public Character a(int i4) {
        char c5 = (char) i4;
        if ((Integer.MIN_VALUE & i4) != 0) {
            int i5 = i4 & Integer.MAX_VALUE;
            int i6 = this.f2671a;
            if (i6 != 0) {
                this.f2671a = KeyCharacterMap.getDeadChar(i6, i5);
            } else {
                this.f2671a = i5;
            }
        } else {
            int i7 = this.f2671a;
            if (i7 != 0) {
                int deadChar = KeyCharacterMap.getDeadChar(i7, i4);
                if (deadChar > 0) {
                    c5 = (char) deadChar;
                }
                this.f2671a = 0;
            }
        }
        return Character.valueOf(c5);
    }
}

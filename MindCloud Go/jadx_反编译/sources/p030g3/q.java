package p030g3;

import A2.j;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5723b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5724c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f5725e;

    public q(String str, int i4, int i5, int i6, int i7) {
        if (!(i4 == -1 && i5 == -1) && (i4 < 0 || i5 < 0)) {
            throw new IndexOutOfBoundsException("invalid selection: (" + i4 + ", " + i5 + ")");
        }
        if (!(i6 == -1 && i7 == -1) && (i6 < 0 || i6 > i7)) {
            throw new IndexOutOfBoundsException("invalid composing range: (" + i6 + ", " + i7 + ")");
        }
        if (i7 > str.length()) {
            throw new IndexOutOfBoundsException(j.i(i6, "invalid composing start: "));
        }
        if (i4 > str.length()) {
            throw new IndexOutOfBoundsException(j.i(i4, "invalid selection start: "));
        }
        if (i5 > str.length()) {
            throw new IndexOutOfBoundsException(j.i(i5, "invalid selection end: "));
        }
        this.f5722a = str;
        this.f5723b = i4;
        this.f5724c = i5;
        this.d = i6;
        this.f5725e = i7;
    }

    public static q a(JSONObject jSONObject) {
        return new q(jSONObject.getString("text"), jSONObject.getInt("selectionBase"), jSONObject.getInt("selectionExtent"), jSONObject.getInt("composingBase"), jSONObject.getInt("composingExtent"));
    }
}

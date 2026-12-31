package p013c2;

import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes.dex */
public class d extends Exception {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Status f4523k;

    /* JADX WARN: Illegal instructions before constructor call */
    public d(Status status) {
        int i4 = status.f4583k;
        String str = status.f4584l;
        super(i4 + ": " + (str == null ? "" : str));
        this.f4523k = status;
    }
}

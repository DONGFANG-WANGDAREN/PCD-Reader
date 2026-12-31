package B;

import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f98a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f99b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f100c;
    public final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f101e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f102f;

    public l(Uri uri, int i4, int i5, boolean z4, String str, int i6) {
        uri.getClass();
        this.f98a = uri;
        this.f99b = i4;
        this.f100c = i5;
        this.d = z4;
        this.f101e = str;
        this.f102f = i6;
    }

    public l(String str, String str2) {
        this.f98a = new Uri.Builder().scheme("systemfont").authority(str).build();
        this.f99b = 0;
        this.f100c = 400;
        this.d = false;
        this.f101e = str2;
        this.f102f = 0;
    }
}

package p015d0;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;

/* JADX INFO: renamed from: d0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0193c extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ContentResolver f4817a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uri f4818b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0194d f4819c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0193c(C0194d c0194d, Handler handler, ContentResolver contentResolver, Uri uri) {
        super(handler);
        this.f4819c = c0194d;
        this.f4817a = contentResolver;
        this.f4818b = uri;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z4) {
        C0194d c0194d = this.f4819c;
        c0194d.a(C0192b.b(c0194d.f4820a, c0194d.f4826i, c0194d.f4825h));
    }
}

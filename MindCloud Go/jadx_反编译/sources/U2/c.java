package U2;

import R1.h;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.shockwave.pdfium.PdfDocument;
import h3.p;

/* JADX INFO: loaded from: classes.dex */
public final class c implements T1.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h f2338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f2339b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p f2340c;
    public boolean d;

    @Override // T1.b
    public final void a(V1.a aVar) {
        PdfDocument.Link link = aVar.f2493a;
        String str = link.f4694c;
        Integer num = link.f4693b;
        if (str == null || str.isEmpty()) {
            if (num != null) {
                this.f2338a.k(num.intValue());
                return;
            }
            return;
        }
        Context context = this.f2339b;
        if (!this.d) {
            Uri uri = Uri.parse(str);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(uri);
            intent.addFlags(268435456);
            intent.addFlags(32768);
            if (intent.resolveActivity(context.getPackageManager()) != null) {
                context.startActivity(intent, null);
            }
        }
        this.f2340c.a("onLinkHandler", str, null);
    }
}

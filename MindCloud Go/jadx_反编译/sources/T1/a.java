package T1;

import R1.h;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import com.shockwave.pdfium.PdfDocument;

/* JADX INFO: loaded from: classes.dex */
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h f1992a;

    @Override // T1.b
    public final void a(V1.a aVar) {
        h hVar = this.f1992a;
        PdfDocument.Link link = aVar.f2493a;
        String str = link.f4694c;
        Integer num = link.f4693b;
        if (str == null || str.isEmpty()) {
            if (num != null) {
                hVar.k(num.intValue());
            }
        } else {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            Context context = hVar.getContext();
            if (intent.resolveActivity(context.getPackageManager()) != null) {
                context.startActivity(intent);
            } else {
                Log.w("a", "No activity found for URI: ".concat(str));
            }
        }
    }
}

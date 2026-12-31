package R1;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.HandlerThread;
import android.util.Log;
import com.shockwave.pdfium.PdfDocument;
import com.shockwave.pdfium.PdfiumCore;
import com.shockwave.pdfium.util.Size;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class e extends AsyncTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public WeakReference f1626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PdfiumCore f1627c;
    public String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C1.l f1628e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public k f1629f;

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        PdfDocument pdfDocumentI;
        try {
            h hVar = (h) this.f1626b.get();
            if (hVar == null) {
                return new NullPointerException("pdfView == null");
            }
            C1.l lVar = this.f1628e;
            Context context = hVar.getContext();
            PdfiumCore pdfiumCore = this.f1627c;
            String str = this.d;
            switch (lVar.f214k) {
                case 24:
                    pdfDocumentI = pdfiumCore.i((byte[]) lVar.f215l, str);
                    break;
                default:
                    pdfDocumentI = pdfiumCore.h(context.getContentResolver().openFileDescriptor((Uri) lVar.f215l, "r"), str);
                    break;
            }
            this.f1629f = new k(this.f1627c, pdfDocumentI, hVar.getPageFitPolicy(), new Size(hVar.getWidth(), hVar.getHeight()), hVar.f1656F, hVar.getSpacingPx(), hVar.f1667R, hVar.f1654D);
            return null;
        } catch (Throwable th) {
            return th;
        }
    }

    @Override // android.os.AsyncTask
    public final void onCancelled() {
        this.f1625a = true;
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        Throwable th = (Throwable) obj;
        h hVar = (h) this.f1626b.get();
        if (hVar != null) {
            if (th != null) {
                hVar.f1672W = 4;
                U2.a aVar = (U2.a) hVar.f1651A.f1401k;
                hVar.p();
                hVar.invalidate();
                if (aVar == null) {
                    Log.e("PDFView", "load pdf error", th);
                    return;
                }
                HashMap map = new HashMap();
                map.put("error", th.toString());
                aVar.f2334a.f2336l.a("onError", map, null);
                return;
            }
            if (this.f1625a) {
                return;
            }
            k kVar = this.f1629f;
            hVar.f1672W = 2;
            hVar.f1678q = kVar;
            HandlerThread handlerThread = hVar.x;
            if (handlerThread == null) {
                return;
            }
            if (!handlerThread.isAlive()) {
                hVar.x.start();
            }
            m mVar = new m(hVar.x.getLooper());
            mVar.f1719b = new RectF();
            mVar.f1720c = new Rect();
            mVar.d = new Matrix();
            mVar.f1718a = hVar;
            hVar.y = mVar;
            mVar.f1721e = true;
            hVar.f1677p.f1635q = true;
            Q2.b bVar = hVar.f1651A;
            int i4 = kVar.f1699c;
            bVar.getClass();
            hVar.k(hVar.f1655E);
        }
    }
}

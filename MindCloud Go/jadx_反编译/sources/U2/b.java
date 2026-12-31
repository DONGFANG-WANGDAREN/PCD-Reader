package U2;

import C1.l;
import R1.h;
import R1.j;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.net.Uri;
import android.util.Log;
import android.view.GestureDetector;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.widget.OverScroller;
import com.shockwave.pdfium.PdfiumCore;
import h3.f;
import h3.m;
import h3.n;
import h3.o;
import h3.p;
import io.flutter.plugin.platform.g;
import java.io.File;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class b implements g, n {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final h f2335k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final p f2336l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final c f2337m;

    /* JADX WARN: Code duplicated, block: B:52:0x022e  */
    /* JADX WARN: Code duplicated, block: B:8:0x0122  */
    public b(Context context, f fVar, int i4, Map map) {
        Float fValueOf;
        byte b5;
        R1.g gVar = null;
        h hVar = new h(context, null);
        hVar.f1673k = 1.0f;
        hVar.f1674l = 1.75f;
        hVar.f1675m = 3.0f;
        hVar.f1680s = 0.0f;
        hVar.f1681t = 0.0f;
        hVar.u = 1.0f;
        hVar.f1682v = true;
        hVar.f1672W = 1;
        hVar.f1651A = new Q2.b();
        Y1.a aVar = Y1.a.f3122k;
        hVar.f1653C = aVar;
        hVar.f1654D = false;
        hVar.f1655E = 0;
        hVar.f1656F = true;
        hVar.f1657G = true;
        hVar.f1658H = true;
        hVar.f1659I = false;
        hVar.f1660J = true;
        hVar.L = false;
        hVar.f1662M = false;
        hVar.f1663N = false;
        hVar.f1664O = true;
        hVar.f1665P = new PaintFlagsDrawFilter(0, 3);
        hVar.f1666Q = 0;
        hVar.f1667R = false;
        hVar.f1668S = true;
        hVar.f1669T = new ArrayList(10);
        hVar.f1670U = false;
        if (!hVar.isInEditMode()) {
            hVar.n = new B2.b(5);
            R1.c cVar = new R1.c();
            cVar.f1620b = false;
            cVar.f1621c = false;
            cVar.d = hVar;
            cVar.f1623f = new OverScroller(hVar.getContext());
            hVar.f1676o = cVar;
            R1.f fVar2 = new R1.f();
            fVar2.f1633o = false;
            fVar2.f1634p = false;
            fVar2.f1635q = false;
            fVar2.f1630k = hVar;
            fVar2.f1631l = cVar;
            fVar2.f1632m = new GestureDetector(hVar.getContext(), fVar2);
            fVar2.n = new ScaleGestureDetector(hVar.getContext(), fVar2);
            hVar.setOnTouchListener(fVar2);
            hVar.f1677p = fVar2;
            hVar.f1684z = new j(hVar);
            hVar.f1652B = new Paint();
            new Paint().setStyle(Paint.Style.STROKE);
            PdfiumCore pdfiumCore = new PdfiumCore();
            pdfiumCore.f4697a = context.getResources().getDisplayMetrics().densityDpi;
            Log.d("com.shockwave.pdfium.PdfiumCore", "Starting PdfiumAndroid 1.9.5-beta01");
            hVar.f1661K = pdfiumCore;
            hVar.setWillNotDraw(false);
        }
        this.f2335k = hVar;
        boolean zB = b("preventLinkNavigation", map);
        p pVar = new p(fVar, A2.j.i(i4, "plugins.endigo.io/pdfview_"));
        this.f2336l = pVar;
        pVar.b(this);
        c cVar2 = new c();
        cVar2.f2339b = context;
        cVar2.f2338a = hVar;
        cVar2.f2340c = pVar;
        cVar2.d = zB;
        this.f2337m = cVar2;
        hVar.L = b("useBestQuality", map);
        hVar.f1663N = b("enableRenderDuringScale", map);
        if (map.containsKey("thumbnailRatio")) {
            Object obj = map.get("thumbnailRatio");
            if (obj instanceof Number) {
                fValueOf = Float.valueOf(((Number) obj).floatValue());
            } else {
                fValueOf = null;
            }
        } else {
            fValueOf = null;
        }
        if (fValueOf != null) {
            k2.a.f7263c = fValueOf.floatValue();
        }
        if (map.get("filePath") != null) {
            String str = (String) map.get("filePath");
            Uri uriFromFile = Uri.parse(str);
            uriFromFile = (uriFromFile.getScheme() == null || uriFromFile.getScheme().isEmpty()) ? Uri.fromFile(new File(str)) : uriFromFile;
            l lVar = new l(25, false);
            lVar.f215l = uriFromFile;
            gVar = new R1.g(hVar, lVar);
        } else if (map.get("pdfData") != null) {
            byte[] bArr = (byte[]) map.get("pdfData");
            l lVar2 = new l(24, false);
            lVar2.f215l = bArr;
            gVar = new R1.g(hVar, lVar2);
        }
        Object obj2 = map.get("backgroundColor");
        if (obj2 != null) {
            hVar.setBackgroundColor(((Number) obj2).intValue());
        }
        if (gVar != null) {
            gVar.f1637b = b("enableSwipe", map);
            gVar.f1642i = b("swipeHorizontal", map);
            gVar.f1644k = map.containsKey("password") ? (String) map.get("password") : "";
            gVar.f1649q = b("nightMode", map);
            gVar.f1646m = b("autoSpacing", map);
            gVar.f1647o = b("pageFling", map);
            gVar.f1648p = b("pageSnap", map);
            String str2 = map.containsKey("fitPolicy") ? (String) map.get("fitPolicy") : "";
            int iHashCode = str2.hashCode();
            if (iHashCode != -1620991877) {
                if (iHashCode != -191456756) {
                    if (iHashCode == 855864562 && str2.equals("FitPolicy.HEIGHT")) {
                        b5 = 1;
                    } else {
                        b5 = -1;
                    }
                } else if (str2.equals("FitPolicy.BOTH")) {
                    b5 = 2;
                } else {
                    b5 = -1;
                }
            } else if (str2.equals("FitPolicy.WIDTH")) {
                b5 = 0;
            } else {
                b5 = -1;
            }
            if (b5 != 0) {
                aVar = b5 != 1 ? Y1.a.f3124m : Y1.a.f3123l;
            }
            gVar.n = aVar;
            gVar.f1643j = true;
            gVar.g = cVar2;
            gVar.f1645l = b("enableAntialiasing", map);
            gVar.f1641h = map.containsKey("defaultPage") ? ((Integer) map.get("defaultPage")).intValue() : 0;
            gVar.d = new a(this);
            gVar.f1638c = new a(this);
            gVar.f1640f = new a(this);
            gVar.f1639e = new a(this);
            gVar.a();
        }
    }

    public static boolean b(String str, Map map) {
        if (map.containsKey(str)) {
            return ((Boolean) map.get(str)).booleanValue();
        }
        return false;
    }

    @Override // io.flutter.plugin.platform.g
    public final void a() {
        this.f2336l.b(null);
    }

    @Override // io.flutter.plugin.platform.g
    public final View getView() {
        return this.f2335k;
    }

    @Override // h3.n
    public final void onMethodCall(m mVar, o oVar) {
        byte b5;
        String str = mVar.f5976a;
        str.getClass();
        switch (str) {
            case "updateSettings":
                b5 = 0;
                break;
            case "currentPage":
                b5 = 1;
                break;
            case "pageCount":
                b5 = 2;
                break;
            case "setPage":
                b5 = 3;
                break;
            default:
                b5 = -1;
                break;
        }
        h hVar = this.f2335k;
        switch (b5) {
            case 0:
                Map map = (Map) mVar.f5977b;
                for (String str2 : map.keySet()) {
                    str2.getClass();
                    switch (str2) {
                        case "enableSwipe":
                            hVar.setSwipeEnabled(b(str2, map));
                            break;
                        case "preventLinkNavigation":
                            this.f2337m.d = b(str2, map);
                            break;
                        case "pageSnap":
                            hVar.setPageSnap(b(str2, map));
                            break;
                        case "pageFling":
                            hVar.setPageFling(b(str2, map));
                            break;
                        case "nightMode":
                            hVar.setNightMode(b(str2, map));
                            break;
                        default:
                            throw new IllegalArgumentException("Unknown PDFView setting: ".concat(str2));
                    }
                }
                ((M2.f) oVar).c(null);
                return;
            case 1:
                ((M2.f) oVar).c(Integer.valueOf(hVar.getCurrentPage()));
                return;
            case 2:
                ((M2.f) oVar).c(Integer.valueOf(hVar.getPageCount()));
                return;
            case 3:
                if (mVar.a("page") != null) {
                    hVar.k(((Integer) mVar.a("page")).intValue());
                }
                ((M2.f) oVar).c(Boolean.TRUE);
                return;
            default:
                ((M2.f) oVar).a();
                return;
        }
    }
}

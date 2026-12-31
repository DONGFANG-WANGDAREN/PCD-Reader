package com.shockwave.pdfium;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.RectF;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.shockwave.pdfium.util.Size;
import java.io.FileDescriptor;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class PdfiumCore {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f4695b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Field f4696c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4697a;

    static {
        try {
            System.loadLibrary("c++_shared");
            System.loadLibrary("modpng");
            System.loadLibrary("modft2");
            System.loadLibrary("modpdfium");
            System.loadLibrary("jniPdfium");
        } catch (UnsatisfiedLinkError e5) {
            Log.e("com.shockwave.pdfium.PdfiumCore", "Native libraries failed to load - " + e5);
        }
        f4695b = new Object();
        f4696c = null;
    }

    private native void nativeCloseDocument(long j4);

    private native void nativeClosePage(long j4);

    private native long nativeGetBookmarkDestIndex(long j4, long j5);

    private native String nativeGetBookmarkTitle(long j4);

    private native Integer nativeGetDestPageIndex(long j4, long j5);

    private native String nativeGetDocumentMetaText(long j4, String str);

    private native Long nativeGetFirstChildBookmark(long j4, Long l3);

    private native RectF nativeGetLinkRect(long j4);

    private native String nativeGetLinkURI(long j4, long j5);

    private native int nativeGetPageCount(long j4);

    private native long[] nativeGetPageLinks(long j4);

    private native Size nativeGetPageSizeByIndex(long j4, int i4, int i5);

    private native Long nativeGetSiblingBookmark(long j4, long j5);

    private native long nativeLoadPage(long j4, int i4);

    private native long nativeOpenDocument(int i4, String str);

    private native long nativeOpenMemDocument(byte[] bArr, String str);

    private native Point nativePageCoordsToDevice(long j4, int i4, int i5, int i6, int i7, int i8, double d, double d5);

    private native void nativeRenderPageBitmap(long j4, Bitmap bitmap, int i4, int i5, int i6, int i7, int i8, boolean z4);

    public final void a(PdfDocument pdfDocument) {
        synchronized (f4695b) {
            try {
                Iterator it = pdfDocument.f4690c.keySet().iterator();
                while (it.hasNext()) {
                    nativeClosePage(((Long) pdfDocument.f4690c.get((Integer) it.next())).longValue());
                }
                pdfDocument.f4690c.clear();
                nativeCloseDocument(pdfDocument.f4688a);
                ParcelFileDescriptor parcelFileDescriptor = pdfDocument.f4689b;
                if (parcelFileDescriptor != null) {
                    try {
                        parcelFileDescriptor.close();
                    } catch (IOException unused) {
                    }
                    pdfDocument.f4689b = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final PdfDocument.Meta b(PdfDocument pdfDocument) {
        PdfDocument.Meta meta;
        synchronized (f4695b) {
            meta = new PdfDocument.Meta();
            nativeGetDocumentMetaText(pdfDocument.f4688a, "Title");
            nativeGetDocumentMetaText(pdfDocument.f4688a, "Author");
            nativeGetDocumentMetaText(pdfDocument.f4688a, "Subject");
            nativeGetDocumentMetaText(pdfDocument.f4688a, "Keywords");
            nativeGetDocumentMetaText(pdfDocument.f4688a, "Creator");
            nativeGetDocumentMetaText(pdfDocument.f4688a, "Producer");
            nativeGetDocumentMetaText(pdfDocument.f4688a, "CreationDate");
            nativeGetDocumentMetaText(pdfDocument.f4688a, "ModDate");
        }
        return meta;
    }

    public final int c(PdfDocument pdfDocument) {
        int iNativeGetPageCount;
        synchronized (f4695b) {
            iNativeGetPageCount = nativeGetPageCount(pdfDocument.f4688a);
        }
        return iNativeGetPageCount;
    }

    public final ArrayList d(PdfDocument pdfDocument, int i4) {
        synchronized (f4695b) {
            try {
                ArrayList arrayList = new ArrayList();
                Long l3 = (Long) pdfDocument.f4690c.get(Integer.valueOf(i4));
                if (l3 == null) {
                    return arrayList;
                }
                for (long j4 : nativeGetPageLinks(l3.longValue())) {
                    Integer numNativeGetDestPageIndex = nativeGetDestPageIndex(pdfDocument.f4688a, j4);
                    String strNativeGetLinkURI = nativeGetLinkURI(pdfDocument.f4688a, j4);
                    RectF rectFNativeGetLinkRect = nativeGetLinkRect(j4);
                    if (rectFNativeGetLinkRect != null && (numNativeGetDestPageIndex != null || strNativeGetLinkURI != null)) {
                        PdfDocument.Link link = new PdfDocument.Link();
                        link.f4692a = rectFNativeGetLinkRect;
                        link.f4693b = numNativeGetDestPageIndex;
                        link.f4694c = strNativeGetLinkURI;
                        arrayList.add(link);
                    }
                }
                return arrayList;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Size e(PdfDocument pdfDocument, int i4) {
        Size sizeNativeGetPageSizeByIndex;
        synchronized (f4695b) {
            sizeNativeGetPageSizeByIndex = nativeGetPageSizeByIndex(pdfDocument.f4688a, i4, this.f4697a);
        }
        return sizeNativeGetPageSizeByIndex;
    }

    public final ArrayList f(PdfDocument pdfDocument) {
        ArrayList arrayList;
        synchronized (f4695b) {
            try {
                arrayList = new ArrayList();
                Long lNativeGetFirstChildBookmark = nativeGetFirstChildBookmark(pdfDocument.f4688a, null);
                if (lNativeGetFirstChildBookmark != null) {
                    k(arrayList, pdfDocument, lNativeGetFirstChildBookmark.longValue());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    public final Point g(PdfDocument pdfDocument, int i4, int i5, int i6, int i7, int i8, double d, double d5) {
        return nativePageCoordsToDevice(((Long) pdfDocument.f4690c.get(Integer.valueOf(i4))).longValue(), i5, i6, i7, i8, 0, d, d5);
    }

    public final PdfDocument h(ParcelFileDescriptor parcelFileDescriptor, String str) {
        PdfDocument pdfDocument = new PdfDocument();
        pdfDocument.f4689b = parcelFileDescriptor;
        synchronized (f4695b) {
            int i4 = -1;
            try {
                if (f4696c == null) {
                    Field declaredField = FileDescriptor.class.getDeclaredField("descriptor");
                    f4696c = declaredField;
                    declaredField.setAccessible(true);
                }
                i4 = f4696c.getInt(parcelFileDescriptor.getFileDescriptor());
            } catch (IllegalAccessException e5) {
                e5.printStackTrace();
            } catch (NoSuchFieldException e6) {
                e6.printStackTrace();
            }
            pdfDocument.f4688a = nativeOpenDocument(i4, str);
        }
        return pdfDocument;
    }

    public final PdfDocument i(byte[] bArr, String str) {
        PdfDocument pdfDocument = new PdfDocument();
        synchronized (f4695b) {
            pdfDocument.f4688a = nativeOpenMemDocument(bArr, str);
        }
        return pdfDocument;
    }

    public final void j(PdfDocument pdfDocument, int i4) {
        synchronized (f4695b) {
            pdfDocument.f4690c.put(Integer.valueOf(i4), Long.valueOf(nativeLoadPage(pdfDocument.f4688a, i4)));
        }
    }

    public final void k(List list, PdfDocument pdfDocument, long j4) {
        PdfDocument.Bookmark bookmark = new PdfDocument.Bookmark();
        nativeGetBookmarkTitle(j4);
        nativeGetBookmarkDestIndex(pdfDocument.f4688a, j4);
        list.add(bookmark);
        Long lNativeGetFirstChildBookmark = nativeGetFirstChildBookmark(pdfDocument.f4688a, Long.valueOf(j4));
        if (lNativeGetFirstChildBookmark != null) {
            k(bookmark.f4691a, pdfDocument, lNativeGetFirstChildBookmark.longValue());
        }
        Long lNativeGetSiblingBookmark = nativeGetSiblingBookmark(pdfDocument.f4688a, j4);
        if (lNativeGetSiblingBookmark != null) {
            k(list, pdfDocument, lNativeGetSiblingBookmark.longValue());
        }
    }

    public final void l(PdfDocument pdfDocument, Bitmap bitmap, int i4, int i5, int i6, int i7, int i8, boolean z4) {
        synchronized (f4695b) {
            try {
                nativeRenderPageBitmap(((Long) pdfDocument.f4690c.get(Integer.valueOf(i4))).longValue(), bitmap, this.f4697a, i5, i6, i7, i8, z4);
            } catch (NullPointerException e5) {
                Log.e("com.shockwave.pdfium.PdfiumCore", "mContext may be null");
                e5.printStackTrace();
            } catch (Exception e6) {
                Log.e("com.shockwave.pdfium.PdfiumCore", "Exception throw from native");
                e6.printStackTrace();
            }
        }
    }
}

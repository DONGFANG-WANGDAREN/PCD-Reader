package com.shockwave.pdfium;

import android.graphics.RectF;
import android.os.ParcelFileDescriptor;
import android.util.ArrayMap;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class PdfDocument {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f4688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ParcelFileDescriptor f4689b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayMap f4690c = new ArrayMap();

    public static class Bookmark {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f4691a = new ArrayList();
    }

    public static class Link {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public RectF f4692a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Integer f4693b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f4694c;
    }

    public static class Meta {
    }
}

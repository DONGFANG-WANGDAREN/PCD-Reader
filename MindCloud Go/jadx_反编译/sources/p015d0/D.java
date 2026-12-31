package p015d0;

import A2.b;
import U.C0091p;
import V.j;
import android.media.ImageReader;
import android.os.Build;
import android.os.Handler;
import android.view.Surface;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import io.flutter.plugin.platform.C0216c;
import io.flutter.plugin.platform.i;
import io.flutter.view.TextureRegistry$ImageTextureEntry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import p054n1.B;

/* JADX INFO: loaded from: classes.dex */
public final class D implements i {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4712k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f4713l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Object f4714m;
    public Object n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Object f4715o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Object f4716p;

    public D(TextureRegistry$ImageTextureEntry textureRegistry$ImageTextureEntry) {
        this.f4712k = 0;
        this.f4713l = 0;
        this.f4715o = new Handler();
        this.f4716p = new C0216c(this);
        if (Build.VERSION.SDK_INT < 29) {
            throw new UnsupportedOperationException("ImageReaderPlatformViewRenderTarget requires API version 29+");
        }
        this.f4714m = textureRegistry$ImageTextureEntry;
    }

    public static boolean b(D d) {
        return Objects.equals(((C0091p) d.f4714m).n, "audio/raw");
    }

    @Override // io.flutter.plugin.platform.i
    public void a(int i4, int i5) {
        ImageReader imageReaderNewInstance;
        ImageReader imageReader = (ImageReader) this.n;
        if (imageReader != null && this.f4712k == i4 && this.f4713l == i5) {
            return;
        }
        if (imageReader != null) {
            ((TextureRegistry$ImageTextureEntry) this.f4714m).pushImage(null);
            ((ImageReader) this.n).close();
            this.n = null;
        }
        this.f4712k = i4;
        this.f4713l = i5;
        Handler handler = (Handler) this.f4715o;
        C0216c c0216c = (C0216c) this.f4716p;
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 33) {
            b.r();
            ImageReader.Builder builderI = b.i(this.f4712k, this.f4713l);
            builderI.setMaxImages(4);
            builderI.setImageFormat(34);
            builderI.setUsage(256L);
            imageReaderNewInstance = builderI.build();
            imageReaderNewInstance.setOnImageAvailableListener(c0216c, handler);
        } else {
            if (i6 < 29) {
                throw new UnsupportedOperationException("ImageReaderPlatformViewRenderTarget requires API version 29+");
            }
            imageReaderNewInstance = ImageReader.newInstance(i4, i5, 34, 4, 256L);
            imageReaderNewInstance.setOnImageAvailableListener(c0216c, handler);
        }
        this.n = imageReaderNewInstance;
    }

    public void c(int i4) {
        RecyclerView recyclerView = (RecyclerView) this.f4716p;
        B b5 = recyclerView.f3903h0;
        if (i4 < 0 || i4 >= b5.a()) {
            throw new IndexOutOfBoundsException("Invalid item position " + i4 + "(" + i4 + "). Item count:" + b5.a() + recyclerView.h());
        }
        boolean z4 = b5.f7509c;
        ArrayList arrayList = (ArrayList) this.n;
        ArrayList arrayList2 = (ArrayList) this.f4714m;
        if (arrayList2.size() > 0) {
            arrayList2.get(0).getClass();
            throw new ClassCastException();
        }
        ArrayList arrayList3 = (ArrayList) recyclerView.n.n;
        if (arrayList3.size() > 0) {
            RecyclerView.j((View) arrayList3.get(0));
            throw null;
        }
        if (arrayList.size() > 0) {
            arrayList.get(0).getClass();
            throw new ClassCastException();
        }
        int iE = recyclerView.f3910m.E(i4, 0);
        if (iE >= 0) {
            throw null;
        }
        throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i4 + "(offset:" + iE + ").state:" + b5.a() + recyclerView.h());
    }

    public void d() {
        ArrayList arrayList = (ArrayList) this.n;
        this.f4713l = this.f4712k;
        int size = arrayList.size() - 1;
        if (size < 0 || arrayList.size() <= this.f4713l) {
            return;
        }
        if (arrayList.get(size) != null) {
            throw new ClassCastException();
        }
        int[] iArr = RecyclerView.f3870r0;
        throw null;
    }

    @Override // io.flutter.plugin.platform.i
    public int getHeight() {
        return this.f4713l;
    }

    @Override // io.flutter.plugin.platform.i
    public long getId() {
        return ((TextureRegistry$ImageTextureEntry) this.f4714m).id();
    }

    @Override // io.flutter.plugin.platform.i
    public Surface getSurface() {
        return ((ImageReader) this.n).getSurface();
    }

    @Override // io.flutter.plugin.platform.i
    public int getWidth() {
        return this.f4712k;
    }

    @Override // io.flutter.plugin.platform.i
    public void release() {
        if (((ImageReader) this.n) != null) {
            ((TextureRegistry$ImageTextureEntry) this.f4714m).pushImage(null);
            ((ImageReader) this.n).close();
            this.n = null;
        }
        this.f4714m = null;
    }

    public D(C0091p c0091p, C0091p c0091p2, int i4, int i5, C0203m c0203m, j jVar) {
        this.f4714m = c0091p;
        this.n = c0091p2;
        this.f4712k = i4;
        this.f4713l = i5;
        this.f4715o = c0203m;
        this.f4716p = jVar;
    }

    public D(RecyclerView recyclerView) {
        this.f4716p = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.f4714m = arrayList;
        this.n = new ArrayList();
        Collections.unmodifiableList(arrayList);
        this.f4712k = 2;
        this.f4713l = 2;
    }
}

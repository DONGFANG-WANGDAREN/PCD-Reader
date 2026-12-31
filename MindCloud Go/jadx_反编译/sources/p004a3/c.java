package p004a3;

import X2.k;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import java.nio.ByteBuffer;
import k2.a;

/* JADX INFO: loaded from: classes.dex */
public final class c extends b {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f3377m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(k kVar, int i4) {
        super(0, kVar);
        this.f3377m = i4;
    }

    @Override // p004a3.b
    public final Bitmap g(ByteBuffer byteBuffer, e eVar) {
        switch (this.f3377m) {
            case 0:
                Bitmap bitmapG = super.g(byteBuffer, eVar);
                if (bitmapG != null) {
                    return bitmapG;
                }
                int iRemaining = byteBuffer.remaining();
                byte[] bArr = new byte[iRemaining];
                byteBuffer.get(bArr);
                byteBuffer.rewind();
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, iRemaining, options);
                if (eVar.d == 0) {
                    return a.c(bitmapDecodeByteArray, eVar.f3382e);
                }
                Matrix matrix = new Matrix();
                matrix.postRotate(eVar.d);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeByteArray, 0, 0, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight(), matrix, true);
                bitmapDecodeByteArray.recycle();
                return a.c(bitmapCreateBitmap, eVar.f3382e);
            default:
                return a.c(super.g(byteBuffer, eVar), eVar.f3382e);
        }
    }
}

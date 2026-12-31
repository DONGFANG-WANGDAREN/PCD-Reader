package O;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.style.ReplacementSpan;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class v extends ReplacementSpan {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final o f1351l;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Paint.FontMetricsInt f1350k = new Paint.FontMetricsInt();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f1352m = 1.0f;

    public v(o oVar) {
        D.c.c(oVar, "metadata cannot be null");
        this.f1351l = oVar;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i4, int i5, float f3, int i6, int i7, int i8, Paint paint) {
        j.a().getClass();
        o oVar = this.f1351l;
        B2.b bVar = oVar.f1327b;
        Typeface typeface = (Typeface) bVar.f164o;
        Typeface typeface2 = paint.getTypeface();
        paint.setTypeface(typeface);
        canvas.drawText((char[]) bVar.f163m, oVar.f1326a * 2, 2, f3, i7, paint);
        paint.setTypeface(typeface2);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i4, int i5, Paint.FontMetricsInt fontMetricsInt) {
        Paint.FontMetricsInt fontMetricsInt2 = this.f1350k;
        paint.getFontMetricsInt(fontMetricsInt2);
        float fAbs = Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f;
        o oVar = this.f1351l;
        P.a aVarB = oVar.b();
        int iA = aVarB.a(14);
        this.f1352m = fAbs / (iA != 0 ? ((ByteBuffer) aVarB.d).getShort(iA + aVarB.f322a) : (short) 0);
        P.a aVarB2 = oVar.b();
        int iA2 = aVarB2.a(14);
        if (iA2 != 0) {
            ((ByteBuffer) aVarB2.d).getShort(iA2 + aVarB2.f322a);
        }
        P.a aVarB3 = oVar.b();
        int iA3 = aVarB3.a(12);
        short s4 = (short) ((iA3 != 0 ? ((ByteBuffer) aVarB3.d).getShort(iA3 + aVarB3.f322a) : (short) 0) * this.f1352m);
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = fontMetricsInt2.ascent;
            fontMetricsInt.descent = fontMetricsInt2.descent;
            fontMetricsInt.top = fontMetricsInt2.top;
            fontMetricsInt.bottom = fontMetricsInt2.bottom;
        }
        return s4;
    }
}

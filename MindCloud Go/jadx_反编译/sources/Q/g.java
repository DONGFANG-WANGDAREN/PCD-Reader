package Q;

import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class g extends V.i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f f1390f;

    public g(TextView textView) {
        this.f1390f = new f(textView);
    }

    @Override // V.i
    public final void C(boolean z4) {
        if (O.j.f1315j != null) {
            this.f1390f.C(z4);
        }
    }

    @Override // V.i
    public final void E(boolean z4) {
        f fVar = this.f1390f;
        if (O.j.f1315j != null) {
            fVar.E(z4);
        } else {
            fVar.f1389h = z4;
        }
    }

    @Override // V.i
    public final TransformationMethod O(TransformationMethod transformationMethod) {
        return !(O.j.f1315j != null) ? transformationMethod : this.f1390f.O(transformationMethod);
    }

    @Override // V.i
    public final InputFilter[] k(InputFilter[] inputFilterArr) {
        return !(O.j.f1315j != null) ? inputFilterArr : this.f1390f.k(inputFilterArr);
    }

    @Override // V.i
    public final boolean t() {
        return this.f1390f.f1389h;
    }
}

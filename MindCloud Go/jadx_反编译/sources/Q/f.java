package Q;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class f extends V.i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f1388f;
    public final d g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1389h = true;

    public f(TextView textView) {
        this.f1388f = textView;
        this.g = new d(textView);
    }

    @Override // V.i
    public final void C(boolean z4) {
        if (z4) {
            TextView textView = this.f1388f;
            textView.setTransformationMethod(O(textView.getTransformationMethod()));
        }
    }

    @Override // V.i
    public final void E(boolean z4) {
        this.f1389h = z4;
        TextView textView = this.f1388f;
        textView.setTransformationMethod(O(textView.getTransformationMethod()));
        textView.setFilters(k(textView.getFilters()));
    }

    @Override // V.i
    public final TransformationMethod O(TransformationMethod transformationMethod) {
        if (this.f1389h) {
            return ((transformationMethod instanceof j) || (transformationMethod instanceof PasswordTransformationMethod)) ? transformationMethod : new j(transformationMethod);
        }
        return transformationMethod instanceof j ? ((j) transformationMethod).f1396k : transformationMethod;
    }

    @Override // V.i
    public final InputFilter[] k(InputFilter[] inputFilterArr) {
        if (!this.f1389h) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i4 = 0; i4 < inputFilterArr.length; i4++) {
                InputFilter inputFilter = inputFilterArr[i4];
                if (inputFilter instanceof d) {
                    sparseArray.put(i4, inputFilter);
                }
            }
            if (sparseArray.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArray.size()];
            int i5 = 0;
            for (int i6 = 0; i6 < length; i6++) {
                if (sparseArray.indexOfKey(i6) < 0) {
                    inputFilterArr2[i5] = inputFilterArr[i6];
                    i5++;
                }
            }
            return inputFilterArr2;
        }
        int length2 = inputFilterArr.length;
        int i7 = 0;
        while (true) {
            d dVar = this.g;
            if (i7 >= length2) {
                InputFilter[] inputFilterArr3 = new InputFilter[inputFilterArr.length + 1];
                System.arraycopy(inputFilterArr, 0, inputFilterArr3, 0, length2);
                inputFilterArr3[length2] = dVar;
                return inputFilterArr3;
            }
            if (inputFilterArr[i7] == dVar) {
                return inputFilterArr;
            }
            i7++;
        }
    }

    @Override // V.i
    public final boolean t() {
        return this.f1389h;
    }
}

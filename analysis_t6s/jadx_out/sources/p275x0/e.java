package p275x0;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;
import com.bumptech.glide.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e extends c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f38352e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f38353f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f38354g = true;

    public e(TextView textView) {
        this.f38352e = textView;
        this.f38353f = new c(textView);
    }

    @Override // com.bumptech.glide.c
    public final void Q(boolean z10) {
        if (z10) {
            TextView textView = this.f38352e;
            textView.setTransformationMethod(V(textView.getTransformationMethod()));
        }
    }

    @Override // com.bumptech.glide.c
    public final void R(boolean z10) {
        this.f38354g = z10;
        TextView textView = this.f38352e;
        textView.setTransformationMethod(V(textView.getTransformationMethod()));
        textView.setFilters(t(textView.getFilters()));
    }

    @Override // com.bumptech.glide.c
    public final TransformationMethod V(TransformationMethod transformationMethod) {
        if (this.f38354g) {
            return ((transformationMethod instanceof j) || (transformationMethod instanceof PasswordTransformationMethod)) ? transformationMethod : new j(transformationMethod);
        }
        return transformationMethod instanceof j ? ((j) transformationMethod).f38360a : transformationMethod;
    }

    @Override // com.bumptech.glide.c
    public final InputFilter[] t(InputFilter[] inputFilterArr) {
        if (!this.f38354g) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i3 = 0; i3 < inputFilterArr.length; i3++) {
                InputFilter inputFilter = inputFilterArr[i3];
                if (inputFilter instanceof c) {
                    sparseArray.put(i3, inputFilter);
                }
            }
            if (sparseArray.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArray.size()];
            int i10 = 0;
            for (int i11 = 0; i11 < length; i11++) {
                if (sparseArray.indexOfKey(i11) < 0) {
                    inputFilterArr2[i10] = inputFilterArr[i11];
                    i10++;
                }
            }
            return inputFilterArr2;
        }
        int length2 = inputFilterArr.length;
        int i12 = 0;
        while (true) {
            c cVar = this.f38353f;
            if (i12 >= length2) {
                InputFilter[] inputFilterArr3 = new InputFilter[inputFilterArr.length + 1];
                System.arraycopy(inputFilterArr, 0, inputFilterArr3, 0, length2);
                inputFilterArr3[length2] = cVar;
                return inputFilterArr3;
            }
            if (inputFilterArr[i12] == cVar) {
                return inputFilterArr;
            }
            i12++;
        }
    }

    @Override // com.bumptech.glide.c
    public final boolean y() {
        return this.f38354g;
    }
}

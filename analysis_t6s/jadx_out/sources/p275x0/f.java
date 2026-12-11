package p275x0;

import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.widget.TextView;
import com.bumptech.glide.c;
import p268w0.i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class f extends c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f38355e;

    public f(TextView textView) {
        this.f38355e = new e(textView);
    }

    @Override // com.bumptech.glide.c
    public final void Q(boolean z10) {
        if (i.c()) {
            this.f38355e.Q(z10);
        }
    }

    @Override // com.bumptech.glide.c
    public final void R(boolean z10) {
        boolean zC = i.c();
        e eVar = this.f38355e;
        if (zC) {
            eVar.R(z10);
        } else {
            eVar.f38354g = z10;
        }
    }

    @Override // com.bumptech.glide.c
    public final TransformationMethod V(TransformationMethod transformationMethod) {
        return !i.c() ? transformationMethod : this.f38355e.V(transformationMethod);
    }

    @Override // com.bumptech.glide.c
    public final InputFilter[] t(InputFilter[] inputFilterArr) {
        return !i.c() ? inputFilterArr : this.f38355e.t(inputFilterArr);
    }

    @Override // com.bumptech.glide.c
    public final boolean y() {
        return this.f38355e.f38354g;
    }
}

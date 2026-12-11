package p275x0;

import android.graphics.Rect;
import android.text.method.TransformationMethod;
import android.view.View;
import p268w0.i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class j implements TransformationMethod {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TransformationMethod f38360a;

    public j(TransformationMethod transformationMethod) {
        this.f38360a = transformationMethod;
    }

    @Override // android.text.method.TransformationMethod
    public final CharSequence getTransformation(CharSequence charSequence, View view) {
        if (view.isInEditMode()) {
            return charSequence;
        }
        TransformationMethod transformationMethod = this.f38360a;
        if (transformationMethod != null) {
            charSequence = transformationMethod.getTransformation(charSequence, view);
        }
        if (charSequence == null || i.a().b() != 1) {
            return charSequence;
        }
        i iVarA = i.a();
        iVarA.getClass();
        return iVarA.f(0, charSequence.length(), charSequence);
    }

    @Override // android.text.method.TransformationMethod
    public final void onFocusChanged(View view, CharSequence charSequence, boolean z10, int i3, Rect rect) {
        TransformationMethod transformationMethod = this.f38360a;
        if (transformationMethod != null) {
            transformationMethod.onFocusChanged(view, charSequence, z10, i3, rect);
        }
    }
}

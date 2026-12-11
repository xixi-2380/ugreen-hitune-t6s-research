package F9;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class J implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f1824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AppCompatTextView f1825b;
    public final AppCompatImageView c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AppCompatTextView f1826d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AppCompatTextView f1827e;

    public J(ConstraintLayout constraintLayout, AppCompatTextView appCompatTextView, AppCompatImageView appCompatImageView, AppCompatTextView appCompatTextView2, AppCompatTextView appCompatTextView3) {
        this.f1824a = constraintLayout;
        this.f1825b = appCompatTextView;
        this.c = appCompatImageView;
        this.f1826d = appCompatTextView2;
        this.f1827e = appCompatTextView3;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f1824a;
    }
}

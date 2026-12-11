package F9;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class X implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f1864a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AppCompatImageView f1865b;
    public final TextView c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f1866d;

    public X(ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, TextView textView, TextView textView2) {
        this.f1864a = constraintLayout;
        this.f1865b = appCompatImageView;
        this.c = textView;
        this.f1866d = textView2;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f1864a;
    }
}

package F9;

import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e0 implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f1900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FrameLayout f1901b;
    public final AppCompatImageView c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AppCompatTextView f1902d;

    public e0(ConstraintLayout constraintLayout, FrameLayout frameLayout, AppCompatImageView appCompatImageView, AppCompatTextView appCompatTextView) {
        this.f1900a = constraintLayout;
        this.f1901b = frameLayout;
        this.c = appCompatImageView;
        this.f1902d = appCompatTextView;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f1900a;
    }
}

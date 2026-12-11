package F9;

import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b0 implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinearLayout f1881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AppCompatImageView f1882b;
    public final AppCompatImageView c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AppCompatTextView f1883d;

    public b0(LinearLayout linearLayout, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, AppCompatTextView appCompatTextView) {
        this.f1881a = linearLayout;
        this.f1882b = appCompatImageView;
        this.c = appCompatImageView2;
        this.f1883d = appCompatTextView;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f1881a;
    }
}

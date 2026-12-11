package F9;

import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c0 implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinearLayout f1888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f1889b;
    public final AppCompatImageView c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AppCompatTextView f1890d;

    public c0(LinearLayout linearLayout, View view, AppCompatImageView appCompatImageView, AppCompatTextView appCompatTextView) {
        this.f1888a = linearLayout;
        this.f1889b = view;
        this.c = appCompatImageView;
        this.f1890d = appCompatTextView;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f1888a;
    }
}

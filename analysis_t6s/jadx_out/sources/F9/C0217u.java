package F9;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: renamed from: F9.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C0217u implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f2021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f2022b;
    public final ImageView c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinearLayout f2023d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinearLayout f2024e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f2025f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextView f2026g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextView f2027h;

    public C0217u(ConstraintLayout constraintLayout, TextView textView, ImageView imageView, LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView2, TextView textView3, TextView textView4) {
        this.f2021a = constraintLayout;
        this.f2022b = textView;
        this.c = imageView;
        this.f2023d = linearLayout;
        this.f2024e = linearLayout2;
        this.f2025f = textView2;
        this.f2026g = textView3;
        this.f2027h = textView4;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f2021a;
    }
}

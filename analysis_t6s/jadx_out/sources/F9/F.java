package F9;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.ugreen.uikit.widget.UButton;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class F implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f1799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final UButton f1800b;
    public final ConstraintLayout c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AppCompatImageView f1801d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AppCompatImageView f1802e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinearLayout f1803f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final RecyclerView f1804g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextView f1805h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextView f1806i;
    public final TextView j;
    public final TextView k;

    public F(ConstraintLayout constraintLayout, UButton uButton, ConstraintLayout constraintLayout2, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, LinearLayout linearLayout, RecyclerView recyclerView, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.f1799a = constraintLayout;
        this.f1800b = uButton;
        this.c = constraintLayout2;
        this.f1801d = appCompatImageView;
        this.f1802e = appCompatImageView2;
        this.f1803f = linearLayout;
        this.f1804g = recyclerView;
        this.f1805h = textView;
        this.f1806i = textView2;
        this.j = textView3;
        this.k = textView4;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f1799a;
    }
}

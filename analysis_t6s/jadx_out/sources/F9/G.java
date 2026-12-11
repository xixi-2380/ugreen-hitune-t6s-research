package F9;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.helper.widget.Flow;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class G implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f1807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Flow f1808b;
    public final ImageView c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FrameLayout f1809d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RecyclerView f1810e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f1811f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextView f1812g;

    public G(ConstraintLayout constraintLayout, Flow flow, ImageView imageView, FrameLayout frameLayout, RecyclerView recyclerView, TextView textView, TextView textView2) {
        this.f1807a = constraintLayout;
        this.f1808b = flow;
        this.c = imageView;
        this.f1809d = frameLayout;
        this.f1810e = recyclerView;
        this.f1811f = textView;
        this.f1812g = textView2;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f1807a;
    }
}

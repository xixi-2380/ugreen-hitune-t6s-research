package p049da;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.utils.widget.ImageFilterView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.ugreen.uikit.widget.UListItemView;
import p015b1.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final UListItemView f30128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConstraintLayout f30129b;
    public final ImageView c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageView f30130d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ImageView f30131e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f30132f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextView f30133g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextView f30134h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final View f30135i;
    public final View j;
    public final ImageFilterView k;

    public d(UListItemView uListItemView, ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, TextView textView, TextView textView2, TextView textView3, View view, View view2, ImageFilterView imageFilterView) {
        this.f30128a = uListItemView;
        this.f30129b = constraintLayout;
        this.c = imageView;
        this.f30130d = imageView2;
        this.f30131e = imageView3;
        this.f30132f = textView;
        this.f30133g = textView2;
        this.f30134h = textView3;
        this.f30135i = view;
        this.j = view2;
        this.k = imageFilterView;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f30128a;
    }
}

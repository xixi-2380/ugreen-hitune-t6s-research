package p198p9;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.ugreen.commonui.view.ShapeTextView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinearLayout f37142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ShapeTextView f37143b;
    public final ShapeTextView c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageView f37144d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f37145e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f37146f;

    public a(LinearLayout linearLayout, ShapeTextView shapeTextView, ShapeTextView shapeTextView2, ImageView imageView, TextView textView, TextView textView2) {
        this.f37142a = linearLayout;
        this.f37143b = shapeTextView;
        this.c = shapeTextView2;
        this.f37144d = imageView;
        this.f37145e = textView;
        this.f37146f = textView2;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f37142a;
    }
}

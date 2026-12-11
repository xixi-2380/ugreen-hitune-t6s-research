package p186ob;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.airbnb.lottie.LottieAnimationView;
import p015b1.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CardView f36311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f36312b;
    public final TextView c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f36313d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f36314e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f36315f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextView f36316g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final View f36317h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final View f36318i;
    public final LottieAnimationView j;
    public final TextView k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Button f36319l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final TextView f36320m;

    public b(CardView cardView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, View view, View view2, LottieAnimationView lottieAnimationView, TextView textView7, Button button, TextView textView8) {
        this.f36311a = cardView;
        this.f36312b = textView;
        this.c = textView2;
        this.f36313d = textView3;
        this.f36314e = textView4;
        this.f36315f = textView5;
        this.f36316g = textView6;
        this.f36317h = view;
        this.f36318i = view2;
        this.j = lottieAnimationView;
        this.k = textView7;
        this.f36319l = button;
        this.f36320m = textView8;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f36311a;
    }
}

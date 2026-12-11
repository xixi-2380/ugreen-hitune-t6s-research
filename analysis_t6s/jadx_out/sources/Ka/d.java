package Ka;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.journeyapps.barcodescanner.DecoratedBarcodeView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RelativeLayout f3114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f3115b;
    public final TextView c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f3116d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f3117e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f3118f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextView f3119g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final View f3120h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final View f3121i;
    public final LottieAnimationView j;
    public final DecoratedBarcodeView k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ConstraintLayout f3122l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final TextView f3123m;

    public d(RelativeLayout relativeLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, View view, View view2, LottieAnimationView lottieAnimationView, DecoratedBarcodeView decoratedBarcodeView, ConstraintLayout constraintLayout, TextView textView7) {
        this.f3114a = relativeLayout;
        this.f3115b = textView;
        this.c = textView2;
        this.f3116d = textView3;
        this.f3117e = textView4;
        this.f3118f = textView5;
        this.f3119g = textView6;
        this.f3120h = view;
        this.f3121i = view2;
        this.j = lottieAnimationView;
        this.k = decoratedBarcodeView;
        this.f3122l = constraintLayout;
        this.f3123m = textView7;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f3114a;
    }
}

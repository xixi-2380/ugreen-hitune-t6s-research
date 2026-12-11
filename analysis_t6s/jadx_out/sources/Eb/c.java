package Eb;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.airbnb.lottie.LottieAnimationView;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.ugreen.iot.R;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f1361b;
    public final View c;

    public /* synthetic */ c(View view, View view2, int i3) {
        this.f1360a = i3;
        this.f1361b = view;
        this.c = view2;
    }

    public static c a(View view) {
        ProgressBar progressBar = (ProgressBar) p095h3.d.t(R.id.progressView, view);
        if (progressBar != null) {
            return new c(view, progressBar, 1);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.progressView)));
    }

    public static c b(View view) {
        int i3 = R.id._guidelineBottom;
        if (((Guideline) p095h3.d.t(R.id._guidelineBottom, view)) != null) {
            i3 = R.id._guidelineEnd;
            if (((Guideline) p095h3.d.t(R.id._guidelineEnd, view)) != null) {
                i3 = R.id._guidelineStart;
                if (((Guideline) p095h3.d.t(R.id._guidelineStart, view)) != null) {
                    i3 = R.id.responseButton;
                    Button button = (Button) p095h3.d.t(R.id.responseButton, view);
                    if (button != null) {
                        return new c(view, button, 3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    public static c c(View view) {
        int i3 = R.id.closeBtn;
        ImageView imageView = (ImageView) p095h3.d.t(R.id.closeBtn, view);
        if (imageView != null) {
            i3 = R.id.endGuide;
            if (((Guideline) p095h3.d.t(R.id.endGuide, view)) != null) {
                i3 = R.id.startGuide;
                if (((Guideline) p095h3.d.t(R.id.startGuide, view)) != null) {
                    return new c(view, imageView, 7);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @Override // p015b1.a
    public final View getRoot() {
        switch (this.f1360a) {
            case 0:
                return (ConstraintLayout) this.f1361b;
            case 1:
                return this.f1361b;
            case 2:
                return this.f1361b;
            case 3:
                return this.f1361b;
            case 4:
                return (ShimmerFrameLayout) this.f1361b;
            case 5:
                return (LinearLayout) this.f1361b;
            case 6:
                return (ConstraintLayout) this.f1361b;
            case 7:
                return this.f1361b;
            default:
                return (LinearLayout) this.f1361b;
        }
    }

    public c(ConstraintLayout constraintLayout, b bVar, b bVar2, LottieAnimationView lottieAnimationView) {
        this.f1360a = 0;
        this.f1361b = constraintLayout;
        this.c = lottieAnimationView;
    }
}

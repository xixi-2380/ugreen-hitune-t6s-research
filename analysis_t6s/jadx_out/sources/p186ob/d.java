package p186ob;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.airbnb.lottie.LottieAnimationView;
import io.mimi.sdk.ux.widget.StyledNumberPicker;
import p015b1.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CardView f36323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f36324b;
    public final TextView c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LottieAnimationView f36325d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final StyledNumberPicker f36326e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Button f36327f;

    public d(CardView cardView, TextView textView, TextView textView2, LottieAnimationView lottieAnimationView, StyledNumberPicker styledNumberPicker, Button button) {
        this.f36323a = cardView;
        this.f36324b = textView;
        this.c = textView2;
        this.f36325d = lottieAnimationView;
        this.f36326e = styledNumberPicker;
        this.f36327f = button;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f36323a;
    }
}

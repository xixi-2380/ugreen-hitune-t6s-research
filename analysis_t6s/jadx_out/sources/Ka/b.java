package Ka;

import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f3105a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LottieAnimationView f3106b;
    public final Button c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Button f3107d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final EditText f3108e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextInputLayout f3109f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final EditText f3110g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextInputLayout f3111h;

    public b(ConstraintLayout constraintLayout, LottieAnimationView lottieAnimationView, Button button, Button button2, EditText editText, TextInputLayout textInputLayout, EditText editText2, TextInputLayout textInputLayout2) {
        this.f3105a = constraintLayout;
        this.f3106b = lottieAnimationView;
        this.c = button;
        this.f3107d = button2;
        this.f3108e = editText;
        this.f3109f = textInputLayout;
        this.f3110g = editText2;
        this.f3111h = textInputLayout2;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f3105a;
    }
}

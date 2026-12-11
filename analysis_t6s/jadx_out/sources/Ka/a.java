package Ka;

import android.view.View;
import android.widget.Button;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f3103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AppCompatEditText f3104b;
    public final TextInputLayout c;

    public a(ConstraintLayout constraintLayout, AppCompatEditText appCompatEditText, TextInputLayout textInputLayout, Button button) {
        this.f3103a = constraintLayout;
        this.f3104b = appCompatEditText;
        this.c = textInputLayout;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f3103a;
    }
}

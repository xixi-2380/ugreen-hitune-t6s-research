package F9;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.ugreen.uikit.widget.UButton;
import com.ugreen.uikit.widget.UStateInputView;

/* JADX INFO: renamed from: F9.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C0201d implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f1891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final UButton f1892b;
    public final TextView c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final UStateInputView f1893d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final UStateInputView f1894e;

    public C0201d(ConstraintLayout constraintLayout, UButton uButton, TextView textView, UStateInputView uStateInputView, UStateInputView uStateInputView2) {
        this.f1891a = constraintLayout;
        this.f1892b = uButton;
        this.c = textView;
        this.f1893d = uStateInputView;
        this.f1894e = uStateInputView2;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f1891a;
    }
}

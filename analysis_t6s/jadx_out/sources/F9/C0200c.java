package F9;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.ugreen.uikit.widget.UButton;
import com.ugreen.uikit.widget.UStateInputView;

/* JADX INFO: renamed from: F9.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C0200c implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f1884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final UButton f1885b;
    public final TextView c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f1886d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final UStateInputView f1887e;

    public C0200c(ConstraintLayout constraintLayout, UButton uButton, TextView textView, TextView textView2, UStateInputView uStateInputView) {
        this.f1884a = constraintLayout;
        this.f1885b = uButton;
        this.c = textView;
        this.f1886d = textView2;
        this.f1887e = uStateInputView;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f1884a;
    }
}

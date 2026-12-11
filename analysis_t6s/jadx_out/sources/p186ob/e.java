package p186ob;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import p015b1.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f36328a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f36329b;
    public final Button c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f36330d;

    public e(ConstraintLayout constraintLayout, TextView textView, Button button, TextView textView2) {
        this.f36328a = constraintLayout;
        this.f36329b = textView;
        this.c = button;
        this.f36330d = textView2;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f36328a;
    }
}

package p198p9;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import p015b1.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f37150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f37151b;
    public final TextView c;

    public c(ConstraintLayout constraintLayout, TextView textView, TextView textView2) {
        this.f37150a = constraintLayout;
        this.f37151b = textView;
        this.c = textView2;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f37150a;
    }
}

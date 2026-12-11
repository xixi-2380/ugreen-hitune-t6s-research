package F9;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class j0 implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f1936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f1937b;

    public j0(ConstraintLayout constraintLayout, TextView textView) {
        this.f1936a = constraintLayout;
        this.f1937b = textView;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f1936a;
    }
}

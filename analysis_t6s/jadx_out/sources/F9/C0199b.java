package F9;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.ugreen.uikit.widget.USwitch;

/* JADX INFO: renamed from: F9.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C0199b implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f1879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final USwitch f1880b;
    public final TextView c;

    public C0199b(ConstraintLayout constraintLayout, USwitch uSwitch, TextView textView) {
        this.f1879a = constraintLayout;
        this.f1880b = uSwitch;
        this.c = textView;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f1879a;
    }
}

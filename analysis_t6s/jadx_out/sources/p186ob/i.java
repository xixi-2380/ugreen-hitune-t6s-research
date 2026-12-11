package p186ob;

import android.view.View;
import android.widget.Button;
import androidx.core.widget.NestedScrollView;
import p015b1.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NestedScrollView f36340a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Button f36341b;
    public final NestedScrollView c;

    public i(NestedScrollView nestedScrollView, Button button, NestedScrollView nestedScrollView2) {
        this.f36340a = nestedScrollView;
        this.f36341b = button;
        this.c = nestedScrollView2;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f36340a;
    }
}

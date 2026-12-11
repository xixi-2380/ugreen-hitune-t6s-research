package Ka;

import android.view.View;
import android.widget.Button;
import android.widget.RelativeLayout;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RelativeLayout f3112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Button f3113b;

    public c(RelativeLayout relativeLayout, Button button) {
        this.f3112a = relativeLayout;
        this.f3113b = button;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f3112a;
    }
}

package Eb;

import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinearLayout f1392b;
    public final Button c;

    public /* synthetic */ i(LinearLayout linearLayout, Button button, int i3) {
        this.f1391a = i3;
        this.f1392b = linearLayout;
        this.c = button;
    }

    @Override // p015b1.a
    public final View getRoot() {
        switch (this.f1391a) {
            case 0:
                break;
        }
        return this.f1392b;
    }
}

package Eb;

import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ViewGroup f1384b;

    public /* synthetic */ g(ViewGroup viewGroup, int i3) {
        this.f1383a = i3;
        this.f1384b = viewGroup;
    }

    @Override // p015b1.a
    public final View getRoot() {
        switch (this.f1383a) {
            case 0:
                return (LinearLayout) this.f1384b;
            case 1:
                return (LinearLayout) this.f1384b;
            default:
                return (FrameLayout) this.f1384b;
        }
    }

    public g(LinearLayout linearLayout, Button button) {
        this.f1383a = 0;
        this.f1384b = linearLayout;
    }
}

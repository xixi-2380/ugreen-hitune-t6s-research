package F9;

import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: renamed from: F9.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C0205h implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FrameLayout f1922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FrameLayout f1923b;

    public C0205h(FrameLayout frameLayout, FrameLayout frameLayout2) {
        this.f1922a = frameLayout;
        this.f1923b = frameLayout2;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f1922a;
    }
}

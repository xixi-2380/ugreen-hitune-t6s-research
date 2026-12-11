package F9;

import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.ugreen.uikit.widget.UBottomNavigationView;

/* JADX INFO: renamed from: F9.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C0210m implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f1957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final UBottomNavigationView f1958b;
    public final FrameLayout c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FrameLayout f1959d;

    public C0210m(ConstraintLayout constraintLayout, UBottomNavigationView uBottomNavigationView, FrameLayout frameLayout, FrameLayout frameLayout2) {
        this.f1957a = constraintLayout;
        this.f1958b = uBottomNavigationView;
        this.c = frameLayout;
        this.f1959d = frameLayout2;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f1957a;
    }
}

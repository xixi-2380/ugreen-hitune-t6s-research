package Eb;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.airbnb.lottie.LottieAnimationView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class j implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f1393a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f1394b;
    public final b c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Group f1395d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LottieAnimationView f1396e;

    public j(ConstraintLayout constraintLayout, b bVar, b bVar2, Group group, LottieAnimationView lottieAnimationView) {
        this.f1393a = constraintLayout;
        this.f1394b = bVar;
        this.c = bVar2;
        this.f1395d = group;
        this.f1396e = lottieAnimationView;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f1393a;
    }
}

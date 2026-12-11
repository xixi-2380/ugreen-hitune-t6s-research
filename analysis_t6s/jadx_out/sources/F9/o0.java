package F9;

import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.ugreen.uikit.widget.UListItemView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class o0 implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f1993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f1994b;
    public final UListItemView c;

    public o0(ConstraintLayout constraintLayout, ImageView imageView, UListItemView uListItemView) {
        this.f1993a = constraintLayout;
        this.f1994b = imageView;
        this.c = uListItemView;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f1993a;
    }
}

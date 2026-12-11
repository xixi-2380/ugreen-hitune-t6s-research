package androidx.compose.ui.platform;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.compose.runtime.C0701s0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c1 implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f11924b;
    public final /* synthetic */ Object c;

    public /* synthetic */ c1(Object obj, int i3, View view) {
        this.f11923a = i3;
        this.f11924b = view;
        this.c = obj;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        int i3 = this.f11923a;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        switch (this.f11923a) {
            case 0:
                this.f11924b.removeOnAttachStateChangeListener(this);
                ((C0701s0) this.c).w();
                break;
            default:
                ((AppCompatImageView) this.f11924b).removeOnAttachStateChangeListener(this);
                com.ugreen.common.utils.g.l(((F9.c0) this.c).c);
                break;
        }
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }
}

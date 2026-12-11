package androidx.appcompat.widget;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class T0 implements View.OnFocusChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC0319c1 f7727a;

    public T0(AbstractC0319c1 abstractC0319c1) {
        this.f7727a = abstractC0319c1;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z10) {
        AbstractC0319c1 abstractC0319c1 = this.f7727a;
        View.OnFocusChangeListener onFocusChangeListener = abstractC0319c1.f7814M;
        if (onFocusChangeListener != null) {
            onFocusChangeListener.onFocusChange(abstractC0319c1, z10);
        }
    }
}

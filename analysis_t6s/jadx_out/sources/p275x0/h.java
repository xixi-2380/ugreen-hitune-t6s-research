package p275x0;

import android.widget.EditText;
import java.lang.ref.WeakReference;
import p268w0.g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class h extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f38357a;

    public h(EditText editText) {
        this.f38357a = new WeakReference(editText);
    }

    @Override // p268w0.g
    public final void b() {
        i.a((EditText) this.f38357a.get(), 1);
    }
}

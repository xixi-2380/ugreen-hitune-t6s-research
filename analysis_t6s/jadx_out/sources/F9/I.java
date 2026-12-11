package F9;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class I implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f1820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Eb.c f1821b;
    public final Eb.b c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Eb.g f1822d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Eb.b f1823e;

    public I(ConstraintLayout constraintLayout, Eb.c cVar, Eb.b bVar, Eb.g gVar, Eb.b bVar2) {
        this.f1820a = constraintLayout;
        this.f1821b = cVar;
        this.c = bVar;
        this.f1822d = gVar;
        this.f1823e = bVar2;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f1820a;
    }
}

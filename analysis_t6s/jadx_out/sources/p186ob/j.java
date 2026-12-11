package p186ob;

import Eb.i;
import android.view.View;
import android.widget.ScrollView;
import p015b1.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class j implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ScrollView f36342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f36343b;

    public j(ScrollView scrollView, i iVar) {
        this.f36342a = scrollView;
        this.f36343b = iVar;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f36342a;
    }
}

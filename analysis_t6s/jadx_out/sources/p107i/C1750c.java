package p107i;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: renamed from: i.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C1750c implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1753f f30909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1751d f30910b;

    public C1750c(C1751d c1751d, C1753f c1753f) {
        this.f30910b = c1751d;
        this.f30909a = c1753f;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i3, long j) {
        C1751d c1751d = this.f30910b;
        DialogInterface.OnClickListener onClickListener = c1751d.f30926s;
        C1753f c1753f = this.f30909a;
        onClickListener.onClick(c1753f.f30937b, i3);
        if (c1751d.f30928u) {
            return;
        }
        c1753f.f30937b.dismiss();
    }
}

package p128ja;

import K5.d;
import androidx.p011lifecycle.AbstractC0960s;
import androidx.p011lifecycle.C;
import androidx.p011lifecycle.InterfaceC0949g;
import com.ugreen.iot.utils.i;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements InterfaceC0949g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC0960s f33523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f33524b;
    public final /* synthetic */ i c;

    public h(AbstractC0960s abstractC0960s, d dVar, i iVar) {
        this.f33523a = abstractC0960s;
        this.f33524b = dVar;
        this.c = iVar;
    }

    @Override // androidx.p011lifecycle.InterfaceC0949g
    public final void onDestroy(C c) {
        a aVar = k.f33532b;
        if (aVar != null) {
            LinkedList linkedList = aVar.f33507g;
            linkedList.remove(this.f33524b);
            aVar.c.remove(this.c);
            String str = k.f33531a;
            k.p("removeBluetoothListener owner destroy: state size=" + linkedList.size());
        }
        this.f33523a.c(this);
    }
}

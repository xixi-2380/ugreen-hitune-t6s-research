package androidx.fragment.app;

import android.os.Bundle;
import android.util.Log;
import androidx.p011lifecycle.AbstractC0960s;
import androidx.p011lifecycle.InterfaceC0966y;
import androidx.p011lifecycle.Lifecycle$Event;
import java.util.Map;

/* JADX INFO: renamed from: androidx.fragment.app.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0906b0 implements InterfaceC0966y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f12974a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p0 f12975b;
    public final /* synthetic */ AbstractC0960s c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractC0924k0 f12976d;

    public C0906b0(AbstractC0924k0 abstractC0924k0, String str, p0 p0Var, AbstractC0960s abstractC0960s) {
        this.f12976d = abstractC0924k0;
        this.f12974a = str;
        this.f12975b = p0Var;
        this.c = abstractC0960s;
    }

    @Override // androidx.p011lifecycle.InterfaceC0966y
    public final void onStateChanged(androidx.p011lifecycle.C c, Lifecycle$Event lifecycle$Event) {
        Bundle bundle;
        AbstractC0924k0 abstractC0924k0 = this.f12976d;
        Map map = abstractC0924k0.f13028m;
        Lifecycle$Event lifecycle$Event2 = Lifecycle$Event.ON_START;
        String str = this.f12974a;
        if (lifecycle$Event == lifecycle$Event2 && (bundle = (Bundle) map.get(str)) != null) {
            this.f12975b.a(str, bundle);
            map.remove(str);
            if (AbstractC0924k0.N(2)) {
                Log.v("FragmentManager", "Clearing fragment result with key " + str);
            }
        }
        if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
            this.c.c(this);
            abstractC0924k0.f13029n.remove(str);
        }
    }
}

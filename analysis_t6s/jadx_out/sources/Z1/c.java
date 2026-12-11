package Z1;

import android.content.Context;
import android.net.ConnectivityManager;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f6448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.bumptech.glide.k f6449b;

    public c(Context context, com.bumptech.glide.k kVar) {
        this.f6448a = context.getApplicationContext();
        this.f6449b = kVar;
    }

    @Override // Z1.h
    public final void onStart() {
        p pVarE = p.e(this.f6448a);
        com.bumptech.glide.k kVar = this.f6449b;
        synchronized (pVarE) {
            ((HashSet) pVarE.f6473d).add(kVar);
            pVarE.g();
        }
    }

    @Override // Z1.h
    public final void onStop() {
        p pVarE = p.e(this.f6448a);
        com.bumptech.glide.k kVar = this.f6449b;
        synchronized (pVarE) {
            ((HashSet) pVarE.f6473d).remove(kVar);
            if (pVarE.f6472b && ((HashSet) pVarE.f6473d).isEmpty()) {
                E4.c cVar = (E4.c) pVarE.c;
                ((ConnectivityManager) ((com.bumptech.glide.load.engine.m) cVar.c).get()).unregisterNetworkCallback((o) cVar.f1247d);
                pVarE.f6472b = false;
            }
        }
    }

    @Override // Z1.h
    public final void onDestroy() {
    }
}

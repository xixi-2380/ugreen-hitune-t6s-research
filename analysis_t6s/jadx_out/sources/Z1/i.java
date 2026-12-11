package Z1;

import androidx.p011lifecycle.AbstractC0960s;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class i implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC0960s f6452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ X1.b f6453b;

    public i(X1.b bVar, AbstractC0960s abstractC0960s) {
        this.f6453b = bVar;
        this.f6452a = abstractC0960s;
    }

    @Override // Z1.h
    public final void onDestroy() {
        ((HashMap) this.f6453b.f5600b).remove(this.f6452a);
    }

    @Override // Z1.h
    public final void onStart() {
    }

    @Override // Z1.h
    public final void onStop() {
    }
}

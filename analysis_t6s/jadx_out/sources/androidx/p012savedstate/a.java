package androidx.p012savedstate;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import p107i.AbstractActivityC1757j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13653a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f13654b;

    public a(f fVar) {
        this.f13653a = 0;
        this.f13654b = new LinkedHashSet();
        fVar.c("androidx.savedstate.Restarter", this);
    }

    @Override // androidx.p012savedstate.e
    public final Bundle saveState() {
        switch (this.f13653a) {
            case 0:
                Bundle bundle = new Bundle();
                bundle.putStringArrayList("classes_to_restore", new ArrayList<>((LinkedHashSet) this.f13654b));
                return bundle;
            default:
                Bundle bundle2 = new Bundle();
                ((AbstractActivityC1757j) this.f13654b).getDelegate().getClass();
                return bundle2;
        }
    }

    public a(AbstractActivityC1757j abstractActivityC1757j) {
        this.f13653a = 1;
        this.f13654b = abstractActivityC1757j;
    }
}

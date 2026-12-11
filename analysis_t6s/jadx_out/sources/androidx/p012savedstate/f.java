package androidx.p012savedstate;

import android.os.Bundle;
import androidx.p011lifecycle.C0957o;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.jvm.internal.h;
import p189p.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f13659b;
    public Bundle c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f13660d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f13661e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p189p.f f13658a = new p189p.f();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f13662f = true;

    public final Bundle a(String key) {
        h.g(key, "key");
        if (!this.f13660d) {
            throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        }
        Bundle bundle = this.c;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle.getBundle(key);
        Bundle bundle3 = this.c;
        if (bundle3 != null) {
            bundle3.remove(key);
        }
        Bundle bundle4 = this.c;
        if (bundle4 != null && !bundle4.isEmpty()) {
            return bundle2;
        }
        this.c = null;
        return bundle2;
    }

    public final e b() {
        String str;
        e eVar;
        Iterator it = this.f13658a.iterator();
        do {
            b bVar = (b) it;
            if (!bVar.hasNext()) {
                return null;
            }
            Map.Entry components = (Map.Entry) bVar.next();
            h.f(components, "components");
            str = (String) components.getKey();
            eVar = (e) components.getValue();
        } while (!h.b(str, "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return eVar;
    }

    public final void c(String str, e provider) {
        h.g(provider, "provider");
        if (((e) this.f13658a.b(str, provider)) != null) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
        }
    }

    public final void d() {
        if (!this.f13662f) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        a aVar = this.f13661e;
        if (aVar == null) {
            aVar = new a(this);
        }
        this.f13661e = aVar;
        try {
            C0957o.class.getDeclaredConstructor(null);
            a aVar2 = this.f13661e;
            if (aVar2 != null) {
                ((LinkedHashSet) aVar2.f13654b).add(C0957o.class.getName());
            }
        } catch (NoSuchMethodException e10) {
            throw new IllegalArgumentException("Class " + C0957o.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e10);
        }
    }
}

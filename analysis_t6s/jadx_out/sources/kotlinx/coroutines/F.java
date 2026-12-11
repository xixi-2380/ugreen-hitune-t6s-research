package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final I f35050a;

    static {
        String property;
        kotlinx.coroutines.android.d dVar;
        I i3;
        int i10 = kotlinx.coroutines.internal.t.f35307a;
        try {
            property = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null ? Boolean.parseBoolean(property) : false) {
            Zc.e eVar = L.f35054a;
            dVar = kotlinx.coroutines.internal.m.f35302a;
            kotlinx.coroutines.android.d dVar2 = dVar.f35075f;
            if (dVar == null) {
                i3 = dVar;
                i3 = E.j;
            }
        } else {
            i3 = E.j;
        }
        i3 = dVar;
        f35050a = i3;
    }
}

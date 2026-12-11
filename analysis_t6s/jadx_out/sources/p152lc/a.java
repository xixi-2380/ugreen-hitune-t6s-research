package p152lc;

import java.util.ServiceLoader;
import kotlin.collections.s;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.storage.k;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements p051dc.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f35676b = new a(0);
    public static final a c = new a(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35677a;

    public /* synthetic */ a(int i3) {
        this.f35677a = i3;
    }

    @Override // p051dc.a
    public final Object invoke() {
        switch (this.f35677a) {
            case 0:
                b bVar = b.f35678a;
                ServiceLoader serviceLoaderLoad = ServiceLoader.load(c.class, c.class.getClassLoader());
                h.d(serviceLoaderLoad);
                c cVar = (c) s.D0(serviceLoaderLoad);
                if (cVar != null) {
                    return cVar;
                }
                throw new IllegalStateException("No BuiltInsLoader implementation was found. Please ensure that the META-INF/services/ is not stripped from your application and that the Java virtual machine is not running under a security manager");
            default:
                e eVar = new e(new k("DefaultBuiltIns"));
                eVar.c(false);
                return eVar;
        }
    }
}

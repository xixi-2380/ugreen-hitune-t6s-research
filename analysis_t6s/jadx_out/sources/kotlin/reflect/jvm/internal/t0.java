package kotlin.reflect.jvm.internal;

import java.lang.ref.SoftReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class t0 implements p051dc.a {
    public static final u0 c = new u0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p051dc.a f34951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile SoftReference f34952b;

    public t0(p051dc.a aVar, Object obj) {
        if (aVar == null) {
            throw new IllegalArgumentException("Argument for @NotNull parameter 'initializer' of kotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal.<init> must not be null");
        }
        this.f34952b = null;
        this.f34951a = aVar;
        if (obj != null) {
            this.f34952b = new SoftReference(obj);
        }
    }

    @Override // p051dc.a
    public final Object invoke() {
        Object obj;
        Object obj2 = c;
        SoftReference softReference = this.f34952b;
        if (softReference != null && (obj = softReference.get()) != null) {
            if (obj == obj2) {
                return null;
            }
            return obj;
        }
        Object objInvoke = this.f34951a.invoke();
        if (objInvoke != null) {
            obj2 = objInvoke;
        }
        this.f34952b = new SoftReference(obj2);
        return objInvoke;
    }
}

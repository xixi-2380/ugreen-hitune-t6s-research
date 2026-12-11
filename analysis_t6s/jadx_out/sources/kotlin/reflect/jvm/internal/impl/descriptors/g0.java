package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f34069b;

    public g0(String str, boolean z10) {
        this.f34068a = str;
        this.f34069b = z10;
    }

    public Integer a(g0 visibility) {
        kotlin.jvm.internal.h.g(visibility, "visibility");
        Map map = f0.f34067a;
        if (this == visibility) {
            return 0;
        }
        Map map2 = f0.f34067a;
        Integer num = (Integer) map2.get(this);
        Integer num2 = (Integer) map2.get(visibility);
        if (num == null || num2 == null || num.equals(num2)) {
            return null;
        }
        return Integer.valueOf(num.intValue() - num2.intValue());
    }

    public String b() {
        return this.f34068a;
    }

    public final String toString() {
        return b();
    }

    public g0 c() {
        return this;
    }
}

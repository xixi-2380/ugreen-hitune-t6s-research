package we;

import java.lang.reflect.Method;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Method f38335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ThreadMode f38336b;
    public final Class c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f38337d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f38338e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f38339f;

    public l(Method method, Class cls, ThreadMode threadMode, int i3, boolean z10) {
        this.f38335a = method;
        this.f38336b = threadMode;
        this.c = cls;
        this.f38337d = i3;
        this.f38338e = z10;
    }

    public final synchronized void a() {
        if (this.f38339f == null) {
            StringBuilder sb2 = new StringBuilder(64);
            sb2.append(this.f38335a.getDeclaringClass().getName());
            sb2.append('#');
            sb2.append(this.f38335a.getName());
            sb2.append('(');
            sb2.append(this.c.getName());
            this.f38339f = sb2.toString();
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        a();
        l lVar = (l) obj;
        lVar.a();
        return this.f38339f.equals(lVar.f38339f);
    }

    public final int hashCode() {
        return this.f38335a.hashCode();
    }
}

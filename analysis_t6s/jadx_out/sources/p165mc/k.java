package p165mc;

import androidx.compose.foundation.text.o;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.name.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f35955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f35956b;

    public k(String str, c packageFqName) {
        h.g(packageFqName, "packageFqName");
        this.f35955a = packageFqName;
        this.f35956b = str;
    }

    public final kotlin.reflect.jvm.internal.impl.name.h a(int i3) {
        return kotlin.reflect.jvm.internal.impl.name.h.e(this.f35956b + i3);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f35955a);
        sb2.append('.');
        return o.t(sb2, this.f35956b, 'N');
    }
}

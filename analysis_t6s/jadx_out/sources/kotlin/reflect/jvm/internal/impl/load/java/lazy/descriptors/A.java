package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import androidx.appcompat.widget.d1;
import java.util.ArrayList;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC2037w f34177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f34178b;
    public final ArrayList c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f34179d;

    public A(AbstractC2037w abstractC2037w, List valueParameters, ArrayList arrayList, List errors) {
        kotlin.jvm.internal.h.g(valueParameters, "valueParameters");
        kotlin.jvm.internal.h.g(errors, "errors");
        this.f34177a = abstractC2037w;
        this.f34178b = valueParameters;
        this.c = arrayList;
        this.f34179d = errors;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof A)) {
            return false;
        }
        A a2 = (A) obj;
        return this.f34177a.equals(a2.f34177a) && kotlin.jvm.internal.h.b(this.f34178b, a2.f34178b) && this.c.equals(a2.c) && kotlin.jvm.internal.h.b(this.f34179d, a2.f34179d);
    }

    public final int hashCode() {
        return this.f34179d.hashCode() + d1.e((this.c.hashCode() + androidx.compose.foundation.text.o.e(this.f34178b, this.f34177a.hashCode() * 961, 31)) * 31, 31, false);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MethodSignatureData(returnType=");
        sb2.append(this.f34177a);
        sb2.append(", receiverType=null, valueParameters=");
        sb2.append(this.f34178b);
        sb2.append(", typeParameters=");
        sb2.append(this.c);
        sb2.append(", hasStableParameterNames=false, errors=");
        return D0.c.o(sb2, this.f34179d, ')');
    }
}

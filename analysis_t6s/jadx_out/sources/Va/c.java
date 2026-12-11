package Va;

import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f5375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SuspendLambda f5376b;

    /* JADX WARN: Multi-variable type inference failed */
    public c(long j, Function2 function2) {
        this.f5375a = j;
        this.f5376b = (SuspendLambda) function2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            long j = cVar.f5375a;
            int i3 = kotlin.time.a.c;
            if (this.f5375a == j && this.f5376b.equals(cVar.f5376b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i3 = kotlin.time.a.c;
        return this.f5376b.hashCode() + (Long.hashCode(this.f5375a) * 31);
    }

    public final String toString() {
        return "ProcessingParameterConfiguration(applicatorTimeout=" + ((Object) kotlin.time.a.h(this.f5375a)) + ", onApply=" + this.f5376b + ')';
    }
}

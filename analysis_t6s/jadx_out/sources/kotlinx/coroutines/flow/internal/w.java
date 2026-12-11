package kotlinx.coroutines.flow.internal;

import kotlinx.coroutines.flow.L0;
import kotlinx.coroutines.flow.T0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class w extends L0 implements T0 {
    @Override // kotlinx.coroutines.flow.T0
    public final Object getValue() {
        Integer numValueOf;
        synchronized (this) {
            Object[] objArr = this.f35176h;
            kotlin.jvm.internal.h.d(objArr);
            numValueOf = Integer.valueOf(((Number) objArr[((int) ((this.f35177i + ((long) ((int) ((p() + ((long) this.k)) - this.f35177i)))) - 1)) & (objArr.length - 1)]).intValue());
        }
        return numValueOf;
    }

    public final void w(int i3) {
        synchronized (this) {
            Object[] objArr = this.f35176h;
            kotlin.jvm.internal.h.d(objArr);
            a(Integer.valueOf(((Number) objArr[((int) ((this.f35177i + ((long) ((int) ((p() + ((long) this.k)) - this.f35177i)))) - 1)) & (objArr.length - 1)]).intValue() + i3));
        }
    }
}

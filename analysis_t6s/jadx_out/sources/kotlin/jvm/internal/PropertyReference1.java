package kotlin.jvm.internal;

import kotlin.reflect.InterfaceC1943c;
import kotlin.reflect.u;
import kotlin.reflect.v;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class PropertyReference1 extends PropertyReference implements v {
    public PropertyReference1() {
    }

    @Override // kotlin.jvm.internal.CallableReference
    public InterfaceC1943c computeReflected() {
        return k.f33897a.h(this);
    }

    public abstract /* synthetic */ Object get(Object obj);

    @Override // kotlin.reflect.v
    public Object getDelegate(Object obj) {
        return ((v) getReflected()).getDelegate(obj);
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return get(obj);
    }

    public PropertyReference1(Object obj) {
        super(obj);
    }

    @Override // kotlin.jvm.internal.PropertyReference, kotlin.reflect.y
    public u getGetter() {
        return ((v) getReflected()).getGetter();
    }

    public PropertyReference1(Object obj, Class cls, String str, String str2, int i3) {
        super(obj, cls, str, str2, i3);
    }
}

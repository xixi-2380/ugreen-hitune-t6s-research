package kotlin.jvm.internal;

import kotlin.reflect.InterfaceC1943c;
import kotlin.reflect.w;
import kotlin.reflect.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class PropertyReference2 extends PropertyReference implements x {
    public PropertyReference2() {
    }

    @Override // kotlin.jvm.internal.CallableReference
    public InterfaceC1943c computeReflected() {
        return k.f33897a.i(this);
    }

    public abstract /* synthetic */ Object get(Object obj, Object obj2);

    @Override // kotlin.reflect.x
    public Object getDelegate(Object obj, Object obj2) {
        return ((x) getReflected()).getDelegate(obj, obj2);
    }

    @Override // kotlin.jvm.functions.Function2
    public Object invoke(Object obj, Object obj2) {
        return get(obj, obj2);
    }

    public PropertyReference2(Class cls, String str, String str2, int i3) {
        super(CallableReference.NO_RECEIVER, cls, str, str2, i3);
    }

    @Override // kotlin.jvm.internal.PropertyReference, kotlin.reflect.y
    public w getGetter() {
        return ((x) getReflected()).getGetter();
    }
}

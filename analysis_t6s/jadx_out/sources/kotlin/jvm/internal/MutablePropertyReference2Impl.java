package kotlin.jvm.internal;

import kotlin.reflect.InterfaceC1944d;
import kotlin.reflect.InterfaceC1946f;
import kotlin.reflect.full.IllegalCallableAccessException;
import kotlin.reflect.jvm.internal.r;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class MutablePropertyReference2Impl extends MutablePropertyReference2 {
    public MutablePropertyReference2Impl(InterfaceC1946f interfaceC1946f, String str, String str2) {
        super(((c) interfaceC1946f).a(), str, str2, !(interfaceC1946f instanceof InterfaceC1944d) ? 1 : 0);
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference2
    public Object get(Object obj, Object obj2) {
        return ((r) getGetter()).call(obj, obj2);
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference2
    public void set(Object obj, Object obj2, Object obj3) throws IllegalCallableAccessException {
        ((r) getSetter()).call(obj, obj2, obj3);
    }

    public MutablePropertyReference2Impl(Class cls, String str, String str2, int i3) {
        super(cls, str, str2, i3);
    }
}

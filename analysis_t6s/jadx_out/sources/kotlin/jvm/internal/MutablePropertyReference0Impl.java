package kotlin.jvm.internal;

import kotlin.reflect.InterfaceC1944d;
import kotlin.reflect.InterfaceC1946f;
import kotlin.reflect.full.IllegalCallableAccessException;
import kotlin.reflect.jvm.internal.r;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class MutablePropertyReference0Impl extends MutablePropertyReference0 {
    public MutablePropertyReference0Impl(InterfaceC1946f interfaceC1946f, String str, String str2) {
        super(CallableReference.NO_RECEIVER, ((c) interfaceC1946f).a(), str, str2, !(interfaceC1946f instanceof InterfaceC1944d) ? 1 : 0);
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference0
    public Object get() {
        return ((r) getGetter()).call(new Object[0]);
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference0
    public void set(Object obj) throws IllegalCallableAccessException {
        ((r) getSetter()).call(obj);
    }

    public MutablePropertyReference0Impl(Class cls, String str, String str2, int i3) {
        super(CallableReference.NO_RECEIVER, cls, str, str2, i3);
    }

    public MutablePropertyReference0Impl(Object obj, Class cls, String str, String str2, int i3) {
        super(obj, cls, str, str2, i3);
    }
}

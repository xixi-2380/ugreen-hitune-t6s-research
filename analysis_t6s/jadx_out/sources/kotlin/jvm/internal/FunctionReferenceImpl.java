package kotlin.jvm.internal;

import kotlin.reflect.InterfaceC1944d;
import kotlin.reflect.InterfaceC1946f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class FunctionReferenceImpl extends FunctionReference {
    public FunctionReferenceImpl(int i3, InterfaceC1946f interfaceC1946f, String str, String str2) {
        super(i3, CallableReference.NO_RECEIVER, ((c) interfaceC1946f).a(), str, str2, !(interfaceC1946f instanceof InterfaceC1944d) ? 1 : 0);
    }

    public FunctionReferenceImpl(int i3, Class cls, String str, String str2, int i10) {
        super(i3, CallableReference.NO_RECEIVER, cls, str, str2, i10);
    }

    public FunctionReferenceImpl(int i3, Object obj, Class cls, String str, String str2, int i10) {
        super(i3, obj, cls, str, str2, i10);
    }
}

package kotlin.jvm.internal;

import kotlin.reflect.InterfaceC1943c;
import kotlin.reflect.InterfaceC1947g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class FunctionReference extends CallableReference implements f, InterfaceC1947g {
    private final int arity;
    private final int flags;

    public FunctionReference(int i3) {
        this(i3, CallableReference.NO_RECEIVER, null, null, null, 0);
    }

    @Override // kotlin.jvm.internal.CallableReference
    public InterfaceC1943c computeReflected() {
        return k.f33897a.a(this);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof FunctionReference) {
            FunctionReference functionReference = (FunctionReference) obj;
            return getName().equals(functionReference.getName()) && getSignature().equals(functionReference.getSignature()) && this.flags == functionReference.flags && this.arity == functionReference.arity && h.b(getBoundReceiver(), functionReference.getBoundReceiver()) && h.b(getOwner(), functionReference.getOwner());
        }
        if (obj instanceof InterfaceC1947g) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.f
    public int getArity() {
        return this.arity;
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner() == null ? 0 : getOwner().hashCode() * 31)) * 31);
    }

    @Override // kotlin.reflect.InterfaceC1947g
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // kotlin.reflect.InterfaceC1947g
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // kotlin.reflect.InterfaceC1947g
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // kotlin.reflect.InterfaceC1947g
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.InterfaceC1943c
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        InterfaceC1943c interfaceC1943cCompute = compute();
        if (interfaceC1943cCompute != this) {
            return interfaceC1943cCompute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }

    public FunctionReference(int i3, Object obj) {
        this(i3, obj, null, null, null, 0);
    }

    @Override // kotlin.jvm.internal.CallableReference
    public InterfaceC1947g getReflected() {
        return (InterfaceC1947g) super.getReflected();
    }

    public FunctionReference(int i3, Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, (i10 & 1) == 1);
        this.arity = i3;
        this.flags = i10 >> 1;
    }
}

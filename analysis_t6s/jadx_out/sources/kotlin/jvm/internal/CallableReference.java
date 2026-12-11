package kotlin.jvm.internal;

import java.io.ObjectStreamException;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;
import kotlin.jvm.KotlinReflectionNotSupportedError;
import kotlin.reflect.A;
import kotlin.reflect.InterfaceC1943c;
import kotlin.reflect.InterfaceC1946f;
import kotlin.reflect.KVisibility;
import kotlin.reflect.p;
import kotlin.reflect.z;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class CallableReference implements InterfaceC1943c, Serializable {
    public static final Object NO_RECEIVER = NoReceiver.INSTANCE;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient InterfaceC1943c reflected;
    private final String signature;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class NoReceiver implements Serializable {
        private static final NoReceiver INSTANCE = new NoReceiver();

        private NoReceiver() {
        }

        private Object readResolve() throws ObjectStreamException {
            return INSTANCE;
        }
    }

    public CallableReference() {
        this(NO_RECEIVER);
    }

    @Override // kotlin.reflect.InterfaceC1943c
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // kotlin.reflect.InterfaceC1943c
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public InterfaceC1943c compute() {
        InterfaceC1943c interfaceC1943c = this.reflected;
        if (interfaceC1943c != null) {
            return interfaceC1943c;
        }
        InterfaceC1943c interfaceC1943cComputeReflected = computeReflected();
        this.reflected = interfaceC1943cComputeReflected;
        return interfaceC1943cComputeReflected;
    }

    public abstract InterfaceC1943c computeReflected();

    @Override // kotlin.reflect.InterfaceC1942b
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    @Override // kotlin.reflect.InterfaceC1943c
    public String getName() {
        return this.name;
    }

    public InterfaceC1946f getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        return this.isTopLevel ? k.f33897a.c(cls, "") : k.f33897a.b(cls);
    }

    @Override // kotlin.reflect.InterfaceC1943c
    public List<p> getParameters() {
        return getReflected().getParameters();
    }

    public InterfaceC1943c getReflected() {
        InterfaceC1943c interfaceC1943cCompute = compute();
        if (interfaceC1943cCompute != this) {
            return interfaceC1943cCompute;
        }
        throw new KotlinReflectionNotSupportedError();
    }

    @Override // kotlin.reflect.InterfaceC1943c
    public z getReturnType() {
        return getReflected().getReturnType();
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // kotlin.reflect.InterfaceC1943c
    public List<A> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // kotlin.reflect.InterfaceC1943c
    public KVisibility getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // kotlin.reflect.InterfaceC1943c
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // kotlin.reflect.InterfaceC1943c
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // kotlin.reflect.InterfaceC1943c
    public boolean isOpen() {
        return getReflected().isOpen();
    }

    @Override // kotlin.reflect.InterfaceC1943c
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public CallableReference(Object obj) {
        this(obj, null, null, null, false);
    }

    public CallableReference(Object obj, Class cls, String str, String str2, boolean z10) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z10;
    }
}

package Vc;

import java.io.Serializable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f5383b = 1;
    public final /* synthetic */ Function1 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Serializable f5384d;

    public a(Function1 function1, Ref$ObjectRef ref$ObjectRef) {
        this.f5384d = ref$ObjectRef;
        this.c = function1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [T, java.lang.Object, kotlin.reflect.jvm.internal.impl.descriptors.c] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // Vc.k
    public void c(Object obj) {
        switch (this.f5383b) {
            case 1:
                ?? current = (InterfaceC1962c) obj;
                kotlin.jvm.internal.h.g(current, "current");
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) this.f5384d;
                if (ref$ObjectRef.element == 0 && ((Boolean) this.c.invoke(current)).booleanValue()) {
                    ref$ObjectRef.element = current;
                    break;
                }
                break;
        }
    }

    @Override // Vc.k
    public final boolean d(Object obj) {
        switch (this.f5383b) {
            case 0:
                boolean[] zArr = (boolean[]) this.f5384d;
                if (((Boolean) this.c.invoke(obj)).booleanValue()) {
                    zArr[0] = true;
                }
                return !zArr[0];
            default:
                InterfaceC1962c current = (InterfaceC1962c) obj;
                kotlin.jvm.internal.h.g(current, "current");
                return ((Ref$ObjectRef) this.f5384d).element == 0;
        }
    }

    @Override // Vc.k
    public final Object k() {
        switch (this.f5383b) {
            case 0:
                return Boolean.valueOf(((boolean[]) this.f5384d)[0]);
            default:
                return (InterfaceC1962c) ((Ref$ObjectRef) this.f5384d).element;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a(Function1 function1, boolean[] zArr) {
        this.c = function1;
        this.f5384d = zArr;
    }
}

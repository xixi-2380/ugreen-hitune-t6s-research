package androidx.activity;

import androidx.p011lifecycle.AbstractC0960s;
import androidx.p011lifecycle.InterfaceC0966y;
import androidx.p011lifecycle.Lifecycle$Event;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class D implements InterfaceC0966y, InterfaceC0300c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0960s f7422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A f7423b;
    public E c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ F f7424d;

    public D(F f10, AbstractC0960s abstractC0960s, A onBackPressedCallback) {
        kotlin.jvm.internal.h.g(onBackPressedCallback, "onBackPressedCallback");
        this.f7424d = f10;
        this.f7422a = abstractC0960s;
        this.f7423b = onBackPressedCallback;
        abstractC0960s.a(this);
    }

    @Override // androidx.activity.InterfaceC0300c
    public final void cancel() {
        this.f7422a.c(this);
        this.f7423b.removeCancellable(this);
        E e10 = this.c;
        if (e10 != null) {
            e10.cancel();
        }
        this.c = null;
    }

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
    @Override // androidx.p011lifecycle.InterfaceC0966y
    public final void onStateChanged(androidx.p011lifecycle.C c, Lifecycle$Event lifecycle$Event) {
        if (lifecycle$Event != Lifecycle$Event.ON_START) {
            if (lifecycle$Event != Lifecycle$Event.ON_STOP) {
                if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
                    cancel();
                    return;
                }
                return;
            } else {
                E e10 = this.c;
                if (e10 != null) {
                    e10.cancel();
                    return;
                }
                return;
            }
        }
        F f10 = this.f7424d;
        f10.getClass();
        A onBackPressedCallback = this.f7423b;
        kotlin.jvm.internal.h.g(onBackPressedCallback, "onBackPressedCallback");
        f10.f7428b.addLast(onBackPressedCallback);
        E e11 = new E(f10, onBackPressedCallback);
        onBackPressedCallback.addCancellable(e11);
        f10.e();
        onBackPressedCallback.setEnabledChangedCallback$activity_release(new OnBackPressedDispatcher$addCancellableCallback$1(f10));
        this.c = e11;
    }
}

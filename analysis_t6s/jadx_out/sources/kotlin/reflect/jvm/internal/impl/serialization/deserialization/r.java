package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;

/* JADX INFO: loaded from: classes5.dex */
public final class r implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34777a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v f34778b;
    public final ProtoBuf$Property c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.r f34779d;

    public /* synthetic */ r(v vVar, ProtoBuf$Property protoBuf$Property, kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.r rVar, int i3) {
        this.f34777a = i3;
        this.f34778b = vVar;
        this.c = protoBuf$Property;
        this.f34779d = rVar;
    }

    @Override // p051dc.a
    public final Object invoke() {
        switch (this.f34777a) {
            case 0:
                v vVar = this.f34778b;
                kotlin.reflect.jvm.internal.impl.storage.k kVar = ((l) vVar.f34790a.f28654a).f34749a;
                r rVar = new r(vVar, this.c, this.f34779d, 2);
                kVar.getClass();
                return new kotlin.reflect.jvm.internal.impl.storage.h(kVar, rVar);
            case 1:
                v vVar2 = this.f34778b;
                kotlin.reflect.jvm.internal.impl.storage.k kVar2 = ((l) vVar2.f34790a.f28654a).f34749a;
                r rVar2 = new r(vVar2, this.c, this.f34779d, 3);
                kVar2.getClass();
                return new kotlin.reflect.jvm.internal.impl.storage.h(kVar2, rVar2);
            case 2:
                v vVar3 = this.f34778b;
                com.ugreen.iot.ui.dialog.w wVar = vVar3.f34790a;
                L5.a aVarA = vVar3.a((InterfaceC1969j) wVar.c);
                kotlin.jvm.internal.h.d(aVarA);
                InterfaceC2011b interfaceC2011b = ((l) wVar.f28654a).f34752e;
                AbstractC2037w returnType = this.f34779d.getReturnType();
                kotlin.jvm.internal.h.f(returnType, "getReturnType(...)");
                return (kotlin.reflect.jvm.internal.impl.resolve.constants.g) interfaceC2011b.e0(aVarA, this.c, returnType);
            default:
                v vVar4 = this.f34778b;
                com.ugreen.iot.ui.dialog.w wVar2 = vVar4.f34790a;
                L5.a aVarA2 = vVar4.a((InterfaceC1969j) wVar2.c);
                kotlin.jvm.internal.h.d(aVarA2);
                InterfaceC2011b interfaceC2011b2 = ((l) wVar2.f28654a).f34752e;
                AbstractC2037w returnType2 = this.f34779d.getReturnType();
                kotlin.jvm.internal.h.f(returnType2, "getReturnType(...)");
                return (kotlin.reflect.jvm.internal.impl.resolve.constants.g) interfaceC2011b2.G0(aVarA2, this.c, returnType2);
        }
    }
}

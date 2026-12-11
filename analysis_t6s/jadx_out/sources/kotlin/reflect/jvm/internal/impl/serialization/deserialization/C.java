package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC1976q;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1982x;
import kotlin.reflect.jvm.internal.impl.descriptors.P;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;

/* JADX INFO: loaded from: classes5.dex */
public final class C implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final E f34647b;

    public /* synthetic */ C(E e10, int i3) {
        this.f34646a = i3;
        this.f34647b = e10;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f34646a) {
            case 0:
                int iIntValue = ((Number) obj).intValue();
                com.ugreen.iot.ui.dialog.w wVar = this.f34647b.f34650a;
                Dc.f fVar = (Dc.f) wVar.f28655b;
                l lVar = (l) wVar.f28654a;
                kotlin.reflect.jvm.internal.impl.name.b bVarU = p095h3.d.u(fVar, iIntValue);
                return bVarU.c ? lVar.b(bVarU) : AbstractC1976q.e(lVar.f34750b, bVarU);
            case 1:
                int iIntValue2 = ((Number) obj).intValue();
                com.ugreen.iot.ui.dialog.w wVar2 = this.f34647b.f34650a;
                kotlin.reflect.jvm.internal.impl.name.b bVarU2 = p095h3.d.u((Dc.f) wVar2.f28655b, iIntValue2);
                if (!bVarU2.c) {
                    InterfaceC1982x interfaceC1982x = ((l) wVar2.f28654a).f34750b;
                    kotlin.jvm.internal.h.g(interfaceC1982x, "<this>");
                    InterfaceC1966g interfaceC1966gE = AbstractC1976q.e(interfaceC1982x, bVarU2);
                    if (interfaceC1966gE instanceof P) {
                        return (P) interfaceC1966gE;
                    }
                }
                return null;
            default:
                ProtoBuf$Type it = (ProtoBuf$Type) obj;
                kotlin.jvm.internal.h.g(it, "it");
                return Dc.j.a(it, (G1.d) this.f34647b.f34650a.f28656d);
        }
    }
}

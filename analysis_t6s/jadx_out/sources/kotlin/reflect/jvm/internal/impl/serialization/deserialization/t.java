package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property;

/* JADX INFO: loaded from: classes5.dex */
public final class t implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f34783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f34784b;
    public final ProtoBuf$Property c;

    public t(v vVar, boolean z10, ProtoBuf$Property protoBuf$Property) {
        this.f34783a = vVar;
        this.f34784b = z10;
        this.c = protoBuf$Property;
    }

    @Override // p051dc.a
    public final Object invoke() {
        List listE1;
        v vVar = this.f34783a;
        com.ugreen.iot.ui.dialog.w wVar = vVar.f34790a;
        InterfaceC1969j interfaceC1969j = (InterfaceC1969j) wVar.c;
        InterfaceC2011b interfaceC2011b = ((l) wVar.f28654a).f34752e;
        L5.a aVarA = vVar.a(interfaceC1969j);
        if (aVarA != null) {
            boolean z10 = this.f34784b;
            ProtoBuf$Property protoBuf$Property = this.c;
            listE1 = z10 ? kotlin.collections.s.e1(interfaceC2011b.w(aVarA, protoBuf$Property)) : kotlin.collections.s.e1(interfaceC2011b.B(aVarA, protoBuf$Property));
        } else {
            listE1 = null;
        }
        return listE1 == null ? EmptyList.INSTANCE : listE1;
    }
}

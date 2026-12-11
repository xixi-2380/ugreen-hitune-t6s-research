package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;

/* JADX INFO: loaded from: classes5.dex */
public final class s implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34780a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v f34781b;
    public final GeneratedMessageLite.ExtendableMessage c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AnnotatedCallableKind f34782d;

    public /* synthetic */ s(v vVar, GeneratedMessageLite.ExtendableMessage extendableMessage, AnnotatedCallableKind annotatedCallableKind, int i3) {
        this.f34780a = i3;
        this.f34781b = vVar;
        this.c = extendableMessage;
        this.f34782d = annotatedCallableKind;
    }

    @Override // p051dc.a
    public final Object invoke() {
        switch (this.f34780a) {
            case 0:
                v vVar = this.f34781b;
                com.ugreen.iot.ui.dialog.w wVar = vVar.f34790a;
                L5.a aVarA = vVar.a((InterfaceC1969j) wVar.c);
                List listE1 = aVarA != null ? kotlin.collections.s.e1(((l) wVar.f28654a).f34752e.y(aVarA, this.c, this.f34782d)) : null;
                return listE1 == null ? EmptyList.INSTANCE : listE1;
            default:
                v vVar2 = this.f34781b;
                com.ugreen.iot.ui.dialog.w wVar2 = vVar2.f34790a;
                L5.a aVarA2 = vVar2.a((InterfaceC1969j) wVar2.c);
                List listJ = aVarA2 != null ? ((l) wVar2.f28654a).f34752e.J(aVarA2, this.c, this.f34782d) : null;
                return listJ == null ? EmptyList.INSTANCE : listJ;
        }
    }
}

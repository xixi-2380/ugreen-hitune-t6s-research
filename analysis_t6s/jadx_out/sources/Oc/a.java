package Oc;

import Lc.n;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC1973n;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1970k;
import kotlin.reflect.jvm.internal.impl.descriptors.M;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.storage.k;
import kotlin.reflect.jvm.internal.impl.types.P;
import kotlin.reflect.jvm.internal.impl.types.S;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorScopeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import p201pc.C2176i;
import p201pc.C2178k;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends C2178k {
    /* JADX WARN: Illegal instructions before constructor call */
    public a(kotlin.reflect.jvm.internal.impl.name.h hVar) {
        i iVar = i.f3935a;
        d dVar = i.f3936b;
        Modality modality = Modality.OPEN;
        ClassKind classKind = ClassKind.CLASS;
        List list = EmptyList.INSTANCE;
        super(dVar, hVar, modality, classKind, list, k.f34814e);
        C2176i c2176i = new C2176i(this, null, p177nc.f.f36174a, true, CallableMemberDescriptor$Kind.DECLARATION, M.f34062q1);
        c2176i.U1(list, AbstractC1973n.f34074d);
        f fVarB = i.b(ErrorScopeKind.SCOPE_FOR_ERROR_CLASS, c2176i.getName().f34452a, "");
        ErrorTypeKind errorTypeKind = ErrorTypeKind.ERROR_CLASS;
        c2176i.f37283h = new g(i.d(errorTypeKind, new String[0]), fVarB, errorTypeKind, list, false, new String[0]);
        p(fVarB, ve.a.S(c2176i), c2176i);
    }

    @Override // p201pc.AbstractC2169b, kotlin.reflect.jvm.internal.impl.descriptors.O
    public final InterfaceC1970k c(S substitutor) {
        kotlin.jvm.internal.h.g(substitutor, "substitutor");
        return this;
    }

    @Override // p201pc.AbstractC2169b, p201pc.y
    public final n d(P p3, kotlin.reflect.jvm.internal.impl.types.checker.g gVar) {
        return i.b(ErrorScopeKind.SCOPE_FOR_ERROR_CLASS, getName().f34452a, p3.toString());
    }

    @Override // p201pc.AbstractC2169b
    /* JADX INFO: renamed from: m */
    public final InterfaceC1964e c(S substitutor) {
        kotlin.jvm.internal.h.g(substitutor, "substitutor");
        return this;
    }

    @Override // p201pc.C2178k
    public final String toString() {
        String strB = getName().b();
        kotlin.jvm.internal.h.f(strB, "asString(...)");
        return strB;
    }
}

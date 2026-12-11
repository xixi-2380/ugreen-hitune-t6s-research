package Oc;

import Lc.n;
import androidx.compose.foundation.text.o;
import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC1973n;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.descriptors.M;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorEntity;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorScopeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class f implements n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3926b;

    public f(ErrorScopeKind kind, String... formatParams) {
        kotlin.jvm.internal.h.g(kind, "kind");
        kotlin.jvm.internal.h.g(formatParams, "formatParams");
        String debugMessage = kind.getDebugMessage();
        Object[] objArrCopyOf = Arrays.copyOf(formatParams, formatParams.length);
        this.f3926b = String.format(debugMessage, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
    }

    @Override // Lc.p
    public Collection a(Lc.f kindFilter, Function1 function1) {
        kotlin.jvm.internal.h.g(kindFilter, "kindFilter");
        return EmptyList.INSTANCE;
    }

    @Override // Lc.n
    public Set b() {
        return EmptySet.INSTANCE;
    }

    @Override // Lc.p
    public InterfaceC1966g d(kotlin.reflect.jvm.internal.impl.name.h name, tc.b location) {
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(location, "location");
        return new a(kotlin.reflect.jvm.internal.impl.name.h.g(String.format(ErrorEntity.ERROR_CLASS.getDebugText(), Arrays.copyOf(new Object[]{name}, 1))));
    }

    @Override // Lc.n
    public Set f() {
        return EmptySet.INSTANCE;
    }

    @Override // Lc.n
    public Set g() {
        return EmptySet.INSTANCE;
    }

    @Override // Lc.n
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public Set e(kotlin.reflect.jvm.internal.impl.name.h name, tc.b location) {
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(location, "location");
        a containingDeclaration = i.c;
        kotlin.jvm.internal.h.g(containingDeclaration, "containingDeclaration");
        b bVar = new b(containingDeclaration, null, p177nc.f.f36174a, kotlin.reflect.jvm.internal.impl.name.h.g(ErrorEntity.ERROR_FUNCTION.getDebugText()), CallableMemberDescriptor$Kind.DECLARATION, M.f34062q1);
        EmptyList emptyList = EmptyList.INSTANCE;
        bVar.L1(null, null, emptyList, emptyList, emptyList, i.c(ErrorTypeKind.RETURN_TYPE_FOR_FUNCTION, new String[0]), Modality.OPEN, AbstractC1973n.f34075e);
        return ve.a.S(bVar);
    }

    @Override // Lc.n
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public Set c(kotlin.reflect.jvm.internal.impl.name.h name, tc.b location) {
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(location, "location");
        i iVar = i.f3935a;
        return i.f3939f;
    }

    public String toString() {
        return o.t(new StringBuilder("ErrorScope{"), this.f3926b, '}');
    }
}

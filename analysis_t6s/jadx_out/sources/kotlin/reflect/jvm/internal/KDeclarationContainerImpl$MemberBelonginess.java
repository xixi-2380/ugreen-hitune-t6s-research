package kotlin.reflect.jvm.internal;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0084\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"kotlin/reflect/jvm/internal/KDeclarationContainerImpl$MemberBelonginess", "", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl$MemberBelonginess;", "<init>", "(Ljava/lang/String;I)V", "Lkotlin/reflect/jvm/internal/impl/descriptors/c;", "member", "", "accept", "(Lkotlin/reflect/jvm/internal/impl/descriptors/c;)Z", "DECLARED", "INHERITED", "kotlin-reflection"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum KDeclarationContainerImpl$MemberBelonginess {
    DECLARED,
    INHERITED;

    private static final /* synthetic */ EnumEntries $ENTRIES = kotlin.enums.a.a(values());

    public final boolean accept(InterfaceC1962c member) {
        kotlin.jvm.internal.h.g(member, "member");
        return member.getKind().isReal() == (this == DECLARED);
    }
}

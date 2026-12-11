package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC1973n;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.M;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.N;
import p201pc.AbstractC2169b;
import p201pc.J;
import p201pc.u;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends Lc.h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final kotlin.reflect.jvm.internal.impl.name.h f33995e = kotlin.reflect.jvm.internal.impl.name.h.e("clone");

    @Override // Lc.h
    public final List h() {
        CallableMemberDescriptor$Kind callableMemberDescriptor$Kind = CallableMemberDescriptor$Kind.DECLARATION;
        N n6 = M.f34062q1;
        AbstractC2169b abstractC2169b = this.f3254b;
        J jR1 = J.R1(abstractC2169b, f33995e, callableMemberDescriptor$Kind, n6);
        u uVarS0 = abstractC2169b.S0();
        EmptyList emptyList = EmptyList.INSTANCE;
        jR1.L1(null, uVarS0, emptyList, emptyList, emptyList, kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.e(abstractC2169b).e(), Modality.OPEN, AbstractC1973n.c);
        return kotlin.reflect.full.a.H(jR1);
    }
}

package Oc;

import B4.C0165e;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.descriptors.C1972m;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1960a;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s;
import kotlin.reflect.jvm.internal.impl.descriptors.L;
import kotlin.reflect.jvm.internal.impl.descriptors.M;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.r;
import p201pc.J;
import p201pc.t;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends J {
    @Override // p201pc.t
    /* JADX INFO: renamed from: H1 */
    public final L h0(InterfaceC1969j newOwner, Modality modality, C1972m visibility, CallableMemberDescriptor$Kind kind) {
        kotlin.jvm.internal.h.g(newOwner, "newOwner");
        kotlin.jvm.internal.h.g(visibility, "visibility");
        kotlin.jvm.internal.h.g(kind, "kind");
        return this;
    }

    @Override // p201pc.J, p201pc.t
    public final t I1(CallableMemberDescriptor$Kind kind, InterfaceC1969j newOwner, InterfaceC1977s interfaceC1977s, M m2, kotlin.reflect.jvm.internal.impl.name.h hVar, p177nc.g annotations) {
        kotlin.jvm.internal.h.g(newOwner, "newOwner");
        kotlin.jvm.internal.h.g(kind, "kind");
        kotlin.jvm.internal.h.g(annotations, "annotations");
        return this;
    }

    @Override // p201pc.t, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c
    public final void J0(Collection overriddenDescriptors) {
        kotlin.jvm.internal.h.g(overriddenDescriptors, "overriddenDescriptors");
    }

    @Override // p201pc.J, p201pc.t, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s
    public final r M0() {
        return new C0165e(this, 7);
    }

    @Override // p201pc.t, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c
    public final /* bridge */ /* synthetic */ InterfaceC1962c h0(InterfaceC1964e interfaceC1964e, Modality modality, C1972m c1972m, CallableMemberDescriptor$Kind callableMemberDescriptor$Kind) {
        h0(interfaceC1964e, modality, c1972m, callableMemberDescriptor$Kind);
        return this;
    }

    @Override // p201pc.t, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s
    public final boolean isSuspend() {
        return false;
    }

    @Override // p201pc.t, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b
    public final Object z0(InterfaceC1960a interfaceC1960a) {
        return null;
    }
}

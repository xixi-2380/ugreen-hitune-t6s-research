package Mc;

import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1970k;
import kotlin.reflect.jvm.internal.impl.name.h;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import p201pc.AbstractC2181n;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends Ac.c implements d {
    public final /* synthetic */ int c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h f3480d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final InterfaceC1970k f3481e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public a(InterfaceC1961b interfaceC1961b, AbstractC2037w receiverType, h hVar) {
        super(receiverType);
        kotlin.jvm.internal.h.g(receiverType, "receiverType");
        this.f3481e = (AbstractC2181n) interfaceC1961b;
        this.f3480d = hVar;
    }

    public final h E1() {
        switch (this.c) {
            case 0:
                break;
        }
        return this.f3480d;
    }

    @Override // Ac.c
    public final String toString() {
        switch (this.c) {
            case 0:
                return getType() + ": Ctx { " + ((InterfaceC1964e) this.f3481e) + " }";
            default:
                return "Cxt { " + ((AbstractC2181n) this.f3481e) + " }";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(InterfaceC1964e interfaceC1964e, AbstractC2037w receiverType, h hVar) {
        super(receiverType);
        kotlin.jvm.internal.h.g(receiverType, "receiverType");
        this.f3481e = interfaceC1964e;
        this.f3480d = hVar;
    }
}

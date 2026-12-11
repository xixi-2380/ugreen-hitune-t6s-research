package Qc;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.descriptors.P;
import kotlin.reflect.jvm.internal.impl.descriptors.Q;
import kotlin.reflect.jvm.internal.impl.types.W;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f4321b = new a(0);
    public static final a c = new a(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4322a;

    public /* synthetic */ a(int i3) {
        this.f4322a = i3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        W it = (W) obj;
        switch (this.f4322a) {
            case 0:
                h.g(it, "it");
                InterfaceC1966g interfaceC1966gA = it.s().a();
                return Boolean.valueOf(interfaceC1966gA != null && (interfaceC1966gA instanceof Q) && (((Q) interfaceC1966gA).g() instanceof P));
            default:
                h.g(it, "it");
                InterfaceC1966g interfaceC1966gA2 = it.s().a();
                return Boolean.valueOf(interfaceC1966gA2 != null && ((interfaceC1966gA2 instanceof P) || (interfaceC1966gA2 instanceof Q)));
        }
    }
}

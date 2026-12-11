package p129jc;

import java.lang.reflect.Field;
import kotlin.collections.p;
import kotlin.jvm.internal.h;
import p000a.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class k extends l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f33601e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(Field field, boolean z10, int i3) {
        super(field, z10);
        this.f33601e = i3;
    }

    @Override // p129jc.v
    public void c(Object[] args) {
        switch (this.f33601e) {
            case 1:
                h.g(args, "args");
                b.q(this, args);
                d(p.v0(args));
                break;
            default:
                super.c(args);
                break;
        }
    }
}

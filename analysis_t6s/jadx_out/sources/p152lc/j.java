package p152lc;

import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import p051dc.a;

/* JADX INFO: loaded from: classes5.dex */
public final class j implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35693a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PrimitiveType f35694b;

    public /* synthetic */ j(PrimitiveType primitiveType, int i3) {
        this.f35693a = i3;
        this.f35694b = primitiveType;
    }

    @Override // p051dc.a
    public final Object invoke() {
        switch (this.f35693a) {
            case 0:
                return PrimitiveType.typeFqName_delegate$lambda$0(this.f35694b);
            default:
                return PrimitiveType.arrayTypeFqName_delegate$lambda$1(this.f35694b);
        }
    }
}

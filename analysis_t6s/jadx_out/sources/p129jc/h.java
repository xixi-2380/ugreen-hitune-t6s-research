package p129jc;

import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import p000a.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class h extends v {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f33599e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(Member member, Type type, Class cls, Type[] typeArr, int i3) {
        super(member, type, cls, typeArr);
        this.f33599e = i3;
    }

    @Override // p129jc.f
    public final Object call(Object[] args) {
        switch (this.f33599e) {
            case 0:
                kotlin.jvm.internal.h.g(args, "args");
                b.q(this, args);
                Constructor constructor = (Constructor) this.f33610a;
                p016b2.b bVar = new p016b2.b(2);
                bVar.c(args);
                bVar.b(null);
                ArrayList arrayList = bVar.f13791a;
                return constructor.newInstance(arrayList.toArray(new Object[arrayList.size()]));
            default:
                kotlin.jvm.internal.h.g(args, "args");
                b.q(this, args);
                return ((Constructor) this.f33610a).newInstance(Arrays.copyOf(args, args.length));
        }
    }
}

package kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.collections.EmptyList;
import kotlin.collections.u;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import p201pc.P;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements Vc.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f34638b = new a(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34639a;

    public /* synthetic */ a(int i3) {
        this.f34639a = i3;
    }

    @Override // Vc.b
    public final Iterable a(Object obj) {
        Collection collectionH;
        switch (this.f34639a) {
            case 0:
                int i3 = c.f34642a;
                Collection collectionH2 = ((P) ((U) obj)).h();
                ArrayList arrayList = new ArrayList(u.h0(collectionH2));
                Iterator it = ((ArrayList) collectionH2).iterator();
                while (it.hasNext()) {
                    arrayList.add(((P) ((U) it.next())).a());
                }
                return arrayList;
            default:
                InterfaceC1962c interfaceC1962c = (InterfaceC1962c) obj;
                return (interfaceC1962c == null || (collectionH = interfaceC1962c.h()) == null) ? EmptyList.INSTANCE : collectionH;
        }
    }
}

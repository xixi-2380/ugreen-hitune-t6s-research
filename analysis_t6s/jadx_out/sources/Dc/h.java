package Dc;

import java.util.LinkedList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Triple;
import kotlin.collections.s;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$QualifiedNameTable;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$StringTable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class h implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ProtoBuf$StringTable f1095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ProtoBuf$QualifiedNameTable f1096b;

    public h(ProtoBuf$StringTable protoBuf$StringTable, ProtoBuf$QualifiedNameTable protoBuf$QualifiedNameTable) {
        this.f1095a = protoBuf$StringTable;
        this.f1096b = protoBuf$QualifiedNameTable;
    }

    @Override // Dc.f
    public final boolean a(int i3) {
        return ((Boolean) c(i3).getThird()).booleanValue();
    }

    @Override // Dc.f
    public final String b(int i3) {
        Triple tripleC = c(i3);
        List list = (List) tripleC.component1();
        String strI0 = s.I0((List) tripleC.component2(), ".", null, null, null, 62);
        if (list.isEmpty()) {
            return strI0;
        }
        return s.I0(list, "/", null, null, null, 62) + '/' + strI0;
    }

    public final Triple c(int i3) {
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        boolean z10 = false;
        while (i3 != -1) {
            ProtoBuf$QualifiedNameTable.QualifiedName qualifiedName = this.f1096b.getQualifiedName(i3);
            String string = this.f1095a.getString(qualifiedName.getShortName());
            ProtoBuf$QualifiedNameTable.QualifiedName.Kind kind = qualifiedName.getKind();
            kotlin.jvm.internal.h.d(kind);
            int i10 = g.f1094a[kind.ordinal()];
            if (i10 == 1) {
                linkedList2.addFirst(string);
            } else if (i10 == 2) {
                linkedList.addFirst(string);
            } else {
                if (i10 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                linkedList2.addFirst(string);
                z10 = true;
            }
            i3 = qualifiedName.getParentQualifiedName();
        }
        return new Triple(linkedList, linkedList2, Boolean.valueOf(z10));
    }

    @Override // Dc.f
    public final String getString(int i3) {
        String string = this.f1095a.getString(i3);
        kotlin.jvm.internal.h.f(string, "getString(...)");
        return string;
    }
}

package io.mimi.sdk.core.internal.group;

import io.mimi.sdk.common.observable.c;
import io.mimi.sdk.core.model.group.MimiGroup;
import io.mimi.sdk.core.securestore.PersistentGroupStore;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.EmptyList;
import kotlin.d;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PersistentGroupStore f31435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Lazy f31436b;
    public final Lazy c;

    public b(PersistentGroupStore groupStore) {
        h.g(groupStore, "groupStore");
        this.f31435a = groupStore;
        this.f31436b = d.b(new p051dc.a() { // from class: io.mimi.sdk.core.internal.group.GroupRepositoryImpl$activeGroup$2
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r1v3, types: [io.mimi.sdk.core.internal.group.GroupRepositoryImpl$activeGroup$2$1, kotlin.jvm.internal.Lambda] */
            @Override // p051dc.a
            public final c invoke() {
                c cVar = new c(this.this$0.f31435a.getActiveGroup$libcore_release(), "activeGroup");
                final b bVar = this.this$0;
                cVar.f31324d = new Function1() { // from class: io.mimi.sdk.core.internal.group.GroupRepositoryImpl$activeGroup$2.1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((MimiGroup) obj);
                        return m.f33901a;
                    }

                    public final void invoke(MimiGroup mimiGroup) {
                        bVar.f31435a.setActiveGroup$libcore_release(mimiGroup);
                    }
                };
                return cVar;
            }
        });
        this.c = d.b(new p051dc.a() { // from class: io.mimi.sdk.core.internal.group.GroupRepositoryImpl$mimiGroups$2
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r1v1, types: [io.mimi.sdk.core.internal.group.GroupRepositoryImpl$mimiGroups$2$1, kotlin.jvm.internal.Lambda] */
            @Override // p051dc.a
            public final c invoke() {
                List<MimiGroup> groups$libcore_release = this.this$0.f31435a.getGroups$libcore_release();
                if (groups$libcore_release == null) {
                    groups$libcore_release = EmptyList.INSTANCE;
                }
                c cVar = new c(new Oa.a(groups$libcore_release), "mimiGroups");
                final b bVar = this.this$0;
                cVar.f31324d = new Function1() { // from class: io.mimi.sdk.core.internal.group.GroupRepositoryImpl$mimiGroups$2.1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Oa.a) obj);
                        return m.f33901a;
                    }

                    public final void invoke(Oa.a it) {
                        h.g(it, "it");
                        bVar.f31435a.setGroups$libcore_release((List) it.f3916a);
                    }
                };
                return cVar;
            }
        });
    }

    public final c a() {
        return (c) this.f31436b.getValue();
    }

    public final c b() {
        return (c) this.c.getValue();
    }
}

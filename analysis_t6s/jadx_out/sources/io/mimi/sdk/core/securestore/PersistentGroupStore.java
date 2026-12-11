package io.mimi.sdk.core.securestore;

import androidx.compose.foundation.text.o;
import com.squareup.moshi.z;
import io.mimi.sdk.core.model.group.MimiGroup;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import kotlin.reflect.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@p080g.a
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0001\u0018\u0000 \u001f2\u00020\u0001:\u0001 B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\u000b\u001a\u00020\bH\u0000¢\u0006\u0004\b\t\u0010\nRA\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8@@@X\u0081\u008e\u0002¢\u0006\u0018\n\u0004\b\u000f\u0010\u0010\u0012\u0004\b\u0015\u0010\n\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R5\u0010\u001e\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\r8@@@X\u0081\u008e\u0002¢\u0006\u0018\n\u0004\b\u0017\u0010\u0018\u0012\u0004\b\u001d\u0010\n\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006!"}, d2 = {"Lio/mimi/sdk/core/securestore/PersistentGroupStore;", "", "Lio/mimi/sdk/core/securestore/c;", "store", "Lcom/squareup/moshi/z;", "moshi", "<init>", "(Lio/mimi/sdk/core/securestore/c;Lcom/squareup/moshi/z;)V", "Lkotlin/m;", "clear$libcore_release", "()V", "clear", "", "Lio/mimi/sdk/core/model/group/MimiGroup;", "<set-?>", "groups$delegate", "Lio/mimi/sdk/core/util/e;", "getGroups$libcore_release", "()Ljava/util/List;", "setGroups$libcore_release", "(Ljava/util/List;)V", "getGroups$libcore_release$annotations", "groups", "activeGroup$delegate", "Lio/mimi/sdk/core/util/c;", "getActiveGroup$libcore_release", "()Lio/mimi/sdk/core/model/group/MimiGroup;", "setActiveGroup$libcore_release", "(Lio/mimi/sdk/core/model/group/MimiGroup;)V", "getActiveGroup$libcore_release$annotations", "activeGroup", "Companion", "io/mimi/sdk/core/securestore/e", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PersistentGroupStore {
    static final /* synthetic */ y[] $$delegatedProperties;
    public static final e Companion;
    public static final String KEY_ACTIVE_GROUP = "ACTIVE_GROUP";
    public static final String KEY_GROUPS = "GROUPS";

    /* JADX INFO: renamed from: activeGroup$delegate, reason: from kotlin metadata */
    private final io.mimi.sdk.core.util.c activeGroup;

    /* JADX INFO: renamed from: groups$delegate, reason: from kotlin metadata */
    private final io.mimi.sdk.core.util.e groups;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(PersistentGroupStore.class, "groups", "getGroups$libcore_release()Ljava/util/List;", 0);
        l lVar = k.f33897a;
        $$delegatedProperties = new y[]{lVar.e(mutablePropertyReference1Impl), o.y(PersistentGroupStore.class, "activeGroup", "getActiveGroup$libcore_release()Lio/mimi/sdk/core/model/group/MimiGroup;", 0, lVar)};
        Companion = new e();
    }

    public PersistentGroupStore(c store, z moshi) {
        h.g(store, "store");
        h.g(moshi, "moshi");
        this.groups = new io.mimi.sdk.core.util.e(store, moshi);
        this.activeGroup = new io.mimi.sdk.core.util.c(store);
    }

    public final void clear$libcore_release() {
        setGroups$libcore_release(null);
        setActiveGroup$libcore_release(null);
    }

    public final MimiGroup getActiveGroup$libcore_release() {
        return (MimiGroup) this.activeGroup.a($$delegatedProperties[1]);
    }

    public final List<MimiGroup> getGroups$libcore_release() {
        List list;
        io.mimi.sdk.core.util.e eVar = this.groups;
        y property = $$delegatedProperties[0];
        eVar.getClass();
        h.g(property, "property");
        if (eVar.f31661b == null) {
            c cVar = (c) eVar.c.getValue();
            Object objC0 = s.C0(property.getAnnotations());
            h.e(objC0, "null cannot be cast to non-null type io.mimi.sdk.core.util.PersistentListField.Key");
            String key = ((io.mimi.sdk.core.util.d) objC0).name();
            f fVar = (f) cVar;
            fVar.getClass();
            h.g(key, "key");
            List list2 = null;
            String string = fVar.f31653a.getString(key, null);
            if (string != null && (list = (List) eVar.f31662d.b(string)) != null) {
                list2 = list;
            }
            eVar.f31661b = list2;
        }
        return eVar.f31661b;
    }

    public final void setActiveGroup$libcore_release(MimiGroup mimiGroup) {
        this.activeGroup.b(mimiGroup, $$delegatedProperties[1]);
    }

    public final void setGroups$libcore_release(List<MimiGroup> list) {
        io.mimi.sdk.core.util.e eVar = this.groups;
        y property = $$delegatedProperties[0];
        eVar.getClass();
        Lazy lazy = eVar.c;
        h.g(property, "property");
        eVar.f31661b = list;
        Object objC0 = s.C0(property.getAnnotations());
        h.e(objC0, "null cannot be cast to non-null type io.mimi.sdk.core.util.PersistentListField.Key");
        String strName = ((io.mimi.sdk.core.util.d) objC0).name();
        if (list == null) {
            ((f) ((c) lazy.getValue())).a(strName);
            return;
        }
        c cVar = (c) lazy.getValue();
        String strE = eVar.f31662d.e(list);
        h.f(strE, "jsonListAdapter.toJson(value)");
        ((f) cVar).b(strName, strE);
    }

    @io.mimi.sdk.core.util.b(name = KEY_ACTIVE_GROUP)
    public static /* synthetic */ void getActiveGroup$libcore_release$annotations() {
    }

    @io.mimi.sdk.core.util.d(name = KEY_GROUPS)
    public static /* synthetic */ void getGroups$libcore_release$annotations() {
    }
}

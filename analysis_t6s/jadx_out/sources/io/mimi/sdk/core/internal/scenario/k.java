package io.mimi.sdk.core.internal.scenario;

import io.mimi.sdk.core.model.MimiUser;
import io.mimi.sdk.core.model.group.MimiGroupMember;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.s;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.mimi.sdk.core.internal.user.b f31551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.mimi.sdk.core.internal.group.b f31552b;

    public k(io.mimi.sdk.core.internal.user.b userRepository, io.mimi.sdk.core.internal.group.b groupRepository) {
        kotlin.jvm.internal.h.g(userRepository, "userRepository");
        kotlin.jvm.internal.h.g(groupRepository, "groupRepository");
        this.f31551a = userRepository;
        this.f31552b = groupRepository;
    }

    public static List a(List list, MimiUser mimiUser) {
        Iterator it = list.iterator();
        int i3 = 0;
        while (true) {
            if (!it.hasNext()) {
                i3 = -1;
                break;
            }
            if (kotlin.jvm.internal.h.b(((MimiGroupMember) it.next()).getId(), mimiUser.getId())) {
                break;
            }
            i3++;
        }
        if (i3 < 0) {
            return list;
        }
        MimiGroupMember mimiGroupMember = (MimiGroupMember) list.get(i3);
        ArrayList arrayListG1 = s.g1(list);
        arrayListG1.set(i3, MimiGroupMember.copy$default(mimiGroupMember, null, null, mimiUser.getNickname(), mimiUser.getYearOfBirth(), 3, null));
        return arrayListG1;
    }
}

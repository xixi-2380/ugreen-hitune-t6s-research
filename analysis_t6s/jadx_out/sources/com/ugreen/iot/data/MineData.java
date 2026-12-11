package com.ugreen.iot.data;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/ugreen/iot/data/MineData;", "", "groupList", "", "Lcom/ugreen/iot/data/GroupData;", "<init>", "(Ljava/util/List;)V", "getGroupList", "()Ljava/util/List;", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MineData {
    public static final int $stable = 8;
    private final List<GroupData> groupList;

    public MineData(List<GroupData> groupList) {
        h.g(groupList, "groupList");
        this.groupList = groupList;
    }

    public final List<GroupData> getGroupList() {
        return this.groupList;
    }
}

package com.aliyun.alink.linksdk.tmp.connect;

import com.aliyun.alink.linksdk.tmp.utils.TmpEnum;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b implements IConnect {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected TmpEnum.ConnectType f15446a = TmpEnum.ConnectType.CONNECT_TYPE_UNKNOWN;

    @Override // com.aliyun.alink.linksdk.tmp.connect.IConnect
    public boolean a(String str, int i3, Object obj) {
        return false;
    }

    @Override // com.aliyun.alink.linksdk.tmp.connect.IConnect
    public TmpEnum.ConnectType a() {
        return this.f15446a;
    }
}

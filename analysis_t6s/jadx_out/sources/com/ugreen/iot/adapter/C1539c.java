package com.ugreen.iot.adapter;

/* JADX INFO: renamed from: com.ugreen.iot.adapter.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1539c extends com.ugreen.common.base.b {
    public C1539c(int i3) {
        switch (i3) {
            case 1:
                this.f27553b.add(new C1538b(InformationProtectionAdapter$builder$1.INSTANCE, new C1537a(this, 3), 2));
                break;
            case 2:
                this.f27553b.add(new C1554s(MineAdapter$builder$1.INSTANCE, new com.ugreen.common.dbmigr.e(7), new C1537a(4), 3));
                break;
            case 3:
                this.f27553b.add(new C1538b(PermissionAdapter$builder$1.INSTANCE, new C1537a(this, 5), 5));
                break;
            case 4:
                this.f27553b.add(new C1538b(PersonalCenterAdapter$builder$1.INSTANCE, new C1537a(this, 6), 6));
                break;
            default:
                this.f27553b.add(new C1538b(AboutAdapter$builder$1.INSTANCE, new C1537a(this, 0), 0));
                break;
        }
    }
}

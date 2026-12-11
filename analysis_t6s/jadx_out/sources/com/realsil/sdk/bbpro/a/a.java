package com.realsil.sdk.bbpro.a;

import com.realsil.sdk.bbpro.anc.AncScenarioGroupInfo;
import com.th3rdwave.safeareacontext.g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AncScenarioGroupInfo f25218a;

    public a(AncScenarioGroupInfo ancScenarioGroupInfo) {
        this.f25218a = ancScenarioGroupInfo;
    }

    public static a a(byte[] bArr) {
        if (bArr == null || bArr.length < 1) {
            F6.b.i("invalid packet");
            return null;
        }
        AncScenarioGroupInfo ancScenarioGroupInfoBuilder = AncScenarioGroupInfo.builder(bArr);
        if (ancScenarioGroupInfoBuilder == null) {
            return null;
        }
        return new a(ancScenarioGroupInfoBuilder);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("GetAncScenarioChooseInfoRsp {");
        sb2.append("\n\tgroupNum=" + this.f25218a.getGroupNum());
        sb2.append("\n\tgroupScenario=" + g.d(this.f25218a.getGroupScenario()));
        sb2.append("\n}");
        return sb2.toString();
    }

    public AncScenarioGroupInfo a() {
        return this.f25218a;
    }
}

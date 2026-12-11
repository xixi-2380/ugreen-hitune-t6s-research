package com.realsil.sdk.bbpro.g;

import com.realsil.sdk.bbpro.llapt.LlAptScenarioGroupInfo;
import com.th3rdwave.safeareacontext.g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LlAptScenarioGroupInfo f25513a;

    public b(LlAptScenarioGroupInfo llAptScenarioGroupInfo) {
        this.f25513a = llAptScenarioGroupInfo;
    }

    public static b a(byte[] bArr) {
        if (bArr == null || bArr.length < 1) {
            F6.b.d("invalid packet");
            return null;
        }
        LlAptScenarioGroupInfo llAptScenarioGroupInfoBuilder = LlAptScenarioGroupInfo.builder(bArr);
        if (llAptScenarioGroupInfoBuilder == null) {
            return null;
        }
        return new b(llAptScenarioGroupInfoBuilder);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("GetLlAptScenarioChooseInfoRsp {");
        sb2.append("\n\tgroupNum=" + this.f25513a.getGroupNum());
        sb2.append("\n\tgroupScenario=" + g.d(this.f25513a.getGroupSenario()));
        sb2.append("\n}");
        return sb2.toString();
    }

    public LlAptScenarioGroupInfo a() {
        return this.f25513a;
    }
}

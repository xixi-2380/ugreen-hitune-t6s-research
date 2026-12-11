package com.ugreen.rnmodule.ear.model;

import androidx.media3.common.d;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/ugreen/rnmodule/ear/model/AiSummaryTemplateListParams;", "", "type", "", "productSerialNo", "", "<init>", "(ILjava/lang/String;)V", "getType", "()I", "getProductSerialNo", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AiSummaryTemplateListParams {
    private final String productSerialNo;
    private final int type;

    public AiSummaryTemplateListParams(int i3, String str) {
        this.type = i3;
        this.productSerialNo = str;
    }

    public static /* synthetic */ AiSummaryTemplateListParams copy$default(AiSummaryTemplateListParams aiSummaryTemplateListParams, int i3, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i3 = aiSummaryTemplateListParams.type;
        }
        if ((i10 & 2) != 0) {
            str = aiSummaryTemplateListParams.productSerialNo;
        }
        return aiSummaryTemplateListParams.copy(i3, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProductSerialNo() {
        return this.productSerialNo;
    }

    public final AiSummaryTemplateListParams copy(int type, String productSerialNo) {
        return new AiSummaryTemplateListParams(type, productSerialNo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AiSummaryTemplateListParams)) {
            return false;
        }
        AiSummaryTemplateListParams aiSummaryTemplateListParams = (AiSummaryTemplateListParams) other;
        return this.type == aiSummaryTemplateListParams.type && h.b(this.productSerialNo, aiSummaryTemplateListParams.productSerialNo);
    }

    public final String getProductSerialNo() {
        return this.productSerialNo;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.type) * 31;
        String str = this.productSerialNo;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return d.g("AiSummaryTemplateListParams(type=", this.type, ", productSerialNo=", this.productSerialNo, ")");
    }
}

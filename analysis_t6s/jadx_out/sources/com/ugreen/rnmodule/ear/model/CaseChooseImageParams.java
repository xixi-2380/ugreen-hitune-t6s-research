package com.ugreen.rnmodule.ear.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000eJ2\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\f\u0010\nR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/ugreen/rnmodule/ear/model/CaseChooseImageParams;", "", "width", "", "height", "quality", "", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Double;)V", "getWidth", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getHeight", "getQuality", "()Ljava/lang/Double;", "Ljava/lang/Double;", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Double;)Lcom/ugreen/rnmodule/ear/model/CaseChooseImageParams;", "equals", "", "other", "hashCode", "toString", "", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CaseChooseImageParams {
    private final Integer height;
    private final Double quality;
    private final Integer width;

    public CaseChooseImageParams() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ CaseChooseImageParams copy$default(CaseChooseImageParams caseChooseImageParams, Integer num, Integer num2, Double d10, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            num = caseChooseImageParams.width;
        }
        if ((i3 & 2) != 0) {
            num2 = caseChooseImageParams.height;
        }
        if ((i3 & 4) != 0) {
            d10 = caseChooseImageParams.quality;
        }
        return caseChooseImageParams.copy(num, num2, d10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Double getQuality() {
        return this.quality;
    }

    public final CaseChooseImageParams copy(Integer width, Integer height, Double quality) {
        return new CaseChooseImageParams(width, height, quality);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CaseChooseImageParams)) {
            return false;
        }
        CaseChooseImageParams caseChooseImageParams = (CaseChooseImageParams) other;
        return h.b(this.width, caseChooseImageParams.width) && h.b(this.height, caseChooseImageParams.height) && h.b(this.quality, caseChooseImageParams.quality);
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final Double getQuality() {
        return this.quality;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public int hashCode() {
        Integer num = this.width;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.height;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Double d10 = this.quality;
        return iHashCode2 + (d10 != null ? d10.hashCode() : 0);
    }

    public String toString() {
        return "CaseChooseImageParams(width=" + this.width + ", height=" + this.height + ", quality=" + this.quality + ")";
    }

    public CaseChooseImageParams(Integer num, Integer num2, Double d10) {
        this.width = num;
        this.height = num2;
        this.quality = d10;
    }

    public /* synthetic */ CaseChooseImageParams(Integer num, Integer num2, Double d10, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : num, (i3 & 2) != 0 ? null : num2, (i3 & 4) != 0 ? null : d10);
    }
}

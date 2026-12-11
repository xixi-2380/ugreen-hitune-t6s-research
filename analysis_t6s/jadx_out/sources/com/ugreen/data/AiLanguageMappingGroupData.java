package com.ugreen.data;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J,\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/ugreen/data/AiLanguageMappingGroupData;", "", "aiFunction", "", "languageMappingList", "", "Lcom/ugreen/data/AiLanguageMappingData;", "<init>", "(Ljava/lang/Integer;Ljava/util/List;)V", "getAiFunction", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLanguageMappingList", "()Ljava/util/List;", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/util/List;)Lcom/ugreen/data/AiLanguageMappingGroupData;", "equals", "", "other", "hashCode", "toString", "", "net_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AiLanguageMappingGroupData {

    @SerializedName("aiFunction")
    private final Integer aiFunction;

    @SerializedName("languageMappingList")
    private final List<AiLanguageMappingData> languageMappingList;

    public AiLanguageMappingGroupData(Integer num, List<AiLanguageMappingData> list) {
        this.aiFunction = num;
        this.languageMappingList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AiLanguageMappingGroupData copy$default(AiLanguageMappingGroupData aiLanguageMappingGroupData, Integer num, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            num = aiLanguageMappingGroupData.aiFunction;
        }
        if ((i3 & 2) != 0) {
            list = aiLanguageMappingGroupData.languageMappingList;
        }
        return aiLanguageMappingGroupData.copy(num, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getAiFunction() {
        return this.aiFunction;
    }

    public final List<AiLanguageMappingData> component2() {
        return this.languageMappingList;
    }

    public final AiLanguageMappingGroupData copy(Integer aiFunction, List<AiLanguageMappingData> languageMappingList) {
        return new AiLanguageMappingGroupData(aiFunction, languageMappingList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AiLanguageMappingGroupData)) {
            return false;
        }
        AiLanguageMappingGroupData aiLanguageMappingGroupData = (AiLanguageMappingGroupData) other;
        return h.b(this.aiFunction, aiLanguageMappingGroupData.aiFunction) && h.b(this.languageMappingList, aiLanguageMappingGroupData.languageMappingList);
    }

    public final Integer getAiFunction() {
        return this.aiFunction;
    }

    public final List<AiLanguageMappingData> getLanguageMappingList() {
        return this.languageMappingList;
    }

    public int hashCode() {
        Integer num = this.aiFunction;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        List<AiLanguageMappingData> list = this.languageMappingList;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "AiLanguageMappingGroupData(aiFunction=" + this.aiFunction + ", languageMappingList=" + this.languageMappingList + ")";
    }
}

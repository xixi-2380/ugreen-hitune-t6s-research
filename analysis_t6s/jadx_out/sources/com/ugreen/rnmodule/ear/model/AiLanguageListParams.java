package com.ugreen.rnmodule.ear.model;

import androidx.appcompat.widget.d1;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/ugreen/rnmodule/ear/model/AiLanguageListParams;", "", "type", "", "aiFunction", "<init>", "(II)V", "getType", "()I", "getAiFunction", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AiLanguageListParams {
    private final int aiFunction;
    private final int type;

    public AiLanguageListParams(int i3, int i10) {
        this.type = i3;
        this.aiFunction = i10;
    }

    public static /* synthetic */ AiLanguageListParams copy$default(AiLanguageListParams aiLanguageListParams, int i3, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i3 = aiLanguageListParams.type;
        }
        if ((i11 & 2) != 0) {
            i10 = aiLanguageListParams.aiFunction;
        }
        return aiLanguageListParams.copy(i3, i10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getAiFunction() {
        return this.aiFunction;
    }

    public final AiLanguageListParams copy(int type, int aiFunction) {
        return new AiLanguageListParams(type, aiFunction);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AiLanguageListParams)) {
            return false;
        }
        AiLanguageListParams aiLanguageListParams = (AiLanguageListParams) other;
        return this.type == aiLanguageListParams.type && this.aiFunction == aiLanguageListParams.aiFunction;
    }

    public final int getAiFunction() {
        return this.aiFunction;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        return Integer.hashCode(this.aiFunction) + (Integer.hashCode(this.type) * 31);
    }

    public String toString() {
        return d1.l(this.type, this.aiFunction, "AiLanguageListParams(type=", ", aiFunction=", ")");
    }
}

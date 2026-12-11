package com.ugreen.data;

import androidx.compose.foundation.text.o;
import com.facebook.react.uimanager.ViewProps;
import com.google.android.exoplayer2.AbstractC1141j;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;
import kotlin.text.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u000e\u001a\u00020\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/ugreen/data/MergeExpiryQueryResult;", "", ViewProps.ENABLED, "", "unifiedStatus", "", "forceMerge", "<init>", "(ZLjava/lang/String;Z)V", "getEnabled", "()Z", "getUnifiedStatus", "()Ljava/lang/String;", "getForceMerge", "needMerge", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "net_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MergeExpiryQueryResult {
    private final boolean enabled;
    private final boolean forceMerge;
    private final String unifiedStatus;

    public MergeExpiryQueryResult() {
        this(false, null, false, 7, null);
    }

    public static /* synthetic */ MergeExpiryQueryResult copy$default(MergeExpiryQueryResult mergeExpiryQueryResult, boolean z10, String str, boolean z11, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z10 = mergeExpiryQueryResult.enabled;
        }
        if ((i3 & 2) != 0) {
            str = mergeExpiryQueryResult.unifiedStatus;
        }
        if ((i3 & 4) != 0) {
            z11 = mergeExpiryQueryResult.forceMerge;
        }
        return mergeExpiryQueryResult.copy(z10, str, z11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUnifiedStatus() {
        return this.unifiedStatus;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getForceMerge() {
        return this.forceMerge;
    }

    public final MergeExpiryQueryResult copy(boolean enabled, String unifiedStatus, boolean forceMerge) {
        h.g(unifiedStatus, "unifiedStatus");
        return new MergeExpiryQueryResult(enabled, unifiedStatus, forceMerge);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MergeExpiryQueryResult)) {
            return false;
        }
        MergeExpiryQueryResult mergeExpiryQueryResult = (MergeExpiryQueryResult) other;
        return this.enabled == mergeExpiryQueryResult.enabled && h.b(this.unifiedStatus, mergeExpiryQueryResult.unifiedStatus) && this.forceMerge == mergeExpiryQueryResult.forceMerge;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final boolean getForceMerge() {
        return this.forceMerge;
    }

    public final String getUnifiedStatus() {
        return this.unifiedStatus;
    }

    public int hashCode() {
        return Boolean.hashCode(this.forceMerge) + o.d(Boolean.hashCode(this.enabled) * 31, 31, this.unifiedStatus);
    }

    public final boolean needMerge() {
        return this.enabled && x.n0(this.unifiedStatus, "N", true);
    }

    public String toString() {
        boolean z10 = this.enabled;
        String str = this.unifiedStatus;
        boolean z11 = this.forceMerge;
        StringBuilder sb2 = new StringBuilder("MergeExpiryQueryResult(enabled=");
        sb2.append(z10);
        sb2.append(", unifiedStatus=");
        sb2.append(str);
        sb2.append(", forceMerge=");
        return AbstractC1141j.q(sb2, z11, ")");
    }

    public MergeExpiryQueryResult(boolean z10, String unifiedStatus, boolean z11) {
        h.g(unifiedStatus, "unifiedStatus");
        this.enabled = z10;
        this.unifiedStatus = unifiedStatus;
        this.forceMerge = z11;
    }

    public /* synthetic */ MergeExpiryQueryResult(boolean z10, String str, boolean z11, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? false : z10, (i3 & 2) != 0 ? "" : str, (i3 & 4) != 0 ? false : z11);
    }
}

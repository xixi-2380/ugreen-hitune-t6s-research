package com.ugreen.rnmodule.ear.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/ugreen/rnmodule/ear/model/MultiplePermissionsData;", "", "results", "", "Lcom/ugreen/rnmodule/ear/model/MultiplePermissionsResultItem;", "allGranted", "", "<init>", "(Ljava/util/List;Z)V", "getResults", "()Ljava/util/List;", "getAllGranted", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MultiplePermissionsData {
    private final boolean allGranted;
    private final List<MultiplePermissionsResultItem> results;

    public MultiplePermissionsData(List<MultiplePermissionsResultItem> results, boolean z10) {
        h.g(results, "results");
        this.results = results;
        this.allGranted = z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MultiplePermissionsData copy$default(MultiplePermissionsData multiplePermissionsData, List list, boolean z10, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            list = multiplePermissionsData.results;
        }
        if ((i3 & 2) != 0) {
            z10 = multiplePermissionsData.allGranted;
        }
        return multiplePermissionsData.copy(list, z10);
    }

    public final List<MultiplePermissionsResultItem> component1() {
        return this.results;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getAllGranted() {
        return this.allGranted;
    }

    public final MultiplePermissionsData copy(List<MultiplePermissionsResultItem> results, boolean allGranted) {
        h.g(results, "results");
        return new MultiplePermissionsData(results, allGranted);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MultiplePermissionsData)) {
            return false;
        }
        MultiplePermissionsData multiplePermissionsData = (MultiplePermissionsData) other;
        return h.b(this.results, multiplePermissionsData.results) && this.allGranted == multiplePermissionsData.allGranted;
    }

    public final boolean getAllGranted() {
        return this.allGranted;
    }

    public final List<MultiplePermissionsResultItem> getResults() {
        return this.results;
    }

    public int hashCode() {
        return Boolean.hashCode(this.allGranted) + (this.results.hashCode() * 31);
    }

    public String toString() {
        return "MultiplePermissionsData(results=" + this.results + ", allGranted=" + this.allGranted + ")";
    }
}

package io.mimi.sdk.core.model.tests;

import D0.c;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.h;
import p080g.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@a
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0003J/\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lio/mimi/sdk/core/model/tests/MimiTestTypeConfiguration;", "", "supported", "Lio/mimi/sdk/core/model/tests/MimiSupportedTestConfigurations;", "selected", "Lio/mimi/sdk/core/model/tests/MimiTestType;", "order", "", "(Lio/mimi/sdk/core/model/tests/MimiSupportedTestConfigurations;Lio/mimi/sdk/core/model/tests/MimiTestType;Ljava/util/List;)V", "getOrder", "()Ljava/util/List;", "getSelected", "()Lio/mimi/sdk/core/model/tests/MimiTestType;", "getSupported", "()Lio/mimi/sdk/core/model/tests/MimiSupportedTestConfigurations;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class MimiTestTypeConfiguration {
    private final List<MimiTestType> order;
    private final MimiTestType selected;
    private final MimiSupportedTestConfigurations supported;

    /* JADX WARN: Multi-variable type inference failed */
    public MimiTestTypeConfiguration(MimiSupportedTestConfigurations supported, MimiTestType mimiTestType, List<? extends MimiTestType> order) {
        h.g(supported, "supported");
        h.g(order, "order");
        this.supported = supported;
        this.selected = mimiTestType;
        this.order = order;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MimiTestTypeConfiguration copy$default(MimiTestTypeConfiguration mimiTestTypeConfiguration, MimiSupportedTestConfigurations mimiSupportedTestConfigurations, MimiTestType mimiTestType, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            mimiSupportedTestConfigurations = mimiTestTypeConfiguration.supported;
        }
        if ((i3 & 2) != 0) {
            mimiTestType = mimiTestTypeConfiguration.selected;
        }
        if ((i3 & 4) != 0) {
            list = mimiTestTypeConfiguration.order;
        }
        return mimiTestTypeConfiguration.copy(mimiSupportedTestConfigurations, mimiTestType, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MimiSupportedTestConfigurations getSupported() {
        return this.supported;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MimiTestType getSelected() {
        return this.selected;
    }

    public final List<MimiTestType> component3() {
        return this.order;
    }

    public final MimiTestTypeConfiguration copy(MimiSupportedTestConfigurations supported, MimiTestType selected, List<? extends MimiTestType> order) {
        h.g(supported, "supported");
        h.g(order, "order");
        return new MimiTestTypeConfiguration(supported, selected, order);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MimiTestTypeConfiguration)) {
            return false;
        }
        MimiTestTypeConfiguration mimiTestTypeConfiguration = (MimiTestTypeConfiguration) other;
        return h.b(this.supported, mimiTestTypeConfiguration.supported) && this.selected == mimiTestTypeConfiguration.selected && h.b(this.order, mimiTestTypeConfiguration.order);
    }

    public final List<MimiTestType> getOrder() {
        return this.order;
    }

    public final MimiTestType getSelected() {
        return this.selected;
    }

    public final MimiSupportedTestConfigurations getSupported() {
        return this.supported;
    }

    public int hashCode() {
        int iHashCode = this.supported.hashCode() * 31;
        MimiTestType mimiTestType = this.selected;
        return this.order.hashCode() + ((iHashCode + (mimiTestType == null ? 0 : mimiTestType.hashCode())) * 31);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("MimiTestTypeConfiguration(supported=");
        sb2.append(this.supported);
        sb2.append(", selected=");
        sb2.append(this.selected);
        sb2.append(", order=");
        return c.o(sb2, this.order, ')');
    }
}

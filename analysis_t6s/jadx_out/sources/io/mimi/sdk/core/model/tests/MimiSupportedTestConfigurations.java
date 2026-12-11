package io.mimi.sdk.core.model.tests;

import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lio/mimi/sdk/core/model/tests/MimiSupportedTestConfigurations;", "", "mt", "Lio/mimi/sdk/core/model/tests/MimiTestConfiguration$Mt;", "ptt", "Lio/mimi/sdk/core/model/tests/MimiTestConfiguration$Ptt;", "(Lio/mimi/sdk/core/model/tests/MimiTestConfiguration$Mt;Lio/mimi/sdk/core/model/tests/MimiTestConfiguration$Ptt;)V", "getMt", "()Lio/mimi/sdk/core/model/tests/MimiTestConfiguration$Mt;", "getPtt", "()Lio/mimi/sdk/core/model/tests/MimiTestConfiguration$Ptt;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class MimiSupportedTestConfigurations {
    private final MimiTestConfiguration.Mt mt;
    private final MimiTestConfiguration.Ptt ptt;

    public MimiSupportedTestConfigurations(MimiTestConfiguration.Mt mt, MimiTestConfiguration.Ptt ptt) {
        this.mt = mt;
        this.ptt = ptt;
    }

    public static /* synthetic */ MimiSupportedTestConfigurations copy$default(MimiSupportedTestConfigurations mimiSupportedTestConfigurations, MimiTestConfiguration.Mt mt, MimiTestConfiguration.Ptt ptt, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            mt = mimiSupportedTestConfigurations.mt;
        }
        if ((i3 & 2) != 0) {
            ptt = mimiSupportedTestConfigurations.ptt;
        }
        return mimiSupportedTestConfigurations.copy(mt, ptt);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MimiTestConfiguration.Mt getMt() {
        return this.mt;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MimiTestConfiguration.Ptt getPtt() {
        return this.ptt;
    }

    public final MimiSupportedTestConfigurations copy(MimiTestConfiguration.Mt mt, MimiTestConfiguration.Ptt ptt) {
        return new MimiSupportedTestConfigurations(mt, ptt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MimiSupportedTestConfigurations)) {
            return false;
        }
        MimiSupportedTestConfigurations mimiSupportedTestConfigurations = (MimiSupportedTestConfigurations) other;
        return h.b(this.mt, mimiSupportedTestConfigurations.mt) && h.b(this.ptt, mimiSupportedTestConfigurations.ptt);
    }

    public final MimiTestConfiguration.Mt getMt() {
        return this.mt;
    }

    public final MimiTestConfiguration.Ptt getPtt() {
        return this.ptt;
    }

    public int hashCode() {
        MimiTestConfiguration.Mt mt = this.mt;
        int iHashCode = (mt == null ? 0 : mt.hashCode()) * 31;
        MimiTestConfiguration.Ptt ptt = this.ptt;
        return iHashCode + (ptt != null ? ptt.hashCode() : 0);
    }

    public String toString() {
        return "MimiSupportedTestConfigurations(mt=" + this.mt + ", ptt=" + this.ptt + ')';
    }
}

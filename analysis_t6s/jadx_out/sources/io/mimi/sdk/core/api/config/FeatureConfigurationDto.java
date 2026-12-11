package io.mimi.sdk.core.api.config;

import com.squareup.moshi.h;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lio/mimi/sdk/core/api/config/FeatureConfigurationDto;", "", "accountPortal", "Lio/mimi/sdk/core/api/config/AccountPortalConfigurationDto;", "(Lio/mimi/sdk/core/api/config/AccountPortalConfigurationDto;)V", "getAccountPortal", "()Lio/mimi/sdk/core/api/config/AccountPortalConfigurationDto;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class FeatureConfigurationDto {
    private final AccountPortalConfigurationDto accountPortal;

    public FeatureConfigurationDto(@h(name = "accountPortal") AccountPortalConfigurationDto accountPortal) {
        kotlin.jvm.internal.h.g(accountPortal, "accountPortal");
        this.accountPortal = accountPortal;
    }

    public static /* synthetic */ FeatureConfigurationDto copy$default(FeatureConfigurationDto featureConfigurationDto, AccountPortalConfigurationDto accountPortalConfigurationDto, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            accountPortalConfigurationDto = featureConfigurationDto.accountPortal;
        }
        return featureConfigurationDto.copy(accountPortalConfigurationDto);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AccountPortalConfigurationDto getAccountPortal() {
        return this.accountPortal;
    }

    public final FeatureConfigurationDto copy(@h(name = "accountPortal") AccountPortalConfigurationDto accountPortal) {
        kotlin.jvm.internal.h.g(accountPortal, "accountPortal");
        return new FeatureConfigurationDto(accountPortal);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof FeatureConfigurationDto) && kotlin.jvm.internal.h.b(this.accountPortal, ((FeatureConfigurationDto) other).accountPortal);
    }

    public final AccountPortalConfigurationDto getAccountPortal() {
        return this.accountPortal;
    }

    public int hashCode() {
        return this.accountPortal.hashCode();
    }

    public String toString() {
        return "FeatureConfigurationDto(accountPortal=" + this.accountPortal + ')';
    }
}

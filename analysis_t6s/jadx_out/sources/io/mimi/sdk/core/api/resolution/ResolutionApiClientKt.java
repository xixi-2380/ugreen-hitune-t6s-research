package io.mimi.sdk.core.api.resolution;

import Xa.c;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.collections.u;
import kotlin.time.DurationUnit;
import kotlin.time.a;
import kotlin.time.e;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/mimi/sdk/core/api/resolution/ResolutionDto;", "LXa/c;", "toModel", "(Lio/mimi/sdk/core/api/resolution/ResolutionDto;)LXa/c;", "libcore_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ResolutionApiClientKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final c toModel(ResolutionDto resolutionDto) {
        List<ResolutionDomainDto> availableDomains = resolutionDto.getAvailableDomains();
        ArrayList arrayList = new ArrayList(u.h0(availableDomains));
        for (ResolutionDomainDto resolutionDomainDto : availableDomains) {
            if (resolutionDomainDto.getTtl() < 0) {
                throw new IllegalArgumentException("TTL must be non-negative");
            }
            HttpUrl httpUrl = HttpUrl.INSTANCE.get(resolutionDomainDto.getUrl());
            int i3 = a.c;
            arrayList.add(new c(httpUrl, e.e(resolutionDomainDto.getTtl(), DurationUnit.SECONDS)));
        }
        return (c) s.C0(arrayList);
    }
}

package io.mimi.sdk.core.internal.api.resolution.cache;

import androidx.appcompat.widget.d1;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.baidu.platform.comapi.map.MapController;
import kotlin.Metadata;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.k;
import kotlin.reflect.y;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@p080g.a
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0001\u0018\u0000 \u001f2\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u0002 !B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\t\u001a\u00020\b*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002*\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR5\u0010\u0018\u001a\u0004\u0018\u00010\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\b8B@BX\u0083\u008e\u0002¢\u0006\u0018\n\u0004\b\u0011\u0010\u0012\u0012\u0004\b\u0017\u0010\u000f\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R4\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\""}, d2 = {"Lio/mimi/sdk/core/internal/api/resolution/cache/PersistentBaseUrlStorageBroker;", "Lio/mimi/sdk/core/internal/api/resolution/cache/d;", "Lio/mimi/sdk/core/internal/api/resolution/cache/a;", "Lokhttp3/HttpUrl;", "Lio/mimi/sdk/core/securestore/c;", "store", "<init>", "(Lio/mimi/sdk/core/securestore/c;)V", "Lio/mimi/sdk/core/internal/api/resolution/cache/PersistentBaseUrlStorageBroker$BaseUrlPersistentDto;", "toPersistentDto", "(Lio/mimi/sdk/core/internal/api/resolution/cache/a;)Lio/mimi/sdk/core/internal/api/resolution/cache/PersistentBaseUrlStorageBroker$BaseUrlPersistentDto;", "toCacheEntry", "(Lio/mimi/sdk/core/internal/api/resolution/cache/PersistentBaseUrlStorageBroker$BaseUrlPersistentDto;)Lio/mimi/sdk/core/internal/api/resolution/cache/a;", "Lkotlin/m;", "clear", "()V", "<set-?>", "_baseUrl$delegate", "Lio/mimi/sdk/core/util/c;", "get_baseUrl", "()Lio/mimi/sdk/core/internal/api/resolution/cache/PersistentBaseUrlStorageBroker$BaseUrlPersistentDto;", "set_baseUrl", "(Lio/mimi/sdk/core/internal/api/resolution/cache/PersistentBaseUrlStorageBroker$BaseUrlPersistentDto;)V", "get_baseUrl$annotations", "_baseUrl", TmpConstant.PROPERTY_VALUE, "getItem", "()Lio/mimi/sdk/core/internal/api/resolution/cache/a;", "setItem", "(Lio/mimi/sdk/core/internal/api/resolution/cache/a;)V", MapController.ITEM_LAYER_TAG, "Companion", "BaseUrlPersistentDto", "io/mimi/sdk/core/internal/api/resolution/cache/c", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PersistentBaseUrlStorageBroker implements d {
    static final /* synthetic */ y[] $$delegatedProperties = {k.f33897a.e(new MutablePropertyReference1Impl(PersistentBaseUrlStorageBroker.class, "_baseUrl", "get_baseUrl()Lio/mimi/sdk/core/internal/api/resolution/cache/PersistentBaseUrlStorageBroker$BaseUrlPersistentDto;", 0))};
    public static final c Companion = new c();
    private static final String KEY_API_BASE_URL = "API_BASE_URL";

    /* JADX INFO: renamed from: _baseUrl$delegate, reason: from kotlin metadata */
    private final io.mimi.sdk.core.util.c _baseUrl;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @p080g.a
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lio/mimi/sdk/core/internal/api/resolution/cache/PersistentBaseUrlStorageBroker$BaseUrlPersistentDto;", "", "baseUrl", "", "expiryInstantMillis", "", "(Ljava/lang/String;J)V", "getBaseUrl", "()Ljava/lang/String;", "getExpiryInstantMillis", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class BaseUrlPersistentDto {
        private final String baseUrl;
        private final long expiryInstantMillis;

        public BaseUrlPersistentDto(String baseUrl, long j) {
            h.g(baseUrl, "baseUrl");
            this.baseUrl = baseUrl;
            this.expiryInstantMillis = j;
        }

        public static /* synthetic */ BaseUrlPersistentDto copy$default(BaseUrlPersistentDto baseUrlPersistentDto, String str, long j, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = baseUrlPersistentDto.baseUrl;
            }
            if ((i3 & 2) != 0) {
                j = baseUrlPersistentDto.expiryInstantMillis;
            }
            return baseUrlPersistentDto.copy(str, j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getBaseUrl() {
            return this.baseUrl;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getExpiryInstantMillis() {
            return this.expiryInstantMillis;
        }

        public final BaseUrlPersistentDto copy(String baseUrl, long expiryInstantMillis) {
            h.g(baseUrl, "baseUrl");
            return new BaseUrlPersistentDto(baseUrl, expiryInstantMillis);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BaseUrlPersistentDto)) {
                return false;
            }
            BaseUrlPersistentDto baseUrlPersistentDto = (BaseUrlPersistentDto) other;
            return h.b(this.baseUrl, baseUrlPersistentDto.baseUrl) && this.expiryInstantMillis == baseUrlPersistentDto.expiryInstantMillis;
        }

        public final String getBaseUrl() {
            return this.baseUrl;
        }

        public final long getExpiryInstantMillis() {
            return this.expiryInstantMillis;
        }

        public int hashCode() {
            return Long.hashCode(this.expiryInstantMillis) + (this.baseUrl.hashCode() * 31);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("BaseUrlPersistentDto(baseUrl=");
            sb2.append(this.baseUrl);
            sb2.append(", expiryInstantMillis=");
            return d1.s(sb2, this.expiryInstantMillis, ')');
        }
    }

    public PersistentBaseUrlStorageBroker(io.mimi.sdk.core.securestore.c store) {
        h.g(store, "store");
        this._baseUrl = new io.mimi.sdk.core.util.c(store);
    }

    private final BaseUrlPersistentDto get_baseUrl() {
        return (BaseUrlPersistentDto) this._baseUrl.a($$delegatedProperties[0]);
    }

    private final void set_baseUrl(BaseUrlPersistentDto baseUrlPersistentDto) {
        this._baseUrl.b(baseUrlPersistentDto, $$delegatedProperties[0]);
    }

    private final a toCacheEntry(BaseUrlPersistentDto baseUrlPersistentDto) {
        return new a(HttpUrl.INSTANCE.get(baseUrlPersistentDto.getBaseUrl()), baseUrlPersistentDto.getExpiryInstantMillis());
    }

    private final BaseUrlPersistentDto toPersistentDto(a aVar) {
        return new BaseUrlPersistentDto(((HttpUrl) aVar.f31364a).toString(), aVar.f31365b);
    }

    public void clear() {
        set_baseUrl(null);
    }

    @Override // io.mimi.sdk.core.internal.api.resolution.cache.d
    public a getItem() {
        BaseUrlPersistentDto baseUrlPersistentDto = get_baseUrl();
        if (baseUrlPersistentDto != null) {
            return toCacheEntry(baseUrlPersistentDto);
        }
        return null;
    }

    @Override // io.mimi.sdk.core.internal.api.resolution.cache.d
    public void setItem(a aVar) {
        set_baseUrl(aVar != null ? toPersistentDto(aVar) : null);
    }

    @io.mimi.sdk.core.util.b(name = KEY_API_BASE_URL)
    private static /* synthetic */ void get_baseUrl$annotations() {
    }
}

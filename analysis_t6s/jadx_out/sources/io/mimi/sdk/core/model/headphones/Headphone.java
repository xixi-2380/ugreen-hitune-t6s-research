package io.mimi.sdk.core.model.headphones;

import androidx.compose.foundation.text.o;
import com.squareup.moshi.h;
import kotlin.Metadata;
import org.apache.commons.codec.language.bm.Rule;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001#BY\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J]\u0010\u001c\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\r¨\u0006$"}, d2 = {"Lio/mimi/sdk/core/model/headphones/Headphone;", "", "category", "", "connectionType", "Lio/mimi/sdk/core/model/headphones/Headphone$ConnectionType;", "displayIcon", "displayName", "id", "manufacturer", "type", "(Ljava/lang/String;Lio/mimi/sdk/core/model/headphones/Headphone$ConnectionType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCategory", "()Ljava/lang/String;", "getConnectionType", "()Lio/mimi/sdk/core/model/headphones/Headphone$ConnectionType;", "getDisplayIcon", "getDisplayName", "getId", "getManufacturer", "getType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "ConnectionType", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class Headphone {
    private final String category;
    private final ConnectionType connectionType;
    private final String displayIcon;
    private final String displayName;
    private final String id;
    private final String manufacturer;
    private final String type;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lio/mimi/sdk/core/model/headphones/Headphone$ConnectionType;", "", "type", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getType$libcore_release", "()Ljava/lang/String;", "BLUETOOTH", "OTHER", "WIRED", Rule.ALL, "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum ConnectionType {
        BLUETOOTH("bluetooth"),
        OTHER("other"),
        WIRED("wired"),
        ALL("all");

        private final String type;

        ConnectionType(String str) {
            this.type = str;
        }

        /* JADX INFO: renamed from: getType$libcore_release, reason: from getter */
        public final String getType() {
            return this.type;
        }
    }

    public Headphone(@h(name = "category") String str, @h(name = "connectionType") ConnectionType connectionType, @h(name = "displayIcon") String str2, @h(name = "displayName") String str3, @h(name = "id") String str4, @h(name = "manufacturer") String str5, @h(name = "type") String str6) {
        this.category = str;
        this.connectionType = connectionType;
        this.displayIcon = str2;
        this.displayName = str3;
        this.id = str4;
        this.manufacturer = str5;
        this.type = str6;
    }

    public static /* synthetic */ Headphone copy$default(Headphone headphone, String str, ConnectionType connectionType, String str2, String str3, String str4, String str5, String str6, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = headphone.category;
        }
        if ((i3 & 2) != 0) {
            connectionType = headphone.connectionType;
        }
        if ((i3 & 4) != 0) {
            str2 = headphone.displayIcon;
        }
        if ((i3 & 8) != 0) {
            str3 = headphone.displayName;
        }
        if ((i3 & 16) != 0) {
            str4 = headphone.id;
        }
        if ((i3 & 32) != 0) {
            str5 = headphone.manufacturer;
        }
        if ((i3 & 64) != 0) {
            str6 = headphone.type;
        }
        String str7 = str5;
        String str8 = str6;
        String str9 = str4;
        String str10 = str2;
        return headphone.copy(str, connectionType, str10, str3, str9, str7, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ConnectionType getConnectionType() {
        return this.connectionType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDisplayIcon() {
        return this.displayIcon;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getManufacturer() {
        return this.manufacturer;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public final Headphone copy(@h(name = "category") String category, @h(name = "connectionType") ConnectionType connectionType, @h(name = "displayIcon") String displayIcon, @h(name = "displayName") String displayName, @h(name = "id") String id2, @h(name = "manufacturer") String manufacturer, @h(name = "type") String type) {
        return new Headphone(category, connectionType, displayIcon, displayName, id2, manufacturer, type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Headphone)) {
            return false;
        }
        Headphone headphone = (Headphone) other;
        return kotlin.jvm.internal.h.b(this.category, headphone.category) && this.connectionType == headphone.connectionType && kotlin.jvm.internal.h.b(this.displayIcon, headphone.displayIcon) && kotlin.jvm.internal.h.b(this.displayName, headphone.displayName) && kotlin.jvm.internal.h.b(this.id, headphone.id) && kotlin.jvm.internal.h.b(this.manufacturer, headphone.manufacturer) && kotlin.jvm.internal.h.b(this.type, headphone.type);
    }

    public final String getCategory() {
        return this.category;
    }

    public final ConnectionType getConnectionType() {
        return this.connectionType;
    }

    public final String getDisplayIcon() {
        return this.displayIcon;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getId() {
        return this.id;
    }

    public final String getManufacturer() {
        return this.manufacturer;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.category;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ConnectionType connectionType = this.connectionType;
        int iHashCode2 = (iHashCode + (connectionType == null ? 0 : connectionType.hashCode())) * 31;
        String str2 = this.displayIcon;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.displayName;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.id;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.manufacturer;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.type;
        return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Headphone(category=");
        sb2.append(this.category);
        sb2.append(", connectionType=");
        sb2.append(this.connectionType);
        sb2.append(", displayIcon=");
        sb2.append(this.displayIcon);
        sb2.append(", displayName=");
        sb2.append(this.displayName);
        sb2.append(", id=");
        sb2.append(this.id);
        sb2.append(", manufacturer=");
        sb2.append(this.manufacturer);
        sb2.append(", type=");
        return o.t(sb2, this.type, ')');
    }
}

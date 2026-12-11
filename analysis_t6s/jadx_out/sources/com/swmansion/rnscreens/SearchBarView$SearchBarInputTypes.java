package com.swmansion.rnscreens;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"com/swmansion/rnscreens/SearchBarView$SearchBarInputTypes", "", "Lcom/swmansion/rnscreens/SearchBarView$SearchBarInputTypes;", "<init>", "(Ljava/lang/String;I)V", "Lcom/swmansion/rnscreens/SearchBarView$SearchBarAutoCapitalize;", "capitalize", "", "toAndroidInputType", "(Lcom/swmansion/rnscreens/SearchBarView$SearchBarAutoCapitalize;)I", "TEXT", "PHONE", "NUMBER", "EMAIL", "react-native-screens_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum SearchBarView$SearchBarInputTypes {
    TEXT { // from class: com.swmansion.rnscreens.SearchBarView$SearchBarInputTypes.TEXT
        @Override // com.swmansion.rnscreens.SearchBarView$SearchBarInputTypes
        public int toAndroidInputType(SearchBarView$SearchBarAutoCapitalize capitalize) {
            kotlin.jvm.internal.h.g(capitalize, "capitalize");
            int i3 = X.f26119a[capitalize.ordinal()];
            if (i3 == 1) {
                return 1;
            }
            if (i3 == 2) {
                return 8192;
            }
            if (i3 == 3) {
                return 16384;
            }
            if (i3 == 4) {
                return 4096;
            }
            throw new NoWhenBranchMatchedException();
        }
    },
    PHONE { // from class: com.swmansion.rnscreens.SearchBarView$SearchBarInputTypes.PHONE
        @Override // com.swmansion.rnscreens.SearchBarView$SearchBarInputTypes
        public int toAndroidInputType(SearchBarView$SearchBarAutoCapitalize capitalize) {
            kotlin.jvm.internal.h.g(capitalize, "capitalize");
            return 3;
        }
    },
    NUMBER { // from class: com.swmansion.rnscreens.SearchBarView$SearchBarInputTypes.NUMBER
        @Override // com.swmansion.rnscreens.SearchBarView$SearchBarInputTypes
        public int toAndroidInputType(SearchBarView$SearchBarAutoCapitalize capitalize) {
            kotlin.jvm.internal.h.g(capitalize, "capitalize");
            return 2;
        }
    },
    EMAIL { // from class: com.swmansion.rnscreens.SearchBarView$SearchBarInputTypes.EMAIL
        @Override // com.swmansion.rnscreens.SearchBarView$SearchBarInputTypes
        public int toAndroidInputType(SearchBarView$SearchBarAutoCapitalize capitalize) {
            kotlin.jvm.internal.h.g(capitalize, "capitalize");
            return 32;
        }
    };

    private static final /* synthetic */ EnumEntries $ENTRIES = kotlin.enums.a.a(values());

    /* synthetic */ SearchBarView$SearchBarInputTypes(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public abstract int toAndroidInputType(SearchBarView$SearchBarAutoCapitalize capitalize);
}

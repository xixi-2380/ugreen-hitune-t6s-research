package com.ugreen.common.dbmigr;

import com.baidu.platform.comapi.map.MapBundleKey;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"com/ugreen/common/dbmigr/H5MigrationManager$TaskPriority", "", "Lcom/ugreen/common/dbmigr/H5MigrationManager$TaskPriority;", "", MapBundleKey.MapObjKey.OBJ_LEVEL, "<init>", "(Ljava/lang/String;II)V", "I", "getLevel", "()I", "RECORDINGS", "TRANSLATIONS", "COMPLETION", "common_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
enum H5MigrationManager$TaskPriority {
    RECORDINGS(1),
    TRANSLATIONS(2),
    COMPLETION(3);

    private static final /* synthetic */ EnumEntries $ENTRIES = kotlin.enums.a.a(values());
    private final int level;

    H5MigrationManager$TaskPriority(int i3) {
        this.level = i3;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final int getLevel() {
        return this.level;
    }
}

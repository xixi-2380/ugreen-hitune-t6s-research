package kotlin.enums;

import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a {
    public static final EnumEntries a(Enum[] entries) {
        h.g(entries, "entries");
        return new EnumEntriesList(entries);
    }
}

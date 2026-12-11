package kotlin.reflect.jvm.internal.impl.load.kotlin.header;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.E;
import kotlin.enums.EnumEntries;
import kotlin.enums.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public enum KotlinClassHeader$Kind {
    UNKNOWN(0),
    CLASS(1),
    FILE_FACADE(2),
    SYNTHETIC_CLASS(3),
    MULTIFILE_CLASS(4),
    MULTIFILE_CLASS_PART(5);

    private static final Map<Integer, KotlinClassHeader$Kind> entryById;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final int f34343id;
    private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());
    public static final Ac.a Companion = new Ac.a();

    static {
        KotlinClassHeader$Kind[] kotlinClassHeader$KindArrValues = values();
        int iM = E.M(kotlinClassHeader$KindArrValues.length);
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM < 16 ? 16 : iM);
        for (KotlinClassHeader$Kind kotlinClassHeader$Kind : kotlinClassHeader$KindArrValues) {
            linkedHashMap.put(Integer.valueOf(kotlinClassHeader$Kind.f34343id), kotlinClassHeader$Kind);
        }
        entryById = linkedHashMap;
    }

    KotlinClassHeader$Kind(int i3) {
        this.f34343id = i3;
    }

    public static final KotlinClassHeader$Kind getById(int i3) {
        Companion.getClass();
        KotlinClassHeader$Kind kotlinClassHeader$Kind = (KotlinClassHeader$Kind) entryById.get(Integer.valueOf(i3));
        return kotlinClassHeader$Kind == null ? UNKNOWN : kotlinClassHeader$Kind;
    }
}

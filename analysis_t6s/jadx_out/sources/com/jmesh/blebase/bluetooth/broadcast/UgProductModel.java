package com.jmesh.blebase.bluetooth.broadcast;

import K5.e;
import com.aliyun.alink.linksdk.tmp.api.DevFoundOutputParams;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.E;
import kotlin.enums.EnumEntries;
import kotlin.enums.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001e\b\u0086\u0081\u0002\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0011B!\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\u000f\u0010\u000ej\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!¨\u0006\""}, d2 = {"Lcom/jmesh/blebase/bluetooth/broadcast/UgProductModel;", "", "", "productId", "", DevFoundOutputParams.PARAMS_MODEL_NAME, "series", "<init>", "(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;)V", "I", "getProductId", "()I", "Ljava/lang/String;", "getModelName", "()Ljava/lang/String;", "getSeries", "Companion", "K5/e", "WS20001", "WS20002", "WS20003", "WS20005", "WS20007", "WS20008", "WS20009", "WS2000A", "WS2000B", "WS2000C", "WS2000D", "WS2000E", "WS20019", "WS20010", "WS20011", "UNKNOWN", "bluetooth_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum UgProductModel {
    WS20001(131073, "UGREEN HiTune T8", "020001"),
    WS20002(131074, "UGREEN HiTune X8", "020002"),
    WS20003(131075, "UGREEN M3", "020003"),
    WS20005(131077, "UGREEN ClipBuds Pro2", "020005"),
    WS20007(131079, "UGREEN HiTune S3 Air", "020007"),
    WS20008(131080, "UGREEN EchoBuds Plus", "020008"),
    WS20009(131081, "UGREEN HiTune Max5s", "020009"),
    WS2000A(131082, "UGREEN Studio Max5s", "02000A"),
    WS2000B(131083, "UGREEN EchoBuds T9", "02000B"),
    WS2000C(131084, "UGREEN EchoBuds Pro", "02000C"),
    WS2000D(131085, "UGREEN HiTune S3 Plus", "02000D"),
    WS2000E(131086, "UGREEN HiTune S3 Plus", "02000E"),
    WS20019(131097, "UGREEN Stomp 3", "020019"),
    WS20010(131088, "UGREEN Studio Max8", "020010"),
    WS20011(131089, "UGREEN Studio Ultra", "020011"),
    UNKNOWN(0, "未知型号", "");

    private static final Map<Integer, UgProductModel> ID_TO_MODEL;
    private final String modelName;
    private final int productId;
    private final String series;
    private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());
    public static final e Companion = new e();

    static {
        UgProductModel[] ugProductModelArrValues = values();
        int iM = E.M(ugProductModelArrValues.length);
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM < 16 ? 16 : iM);
        for (UgProductModel ugProductModel : ugProductModelArrValues) {
            linkedHashMap.put(Integer.valueOf(ugProductModel.productId), ugProductModel);
        }
        ID_TO_MODEL = linkedHashMap;
    }

    UgProductModel(int i3, String str, String str2) {
        this.productId = i3;
        this.modelName = str;
        this.series = str2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final String getModelName() {
        return this.modelName;
    }

    public final int getProductId() {
        return this.productId;
    }

    public final String getSeries() {
        return this.series;
    }
}

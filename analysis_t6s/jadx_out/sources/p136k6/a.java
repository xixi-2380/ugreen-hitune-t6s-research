package p136k6;

import com.aliyun.alink.linksdk.alcs.coap.option.OptionNumberRegistry;
import com.google.android.exoplayer2.AbstractC1141j;
import com.jieli.bluetooth_connect.constant.GattError;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Map f33767a;

    static {
        HashMap map = new HashMap();
        AbstractC1141j.D(0, map, "GATT_SUCCESS", 1, "GATT_INVALID_HANDLE");
        AbstractC1141j.D(2, map, "GATT_READ_NOT_PERMIT", 3, "GATT_WRITE_NOT_PERMIT");
        AbstractC1141j.D(4, map, "GATT_INVALID_PDU", 5, "GATT_INSUF_AUTHENTICATION");
        AbstractC1141j.D(6, map, "GATT_REQ_NOT_SUPPORTED", 7, "GATT_INVALID_OFFSET");
        AbstractC1141j.D(8, map, "GATT_INSUF_AUTHORIZATION or GATT_CONN_TIMEOUT", 9, "GATT_PREPARE_Q_FULL");
        AbstractC1141j.D(10, map, "GATT_NOT_FOUND", 11, "GATT_NOT_LONG");
        AbstractC1141j.D(12, map, "GATT_INSUF_KEY_SIZE", 13, "GATT_INVALID_ATTR_LEN");
        AbstractC1141j.D(14, map, "GATT_ERR_UNLIKELY", 15, "GATT_INSUF_ENCRYPTION");
        AbstractC1141j.D(16, map, "GATT_UNSUPPORT_GRP_TYPE", 17, "GATT_INSUF_RESOURCE");
        AbstractC1141j.D(19, map, "GATT_CONN_TERMINATE_PEER_USER", 22, "GATT_CONN_TERMINATE_LOCAL_HOST");
        AbstractC1141j.D(34, map, "GATT_CONN_LMP_TIMEOUT", 62, "GATT_CONN_FAIL_ESTABLISH");
        AbstractC1141j.D(135, map, "GATT_ILLEGAL_PARAMETER", 128, "GATT_NO_RESOURCES");
        AbstractC1141j.D(129, map, "GATT_INTERNAL_ERROR", 130, "GATT_WRONG_STATE");
        AbstractC1141j.D(131, map, "GATT_DB_FULL", OptionNumberRegistry.RESERVED_2, "GATT_BUSY");
        AbstractC1141j.D(GattError.GATT_ERROR, map, "GATT_ERROR", 134, "GATT_CMD_STARTED");
        AbstractC1141j.D(OptionNumberRegistry.RESERVED_3, map, "GATT_PENDING", 137, "GATT_AUTH_FAIL");
        AbstractC1141j.D(138, map, "GATT_MORE", 139, "GATT_INVALID_CFG");
        AbstractC1141j.D(OptionNumberRegistry.RESERVED_4, map, "GATT_SERVICE_STARTED", 141, "GATT_ENCRYPED_NO_MITM");
        AbstractC1141j.D(142, map, "GATT_NOT_ENCRYPTED", 143, "GATT_CONGESTED");
        AbstractC1141j.D(253, map, "GATT_CCC_CFG_ERR", 254, "GATT_PRC_IN_PROGRESS");
        AbstractC1141j.D(255, map, "GATT_OUT_OF_RANGE", 256, "GATT_CONN_CANCEL");
        f33767a = Collections.unmodifiableMap(map);
    }
}

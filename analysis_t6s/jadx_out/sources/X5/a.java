package X5;

import com.luck.picture.lib.permissions.PermissionConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.E;
import kotlin.collections.p;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f5739a = p.U0(new String[]{"android.permission.ACCESS_BACKGROUND_LOCATION", "android.permission.SYSTEM_ALERT_WINDOW", "android.permission.WRITE_SETTINGS", "android.permission.MANAGE_EXTERNAL_STORAGE", "android.permission.REQUEST_INSTALL_PACKAGES", "android.permission.POST_NOTIFICATIONS", "android.permission.BODY_SENSORS_BACKGROUND"});

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f5740b;
    public static final Map c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Map f5741d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Map f5742e;

    static {
        Map mapO = E.O(new Pair("android.permission.READ_CALENDAR", "android.permission-group.CALENDAR"), new Pair("android.permission.WRITE_CALENDAR", "android.permission-group.CALENDAR"), new Pair("android.permission.READ_CALL_LOG", "android.permission-group.CALL_LOG"), new Pair("android.permission.WRITE_CALL_LOG", "android.permission-group.CALL_LOG"), new Pair("android.permission.PROCESS_OUTGOING_CALLS", "android.permission-group.CALL_LOG"), new Pair("android.permission.CAMERA", "android.permission-group.CAMERA"), new Pair("android.permission.READ_CONTACTS", "android.permission-group.CONTACTS"), new Pair("android.permission.WRITE_CONTACTS", "android.permission-group.CONTACTS"), new Pair("android.permission.GET_ACCOUNTS", "android.permission-group.CONTACTS"), new Pair("android.permission.ACCESS_FINE_LOCATION", "android.permission-group.LOCATION"), new Pair("android.permission.ACCESS_COARSE_LOCATION", "android.permission-group.LOCATION"), new Pair("android.permission.ACCESS_BACKGROUND_LOCATION", "android.permission-group.LOCATION"), new Pair("android.permission.RECORD_AUDIO", "android.permission-group.MICROPHONE"), new Pair("android.permission.READ_PHONE_STATE", "android.permission-group.PHONE"), new Pair("android.permission.READ_PHONE_NUMBERS", "android.permission-group.PHONE"), new Pair("android.permission.CALL_PHONE", "android.permission-group.PHONE"), new Pair("android.permission.ANSWER_PHONE_CALLS", "android.permission-group.PHONE"), new Pair("com.android.voicemail.permission.ADD_VOICEMAIL", "android.permission-group.PHONE"), new Pair("android.permission.USE_SIP", "android.permission-group.PHONE"), new Pair("android.permission.ACCEPT_HANDOVER", "android.permission-group.PHONE"), new Pair("android.permission.BODY_SENSORS", "android.permission-group.SENSORS"), new Pair("android.permission.ACTIVITY_RECOGNITION", "android.permission-group.ACTIVITY_RECOGNITION"), new Pair("android.permission.SEND_SMS", "android.permission-group.SMS"), new Pair("android.permission.RECEIVE_SMS", "android.permission-group.SMS"), new Pair("android.permission.READ_SMS", "android.permission-group.SMS"), new Pair("android.permission.RECEIVE_WAP_PUSH", "android.permission-group.SMS"), new Pair("android.permission.RECEIVE_MMS", "android.permission-group.SMS"), new Pair(PermissionConfig.READ_EXTERNAL_STORAGE, "android.permission-group.STORAGE"), new Pair(PermissionConfig.WRITE_EXTERNAL_STORAGE, "android.permission-group.STORAGE"), new Pair("android.permission.ACCESS_MEDIA_LOCATION", "android.permission-group.STORAGE"));
        f5740b = mapO;
        LinkedHashMap linkedHashMapU = E.U(E.N(new Pair("android.permission.MANAGE_EXTERNAL_STORAGE", "android.permission-group.STORAGE")));
        linkedHashMapU.putAll(mapO);
        Map mapT = E.T(linkedHashMapU);
        c = mapT;
        LinkedHashMap linkedHashMapU2 = E.U(E.O(new Pair("android.permission.BLUETOOTH_SCAN", "android.permission-group.NEARBY_DEVICES"), new Pair("android.permission.BLUETOOTH_ADVERTISE", "android.permission-group.NEARBY_DEVICES"), new Pair("android.permission.BLUETOOTH_CONNECT", "android.permission-group.NEARBY_DEVICES")));
        linkedHashMapU2.putAll(mapT);
        Map mapT2 = E.T(linkedHashMapU2);
        f5741d = mapT2;
        LinkedHashMap linkedHashMapU3 = E.U(E.O(new Pair(PermissionConfig.READ_MEDIA_IMAGES, "android.permission-group.READ_MEDIA_VISUAL"), new Pair(PermissionConfig.READ_MEDIA_VIDEO, "android.permission-group.READ_MEDIA_VISUAL"), new Pair(PermissionConfig.READ_MEDIA_AUDIO, "android.permission-group.READ_MEDIA_AURAL"), new Pair("android.permission.NEARBY_WIFI_DEVICES", "android.permission-group.NEARBY_DEVICES"), new Pair("android.permission.BODY_SENSORS_BACKGROUND", "android.permission-group.SENSORS")));
        linkedHashMapU3.putAll(mapT2);
        f5742e = E.T(linkedHashMapU3);
    }
}

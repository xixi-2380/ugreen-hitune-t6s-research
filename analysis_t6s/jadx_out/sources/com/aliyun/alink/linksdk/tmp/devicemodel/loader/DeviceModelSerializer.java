package com.aliyun.alink.linksdk.tmp.devicemodel.loader;

import D0.c;
import android.text.TextUtils;
import androidx.compose.foundation.text.o;
import com.aliyun.alink.linksdk.tmp.devicemodel.DeviceModel;
import com.aliyun.alink.linksdk.tmp.devicemodel.Event;
import com.aliyun.alink.linksdk.tmp.utils.GsonUtils;
import com.aliyun.alink.linksdk.tmp.utils.LogCat;
import com.baidu.location.LocationClientOption;
import com.google.gson.reflect.TypeToken;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class DeviceModelSerializer {
    protected static final String TAG = "[Tmp]DeviceModelSerializer";
    protected DeviceModelSerializer mChild;
    protected String mId;

    public DeviceModelSerializer(String str) {
        this.mId = str;
    }

    public static void addChildModel(DeviceModel deviceModel, DeviceModel deviceModel2) {
        if (deviceModel == null || deviceModel2 == null) {
            return;
        }
        addList(deviceModel.getProperties(), deviceModel2.getProperties());
        addList(deviceModel.getServices(), deviceModel2.getServices());
        addList(deviceModel.getEvents(), deviceModel2.getEvents());
    }

    public static void addList(List list, List list2) {
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        if (list == null) {
            list = new LinkedList();
        }
        list.addAll(list2);
    }

    public static String expand(String str, String str2) {
        return TextUtils.isEmpty(str) ? str2 : o.o(str, ".", str2);
    }

    public static void expandEvent(String str, DeviceModel deviceModel) {
        if (deviceModel == null) {
            LogCat.d(TAG, "expandEvent model empty");
            return;
        }
        if (deviceModel.getEvents() == null || deviceModel.getEvents().isEmpty()) {
            LogCat.d(TAG, "expandEvent event empty");
            return;
        }
        for (int i3 = 0; i3 < deviceModel.getEvents().size(); i3++) {
            Event event = deviceModel.getEvents().get(i3);
            if (event != null) {
                event.setName(expand(str, event.getIdentifier()));
            }
        }
    }

    public static String froamtUrl(String str, String str2) {
        return c.l(str, "/", str2, ".json");
    }

    /* JADX WARN: Code duplicated, block: B:60:0x008b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x0073 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x0081 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.io.ByteArrayOutputStream] */
    public static String requestDeviceModel(String str, String str2) throws Throwable {
        BufferedInputStream bufferedInputStream;
        ?? r3;
        Throwable th;
        HttpURLConnection httpURLConnection;
        ?? byteArrayOutputStream;
        String string = null;
        try {
            httpURLConnection = (HttpURLConnection) new URL(froamtUrl(str, str2)).openConnection();
            try {
                httpURLConnection.setConnectTimeout(LocationClientOption.MIN_AUTO_NOTIFY_INTERVAL);
                httpURLConnection.setReadTimeout(5000);
                bufferedInputStream = new BufferedInputStream(httpURLConnection.getInputStream());
                try {
                    byte[] bArr = new byte[1024];
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    while (true) {
                        try {
                            try {
                                int i3 = bufferedInputStream.read(bArr, 0, 1024);
                                if (i3 == -1) {
                                    break;
                                }
                                byteArrayOutputStream.write(bArr, 0, i3);
                            } catch (Exception e10) {
                                e = e10;
                                byteArrayOutputStream = byteArrayOutputStream;
                                e.printStackTrace();
                                if (bufferedInputStream != null) {
                                    try {
                                        bufferedInputStream.close();
                                    } catch (Exception e11) {
                                        e11.printStackTrace();
                                    }
                                }
                                if (byteArrayOutputStream != 0) {
                                }
                                httpURLConnection.disconnect();
                                return string;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            r3 = byteArrayOutputStream;
                            if (bufferedInputStream != null) {
                                try {
                                    bufferedInputStream.close();
                                } catch (Exception e12) {
                                    e12.printStackTrace();
                                }
                            }
                            if (r3 != 0) {
                                try {
                                    r3.close();
                                } catch (Exception e13) {
                                    e13.printStackTrace();
                                }
                            }
                            httpURLConnection.disconnect();
                            throw th;
                        }
                    }
                    string = byteArrayOutputStream.toString();
                    try {
                        bufferedInputStream.close();
                    } catch (Exception e14) {
                        e14.printStackTrace();
                    }
                } catch (Exception e15) {
                    e = e15;
                    byteArrayOutputStream = 0;
                } catch (Throwable th3) {
                    r3 = 0;
                    th = th3;
                    if (bufferedInputStream != null) {
                        bufferedInputStream.close();
                    }
                    if (r3 != 0) {
                        r3.close();
                    }
                    httpURLConnection.disconnect();
                    throw th;
                }
            } catch (Exception e16) {
                e = e16;
                bufferedInputStream = null;
                byteArrayOutputStream = bufferedInputStream;
                e.printStackTrace();
                if (bufferedInputStream != null) {
                    bufferedInputStream.close();
                }
                if (byteArrayOutputStream != 0) {
                    byteArrayOutputStream.close();
                }
                httpURLConnection.disconnect();
                return string;
            } catch (Throwable th4) {
                r3 = 0;
                th = th4;
                bufferedInputStream = null;
            }
        } catch (Exception e17) {
            e = e17;
            httpURLConnection = null;
            bufferedInputStream = null;
        } catch (Throwable th5) {
            bufferedInputStream = null;
            r3 = 0;
            th = th5;
            httpURLConnection = null;
        }
        try {
            byteArrayOutputStream.close();
        } catch (Exception e18) {
            e18.printStackTrace();
        }
        httpURLConnection.disconnect();
        return string;
    }

    public void appendSerializer(DeviceModelSerializer deviceModelSerializer) {
        DeviceModelSerializer deviceModelSerializer2 = this.mChild;
        if (deviceModelSerializer2 == null) {
            this.mChild = deviceModelSerializer;
        } else {
            deviceModelSerializer2.appendSerializer(deviceModelSerializer);
        }
    }

    public abstract boolean deserialize(String str, String str2, ILoaderHandler iLoaderHandler);

    public DeviceModel deserializeInner(String str) {
        return (DeviceModel) GsonUtils.fromJson(str, new TypeToken<DeviceModel>() { // from class: com.aliyun.alink.linksdk.tmp.devicemodel.loader.DeviceModelSerializer.1
        }.getType());
    }

    public DeviceModel deserializeSync(String str, String str2) {
        return deserializeInner(str2);
    }

    public DeviceModelSerializer dispatch(String str) {
        if (TextUtils.isEmpty(this.mId)) {
            LogCat.e(TAG, "dispatch empty id error");
        } else if (this.mId.equalsIgnoreCase(str)) {
            return this;
        }
        DeviceModelSerializer deviceModelSerializer = this.mChild;
        if (deviceModelSerializer != null) {
            return deviceModelSerializer.dispatch(str);
        }
        return null;
    }

    public abstract String serialize(String str, DeviceModel deviceModel);

    public String serializeInner(DeviceModel deviceModel) {
        return GsonUtils.toJson(deviceModel);
    }
}

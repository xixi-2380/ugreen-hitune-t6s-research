package com.baidu.location.b;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.baidu.location.BDAbstractLocationListener;
import com.baidu.location.BDLocation;
import com.baidu.location.LocationClient;
import com.startburst.sdk.common.okhttp.OkHttpUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class o {
    private static long j = 12000;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f16309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f16310b;
    private WebView c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private LocationClient f16311d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f16312e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<b> f16313f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f16314g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f16315h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private BDLocation f16316i;
    private f k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f16317l;

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        private String a(BDLocation bDLocation) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("latitude", bDLocation.getLatitude());
                jSONObject.put("longitude", bDLocation.getLongitude());
                jSONObject.put("radius", bDLocation.getRadius());
                jSONObject.put("errorcode", 1);
                if (bDLocation.hasAltitude()) {
                    jSONObject.put("altitude", bDLocation.getAltitude());
                }
                if (bDLocation.hasSpeed()) {
                    jSONObject.put("speed", bDLocation.getSpeed() / 3.6f);
                }
                if (bDLocation.getLocType() == 61) {
                    jSONObject.put("direction", bDLocation.getDirection());
                }
                if (bDLocation.getBuildingName() != null) {
                    jSONObject.put("buildingname", bDLocation.getBuildingName());
                }
                if (bDLocation.getBuildingID() != null) {
                    jSONObject.put("buildingid", bDLocation.getBuildingID());
                }
                if (bDLocation.getFloor() != null) {
                    jSONObject.put("floor", bDLocation.getFloor());
                }
                return jSONObject.toString();
            } catch (Exception unused) {
                return null;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v0, types: [com.baidu.location.b.o$1] */
        /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.String] */
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            String string = 0;
            string = 0;
            switch (message.what) {
                case 1:
                    b bVar = (b) message.obj;
                    if (o.this.f16313f != null) {
                        o.this.f16313f.add(bVar);
                    }
                    if (o.this.f16311d != null) {
                        if (o.this.f16311d.requestLocation() != 0) {
                            long jCurrentTimeMillis = System.currentTimeMillis() - o.this.f16315h;
                            if (o.this.f16316i != null && jCurrentTimeMillis <= OkHttpUtils.DEFAULT_MILLISECONDS) {
                                Message messageObtainMessage = o.this.f16312e.obtainMessage(2);
                                messageObtainMessage.obj = o.this.f16316i;
                                messageObtainMessage.sendToTarget();
                                return;
                            }
                        }
                        if (o.this.f16317l) {
                            o.this.f16312e.removeCallbacks(o.this.k);
                            o.this.f16317l = false;
                        }
                        if (o.this.k == null) {
                            o oVar = o.this;
                            oVar.k = new f();
                        }
                        o.this.f16312e.postDelayed(o.this.k, o.j);
                        o.this.f16317l = true;
                        return;
                    }
                    return;
                case 2:
                    a(a((BDLocation) message.obj));
                    return;
                case 3:
                    if (o.this.f16313f == null) {
                        o.this.f16313f = new ArrayList();
                    } else {
                        o.this.f16313f.clear();
                    }
                    o.this.f16311d.registerLocationListener(o.this.f16309a);
                    return;
                case 4:
                    if (o.this.f16313f != null) {
                        o.this.f16313f.clear();
                        o.this.f16313f = null;
                    }
                    o.this.f16311d.unRegisterLocationListener(o.this.f16309a);
                    o.this.f16315h = 0L;
                    o.this.f16316i = null;
                    if (o.this.k != null && o.this.f16317l) {
                        o.this.f16312e.removeCallbacks(o.this.k);
                    }
                    o.this.f16317l = false;
                    o.this.c.removeJavascriptInterface("BaiduLocAssistant");
                    return;
                case 5:
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("errorcode", 0);
                        string = jSONObject.toString();
                        break;
                    } catch (Exception unused) {
                    }
                    if (string == 0) {
                        return;
                    }
                    break;
                case 6:
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("errorcode", 2);
                        string = jSONObject2.toString();
                        break;
                    } catch (Exception unused2) {
                    }
                    if (string == 0) {
                        return;
                    }
                    break;
                default:
                    return;
            }
            a(string);
        }

        private void a(String str) {
            if (o.this.f16317l) {
                o.this.f16312e.removeCallbacks(o.this.k);
                o.this.f16317l = false;
            }
            if (o.this.f16313f == null || o.this.f16313f.size() <= 0) {
                return;
            }
            Iterator it = o.this.f16313f.iterator();
            while (it.hasNext()) {
                try {
                    b bVar = (b) it.next();
                    if (bVar.b() != null) {
                        o.this.c.loadUrl("javascript:" + bVar.b() + "('" + str + "')");
                    }
                    it.remove();
                } catch (Exception unused) {
                    return;
                }
            }
        }
    }

    public class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f16320b;
        private String c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f16321d;

        public b(String str) {
            this.f16320b = null;
            this.c = null;
            this.f16321d = 0L;
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("action")) {
                    this.f16320b = jSONObject.getString("action");
                }
                if (jSONObject.has("callback")) {
                    this.c = jSONObject.getString("callback");
                }
                if (jSONObject.has("timeout")) {
                    long j = jSONObject.getLong("timeout");
                    if (j >= 1000) {
                        long unused = o.j = j;
                    }
                }
                this.f16321d = System.currentTimeMillis();
            } catch (Exception unused2) {
                this.f16320b = null;
                this.c = null;
            }
        }

        public String a() {
            return this.f16320b;
        }

        public String b() {
            return this.c;
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final o f16322a = new o();
    }

    public class e extends BDAbstractLocationListener {
        public e() {
        }

        @Override // com.baidu.location.BDAbstractLocationListener
        public void onReceiveLocation(BDLocation bDLocation) {
            Message messageObtainMessage;
            String str;
            if (!o.this.f16314g || bDLocation == null) {
                return;
            }
            BDLocation bDLocation2 = new BDLocation(bDLocation);
            int locType = bDLocation2.getLocType();
            String coorType = bDLocation2.getCoorType();
            if (locType == 61 || locType == 161 || locType == 66) {
                if (coorType != null) {
                    if (coorType.equals("gcj02")) {
                        bDLocation2 = LocationClient.getBDLocationInCoorType(bDLocation2, "gcj2wgs");
                    } else {
                        if (coorType.equals("bd09")) {
                            str = BDLocation.BDLOCATION_BD09_TO_GCJ02;
                        } else if (coorType.equals("bd09ll")) {
                            str = BDLocation.BDLOCATION_BD09LL_TO_GCJ02;
                        }
                        bDLocation2 = LocationClient.getBDLocationInCoorType(LocationClient.getBDLocationInCoorType(bDLocation2, str), "gcj2wgs");
                    }
                }
                o.this.f16315h = System.currentTimeMillis();
                o.this.f16316i = new BDLocation(bDLocation2);
                messageObtainMessage = o.this.f16312e.obtainMessage(2);
                messageObtainMessage.obj = bDLocation2;
            } else {
                messageObtainMessage = o.this.f16312e.obtainMessage(5);
            }
            messageObtainMessage.sendToTarget();
        }
    }

    public class f implements Runnable {
        private f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            o.this.f16317l = false;
            o.this.f16312e.obtainMessage(6).sendToTarget();
        }
    }

    private o() {
        this.f16310b = null;
        this.f16311d = null;
        this.f16309a = new e();
        this.f16312e = null;
        this.f16313f = null;
        this.f16314g = false;
        this.f16315h = 0L;
        this.f16316i = null;
        this.k = null;
        this.f16317l = false;
    }

    public void b() {
        if (this.f16314g) {
            this.f16312e.obtainMessage(4).sendToTarget();
            this.f16314g = false;
        }
    }

    public static o a() {
        return c.f16322a;
    }

    public void a(Context context, WebView webView, LocationClient locationClient) {
        if (this.f16314g) {
            return;
        }
        this.f16310b = context;
        this.c = webView;
        this.f16311d = locationClient;
        a aVar = new a(Looper.getMainLooper());
        this.f16312e = aVar;
        aVar.obtainMessage(3).sendToTarget();
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setAllowFileAccess(false);
        settings.setSavePassword(false);
        this.c.removeJavascriptInterface("searchBoxJavaBridge_");
        this.c.removeJavascriptInterface("accessibility");
        this.c.removeJavascriptInterface("accessibilityTraversal");
        a(this.c);
        this.f16314g = true;
    }

    @SuppressLint({"JavascriptInterface", "AddJavascriptInterface"})
    private void a(WebView webView) {
        webView.addJavascriptInterface(new d(), "BaiduLocAssistant");
    }

    public class d {
        private d() {
        }

        @JavascriptInterface
        public void sendMessage(String str) {
            if (str == null || !o.this.f16314g) {
                return;
            }
            b bVar = o.this.new b(str);
            if (bVar.a() == null || !bVar.a().equals("requestLoc") || o.this.f16312e == null) {
                return;
            }
            Message messageObtainMessage = o.this.f16312e.obtainMessage(1);
            messageObtainMessage.obj = bVar;
            messageObtainMessage.sendToTarget();
        }

        @JavascriptInterface
        public void showLog(String str) {
        }
    }
}

package Ee;

import android.text.TextUtils;
import com.jieli.jl_bt_ota.constant.BluetoothConstant;
import com.startburst.sdk.api.IVoiceChatCallback;
import com.startburst.sdk.req.WsAsrReq;
import com.startburst.sdk.resp.AsrRes;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class f extends WebSocketListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f1458b;
    public final /* synthetic */ Object c;

    public /* synthetic */ f(Object obj, String str, int i3) {
        this.f1457a = i3;
        this.c = obj;
        this.f1458b = str;
    }

    @Override // okhttp3.WebSocketListener
    public final void onClosed(WebSocket webSocket, int i3, String str) {
        switch (this.f1457a) {
            case 0:
                com.ugreen.unisdk.h6magic.custom.ota.a.c("Connection closed: ", str, "AsrWsRequest");
                a aVar = (a) this.c;
                aVar.k = false;
                aVar.f1432e = -1;
                if (aVar.f1439n) {
                    if (aVar.f1438m) {
                        p070f1.b bVar = aVar.f1430b;
                        if (bVar != null) {
                            bVar.onClose();
                        }
                        aVar.f1439n = false;
                        p070f1.b bVar2 = aVar.f1430b;
                        if (bVar2 != null) {
                            bVar2.c();
                        }
                    } else {
                        aVar.f1431d.removeMessages(102);
                        aVar.f1431d.sendEmptyMessageDelayed(102, 3000L);
                    }
                }
                aVar.f1431d.removeMessages(103);
                break;
            case 1:
                com.ugreen.unisdk.h6magic.custom.ota.a.c("Connection closed: ", str, "AsrWsRequestLeft");
                h hVar = (h) this.c;
                hVar.k = false;
                hVar.f1464e = -1;
                if (hVar.f1471n) {
                    if (hVar.f1470m) {
                        hVar.f1471n = false;
                    } else {
                        hVar.f1463d.removeMessages(102);
                        hVar.f1463d.sendEmptyMessageDelayed(102, 3000L);
                    }
                }
                hVar.f1463d.removeMessages(103);
                break;
            case 2:
                p169n2.a.b("VoiceChatWs", "Connection closed: " + i3 + ", reason--" + str);
                n nVar = (n) this.c;
                nVar.f1517f = false;
                nVar.f1527r = false;
                nVar.f1516e = null;
                nVar.x = "";
                if (i3 != 1003) {
                    nVar.f1519h = "";
                }
                nVar.c.removeMessages(103);
                if (i3 == 1001) {
                    nVar.e(nVar.f1513a);
                } else {
                    Ba.b bVar3 = nVar.c;
                    if (bVar3 != null) {
                        bVar3.removeMessages(102);
                        nVar.c.sendEmptyMessageDelayed(102, 1000L);
                    }
                }
                break;
            default:
                com.ugreen.unisdk.h6magic.custom.ota.a.c("Connection closed: ", str, "AsrWsRequestRight");
                i iVar = (i) this.c;
                iVar.k = false;
                iVar.f1478e = -1;
                if (iVar.f1485n) {
                    if (iVar.f1484m) {
                        p013b.c cVar = iVar.f1476b;
                        if (cVar != null) {
                            cVar.onClose();
                        }
                        iVar.f1485n = false;
                    } else {
                        iVar.f1477d.removeMessages(102);
                        iVar.f1477d.sendEmptyMessageDelayed(102, 3000L);
                    }
                }
                iVar.f1477d.removeMessages(103);
                break;
        }
    }

    @Override // okhttp3.WebSocketListener
    public final void onClosing(WebSocket webSocket, int i3, String str) {
        switch (this.f1457a) {
            case 0:
                p169n2.a.b("AsrWsRequest", "onClosing..");
                a aVar = (a) this.c;
                aVar.k = false;
                aVar.f1431d.removeMessages(103);
                break;
            case 1:
                p169n2.a.b("AsrWsRequestLeft", "onClosing..");
                h hVar = (h) this.c;
                hVar.k = false;
                hVar.f1463d.removeMessages(103);
                break;
            case 2:
                p169n2.a.b("VoiceChatWs", "onClosing.." + i3 + ", reason = " + str);
                n nVar = (n) this.c;
                nVar.f1517f = false;
                nVar.c.removeMessages(103);
                break;
            default:
                p169n2.a.b("AsrWsRequestRight", "onClosing..");
                i iVar = (i) this.c;
                iVar.k = false;
                iVar.f1477d.removeMessages(103);
                break;
        }
    }

    @Override // okhttp3.WebSocketListener
    public final void onFailure(WebSocket webSocket, Throwable th, Response response) {
        switch (this.f1457a) {
            case 0:
                a aVar = (a) this.c;
                p169n2.a.b("AsrWsRequest", th != null ? "Error connecting to the server: " + th.toString() : "Error connecting to the server: t = null");
                aVar.k = false;
                if (th != null && !TextUtils.isEmpty(th.getMessage()) && th.getMessage().contains("401")) {
                    J.c.d(aVar.f1441p);
                }
                aVar.f1431d.removeMessages(103);
                if (aVar.f1439n) {
                    if (!aVar.f1438m) {
                        p169n2.a.b("AsrWsRequest", "errorCode: " + aVar.f1432e);
                        if (!TextUtils.isEmpty(th.toString()) && th.toString().contains("sent ping but didn't receive pong")) {
                            p070f1.b bVar = aVar.f1430b;
                            if (bVar != null) {
                                bVar.onError(30004, "sent ping but didn't receive pong");
                            }
                            aVar.f1432e = 30004;
                        } else {
                            if (ve.a.l(aVar.f1429a)) {
                                aVar.f1431d.removeMessages(102);
                            } else {
                                p070f1.b bVar2 = aVar.f1430b;
                                if (bVar2 != null && aVar.f1432e != 30005) {
                                    bVar2.onError(30005, "network is unAvailable");
                                }
                                aVar.f1432e = 30005;
                                aVar.f1431d.removeMessages(102);
                            }
                            aVar.f1431d.sendEmptyMessageDelayed(102, 3000L);
                        }
                    } else {
                        p070f1.b bVar3 = aVar.f1430b;
                        if (bVar3 != null) {
                            bVar3.onClose();
                        }
                        aVar.f1439n = false;
                        p070f1.b bVar4 = aVar.f1430b;
                        if (bVar4 != null) {
                            bVar4.c();
                        }
                    }
                }
                break;
            case 1:
                h hVar = (h) this.c;
                if (th != null) {
                    p169n2.a.b("AsrWsRequestLeft", "Error connecting to the server: " + th);
                    if (!TextUtils.isEmpty(th.getMessage()) && th.getMessage().contains("401")) {
                        J.c.d(hVar.f1473p);
                    }
                } else {
                    p169n2.a.b("AsrWsRequestLeft", "Error connecting to the server: t = null");
                }
                hVar.f1463d.removeMessages(103);
                hVar.k = false;
                if (hVar.f1471n) {
                    if (!hVar.f1470m) {
                        p169n2.a.b("AsrWsRequestLeft", "errorCode: " + hVar.f1464e);
                        if (!TextUtils.isEmpty(th.toString()) && th.toString().contains("sent ping but didn't receive pong")) {
                            p013b.b bVar5 = hVar.f1462b;
                            if (bVar5 != null) {
                                bVar5.onError(30004, "sent ping but didn't receive pong");
                            }
                            hVar.f1464e = 30004;
                        } else {
                            if (ve.a.l(hVar.f1461a)) {
                                hVar.f1463d.removeMessages(102);
                            } else {
                                p013b.b bVar6 = hVar.f1462b;
                                if (bVar6 != null && hVar.f1464e != 30005) {
                                    bVar6.onError(30005, "network is unAvailable");
                                }
                                hVar.f1464e = 30005;
                                hVar.f1463d.removeMessages(102);
                            }
                            hVar.f1463d.sendEmptyMessageDelayed(102, 3000L);
                        }
                    } else {
                        hVar.f1471n = false;
                    }
                }
                break;
            case 2:
                n nVar = (n) this.c;
                p169n2.a.b("VoiceChatWs", "Error connecting to the server: " + th);
                if (!TextUtils.isEmpty(th.getMessage()) && th.getMessage().contains("401")) {
                    J.c.d(nVar.w);
                }
                nVar.f1517f = false;
                nVar.f1527r = false;
                nVar.c.removeMessages(103);
                nVar.f1516e = null;
                if (!nVar.f1528s) {
                    IVoiceChatCallback iVoiceChatCallback = nVar.f1532y;
                    if (iVoiceChatCallback != null) {
                        iVoiceChatCallback.onError(-1001, th.toString());
                    }
                } else {
                    nVar.f1528s = false;
                    n.d(nVar, nVar.f1519h);
                }
                break;
            default:
                i iVar = (i) this.c;
                if (th != null) {
                    p169n2.a.b("AsrWsRequestRight", "Error connecting to the server: " + th);
                    if (!TextUtils.isEmpty(th.getMessage()) && th.getMessage().contains("401")) {
                        J.c.d(iVar.f1487p);
                    }
                } else {
                    p169n2.a.b("AsrWsRequestRight", "Error connecting to the server: t = null");
                }
                iVar.f1477d.removeMessages(103);
                iVar.k = false;
                if (iVar.f1485n) {
                    if (!iVar.f1484m) {
                        p169n2.a.b("AsrWsRequestRight", "errorCode: " + iVar.f1478e);
                        if (!TextUtils.isEmpty(th.toString()) && th.toString().contains("sent ping but didn't receive pong")) {
                            p013b.c cVar = iVar.f1476b;
                            if (cVar != null) {
                                cVar.onError(30004, "sent ping but didn't receive pong");
                            }
                            iVar.f1478e = 30004;
                        } else {
                            if (ve.a.l(iVar.f1475a)) {
                                iVar.f1477d.removeMessages(102);
                            } else {
                                p013b.c cVar2 = iVar.f1476b;
                                if (cVar2 != null && iVar.f1478e != 30005) {
                                    cVar2.onError(30005, "network is unAvailable");
                                }
                                iVar.f1478e = 30005;
                                iVar.f1477d.removeMessages(102);
                            }
                            iVar.f1477d.sendEmptyMessageDelayed(102, 3000L);
                        }
                    } else {
                        p013b.c cVar3 = iVar.f1476b;
                        if (cVar3 != null) {
                            cVar3.onClose();
                        }
                        iVar.f1485n = false;
                    }
                }
                break;
        }
    }

    @Override // okhttp3.WebSocketListener
    public final void onMessage(WebSocket webSocket, String str) {
        switch (this.f1457a) {
            case 0:
                StringBuilder sb2 = new StringBuilder("Received message: ");
                a aVar = (a) this.c;
                sb2.append(aVar.f1433f);
                sb2.append("  ");
                sb2.append(str);
                p169n2.a.b("AsrWsRequest", sb2.toString());
                aVar.f1431d.removeMessages(101);
                if (aVar.f1438m) {
                    aVar.f1431d.sendEmptyMessageDelayed(101, 5000L);
                }
                AsrRes asrRes = (AsrRes) Tb.b.b(AsrRes.class, str);
                if (asrRes != null) {
                    if (asrRes.getCode().intValue() == 1099) {
                        if (!aVar.f1433f) {
                            aVar.f1433f = true;
                        }
                    }
                    p070f1.b bVar = aVar.f1430b;
                    if (bVar != null) {
                        bVar.onAsrResult(str);
                    }
                    break;
                }
                break;
            case 1:
                StringBuilder sb3 = new StringBuilder("Received message: ");
                h hVar = (h) this.c;
                sb3.append(hVar.f1465f);
                sb3.append("  ");
                sb3.append(str);
                p169n2.a.b("AsrWsRequestLeft", sb3.toString());
                hVar.f1463d.removeMessages(101);
                if (hVar.f1470m) {
                    hVar.f1463d.sendEmptyMessageDelayed(101, 5000L);
                }
                AsrRes asrRes2 = (AsrRes) Tb.b.b(AsrRes.class, str);
                if (asrRes2 != null) {
                    if (asrRes2.getCode().intValue() == 1099) {
                        if (!hVar.f1465f) {
                            hVar.f1465f = true;
                        }
                    }
                    p013b.b bVar2 = hVar.f1462b;
                    if (bVar2 != null) {
                        bVar2.onAsrResult(str);
                    }
                    break;
                }
                break;
            case 2:
                com.ugreen.unisdk.h6magic.custom.ota.a.c("Received message: ", str, "VoiceChatWs");
                ((n) this.c).c.post(new Ba.m(1, this, str));
                break;
            default:
                StringBuilder sb4 = new StringBuilder("Received message: ");
                i iVar = (i) this.c;
                sb4.append(iVar.f1479f);
                sb4.append("  ");
                sb4.append(str);
                p169n2.a.b("AsrWsRequestRight", sb4.toString());
                iVar.f1477d.removeMessages(101);
                if (iVar.f1484m) {
                    iVar.f1477d.sendEmptyMessageDelayed(101, 5000L);
                }
                AsrRes asrRes3 = (AsrRes) Tb.b.b(AsrRes.class, str);
                if (asrRes3 != null) {
                    if (asrRes3.getCode().intValue() == 1099) {
                        if (!iVar.f1479f) {
                            iVar.f1479f = true;
                        }
                    }
                    p013b.c cVar = iVar.f1476b;
                    if (cVar != null) {
                        cVar.onAsrResult(str);
                    }
                    break;
                }
                break;
        }
    }

    @Override // okhttp3.WebSocketListener
    public final void onOpen(WebSocket webSocket, Response response) {
        switch (this.f1457a) {
            case 0:
                StringBuilder sb2 = new StringBuilder("Connected to the server ");
                String str = this.f1458b;
                p078fc.b.g(str, "AsrWsRequest", sb2);
                a aVar = (a) this.c;
                aVar.k = true;
                aVar.f1431d.removeMessages(102);
                if (!TextUtils.isEmpty(str)) {
                    aVar.b(str);
                }
                if (aVar.k) {
                    WsAsrReq wsAsrReq = new WsAsrReq();
                    wsAsrReq.setType("heartbeat");
                    String json = aVar.j.toJson(wsAsrReq);
                    p169n2.a.b("AsrWsRequest", "hearbeat--" + json);
                    aVar.b(json);
                } else {
                    p169n2.a.b("AsrWsRequest", "is not open");
                }
                aVar.f1431d.removeMessages(103);
                aVar.f1431d.sendEmptyMessageDelayed(103, BluetoothConstant.RECEIVE_OTA_CMD_TIMEOUT);
                return;
            case 1:
                StringBuilder sb3 = new StringBuilder("Connected to the server ");
                String str2 = this.f1458b;
                p078fc.b.g(str2, "AsrWsRequestLeft", sb3);
                h hVar = (h) this.c;
                hVar.k = true;
                hVar.f1463d.removeMessages(102);
                if (!TextUtils.isEmpty(str2)) {
                    hVar.a(str2);
                }
                hVar.f1463d.removeMessages(103);
                hVar.f1463d.sendEmptyMessageDelayed(103, BluetoothConstant.RECEIVE_OTA_CMD_TIMEOUT);
                return;
            case 2:
                p169n2.a.b("VoiceChatWs", "Connected to the server ");
                n nVar = (n) this.c;
                nVar.f1517f = true;
                Ba.b bVar = nVar.c;
                if (bVar != null) {
                    bVar.removeMessages(102);
                }
                p078fc.b.g(this.f1458b, "VoiceChatWs", new StringBuilder("onOpen--"));
                if (!TextUtils.isEmpty(this.f1458b)) {
                    ((n) this.c).f(this.f1458b);
                }
                IVoiceChatCallback iVoiceChatCallback = ((n) this.c).f1532y;
                if (iVoiceChatCallback != null) {
                    iVoiceChatCallback.onOpen();
                }
                ((n) this.c).c.removeMessages(103);
                ((n) this.c).c.sendEmptyMessageDelayed(103, 20000L);
                if (com.bumptech.glide.c.f19261b) {
                    if (m.f1497q == null) {
                        m.f1497q = new m();
                    }
                    m mVar = m.f1497q;
                    mVar.f1498a = ((n) this.c).f1513a;
                    if (mVar.f1499b == null) {
                        Ba.c cVar = new Ba.c(mVar, 4);
                        mVar.f1499b = cVar;
                        cVar.start();
                    }
                    if (!mVar.f1503g && mVar.f1498a != null) {
                        p169n2.a.b("VoiceCloneWs", "connectWs");
                        J.c.c(mVar.f1498a, new Ac.e(mVar, 4));
                    }
                    if (Me.a.f3483f == null) {
                        synchronized (Me.a.class) {
                            try {
                                if (Me.a.f3483f == null) {
                                    Me.a.f3483f = new Me.a();
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                            break;
                        }
                    }
                    Me.a.f3483f.f3487e = new org.bouncycastle.jcajce.util.a(mVar, 4);
                    mVar.f1504h = new Me.b();
                    return;
                }
                return;
            default:
                StringBuilder sb4 = new StringBuilder("Connected to the server ");
                String str3 = this.f1458b;
                p078fc.b.g(str3, "AsrWsRequestRight", sb4);
                i iVar = (i) this.c;
                iVar.k = true;
                iVar.f1477d.removeMessages(102);
                if (!TextUtils.isEmpty(str3)) {
                    iVar.a(str3);
                }
                iVar.f1477d.removeMessages(103);
                iVar.f1477d.sendEmptyMessageDelayed(103, BluetoothConstant.RECEIVE_OTA_CMD_TIMEOUT);
                return;
        }
    }

    @Override // okhttp3.WebSocketListener
    public void onMessage(WebSocket webSocket, ByteString byteString) {
        int iIntValue;
        switch (this.f1457a) {
            case 2:
                byte[] byteArray = byteString.toByteArray();
                n nVar = (n) this.c;
                if (nVar.f1529t || byteArray == null || nVar.f1532y == null) {
                    return;
                }
                byte[] bArr = new byte[4];
                byte[] bArr2 = new byte[4];
                int length = byteArray.length - 16;
                byte[] bArr3 = new byte[length];
                p169n2.a.b("VoiceChatWs", "Received message: audio--dialogIdB--" + p078fc.b.f(bArr) + "-indexB-" + p078fc.b.f(bArr2) + "--" + byteArray.length + "--" + length);
                System.arraycopy(byteArray, 0, bArr, 0, 4);
                System.arraycopy(byteArray, 4, bArr2, 0, 4);
                System.arraycopy(byteArray, 8, new byte[8], 0, 8);
                System.arraycopy(byteArray, 16, bArr3, 0, length);
                int iV = p078fc.b.v(bArr);
                int iV2 = p078fc.b.v(bArr2);
                StringBuilder sbP = D0.c.p(iV, "Received message: audio--diaId--", "--");
                sbP.append(((n) this.c).k);
                sbP.append(", sampleRate = ");
                sbP.append(((n) this.c).f1526q.get(Integer.valueOf(iV)));
                p169n2.a.b("VoiceChatWs", sbP.toString());
                if (iV == ((n) this.c).k) {
                    synchronized (this) {
                        try {
                            Integer num = ((n) this.c).f1526q.get(Integer.valueOf(iV));
                            iIntValue = num != null ? num.intValue() : 16000;
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    ((n) this.c).f1532y.OnSpeech(iV2, iV, iIntValue, bArr3);
                    return;
                }
                return;
            default:
                super.onMessage(webSocket, byteString);
                return;
        }
    }
}

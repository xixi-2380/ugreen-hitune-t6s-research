package Ba;

import Ee.n;
import android.media.AudioTrack;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebView;
import androidx.compose.foundation.text.o;
import com.aliyun.alink.linksdk.alcs.coap.option.OptionNumberRegistry;
import com.doubaosdk.doubaoagentsdk.callback.BtMsgCallback;
import com.doubaosdk.doubaoagentsdk.callback.OnBtInitStateListener;
import com.google.gson.Gson;
import com.jieli.bluetooth_connect.constant.GattError;
import com.jieli.jl_bt_ota.constant.BluetoothConstant;
import com.jieli.lib.gif.GifError;
import com.startburst.sdk.api.IVoiceChatCallback;
import com.startburst.sdk.common.okhttp.OkHttpUtils;
import com.startburst.sdk.req.VcRequest;
import com.startburst.sdk.req.WsAsrReq;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import okhttp3.WebSocket;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f376b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(Object obj, Looper looper, int i3) {
        super(looper);
        this.f375a = i3;
        this.f376b = obj;
    }

    private final void a(Message message) {
        p094h1.a aVar = (p094h1.a) ((c) this.f376b).f378b;
        super.handleMessage(message);
        switch (message.what) {
            case 101:
                byte[] bArr = (byte[]) message.obj;
                p169n2.a.b("BleMsgManager", "MSG_SEND---" + p078fc.b.f(bArr));
                BtMsgCallback btMsgCallback = aVar.f30746n;
                if (btMsgCallback != null) {
                    btMsgCallback.toSend(bArr);
                    return;
                }
                return;
            case 102:
                if (aVar.f30736a.size() > 0) {
                    Message message2 = new Message();
                    message2.what = 101;
                    message2.obj = aVar.f30736a.get(0);
                    aVar.f30744l.sendMessage(message2);
                    aVar.f30736a.remove(0);
                }
                p169n2.a.b("BleMsgManager", "MSG_CHECKSENDMSG---" + aVar.f30736a.size());
                if (aVar.f30736a.size() <= 0) {
                    aVar.f30744l.removeMessages(102);
                    return;
                } else {
                    aVar.f30744l.removeMessages(102);
                    aVar.f30744l.sendEmptyMessage(102);
                    return;
                }
            case 103:
            case 104:
            default:
                return;
            case GifError.ERR_NO_IMAG_DSCR /* 105 */:
                aVar.f30744l.removeMessages(GifError.ERR_D_NO_COLOR_MAP);
                aVar.f30744l.sendEmptyMessageDelayed(GifError.ERR_D_NO_COLOR_MAP, 5000L);
                p169n2.a.c("BleMsgManager", "msgInterval---" + aVar.f30747o + "--size--" + aVar.f30738d.size());
                if (aVar.f30738d.size() > 0) {
                    int i3 = -1;
                    while (i3 < aVar.f30738d.size() - 1) {
                        i3++;
                        BtMsgCallback btMsgCallback2 = aVar.f30746n;
                        if (btMsgCallback2 != null) {
                            btMsgCallback2.toSend((byte[]) aVar.f30738d.get(i3));
                        }
                        if (i3 < aVar.f30738d.size()) {
                            try {
                                Thread.sleep(aVar.f30747o);
                            } catch (InterruptedException e10) {
                                throw new RuntimeException(e10);
                            }
                        }
                    }
                    aVar.f30743i = false;
                    aVar.f30738d.clear();
                    p169n2.a.b("BleMsgManager", "msgSendSize---" + (i3 + 1));
                    return;
                }
                return;
            case GifError.ERR_D_NO_COLOR_MAP /* 106 */:
                p169n2.a.b("BleMsgManager", "MSG_SENDSPLIT_TIMEOUT");
                return;
            case GifError.ERR_WRONG_RECORD /* 107 */:
                p169n2.a.b("BleMsgManager", "---MSG_SENDINIT---");
                int i10 = aVar.c + 1;
                aVar.c = i10;
                if (i10 < 10) {
                    aVar.h(79, p078fc.b.r("0000"));
                    aVar.f30744l.removeMessages(GifError.ERR_WRONG_RECORD);
                    aVar.f30744l.sendEmptyMessageDelayed(GifError.ERR_WRONG_RECORD, 1000L);
                    return;
                } else {
                    OnBtInitStateListener onBtInitStateListener = aVar.f30737b;
                    if (onBtInitStateListener != null) {
                        onBtInitStateListener.onFail();
                    }
                    p169n2.a.b("BleMsgManager", "---init fail---");
                    aVar.f30744l.removeMessages(GifError.ERR_WRONG_RECORD);
                    aVar.c = 0;
                    return;
                }
            case GifError.ERR_D_DATA_TOO_BIG /* 108 */:
                if (aVar.f30743i) {
                    return;
                }
                int i11 = message.arg1;
                p144l1.c cVar = (p144l1.c) message.obj;
                ArrayList arrayList = cVar.c;
                if (!aVar.f30742h.containsKey(Integer.valueOf(i11))) {
                    F0.a.c(i11, "resendMsg----没有找到该msgId的数据记录-", "BleMsgManager");
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = (ArrayList) aVar.f30742h.get(Integer.valueOf(i11));
                p169n2.a.b("BleMsgManager", "resendMsg---resendMsgList---");
                for (int i12 = 0; i12 < arrayList.size(); i12++) {
                    char[] charArray = ((String) arrayList.get(i12)).toCharArray();
                    for (int i13 = 0; i13 < charArray.length; i13++) {
                        if (Integer.parseInt(charArray[i13] + "") == 0) {
                            int i14 = (i12 * 8) + i13;
                            if (arrayList3 != null && i14 < arrayList3.size()) {
                                Log.d("BleMsgManager", "resendMsg---index---" + i14);
                                arrayList2.add((byte[]) arrayList3.get(i14));
                            }
                        }
                    }
                }
                Log.d("BleMsgManager", "resendMsg---resendMsgList---" + arrayList3.size());
                if (arrayList2.size() > 0) {
                    aVar.f30743i = true;
                    aVar.f30738d.addAll(arrayList2);
                    aVar.f30744l.removeMessages(GifError.ERR_NO_IMAG_DSCR);
                } else {
                    p058e3.a.c(new StringBuilder("resendMsg---无需重发--"), aVar.f30739e, "BleMsgManager");
                    p169n2.a.c("BleMsgManager", "sendAckrsp--");
                    StringBuffer stringBuffer = new StringBuffer("11");
                    stringBuffer.append(cVar.f35459b);
                    aVar.e(255, i11, p078fc.b.i(p078fc.b.q(cVar.f35460d, 1), new byte[]{p078fc.b.d(stringBuffer.substring(8, 16)), p078fc.b.d(stringBuffer.substring(0, 8))}));
                    try {
                        Thread.sleep(3L);
                        int i15 = aVar.f30739e + 1;
                        aVar.f30739e = i15;
                        if (!aVar.f30740f.containsKey(Integer.valueOf(i15))) {
                            a.g().getClass();
                            aVar.f30742h.remove(Integer.valueOf(i11));
                            return;
                        }
                        Log.d("BleMsgManager", "resendMsg---无需重发--111");
                        aVar.f30738d.addAll((Collection) aVar.f30740f.get(Integer.valueOf(aVar.f30739e)));
                        aVar.f30742h.put((Integer) aVar.f30741g.get(Integer.valueOf(aVar.f30739e)), (ArrayList) aVar.f30740f.get(Integer.valueOf(aVar.f30739e)));
                        if (aVar.f30738d.size() == 0 || p094h1.f.a().g()) {
                            return;
                        }
                        aVar.f30743i = true;
                        aVar.f30744l.removeMessages(GifError.ERR_NO_IMAG_DSCR);
                    } catch (InterruptedException e11) {
                        throw new RuntimeException(e11);
                    }
                }
                aVar.f30744l.sendEmptyMessage(GifError.ERR_NO_IMAG_DSCR);
                return;
            case GifError.ERR_D_NOT_ENOUGH_MEM /* 109 */:
                p169n2.a.b("BleMsgManager", "---INIT_TIMEOUT---");
                OnBtInitStateListener onBtInitStateListener2 = aVar.f30737b;
                if (onBtInitStateListener2 != null) {
                    onBtInitStateListener2.onFail();
                    return;
                }
                return;
        }
    }

    private final void b(Message message) {
        long j;
        p094h1.f fVar = (p094h1.f) ((c) this.f376b).f378b;
        super.handleMessage(message);
        int i3 = message.what;
        if (i3 == 103) {
            String str = p094h1.f.f30763s;
            p169n2.a.b("FileManage", "MSG_CHECK_SENDFILEMSG---" + fVar.f30770g.size());
            fVar.k.removeMessages(GifError.ERR_D_DATA_TOO_BIG);
            if (fVar.f30770g.size() > 0) {
                fVar.f30771h = true;
                long j2 = fVar.f30773l;
                int i10 = -1;
                long j3 = 0;
                while (i10 < fVar.f30770g.size() - 1) {
                    i10++;
                    if (fVar.f30775n != null) {
                        if (i10 == fVar.f30770g.size() - 1) {
                            p169n2.a.b("FileManage", "MSG_CHECK_SENDFILEMSG---1---last");
                        }
                        fVar.f30775n.toSend((byte[]) fVar.f30770g.get(i10));
                        if (i10 == fVar.f30770g.size() - 1) {
                            p169n2.a.b("FileManage", "MSG_CHECK_SENDFILEMSG---2---last");
                        }
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (j3 == 0) {
                        j3 = jCurrentTimeMillis + j2;
                        j = j2;
                    } else {
                        j = j3 - jCurrentTimeMillis;
                        if (j < 0) {
                            j = 0;
                        }
                        j3 += j2;
                    }
                    try {
                        p169n2.a.b("FileManage", "sleep_time---" + j);
                        Thread.sleep(j);
                    } catch (InterruptedException e10) {
                        throw new RuntimeException(e10);
                    }
                }
                p169n2.a.b("FileManage", "MSG_CHECK_SENDFILEMSG---over---" + (i10 + 1));
            }
            fVar.k.sendEmptyMessageDelayed(GifError.ERR_D_DATA_TOO_BIG, 8000L);
            fVar.f30770g.clear();
            fVar.f30771h = false;
            return;
        }
        int i11 = 5;
        if (i3 == 104) {
            String str2 = p094h1.f.f30763s;
            StringBuilder sb2 = new StringBuilder("MSG_SEND_FILEMAPMSG---");
            sb2.append(fVar.f30769f.size());
            sb2.append("---file_send_page---");
            p058e3.a.c(sb2, fVar.f30772i, "FileManage");
            if (!fVar.f30769f.containsKey(Integer.valueOf(fVar.f30772i))) {
                if (fVar.f30771h) {
                    return;
                }
                p058e3.a.c(new StringBuilder("准备进入下一块数据发送---"), fVar.f30777p, "FileManage");
                if (fVar.f30767d.f35465f.length <= fVar.f30777p) {
                    fVar.i(0);
                    return;
                }
                fVar.f30772i = 0;
                fVar.f30769f.clear();
                byte[] bArr = fVar.f30767d.f35465f;
                Log.d("FileManage", "sendFileData----content--" + bArr.length);
                int iMin = Math.min((p094h1.a.a().k() + (-3)) * 88, p094h1.c.a().c.f35456m) + (-2);
                byte[] bArr2 = new byte[iMin];
                int i12 = fVar.f30777p;
                if (iMin + i12 > bArr.length) {
                    bArr2 = new byte[bArr.length - i12];
                }
                if (fVar.j <= bArr2.length) {
                    fVar.h();
                    fVar.k.removeMessages(104);
                    fVar.k.sendEmptyMessage(104);
                    return;
                } else {
                    p169n2.a.b("FileManage", "sendFileData----不需要分包发送");
                    System.arraycopy(bArr, fVar.f30777p, bArr2, 0, bArr2.length);
                    fVar.e(p078fc.b.i(new byte[]{2}, p078fc.b.i(new byte[]{66, 2}, bArr2)));
                    new Thread(new M5.e(this, fVar.f30777p + bArr2.length, i11)).start();
                    return;
                }
            }
            fVar.f30770g.addAll((Collection) fVar.f30769f.get(Integer.valueOf(fVar.f30772i)));
            if (fVar.f30770g.size() <= 0) {
                return;
            }
            fVar.f30771h = true;
            fVar.k.removeMessages(103);
        } else {
            if (i3 == 108) {
                String str3 = p094h1.f.f30763s;
                p169n2.a.b("FileManage", "---MSG_CHECK_FILE_TIMEOUT fileFinish---");
                p094h1.f.a().f(-2);
                return;
            }
            if (i3 != 109) {
                return;
            }
            fVar.k.removeMessages(GifError.ERR_D_DATA_TOO_BIG);
            if (fVar.f30766b != 4 || fVar.f30771h) {
                return;
            }
            int i13 = message.arg1;
            if (fVar.f30776o.containsKey(Integer.valueOf(i13))) {
                return;
            }
            fVar.f30766b = 5;
            p144l1.c cVar = (p144l1.c) message.obj;
            ArrayList arrayList = cVar.c;
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = (ArrayList) fVar.f30769f.get(Integer.valueOf(fVar.f30772i));
            for (int i14 = 0; i14 < arrayList.size(); i14++) {
                String str4 = (String) arrayList.get(i14);
                p169n2.a.b("FileManage", "resendFile---flagStr---" + str4 + "--i--" + i14);
                char[] charArray = str4.toCharArray();
                for (int i15 = 0; i15 < charArray.length; i15++) {
                    if (Integer.parseInt(charArray[i15] + "") == 0) {
                        int i16 = (i14 * 8) + i15;
                        if (arrayList3 != null && i16 < arrayList3.size()) {
                            arrayList2.add((byte[]) arrayList3.get(i16));
                        }
                    }
                }
            }
            if (arrayList2.size() <= 0) {
                p058e3.a.c(D0.c.p(i13, "resendFile---无需重发---msgId--", "--nowid--"), fVar.f30778q, "FileManage");
                StringBuffer stringBuffer = new StringBuffer("11");
                stringBuffer.append(cVar.f35459b);
                p094h1.a.a().e(255, i13, p078fc.b.i(p078fc.b.q(cVar.f35460d, 1), new byte[]{p078fc.b.d(stringBuffer.substring(8, 16)), p078fc.b.d(stringBuffer.substring(0, 8))}));
                fVar.f30766b = 4;
                if (i13 == fVar.f30778q) {
                    fVar.f30769f.remove(Integer.valueOf(fVar.f30772i));
                    fVar.k.removeMessages(110);
                    fVar.k.sendEmptyMessageDelayed(110, 3000L);
                }
                fVar.k.removeMessages(GifError.ERR_D_DATA_TOO_BIG);
                fVar.k.sendEmptyMessageDelayed(GifError.ERR_D_DATA_TOO_BIG, OkHttpUtils.DEFAULT_MILLISECONDS);
                return;
            }
            p169n2.a.b("FileManage", "resendFile---size---" + arrayList2.size());
            fVar.f30771h = true;
            fVar.f30766b = 4;
            fVar.f30770g.addAll(arrayList2);
            fVar.k.removeMessages(103);
        }
        fVar.k.sendEmptyMessage(103);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.os.Handler
    public final void handleMessage(Message msg) {
        p139ka.a aVar;
        int i3 = 2;
        i iVar = null;
        char c = 1;
        char c10 = 1;
        int i10 = 0;
        switch (this.f375a) {
            case 0:
                e eVar = (e) ((c) this.f376b).f378b;
                super.handleMessage(msg);
                try {
                    iVar = (i) msg.obj;
                } catch (Exception unused) {
                }
                int i11 = msg.what;
                if (i11 != 64) {
                    if (i11 != 65) {
                        if (i11 == 1006) {
                            p169n2.a.b("HttpClientManage", "-----MSG_HTTP_DOWNLOAD_TIMEOUT---------");
                            p094h1.f.a().i(1);
                            return;
                        }
                        switch (i11) {
                            case 0:
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                                if (iVar == null) {
                                    return;
                                }
                                b bVar = (b) eVar.f384e;
                                String str = k.f398a;
                                new Thread(new m(i10, bVar, iVar)).start();
                                return;
                            default:
                                switch (i11) {
                                    case 128:
                                    case 129:
                                    case 130:
                                    case 131:
                                    case OptionNumberRegistry.RESERVED_2 /* 132 */:
                                    case GattError.GATT_ERROR /* 133 */:
                                    case 134:
                                        if (iVar == null || ((WebView) eVar.f388i) == null) {
                                            return;
                                        }
                                        eVar.f387h = iVar.f396f;
                                        eVar.f386g = iVar;
                                        new d(eVar, c10 == true ? 1 : 0).execute(new Void[0]);
                                        return;
                                    default:
                                        switch (i11) {
                                            case 1001:
                                                int i12 = msg.arg1;
                                                int i13 = msg.arg2;
                                                String str2 = (String) msg.obj;
                                                StringBuffer stringBuffer = new StringBuffer();
                                                stringBuffer.append(p078fc.b.f(p078fc.b.q(i13, 1)));
                                                stringBuffer.append(str2);
                                                p094h1.a.a().e(67, i12, p078fc.b.r(stringBuffer.toString()));
                                                return;
                                            case 1002:
                                            case 1004:
                                                ((b) eVar.f384e).removeMessages(1006);
                                                if (msg.arg2 == 3001) {
                                                    p094h1.f.a().c((String) msg.obj);
                                                    return;
                                                } else {
                                                    p094h1.a.a().e(67, msg.arg1, p078fc.b.r(msg.getData().getString("reqAck")));
                                                    return;
                                                }
                                            case 1003:
                                                new d(eVar, i10).execute(new Void[0]);
                                                return;
                                            default:
                                                return;
                                        }
                                }
                        }
                    }
                    if (iVar == null) {
                        return;
                    }
                    p169n2.a.b("HttpClientManage", "0x41--" + iVar.toString());
                    b bVar2 = (b) eVar.f384e;
                    String str3 = k.f398a;
                    new Thread(new l(1004, bVar2, iVar)).start();
                    k.f399b = new Ac.e(this, c == true ? 1 : 0);
                } else {
                    if (iVar == null) {
                        return;
                    }
                    p169n2.a.b("HttpClientManage", "0x40--" + iVar.toString());
                    b bVar3 = (b) eVar.f384e;
                    String str4 = k.f398a;
                    new Thread(new l(1002, bVar3, iVar)).start();
                    k.f399b = new G1.d(this, i3);
                }
                eVar.f382b++;
                String strP = o.p(new StringBuilder(), eVar.f382b, "");
                p094h1.a.a().e(67, iVar.f397g, p078fc.b.i(p078fc.b.i(p078fc.b.h(iVar.f392a, 1), p078fc.b.q(3000, 4)), p078fc.b.i(p078fc.b.q(strP.length(), 2), strP.getBytes())));
                return;
            case 1:
                Ee.a aVar2 = (Ee.a) ((c) this.f376b).f378b;
                super.handleMessage(msg);
                switch (msg.what) {
                    case 101:
                        try {
                            if (aVar2.f1436i == null) {
                                return;
                            }
                            p070f1.b bVar4 = aVar2.f1430b;
                            if (bVar4 != null) {
                                bVar4.c();
                            }
                            aVar2.f1438m = false;
                            aVar2.f1439n = false;
                            aVar2.f1436i.close(1000, "close");
                            p169n2.a.a("MSG_END_TIMEOUT close socket.");
                            aVar2.f1436i = null;
                            aVar2.f1430b = null;
                            return;
                        } catch (Exception e10) {
                            e10.printStackTrace();
                            return;
                        }
                    case 102:
                        p078fc.b.g(aVar2.f1437l, "AsrWsRequest", new StringBuilder("MSG_RECONNECT--"));
                        if (aVar2.f1436i != null) {
                            aVar2.f1436i = null;
                        }
                        if (TextUtils.isEmpty(aVar2.f1437l)) {
                            return;
                        }
                        aVar2.b(aVar2.f1437l);
                        return;
                    case 103:
                        p169n2.a.b("AsrWsRequest", "MSG_HEART--" + System.currentTimeMillis());
                        if (aVar2.k) {
                            WsAsrReq wsAsrReq = new WsAsrReq();
                            wsAsrReq.setType("heartbeat");
                            String json = aVar2.j.toJson(wsAsrReq);
                            p169n2.a.b("AsrWsRequest", "hearbeat--" + json);
                            aVar2.b(json);
                        } else {
                            p169n2.a.b("AsrWsRequest", "is not open");
                        }
                        aVar2.f1431d.sendEmptyMessageDelayed(103, BluetoothConstant.RECEIVE_OTA_CMD_TIMEOUT);
                        return;
                    default:
                        return;
                }
            case 2:
                Ee.h hVar = (Ee.h) ((c) this.f376b).f378b;
                super.handleMessage(msg);
                switch (msg.what) {
                    case 101:
                        try {
                            WebSocket webSocket = hVar.f1468i;
                            if (webSocket == null) {
                                return;
                            }
                            hVar.f1470m = false;
                            hVar.f1471n = false;
                            webSocket.close(1000, "close");
                            p169n2.a.a("MSG_END_TIMEOUT close socket.");
                            hVar.f1468i = null;
                            hVar.f1462b = null;
                            return;
                        } catch (Exception e11) {
                            e11.printStackTrace();
                            return;
                        }
                    case 102:
                        p078fc.b.g(hVar.f1469l, "AsrWsRequestLeft", new StringBuilder("MSG_RECONNECT--"));
                        if (hVar.f1468i != null) {
                            hVar.f1468i = null;
                        }
                        if (TextUtils.isEmpty(hVar.f1469l)) {
                            return;
                        }
                        hVar.a(hVar.f1469l);
                        return;
                    case 103:
                        if (hVar.k) {
                            WsAsrReq wsAsrReq2 = new WsAsrReq();
                            wsAsrReq2.setType("heartbeat");
                            String json2 = hVar.j.toJson(wsAsrReq2);
                            p169n2.a.b("AsrWsRequestLeft", "hearbeat--" + json2);
                            hVar.a(json2);
                        } else {
                            p169n2.a.b("AsrWsRequestLeft", "is not open");
                        }
                        hVar.f1463d.sendEmptyMessageDelayed(103, BluetoothConstant.RECEIVE_OTA_CMD_TIMEOUT);
                        return;
                    default:
                        return;
                }
            case 3:
                Ee.i iVar2 = (Ee.i) ((c) this.f376b).f378b;
                super.handleMessage(msg);
                switch (msg.what) {
                    case 101:
                        try {
                            WebSocket webSocket2 = iVar2.f1482i;
                            if (webSocket2 == null) {
                                return;
                            }
                            iVar2.f1484m = false;
                            iVar2.f1485n = false;
                            webSocket2.close(1000, "close");
                            p169n2.a.a("MSG_END_TIMEOUT close socket.");
                            iVar2.f1482i = null;
                            iVar2.f1476b = null;
                            return;
                        } catch (Exception e12) {
                            e12.printStackTrace();
                            return;
                        }
                    case 102:
                        p078fc.b.g(iVar2.f1483l, "AsrWsRequestRight", new StringBuilder("MSG_RECONNECT--"));
                        if (iVar2.f1482i != null) {
                            iVar2.f1482i = null;
                        }
                        if (TextUtils.isEmpty(iVar2.f1483l)) {
                            return;
                        }
                        iVar2.a(iVar2.f1483l);
                        return;
                    case 103:
                        if (iVar2.k) {
                            WsAsrReq wsAsrReq3 = new WsAsrReq();
                            wsAsrReq3.setType("heartbeat");
                            String json3 = iVar2.j.toJson(wsAsrReq3);
                            p169n2.a.b("AsrWsRequestRight", "hearbeat--" + json3);
                            iVar2.a(json3);
                        } else {
                            p169n2.a.b("AsrWsRequestRight", "is not open");
                        }
                        iVar2.f1477d.sendEmptyMessageDelayed(103, BluetoothConstant.RECEIVE_OTA_CMD_TIMEOUT);
                        return;
                    default:
                        return;
                }
            case 4:
                c cVar = (c) this.f376b;
                super.handleMessage(msg);
                int i14 = msg.what;
                if (i14 != 101) {
                    if (i14 != 102) {
                        return;
                    }
                    p169n2.a.b("VoiceCloneWs", "MSG_RECONNECT--");
                    Ee.m.b((Ee.m) cVar.f378b);
                    return;
                }
                p169n2.a.b("VoiceCloneWs", "MSG_QUERY--");
                Ee.m mVar = (Ee.m) cVar.f378b;
                mVar.getClass();
                HashMap map = new HashMap();
                map.put("type", "query");
                map.put("sampleText", mVar.f1506l);
                String json4 = new Gson().toJson(map);
                p169n2.a.b("VoiceCloneWs", "queryJson--" + json4);
                mVar.c(json4);
                return;
            case 5:
                n nVar = (n) ((c) this.f376b).f378b;
                super.handleMessage(msg);
                int i15 = msg.what;
                if (i15 == 102) {
                    p078fc.b.g(nVar.f1519h, "VoiceChatWs", new StringBuilder("MSG_RECONNECT--"));
                    n.d(nVar, nVar.f1519h);
                    return;
                }
                if (i15 != 103) {
                    return;
                }
                if (nVar.f1517f) {
                    VcRequest vcRequest = new VcRequest();
                    vcRequest.setType("heartbeat");
                    String json5 = new Gson().toJson(vcRequest);
                    p169n2.a.b("VoiceChatWs", "hearbeat--" + json5);
                    nVar.f(json5);
                } else {
                    p169n2.a.b("VoiceChatWs", "is not open");
                }
                nVar.c.sendEmptyMessageDelayed(103, 20000L);
                return;
            case 6:
                int i16 = msg.what;
                if (i16 != 101) {
                    if (i16 == 102 && ((Me.b) ((c) this.f376b).f378b).f3491e.isEmpty()) {
                        ((Me.b) ((c) this.f376b).f378b).c = false;
                        ((Me.b) ((c) this.f376b).f378b).b();
                        return;
                    }
                    return;
                }
                if (((Me.b) ((c) this.f376b).f378b).c) {
                    ((Me.b) ((c) this.f376b).f378b).f3490d.removeMessages(102);
                    byte[] bArr = (byte[]) ((Me.b) ((c) this.f376b).f378b).f3491e.poll();
                    if (bArr == null) {
                        ((Me.b) ((c) this.f376b).f378b).f3490d.sendEmptyMessageDelayed(102, 1000L);
                        return;
                    }
                    AudioTrack audioTrack = ((Me.b) ((c) this.f376b).f378b).f3488a;
                    if (audioTrack != null) {
                        try {
                            audioTrack.play();
                            int length = bArr.length;
                            while (length > 0 && ((Me.b) ((c) this.f376b).f378b).c) {
                                AudioTrack audioTrack2 = ((Me.b) ((c) this.f376b).f378b).f3488a;
                                if (audioTrack2 != null) {
                                    int iWrite = audioTrack2.write(bArr, i10, length);
                                    i10 += iWrite;
                                    length -= iWrite;
                                }
                            }
                        } catch (Exception e13) {
                            Log.d("AudioPlayer", "Audio write error: " + e13.getMessage());
                        }
                    }
                    ((Me.b) ((c) this.f376b).f378b).f3490d.sendEmptyMessage(101);
                    return;
                }
                return;
            case 7:
                p013b.o oVar = (p013b.o) ((c) this.f376b).f378b;
                super.handleMessage(msg);
                if (msg.what != 101) {
                    return;
                }
                oVar.c++;
                if (TextUtils.isEmpty(oVar.f13784g)) {
                    return;
                }
                p169n2.a.b("FileAsrManager", "主动获取");
                J.c.c(oVar.f13783f, new p013b.i(oVar, oVar.f13784g));
                return;
            case 8:
                super.handleMessage(msg);
                switch (msg.what) {
                    case 103:
                        ((p082g1.b) ((c) this.f376b).f378b).f30458d = false;
                        n.a().i();
                        return;
                    case 104:
                        Me.c.a().d();
                        p082g1.b bVar5 = (p082g1.b) ((c) this.f376b).f378b;
                        IVoiceChatCallback iVoiceChatCallback = bVar5.f30457b;
                        if (iVoiceChatCallback != null) {
                            iVoiceChatCallback.OnStateChange("over", bVar5.f30459e);
                            return;
                        }
                        return;
                    case GifError.ERR_NO_IMAG_DSCR /* 105 */:
                        byte[] bArr2 = (byte[]) msg.obj;
                        Me.b bVar6 = ((p082g1.b) ((c) this.f376b).f378b).c;
                        synchronized (bVar6) {
                            try {
                                if (bVar6.f3488a == null) {
                                    bVar6.a();
                                }
                                bVar6.f3491e.offer(bArr2);
                                if (bVar6.f3495i && !bVar6.c) {
                                    bVar6.c = true;
                                    bVar6.b();
                                    bVar6.f3490d.sendEmptyMessage(101);
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                            break;
                        }
                        ((p082g1.b) ((c) this.f376b).f378b).f30461g.removeMessages(104);
                        return;
                    default:
                        return;
                }
            case 9:
                super.handleMessage(msg);
                if (msg.what != 101) {
                    return;
                }
                synchronized (((B9.b) ((c) this.f376b).f378b).f363e) {
                    try {
                        if (((HashMap) ((B9.b) ((c) this.f376b).f378b).c) == null) {
                            return;
                        }
                        p169n2.a.b("AckQueue", "MSG_SEND_ACK--" + ((B9.b) ((c) this.f376b).f378b).f360a);
                        B9.b bVar7 = (B9.b) ((c) this.f376b).f378b;
                        if (bVar7.f360a >= 4) {
                            if (((ArrayList) bVar7.f362d).size() > 0) {
                                B9.b bVar8 = (B9.b) ((c) this.f376b).f378b;
                                ((HashMap) bVar8.c).remove(((ArrayList) bVar8.f362d).get(0));
                                ((ArrayList) ((B9.b) ((c) this.f376b).f378b).f362d).remove(0);
                            }
                            B9.b bVar9 = (B9.b) ((c) this.f376b).f378b;
                            bVar9.f360a = 0;
                            if (((ArrayList) bVar9.f362d).size() > 0) {
                                ((b) ((B9.b) ((c) this.f376b).f378b).f364f).sendEmptyMessage(101);
                            } else {
                                B9.b bVar10 = (B9.b) ((c) this.f376b).f378b;
                                bVar10.f361b = false;
                                ((b) bVar10.f364f).removeMessages(101);
                            }
                        } else {
                            if (((ArrayList) bVar7.f362d).size() == 0) {
                                B9.b bVar11 = (B9.b) ((c) this.f376b).f378b;
                                bVar11.f360a = 0;
                                bVar11.f361b = false;
                                ((b) bVar11.f364f).removeMessages(101);
                                return;
                            }
                            String str5 = (String) ((ArrayList) ((B9.b) ((c) this.f376b).f378b).f362d).get(0);
                            Integer num = (Integer) ((HashMap) ((B9.b) ((c) this.f376b).f378b).c).get(str5);
                            if (num == null) {
                                ((B9.b) ((c) this.f376b).f378b).getClass();
                                p169n2.a.b("AckQueue", "MSG_SEND_ACK drop stale ack--" + str5);
                                ((ArrayList) ((B9.b) ((c) this.f376b).f378b).f362d).remove(0);
                                B9.b bVar12 = (B9.b) ((c) this.f376b).f378b;
                                bVar12.f360a = 0;
                                if (((ArrayList) bVar12.f362d).size() > 0) {
                                    ((b) ((B9.b) ((c) this.f376b).f378b).f364f).sendEmptyMessage(101);
                                } else {
                                    B9.b bVar13 = (B9.b) ((c) this.f376b).f378b;
                                    bVar13.f361b = false;
                                    ((b) bVar13.f364f).removeMessages(101);
                                }
                                return;
                            }
                            ((B9.b) ((c) this.f376b).f378b).f360a++;
                            byte[] bArrR = p078fc.b.r(str5);
                            int iIntValue = num.intValue();
                            p169n2.a.b("AckQueue", "sendAck--sendAck--");
                            p094h1.a.a().e(255, iIntValue, bArrR);
                            ((b) ((B9.b) ((c) this.f376b).f378b).f364f).sendEmptyMessageDelayed(101, 200L);
                        }
                        return;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            case 10:
                a(msg);
                return;
            case 11:
                b(msg);
                return;
            case 12:
                p127j7.b bVar14 = (p127j7.b) this.f376b;
                int i17 = msg.what;
                if (i17 == 1) {
                    p127j7.b.b(bVar14, 1, msg.obj);
                } else if (i17 == 2) {
                    p127j7.b.b(bVar14, 2, msg.obj);
                } else if (i17 == 3) {
                    p127j7.b.b(bVar14, 3, msg.obj);
                } else if (i17 == 4) {
                    p127j7.b.b(bVar14, 4, msg.obj);
                }
                super.handleMessage(msg);
                return;
            default:
                kotlin.jvm.internal.h.g(msg, "msg");
                super.handleMessage(msg);
                int i18 = msg.what;
                p139ka.b bVar15 = (p139ka.b) this.f376b;
                if (i18 == bVar15.f33788b) {
                    Object obj = msg.obj;
                    kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type kotlin.Int");
                    int iIntValue2 = ((Integer) obj).intValue();
                    p139ka.a aVar3 = bVar15.f33795l;
                    if (aVar3 != null) {
                        byte[] bArr3 = bVar15.f33793h;
                        kotlin.jvm.internal.h.d(bArr3);
                        aVar3.j(iIntValue2, (byte[]) bArr3.clone());
                        return;
                    }
                    return;
                }
                if (i18 == bVar15.c) {
                    p139ka.a aVar4 = bVar15.f33795l;
                    if (aVar4 != null) {
                        aVar4.l();
                        return;
                    }
                    return;
                }
                if (i18 != bVar15.f33789d || (aVar = bVar15.f33795l) == null) {
                    return;
                }
                aVar.q(bVar15.f33794i == bVar15.j);
                return;
        }
    }

    public /* synthetic */ b(Thread thread, int i3) {
        this.f375a = i3;
        this.f376b = thread;
    }
}

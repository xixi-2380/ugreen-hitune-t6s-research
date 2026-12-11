package p094h1;

import C4.w;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import androidx.compose.foundation.text.o;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import p017b4.e;
import p078fc.b;
import p144l1.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f30761b;

    public /* synthetic */ d(e eVar, int i3) {
        this.f30760a = i3;
        this.f30761b = eVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        a aVar;
        w wVar;
        e eVar;
        a aVar2;
        Object[] objArr;
        switch (this.f30760a) {
            case 0:
                Ba.e eVar2 = this.f30761b.f30762a;
                super.handleMessage(message);
                if (message.what == 1002) {
                    eVar2.getClass();
                    p169n2.a.e("MsgPackageManage", "接收完成，发送ack");
                    eVar2.f382b++;
                    String[] strArr = (String[]) message.obj;
                    int i3 = message.arg1;
                    int i10 = message.arg2;
                    p058e3.a.c(new StringBuilder("handle--ack--"), eVar2.f382b, "MsgPackageManage");
                    Ba.e.c(eVar2, i3, strArr, i10);
                    if (eVar2.f382b < 4) {
                        Message message2 = new Message();
                        message2.what = 1002;
                        message2.obj = strArr;
                        message2.arg1 = i3;
                        message2.arg2 = i10;
                        ((d) eVar2.f387h).sendMessageDelayed(message2, 10L);
                    }
                    break;
                }
                break;
            default:
                Ba.e eVar3 = this.f30761b.f30762a;
                super.handleMessage(message);
                e eVar4 = null;
                eVar4 = null;
                w wVar2 = null;
                eVar4 = null;
                try {
                    aVar = (a) message.obj;
                    if (aVar != null) {
                        try {
                            wVar = aVar.f35446b;
                            try {
                                eVar4 = aVar.f35445a;
                                break;
                            } catch (Exception unused) {
                            }
                        } catch (Exception unused2) {
                            wVar = null;
                        }
                        a aVar3 = aVar;
                        eVar = eVar4;
                        wVar2 = wVar;
                        aVar2 = aVar3;
                    } else {
                        aVar2 = aVar;
                        eVar = null;
                    }
                } catch (Exception unused3) {
                    aVar = null;
                    wVar = null;
                }
                if (message.what == 1001) {
                    eVar3.getClass();
                    Log.d("MsgPackageManage", "distributeBleData--需要组包");
                    e eVar5 = aVar2.f35445a;
                    ((d) eVar3.f387h).removeMessages(1002);
                    if (((HashMap) eVar3.c).containsKey(Integer.valueOf(eVar5.f13865d))) {
                        ArrayList arrayList = (ArrayList) ((HashMap) eVar3.c).get(Integer.valueOf(eVar5.f13865d));
                        int i11 = ((a) arrayList.get(0)).f35446b.c;
                        if (eVar3.f381a && i11 == 66) {
                            eVar3.f381a = false;
                            Ba.e.b(eVar3, eVar5.f13865d, eVar5.f13866e);
                        }
                        String[] strArr2 = (String[]) ((HashMap) eVar3.f383d).get(Integer.valueOf(eVar5.f13865d));
                        int i12 = eVar5.f13867f;
                        if (i12 < strArr2.length) {
                            strArr2[i12] = "1";
                            ((HashMap) eVar3.f384e).put(Integer.valueOf(eVar5.f13865d), Integer.valueOf(((Integer) ((HashMap) eVar3.f384e).get(Integer.valueOf(eVar5.f13865d))).intValue() - 1));
                            if (eVar5.f13866e >= eVar5.f13867f) {
                                eVar3.getClass();
                                Log.d("MsgPackageManage", "distributeBleData--处理 分包数据");
                                if (eVar5.f13867f == eVar5.f13866e) {
                                    eVar3.getClass();
                                    p169n2.a.b("MsgPackageManage", "distributeBleData--组包完成，进行消息处理 并进行ack回复");
                                    Ba.e.c(eVar3, i11, strArr2, eVar5.f13865d);
                                    objArr = true;
                                } else {
                                    objArr = false;
                                }
                                arrayList.add(aVar2);
                                ((HashMap) eVar3.c).put(Integer.valueOf(eVar5.f13865d), arrayList);
                                if (arrayList.size() == eVar5.f13866e + 1) {
                                    if (objArr == false) {
                                        Ba.e.c(eVar3, i11, strArr2, eVar5.f13865d);
                                    }
                                    Collections.sort(arrayList, new P0.a(28));
                                    eVar3.getClass();
                                    Log.d("MsgPackageManage", "组包数据收取完成--dataArrayList--" + arrayList.size());
                                    a aVar4 = (a) arrayList.get(0);
                                    w wVar3 = aVar4.f35446b;
                                    byte[] bArrI = wVar3.f646b;
                                    for (int i13 = 1; i13 < arrayList.size(); i13++) {
                                        bArrI = b.i(bArrI, ((a) arrayList.get(i13)).f35446b.f646b);
                                    }
                                    eVar3.getClass();
                                    p058e3.a.c(new StringBuilder("组包完成--"), bArrI.length, "MsgPackageManage");
                                    wVar3.f646b = bArrI;
                                    aVar4.f35446b = wVar3;
                                    if (wVar3.c == 66) {
                                        if (f.a().f30767d != null) {
                                            eVar3.getClass();
                                            StringBuilder sb2 = new StringBuilder("--文件-- 组包--已接收--");
                                            sb2.append(wVar3.f646b.length);
                                            sb2.append("--总长度--");
                                            p058e3.a.c(sb2, f.a().f30767d.f35461a, "MsgPackageManage");
                                            if (wVar3.f646b.length < f.a().f30767d.f35461a) {
                                                eVar3.getClass();
                                                Log.d("MsgPackageManage", "还未接收完成--发送已接收数据");
                                                a.a().e(66, eVar5.f13865d, b.i(b.h(3, 1), b.q(wVar3.f646b.length, 4)));
                                                eVar3.f381a = true;
                                            }
                                            break;
                                        }
                                    }
                                    if (wVar3.c == 127) {
                                        Ba.a.g().getClass();
                                    }
                                    eVar3.getClass();
                                    Message message3 = new Message();
                                    message3.what = aVar4.f35446b.c;
                                    message3.obj = aVar4;
                                    ((Handler) eVar3.f385f).sendMessage(message3);
                                    ((HashMap) eVar3.c).remove(Integer.valueOf(aVar4.f35445a.f13865d));
                                }
                            } else {
                                eVar3.getClass();
                                p169n2.a.b("MsgPackageManage", "distributeBleData--msgId相同，但是cmdType不同--不做处理");
                            }
                        } else {
                            eVar3.getClass();
                            p169n2.a.b("MsgPackageManage", "数据 seq大于tol --拒绝处理--" + b.f(wVar2.f646b));
                        }
                        break;
                    } else {
                        eVar3.getClass();
                        p169n2.a.b("MsgPackageManage", "distributeBleData--第一次收到该msgId的分包");
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(aVar2);
                        ((HashMap) eVar3.c).put(Integer.valueOf(eVar5.f13865d), arrayList2);
                        Ba.e.b(eVar3, eVar5.f13865d, eVar5.f13866e);
                        if (wVar2.c == 127 && wVar2.f647d == 1) {
                            Ba.a aVarG = Ba.a.g();
                            int i14 = eVar.f13865d;
                            aVarG.getClass();
                            aVarG.c = c.a().c.f35456m - 4;
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            if (aVarG.f368b != -1) {
                                ((LinkedHashMap) aVarG.k).put(o.p(new StringBuilder(), aVarG.f368b, ""), Long.valueOf(jCurrentTimeMillis - aVarG.f371f));
                            }
                            aVarG.f371f = jCurrentTimeMillis;
                            aVarG.f368b++;
                            break;
                        }
                    }
                }
                break;
        }
    }
}

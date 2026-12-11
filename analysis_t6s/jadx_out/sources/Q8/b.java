package Q8;

import Nb.p;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothProfile;
import android.content.Context;
import androidx.compose.ui.input.pointer.r;
import com.google.common.reflect.x;
import com.iflytek.sparkchain.utils.DataUtil;
import com.realsil.sdk.dfu.exception.LoadFileException;
import com.swmansion.rnscreens.Y;
import com.topstep.fitcloud.sdk.exception.FcDfuException;
import com.topstep.fitcloud.sdk.v2.features.builtin.ai.SpeechAigcFeature;
import com.topstep.fitcloud.sdk.v2.features.builtin.ai.SpeechAigcFeature$f$d;
import com.topstep.wearkit.base.connector.ConnectorState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Lazy;
import p210q8.q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements Ob.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4294a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4295b;
    public final /* synthetic */ Object c;

    public /* synthetic */ b(int i3, Object obj, Object obj2) {
        this.f4294a = i3;
        this.f4295b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02ae A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:101:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:102:0x02b8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:103:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:104:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:105:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:107:0x02de  */
    /* JADX WARN: Code duplicated, block: B:109:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:111:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:112:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:113:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:115:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:117:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:118:0x0305  */
    /* JADX WARN: Code duplicated, block: B:119:0x030c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:120:0x030e  */
    /* JADX WARN: Code duplicated, block: B:122:0x0312 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:123:0x031a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:126:0x032a  */
    /* JADX WARN: Code duplicated, block: B:128:0x032e  */
    /* JADX WARN: Code duplicated, block: B:130:0x0332  */
    /* JADX WARN: Code duplicated, block: B:131:0x0339 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:132:0x033b  */
    /* JADX WARN: Code duplicated, block: B:133:0x0342 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:134:0x0344  */
    /* JADX WARN: Code duplicated, block: B:135:0x034b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:136:0x034d  */
    /* JADX WARN: Code duplicated, block: B:137:0x0354  */
    /* JADX WARN: Code duplicated, block: B:138:0x035b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:139:0x035d  */
    /* JADX WARN: Code duplicated, block: B:140:0x0363  */
    /* JADX WARN: Code duplicated, block: B:142:0x0366  */
    /* JADX WARN: Code duplicated, block: B:143:0x036c  */
    /* JADX WARN: Code duplicated, block: B:146:0x0383  */
    /* JADX WARN: Code duplicated, block: B:147:0x038a  */
    /* JADX WARN: Code duplicated, block: B:149:0x038f  */
    /* JADX WARN: Code duplicated, block: B:58:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:62:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:64:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:67:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:70:0x0209  */
    /* JADX WARN: Code duplicated, block: B:72:0x0211  */
    /* JADX WARN: Code duplicated, block: B:73:0x0227  */
    /* JADX WARN: Code duplicated, block: B:75:0x024f  */
    /* JADX WARN: Code duplicated, block: B:77:0x0253 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:81:0x0260  */
    /* JADX WARN: Code duplicated, block: B:82:0x0268  */
    /* JADX WARN: Code duplicated, block: B:84:0x026c  */
    /* JADX WARN: Code duplicated, block: B:86:0x0270  */
    /* JADX WARN: Code duplicated, block: B:87:0x0278  */
    /* JADX WARN: Code duplicated, block: B:88:0x0280 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x0282  */
    /* JADX WARN: Code duplicated, block: B:91:0x0286  */
    /* JADX WARN: Code duplicated, block: B:92:0x028e  */
    /* JADX WARN: Code duplicated, block: B:93:0x0296  */
    /* JADX WARN: Code duplicated, block: B:95:0x029e  */
    /* JADX WARN: Code duplicated, block: B:97:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:99:0x02a6  */
    /* JADX WARN: Instruction removed from duplicated block: B:105:0x02ca, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:143:0x036c, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:73:0x0227, please report this as an issue */
    @Override // Ob.a
    public final void run() throws InterruptedException {
        t6.c cVar;
        Y6.c cVar2;
        Context context;
        Y y6;
        int i3;
        boolean z10;
        int i10;
        V6.a cVar3;
        int i11;
        int i12;
        int i13;
        int i14;
        int errCode;
        switch (this.f4294a) {
            case 0:
                BluetoothDevice bluetoothDevice = (BluetoothDevice) this.f4295b;
                String str = (String) ((x) this.c).c;
                int bondState = bluetoothDevice.getBondState();
                if (bondState != 10) {
                    Ne.b bVar = Ne.d.f3853a;
                    bVar.o(str);
                    bVar.l("createBond(%s) skip:bondState %d", bluetoothDevice.getAddress(), Integer.valueOf(bondState));
                    return;
                } else {
                    boolean zE = l.e(1, bluetoothDevice);
                    Ne.b bVar2 = Ne.d.f3853a;
                    bVar2.o(str);
                    bVar2.l("createBond(%s) result:%b", bluetoothDevice.getAddress(), Boolean.valueOf(zE));
                    return;
                }
            case 1:
                BluetoothAdapter adapter = (BluetoothAdapter) this.f4295b;
                BluetoothProfile proxy = (BluetoothProfile) this.c;
                kotlin.jvm.internal.h.g(adapter, "$adapter");
                kotlin.jvm.internal.h.g(proxy, "$proxy");
                adapter.closeProfileProxy(4, proxy);
                return;
            case 2:
                p pVar = (p) this.f4295b;
                q qVar = (q) this.c;
                Thread.sleep(2000L);
                if (pVar.isDisposed()) {
                    return;
                }
                Lazy lazy = qVar.f37465b;
                p127j7.b bVar3 = qVar.f37464a;
                Y6.c cVar4 = bVar3.f33470B;
                ArrayList arrayList = cVar4 != null ? cVar4.f6310s : new ArrayList();
                kotlin.jvm.internal.h.f(arrayList, "dfuAdapter.supportedModes");
                if (arrayList.isEmpty()) {
                    Ne.b bVar4 = Ne.d.f3853a;
                    bVar4.o("Fc#DfuProcess8762C");
                    bVar4.l("dfuHelper.getSupportedModes() is null", new Object[0]);
                } else {
                    Z6.g gVar = (Z6.g) lazy.getValue();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (((Z6.l) it.next()).f6793a == gVar.c) {
                            Z6.k kVarE = bVar3.e();
                            kotlin.jvm.internal.h.f(kVarE, "dfuAdapter.otaDeviceInfo");
                            Ne.b bVar5 = Ne.d.f3853a;
                            bVar5.o("Fc#DfuProcess8762C");
                            bVar5.l("otaDeviceInfo " + kVarE, new Object[0]);
                            ((Z6.g) lazy.getValue()).f6702b = kVarE.f6769b;
                            if (pVar.isDisposed()) {
                                return;
                            }
                            Z6.g gVar2 = (Z6.g) lazy.getValue();
                            Z6.k kVarE2 = bVar3.e();
                            if (gVar2 == null) {
                                F6.b.k("dfuConfig cannot be null");
                                throw new IllegalArgumentException("dfuConfig cannot be null");
                            }
                            if (kVarE2 != null) {
                                gVar2.f6702b = kVarE2.f6769b;
                            }
                            if (kVarE2 != null) {
                                boolean z11 = bVar3.f33479a;
                                try {
                                    R6.c cVar5 = new R6.c();
                                    cVar5.f4506a = bVar3.c;
                                    int i15 = gVar2.f6700T;
                                    int i16 = gVar2.f6719v;
                                    cVar5.f4509e = i15;
                                    cVar5.a(gVar2.f6688H);
                                    cVar5.f4521s = gVar2.f();
                                    cVar5.f4520r = gVar2.c();
                                    boolean zG = gVar2.g();
                                    int i17 = gVar2.f6706g;
                                    cVar5.f4518p = zG;
                                    cVar5.f4519q = i17;
                                    cVar5.f4522t = gVar2.c;
                                    cVar5.f4517o = kVarE2;
                                    Z6.b bVarV = R6.b.v(cVar5.b());
                                    if (bVarV.f6658h != 4096) {
                                        F6.b.k("checkImage failed");
                                        errCode = bVarV.f6658h;
                                        break;
                                    } else if (!gVar2.f6718u || !kVarE2.f6772d) {
                                        errCode = 0;
                                    } else if (kVarE2.f6785q) {
                                        int i18 = kVarE2.f6774e;
                                        if (i18 <= 0 || i18 >= i16) {
                                            errCode = 0;
                                        } else {
                                            F6.b.e(String.format("primary battery can not be less thant %d", Integer.valueOf(i16)), z11);
                                            errCode = 269;
                                        }
                                    } else if (kVarE2.f6774e < i16) {
                                        F6.b.e(String.format("battery can not be less thant %d", Integer.valueOf(i16)), z11);
                                        errCode = 269;
                                    } else {
                                        errCode = 0;
                                    }
                                } catch (LoadFileException e10) {
                                    errCode = e10.getErrCode();
                                }
                                if (errCode != 0) {
                                    F6.b.i(String.format("onError: 0x%04X", Integer.valueOf(errCode)));
                                    p127j7.a aVar = new p127j7.a();
                                    aVar.f33466a = DataUtil.SIZE_64K;
                                    aVar.f33467b = errCode;
                                    Ba.b bVar6 = bVar3.f33490o;
                                    bVar6.sendMessage(bVar6.obtainMessage(2, aVar));
                                    z10 = false;
                                } else {
                                    bVar3.f33487l = kVarE2;
                                    bVar3.f33488m = gVar2;
                                    bVar3.h(1025);
                                    cVar = bVar3.f33499z;
                                    if (cVar != null) {
                                        cVar.k(bVar3.f33496u, bVar3.f33478J);
                                    }
                                    cVar2 = bVar3.f33470B;
                                    if (cVar2 != null) {
                                        cVar2.a();
                                    }
                                    F6.b.i("startOtaProcedure:" + gVar2.toString());
                                    if (bVar3.j) {
                                        i14 = bVar3.k;
                                        if ((i14 & 512) == 512) {
                                            F6.b.k(String.format(Locale.US, "PROCESS_STATE_BUSY, mProcessState=0x%04X", Integer.valueOf(i14)));
                                            z10 = false;
                                        } else {
                                            bVar3.k = 257;
                                            context = bVar3.c;
                                            y6 = bVar3.f33491p;
                                            F6.b.i("dfuTask:" + gVar2.toString());
                                            i3 = gVar2.f6702b;
                                            z10 = true;
                                            if (i3 == 16) {
                                                i13 = gVar2.c;
                                                if (i13 != 16 || i13 == 21 || i13 == 23) {
                                                    cVar3 = new p075f7.b(context, gVar2, y6, 1);
                                                } else {
                                                    cVar3 = new p075f7.c(context, gVar2, y6, 1);
                                                }
                                            } else if (i3 == 20) {
                                                if (gVar2.c == 16) {
                                                    cVar3 = new p033c7.c(context, gVar2, y6, 0);
                                                } else {
                                                    cVar3 = new p033c7.b(context, gVar2, y6, 0);
                                                }
                                            } else if (i3 == 21) {
                                                if (gVar2.c == 16) {
                                                    cVar3 = new p046d7.a(context, gVar2, y6, 1);
                                                } else {
                                                    cVar3 = new p046d7.a(context, gVar2, y6, 0);
                                                }
                                            } else if (i3 == 17) {
                                                if (gVar2.f6701a == 1) {
                                                    i12 = gVar2.c;
                                                    if (i12 == 19) {
                                                        cVar3 = new p160m7.e(context, gVar2, y6, 1);
                                                    } else if (i12 == 21) {
                                                        cVar3 = new p160m7.e(context, gVar2, y6, 2);
                                                    } else if (i12 == 23) {
                                                        cVar3 = new p160m7.e(context, gVar2, y6, 3);
                                                    } else {
                                                        cVar3 = new p160m7.e(context, gVar2, y6, 0);
                                                    }
                                                } else {
                                                    F6.b.d("unknown channel:" + gVar2.f6701a);
                                                    cVar3 = null;
                                                }
                                            } else if (i3 == 22) {
                                                if (gVar2.c == 16) {
                                                    cVar3 = new k7.b(context, gVar2, y6, 0);
                                                } else {
                                                    cVar3 = new k7.b(context, gVar2, y6, 1);
                                                }
                                            } else if (i3 == 18) {
                                                if (gVar2.c == 16) {
                                                    cVar3 = new p006a7.d(context, gVar2, y6);
                                                } else {
                                                    cVar3 = new p006a7.c(context, gVar2, y6);
                                                }
                                            } else if (i3 == 19) {
                                                int i19 = gVar2.c;
                                                cVar3 = (i19 == 0 && i19 == 16) ? new p020b7.c(context, gVar2, y6, 1) : new p020b7.c(context, gVar2, y6, 0);
                                            } else {
                                                i10 = gVar2.f6701a;
                                                if (i10 == 0) {
                                                    i11 = gVar2.c;
                                                    if (i11 == 0) {
                                                        cVar3 = new p061e7.b(context, gVar2, y6, 0);
                                                    } else if (i11 == 17) {
                                                        cVar3 = new p061e7.c(context, gVar2, y6, 1);
                                                    } else if (i11 == 16) {
                                                        cVar3 = new p061e7.b(context, gVar2, y6, 1);
                                                    } else if (i11 == 18) {
                                                        cVar3 = new p061e7.b(context, gVar2, y6, 2);
                                                    } else {
                                                        cVar3 = new p061e7.b(context, gVar2, y6, 0);
                                                    }
                                                } else if (i10 == 1) {
                                                    cVar3 = new p148l7.b(context, gVar2, y6);
                                                } else if (i10 == 2) {
                                                    cVar3 = new p173n7.c(context, gVar2, y6);
                                                } else {
                                                    F6.b.d("unknown channel:" + gVar2.f6701a);
                                                    cVar3 = null;
                                                }
                                            }
                                            bVar3.f33489n = cVar3;
                                            if (cVar3 == null) {
                                                F6.b.k("create dfu task failed");
                                                z10 = false;
                                            } else {
                                                cVar3.start();
                                            }
                                        }
                                    } else {
                                        bVar3.k = 257;
                                        context = bVar3.c;
                                        y6 = bVar3.f33491p;
                                        F6.b.i("dfuTask:" + gVar2.toString());
                                        i3 = gVar2.f6702b;
                                        z10 = true;
                                        if (i3 == 16) {
                                            i13 = gVar2.c;
                                            if (i13 != 16) {
                                                cVar3 = new p075f7.b(context, gVar2, y6, 1);
                                            } else {
                                                cVar3 = new p075f7.b(context, gVar2, y6, 1);
                                            }
                                        } else if (i3 == 20) {
                                            if (gVar2.c == 16) {
                                                cVar3 = new p033c7.c(context, gVar2, y6, 0);
                                            } else {
                                                cVar3 = new p033c7.b(context, gVar2, y6, 0);
                                            }
                                        } else if (i3 == 21) {
                                            if (gVar2.c == 16) {
                                                cVar3 = new p046d7.a(context, gVar2, y6, 1);
                                            } else {
                                                cVar3 = new p046d7.a(context, gVar2, y6, 0);
                                            }
                                        } else if (i3 == 17) {
                                            if (gVar2.f6701a == 1) {
                                                i12 = gVar2.c;
                                                if (i12 == 19) {
                                                    cVar3 = new p160m7.e(context, gVar2, y6, 1);
                                                } else if (i12 == 21) {
                                                    cVar3 = new p160m7.e(context, gVar2, y6, 2);
                                                } else if (i12 == 23) {
                                                    cVar3 = new p160m7.e(context, gVar2, y6, 3);
                                                } else {
                                                    cVar3 = new p160m7.e(context, gVar2, y6, 0);
                                                }
                                            } else {
                                                F6.b.d("unknown channel:" + gVar2.f6701a);
                                                cVar3 = null;
                                            }
                                        } else if (i3 == 22) {
                                            if (gVar2.c == 16) {
                                                cVar3 = new k7.b(context, gVar2, y6, 0);
                                            } else {
                                                cVar3 = new k7.b(context, gVar2, y6, 1);
                                            }
                                        } else if (i3 == 18) {
                                            if (gVar2.c == 16) {
                                                cVar3 = new p006a7.d(context, gVar2, y6);
                                            } else {
                                                cVar3 = new p006a7.c(context, gVar2, y6);
                                            }
                                        } else if (i3 == 19) {
                                            int i110 = gVar2.c;
                                            if (i110 == 0) {
                                                cVar3 = new p020b7.c(context, gVar2, y6, 0);
                                            }
                                        } else {
                                            i10 = gVar2.f6701a;
                                            if (i10 == 0) {
                                                i11 = gVar2.c;
                                                if (i11 == 0) {
                                                    cVar3 = new p061e7.b(context, gVar2, y6, 0);
                                                } else if (i11 == 17) {
                                                    cVar3 = new p061e7.c(context, gVar2, y6, 1);
                                                } else if (i11 == 16) {
                                                    cVar3 = new p061e7.b(context, gVar2, y6, 1);
                                                } else if (i11 == 18) {
                                                    cVar3 = new p061e7.b(context, gVar2, y6, 2);
                                                } else {
                                                    cVar3 = new p061e7.b(context, gVar2, y6, 0);
                                                }
                                            } else if (i10 == 1) {
                                                cVar3 = new p148l7.b(context, gVar2, y6);
                                            } else if (i10 == 2) {
                                                cVar3 = new p173n7.c(context, gVar2, y6);
                                            } else {
                                                F6.b.d("unknown channel:" + gVar2.f6701a);
                                                cVar3 = null;
                                            }
                                        }
                                        bVar3.f33489n = cVar3;
                                        if (cVar3 == null) {
                                            F6.b.k("create dfu task failed");
                                            z10 = false;
                                        } else {
                                            cVar3.start();
                                        }
                                    }
                                    if (!z10) {
                                        bVar3.h(1026);
                                    }
                                }
                            } else {
                                bVar3.f33487l = kVarE2;
                                bVar3.f33488m = gVar2;
                                bVar3.h(1025);
                                cVar = bVar3.f33499z;
                                if (cVar != null) {
                                    cVar.k(bVar3.f33496u, bVar3.f33478J);
                                }
                                cVar2 = bVar3.f33470B;
                                if (cVar2 != null) {
                                    cVar2.a();
                                }
                                F6.b.i("startOtaProcedure:" + gVar2.toString());
                                if (bVar3.j) {
                                    i14 = bVar3.k;
                                    if ((i14 & 512) == 512) {
                                        F6.b.k(String.format(Locale.US, "PROCESS_STATE_BUSY, mProcessState=0x%04X", Integer.valueOf(i14)));
                                        z10 = false;
                                    } else {
                                        bVar3.k = 257;
                                        context = bVar3.c;
                                        y6 = bVar3.f33491p;
                                        F6.b.i("dfuTask:" + gVar2.toString());
                                        i3 = gVar2.f6702b;
                                        z10 = true;
                                        if (i3 == 16) {
                                            i13 = gVar2.c;
                                            if (i13 != 16) {
                                                cVar3 = new p075f7.b(context, gVar2, y6, 1);
                                            } else {
                                                cVar3 = new p075f7.b(context, gVar2, y6, 1);
                                            }
                                        } else if (i3 == 20) {
                                            if (gVar2.c == 16) {
                                                cVar3 = new p033c7.c(context, gVar2, y6, 0);
                                            } else {
                                                cVar3 = new p033c7.b(context, gVar2, y6, 0);
                                            }
                                        } else if (i3 == 21) {
                                            if (gVar2.c == 16) {
                                                cVar3 = new p046d7.a(context, gVar2, y6, 1);
                                            } else {
                                                cVar3 = new p046d7.a(context, gVar2, y6, 0);
                                            }
                                        } else if (i3 == 17) {
                                            if (gVar2.f6701a == 1) {
                                                i12 = gVar2.c;
                                                if (i12 == 19) {
                                                    cVar3 = new p160m7.e(context, gVar2, y6, 1);
                                                } else if (i12 == 21) {
                                                    cVar3 = new p160m7.e(context, gVar2, y6, 2);
                                                } else if (i12 == 23) {
                                                    cVar3 = new p160m7.e(context, gVar2, y6, 3);
                                                } else {
                                                    cVar3 = new p160m7.e(context, gVar2, y6, 0);
                                                }
                                            } else {
                                                F6.b.d("unknown channel:" + gVar2.f6701a);
                                                cVar3 = null;
                                            }
                                        } else if (i3 == 22) {
                                            if (gVar2.c == 16) {
                                                cVar3 = new k7.b(context, gVar2, y6, 0);
                                            } else {
                                                cVar3 = new k7.b(context, gVar2, y6, 1);
                                            }
                                        } else if (i3 == 18) {
                                            if (gVar2.c == 16) {
                                                cVar3 = new p006a7.d(context, gVar2, y6);
                                            } else {
                                                cVar3 = new p006a7.c(context, gVar2, y6);
                                            }
                                        } else if (i3 == 19) {
                                            int i111 = gVar2.c;
                                            if (i111 == 0) {
                                                cVar3 = new p020b7.c(context, gVar2, y6, 0);
                                            }
                                        } else {
                                            i10 = gVar2.f6701a;
                                            if (i10 == 0) {
                                                i11 = gVar2.c;
                                                if (i11 == 0) {
                                                    cVar3 = new p061e7.b(context, gVar2, y6, 0);
                                                } else if (i11 == 17) {
                                                    cVar3 = new p061e7.c(context, gVar2, y6, 1);
                                                } else if (i11 == 16) {
                                                    cVar3 = new p061e7.b(context, gVar2, y6, 1);
                                                } else if (i11 == 18) {
                                                    cVar3 = new p061e7.b(context, gVar2, y6, 2);
                                                } else {
                                                    cVar3 = new p061e7.b(context, gVar2, y6, 0);
                                                }
                                            } else if (i10 == 1) {
                                                cVar3 = new p148l7.b(context, gVar2, y6);
                                            } else if (i10 == 2) {
                                                cVar3 = new p173n7.c(context, gVar2, y6);
                                            } else {
                                                F6.b.d("unknown channel:" + gVar2.f6701a);
                                                cVar3 = null;
                                            }
                                        }
                                        bVar3.f33489n = cVar3;
                                        if (cVar3 == null) {
                                            F6.b.k("create dfu task failed");
                                            z10 = false;
                                        } else {
                                            cVar3.start();
                                        }
                                    }
                                } else {
                                    bVar3.k = 257;
                                    context = bVar3.c;
                                    y6 = bVar3.f33491p;
                                    F6.b.i("dfuTask:" + gVar2.toString());
                                    i3 = gVar2.f6702b;
                                    z10 = true;
                                    if (i3 == 16) {
                                        i13 = gVar2.c;
                                        if (i13 != 16) {
                                            cVar3 = new p075f7.b(context, gVar2, y6, 1);
                                        } else {
                                            cVar3 = new p075f7.b(context, gVar2, y6, 1);
                                        }
                                    } else if (i3 == 20) {
                                        if (gVar2.c == 16) {
                                            cVar3 = new p033c7.c(context, gVar2, y6, 0);
                                        } else {
                                            cVar3 = new p033c7.b(context, gVar2, y6, 0);
                                        }
                                    } else if (i3 == 21) {
                                        if (gVar2.c == 16) {
                                            cVar3 = new p046d7.a(context, gVar2, y6, 1);
                                        } else {
                                            cVar3 = new p046d7.a(context, gVar2, y6, 0);
                                        }
                                    } else if (i3 == 17) {
                                        if (gVar2.f6701a == 1) {
                                            i12 = gVar2.c;
                                            if (i12 == 19) {
                                                cVar3 = new p160m7.e(context, gVar2, y6, 1);
                                            } else if (i12 == 21) {
                                                cVar3 = new p160m7.e(context, gVar2, y6, 2);
                                            } else if (i12 == 23) {
                                                cVar3 = new p160m7.e(context, gVar2, y6, 3);
                                            } else {
                                                cVar3 = new p160m7.e(context, gVar2, y6, 0);
                                            }
                                        } else {
                                            F6.b.d("unknown channel:" + gVar2.f6701a);
                                            cVar3 = null;
                                        }
                                    } else if (i3 == 22) {
                                        if (gVar2.c == 16) {
                                            cVar3 = new k7.b(context, gVar2, y6, 0);
                                        } else {
                                            cVar3 = new k7.b(context, gVar2, y6, 1);
                                        }
                                    } else if (i3 == 18) {
                                        if (gVar2.c == 16) {
                                            cVar3 = new p006a7.d(context, gVar2, y6);
                                        } else {
                                            cVar3 = new p006a7.c(context, gVar2, y6);
                                        }
                                    } else if (i3 == 19) {
                                        int i112 = gVar2.c;
                                        if (i112 == 0) {
                                            cVar3 = new p020b7.c(context, gVar2, y6, 0);
                                        }
                                    } else {
                                        i10 = gVar2.f6701a;
                                        if (i10 == 0) {
                                            i11 = gVar2.c;
                                            if (i11 == 0) {
                                                cVar3 = new p061e7.b(context, gVar2, y6, 0);
                                            } else if (i11 == 17) {
                                                cVar3 = new p061e7.c(context, gVar2, y6, 1);
                                            } else if (i11 == 16) {
                                                cVar3 = new p061e7.b(context, gVar2, y6, 1);
                                            } else if (i11 == 18) {
                                                cVar3 = new p061e7.b(context, gVar2, y6, 2);
                                            } else {
                                                cVar3 = new p061e7.b(context, gVar2, y6, 0);
                                            }
                                        } else if (i10 == 1) {
                                            cVar3 = new p148l7.b(context, gVar2, y6);
                                        } else if (i10 == 2) {
                                            cVar3 = new p173n7.c(context, gVar2, y6);
                                        } else {
                                            F6.b.d("unknown channel:" + gVar2.f6701a);
                                            cVar3 = null;
                                        }
                                    }
                                    bVar3.f33489n = cVar3;
                                    if (cVar3 == null) {
                                        F6.b.k("create dfu task failed");
                                        z10 = false;
                                    } else {
                                        cVar3.start();
                                    }
                                }
                                if (!z10) {
                                    bVar3.h(1026);
                                }
                            }
                            if (z10) {
                                return;
                            }
                            bVar5.o("Fc#DfuProcess8762C");
                            bVar5.l("startOtaProcess fail", new Object[0]);
                            pVar.tryOnError(p021b8.c.e(FcDfuException.Companion, FcDfuException.ERROR_CODE_DFU_PROCESS_STARTUP_FAILED, 6));
                            return;
                        }
                    }
                }
                Ne.b bVar7 = Ne.d.f3853a;
                bVar7.o("Fc#DfuProcess8762C");
                bVar7.l("checkWorkMode fail", new Object[0]);
                pVar.tryOnError(p021b8.c.e(FcDfuException.Companion, 0, 7));
                return;
            case 3:
                r rVar = (r) this.c;
                BluetoothDevice bluetoothDevice2 = (BluetoothDevice) this.f4295b;
                int bondState2 = bluetoothDevice2.getBondState();
                if (bondState2 != 10) {
                    Ne.b bVar8 = Ne.d.f3853a;
                    bVar8.o("BindHidDeviceHelper");
                    bVar8.l("createBond(%s) skip:bondState %d", bluetoothDevice2.getAddress(), Integer.valueOf(bondState2));
                    return;
                }
                ConnectorState connectorStateH = ((p034c8.e) rVar.f11432b).f14163f.h();
                if (connectorStateH != ConnectorState.CONNECTED) {
                    Ne.b bVar9 = Ne.d.f3853a;
                    bVar9.o("BindHidDeviceHelper");
                    bVar9.l("createBond(%s) skip:connectorState %s", bluetoothDevice2.getAddress(), connectorStateH);
                    return;
                } else {
                    boolean zE2 = l.e(2, bluetoothDevice2);
                    Ne.b bVar10 = Ne.d.f3853a;
                    bVar10.o("BindHidDeviceHelper");
                    bVar10.l("createBond(%s) result:%b", bluetoothDevice2.getAddress(), Boolean.valueOf(zE2));
                    return;
                }
            default:
                SpeechAigcFeature$f$d.a.a((SpeechAigcFeature) this.f4295b, (String) this.c);
                return;
        }
    }

    public /* synthetic */ b(r rVar, BluetoothDevice bluetoothDevice) {
        this.f4294a = 3;
        this.c = rVar;
        this.f4295b = bluetoothDevice;
    }
}

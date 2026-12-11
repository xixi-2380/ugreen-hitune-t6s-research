package G1;

import Ba.j;
import C4.w;
import D4.k;
import D4.l;
import N1.e;
import Nb.p;
import Ob.g;
import R1.C0245b;
import R1.InterfaceC0244a;
import R1.r;
import R1.s;
import R1.x;
import Z1.m;
import android.app.Application;
import android.bluetooth.BluetoothAdapter;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import androidx.compose.animation.core.AbstractC0374b;
import androidx.compose.animation.core.InterfaceC0379g;
import androidx.compose.foundation.gestures.Q;
import androidx.compose.ui.graphics.C0721d;
import com.airbnb.lottie.n;
import com.airbnb.lottie.network.FileExtension;
import com.aliyun.alink.linkkit.api.LinkKitErrorCode;
import com.doubaosdk.doubaoagentsdk.AiAgentSdk;
import com.doubaosdk.doubaoagentsdk.callback.IConnectCallback;
import com.doubaosdk.doubaoagentsdk.callback.ISend2BtCallback;
import com.google.android.exoplayer2.C1154x;
import com.google.android.exoplayer2.C1155y;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.reflect.v;
import com.iflytek.sparkchain.utils.DataUtil;
import com.jieli.lib.gif.GifError;
import com.quick.qt.commonsdk.statistics.UMErrorCode;
import com.startburst.sdk.api.IAsrCallback;
import com.startburst.sdk.core.auth.callback.TokenReceivedCallback;
import com.startburst.sdk.core.auth.model.GetTokenResponseBean;
import com.swmansion.rnscreens.Y;
import com.topstep.fitcloud.sdk.exception.FcDfuException;
import com.topstep.fitcloud.sdk.v2.model.special.FcPeripheral;
import com.topstep.fitcloud.sdk.v2.ota.FcACKTypeInfo;
import com.yalantis.ucrop.view.CropImageView;
import io.legere.pdfiumandroid.PdfDocument;
import io.legere.pdfiumandroid.PdfiumCore;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipInputStream;
import kotlin.Pair;
import kotlin.collections.t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeTable;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i;
import o0.q;
import org.json.JSONObject;
import p003a4.A;
import p003a4.C0294b;
import p003a4.C0297e;
import p003a4.E;
import p003a4.f;
import p003a4.o;
import p003a4.u;
import p003a4.z;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class d implements j, l, p070f1.a, g, J3.a, TokenReceivedCallback, ISend2BtCallback, s, InterfaceC0244a, p276x2.a, m, bleshadow.dagger.internal.b, androidx.compose.foundation.gestures.snapping.b, q, e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f2105b;

    public /* synthetic */ d(Object obj, int i3) {
        this.f2104a = i3;
        this.f2105b = obj;
    }

    @Override // R1.s
    public r C(x xVar) {
        return new C0245b(0, (AssetManager) this.f2105b, this);
    }

    @Override // D4.l
    public void a(k kVar) {
        kVar.e(((WindowManager) this.f2105b).getDefaultDisplay());
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0182  */
    /* JADX WARN: Code duplicated, block: B:184:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:185:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:205:0x032c  */
    /* JADX WARN: Code duplicated, block: B:235:0x0378  */
    /* JADX WARN: Code duplicated, block: B:236:0x037a  */
    /* JADX WARN: Code duplicated, block: B:385:0x066f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v100 */
    /* JADX WARN: Type inference failed for: r0v129 */
    /* JADX WARN: Type inference failed for: r0v150 */
    /* JADX WARN: Type inference failed for: r0v171 */
    /* JADX WARN: Type inference failed for: r0v181 */
    /* JADX WARN: Type inference failed for: r0v81 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r2v102 */
    /* JADX WARN: Type inference failed for: r2v103 */
    /* JADX WARN: Type inference failed for: r2v109 */
    /* JADX WARN: Type inference failed for: r2v62, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r2v99 */
    /* JADX WARN: Type inference failed for: r4v44, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r4v57 */
    /* JADX WARN: Type inference failed for: r4v58 */
    /* JADX WARN: Type inference failed for: r4v61 */
    /* JADX WARN: Type inference failed for: r4v64 */
    /* JADX WARN: Type inference failed for: r4v65 */
    /* JADX WARN: Type inference failed for: r4v67 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27 */
    @Override // Ob.g
    public void accept(Object obj) {
        A8.a aVar;
        String str;
        String str2;
        byte[] bArr;
        byte[] bArr2;
        ?? r8;
        boolean zContains;
        ?? r5;
        HashSet hashSet;
        A8.b bVar;
        int i3;
        int i10;
        String str3;
        A8.a aVar2 = null;
        int i11 = 3;
        switch (this.f2104a) {
            case 6:
                F8.b it = (F8.b) obj;
                p pVar = (p) this.f2105b;
                h.g(it, "it");
                Ne.b bVar2 = Ne.d.f3853a;
                bVar2.o("Fc#OtaDfuProcess");
                StringBuilder sb2 = new StringBuilder();
                FcACKTypeInfo fcACKTypeInfo = it.f1722a;
                sb2.append(fcACKTypeInfo.name());
                sb2.append('(');
                sb2.append(fcACKTypeInfo.getValue());
                sb2.append(')');
                bVar2.b(sb2.toString(), new Object[0]);
                int i12 = F8.e.f1728a[fcACKTypeInfo.ordinal()];
                if (i12 != 1) {
                    if (i12 == 2) {
                        pVar.onNext(new com.topstep.wearkit.base.download.e(100, Boolean.TRUE));
                        pVar.onComplete();
                        return;
                    } else if (i12 != 3) {
                        pVar.tryOnError(p021b8.c.d(FcDfuException.Companion, fcACKTypeInfo.getValue(), fcACKTypeInfo.name()));
                        return;
                    } else {
                        pVar.onNext(new com.topstep.wearkit.base.download.e(it.f1723b, null));
                        return;
                    }
                }
                return;
            case 10:
                if (((Boolean) obj).booleanValue()) {
                    M8.j jVar = (M8.j) this.f2105b;
                    synchronized (jVar) {
                        try {
                            p019b6.d dVar = jVar.f3452t;
                            if (dVar != null) {
                                Ne.b bVar3 = Ne.d.f3853a;
                                bVar3.o(jVar.f3443i);
                                bVar3.e("_disconnectedCause:%s", jVar.f3451s);
                                if (jVar.f3451s.y()) {
                                    bVar3.o(jVar.f3443i);
                                    bVar3.e("isForeground rxBleDevice{%s}", dVar.f13884a.getAddress());
                                    jVar.x = false;
                                    jVar.e(dVar);
                                } else {
                                    bVar3.o(jVar.f3443i);
                                    bVar3.e("isForeground skip", new Object[0]);
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return;
                }
                return;
            default:
                p149l8.a packet = (p149l8.a) obj;
                h.g(packet, "packet");
                i iVar = ((p034c8.e) this.f2105b).f14175t;
                iVar.getClass();
                byte b10 = packet.f35644a;
                byte b11 = packet.f35645b;
                if (b10 == 2) {
                    if (b11 == 60) {
                        aVar = new A8.a(1, null);
                    } else if (b11 == 81) {
                        aVar = new A8.a(41, null);
                    } else if (b11 == 109) {
                        aVar = new A8.a(42, null);
                    } else if (b11 == 110) {
                        aVar = new A8.a(43, null);
                    } else if (b11 == 120) {
                        aVar = new A8.a(36, null);
                    } else if (b11 == 124) {
                        aVar = new A8.a(2, null);
                    } else if (b11 == -121) {
                        aVar = new A8.a(61, null);
                    } else if (b11 == -110) {
                        byte[] bArr3 = packet.c;
                        if (bArr3 == null || bArr3.length == 0) {
                            aVar2 = null;
                        } else {
                            ?? r3 = bArr3[0] & 255;
                            if (r3 == 1) {
                                aVar = new A8.a(51, null);
                            } else if (r3 == 2) {
                                aVar = new A8.a(52, null);
                            } else if (r3 != 3) {
                                aVar2 = null;
                            } else {
                                iVar.h();
                            }
                        }
                    } else if (b11 == -107) {
                        byte[] bArr4 = packet.c;
                        if (bArr4 != null && bArr4.length != 0) {
                            try {
                                str3 = new String(bArr4, 1, bArr4[0] & 255, kotlin.text.c.f35000a);
                            } catch (Exception e10) {
                                Ne.d.f3853a.m(e10);
                                str3 = null;
                            }
                            if (str3 != null && str3.length() != 0) {
                                aVar = new A8.a(12, str3);
                            }
                        }
                        aVar2 = null;
                        break;
                    } else {
                        char c = 6;
                        if (b11 == -124) {
                            byte[] bArr5 = packet.c;
                            if (bArr5 != null && bArr5.length == 6) {
                                String strC = Q8.l.c(bArr5);
                                h.f(strC, "bytes2HexStr(keyData)");
                                String strS0 = kotlin.text.x.s0(strC, " ", ":");
                                if (BluetoothAdapter.checkBluetoothAddress(strS0)) {
                                    aVar2 = new A8.a(10001, strS0);
                                }
                            }
                        } else if (b11 == -100) {
                            aVar = new A8.a(71, null);
                        } else if (b11 == -86) {
                            aVar = new A8.a(81, null);
                        } else if (b11 == -79) {
                            aVar = new A8.a(82, null);
                        } else if (b11 == -84) {
                            byte[] bArr6 = packet.c;
                            aVar2 = new A8.a(10005, Integer.valueOf((bArr6 == null || bArr6.length == 0) ? 0 : bArr6[0] & 255));
                        } else if (b11 == -66) {
                            byte[] bArr7 = packet.c;
                            if (bArr7 == null || bArr7.length < 2 || (i3 = bArr7[0] & 255) == 0 || bArr7.length < (i10 = i3 + 2)) {
                                bVar = null;
                            } else {
                                Charset charset = kotlin.text.c.f35000a;
                                String str4 = new String(bArr7, 1, i3, charset);
                                int i13 = bArr7[i3 + 1] & 255;
                                if (i13 == 0 || bArr7.length < i10 + i13) {
                                    bVar = null;
                                } else {
                                    bVar = new A8.b(str4, new String(bArr7, i10, i13, charset));
                                }
                            }
                            if (bVar == null) {
                                aVar2 = null;
                            } else {
                                aVar2 = new A8.a(13, bVar);
                            }
                        } else if (b11 == -63) {
                            byte[] bArr8 = packet.c;
                            if (bArr8 == null || bArr8.length == 0 || (bArr8[0] & 255) != 1) {
                                aVar2 = null;
                            } else {
                                aVar = new A8.a(10006, null);
                            }
                        } else if (b11 == -54) {
                            byte[] bArr9 = packet.c;
                            if (bArr9 != null && bArr9.length != 0) {
                                switch (bArr9[0]) {
                                    case 1:
                                        if (bArr9.length >= 5) {
                                            aVar2 = new A8.a(91, new B8.c(bArr9[2] == 1, bArr9[3], bArr9[4]));
                                        }
                                        break;
                                    case 2:
                                        aVar = new A8.a(92, null);
                                        break;
                                    case 3:
                                        aVar = new A8.a(93, null);
                                        break;
                                    case 4:
                                        if (bArr9.length >= 7) {
                                            p289y3.a.h(bArr9, 2, new GregorianCalendar());
                                            byte b12 = bArr9[6];
                                            aVar2 = new A8.a(94, new p304z8.c());
                                        }
                                        break;
                                    case 5:
                                        aVar = new A8.a(3, null);
                                        break;
                                    case 6:
                                        if (bArr9.length >= 5) {
                                            aVar2 = new A8.a(96, new Pair(Integer.valueOf(bArr9[4] & 255), Integer.valueOf((bArr9[3] & 255) | ((bArr9[2] & 255) << 8))));
                                        }
                                        break;
                                    case 7:
                                        aVar = new A8.a(4, null);
                                        break;
                                    case 8:
                                        aVar = new A8.a(95, null);
                                        break;
                                }
                            }
                        } else if (b11 == -47) {
                            byte[] bArr10 = packet.c;
                            if (bArr10 == null || bArr10.length == 0) {
                                aVar2 = null;
                            } else {
                                ?? r10 = bArr10[0] & 255;
                                aVar = r10 != 1 ? r10 != 2 ? new A8.a(102, null) : new A8.a(100, null) : new A8.a(101, null);
                            }
                        } else {
                            if (b11 == -27) {
                                p235s8.q qVar = ((p034c8.e) iVar.f34681a).k;
                                int i14 = qVar.f37682d;
                                byte b13 = (i14 != -1 ? i14 == 1 : p289y3.a.p(qVar.f37680a.f14159a, "android.permission.SEND_SMS") == 0) != false ? (byte) 0 : (byte) -1;
                                int i15 = qVar.f37683e;
                                if (i15 == -1) {
                                    Application application = qVar.f37680a.f14159a;
                                    ?? r11 = p289y3.a.p(application, "android.permission.ACCESS_FINE_LOCATION") == 0;
                                    ?? r12 = p289y3.a.p(application, "android.permission.ACCESS_COARSE_LOCATION") == 0;
                                    if (r11 == true || r12 == true) {
                                        r8 = true;
                                    } else {
                                        r8 = false;
                                    }
                                } else if (i15 == 1) {
                                    r8 = true;
                                } else {
                                    r8 = false;
                                }
                                byte b14 = r8 != false ? (byte) 0 : (byte) -1;
                                int i16 = qVar.f37684f;
                                if (i16 == -1) {
                                    Application context = qVar.f37680a.f14159a;
                                    h.g(context, "context");
                                    Object obj2 = p055e0.l.f30170b;
                                    String string = Settings.Secure.getString(context.getContentResolver(), "enabled_notification_listeners");
                                    synchronized (p055e0.l.f30170b) {
                                        if (string == null) {
                                            hashSet = p055e0.l.f30171d;
                                        } else {
                                            try {
                                                if (!string.equals(p055e0.l.c)) {
                                                    String[] strArrSplit = string.split(":", -1);
                                                    HashSet hashSet2 = new HashSet(strArrSplit.length);
                                                    for (String str5 : strArrSplit) {
                                                        ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str5);
                                                        if (componentNameUnflattenFromString != null) {
                                                            hashSet2.add(componentNameUnflattenFromString.getPackageName());
                                                        }
                                                    }
                                                    p055e0.l.f30171d = hashSet2;
                                                    p055e0.l.c = string;
                                                }
                                                hashSet = p055e0.l.f30171d;
                                            } catch (Throwable th2) {
                                                throw th2;
                                            }
                                        }
                                        break;
                                    }
                                    zContains = hashSet.contains(context.getPackageName());
                                } else {
                                    c = 6;
                                    zContains = i16 == 1;
                                }
                                byte b15 = zContains ? (byte) 0 : (byte) -1;
                                int i17 = qVar.f37685g;
                                if (i17 == -1) {
                                    Application application2 = qVar.f37680a.f14159a;
                                    ?? r13 = p289y3.a.p(application2, "android.permission.READ_CALL_LOG") == 0;
                                    ?? r14 = Build.VERSION.SDK_INT < 31 || p289y3.a.p(application2, "android.permission.READ_PHONE_STATE") == 0;
                                    if (r13 == true && r14 == true) {
                                        r5 = true;
                                    } else {
                                        r5 = false;
                                    }
                                } else if (i17 == 1) {
                                    r5 = true;
                                } else {
                                    r5 = false;
                                }
                                byte b16 = r5 == true ? (byte) 0 : (byte) -1;
                                byte[] bArr11 = new byte[8];
                                bArr11[0] = 0;
                                bArr11[1] = b13;
                                bArr11[2] = 1;
                                bArr11[3] = b14;
                                bArr11[4] = 2;
                                bArr11[5] = b15;
                                bArr11[c] = 3;
                                bArr11[7] = b16;
                                new io.reactivex.rxjava3.internal.operators.completable.a(p058e3.a.b((byte) 2, (byte) -26, bArr11, qVar.f37680a), io.reactivex.rxjava3.internal.functions.c.f32735f, i11).f();
                            } else if (b11 == -28) {
                                byte[] bArr12 = packet.c;
                                if (bArr12 != null && bArr12.length != 0) {
                                    ?? r15 = bArr12[0] & 255;
                                    int i18 = bArr12[1] & 255;
                                    byte[] bArr13 = new byte[i18];
                                    System.arraycopy(bArr12, 2, bArr13, 0, i18);
                                    if (r15 == 1) {
                                        aVar = new A8.a(111, bArr13);
                                    }
                                }
                            } else if (b11 == -45) {
                                aVar = new A8.a(103, null);
                            } else if (b11 == -44) {
                                aVar = new A8.a(104, null);
                            }
                            aVar2 = null;
                        }
                    }
                    aVar2 = aVar;
                } else if (b10 == 4) {
                    if (b11 == 32) {
                        aVar = new A8.a(11, null);
                    } else if (b11 == 70) {
                        aVar = new A8.a(14, null);
                    } else {
                        aVar2 = null;
                    }
                    aVar2 = aVar;
                } else if (b10 == 7) {
                    if (b11 == 1) {
                        aVar = new A8.a(21, null);
                    } else if (b11 == 4) {
                        aVar = new A8.a(22, null);
                    } else if (b11 == 5) {
                        aVar = new A8.a(23, null);
                    } else {
                        if (b11 == 3) {
                            byte[] bArr14 = packet.c;
                            if (bArr14 != null && bArr14.length != 0) {
                                switch ((bArr14[0] & 255) == true ? 1 : 0) {
                                    case 0:
                                    case 1:
                                    case 2:
                                        aVar = new A8.a(31, null);
                                        break;
                                    case 3:
                                        aVar = new A8.a(32, null);
                                        break;
                                    case 4:
                                        aVar = new A8.a(33, null);
                                        break;
                                    case 5:
                                        aVar = new A8.a(34, null);
                                        break;
                                    case 6:
                                        aVar = new A8.a(35, null);
                                        break;
                                }
                            }
                        } else if (b11 == 8 && (bArr2 = packet.c) != null && bArr2.length >= 2) {
                            byte b17 = bArr2[0];
                            FcPeripheral fcPeripheral = FcPeripheral.BLOOD_GLUCOSE_METER;
                            if (b17 == fcPeripheral.getType()) {
                                aVar2 = new A8.a(10002, new D8.a(fcPeripheral, bArr2[1] & 255));
                            }
                        }
                        aVar2 = null;
                    }
                    aVar2 = aVar;
                } else if (b10 == 5) {
                    if (b11 == 68) {
                        byte[] bArr15 = packet.c;
                        if (bArr15 != null && bArr15.length >= 11) {
                            aVar = new A8.a(10003, new p304z8.b((int) (p289y3.a.h(bArr15, 3, (GregorianCalendar) iVar.c.getValue()) / ((long) 1000)), bArr15[2] & 255));
                            aVar2 = aVar;
                        }
                    } else if (b11 == 70 && (bArr = packet.c) != null && bArr.length >= 13) {
                        aVar2 = new A8.a(10004, new p304z8.a((int) (p289y3.a.h(bArr, 0, (GregorianCalendar) iVar.c.getValue()) / ((long) 1000)), Q8.l.d(bArr, 4, 4, true), bArr[12] & 255, Q8.l.d(bArr, 8, 4, true)));
                    }
                    aVar2 = null;
                } else if (b10 != 8) {
                    aVar2 = null;
                } else {
                    if (b11 == 1) {
                        aVar = new A8.a(113, null);
                    } else if (b11 == 4) {
                        aVar = new A8.a(UMErrorCode.E_UM_BE_FILE_OVERSIZE, null);
                    } else if (b11 == 7) {
                        aVar = new A8.a(112, null);
                    } else if (b11 == 13) {
                        aVar2 = new A8.a(GifError.ERR_WRONG_RECORD, packet.c);
                    } else if (b11 == 14) {
                        byte[] bArr16 = packet.c;
                        if (bArr16 == null || bArr16.length == 0) {
                            aVar2 = null;
                        } else {
                            aVar = (bArr16[0] & 255) == 1 ? new A8.a(GifError.ERR_NO_IMAG_DSCR, null) : new A8.a(GifError.ERR_D_NO_COLOR_MAP, null);
                        }
                    } else if (b11 == 43) {
                        Ne.b bVar4 = Ne.d.f3853a;
                        bVar4.o("newSpeechAigcFeature");
                        bVar4.e("KEY_MSG_SPEECH_AIGC_ASR_RECORD", new Object[0]);
                        byte[] bArr17 = packet.c;
                        if (bArr17 == null || bArr17.length == 0) {
                            aVar2 = null;
                        } else {
                            StringBuilder sbM = androidx.media3.common.d.m(bVar4, "newSpeechAigcFeature", "keyData[0].toInt() == ");
                            sbM.append((int) bArr17[0]);
                            bVar4.e(sbM.toString(), new Object[0]);
                            if (bArr17[0] == 1) {
                                bVar4.o("newSpeechAigcFeature");
                                bVar4.e("SPEECH_AIGC_ASR_RECORD_START", new Object[0]);
                                aVar = new A8.a(118, null);
                            } else {
                                aVar = new A8.a(119, null);
                            }
                        }
                    } else if (b11 == 45) {
                        aVar2 = new A8.a(120, packet.c);
                    } else if (b11 == 46) {
                        byte[] bArr18 = packet.c;
                        if (bArr18 == null || bArr18.length == 0) {
                            aVar2 = null;
                        } else {
                            aVar = bArr18[0] == 0 ? new A8.a(121, null) : new A8.a(LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL, null);
                        }
                    } else if (b11 == 48) {
                        byte[] bArr19 = packet.c;
                        if (bArr19 == null || bArr19.length == 0 || bArr19.length < 3) {
                            aVar2 = null;
                        } else {
                            aVar2 = new A8.a(LinkKitErrorCode.ERROR_STATE_LINKKIT_DEINITING, new Pair(Integer.valueOf(bArr19[0]), Integer.valueOf((bArr19[2] & 255) | ((bArr19[1] & 255) << 8))));
                        }
                    } else if (b11 == 108) {
                        byte[] bArr20 = packet.c;
                        if (bArr20 == null || bArr20.length == 0 || bArr20.length < 3) {
                            aVar2 = null;
                        } else {
                            aVar2 = new A8.a(125, new Pair(Integer.valueOf(bArr20[0]), Integer.valueOf((bArr20[2] & 255) | ((bArr20[1] & 255) << 8))));
                        }
                    } else {
                        if (b11 == 36) {
                            byte[] bArr21 = packet.c;
                            if (bArr21 != null && bArr21.length != 0) {
                                int i19 = bArr21[0] + 1;
                                String str6 = new String(kotlin.collections.p.m0(1, i19, bArr21), kotlin.text.c.f35000a);
                                byte b18 = bArr21.length > i19 ? bArr21[i19] : (byte) 1;
                                if (b18 == 2) {
                                    str = "1838881893095685";
                                    str2 = "$2y$10$3gz0x7kLSPr0SHr.e91uP.pCzJVdVCAP1TBDIn98SV88Myk9NC.0C";
                                } else if (b18 != 3) {
                                    str = "1807982388744628";
                                    str2 = "$2y$10$DyjhswbZ6Z0jOuFbpv7kWuY/OMCWIv4l5F4L/.wbYeMrrECTc97bq";
                                } else {
                                    str = "1849025995375944";
                                    str2 = "$2y$10$DA3B/xaiySNa4EBm8Hx7ieVMK4hndiIq2zzXptx/p3q447iJ37gPu";
                                }
                                ExecutorService executorService = H8.a.f2507a;
                                String string2 = new JSONObject().put("client_id", str).put("client_secret", str2).put("device_id", str6).toString();
                                h.f(string2, "JSONObject()\n           …              .toString()");
                                H8.a.f2507a.execute(new A0.a(new Y(iVar, 25), string2, 10));
                            }
                        } else if (b11 == 38) {
                            ((p034c8.e) iVar.f34681a).k.f37680a.a(new E8.l());
                        } else if (b11 == 39) {
                            aVar2 = new A8.a(116, packet.c);
                        } else if (b11 == 40) {
                            aVar2 = new A8.a(117, packet.c);
                        } else if (b11 == 55) {
                            aVar2 = new A8.a(124, packet.c);
                        } else if (b11 == 54) {
                            aVar = new A8.a(GifError.ERR_D_DATA_TOO_BIG, null);
                        } else if (b11 == 69) {
                            aVar = new A8.a(44, null);
                        } else if (b11 == 87) {
                            aVar2 = new A8.a(10007, packet.c);
                        } else if (b11 == 92) {
                            aVar2 = new A8.a(10008, packet.c);
                        } else if (b11 == 97) {
                            aVar2 = new A8.a(10009, packet.c);
                        } else if (b11 == 100) {
                            aVar2 = new A8.a(10010, packet.c);
                        } else if (b11 == 107) {
                            aVar2 = new A8.a(10011, packet.c);
                        } else if (b11 == 110) {
                            byte[] bArr22 = packet.c;
                            aVar2 = new A8.a(10012, Integer.valueOf((bArr22 == null || bArr22.length == 0) ? 0 : bArr22[0] & 255));
                        } else if (b11 == 114) {
                            aVar = new A8.a(126, null);
                        } else if (b11 == 121) {
                            aVar = new A8.a(129, null);
                        } else if (b11 == 116) {
                            aVar = new A8.a(127, null);
                        } else if (b11 == 119) {
                            byte[] bArr23 = packet.c;
                            aVar2 = new A8.a(128, Integer.valueOf((bArr23 == null || bArr23.length == 0) ? 0 : bArr23[0] & 255));
                        } else if (b11 == -127) {
                            byte[] bArr24 = packet.c;
                            if (bArr24 != null && bArr24.length == 5) {
                                aVar2 = new A8.a(130, new D8.b(bArr24[0] & 255, ((bArr24[1] & 255) << 8) | (bArr24[2] & 255), bArr24[3] & 255, bArr24[4] & 255));
                            }
                        } else if (b11 == 120) {
                            byte[] bArr25 = packet.c;
                            aVar2 = new A8.a(128, Integer.valueOf((bArr25 == null || bArr25.length == 0) ? 0 : bArr25[0] & 255));
                        }
                        aVar2 = null;
                    }
                    aVar2 = aVar;
                }
                if (aVar2 != null) {
                    ((p034c8.e) this.f2105b).c.onNext(aVar2);
                    return;
                }
                return;
        }
    }

    @Override // Ba.j
    public void c() {
        switch (this.f2104a) {
            case 2:
                Ba.c cVar = (Ba.c) ((Ba.b) this.f2105b).f376b;
                ((Ba.b) ((Ba.e) cVar.f378b).f384e).removeMessages(1006);
                ((Ba.b) ((Ba.e) cVar.f378b).f384e).sendEmptyMessageDelayed(1006, 60000L);
                break;
            default:
                if (Ee.a.a() != null) {
                    Ee.a.a().e();
                }
                IAsrCallback iAsrCallback = (IAsrCallback) this.f2105b;
                if (iAsrCallback != null) {
                    iAsrCallback.onStop("");
                }
                break;
        }
    }

    @Override // N1.e
    public void d(byte[] bArr, Object obj, MessageDigest messageDigest) {
        Long l3 = (Long) obj;
        messageDigest.update(bArr);
        synchronized (((ByteBuffer) this.f2105b)) {
            ((ByteBuffer) this.f2105b).position(0);
            messageDigest.update(((ByteBuffer) this.f2105b).putLong(l3.longValue()).array());
        }
    }

    @Override // androidx.compose.foundation.gestures.snapping.b
    public Object e(Q q3, Float f10, Float f11, Function1 function1, Continuation continuation) {
        float fFloatValue = f10.floatValue();
        float fFloatValue2 = f11.floatValue();
        Object objB = androidx.compose.foundation.gestures.snapping.d.b(q3, Math.signum(fFloatValue2) * Math.abs(fFloatValue), fFloatValue, AbstractC0374b.b(28, CropImageView.DEFAULT_ASPECT_RATIO, fFloatValue2), (InterfaceC0379g) this.f2105b, function1, (ContinuationImpl) continuation);
        return objB == CoroutineSingletons.COROUTINE_SUSPENDED ? objB : (androidx.compose.foundation.gestures.snapping.a) objB;
    }

    @Override // p276x2.a
    public void f(p276x2.e reference, Throwable th) {
        ((p192p2.c) this.f2105b).getClass();
        h.g(reference, "reference");
        Object objA = reference.a();
        p252u2.a.v("Fresco", "Finalized without closing: %x %x (type = %s).\nStack:\n%s", Integer.valueOf(System.identityHashCode(this)), Integer.valueOf(System.identityHashCode(reference)), objA != null ? objA.getClass().getName() : "<value is null>", th == null ? "" : Log.getStackTraceString(th));
    }

    @Override // p276x2.a
    public void g() {
        ((p192p2.c) this.f2105b).getClass();
    }

    @Override // p123j1.a
    public Object get() {
        Context context = (Context) ((p123j1.a) this.f2105b).get();
        boolean z10 = false;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 4096);
            int i3 = 0;
            while (true) {
                String[] strArr = packageInfo.requestedPermissions;
                if (i3 < strArr.length) {
                    if ("android.permission.BLUETOOTH_SCAN".equals(strArr[i3])) {
                        if ((packageInfo.requestedPermissionsFlags[i3] & DataUtil.SIZE_64K) == 0) {
                            break;
                        }
                        z10 = true;
                        break;
                    }
                    i3++;
                } else {
                    break;
                }
            }
        } catch (PackageManager.NameNotFoundException e10) {
            p019b6.g.b(e10, "Could not find application PackageInfo", new Object[0]);
        }
        return Boolean.valueOf(z10);
    }

    public E h(int i3, com.ugreen.unisdk.h6magic.jl.operate.c cVar) {
        String str = (String) cVar.f29910b;
        if (i3 == 2) {
            return new u(new p003a4.i(new A(l(cVar), 1)));
        }
        if (i3 == 3 || i3 == 4) {
            return new u(new p003a4.s(str));
        }
        if (i3 == 21) {
            return new u(new f());
        }
        if (i3 == 27) {
            return new u(new o(new A(l(cVar), 0), false, false));
        }
        if (i3 == 36) {
            return new u(new p003a4.q(new A(l(cVar), 0)));
        }
        if (i3 == 89) {
            return new u(new f((List) cVar.c));
        }
        if (i3 == 138) {
            return new u(new Ba.a(str));
        }
        if (i3 == 172) {
            return new u(new C0294b(str, 1));
        }
        if (i3 == 257) {
            return new z(new com.google.common.reflect.x("application/vnd.dvb.ait", 9));
        }
        if (i3 != 129) {
            if (i3 == 130) {
                return null;
            }
            if (i3 == 134) {
                return new z(new com.google.common.reflect.x("application/x-scte35", 9));
            }
            if (i3 != 135) {
                switch (i3) {
                    case 15:
                        return new u(new C0297e(false, str));
                    case 16:
                        return new u(new p003a4.l(new A(l(cVar), 1)));
                    case 17:
                        return new u(new p003a4.r(str));
                    default:
                        return null;
                }
            }
        }
        return new u(new C0294b(str, 0));
    }

    public com.airbnb.lottie.A i(Context context, String str, InputStream inputStream, String str2, String str3) {
        com.airbnb.lottie.A aG;
        FileExtension fileExtension;
        b bVar = (b) this.f2105b;
        if (str2 == null) {
            str2 = HttpHeaders.Values.APPLICATION_JSON;
        }
        if (str2.contains("application/zip") || str2.contains("application/x-zip") || str2.contains("application/x-zip-compressed") || str.split("\\?")[0].endsWith(".lottie")) {
            I1.d.a();
            FileExtension fileExtension2 = FileExtension.ZIP;
            aG = str3 != null ? n.g(context, new ZipInputStream(new FileInputStream(bVar.n(str, inputStream, fileExtension2))), str) : n.g(context, new ZipInputStream(inputStream), null);
            fileExtension = fileExtension2;
        } else if (str2.contains("application/gzip") || str2.contains("application/x-gzip") || str.split("\\?")[0].endsWith(".tgs")) {
            I1.d.a();
            fileExtension = FileExtension.GZIP;
            aG = str3 != null ? n.d(new GZIPInputStream(new FileInputStream(bVar.n(str, inputStream, fileExtension))), str) : n.d(new GZIPInputStream(inputStream), null);
        } else {
            I1.d.a();
            fileExtension = FileExtension.JSON;
            aG = str3 != null ? n.d(new FileInputStream(bVar.n(str, inputStream, fileExtension).getAbsolutePath()), str) : n.d(inputStream, null);
        }
        if (str3 != null && aG.f14563a != null) {
            File file = new File(bVar.g(), b.d(str, fileExtension, true));
            File file2 = new File(file.getAbsolutePath().replace(".temp", ""));
            boolean zRenameTo = file.renameTo(file2);
            file2.toString();
            I1.d.a();
            if (!zRenameTo) {
                I1.d.b("Unable to rename cache file " + file.getAbsolutePath() + " to " + file2.getAbsolutePath() + ".");
            }
        }
        return aG;
    }

    @Override // R1.InterfaceC0244a
    public com.bumptech.glide.load.data.e j(AssetManager assetManager, String str) {
        return new com.bumptech.glide.load.data.j(str, 1, assetManager);
    }

    public ProtoBuf$Type k(int i3) {
        return (ProtoBuf$Type) ((List) this.f2105b).get(i3);
    }

    public List l(com.ugreen.unisdk.h6magic.jl.operate.c cVar) {
        String str;
        int i3;
        List list = (ImmutableList) this.f2105b;
        w wVar = new w((byte[]) cVar.f29911d, 0, (byte) 0);
        while (wVar.b() > 0) {
            int iQ = wVar.q();
            int iQ2 = wVar.c + wVar.q();
            if (iQ == 134) {
                ArrayList arrayList = new ArrayList();
                int iQ3 = wVar.q() & 31;
                for (int i10 = 0; i10 < iQ3; i10++) {
                    String strO = wVar.o(3, com.google.common.base.h.c);
                    int iQ4 = wVar.q();
                    boolean z10 = (iQ4 & 128) != 0;
                    if (z10) {
                        i3 = iQ4 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i3 = 1;
                    }
                    byte bQ = (byte) wVar.q();
                    wVar.B(1);
                    List listSingletonList = z10 ? Collections.singletonList((bQ & 64) != 0 ? new byte[]{1} : new byte[]{0}) : null;
                    C1154x c1154x = new C1154x();
                    c1154x.k = str;
                    c1154x.c = strO;
                    c1154x.f20932C = i3;
                    c1154x.f20943m = listSingletonList;
                    arrayList.add(new C1155y(c1154x));
                }
                list = arrayList;
            }
            wVar.A(iQ2);
        }
        return list;
    }

    public Type m(TypeVariable typeVariable, com.google.common.reflect.f fVar) {
        Type type = (Type) ((ImmutableMap) this.f2105b).get(new com.google.common.reflect.g(typeVariable));
        if (type != null) {
            return new com.google.common.reflect.j(fVar).b(type);
        }
        Type[] bounds = typeVariable.getBounds();
        if (bounds.length != 0) {
            Type[] typeArrC = new com.google.common.reflect.j(fVar).c(bounds);
            if (!v.f22062a || !Arrays.equals(bounds, typeArrC)) {
                return com.google.common.reflect.z.e(typeVariable.getGenericDeclaration(), typeVariable.getName(), typeArrC);
            }
        }
        return typeVariable;
    }

    @Override // p070f1.a
    public void onFileSaved(String str) {
        p169n2.a.a("onFileSaved ==> " + str);
        IAsrCallback iAsrCallback = (IAsrCallback) this.f2105b;
        if (iAsrCallback != null) {
            iAsrCallback.onFileSaved(str);
        }
    }

    @Override // com.doubaosdk.doubaoagentsdk.callback.ISend2BtCallback
    public void onSendFailed(String str, int i3) {
        ((Oe.a) this.f2105b).onFgsCheckFailed("send FGS_MSG_TYPE_START_LP_AUTH_REQ failed", 0);
    }

    @Override // com.doubaosdk.doubaoagentsdk.callback.ISend2BtCallback
    public void onSendSuccess() {
        p169n2.a.b("DefaultDataHandler", "check FGS send success...");
    }

    @Override // com.startburst.sdk.core.auth.callback.TokenReceivedCallback
    public void onTokenReceived(GetTokenResponseBean getTokenResponseBean) {
        p169n2.a.b("AliLpImpl", "getTokenInfo = " + getTokenResponseBean.toString());
        if (TextUtils.isEmpty(getTokenResponseBean.getToken())) {
            return;
        }
        Oe.b.f3952n = getTokenResponseBean.getAppId();
        Oe.b.k = getTokenResponseBean.getToken();
        Oe.b.f3951m = getTokenResponseBean.getExpireTime();
        AiAgentSdk.getInstance().getAgent().getSignByTokenFromDevice(getTokenResponseBean.getToken(), String.valueOf(System.currentTimeMillis()), getTokenResponseBean.getAppId());
    }

    @Override // com.startburst.sdk.core.auth.callback.TokenReceivedCallback
    public void onTokenReceivedFailed(int i3, String str) {
        Iterator it = ((ArrayList) ((Oe.b) this.f2105b).c).iterator();
        while (it.hasNext()) {
            ((IConnectCallback) it.next()).onIotConnectFailure(str, i3);
        }
    }

    @Override // p070f1.a
    public void onVoiceRecord(byte[] bArr) {
        IAsrCallback iAsrCallback = (IAsrCallback) this.f2105b;
        if (iAsrCallback != null) {
            iAsrCallback.onVoiceRecord(bArr);
        }
        if (Ee.a.a() != null) {
            p169n2.a.a("send data..." + bArr.length);
            Ee.a.a().d(bArr);
        }
        int length = bArr.length;
        if (bArr.length < 2) {
            return;
        }
        int length2 = bArr.length / 2;
        float[] fArr = new float[length2];
        for (int i3 = 0; i3 < length2; i3++) {
            int i10 = i3 * 2;
            fArr[i3] = Math.abs((int) ((short) ((bArr[i10] & 255) | (bArr[i10 + 1] << 8)))) / 32768.0f;
        }
        float[][] fArr2 = {p289y3.a.e(fArr, length)};
        if (iAsrCallback != null) {
            iAsrCallback.onIntensityData(1, fArr2);
        }
    }

    @Override // o0.q
    public boolean perform(View view, o0.i iVar) {
        androidx.drawerlayout.widget.h hVar = (androidx.drawerlayout.widget.h) this.f2105b;
        if (!hVar.isDrawerOpen(view) || hVar.getDrawerLockMode(view) == 2) {
            return false;
        }
        hVar.closeDrawer(view);
        return true;
    }

    @Override // J3.a
    public PdfDocument r(Context context, PdfiumCore pdfiumCore, String str) throws IOException {
        InputStream inputStream = (InputStream) this.f2105b;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[4096];
        while (true) {
            int i3 = inputStream.read(bArr);
            if (-1 == i3) {
                return pdfiumCore.newDocument(byteArrayOutputStream.toByteArray(), str);
            }
            byteArrayOutputStream.write(bArr, 0, i3);
        }
    }

    public String toString() {
        switch (this.f2104a) {
            case 18:
                return super.toString() + "{fragment=" + ((Z1.k) this.f2105b) + "}";
            default:
                return super.toString();
        }
    }

    public d(ProtoBuf$TypeTable protoBuf$TypeTable) {
        this.f2104a = 4;
        List<ProtoBuf$Type> typeList = protoBuf$TypeTable.getTypeList();
        if (protoBuf$TypeTable.hasFirstNullable()) {
            int firstNullable = protoBuf$TypeTable.getFirstNullable();
            List<ProtoBuf$Type> typeList2 = protoBuf$TypeTable.getTypeList();
            h.f(typeList2, "getTypeList(...)");
            ArrayList arrayList = new ArrayList(kotlin.collections.u.h0(typeList2));
            int i3 = 0;
            for (Object obj : typeList2) {
                int i10 = i3 + 1;
                if (i3 < 0) {
                    t.g0();
                    throw null;
                }
                ProtoBuf$Type protoBuf$TypeD = (ProtoBuf$Type) obj;
                if (i3 >= firstNullable) {
                    kotlin.reflect.jvm.internal.impl.metadata.t builder = protoBuf$TypeD.toBuilder();
                    builder.f34414d |= 2;
                    builder.f34416f = true;
                    protoBuf$TypeD = builder.d();
                    if (!protoBuf$TypeD.isInitialized()) {
                        throw new UninitializedMessageException(protoBuf$TypeD);
                    }
                }
                arrayList.add(protoBuf$TypeD);
                i3 = i10;
            }
            typeList = arrayList;
        }
        h.f(typeList, "run(...)");
        this.f2105b = typeList;
    }

    public d(b bVar) {
        this.f2104a = 27;
        this.f2105b = Collections.unmodifiableMap(new HashMap((HashMap) bVar.f2102b));
    }

    @Override // D4.l
    public void b() {
    }

    public d(b bVar, p192p2.c cVar) {
        this.f2104a = 0;
        this.f2105b = bVar;
    }

    public d(int i3) {
        this.f2104a = i3;
        switch (i3) {
            case 8:
                break;
            case 14:
                this.f2105b = new R1.o(500L);
                break;
            case 17:
                this.f2105b = new w2.c(6);
                break;
            case 21:
                this.f2105b = ImmutableList.of();
                break;
            case 23:
                this.f2105b = new C0721d();
                break;
            case 28:
                this.f2105b = ByteBuffer.allocate(8);
                break;
            case 29:
                this.f2105b = ImmutableMap.of();
                break;
            default:
                this.f2105b = A5.a.f117e;
                break;
        }
    }
}

package p107i;

import C4.AbstractC0166a;
import C4.G;
import C4.q;
import Nb.InterfaceC0243c;
import Ne.d;
import Ob.g;
import Q8.l;
import R3.j;
import android.bluetooth.BluetoothGattCharacteristic;
import android.content.ClipDescription;
import android.content.Context;
import android.location.LocationManager;
import android.net.Uri;
import android.view.View;
import androidx.fragment.app.H;
import androidx.p011lifecycle.Lifecycle$State;
import com.google.android.exoplayer2.AbstractC1141j;
import com.google.android.exoplayer2.source.UnrecognizedInputFormatException;
import com.google.common.base.B;
import com.google.zxing.FormatException;
import com.google.zxing.common.CharacterSetECI;
import com.polidea.rxandroidble3.NotificationSetupMode;
import com.topstep.fitcloud.sdk.v2.features.builtin.preview.PreviewFeature;
import io.mimi.sdk.core.internal.usecase.w;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import io.reactivex.rxjava3.internal.functions.c;
import java.io.EOFException;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.load.java.z;
import kotlin.reflect.y;
import p015b1.a;
import p089gc.b;
import p119ic.i;
import p146l4.A;
import p190p0.f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class J implements InterfaceC0243c, f, g, b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static J f30878e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f30880b;
    public Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f30881d;

    public /* synthetic */ J(int i3, Object obj, Object obj2, Object obj3) {
        this.f30879a = i3;
        this.f30880b = obj;
        this.c = obj2;
        this.f30881d = obj3;
    }

    @Override // p190p0.f
    public Object a() {
        return null;
    }

    @Override // Ob.g
    public void accept(Object obj) {
        BluetoothGattCharacteristic notify = (BluetoothGattCharacteristic) obj;
        h.g(notify, "notify");
        PreviewFeature previewFeature = (PreviewFeature) this.c;
        previewFeature.writeDataDisposable = ((p115i8.b) this.f30881d).f31127a.b(notify, NotificationSetupMode.COMPAT).q(p271w8.b.f38197e).n(new z(24, previewFeature, (Context) this.f30880b), new com.ugreen.unisdk.h6magic.utlis.g(notify, 20), c.c);
    }

    @Override // p190p0.f
    public Uri b() {
        return (Uri) this.f30880b;
    }

    @Override // p190p0.f
    public Uri d() {
        return (Uri) this.f30881d;
    }

    public void e(String str, boolean z10) {
        f(String.valueOf(z10), str);
    }

    public void f(Object obj, String str) {
        p082g1.c cVar = new p082g1.c();
        ((p082g1.c) this.f30881d).c = cVar;
        this.f30881d = cVar;
        cVar.f30465b = obj;
        cVar.f30464a = str;
    }

    public void g(char c) {
        ((StringBuilder) this.f30880b).append((char) (c & 255));
    }

    @Override // p190p0.f
    public ClipDescription getDescription() {
        return (ClipDescription) this.c;
    }

    @Override // p089gc.b
    public /* bridge */ /* synthetic */ Object getValue(Object obj, y yVar) {
        throw null;
    }

    public void h(int i3) throws FormatException {
        j();
        CharacterSetECI characterSetECIByValue = CharacterSetECI.getCharacterSetECIByValue(i3);
        if (characterSetECIByValue == null) {
            throw FormatException.getFormatInstance();
        }
        this.f30881d = characterSetECIByValue.getCharset();
    }

    public void i(byte[] bArr) {
        ArrayList arrayList;
        if (Arrays.equals((byte[]) this.f30880b, bArr)) {
            return;
        }
        this.f30880b = bArr;
        this.f30881d = null;
        if (bArr != null) {
            d.f3853a.e(l.c(bArr), new Object[0]);
            int length = bArr.length / 3;
            for (int i3 = 0; i3 < length; i3++) {
                int i10 = i3 * 3;
                int i11 = bArr[i10] & 255;
                int i12 = i10 + 1;
                int iD = l.d(bArr, i12, 2, true);
                if (i11 == 1) {
                    Math.min(iD - 13, 499);
                } else if (i11 != 2 && i11 != 3 && i11 != 4 && i11 != 5 && i11 != 6 && i11 != 7 && i11 != 8 && i11 != 9 && i11 != 10) {
                    if (11 <= i11 && i11 < 27) {
                        if (i11 == 11) {
                            arrayList = new ArrayList();
                            this.f30881d = arrayList;
                        } else {
                            arrayList = (ArrayList) this.f30881d;
                        }
                        if (arrayList != null) {
                            arrayList.add(Byte.valueOf(bArr[i12]));
                            arrayList.add(Byte.valueOf(bArr[i10 + 2]));
                        }
                    } else if (i11 != 27 && i11 != 29 && i11 == 31) {
                        this.c = Integer.valueOf(iD);
                    }
                }
            }
        }
    }

    public void j() {
        Charset charset = (Charset) this.f30881d;
        Charset charset2 = StandardCharsets.ISO_8859_1;
        if (charset.equals(charset2)) {
            if (((StringBuilder) this.f30880b).length() > 0) {
                StringBuilder sb2 = (StringBuilder) this.c;
                if (sb2 == null) {
                    this.c = (StringBuilder) this.f30880b;
                    this.f30880b = new StringBuilder();
                    return;
                } else {
                    sb2.append((CharSequence) this.f30880b);
                    this.f30880b = new StringBuilder();
                    return;
                }
            }
            return;
        }
        if (((StringBuilder) this.f30880b).length() > 0) {
            byte[] bytes = ((StringBuilder) this.f30880b).toString().getBytes(charset2);
            this.f30880b = new StringBuilder();
            StringBuilder sb3 = (StringBuilder) this.c;
            if (sb3 == null) {
                this.c = new StringBuilder(new String(bytes, (Charset) this.f30881d));
            } else {
                sb3.append(new String(bytes, (Charset) this.f30881d));
            }
        }
    }

    public a k(H thisRef, y property) {
        h.g(thisRef, "thisRef");
        h.g(property, "property");
        a aVar = (a) this.f30881d;
        if (aVar != null) {
            return aVar;
        }
        if (!((H) this.f30880b).getViewLifecycleOwner().getLifecycle().b().isAtLeast(Lifecycle$State.INITIALIZED)) {
            throw new IllegalStateException("Should not attempt to get bindings when Fragment views are destroyed.");
        }
        Function1 function1 = (Function1) this.c;
        View viewRequireView = thisRef.requireView();
        h.f(viewRequireView, "thisRef.requireView()");
        a aVar2 = (a) function1.invoke(viewRequireView);
        this.f30881d = aVar2;
        return aVar2;
    }

    /* JADX WARN: Code duplicated, block: B:152:0x01f6 A[Catch: all -> 0x01fa, TRY_ENTER, TryCatch #2 {all -> 0x01fa, blocks: (B:7:0x001c, B:9:0x0030, B:12:0x0037, B:152:0x01f6, B:155:0x01fd, B:158:0x0205, B:159:0x0208, B:161:0x020d, B:164:0x0213, B:165:0x0216, B:166:0x0219, B:17:0x0045), top: B:217:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:161:0x020d A[Catch: all -> 0x01fa, TryCatch #2 {all -> 0x01fa, blocks: (B:7:0x001c, B:9:0x0030, B:12:0x0037, B:152:0x01f6, B:155:0x01fd, B:158:0x0205, B:159:0x0208, B:161:0x020d, B:164:0x0213, B:165:0x0216, B:166:0x0219, B:17:0x0045), top: B:217:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:186:0x0251  */
    /* JADX WARN: Code duplicated, block: B:204:0x0282  */
    /* JADX WARN: Code duplicated, block: B:207:0x028e  */
    /* JADX WARN: Code duplicated, block: B:209:0x029f  */
    /* JADX WARN: Code duplicated, block: B:229:0x02a4 A[SYNTHETIC] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void l(B4.l lVar, Uri uri, Map map, long j, long j2, A a2) throws UnrecognizedInputFormatException {
        int i3;
        boolean z10;
        int i10;
        int iP;
        int[] iArr;
        int i11;
        j[] jVarArr;
        StringBuilder sb2;
        int i12;
        R3.g gVar = new R3.g(lVar, j, j2);
        this.f30881d = gVar;
        if (((j) this.c) != null) {
            return;
        }
        synchronized (((R3.h) this.f30880b)) {
            try {
                ArrayList arrayList = new ArrayList(14);
                List list = (List) map.get("Content-Type");
                String str = (list == null || list.isEmpty()) ? null : (String) list.get(0);
                z10 = true;
                if (str != null) {
                    ArrayList arrayList2 = q.f620a;
                    byte b10 = 2;
                    switch (str) {
                        case "audio/x-flac":
                            str = "audio/flac";
                            break;
                        case "audio/x-wav":
                            str = "audio/wav";
                            break;
                        case "audio/mp3":
                            str = "audio/mpeg";
                            break;
                    }
                    i10 = 13;
                    switch (str.hashCode()) {
                        case -2123537834:
                            b10 = str.equals("audio/eac3-joc") ? (byte) 0 : (byte) -1;
                            break;
                        case -1662384011:
                            b10 = str.equals("video/mp2p") ? (byte) 1 : (byte) -1;
                            break;
                        case -1662384007:
                            if (!str.equals("video/mp2t")) {
                                b10 = -1;
                            }
                            break;
                        case -1662095187:
                            b10 = str.equals("video/webm") ? (byte) 3 : (byte) -1;
                            break;
                        case -1606874997:
                            b10 = str.equals("audio/amr-wb") ? (byte) 4 : (byte) -1;
                            break;
                        case -1487394660:
                            b10 = str.equals("image/jpeg") ? (byte) 5 : (byte) -1;
                            break;
                        case -1248337486:
                            b10 = str.equals("application/mp4") ? (byte) 6 : (byte) -1;
                            break;
                        case -1004728940:
                            b10 = str.equals("text/vtt") ? (byte) 7 : (byte) -1;
                            break;
                        case -387023398:
                            b10 = str.equals("audio/x-matroska") ? (byte) 8 : (byte) -1;
                            break;
                        case -43467528:
                            b10 = str.equals("application/webm") ? (byte) 9 : (byte) -1;
                            break;
                        case 13915911:
                            b10 = str.equals("video/x-flv") ? (byte) 10 : (byte) -1;
                            break;
                        case 187078296:
                            b10 = str.equals("audio/ac3") ? (byte) 11 : (byte) -1;
                            break;
                        case 187078297:
                            b10 = str.equals("audio/ac4") ? (byte) 12 : (byte) -1;
                            break;
                        case 187078669:
                            b10 = str.equals("audio/amr") ? (byte) 13 : (byte) -1;
                            break;
                        case 187090232:
                            b10 = str.equals("audio/mp4") ? (byte) 14 : (byte) -1;
                            break;
                        case 187091926:
                            b10 = str.equals("audio/ogg") ? (byte) 15 : (byte) -1;
                            break;
                        case 187099443:
                            b10 = str.equals("audio/wav") ? (byte) 16 : (byte) -1;
                            break;
                        case 1331848029:
                            b10 = str.equals("video/mp4") ? (byte) 17 : (byte) -1;
                            break;
                        case 1503095341:
                            b10 = str.equals("audio/3gpp") ? (byte) 18 : (byte) -1;
                            break;
                        case 1504578661:
                            b10 = str.equals("audio/eac3") ? (byte) 19 : (byte) -1;
                            break;
                        case 1504619009:
                            b10 = str.equals("audio/flac") ? (byte) 20 : (byte) -1;
                            break;
                        case 1504831518:
                            b10 = str.equals("audio/mpeg") ? (byte) 21 : (byte) -1;
                            break;
                        case 1505118770:
                            b10 = str.equals("audio/webm") ? (byte) 22 : (byte) -1;
                            break;
                        case 2039520277:
                            b10 = str.equals("video/x-matroska") ? BinaryMemcacheOpcodes.QUITQ : (byte) -1;
                            break;
                        default:
                            b10 = -1;
                            break;
                    }
                    switch (b10) {
                        case 0:
                        case 11:
                        case 19:
                            i10 = 0;
                            break;
                        case 1:
                            i10 = 10;
                            break;
                        case 2:
                            i10 = 11;
                            break;
                        case 3:
                        case 8:
                        case 9:
                        case 22:
                        case 23:
                            i10 = 6;
                            break;
                        case 4:
                        case 13:
                        case 18:
                            i10 = 3;
                            break;
                        case 5:
                            i10 = 14;
                            break;
                        case 6:
                        case 14:
                        case 17:
                            i10 = 8;
                            break;
                        case 10:
                            i10 = 5;
                            break;
                        case 12:
                            i10 = 1;
                            break;
                        case 15:
                            i10 = 9;
                            break;
                        case 16:
                            i10 = 12;
                            break;
                        case 20:
                            i10 = 4;
                            break;
                        case 21:
                            i10 = 7;
                            break;
                    }
                    if (i10 != -1) {
                        R3.h.a(i10, arrayList);
                    }
                    iP = AbstractC0166a.p(uri);
                    if (iP != -1 && iP != i10) {
                        R3.h.a(iP, arrayList);
                    }
                    iArr = R3.h.f4465a;
                    for (i11 = 0; i11 < 14; i11++) {
                        i12 = iArr[i11];
                        if (i12 == i10 && i12 != iP) {
                            R3.h.a(i12, arrayList);
                        }
                    }
                    jVarArr = (j[]) arrayList.toArray(new j[arrayList.size()]);
                }
                i10 = -1;
                if (i10 != -1) {
                    R3.h.a(i10, arrayList);
                }
                iP = AbstractC0166a.p(uri);
                if (iP != -1) {
                    R3.h.a(iP, arrayList);
                }
                iArr = R3.h.f4465a;
                while (i11 < 14) {
                    i12 = iArr[i11];
                    if (i12 == i10) {
                    }
                }
                jVarArr = (j[]) arrayList.toArray(new j[arrayList.size()]);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (jVarArr.length == 1) {
            this.c = jVarArr[0];
        } else {
            for (j jVar : jVarArr) {
                try {
                    if (jVar.g(gVar)) {
                        this.c = jVar;
                        gVar.f4463f = 0;
                        if (((j) this.c) == null) {
                            int i13 = G.f575a;
                            sb2 = new StringBuilder();
                            for (i3 = 0; i3 < jVarArr.length; i3++) {
                                sb2.append(jVarArr[i3].getClass().getSimpleName());
                                if (i3 < jVarArr.length - 1) {
                                    sb2.append(", ");
                                }
                            }
                            String string = sb2.toString();
                            StringBuilder sb3 = new StringBuilder(AbstractC1141j.b(58, string));
                            sb3.append("None of the available extractors (");
                            sb3.append(string);
                            sb3.append(") could read the stream.");
                            throw new UnrecognizedInputFormatException(sb3.toString(), uri);
                        }
                    } else {
                        boolean z11 = ((j) this.c) != null || gVar.f4461d == j;
                        AbstractC0166a.i(z11);
                        gVar.f4463f = 0;
                    }
                } catch (EOFException unused) {
                    if (((j) this.c) != null || gVar.f4461d == j) {
                    }
                } catch (Throwable th2) {
                    if (((j) this.c) == null && gVar.f4461d != j) {
                        z10 = false;
                    }
                    AbstractC0166a.i(z10);
                    gVar.f4463f = 0;
                    throw th2;
                }
                AbstractC0166a.i(z11);
                gVar.f4463f = 0;
            }
            if (((j) this.c) == null) {
                int i14 = G.f575a;
                sb2 = new StringBuilder();
                while (i3 < jVarArr.length) {
                    sb2.append(jVarArr[i3].getClass().getSimpleName());
                    if (i3 < jVarArr.length - 1) {
                        sb2.append(", ");
                    }
                }
                String string2 = sb2.toString();
                StringBuilder sb4 = new StringBuilder(AbstractC1141j.b(58, string2));
                sb4.append("None of the available extractors (");
                sb4.append(string2);
                sb4.append(") could read the stream.");
                throw new UnrecognizedInputFormatException(sb4.toString(), uri);
            }
        }
        ((j) this.c).a(a2);
    }

    @Override // Nb.InterfaceC0243c
    public void onComplete() {
        if (((AtomicBoolean) this.c).compareAndSet(false, true)) {
            ((io.reactivex.rxjava3.disposables.a) this.f30880b).dispose();
            ((InterfaceC0243c) this.f30881d).onComplete();
        }
    }

    @Override // Nb.InterfaceC0243c
    public void onError(Throwable th) {
        if (!((AtomicBoolean) this.c).compareAndSet(false, true)) {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
        } else {
            ((io.reactivex.rxjava3.disposables.a) this.f30880b).dispose();
            ((InterfaceC0243c) this.f30881d).onError(th);
        }
    }

    @Override // Nb.InterfaceC0243c
    public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        ((io.reactivex.rxjava3.disposables.a) this.f30880b).b(bVar);
    }

    public String toString() {
        switch (this.f30879a) {
            case 8:
                j();
                StringBuilder sb2 = (StringBuilder) this.c;
                return sb2 == null ? "" : sb2.toString();
            case 9:
            default:
                return super.toString();
            case 10:
                StringBuilder sb3 = new StringBuilder(32);
                sb3.append((String) this.f30880b);
                sb3.append('{');
                p082g1.c cVar = (p082g1.c) ((p082g1.c) this.c).c;
                String str = "";
                while (cVar != null) {
                    Object obj = cVar.f30465b;
                    sb3.append(str);
                    String str2 = (String) cVar.f30464a;
                    if (str2 != null) {
                        sb3.append(str2);
                        sb3.append('=');
                    }
                    if (obj == null || !obj.getClass().isArray()) {
                        sb3.append(obj);
                    } else {
                        String strDeepToString = Arrays.deepToString(new Object[]{obj});
                        sb3.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                    }
                    cVar = (p082g1.c) cVar.c;
                    str = ", ";
                }
                sb3.append('}');
                return sb3.toString();
        }
    }

    public J(PreviewFeature previewFeature, p115i8.b bVar, Context context) {
        this.f30879a = 12;
        this.c = previewFeature;
        this.f30881d = bVar;
        this.f30880b = context;
    }

    public J(io.mimi.sdk.core.internal.user.b userRepository, w loadLatestTestResultsUseCase) {
        this.f30879a = 3;
        h.g(userRepository, "userRepository");
        h.g(loadLatestTestResultsUseCase, "loadLatestTestResultsUseCase");
        this.f30880b = userRepository;
        this.c = loadLatestTestResultsUseCase;
    }

    public J(io.mimi.sdk.core.internal.user.b userRepository, io.mimi.sdk.core.internal.group.b groupRepository) {
        this.f30879a = 1;
        h.g(userRepository, "userRepository");
        h.g(groupRepository, "groupRepository");
        this.f30880b = userRepository;
        this.c = groupRepository;
        this.f30881d = p095h3.d.B(this);
    }

    public J(io.mimi.sdk.core.internal.user.b userRepository, ab.b personalizationRepository) {
        this.f30879a = 2;
        h.g(userRepository, "userRepository");
        h.g(personalizationRepository, "personalizationRepository");
        this.f30880b = userRepository;
        this.c = personalizationRepository;
        this.f30881d = p095h3.d.B(this);
    }

    public J(String str, String str2, String str3) {
        this.f30879a = 11;
        this.f30880b = str;
        this.c = str3 == null ? "" : str3;
        this.f30881d = str2;
    }

    public J(List list) {
        this.f30879a = 14;
        this.f30881d = list;
        this.f30880b = new ArrayList(list.size());
        this.c = new ArrayList(list.size());
        for (int i3 = 0; i3 < list.size(); i3++) {
            ((ArrayList) this.f30880b).add(new p298z1.l((List) ((E1.g) list.get(i3)).f1195b.f158b));
            ((ArrayList) this.c).add(((E1.g) list.get(i3)).c.L0());
        }
    }

    @Override // p190p0.f
    public void c() {
    }

    public J(H fragment, Function1 viewBindingFactory) {
        this.f30879a = 13;
        h.g(fragment, "fragment");
        h.g(viewBindingFactory, "viewBindingFactory");
        this.f30880b = fragment;
        this.c = viewBindingFactory;
        fragment.getLifecycle().a(new p282xa.b(this));
    }

    public J(int i3, byte b10) {
        this.f30879a = i3;
        switch (i3) {
            case 9:
                break;
            default:
                this.f30881d = StandardCharsets.ISO_8859_1;
                this.f30880b = new StringBuilder();
                break;
        }
    }

    public J(int i3) {
        this.f30879a = 8;
        this.f30881d = StandardCharsets.ISO_8859_1;
        this.f30880b = new StringBuilder(i3);
    }

    public J(R3.h hVar) {
        this.f30879a = 6;
        this.f30880b = hVar;
    }

    public J(i argumentRange, List[] listArr, Method method) {
        this.f30879a = 5;
        h.g(argumentRange, "argumentRange");
        this.f30880b = argumentRange;
        this.c = listArr;
        this.f30881d = method;
    }

    public J(Context context, LocationManager locationManager) {
        this.f30879a = 0;
        this.f30881d = new B(1);
        this.f30880b = context;
        this.c = locationManager;
    }

    public J(String str) {
        this.f30879a = 10;
        p082g1.c cVar = new p082g1.c();
        this.c = cVar;
        this.f30881d = cVar;
        this.f30880b = str;
    }
}

package X1;

import C4.E;
import C4.G;
import C4.v;
import C4.w;
import Nb.p;
import Nb.q;
import R3.k;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.os.DeadObjectException;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import androidx.compose.animation.core.r;
import androidx.compose.foundation.layout.C0455f;
import androidx.compose.foundation.lazy.layout.s;
import androidx.compose.foundation.text.C0505l;
import androidx.compose.foundation.text.o;
import androidx.compose.foundation.text2.input.internal.undo.TextDeleteType;
import androidx.compose.foundation.text2.input.internal.undo.TextEditType;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0676f0;
import androidx.compose.runtime.C0682i0;
import androidx.compose.runtime.T;
import androidx.compose.ui.layout.InterfaceC0759p;
import androidx.compose.ui.layout.d0;
import androidx.compose.ui.layout.e0;
import androidx.compose.ui.text.A;
import androidx.compose.ui.text.x;
import androidx.fragment.app.AbstractC0924k0;
import androidx.p011lifecycle.AbstractC0960s;
import androidx.recyclerview.widget.T0;
import com.bumptech.glide.l;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.resource.bitmap.C1040b;
import com.bumptech.glide.load.resource.bitmap.C1042d;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.swmansion.rnscreens.Y;
import io.netty.util.internal.StringUtil;
import java.io.File;
import java.io.IOException;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.xmlpull.v1.XmlPullParserException;
import p003a4.B;
import p003a4.D;
import p003a4.y;
import p003a4.z;
import p071f2.n;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements bleshadow.dagger.internal.b, R3.e, y, e0, androidx.compose.foundation.text2.input.e, androidx.compose.foundation.text2.input.g, androidx.compose.runtime.saveable.j, q, N1.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f5600b;
    public Object c;

    public /* synthetic */ b(int i3, Object obj, Object obj2) {
        this.f5599a = i3;
        this.f5600b = obj;
        this.c = obj2;
    }

    public static boolean C(Bitmap bitmap) {
        if (bitmap == null) {
            return false;
        }
        if (bitmap.isRecycled()) {
            p252u2.a.x("BitmapPoolBackend", "Cannot reuse a recycled bitmap: %s", bitmap);
            return false;
        }
        if (bitmap.isMutable()) {
            return true;
        }
        p252u2.a.x("BitmapPoolBackend", "Cannot reuse an immutable bitmap: %s", bitmap);
        return false;
    }

    public l A(Context context, com.bumptech.glide.b bVar, AbstractC0960s abstractC0960s, AbstractC0924k0 abstractC0924k0, boolean z10) {
        n.a();
        n.a();
        HashMap map = (HashMap) this.f5600b;
        l lVar = (l) map.get(abstractC0960s);
        if (lVar != null) {
            return lVar;
        }
        Z1.g gVar = new Z1.g(abstractC0960s);
        w2.c cVar = (w2.c) this.c;
        p206q2.a aVar = new p206q2.a(this, abstractC0924k0);
        cVar.getClass();
        l lVar2 = new l(bVar, gVar, aVar, context);
        map.put(abstractC0960s, lVar2);
        gVar.f(new Z1.i(this, abstractC0960s));
        if (z10) {
            lVar2.onStart();
        }
        return lVar2;
    }

    public synchronized ArrayList B(Class cls, Class cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it = ((ArrayList) this.f5600b).iterator();
        while (it.hasNext()) {
            List<p016b2.d> list = (List) ((HashMap) this.c).get((String) it.next());
            if (list != null) {
                for (p016b2.d dVar : list) {
                    if ((dVar.f13794a.isAssignableFrom(cls) && cls2.isAssignableFrom(dVar.f13795b)) && !arrayList.contains(dVar.f13795b)) {
                        arrayList.add(dVar.f13795b);
                    }
                }
            }
        }
        return arrayList;
    }

    public void D(int i3, int i10) {
        int[] iArr = (int[]) this.f5600b;
        if (iArr == null || i3 >= iArr.length) {
            return;
        }
        int i11 = i3 + i10;
        v(i11);
        int[] iArr2 = (int[]) this.f5600b;
        System.arraycopy(iArr2, i3, iArr2, i11, (iArr2.length - i3) - i10);
        Arrays.fill((int[]) this.f5600b, i3, i11, -1);
        ArrayList arrayList = (ArrayList) this.c;
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            T0 t3 = (T0) ((ArrayList) this.c).get(size);
            int i12 = t3.f13415a;
            if (i12 >= i3) {
                t3.f13415a = i12 + i10;
            }
        }
    }

    public void E(int i3, int i10) {
        int[] iArr = (int[]) this.f5600b;
        if (iArr == null || i3 >= iArr.length) {
            return;
        }
        int i11 = i3 + i10;
        v(i11);
        int[] iArr2 = (int[]) this.f5600b;
        System.arraycopy(iArr2, i11, iArr2, i3, (iArr2.length - i3) - i10);
        int[] iArr3 = (int[]) this.f5600b;
        Arrays.fill(iArr3, iArr3.length - i10, iArr3.length, -1);
        ArrayList arrayList = (ArrayList) this.c;
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            T0 t3 = (T0) ((ArrayList) this.c).get(size);
            int i12 = t3.f13415a;
            if (i12 >= i3) {
                if (i12 < i11) {
                    ((ArrayList) this.c).remove(size);
                } else {
                    t3.f13415a = i12 - i10;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:113:0x0110 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0109 A[Catch: IOException -> 0x0091, XmlPullParserException -> 0x0094, TryCatch #2 {IOException -> 0x0091, XmlPullParserException -> 0x0094, blocks: (B:20:0x0062, B:97:0x0209, B:28:0x0074, B:29:0x0082, B:31:0x0087, B:38:0x0097, B:46:0x00b1, B:41:0x00a0, B:44:0x00a9, B:47:0x00bf, B:51:0x00ce, B:53:0x00d6, B:54:0x00e0, B:63:0x0109, B:64:0x0110, B:65:0x0128, B:57:0x00e9, B:59:0x00f1, B:60:0x00ff, B:66:0x0129, B:68:0x0131, B:69:0x013f, B:72:0x0149, B:73:0x0154, B:74:0x016c, B:75:0x016d, B:78:0x0177, B:79:0x0182, B:80:0x019a, B:81:0x019b, B:83:0x01a3, B:84:0x01ac, B:87:0x01b6, B:88:0x01c0, B:89:0x01d8, B:90:0x01d9, B:93:0x01e3, B:94:0x01ed, B:95:0x0205, B:96:0x0206), top: B:105:0x0062 }] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void F(Context context, XmlResourceParser xmlResourceParser) {
        p001a0.n nVar = new p001a0.n();
        int attributeCount = xmlResourceParser.getAttributeCount();
        for (int i3 = 0; i3 < attributeCount; i3++) {
            String attributeName = xmlResourceParser.getAttributeName(i3);
            String attributeValue = xmlResourceParser.getAttributeValue(i3);
            if (attributeName != null && attributeValue != null && "id".equals(attributeName)) {
                int identifier = attributeValue.contains("/") ? context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName()) : -1;
                if (identifier == -1) {
                    if (attributeValue.length() > 1) {
                        identifier = Integer.parseInt(attributeValue.substring(1));
                    } else {
                        Log.e("ConstraintLayoutStates", "error in parsing id");
                    }
                }
                try {
                    int eventType = xmlResourceParser.getEventType();
                    p001a0.i iVarE = null;
                    while (eventType != 1) {
                        if (eventType == 0) {
                            xmlResourceParser.getName();
                        } else if (eventType == 2) {
                            String name = xmlResourceParser.getName();
                            switch (name.hashCode()) {
                                case -2025855158:
                                    if (name.equals("Layout")) {
                                        if (iVarE == null) {
                                            throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                        }
                                        iVarE.f6999d.a(context, Xml.asAttributeSet(xmlResourceParser));
                                    } else {
                                        continue;
                                    }
                                    break;
                                case -1984451626:
                                    if (name.equals("Motion")) {
                                        if (iVarE == null) {
                                            throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                        }
                                        iVarE.c.a(context, Xml.asAttributeSet(xmlResourceParser));
                                    } else {
                                        continue;
                                    }
                                    break;
                                case -1962203927:
                                    if (name.equals("ConstraintOverride")) {
                                        iVarE = p001a0.n.e(context, Xml.asAttributeSet(xmlResourceParser), true);
                                    }
                                    break;
                                case -1269513683:
                                    if (name.equals("PropertySet")) {
                                        if (iVarE == null) {
                                            throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                        }
                                        iVarE.f6998b.a(context, Xml.asAttributeSet(xmlResourceParser));
                                    } else {
                                        continue;
                                    }
                                    break;
                                case -1238332596:
                                    if (name.equals("Transform")) {
                                        if (iVarE == null) {
                                            throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                        }
                                        iVarE.f7000e.a(context, Xml.asAttributeSet(xmlResourceParser));
                                    } else {
                                        continue;
                                    }
                                    break;
                                case -71750448:
                                    if (name.equals("Guideline")) {
                                        iVarE = p001a0.n.e(context, Xml.asAttributeSet(xmlResourceParser), false);
                                        iVarE.f6999d.f7028a = true;
                                    }
                                    break;
                                case 366511058:
                                    if (name.equals("CustomMethod")) {
                                        if (iVarE != null) {
                                            throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                        }
                                        p001a0.a.a(context, xmlResourceParser, iVarE.f7001f);
                                    } else {
                                        continue;
                                    }
                                    break;
                                case 1331510167:
                                    if (name.equals("Barrier")) {
                                        iVarE = p001a0.n.e(context, Xml.asAttributeSet(xmlResourceParser), false);
                                        iVarE.f6999d.f7042h0 = 1;
                                    }
                                    break;
                                case 1791837707:
                                    if (name.equals("CustomAttribute")) {
                                        if (iVarE != null) {
                                            throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                        }
                                        p001a0.a.a(context, xmlResourceParser, iVarE.f7001f);
                                    } else {
                                        continue;
                                    }
                                    break;
                                case 1803088381:
                                    if (name.equals("Constraint")) {
                                        iVarE = p001a0.n.e(context, Xml.asAttributeSet(xmlResourceParser), false);
                                    }
                                    break;
                            }
                        } else if (eventType == 3) {
                            String lowerCase = xmlResourceParser.getName().toLowerCase(Locale.ROOT);
                            switch (lowerCase.hashCode()) {
                                case -2075718416:
                                    if (lowerCase.equals("guideline")) {
                                        nVar.c.put(Integer.valueOf(iVarE.f6997a), iVarE);
                                        iVarE = null;
                                    }
                                    break;
                                case -190376483:
                                    if (lowerCase.equals("constraint")) {
                                        nVar.c.put(Integer.valueOf(iVarE.f6997a), iVarE);
                                        iVarE = null;
                                    }
                                    break;
                                case 426575017:
                                    if (lowerCase.equals("constraintoverride")) {
                                        nVar.c.put(Integer.valueOf(iVarE.f6997a), iVarE);
                                        iVarE = null;
                                    }
                                    break;
                                case 2146106725:
                                    if (lowerCase.equals("constraintset")) {
                                        ((SparseArray) this.c).put(identifier, nVar);
                                        return;
                                    }
                                    break;
                                    break;
                                default:
                                    break;
                            }
                        }
                        eventType = xmlResourceParser.next();
                    }
                } catch (IOException e10) {
                    Log.e("ConstraintSet", "Error parsing XML resource", e10);
                } catch (XmlPullParserException e11) {
                    Log.e("ConstraintSet", "Error parsing XML resource", e11);
                }
                ((SparseArray) this.c).put(identifier, nVar);
                return;
            }
        }
    }

    public Object G() {
        Object obj;
        com.ugreen.unisdk.h6magic.jl.operate.c cVar = (com.ugreen.unisdk.h6magic.jl.operate.c) this.c;
        synchronized (cVar) {
            b3.g gVar = (b3.g) cVar.f29911d;
            if (gVar == null) {
                obj = null;
            } else {
                Object objPollLast = gVar.c.pollLast();
                if (gVar.c.isEmpty()) {
                    cVar.u(gVar);
                    ((SparseArray) cVar.f29910b).remove(gVar.f13818b);
                }
                obj = objPollLast;
            }
        }
        if (obj == null) {
            return obj;
        }
        synchronized (this) {
            ((HashSet) this.f5600b).remove(obj);
        }
        return obj;
    }

    public void H(com.bumptech.glide.load.engine.bitmap_recycle.h hVar, Object obj) {
        HashMap map = (HashMap) this.c;
        com.bumptech.glide.load.engine.bitmap_recycle.c cVar = (com.bumptech.glide.load.engine.bitmap_recycle.c) map.get(hVar);
        if (cVar == null) {
            cVar = new com.bumptech.glide.load.engine.bitmap_recycle.c(hVar);
            cVar.f19363d = cVar;
            com.bumptech.glide.load.engine.bitmap_recycle.c cVar2 = (com.bumptech.glide.load.engine.bitmap_recycle.c) this.f5600b;
            cVar.f19363d = cVar2.f19363d;
            cVar.c = cVar2;
            cVar2.f19363d = cVar;
            cVar.f19363d.c = cVar;
            map.put(hVar, cVar);
        } else {
            hVar.a();
        }
        if (cVar.f19362b == null) {
            cVar.f19362b = new ArrayList();
        }
        cVar.f19362b.add(obj);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x007a  */
    public void I(v.a aVar) {
        v.a aVar2;
        C0682i0 c0682i0 = (C0682i0) this.c;
        String str = aVar.c;
        androidx.compose.runtime.snapshots.g gVarH = androidx.compose.runtime.snapshots.l.h((androidx.compose.runtime.snapshots.g) androidx.compose.runtime.snapshots.l.f10937b.get(), null, false);
        try {
            androidx.compose.runtime.snapshots.g gVarJ = gVarH.j();
            try {
                v.a aVar3 = (v.a) c0682i0.getValue();
                androidx.compose.runtime.snapshots.g.p(gVarJ);
                gVarH.c();
                if (aVar3 == null) {
                    c0682i0.setValue(aVar);
                    return;
                }
                boolean z10 = aVar3.f37897g;
                String str2 = aVar3.f37893b;
                String str3 = aVar3.c;
                int i3 = aVar3.f37892a;
                TextEditType textEditType = aVar3.f37898h;
                if (z10) {
                    boolean z11 = aVar.f37897g;
                    String str4 = aVar.f37893b;
                    int i10 = aVar.f37892a;
                    if (z11) {
                        long j = aVar.f37896f;
                        long j2 = aVar3.f37896f;
                        if (j < j2 || j - j2 >= 5000 || kotlin.jvm.internal.h.b(str3, ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE) || kotlin.jvm.internal.h.b(str3, "\r\n") || kotlin.jvm.internal.h.b(str, ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE) || kotlin.jvm.internal.h.b(str, "\r\n") || textEditType != aVar.f37898h) {
                            aVar2 = null;
                        } else if (textEditType == TextEditType.Insert && str3.length() + i3 == i10) {
                            aVar2 = new v.a(aVar3.f37892a, "", o.m(str3, str), aVar3.f37894d, aVar.f37895e, aVar3.f37896f, false, 64);
                        } else if (textEditType != TextEditType.Delete || aVar3.a() != aVar.a() || (aVar3.a() != TextDeleteType.Start && aVar3.a() != TextDeleteType.End)) {
                            aVar2 = null;
                        } else if (i3 == str4.length() + i10) {
                            aVar2 = new v.a(aVar.f37892a, o.m(str4, str2), "", aVar3.f37894d, aVar.f37895e, aVar3.f37896f, false, 64);
                        } else {
                            int i11 = aVar3.f37892a;
                            if (i11 == i10) {
                                aVar2 = new v.a(i11, o.m(str2, str4), "", aVar3.f37894d, aVar.f37895e, aVar3.f37896f, false, 64);
                            } else {
                                aVar2 = null;
                            }
                        }
                    } else {
                        aVar2 = null;
                    }
                } else {
                    aVar2 = null;
                }
                if (aVar2 != null) {
                    c0682i0.setValue(aVar2);
                } else {
                    w();
                    c0682i0.setValue(aVar);
                }
            } catch (Throwable th) {
                androidx.compose.runtime.snapshots.g.p(gVarJ);
                throw th;
            }
        } catch (Throwable th2) {
            gVarH.c();
            throw th2;
        }
    }

    public Object J() {
        com.bumptech.glide.load.engine.bitmap_recycle.c cVar = (com.bumptech.glide.load.engine.bitmap_recycle.c) this.f5600b;
        com.bumptech.glide.load.engine.bitmap_recycle.c cVar2 = cVar.f19363d;
        while (true) {
            boolean zEquals = cVar2.equals(cVar);
            Object obj = cVar2.f19361a;
            if (zEquals) {
                return null;
            }
            ArrayList arrayList = cVar2.f19362b;
            int size = arrayList != null ? arrayList.size() : 0;
            Object objRemove = size > 0 ? cVar2.f19362b.remove(size - 1) : null;
            if (objRemove != null) {
                return objRemove;
            }
            com.bumptech.glide.load.engine.bitmap_recycle.c cVar3 = cVar2.f19363d;
            cVar3.c = cVar2.c;
            cVar2.c.f19363d = cVar3;
            ((HashMap) this.c).remove(obj);
            ((com.bumptech.glide.load.engine.bitmap_recycle.h) obj).a();
            cVar2 = cVar2.f19363d;
        }
    }

    public void K(int i3) {
        ((C0676f0) this.c).l(i3);
    }

    public void L(int i3, int i10, int i11) {
        int i12;
        if (i3 == i10 && i11 == 0) {
            return;
        }
        int iMin = Math.min(i3, i10);
        int iMax = Math.max(i3, i10);
        int i13 = i11 - (iMax - iMin);
        int i14 = 0;
        androidx.compose.foundation.text2.input.internal.d dVar = null;
        boolean z10 = false;
        while (true) {
            androidx.compose.runtime.collection.d dVar2 = (androidx.compose.runtime.collection.d) this.f5600b;
            if (i14 >= dVar2.c) {
                break;
            }
            androidx.compose.foundation.text2.input.internal.d dVar3 = (androidx.compose.foundation.text2.input.internal.d) dVar2.f10719a[i14];
            int i15 = dVar3.f9587a;
            if ((iMin > i15 || i15 > iMax) && (iMin > (i12 = dVar3.f9588b) || i12 > iMax)) {
                if (i15 > iMax && !z10) {
                    r(dVar, iMin, iMax, i13);
                    z10 = true;
                }
                if (z10) {
                    dVar3.f9587a += i13;
                    dVar3.f9588b += i13;
                }
                ((androidx.compose.runtime.collection.d) this.c).b(dVar3);
            } else if (dVar == null) {
                dVar = dVar3;
            } else {
                dVar.f9588b = dVar3.f9588b;
                dVar.f9589d = dVar3.f9589d;
            }
            i14++;
        }
        if (!z10) {
            r(dVar, iMin, iMax, i13);
        }
        androidx.compose.runtime.collection.d dVar4 = (androidx.compose.runtime.collection.d) this.f5600b;
        this.f5600b = (androidx.compose.runtime.collection.d) this.c;
        this.c = dVar4;
        dVar4.f();
    }

    @Override // androidx.compose.foundation.text2.input.g
    public long a() {
        androidx.compose.foundation.text2.input.internal.d dVar = (androidx.compose.foundation.text2.input.internal.d) ((androidx.compose.runtime.collection.d) this.f5600b).f10719a[0];
        return x.b(dVar.c, dVar.f9589d);
    }

    @Override // p003a4.y
    public void b(w wVar) {
        B b10 = (B) this.c;
        SparseArray sparseArray = b10.f7117g;
        v vVar = (v) this.f5600b;
        if (wVar.q() == 0 && (wVar.q() & 128) != 0) {
            wVar.B(6);
            int iB = wVar.b() / 4;
            for (int i3 = 0; i3 < iB; i3++) {
                wVar.e(0, 4, vVar.f642b);
                vVar.n(0);
                int iH = vVar.h(16);
                vVar.q(3);
                if (iH == 0) {
                    vVar.q(13);
                } else {
                    int iH2 = vVar.h(13);
                    if (sparseArray.get(iH2) == null) {
                        Y6.a aVar = new Y6.a();
                        aVar.f6289e = b10;
                        aVar.f6287b = new v(new byte[5], 5);
                        aVar.c = new SparseArray();
                        aVar.f6288d = new SparseIntArray();
                        aVar.f6286a = iH2;
                        sparseArray.put(iH2, new z(aVar));
                        b10.f7121m++;
                    }
                }
            }
            if (b10.f7112a != 2) {
                sparseArray.remove(0);
            }
        }
    }

    @Override // androidx.compose.ui.layout.e0
    public void d(d0 d0Var) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.c;
        linkedHashMap.clear();
        Iterator it = d0Var.f11499a.iterator();
        while (it.hasNext()) {
            Object objB = ((s) this.f5600b).b(it.next());
            Integer num = (Integer) linkedHashMap.get(objB);
            int iIntValue = num != null ? num.intValue() : 0;
            if (iIntValue == 7) {
                it.remove();
            } else {
                linkedHashMap.put(objB, Integer.valueOf(iIntValue + 1));
            }
        }
    }

    @Override // androidx.compose.runtime.saveable.j
    public Object e(androidx.compose.runtime.saveable.l lVar, Object obj) {
        return ((Function2) this.f5600b).invoke(lVar, obj);
    }

    @Override // androidx.compose.foundation.text2.input.e
    public void f(androidx.compose.foundation.text2.input.i iVar, androidx.compose.foundation.text2.input.h hVar) {
        if (hVar.a().g() != 1 || A.d(hVar.a().h()) != 1 || A.d(hVar.a().a()) != 0 || !A.c(hVar.c)) {
            K(-1);
            return;
        }
        int iF = A.f(hVar.a().h());
        if (((C0676f0) this.c).k() != iF) {
            ((p051dc.a) this.f5600b).invoke();
            K(iF);
        }
    }

    @Override // androidx.compose.foundation.text2.input.g
    public int g() {
        return ((androidx.compose.runtime.collection.d) this.f5600b).c;
    }

    @Override // p123j1.a
    public Object get() {
        switch (this.f5599a) {
            case 4:
                return Integer.valueOf(Build.VERSION.SDK_INT).intValue() < 24 ? (g6.i) ((Z5.g) this.f5600b).get() : (g6.i) ((Y) this.c).get();
            case 25:
                String str = (String) ((bleshadow.dagger.internal.c) this.f5600b).f13949a;
                BluetoothAdapter bluetoothAdapter = ((p113i6.s) ((p123j1.a) this.c).get()).f31112a;
                if (bluetoothAdapter == null) {
                    throw p113i6.s.f31111b;
                }
                BluetoothDevice remoteDevice = bluetoothAdapter.getRemoteDevice(str);
                p289y3.a.n(remoteDevice);
                return remoteDevice;
            default:
                return new p019b6.f((p032c6.b) ((p123j1.a) this.f5600b).get(), (G1.b) this.c);
        }
    }

    @Override // androidx.compose.foundation.text2.input.g
    public long h() {
        androidx.compose.foundation.text2.input.internal.d dVar = (androidx.compose.foundation.text2.input.internal.d) ((androidx.compose.runtime.collection.d) this.f5600b).f10719a[0];
        return x.b(dVar.f9587a, dVar.f9588b);
    }

    @Override // androidx.compose.runtime.saveable.j
    public Object i(Object obj) {
        return ((Function1) this.c).invoke(obj);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00e9  */
    @Override // R3.e
    public R3.d j(k kVar, long j) {
        int iA;
        long position = kVar.getPosition();
        int iMin = (int) Math.min(20000L, kVar.getLength() - position);
        w wVar = (w) this.c;
        wVar.x(iMin);
        kVar.a(0, iMin, wVar.f646b);
        int i3 = -1;
        int i10 = -1;
        long j2 = -9223372036854775807L;
        while (wVar.b() >= 4) {
            if (T3.a.a(wVar.c, wVar.f646b) != 442) {
                wVar.B(1);
            } else {
                wVar.B(4);
                long jC = p003a4.v.c(wVar);
                if (jC != -9223372036854775807L) {
                    long jB = ((E) this.f5600b).b(jC);
                    if (jB > j) {
                        return j2 == -9223372036854775807L ? new R3.d(-1, jB, position) : new R3.d(0, -9223372036854775807L, position + ((long) i10));
                    }
                    if (jB + 100000 > j) {
                        return new R3.d(0, -9223372036854775807L, position + ((long) wVar.c));
                    }
                    j2 = jB;
                    i10 = wVar.c;
                }
                int i11 = wVar.f647d;
                if (wVar.b() >= 10) {
                    wVar.B(9);
                    int iQ = wVar.q() & 7;
                    if (wVar.b() >= iQ) {
                        wVar.B(iQ);
                        if (wVar.b() >= 4) {
                            if (T3.a.a(wVar.c, wVar.f646b) != 443) {
                                while (wVar.b() >= 4) {
                                    iA = T3.a.a(wVar.c, wVar.f646b);
                                    if (iA == 442) {
                                        break;
                                    }
                                    break;
                                }
                            }
                            wVar.B(4);
                            int iV = wVar.v();
                            if (wVar.b() < iV) {
                                wVar.A(i11);
                            } else {
                                wVar.B(iV);
                                while (wVar.b() >= 4) {
                                    iA = T3.a.a(wVar.c, wVar.f646b);
                                    if (iA == 442 || iA == 441 || (iA >>> 8) != 1) {
                                        break;
                                    }
                                    wVar.B(4);
                                    if (wVar.b() < 2) {
                                        wVar.A(i11);
                                        break;
                                    }
                                    wVar.A(Math.min(wVar.f647d, wVar.c + wVar.v()));
                                }
                            }
                        } else {
                            wVar.A(i11);
                        }
                    } else {
                        wVar.A(i11);
                    }
                } else {
                    wVar.A(i11);
                }
                i3 = wVar.c;
            }
        }
        return j2 != -9223372036854775807L ? new R3.d(-2, j2, position + ((long) i3)) : R3.d.f4451d;
    }

    @Override // N1.a
    public boolean k(Object obj, File file, N1.g gVar) {
        return ((C1040b) this.c).k(new C1042d(((BitmapDrawable) ((com.bumptech.glide.load.engine.A) obj).get()).getBitmap(), (com.bumptech.glide.load.engine.bitmap_recycle.a) this.f5600b), file, gVar);
    }

    @Override // androidx.compose.ui.layout.e0
    public boolean l(Object obj, Object obj2) {
        s sVar = (s) this.f5600b;
        return kotlin.jvm.internal.h.b(sVar.b(obj), sVar.b(obj2));
    }

    @Override // N1.i
    public EncodeStrategy m(N1.g gVar) {
        return EncodeStrategy.TRANSFORMED;
    }

    @Override // Nb.q
    public void o(p pVar) {
        p019b6.c cVar = (p019b6.c) this.c;
        try {
            cVar.a(pVar, (com.ugreen.aiaudio.vendor.joygem.s) this.f5600b);
        } catch (DeadObjectException e10) {
            pVar.tryOnError(cVar.b(e10));
            p019b6.g.b(e10, "QueueOperation terminated with a DeadObjectException", new Object[0]);
        } catch (Throwable th) {
            pVar.tryOnError(th);
            p019b6.g.b(th, "QueueOperation terminated with an unexpected exception", new Object[0]);
        }
    }

    @Override // R3.e
    public void p() {
        w wVar = (w) this.c;
        byte[] bArr = G.f579f;
        wVar.getClass();
        wVar.y(bArr.length, bArr);
    }

    public void q(long j, List list) {
        Object obj;
        androidx.compose.foundation.lazy.layout.k kVar = (androidx.compose.foundation.lazy.layout.k) this.c;
        int size = list.size();
        boolean z10 = true;
        for (int i3 = 0; i3 < size; i3++) {
            androidx.compose.ui.o oVar = (androidx.compose.ui.o) list.get(i3);
            if (z10) {
                androidx.compose.runtime.collection.d dVar = kVar.f8948a;
                int i10 = dVar.c;
                if (i10 <= 0) {
                    obj = null;
                    break;
                }
                Object[] objArr = dVar.f10719a;
                int i11 = 0;
                while (true) {
                    obj = objArr[i11];
                    if (kotlin.jvm.internal.h.b(((androidx.compose.ui.input.pointer.g) obj).f11396b, oVar)) {
                        break;
                    }
                    i11++;
                    if (i11 >= i10) {
                        obj = null;
                        break;
                    }
                }
                androidx.compose.ui.input.pointer.g gVar = (androidx.compose.ui.input.pointer.g) obj;
                if (gVar != null) {
                    gVar.f11401h = true;
                    gVar.c.b(j);
                    kVar = gVar;
                } else {
                    z10 = false;
                    androidx.compose.ui.input.pointer.g gVar2 = new androidx.compose.ui.input.pointer.g(oVar);
                    gVar2.c.b(j);
                    kVar.f8948a.b(gVar2);
                    kVar = gVar2;
                }
            } else {
                androidx.compose.ui.input.pointer.g gVar3 = new androidx.compose.ui.input.pointer.g(oVar);
                gVar3.c.b(j);
                kVar.f8948a.b(gVar3);
                kVar = gVar3;
            }
        }
    }

    public void r(androidx.compose.foundation.text2.input.internal.d dVar, int i3, int i10, int i11) {
        int i12;
        if (((androidx.compose.runtime.collection.d) this.c).j()) {
            i12 = 0;
        } else {
            androidx.compose.runtime.collection.d dVar2 = (androidx.compose.runtime.collection.d) this.c;
            if (dVar2.j()) {
                throw new NoSuchElementException("MutableVector is empty.");
            }
            androidx.compose.foundation.text2.input.internal.d dVar3 = (androidx.compose.foundation.text2.input.internal.d) dVar2.f10719a[dVar2.c - 1];
            i12 = dVar3.f9588b - dVar3.f9589d;
        }
        if (dVar == null) {
            int i13 = i3 - i12;
            dVar = new androidx.compose.foundation.text2.input.internal.d(i3, i10 + i11, i13, (i10 - i3) + i13);
        } else {
            if (dVar.f9587a > i3) {
                dVar.f9587a = i3;
                dVar.c = i3;
            }
            int i14 = dVar.f9588b;
            if (i10 > i14) {
                int i15 = i14 - dVar.f9589d;
                dVar.f9588b = i10;
                dVar.f9589d = i10 - i15;
            }
            dVar.f9588b += i11;
        }
        ((androidx.compose.runtime.collection.d) this.c).b(dVar);
    }

    public void s() {
        int[] iArr = (int[]) this.f5600b;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        this.c = null;
    }

    public void t() {
        ((androidx.compose.runtime.collection.d) this.f5600b).f();
    }

    public String toString() {
        switch (this.f5599a) {
            case 14:
                StringBuilder sb2 = new StringBuilder("ChangeList(changes=[");
                androidx.compose.runtime.collection.d dVar = (androidx.compose.runtime.collection.d) this.f5600b;
                int i3 = dVar.c;
                if (i3 > 0) {
                    Object[] objArr = dVar.f10719a;
                    int i10 = 0;
                    do {
                        androidx.compose.foundation.text2.input.internal.d dVar2 = (androidx.compose.foundation.text2.input.internal.d) objArr[i10];
                        sb2.append("(" + dVar2.c + StringUtil.COMMA + dVar2.f9589d + ")->(" + dVar2.f9587a + StringUtil.COMMA + dVar2.f9588b + ')');
                        if (i10 < ((androidx.compose.runtime.collection.d) this.f5600b).c - 1) {
                            sb2.append(", ");
                        }
                        i10++;
                    } while (i10 < i3);
                }
                sb2.append("])");
                String string = sb2.toString();
                kotlin.jvm.internal.h.f(string, "StringBuilder().apply(builderAction).toString()");
                return string;
            case 28:
                StringBuilder sb3 = new StringBuilder("GroupedLinkedMap( ");
                com.bumptech.glide.load.engine.bitmap_recycle.c cVar = (com.bumptech.glide.load.engine.bitmap_recycle.c) this.f5600b;
                com.bumptech.glide.load.engine.bitmap_recycle.c cVar2 = cVar.c;
                boolean z10 = false;
                while (!cVar2.equals(cVar)) {
                    sb3.append('{');
                    sb3.append(cVar2.f19361a);
                    sb3.append(':');
                    ArrayList arrayList = cVar2.f19362b;
                    sb3.append(arrayList != null ? arrayList.size() : 0);
                    sb3.append("}, ");
                    cVar2 = cVar2.c;
                    z10 = true;
                }
                if (z10) {
                    sb3.delete(sb3.length() - 2, sb3.length());
                }
                sb3.append(" )");
                return sb3.toString();
            default:
                return super.toString();
        }
    }

    public boolean u(Z1.p pVar, boolean z10) {
        boolean z11;
        boolean z12;
        androidx.compose.foundation.lazy.layout.k kVar = (androidx.compose.foundation.lazy.layout.k) this.c;
        boolean zA = kVar.a((androidx.collection.k) pVar.c, (InterfaceC0759p) this.f5600b, pVar, z10);
        androidx.compose.runtime.collection.d dVar = kVar.f8948a;
        if (zA) {
            int i3 = dVar.c;
            if (i3 > 0) {
                Object[] objArr = dVar.f10719a;
                int i10 = 0;
                z11 = false;
                do {
                    z11 = ((androidx.compose.ui.input.pointer.g) objArr[i10]).f(pVar, z10) || z11;
                    i10++;
                } while (i10 < i3);
            } else {
                z11 = false;
            }
            int i11 = dVar.c;
            if (i11 > 0) {
                Object[] objArr2 = dVar.f10719a;
                int i12 = 0;
                z12 = false;
                do {
                    z12 = ((androidx.compose.ui.input.pointer.g) objArr2[i12]).e(pVar) || z12;
                    i12++;
                } while (i12 < i11);
            } else {
                z12 = false;
            }
            kVar.b(pVar);
            if (z12 || z11) {
                return true;
            }
        }
        return false;
    }

    public void v(int i3) {
        int[] iArr = (int[]) this.f5600b;
        if (iArr == null) {
            int[] iArr2 = new int[Math.max(i3, 10) + 1];
            this.f5600b = iArr2;
            Arrays.fill(iArr2, -1);
        } else if (i3 >= iArr.length) {
            int length = iArr.length;
            while (length <= i3) {
                length *= 2;
            }
            int[] iArr3 = new int[length];
            this.f5600b = iArr3;
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            int[] iArr4 = (int[]) this.f5600b;
            Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
        }
    }

    public void w() {
        C0682i0 c0682i0 = (C0682i0) this.c;
        androidx.compose.runtime.snapshots.g gVarH = androidx.compose.runtime.snapshots.l.h((androidx.compose.runtime.snapshots.g) androidx.compose.runtime.snapshots.l.f10937b.get(), null, false);
        try {
            androidx.compose.runtime.snapshots.g gVarJ = gVarH.j();
            try {
                v.a aVar = (v.a) c0682i0.getValue();
                androidx.compose.runtime.snapshots.g.p(gVarJ);
                gVarH.c();
                if (aVar != null) {
                    B5.b bVar = (B5.b) this.f5600b;
                    androidx.compose.runtime.snapshots.p pVar = (androidx.compose.runtime.snapshots.p) bVar.f320b;
                    androidx.compose.runtime.snapshots.p pVar2 = (androidx.compose.runtime.snapshots.p) bVar.c;
                    pVar2.clear();
                    while (pVar2.size() + ((androidx.compose.runtime.snapshots.p) bVar.f320b).size() > bVar.f319a - 1) {
                        kotlin.jvm.internal.h.g(pVar, "<this>");
                        if (pVar.isEmpty()) {
                            throw new NoSuchElementException("List is empty.");
                        }
                        pVar.remove(0);
                    }
                    pVar.add(aVar);
                }
                c0682i0.setValue(null);
            } catch (Throwable th) {
                androidx.compose.runtime.snapshots.g.p(gVarJ);
                throw th;
            }
        } catch (Throwable th2) {
            gVarH.c();
            throw th2;
        }
    }

    public Bitmap x(int i3) {
        Object objPollFirst;
        com.ugreen.unisdk.h6magic.jl.operate.c cVar = (com.ugreen.unisdk.h6magic.jl.operate.c) this.c;
        synchronized (cVar) {
            b3.g gVar = (b3.g) ((SparseArray) cVar.f29910b).get(i3);
            if (gVar == null) {
                objPollFirst = null;
            } else {
                objPollFirst = gVar.c.pollFirst();
                if (((b3.g) cVar.c) != gVar) {
                    cVar.u(gVar);
                    b3.g gVar2 = (b3.g) cVar.c;
                    if (gVar2 == null) {
                        cVar.c = gVar;
                        cVar.f29911d = gVar;
                    } else {
                        gVar.f13819d = gVar2;
                        gVar2.f13817a = gVar;
                        cVar.c = gVar;
                    }
                }
            }
        }
        if (objPollFirst != null) {
            synchronized (this) {
                ((HashSet) this.f5600b).remove(objPollFirst);
            }
        }
        Bitmap bitmap = (Bitmap) objPollFirst;
        if (bitmap == null || !C(bitmap)) {
            return null;
        }
        bitmap.eraseColor(0);
        return bitmap;
    }

    public Object y(com.bumptech.glide.load.engine.bitmap_recycle.h hVar) {
        HashMap map = (HashMap) this.c;
        com.bumptech.glide.load.engine.bitmap_recycle.c cVar = (com.bumptech.glide.load.engine.bitmap_recycle.c) map.get(hVar);
        if (cVar == null) {
            cVar = new com.bumptech.glide.load.engine.bitmap_recycle.c(hVar);
            map.put(hVar, cVar);
        } else {
            hVar.a();
        }
        com.bumptech.glide.load.engine.bitmap_recycle.c cVar2 = cVar.f19363d;
        cVar2.c = cVar.c;
        cVar.c.f19363d = cVar2;
        com.bumptech.glide.load.engine.bitmap_recycle.c cVar3 = (com.bumptech.glide.load.engine.bitmap_recycle.c) this.f5600b;
        cVar.f19363d = cVar3;
        com.bumptech.glide.load.engine.bitmap_recycle.c cVar4 = cVar3.c;
        cVar.c = cVar4;
        cVar4.f19363d = cVar;
        cVar.f19363d.c = cVar;
        ArrayList arrayList = cVar.f19362b;
        int size = arrayList != null ? arrayList.size() : 0;
        if (size > 0) {
            return cVar.f19362b.remove(size - 1);
        }
        return null;
    }

    public synchronized List z(String str) {
        List arrayList;
        try {
            if (!((ArrayList) this.f5600b).contains(str)) {
                ((ArrayList) this.f5600b).add(str);
            }
            arrayList = (List) ((HashMap) this.c).get(str);
            if (arrayList == null) {
                arrayList = new ArrayList();
                ((HashMap) this.c).put(str, arrayList);
            }
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    public /* synthetic */ b(int i3, boolean z10) {
        this.f5599a = i3;
    }

    public b(w2.c cVar) {
        this.f5599a = 2;
        this.f5600b = new HashMap();
        this.c = cVar;
    }

    public b(b3.p pVar, A.n pooledByteStreams) {
        this.f5599a = 24;
        kotlin.jvm.internal.h.g(pooledByteStreams, "pooledByteStreams");
        this.f5600b = pVar;
        this.c = pooledByteStreams;
    }

    public b(b bVar) {
        androidx.compose.runtime.collection.d dVar;
        int i3;
        this.f5599a = 14;
        this.f5600b = new androidx.compose.runtime.collection.d(new androidx.compose.foundation.text2.input.internal.d[16]);
        this.c = new androidx.compose.runtime.collection.d(new androidx.compose.foundation.text2.input.internal.d[16]);
        if (bVar == null || (dVar = (androidx.compose.runtime.collection.d) bVar.f5600b) == null || (i3 = dVar.c) <= 0) {
            return;
        }
        Object[] objArr = dVar.f10719a;
        int i10 = 0;
        do {
            androidx.compose.foundation.text2.input.internal.d dVar2 = (androidx.compose.foundation.text2.input.internal.d) objArr[i10];
            ((androidx.compose.runtime.collection.d) this.f5600b).b(new androidx.compose.foundation.text2.input.internal.d(dVar2.f9587a, dVar2.f9588b, dVar2.c, dVar2.f9589d));
            i10++;
        } while (i10 < i3);
    }

    public b(p019b6.c cVar, com.ugreen.aiaudio.vendor.joygem.s sVar) {
        this.f5599a = 26;
        this.c = cVar;
        this.f5600b = sVar;
    }

    public b(InterfaceC0759p interfaceC0759p) {
        this.f5599a = 16;
        this.f5600b = interfaceC0759p;
        this.c = new androidx.compose.foundation.lazy.layout.k(1);
    }

    public b(int i3) {
        this.f5599a = i3;
        switch (i3) {
            case 13:
                C0455f c0455f = new C0455f(4, false);
                c0455f.f8706b = Float.NaN;
                this.f5600b = c0455f;
                this.c = new C0505l();
                break;
            case 18:
                this.f5600b = new androidx.compose.runtime.collection.d(new Reference[16]);
                this.c = new ReferenceQueue();
                break;
            case 21:
                this.f5600b = new AtomicReference();
                this.c = new androidx.collection.f(0);
                break;
            case 22:
                this.f5600b = new ArrayList();
                this.c = new HashMap();
                break;
            case 23:
                this.f5600b = new HashSet();
                this.c = new com.ugreen.unisdk.h6magic.jl.operate.c(15);
                break;
            case 28:
                this.f5600b = new com.bumptech.glide.load.engine.bitmap_recycle.c(null);
                this.c = new HashMap();
                break;
            default:
                this.f5600b = new B5.b(19);
                this.c = C0663c.J(null, T.f10671f);
                break;
        }
    }

    public b(E e10) {
        this.f5599a = 6;
        this.f5600b = e10;
        this.c = new w(0, (byte) 0);
    }

    public b(s sVar) {
        this.f5599a = 8;
        this.f5600b = sVar;
        this.c = new LinkedHashMap();
    }

    public b(p051dc.a aVar) {
        this.f5599a = 11;
        this.f5600b = aVar;
        this.c = C0663c.I(-1);
    }

    public b(B b10) {
        this.f5599a = 7;
        this.c = b10;
        this.f5600b = new v(new byte[4], 4);
    }

    public b(androidx.compose.foundation.pager.o oVar, r rVar, androidx.compose.foundation.pager.n nVar) {
        this.f5599a = 9;
        this.f5600b = oVar;
        this.c = rVar;
    }

    @Override // p003a4.y
    public void c(E e10, R3.l lVar, D d10) {
    }
}

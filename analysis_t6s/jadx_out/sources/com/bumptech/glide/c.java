package com.bumptech.glide;

import C4.D;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.ColorStateList;
import android.database.Cursor;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.hardware.Camera;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.method.TransformationMethod;
import android.util.Log;
import android.util.Size;
import android.util.SizeF;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.compose.foundation.pager.r;
import androidx.core.view.AbstractC0872f0;
import androidx.fragment.app.AbstractC0924k0;
import com.caverock.androidsvg.j0;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableNativeArray;
import com.facebook.react.bridge.WritableNativeMap;
import com.google.android.exoplayer2.AbstractC1141j;
import com.google.android.exoplayer2.P;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.startburst.sdk.req.StartBurstConfig;
import com.ugreen.data.LicenseInfo;
import com.ugreen.data.ProductsBean;
import com.ugreen.data.TuyaPlatformConfig;
import com.ugreen.qrcode.camera.open.CameraFacing;
import com.ugreen.uikit.dialog.C1718q;
import io.netty.util.internal.StringUtil;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.E;
import kotlin.collections.EmptyList;
import kotlin.collections.s;
import kotlin.collections.u;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.descriptors.C;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.Q;
import kotlin.reflect.jvm.internal.impl.load.java.v;
import kotlin.reflect.jvm.internal.impl.load.kotlin.m;
import kotlin.reflect.jvm.internal.impl.load.kotlin.n;
import kotlin.reflect.jvm.internal.impl.load.kotlin.w;
import kotlin.reflect.jvm.internal.impl.load.kotlin.x;
import kotlin.reflect.jvm.internal.impl.resolve.constants.y;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.t;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2018c;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2032q;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.C2036v;
import kotlin.reflect.jvm.internal.impl.types.H;
import kotlin.reflect.jvm.internal.impl.types.K;
import kotlin.reflect.jvm.internal.impl.types.N;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.text.q;
import org.bouncycastle.pqc.crypto.xmss.XMSSNode;
import p051dc.o;
import p152lc.p;
import p201pc.A;
import p201pc.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static HashMap f19260a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f19261b = false;
    public static String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static StartBurstConfig f19262d;

    public static final boolean A(F.e eVar) {
        long j = eVar.f1561e;
        long j2 = eVar.f1564h;
        long j3 = eVar.f1563g;
        long j9 = eVar.f1562f;
        float fB = F.a.b(j);
        long j10 = eVar.f1561e;
        return fB == F.a.c(j10) && F.a.b(j10) == F.a.b(j9) && F.a.b(j10) == F.a.c(j9) && F.a.b(j10) == F.a.b(j3) && F.a.b(j10) == F.a.c(j3) && F.a.b(j10) == F.a.b(j2) && F.a.b(j10) == F.a.c(j2);
    }

    public static final boolean B(AbstractC2037w abstractC2037w) {
        kotlin.jvm.internal.h.g(abstractC2037w, "<this>");
        InterfaceC1966g interfaceC1966gA = abstractC2037w.s().a();
        return kotlin.jvm.internal.h.b(interfaceC1966gA != null ? u(interfaceC1966gA) : null, p165mc.j.c);
    }

    public static XMSSNode C(org.bouncycastle.pqc.crypto.xmss.i iVar, P p3, org.bouncycastle.pqc.crypto.xmss.g gVar) {
        int i3;
        long j;
        double d10;
        int i10;
        int i11;
        int i12;
        int iCeil = iVar.f36639a.c;
        byte[][] bArrO = d.o((byte[][]) p3.f20693b);
        XMSSNode[] xMSSNodeArr = new XMSSNode[bArrO.length];
        for (int i13 = 0; i13 < bArrO.length; i13++) {
            xMSSNodeArr[i13] = new XMSSNode(0, bArrO[i13]);
        }
        org.bouncycastle.pqc.crypto.xmss.f fVar = new org.bouncycastle.pqc.crypto.xmss.f(0);
        fVar.c = gVar.f36644a;
        fVar.f36645b = gVar.f36645b;
        fVar.f36630e = gVar.f36633e;
        fVar.f36631f = 0;
        fVar.f36632g = gVar.f36635g;
        fVar.f36646d = gVar.f36646d;
        org.bouncycastle.pqc.crypto.xmss.g gVar2 = new org.bouncycastle.pqc.crypto.xmss.g(fVar);
        while (iCeil > 1) {
            int i14 = 0;
            while (true) {
                i3 = gVar2.f36646d;
                j = gVar2.f36645b;
                d10 = iCeil / 2;
                int iFloor = (int) Math.floor(d10);
                i10 = gVar2.f36634f;
                i11 = gVar2.f36633e;
                i12 = gVar2.f36644a;
                if (i14 >= iFloor) {
                    break;
                }
                org.bouncycastle.pqc.crypto.xmss.f fVar2 = new org.bouncycastle.pqc.crypto.xmss.f(0);
                fVar2.c = i12;
                fVar2.f36645b = j;
                fVar2.f36630e = i11;
                fVar2.f36631f = i10;
                fVar2.f36632g = i14;
                fVar2.f36646d = i3;
                org.bouncycastle.pqc.crypto.xmss.g gVar3 = new org.bouncycastle.pqc.crypto.xmss.g(fVar2);
                int i15 = i14 * 2;
                xMSSNodeArr[i14] = L(iVar, xMSSNodeArr[i15], xMSSNodeArr[i15 + 1], gVar3);
                i14++;
                gVar2 = gVar3;
            }
            if (iCeil % 2 == 1) {
                xMSSNodeArr[(int) Math.floor(d10)] = xMSSNodeArr[iCeil - 1];
            }
            iCeil = (int) Math.ceil(((double) iCeil) / 2.0d);
            org.bouncycastle.pqc.crypto.xmss.f fVar3 = new org.bouncycastle.pqc.crypto.xmss.f(0);
            fVar3.c = i12;
            fVar3.f36645b = j;
            fVar3.f36630e = i11;
            fVar3.f36631f = i10 + 1;
            fVar3.f36632g = gVar2.f36635g;
            fVar3.f36646d = i3;
            gVar2 = new org.bouncycastle.pqc.crypto.xmss.g(fVar3);
        }
        return xMSSNodeArr[0];
    }

    /* JADX WARN: Code duplicated, block: B:138:0x0322  */
    /* JADX WARN: Code duplicated, block: B:140:0x0335  */
    /* JADX WARN: Code duplicated, block: B:42:0x012f  */
    public static final Object D(AbstractC2037w kotlinType, x xVar, o writeGenericType) {
        InterfaceC1964e interfaceC1964e;
        m mVarD;
        AbstractC2037w abstractC2037w;
        x xVar2;
        Object objD;
        int i3;
        List list;
        n nVar;
        boolean z10;
        AbstractC2032q abstractC2032qG;
        kotlin.reflect.jvm.internal.impl.load.kotlin.j jVar = kotlin.reflect.jvm.internal.impl.load.kotlin.j.f34349d;
        kotlin.jvm.internal.h.g(kotlinType, "kotlinType");
        boolean z11 = xVar.c;
        kotlin.jvm.internal.h.g(writeGenericType, "writeGenericType");
        if (B(kotlinType)) {
            A a2 = p.f35763a;
            B(kotlinType);
            p152lc.i iVarU = kotlin.reflect.full.a.u(kotlinType);
            p177nc.g annotations = kotlinType.getAnnotations();
            AbstractC2037w abstractC2037wV = v(kotlinType);
            List listR = r(kotlinType);
            List listW = w(kotlinType);
            ArrayList arrayList = new ArrayList(u.h0(listW));
            Iterator it = listW.iterator();
            while (it.hasNext()) {
                arrayList.add(((N) it.next()).b());
            }
            H.f34826b.getClass();
            H h10 = H.c;
            K kX = p.f35763a.x();
            x(kotlinType);
            AbstractC2037w abstractC2037wB = ((N) s.K0(kotlinType.p())).b();
            kotlin.jvm.internal.h.f(abstractC2037wB, "getType(...)");
            ArrayList arrayListR0 = s.R0(arrayList, AbstractC2018c.t(kotlin.reflect.full.a.H(kotlin.reflect.full.a.g(abstractC2037wB)), h10, kX, false));
            kotlin.reflect.jvm.internal.impl.types.A aN = kotlin.reflect.full.a.u(kotlinType).n();
            kotlin.jvm.internal.h.f(aN, "getNullableAnyType(...)");
            return D(k(iVarU, annotations, abstractC2037wV, listR, arrayListR0, aN, false).y(kotlinType.t()), xVar, writeGenericType);
        }
        kotlin.reflect.jvm.internal.impl.types.A aH = kotlin.reflect.jvm.internal.impl.types.checker.h.h(kotlinType);
        if (aH == null && ((abstractC2032qG = kotlin.reflect.jvm.internal.impl.types.checker.h.g(kotlinType)) == null || (aH = kotlin.reflect.jvm.internal.impl.types.checker.h.N(abstractC2032qG)) == null)) {
            aH = kotlin.reflect.jvm.internal.impl.types.checker.h.h(kotlinType);
            kotlin.jvm.internal.h.d(aH);
        }
        K receiver = kotlin.reflect.jvm.internal.impl.types.checker.h.W(aH);
        Object objD2 = null;
        if (kotlin.reflect.jvm.internal.impl.types.checker.h.y(receiver)) {
            kotlin.jvm.internal.h.g(receiver, "$receiver");
            if (!(receiver instanceof K)) {
                StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                sb2.append(receiver);
                sb2.append(", ");
                throw new IllegalArgumentException(AbstractC1141j.s(kotlin.jvm.internal.k.f33897a, receiver.getClass(), sb2).toString());
            }
            InterfaceC1966g interfaceC1966gA = receiver.a();
            kotlin.jvm.internal.h.e(interfaceC1966gA, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            PrimitiveType primitiveTypeS = p152lc.i.s((InterfaceC1964e) interfaceC1966gA);
            if (primitiveTypeS != null) {
                switch (kotlin.reflect.jvm.internal.impl.load.kotlin.p.f34362a[primitiveTypeS.ordinal()]) {
                    case 1:
                        nVar = kotlin.reflect.jvm.internal.impl.load.kotlin.o.f34355a;
                        break;
                    case 2:
                        nVar = kotlin.reflect.jvm.internal.impl.load.kotlin.o.f34356b;
                        break;
                    case 3:
                        nVar = kotlin.reflect.jvm.internal.impl.load.kotlin.o.c;
                        break;
                    case 4:
                        nVar = kotlin.reflect.jvm.internal.impl.load.kotlin.o.f34357d;
                        break;
                    case 5:
                        nVar = kotlin.reflect.jvm.internal.impl.load.kotlin.o.f34358e;
                        break;
                    case 6:
                        nVar = kotlin.reflect.jvm.internal.impl.load.kotlin.o.f34359f;
                        break;
                    case 7:
                        nVar = kotlin.reflect.jvm.internal.impl.load.kotlin.o.f34360g;
                        break;
                    case 8:
                        nVar = kotlin.reflect.jvm.internal.impl.load.kotlin.o.f34361h;
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                if (kotlin.reflect.jvm.internal.impl.types.checker.h.H(kotlinType)) {
                    z10 = true;
                } else {
                    kotlin.reflect.jvm.internal.impl.name.c ENHANCED_NULLABILITY_ANNOTATION = v.f34311p;
                    kotlin.jvm.internal.h.f(ENHANCED_NULLABILITY_ANNOTATION, "ENHANCED_NULLABILITY_ANNOTATION");
                    if (kotlin.reflect.jvm.internal.impl.types.checker.h.u(kotlinType, ENHANCED_NULLABILITY_ANNOTATION)) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                }
                objD2 = com.ugreen.unisdk.h6magic.custom.ota.a.g(nVar, z10);
            } else {
                kotlin.jvm.internal.h.g(receiver, "$receiver");
                if (!(receiver instanceof K)) {
                    StringBuilder sb3 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                    sb3.append(receiver);
                    sb3.append(", ");
                    throw new IllegalArgumentException(AbstractC1141j.s(kotlin.jvm.internal.k.f33897a, receiver.getClass(), sb3).toString());
                }
                InterfaceC1966g interfaceC1966gA2 = receiver.a();
                kotlin.jvm.internal.h.e(interfaceC1966gA2, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                PrimitiveType primitiveTypeQ = p152lc.i.q((InterfaceC1964e) interfaceC1966gA2);
                if (primitiveTypeQ != null) {
                    objD2 = kotlin.reflect.jvm.internal.impl.load.kotlin.j.b("[" + JvmPrimitiveType.get(primitiveTypeQ).getDesc());
                } else {
                    kotlin.jvm.internal.h.g(receiver, "$receiver");
                    if (!(receiver instanceof K)) {
                        StringBuilder sb4 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                        sb4.append(receiver);
                        sb4.append(", ");
                        throw new IllegalArgumentException(AbstractC1141j.s(kotlin.jvm.internal.k.f33897a, receiver.getClass(), sb4).toString());
                    }
                    InterfaceC1966g interfaceC1966gA3 = receiver.a();
                    if (interfaceC1966gA3 != null && p152lc.i.H(interfaceC1966gA3)) {
                        kotlin.jvm.internal.h.g(receiver, "$receiver");
                        if (!(receiver instanceof K)) {
                            StringBuilder sb5 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                            sb5.append(receiver);
                            sb5.append(", ");
                            throw new IllegalArgumentException(AbstractC1141j.s(kotlin.jvm.internal.k.f33897a, receiver.getClass(), sb5).toString());
                        }
                        InterfaceC1966g interfaceC1966gA4 = receiver.a();
                        kotlin.jvm.internal.h.e(interfaceC1966gA4, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                        kotlin.reflect.jvm.internal.impl.name.e eVarH = kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.h((InterfaceC1964e) interfaceC1966gA4);
                        String str = kotlin.reflect.jvm.internal.impl.builtins.jvm.d.f33999a;
                        kotlin.reflect.jvm.internal.impl.name.b bVarF = kotlin.reflect.jvm.internal.impl.builtins.jvm.d.f(eVarH);
                        if (bVarF != null) {
                            if (!xVar.f34372g && ((list = kotlin.reflect.jvm.internal.impl.builtins.jvm.d.f34009n) == null || !list.isEmpty())) {
                                Iterator it2 = list.iterator();
                                do {
                                    if (!it2.hasNext()) {
                                        objD2 = kotlin.reflect.jvm.internal.impl.load.kotlin.j.d(Jc.b.e(bVarF));
                                        break;
                                    }
                                } while (!((kotlin.reflect.jvm.internal.impl.builtins.jvm.c) it2.next()).f33997a.equals(bVarF));
                            } else {
                                objD2 = kotlin.reflect.jvm.internal.impl.load.kotlin.j.d(Jc.b.e(bVarF));
                                break;
                            }
                        }
                    }
                }
            }
        }
        if (objD2 != null) {
            Object objG = com.ugreen.unisdk.h6magic.custom.ota.a.g(objD2, xVar.f34367a);
            writeGenericType.invoke(kotlinType, objG, xVar);
            return objG;
        }
        K kS = kotlinType.s();
        if (kS instanceof C2036v) {
            C2036v c2036v = (C2036v) kS;
            AbstractC2037w abstractC2037w2 = c2036v.f34897a;
            if (abstractC2037w2 != null) {
                return D(kotlin.reflect.full.a.T(abstractC2037w2), xVar, writeGenericType);
            }
            LinkedHashSet types = c2036v.f34898b;
            kotlin.jvm.internal.h.g(types, "types");
            throw new AssertionError("There should be no intersection type in existing descriptors, but found: " + s.I0(types, null, null, null, null, 63));
        }
        InterfaceC1966g interfaceC1966gA5 = kS.a();
        if (interfaceC1966gA5 == null) {
            throw new UnsupportedOperationException("no descriptor for type constructor of " + kotlinType);
        }
        if (Oc.i.f(interfaceC1966gA5)) {
            return kotlin.reflect.jvm.internal.impl.load.kotlin.j.d("error/NonExistentClass");
        }
        boolean z12 = interfaceC1966gA5 instanceof InterfaceC1964e;
        if (z12 && p152lc.i.x(kotlinType)) {
            if (kotlinType.p().size() != 1) {
                throw new UnsupportedOperationException("arrays must have one type argument");
            }
            N n6 = (N) kotlinType.p().get(0);
            AbstractC2037w abstractC2037wB2 = n6.b();
            kotlin.jvm.internal.h.f(abstractC2037wB2, "getType(...)");
            if (n6.a() == Variance.IN_VARIANCE) {
                objD = kotlin.reflect.jvm.internal.impl.load.kotlin.j.d("java/lang/Object");
            } else {
                Variance varianceA = n6.a();
                kotlin.jvm.internal.h.f(varianceA, "getProjectionKind(...)");
                if (z11 || ((i3 = w.f34366a[varianceA.ordinal()]) == 1 ? (xVar2 = xVar.f34373h) == null : !(i3 == 2 ? (xVar2 = xVar.f34374i) != null : (xVar2 = xVar.f34371f) != null))) {
                    xVar2 = xVar;
                }
                objD = D(abstractC2037wB2, xVar2, writeGenericType);
            }
            return kotlin.reflect.jvm.internal.impl.load.kotlin.j.b("[" + kotlin.reflect.jvm.internal.impl.load.kotlin.j.h((kotlin.reflect.jvm.internal.impl.load.kotlin.o) objD));
        }
        if (!z12) {
            if (interfaceC1966gA5 instanceof Q) {
                AbstractC2037w abstractC2037wA = kotlin.reflect.full.a.A((Q) interfaceC1966gA5);
                if (kotlinType.t()) {
                    abstractC2037wA = kotlin.reflect.full.a.J(abstractC2037wA);
                }
                return D(abstractC2037wA, xVar, Vc.d.f5386a);
            }
            if ((interfaceC1966gA5 instanceof kotlin.reflect.jvm.internal.impl.descriptors.P) && xVar.j) {
                return D(((t) ((kotlin.reflect.jvm.internal.impl.descriptors.P) interfaceC1966gA5)).H1(), xVar, writeGenericType);
            }
            throw new UnsupportedOperationException("Unknown type " + kotlinType);
        }
        if (Gc.g.b(interfaceC1966gA5) && !xVar.f34368b && (abstractC2037w = (AbstractC2037w) AbstractC2018c.d(kotlinType, new HashSet())) != null) {
            return D(abstractC2037w, new x(xVar.f34367a, true, xVar.c, xVar.f34369d, xVar.f34370e, xVar.f34371f, xVar.f34372g, xVar.f34373h, xVar.f34374i, 512), writeGenericType);
        }
        if (z11) {
            kotlin.reflect.jvm.internal.impl.name.h hVar = p152lc.i.f35689e;
            if (p152lc.i.b((InterfaceC1964e) interfaceC1966gA5, p152lc.n.f35715Q)) {
                mVarD = kotlin.reflect.jvm.internal.impl.load.kotlin.j.d("java/lang/Class");
            } else {
                interfaceC1964e = (InterfaceC1964e) interfaceC1966gA5;
                kotlin.jvm.internal.h.f(interfaceC1964e.a(), "getOriginal(...)");
                if (interfaceC1964e.getKind() == ClassKind.ENUM_ENTRY) {
                    InterfaceC1969j interfaceC1969jG = interfaceC1964e.g();
                    kotlin.jvm.internal.h.e(interfaceC1969jG, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    interfaceC1964e = (InterfaceC1964e) interfaceC1969jG;
                }
                InterfaceC1964e interfaceC1964eA = interfaceC1964e.a();
                kotlin.jvm.internal.h.f(interfaceC1964eA, "getOriginal(...)");
                mVarD = kotlin.reflect.jvm.internal.impl.load.kotlin.j.d(f(interfaceC1964eA, jVar));
            }
        } else {
            interfaceC1964e = (InterfaceC1964e) interfaceC1966gA5;
            kotlin.jvm.internal.h.f(interfaceC1964e.a(), "getOriginal(...)");
            if (interfaceC1964e.getKind() == ClassKind.ENUM_ENTRY) {
                InterfaceC1969j interfaceC1969jG2 = interfaceC1964e.g();
                kotlin.jvm.internal.h.e(interfaceC1969jG2, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                interfaceC1964e = (InterfaceC1964e) interfaceC1969jG2;
            }
            InterfaceC1964e interfaceC1964eA2 = interfaceC1964e.a();
            kotlin.jvm.internal.h.f(interfaceC1964eA2, "getOriginal(...)");
            mVarD = kotlin.reflect.jvm.internal.impl.load.kotlin.j.d(f(interfaceC1964eA2, jVar));
        }
        writeGenericType.invoke(kotlinType, mVarD, xVar);
        return mVarD;
    }

    public static int E(int i3, int i10, int i11) {
        int iO = O(i3, i11);
        int iO2 = O(i10, i11);
        int i12 = 0;
        if (iO2 != 0) {
            int iM = 1 << m(i11);
            while (iO != 0) {
                if (((byte) (iO & 1)) == 1) {
                    i12 ^= iO2;
                }
                iO >>>= 1;
                iO2 <<= 1;
                if (iO2 >= iM) {
                    iO2 ^= i11;
                }
            }
        }
        return i12;
    }

    public static void F(int[] iArr, int[] iArr2, int[] iArr3) {
        Q3.l.M(iArr, iArr2, iArr3);
        long j = ((long) iArr2[6]) & 4294967295L;
        long j2 = ((long) iArr2[7]) & 4294967295L;
        long j3 = ((long) iArr2[8]) & 4294967295L;
        long j9 = ((long) iArr2[9]) & 4294967295L;
        long j10 = ((long) iArr2[10]) & 4294967295L;
        long j11 = ((long) iArr2[11]) & 4294967295L;
        long j12 = ((long) iArr[6]) & 4294967295L;
        long j13 = j12 * j;
        iArr3[12] = (int) j13;
        long j14 = (j12 * j2) + (j13 >>> 32);
        iArr3[13] = (int) j14;
        long j15 = (j12 * j3) + (j14 >>> 32);
        iArr3[14] = (int) j15;
        long j16 = (j12 * j9) + (j15 >>> 32);
        iArr3[15] = (int) j16;
        long j17 = (j12 * j10) + (j16 >>> 32);
        iArr3[16] = (int) j17;
        long j18 = (j12 * j11) + (j17 >>> 32);
        iArr3[17] = (int) j18;
        iArr3[18] = (int) (j18 >>> 32);
        int i3 = 12;
        int i10 = 1;
        while (i10 < 6) {
            int i11 = i3 + 1;
            int i12 = i10;
            long j19 = ((long) iArr[6 + i10]) & 4294967295L;
            long j20 = j3;
            long j21 = (j19 * j) + (((long) iArr3[i11]) & 4294967295L);
            iArr3[i11] = (int) j21;
            int i13 = i3 + 2;
            long j22 = (j19 * j2) + (((long) iArr3[i13]) & 4294967295L) + (j21 >>> 32);
            iArr3[i13] = (int) j22;
            int i14 = i3 + 3;
            long j23 = (j19 * j20) + (((long) iArr3[i14]) & 4294967295L) + (j22 >>> 32);
            iArr3[i14] = (int) j23;
            int i15 = i3 + 4;
            long j24 = (j19 * j9) + (((long) iArr3[i15]) & 4294967295L) + (j23 >>> 32);
            iArr3[i15] = (int) j24;
            int i16 = i3 + 5;
            long j25 = (j19 * j10) + (((long) iArr3[i16]) & 4294967295L) + (j24 >>> 32);
            iArr3[i16] = (int) j25;
            int i17 = i3 + 6;
            long j26 = (j19 * j11) + (((long) iArr3[i17]) & 4294967295L) + (j25 >>> 32);
            iArr3[i17] = (int) j26;
            iArr3[i3 + 7] = (int) (j26 >>> 32);
            i10 = i12 + 1;
            i3 = i11;
            j3 = j20;
        }
        int iG = Q3.l.g(iArr3, iArr3);
        int iF = Q3.l.f(18, 12, iArr3, iArr3, Q3.l.f(0, 6, iArr3, iArr3, 0) + iG) + iG;
        int[] iArr4 = new int[6];
        int[] iArr5 = new int[6];
        boolean z10 = Q3.l.r(iArr, iArr, iArr4) != Q3.l.r(iArr2, iArr2, iArr5);
        int[] iArr6 = new int[12];
        Q3.l.M(iArr4, iArr5, iArr6);
        com.facebook.imagepipeline.nativecode.b.f(iArr3, 24, iF + (z10 ? com.facebook.imagepipeline.nativecode.b.d(12, 6, iArr6, iArr3) : com.facebook.imagepipeline.nativecode.b.h0(12, 6, iArr6, iArr3)), 18);
    }

    public static final void G(LicenseInfo licenseInfo, String str) {
        if (licenseInfo == null) {
            throw new IllegalArgumentException("SparkChain credential payload is missing");
        }
        String sdkLicenseCode = licenseInfo.getSdkLicenseCode();
        if (sdkLicenseCode == null || q.N0(sdkLicenseCode)) {
            if (str == null || q.N0(str)) {
                throw new IllegalArgumentException("SparkChain license code is missing");
            }
            licenseInfo.setSdkLicenseCode(str);
        }
        String appId = licenseInfo.getAppId();
        if (appId == null || q.N0(appId)) {
            throw new IllegalArgumentException("SparkChain appId is missing");
        }
        String apiKey = licenseInfo.getApiKey();
        if (apiKey == null || q.N0(apiKey)) {
            throw new IllegalArgumentException("SparkChain apiKey is missing");
        }
        String apiSecret = licenseInfo.getApiSecret();
        if (apiSecret == null || q.N0(apiSecret)) {
            throw new IllegalArgumentException("SparkChain apiSecret is missing");
        }
        String rtAsrApiKey = licenseInfo.getRtAsrApiKey();
        if (rtAsrApiKey == null || q.N0(rtAsrApiKey)) {
            throw new IllegalArgumentException("SparkChain rtAsrApiKey is missing");
        }
    }

    public static C1718q H(AbstractC0924k0 abstractC0924k0) {
        WeakHashMap weakHashMap = C1718q.f29777i;
        synchronized (weakHashMap) {
            Set setEntrySet = weakHashMap.entrySet();
            kotlin.jvm.internal.h.f(setEntrySet, "<get-entries>(...)");
            Iterator it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry it2 = (Map.Entry) it.next();
                kotlin.jvm.internal.h.g(it2, "it");
                if (((WeakReference) it2.getValue()).get() == null) {
                    it.remove();
                }
            }
            WeakReference weakReference = (WeakReference) weakHashMap.get(abstractC0924k0);
            C1718q c1718q = weakReference != null ? (C1718q) weakReference.get() : null;
            if (c1718q != null) {
                return c1718q;
            }
            C1718q c1718q2 = new C1718q();
            weakHashMap.put(abstractC0924k0, new WeakReference(c1718q2));
            return c1718q2;
        }
    }

    public static D I(int i3) {
        int numberOfCameras = Camera.getNumberOfCameras();
        if (numberOfCameras == 0) {
            Log.w("com.bumptech.glide.c", "No cameras!");
            return null;
        }
        if (i3 >= numberOfCameras) {
            Log.w("com.bumptech.glide.c", "Requested camera does not exist: " + i3);
            return null;
        }
        if (i3 <= -1) {
            i3 = 0;
            int i10 = 0;
            while (i10 < numberOfCameras) {
                Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
                Camera.getCameraInfo(i10, cameraInfo);
                if (CameraFacing.values()[cameraInfo.facing] == CameraFacing.BACK) {
                    break;
                }
                i10++;
            }
            if (i10 == numberOfCameras) {
                Log.i("com.bumptech.glide.c", "No camera facing " + CameraFacing.BACK + "; returning camera #0");
            } else {
                i3 = i10;
            }
        }
        Log.i("com.bumptech.glide.c", "Opening camera #" + i3);
        Camera.CameraInfo cameraInfo2 = new Camera.CameraInfo();
        Camera.getCameraInfo(i3, cameraInfo2);
        Camera cameraOpen = Camera.open(i3);
        if (cameraOpen == null) {
            return null;
        }
        return new D(i3, cameraOpen, CameraFacing.values()[cameraInfo2.facing], cameraInfo2.orientation);
    }

    public static final TuyaPlatformConfig J(String str) {
        JsonElement jsonElement;
        Gson gson = new Gson();
        JsonObject asJsonObject = (JsonObject) gson.fromJson(str, JsonObject.class);
        if (asJsonObject != null && (jsonElement = asJsonObject.get("platformConfig")) != null && jsonElement.isJsonObject()) {
            asJsonObject = asJsonObject.getAsJsonObject("platformConfig");
        }
        TuyaPlatformConfig tuyaPlatformConfig = (TuyaPlatformConfig) gson.fromJson((JsonElement) asJsonObject, TuyaPlatformConfig.class);
        if (tuyaPlatformConfig == null) {
            throw new IllegalArgumentException("Tuya platform config payload is missing");
        }
        String appKey = tuyaPlatformConfig.getAppKey();
        if (appKey == null || q.N0(appKey)) {
            throw new IllegalArgumentException("Tuya apiKey is missing");
        }
        String appSecret = tuyaPlatformConfig.getAppSecret();
        if (appSecret == null || q.N0(appSecret)) {
            throw new IllegalArgumentException("Tuya apiSecret is missing");
        }
        String appId = tuyaPlatformConfig.getAppId();
        if (appId == null || q.N0(appId)) {
            throw new IllegalArgumentException("Tuya appId is missing");
        }
        String productKey = tuyaPlatformConfig.getProductKey();
        if (productKey == null || q.N0(productKey)) {
            throw new IllegalArgumentException("Tuya productKey is missing");
        }
        String uid = tuyaPlatformConfig.getUid();
        if (uid == null || q.N0(uid)) {
            throw new IllegalArgumentException("Tuya uid is missing");
        }
        String password = tuyaPlatformConfig.getPassword();
        if (password == null || q.N0(password)) {
            throw new IllegalArgumentException("Tuya password is missing");
        }
        return tuyaPlatformConfig;
    }

    public static XMSSNode L(org.bouncycastle.pqc.crypto.xmss.i iVar, XMSSNode xMSSNode, XMSSNode xMSSNode2, org.bouncycastle.pqc.crypto.xmss.k kVar) {
        if (xMSSNode == null) {
            throw new NullPointerException("left == null");
        }
        if (xMSSNode2 == null) {
            throw new NullPointerException("right == null");
        }
        if (xMSSNode.getHeight() != xMSSNode2.getHeight()) {
            throw new IllegalStateException("height of both nodes must be equal");
        }
        byte[] bArr = iVar.f36641d;
        A.n nVar = iVar.f36640b;
        byte[] bArrB = org.bouncycastle.util.d.b(bArr);
        if (kVar instanceof org.bouncycastle.pqc.crypto.xmss.g) {
            org.bouncycastle.pqc.crypto.xmss.g gVar = (org.bouncycastle.pqc.crypto.xmss.g) kVar;
            org.bouncycastle.pqc.crypto.xmss.f fVar = new org.bouncycastle.pqc.crypto.xmss.f(0);
            fVar.c = gVar.f36644a;
            fVar.f36645b = gVar.f36645b;
            fVar.f36630e = gVar.f36633e;
            fVar.f36631f = gVar.f36634f;
            fVar.f36632g = gVar.f36635g;
            fVar.f36646d = 0;
            kVar = new org.bouncycastle.pqc.crypto.xmss.g(fVar);
        } else if (kVar instanceof org.bouncycastle.pqc.crypto.xmss.e) {
            org.bouncycastle.pqc.crypto.xmss.e eVar = (org.bouncycastle.pqc.crypto.xmss.e) kVar;
            org.bouncycastle.pqc.crypto.xmss.d dVar = new org.bouncycastle.pqc.crypto.xmss.d();
            dVar.c = eVar.f36644a;
            dVar.f36645b = eVar.f36645b;
            dVar.f36626e = eVar.f36628e;
            dVar.f36627f = eVar.f36629f;
            dVar.f36646d = 0;
            kVar = new org.bouncycastle.pqc.crypto.xmss.e(dVar);
        }
        byte[] bArrN = nVar.n(bArrB, kVar.a());
        if (kVar instanceof org.bouncycastle.pqc.crypto.xmss.g) {
            org.bouncycastle.pqc.crypto.xmss.g gVar2 = (org.bouncycastle.pqc.crypto.xmss.g) kVar;
            org.bouncycastle.pqc.crypto.xmss.f fVar2 = new org.bouncycastle.pqc.crypto.xmss.f(0);
            fVar2.c = gVar2.f36644a;
            fVar2.f36645b = gVar2.f36645b;
            fVar2.f36630e = gVar2.f36633e;
            fVar2.f36631f = gVar2.f36634f;
            fVar2.f36632g = gVar2.f36635g;
            fVar2.f36646d = 1;
            kVar = new org.bouncycastle.pqc.crypto.xmss.g(fVar2);
        } else if (kVar instanceof org.bouncycastle.pqc.crypto.xmss.e) {
            org.bouncycastle.pqc.crypto.xmss.e eVar2 = (org.bouncycastle.pqc.crypto.xmss.e) kVar;
            org.bouncycastle.pqc.crypto.xmss.d dVar2 = new org.bouncycastle.pqc.crypto.xmss.d();
            dVar2.c = eVar2.f36644a;
            dVar2.f36645b = eVar2.f36645b;
            dVar2.f36626e = eVar2.f36628e;
            dVar2.f36627f = eVar2.f36629f;
            dVar2.f36646d = 1;
            kVar = new org.bouncycastle.pqc.crypto.xmss.e(dVar2);
        }
        byte[] bArrN2 = nVar.n(bArrB, kVar.a());
        if (kVar instanceof org.bouncycastle.pqc.crypto.xmss.g) {
            org.bouncycastle.pqc.crypto.xmss.g gVar3 = (org.bouncycastle.pqc.crypto.xmss.g) kVar;
            org.bouncycastle.pqc.crypto.xmss.f fVar3 = new org.bouncycastle.pqc.crypto.xmss.f(0);
            fVar3.c = gVar3.f36644a;
            fVar3.f36645b = gVar3.f36645b;
            fVar3.f36630e = gVar3.f36633e;
            fVar3.f36631f = gVar3.f36634f;
            fVar3.f36632g = gVar3.f36635g;
            fVar3.f36646d = 2;
            kVar = new org.bouncycastle.pqc.crypto.xmss.g(fVar3);
        } else if (kVar instanceof org.bouncycastle.pqc.crypto.xmss.e) {
            org.bouncycastle.pqc.crypto.xmss.e eVar3 = (org.bouncycastle.pqc.crypto.xmss.e) kVar;
            org.bouncycastle.pqc.crypto.xmss.d dVar3 = new org.bouncycastle.pqc.crypto.xmss.d();
            dVar3.c = eVar3.f36644a;
            dVar3.f36645b = eVar3.f36645b;
            dVar3.f36626e = eVar3.f36628e;
            dVar3.f36627f = eVar3.f36629f;
            dVar3.f36646d = 2;
            kVar = new org.bouncycastle.pqc.crypto.xmss.e(dVar3);
        }
        byte[] bArrN3 = nVar.n(bArrB, kVar.a());
        int i3 = iVar.f36639a.f10688a;
        int i10 = i3 * 2;
        byte[] bArr2 = new byte[i10];
        for (int i11 = 0; i11 < i3; i11++) {
            bArr2[i11] = (byte) (xMSSNode.getValue()[i11] ^ bArrN2[i11]);
        }
        for (int i12 = 0; i12 < i3; i12++) {
            bArr2[i12 + i3] = (byte) (xMSSNode2.getValue()[i12] ^ bArrN3[i12]);
        }
        int length = bArrN.length;
        int i13 = nVar.f32b;
        if (length != i13) {
            throw new IllegalArgumentException("wrong key length");
        }
        if (i10 != i13 * 2) {
            throw new IllegalArgumentException("wrong in length");
        }
        return new XMSSNode(xMSSNode.getHeight(), nVar.s(1, bArrN, bArr2));
    }

    public static final void M(androidx.collection.f map, Function1 function1) {
        kotlin.jvm.internal.h.g(map, "map");
        androidx.collection.f fVar = new androidx.collection.f(999);
        int i3 = map.c;
        int i10 = 0;
        int i11 = 0;
        while (i10 < i3) {
            fVar.put(map.f(i10), map.j(i10));
            i10++;
            i11++;
            if (i11 == 999) {
                function1.invoke(fVar);
                fVar.clear();
                i11 = 0;
            }
        }
        if (i11 > 0) {
            function1.invoke(fVar);
        }
    }

    public static void N(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (checkableImageButton.getDrawable() == null || colorStateList == null || !colorStateList.isStateful()) {
            return;
        }
        int[] drawableState = textInputLayout.getDrawableState();
        int[] drawableState2 = checkableImageButton.getDrawableState();
        int length = drawableState.length;
        int[] iArrCopyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
        System.arraycopy(drawableState2, 0, iArrCopyOf, length, drawableState2.length);
        int colorForState = colorStateList.getColorForState(iArrCopyOf, colorStateList.getDefaultColor());
        Drawable drawableMutate = drawable.mutate();
        drawableMutate.setTintList(ColorStateList.valueOf(colorForState));
        checkableImageButton.setImageDrawable(drawableMutate);
    }

    public static int O(int i3, int i10) {
        if (i10 == 0) {
            System.err.println("Error: to be divided by 0");
            return 0;
        }
        while (m(i3) >= m(i10)) {
            i3 ^= i10 << (m(i3) - m(i10));
        }
        return i3;
    }

    public static final String P(ArrayList arrayList, String deviceName, String str) {
        String string;
        Object next;
        String serialNo;
        String string2;
        kotlin.jvm.internal.h.g(deviceName, "deviceName");
        if (str == null || (string = q.l1(str).toString()) == null || string.length() <= 0) {
            string = null;
        }
        if (string != null) {
            return string;
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!kotlin.jvm.internal.h.b(((ProductsBean) next).getProductName(), deviceName));
        ProductsBean productsBean = (ProductsBean) next;
        if (productsBean == null || (serialNo = productsBean.getSerialNo()) == null || (string2 = q.l1(serialNo).toString()) == null || string2.length() <= 0) {
            return null;
        }
        return string2;
    }

    public static void S(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        boolean zHasOnClickListeners = checkableImageButton.hasOnClickListeners();
        boolean z10 = onLongClickListener != null;
        boolean z11 = zHasOnClickListeners || z10;
        checkableImageButton.setFocusable(z11);
        checkableImageButton.setClickable(zHasOnClickListeners);
        checkableImageButton.setPressable(zHasOnClickListeners);
        checkableImageButton.setLongClickable(z10);
        checkableImageButton.setImportantForAccessibility(z11 ? 1 : 2);
    }

    public static void T(w2.e eVar, long j) {
        if (!(j >= 0)) {
            throw new IllegalArgumentException();
        }
        while (j > 0) {
            long jSkip = eVar.skip(j);
            if (jSkip <= 0) {
                if (eVar.read() == -1) {
                    return;
                } else {
                    jSkip = 1;
                }
            }
            j -= jSkip;
        }
    }

    public static void U(int[] iArr, int[] iArr2) {
        Q3.l.Z(iArr, iArr2);
        long j = 4294967295L;
        long j2 = ((long) iArr[6]) & 4294967295L;
        int i3 = 5;
        int i10 = 12;
        int i11 = 0;
        while (true) {
            int i12 = i3 - 1;
            long j3 = ((long) iArr[i3 + 6]) & j;
            long j9 = j3 * j3;
            long j10 = j;
            iArr2[i10 + 11] = ((int) (j9 >>> 33)) | (i11 << 31);
            int i13 = i10 - 2;
            iArr2[i10 + 10] = (int) (j9 >>> 1);
            i11 = (int) j9;
            if (i12 <= 0) {
                long j11 = j2 * j2;
                iArr2[12] = (int) j11;
                long j12 = ((long) iArr[7]) & j10;
                long j13 = ((long) iArr2[14]) & j10;
                long j14 = (j12 * j2) + ((((long) (i11 << 31)) & j10) | (j11 >>> 33));
                int i14 = (int) j14;
                iArr2[13] = (i14 << 1) | (((int) (j11 >>> 32)) & 1);
                long j15 = ((long) iArr[8]) & j10;
                long j16 = ((long) iArr2[15]) & j10;
                long j17 = ((long) iArr2[16]) & j10;
                long j18 = (j15 * j2) + j13 + (j14 >>> 32);
                int i15 = (int) j18;
                iArr2[14] = (i15 << 1) | (i14 >>> 31);
                long jC = D0.c.c(j15, j12, j18 >>> 32, j16);
                long j19 = j17 + (jC >>> 32);
                long j20 = ((long) iArr[9]) & j10;
                long j21 = (((long) iArr2[17]) & j10) + (j19 >>> 32);
                long j22 = (((long) iArr2[18]) & j10) + (j21 >>> 32);
                long j23 = (j20 * j2) + (jC & j10);
                int i16 = (int) j23;
                iArr2[15] = (i15 >>> 31) | (i16 << 1);
                long jC2 = D0.c.c(j20, j12, j23 >>> 32, j19 & j10);
                long jC3 = D0.c.c(j20, j15, jC2 >>> 32, j21 & j10);
                long j24 = j22 + (jC3 >>> 32);
                long j25 = jC3 & j10;
                long j26 = ((long) iArr[10]) & j10;
                long j27 = (((long) iArr2[19]) & j10) + (j24 >>> 32);
                long j28 = j24 & j10;
                long j29 = (((long) iArr2[20]) & j10) + (j27 >>> 32);
                long j30 = j27 & j10;
                long j31 = (j26 * j2) + (jC2 & j10);
                int i17 = (int) j31;
                iArr2[16] = (i17 << 1) | (i16 >>> 31);
                long jC4 = D0.c.c(j26, j12, j31 >>> 32, j25);
                long jC5 = D0.c.c(j26, j15, jC4 >>> 32, j28);
                long jC6 = D0.c.c(j26, j20, jC5 >>> 32, j30);
                long j32 = jC5 & j10;
                long j33 = j29 + (jC6 >>> 32);
                long j34 = jC6 & j10;
                long j35 = ((long) iArr[11]) & j10;
                long j36 = (((long) iArr2[21]) & j10) + (j33 >>> 32);
                long j37 = j33 & j10;
                long j38 = (((long) iArr2[22]) & j10) + (j36 >>> 32);
                long j39 = j36 & j10;
                long j40 = (j35 * j2) + (jC4 & j10);
                int i18 = (int) j40;
                iArr2[17] = (i17 >>> 31) | (i18 << 1);
                int i19 = i18 >>> 31;
                long jC7 = D0.c.c(j35, j12, j40 >>> 32, j32);
                long jC8 = D0.c.c(j35, j15, jC7 >>> 32, j34);
                long jC9 = D0.c.c(j35, j20, jC8 >>> 32, j37);
                long jC10 = D0.c.c(j35, j26, jC9 >>> 32, j39);
                long j41 = j38 + (jC10 >>> 32);
                int i20 = (int) jC7;
                iArr2[18] = i19 | (i20 << 1);
                int i21 = i20 >>> 31;
                int i22 = (int) jC8;
                iArr2[19] = i21 | (i22 << 1);
                int i23 = i22 >>> 31;
                int i24 = (int) jC9;
                iArr2[20] = i23 | (i24 << 1);
                int i25 = i24 >>> 31;
                int i26 = (int) jC10;
                iArr2[21] = i25 | (i26 << 1);
                int i27 = i26 >>> 31;
                int i28 = (int) j41;
                iArr2[22] = i27 | (i28 << 1);
                iArr2[23] = ((iArr2[23] + ((int) (j41 >>> 32))) << 1) | (i28 >>> 31);
                int iG = Q3.l.g(iArr2, iArr2);
                int iF = Q3.l.f(18, 12, iArr2, iArr2, Q3.l.f(0, 6, iArr2, iArr2, 0) + iG) + iG;
                int[] iArr3 = new int[6];
                Q3.l.r(iArr, iArr, iArr3);
                int[] iArr4 = new int[12];
                Q3.l.Z(iArr3, iArr4);
                com.facebook.imagepipeline.nativecode.b.f(iArr2, 24, com.facebook.imagepipeline.nativecode.b.h0(12, 6, iArr4, iArr2) + iF, 18);
                return;
            }
            i10 = i13;
            i3 = i12;
            j = j10;
        }
    }

    public static void a(File file, long j, byte[] bArr) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        try {
            randomAccessFile.seek(12L);
            byte[] bArrF = Q8.l.f((int) (((long) 1024) + j), false);
            randomAccessFile.write(bArrF);
            Ne.b bVar = Ne.d.f3853a;
            bVar.e("Write OTA header length:%s", Q8.l.c(bArrF));
            randomAccessFile.seek(33L);
            randomAccessFile.write(bArr);
            byte[] bArrF2 = Q8.l.f((int) j, false);
            randomAccessFile.seek(40L);
            randomAccessFile.write(bArrF2);
            bVar.e("Write MP header length:%s", Q8.l.c(bArrF2));
            I8.f.b(randomAccessFile);
            randomAccessFile.close();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                R5.a.k(randomAccessFile, th);
                throw th2;
            }
        }
    }

    public static void b(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null) {
            drawable = drawable.mutate();
            if (colorStateList == null || !colorStateList.isStateful()) {
                drawable.setTintList(colorStateList);
            } else {
                int[] drawableState = textInputLayout.getDrawableState();
                int[] drawableState2 = checkableImageButton.getDrawableState();
                int length = drawableState.length;
                int[] iArrCopyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
                System.arraycopy(drawableState2, 0, iArrCopyOf, length, drawableState2.length);
                drawable.setTintList(ColorStateList.valueOf(colorStateList.getColorForState(iArrCopyOf, colorStateList.getDefaultColor())));
            }
            if (mode != null) {
                drawable.setTintMode(mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    public static void c(File file, long j, byte[] bArr) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        try {
            randomAccessFile.seek(50L);
            byte[] bArrF = Q8.l.f((int) (((long) 1024) + j), false);
            randomAccessFile.write(bArrF);
            randomAccessFile.seek(66L);
            randomAccessFile.write(bArrF);
            Ne.b bVar = Ne.d.f3853a;
            bVar.e("Write OTA header length:%s", Q8.l.c(bArrF));
            randomAccessFile.seek(61L);
            randomAccessFile.write(bArr);
            randomAccessFile.seek(516L);
            randomAccessFile.write(bArr);
            byte[] bArrF2 = Q8.l.f((int) j, false);
            randomAccessFile.seek(520L);
            randomAccessFile.write(bArrF2);
            bVar.e("Write MP header length:%s", Q8.l.c(bArrF2));
            I8.b.c(randomAccessFile);
            randomAccessFile.close();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                R5.a.k(randomAccessFile, th);
                throw th2;
            }
        }
    }

    public static final Bundle d(Pair... pairArr) {
        Bundle bundle = new Bundle(pairArr.length);
        for (Pair pair : pairArr) {
            String str = (String) pair.component1();
            Object objComponent2 = pair.component2();
            if (objComponent2 == null) {
                bundle.putString(str, null);
            } else if (objComponent2 instanceof Boolean) {
                bundle.putBoolean(str, ((Boolean) objComponent2).booleanValue());
            } else if (objComponent2 instanceof Byte) {
                bundle.putByte(str, ((Number) objComponent2).byteValue());
            } else if (objComponent2 instanceof Character) {
                bundle.putChar(str, ((Character) objComponent2).charValue());
            } else if (objComponent2 instanceof Double) {
                bundle.putDouble(str, ((Number) objComponent2).doubleValue());
            } else if (objComponent2 instanceof Float) {
                bundle.putFloat(str, ((Number) objComponent2).floatValue());
            } else if (objComponent2 instanceof Integer) {
                bundle.putInt(str, ((Number) objComponent2).intValue());
            } else if (objComponent2 instanceof Long) {
                bundle.putLong(str, ((Number) objComponent2).longValue());
            } else if (objComponent2 instanceof Short) {
                bundle.putShort(str, ((Number) objComponent2).shortValue());
            } else if (objComponent2 instanceof Bundle) {
                bundle.putBundle(str, (Bundle) objComponent2);
            } else if (objComponent2 instanceof CharSequence) {
                bundle.putCharSequence(str, (CharSequence) objComponent2);
            } else if (objComponent2 instanceof Parcelable) {
                bundle.putParcelable(str, (Parcelable) objComponent2);
            } else if (objComponent2 instanceof boolean[]) {
                bundle.putBooleanArray(str, (boolean[]) objComponent2);
            } else if (objComponent2 instanceof byte[]) {
                bundle.putByteArray(str, (byte[]) objComponent2);
            } else if (objComponent2 instanceof char[]) {
                bundle.putCharArray(str, (char[]) objComponent2);
            } else if (objComponent2 instanceof double[]) {
                bundle.putDoubleArray(str, (double[]) objComponent2);
            } else if (objComponent2 instanceof float[]) {
                bundle.putFloatArray(str, (float[]) objComponent2);
            } else if (objComponent2 instanceof int[]) {
                bundle.putIntArray(str, (int[]) objComponent2);
            } else if (objComponent2 instanceof long[]) {
                bundle.putLongArray(str, (long[]) objComponent2);
            } else if (objComponent2 instanceof short[]) {
                bundle.putShortArray(str, (short[]) objComponent2);
            } else if (objComponent2 instanceof Object[]) {
                Class<?> componentType = objComponent2.getClass().getComponentType();
                kotlin.jvm.internal.h.d(componentType);
                if (Parcelable.class.isAssignableFrom(componentType)) {
                    bundle.putParcelableArray(str, (Parcelable[]) objComponent2);
                } else if (String.class.isAssignableFrom(componentType)) {
                    bundle.putStringArray(str, (String[]) objComponent2);
                } else if (CharSequence.class.isAssignableFrom(componentType)) {
                    bundle.putCharSequenceArray(str, (CharSequence[]) objComponent2);
                } else {
                    if (!Serializable.class.isAssignableFrom(componentType)) {
                        throw new IllegalArgumentException("Illegal value array type " + componentType.getCanonicalName() + " for key \"" + str + StringUtil.DOUBLE_QUOTE);
                    }
                    bundle.putSerializable(str, (Serializable) objComponent2);
                }
            } else if (objComponent2 instanceof Serializable) {
                bundle.putSerializable(str, (Serializable) objComponent2);
            } else if (objComponent2 instanceof IBinder) {
                bundle.putBinder(str, (IBinder) objComponent2);
            } else if (objComponent2 instanceof Size) {
                bundle.putSize(str, (Size) objComponent2);
            } else {
                if (!(objComponent2 instanceof SizeF)) {
                    throw new IllegalArgumentException("Illegal value type " + objComponent2.getClass().getCanonicalName() + " for key \"" + str + StringUtil.DOUBLE_QUOTE);
                }
                bundle.putSizeF(str, (SizeF) objComponent2);
            }
        }
        return bundle;
    }

    public static final float e(int i3, androidx.compose.foundation.gestures.snapping.e eVar) {
        ((Y0.v) eVar).getClass();
        float f10 = r.f9148a;
        return i3 - 0;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0020  */
    public static final String f(InterfaceC1964e klass, kotlin.reflect.jvm.internal.impl.load.kotlin.j typeMappingConfiguration) {
        kotlin.jvm.internal.h.g(klass, "klass");
        kotlin.jvm.internal.h.g(typeMappingConfiguration, "typeMappingConfiguration");
        InterfaceC1969j interfaceC1969jG = klass.g();
        kotlin.jvm.internal.h.f(interfaceC1969jG, "getContainingDeclaration(...)");
        kotlin.reflect.jvm.internal.impl.name.h name = klass.getName();
        if (name != null) {
            kotlin.reflect.jvm.internal.impl.name.h hVar = kotlin.reflect.jvm.internal.impl.name.j.f34456a;
            if (name.f34453b) {
                name = kotlin.reflect.jvm.internal.impl.name.j.c;
            }
        } else {
            name = kotlin.reflect.jvm.internal.impl.name.j.c;
        }
        String strC = name.c();
        if (interfaceC1969jG instanceof C) {
            kotlin.reflect.jvm.internal.impl.name.c cVar = ((B) ((C) interfaceC1969jG)).f37178f;
            if (cVar.d()) {
                return strC;
            }
            return kotlin.text.x.r0('.', cVar.b(), '/') + '/' + strC;
        }
        InterfaceC1964e interfaceC1964e = interfaceC1969jG instanceof InterfaceC1964e ? (InterfaceC1964e) interfaceC1969jG : null;
        if (interfaceC1964e != null) {
            return androidx.compose.foundation.text.o.g('$', f(interfaceC1964e, typeMappingConfiguration), strC);
        }
        throw new IllegalArgumentException("Unexpected container: " + interfaceC1969jG + " for " + klass);
    }

    public static final int g(AbstractC2037w abstractC2037w) {
        kotlin.jvm.internal.h.g(abstractC2037w, "<this>");
        p177nc.b bVarC = abstractC2037w.getAnnotations().c(p152lc.n.f35741q);
        if (bVarC == null) {
            return 0;
        }
        kotlin.reflect.jvm.internal.impl.resolve.constants.g gVar = (kotlin.reflect.jvm.internal.impl.resolve.constants.g) E.K(p152lc.o.f35752e, bVarC.a());
        kotlin.jvm.internal.h.e(gVar, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.constants.IntValue");
        return ((Number) ((kotlin.reflect.jvm.internal.impl.resolve.constants.k) gVar).f34629a).intValue();
    }

    public static WritableNativeArray h(List list) {
        WritableNativeArray writableNativeArray = new WritableNativeArray();
        for (Object obj : list) {
            if (obj instanceof Map) {
                writableNativeArray.pushMap(i((Map) obj));
            } else if (obj instanceof List) {
                writableNativeArray.pushArray(h((List) obj));
            } else if (obj instanceof String) {
                writableNativeArray.pushString((String) obj);
            } else if (obj instanceof Integer) {
                writableNativeArray.pushInt(((Number) obj).intValue());
            } else if (obj instanceof Double) {
                writableNativeArray.pushDouble(((Number) obj).doubleValue());
            } else if (obj instanceof Boolean) {
                writableNativeArray.pushBoolean(((Boolean) obj).booleanValue());
            } else if (obj instanceof Long) {
                writableNativeArray.pushDouble(((Number) obj).longValue());
            } else if (obj == null) {
                writableNativeArray.pushNull();
            } else {
                writableNativeArray.pushString(obj.toString());
            }
        }
        return writableNativeArray;
    }

    public static WritableNativeMap i(Map map) {
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Map) {
                writableNativeMap.putMap(str, i((Map) value));
            } else if (value instanceof List) {
                writableNativeMap.putArray(str, h((List) value));
            } else if (value instanceof String) {
                writableNativeMap.putString(str, (String) value);
            } else if (value instanceof Integer) {
                writableNativeMap.putInt(str, ((Number) value).intValue());
            } else if (value instanceof Double) {
                writableNativeMap.putDouble(str, ((Number) value).doubleValue());
            } else if (value instanceof Boolean) {
                writableNativeMap.putBoolean(str, ((Boolean) value).booleanValue());
            } else if (value instanceof Long) {
                writableNativeMap.putDouble(str, ((Number) value).longValue());
            } else if (value == null) {
                writableNativeMap.putNull(str);
            } else {
                writableNativeMap.putString(str, value.toString());
            }
        }
        return writableNativeMap;
    }

    public static ImageView.ScaleType j(int i3) {
        if (i3 == 0) {
            return ImageView.ScaleType.FIT_XY;
        }
        if (i3 == 1) {
            return ImageView.ScaleType.FIT_START;
        }
        if (i3 == 2) {
            return ImageView.ScaleType.FIT_CENTER;
        }
        if (i3 == 3) {
            return ImageView.ScaleType.FIT_END;
        }
        if (i3 != 5) {
            return i3 != 6 ? ImageView.ScaleType.CENTER : ImageView.ScaleType.CENTER_INSIDE;
        }
        return ImageView.ScaleType.CENTER_CROP;
    }

    public static final kotlin.reflect.jvm.internal.impl.types.A k(p152lc.i iVar, p177nc.g gVar, AbstractC2037w abstractC2037w, List contextReceiverTypes, ArrayList arrayList, AbstractC2037w abstractC2037w2, boolean z10) {
        InterfaceC1964e interfaceC1964eJ;
        kotlin.jvm.internal.h.g(contextReceiverTypes, "contextReceiverTypes");
        ArrayList arrayList2 = new ArrayList(contextReceiverTypes.size() + arrayList.size() + (abstractC2037w != null ? 1 : 0) + 1);
        ArrayList arrayList3 = new ArrayList(u.h0(contextReceiverTypes));
        Iterator it = contextReceiverTypes.iterator();
        while (it.hasNext()) {
            arrayList3.add(kotlin.reflect.full.a.g((AbstractC2037w) it.next()));
        }
        arrayList2.addAll(arrayList3);
        Vc.k.b(arrayList2, abstractC2037w != null ? kotlin.reflect.full.a.g(abstractC2037w) : null);
        int i3 = 0;
        for (Object obj : arrayList) {
            int i10 = i3 + 1;
            if (i3 < 0) {
                kotlin.collections.t.g0();
                throw null;
            }
            arrayList2.add(kotlin.reflect.full.a.g((AbstractC2037w) obj));
            i3 = i10;
        }
        arrayList2.add(kotlin.reflect.full.a.g(abstractC2037w2));
        int size = contextReceiverTypes.size() + arrayList.size() + (abstractC2037w == null ? 0 : 1);
        if (z10) {
            interfaceC1964eJ = iVar.u(size);
        } else {
            kotlin.reflect.jvm.internal.impl.name.h hVar = p152lc.o.f35749a;
            interfaceC1964eJ = iVar.j("Function" + size);
        }
        kotlin.jvm.internal.h.d(interfaceC1964eJ);
        p177nc.g hVar2 = p177nc.f.f36174a;
        if (abstractC2037w != null) {
            kotlin.reflect.jvm.internal.impl.name.c cVar = p152lc.n.f35740p;
            if (!gVar.m(cVar)) {
                ArrayList arrayListQ0 = s.Q0(new p177nc.i(iVar, cVar, E.J()), gVar);
                gVar = arrayListQ0.isEmpty() ? hVar2 : new p177nc.h(arrayListQ0, 0);
            }
        }
        if (!contextReceiverTypes.isEmpty()) {
            int size2 = contextReceiverTypes.size();
            kotlin.reflect.jvm.internal.impl.name.c cVar2 = p152lc.n.f35741q;
            if (!gVar.m(cVar2)) {
                ArrayList arrayListQ1 = s.Q0(new p177nc.i(iVar, cVar2, E.N(new Pair(p152lc.o.f35752e, new kotlin.reflect.jvm.internal.impl.resolve.constants.k(size2)))), gVar);
                if (!arrayListQ1.isEmpty()) {
                    hVar2 = new p177nc.h(arrayListQ1, 0);
                }
                gVar = hVar2;
            }
        }
        return AbstractC2018c.s(AbstractC2018c.B(gVar), interfaceC1964eJ, arrayList2);
    }

    public static File l(Context context, File file, boolean z10) throws IOException {
        kotlin.jvm.internal.h.g(context, "context");
        File[] externalCacheDirs = context.getExternalCacheDirs();
        kotlin.jvm.internal.h.f(externalCacheDirs, "getExternalCacheDirs(context)");
        File file2 = (File) kotlin.collections.p.v0(externalCacheDirs);
        File file3 = null;
        if (file2 == null || (!file2.exists() && !file2.mkdirs())) {
            file2 = null;
        }
        if (file2 != null) {
            String str = new SimpleDateFormat("_yyyyMMdd_HHmmssSSS", Locale.US).format(new Date(System.currentTimeMillis()));
            kotlin.jvm.internal.h.f(str, "SimpleDateFormat(\"_yyyyM…le.US).format(Date(time))");
            file3 = new File(file2, str.concat(".bin"));
        }
        if (file3 == null || (file3.exists() && !file3.delete())) {
            throw new IOException("create result file fail");
        }
        byte[] bArr = {18};
        RandomAccessFile randomAccessFile = new RandomAccessFile(file3, "rw");
        try {
            byte[] bArr2 = new byte[4096];
            InputStream inputStreamOpen = context.getAssets().open(z10 ? "header_tp.bin" : "header.bin");
            long j = 0;
            long j2 = 0;
            while (true) {
                try {
                    int i3 = inputStreamOpen.read(bArr2);
                    if (i3 == -1) {
                        break;
                    }
                    j2 += (long) i3;
                    randomAccessFile.write(bArr2, 0, i3);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        R5.a.k(inputStreamOpen, th);
                        throw th2;
                    }
                }
                try {
                    throw th;
                } catch (Throwable th3) {
                    R5.a.k(randomAccessFile, th);
                    throw th3;
                }
            }
            Ne.d.f3853a.e("merge header.bin length:%d", Long.valueOf(j2));
            inputStreamOpen.close();
            ContentResolver contentResolver = context.getContentResolver();
            Uri uriFromFile = Uri.fromFile(file);
            kotlin.jvm.internal.h.f(uriFromFile, "fromFile(this)");
            InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uriFromFile);
            if (inputStreamOpenInputStream == null) {
                throw new IOException();
            }
            while (true) {
                try {
                    int i10 = inputStreamOpenInputStream.read(bArr2);
                    if (i10 == -1) {
                        break;
                    }
                    j += (long) i10;
                    randomAccessFile.write(bArr2, 0, i10);
                } catch (Throwable th4) {
                    try {
                        throw th4;
                    } catch (Throwable th5) {
                        R5.a.k(inputStreamOpenInputStream, th4);
                        throw th5;
                    }
                }
                throw th;
            }
            inputStreamOpenInputStream.close();
            if (z10) {
                a(file3, j, bArr);
            } else {
                c(file3, j, bArr);
            }
            randomAccessFile.close();
            return file3;
        } catch (Throwable th6) {
            throw th6;
        }
    }

    public static int m(int i3) {
        int i10 = -1;
        while (i3 != 0) {
            i10++;
            i3 >>>= 1;
        }
        return i10;
    }

    public static final kotlin.reflect.jvm.internal.impl.name.h o(AbstractC2037w abstractC2037w) {
        String str;
        p177nc.b bVarC = abstractC2037w.getAnnotations().c(p152lc.n.f35742r);
        if (bVarC != null) {
            Object objU0 = s.U0(bVarC.a().values());
            y yVar = objU0 instanceof y ? (y) objU0 : null;
            if (yVar != null && (str = (String) yVar.f34629a) != null) {
                if (!kotlin.reflect.jvm.internal.impl.name.h.f(str)) {
                    str = null;
                }
                if (str != null) {
                    return kotlin.reflect.jvm.internal.impl.name.h.e(str);
                }
            }
        }
        return null;
    }

    public static TextView p(Toolbar toolbar) {
        kotlin.jvm.internal.h.g(toolbar, "toolbar");
        int childCount = toolbar.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = toolbar.getChildAt(i3);
            if (childAt instanceof TextView) {
                TextView textView = (TextView) childAt;
                if (TextUtils.equals(textView.getText(), toolbar.getTitle())) {
                    return textView;
                }
            }
        }
        return null;
    }

    public static final int q(p129jc.f fVar) {
        kotlin.jvm.internal.h.g(fVar, "<this>");
        return fVar.a().size();
    }

    public static final List r(AbstractC2037w abstractC2037w) {
        kotlin.jvm.internal.h.g(abstractC2037w, "<this>");
        x(abstractC2037w);
        int iG = g(abstractC2037w);
        if (iG == 0) {
            return EmptyList.INSTANCE;
        }
        List listSubList = abstractC2037w.p().subList(0, iG);
        ArrayList arrayList = new ArrayList(u.h0(listSubList));
        Iterator it = listSubList.iterator();
        while (it.hasNext()) {
            arrayList.add(((N) it.next()).b());
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0042  */
    /* JADX WARN: Code duplicated, block: B:31:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v2 */
    public static String s(ReactApplicationContext reactApplicationContext, Uri uri, String str, String[] strArr) throws Throwable {
        Throwable th;
        Exception exc;
        Cursor cursorQuery;
        ?? r8 = 0;
        string = null;
        String string = null;
        try {
            try {
                cursorQuery = reactApplicationContext.getContentResolver().query(uri, new String[]{"_data"}, str, strArr, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                        }
                    } catch (Exception e10) {
                        exc = e10;
                        exc.printStackTrace();
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return null;
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return string;
            } catch (Throwable th2) {
                th = th2;
                r8 = reactApplicationContext;
                if (r8 != 0) {
                    throw th;
                }
                r8.close();
                throw th;
            }
        } catch (Exception e11) {
            exc = e11;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (r8 != 0) {
                throw th;
            }
            r8.close();
            throw th;
        }
    }

    public static final p165mc.k u(InterfaceC1966g interfaceC1966g) {
        if (!(interfaceC1966g instanceof InterfaceC1964e) || !p152lc.i.H(interfaceC1966g)) {
            return null;
        }
        kotlin.reflect.jvm.internal.impl.name.e eVarH = kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.h(interfaceC1966g);
        if (!eVarH.d() || eVarH.f34448a.isEmpty()) {
            return null;
        }
        p165mc.m mVar = p165mc.m.c;
        kotlin.reflect.jvm.internal.impl.name.c cVarE = eVarH.g().e();
        String strB = eVarH.f().b();
        kotlin.jvm.internal.h.f(strB, "asString(...)");
        mVar.getClass();
        p165mc.l lVarA = mVar.a(strB, cVarE);
        if (lVarA != null) {
            return lVarA.f35957a;
        }
        return null;
    }

    public static final AbstractC2037w v(AbstractC2037w abstractC2037w) {
        kotlin.jvm.internal.h.g(abstractC2037w, "<this>");
        x(abstractC2037w);
        if (abstractC2037w.getAnnotations().c(p152lc.n.f35740p) == null) {
            return null;
        }
        return ((N) abstractC2037w.p().get(g(abstractC2037w))).b();
    }

    public static final List w(AbstractC2037w abstractC2037w) {
        kotlin.jvm.internal.h.g(abstractC2037w, "<this>");
        x(abstractC2037w);
        List listP = abstractC2037w.p();
        return listP.subList(((!x(abstractC2037w) || abstractC2037w.getAnnotations().c(p152lc.n.f35740p) == null) ? 0 : 1) + g(abstractC2037w), listP.size() - 1);
    }

    public static final boolean x(AbstractC2037w abstractC2037w) {
        kotlin.jvm.internal.h.g(abstractC2037w, "<this>");
        InterfaceC1966g interfaceC1966gA = abstractC2037w.s().a();
        if (interfaceC1966gA == null) {
            return false;
        }
        p165mc.k kVarU = u(interfaceC1966gA);
        return kotlin.jvm.internal.h.b(kVarU, p165mc.g.c) || kotlin.jvm.internal.h.b(kVarU, p165mc.j.c);
    }

    public static final boolean z(K8.b bVar) {
        kotlin.jvm.internal.h.g(bVar, "<this>");
        com.ugreen.fitcloudsdk.d dVar = (com.ugreen.fitcloudsdk.d) bVar;
        return dVar.c || System.currentTimeMillis() - dVar.f28209b < 180000;
    }

    public abstract void K(String str);

    public abstract void Q(boolean z10);

    public abstract void R(boolean z10);

    public abstract TransformationMethod V(TransformationMethod transformationMethod);

    public boolean n(j0 j0Var) {
        return true;
    }

    public abstract InputFilter[] t(InputFilter[] inputFilterArr);

    public abstract boolean y();
}

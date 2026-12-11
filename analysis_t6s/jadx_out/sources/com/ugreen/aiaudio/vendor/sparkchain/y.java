package com.ugreen.aiaudio.vendor.sparkchain;

import androidx.appcompat.widget.d1;
import com.ugreen.aiaudio.contract.AiAudioSource;
import com.ugreen.aiaudio.contract.AiDiagnosticLevel;
import com.ugreen.aiaudio.contract.B0;
import com.ugreen.aiaudio.contract.C1464q;
import com.ugreen.aiaudio.contract.C1468s0;
import com.ugreen.aiaudio.contract.C1472u0;
import com.ugreen.aiaudio.contract.C1476w0;
import com.ugreen.aiaudio.contract.InterfaceC1473v;
import com.ugreen.aiaudio.contract.P;
import com.ugreen.aiaudio.contract.U;
import com.ugreen.aiaudio.contract.V;
import com.ugreen.aiaudio.contract.y0;
import io.netty.util.internal.StringUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.InterfaceC2117g0;
import kotlinx.coroutines.L;
import kotlinx.coroutines.flow.C2080h;
import kotlinx.coroutines.flow.InterfaceC2082i;
import kotlinx.coroutines.x0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class y extends AbstractC1484b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final E f27451d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final B0 f27452e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.ugreen.aiaudio.core.u f27453f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final kotlinx.coroutines.internal.e f27454g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final kotlinx.coroutines.sync.d f27455h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicReference f27456i;
    public volatile U j;
    public volatile com.ugreen.aiaudio.platform.android.A k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public volatile x0 f27457l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public volatile x0 f27458m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public volatile x0 f27459n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C4.u f27460o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final C4.u f27461p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final C4.u f27462q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final U2.a f27463r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final kotlinx.coroutines.channels.c f27464s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final x0 f27465t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final q f27466u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final ConcurrentHashMap.KeySetView f27467v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(E runtime, B0 request, com.ugreen.aiaudio.core.u uVar) {
        super(uVar);
        kotlin.jvm.internal.h.g(runtime, "runtime");
        kotlin.jvm.internal.h.g(request, "request");
        this.f27451d = runtime;
        this.f27452e = request;
        this.f27453f = uVar;
        kotlinx.coroutines.internal.e eVarC = kotlinx.coroutines.D.c(G2.a.H(L.f35054a, kotlinx.coroutines.D.e()));
        this.f27454g = eVarC;
        this.f27455h = new kotlinx.coroutines.sync.d();
        this.f27456i = new AtomicReference();
        this.f27460o = new C4.u(9);
        this.f27461p = new C4.u(9);
        this.f27462q = new C4.u(request.f26967d, request.f26968e);
        this.f27463r = new U2.a(runtime.c, new A(0, uVar.f27164a, runtime));
        this.f27464s = kotlinx.coroutines.channels.l.a(Integer.MAX_VALUE, 6, null);
        this.f27465t = kotlinx.coroutines.D.A(eVarC, null, null, new SparkChainRecordingSession$realtimeTtsJob$1(this, null), 3);
        q qVar = new q();
        qVar.f27434a = new byte[0];
        this.f27466u = qVar;
        this.f27467v = ConcurrentHashMap.newKeySet();
        h("sparkchain_recording_resource_graph");
        kotlinx.coroutines.D.A(eVarC, null, null, new SparkChainRecordingSession$1(this, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0159 A[Catch: all -> 0x0075, TryCatch #0 {all -> 0x0075, blocks: (B:19:0x004a, B:21:0x0050, B:23:0x0056, B:25:0x0068, B:27:0x006c, B:30:0x0079, B:32:0x007d, B:34:0x0095, B:35:0x009e, B:37:0x00a2, B:44:0x00c1, B:45:0x00cd, B:46:0x00d2, B:47:0x00d3, B:49:0x00df, B:50:0x00e8, B:52:0x00ec, B:65:0x0148, B:67:0x0159, B:68:0x0162, B:70:0x0166, B:72:0x016c, B:74:0x0187, B:76:0x018d, B:78:0x01a0, B:80:0x01a4, B:82:0x01b1, B:83:0x01b3, B:85:0x01b7, B:87:0x01ce, B:88:0x01d6, B:91:0x01db, B:92:0x01e0, B:93:0x01e1, B:95:0x01e7, B:73:0x0176, B:96:0x0217, B:97:0x021c, B:53:0x0100, B:54:0x0105, B:55:0x0106, B:57:0x0116, B:59:0x0130, B:61:0x0135, B:62:0x013e, B:64:0x0142, B:98:0x021d, B:99:0x0222, B:58:0x0123, B:100:0x0223, B:101:0x0228, B:102:0x0229, B:103:0x022e, B:24:0x005c, B:104:0x022f), top: B:109:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0162 A[Catch: all -> 0x0075, TryCatch #0 {all -> 0x0075, blocks: (B:19:0x004a, B:21:0x0050, B:23:0x0056, B:25:0x0068, B:27:0x006c, B:30:0x0079, B:32:0x007d, B:34:0x0095, B:35:0x009e, B:37:0x00a2, B:44:0x00c1, B:45:0x00cd, B:46:0x00d2, B:47:0x00d3, B:49:0x00df, B:50:0x00e8, B:52:0x00ec, B:65:0x0148, B:67:0x0159, B:68:0x0162, B:70:0x0166, B:72:0x016c, B:74:0x0187, B:76:0x018d, B:78:0x01a0, B:80:0x01a4, B:82:0x01b1, B:83:0x01b3, B:85:0x01b7, B:87:0x01ce, B:88:0x01d6, B:91:0x01db, B:92:0x01e0, B:93:0x01e1, B:95:0x01e7, B:73:0x0176, B:96:0x0217, B:97:0x021c, B:53:0x0100, B:54:0x0105, B:55:0x0106, B:57:0x0116, B:59:0x0130, B:61:0x0135, B:62:0x013e, B:64:0x0142, B:98:0x021d, B:99:0x0222, B:58:0x0123, B:100:0x0223, B:101:0x0228, B:102:0x0229, B:103:0x022e, B:24:0x005c, B:104:0x022f), top: B:109:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0166 A[Catch: all -> 0x0075, TryCatch #0 {all -> 0x0075, blocks: (B:19:0x004a, B:21:0x0050, B:23:0x0056, B:25:0x0068, B:27:0x006c, B:30:0x0079, B:32:0x007d, B:34:0x0095, B:35:0x009e, B:37:0x00a2, B:44:0x00c1, B:45:0x00cd, B:46:0x00d2, B:47:0x00d3, B:49:0x00df, B:50:0x00e8, B:52:0x00ec, B:65:0x0148, B:67:0x0159, B:68:0x0162, B:70:0x0166, B:72:0x016c, B:74:0x0187, B:76:0x018d, B:78:0x01a0, B:80:0x01a4, B:82:0x01b1, B:83:0x01b3, B:85:0x01b7, B:87:0x01ce, B:88:0x01d6, B:91:0x01db, B:92:0x01e0, B:93:0x01e1, B:95:0x01e7, B:73:0x0176, B:96:0x0217, B:97:0x021c, B:53:0x0100, B:54:0x0105, B:55:0x0106, B:57:0x0116, B:59:0x0130, B:61:0x0135, B:62:0x013e, B:64:0x0142, B:98:0x021d, B:99:0x0222, B:58:0x0123, B:100:0x0223, B:101:0x0228, B:102:0x0229, B:103:0x022e, B:24:0x005c, B:104:0x022f), top: B:109:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:72:0x016c A[Catch: all -> 0x0075, TryCatch #0 {all -> 0x0075, blocks: (B:19:0x004a, B:21:0x0050, B:23:0x0056, B:25:0x0068, B:27:0x006c, B:30:0x0079, B:32:0x007d, B:34:0x0095, B:35:0x009e, B:37:0x00a2, B:44:0x00c1, B:45:0x00cd, B:46:0x00d2, B:47:0x00d3, B:49:0x00df, B:50:0x00e8, B:52:0x00ec, B:65:0x0148, B:67:0x0159, B:68:0x0162, B:70:0x0166, B:72:0x016c, B:74:0x0187, B:76:0x018d, B:78:0x01a0, B:80:0x01a4, B:82:0x01b1, B:83:0x01b3, B:85:0x01b7, B:87:0x01ce, B:88:0x01d6, B:91:0x01db, B:92:0x01e0, B:93:0x01e1, B:95:0x01e7, B:73:0x0176, B:96:0x0217, B:97:0x021c, B:53:0x0100, B:54:0x0105, B:55:0x0106, B:57:0x0116, B:59:0x0130, B:61:0x0135, B:62:0x013e, B:64:0x0142, B:98:0x021d, B:99:0x0222, B:58:0x0123, B:100:0x0223, B:101:0x0228, B:102:0x0229, B:103:0x022e, B:24:0x005c, B:104:0x022f), top: B:109:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0176 A[Catch: all -> 0x0075, TryCatch #0 {all -> 0x0075, blocks: (B:19:0x004a, B:21:0x0050, B:23:0x0056, B:25:0x0068, B:27:0x006c, B:30:0x0079, B:32:0x007d, B:34:0x0095, B:35:0x009e, B:37:0x00a2, B:44:0x00c1, B:45:0x00cd, B:46:0x00d2, B:47:0x00d3, B:49:0x00df, B:50:0x00e8, B:52:0x00ec, B:65:0x0148, B:67:0x0159, B:68:0x0162, B:70:0x0166, B:72:0x016c, B:74:0x0187, B:76:0x018d, B:78:0x01a0, B:80:0x01a4, B:82:0x01b1, B:83:0x01b3, B:85:0x01b7, B:87:0x01ce, B:88:0x01d6, B:91:0x01db, B:92:0x01e0, B:93:0x01e1, B:95:0x01e7, B:73:0x0176, B:96:0x0217, B:97:0x021c, B:53:0x0100, B:54:0x0105, B:55:0x0106, B:57:0x0116, B:59:0x0130, B:61:0x0135, B:62:0x013e, B:64:0x0142, B:98:0x021d, B:99:0x0222, B:58:0x0123, B:100:0x0223, B:101:0x0228, B:102:0x0229, B:103:0x022e, B:24:0x005c, B:104:0x022f), top: B:109:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:76:0x018d A[Catch: all -> 0x0075, TryCatch #0 {all -> 0x0075, blocks: (B:19:0x004a, B:21:0x0050, B:23:0x0056, B:25:0x0068, B:27:0x006c, B:30:0x0079, B:32:0x007d, B:34:0x0095, B:35:0x009e, B:37:0x00a2, B:44:0x00c1, B:45:0x00cd, B:46:0x00d2, B:47:0x00d3, B:49:0x00df, B:50:0x00e8, B:52:0x00ec, B:65:0x0148, B:67:0x0159, B:68:0x0162, B:70:0x0166, B:72:0x016c, B:74:0x0187, B:76:0x018d, B:78:0x01a0, B:80:0x01a4, B:82:0x01b1, B:83:0x01b3, B:85:0x01b7, B:87:0x01ce, B:88:0x01d6, B:91:0x01db, B:92:0x01e0, B:93:0x01e1, B:95:0x01e7, B:73:0x0176, B:96:0x0217, B:97:0x021c, B:53:0x0100, B:54:0x0105, B:55:0x0106, B:57:0x0116, B:59:0x0130, B:61:0x0135, B:62:0x013e, B:64:0x0142, B:98:0x021d, B:99:0x0222, B:58:0x0123, B:100:0x0223, B:101:0x0228, B:102:0x0229, B:103:0x022e, B:24:0x005c, B:104:0x022f), top: B:109:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:78:0x01a0 A[Catch: all -> 0x0075, TryCatch #0 {all -> 0x0075, blocks: (B:19:0x004a, B:21:0x0050, B:23:0x0056, B:25:0x0068, B:27:0x006c, B:30:0x0079, B:32:0x007d, B:34:0x0095, B:35:0x009e, B:37:0x00a2, B:44:0x00c1, B:45:0x00cd, B:46:0x00d2, B:47:0x00d3, B:49:0x00df, B:50:0x00e8, B:52:0x00ec, B:65:0x0148, B:67:0x0159, B:68:0x0162, B:70:0x0166, B:72:0x016c, B:74:0x0187, B:76:0x018d, B:78:0x01a0, B:80:0x01a4, B:82:0x01b1, B:83:0x01b3, B:85:0x01b7, B:87:0x01ce, B:88:0x01d6, B:91:0x01db, B:92:0x01e0, B:93:0x01e1, B:95:0x01e7, B:73:0x0176, B:96:0x0217, B:97:0x021c, B:53:0x0100, B:54:0x0105, B:55:0x0106, B:57:0x0116, B:59:0x0130, B:61:0x0135, B:62:0x013e, B:64:0x0142, B:98:0x021d, B:99:0x0222, B:58:0x0123, B:100:0x0223, B:101:0x0228, B:102:0x0229, B:103:0x022e, B:24:0x005c, B:104:0x022f), top: B:109:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x01a4 A[Catch: all -> 0x0075, TryCatch #0 {all -> 0x0075, blocks: (B:19:0x004a, B:21:0x0050, B:23:0x0056, B:25:0x0068, B:27:0x006c, B:30:0x0079, B:32:0x007d, B:34:0x0095, B:35:0x009e, B:37:0x00a2, B:44:0x00c1, B:45:0x00cd, B:46:0x00d2, B:47:0x00d3, B:49:0x00df, B:50:0x00e8, B:52:0x00ec, B:65:0x0148, B:67:0x0159, B:68:0x0162, B:70:0x0166, B:72:0x016c, B:74:0x0187, B:76:0x018d, B:78:0x01a0, B:80:0x01a4, B:82:0x01b1, B:83:0x01b3, B:85:0x01b7, B:87:0x01ce, B:88:0x01d6, B:91:0x01db, B:92:0x01e0, B:93:0x01e1, B:95:0x01e7, B:73:0x0176, B:96:0x0217, B:97:0x021c, B:53:0x0100, B:54:0x0105, B:55:0x0106, B:57:0x0116, B:59:0x0130, B:61:0x0135, B:62:0x013e, B:64:0x0142, B:98:0x021d, B:99:0x0222, B:58:0x0123, B:100:0x0223, B:101:0x0228, B:102:0x0229, B:103:0x022e, B:24:0x005c, B:104:0x022f), top: B:109:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:81:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:85:0x01b7 A[Catch: all -> 0x0075, TryCatch #0 {all -> 0x0075, blocks: (B:19:0x004a, B:21:0x0050, B:23:0x0056, B:25:0x0068, B:27:0x006c, B:30:0x0079, B:32:0x007d, B:34:0x0095, B:35:0x009e, B:37:0x00a2, B:44:0x00c1, B:45:0x00cd, B:46:0x00d2, B:47:0x00d3, B:49:0x00df, B:50:0x00e8, B:52:0x00ec, B:65:0x0148, B:67:0x0159, B:68:0x0162, B:70:0x0166, B:72:0x016c, B:74:0x0187, B:76:0x018d, B:78:0x01a0, B:80:0x01a4, B:82:0x01b1, B:83:0x01b3, B:85:0x01b7, B:87:0x01ce, B:88:0x01d6, B:91:0x01db, B:92:0x01e0, B:93:0x01e1, B:95:0x01e7, B:73:0x0176, B:96:0x0217, B:97:0x021c, B:53:0x0100, B:54:0x0105, B:55:0x0106, B:57:0x0116, B:59:0x0130, B:61:0x0135, B:62:0x013e, B:64:0x0142, B:98:0x021d, B:99:0x0222, B:58:0x0123, B:100:0x0223, B:101:0x0228, B:102:0x0229, B:103:0x022e, B:24:0x005c, B:104:0x022f), top: B:109:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:87:0x01ce A[Catch: all -> 0x0075, TryCatch #0 {all -> 0x0075, blocks: (B:19:0x004a, B:21:0x0050, B:23:0x0056, B:25:0x0068, B:27:0x006c, B:30:0x0079, B:32:0x007d, B:34:0x0095, B:35:0x009e, B:37:0x00a2, B:44:0x00c1, B:45:0x00cd, B:46:0x00d2, B:47:0x00d3, B:49:0x00df, B:50:0x00e8, B:52:0x00ec, B:65:0x0148, B:67:0x0159, B:68:0x0162, B:70:0x0166, B:72:0x016c, B:74:0x0187, B:76:0x018d, B:78:0x01a0, B:80:0x01a4, B:82:0x01b1, B:83:0x01b3, B:85:0x01b7, B:87:0x01ce, B:88:0x01d6, B:91:0x01db, B:92:0x01e0, B:93:0x01e1, B:95:0x01e7, B:73:0x0176, B:96:0x0217, B:97:0x021c, B:53:0x0100, B:54:0x0105, B:55:0x0106, B:57:0x0116, B:59:0x0130, B:61:0x0135, B:62:0x013e, B:64:0x0142, B:98:0x021d, B:99:0x0222, B:58:0x0123, B:100:0x0223, B:101:0x0228, B:102:0x0229, B:103:0x022e, B:24:0x005c, B:104:0x022f), top: B:109:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:88:0x01d6 A[Catch: all -> 0x0075, TryCatch #0 {all -> 0x0075, blocks: (B:19:0x004a, B:21:0x0050, B:23:0x0056, B:25:0x0068, B:27:0x006c, B:30:0x0079, B:32:0x007d, B:34:0x0095, B:35:0x009e, B:37:0x00a2, B:44:0x00c1, B:45:0x00cd, B:46:0x00d2, B:47:0x00d3, B:49:0x00df, B:50:0x00e8, B:52:0x00ec, B:65:0x0148, B:67:0x0159, B:68:0x0162, B:70:0x0166, B:72:0x016c, B:74:0x0187, B:76:0x018d, B:78:0x01a0, B:80:0x01a4, B:82:0x01b1, B:83:0x01b3, B:85:0x01b7, B:87:0x01ce, B:88:0x01d6, B:91:0x01db, B:92:0x01e0, B:93:0x01e1, B:95:0x01e7, B:73:0x0176, B:96:0x0217, B:97:0x021c, B:53:0x0100, B:54:0x0105, B:55:0x0106, B:57:0x0116, B:59:0x0130, B:61:0x0135, B:62:0x013e, B:64:0x0142, B:98:0x021d, B:99:0x0222, B:58:0x0123, B:100:0x0223, B:101:0x0228, B:102:0x0229, B:103:0x022e, B:24:0x005c, B:104:0x022f), top: B:109:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:90:0x01da  */
    /* JADX WARN: Code duplicated, block: B:91:0x01db A[Catch: all -> 0x0075, TryCatch #0 {all -> 0x0075, blocks: (B:19:0x004a, B:21:0x0050, B:23:0x0056, B:25:0x0068, B:27:0x006c, B:30:0x0079, B:32:0x007d, B:34:0x0095, B:35:0x009e, B:37:0x00a2, B:44:0x00c1, B:45:0x00cd, B:46:0x00d2, B:47:0x00d3, B:49:0x00df, B:50:0x00e8, B:52:0x00ec, B:65:0x0148, B:67:0x0159, B:68:0x0162, B:70:0x0166, B:72:0x016c, B:74:0x0187, B:76:0x018d, B:78:0x01a0, B:80:0x01a4, B:82:0x01b1, B:83:0x01b3, B:85:0x01b7, B:87:0x01ce, B:88:0x01d6, B:91:0x01db, B:92:0x01e0, B:93:0x01e1, B:95:0x01e7, B:73:0x0176, B:96:0x0217, B:97:0x021c, B:53:0x0100, B:54:0x0105, B:55:0x0106, B:57:0x0116, B:59:0x0130, B:61:0x0135, B:62:0x013e, B:64:0x0142, B:98:0x021d, B:99:0x0222, B:58:0x0123, B:100:0x0223, B:101:0x0228, B:102:0x0229, B:103:0x022e, B:24:0x005c, B:104:0x022f), top: B:109:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:93:0x01e1 A[Catch: all -> 0x0075, TryCatch #0 {all -> 0x0075, blocks: (B:19:0x004a, B:21:0x0050, B:23:0x0056, B:25:0x0068, B:27:0x006c, B:30:0x0079, B:32:0x007d, B:34:0x0095, B:35:0x009e, B:37:0x00a2, B:44:0x00c1, B:45:0x00cd, B:46:0x00d2, B:47:0x00d3, B:49:0x00df, B:50:0x00e8, B:52:0x00ec, B:65:0x0148, B:67:0x0159, B:68:0x0162, B:70:0x0166, B:72:0x016c, B:74:0x0187, B:76:0x018d, B:78:0x01a0, B:80:0x01a4, B:82:0x01b1, B:83:0x01b3, B:85:0x01b7, B:87:0x01ce, B:88:0x01d6, B:91:0x01db, B:92:0x01e0, B:93:0x01e1, B:95:0x01e7, B:73:0x0176, B:96:0x0217, B:97:0x021c, B:53:0x0100, B:54:0x0105, B:55:0x0106, B:57:0x0116, B:59:0x0130, B:61:0x0135, B:62:0x013e, B:64:0x0142, B:98:0x021d, B:99:0x0222, B:58:0x0123, B:100:0x0223, B:101:0x0228, B:102:0x0229, B:103:0x022e, B:24:0x005c, B:104:0x022f), top: B:109:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:95:0x01e7 A[Catch: all -> 0x0075, TryCatch #0 {all -> 0x0075, blocks: (B:19:0x004a, B:21:0x0050, B:23:0x0056, B:25:0x0068, B:27:0x006c, B:30:0x0079, B:32:0x007d, B:34:0x0095, B:35:0x009e, B:37:0x00a2, B:44:0x00c1, B:45:0x00cd, B:46:0x00d2, B:47:0x00d3, B:49:0x00df, B:50:0x00e8, B:52:0x00ec, B:65:0x0148, B:67:0x0159, B:68:0x0162, B:70:0x0166, B:72:0x016c, B:74:0x0187, B:76:0x018d, B:78:0x01a0, B:80:0x01a4, B:82:0x01b1, B:83:0x01b3, B:85:0x01b7, B:87:0x01ce, B:88:0x01d6, B:91:0x01db, B:92:0x01e0, B:93:0x01e1, B:95:0x01e7, B:73:0x0176, B:96:0x0217, B:97:0x021c, B:53:0x0100, B:54:0x0105, B:55:0x0106, B:57:0x0116, B:59:0x0130, B:61:0x0135, B:62:0x013e, B:64:0x0142, B:98:0x021d, B:99:0x0222, B:58:0x0123, B:100:0x0223, B:101:0x0228, B:102:0x0229, B:103:0x022e, B:24:0x005c, B:104:0x022f), top: B:109:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0217 A[Catch: all -> 0x0075, TryCatch #0 {all -> 0x0075, blocks: (B:19:0x004a, B:21:0x0050, B:23:0x0056, B:25:0x0068, B:27:0x006c, B:30:0x0079, B:32:0x007d, B:34:0x0095, B:35:0x009e, B:37:0x00a2, B:44:0x00c1, B:45:0x00cd, B:46:0x00d2, B:47:0x00d3, B:49:0x00df, B:50:0x00e8, B:52:0x00ec, B:65:0x0148, B:67:0x0159, B:68:0x0162, B:70:0x0166, B:72:0x016c, B:74:0x0187, B:76:0x018d, B:78:0x01a0, B:80:0x01a4, B:82:0x01b1, B:83:0x01b3, B:85:0x01b7, B:87:0x01ce, B:88:0x01d6, B:91:0x01db, B:92:0x01e0, B:93:0x01e1, B:95:0x01e7, B:73:0x0176, B:96:0x0217, B:97:0x021c, B:53:0x0100, B:54:0x0105, B:55:0x0106, B:57:0x0116, B:59:0x0130, B:61:0x0135, B:62:0x013e, B:64:0x0142, B:98:0x021d, B:99:0x0222, B:58:0x0123, B:100:0x0223, B:101:0x0228, B:102:0x0229, B:103:0x022e, B:24:0x005c, B:104:0x022f), top: B:109:0x004a }] */
    /* JADX WARN: Instruction removed from duplicated block: B:95:0x01e7, please report this as an issue */
    public static final Object j(y yVar, ContinuationImpl continuationImpl) {
        SparkChainRecordingSession$startRecording$1 sparkChainRecordingSession$startRecording$1;
        kotlinx.coroutines.sync.a aVar;
        com.ugreen.aiaudio.contract.G f10;
        InterfaceC2082i interfaceC2082i;
        com.ugreen.aiaudio.contract.G gF;
        U u3;
        com.ugreen.aiaudio.contract.G gB;
        U u5;
        x0 x0VarA;
        yVar.getClass();
        if (continuationImpl instanceof SparkChainRecordingSession$startRecording$1) {
            sparkChainRecordingSession$startRecording$1 = (SparkChainRecordingSession$startRecording$1) continuationImpl;
            int i3 = sparkChainRecordingSession$startRecording$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                sparkChainRecordingSession$startRecording$1.label = i3 - Integer.MIN_VALUE;
            } else {
                sparkChainRecordingSession$startRecording$1 = new SparkChainRecordingSession$startRecording$1(yVar, continuationImpl);
            }
        } else {
            sparkChainRecordingSession$startRecording$1 = new SparkChainRecordingSession$startRecording$1(yVar, continuationImpl);
        }
        Object obj = sparkChainRecordingSession$startRecording$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = sparkChainRecordingSession$startRecording$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            kotlinx.coroutines.sync.d dVar = yVar.f27455h;
            sparkChainRecordingSession$startRecording$1.L$0 = dVar;
            sparkChainRecordingSession$startRecording$1.label = 1;
            if (dVar.c(sparkChainRecordingSession$startRecording$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
            aVar = dVar;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = (kotlinx.coroutines.sync.a) sparkChainRecordingSession$startRecording$1.L$0;
            kotlin.f.b(obj);
        }
        try {
            if (yVar.d()) {
                P p3 = yVar.f27451d.f27386p;
                com.ugreen.aiaudio.contract.G f11 = p3 != null ? new com.ugreen.aiaudio.contract.F(p3) : new com.ugreen.aiaudio.contract.E(new com.ugreen.aiaudio.contract.r("SparkChain user is not authenticated"));
                if (f11 instanceof com.ugreen.aiaudio.contract.E) {
                    yVar.m(((com.ugreen.aiaudio.contract.E) f11).f26980a);
                } else {
                    if (!(f11 instanceof com.ugreen.aiaudio.contract.F)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    P p10 = (P) ((com.ugreen.aiaudio.contract.F) f11).f26982a;
                    E e10 = yVar.f27451d;
                    String str = yVar.f27453f.f27164a;
                    int i11 = yVar.f27452e.f26965a;
                    com.ugreen.aiaudio.contract.G gH = e10.h(str, p10);
                    if (gH instanceof com.ugreen.aiaudio.contract.E) {
                        yVar.m(((com.ugreen.aiaudio.contract.E) gH).f26980a);
                    } else {
                        if (!(gH instanceof com.ugreen.aiaudio.contract.F)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        yVar.k = (com.ugreen.aiaudio.platform.android.A) ((com.ugreen.aiaudio.contract.F) gH).f26982a;
                        int i12 = w.f27448a[yVar.f27452e.f26966b.ordinal()];
                        if (i12 == 1) {
                            E e11 = yVar.f27451d;
                            B0 request = yVar.f27452e;
                            e11.getClass();
                            kotlin.jvm.internal.h.g(request, "request");
                            if (request.c == null) {
                                f10 = new com.ugreen.aiaudio.contract.E(new C1464q("deviceId is required for SparkChain external PCM"));
                            } else {
                                e11.f27376d.getClass();
                                f10 = new com.ugreen.aiaudio.contract.F(C2080h.f35222a);
                            }
                            if (f10 instanceof com.ugreen.aiaudio.contract.E) {
                                yVar.m(((com.ugreen.aiaudio.contract.E) f10).f26980a);
                            } else {
                                if (!(f10 instanceof com.ugreen.aiaudio.contract.F)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                interfaceC2082i = (InterfaceC2082i) ((com.ugreen.aiaudio.contract.F) f10).f26982a;
                                gF = yVar.f27451d.f(yVar.f27452e, new q(yVar));
                                if (gF instanceof com.ugreen.aiaudio.contract.E) {
                                    yVar.m(((com.ugreen.aiaudio.contract.E) gF).f26980a);
                                } else {
                                    if (gF instanceof com.ugreen.aiaudio.contract.F) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    if (yVar.d()) {
                                        yVar.f27456i.set(((com.ugreen.aiaudio.contract.F) gF).f26982a);
                                    } else {
                                        C1487e c1487e = (C1487e) ((com.ugreen.aiaudio.contract.F) gF).f26982a;
                                        c1487e.c.set(false);
                                        c1487e.f27411b.set(false);
                                    }
                                    if (yVar.d()) {
                                        yVar.f27457l = kotlinx.coroutines.D.A(yVar.f27454g, null, null, new SparkChainRecordingSession$startRecording$2$1(yVar, interfaceC2082i, null), 3);
                                        if (yVar.f27452e.f26965a == 1) {
                                            u5 = yVar.j;
                                            if (u5 != null) {
                                                x0VarA = kotlinx.coroutines.D.A(yVar.f27454g, null, null, new SparkChainRecordingSession$startRecording$2$2$1(u5, yVar, null), 3);
                                            } else {
                                                x0VarA = null;
                                            }
                                            yVar.f27458m = x0VarA;
                                        }
                                        u3 = yVar.j;
                                        if (u3 != null) {
                                            yVar.f27459n = kotlinx.coroutines.D.A(yVar.f27454g, null, null, new SparkChainRecordingSession$startRecording$2$3$1(u3, yVar, null), 3);
                                            gB = ((com.ugreen.aiaudio.platform.android.d) u3).b();
                                            if (gB instanceof com.ugreen.aiaudio.contract.E) {
                                                yVar.m(((com.ugreen.aiaudio.contract.E) gB).f26980a);
                                            } else {
                                                if (gB instanceof com.ugreen.aiaudio.contract.F) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                if (yVar.d()) {
                                                    E e12 = yVar.f27451d;
                                                    AiDiagnosticLevel aiDiagnosticLevel = AiDiagnosticLevel.INFO;
                                                    B0 b10 = yVar.f27452e;
                                                    e12.e(aiDiagnosticLevel, "recording_started,source=" + b10.f26966b + ",recordingType=" + b10.f26965a, "recording", yVar.f27453f.f27164a, null);
                                                    yVar.f27453f.i(C1476w0.f27104a);
                                                }
                                            }
                                        } else if (yVar.d()) {
                                            E e13 = yVar.f27451d;
                                            AiDiagnosticLevel aiDiagnosticLevel2 = AiDiagnosticLevel.INFO;
                                            B0 b11 = yVar.f27452e;
                                            e13.e(aiDiagnosticLevel2, "recording_started,source=" + b11.f26966b + ",recordingType=" + b11.f26965a, "recording", yVar.f27453f.f27164a, null);
                                            yVar.f27453f.i(C1476w0.f27104a);
                                        }
                                    }
                                }
                            }
                        } else if (i12 == 2 || i12 == 3) {
                            com.ugreen.aiaudio.contract.G g3 = yVar.f27451d.g(yVar.f27452e);
                            if (g3 instanceof com.ugreen.aiaudio.contract.E) {
                                yVar.m(((com.ugreen.aiaudio.contract.E) g3).f26980a);
                            } else {
                                if (!(g3 instanceof com.ugreen.aiaudio.contract.F)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                yVar.j = (U) ((com.ugreen.aiaudio.contract.F) g3).f26982a;
                                interfaceC2082i = ((com.ugreen.aiaudio.platform.android.d) ((U) ((com.ugreen.aiaudio.contract.F) g3).f26982a)).f27218g;
                                gF = yVar.f27451d.f(yVar.f27452e, new q(yVar));
                                if (gF instanceof com.ugreen.aiaudio.contract.E) {
                                    yVar.m(((com.ugreen.aiaudio.contract.E) gF).f26980a);
                                } else {
                                    if (gF instanceof com.ugreen.aiaudio.contract.F) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    if (yVar.d()) {
                                        yVar.f27456i.set(((com.ugreen.aiaudio.contract.F) gF).f26982a);
                                    } else {
                                        C1487e c1487e2 = (C1487e) ((com.ugreen.aiaudio.contract.F) gF).f26982a;
                                        c1487e2.c.set(false);
                                        c1487e2.f27411b.set(false);
                                    }
                                    if (yVar.d()) {
                                        yVar.f27457l = kotlinx.coroutines.D.A(yVar.f27454g, null, null, new SparkChainRecordingSession$startRecording$2$1(yVar, interfaceC2082i, null), 3);
                                        if (yVar.f27452e.f26965a == 1) {
                                            u5 = yVar.j;
                                            if (u5 != null) {
                                                x0VarA = kotlinx.coroutines.D.A(yVar.f27454g, null, null, new SparkChainRecordingSession$startRecording$2$2$1(u5, yVar, null), 3);
                                            } else {
                                                x0VarA = null;
                                            }
                                            yVar.f27458m = x0VarA;
                                        }
                                        u3 = yVar.j;
                                        if (u3 != null) {
                                            yVar.f27459n = kotlinx.coroutines.D.A(yVar.f27454g, null, null, new SparkChainRecordingSession$startRecording$2$3$1(u3, yVar, null), 3);
                                            gB = ((com.ugreen.aiaudio.platform.android.d) u3).b();
                                            if (gB instanceof com.ugreen.aiaudio.contract.E) {
                                                yVar.m(((com.ugreen.aiaudio.contract.E) gB).f26980a);
                                            } else {
                                                if (gB instanceof com.ugreen.aiaudio.contract.F) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                if (yVar.d()) {
                                                    E e14 = yVar.f27451d;
                                                    AiDiagnosticLevel aiDiagnosticLevel3 = AiDiagnosticLevel.INFO;
                                                    B0 b12 = yVar.f27452e;
                                                    e14.e(aiDiagnosticLevel3, "recording_started,source=" + b12.f26966b + ",recordingType=" + b12.f26965a, "recording", yVar.f27453f.f27164a, null);
                                                    yVar.f27453f.i(C1476w0.f27104a);
                                                }
                                            }
                                        } else if (yVar.d()) {
                                            E e15 = yVar.f27451d;
                                            AiDiagnosticLevel aiDiagnosticLevel4 = AiDiagnosticLevel.INFO;
                                            B0 b13 = yVar.f27452e;
                                            e15.e(aiDiagnosticLevel4, "recording_started,source=" + b13.f26966b + ",recordingType=" + b13.f26965a, "recording", yVar.f27453f.f27164a, null);
                                            yVar.f27453f.i(C1476w0.f27104a);
                                        }
                                    }
                                }
                            }
                        } else {
                            if (i12 != 4) {
                                throw new NoWhenBranchMatchedException();
                            }
                            yVar.m(new C1464q("SparkChain does not support DEVICE_TRANSPORT audio source"));
                        }
                    }
                }
            }
            kotlin.m mVar = kotlin.m.f33901a;
            ((kotlinx.coroutines.sync.d) aVar).e(null);
            return mVar;
        } catch (Throwable th) {
            ((kotlinx.coroutines.sync.d) aVar).e(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01c8 A[Catch: all -> 0x004b, TryCatch #1 {all -> 0x004b, blocks: (B:16:0x0046, B:70:0x0143, B:71:0x0152, B:73:0x0158, B:74:0x0162, B:76:0x0166, B:77:0x016b, B:79:0x016f, B:80:0x0174, B:83:0x0185, B:88:0x01a7, B:95:0x01b7, B:100:0x01c8, B:103:0x01d5, B:104:0x01d8, B:106:0x01e0, B:108:0x01ed, B:110:0x01f1, B:112:0x01fe, B:114:0x0202, B:116:0x0210, B:118:0x0214, B:120:0x0236, B:98:0x01c0, B:84:0x0195, B:86:0x019d, B:87:0x01a2, B:23:0x0062, B:66:0x0126, B:26:0x0073, B:59:0x0111, B:61:0x0115, B:29:0x0084, B:52:0x00fc, B:54:0x0100), top: B:127:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:102:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:103:0x01d5 A[Catch: all -> 0x004b, TryCatch #1 {all -> 0x004b, blocks: (B:16:0x0046, B:70:0x0143, B:71:0x0152, B:73:0x0158, B:74:0x0162, B:76:0x0166, B:77:0x016b, B:79:0x016f, B:80:0x0174, B:83:0x0185, B:88:0x01a7, B:95:0x01b7, B:100:0x01c8, B:103:0x01d5, B:104:0x01d8, B:106:0x01e0, B:108:0x01ed, B:110:0x01f1, B:112:0x01fe, B:114:0x0202, B:116:0x0210, B:118:0x0214, B:120:0x0236, B:98:0x01c0, B:84:0x0195, B:86:0x019d, B:87:0x01a2, B:23:0x0062, B:66:0x0126, B:26:0x0073, B:59:0x0111, B:61:0x0115, B:29:0x0084, B:52:0x00fc, B:54:0x0100), top: B:127:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:106:0x01e0 A[Catch: all -> 0x004b, TryCatch #1 {all -> 0x004b, blocks: (B:16:0x0046, B:70:0x0143, B:71:0x0152, B:73:0x0158, B:74:0x0162, B:76:0x0166, B:77:0x016b, B:79:0x016f, B:80:0x0174, B:83:0x0185, B:88:0x01a7, B:95:0x01b7, B:100:0x01c8, B:103:0x01d5, B:104:0x01d8, B:106:0x01e0, B:108:0x01ed, B:110:0x01f1, B:112:0x01fe, B:114:0x0202, B:116:0x0210, B:118:0x0214, B:120:0x0236, B:98:0x01c0, B:84:0x0195, B:86:0x019d, B:87:0x01a2, B:23:0x0062, B:66:0x0126, B:26:0x0073, B:59:0x0111, B:61:0x0115, B:29:0x0084, B:52:0x00fc, B:54:0x0100), top: B:127:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:107:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:108:0x01ed A[Catch: all -> 0x004b, TryCatch #1 {all -> 0x004b, blocks: (B:16:0x0046, B:70:0x0143, B:71:0x0152, B:73:0x0158, B:74:0x0162, B:76:0x0166, B:77:0x016b, B:79:0x016f, B:80:0x0174, B:83:0x0185, B:88:0x01a7, B:95:0x01b7, B:100:0x01c8, B:103:0x01d5, B:104:0x01d8, B:106:0x01e0, B:108:0x01ed, B:110:0x01f1, B:112:0x01fe, B:114:0x0202, B:116:0x0210, B:118:0x0214, B:120:0x0236, B:98:0x01c0, B:84:0x0195, B:86:0x019d, B:87:0x01a2, B:23:0x0062, B:66:0x0126, B:26:0x0073, B:59:0x0111, B:61:0x0115, B:29:0x0084, B:52:0x00fc, B:54:0x0100), top: B:127:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:111:0x01fc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x01fe A[Catch: all -> 0x004b, TryCatch #1 {all -> 0x004b, blocks: (B:16:0x0046, B:70:0x0143, B:71:0x0152, B:73:0x0158, B:74:0x0162, B:76:0x0166, B:77:0x016b, B:79:0x016f, B:80:0x0174, B:83:0x0185, B:88:0x01a7, B:95:0x01b7, B:100:0x01c8, B:103:0x01d5, B:104:0x01d8, B:106:0x01e0, B:108:0x01ed, B:110:0x01f1, B:112:0x01fe, B:114:0x0202, B:116:0x0210, B:118:0x0214, B:120:0x0236, B:98:0x01c0, B:84:0x0195, B:86:0x019d, B:87:0x01a2, B:23:0x0062, B:66:0x0126, B:26:0x0073, B:59:0x0111, B:61:0x0115, B:29:0x0084, B:52:0x00fc, B:54:0x0100), top: B:127:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:115:0x020e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x0210 A[Catch: all -> 0x004b, TryCatch #1 {all -> 0x004b, blocks: (B:16:0x0046, B:70:0x0143, B:71:0x0152, B:73:0x0158, B:74:0x0162, B:76:0x0166, B:77:0x016b, B:79:0x016f, B:80:0x0174, B:83:0x0185, B:88:0x01a7, B:95:0x01b7, B:100:0x01c8, B:103:0x01d5, B:104:0x01d8, B:106:0x01e0, B:108:0x01ed, B:110:0x01f1, B:112:0x01fe, B:114:0x0202, B:116:0x0210, B:118:0x0214, B:120:0x0236, B:98:0x01c0, B:84:0x0195, B:86:0x019d, B:87:0x01a2, B:23:0x0062, B:66:0x0126, B:26:0x0073, B:59:0x0111, B:61:0x0115, B:29:0x0084, B:52:0x00fc, B:54:0x0100), top: B:127:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:119:0x0234 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:120:0x0236 A[Catch: all -> 0x004b, TRY_LEAVE, TryCatch #1 {all -> 0x004b, blocks: (B:16:0x0046, B:70:0x0143, B:71:0x0152, B:73:0x0158, B:74:0x0162, B:76:0x0166, B:77:0x016b, B:79:0x016f, B:80:0x0174, B:83:0x0185, B:88:0x01a7, B:95:0x01b7, B:100:0x01c8, B:103:0x01d5, B:104:0x01d8, B:106:0x01e0, B:108:0x01ed, B:110:0x01f1, B:112:0x01fe, B:114:0x0202, B:116:0x0210, B:118:0x0214, B:120:0x0236, B:98:0x01c0, B:84:0x0195, B:86:0x019d, B:87:0x01a2, B:23:0x0062, B:66:0x0126, B:26:0x0073, B:59:0x0111, B:61:0x0115, B:29:0x0084, B:52:0x00fc, B:54:0x0100), top: B:127:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0100 A[Catch: all -> 0x004b, TryCatch #1 {all -> 0x004b, blocks: (B:16:0x0046, B:70:0x0143, B:71:0x0152, B:73:0x0158, B:74:0x0162, B:76:0x0166, B:77:0x016b, B:79:0x016f, B:80:0x0174, B:83:0x0185, B:88:0x01a7, B:95:0x01b7, B:100:0x01c8, B:103:0x01d5, B:104:0x01d8, B:106:0x01e0, B:108:0x01ed, B:110:0x01f1, B:112:0x01fe, B:114:0x0202, B:116:0x0210, B:118:0x0214, B:120:0x0236, B:98:0x01c0, B:84:0x0195, B:86:0x019d, B:87:0x01a2, B:23:0x0062, B:66:0x0126, B:26:0x0073, B:59:0x0111, B:61:0x0115, B:29:0x0084, B:52:0x00fc, B:54:0x0100), top: B:127:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:56:0x010e  */
    /* JADX WARN: Code duplicated, block: B:57:0x010f  */
    /* JADX WARN: Code duplicated, block: B:59:0x0111 A[Catch: all -> 0x004b, PHI: r4 r7 r15
  0x0111: PHI (r4v10 java.lang.Object) = (r4v8 java.lang.Object), (r4v11 java.lang.Object) binds: [B:53:0x00fe, B:58:0x0110] A[DONT_GENERATE, DONT_INLINE]
  0x0111: PHI (r7v8 com.ugreen.aiaudio.contract.v) = (r7v6 com.ugreen.aiaudio.contract.v), (r7v9 com.ugreen.aiaudio.contract.v) binds: [B:53:0x00fe, B:58:0x0110] A[DONT_GENERATE, DONT_INLINE]
  0x0111: PHI (r15v5 com.ugreen.aiaudio.vendor.sparkchain.SparkChainTerminalOwner) = 
  (r15v3 com.ugreen.aiaudio.vendor.sparkchain.SparkChainTerminalOwner)
  (r15v6 com.ugreen.aiaudio.vendor.sparkchain.SparkChainTerminalOwner)
 binds: [B:53:0x00fe, B:58:0x0110] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x004b, blocks: (B:16:0x0046, B:70:0x0143, B:71:0x0152, B:73:0x0158, B:74:0x0162, B:76:0x0166, B:77:0x016b, B:79:0x016f, B:80:0x0174, B:83:0x0185, B:88:0x01a7, B:95:0x01b7, B:100:0x01c8, B:103:0x01d5, B:104:0x01d8, B:106:0x01e0, B:108:0x01ed, B:110:0x01f1, B:112:0x01fe, B:114:0x0202, B:116:0x0210, B:118:0x0214, B:120:0x0236, B:98:0x01c0, B:84:0x0195, B:86:0x019d, B:87:0x01a2, B:23:0x0062, B:66:0x0126, B:26:0x0073, B:59:0x0111, B:61:0x0115, B:29:0x0084, B:52:0x00fc, B:54:0x0100), top: B:127:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0115 A[Catch: all -> 0x004b, TryCatch #1 {all -> 0x004b, blocks: (B:16:0x0046, B:70:0x0143, B:71:0x0152, B:73:0x0158, B:74:0x0162, B:76:0x0166, B:77:0x016b, B:79:0x016f, B:80:0x0174, B:83:0x0185, B:88:0x01a7, B:95:0x01b7, B:100:0x01c8, B:103:0x01d5, B:104:0x01d8, B:106:0x01e0, B:108:0x01ed, B:110:0x01f1, B:112:0x01fe, B:114:0x0202, B:116:0x0210, B:118:0x0214, B:120:0x0236, B:98:0x01c0, B:84:0x0195, B:86:0x019d, B:87:0x01a2, B:23:0x0062, B:66:0x0126, B:26:0x0073, B:59:0x0111, B:61:0x0115, B:29:0x0084, B:52:0x00fc, B:54:0x0100), top: B:127:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0123  */
    /* JADX WARN: Code duplicated, block: B:64:0x0124  */
    /* JADX WARN: Code duplicated, block: B:66:0x0126 A[Catch: all -> 0x004b, PHI: r4 r7 r15
  0x0126: PHI (r4v12 java.lang.Object) = (r4v10 java.lang.Object), (r4v13 java.lang.Object) binds: [B:60:0x0113, B:65:0x0125] A[DONT_GENERATE, DONT_INLINE]
  0x0126: PHI (r7v10 com.ugreen.aiaudio.contract.v) = (r7v8 com.ugreen.aiaudio.contract.v), (r7v11 com.ugreen.aiaudio.contract.v) binds: [B:60:0x0113, B:65:0x0125] A[DONT_GENERATE, DONT_INLINE]
  0x0126: PHI (r15v7 com.ugreen.aiaudio.vendor.sparkchain.SparkChainTerminalOwner) = 
  (r15v5 com.ugreen.aiaudio.vendor.sparkchain.SparkChainTerminalOwner)
  (r15v8 com.ugreen.aiaudio.vendor.sparkchain.SparkChainTerminalOwner)
 binds: [B:60:0x0113, B:65:0x0125] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x004b, blocks: (B:16:0x0046, B:70:0x0143, B:71:0x0152, B:73:0x0158, B:74:0x0162, B:76:0x0166, B:77:0x016b, B:79:0x016f, B:80:0x0174, B:83:0x0185, B:88:0x01a7, B:95:0x01b7, B:100:0x01c8, B:103:0x01d5, B:104:0x01d8, B:106:0x01e0, B:108:0x01ed, B:110:0x01f1, B:112:0x01fe, B:114:0x0202, B:116:0x0210, B:118:0x0214, B:120:0x0236, B:98:0x01c0, B:84:0x0195, B:86:0x019d, B:87:0x01a2, B:23:0x0062, B:66:0x0126, B:26:0x0073, B:59:0x0111, B:61:0x0115, B:29:0x0084, B:52:0x00fc, B:54:0x0100), top: B:127:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0141  */
    /* JADX WARN: Code duplicated, block: B:73:0x0158 A[Catch: all -> 0x004b, LOOP:0: B:71:0x0152->B:73:0x0158, LOOP_END, TryCatch #1 {all -> 0x004b, blocks: (B:16:0x0046, B:70:0x0143, B:71:0x0152, B:73:0x0158, B:74:0x0162, B:76:0x0166, B:77:0x016b, B:79:0x016f, B:80:0x0174, B:83:0x0185, B:88:0x01a7, B:95:0x01b7, B:100:0x01c8, B:103:0x01d5, B:104:0x01d8, B:106:0x01e0, B:108:0x01ed, B:110:0x01f1, B:112:0x01fe, B:114:0x0202, B:116:0x0210, B:118:0x0214, B:120:0x0236, B:98:0x01c0, B:84:0x0195, B:86:0x019d, B:87:0x01a2, B:23:0x0062, B:66:0x0126, B:26:0x0073, B:59:0x0111, B:61:0x0115, B:29:0x0084, B:52:0x00fc, B:54:0x0100), top: B:127:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0166 A[Catch: all -> 0x004b, TryCatch #1 {all -> 0x004b, blocks: (B:16:0x0046, B:70:0x0143, B:71:0x0152, B:73:0x0158, B:74:0x0162, B:76:0x0166, B:77:0x016b, B:79:0x016f, B:80:0x0174, B:83:0x0185, B:88:0x01a7, B:95:0x01b7, B:100:0x01c8, B:103:0x01d5, B:104:0x01d8, B:106:0x01e0, B:108:0x01ed, B:110:0x01f1, B:112:0x01fe, B:114:0x0202, B:116:0x0210, B:118:0x0214, B:120:0x0236, B:98:0x01c0, B:84:0x0195, B:86:0x019d, B:87:0x01a2, B:23:0x0062, B:66:0x0126, B:26:0x0073, B:59:0x0111, B:61:0x0115, B:29:0x0084, B:52:0x00fc, B:54:0x0100), top: B:127:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:79:0x016f A[Catch: all -> 0x004b, TryCatch #1 {all -> 0x004b, blocks: (B:16:0x0046, B:70:0x0143, B:71:0x0152, B:73:0x0158, B:74:0x0162, B:76:0x0166, B:77:0x016b, B:79:0x016f, B:80:0x0174, B:83:0x0185, B:88:0x01a7, B:95:0x01b7, B:100:0x01c8, B:103:0x01d5, B:104:0x01d8, B:106:0x01e0, B:108:0x01ed, B:110:0x01f1, B:112:0x01fe, B:114:0x0202, B:116:0x0210, B:118:0x0214, B:120:0x0236, B:98:0x01c0, B:84:0x0195, B:86:0x019d, B:87:0x01a2, B:23:0x0062, B:66:0x0126, B:26:0x0073, B:59:0x0111, B:61:0x0115, B:29:0x0084, B:52:0x00fc, B:54:0x0100), top: B:127:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code duplicated, block: B:82:0x0183 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x0185 A[Catch: all -> 0x004b, TryCatch #1 {all -> 0x004b, blocks: (B:16:0x0046, B:70:0x0143, B:71:0x0152, B:73:0x0158, B:74:0x0162, B:76:0x0166, B:77:0x016b, B:79:0x016f, B:80:0x0174, B:83:0x0185, B:88:0x01a7, B:95:0x01b7, B:100:0x01c8, B:103:0x01d5, B:104:0x01d8, B:106:0x01e0, B:108:0x01ed, B:110:0x01f1, B:112:0x01fe, B:114:0x0202, B:116:0x0210, B:118:0x0214, B:120:0x0236, B:98:0x01c0, B:84:0x0195, B:86:0x019d, B:87:0x01a2, B:23:0x0062, B:66:0x0126, B:26:0x0073, B:59:0x0111, B:61:0x0115, B:29:0x0084, B:52:0x00fc, B:54:0x0100), top: B:127:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:84:0x0195 A[Catch: all -> 0x004b, TryCatch #1 {all -> 0x004b, blocks: (B:16:0x0046, B:70:0x0143, B:71:0x0152, B:73:0x0158, B:74:0x0162, B:76:0x0166, B:77:0x016b, B:79:0x016f, B:80:0x0174, B:83:0x0185, B:88:0x01a7, B:95:0x01b7, B:100:0x01c8, B:103:0x01d5, B:104:0x01d8, B:106:0x01e0, B:108:0x01ed, B:110:0x01f1, B:112:0x01fe, B:114:0x0202, B:116:0x0210, B:118:0x0214, B:120:0x0236, B:98:0x01c0, B:84:0x0195, B:86:0x019d, B:87:0x01a2, B:23:0x0062, B:66:0x0126, B:26:0x0073, B:59:0x0111, B:61:0x0115, B:29:0x0084, B:52:0x00fc, B:54:0x0100), top: B:127:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:85:0x019b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x019d A[Catch: all -> 0x004b, TryCatch #1 {all -> 0x004b, blocks: (B:16:0x0046, B:70:0x0143, B:71:0x0152, B:73:0x0158, B:74:0x0162, B:76:0x0166, B:77:0x016b, B:79:0x016f, B:80:0x0174, B:83:0x0185, B:88:0x01a7, B:95:0x01b7, B:100:0x01c8, B:103:0x01d5, B:104:0x01d8, B:106:0x01e0, B:108:0x01ed, B:110:0x01f1, B:112:0x01fe, B:114:0x0202, B:116:0x0210, B:118:0x0214, B:120:0x0236, B:98:0x01c0, B:84:0x0195, B:86:0x019d, B:87:0x01a2, B:23:0x0062, B:66:0x0126, B:26:0x0073, B:59:0x0111, B:61:0x0115, B:29:0x0084, B:52:0x00fc, B:54:0x0100), top: B:127:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:87:0x01a2 A[Catch: all -> 0x004b, TryCatch #1 {all -> 0x004b, blocks: (B:16:0x0046, B:70:0x0143, B:71:0x0152, B:73:0x0158, B:74:0x0162, B:76:0x0166, B:77:0x016b, B:79:0x016f, B:80:0x0174, B:83:0x0185, B:88:0x01a7, B:95:0x01b7, B:100:0x01c8, B:103:0x01d5, B:104:0x01d8, B:106:0x01e0, B:108:0x01ed, B:110:0x01f1, B:112:0x01fe, B:114:0x0202, B:116:0x0210, B:118:0x0214, B:120:0x0236, B:98:0x01c0, B:84:0x0195, B:86:0x019d, B:87:0x01a2, B:23:0x0062, B:66:0x0126, B:26:0x0073, B:59:0x0111, B:61:0x0115, B:29:0x0084, B:52:0x00fc, B:54:0x0100), top: B:127:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:90:0x01af A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:94:0x01b5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:95:0x01b7 A[Catch: all -> 0x004b, TryCatch #1 {all -> 0x004b, blocks: (B:16:0x0046, B:70:0x0143, B:71:0x0152, B:73:0x0158, B:74:0x0162, B:76:0x0166, B:77:0x016b, B:79:0x016f, B:80:0x0174, B:83:0x0185, B:88:0x01a7, B:95:0x01b7, B:100:0x01c8, B:103:0x01d5, B:104:0x01d8, B:106:0x01e0, B:108:0x01ed, B:110:0x01f1, B:112:0x01fe, B:114:0x0202, B:116:0x0210, B:118:0x0214, B:120:0x0236, B:98:0x01c0, B:84:0x0195, B:86:0x019d, B:87:0x01a2, B:23:0x0062, B:66:0x0126, B:26:0x0073, B:59:0x0111, B:61:0x0115, B:29:0x0084, B:52:0x00fc, B:54:0x0100), top: B:127:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:97:0x01be A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:98:0x01c0 A[Catch: all -> 0x004b, TryCatch #1 {all -> 0x004b, blocks: (B:16:0x0046, B:70:0x0143, B:71:0x0152, B:73:0x0158, B:74:0x0162, B:76:0x0166, B:77:0x016b, B:79:0x016f, B:80:0x0174, B:83:0x0185, B:88:0x01a7, B:95:0x01b7, B:100:0x01c8, B:103:0x01d5, B:104:0x01d8, B:106:0x01e0, B:108:0x01ed, B:110:0x01f1, B:112:0x01fe, B:114:0x0202, B:116:0x0210, B:118:0x0214, B:120:0x0236, B:98:0x01c0, B:84:0x0195, B:86:0x019d, B:87:0x01a2, B:23:0x0062, B:66:0x0126, B:26:0x0073, B:59:0x0111, B:61:0x0115, B:29:0x0084, B:52:0x00fc, B:54:0x0100), top: B:127:0x002e }] */
    @Override // com.ugreen.aiaudio.vendor.sparkchain.AbstractC1484b
    public final Object g(SparkChainTerminalOwner sparkChainTerminalOwner, InterfaceC1473v interfaceC1473v, Continuation continuation) throws Throwable {
        SparkChainRecordingSession$cleanup$1 sparkChainRecordingSession$cleanup$1;
        InterfaceC1473v interfaceC1473v2;
        SparkChainTerminalOwner sparkChainTerminalOwner2;
        Object obj;
        InterfaceC1473v interfaceC1473v3;
        Object obj2;
        InterfaceC1473v interfaceC1473v4;
        SparkChainTerminalOwner sparkChainTerminalOwner3;
        x0 x0Var;
        SparkChainTerminalOwner sparkChainTerminalOwner4;
        x0 x0Var2;
        SparkChainTerminalOwner sparkChainTerminalOwner5;
        x0 x0Var3;
        InterfaceC1473v interfaceC1473v5;
        SparkChainTerminalOwner sparkChainTerminalOwner6;
        Iterator it;
        U u3;
        U u5;
        C1487e c1487e;
        SparkChainTerminalOwner sparkChainTerminalOwner7;
        com.ugreen.aiaudio.contract.G f10;
        com.ugreen.aiaudio.platform.android.A a2;
        com.ugreen.aiaudio.contract.G gA;
        P1.c cVar;
        C1468s0 c1468s0 = C1468s0.f27094a;
        kotlin.m mVar = kotlin.m.f33901a;
        Object obj3 = "terminal_owner=";
        if (continuation instanceof SparkChainRecordingSession$cleanup$1) {
            sparkChainRecordingSession$cleanup$1 = (SparkChainRecordingSession$cleanup$1) continuation;
            int i3 = sparkChainRecordingSession$cleanup$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                sparkChainRecordingSession$cleanup$1.label = i3 - Integer.MIN_VALUE;
            } else {
                sparkChainRecordingSession$cleanup$1 = new SparkChainRecordingSession$cleanup$1(this, continuation);
            }
        } else {
            sparkChainRecordingSession$cleanup$1 = new SparkChainRecordingSession$cleanup$1(this, continuation);
        }
        Object obj4 = sparkChainRecordingSession$cleanup$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = sparkChainRecordingSession$cleanup$1.label;
        boolean z10 = true;
        try {
            try {
                if (i10 == 0) {
                    kotlin.f.b(obj4);
                    kotlinx.coroutines.sync.d dVar = this.f27455h;
                    sparkChainRecordingSession$cleanup$1.L$0 = sparkChainTerminalOwner;
                    interfaceC1473v2 = interfaceC1473v;
                    sparkChainRecordingSession$cleanup$1.L$1 = interfaceC1473v2;
                    sparkChainRecordingSession$cleanup$1.L$2 = dVar;
                    sparkChainRecordingSession$cleanup$1.label = 1;
                    if (dVar.c(sparkChainRecordingSession$cleanup$1) != coroutineSingletons) {
                        sparkChainTerminalOwner2 = sparkChainTerminalOwner;
                        obj = dVar;
                    }
                    return coroutineSingletons;
                }
                if (i10 == 1) {
                    obj = (kotlinx.coroutines.sync.a) sparkChainRecordingSession$cleanup$1.L$2;
                    interfaceC1473v2 = (InterfaceC1473v) sparkChainRecordingSession$cleanup$1.L$1;
                    sparkChainTerminalOwner2 = (SparkChainTerminalOwner) sparkChainRecordingSession$cleanup$1.L$0;
                    kotlin.f.b(obj4);
                } else {
                    if (i10 == 2) {
                        obj2 = (kotlinx.coroutines.sync.a) sparkChainRecordingSession$cleanup$1.L$2;
                        interfaceC1473v4 = (InterfaceC1473v) sparkChainRecordingSession$cleanup$1.L$1;
                        sparkChainTerminalOwner3 = (SparkChainTerminalOwner) sparkChainRecordingSession$cleanup$1.L$0;
                        kotlin.f.b(obj4);
                        sparkChainTerminalOwner2 = sparkChainTerminalOwner3;
                        x0Var = this.f27458m;
                        if (x0Var != null) {
                            sparkChainRecordingSession$cleanup$1.L$0 = sparkChainTerminalOwner2;
                            sparkChainRecordingSession$cleanup$1.L$1 = interfaceC1473v4;
                            sparkChainRecordingSession$cleanup$1.L$2 = obj2;
                            sparkChainRecordingSession$cleanup$1.label = 3;
                            if (kotlinx.coroutines.D.j(x0Var, sparkChainRecordingSession$cleanup$1) != coroutineSingletons) {
                                sparkChainTerminalOwner4 = sparkChainTerminalOwner2;
                                sparkChainTerminalOwner2 = sparkChainTerminalOwner4;
                                x0Var2 = this.f27459n;
                                if (x0Var2 != null) {
                                    sparkChainRecordingSession$cleanup$1.L$0 = sparkChainTerminalOwner2;
                                    sparkChainRecordingSession$cleanup$1.L$1 = interfaceC1473v4;
                                    sparkChainRecordingSession$cleanup$1.L$2 = obj2;
                                    sparkChainRecordingSession$cleanup$1.label = 4;
                                    if (kotlinx.coroutines.D.j(x0Var2, sparkChainRecordingSession$cleanup$1) != coroutineSingletons) {
                                        sparkChainTerminalOwner5 = sparkChainTerminalOwner2;
                                        sparkChainTerminalOwner2 = sparkChainTerminalOwner5;
                                        this.f27464s.q(null);
                                        this.f27463r.c();
                                        x0Var3 = this.f27465t;
                                        sparkChainRecordingSession$cleanup$1.L$0 = sparkChainTerminalOwner2;
                                        sparkChainRecordingSession$cleanup$1.L$1 = interfaceC1473v4;
                                        sparkChainRecordingSession$cleanup$1.L$2 = obj2;
                                        sparkChainRecordingSession$cleanup$1.label = 5;
                                        if (kotlinx.coroutines.D.j(x0Var3, sparkChainRecordingSession$cleanup$1) != coroutineSingletons) {
                                            interfaceC1473v5 = interfaceC1473v4;
                                            sparkChainTerminalOwner6 = sparkChainTerminalOwner2;
                                        }
                                    }
                                } else {
                                    this.f27464s.q(null);
                                    this.f27463r.c();
                                    x0Var3 = this.f27465t;
                                    sparkChainRecordingSession$cleanup$1.L$0 = sparkChainTerminalOwner2;
                                    sparkChainRecordingSession$cleanup$1.L$1 = interfaceC1473v4;
                                    sparkChainRecordingSession$cleanup$1.L$2 = obj2;
                                    sparkChainRecordingSession$cleanup$1.label = 5;
                                    if (kotlinx.coroutines.D.j(x0Var3, sparkChainRecordingSession$cleanup$1) != coroutineSingletons) {
                                        interfaceC1473v5 = interfaceC1473v4;
                                        sparkChainTerminalOwner6 = sparkChainTerminalOwner2;
                                    }
                                }
                            }
                        } else {
                            x0Var2 = this.f27459n;
                            if (x0Var2 != null) {
                                sparkChainRecordingSession$cleanup$1.L$0 = sparkChainTerminalOwner2;
                                sparkChainRecordingSession$cleanup$1.L$1 = interfaceC1473v4;
                                sparkChainRecordingSession$cleanup$1.L$2 = obj2;
                                sparkChainRecordingSession$cleanup$1.label = 4;
                                if (kotlinx.coroutines.D.j(x0Var2, sparkChainRecordingSession$cleanup$1) != coroutineSingletons) {
                                    sparkChainTerminalOwner5 = sparkChainTerminalOwner2;
                                    sparkChainTerminalOwner2 = sparkChainTerminalOwner5;
                                    this.f27464s.q(null);
                                    this.f27463r.c();
                                    x0Var3 = this.f27465t;
                                    sparkChainRecordingSession$cleanup$1.L$0 = sparkChainTerminalOwner2;
                                    sparkChainRecordingSession$cleanup$1.L$1 = interfaceC1473v4;
                                    sparkChainRecordingSession$cleanup$1.L$2 = obj2;
                                    sparkChainRecordingSession$cleanup$1.label = 5;
                                    if (kotlinx.coroutines.D.j(x0Var3, sparkChainRecordingSession$cleanup$1) != coroutineSingletons) {
                                        interfaceC1473v5 = interfaceC1473v4;
                                        sparkChainTerminalOwner6 = sparkChainTerminalOwner2;
                                    }
                                }
                            } else {
                                this.f27464s.q(null);
                                this.f27463r.c();
                                x0Var3 = this.f27465t;
                                sparkChainRecordingSession$cleanup$1.L$0 = sparkChainTerminalOwner2;
                                sparkChainRecordingSession$cleanup$1.L$1 = interfaceC1473v4;
                                sparkChainRecordingSession$cleanup$1.L$2 = obj2;
                                sparkChainRecordingSession$cleanup$1.label = 5;
                                if (kotlinx.coroutines.D.j(x0Var3, sparkChainRecordingSession$cleanup$1) != coroutineSingletons) {
                                    interfaceC1473v5 = interfaceC1473v4;
                                    sparkChainTerminalOwner6 = sparkChainTerminalOwner2;
                                }
                            }
                        }
                        return coroutineSingletons;
                    }
                    if (i10 == 3) {
                        obj2 = (kotlinx.coroutines.sync.a) sparkChainRecordingSession$cleanup$1.L$2;
                        interfaceC1473v4 = (InterfaceC1473v) sparkChainRecordingSession$cleanup$1.L$1;
                        sparkChainTerminalOwner4 = (SparkChainTerminalOwner) sparkChainRecordingSession$cleanup$1.L$0;
                        kotlin.f.b(obj4);
                        sparkChainTerminalOwner2 = sparkChainTerminalOwner4;
                        x0Var2 = this.f27459n;
                        if (x0Var2 != null) {
                            sparkChainRecordingSession$cleanup$1.L$0 = sparkChainTerminalOwner2;
                            sparkChainRecordingSession$cleanup$1.L$1 = interfaceC1473v4;
                            sparkChainRecordingSession$cleanup$1.L$2 = obj2;
                            sparkChainRecordingSession$cleanup$1.label = 4;
                            if (kotlinx.coroutines.D.j(x0Var2, sparkChainRecordingSession$cleanup$1) != coroutineSingletons) {
                                sparkChainTerminalOwner5 = sparkChainTerminalOwner2;
                                sparkChainTerminalOwner2 = sparkChainTerminalOwner5;
                                this.f27464s.q(null);
                                this.f27463r.c();
                                x0Var3 = this.f27465t;
                                sparkChainRecordingSession$cleanup$1.L$0 = sparkChainTerminalOwner2;
                                sparkChainRecordingSession$cleanup$1.L$1 = interfaceC1473v4;
                                sparkChainRecordingSession$cleanup$1.L$2 = obj2;
                                sparkChainRecordingSession$cleanup$1.label = 5;
                                if (kotlinx.coroutines.D.j(x0Var3, sparkChainRecordingSession$cleanup$1) != coroutineSingletons) {
                                    interfaceC1473v5 = interfaceC1473v4;
                                    sparkChainTerminalOwner6 = sparkChainTerminalOwner2;
                                }
                            }
                        } else {
                            this.f27464s.q(null);
                            this.f27463r.c();
                            x0Var3 = this.f27465t;
                            sparkChainRecordingSession$cleanup$1.L$0 = sparkChainTerminalOwner2;
                            sparkChainRecordingSession$cleanup$1.L$1 = interfaceC1473v4;
                            sparkChainRecordingSession$cleanup$1.L$2 = obj2;
                            sparkChainRecordingSession$cleanup$1.label = 5;
                            if (kotlinx.coroutines.D.j(x0Var3, sparkChainRecordingSession$cleanup$1) != coroutineSingletons) {
                                interfaceC1473v5 = interfaceC1473v4;
                                sparkChainTerminalOwner6 = sparkChainTerminalOwner2;
                            }
                        }
                        return coroutineSingletons;
                    }
                    if (i10 == 4) {
                        obj2 = (kotlinx.coroutines.sync.a) sparkChainRecordingSession$cleanup$1.L$2;
                        interfaceC1473v4 = (InterfaceC1473v) sparkChainRecordingSession$cleanup$1.L$1;
                        sparkChainTerminalOwner5 = (SparkChainTerminalOwner) sparkChainRecordingSession$cleanup$1.L$0;
                        kotlin.f.b(obj4);
                        sparkChainTerminalOwner2 = sparkChainTerminalOwner5;
                        this.f27464s.q(null);
                        this.f27463r.c();
                        x0Var3 = this.f27465t;
                        sparkChainRecordingSession$cleanup$1.L$0 = sparkChainTerminalOwner2;
                        sparkChainRecordingSession$cleanup$1.L$1 = interfaceC1473v4;
                        sparkChainRecordingSession$cleanup$1.L$2 = obj2;
                        sparkChainRecordingSession$cleanup$1.label = 5;
                        if (kotlinx.coroutines.D.j(x0Var3, sparkChainRecordingSession$cleanup$1) != coroutineSingletons) {
                            interfaceC1473v5 = interfaceC1473v4;
                            sparkChainTerminalOwner6 = sparkChainTerminalOwner2;
                        }
                        return coroutineSingletons;
                    }
                    if (i10 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj2 = (kotlinx.coroutines.sync.a) sparkChainRecordingSession$cleanup$1.L$2;
                    interfaceC1473v5 = (InterfaceC1473v) sparkChainRecordingSession$cleanup$1.L$1;
                    sparkChainTerminalOwner6 = (SparkChainTerminalOwner) sparkChainRecordingSession$cleanup$1.L$0;
                    kotlin.f.b(obj4);
                }
                ConcurrentHashMap.KeySetView childJobs = this.f27467v;
                kotlin.jvm.internal.h.f(childJobs, "childJobs");
                it = kotlin.collections.s.e1(childJobs).iterator();
                while (it.hasNext()) {
                    ((InterfaceC2117g0) it.next()).a(null);
                }
                u3 = this.j;
                if (u3 != null) {
                    ((com.ugreen.aiaudio.platform.android.d) u3).c();
                }
                u5 = this.j;
                if (u5 != null) {
                    ((com.ugreen.aiaudio.platform.android.d) u5).a();
                }
                this.j = null;
                c1487e = (C1487e) this.f27456i.getAndSet(null);
                sparkChainTerminalOwner7 = SparkChainTerminalOwner.SDK_END;
                if (sparkChainTerminalOwner6 == sparkChainTerminalOwner7) {
                    if (c1487e != null) {
                        c1487e.c.set(false);
                        c1487e.f27411b.set(false);
                        f10 = new com.ugreen.aiaudio.contract.F(mVar);
                    } else {
                        f10 = new com.ugreen.aiaudio.contract.F(mVar);
                    }
                } else if (c1487e != null) {
                    f10 = c1487e.a();
                } else {
                    f10 = new com.ugreen.aiaudio.contract.F(mVar);
                }
                a2 = this.k;
                this.k = null;
                if (sparkChainTerminalOwner6 != SparkChainTerminalOwner.STOP && sparkChainTerminalOwner6 != sparkChainTerminalOwner7) {
                    z10 = false;
                }
                if (z10) {
                    if (a2 != null) {
                        gA = a2.a();
                    }
                    if (a2 != null) {
                        cVar = a2.f27204a;
                        if (((AtomicBoolean) cVar.c).get()) {
                            cVar.a();
                        }
                    }
                    this.f27466u.f27434a = new byte[0];
                    if (interfaceC1473v5 != null) {
                        this.f27453f.k(interfaceC1473v5);
                        f10 = new com.ugreen.aiaudio.contract.E(interfaceC1473v5);
                    } else if (!z10 && (f10 instanceof com.ugreen.aiaudio.contract.E)) {
                        this.f27453f.k(((com.ugreen.aiaudio.contract.E) f10).f26980a);
                    } else if (!z10 && (gA instanceof com.ugreen.aiaudio.contract.E)) {
                        this.f27453f.k(((com.ugreen.aiaudio.contract.E) gA).f26980a);
                        f10 = gA;
                    } else if (!z10 && (gA instanceof com.ugreen.aiaudio.contract.F)) {
                        this.f27453f.i(new C1472u0((V) ((com.ugreen.aiaudio.contract.F) gA).f26982a));
                        this.f27453f.i(c1468s0);
                        this.f27453f.f();
                        f10 = new com.ugreen.aiaudio.contract.F(mVar);
                    } else if (z10) {
                        this.f27453f.i(c1468s0);
                        this.f27453f.f();
                        f10 = new com.ugreen.aiaudio.contract.F(mVar);
                    }
                    ((kotlinx.coroutines.sync.d) obj2).e(null);
                    return f10;
                }
                if (a2 != null) {
                    a2.f27204a.a();
                }
                gA = null;
                if (a2 != null) {
                    cVar = a2.f27204a;
                    if (((AtomicBoolean) cVar.c).get()) {
                        cVar.a();
                    }
                }
                this.f27466u.f27434a = new byte[0];
                if (interfaceC1473v5 != null) {
                    this.f27453f.k(interfaceC1473v5);
                    f10 = new com.ugreen.aiaudio.contract.E(interfaceC1473v5);
                } else if (!z10) {
                    if (!z10) {
                        if (!z10) {
                            if (z10) {
                                this.f27453f.i(c1468s0);
                                this.f27453f.f();
                                f10 = new com.ugreen.aiaudio.contract.F(mVar);
                            }
                        } else if (z10) {
                            this.f27453f.i(c1468s0);
                            this.f27453f.f();
                            f10 = new com.ugreen.aiaudio.contract.F(mVar);
                        }
                    } else if (!z10) {
                        if (z10) {
                            this.f27453f.i(c1468s0);
                            this.f27453f.f();
                            f10 = new com.ugreen.aiaudio.contract.F(mVar);
                        }
                    } else if (z10) {
                        this.f27453f.i(c1468s0);
                        this.f27453f.f();
                        f10 = new com.ugreen.aiaudio.contract.F(mVar);
                    }
                } else if (!z10) {
                    if (!z10) {
                        if (z10) {
                            this.f27453f.i(c1468s0);
                            this.f27453f.f();
                            f10 = new com.ugreen.aiaudio.contract.F(mVar);
                        }
                    } else if (z10) {
                        this.f27453f.i(c1468s0);
                        this.f27453f.f();
                        f10 = new com.ugreen.aiaudio.contract.F(mVar);
                    }
                } else if (!z10) {
                    if (z10) {
                        this.f27453f.i(c1468s0);
                        this.f27453f.f();
                        f10 = new com.ugreen.aiaudio.contract.F(mVar);
                    }
                } else if (z10) {
                    this.f27453f.i(c1468s0);
                    this.f27453f.f();
                    f10 = new com.ugreen.aiaudio.contract.F(mVar);
                }
                ((kotlinx.coroutines.sync.d) obj2).e(null);
                return f10;
                this.f27451d.e(interfaceC1473v3 == null ? AiDiagnosticLevel.INFO : AiDiagnosticLevel.ERROR, "terminal_owner=" + sparkChainTerminalOwner2, "recording", this.f27453f.f27164a, interfaceC1473v3);
                x0 x0Var4 = this.f27457l;
                if (x0Var4 != null) {
                    sparkChainRecordingSession$cleanup$1.L$0 = sparkChainTerminalOwner2;
                    sparkChainRecordingSession$cleanup$1.L$1 = interfaceC1473v3;
                    sparkChainRecordingSession$cleanup$1.L$2 = obj;
                    sparkChainRecordingSession$cleanup$1.label = 2;
                    if (kotlinx.coroutines.D.j(x0Var4, sparkChainRecordingSession$cleanup$1) != coroutineSingletons) {
                        obj2 = obj;
                        interfaceC1473v4 = interfaceC1473v3;
                        sparkChainTerminalOwner3 = sparkChainTerminalOwner2;
                        sparkChainTerminalOwner2 = sparkChainTerminalOwner3;
                        x0Var = this.f27458m;
                        if (x0Var != null) {
                            sparkChainRecordingSession$cleanup$1.L$0 = sparkChainTerminalOwner2;
                            sparkChainRecordingSession$cleanup$1.L$1 = interfaceC1473v4;
                            sparkChainRecordingSession$cleanup$1.L$2 = obj2;
                            sparkChainRecordingSession$cleanup$1.label = 3;
                            if (kotlinx.coroutines.D.j(x0Var, sparkChainRecordingSession$cleanup$1) != coroutineSingletons) {
                                sparkChainTerminalOwner4 = sparkChainTerminalOwner2;
                                sparkChainTerminalOwner2 = sparkChainTerminalOwner4;
                                x0Var2 = this.f27459n;
                                if (x0Var2 != null) {
                                    sparkChainRecordingSession$cleanup$1.L$0 = sparkChainTerminalOwner2;
                                    sparkChainRecordingSession$cleanup$1.L$1 = interfaceC1473v4;
                                    sparkChainRecordingSession$cleanup$1.L$2 = obj2;
                                    sparkChainRecordingSession$cleanup$1.label = 4;
                                    if (kotlinx.coroutines.D.j(x0Var2, sparkChainRecordingSession$cleanup$1) != coroutineSingletons) {
                                        sparkChainTerminalOwner5 = sparkChainTerminalOwner2;
                                        sparkChainTerminalOwner2 = sparkChainTerminalOwner5;
                                        this.f27464s.q(null);
                                        this.f27463r.c();
                                        x0Var3 = this.f27465t;
                                        sparkChainRecordingSession$cleanup$1.L$0 = sparkChainTerminalOwner2;
                                        sparkChainRecordingSession$cleanup$1.L$1 = interfaceC1473v4;
                                        sparkChainRecordingSession$cleanup$1.L$2 = obj2;
                                        sparkChainRecordingSession$cleanup$1.label = 5;
                                        if (kotlinx.coroutines.D.j(x0Var3, sparkChainRecordingSession$cleanup$1) != coroutineSingletons) {
                                            interfaceC1473v5 = interfaceC1473v4;
                                            sparkChainTerminalOwner6 = sparkChainTerminalOwner2;
                                            ConcurrentHashMap.KeySetView childJobs2 = this.f27467v;
                                            kotlin.jvm.internal.h.f(childJobs2, "childJobs");
                                            it = kotlin.collections.s.e1(childJobs2).iterator();
                                            while (it.hasNext()) {
                                                ((InterfaceC2117g0) it.next()).a(null);
                                            }
                                            u3 = this.j;
                                            if (u3 != null) {
                                                ((com.ugreen.aiaudio.platform.android.d) u3).c();
                                            }
                                            u5 = this.j;
                                            if (u5 != null) {
                                                ((com.ugreen.aiaudio.platform.android.d) u5).a();
                                            }
                                            this.j = null;
                                            c1487e = (C1487e) this.f27456i.getAndSet(null);
                                            sparkChainTerminalOwner7 = SparkChainTerminalOwner.SDK_END;
                                            if (sparkChainTerminalOwner6 == sparkChainTerminalOwner7) {
                                                if (c1487e != null) {
                                                    c1487e.c.set(false);
                                                    c1487e.f27411b.set(false);
                                                    f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                } else {
                                                    f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                }
                                            } else if (c1487e != null) {
                                                f10 = c1487e.a();
                                            } else {
                                                f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                            }
                                            a2 = this.k;
                                            this.k = null;
                                            if (sparkChainTerminalOwner6 != SparkChainTerminalOwner.STOP) {
                                                z10 = false;
                                            }
                                            if (z10) {
                                                if (a2 != null) {
                                                    gA = a2.a();
                                                }
                                                if (a2 != null) {
                                                    cVar = a2.f27204a;
                                                    if (((AtomicBoolean) cVar.c).get()) {
                                                        cVar.a();
                                                    }
                                                }
                                                this.f27466u.f27434a = new byte[0];
                                                if (interfaceC1473v5 != null) {
                                                    this.f27453f.k(interfaceC1473v5);
                                                    f10 = new com.ugreen.aiaudio.contract.E(interfaceC1473v5);
                                                } else if (!z10) {
                                                    if (!z10) {
                                                        if (!z10) {
                                                            if (z10) {
                                                                this.f27453f.i(c1468s0);
                                                                this.f27453f.f();
                                                                f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                            }
                                                        } else if (z10) {
                                                            this.f27453f.i(c1468s0);
                                                            this.f27453f.f();
                                                            f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                        }
                                                    } else if (!z10) {
                                                        if (z10) {
                                                            this.f27453f.i(c1468s0);
                                                            this.f27453f.f();
                                                            f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                        }
                                                    } else if (z10) {
                                                        this.f27453f.i(c1468s0);
                                                        this.f27453f.f();
                                                        f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                    }
                                                } else if (!z10) {
                                                    if (!z10) {
                                                        if (z10) {
                                                            this.f27453f.i(c1468s0);
                                                            this.f27453f.f();
                                                            f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                        }
                                                    } else if (z10) {
                                                        this.f27453f.i(c1468s0);
                                                        this.f27453f.f();
                                                        f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                    }
                                                } else if (!z10) {
                                                    if (z10) {
                                                        this.f27453f.i(c1468s0);
                                                        this.f27453f.f();
                                                        f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                    }
                                                } else if (z10) {
                                                    this.f27453f.i(c1468s0);
                                                    this.f27453f.f();
                                                    f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                }
                                                ((kotlinx.coroutines.sync.d) obj2).e(null);
                                                return f10;
                                            }
                                            if (a2 != null) {
                                                a2.f27204a.a();
                                            }
                                            gA = null;
                                            if (a2 != null) {
                                                cVar = a2.f27204a;
                                                if (((AtomicBoolean) cVar.c).get()) {
                                                    cVar.a();
                                                }
                                            }
                                            this.f27466u.f27434a = new byte[0];
                                            if (interfaceC1473v5 != null) {
                                                this.f27453f.k(interfaceC1473v5);
                                                f10 = new com.ugreen.aiaudio.contract.E(interfaceC1473v5);
                                            } else if (!z10) {
                                                if (!z10) {
                                                    if (!z10) {
                                                        if (z10) {
                                                            this.f27453f.i(c1468s0);
                                                            this.f27453f.f();
                                                            f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                        }
                                                    } else if (z10) {
                                                        this.f27453f.i(c1468s0);
                                                        this.f27453f.f();
                                                        f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                    }
                                                } else if (!z10) {
                                                    if (z10) {
                                                        this.f27453f.i(c1468s0);
                                                        this.f27453f.f();
                                                        f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                    }
                                                } else if (z10) {
                                                    this.f27453f.i(c1468s0);
                                                    this.f27453f.f();
                                                    f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                }
                                            } else if (!z10) {
                                                if (!z10) {
                                                    if (z10) {
                                                        this.f27453f.i(c1468s0);
                                                        this.f27453f.f();
                                                        f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                    }
                                                } else if (z10) {
                                                    this.f27453f.i(c1468s0);
                                                    this.f27453f.f();
                                                    f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                }
                                            } else if (!z10) {
                                                if (z10) {
                                                    this.f27453f.i(c1468s0);
                                                    this.f27453f.f();
                                                    f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                }
                                            } else if (z10) {
                                                this.f27453f.i(c1468s0);
                                                this.f27453f.f();
                                                f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                            }
                                            ((kotlinx.coroutines.sync.d) obj2).e(null);
                                            return f10;
                                        }
                                    }
                                } else {
                                    this.f27464s.q(null);
                                    this.f27463r.c();
                                    x0Var3 = this.f27465t;
                                    sparkChainRecordingSession$cleanup$1.L$0 = sparkChainTerminalOwner2;
                                    sparkChainRecordingSession$cleanup$1.L$1 = interfaceC1473v4;
                                    sparkChainRecordingSession$cleanup$1.L$2 = obj2;
                                    sparkChainRecordingSession$cleanup$1.label = 5;
                                    if (kotlinx.coroutines.D.j(x0Var3, sparkChainRecordingSession$cleanup$1) != coroutineSingletons) {
                                        interfaceC1473v5 = interfaceC1473v4;
                                        sparkChainTerminalOwner6 = sparkChainTerminalOwner2;
                                        ConcurrentHashMap.KeySetView childJobs3 = this.f27467v;
                                        kotlin.jvm.internal.h.f(childJobs3, "childJobs");
                                        it = kotlin.collections.s.e1(childJobs3).iterator();
                                        while (it.hasNext()) {
                                            ((InterfaceC2117g0) it.next()).a(null);
                                        }
                                        u3 = this.j;
                                        if (u3 != null) {
                                            ((com.ugreen.aiaudio.platform.android.d) u3).c();
                                        }
                                        u5 = this.j;
                                        if (u5 != null) {
                                            ((com.ugreen.aiaudio.platform.android.d) u5).a();
                                        }
                                        this.j = null;
                                        c1487e = (C1487e) this.f27456i.getAndSet(null);
                                        sparkChainTerminalOwner7 = SparkChainTerminalOwner.SDK_END;
                                        if (sparkChainTerminalOwner6 == sparkChainTerminalOwner7) {
                                            if (c1487e != null) {
                                                c1487e.c.set(false);
                                                c1487e.f27411b.set(false);
                                                f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                            } else {
                                                f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                            }
                                        } else if (c1487e != null) {
                                            f10 = c1487e.a();
                                        } else {
                                            f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                        }
                                        a2 = this.k;
                                        this.k = null;
                                        if (sparkChainTerminalOwner6 != SparkChainTerminalOwner.STOP) {
                                            z10 = false;
                                        }
                                        if (z10) {
                                            if (a2 != null) {
                                                gA = a2.a();
                                            }
                                            if (a2 != null) {
                                                cVar = a2.f27204a;
                                                if (((AtomicBoolean) cVar.c).get()) {
                                                    cVar.a();
                                                }
                                            }
                                            this.f27466u.f27434a = new byte[0];
                                            if (interfaceC1473v5 != null) {
                                                this.f27453f.k(interfaceC1473v5);
                                                f10 = new com.ugreen.aiaudio.contract.E(interfaceC1473v5);
                                            } else if (!z10) {
                                                if (!z10) {
                                                    if (!z10) {
                                                        if (z10) {
                                                            this.f27453f.i(c1468s0);
                                                            this.f27453f.f();
                                                            f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                        }
                                                    } else if (z10) {
                                                        this.f27453f.i(c1468s0);
                                                        this.f27453f.f();
                                                        f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                    }
                                                } else if (!z10) {
                                                    if (z10) {
                                                        this.f27453f.i(c1468s0);
                                                        this.f27453f.f();
                                                        f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                    }
                                                } else if (z10) {
                                                    this.f27453f.i(c1468s0);
                                                    this.f27453f.f();
                                                    f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                }
                                            } else if (!z10) {
                                                if (!z10) {
                                                    if (z10) {
                                                        this.f27453f.i(c1468s0);
                                                        this.f27453f.f();
                                                        f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                    }
                                                } else if (z10) {
                                                    this.f27453f.i(c1468s0);
                                                    this.f27453f.f();
                                                    f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                }
                                            } else if (!z10) {
                                                if (z10) {
                                                    this.f27453f.i(c1468s0);
                                                    this.f27453f.f();
                                                    f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                }
                                            } else if (z10) {
                                                this.f27453f.i(c1468s0);
                                                this.f27453f.f();
                                                f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                            }
                                            ((kotlinx.coroutines.sync.d) obj2).e(null);
                                            return f10;
                                        }
                                        if (a2 != null) {
                                            a2.f27204a.a();
                                        }
                                        gA = null;
                                        if (a2 != null) {
                                            cVar = a2.f27204a;
                                            if (((AtomicBoolean) cVar.c).get()) {
                                                cVar.a();
                                            }
                                        }
                                        this.f27466u.f27434a = new byte[0];
                                        if (interfaceC1473v5 != null) {
                                            this.f27453f.k(interfaceC1473v5);
                                            f10 = new com.ugreen.aiaudio.contract.E(interfaceC1473v5);
                                        } else if (!z10) {
                                            if (!z10) {
                                                if (!z10) {
                                                    if (z10) {
                                                        this.f27453f.i(c1468s0);
                                                        this.f27453f.f();
                                                        f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                    }
                                                } else if (z10) {
                                                    this.f27453f.i(c1468s0);
                                                    this.f27453f.f();
                                                    f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                }
                                            } else if (!z10) {
                                                if (z10) {
                                                    this.f27453f.i(c1468s0);
                                                    this.f27453f.f();
                                                    f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                }
                                            } else if (z10) {
                                                this.f27453f.i(c1468s0);
                                                this.f27453f.f();
                                                f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                            }
                                        } else if (!z10) {
                                            if (!z10) {
                                                if (z10) {
                                                    this.f27453f.i(c1468s0);
                                                    this.f27453f.f();
                                                    f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                }
                                            } else if (z10) {
                                                this.f27453f.i(c1468s0);
                                                this.f27453f.f();
                                                f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                            }
                                        } else if (!z10) {
                                            if (z10) {
                                                this.f27453f.i(c1468s0);
                                                this.f27453f.f();
                                                f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                            }
                                        } else if (z10) {
                                            this.f27453f.i(c1468s0);
                                            this.f27453f.f();
                                            f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                        }
                                        ((kotlinx.coroutines.sync.d) obj2).e(null);
                                        return f10;
                                    }
                                }
                            }
                        } else {
                            x0Var2 = this.f27459n;
                            if (x0Var2 != null) {
                                sparkChainRecordingSession$cleanup$1.L$0 = sparkChainTerminalOwner2;
                                sparkChainRecordingSession$cleanup$1.L$1 = interfaceC1473v4;
                                sparkChainRecordingSession$cleanup$1.L$2 = obj2;
                                sparkChainRecordingSession$cleanup$1.label = 4;
                                if (kotlinx.coroutines.D.j(x0Var2, sparkChainRecordingSession$cleanup$1) != coroutineSingletons) {
                                    sparkChainTerminalOwner5 = sparkChainTerminalOwner2;
                                    sparkChainTerminalOwner2 = sparkChainTerminalOwner5;
                                    this.f27464s.q(null);
                                    this.f27463r.c();
                                    x0Var3 = this.f27465t;
                                    sparkChainRecordingSession$cleanup$1.L$0 = sparkChainTerminalOwner2;
                                    sparkChainRecordingSession$cleanup$1.L$1 = interfaceC1473v4;
                                    sparkChainRecordingSession$cleanup$1.L$2 = obj2;
                                    sparkChainRecordingSession$cleanup$1.label = 5;
                                    if (kotlinx.coroutines.D.j(x0Var3, sparkChainRecordingSession$cleanup$1) != coroutineSingletons) {
                                        interfaceC1473v5 = interfaceC1473v4;
                                        sparkChainTerminalOwner6 = sparkChainTerminalOwner2;
                                        ConcurrentHashMap.KeySetView childJobs4 = this.f27467v;
                                        kotlin.jvm.internal.h.f(childJobs4, "childJobs");
                                        it = kotlin.collections.s.e1(childJobs4).iterator();
                                        while (it.hasNext()) {
                                            ((InterfaceC2117g0) it.next()).a(null);
                                        }
                                        u3 = this.j;
                                        if (u3 != null) {
                                            ((com.ugreen.aiaudio.platform.android.d) u3).c();
                                        }
                                        u5 = this.j;
                                        if (u5 != null) {
                                            ((com.ugreen.aiaudio.platform.android.d) u5).a();
                                        }
                                        this.j = null;
                                        c1487e = (C1487e) this.f27456i.getAndSet(null);
                                        sparkChainTerminalOwner7 = SparkChainTerminalOwner.SDK_END;
                                        if (sparkChainTerminalOwner6 == sparkChainTerminalOwner7) {
                                            if (c1487e != null) {
                                                c1487e.c.set(false);
                                                c1487e.f27411b.set(false);
                                                f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                            } else {
                                                f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                            }
                                        } else if (c1487e != null) {
                                            f10 = c1487e.a();
                                        } else {
                                            f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                        }
                                        a2 = this.k;
                                        this.k = null;
                                        if (sparkChainTerminalOwner6 != SparkChainTerminalOwner.STOP) {
                                            z10 = false;
                                        }
                                        if (z10) {
                                            if (a2 != null) {
                                                gA = a2.a();
                                            }
                                            if (a2 != null) {
                                                cVar = a2.f27204a;
                                                if (((AtomicBoolean) cVar.c).get()) {
                                                    cVar.a();
                                                }
                                            }
                                            this.f27466u.f27434a = new byte[0];
                                            if (interfaceC1473v5 != null) {
                                                this.f27453f.k(interfaceC1473v5);
                                                f10 = new com.ugreen.aiaudio.contract.E(interfaceC1473v5);
                                            } else if (!z10) {
                                                if (!z10) {
                                                    if (!z10) {
                                                        if (z10) {
                                                            this.f27453f.i(c1468s0);
                                                            this.f27453f.f();
                                                            f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                        }
                                                    } else if (z10) {
                                                        this.f27453f.i(c1468s0);
                                                        this.f27453f.f();
                                                        f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                    }
                                                } else if (!z10) {
                                                    if (z10) {
                                                        this.f27453f.i(c1468s0);
                                                        this.f27453f.f();
                                                        f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                    }
                                                } else if (z10) {
                                                    this.f27453f.i(c1468s0);
                                                    this.f27453f.f();
                                                    f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                }
                                            } else if (!z10) {
                                                if (!z10) {
                                                    if (z10) {
                                                        this.f27453f.i(c1468s0);
                                                        this.f27453f.f();
                                                        f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                    }
                                                } else if (z10) {
                                                    this.f27453f.i(c1468s0);
                                                    this.f27453f.f();
                                                    f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                }
                                            } else if (!z10) {
                                                if (z10) {
                                                    this.f27453f.i(c1468s0);
                                                    this.f27453f.f();
                                                    f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                }
                                            } else if (z10) {
                                                this.f27453f.i(c1468s0);
                                                this.f27453f.f();
                                                f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                            }
                                            ((kotlinx.coroutines.sync.d) obj2).e(null);
                                            return f10;
                                        }
                                        if (a2 != null) {
                                            a2.f27204a.a();
                                        }
                                        gA = null;
                                        if (a2 != null) {
                                            cVar = a2.f27204a;
                                            if (((AtomicBoolean) cVar.c).get()) {
                                                cVar.a();
                                            }
                                        }
                                        this.f27466u.f27434a = new byte[0];
                                        if (interfaceC1473v5 != null) {
                                            this.f27453f.k(interfaceC1473v5);
                                            f10 = new com.ugreen.aiaudio.contract.E(interfaceC1473v5);
                                        } else if (!z10) {
                                            if (!z10) {
                                                if (!z10) {
                                                    if (z10) {
                                                        this.f27453f.i(c1468s0);
                                                        this.f27453f.f();
                                                        f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                    }
                                                } else if (z10) {
                                                    this.f27453f.i(c1468s0);
                                                    this.f27453f.f();
                                                    f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                }
                                            } else if (!z10) {
                                                if (z10) {
                                                    this.f27453f.i(c1468s0);
                                                    this.f27453f.f();
                                                    f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                }
                                            } else if (z10) {
                                                this.f27453f.i(c1468s0);
                                                this.f27453f.f();
                                                f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                            }
                                        } else if (!z10) {
                                            if (!z10) {
                                                if (z10) {
                                                    this.f27453f.i(c1468s0);
                                                    this.f27453f.f();
                                                    f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                }
                                            } else if (z10) {
                                                this.f27453f.i(c1468s0);
                                                this.f27453f.f();
                                                f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                            }
                                        } else if (!z10) {
                                            if (z10) {
                                                this.f27453f.i(c1468s0);
                                                this.f27453f.f();
                                                f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                            }
                                        } else if (z10) {
                                            this.f27453f.i(c1468s0);
                                            this.f27453f.f();
                                            f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                        }
                                        ((kotlinx.coroutines.sync.d) obj2).e(null);
                                        return f10;
                                    }
                                }
                            } else {
                                this.f27464s.q(null);
                                this.f27463r.c();
                                x0Var3 = this.f27465t;
                                sparkChainRecordingSession$cleanup$1.L$0 = sparkChainTerminalOwner2;
                                sparkChainRecordingSession$cleanup$1.L$1 = interfaceC1473v4;
                                sparkChainRecordingSession$cleanup$1.L$2 = obj2;
                                sparkChainRecordingSession$cleanup$1.label = 5;
                                if (kotlinx.coroutines.D.j(x0Var3, sparkChainRecordingSession$cleanup$1) != coroutineSingletons) {
                                    interfaceC1473v5 = interfaceC1473v4;
                                    sparkChainTerminalOwner6 = sparkChainTerminalOwner2;
                                    ConcurrentHashMap.KeySetView childJobs5 = this.f27467v;
                                    kotlin.jvm.internal.h.f(childJobs5, "childJobs");
                                    it = kotlin.collections.s.e1(childJobs5).iterator();
                                    while (it.hasNext()) {
                                        ((InterfaceC2117g0) it.next()).a(null);
                                    }
                                    u3 = this.j;
                                    if (u3 != null) {
                                        ((com.ugreen.aiaudio.platform.android.d) u3).c();
                                    }
                                    u5 = this.j;
                                    if (u5 != null) {
                                        ((com.ugreen.aiaudio.platform.android.d) u5).a();
                                    }
                                    this.j = null;
                                    c1487e = (C1487e) this.f27456i.getAndSet(null);
                                    sparkChainTerminalOwner7 = SparkChainTerminalOwner.SDK_END;
                                    if (sparkChainTerminalOwner6 == sparkChainTerminalOwner7) {
                                        if (c1487e != null) {
                                            c1487e.c.set(false);
                                            c1487e.f27411b.set(false);
                                            f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                        } else {
                                            f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                        }
                                    } else if (c1487e != null) {
                                        f10 = c1487e.a();
                                    } else {
                                        f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                    }
                                    a2 = this.k;
                                    this.k = null;
                                    if (sparkChainTerminalOwner6 != SparkChainTerminalOwner.STOP) {
                                        z10 = false;
                                    }
                                    if (z10) {
                                        if (a2 != null) {
                                            gA = a2.a();
                                        }
                                        if (a2 != null) {
                                            cVar = a2.f27204a;
                                            if (((AtomicBoolean) cVar.c).get()) {
                                                cVar.a();
                                            }
                                        }
                                        this.f27466u.f27434a = new byte[0];
                                        if (interfaceC1473v5 != null) {
                                            this.f27453f.k(interfaceC1473v5);
                                            f10 = new com.ugreen.aiaudio.contract.E(interfaceC1473v5);
                                        } else if (!z10) {
                                            if (!z10) {
                                                if (!z10) {
                                                    if (z10) {
                                                        this.f27453f.i(c1468s0);
                                                        this.f27453f.f();
                                                        f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                    }
                                                } else if (z10) {
                                                    this.f27453f.i(c1468s0);
                                                    this.f27453f.f();
                                                    f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                }
                                            } else if (!z10) {
                                                if (z10) {
                                                    this.f27453f.i(c1468s0);
                                                    this.f27453f.f();
                                                    f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                }
                                            } else if (z10) {
                                                this.f27453f.i(c1468s0);
                                                this.f27453f.f();
                                                f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                            }
                                        } else if (!z10) {
                                            if (!z10) {
                                                if (z10) {
                                                    this.f27453f.i(c1468s0);
                                                    this.f27453f.f();
                                                    f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                }
                                            } else if (z10) {
                                                this.f27453f.i(c1468s0);
                                                this.f27453f.f();
                                                f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                            }
                                        } else if (!z10) {
                                            if (z10) {
                                                this.f27453f.i(c1468s0);
                                                this.f27453f.f();
                                                f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                            }
                                        } else if (z10) {
                                            this.f27453f.i(c1468s0);
                                            this.f27453f.f();
                                            f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                        }
                                        ((kotlinx.coroutines.sync.d) obj2).e(null);
                                        return f10;
                                    }
                                    if (a2 != null) {
                                        a2.f27204a.a();
                                    }
                                    gA = null;
                                    if (a2 != null) {
                                        cVar = a2.f27204a;
                                        if (((AtomicBoolean) cVar.c).get()) {
                                            cVar.a();
                                        }
                                    }
                                    this.f27466u.f27434a = new byte[0];
                                    if (interfaceC1473v5 != null) {
                                        this.f27453f.k(interfaceC1473v5);
                                        f10 = new com.ugreen.aiaudio.contract.E(interfaceC1473v5);
                                    } else if (!z10) {
                                        if (!z10) {
                                            if (!z10) {
                                                if (z10) {
                                                    this.f27453f.i(c1468s0);
                                                    this.f27453f.f();
                                                    f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                }
                                            } else if (z10) {
                                                this.f27453f.i(c1468s0);
                                                this.f27453f.f();
                                                f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                            }
                                        } else if (!z10) {
                                            if (z10) {
                                                this.f27453f.i(c1468s0);
                                                this.f27453f.f();
                                                f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                            }
                                        } else if (z10) {
                                            this.f27453f.i(c1468s0);
                                            this.f27453f.f();
                                            f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                        }
                                    } else if (!z10) {
                                        if (!z10) {
                                            if (z10) {
                                                this.f27453f.i(c1468s0);
                                                this.f27453f.f();
                                                f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                            }
                                        } else if (z10) {
                                            this.f27453f.i(c1468s0);
                                            this.f27453f.f();
                                            f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                        }
                                    } else if (!z10) {
                                        if (z10) {
                                            this.f27453f.i(c1468s0);
                                            this.f27453f.f();
                                            f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                        }
                                    } else if (z10) {
                                        this.f27453f.i(c1468s0);
                                        this.f27453f.f();
                                        f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                    }
                                    ((kotlinx.coroutines.sync.d) obj2).e(null);
                                    return f10;
                                }
                            }
                        }
                    }
                } else {
                    obj2 = obj;
                    interfaceC1473v4 = interfaceC1473v3;
                    x0Var = this.f27458m;
                    if (x0Var != null) {
                        sparkChainRecordingSession$cleanup$1.L$0 = sparkChainTerminalOwner2;
                        sparkChainRecordingSession$cleanup$1.L$1 = interfaceC1473v4;
                        sparkChainRecordingSession$cleanup$1.L$2 = obj2;
                        sparkChainRecordingSession$cleanup$1.label = 3;
                        if (kotlinx.coroutines.D.j(x0Var, sparkChainRecordingSession$cleanup$1) != coroutineSingletons) {
                            sparkChainTerminalOwner4 = sparkChainTerminalOwner2;
                            sparkChainTerminalOwner2 = sparkChainTerminalOwner4;
                            x0Var2 = this.f27459n;
                            if (x0Var2 != null) {
                                sparkChainRecordingSession$cleanup$1.L$0 = sparkChainTerminalOwner2;
                                sparkChainRecordingSession$cleanup$1.L$1 = interfaceC1473v4;
                                sparkChainRecordingSession$cleanup$1.L$2 = obj2;
                                sparkChainRecordingSession$cleanup$1.label = 4;
                                if (kotlinx.coroutines.D.j(x0Var2, sparkChainRecordingSession$cleanup$1) != coroutineSingletons) {
                                    sparkChainTerminalOwner5 = sparkChainTerminalOwner2;
                                    sparkChainTerminalOwner2 = sparkChainTerminalOwner5;
                                    this.f27464s.q(null);
                                    this.f27463r.c();
                                    x0Var3 = this.f27465t;
                                    sparkChainRecordingSession$cleanup$1.L$0 = sparkChainTerminalOwner2;
                                    sparkChainRecordingSession$cleanup$1.L$1 = interfaceC1473v4;
                                    sparkChainRecordingSession$cleanup$1.L$2 = obj2;
                                    sparkChainRecordingSession$cleanup$1.label = 5;
                                    if (kotlinx.coroutines.D.j(x0Var3, sparkChainRecordingSession$cleanup$1) != coroutineSingletons) {
                                        interfaceC1473v5 = interfaceC1473v4;
                                        sparkChainTerminalOwner6 = sparkChainTerminalOwner2;
                                        ConcurrentHashMap.KeySetView childJobs6 = this.f27467v;
                                        kotlin.jvm.internal.h.f(childJobs6, "childJobs");
                                        it = kotlin.collections.s.e1(childJobs6).iterator();
                                        while (it.hasNext()) {
                                            ((InterfaceC2117g0) it.next()).a(null);
                                        }
                                        u3 = this.j;
                                        if (u3 != null) {
                                            ((com.ugreen.aiaudio.platform.android.d) u3).c();
                                        }
                                        u5 = this.j;
                                        if (u5 != null) {
                                            ((com.ugreen.aiaudio.platform.android.d) u5).a();
                                        }
                                        this.j = null;
                                        c1487e = (C1487e) this.f27456i.getAndSet(null);
                                        sparkChainTerminalOwner7 = SparkChainTerminalOwner.SDK_END;
                                        if (sparkChainTerminalOwner6 == sparkChainTerminalOwner7) {
                                            if (c1487e != null) {
                                                c1487e.c.set(false);
                                                c1487e.f27411b.set(false);
                                                f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                            } else {
                                                f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                            }
                                        } else if (c1487e != null) {
                                            f10 = c1487e.a();
                                        } else {
                                            f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                        }
                                        a2 = this.k;
                                        this.k = null;
                                        if (sparkChainTerminalOwner6 != SparkChainTerminalOwner.STOP) {
                                            z10 = false;
                                        }
                                        if (z10) {
                                            if (a2 != null) {
                                                gA = a2.a();
                                            }
                                            if (a2 != null) {
                                                cVar = a2.f27204a;
                                                if (((AtomicBoolean) cVar.c).get()) {
                                                    cVar.a();
                                                }
                                            }
                                            this.f27466u.f27434a = new byte[0];
                                            if (interfaceC1473v5 != null) {
                                                this.f27453f.k(interfaceC1473v5);
                                                f10 = new com.ugreen.aiaudio.contract.E(interfaceC1473v5);
                                            } else if (!z10) {
                                                if (!z10) {
                                                    if (!z10) {
                                                        if (z10) {
                                                            this.f27453f.i(c1468s0);
                                                            this.f27453f.f();
                                                            f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                        }
                                                    } else if (z10) {
                                                        this.f27453f.i(c1468s0);
                                                        this.f27453f.f();
                                                        f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                    }
                                                } else if (!z10) {
                                                    if (z10) {
                                                        this.f27453f.i(c1468s0);
                                                        this.f27453f.f();
                                                        f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                    }
                                                } else if (z10) {
                                                    this.f27453f.i(c1468s0);
                                                    this.f27453f.f();
                                                    f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                }
                                            } else if (!z10) {
                                                if (!z10) {
                                                    if (z10) {
                                                        this.f27453f.i(c1468s0);
                                                        this.f27453f.f();
                                                        f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                    }
                                                } else if (z10) {
                                                    this.f27453f.i(c1468s0);
                                                    this.f27453f.f();
                                                    f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                }
                                            } else if (!z10) {
                                                if (z10) {
                                                    this.f27453f.i(c1468s0);
                                                    this.f27453f.f();
                                                    f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                }
                                            } else if (z10) {
                                                this.f27453f.i(c1468s0);
                                                this.f27453f.f();
                                                f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                            }
                                            ((kotlinx.coroutines.sync.d) obj2).e(null);
                                            return f10;
                                        }
                                        if (a2 != null) {
                                            a2.f27204a.a();
                                        }
                                        gA = null;
                                        if (a2 != null) {
                                            cVar = a2.f27204a;
                                            if (((AtomicBoolean) cVar.c).get()) {
                                                cVar.a();
                                            }
                                        }
                                        this.f27466u.f27434a = new byte[0];
                                        if (interfaceC1473v5 != null) {
                                            this.f27453f.k(interfaceC1473v5);
                                            f10 = new com.ugreen.aiaudio.contract.E(interfaceC1473v5);
                                        } else if (!z10) {
                                            if (!z10) {
                                                if (!z10) {
                                                    if (z10) {
                                                        this.f27453f.i(c1468s0);
                                                        this.f27453f.f();
                                                        f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                    }
                                                } else if (z10) {
                                                    this.f27453f.i(c1468s0);
                                                    this.f27453f.f();
                                                    f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                }
                                            } else if (!z10) {
                                                if (z10) {
                                                    this.f27453f.i(c1468s0);
                                                    this.f27453f.f();
                                                    f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                }
                                            } else if (z10) {
                                                this.f27453f.i(c1468s0);
                                                this.f27453f.f();
                                                f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                            }
                                        } else if (!z10) {
                                            if (!z10) {
                                                if (z10) {
                                                    this.f27453f.i(c1468s0);
                                                    this.f27453f.f();
                                                    f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                }
                                            } else if (z10) {
                                                this.f27453f.i(c1468s0);
                                                this.f27453f.f();
                                                f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                            }
                                        } else if (!z10) {
                                            if (z10) {
                                                this.f27453f.i(c1468s0);
                                                this.f27453f.f();
                                                f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                            }
                                        } else if (z10) {
                                            this.f27453f.i(c1468s0);
                                            this.f27453f.f();
                                            f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                        }
                                        ((kotlinx.coroutines.sync.d) obj2).e(null);
                                        return f10;
                                    }
                                }
                            } else {
                                this.f27464s.q(null);
                                this.f27463r.c();
                                x0Var3 = this.f27465t;
                                sparkChainRecordingSession$cleanup$1.L$0 = sparkChainTerminalOwner2;
                                sparkChainRecordingSession$cleanup$1.L$1 = interfaceC1473v4;
                                sparkChainRecordingSession$cleanup$1.L$2 = obj2;
                                sparkChainRecordingSession$cleanup$1.label = 5;
                                if (kotlinx.coroutines.D.j(x0Var3, sparkChainRecordingSession$cleanup$1) != coroutineSingletons) {
                                    interfaceC1473v5 = interfaceC1473v4;
                                    sparkChainTerminalOwner6 = sparkChainTerminalOwner2;
                                    ConcurrentHashMap.KeySetView childJobs7 = this.f27467v;
                                    kotlin.jvm.internal.h.f(childJobs7, "childJobs");
                                    it = kotlin.collections.s.e1(childJobs7).iterator();
                                    while (it.hasNext()) {
                                        ((InterfaceC2117g0) it.next()).a(null);
                                    }
                                    u3 = this.j;
                                    if (u3 != null) {
                                        ((com.ugreen.aiaudio.platform.android.d) u3).c();
                                    }
                                    u5 = this.j;
                                    if (u5 != null) {
                                        ((com.ugreen.aiaudio.platform.android.d) u5).a();
                                    }
                                    this.j = null;
                                    c1487e = (C1487e) this.f27456i.getAndSet(null);
                                    sparkChainTerminalOwner7 = SparkChainTerminalOwner.SDK_END;
                                    if (sparkChainTerminalOwner6 == sparkChainTerminalOwner7) {
                                        if (c1487e != null) {
                                            c1487e.c.set(false);
                                            c1487e.f27411b.set(false);
                                            f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                        } else {
                                            f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                        }
                                    } else if (c1487e != null) {
                                        f10 = c1487e.a();
                                    } else {
                                        f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                    }
                                    a2 = this.k;
                                    this.k = null;
                                    if (sparkChainTerminalOwner6 != SparkChainTerminalOwner.STOP) {
                                        z10 = false;
                                    }
                                    if (z10) {
                                        if (a2 != null) {
                                            gA = a2.a();
                                        }
                                        if (a2 != null) {
                                            cVar = a2.f27204a;
                                            if (((AtomicBoolean) cVar.c).get()) {
                                                cVar.a();
                                            }
                                        }
                                        this.f27466u.f27434a = new byte[0];
                                        if (interfaceC1473v5 != null) {
                                            this.f27453f.k(interfaceC1473v5);
                                            f10 = new com.ugreen.aiaudio.contract.E(interfaceC1473v5);
                                        } else if (!z10) {
                                            if (!z10) {
                                                if (!z10) {
                                                    if (z10) {
                                                        this.f27453f.i(c1468s0);
                                                        this.f27453f.f();
                                                        f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                    }
                                                } else if (z10) {
                                                    this.f27453f.i(c1468s0);
                                                    this.f27453f.f();
                                                    f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                }
                                            } else if (!z10) {
                                                if (z10) {
                                                    this.f27453f.i(c1468s0);
                                                    this.f27453f.f();
                                                    f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                }
                                            } else if (z10) {
                                                this.f27453f.i(c1468s0);
                                                this.f27453f.f();
                                                f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                            }
                                        } else if (!z10) {
                                            if (!z10) {
                                                if (z10) {
                                                    this.f27453f.i(c1468s0);
                                                    this.f27453f.f();
                                                    f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                }
                                            } else if (z10) {
                                                this.f27453f.i(c1468s0);
                                                this.f27453f.f();
                                                f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                            }
                                        } else if (!z10) {
                                            if (z10) {
                                                this.f27453f.i(c1468s0);
                                                this.f27453f.f();
                                                f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                            }
                                        } else if (z10) {
                                            this.f27453f.i(c1468s0);
                                            this.f27453f.f();
                                            f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                        }
                                        ((kotlinx.coroutines.sync.d) obj2).e(null);
                                        return f10;
                                    }
                                    if (a2 != null) {
                                        a2.f27204a.a();
                                    }
                                    gA = null;
                                    if (a2 != null) {
                                        cVar = a2.f27204a;
                                        if (((AtomicBoolean) cVar.c).get()) {
                                            cVar.a();
                                        }
                                    }
                                    this.f27466u.f27434a = new byte[0];
                                    if (interfaceC1473v5 != null) {
                                        this.f27453f.k(interfaceC1473v5);
                                        f10 = new com.ugreen.aiaudio.contract.E(interfaceC1473v5);
                                    } else if (!z10) {
                                        if (!z10) {
                                            if (!z10) {
                                                if (z10) {
                                                    this.f27453f.i(c1468s0);
                                                    this.f27453f.f();
                                                    f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                }
                                            } else if (z10) {
                                                this.f27453f.i(c1468s0);
                                                this.f27453f.f();
                                                f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                            }
                                        } else if (!z10) {
                                            if (z10) {
                                                this.f27453f.i(c1468s0);
                                                this.f27453f.f();
                                                f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                            }
                                        } else if (z10) {
                                            this.f27453f.i(c1468s0);
                                            this.f27453f.f();
                                            f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                        }
                                    } else if (!z10) {
                                        if (!z10) {
                                            if (z10) {
                                                this.f27453f.i(c1468s0);
                                                this.f27453f.f();
                                                f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                            }
                                        } else if (z10) {
                                            this.f27453f.i(c1468s0);
                                            this.f27453f.f();
                                            f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                        }
                                    } else if (!z10) {
                                        if (z10) {
                                            this.f27453f.i(c1468s0);
                                            this.f27453f.f();
                                            f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                        }
                                    } else if (z10) {
                                        this.f27453f.i(c1468s0);
                                        this.f27453f.f();
                                        f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                    }
                                    ((kotlinx.coroutines.sync.d) obj2).e(null);
                                    return f10;
                                }
                            }
                        }
                    } else {
                        x0Var2 = this.f27459n;
                        if (x0Var2 != null) {
                            sparkChainRecordingSession$cleanup$1.L$0 = sparkChainTerminalOwner2;
                            sparkChainRecordingSession$cleanup$1.L$1 = interfaceC1473v4;
                            sparkChainRecordingSession$cleanup$1.L$2 = obj2;
                            sparkChainRecordingSession$cleanup$1.label = 4;
                            if (kotlinx.coroutines.D.j(x0Var2, sparkChainRecordingSession$cleanup$1) != coroutineSingletons) {
                                sparkChainTerminalOwner5 = sparkChainTerminalOwner2;
                                sparkChainTerminalOwner2 = sparkChainTerminalOwner5;
                                this.f27464s.q(null);
                                this.f27463r.c();
                                x0Var3 = this.f27465t;
                                sparkChainRecordingSession$cleanup$1.L$0 = sparkChainTerminalOwner2;
                                sparkChainRecordingSession$cleanup$1.L$1 = interfaceC1473v4;
                                sparkChainRecordingSession$cleanup$1.L$2 = obj2;
                                sparkChainRecordingSession$cleanup$1.label = 5;
                                if (kotlinx.coroutines.D.j(x0Var3, sparkChainRecordingSession$cleanup$1) != coroutineSingletons) {
                                    interfaceC1473v5 = interfaceC1473v4;
                                    sparkChainTerminalOwner6 = sparkChainTerminalOwner2;
                                    ConcurrentHashMap.KeySetView childJobs8 = this.f27467v;
                                    kotlin.jvm.internal.h.f(childJobs8, "childJobs");
                                    it = kotlin.collections.s.e1(childJobs8).iterator();
                                    while (it.hasNext()) {
                                        ((InterfaceC2117g0) it.next()).a(null);
                                    }
                                    u3 = this.j;
                                    if (u3 != null) {
                                        ((com.ugreen.aiaudio.platform.android.d) u3).c();
                                    }
                                    u5 = this.j;
                                    if (u5 != null) {
                                        ((com.ugreen.aiaudio.platform.android.d) u5).a();
                                    }
                                    this.j = null;
                                    c1487e = (C1487e) this.f27456i.getAndSet(null);
                                    sparkChainTerminalOwner7 = SparkChainTerminalOwner.SDK_END;
                                    if (sparkChainTerminalOwner6 == sparkChainTerminalOwner7) {
                                        if (c1487e != null) {
                                            c1487e.c.set(false);
                                            c1487e.f27411b.set(false);
                                            f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                        } else {
                                            f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                        }
                                    } else if (c1487e != null) {
                                        f10 = c1487e.a();
                                    } else {
                                        f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                    }
                                    a2 = this.k;
                                    this.k = null;
                                    if (sparkChainTerminalOwner6 != SparkChainTerminalOwner.STOP) {
                                        z10 = false;
                                    }
                                    if (z10) {
                                        if (a2 != null) {
                                            gA = a2.a();
                                        }
                                        if (a2 != null) {
                                            cVar = a2.f27204a;
                                            if (((AtomicBoolean) cVar.c).get()) {
                                                cVar.a();
                                            }
                                        }
                                        this.f27466u.f27434a = new byte[0];
                                        if (interfaceC1473v5 != null) {
                                            this.f27453f.k(interfaceC1473v5);
                                            f10 = new com.ugreen.aiaudio.contract.E(interfaceC1473v5);
                                        } else if (!z10) {
                                            if (!z10) {
                                                if (!z10) {
                                                    if (z10) {
                                                        this.f27453f.i(c1468s0);
                                                        this.f27453f.f();
                                                        f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                    }
                                                } else if (z10) {
                                                    this.f27453f.i(c1468s0);
                                                    this.f27453f.f();
                                                    f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                }
                                            } else if (!z10) {
                                                if (z10) {
                                                    this.f27453f.i(c1468s0);
                                                    this.f27453f.f();
                                                    f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                }
                                            } else if (z10) {
                                                this.f27453f.i(c1468s0);
                                                this.f27453f.f();
                                                f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                            }
                                        } else if (!z10) {
                                            if (!z10) {
                                                if (z10) {
                                                    this.f27453f.i(c1468s0);
                                                    this.f27453f.f();
                                                    f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                }
                                            } else if (z10) {
                                                this.f27453f.i(c1468s0);
                                                this.f27453f.f();
                                                f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                            }
                                        } else if (!z10) {
                                            if (z10) {
                                                this.f27453f.i(c1468s0);
                                                this.f27453f.f();
                                                f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                            }
                                        } else if (z10) {
                                            this.f27453f.i(c1468s0);
                                            this.f27453f.f();
                                            f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                        }
                                        ((kotlinx.coroutines.sync.d) obj2).e(null);
                                        return f10;
                                    }
                                    if (a2 != null) {
                                        a2.f27204a.a();
                                    }
                                    gA = null;
                                    if (a2 != null) {
                                        cVar = a2.f27204a;
                                        if (((AtomicBoolean) cVar.c).get()) {
                                            cVar.a();
                                        }
                                    }
                                    this.f27466u.f27434a = new byte[0];
                                    if (interfaceC1473v5 != null) {
                                        this.f27453f.k(interfaceC1473v5);
                                        f10 = new com.ugreen.aiaudio.contract.E(interfaceC1473v5);
                                    } else if (!z10) {
                                        if (!z10) {
                                            if (!z10) {
                                                if (z10) {
                                                    this.f27453f.i(c1468s0);
                                                    this.f27453f.f();
                                                    f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                }
                                            } else if (z10) {
                                                this.f27453f.i(c1468s0);
                                                this.f27453f.f();
                                                f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                            }
                                        } else if (!z10) {
                                            if (z10) {
                                                this.f27453f.i(c1468s0);
                                                this.f27453f.f();
                                                f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                            }
                                        } else if (z10) {
                                            this.f27453f.i(c1468s0);
                                            this.f27453f.f();
                                            f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                        }
                                    } else if (!z10) {
                                        if (!z10) {
                                            if (z10) {
                                                this.f27453f.i(c1468s0);
                                                this.f27453f.f();
                                                f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                            }
                                        } else if (z10) {
                                            this.f27453f.i(c1468s0);
                                            this.f27453f.f();
                                            f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                        }
                                    } else if (!z10) {
                                        if (z10) {
                                            this.f27453f.i(c1468s0);
                                            this.f27453f.f();
                                            f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                        }
                                    } else if (z10) {
                                        this.f27453f.i(c1468s0);
                                        this.f27453f.f();
                                        f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                    }
                                    ((kotlinx.coroutines.sync.d) obj2).e(null);
                                    return f10;
                                }
                            }
                        } else {
                            this.f27464s.q(null);
                            this.f27463r.c();
                            x0Var3 = this.f27465t;
                            sparkChainRecordingSession$cleanup$1.L$0 = sparkChainTerminalOwner2;
                            sparkChainRecordingSession$cleanup$1.L$1 = interfaceC1473v4;
                            sparkChainRecordingSession$cleanup$1.L$2 = obj2;
                            sparkChainRecordingSession$cleanup$1.label = 5;
                            if (kotlinx.coroutines.D.j(x0Var3, sparkChainRecordingSession$cleanup$1) != coroutineSingletons) {
                                interfaceC1473v5 = interfaceC1473v4;
                                sparkChainTerminalOwner6 = sparkChainTerminalOwner2;
                                ConcurrentHashMap.KeySetView childJobs9 = this.f27467v;
                                kotlin.jvm.internal.h.f(childJobs9, "childJobs");
                                it = kotlin.collections.s.e1(childJobs9).iterator();
                                while (it.hasNext()) {
                                    ((InterfaceC2117g0) it.next()).a(null);
                                }
                                u3 = this.j;
                                if (u3 != null) {
                                    ((com.ugreen.aiaudio.platform.android.d) u3).c();
                                }
                                u5 = this.j;
                                if (u5 != null) {
                                    ((com.ugreen.aiaudio.platform.android.d) u5).a();
                                }
                                this.j = null;
                                c1487e = (C1487e) this.f27456i.getAndSet(null);
                                sparkChainTerminalOwner7 = SparkChainTerminalOwner.SDK_END;
                                if (sparkChainTerminalOwner6 == sparkChainTerminalOwner7) {
                                    if (c1487e != null) {
                                        c1487e.c.set(false);
                                        c1487e.f27411b.set(false);
                                        f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                    } else {
                                        f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                    }
                                } else if (c1487e != null) {
                                    f10 = c1487e.a();
                                } else {
                                    f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                }
                                a2 = this.k;
                                this.k = null;
                                if (sparkChainTerminalOwner6 != SparkChainTerminalOwner.STOP) {
                                    z10 = false;
                                }
                                if (z10) {
                                    if (a2 != null) {
                                        gA = a2.a();
                                    }
                                    if (a2 != null) {
                                        cVar = a2.f27204a;
                                        if (((AtomicBoolean) cVar.c).get()) {
                                            cVar.a();
                                        }
                                    }
                                    this.f27466u.f27434a = new byte[0];
                                    if (interfaceC1473v5 != null) {
                                        this.f27453f.k(interfaceC1473v5);
                                        f10 = new com.ugreen.aiaudio.contract.E(interfaceC1473v5);
                                    } else if (!z10) {
                                        if (!z10) {
                                            if (!z10) {
                                                if (z10) {
                                                    this.f27453f.i(c1468s0);
                                                    this.f27453f.f();
                                                    f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                                }
                                            } else if (z10) {
                                                this.f27453f.i(c1468s0);
                                                this.f27453f.f();
                                                f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                            }
                                        } else if (!z10) {
                                            if (z10) {
                                                this.f27453f.i(c1468s0);
                                                this.f27453f.f();
                                                f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                            }
                                        } else if (z10) {
                                            this.f27453f.i(c1468s0);
                                            this.f27453f.f();
                                            f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                        }
                                    } else if (!z10) {
                                        if (!z10) {
                                            if (z10) {
                                                this.f27453f.i(c1468s0);
                                                this.f27453f.f();
                                                f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                            }
                                        } else if (z10) {
                                            this.f27453f.i(c1468s0);
                                            this.f27453f.f();
                                            f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                        }
                                    } else if (!z10) {
                                        if (z10) {
                                            this.f27453f.i(c1468s0);
                                            this.f27453f.f();
                                            f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                        }
                                    } else if (z10) {
                                        this.f27453f.i(c1468s0);
                                        this.f27453f.f();
                                        f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                    }
                                    ((kotlinx.coroutines.sync.d) obj2).e(null);
                                    return f10;
                                }
                                if (a2 != null) {
                                    a2.f27204a.a();
                                }
                                gA = null;
                                if (a2 != null) {
                                    cVar = a2.f27204a;
                                    if (((AtomicBoolean) cVar.c).get()) {
                                        cVar.a();
                                    }
                                }
                                this.f27466u.f27434a = new byte[0];
                                if (interfaceC1473v5 != null) {
                                    this.f27453f.k(interfaceC1473v5);
                                    f10 = new com.ugreen.aiaudio.contract.E(interfaceC1473v5);
                                } else if (!z10) {
                                    if (!z10) {
                                        if (!z10) {
                                            if (z10) {
                                                this.f27453f.i(c1468s0);
                                                this.f27453f.f();
                                                f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                            }
                                        } else if (z10) {
                                            this.f27453f.i(c1468s0);
                                            this.f27453f.f();
                                            f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                        }
                                    } else if (!z10) {
                                        if (z10) {
                                            this.f27453f.i(c1468s0);
                                            this.f27453f.f();
                                            f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                        }
                                    } else if (z10) {
                                        this.f27453f.i(c1468s0);
                                        this.f27453f.f();
                                        f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                    }
                                } else if (!z10) {
                                    if (!z10) {
                                        if (z10) {
                                            this.f27453f.i(c1468s0);
                                            this.f27453f.f();
                                            f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                        }
                                    } else if (z10) {
                                        this.f27453f.i(c1468s0);
                                        this.f27453f.f();
                                        f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                    }
                                } else if (!z10) {
                                    if (z10) {
                                        this.f27453f.i(c1468s0);
                                        this.f27453f.f();
                                        f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                    }
                                } else if (z10) {
                                    this.f27453f.i(c1468s0);
                                    this.f27453f.f();
                                    f10 = new com.ugreen.aiaudio.contract.F(mVar);
                                }
                                ((kotlinx.coroutines.sync.d) obj2).e(null);
                                return f10;
                            }
                        }
                    }
                }
                return coroutineSingletons;
            } catch (Throwable th) {
                th = th;
                obj3 = obj;
                ((kotlinx.coroutines.sync.d) obj3).e(null);
                throw th;
            }
            interfaceC1473v3 = interfaceC1473v2;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:142:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:153:0x032c  */
    /* JADX WARN: Code duplicated, block: B:157:0x0376  */
    /* JADX WARN: Code duplicated, block: B:168:0x0386 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:0x0370 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v12, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r13v22 */
    /* JADX WARN: Type inference failed for: r13v9 */
    public final void k(int i3, String content, String str, boolean z10) {
        List listH;
        com.ugreen.aiaudio.core.u uVar;
        List list;
        boolean z11;
        boolean z12;
        v vVar;
        boolean z13;
        int i10;
        List list2;
        int i11;
        C4.u uVar2;
        Iterator it;
        boolean z14;
        s sVar;
        String str2;
        Object objPrevious;
        List listZ0;
        ?? r13;
        List listH2;
        C4.u uVar3 = this.f27461p;
        int i12 = 2;
        if (i3 == 2) {
            listH = uVar3.j(content);
        } else {
            uVar3.getClass();
            kotlin.jvm.internal.h.g(content, "content");
            listH = kotlin.reflect.full.a.H(new I(uVar3.c, (String) uVar3.k(content).getSecond()));
        }
        Iterator it2 = listH.iterator();
        while (true) {
            boolean zHasNext = it2.hasNext();
            uVar = this.f27453f;
            if (!zHasNext) {
                break;
            }
            I i13 = (I) it2.next();
            if (d()) {
                uVar.i(new y0(i13.f27398a, i13.f27399b, str));
            }
        }
        B0 b10 = this.f27452e;
        int i14 = b10.f26965a;
        AiAudioSource audioSource = b10.f26966b;
        C4.u uVar4 = this.f27462q;
        String str3 = (String) uVar4.f640e;
        kotlin.jvm.internal.h.g(audioSource, "audioSource");
        Set set = t.f27439a;
        boolean z15 = true;
        boolean z16 = false;
        if (i14 != 2 && i14 != 4) {
            vVar = new v(EmptyList.INSTANCE, "recording_type_not_translation");
        } else if (i3 != 2) {
            vVar = new v(EmptyList.INSTANCE, "translation_not_final");
        } else if (audioSource != AiAudioSource.PHONE_MIC) {
            vVar = new v(EmptyList.INSTANCE, "input_not_phone_mic");
        } else {
            Object obj = o.f27433a;
            boolean z17 = kotlin.jvm.internal.h.b(o.c((String) uVar4.f638b), "ar") && kotlin.collections.s.x0(o.c(str3), kotlin.collections.p.U0(new String[]{"cn", "en"}));
            if (z17 || z10) {
                if (z17) {
                    ListIterator listIterator = listH.listIterator(listH.size());
                    do {
                        if (!listIterator.hasPrevious()) {
                            str2 = null;
                            objPrevious = null;
                            break;
                        } else {
                            objPrevious = listIterator.previous();
                            str2 = null;
                        }
                    } while (kotlin.text.q.N0(((I) objPrevious).f27399b));
                    I i15 = (I) objPrevious;
                    if (i15 == null) {
                        vVar = new v(EmptyList.INSTANCE, "arabic_update_empty");
                    } else {
                        char c = kotlin.jvm.internal.h.b(o.c(str3), "cn") ? (char) 65292 : StringUtil.COMMA;
                        List listZ1 = kotlin.text.q.Z0(i15.f27399b, 6, new char[]{c});
                        if (listZ1.isEmpty()) {
                            listZ0 = EmptyList.INSTANCE;
                            break;
                        }
                        ListIterator listIterator2 = listZ1.listIterator(listZ1.size());
                        while (true) {
                            if (listIterator2.hasPrevious()) {
                                if (((String) listIterator2.previous()).length() != 0) {
                                    listZ0 = kotlin.collections.s.Z0(listZ1, listIterator2.nextIndex() + 1);
                                    break;
                                }
                            } else {
                                listZ0 = EmptyList.INSTANCE;
                                break;
                            }
                        }
                        if (listZ0.size() < 2) {
                            vVar = new v(EmptyList.INSTANCE, "arabic_segment_not_complete");
                        } else {
                            int size = listZ0.size();
                            int i16 = size - 2;
                            int i17 = uVar4.c;
                            if (i17 >= i16) {
                                vVar = new v(EmptyList.INSTANCE, "arabic_segment_already_spoken");
                            } else {
                                String strI0 = kotlin.collections.s.I0(listZ0.subList(i17 + 1, size - 1), String.valueOf(c), null, null, null, 62);
                                uVar4.c = i16;
                                if (kotlin.text.q.N0(strI0)) {
                                    strI0 = str2;
                                }
                                if (strI0 != null) {
                                    listH2 = kotlin.reflect.full.a.H(new s(i15.f27398a, strI0));
                                } else {
                                    r13 = str2;
                                }
                                if (r13 == 0) {
                                    r13 = listH2;
                                    r13 = EmptyList.INSTANCE;
                                }
                                r13 = listH2;
                                vVar = new v(r13, r13.isEmpty() ? "arabic_segment_empty" : "arabic_increment_ready");
                            }
                        }
                    }
                } else {
                    ArrayList arrayList = new ArrayList();
                    Iterator it3 = listH.iterator();
                    while (it3.hasNext()) {
                        I i18 = (I) it3.next();
                        LinkedHashMap linkedHashMap = (LinkedHashMap) uVar4.f639d;
                        String str4 = i18.f27399b;
                        int i19 = i18.f27398a;
                        if (kotlin.text.q.N0(str4)) {
                            sVar = null;
                            list2 = listH;
                            uVar2 = uVar4;
                            it = it3;
                            z13 = z15;
                            z14 = z16;
                        } else {
                            z13 = z15;
                            Iterable iterableG0 = kotlin.text.q.G0(str4);
                            if ((iterableG0 instanceof Collection) && ((Collection) iterableG0).isEmpty()) {
                                list2 = listH;
                                i11 = i12;
                                i10 = 0;
                            } else {
                                Iterator it4 = iterableG0.iterator();
                                i10 = 0;
                                while (((p119ic.h) it4).c) {
                                    int iNextInt = ((kotlin.collections.C) it4).nextInt();
                                    List list3 = listH;
                                    if (t.a(str4, iNextInt, str4.charAt(iNextInt)) && (i10 = i10 + 1) < 0) {
                                        kotlin.collections.t.f0();
                                        throw null;
                                    }
                                    listH = list3;
                                }
                                list2 = listH;
                                i11 = 2;
                            }
                            boolean z18 = i10 >= i11 ? z13 : false;
                            Iterator it5 = kotlin.text.q.G0(str4).iterator();
                            Object obj2 = null;
                            while (((p119ic.h) it5).c) {
                                Object next = ((kotlin.collections.C) it5).next();
                                int iIntValue = ((Number) next).intValue();
                                boolean z19 = z18;
                                char cCharAt = str4.charAt(iIntValue);
                                C4.u uVar5 = uVar4;
                                Iterator it6 = it3;
                                boolean z20 = (t.f27439a.contains(Character.valueOf(cCharAt)) || (z19 && t.a(str4, iIntValue, cCharAt))) ? z13 : false;
                                z18 = z19;
                                if (z20) {
                                    obj2 = next;
                                }
                                uVar4 = uVar5;
                                it3 = it6;
                            }
                            uVar2 = uVar4;
                            it = it3;
                            Integer num = (Integer) obj2;
                            int iIntValue2 = num != null ? num.intValue() + 1 : 0;
                            if (iIntValue2 <= 0) {
                                sVar = null;
                                z14 = false;
                            } else {
                                String str5 = (String) linkedHashMap.get(Integer.valueOf(i19));
                                if (str5 == null) {
                                    str5 = "";
                                }
                                z14 = false;
                                if (!kotlin.text.x.v0(str4, str5, false) || iIntValue2 <= str5.length()) {
                                    sVar = null;
                                } else {
                                    Integer numValueOf = Integer.valueOf(i19);
                                    String strSubstring = str4.substring(0, iIntValue2);
                                    kotlin.jvm.internal.h.f(strSubstring, "substring(...)");
                                    linkedHashMap.put(numValueOf, strSubstring);
                                    String strSubstring2 = str4.substring(str5.length(), iIntValue2);
                                    kotlin.jvm.internal.h.f(strSubstring2, "substring(...)");
                                    String string = kotlin.text.q.l1(strSubstring2).toString();
                                    if (!(string.length() > 0 ? z13 : false)) {
                                        string = null;
                                    }
                                    if (string != null) {
                                        sVar = new s(i19, string);
                                    } else {
                                        sVar = null;
                                    }
                                }
                            }
                        }
                        if (sVar != null) {
                            arrayList.add(sVar);
                        }
                        z15 = z13;
                        z16 = z14;
                        listH = list2;
                        uVar4 = uVar2;
                        it3 = it;
                        i12 = 2;
                    }
                    list = listH;
                    z11 = z15;
                    z12 = z16;
                    vVar = new v(arrayList, arrayList.isEmpty() ? "page_update_not_sentence_end" : "final_page_sentence");
                }
                AiDiagnosticLevel aiDiagnosticLevel = AiDiagnosticLevel.INFO;
                int i20 = b10.f26965a;
                if (audioSource == AiAudioSource.PHONE_MIC) {
                    z12 = z11;
                }
                int size2 = list.size();
                List<s> list4 = vVar.f27446a;
                int size3 = list4.size();
                StringBuilder sbL = androidx.media3.common.d.l(i3, i20, "realtime_tts_gate,status=", ",recordingType=", ",phoneMic=");
                sbL.append(z12);
                sbL.append(",firstHopEnded=");
                sbL.append(z10);
                sbL.append(",updateCount=");
                androidx.media3.common.d.B(sbL, size2, ",candidateCount=", size3, ",reason=");
                sbL.append(vVar.f27447b);
                this.f27451d.e(aiDiagnosticLevel, sbL.toString(), "recording_realtime_tts", uVar.f27164a, null);
                for (s sVar2 : list4) {
                    if (this.f27464s.g(sVar2) instanceof kotlinx.coroutines.channels.i) {
                        this.f27451d.e(AiDiagnosticLevel.WARN, d1.m(sVar2.f27437a, "realtime_tts_enqueue_skipped,index=", ",reason=queue_closed"), "recording_realtime_tts", uVar.f27164a, null);
                    }
                }
            }
            vVar = new v(EmptyList.INSTANCE, "first_hop_not_final");
        }
        list = listH;
        z11 = true;
        z12 = false;
        AiDiagnosticLevel aiDiagnosticLevel2 = AiDiagnosticLevel.INFO;
        int i21 = b10.f26965a;
        if (audioSource == AiAudioSource.PHONE_MIC) {
            z12 = z11;
        }
        int size4 = list.size();
        List<s> list5 = vVar.f27446a;
        int size5 = list5.size();
        StringBuilder sbL2 = androidx.media3.common.d.l(i3, i21, "realtime_tts_gate,status=", ",recordingType=", ",phoneMic=");
        sbL2.append(z12);
        sbL2.append(",firstHopEnded=");
        sbL2.append(z10);
        sbL2.append(",updateCount=");
        androidx.media3.common.d.B(sbL2, size4, ",candidateCount=", size5, ",reason=");
        sbL2.append(vVar.f27447b);
        this.f27451d.e(aiDiagnosticLevel2, sbL2.toString(), "recording_realtime_tts", uVar.f27164a, null);
        while (r1.hasNext()) {
            if (this.f27464s.g(sVar2) instanceof kotlinx.coroutines.channels.i) {
                this.f27451d.e(AiDiagnosticLevel.WARN, d1.m(sVar2.f27437a, "realtime_tts_enqueue_skipped,index=", ",reason=queue_closed"), "recording_realtime_tts", uVar.f27164a, null);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [T, kotlinx.coroutines.x0] */
    public final void l(Function1 function1) {
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = kotlinx.coroutines.D.A(this.f27454g, null, null, new SparkChainRecordingSession$launchChild$1(function1, this, ref$ObjectRef, null), 3);
        ConcurrentHashMap.KeySetView childJobs = this.f27467v;
        kotlin.jvm.internal.h.f(childJobs, "childJobs");
        T t3 = ref$ObjectRef.element;
        if (t3 != 0) {
            childJobs.add((InterfaceC2117g0) t3);
        } else {
            kotlin.jvm.internal.h.n("job");
            throw null;
        }
    }

    public final void m(InterfaceC1473v interfaceC1473v) {
        kotlinx.coroutines.D.A(this.f27454g, null, null, new SparkChainRecordingSession$scheduleFailure$1(this, interfaceC1473v, null), 3);
    }
}

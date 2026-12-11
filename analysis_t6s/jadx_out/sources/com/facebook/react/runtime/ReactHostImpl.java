package com.facebook.react.runtime;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.appcompat.widget.d1;
import com.airbnb.lottie.CallableC1028d;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.facebook.react.MemoryPressureRouter;
import com.facebook.react.ReactHost;
import com.facebook.react.ReactInstanceEventListener;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.JSBundleLoader;
import com.facebook.react.bridge.JavaScriptContextHolder;
import com.facebook.react.bridge.MemoryPressureListener;
import com.facebook.react.bridge.NativeArray;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.RuntimeExecutor;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.queue.ReactQueueConfiguration;
import com.facebook.react.common.LifecycleState;
import com.facebook.react.common.build.ReactBuildConfig;
import com.facebook.react.devsupport.DefaultDevSupportManagerFactory;
import com.facebook.react.devsupport.DevServerHelper;
import com.facebook.react.devsupport.DevSupportManagerBase;
import com.facebook.react.devsupport.DevSupportManagerFactory;
import com.facebook.react.devsupport.InspectorFlags;
import com.facebook.react.devsupport.inspector.InspectorNetworkHelper;
import com.facebook.react.devsupport.inspector.InspectorNetworkRequestListener;
import com.facebook.react.devsupport.interfaces.BundleLoadCallback;
import com.facebook.react.devsupport.interfaces.DevSupportManager;
import com.facebook.react.fabric.ComponentFactory;
import com.facebook.react.fabric.FabricUIManager;
import com.facebook.react.interfaces.TaskInterface;
import com.facebook.react.interfaces.fabric.ReactSurface;
import com.facebook.react.internal.featureflags.ReactNativeFeatureFlags;
import com.facebook.react.internal.featureflags.ReactNativeNewArchitectureFeatureFlags;
import com.facebook.react.modules.appearance.AppearanceModule;
import com.facebook.react.modules.core.DefaultHardwareBackBtnHandler;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.facebook.react.modules.systeminfo.AndroidInfoHelpers;
import com.facebook.react.runtime.internal.bolts.Continuation;
import com.facebook.react.runtime.internal.bolts.Task;
import com.facebook.react.runtime.internal.bolts.TaskCompletionSource;
import com.facebook.react.turbomodule.core.interfaces.CallInvokerHolder;
import com.facebook.react.uimanager.DisplayMetricsHolder;
import com.facebook.react.uimanager.UIManagerModule;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.uimanager.events.BlackHoleEventDispatcher;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.views.imagehelper.ResourceDrawableIdHelper;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@p133k3.a
@Metadata(d1 = {"\u0000¢\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\t\b\u0007\u0018\u0000 µ\u00022\u00020\u0001:\u0004¶\u0002µ\u0002BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011B1\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0013J\u0015\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0019\u001a\u00020\u0018H\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0019\u001a\u00020\u0018H\u0000¢\u0006\u0004\b\u001d\u0010\u001bJ\u001d\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0019\u001a\u00020\u0018H\u0000¢\u0006\u0004\b\u001f\u0010\u001bJ#\u0010&\u001a\u00020%2\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010$\u001a\u0004\u0018\u00010#H\u0017¢\u0006\u0004\b&\u0010'J\u0019\u0010&\u001a\u00020%2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0017¢\u0006\u0004\b&\u0010(J\u0019\u0010)\u001a\u00020%2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0017¢\u0006\u0004\b)\u0010(J\u0019\u0010*\u001a\u00020%2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0017¢\u0006\u0004\b*\u0010(J\u000f\u0010*\u001a\u00020%H\u0017¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020%H\u0017¢\u0006\u0004\b,\u0010+J\u0019\u0010,\u001a\u00020%2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0017¢\u0006\u0004\b,\u0010(J)\u00102\u001a\u0002012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010.\u001a\u00020-2\b\u00100\u001a\u0004\u0018\u00010/H\u0016¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u000bH\u0017¢\u0006\u0004\b4\u00105J\u0017\u00108\u001a\u00020%2\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020%2\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\b:\u00109J\u001d\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010;\u001a\u00020-H\u0016¢\u0006\u0004\b<\u0010=JA\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010;\u001a\u00020-2\u000e\u0010@\u001a\n\u0018\u00010>j\u0004\u0018\u0001`?2\u0012\u0010B\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020%0AH\u0016¢\u0006\u0004\bC\u0010DJ-\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010;\u001a\u00020-2\u000e\u0010@\u001a\n\u0018\u00010>j\u0004\u0018\u0001`?H\u0016¢\u0006\u0004\bC\u0010EJ'\u0010L\u001a\u00020\u000b\"\b\b\u0000\u0010G*\u00020F2\f\u0010I\u001a\b\u0012\u0004\u0012\u00028\u00000HH\u0000¢\u0006\u0004\bJ\u0010KJ)\u0010O\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010G*\u00020F2\f\u0010I\u001a\b\u0012\u0004\u0012\u00028\u00000HH\u0000¢\u0006\u0004\bM\u0010NJ\u0019\u0010O\u001a\u0004\u0018\u00010F2\u0006\u0010P\u001a\u00020-H\u0000¢\u0006\u0004\bM\u0010QJ1\u0010W\u001a\u00020%2\u0006\u0010\"\u001a\u00020!2\u0006\u0010S\u001a\u00020R2\u0006\u0010T\u001a\u00020R2\b\u0010V\u001a\u0004\u0018\u00010UH\u0017¢\u0006\u0004\bW\u0010XJ\u0017\u0010Z\u001a\u00020%2\u0006\u0010Y\u001a\u00020\u000bH\u0017¢\u0006\u0004\bZ\u0010[J\u0017\u0010]\u001a\u00020%2\u0006\u0010\\\u001a\u00020UH\u0017¢\u0006\u0004\b]\u0010^J\u0017\u0010_\u001a\u00020%2\u0006\u0010\u0003\u001a\u00020\u0002H\u0017¢\u0006\u0004\b_\u0010`J\u001d\u0010f\u001a\b\u0012\u0004\u0012\u00020\u000b0c2\u0006\u0010b\u001a\u00020aH\u0000¢\u0006\u0004\bd\u0010eJ/\u0010m\u001a\b\u0012\u0004\u0012\u00020\u000b0c2\u0006\u0010g\u001a\u00020R2\u0006\u0010h\u001a\u00020-2\b\u0010j\u001a\u0004\u0018\u00010iH\u0000¢\u0006\u0004\bk\u0010lJ\u001b\u0010q\u001a\u00020%2\n\u0010n\u001a\u00060>j\u0002`?H\u0000¢\u0006\u0004\bo\u0010pJ-\u0010w\u001a\b\u0012\u0004\u0012\u00020\u000b0c2\u0006\u0010.\u001a\u00020-2\u0006\u0010r\u001a\u00020-2\u0006\u0010t\u001a\u00020sH\u0000¢\u0006\u0004\bu\u0010vJ\u0017\u0010z\u001a\u00020%2\u0006\u0010\u0019\u001a\u00020\u0018H\u0000¢\u0006\u0004\bx\u0010yJ\u0017\u0010|\u001a\u00020%2\u0006\u0010\u0019\u001a\u00020\u0018H\u0000¢\u0006\u0004\b{\u0010yJ\u0017\u0010\u007f\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0018H\u0000¢\u0006\u0004\b}\u0010~J\u001a\u0010\u0082\u0001\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020-H\u0000¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\"\u0010\u0085\u0001\u001a\u00020%2\u000e\u0010\u0084\u0001\u001a\t\u0012\u0004\u0012\u00020%0\u0083\u0001H\u0016¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\"\u0010\u0087\u0001\u001a\u00020%2\u000e\u0010\u0084\u0001\u001a\t\u0012\u0004\u0012\u00020%0\u0083\u0001H\u0016¢\u0006\u0006\b\u0087\u0001\u0010\u0086\u0001J\u0015\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u0088\u0001H\u0000¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u001e\u0010\u0090\u0001\u001a\u00020%2\n\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u008c\u0001H\u0001¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J\u0011\u0010\u0091\u0001\u001a\u00020%H\u0016¢\u0006\u0005\b\u0091\u0001\u0010+J\u001a\u0010\u0093\u0001\u001a\u00020%2\u0007\u0010\u0092\u0001\u001a\u00020\u000bH\u0002¢\u0006\u0005\b\u0093\u0001\u0010[J\u001d\u0010\u0095\u0001\u001a\u00020%2\t\u0010\u0094\u0001\u001a\u0004\u0018\u00010-H\u0003¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J$\u0010\u0099\u0001\u001a\u00020%2\u0007\u0010\u0097\u0001\u001a\u00020-2\u0007\u00107\u001a\u00030\u0098\u0001H\u0003¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J\u001d\u0010\u009c\u0001\u001a\u00030\u009b\u00012\b\u0010\u008d\u0001\u001a\u00030\u008c\u0001H\u0002¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J\u0018\u0010\u009e\u0001\u001a\b\u0012\u0004\u0012\u00020\u00150cH\u0003¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001J\u001e\u0010¢\u0001\u001a\u00020%2\n\u0010¡\u0001\u001a\u0005\u0018\u00010 \u0001H\u0003¢\u0006\u0006\b¢\u0001\u0010£\u0001J2\u0010§\u0001\u001a\u00020%2\u0007\u0010¤\u0001\u001a\u00020-2\u0007\u0010\u0094\u0001\u001a\u00020-2\f\b\u0002\u0010¦\u0001\u001a\u0005\u0018\u00010¥\u0001H\u0002¢\u0006\u0006\b§\u0001\u0010¨\u0001JB\u0010«\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0c2\u0007\u0010¤\u0001\u001a\u00020-2\t\b\u0002\u0010©\u0001\u001a\u00020\b2\u0014\u0010ª\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u008c\u0001\u0012\u0004\u0012\u00020%0AH\u0002¢\u0006\u0006\b«\u0001\u0010¬\u0001JB\u0010\u00ad\u0001\u001a\b\u0012\u0004\u0012\u00020\u00150c2\u0007\u0010¤\u0001\u001a\u00020-2\t\b\u0002\u0010©\u0001\u001a\u00020\b2\u0014\u0010ª\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u008c\u0001\u0012\u0004\u0012\u00020%0AH\u0002¢\u0006\u0006\b\u00ad\u0001\u0010¬\u0001J\u0013\u0010¯\u0001\u001a\u00030®\u0001H\u0002¢\u0006\u0006\b¯\u0001\u0010°\u0001J\u0019\u0010±\u0001\u001a\t\u0012\u0005\u0012\u00030\u008c\u00010cH\u0002¢\u0006\u0006\b±\u0001\u0010\u009f\u0001J\u0019\u0010²\u0001\u001a\t\u0012\u0005\u0012\u00030\u008c\u00010cH\u0003¢\u0006\u0006\b²\u0001\u0010\u009f\u0001J+\u0010µ\u0001\u001a\t\u0012\u0005\u0012\u00030\u008c\u00010c2\u0007\u0010³\u0001\u001a\u00020R2\u0007\u0010´\u0001\u001a\u00020RH\u0003¢\u0006\u0006\bµ\u0001\u0010¶\u0001J\u0019\u0010·\u0001\u001a\t\u0012\u0005\u0012\u00030\u008c\u00010cH\u0003¢\u0006\u0006\b·\u0001\u0010\u009f\u0001J\u0018\u0010¸\u0001\u001a\b\u0012\u0004\u0012\u00020a0cH\u0002¢\u0006\u0006\b¸\u0001\u0010\u009f\u0001J$\u0010º\u0001\u001a\u00020%2\u0007\u0010¹\u0001\u001a\u00020-2\u0007\u0010\u0094\u0001\u001a\u00020-H\u0002¢\u0006\u0006\bº\u0001\u0010»\u0001J\u001b\u0010º\u0001\u001a\u00020%2\u0007\u0010¹\u0001\u001a\u00020-H\u0002¢\u0006\u0006\bº\u0001\u0010\u0096\u0001J%\u0010¼\u0001\u001a\u00020%2\u0007\u0010¹\u0001\u001a\u00020-2\b\u0010\u008d\u0001\u001a\u00030\u008c\u0001H\u0002¢\u0006\u0006\b¼\u0001\u0010½\u0001J%\u0010¾\u0001\u001a\u00020%2\u0007\u0010¹\u0001\u001a\u00020-2\b\u0010\u008d\u0001\u001a\u00030\u008c\u0001H\u0002¢\u0006\u0006\b¾\u0001\u0010½\u0001JI\u0010Á\u0001\u001a\u001f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u008c\u00010c\u0012\u0004\u0012\u00020-\u0012\u0007\u0012\u0005\u0018\u00010\u008c\u00010À\u00012\u0007\u0010¿\u0001\u001a\u00020-2\u0007\u0010¹\u0001\u001a\u00020-2\u0006\u0010;\u001a\u00020-H\u0002¢\u0006\u0006\bÁ\u0001\u0010Â\u0001J!\u0010Ã\u0001\u001a\t\u0012\u0005\u0012\u00030\u008c\u00010c2\u0006\u0010;\u001a\u00020-H\u0003¢\u0006\u0006\bÃ\u0001\u0010Ä\u0001J0\u0010Å\u0001\u001a\b\u0012\u0004\u0012\u00020\u00150c2\u0006\u0010;\u001a\u00020-2\u000e\u0010@\u001a\n\u0018\u00010>j\u0004\u0018\u0001`?H\u0003¢\u0006\u0006\bÅ\u0001\u0010Æ\u0001R\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0003\u0010Ç\u0001R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0005\u0010È\u0001R\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010É\u0001R\u0015\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\t\u0010Ê\u0001R\u0015\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\n\u0010Ê\u0001R\u0015\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\f\u0010Ë\u0001R\u0015\u0010\r\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\r\u0010Ë\u0001R\u0018\u0010Í\u0001\u001a\u00030Ì\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÍ\u0001\u0010Î\u0001R \u0010Ð\u0001\u001a\u00030Ï\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bÐ\u0001\u0010Ñ\u0001\u001a\u0006\bÒ\u0001\u0010Ó\u0001R \u0010Õ\u0001\u001a\u00030Ô\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bÕ\u0001\u0010Ö\u0001\u001a\u0006\b×\u0001\u0010Ø\u0001R\u001e\u0010Ú\u0001\u001a\t\u0012\u0004\u0012\u00020\u00180Ù\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÚ\u0001\u0010Û\u0001R%\u0010Ý\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u008c\u00010c0Ü\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÝ\u0001\u0010Þ\u0001R\u001c\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u008c\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0001\u0010ß\u0001R\u001f\u0010à\u0001\u001a\n\u0012\u0005\u0012\u00030®\u00010Ü\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bà\u0001\u0010Þ\u0001R\u001e\u0010\"\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010!0á\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\"\u0010â\u0001R9\u0010å\u0001\u001a$\u0012\u001f\u0012\u001d\u0012\u0006\u0012\u0004\u0018\u00010! ä\u0001*\r\u0012\u0006\u0012\u0004\u0018\u00010!\u0018\u00010ã\u00010ã\u00010á\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bå\u0001\u0010â\u0001R\u0018\u0010ç\u0001\u001a\u00030æ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bç\u0001\u0010è\u0001R\u0018\u0010ê\u0001\u001a\u00030é\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bê\u0001\u0010ë\u0001R\u0017\u0010ì\u0001\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bì\u0001\u0010í\u0001R\u001c\u0010î\u0001\u001a\u0005\u0018\u00010\u009b\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bî\u0001\u0010ï\u0001R\u001b\u0010ð\u0001\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bð\u0001\u0010ñ\u0001R\u001e\u0010ó\u0001\u001a\t\u0012\u0004\u0012\u0002060ò\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bó\u0001\u0010ô\u0001R%\u0010õ\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020%0\u0083\u00010ò\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bõ\u0001\u0010ô\u0001R,\u0010ö\u0001\u001a\u0005\u0018\u00010\u0088\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bö\u0001\u0010÷\u0001\u001a\u0006\bø\u0001\u0010\u008a\u0001\"\u0006\bù\u0001\u0010ú\u0001R\u0019\u0010û\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bû\u0001\u0010Ë\u0001R!\u0010ü\u0001\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010c8\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\bü\u0001\u0010ý\u0001R\"\u0010þ\u0001\u001a\u000b\u0012\u0005\u0012\u00030\u008c\u0001\u0018\u00010c8\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\bþ\u0001\u0010ý\u0001R!\u0010ÿ\u0001\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010c8\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\bÿ\u0001\u0010ý\u0001R\u0018\u0010\u0083\u0002\u001a\u00030\u0080\u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0081\u0002\u0010\u0082\u0002R\u001a\u0010\u0086\u0002\u001a\u0005\u0018\u00010 \u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0084\u0002\u0010\u0085\u0002R\u0016\u0010\u0088\u0002\u001a\u00020\u000b8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u0087\u0002\u00105R\u001a\u0010\u008c\u0002\u001a\u0005\u0018\u00010\u0089\u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u008a\u0002\u0010\u008b\u0002R,\u0010\u0090\u0002\u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010!8@@BX\u0080\u000e¢\u0006\u000f\u001a\u0006\b\u008d\u0002\u0010\u008e\u0002\"\u0005\b\u008f\u0002\u0010(R\u0019\u0010\u0092\u0002\u001a\u0004\u0018\u00010!8@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0091\u0002\u0010\u008e\u0002R\u0018\u0010\u0096\u0002\u001a\u00030\u0093\u00028@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0094\u0002\u0010\u0095\u0002R\u001a\u0010\u009a\u0002\u001a\u0005\u0018\u00010\u0097\u00028@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0098\u0002\u0010\u0099\u0002R\u001e\u0010\u009e\u0002\u001a\t\u0012\u0004\u0012\u00020F0\u009b\u00028@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u009c\u0002\u0010\u009d\u0002R\u001a\u0010¢\u0002\u001a\u0005\u0018\u00010\u009f\u00028@X\u0080\u0004¢\u0006\b\u001a\u0006\b \u0002\u0010¡\u0002R\u001a\u0010¦\u0002\u001a\u0005\u0018\u00010£\u00028@X\u0080\u0004¢\u0006\b\u001a\u0006\b¤\u0002\u0010¥\u0002R\u001a\u0010ª\u0002\u001a\u0005\u0018\u00010§\u00028@X\u0080\u0004¢\u0006\b\u001a\u0006\b¨\u0002\u0010©\u0002R\u0017\u0010\u00ad\u0002\u001a\u00020#8@X\u0080\u0004¢\u0006\b\u001a\u0006\b«\u0002\u0010¬\u0002R&\u0010±\u0002\u001a\u0011\u0012\u0004\u0012\u00020-\u0012\u0006\u0012\u0004\u0018\u00010-0®\u00028CX\u0082\u0004¢\u0006\b\u001a\u0006\b¯\u0002\u0010°\u0002R\u001d\u0010³\u0002\u001a\b\u0012\u0004\u0012\u00020a0c8BX\u0082\u0004¢\u0006\b\u001a\u0006\b²\u0002\u0010\u009f\u0001R\u001d\u0010´\u0002\u001a\b\u0012\u0004\u0012\u00020\u000b0c8BX\u0082\u0004¢\u0006\b\u001a\u0006\b´\u0002\u0010\u009f\u0001¨\u0006·\u0002"}, d2 = {"Lcom/facebook/react/runtime/ReactHostImpl;", "Lcom/facebook/react/ReactHost;", "Landroid/content/Context;", com.quick.qt.analytics.pro.j.al, "Lcom/facebook/react/runtime/ReactHostDelegate;", "reactHostDelegate", "Lcom/facebook/react/fabric/ComponentFactory;", "componentFactory", "Ljava/util/concurrent/Executor;", "bgExecutor", "uiExecutor", "", "allowPackagerServerAccess", "useDevSupport", "Lcom/facebook/react/devsupport/DevSupportManagerFactory;", "devSupportManagerFactory", "<init>", "(Landroid/content/Context;Lcom/facebook/react/runtime/ReactHostDelegate;Lcom/facebook/react/fabric/ComponentFactory;Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;ZZLcom/facebook/react/devsupport/DevSupportManagerFactory;)V", "delegate", "(Landroid/content/Context;Lcom/facebook/react/runtime/ReactHostDelegate;Lcom/facebook/react/fabric/ComponentFactory;ZZ)V", "Lcom/facebook/react/interfaces/TaskInterface;", "Ljava/lang/Void;", "start", "()Lcom/facebook/react/interfaces/TaskInterface;", "Lcom/facebook/react/runtime/ReactSurfaceImpl;", "surface", "prerenderSurface$ReactAndroid_release", "(Lcom/facebook/react/runtime/ReactSurfaceImpl;)Lcom/facebook/react/interfaces/TaskInterface;", "prerenderSurface", "startSurface$ReactAndroid_release", "startSurface", "stopSurface$ReactAndroid_release", "stopSurface", "Landroid/app/Activity;", "activity", "Lcom/facebook/react/modules/core/DefaultHardwareBackBtnHandler;", "defaultBackButtonImpl", "Lkotlin/m;", "onHostResume", "(Landroid/app/Activity;Lcom/facebook/react/modules/core/DefaultHardwareBackBtnHandler;)V", "(Landroid/app/Activity;)V", "onHostLeaveHint", "onHostPause", "()V", "onHostDestroy", "", "moduleName", "Landroid/os/Bundle;", "initialProps", "Lcom/facebook/react/interfaces/fabric/ReactSurface;", "createSurface", "(Landroid/content/Context;Ljava/lang/String;Landroid/os/Bundle;)Lcom/facebook/react/interfaces/fabric/ReactSurface;", "onBackPressed", "()Z", "Lcom/facebook/react/ReactInstanceEventListener;", "listener", "addReactInstanceEventListener", "(Lcom/facebook/react/ReactInstanceEventListener;)V", "removeReactInstanceEventListener", "reason", "reload", "(Ljava/lang/String;)Lcom/facebook/react/interfaces/TaskInterface;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "ex", "Lkotlin/Function1;", "onDestroyFinished", "destroy", "(Ljava/lang/String;Ljava/lang/Exception;Lkotlin/jvm/functions/Function1;)Lcom/facebook/react/interfaces/TaskInterface;", "(Ljava/lang/String;Ljava/lang/Exception;)Lcom/facebook/react/interfaces/TaskInterface;", "Lcom/facebook/react/bridge/NativeModule;", "T", "Ljava/lang/Class;", "nativeModuleInterface", "hasNativeModule$ReactAndroid_release", "(Ljava/lang/Class;)Z", "hasNativeModule", "getNativeModule$ReactAndroid_release", "(Ljava/lang/Class;)Lcom/facebook/react/bridge/NativeModule;", "getNativeModule", "nativeModuleName", "(Ljava/lang/String;)Lcom/facebook/react/bridge/NativeModule;", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(Landroid/app/Activity;IILandroid/content/Intent;)V", "hasFocus", "onWindowFocusChange", "(Z)V", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "onConfigurationChanged", "(Landroid/content/Context;)V", "Lcom/facebook/react/bridge/JSBundleLoader;", "bundleLoader", "Lcom/facebook/react/runtime/internal/bolts/Task;", "loadBundle$ReactAndroid_release", "(Lcom/facebook/react/bridge/JSBundleLoader;)Lcom/facebook/react/runtime/internal/bolts/Task;", "loadBundle", "segmentId", "path", "Lcom/facebook/react/bridge/Callback;", "callback", "registerSegment$ReactAndroid_release", "(ILjava/lang/String;Lcom/facebook/react/bridge/Callback;)Lcom/facebook/react/runtime/internal/bolts/Task;", "registerSegment", "e", "handleHostException$ReactAndroid_release", "(Ljava/lang/Exception;)V", "handleHostException", "methodName", "Lcom/facebook/react/bridge/NativeArray;", "args", "callFunctionOnModule$ReactAndroid_release", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/NativeArray;)Lcom/facebook/react/runtime/internal/bolts/Task;", "callFunctionOnModule", "attachSurface$ReactAndroid_release", "(Lcom/facebook/react/runtime/ReactSurfaceImpl;)V", "attachSurface", "detachSurface$ReactAndroid_release", "detachSurface", "isSurfaceAttached$ReactAndroid_release", "(Lcom/facebook/react/runtime/ReactSurfaceImpl;)Z", "isSurfaceAttached", "isSurfaceWithModuleNameAttached$ReactAndroid_release", "(Ljava/lang/String;)Z", "isSurfaceWithModuleNameAttached", "Lkotlin/Function0;", "onBeforeDestroy", "addBeforeDestroyListener", "(Ldc/a;)V", "removeBeforeDestroyListener", "Lcom/facebook/react/runtime/ReactHostInspectorTarget;", "getOrCreateReactHostInspectorTarget$ReactAndroid_release", "()Lcom/facebook/react/runtime/ReactHostInspectorTarget;", "getOrCreateReactHostInspectorTarget", "Lcom/facebook/react/runtime/ReactInstance;", "reactInstance", "unregisterInstanceFromInspector$ReactAndroid_release", "(Lcom/facebook/react/runtime/ReactInstance;)V", "unregisterInstanceFromInspector", "invalidate", ViewProps.ENABLED, "maybeEnableDevSupport", "message", "setPausedInDebuggerMessage", "(Ljava/lang/String;)V", "url", "Lcom/facebook/react/devsupport/inspector/InspectorNetworkRequestListener;", "loadNetworkResource", "(Ljava/lang/String;Lcom/facebook/react/devsupport/inspector/InspectorNetworkRequestListener;)V", "Lcom/facebook/react/bridge/MemoryPressureListener;", "createMemoryPressureListener", "(Lcom/facebook/react/runtime/ReactInstance;)Lcom/facebook/react/bridge/MemoryPressureListener;", "getOrCreateStartTask", "()Lcom/facebook/react/runtime/internal/bolts/Task;", "Lcom/facebook/react/bridge/ReactContext;", "currentContext", "moveToHostDestroy", "(Lcom/facebook/react/bridge/ReactContext;)V", "callingMethod", "", "throwable", "raiseSoftException", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "executor", "runnable", "callWithExistingReactInstance", "(Ljava/lang/String;Ljava/util/concurrent/Executor;Lkotlin/jvm/functions/Function1;)Lcom/facebook/react/runtime/internal/bolts/Task;", "callAfterGetOrCreateReactInstance", "Lcom/facebook/react/runtime/BridgelessReactContext;", "getOrCreateReactContext", "()Lcom/facebook/react/runtime/BridgelessReactContext;", "getOrCreateReactInstance", "waitThenCallGetOrCreateReactInstanceTask", "tryNum", "maxTries", "waitThenCallGetOrCreateReactInstanceTaskWithRetries", "(II)Lcom/facebook/react/runtime/internal/bolts/Task;", "getOrCreateReactInstanceTask", "loadJSBundleFromMetro", "method", "log", "(Ljava/lang/String;Ljava/lang/String;)V", "stopAttachedSurfaces", "(Ljava/lang/String;Lcom/facebook/react/runtime/ReactInstance;)V", "startAttachedSurfaces", "tag", "Lkotlin/Function2;", "createReactInstanceUnwrapper", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lkotlin/jvm/functions/Function2;", "getOrCreateReloadTask", "(Ljava/lang/String;)Lcom/facebook/react/runtime/internal/bolts/Task;", "getOrCreateDestroyTask", "(Ljava/lang/String;Ljava/lang/Exception;)Lcom/facebook/react/runtime/internal/bolts/Task;", "Landroid/content/Context;", "Lcom/facebook/react/runtime/ReactHostDelegate;", "Lcom/facebook/react/fabric/ComponentFactory;", "Ljava/util/concurrent/Executor;", "Z", "Lcom/facebook/react/runtime/ReactHostImplDevHelper;", "reactHostImplDevHelper", "Lcom/facebook/react/runtime/ReactHostImplDevHelper;", "Lcom/facebook/react/devsupport/interfaces/DevSupportManager;", "devSupportManager", "Lcom/facebook/react/devsupport/interfaces/DevSupportManager;", "getDevSupportManager", "()Lcom/facebook/react/devsupport/interfaces/DevSupportManager;", "Lcom/facebook/react/MemoryPressureRouter;", "memoryPressureRouter", "Lcom/facebook/react/MemoryPressureRouter;", "getMemoryPressureRouter", "()Lcom/facebook/react/MemoryPressureRouter;", "", "attachedSurfaces", "Ljava/util/Set;", "Lcom/facebook/react/runtime/BridgelessAtomicRef;", "createReactInstanceTaskRef", "Lcom/facebook/react/runtime/BridgelessAtomicRef;", "Lcom/facebook/react/runtime/ReactInstance;", "bridgelessReactContextRef", "Ljava/util/concurrent/atomic/AtomicReference;", "Ljava/util/concurrent/atomic/AtomicReference;", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "lastUsedActivityRef", "Lcom/facebook/react/runtime/BridgelessReactStateTracker;", "bridgelessReactStateTracker", "Lcom/facebook/react/runtime/BridgelessReactStateTracker;", "Lcom/facebook/react/runtime/ReactLifecycleStateManager;", "reactLifecycleStateManager", "Lcom/facebook/react/runtime/ReactLifecycleStateManager;", "id", "I", "memoryPressureListener", "Lcom/facebook/react/bridge/MemoryPressureListener;", "defaultHardwareBackBtnHandler", "Lcom/facebook/react/modules/core/DefaultHardwareBackBtnHandler;", "", "reactInstanceEventListeners", "Ljava/util/List;", "beforeDestroyListeners", "reactHostInspectorTarget", "Lcom/facebook/react/runtime/ReactHostInspectorTarget;", "getReactHostInspectorTarget$ReactAndroid_release", "setReactHostInspectorTarget$ReactAndroid_release", "(Lcom/facebook/react/runtime/ReactHostInspectorTarget;)V", "hostInvalidated", "startTask", "Lcom/facebook/react/runtime/internal/bolts/Task;", "reloadTask", "destroyTask", "Lcom/facebook/react/common/LifecycleState;", "getLifecycleState", "()Lcom/facebook/react/common/LifecycleState;", "lifecycleState", "getCurrentReactContext", "()Lcom/facebook/react/bridge/ReactContext;", "currentReactContext", "isInstanceInitialized$ReactAndroid_release", "isInstanceInitialized", "Lcom/facebook/react/bridge/queue/ReactQueueConfiguration;", "getReactQueueConfiguration", "()Lcom/facebook/react/bridge/queue/ReactQueueConfiguration;", "reactQueueConfiguration", "getCurrentActivity$ReactAndroid_release", "()Landroid/app/Activity;", "setCurrentActivity", "currentActivity", "getLastUsedActivity$ReactAndroid_release", "lastUsedActivity", "Lcom/facebook/react/uimanager/events/EventDispatcher;", "getEventDispatcher$ReactAndroid_release", "()Lcom/facebook/react/uimanager/events/EventDispatcher;", "eventDispatcher", "Lcom/facebook/react/fabric/FabricUIManager;", "getUiManager$ReactAndroid_release", "()Lcom/facebook/react/fabric/FabricUIManager;", "uiManager", "", "getNativeModules$ReactAndroid_release", "()Ljava/util/Collection;", "nativeModules", "Lcom/facebook/react/bridge/RuntimeExecutor;", "getRuntimeExecutor$ReactAndroid_release", "()Lcom/facebook/react/bridge/RuntimeExecutor;", "runtimeExecutor", "Lcom/facebook/react/turbomodule/core/interfaces/CallInvokerHolder;", "getJsCallInvokerHolder$ReactAndroid_release", "()Lcom/facebook/react/turbomodule/core/interfaces/CallInvokerHolder;", "jsCallInvokerHolder", "Lcom/facebook/react/bridge/JavaScriptContextHolder;", "getJavaScriptContextHolder$ReactAndroid_release", "()Lcom/facebook/react/bridge/JavaScriptContextHolder;", "javaScriptContextHolder", "getDefaultBackButtonHandler$ReactAndroid_release", "()Lcom/facebook/react/modules/core/DefaultHardwareBackBtnHandler;", "defaultBackButtonHandler", "", "getHostMetadata", "()Ljava/util/Map;", "hostMetadata", "getJsBundleLoader", "jsBundleLoader", "isMetroRunning", "Companion", "CreationResult", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReactHostImpl implements ReactHost {
    private static final int BRIDGELESS_MARKER_INSTANCE_KEY = 1;
    private static final String TAG = "ReactHost";
    private final AtomicReference<Activity> activity;
    private final boolean allowPackagerServerAccess;
    private final Set<ReactSurfaceImpl> attachedSurfaces;
    private final List<p051dc.a> beforeDestroyListeners;
    private final Executor bgExecutor;
    private final BridgelessAtomicRef<BridgelessReactContext> bridgelessReactContextRef;
    private final BridgelessReactStateTracker bridgelessReactStateTracker;
    private final ComponentFactory componentFactory;
    private final Context context;
    private final BridgelessAtomicRef<Task<ReactInstance>> createReactInstanceTaskRef;
    private DefaultHardwareBackBtnHandler defaultHardwareBackBtnHandler;
    private Task<Void> destroyTask;
    private final DevSupportManager devSupportManager;
    private volatile boolean hostInvalidated;
    private final int id;
    private final AtomicReference<WeakReference<Activity>> lastUsedActivityRef;
    private MemoryPressureListener memoryPressureListener;
    private final MemoryPressureRouter memoryPressureRouter;
    private final ReactHostDelegate reactHostDelegate;
    private final ReactHostImplDevHelper reactHostImplDevHelper;
    private ReactHostInspectorTarget reactHostInspectorTarget;
    private ReactInstance reactInstance;
    private final List<ReactInstanceEventListener> reactInstanceEventListeners;
    private final ReactLifecycleStateManager reactLifecycleStateManager;
    private Task<ReactInstance> reloadTask;
    private Task<Void> startTask;
    private final Executor uiExecutor;
    private final boolean useDevSupport;
    private static final Companion Companion = new Companion(null);
    private static final AtomicInteger counter = new AtomicInteger(0);

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/facebook/react/runtime/ReactHostImpl$Companion;", "", "<init>", "()V", "TAG", "", "BRIDGELESS_MARKER_INSTANCE_KEY", "", "counter", "Ljava/util/concurrent/atomic/AtomicInteger;", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/facebook/react/runtime/ReactHostImpl$CreationResult;", "", "instance", "Lcom/facebook/react/runtime/ReactInstance;", com.quick.qt.analytics.pro.j.al, "Lcom/facebook/react/bridge/ReactContext;", "isReloading", "", "<init>", "(Lcom/facebook/react/runtime/ReactInstance;Lcom/facebook/react/bridge/ReactContext;Z)V", "getInstance", "()Lcom/facebook/react/runtime/ReactInstance;", "getContext", "()Lcom/facebook/react/bridge/ReactContext;", "()Z", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class CreationResult {
        private final ReactContext context;
        private final ReactInstance instance;
        private final boolean isReloading;

        public CreationResult(ReactInstance instance, ReactContext context, boolean z10) {
            kotlin.jvm.internal.h.g(instance, "instance");
            kotlin.jvm.internal.h.g(context, "context");
            this.instance = instance;
            this.context = context;
            this.isReloading = z10;
        }

        public final ReactContext getContext() {
            return this.context;
        }

        public final ReactInstance getInstance() {
            return this.instance;
        }

        /* JADX INFO: renamed from: isReloading, reason: from getter */
        public final boolean getIsReloading() {
            return this.isReloading;
        }
    }

    public ReactHostImpl(Context context, ReactHostDelegate reactHostDelegate, ComponentFactory componentFactory, Executor bgExecutor, Executor uiExecutor, boolean z10, boolean z11, DevSupportManagerFactory devSupportManagerFactory) {
        kotlin.jvm.internal.h.g(context, "context");
        kotlin.jvm.internal.h.g(reactHostDelegate, "reactHostDelegate");
        kotlin.jvm.internal.h.g(componentFactory, "componentFactory");
        kotlin.jvm.internal.h.g(bgExecutor, "bgExecutor");
        kotlin.jvm.internal.h.g(uiExecutor, "uiExecutor");
        this.context = context;
        this.reactHostDelegate = reactHostDelegate;
        this.componentFactory = componentFactory;
        this.bgExecutor = bgExecutor;
        this.uiExecutor = uiExecutor;
        this.allowPackagerServerAccess = z10;
        this.useDevSupport = z11;
        ReactHostImplDevHelper reactHostImplDevHelper = new ReactHostImplDevHelper(this);
        this.reactHostImplDevHelper = reactHostImplDevHelper;
        DevSupportManagerFactory defaultDevSupportManagerFactory = devSupportManagerFactory == null ? new DefaultDevSupportManagerFactory() : devSupportManagerFactory;
        Context applicationContext = context.getApplicationContext();
        kotlin.jvm.internal.h.f(applicationContext, "getApplicationContext(...)");
        DevSupportManager devSupportManagerCreate = defaultDevSupportManagerFactory.create(applicationContext, reactHostImplDevHelper, reactHostDelegate.getJsMainModulePath(), true, null, null, 2, null, null, null, null, z11);
        if (devSupportManagerCreate instanceof DevSupportManagerBase) {
            ((DevSupportManagerBase) devSupportManagerCreate).setTracingStateProvider$ReactAndroid_release(reactHostImplDevHelper);
        }
        this.devSupportManager = devSupportManagerCreate;
        this.memoryPressureRouter = new MemoryPressureRouter(context);
        this.attachedSurfaces = new HashSet();
        DefaultConstructorMarker defaultConstructorMarker = null;
        this.createReactInstanceTaskRef = new BridgelessAtomicRef<>(Task.INSTANCE.forResult(null));
        this.bridgelessReactContextRef = new BridgelessAtomicRef<>(defaultConstructorMarker, 1, defaultConstructorMarker);
        this.activity = new AtomicReference<>();
        this.lastUsedActivityRef = new AtomicReference<>(new WeakReference(null));
        BridgelessReactStateTracker bridgelessReactStateTracker = new BridgelessReactStateTracker(ReactBuildConfig.DEBUG);
        this.bridgelessReactStateTracker = bridgelessReactStateTracker;
        this.reactLifecycleStateManager = new ReactLifecycleStateManager(bridgelessReactStateTracker);
        this.id = counter.getAndIncrement();
        this.reactInstanceEventListeners = new CopyOnWriteArrayList();
        this.beforeDestroyListeners = new CopyOnWriteArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _get_defaultBackButtonHandler_$lambda$16(ReactHostImpl reactHostImpl) {
        UiThreadUtil.assertOnUiThread();
        DefaultHardwareBackBtnHandler defaultHardwareBackBtnHandler = reactHostImpl.defaultHardwareBackBtnHandler;
        if (defaultHardwareBackBtnHandler != null) {
            defaultHardwareBackBtnHandler.invokeDefaultOnBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _get_isMetroRunning_$lambda$44(ReactHostImpl reactHostImpl, String str, TaskCompletionSource taskCompletionSource, boolean z10) {
        reactHostImpl.log(str, "Async result = " + z10);
        taskCompletionSource.setResult(Boolean.valueOf(z10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task _get_jsBundleLoader_$lambda$43(ReactHostImpl reactHostImpl, Task task) {
        kotlin.jvm.internal.h.g(task, "task");
        Object result = task.getResult();
        if (result != null) {
            return ((Boolean) result).booleanValue() ? reactHostImpl.loadJSBundleFromMetro() : Task.INSTANCE.forResult(reactHostImpl.reactHostDelegate.getJsBundleLoader());
        }
        throw new IllegalStateException("Required value was null.");
    }

    private final Task<Void> callAfterGetOrCreateReactInstance(String callingMethod, Executor executor, Function1 runnable) {
        return getOrCreateReactInstance().onSuccess(new m(this, callingMethod, runnable, 1), executor);
    }

    public static /* synthetic */ Task callAfterGetOrCreateReactInstance$default(ReactHostImpl reactHostImpl, String str, Executor executor, Function1 function1, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            executor = Task.IMMEDIATE_EXECUTOR;
        }
        return reactHostImpl.callAfterGetOrCreateReactInstance(str, executor, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void callAfterGetOrCreateReactInstance$lambda$30(ReactHostImpl reactHostImpl, String str, Function1 function1, Task task) {
        kotlin.jvm.internal.h.g(task, "task");
        ReactInstance reactInstance = (ReactInstance) task.getResult();
        if (reactInstance == null) {
            raiseSoftException$default(reactHostImpl, androidx.compose.foundation.text.o.C("callAfterGetOrCreateReactInstance(", str, ")"), "Execute: reactInstance is null. Dropping work.", null, 4, null);
            return null;
        }
        function1.invoke(reactInstance);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m callFunctionOnModule$lambda$19(String str, String str2, NativeArray nativeArray, ReactInstance reactInstance) {
        kotlin.jvm.internal.h.g(reactInstance, "reactInstance");
        reactInstance.callFunctionOnModule(str, str2, nativeArray);
        return kotlin.m.f33901a;
    }

    private final Task<Boolean> callWithExistingReactInstance(String callingMethod, Executor executor, Function1 runnable) {
        return this.createReactInstanceTaskRef.get().onSuccess(new m(this, callingMethod, runnable, 0), executor);
    }

    public static /* synthetic */ Task callWithExistingReactInstance$default(ReactHostImpl reactHostImpl, String str, Executor executor, Function1 function1, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            executor = Task.IMMEDIATE_EXECUTOR;
        }
        return reactHostImpl.callWithExistingReactInstance(str, executor, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean callWithExistingReactInstance$lambda$29(ReactHostImpl reactHostImpl, String str, Function1 function1, Task task) {
        boolean z10;
        kotlin.jvm.internal.h.g(task, "task");
        ReactInstance reactInstance = (ReactInstance) task.getResult();
        if (reactInstance == null) {
            raiseSoftException$default(reactHostImpl, androidx.compose.foundation.text.o.C("callWithExistingReactInstance(", str, ")"), "Execute: reactInstance is null. Dropping work.", null, 4, null);
            z10 = false;
        } else {
            function1.invoke(reactInstance);
            z10 = true;
        }
        return Boolean.valueOf(z10);
    }

    private final MemoryPressureListener createMemoryPressureListener(ReactInstance reactInstance) {
        final WeakReference weakReference = new WeakReference(reactInstance);
        return new MemoryPressureListener() { // from class: com.facebook.react.runtime.l
            @Override // com.facebook.react.bridge.MemoryPressureListener
            public final void handleMemoryPressure(int i3) {
                ReactHostImpl.createMemoryPressureListener$lambda$13(this.f20357a, weakReference, i3);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createMemoryPressureListener$lambda$13(ReactHostImpl reactHostImpl, WeakReference weakReference, int i3) {
        reactHostImpl.bgExecutor.execute(new E5.h(weakReference, i3, 4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createMemoryPressureListener$lambda$13$lambda$12(WeakReference weakReference, int i3) {
        ReactInstance reactInstance = (ReactInstance) weakReference.get();
        if (reactInstance != null) {
            reactInstance.handleMemoryPressure(i3);
        }
    }

    private final Function2 createReactInstanceUnwrapper(final String tag, final String method, final String reason) {
        return new Function2() { // from class: com.facebook.react.runtime.p
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ReactHostImpl.createReactInstanceUnwrapper$lambda$47(this.f20365a, tag, reason, method, (Task) obj, (String) obj2);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ReactInstance createReactInstanceUnwrapper$lambda$47(ReactHostImpl reactHostImpl, String str, String str2, String str3, Task task, String stage) {
        kotlin.jvm.internal.h.g(task, "task");
        kotlin.jvm.internal.h.g(stage, "stage");
        ReactInstance reactInstance = (ReactInstance) task.getResult();
        ReactInstance reactInstance2 = reactHostImpl.reactInstance;
        String strConcat = "Stage: ".concat(stage);
        String strO = androidx.compose.foundation.text.o.o(str, " reason: ", str2);
        if (task.isFaulted()) {
            Exception error = task.getError();
            if (error == null) {
                throw new IllegalStateException("Required value was null.");
            }
            String strK = D0.c.k("Fault reason: ", error.getMessage());
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append(": ReactInstance task faulted. ");
            sb2.append(strConcat);
            sb2.append(". ");
            sb2.append(strK);
            raiseSoftException$default(reactHostImpl, str3, d1.p(". ", strO, sb2), null, 4, null);
            return reactInstance2;
        }
        if (task.isCancelled()) {
            raiseSoftException$default(reactHostImpl, str3, str + ": ReactInstance task cancelled. " + strConcat + ". " + strO, null, 4, null);
            return reactInstance2;
        }
        if (reactInstance == null) {
            raiseSoftException$default(reactHostImpl, str3, str + ": ReactInstance task returned null. " + strConcat + ". " + strO, null, 4, null);
            return reactInstance2;
        }
        if (reactInstance2 != null && !reactInstance.equals(reactInstance2)) {
            raiseSoftException$default(reactHostImpl, str3, str + ": Detected two different ReactInstances. Returning old. " + strConcat + ". " + strO, null, 4, null);
        }
        return reactInstance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task destroy$lambda$11(ReactHostImpl reactHostImpl, String str, Exception exc) {
        Task<ReactInstance> task = reactHostImpl.reloadTask;
        if (task == null) {
            return reactHostImpl.getOrCreateDestroyTask(str, exc);
        }
        reactHostImpl.log("destroy()", "Reloading React Native. Waiting for reload to finish before destroying React Native.");
        return task.continueWithTask(new m(reactHostImpl, str, exc, 2), reactHostImpl.bgExecutor);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task destroy$lambda$11$lambda$10(ReactHostImpl reactHostImpl, String str, Exception exc, Task it) {
        kotlin.jvm.internal.h.g(it, "it");
        return reactHostImpl.getOrCreateDestroyTask(str, exc);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void destroy$lambda$9(Function1 function1, Task task) {
        kotlin.jvm.internal.h.g(task, "task");
        function1.invoke(Boolean.valueOf(task.isCompleted() && !task.isFaulted()));
        return null;
    }

    @p133k3.a
    private final Map<String, String> getHostMetadata() {
        return AndroidInfoHelpers.getInspectorHostMetadata(this.context);
    }

    private final Task<JSBundleLoader> getJsBundleLoader() {
        log("getJSBundleLoader()");
        if (this.useDevSupport && this.allowPackagerServerAccess) {
            return isMetroRunning().onSuccessTask(new d(this, 0), this.bgExecutor);
        }
        if (ReactBuildConfig.DEBUG) {
            p252u2.a.a(TAG, "Packager server access is disabled in this environment");
        }
        try {
            return Task.INSTANCE.forResult(this.reactHostDelegate.getJsBundleLoader());
        } catch (Exception e10) {
            return Task.INSTANCE.forError(e10);
        }
    }

    private final Task<Void> getOrCreateDestroyTask(String reason, Exception ex) {
        log("getOrCreateDestroyTask()");
        raiseSoftException("getOrCreateDestroyTask()", reason, ex);
        Task<Void> task = this.destroyTask;
        if (task != null) {
            return task;
        }
        Function2 function2CreateReactInstanceUnwrapper = createReactInstanceUnwrapper("Destroy", "getOrCreateDestroyTask()", reason);
        log("getOrCreateDestroyTask()", "Resetting createReactInstance task ref");
        Task<Void> taskContinueWith$default = Task.continueWith$default(this.createReactInstanceTaskRef.getAndReset().continueWithTask(new g(this, function2CreateReactInstanceUnwrapper, reason, 1), this.uiExecutor).continueWithTask(new h(function2CreateReactInstanceUnwrapper, this, 4), this.bgExecutor).continueWithTask(new g(function2CreateReactInstanceUnwrapper, this, reason), this.uiExecutor).continueWithTask(new h(function2CreateReactInstanceUnwrapper, this, 5), this.bgExecutor), new i(this, reason, 2), null, 2, null);
        this.destroyTask = taskContinueWith$default;
        return taskContinueWith$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task getOrCreateDestroyTask$lambda$58(ReactHostImpl reactHostImpl, String str, Function2 function2, String str2, Task task) {
        ReactHostImpl reactHostImpl2;
        String str3;
        kotlin.jvm.internal.h.g(task, "task");
        reactHostImpl.log(str, "Starting React Native destruction");
        ReactInstance reactInstance = (ReactInstance) function2.invoke(task, "1: Starting destroy");
        reactHostImpl.unregisterInstanceFromInspector$ReactAndroid_release(reactInstance);
        if (reactHostImpl.hostInvalidated) {
            ReactHostInspectorTarget reactHostInspectorTarget = reactHostImpl.reactHostInspectorTarget;
            if (reactHostInspectorTarget != null) {
                reactHostInspectorTarget.close();
            }
            reactHostImpl.reactHostInspectorTarget = null;
        }
        if (reactHostImpl.useDevSupport) {
            reactHostImpl.log(str, "DevSupportManager cleanup");
            reactHostImpl.getDevSupportManager().stopInspector();
        }
        BridgelessReactContext nullable = reactHostImpl.bridgelessReactContextRef.getNullable();
        if (nullable == null) {
            reactHostImpl2 = reactHostImpl;
            str3 = str;
            raiseSoftException$default(reactHostImpl2, str3, D0.c.k("ReactContext is null. Destroy reason: ", str2), null, 4, null);
        } else {
            reactHostImpl2 = reactHostImpl;
            str3 = str;
        }
        reactHostImpl2.log(str3, "Move ReactHost to onHostDestroy()");
        reactHostImpl2.reactLifecycleStateManager.moveToOnHostDestroy(nullable);
        return Task.INSTANCE.forResult(reactInstance);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task getOrCreateDestroyTask$lambda$60(Function2 function2, ReactHostImpl reactHostImpl, String str, Task task) {
        kotlin.jvm.internal.h.g(task, "task");
        ReactInstance reactInstance = (ReactInstance) function2.invoke(task, "2: Stopping surfaces");
        if (reactInstance == null) {
            raiseSoftException$default(reactHostImpl, str, "Skipping surface shutdown: ReactInstance null", null, 4, null);
            return task;
        }
        reactHostImpl.stopAttachedSurfaces(str, reactInstance);
        synchronized (reactHostImpl.attachedSurfaces) {
            reactHostImpl.attachedSurfaces.clear();
        }
        return task;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task getOrCreateDestroyTask$lambda$61(Function2 function2, ReactHostImpl reactHostImpl, String str, String str2, Task task) {
        ReactHostImpl reactHostImpl2;
        String str3;
        kotlin.jvm.internal.h.g(task, "task");
        function2.invoke(task, "3: Destroying ReactContext");
        Iterator<p051dc.a> it = reactHostImpl.beforeDestroyListeners.iterator();
        while (it.hasNext()) {
            it.next().invoke();
        }
        BridgelessReactContext nullable = reactHostImpl.bridgelessReactContextRef.getNullable();
        if (nullable == null) {
            reactHostImpl2 = reactHostImpl;
            str3 = str;
            raiseSoftException$default(reactHostImpl2, str3, D0.c.k("ReactContext is null. Destroy reason: ", str2), null, 4, null);
        } else {
            reactHostImpl2 = reactHostImpl;
            str3 = str;
        }
        reactHostImpl2.log(str3, "Destroying MemoryPressureRouter");
        reactHostImpl2.getMemoryPressureRouter().destroy(reactHostImpl2.context);
        if (nullable != null) {
            reactHostImpl2.log(str3, "Resetting ReactContext ref");
            reactHostImpl2.bridgelessReactContextRef.reset();
            reactHostImpl2.log(str3, "Destroying ReactContext");
            nullable.destroy();
        }
        reactHostImpl2.setCurrentActivity(null);
        ResourceDrawableIdHelper.clear();
        return task;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task getOrCreateDestroyTask$lambda$62(Function2 function2, ReactHostImpl reactHostImpl, String str, Task task) {
        ReactHostImpl reactHostImpl2;
        String str2;
        kotlin.jvm.internal.h.g(task, "task");
        ReactInstance reactInstance = (ReactInstance) function2.invoke(task, "4: Destroying ReactInstance");
        if (reactInstance == null) {
            reactHostImpl2 = reactHostImpl;
            str2 = str;
            raiseSoftException$default(reactHostImpl2, str2, "Skipping ReactInstance.destroy(): ReactInstance null", null, 4, null);
        } else {
            reactHostImpl2 = reactHostImpl;
            str2 = str;
            reactHostImpl2.log(str2, "Resetting ReactInstance ptr");
            reactHostImpl2.reactInstance = null;
            reactHostImpl2.log(str2, "Destroying ReactInstance");
            reactInstance.destroy();
        }
        reactHostImpl2.log(str2, "Resetting start task ref");
        reactHostImpl2.startTask = null;
        reactHostImpl2.log(str2, "Resetting destroy task ref");
        reactHostImpl2.destroyTask = null;
        return task;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void getOrCreateDestroyTask$lambda$63(ReactHostImpl reactHostImpl, String str, String str2, Task task) {
        kotlin.jvm.internal.h.g(task, "task");
        if (task.isFaulted()) {
            Exception error = task.getError();
            if (error == null) {
                throw new IllegalStateException("Required value was null.");
            }
            reactHostImpl.raiseSoftException(str, androidx.media3.common.d.h("React destruction failed. ReactInstance task faulted. Fault reason: ", error.getMessage(), ". Destroy reason: ", str2), task.getError());
        }
        if (!task.isCancelled()) {
            return null;
        }
        raiseSoftException$default(reactHostImpl, str, D0.c.k("React destruction failed. ReactInstance task cancelled. Destroy reason: ", str2), null, 4, null);
        return null;
    }

    private final BridgelessReactContext getOrCreateReactContext() {
        return this.bridgelessReactContextRef.getOrCreate(new c(this, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BridgelessReactContext getOrCreateReactContext$lambda$31(ReactHostImpl reactHostImpl, String str) {
        reactHostImpl.log(str, "Creating BridgelessReactContext");
        return new BridgelessReactContext(reactHostImpl.context, reactHostImpl);
    }

    private final Task<ReactInstance> getOrCreateReactInstance() {
        return Task.INSTANCE.call(new e(this, 0), this.bgExecutor);
    }

    private final Task<ReactInstance> getOrCreateReactInstanceTask() {
        log("getOrCreateReactInstanceTask()");
        return this.createReactInstanceTaskRef.getOrCreate(new c(this, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task getOrCreateReactInstanceTask$lambda$42(ReactHostImpl reactHostImpl, String str) {
        reactHostImpl.log(str, "Start");
        R5.a.g(!reactHostImpl.hostInvalidated, "Cannot start a new ReactInstance on an invalidated ReactHost");
        ReactMarker.logMarker(ReactMarkerConstants.REACT_BRIDGELESS_LOADING_START, 1);
        Task<TContinuationResult> taskOnSuccess = reactHostImpl.getJsBundleLoader().onSuccess(new i(reactHostImpl, str, 3), reactHostImpl.bgExecutor);
        taskOnSuccess.continueWith(new ReactHostImpl$sam$com_facebook_react_runtime_internal_bolts_Continuation$0(new o(1, reactHostImpl, str)), reactHostImpl.uiExecutor);
        return Task.onSuccess$default(taskOnSuccess, new r(0), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CreationResult getOrCreateReactInstanceTask$lambda$42$lambda$38(ReactHostImpl reactHostImpl, String str, Task task) {
        kotlin.jvm.internal.h.g(task, "task");
        Object result = task.getResult();
        if (result == null) {
            throw new IllegalStateException("Required value was null.");
        }
        BridgelessReactContext orCreateReactContext = reactHostImpl.getOrCreateReactContext();
        orCreateReactContext.setJSExceptionHandler(reactHostImpl.getDevSupportManager());
        reactHostImpl.log(str, "Creating ReactInstance");
        ReactInstance reactInstance = new ReactInstance(orCreateReactContext, reactHostImpl.reactHostDelegate, reactHostImpl.componentFactory, reactHostImpl.getDevSupportManager(), new c(reactHostImpl, 2), reactHostImpl.useDevSupport, reactHostImpl.getOrCreateReactHostInspectorTarget$ReactAndroid_release());
        reactHostImpl.reactInstance = reactInstance;
        MemoryPressureListener memoryPressureListenerCreateMemoryPressureListener = reactHostImpl.createMemoryPressureListener(reactInstance);
        reactHostImpl.memoryPressureListener = memoryPressureListenerCreateMemoryPressureListener;
        reactHostImpl.getMemoryPressureRouter().addMemoryPressureListener(memoryPressureListenerCreateMemoryPressureListener);
        reactInstance.initializeEagerTurboModules();
        reactHostImpl.log(str, "Loading JS Bundle");
        reactInstance.loadJSBundle((JSBundleLoader) result);
        reactHostImpl.log(str, "Calling DevSupportManagerBase.onNewReactContextCreated(reactContext)");
        reactHostImpl.getDevSupportManager().onNewReactContextCreated(orCreateReactContext);
        orCreateReactContext.runOnJSQueueThread(new Ha.a(3));
        return new CreationResult(reactInstance, orCreateReactContext, reactHostImpl.reloadTask != null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getOrCreateReactInstanceTask$lambda$42$lambda$38$lambda$36(ReactHostImpl reactHostImpl, Exception e10) {
        kotlin.jvm.internal.h.g(e10, "e");
        reactHostImpl.handleHostException$ReactAndroid_release(e10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getOrCreateReactInstanceTask$lambda$42$lambda$38$lambda$37() {
        ReactMarker.logMarker(ReactMarkerConstants.REACT_BRIDGELESS_LOADING_END, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m getOrCreateReactInstanceTask$lambda$42$lambda$40(ReactHostImpl reactHostImpl, String str, Task task) {
        kotlin.jvm.internal.h.g(task, "task");
        boolean zIsFaulted = task.isFaulted();
        kotlin.m mVar = kotlin.m.f33901a;
        if (zIsFaulted) {
            reactHostImpl.uiExecutor.execute(new A0.a(24, reactHostImpl, task));
            return mVar;
        }
        Object result = task.getResult();
        if (result == null) {
            throw new IllegalStateException("Required value was null.");
        }
        CreationResult creationResult = (CreationResult) result;
        ReactContext context = creationResult.getContext();
        boolean isReloading = creationResult.getIsReloading();
        boolean z10 = reactHostImpl.reactLifecycleStateManager.getState() == LifecycleState.RESUMED;
        if (!isReloading || z10) {
            reactHostImpl.reactLifecycleStateManager.resumeReactContextIfHostResumed(context, reactHostImpl.getCurrentActivity$ReactAndroid_release());
        } else {
            reactHostImpl.reactLifecycleStateManager.moveToOnHostResume(context, reactHostImpl.getCurrentActivity$ReactAndroid_release());
        }
        reactHostImpl.log(str, "Executing ReactInstanceEventListeners");
        Iterator<ReactInstanceEventListener> it = reactHostImpl.reactInstanceEventListeners.iterator();
        while (it.hasNext()) {
            it.next().onReactContextInitialized(context);
        }
        return mVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getOrCreateReactInstanceTask$lambda$42$lambda$40$lambda$39(ReactHostImpl reactHostImpl, Task task) {
        Exception error = task.getError();
        if (error == null) {
            throw new IllegalStateException("Required value was null.");
        }
        reactHostImpl.handleHostException$ReactAndroid_release(error);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ReactInstance getOrCreateReactInstanceTask$lambda$42$lambda$41(Task task) {
        kotlin.jvm.internal.h.g(task, "task");
        Object result = task.getResult();
        if (result != null) {
            return ((CreationResult) result).getInstance();
        }
        throw new IllegalStateException("Required value was null.");
    }

    private final Task<ReactInstance> getOrCreateReloadTask(String reason) {
        log("getOrCreateReloadTask()");
        raiseSoftException$default(this, "getOrCreateReloadTask()", reason, null, 4, null);
        Task<ReactInstance> task = this.reloadTask;
        if (task != null) {
            return task;
        }
        Function2 function2CreateReactInstanceUnwrapper = createReactInstanceUnwrapper("Reload", "getOrCreateReloadTask()", reason);
        log("getOrCreateReloadTask()", "Resetting createReactInstance task ref");
        Task<ReactInstance> taskContinueWithTask = this.createReactInstanceTaskRef.getAndReset().continueWithTask(new g(this, function2CreateReactInstanceUnwrapper, reason, 0), this.uiExecutor).continueWithTask(new h(function2CreateReactInstanceUnwrapper, this, 0), this.bgExecutor).continueWithTask(new h(function2CreateReactInstanceUnwrapper, this, 1), this.uiExecutor).continueWithTask(new h(function2CreateReactInstanceUnwrapper, this, 2), this.bgExecutor).continueWithTask(new h(function2CreateReactInstanceUnwrapper, this, 3), this.bgExecutor).continueWithTask(new i(this, reason, 0), this.bgExecutor);
        this.reloadTask = taskContinueWithTask;
        return taskContinueWithTask;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task getOrCreateReloadTask$lambda$49(ReactHostImpl reactHostImpl, String str, Function2 function2, String str2, Task task) {
        ReactHostImpl reactHostImpl2;
        String str3;
        kotlin.jvm.internal.h.g(task, "task");
        reactHostImpl.log(str, "Starting React Native reload");
        ReactInstance reactInstance = (ReactInstance) function2.invoke(task, "1: Starting reload");
        reactHostImpl.unregisterInstanceFromInspector$ReactAndroid_release(reactInstance);
        BridgelessReactContext nullable = reactHostImpl.bridgelessReactContextRef.getNullable();
        if (nullable == null) {
            reactHostImpl2 = reactHostImpl;
            str3 = str;
            raiseSoftException$default(reactHostImpl2, str3, D0.c.k("ReactContext is null. Reload reason: ", str2), null, 4, null);
        } else {
            reactHostImpl2 = reactHostImpl;
            str3 = str;
        }
        if (nullable != null && reactHostImpl2.reactLifecycleStateManager.getState() == LifecycleState.RESUMED) {
            reactHostImpl2.log(str3, "Calling ReactContext.onHostPause()");
            nullable.onHostPause();
        }
        return Task.INSTANCE.forResult(reactInstance);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task getOrCreateReloadTask$lambda$50(Function2 function2, ReactHostImpl reactHostImpl, String str, Task task) {
        kotlin.jvm.internal.h.g(task, "task");
        ReactInstance reactInstance = (ReactInstance) function2.invoke(task, "2: Surface shutdown");
        if (reactInstance == null) {
            raiseSoftException$default(reactHostImpl, str, "Skipping surface shutdown: ReactInstance null", null, 4, null);
            return task;
        }
        reactHostImpl.stopAttachedSurfaces(str, reactInstance);
        return task;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task getOrCreateReloadTask$lambda$52(Function2 function2, ReactHostImpl reactHostImpl, String str, Task task) {
        kotlin.jvm.internal.h.g(task, "task");
        function2.invoke(task, "3: Destroying ReactContext");
        Iterator<p051dc.a> it = reactHostImpl.beforeDestroyListeners.iterator();
        while (it.hasNext()) {
            it.next().invoke();
        }
        MemoryPressureListener memoryPressureListener = reactHostImpl.memoryPressureListener;
        if (memoryPressureListener != null) {
            reactHostImpl.log(str, "Removing memory pressure listener");
            reactHostImpl.getMemoryPressureRouter().removeMemoryPressureListener(memoryPressureListener);
        }
        BridgelessReactContext nullable = reactHostImpl.bridgelessReactContextRef.getNullable();
        if (nullable != null) {
            reactHostImpl.log(str, "Resetting ReactContext ref");
            reactHostImpl.bridgelessReactContextRef.reset();
            reactHostImpl.log(str, "Destroying ReactContext");
            nullable.destroy();
        }
        if (reactHostImpl.useDevSupport && nullable != null) {
            reactHostImpl.log(str, "Calling DevSupportManager.onReactInstanceDestroyed(reactContext)");
            reactHostImpl.getDevSupportManager().onReactInstanceDestroyed(nullable);
        }
        return task;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task getOrCreateReloadTask$lambda$53(Function2 function2, ReactHostImpl reactHostImpl, String str, Task task) {
        ReactHostImpl reactHostImpl2;
        String str2;
        kotlin.jvm.internal.h.g(task, "task");
        ReactInstance reactInstance = (ReactInstance) function2.invoke(task, "4: Destroying ReactInstance");
        if (reactInstance == null) {
            reactHostImpl2 = reactHostImpl;
            str2 = str;
            raiseSoftException$default(reactHostImpl2, str2, "Skipping ReactInstance.destroy(): ReactInstance null", null, 4, null);
        } else {
            reactHostImpl2 = reactHostImpl;
            str2 = str;
            reactHostImpl2.log(str2, "Resetting ReactInstance ptr");
            reactHostImpl2.reactInstance = null;
            reactHostImpl2.log(str2, "Destroying ReactInstance");
            reactInstance.destroy();
        }
        reactHostImpl2.log(str2, "Resetting start task ref");
        reactHostImpl2.startTask = null;
        return reactHostImpl2.getOrCreateReactInstanceTask();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task getOrCreateReloadTask$lambda$54(Function2 function2, ReactHostImpl reactHostImpl, String str, Task task) {
        kotlin.jvm.internal.h.g(task, "task");
        ReactInstance reactInstance = (ReactInstance) function2.invoke(task, "5: Restarting surfaces");
        if (reactInstance == null) {
            raiseSoftException$default(reactHostImpl, str, "Skipping surface restart: ReactInstance null", null, 4, null);
            return task;
        }
        reactHostImpl.startAttachedSurfaces(str, reactInstance);
        return task;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task getOrCreateReloadTask$lambda$55(ReactHostImpl reactHostImpl, String str, String str2, Task task) {
        ReactHostImpl reactHostImpl2;
        String str3;
        kotlin.jvm.internal.h.g(task, "task");
        if (task.isFaulted()) {
            Exception error = task.getError();
            if (error == null) {
                throw new IllegalStateException("Required value was null.");
            }
            reactHostImpl.raiseSoftException(str, androidx.media3.common.d.h("Error during reload. ReactInstance task faulted. Fault reason: ", error.getMessage(), ". Reload reason: ", str2), task.getError());
        }
        if (task.isCancelled()) {
            reactHostImpl2 = reactHostImpl;
            str3 = str;
            raiseSoftException$default(reactHostImpl2, str3, D0.c.k("Error during reload. ReactInstance task cancelled. Reload reason: ", str2), null, 4, null);
        } else {
            reactHostImpl2 = reactHostImpl;
            str3 = str;
        }
        reactHostImpl2.log(str3, "Resetting reload task ref");
        reactHostImpl2.reloadTask = null;
        return task;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Task<Void> getOrCreateStartTask() {
        Task<Void> task = this.startTask;
        if (task != null) {
            return task;
        }
        log("getOrCreateStartTask()", "Schedule");
        if (ReactBuildConfig.DEBUG) {
            R5.a.g(ReactNativeNewArchitectureFeatureFlags.enableBridgelessArchitecture(), "enableBridgelessArchitecture FeatureFlag must be set to start ReactNative.");
            R5.a.g(ReactNativeNewArchitectureFeatureFlags.enableFabricRenderer(), "enableFabricRenderer FeatureFlag must be set to start ReactNative.");
            R5.a.g(ReactNativeNewArchitectureFeatureFlags.useTurboModules(), "useTurboModules FeatureFlag must be set to start ReactNative.");
        }
        if (ReactBuildConfig.UNSTABLE_ENABLE_MINIFY_LEGACY_ARCHITECTURE) {
            R5.a.g(!ReactNativeNewArchitectureFeatureFlags.useFabricInterop(), "useFabricInterop FeatureFlag must be false when UNSTABLE_ENABLE_MINIFY_LEGACY_ARCHITECTURE == true.");
            R5.a.g(!ReactNativeNewArchitectureFeatureFlags.useTurboModuleInterop(), "useTurboModuleInterop FeatureFlag must be false when UNSTABLE_ENABLE_MINIFY_LEGACY_ARCHITECTURE == true.");
        }
        Task taskContinueWithTask = waitThenCallGetOrCreateReactInstanceTask().continueWithTask(new d(this, 2), this.bgExecutor);
        this.startTask = taskContinueWithTask;
        return taskContinueWithTask;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task getOrCreateStartTask$lambda$27(ReactHostImpl reactHostImpl, Task task) {
        kotlin.jvm.internal.h.g(task, "task");
        if (!task.isFaulted()) {
            return task.makeVoid();
        }
        Exception error = task.getError();
        if (error == null) {
            throw new IllegalStateException("Required value was null.");
        }
        if (reactHostImpl.useDevSupport) {
            reactHostImpl.getDevSupportManager().handleException(error);
        } else {
            reactHostImpl.reactHostDelegate.handleInstanceException(error);
        }
        return Task.continueWithTask$default(reactHostImpl.getOrCreateDestroyTask(D0.c.k("getOrCreateStartTask() failure: ", error.getMessage()), error), new b(error, 0), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task getOrCreateStartTask$lambda$27$lambda$26(Exception exc, Task it) {
        kotlin.jvm.internal.h.g(it, "it");
        return Task.INSTANCE.forError(exc);
    }

    private final Task<Boolean> isMetroRunning() {
        log("isMetroRunning()");
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        getDevSupportManager().isPackagerRunning(new F8.d(4, this, taskCompletionSource));
        return taskCompletionSource.getTask();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m loadBundle$lambda$17(ReactHostImpl reactHostImpl, String str, JSBundleLoader jSBundleLoader, ReactInstance reactInstance) {
        kotlin.jvm.internal.h.g(reactInstance, "reactInstance");
        reactHostImpl.log(str, "Execute");
        reactInstance.loadJSBundle(jSBundleLoader);
        return kotlin.m.f33901a;
    }

    private final Task<JSBundleLoader> loadJSBundleFromMetro() {
        final String str = "loadJSBundleFromMetro()";
        log("loadJSBundleFromMetro()");
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        DevSupportManager devSupportManager = getDevSupportManager();
        kotlin.jvm.internal.h.e(devSupportManager, "null cannot be cast to non-null type com.facebook.react.devsupport.DevSupportManagerBase");
        final DevSupportManagerBase devSupportManagerBase = (DevSupportManagerBase) devSupportManager;
        DevServerHelper devServerHelper = devSupportManagerBase.getDevServerHelper();
        String jSAppBundleName = devSupportManagerBase.getJsAppBundleName();
        if (jSAppBundleName == null) {
            throw new IllegalStateException("Required value was null.");
        }
        final String devServerBundleURL = devServerHelper.getDevServerBundleURL(jSAppBundleName);
        devSupportManagerBase.reloadJSFromServer(devServerBundleURL, new BundleLoadCallback() { // from class: com.facebook.react.runtime.ReactHostImpl.loadJSBundleFromMetro.1
            @Override // com.facebook.react.devsupport.interfaces.BundleLoadCallback
            public void onError(Exception cause) {
                kotlin.jvm.internal.h.g(cause, "cause");
                taskCompletionSource.setError(cause);
            }

            @Override // com.facebook.react.devsupport.interfaces.BundleLoadCallback
            public void onSuccess() {
                ReactHostImpl.this.log(str, "Creating BundleLoader");
                taskCompletionSource.setResult(JSBundleLoader.INSTANCE.createCachedBundleFromNetworkLoader(devServerBundleURL, devSupportManagerBase.getDownloadedJSBundleFile()));
            }
        });
        return taskCompletionSource.getTask();
    }

    @p133k3.a
    private final void loadNetworkResource(String url, InspectorNetworkRequestListener listener) {
        InspectorNetworkHelper.loadNetworkResource(url, listener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void log(String method, String message) {
        BridgelessReactStateTracker bridgelessReactStateTracker = this.bridgelessReactStateTracker;
        StringBuilder sbN = androidx.media3.common.d.n("ReactHost{", this.id, "}.", method, ": ");
        sbN.append(message);
        bridgelessReactStateTracker.enterState(sbN.toString());
    }

    private final void maybeEnableDevSupport(boolean enabled) {
        if (this.useDevSupport) {
            getDevSupportManager().setDevSupportEnabled(enabled);
        }
    }

    private final void moveToHostDestroy(ReactContext currentContext) {
        this.reactLifecycleStateManager.moveToOnHostDestroy(currentContext);
        setCurrentActivity(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m prerenderSurface$lambda$2(ReactHostImpl reactHostImpl, String str, ReactSurfaceImpl reactSurfaceImpl, ReactInstance reactInstance) {
        kotlin.jvm.internal.h.g(reactInstance, "reactInstance");
        reactHostImpl.log(str, "Execute");
        reactInstance.prerenderSurface(reactSurfaceImpl);
        return kotlin.m.f33901a;
    }

    private final void raiseSoftException(String callingMethod, String message, Throwable throwable) {
        String strC = androidx.compose.foundation.text.o.C("raiseSoftException(", callingMethod, ")");
        log(strC, message);
        ReactSoftExceptionLogger.logSoftException(TAG, new ReactNoCrashSoftException(androidx.compose.foundation.text.o.o(strC, ": ", message), throwable));
    }

    public static /* synthetic */ void raiseSoftException$default(ReactHostImpl reactHostImpl, String str, String str2, Throwable th, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            th = null;
        }
        reactHostImpl.raiseSoftException(str, str2, th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m registerSegment$lambda$18(ReactHostImpl reactHostImpl, String str, int i3, String str2, Callback callback, ReactInstance reactInstance) {
        kotlin.jvm.internal.h.g(reactInstance, "reactInstance");
        reactHostImpl.log(str, "Execute");
        reactInstance.registerSegment(i3, str2);
        if (callback == null) {
            throw new IllegalStateException("Required value was null.");
        }
        callback.invoke(new Object[0]);
        return kotlin.m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:6:0x0019  */
    public static final Task reload$lambda$8(ReactHostImpl reactHostImpl, String str) {
        Task<ReactInstance> orCreateReloadTask;
        Task<Void> task = reactHostImpl.destroyTask;
        if (task != null) {
            reactHostImpl.log("reload()", "Waiting for destroy to finish, before reloading React Native.");
            orCreateReloadTask = task.continueWithTask(new i(reactHostImpl, str, 1), reactHostImpl.bgExecutor);
            if (orCreateReloadTask == null) {
                orCreateReloadTask = reactHostImpl.getOrCreateReloadTask(str);
            }
        } else {
            orCreateReloadTask = reactHostImpl.getOrCreateReloadTask(str);
        }
        return orCreateReloadTask.makeVoid().continueWithTask(new d(reactHostImpl, 1), reactHostImpl.bgExecutor);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task reload$lambda$8$lambda$6$lambda$5(ReactHostImpl reactHostImpl, String str, Task it) {
        kotlin.jvm.internal.h.g(it, "it");
        return reactHostImpl.getOrCreateReloadTask(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task reload$lambda$8$lambda$7(ReactHostImpl reactHostImpl, Task task) {
        kotlin.jvm.internal.h.g(task, "task");
        if (!task.isFaulted()) {
            return task;
        }
        Exception error = task.getError();
        if (error == null) {
            throw new IllegalStateException("Required value was null.");
        }
        if (reactHostImpl.useDevSupport) {
            reactHostImpl.getDevSupportManager().handleException(error);
        } else {
            reactHostImpl.reactHostDelegate.handleInstanceException(error);
        }
        return reactHostImpl.getOrCreateDestroyTask("Reload failed", error);
    }

    private final void setCurrentActivity(Activity activity) {
        this.activity.set(activity);
        if (activity != null) {
            this.lastUsedActivityRef.set(new WeakReference<>(activity));
        }
    }

    @p133k3.a
    private final void setPausedInDebuggerMessage(String message) {
        if (message == null) {
            getDevSupportManager().hidePausedInDebuggerOverlay();
        } else {
            getDevSupportManager().showPausedInDebuggerOverlay(message, new DevSupportManager.PausedInDebuggerOverlayCommandListener() { // from class: com.facebook.react.runtime.ReactHostImpl.setPausedInDebuggerMessage.1
                @Override // com.facebook.react.devsupport.interfaces.DevSupportManager.PausedInDebuggerOverlayCommandListener
                public void onResume() {
                    UiThreadUtil.assertOnUiThread();
                    ReactHostInspectorTarget reactHostInspectorTarget = ReactHostImpl.this.getReactHostInspectorTarget();
                    if (reactHostInspectorTarget != null) {
                        reactHostInspectorTarget.sendDebuggerResumeCommand();
                    }
                }
            });
        }
    }

    private final void startAttachedSurfaces(String method, ReactInstance reactInstance) {
        log(method, "Restarting previously running React Native Surfaces");
        synchronized (this.attachedSurfaces) {
            Iterator<ReactSurfaceImpl> it = this.attachedSurfaces.iterator();
            while (it.hasNext()) {
                reactInstance.startSurface(it.next());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m startSurface$lambda$3(ReactHostImpl reactHostImpl, String str, ReactSurfaceImpl reactSurfaceImpl, ReactInstance reactInstance) {
        kotlin.jvm.internal.h.g(reactInstance, "reactInstance");
        reactHostImpl.log(str, "Execute");
        reactInstance.startSurface(reactSurfaceImpl);
        return kotlin.m.f33901a;
    }

    private final void stopAttachedSurfaces(String method, ReactInstance reactInstance) {
        log(method, "Stopping all React Native surfaces");
        synchronized (this.attachedSurfaces) {
            for (ReactSurfaceImpl reactSurfaceImpl : this.attachedSurfaces) {
                reactInstance.stopSurface(reactSurfaceImpl);
                reactSurfaceImpl.clear();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m stopSurface$lambda$4(ReactHostImpl reactHostImpl, String str, ReactSurfaceImpl reactSurfaceImpl, ReactInstance reactInstance) {
        kotlin.jvm.internal.h.g(reactInstance, "reactInstance");
        reactHostImpl.log(str, "Execute");
        reactInstance.stopSurface(reactSurfaceImpl);
        return kotlin.m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Task<ReactInstance> waitThenCallGetOrCreateReactInstanceTask() {
        return waitThenCallGetOrCreateReactInstanceTaskWithRetries(0, 4);
    }

    private final Task<ReactInstance> waitThenCallGetOrCreateReactInstanceTaskWithRetries(final int tryNum, final int maxTries) {
        Task<ReactInstance> task = this.reloadTask;
        if (task != null) {
            log("waitThenCallGetOrCreateReactInstanceTaskWithRetries", "React Native is reloading. Return reload task.");
            return task;
        }
        Task<Void> task2 = this.destroyTask;
        if (task2 != null) {
            if (tryNum < maxTries) {
                log("waitThenCallGetOrCreateReactInstanceTaskWithRetries", d1.m(tryNum, "React Native is tearing down.Wait for teardown to finish, before trying again (try count = ", ")."));
                return task2.onSuccessTask(new Continuation() { // from class: com.facebook.react.runtime.f
                    @Override // com.facebook.react.runtime.internal.bolts.Continuation
                    public final Object then(Task task3) {
                        return ReactHostImpl.waitThenCallGetOrCreateReactInstanceTaskWithRetries$lambda$35$lambda$34(this.f20330a, tryNum, maxTries, task3);
                    }
                }, this.bgExecutor);
            }
            raiseSoftException$default(this, "waitThenCallGetOrCreateReactInstanceTaskWithRetries", "React Native is tearing down. Not wait for teardown to finish: reached max retries.", null, 4, null);
        }
        return getOrCreateReactInstanceTask();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task waitThenCallGetOrCreateReactInstanceTaskWithRetries$lambda$35$lambda$34(ReactHostImpl reactHostImpl, int i3, int i10, Task it) {
        kotlin.jvm.internal.h.g(it, "it");
        return reactHostImpl.waitThenCallGetOrCreateReactInstanceTaskWithRetries(i3 + 1, i10);
    }

    @Override // com.facebook.react.ReactHost
    public void addBeforeDestroyListener(p051dc.a onBeforeDestroy) {
        kotlin.jvm.internal.h.g(onBeforeDestroy, "onBeforeDestroy");
        this.beforeDestroyListeners.add(onBeforeDestroy);
    }

    @Override // com.facebook.react.ReactHost
    public void addReactInstanceEventListener(ReactInstanceEventListener listener) {
        kotlin.jvm.internal.h.g(listener, "listener");
        this.reactInstanceEventListeners.add(listener);
    }

    public final void attachSurface$ReactAndroid_release(ReactSurfaceImpl surface) {
        kotlin.jvm.internal.h.g(surface, "surface");
        log(d1.m(surface.getSurfaceID(), "attachSurface(surfaceId = ", ")"));
        synchronized (this.attachedSurfaces) {
            this.attachedSurfaces.add(surface);
        }
    }

    public final Task<Boolean> callFunctionOnModule$ReactAndroid_release(String moduleName, String methodName, NativeArray args) {
        kotlin.jvm.internal.h.g(moduleName, "moduleName");
        kotlin.jvm.internal.h.g(methodName, "methodName");
        kotlin.jvm.internal.h.g(args, "args");
        return callWithExistingReactInstance$default(this, androidx.media3.common.d.k(new StringBuilder("callFunctionOnModule(\""), moduleName, "\", \"", methodName, "\")"), null, new q(moduleName, methodName, args), 2, null);
    }

    @Override // com.facebook.react.ReactHost
    public ReactSurface createSurface(Context context, String moduleName, Bundle initialProps) {
        kotlin.jvm.internal.h.g(context, "context");
        kotlin.jvm.internal.h.g(moduleName, "moduleName");
        ReactSurfaceImpl reactSurfaceImpl = new ReactSurfaceImpl(context, moduleName, initialProps);
        ReactSurfaceView reactSurfaceView = new ReactSurfaceView(context, reactSurfaceImpl);
        reactSurfaceView.setShouldLogContentAppeared(true);
        reactSurfaceImpl.attachView(reactSurfaceView);
        reactSurfaceImpl.attach(this);
        return reactSurfaceImpl;
    }

    @Override // com.facebook.react.ReactHost
    public TaskInterface<Void> destroy(String reason, Exception ex, Function1 onDestroyFinished) {
        kotlin.jvm.internal.h.g(reason, "reason");
        kotlin.jvm.internal.h.g(onDestroyFinished, "onDestroyFinished");
        TaskInterface<Void> taskInterfaceDestroy = destroy(reason, ex);
        kotlin.jvm.internal.h.e(taskInterfaceDestroy, "null cannot be cast to non-null type com.facebook.react.runtime.internal.bolts.Task<java.lang.Void>");
        return Task.continueWith$default((Task) taskInterfaceDestroy, new b(onDestroyFinished, 1), null, 2, null);
    }

    public final void detachSurface$ReactAndroid_release(ReactSurfaceImpl surface) {
        kotlin.jvm.internal.h.g(surface, "surface");
        log(d1.m(surface.getSurfaceID(), "detachSurface(surfaceId = ", ")"));
        synchronized (this.attachedSurfaces) {
            this.attachedSurfaces.remove(surface);
        }
    }

    public final Activity getCurrentActivity$ReactAndroid_release() {
        return this.activity.get();
    }

    @Override // com.facebook.react.ReactHost
    public ReactContext getCurrentReactContext() {
        return this.bridgelessReactContextRef.getNullable();
    }

    public final DefaultHardwareBackBtnHandler getDefaultBackButtonHandler$ReactAndroid_release() {
        return new DefaultHardwareBackBtnHandler() { // from class: com.facebook.react.runtime.n
            @Override // com.facebook.react.modules.core.DefaultHardwareBackBtnHandler
            public final void invokeDefaultOnBackPressed() {
                ReactHostImpl._get_defaultBackButtonHandler_$lambda$16(this.f20362a);
            }
        };
    }

    @Override // com.facebook.react.ReactHost
    public DevSupportManager getDevSupportManager() {
        return this.devSupportManager;
    }

    public final EventDispatcher getEventDispatcher$ReactAndroid_release() {
        EventDispatcher eventDispatcher;
        ReactInstance reactInstance = this.reactInstance;
        return (reactInstance == null || (eventDispatcher = reactInstance.getEventDispatcher()) == null) ? BlackHoleEventDispatcher.INSTANCE : eventDispatcher;
    }

    public final JavaScriptContextHolder getJavaScriptContextHolder$ReactAndroid_release() {
        ReactInstance reactInstance = this.reactInstance;
        if (reactInstance != null) {
            return reactInstance.getJavaScriptContextHolder();
        }
        return null;
    }

    public final CallInvokerHolder getJsCallInvokerHolder$ReactAndroid_release() {
        ReactInstance reactInstance = this.reactInstance;
        if (reactInstance != null) {
            return reactInstance.getJSCallInvokerHolder();
        }
        raiseSoftException$default(this, "getJSCallInvokerHolder()", "Tried to get JSCallInvokerHolder while instance is not ready", null, 4, null);
        return null;
    }

    public final Activity getLastUsedActivity$ReactAndroid_release() {
        WeakReference<Activity> weakReference = this.lastUsedActivityRef.get();
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // com.facebook.react.ReactHost
    public LifecycleState getLifecycleState() {
        return this.reactLifecycleStateManager.getState();
    }

    @Override // com.facebook.react.ReactHost
    public MemoryPressureRouter getMemoryPressureRouter() {
        return this.memoryPressureRouter;
    }

    public final <T extends NativeModule> T getNativeModule$ReactAndroid_release(Class<T> nativeModuleInterface) {
        kotlin.jvm.internal.h.g(nativeModuleInterface, "nativeModuleInterface");
        if (!ReactBuildConfig.UNSTABLE_ENABLE_MINIFY_LEGACY_ARCHITECTURE && nativeModuleInterface.equals(UIManagerModule.class)) {
            ReactSoftExceptionLogger.logSoftExceptionVerbose(TAG, new ReactNoCrashSoftException("getNativeModule(UIManagerModule.class) cannot be called when the bridge is disabled"));
        }
        ReactInstance reactInstance = this.reactInstance;
        if (reactInstance != null) {
            return (T) reactInstance.getNativeModule(nativeModuleInterface);
        }
        return null;
    }

    public final Collection<NativeModule> getNativeModules$ReactAndroid_release() {
        Collection<NativeModule> nativeModules;
        ReactInstance reactInstance = this.reactInstance;
        return (reactInstance == null || (nativeModules = reactInstance.getNativeModules()) == null) ? EmptyList.INSTANCE : nativeModules;
    }

    public final ReactHostInspectorTarget getOrCreateReactHostInspectorTarget$ReactAndroid_release() {
        if (this.reactHostInspectorTarget == null && InspectorFlags.getFuseboxEnabled()) {
            this.reactHostInspectorTarget = new ReactHostInspectorTarget(this);
        }
        return this.reactHostInspectorTarget;
    }

    /* JADX INFO: renamed from: getReactHostInspectorTarget$ReactAndroid_release, reason: from getter */
    public final ReactHostInspectorTarget getReactHostInspectorTarget() {
        return this.reactHostInspectorTarget;
    }

    @Override // com.facebook.react.ReactHost
    public ReactQueueConfiguration getReactQueueConfiguration() {
        ReactInstance reactInstance = this.reactInstance;
        if (reactInstance != null) {
            return reactInstance.getReactQueueConfiguration();
        }
        return null;
    }

    public final RuntimeExecutor getRuntimeExecutor$ReactAndroid_release() {
        ReactInstance reactInstance = this.reactInstance;
        if (reactInstance != null) {
            return reactInstance.getBufferedRuntimeExecutor();
        }
        raiseSoftException$default(this, "getRuntimeExecutor()", "Tried to get runtime executor while instance is not ready", null, 4, null);
        return null;
    }

    public final FabricUIManager getUiManager$ReactAndroid_release() {
        ReactInstance reactInstance = this.reactInstance;
        if (reactInstance != null) {
            return reactInstance.getFabricUIManager();
        }
        return null;
    }

    public final void handleHostException$ReactAndroid_release(Exception e10) {
        kotlin.jvm.internal.h.g(e10, "e");
        String strC = androidx.compose.foundation.text.o.C("handleHostException(message = \"", e10.getMessage(), "\")");
        log(strC);
        if (this.useDevSupport) {
            getDevSupportManager().handleException(e10);
        } else {
            this.reactHostDelegate.handleInstanceException(e10);
        }
        destroy(strC, e10);
    }

    public final <T extends NativeModule> boolean hasNativeModule$ReactAndroid_release(Class<T> nativeModuleInterface) {
        kotlin.jvm.internal.h.g(nativeModuleInterface, "nativeModuleInterface");
        ReactInstance reactInstance = this.reactInstance;
        if (reactInstance != null) {
            return reactInstance.hasNativeModule(nativeModuleInterface);
        }
        return false;
    }

    @Override // com.facebook.react.ReactHost
    public void invalidate() {
        p252u2.a.a(TAG, "ReactHostImpl.invalidate()");
        this.hostInvalidated = true;
        destroy("ReactHostImpl.invalidate()", null);
    }

    public final boolean isInstanceInitialized$ReactAndroid_release() {
        return this.reactInstance != null;
    }

    public final boolean isSurfaceAttached$ReactAndroid_release(ReactSurfaceImpl surface) {
        boolean zContains;
        kotlin.jvm.internal.h.g(surface, "surface");
        synchronized (this.attachedSurfaces) {
            zContains = this.attachedSurfaces.contains(surface);
        }
        return zContains;
    }

    public final boolean isSurfaceWithModuleNameAttached$ReactAndroid_release(String moduleName) {
        boolean z10;
        kotlin.jvm.internal.h.g(moduleName, "moduleName");
        synchronized (this.attachedSurfaces) {
            try {
                Set<ReactSurfaceImpl> set = this.attachedSurfaces;
                z10 = false;
                if (!(set instanceof Collection) || !set.isEmpty()) {
                    Iterator<T> it = set.iterator();
                    while (it.hasNext()) {
                        if (kotlin.jvm.internal.h.b(((ReactSurfaceImpl) it.next()).getModuleName(), moduleName)) {
                            z10 = true;
                            break;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    public final Task<Boolean> loadBundle$ReactAndroid_release(JSBundleLoader bundleLoader) {
        kotlin.jvm.internal.h.g(bundleLoader, "bundleLoader");
        log("loadBundle()", "Schedule");
        return callWithExistingReactInstance$default(this, "loadBundle()", null, new o(0, this, bundleLoader), 2, null);
    }

    @Override // com.facebook.react.ReactHost
    public void onActivityResult(Activity activity, int requestCode, int resultCode, Intent data) {
        kotlin.jvm.internal.h.g(activity, "activity");
        StringBuilder sb2 = new StringBuilder("onActivityResult(activity = \"");
        sb2.append(activity);
        sb2.append("\", requestCode = \"");
        androidx.media3.common.d.B(sb2, requestCode, "\", resultCode = \"", resultCode, "\", data = \"");
        sb2.append(data);
        sb2.append("\")");
        String string = sb2.toString();
        ReactContext currentReactContext = getCurrentReactContext();
        if (currentReactContext != null) {
            currentReactContext.onActivityResult(activity, requestCode, resultCode, data);
        } else {
            raiseSoftException$default(this, string, "Tried to access onActivityResult while context is not ready", null, 4, null);
        }
    }

    @Override // com.facebook.react.ReactHost
    public boolean onBackPressed() {
        DeviceEventManagerModule deviceEventManagerModule;
        UiThreadUtil.assertOnUiThread();
        ReactInstance reactInstance = this.reactInstance;
        if (reactInstance == null || (deviceEventManagerModule = (DeviceEventManagerModule) reactInstance.getNativeModule(DeviceEventManagerModule.class)) == null) {
            return false;
        }
        deviceEventManagerModule.emitHardwareBackPressed();
        return true;
    }

    @Override // com.facebook.react.ReactHost
    public void onConfigurationChanged(Context context) {
        kotlin.jvm.internal.h.g(context, "context");
        ReactContext currentReactContext = getCurrentReactContext();
        if (currentReactContext != null) {
            if (ReactNativeFeatureFlags.enableFontScaleChangesUpdatingLayout()) {
                DisplayMetricsHolder.initDisplayMetrics(currentReactContext);
            }
            AppearanceModule appearanceModule = (AppearanceModule) currentReactContext.getNativeModule(AppearanceModule.class);
            if (appearanceModule != null) {
                appearanceModule.onConfigurationChanged(context);
            }
        }
    }

    @Override // com.facebook.react.ReactHost
    public void onHostDestroy() {
        log("onHostDestroy()");
        maybeEnableDevSupport(false);
        moveToHostDestroy(getCurrentReactContext());
    }

    @Override // com.facebook.react.ReactHost
    public void onHostLeaveHint(Activity activity) {
        log("onUserLeaveHint(activity)");
        ReactContext currentReactContext = getCurrentReactContext();
        if (currentReactContext != null) {
            currentReactContext.onUserLeaveHint(activity);
        }
    }

    @Override // com.facebook.react.ReactHost
    public void onHostPause(Activity activity) {
        log("onHostPause(activity)");
        Activity currentActivity$ReactAndroid_release = getCurrentActivity$ReactAndroid_release();
        if (currentActivity$ReactAndroid_release != null) {
            boolean z10 = activity == currentActivity$ReactAndroid_release;
            if (!z10) {
                String strH = androidx.media3.common.d.h("Pausing an activity that is not the current activity, this is incorrect! Current activity: ", currentActivity$ReactAndroid_release.getClass().getSimpleName(), " Paused activity: ", activity == null ? TmpConstant.GROUP_ROLE_UNKNOWN : activity.getClass().getSimpleName());
                if (ReactNativeFeatureFlags.skipActivityIdentityAssertionOnHostPause()) {
                    log("onHostPause(activity)", strH);
                } else {
                    R5.a.g(z10, strH);
                }
            }
        }
        maybeEnableDevSupport(false);
        this.defaultHardwareBackBtnHandler = null;
        this.reactLifecycleStateManager.moveToOnHostPause(getCurrentReactContext(), currentActivity$ReactAndroid_release);
    }

    @Override // com.facebook.react.ReactHost
    public void onHostResume(Activity activity, DefaultHardwareBackBtnHandler defaultBackButtonImpl) {
        this.defaultHardwareBackBtnHandler = defaultBackButtonImpl;
        onHostResume(activity);
    }

    @Override // com.facebook.react.ReactHost
    public void onNewIntent(Intent intent) {
        DeviceEventManagerModule deviceEventManagerModule;
        kotlin.jvm.internal.h.g(intent, "intent");
        ReactContext currentReactContext = getCurrentReactContext();
        if (currentReactContext == null) {
            raiseSoftException$default(this, "onNewIntent(intent = \"" + intent + "\")", "Tried to access onNewIntent while context is not ready", null, 4, null);
            return;
        }
        String action = intent.getAction();
        Uri data = intent.getData();
        if (data != null && (("android.intent.action.VIEW".equals(action) || "android.nfc.action.NDEF_DISCOVERED".equals(action)) && (deviceEventManagerModule = (DeviceEventManagerModule) currentReactContext.getNativeModule(DeviceEventManagerModule.class)) != null)) {
            deviceEventManagerModule.emitNewIntentReceived(data);
        }
        currentReactContext.onNewIntent(getCurrentActivity$ReactAndroid_release(), intent);
    }

    @Override // com.facebook.react.ReactHost
    public void onWindowFocusChange(boolean hasFocus) {
        ReactContext currentReactContext = getCurrentReactContext();
        if (currentReactContext != null) {
            currentReactContext.onWindowFocusChange(hasFocus);
            return;
        }
        raiseSoftException$default(this, "onWindowFocusChange(hasFocus = \"" + hasFocus + "\")", "Tried to access onWindowFocusChange while context is not ready", null, 4, null);
    }

    public final TaskInterface<Void> prerenderSurface$ReactAndroid_release(ReactSurfaceImpl surface) {
        kotlin.jvm.internal.h.g(surface, "surface");
        String strM = d1.m(surface.getSurfaceID(), "prerenderSurface(surfaceId = ", ")");
        log(strM, "Schedule");
        attachSurface$ReactAndroid_release(surface);
        return callAfterGetOrCreateReactInstance(strM, this.bgExecutor, new k(this, strM, surface, 0));
    }

    public final Task<Boolean> registerSegment$ReactAndroid_release(int segmentId, String path, Callback callback) {
        kotlin.jvm.internal.h.g(path, "path");
        StringBuilder sb2 = new StringBuilder("registerSegment(segmentId = \"");
        sb2.append(segmentId);
        sb2.append("\", path = \"");
        String strP = d1.p(path, "\")", sb2);
        log(strP, "Schedule");
        return callWithExistingReactInstance$default(this, strP, null, new j(this, strP, segmentId, path, callback), 2, null);
    }

    @Override // com.facebook.react.ReactHost
    public TaskInterface<Void> reload(String reason) {
        kotlin.jvm.internal.h.g(reason, "reason");
        return Task.INSTANCE.call(new CallableC1028d(4, this, reason), this.bgExecutor);
    }

    @Override // com.facebook.react.ReactHost
    public void removeBeforeDestroyListener(p051dc.a onBeforeDestroy) {
        kotlin.jvm.internal.h.g(onBeforeDestroy, "onBeforeDestroy");
        this.beforeDestroyListeners.remove(onBeforeDestroy);
    }

    @Override // com.facebook.react.ReactHost
    public void removeReactInstanceEventListener(ReactInstanceEventListener listener) {
        kotlin.jvm.internal.h.g(listener, "listener");
        this.reactInstanceEventListeners.remove(listener);
    }

    public final void setReactHostInspectorTarget$ReactAndroid_release(ReactHostInspectorTarget reactHostInspectorTarget) {
        this.reactHostInspectorTarget = reactHostInspectorTarget;
    }

    @Override // com.facebook.react.ReactHost
    public TaskInterface<Void> start() {
        return Task.INSTANCE.call(new e(this, 1), this.bgExecutor);
    }

    public final TaskInterface<Void> startSurface$ReactAndroid_release(ReactSurfaceImpl surface) {
        kotlin.jvm.internal.h.g(surface, "surface");
        String strM = d1.m(surface.getSurfaceID(), "startSurface(surfaceId = ", ")");
        log(strM, "Schedule");
        attachSurface$ReactAndroid_release(surface);
        return callAfterGetOrCreateReactInstance(strM, this.bgExecutor, new k(this, strM, surface, 2));
    }

    public final TaskInterface<Void> stopSurface$ReactAndroid_release(ReactSurfaceImpl surface) {
        kotlin.jvm.internal.h.g(surface, "surface");
        String strM = d1.m(surface.getSurfaceID(), "stopSurface(surfaceId = ", ")");
        log(strM, "Schedule");
        detachSurface$ReactAndroid_release(surface);
        return callWithExistingReactInstance(strM, this.bgExecutor, new k(this, strM, surface, 1)).makeVoid();
    }

    public final void unregisterInstanceFromInspector$ReactAndroid_release(ReactInstance reactInstance) {
        if (reactInstance != null) {
            if (InspectorFlags.getFuseboxEnabled()) {
                ReactHostInspectorTarget reactHostInspectorTarget = this.reactHostInspectorTarget;
                boolean z10 = false;
                if (reactHostInspectorTarget != null && reactHostInspectorTarget.isValid()) {
                    z10 = true;
                }
                R5.a.g(z10, "Host inspector target destroyed before instance was unregistered");
            }
            reactInstance.unregisterFromInspector();
        }
    }

    @Override // com.facebook.react.ReactHost
    public TaskInterface<Void> destroy(String reason, Exception ex) {
        kotlin.jvm.internal.h.g(reason, "reason");
        return Task.INSTANCE.call(new com.facebook.imagepipeline.cache.b(1, this, reason, ex), this.bgExecutor);
    }

    @Override // com.facebook.react.ReactHost
    public void onHostResume(Activity activity) {
        log("onHostResume(activity)");
        setCurrentActivity(activity);
        maybeEnableDevSupport(true);
        this.reactLifecycleStateManager.moveToOnHostResume(getCurrentReactContext(), activity);
    }

    @Override // com.facebook.react.ReactHost
    public void onHostDestroy(Activity activity) {
        log("onHostDestroy(activity)");
        if (getCurrentActivity$ReactAndroid_release() == activity) {
            maybeEnableDevSupport(false);
            moveToHostDestroy(getCurrentReactContext());
        }
    }

    public final NativeModule getNativeModule$ReactAndroid_release(String nativeModuleName) {
        kotlin.jvm.internal.h.g(nativeModuleName, "nativeModuleName");
        ReactInstance reactInstance = this.reactInstance;
        if (reactInstance != null) {
            return reactInstance.getNativeModule(nativeModuleName);
        }
        return null;
    }

    private final void log(String method) {
        this.bridgelessReactStateTracker.enterState("ReactHost{" + this.id + "}." + method);
    }

    @Override // com.facebook.react.ReactHost
    public void onHostPause() {
        log("onHostPause()");
        maybeEnableDevSupport(false);
        this.defaultHardwareBackBtnHandler = null;
        this.reactLifecycleStateManager.moveToOnHostPause(getCurrentReactContext(), getCurrentActivity$ReactAndroid_release());
    }

    public /* synthetic */ ReactHostImpl(Context context, ReactHostDelegate reactHostDelegate, ComponentFactory componentFactory, Executor executor, Executor executor2, boolean z10, boolean z11, DevSupportManagerFactory devSupportManagerFactory, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, reactHostDelegate, componentFactory, (i3 & 8) != 0 ? Executors.newSingleThreadExecutor() : executor, (i3 & 16) != 0 ? Task.UI_THREAD_EXECUTOR : executor2, z10, z11, (i3 & 128) != 0 ? null : devSupportManagerFactory);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ReactHostImpl(Context context, ReactHostDelegate delegate, ComponentFactory componentFactory, boolean z10, boolean z11) {
        kotlin.jvm.internal.h.g(context, "context");
        kotlin.jvm.internal.h.g(delegate, "delegate");
        kotlin.jvm.internal.h.g(componentFactory, "componentFactory");
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        kotlin.jvm.internal.h.f(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        this(context, delegate, componentFactory, executorServiceNewSingleThreadExecutor, Task.UI_THREAD_EXECUTOR, z10, z11, null, 128, null);
    }
}

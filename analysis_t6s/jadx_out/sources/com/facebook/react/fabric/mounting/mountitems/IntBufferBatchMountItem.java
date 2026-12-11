package com.facebook.react.fabric.mounting.mountitems;

import android.os.Trace;
import androidx.appcompat.widget.d1;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.bumptech.glide.d;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.fabric.FabricUIManager;
import com.facebook.react.fabric.events.EventEmitterWrapper;
import com.facebook.react.fabric.mounting.MountingManager;
import com.facebook.react.fabric.mounting.SurfaceMountingManager;
import com.facebook.react.internal.featureflags.ReactNativeFeatureFlags;
import com.facebook.react.uimanager.StateWrapper;
import com.startburst.sdk.common.okhttp.OkHttpUtils;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;
import p252u2.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0001\u0018\u0000 #2\u00020\u0001:\u0001#B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001fR\u001c\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010 R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001eR\u0014\u0010!\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001eR\u0014\u0010\"\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u001e¨\u0006$"}, d2 = {"Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;", "Lcom/facebook/react/fabric/mounting/mountitems/BatchMountItem;", "", "surfaceId", "", "intBuffer", "", "", "objBuffer", "commitNumber", "<init>", "(I[I[Ljava/lang/Object;I)V", "", "reason", "Lkotlin/m;", "beginMarkers", "(Ljava/lang/String;)V", "endMarkers", "()V", "Lcom/facebook/react/fabric/mounting/MountingManager;", "mountingManager", "execute", "(Lcom/facebook/react/fabric/mounting/MountingManager;)V", "getSurfaceId", "()I", "", "isBatchEmpty", "()Z", "toString", "()Ljava/lang/String;", "I", "[I", "[Ljava/lang/Object;", "intBufferLen", "objBufferLen", "Companion", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class IntBufferBatchMountItem implements BatchMountItem {
    public static final int INSTRUCTION_CREATE = 2;
    public static final int INSTRUCTION_DELETE = 4;
    public static final int INSTRUCTION_FLAG_MULTIPLE = 1;
    public static final int INSTRUCTION_INSERT = 8;
    public static final int INSTRUCTION_REMOVE = 16;
    public static final int INSTRUCTION_UPDATE_EVENT_EMITTER = 256;
    public static final int INSTRUCTION_UPDATE_LAYOUT = 128;
    public static final int INSTRUCTION_UPDATE_OVERFLOW_INSET = 1024;
    public static final int INSTRUCTION_UPDATE_PADDING = 512;
    public static final int INSTRUCTION_UPDATE_PROPS = 32;
    public static final int INSTRUCTION_UPDATE_STATE = 64;
    private final int commitNumber;
    private final int[] intBuffer;
    private final int intBufferLen;
    private final Object[] objBuffer;
    private final int objBufferLen;
    private final int surfaceId;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "IntBufferBatchMountItem";

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\tH\u0002R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem$Companion;", "", "<init>", "()V", "TAG", "", "getTAG", "()Ljava/lang/String;", "INSTRUCTION_FLAG_MULTIPLE", "", "INSTRUCTION_CREATE", "INSTRUCTION_DELETE", "INSTRUCTION_INSERT", "INSTRUCTION_REMOVE", "INSTRUCTION_UPDATE_PROPS", "INSTRUCTION_UPDATE_STATE", "INSTRUCTION_UPDATE_LAYOUT", "INSTRUCTION_UPDATE_EVENT_EMITTER", "INSTRUCTION_UPDATE_PADDING", "INSTRUCTION_UPDATE_OVERFLOW_INSET", "nameForInstructionString", "type", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String nameForInstructionString(int type) {
            if (type == 2) {
                return "CREATE";
            }
            if (type == 4) {
                return OkHttpUtils.METHOD.DELETE;
            }
            if (type == 8) {
                return "INSERT";
            }
            if (type == 16) {
                return "REMOVE";
            }
            if (type == 32) {
                return "UPDATE_PROPS";
            }
            if (type == 64) {
                return "UPDATE_STATE";
            }
            if (type == 128) {
                return "UPDATE_LAYOUT";
            }
            if (type == 256) {
                return "UPDATE_EVENT_EMITTER";
            }
            if (type != 512) {
                return type != 1024 ? "UNKNOWN" : "UPDATE_OVERFLOW_INSET";
            }
            return "UPDATE_PADDING";
        }

        public final String getTAG() {
            return IntBufferBatchMountItem.TAG;
        }

        private Companion() {
        }
    }

    public IntBufferBatchMountItem(int i3, int[] intBuffer, Object[] objBuffer, int i10) {
        h.g(intBuffer, "intBuffer");
        h.g(objBuffer, "objBuffer");
        this.surfaceId = i3;
        this.intBuffer = intBuffer;
        this.objBuffer = objBuffer;
        this.commitNumber = i10;
        this.intBufferLen = intBuffer.length;
        this.objBufferLen = objBuffer.length;
    }

    private final void beginMarkers(String reason) {
        d.g("IntBufferBatchMountItem::" + reason);
        int i3 = this.commitNumber;
        if (i3 > 0) {
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_BATCH_EXECUTION_START, null, i3);
        }
    }

    private final void endMarkers() {
        int i3 = this.commitNumber;
        if (i3 > 0) {
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_BATCH_EXECUTION_END, null, i3);
        }
        Trace.endSection();
    }

    @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
    public void execute(MountingManager mountingManager) {
        int i3;
        int i10;
        int i11;
        int i12;
        h.g(mountingManager, "mountingManager");
        SurfaceMountingManager surfaceManager = mountingManager.getSurfaceManager(this.surfaceId);
        if (surfaceManager == null) {
            a.h(TAG, "Skipping batch of MountItems; no SurfaceMountingManager found for [%d].", Integer.valueOf(this.surfaceId));
            return;
        }
        if (surfaceManager.isStopped()) {
            a.h(TAG, "Skipping batch of MountItems; was stopped [%d].", Integer.valueOf(this.surfaceId));
            return;
        }
        if (ReactNativeFeatureFlags.enableFabricLogs()) {
            a.c(TAG, "Executing IntBufferBatchMountItem on surface [%d]", Integer.valueOf(this.surfaceId));
        }
        beginMarkers("mountViews");
        int i13 = 0;
        int i14 = 0;
        while (i13 < this.intBufferLen) {
            int[] iArr = this.intBuffer;
            int i15 = i13 + 1;
            int i16 = iArr[i13];
            int i17 = i16 & (-2);
            if ((i16 & 1) != 0) {
                int i18 = iArr[i15];
                i15 = i13 + 2;
                i3 = i18;
            } else {
                i3 = 1;
            }
            String[] strArr = {"numInstructions", String.valueOf(i3)};
            String sectionName = "IntBufferBatchMountItem::mountInstructions::" + INSTANCE.nameForInstructionString(i17);
            h.g(sectionName, "sectionName");
            StringBuilder sb2 = new StringBuilder();
            String str = strArr[0];
            String str2 = strArr[1];
            sb2.append(str);
            sb2.append('=');
            sb2.append(str2);
            String string = sb2.toString();
            h.f(string, "toString(...)");
            Trace.beginSection(d.c0(sectionName + "|" + string));
            int i19 = i14;
            for (int i20 = 0; i20 < i3; i20++) {
                if (i17 == 2) {
                    int i21 = i19 + 1;
                    String str3 = (String) this.objBuffer[i19];
                    if (str3 == null) {
                        str3 = "";
                    }
                    String fabricComponentName = FabricNameComponentMapping.getFabricComponentName(str3);
                    int[] iArr2 = this.intBuffer;
                    int i22 = iArr2[i15];
                    Object[] objArr = this.objBuffer;
                    ReadableMap readableMap = (ReadableMap) objArr[i21];
                    int i23 = i19 + 3;
                    StateWrapper stateWrapper = (StateWrapper) objArr[i19 + 2];
                    i19 += 4;
                    EventEmitterWrapper eventEmitterWrapper = (EventEmitterWrapper) objArr[i23];
                    int i24 = i15 + 2;
                    surfaceManager.createView(fabricComponentName, i22, readableMap, stateWrapper, eventEmitterWrapper, iArr2[i15 + 1] == 1);
                    i15 = i24;
                } else if (i17 == 4) {
                    surfaceManager.deleteView(this.intBuffer[i15]);
                    i15++;
                } else if (i17 == 8) {
                    int[] iArr3 = this.intBuffer;
                    int i25 = iArr3[i15];
                    int i26 = i15 + 2;
                    int i27 = iArr3[i15 + 1];
                    i15 += 3;
                    surfaceManager.addViewAt(i27, i25, iArr3[i26]);
                } else if (i17 != 16) {
                    if (i17 == 32) {
                        i10 = i15 + 1;
                        i11 = i19 + 1;
                        surfaceManager.updateProps(this.intBuffer[i15], (ReadableMap) this.objBuffer[i19]);
                    } else if (i17 == 64) {
                        i10 = i15 + 1;
                        i11 = i19 + 1;
                        surfaceManager.updateState(this.intBuffer[i15], (StateWrapper) this.objBuffer[i19]);
                    } else if (i17 == 128) {
                        int[] iArr4 = this.intBuffer;
                        surfaceManager.updateLayout(iArr4[i15], iArr4[i15 + 1], iArr4[i15 + 2], iArr4[i15 + 3], iArr4[i15 + 4], iArr4[i15 + 5], iArr4[i15 + 6], iArr4[i15 + 7]);
                        i15 += 8;
                    } else if (i17 != 256) {
                        if (i17 == 512) {
                            int[] iArr5 = this.intBuffer;
                            i12 = i15 + 5;
                            surfaceManager.updatePadding(iArr5[i15], iArr5[i15 + 1], iArr5[i15 + 2], iArr5[i15 + 3], iArr5[i15 + 4]);
                        } else {
                            if (i17 != 1024) {
                                throw new IllegalArgumentException(d1.k(i17, i15, "Invalid type argument to IntBufferBatchMountItem: ", " at index: "));
                            }
                            int[] iArr6 = this.intBuffer;
                            i12 = i15 + 5;
                            surfaceManager.updateOverflowInset(iArr6[i15], iArr6[i15 + 1], iArr6[i15 + 2], iArr6[i15 + 3], iArr6[i15 + 4]);
                        }
                        i15 = i12;
                    } else {
                        int i28 = i19 + 1;
                        EventEmitterWrapper eventEmitterWrapper2 = (EventEmitterWrapper) this.objBuffer[i19];
                        if (eventEmitterWrapper2 != null) {
                            surfaceManager.updateEventEmitter(this.intBuffer[i15], eventEmitterWrapper2);
                            i19 = i28;
                            i15++;
                        } else {
                            i19 = i28;
                        }
                    }
                    i15 = i10;
                    i19 = i11;
                } else {
                    int[] iArr7 = this.intBuffer;
                    int i29 = iArr7[i15];
                    int i30 = i15 + 2;
                    int i31 = iArr7[i15 + 1];
                    i15 += 3;
                    surfaceManager.removeViewAt(i29, i31, iArr7[i30]);
                }
            }
            Trace.endSection();
            i13 = i15;
            i14 = i19;
        }
        endMarkers();
    }

    @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
    public int getSurfaceId() {
        return this.surfaceId;
    }

    @Override // com.facebook.react.fabric.mounting.mountitems.BatchMountItem
    public boolean isBatchEmpty() {
        return this.intBufferLen == 0;
    }

    public String toString() {
        int i3;
        int i10;
        int i11;
        int i12;
        try {
            StringBuilder sb2 = new StringBuilder();
            int i13 = 1;
            sb2.append(String.format(Locale.ROOT, "IntBufferBatchMountItem [surface:%d]:\n", Arrays.copyOf(new Object[]{Integer.valueOf(this.surfaceId)}, 1)));
            int i14 = 0;
            int i15 = 0;
            while (i14 < this.intBufferLen) {
                int[] iArr = this.intBuffer;
                int i16 = i14 + 1;
                int i17 = iArr[i14];
                int i18 = i17 & (-2);
                if ((i17 & i13) != 0) {
                    int i19 = i14 + 2;
                    i3 = iArr[i16];
                    i16 = i19;
                } else {
                    i3 = i13;
                }
                i14 = i16;
                int i20 = 0;
                while (i20 < i3) {
                    if (i18 == 2) {
                        i10 = i13;
                        String str = (String) this.objBuffer[i15];
                        if (str == null) {
                            str = "";
                        }
                        String fabricComponentName = FabricNameComponentMapping.getFabricComponentName(str);
                        i15 += 4;
                        Locale locale = Locale.ROOT;
                        int i21 = i14 + 1;
                        Integer numValueOf = Integer.valueOf(this.intBuffer[i14]);
                        i14 += 2;
                        sb2.append(String.format(locale, "CREATE [%d] - layoutable:%d - %s\n", Arrays.copyOf(new Object[]{numValueOf, Integer.valueOf(this.intBuffer[i21]), fabricComponentName}, 3)));
                    } else if (i18 != 4) {
                        if (i18 == 8) {
                            Locale locale2 = Locale.ROOT;
                            Integer numValueOf2 = Integer.valueOf(this.intBuffer[i14]);
                            int i22 = i14 + 2;
                            Integer numValueOf3 = Integer.valueOf(this.intBuffer[i14 + 1]);
                            i14 += 3;
                            sb2.append(String.format(locale2, "INSERT [%d]->[%d] @%d\n", Arrays.copyOf(new Object[]{numValueOf2, numValueOf3, Integer.valueOf(this.intBuffer[i22])}, 3)));
                        } else if (i18 != 16) {
                            String string = "<hidden>";
                            if (i18 == 32) {
                                i11 = i15 + 1;
                                Object obj = this.objBuffer[i15];
                                if (FabricUIManager.IS_DEVELOPMENT_ENVIRONMENT && (obj == null || (string = obj.toString()) == null)) {
                                    string = "<null>";
                                }
                                i12 = i14 + 1;
                                sb2.append(String.format(Locale.ROOT, "UPDATE PROPS [%d]: %s\n", Arrays.copyOf(new Object[]{Integer.valueOf(this.intBuffer[i14]), string}, 2)));
                            } else if (i18 == 64) {
                                i11 = i15 + 1;
                                StateWrapper stateWrapper = (StateWrapper) this.objBuffer[i15];
                                if (FabricUIManager.IS_DEVELOPMENT_ENVIRONMENT && (stateWrapper == null || (string = stateWrapper.toString()) == null)) {
                                    string = "<null>";
                                }
                                i12 = i14 + 1;
                                sb2.append(String.format(Locale.ROOT, "UPDATE STATE [%d]: %s\n", Arrays.copyOf(new Object[]{Integer.valueOf(this.intBuffer[i14]), string}, 2)));
                            } else if (i18 == 128) {
                                Locale locale3 = Locale.ROOT;
                                Integer numValueOf4 = Integer.valueOf(this.intBuffer[i14]);
                                Integer numValueOf5 = Integer.valueOf(this.intBuffer[i14 + 1]);
                                Integer numValueOf6 = Integer.valueOf(this.intBuffer[i14 + 2]);
                                Integer numValueOf7 = Integer.valueOf(this.intBuffer[i14 + 3]);
                                Integer numValueOf8 = Integer.valueOf(this.intBuffer[i14 + 4]);
                                Integer numValueOf9 = Integer.valueOf(this.intBuffer[i14 + 5]);
                                int i23 = i14 + 7;
                                Integer numValueOf10 = Integer.valueOf(this.intBuffer[i14 + 6]);
                                i14 += 8;
                                sb2.append(String.format(locale3, "UPDATE LAYOUT [%d]->[%d]: x:%d y:%d w:%d h:%d displayType:%d layoutDirection:%d\n", Arrays.copyOf(new Object[]{numValueOf4, numValueOf5, numValueOf6, numValueOf7, numValueOf8, numValueOf9, numValueOf10, Integer.valueOf(this.intBuffer[i23])}, 8)));
                            } else if (i18 == 256) {
                                i15++;
                                sb2.append(String.format(Locale.ROOT, "UPDATE EVENTEMITTER [%d]\n", Arrays.copyOf(new Object[]{Integer.valueOf(this.intBuffer[i14])}, 1)));
                                i14++;
                            } else if (i18 == 512) {
                                Locale locale4 = Locale.ROOT;
                                Integer numValueOf11 = Integer.valueOf(this.intBuffer[i14]);
                                Integer numValueOf12 = Integer.valueOf(this.intBuffer[i14 + 1]);
                                Integer numValueOf13 = Integer.valueOf(this.intBuffer[i14 + 2]);
                                int i24 = i14 + 4;
                                Integer numValueOf14 = Integer.valueOf(this.intBuffer[i14 + 3]);
                                i14 += 5;
                                sb2.append(String.format(locale4, "UPDATE PADDING [%d]: top:%d right:%d bottom:%d left:%d\n", Arrays.copyOf(new Object[]{numValueOf11, numValueOf12, numValueOf13, numValueOf14, Integer.valueOf(this.intBuffer[i24])}, 5)));
                            } else {
                                if (i18 != 1024) {
                                    a.f(TAG, "String so far: " + ((Object) sb2));
                                    throw new IllegalArgumentException("Invalid type argument to IntBufferBatchMountItem: " + i18 + " at index: " + i14);
                                }
                                Locale locale5 = Locale.ROOT;
                                Integer numValueOf15 = Integer.valueOf(this.intBuffer[i14]);
                                Integer numValueOf16 = Integer.valueOf(this.intBuffer[i14 + 1]);
                                Integer numValueOf17 = Integer.valueOf(this.intBuffer[i14 + 2]);
                                int i25 = i14 + 4;
                                Integer numValueOf18 = Integer.valueOf(this.intBuffer[i14 + 3]);
                                i14 += 5;
                                sb2.append(String.format(locale5, "UPDATE OVERFLOWINSET [%d]: left:%d top:%d right:%d bottom:%d\n", Arrays.copyOf(new Object[]{numValueOf15, numValueOf16, numValueOf17, numValueOf18, Integer.valueOf(this.intBuffer[i25])}, 5)));
                            }
                            i15 = i11;
                            i14 = i12;
                        } else {
                            Locale locale6 = Locale.ROOT;
                            Integer numValueOf19 = Integer.valueOf(this.intBuffer[i14]);
                            int i26 = i14 + 2;
                            Integer numValueOf20 = Integer.valueOf(this.intBuffer[i14 + 1]);
                            i14 += 3;
                            sb2.append(String.format(locale6, "REMOVE [%d]->[%d] @%d\n", Arrays.copyOf(new Object[]{numValueOf19, numValueOf20, Integer.valueOf(this.intBuffer[i26])}, 3)));
                        }
                        i10 = 1;
                    } else {
                        i10 = 1;
                        sb2.append(String.format(Locale.ROOT, "DELETE [%d]\n", Arrays.copyOf(new Object[]{Integer.valueOf(this.intBuffer[i14])}, 1)));
                        i14++;
                    }
                    i20++;
                    i13 = i10;
                }
            }
            String string2 = sb2.toString();
            h.f(string2, "toString(...)");
            return string2;
        } catch (Exception e10) {
            a.g(TAG, "Caught exception trying to print", e10);
            StringBuilder sb3 = new StringBuilder();
            for (int i27 = 0; i27 < this.intBufferLen; i27++) {
                sb3.append(this.intBuffer[i27]);
                sb3.append(", ");
            }
            a.f(TAG, sb3.toString());
            for (int i28 = 0; i28 < this.objBufferLen; i28++) {
                String str2 = TAG;
                Object obj2 = this.objBuffer[i28];
                a.f(str2, obj2 != null ? String.valueOf(obj2) : TmpConstant.GROUP_ROLE_UNKNOWN);
            }
            return "";
        }
    }
}

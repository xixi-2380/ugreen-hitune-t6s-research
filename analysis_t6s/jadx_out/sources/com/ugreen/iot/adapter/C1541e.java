package com.ugreen.iot.adapter;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aitsuki.swipe.SwipeLayout;
import com.luck.picture.lib.config.FileSizeUnit;
import com.ugreen.data.DeviceBean;
import com.ugreen.data.EarphonesDeviceState;
import com.ugreen.db.room.base.model.datamanager.DMFile;
import com.ugreen.db.room.base.model.datamanager.RecordingsEntity;
import com.ugreen.iot.R;
import com.ugreen.iot.ui.dev.ScanDeviceOldActivity;
import com.ugreen.uikit.widget.UCheckBox;
import com.yalantis.ucrop.view.CropImageView;
import j$.util.DesugarTimeZone;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;
import java.util.TreeSet;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: com.ugreen.iot.adapter.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C1541e implements p051dc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f28284b;

    public /* synthetic */ C1541e(Object obj, int i3) {
        this.f28283a = i3;
        this.f28284b = obj;
    }

    /* JADX WARN: Type inference failed for: r3v39, types: [java.lang.Object, java.util.Map] */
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
    @Override // p051dc.p
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i3;
        String strA;
        String str;
        final int i10;
        int i11 = this.f28283a;
        int i12 = 6;
        int i13 = 2;
        kotlin.m mVar = kotlin.m.f33901a;
        Object obj5 = this.f28284b;
        switch (i11) {
            case 0:
                final C1546j c1546j = (C1546j) obj5;
                final com.ugreen.common.base.a holder = (com.ugreen.common.base.a) obj;
                final F9.K binding = (F9.K) obj2;
                final DMFile item = (DMFile) obj3;
                Integer num = (Integer) obj4;
                final int iIntValue = num.intValue();
                kotlin.jvm.internal.h.g(holder, "holder");
                kotlin.jvm.internal.h.g(binding, "binding");
                TextView textView = binding.f1835i;
                TextView textView2 = binding.k;
                TextView textView3 = binding.f1834h;
                ImageView imageView = binding.f1830d;
                SwipeLayout swipeLayout = binding.c;
                kotlin.jvm.internal.h.g(item, "item");
                View view = binding.f1833g;
                final int i14 = 0;
                view.setVisibility(0);
                view.setOnTouchListener(new View.OnTouchListener() { // from class: com.ugreen.iot.adapter.f
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view2, MotionEvent motionEvent) {
                        switch (i14) {
                            case 0:
                                C1546j c1546j2 = c1546j;
                                if (c1546j2.f28301i != holder.getBindingAdapterPosition()) {
                                    int size = c1546j2.f27552a.size();
                                    int i15 = c1546j2.f28301i;
                                    if (i15 >= 0 && i15 < size) {
                                        c1546j2.notifyItemChanged(i15);
                                        c1546j2.f28301i = -1;
                                        return true;
                                    }
                                }
                                return false;
                            default:
                                if (motionEvent.getAction() != 2) {
                                    return false;
                                }
                                C1546j c1546j3 = c1546j;
                                int i16 = c1546j3.f28301i;
                                com.ugreen.common.base.a aVar = holder;
                                if (i16 == aVar.getBindingAdapterPosition()) {
                                    return false;
                                }
                                int size2 = c1546j3.f27552a.size();
                                int i17 = c1546j3.f28301i;
                                if (i17 >= 0 && i17 < size2) {
                                    c1546j3.notifyItemChanged(i17);
                                }
                                c1546j3.f28301i = aVar.getBindingAdapterPosition();
                                return false;
                        }
                    }
                });
                final int i15 = 0;
                view.setOnClickListener(new View.OnClickListener() { // from class: com.ugreen.iot.adapter.g
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        switch (i15) {
                            case 0:
                                C1546j c1546j2 = (C1546j) c1546j;
                                F9.K k = (F9.K) binding;
                                DMFile dMFile = (DMFile) item;
                                int bindingAdapterPosition = holder.getBindingAdapterPosition();
                                boolean z10 = c1546j2.f28299g;
                                TreeSet treeSet = c1546j2.f28300h;
                                if (!z10) {
                                    int size = c1546j2.f27552a.size();
                                    int i16 = c1546j2.f28301i;
                                    if (i16 >= 0 && i16 < size) {
                                        c1546j2.notifyItemChanged(i16);
                                        c1546j2.f28301i = -1;
                                    } else {
                                        Function2 function2 = c1546j2.f28297e;
                                        if (function2 != null) {
                                            function2.invoke(Integer.valueOf(bindingAdapterPosition), dMFile);
                                        }
                                    }
                                } else {
                                    ImageView imageView2 = k.f1830d;
                                    imageView2.setSelected(!imageView2.isSelected());
                                    if (k.f1830d.isSelected()) {
                                        treeSet.add(Integer.valueOf(bindingAdapterPosition));
                                    } else {
                                        treeSet.remove(Integer.valueOf(bindingAdapterPosition));
                                    }
                                    com.ugreen.iot.ui.fragment.datamanager.b bVar = c1546j2.f28296d;
                                    if (bVar != null) {
                                        bVar.invoke(Integer.valueOf(bindingAdapterPosition), dMFile);
                                    }
                                }
                                break;
                            default:
                                C1560y c1560y = (C1560y) c1546j;
                                F9.O o3 = (F9.O) binding;
                                p048d9.a aVar = (p048d9.a) item;
                                int bindingAdapterPosition2 = holder.getBindingAdapterPosition();
                                boolean z11 = c1560y.f28333f;
                                TreeSet treeSet2 = c1560y.f28334g;
                                if (!z11) {
                                    Function2 function3 = c1560y.f28331d;
                                    if (function3 != null) {
                                        function3.invoke(Integer.valueOf(bindingAdapterPosition2), aVar);
                                    }
                                } else {
                                    UCheckBox uCheckBox = o3.f1847b;
                                    uCheckBox.setChecked(!uCheckBox.isChecked());
                                    if (o3.f1847b.isChecked()) {
                                        treeSet2.add(Integer.valueOf(bindingAdapterPosition2));
                                    } else {
                                        treeSet2.remove(Integer.valueOf(bindingAdapterPosition2));
                                    }
                                    com.ugreen.iot.ui.fragment.datamanager.b bVar2 = c1560y.c;
                                    if (bVar2 != null) {
                                        bVar2.invoke(Integer.valueOf(bindingAdapterPosition2), aVar);
                                    }
                                }
                                break;
                        }
                    }
                });
                if (c1546j.f28301i != iIntValue) {
                    swipeLayout.a();
                }
                Object tag = swipeLayout.getTag();
                ArrayList arrayList = swipeLayout.f14764n;
                C1545i c1545i = tag instanceof C1545i ? (C1545i) tag : null;
                if (c1545i != null) {
                    arrayList.remove(c1545i);
                }
                final int i16 = 1;
                swipeLayout.setOnTouchListener(new View.OnTouchListener() { // from class: com.ugreen.iot.adapter.f
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view2, MotionEvent motionEvent) {
                        switch (i16) {
                            case 0:
                                C1546j c1546j2 = c1546j;
                                if (c1546j2.f28301i != holder.getBindingAdapterPosition()) {
                                    int size = c1546j2.f27552a.size();
                                    int i17 = c1546j2.f28301i;
                                    if (i17 >= 0 && i17 < size) {
                                        c1546j2.notifyItemChanged(i17);
                                        c1546j2.f28301i = -1;
                                        return true;
                                    }
                                }
                                return false;
                            default:
                                if (motionEvent.getAction() != 2) {
                                    return false;
                                }
                                C1546j c1546j3 = c1546j;
                                int i18 = c1546j3.f28301i;
                                com.ugreen.common.base.a aVar = holder;
                                if (i18 == aVar.getBindingAdapterPosition()) {
                                    return false;
                                }
                                int size2 = c1546j3.f27552a.size();
                                int i19 = c1546j3.f28301i;
                                if (i19 >= 0 && i19 < size2) {
                                    c1546j3.notifyItemChanged(i19);
                                }
                                c1546j3.f28301i = aVar.getBindingAdapterPosition();
                                return false;
                        }
                    }
                });
                Object tag2 = swipeLayout.getTag();
                if (tag2 == null) {
                    tag2 = new C1545i(c1546j, holder);
                }
                C1545i c1545i2 = (C1545i) tag2;
                swipeLayout.setTag(c1545i2);
                arrayList.add(c1545i2);
                imageView.setVisibility(c1546j.f28299g ? 0 : 8);
                imageView.setSelected(c1546j.f28300h.contains(num));
                textView3.setVisibility(8);
                binding.j.setText(item.getFile().getName());
                RecordingsEntity recordingsEntity = (RecordingsEntity) kotlin.collections.s.M0(item.getRecordings());
                if (recordingsEntity != null) {
                    long startTime = recordingsEntity.getStartTime();
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault());
                    simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("GMT+8"));
                    String str2 = simpleDateFormat.format(new Date(startTime));
                    kotlin.jvm.internal.h.f(str2, "format(...)");
                    textView2.setText(str2);
                    long duration = (recordingsEntity.getDuration() + ((long) 999)) / ((long) 1000);
                    long j = 3600;
                    long j2 = duration / j;
                    long j3 = duration % j;
                    long j9 = 60;
                    long j10 = j3 / j9;
                    long j11 = duration % j9;
                    textView.setText(j2 > 0 ? String.format(Locale.getDefault(), "%02d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j2), Long.valueOf(j10), Long.valueOf(j11)}, 3)) : String.format(Locale.getDefault(), "%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j10), Long.valueOf(j11)}, 2)));
                    ImageView imageView2 = binding.f1829b;
                    p281x9.w type = recordingsEntity.getType();
                    type.getClass();
                    if (type instanceof p281x9.v) {
                        i3 = R.drawable.ic_file_simultaneous_interpretation;
                    } else {
                        p281x9.w type2 = recordingsEntity.getType();
                        type2.getClass();
                        if (type2 instanceof p281x9.u) {
                            i3 = R.drawable.ic_file_live_recording;
                        } else {
                            p281x9.w type3 = recordingsEntity.getType();
                            type3.getClass();
                            if (type3 instanceof p281x9.r) {
                                i3 = R.drawable.ic_file_call_recording;
                            } else {
                                p281x9.w type4 = recordingsEntity.getType();
                                type4.getClass();
                                i3 = type4 instanceof p281x9.s ? R.drawable.ic_file_meeting_recording : R.drawable.ic_record_type_unknown;
                            }
                        }
                    }
                    imageView2.setImageResource(i3);
                } else {
                    textView2.setText("");
                    textView.setText("");
                }
                p264v9.a device = item.getDevice();
                textView3.setText(device != null ? device.f37955d : null);
                final int i17 = 0;
                binding.f1832f.setOnClickListener(new View.OnClickListener() { // from class: com.ugreen.iot.adapter.h
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        switch (i17) {
                            case 0:
                                Function2 function2 = c1546j.c;
                                if (function2 != null) {
                                    function2.invoke(Integer.valueOf(iIntValue), item);
                                }
                                break;
                            default:
                                Function2 function3 = c1546j.f28298f;
                                if (function3 != null) {
                                    function3.invoke(kotlin.reflect.full.a.H(Integer.valueOf(iIntValue)), kotlin.reflect.full.a.H(item));
                                }
                                break;
                        }
                    }
                });
                final int i18 = 1;
                binding.f1831e.setOnClickListener(new View.OnClickListener() { // from class: com.ugreen.iot.adapter.h
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        switch (i18) {
                            case 0:
                                Function2 function2 = c1546j.c;
                                if (function2 != null) {
                                    function2.invoke(Integer.valueOf(iIntValue), item);
                                }
                                break;
                            default:
                                Function2 function3 = c1546j.f28298f;
                                if (function3 != null) {
                                    function3.invoke(kotlin.reflect.full.a.H(Integer.valueOf(iIntValue)), kotlin.reflect.full.a.H(item));
                                }
                                break;
                        }
                    }
                });
                break;
            case 1:
                C1557v c1557v = (C1557v) obj5;
                F9.M binding2 = (F9.M) obj2;
                p022b9.f item2 = (p022b9.f) obj3;
                ((Integer) obj4).getClass();
                kotlin.jvm.internal.h.g((com.ugreen.common.base.a) obj, "holder");
                kotlin.jvm.internal.h.g(binding2, "binding");
                kotlin.jvm.internal.h.g(item2, "item");
                binding2.c.setText(item2.getName());
                J j12 = new J(c1557v.c, c1557v.f28324d);
                RecyclerView recyclerView = binding2.f1838b;
                GridLayoutManager gridLayoutManager = new GridLayoutManager(2);
                gridLayoutManager.f13309g = new C1556u(j12, 0);
                recyclerView.setLayoutManager(gridLayoutManager);
                recyclerView.setAdapter(j12);
                ArrayList arrayList2 = new ArrayList();
                for (p022b9.h hVar : item2.getSubGroups()) {
                    if (hVar.getId() != null) {
                        arrayList2.add(hVar);
                    }
                    arrayList2.addAll(hVar.getItems());
                }
                j12.a(arrayList2, null);
                break;
            case 2:
                final C1560y c1560y = (C1560y) obj5;
                final com.ugreen.common.base.a holder2 = (com.ugreen.common.base.a) obj;
                final F9.O binding3 = (F9.O) obj2;
                final p048d9.a item3 = (p048d9.a) obj3;
                Integer num2 = (Integer) obj4;
                int iIntValue2 = num2.intValue();
                kotlin.jvm.internal.h.g(holder2, "holder");
                kotlin.jvm.internal.h.g(binding3, "binding");
                kotlin.jvm.internal.h.g(item3, "item");
                View view2 = binding3.f1848d;
                view2.setVisibility(0);
                final int i19 = 1;
                view2.setOnClickListener(new View.OnClickListener() { // from class: com.ugreen.iot.adapter.g
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                        switch (i19) {
                            case 0:
                                C1546j c1546j2 = (C1546j) c1560y;
                                F9.K k = (F9.K) binding3;
                                DMFile dMFile = (DMFile) item3;
                                int bindingAdapterPosition = holder2.getBindingAdapterPosition();
                                boolean z10 = c1546j2.f28299g;
                                TreeSet treeSet = c1546j2.f28300h;
                                if (!z10) {
                                    int size = c1546j2.f27552a.size();
                                    int i110 = c1546j2.f28301i;
                                    if (i110 >= 0 && i110 < size) {
                                        c1546j2.notifyItemChanged(i110);
                                        c1546j2.f28301i = -1;
                                    } else {
                                        Function2 function2 = c1546j2.f28297e;
                                        if (function2 != null) {
                                            function2.invoke(Integer.valueOf(bindingAdapterPosition), dMFile);
                                        }
                                    }
                                } else {
                                    ImageView imageView3 = k.f1830d;
                                    imageView3.setSelected(!imageView3.isSelected());
                                    if (k.f1830d.isSelected()) {
                                        treeSet.add(Integer.valueOf(bindingAdapterPosition));
                                    } else {
                                        treeSet.remove(Integer.valueOf(bindingAdapterPosition));
                                    }
                                    com.ugreen.iot.ui.fragment.datamanager.b bVar = c1546j2.f28296d;
                                    if (bVar != null) {
                                        bVar.invoke(Integer.valueOf(bindingAdapterPosition), dMFile);
                                    }
                                }
                                break;
                            default:
                                C1560y c1560y2 = (C1560y) c1560y;
                                F9.O o3 = (F9.O) binding3;
                                p048d9.a aVar = (p048d9.a) item3;
                                int bindingAdapterPosition2 = holder2.getBindingAdapterPosition();
                                boolean z11 = c1560y2.f28333f;
                                TreeSet treeSet2 = c1560y2.f28334g;
                                if (!z11) {
                                    Function2 function3 = c1560y2.f28331d;
                                    if (function3 != null) {
                                        function3.invoke(Integer.valueOf(bindingAdapterPosition2), aVar);
                                    }
                                } else {
                                    UCheckBox uCheckBox = o3.f1847b;
                                    uCheckBox.setChecked(!uCheckBox.isChecked());
                                    if (o3.f1847b.isChecked()) {
                                        treeSet2.add(Integer.valueOf(bindingAdapterPosition2));
                                    } else {
                                        treeSet2.remove(Integer.valueOf(bindingAdapterPosition2));
                                    }
                                    com.ugreen.iot.ui.fragment.datamanager.b bVar2 = c1560y2.c;
                                    if (bVar2 != null) {
                                        bVar2.invoke(Integer.valueOf(bindingAdapterPosition2), aVar);
                                    }
                                }
                                break;
                        }
                    }
                });
                UCheckBox uCheckBox = binding3.f1847b;
                uCheckBox.setVisibility(c1560y.f28333f ? 0 : 8);
                uCheckBox.setChecked(c1560y.f28334g.contains(num2));
                TextView textView4 = binding3.f1849e;
                Context context = binding3.f1846a.getContext();
                kotlin.jvm.internal.h.f(context, "getContext(...)");
                ?? r3 = com.ugreen.iot.utils.p.f29095a;
                String string = kotlin.text.q.l1(item3.getSoftwarePackageSerialNo()).toString();
                Locale ROOT = Locale.ROOT;
                kotlin.jvm.internal.h.f(ROOT, "ROOT");
                String lowerCase = string.toLowerCase(ROOT);
                kotlin.jvm.internal.h.f(lowerCase, "toLowerCase(...)");
                Integer num3 = (Integer) r3.get(lowerCase);
                if (num3 != null) {
                    strA = context.getString(num3.intValue());
                    kotlin.jvm.internal.h.f(strA, "getString(...)");
                } else {
                    strA = item3.getName();
                }
                textView4.setText(strA);
                TextView textView5 = binding3.f1850f;
                if (item3.i() < 1024) {
                    str = item3.i() + "B";
                } else if (item3.i() < FileSizeUnit.MB) {
                    str = ((long) Math.rint(item3.i() / 1024.0d)) + "KB";
                } else if (item3.i() < FileSizeUnit.GB) {
                    str = ((long) Math.rint(item3.i() / 1048576.0d)) + "MB";
                } else {
                    str = ((long) Math.rint(item3.i() / 1.073741824E9d)) + "GB";
                }
                textView5.setText(str);
                binding3.c.setOnClickListener(new ViewOnClickListenerC1559x(c1560y, iIntValue2, item3));
                break;
            case 3:
                final G g3 = (G) obj5;
                androidx.fragment.app.M m2 = g3.c;
                F9.N binding4 = (F9.N) obj2;
                final DeviceBean item4 = (DeviceBean) obj3;
                ((Integer) obj4).getClass();
                kotlin.jvm.internal.h.g((com.ugreen.common.base.a) obj, "holder");
                kotlin.jvm.internal.h.g(binding4, "binding");
                TextView textView6 = binding4.f1844g;
                ImageView imageView3 = binding4.f1841d;
                TextView textView7 = binding4.f1842e;
                ImageView imageView4 = binding4.c;
                RelativeLayout relativeLayout = binding4.f1839a;
                kotlin.jvm.internal.h.g(item4, "item");
                binding4.f1843f.setText(item4.getName());
                ImageView imageView5 = binding4.f1840b;
                String shortImageSrc = item4.getShortImageSrc();
                coil.g gVarA = coil.a.a(imageView5.getContext());
                coil.request.h hVar2 = new coil.request.h(imageView5.getContext());
                hVar2.c = shortImageSrc;
                hVar2.b(imageView5);
                ((coil.i) gVarA).b(hVar2.a());
                if (p174n9.a.d()) {
                    textView7.setText(item4.getBleMac());
                } else {
                    textView7.setText("");
                }
                Integer state = item4.getState();
                int value = EarphonesDeviceState.Connected.getValue();
                if (state != null && state.intValue() == value && kotlin.jvm.internal.h.b(item4.getConnectState(), Boolean.TRUE)) {
                    imageView3.setImageResource(R.drawable.ic_state_connected);
                    textView6.setText(m2.getString(R.string.connected));
                } else {
                    imageView3.setImageResource(R.drawable.ic_state_disconnect);
                    textView6.setText(m2.getString(R.string.not_connected));
                }
                if (g3.f28238f) {
                    kotlin.jvm.internal.h.f(relativeLayout, "getRoot(...)");
                    g3.d(relativeLayout);
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(relativeLayout, "translationX", CropImageView.DEFAULT_ASPECT_RATIO, -10.0f, 10.0f, -10.0f, 10.0f, CropImageView.DEFAULT_ASPECT_RATIO);
                    objectAnimatorOfFloat.setDuration(500L);
                    objectAnimatorOfFloat.setRepeatCount(-1);
                    objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
                    g3.f28240h.put(relativeLayout, objectAnimatorOfFloat);
                    objectAnimatorOfFloat.start();
                    if (item4.equals(g3.f28239g)) {
                        relativeLayout.setAlpha(0.7f);
                        relativeLayout.setScaleX(0.95f);
                        relativeLayout.setScaleY(0.95f);
                        i10 = 0;
                        imageView4.setVisibility(0);
                    } else {
                        i10 = 0;
                        relativeLayout.setAlpha(1.0f);
                        relativeLayout.setScaleX(1.0f);
                        relativeLayout.setScaleY(1.0f);
                        imageView4.setVisibility(8);
                    }
                    relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.ugreen.iot.adapter.E
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view3) {
                            switch (i10) {
                                case 0:
                                    G g10 = g3;
                                    DeviceBean deviceBean = item4;
                                    g10.c(deviceBean);
                                    g10.f28236d.invoke(deviceBean);
                                    break;
                                default:
                                    g3.f28236d.invoke(item4);
                                    break;
                            }
                        }
                    });
                } else {
                    kotlin.jvm.internal.h.f(relativeLayout, "getRoot(...)");
                    g3.d(relativeLayout);
                    relativeLayout.setAlpha(1.0f);
                    relativeLayout.setScaleX(1.0f);
                    relativeLayout.setScaleY(1.0f);
                    imageView4.setVisibility(8);
                    final int i20 = 1;
                    relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.ugreen.iot.adapter.E
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view3) {
                            switch (i20) {
                                case 0:
                                    G g10 = g3;
                                    DeviceBean deviceBean = item4;
                                    g10.c(deviceBean);
                                    g10.f28236d.invoke(deviceBean);
                                    break;
                                default:
                                    g3.f28236d.invoke(item4);
                                    break;
                            }
                        }
                    });
                }
                relativeLayout.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.ugreen.iot.adapter.F
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view3) {
                        G g10 = g3;
                        if (g10.f28238f) {
                            return true;
                        }
                        g10.f28237e.invoke(item4);
                        return true;
                    }
                });
                break;
            case 4:
                J j13 = (J) obj5;
                F9.Q binding5 = (F9.Q) obj2;
                p022b9.f item5 = (p022b9.f) obj3;
                ((Integer) obj4).getClass();
                kotlin.jvm.internal.h.g((com.ugreen.common.base.a) obj, "holder");
                kotlin.jvm.internal.h.g(binding5, "binding");
                kotlin.jvm.internal.h.g(item5, "item");
                TextView textView8 = binding5.f1853a;
                textView8.setText(item5.getName());
                p022b9.f fVar = (p022b9.f) j13.f28253e;
                textView8.setSelected(fVar != null && fVar.getId() == item5.getId());
                textView8.setOnClickListener(new Y5.k(i13, j13, item5));
                break;
            case 5:
                P p3 = (P) obj5;
                F9.Y binding6 = (F9.Y) obj2;
                p008a9.c item6 = (p008a9.c) obj3;
                ((Integer) obj4).getClass();
                kotlin.jvm.internal.h.g((com.ugreen.common.base.a) obj, "holder");
                kotlin.jvm.internal.h.g(binding6, "binding");
                TextView textView9 = binding6.c;
                AppCompatImageView appCompatImageView = binding6.f1868b;
                kotlin.jvm.internal.h.g(item6, "item");
                binding6.f1869d.setText(item6.c());
                if (p174n9.a.d()) {
                    textView9.setText(item6.a());
                } else {
                    textView9.setText("");
                }
                p022b9.g gVarF = item6.f();
                String image = gVarF != null ? gVarF.getImage() : null;
                if (image == null || image.length() == 0) {
                    String strB = item6.b();
                    if (strB == null || strB.length() == 0) {
                        coil.g gVarA2 = coil.a.a(appCompatImageView.getContext());
                        coil.request.h hVar3 = new coil.request.h(appCompatImageView.getContext());
                        hVar3.c = null;
                        hVar3.b(appCompatImageView);
                        ((coil.i) gVarA2).b(hVar3.a());
                    } else {
                        Uri uri = Uri.parse("android.resource://" + p3.f28263d.getPackageName() + "/mipmap/" + item6.b());
                        coil.g gVarA3 = coil.a.a(appCompatImageView.getContext());
                        coil.request.h hVar4 = new coil.request.h(appCompatImageView.getContext());
                        hVar4.c = uri;
                        hVar4.b(appCompatImageView);
                        ((coil.i) gVarA3).b(hVar4.a());
                    }
                } else {
                    p022b9.g gVarF2 = item6.f();
                    kotlin.jvm.internal.h.d(gVarF2);
                    String image2 = gVarF2.getImage();
                    coil.g gVarA4 = coil.a.a(appCompatImageView.getContext());
                    coil.request.h hVar5 = new coil.request.h(appCompatImageView.getContext());
                    hVar5.c = image2;
                    hVar5.b(appCompatImageView);
                    ((coil.i) gVarA4).b(hVar5.a());
                }
                binding6.f1867a.setOnClickListener(new Y5.k(5, p3, item6));
                break;
            case 6:
                P p10 = (P) obj5;
                F9.X binding7 = (F9.X) obj2;
                p008a9.c item7 = (p008a9.c) obj3;
                ((Integer) obj4).getClass();
                kotlin.jvm.internal.h.g((com.ugreen.common.base.a) obj, "holder");
                kotlin.jvm.internal.h.g(binding7, "binding");
                TextView textView10 = binding7.c;
                AppCompatImageView appCompatImageView2 = binding7.f1865b;
                kotlin.jvm.internal.h.g(item7, "item");
                binding7.f1866d.setText(item7.c());
                if (p174n9.a.d()) {
                    textView10.setText(item7.a());
                } else {
                    textView10.setText("");
                }
                p022b9.g gVarF3 = item7.f();
                String image3 = gVarF3 != null ? gVarF3.getImage() : null;
                if (image3 == null || image3.length() == 0) {
                    String strB2 = item7.b();
                    if (strB2 == null || strB2.length() == 0) {
                        coil.g gVarA5 = coil.a.a(appCompatImageView2.getContext());
                        coil.request.h hVar6 = new coil.request.h(appCompatImageView2.getContext());
                        hVar6.c = null;
                        hVar6.b(appCompatImageView2);
                        ((coil.i) gVarA5).b(hVar6.a());
                    } else {
                        Uri uri2 = Uri.parse("android.resource://" + p10.f28263d.getPackageName() + "/mipmap/" + item7.b());
                        coil.g gVarA6 = coil.a.a(appCompatImageView2.getContext());
                        coil.request.h hVar7 = new coil.request.h(appCompatImageView2.getContext());
                        hVar7.c = uri2;
                        hVar7.b(appCompatImageView2);
                        ((coil.i) gVarA6).b(hVar7.a());
                    }
                } else {
                    p022b9.g gVarF4 = item7.f();
                    kotlin.jvm.internal.h.d(gVarF4);
                    String image4 = gVarF4.getImage();
                    coil.g gVarA7 = coil.a.a(appCompatImageView2.getContext());
                    coil.request.h hVar8 = new coil.request.h(appCompatImageView2.getContext());
                    hVar8.c = image4;
                    hVar8.b(appCompatImageView2);
                    ((coil.i) gVarA7).b(hVar8.a());
                }
                binding7.f1864a.setOnClickListener(new Y5.k(i12, p10, item7));
                break;
            case 7:
                J j14 = (J) obj5;
                F9.Z binding8 = (F9.Z) obj2;
                p008a9.c item8 = (p008a9.c) obj3;
                ((Integer) obj4).getClass();
                kotlin.jvm.internal.h.g((com.ugreen.common.base.a) obj, "holder");
                kotlin.jvm.internal.h.g(binding8, "binding");
                AppCompatImageView appCompatImageView3 = binding8.f1871b;
                kotlin.jvm.internal.h.g(item8, "item");
                binding8.f1872d.setText(item8.c());
                TextView textView11 = binding8.c;
                textView11.setVisibility(p174n9.a.d() ? 0 : 8);
                if (p174n9.a.d()) {
                    textView11.setText(item8.a());
                } else {
                    textView11.setText("");
                }
                p022b9.g gVarF5 = item8.f();
                String image5 = gVarF5 != null ? gVarF5.getImage() : null;
                if (image5 == null || image5.length() == 0) {
                    String strB3 = item8.b();
                    if (strB3 == null || strB3.length() == 0) {
                        coil.g gVarA8 = coil.a.a(appCompatImageView3.getContext());
                        coil.request.h hVar9 = new coil.request.h(appCompatImageView3.getContext());
                        hVar9.c = null;
                        hVar9.b(appCompatImageView3);
                        ((coil.i) gVarA8).b(hVar9.a());
                    } else {
                        Uri uri3 = Uri.parse("android.resource://" + ((ScanDeviceOldActivity) j14.f28252d).getPackageName() + "/mipmap/" + item8.b());
                        coil.g gVarA9 = coil.a.a(appCompatImageView3.getContext());
                        coil.request.h hVar10 = new coil.request.h(appCompatImageView3.getContext());
                        hVar10.c = uri3;
                        hVar10.b(appCompatImageView3);
                        ((coil.i) gVarA9).b(hVar10.a());
                    }
                } else {
                    p022b9.g gVarF6 = item8.f();
                    kotlin.jvm.internal.h.d(gVarF6);
                    String image6 = gVarF6.getImage();
                    coil.g gVarA10 = coil.a.a(appCompatImageView3.getContext());
                    coil.request.h hVar11 = new coil.request.h(appCompatImageView3.getContext());
                    hVar11.c = image6;
                    hVar11.b(appCompatImageView3);
                    ((coil.i) gVarA10).b(hVar11.a());
                }
                break;
            default:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                String mac = (String) obj2;
                String serviceUUID = (String) obj3;
                String characteristicUUID = (String) obj4;
                kotlin.jvm.internal.h.g(mac, "mac");
                kotlin.jvm.internal.h.g(serviceUUID, "serviceUUID");
                kotlin.jvm.internal.h.g(characteristicUUID, "characteristicUUID");
                ((com.ugreen.iot.ui.fragment.home.c) obj5).invoke(bool, mac, serviceUUID, characteristicUUID);
                break;
        }
        return mVar;
    }
}

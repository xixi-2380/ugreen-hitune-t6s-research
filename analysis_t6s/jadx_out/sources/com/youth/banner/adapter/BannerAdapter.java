package com.youth.banner.adapter;

import Y5.k;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.AbstractC0979f0;
import androidx.recyclerview.widget.M0;
import com.ugreen.iot.adapter.ViewOnClickListenerC1559x;
import com.youth.banner.R;
import com.youth.banner.holder.IViewHolder;
import com.youth.banner.listener.OnBannerListener;
import com.youth.banner.util.BannerUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class BannerAdapter<T, VH extends M0> extends AbstractC0979f0 implements IViewHolder<T, VH> {
    protected List<T> mDatas = new ArrayList();
    private int mIncreaseCount = 2;
    private OnBannerListener<T> mOnBannerListener;
    private VH mViewHolder;

    public BannerAdapter(List<T> list) {
        setDatas(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolder$0(Object obj, int i3, View view) {
        this.mOnBannerListener.OnBannerClick(obj, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public /* synthetic */ void lambda$onCreateViewHolder$1(M0 m2, View view) {
        if (this.mOnBannerListener != null) {
            Object tag = m2.itemView.getTag(R.id.banner_data_key);
            this.mOnBannerListener.OnBannerClick((T) tag, ((Integer) m2.itemView.getTag(R.id.banner_pos_key)).intValue());
        }
    }

    public T getData(int i3) {
        if (i3 > this.mDatas.size() - 1) {
            return null;
        }
        return this.mDatas.get(i3);
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public int getItemCount() {
        return getRealCount() > 1 ? getRealCount() + this.mIncreaseCount : getRealCount();
    }

    public int getRealCount() {
        List<T> list = this.mDatas;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public T getRealData(int i3) {
        int realPosition = getRealPosition(i3);
        if (realPosition > this.mDatas.size() - 1) {
            return null;
        }
        return this.mDatas.get(realPosition);
    }

    public int getRealPosition(int i3) {
        return BannerUtils.getRealPosition(this.mIncreaseCount == 2, i3, getRealCount());
    }

    public VH getViewHolder() {
        return this.mViewHolder;
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public final void onBindViewHolder(VH vh, int i3) {
        this.mViewHolder = vh;
        int realPosition = getRealPosition(i3);
        T t3 = this.mDatas.get(realPosition);
        vh.itemView.setTag(R.id.banner_data_key, t3);
        vh.itemView.setTag(R.id.banner_pos_key, Integer.valueOf(realPosition));
        onBindView(vh, this.mDatas.get(realPosition), realPosition, getRealCount());
        if (this.mOnBannerListener != null) {
            vh.itemView.setOnClickListener(new ViewOnClickListenerC1559x(this, t3, realPosition, 1));
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public VH onCreateViewHolder(ViewGroup viewGroup, int i3) {
        VH vhOnCreateHolder = onCreateHolder(viewGroup, i3);
        vhOnCreateHolder.itemView.setOnClickListener(new k(10, this, vhOnCreateHolder));
        return vhOnCreateHolder;
    }

    public void setDatas(List<T> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        this.mDatas.clear();
        this.mDatas.addAll(list);
        notifyDataSetChanged();
    }

    public void setIncreaseCount(int i3) {
        this.mIncreaseCount = i3;
    }

    public void setOnBannerListener(OnBannerListener<T> onBannerListener) {
        this.mOnBannerListener = onBannerListener;
    }
}

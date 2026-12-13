package com.fongmi.android.tv.ui.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.fongmi.android.tv.bean.Vod;
import com.fongmi.android.tv.databinding.AdapterSectionBinding;
import com.fongmi.android.tv.databinding.AdapterVodRectBinding;
import com.fongmi.android.tv.ui.base.BaseVodHolder;
import com.fongmi.android.tv.ui.holder.VodRectHolder;

import java.util.ArrayList;
import java.util.List;

/**
 * 推荐页分区适配器：热播推荐（接口首页列表前 6 部）+ 最新上线（其余，接口顺序）。
 * 数据全部来自导入接口的 homeContent，无假数据。
 */
public class HomeSectionAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private static final int TYPE_HEADER = 0;
    private static final int TYPE_VOD = 1;
    private static final int HOT_COUNT = 6;

    private final VodAdapter.OnClickListener listener;
    private final Runnable moreListener;
    private final int[] size;
    private final List<Object> items = new ArrayList<>();

    public HomeSectionAdapter(VodAdapter.OnClickListener listener, Runnable moreListener, int[] size) {
        this.listener = listener;
        this.moreListener = moreListener;
        this.size = size;
    }

    public void setData(List<Vod> list) {
        items.clear();
        if (list != null && !list.isEmpty()) {
            items.add("热播推荐");
            int hot = Math.min(HOT_COUNT, list.size());
            items.addAll(list.subList(0, hot));
            if (list.size() > hot) {
                items.add("最新上线");
                items.addAll(list.subList(hot, list.size()));
            }
        }
        notifyDataSetChanged();
    }

    public void clear() {
        items.clear();
        notifyDataSetChanged();
    }

    public boolean isHeader(int position) {
        return position >= 0 && position < items.size() && items.get(position) instanceof String;
    }

    @Override
    public int getItemViewType(int position) {
        return isHeader(position) ? TYPE_HEADER : TYPE_VOD;
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == TYPE_HEADER) return new HeaderHolder(AdapterSectionBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false));
        return new VodRectHolder(AdapterVodRectBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false), listener).size(size);
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        if (holder instanceof HeaderHolder header) {
            header.binding.title.setText((String) items.get(position));
            header.binding.more.setOnClickListener(v -> moreListener.run());
        } else if (holder instanceof BaseVodHolder vod) {
            vod.initView((Vod) items.get(position));
        }
    }

    @Override
    public void onViewRecycled(@NonNull RecyclerView.ViewHolder holder) {
        if (holder instanceof BaseVodHolder vod) vod.unbind();
    }

    static class HeaderHolder extends RecyclerView.ViewHolder {
        private final AdapterSectionBinding binding;

        HeaderHolder(@NonNull AdapterSectionBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}

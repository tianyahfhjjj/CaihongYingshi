package com.fongmi.android.tv.ui.fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;

import com.bumptech.glide.Glide;
import com.fongmi.android.tv.api.config.VodConfig;
import com.fongmi.android.tv.bean.Vod;
import com.fongmi.android.tv.databinding.AdapterRankBinding;
import com.fongmi.android.tv.databinding.FragmentRankBinding;
import com.fongmi.android.tv.model.SiteViewModel;
import com.fongmi.android.tv.api.SiteApi;
import com.fongmi.android.tv.ui.BuiltinCatalog;
import com.fongmi.android.tv.ui.activity.SearchActivity;
import com.fongmi.android.tv.ui.activity.VideoActivity;
import com.fongmi.android.tv.ui.base.BaseFragment;
import com.fongmi.android.tv.utils.ImgUtil;

import java.util.ArrayList;
import java.util.List;

/** 排行：接口首页推荐列表按接口顺序编号展示，无假数据。 */
public class RankFragment extends BaseFragment {

    private FragmentRankBinding mBinding;
    private RankAdapter mAdapter;

    public static RankFragment newInstance() {
        return new RankFragment();
    }

    @Override
    protected ViewBinding getBinding(@NonNull LayoutInflater inflater, @Nullable ViewGroup container) {
        return mBinding = FragmentRankBinding.inflate(inflater, container, false);
    }

    @Override
    protected void initView() {
        mBinding.recycler.setLayoutManager(new LinearLayoutManager(requireActivity()));
        mBinding.recycler.setAdapter(mAdapter = new RankAdapter());
        SiteViewModel viewModel = new ViewModelProvider(this).get(SiteViewModel.class);
        viewModel.getResult().observe(getViewLifecycleOwner(), result -> {
            mAdapter.setData(result.getList().isEmpty() ? BuiltinCatalog.recommended() : result.getList());
            mBinding.empty.setVisibility(View.GONE);
        });
        if (android.text.TextUtils.isEmpty(VodConfig.getUrl())) {
            mAdapter.setData(BuiltinCatalog.recommended());
            mBinding.empty.setVisibility(View.GONE);
        } else viewModel.homeContent();
    }

    private void onItemClick(Vod item) {
        if (item.isAction() || item.isFolder()) return;
        if (item.getId() != null && item.getId().startsWith("https://archive.org/download/")) {
            VideoActivity.start(requireActivity(), SiteApi.PUSH, item.getId(), item.getName(), item.getPic());
            return;
        }
        String key = VodConfig.get().getHome().getKey();
        if (VodConfig.get().getHome().isIndex()) SearchActivity.start(requireActivity(), item.getName());
        else VideoActivity.start(requireActivity(), key, item.getId(), item.getName(), item.getPic());
    }

    private class RankAdapter extends RecyclerView.Adapter<RankAdapter.Holder> {

        private final List<Vod> items = new ArrayList<>();

        void setData(List<Vod> list) {
            items.clear();
            if (list != null) items.addAll(list);
            notifyDataSetChanged();
        }

        @NonNull
        @Override
        public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            return new Holder(AdapterRankBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false));
        }

        @Override
        public void onBindViewHolder(@NonNull Holder holder, int position) {
            Vod item = items.get(position);
            holder.binding.rank.setText(String.valueOf(position + 1));
            holder.binding.name.setText(item.getName());
            holder.binding.remark.setText(item.getRemarks());
            holder.binding.getRoot().setOnClickListener(v -> onItemClick(item));
            ImgUtil.load(item.getName(), item.getPic(), holder.binding.image);
        }

        @Override
        public void onViewRecycled(@NonNull Holder holder) {
            Glide.with(holder.binding.image).clear(holder.binding.image);
        }

        @Override
        public int getItemCount() {
            return items.size();
        }

        class Holder extends RecyclerView.ViewHolder {
            private final AdapterRankBinding binding;

            Holder(@NonNull AdapterRankBinding binding) {
                super(binding.getRoot());
                this.binding = binding;
            }
        }
    }
}

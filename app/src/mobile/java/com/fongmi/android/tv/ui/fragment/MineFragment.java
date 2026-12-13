package com.fongmi.android.tv.ui.fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;

import com.fongmi.android.tv.BuildConfig;
import com.fongmi.android.tv.api.config.LiveConfig;
import com.fongmi.android.tv.databinding.FragmentMineBinding;
import com.fongmi.android.tv.ui.activity.HistoryActivity;
import com.fongmi.android.tv.ui.activity.HomeActivity;
import com.fongmi.android.tv.ui.activity.KeepActivity;
import com.fongmi.android.tv.ui.activity.LiveActivity;
import com.fongmi.android.tv.ui.base.BaseFragment;
import com.fongmi.android.tv.ui.dialog.ConfigDialog;

/** 我的：追剧收藏 / 观看历史 / 直播 / 接口管理 / 设置聚合入口。 */
public class MineFragment extends BaseFragment {

    private FragmentMineBinding mBinding;

    public static MineFragment newInstance() {
        return new MineFragment();
    }

    @Override
    protected ViewBinding getBinding(@NonNull LayoutInflater inflater, @Nullable ViewGroup container) {
        return mBinding = FragmentMineBinding.inflate(inflater, container, false);
    }

    @Override
    protected void initView() {
        mBinding.version.setText("彩虹影视 v" + BuildConfig.VERSION_NAME);
        mBinding.rowLive.setVisibility(LiveConfig.hasUrl() ? View.VISIBLE : View.GONE);
    }

    @Override
    protected void initEvent() {
        mBinding.rowKeep.setOnClickListener(v -> KeepActivity.start(requireActivity()));
        mBinding.rowHistory.setOnClickListener(v -> HistoryActivity.start(requireActivity()));
        mBinding.rowLive.setOnClickListener(v -> LiveActivity.start(requireActivity()));
        mBinding.rowConfig.setOnClickListener(v -> ConfigDialog.create().vod().show(this));
        mBinding.rowSetting.setOnClickListener(v -> {
            if (getActivity() instanceof HomeActivity) ((HomeActivity) getActivity()).change(1);
        });
    }
}

package com.fongmi.android.tv.ui.fragment;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;

import com.fongmi.android.tv.BuildConfig;
import com.fongmi.android.tv.databinding.FragmentShareBinding;
import com.fongmi.android.tv.ui.base.BaseFragment;

/** 推广：分享 App 与版本信息，无拉新赚钱功能。 */
public class ShareFragment extends BaseFragment {

    private FragmentShareBinding mBinding;

    public static ShareFragment newInstance() {
        return new ShareFragment();
    }

    @Override
    protected ViewBinding getBinding(@NonNull LayoutInflater inflater, @Nullable ViewGroup container) {
        return mBinding = FragmentShareBinding.inflate(inflater, container, false);
    }

    @Override
    protected void initView() {
        mBinding.version.setText("v" + BuildConfig.VERSION_NAME);
    }

    @Override
    protected void initEvent() {
        mBinding.shareBtn.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_SEND);
            intent.setType("text/plain");
            intent.putExtra(Intent.EXTRA_TEXT, "彩虹影视：无广告影视播放器，分类、搜索、追剧、投屏齐全。下载：https://github.com/tianyahfhjjj/CaihongYingshi/releases");
            startActivity(Intent.createChooser(intent, "分享彩虹影视"));
        });
    }
}

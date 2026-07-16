package com.example.myutilsforandroid;

import androidx.fragment.app.Fragment;

import com.squareup.leakcanary.RefWatcher;

public abstract class BaseFragment extends Fragment {
    @Override
    public void onDestroy() {
        super.onDestroy();
        RefWatcher refWatcher = MyApplication.getRefWatcher(getActivity());
        refWatcher.watch(this);
    }
}

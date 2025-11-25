package com.example.boluouitest2zhibo.Fragment;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.boluouitest2zhibo.R;

/**
 * 精選
 */
public class MainVideoFeaturedFragment extends Fragment {

    public MainVideoFeaturedFragment() {
        // Required empty public constructor
    }

    public static MainVideoFeaturedFragment newInstance() {
        MainVideoFeaturedFragment fragment = new MainVideoFeaturedFragment();
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_main_video_featured, container, false);
    }
}
package com.example.boluouitest2zhibo.Fragment;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.boluouitest2zhibo.R;
import com.example.boluouitest2zhibo.bean.CoinPayBean;

import java.util.ArrayList;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link RechargeCoinFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class RechargeCoinFragment extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public RechargeCoinFragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment RechargeCoinFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static RechargeCoinFragment newInstance(String param1, String param2) {
        RechargeCoinFragment fragment = new RechargeCoinFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_recharge_coin, container, false);
    }






    /* renamed from: a */
    public static RechargeCoinFragment m20339a(int i, String str, ArrayList<CoinPayBean> arrayList, String str2, String str3) {
        RechargeCoinFragment rechargeCoinFragment = new RechargeCoinFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("key_pay_channel", i);
        bundle.putString("key_pay_from", str);
        bundle.putParcelableArrayList("key_pay_list", arrayList);
        bundle.putString("key_desc", str2);
        bundle.putString("key_video_id", str3);
        rechargeCoinFragment.setArguments(bundle);
        return rechargeCoinFragment;
    }



}
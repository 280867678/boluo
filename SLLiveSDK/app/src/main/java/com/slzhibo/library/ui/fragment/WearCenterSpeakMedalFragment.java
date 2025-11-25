package com.slzhibo.library.ui.fragment;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
//import android.support.annotation.Nullable;
//import android.support.v4.content.ContextCompat;
//import android.support.v7.widget.LinearLayoutManager;
//import android.support.v7.widget.RecyclerView;
import android.text.Html;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.blankj.utilcode.util.ConvertUtils;
import com.blankj.utilcode.util.ImageUtils;
//import com.slzhibo.library.R$color;
//import com.slzhibo.library.R$drawable;
//import com.slzhibo.library.R$id;
//import com.slzhibo.library.R$layout;
//import com.slzhibo.library.R$string;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.ChatPreviewEntity;
import com.slzhibo.library.model.IconEntity;
import com.slzhibo.library.model.MedalEntity;
import com.slzhibo.library.ui.adapter.WearCenterSpeakMedalListAdapter;
import com.slzhibo.library.ui.adapter.WearCenterSpeakPrefixListAdapter;
import com.slzhibo.library.ui.fragment.WearCenterSpeakMedalFragment;
import com.slzhibo.library.ui.presenter.WearCenterPresenter;
import com.slzhibo.library.ui.view.custom.UserGradeView;
import com.slzhibo.library.ui.view.dialog.confirm.SureCancelDialog;
import com.slzhibo.library.ui.view.divider.RVDividerHorizontalLinear;
import com.slzhibo.library.ui.view.divider.RVDividerLinear;
import com.slzhibo.library.ui.view.emptyview.RecyclerWearCenterEmptyView;
import com.slzhibo.library.ui.view.iview.IWearCenterView;
import com.slzhibo.library.ui.view.span.NetImageSpan;
import com.slzhibo.library.ui.view.span.VerticalImageSpan;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public class WearCenterSpeakMedalFragment extends BaseFragment<WearCenterPresenter> implements IWearCenterView {
    private String curMedalId;
    private String curPrefixId;
    private MedalEntity currentUsedMedal = null;
    private MedalEntity currentUsedPrefix = null;
    private String expGrade;
    private ImageView ivSpeakMedal;
    private ImageView ivSpeakPrefix;
    private List<String> marks;
    private WearCenterSpeakMedalListAdapter medalAdapter;
    private String name;
    private WearCenterSpeakPrefixListAdapter prefixAdapter;
    private RecyclerView rvSpeakMedal;
    private RecyclerView rvSpeakPrefix;
    private TextView tvEmptyMedal;
    private TextView tvEmptyPrefix;
    private TextView tvHaveSpeakMedal;
    private TextView tvHaveSpeakPrefix;
    private TextView tvMedalDesc;
    private TextView tvMedalEndTime;
    private TextView tvPrefixDesc;
    private TextView tvPrefixEndTime;
    private TextView tvPreview;
    private TextView tvSpeakMedalTip;
    private TextView tvSpeakPrefixTip;
    private TextView tvWearSpeakMedal;
    private TextView tvWearSpeakPrefix;
    private UserGradeView userGradeView;

    @Override // com.slzhibo.library.ui.view.iview.IWearCenterView
    public void onAllDataFail() {
    }

    public static WearCenterSpeakMedalFragment newInstance() {
        Bundle bundle = new Bundle();
        WearCenterSpeakMedalFragment wearCenterSpeakMedalFragment = new WearCenterSpeakMedalFragment();
        wearCenterSpeakMedalFragment.setArguments(bundle);
        return wearCenterSpeakMedalFragment;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseFragment
    public WearCenterPresenter createPresenter() {
        return new WearCenterPresenter(this.mContext, this);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public int getLayoutId() {
        return R.layout.fq_achieve_fragment_speak_medal;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public View injectStateView(View view) {
        return view.findViewById(R.id.fl_content_view);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initView(View view, @Nullable Bundle bundle) {
        this.tvSpeakMedalTip = (TextView) view.findViewById(R.id.tv_achieve_speak_medal_tip);
        this.tvSpeakPrefixTip = (TextView) view.findViewById(R.id.tv_achieve_speak_prefix_tip);
        this.ivSpeakMedal = (ImageView) view.findViewById(R.id.iv_achieve_wear_speak_medal);
        this.ivSpeakPrefix = (ImageView) view.findViewById(R.id.iv_achieve_wear_speak_prefix);
        this.tvEmptyMedal = (TextView) view.findViewById(R.id.tv_empty_wear_medal);
        this.tvEmptyPrefix = (TextView) view.findViewById(R.id.tv_empty_wear_prefix);
        this.rvSpeakMedal = (RecyclerView) view.findViewById(R.id.rv_achieve_speak_medal_list);
        this.rvSpeakPrefix = (RecyclerView) view.findViewById(R.id.rv_achieve_speak_prefix_list);
        this.tvWearSpeakMedal = (TextView) view.findViewById(R.id.tv_achieve_wear_speak_medal);
        this.tvWearSpeakPrefix = (TextView) view.findViewById(R.id.tv_achieve_wear_speak_prefix);
        this.tvHaveSpeakMedal = (TextView) view.findViewById(R.id.tv_achieve_have_speak_medal);
        this.tvHaveSpeakPrefix = (TextView) view.findViewById(R.id.tv_achieve_have_speak_prefix);
        this.tvPreview = (TextView) view.findViewById(R.id.tv_chat_text);
        this.tvPrefixDesc = (TextView) view.findViewById(R.id.tv_prefix_desc);
        this.tvPrefixEndTime = (TextView) view.findViewById(R.id.tv_prefix_endTime);
        this.tvMedalDesc = (TextView) view.findViewById(R.id.tv_medal_desc);
        this.tvMedalEndTime = (TextView) view.findViewById(R.id.tv_medal_endTime);
        this.userGradeView = (UserGradeView) view.findViewById(R.id.user_grade_view);
        this.userGradeView.setVisibility(View.GONE);
        initData();
        initAdapter();
    }

    private void initData() {
        this.tvSpeakMedalTip.setText(Html.fromHtml(getString(R.string.fq_achieve_speak_medal_tip)));
        this.tvSpeakPrefixTip.setText(Html.fromHtml(getString(R.string.fq_achieve_speak_prefix_tip)));
        ((WearCenterPresenter) this.mPresenter).getAllData(this.mStateView);
    }

    private void initAdapter() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.mContext);
        linearLayoutManager.setOrientation(RecyclerView.HORIZONTAL);
        this.medalAdapter = new WearCenterSpeakMedalListAdapter(R.layout.fq_achieve_item_wear_center_speak_medal_icon);
        this.rvSpeakMedal.setAdapter(this.medalAdapter);
        this.rvSpeakMedal.setLayoutManager(linearLayoutManager);
        this.rvSpeakMedal.addItemDecoration(new RVDividerHorizontalLinear(this.mContext, R.color.fq_colorWhite, 12.0f, false));
        this.medalAdapter.bindToRecyclerView(this.rvSpeakMedal);
        this.medalAdapter.setEmptyView(new RecyclerWearCenterEmptyView(this.mContext, 47));
        this.medalAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.slzhibo.library.ui.fragment.-$$Lambda$WearCenterSpeakMedalFragment$Uj3xd6nGhgi9_AY0UkdiXAnTLzM
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                WearCenterSpeakMedalFragment.this.lambda$initAdapter$1$WearCenterSpeakMedalFragment(baseQuickAdapter, view, i);
            }
        });
        LinearLayoutManager linearLayoutManager2 = new LinearLayoutManager(this.mContext);
        linearLayoutManager2.setOrientation(RecyclerView.VERTICAL);
        this.prefixAdapter = new WearCenterSpeakPrefixListAdapter(R.layout.fq_achieve_item_wear_center_speak_prefix_icon);
        this.rvSpeakPrefix.setAdapter(this.prefixAdapter);
        this.rvSpeakPrefix.setLayoutManager(linearLayoutManager2);
        this.rvSpeakPrefix.addItemDecoration(new RVDividerLinear(this.mContext, R.color.fq_colorWhite, 12.0f));
        this.prefixAdapter.bindToRecyclerView(this.rvSpeakPrefix);
        this.prefixAdapter.setEmptyView(new RecyclerWearCenterEmptyView(this.mContext, 48));
        this.prefixAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.slzhibo.library.ui.fragment.-$$Lambda$WearCenterSpeakMedalFragment$CRVH8HduZtxJ3aD7qGDSflvkktU
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                WearCenterSpeakMedalFragment.this.lambda$initAdapter$3$WearCenterSpeakMedalFragment(baseQuickAdapter, view, i);
            }
        });
    }

    public /* synthetic */ void lambda$initAdapter$1$WearCenterSpeakMedalFragment(BaseQuickAdapter baseQuickAdapter, View view, final int i) {
        final MedalEntity medalEntity = (MedalEntity) baseQuickAdapter.getItem(i);
        if (medalEntity != null) {
            if (this.currentUsedMedal == null) {
                ((WearCenterPresenter) this.mPresenter).equipWearCenter("MEDAL_TYPE", false, medalEntity, i);
            } else {
                SureCancelDialog.newInstance(getString(R.string.fq_achieve_replace_wear), getString(R.string.fq_achieve_sure_replace_medal), R.color.fq_text_black, new View.OnClickListener() { // from class: com.slzhibo.library.ui.fragment.-$$Lambda$WearCenterSpeakMedalFragment$2kNrQU6OPB6yToToQMqB1cMYP8M
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        WearCenterSpeakMedalFragment.this.lambda$null$0$WearCenterSpeakMedalFragment(medalEntity, i, view2);
                    }
                }).show(getChildFragmentManager());
            }
        }
    }

    public /* synthetic */ void lambda$null$0$WearCenterSpeakMedalFragment(MedalEntity medalEntity, int i, View view) {
        ((WearCenterPresenter) this.mPresenter).equipWearCenter("MEDAL_TYPE", true, medalEntity, i);
    }

    public /* synthetic */ void lambda$initAdapter$3$WearCenterSpeakMedalFragment(BaseQuickAdapter baseQuickAdapter, View view, final int i) {
        final MedalEntity medalEntity = (MedalEntity) baseQuickAdapter.getItem(i);
        if (medalEntity != null) {
            if (this.currentUsedPrefix == null) {
                ((WearCenterPresenter) this.mPresenter).equipWearCenter("PREFIX_TYPE", false, medalEntity, i);
            } else {
                SureCancelDialog.newInstance(getString(R.string.fq_achieve_replace_wear), getString(R.string.fq_achieve_sure_replace_prefix), R.color.fq_text_black, new View.OnClickListener() { // from class: com.slzhibo.library.ui.fragment.-$$Lambda$WearCenterSpeakMedalFragment$Ktfi-d54ryda-BJNZB1zZAkTn9A
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        WearCenterSpeakMedalFragment.this.lambda$null$2$WearCenterSpeakMedalFragment(medalEntity, i, view2);
                    }
                }).show(getChildFragmentManager());
            }
        }
    }

    public /* synthetic */ void lambda$null$2$WearCenterSpeakMedalFragment(MedalEntity medalEntity, int i, View view) {
        ((WearCenterPresenter) this.mPresenter).equipWearCenter("PREFIX_TYPE", true, medalEntity, i);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initListener(View view) {
        super.initListener(view);
        this.mStateView.setOnRetryClickListener(new StateView.OnRetryClickListener() { // from class: com.slzhibo.library.ui.fragment.-$$Lambda$WearCenterSpeakMedalFragment$f_ygXev4aAGh5ldptnj8Sm0KKME
            @Override // com.slzhibo.library.ui.view.widget.StateView.OnRetryClickListener
            public final void onRetryClick() {
                WearCenterSpeakMedalFragment.this.lambda$initListener$4$WearCenterSpeakMedalFragment();
            }
        });
        this.ivSpeakMedal.setOnClickListener(new AnonymousClass1());
        this.ivSpeakPrefix.setOnClickListener(new AnonymousClass2());
    }

    public /* synthetic */ void lambda$initListener$4$WearCenterSpeakMedalFragment() {
        ((WearCenterPresenter) this.mPresenter).getAllData(this.mStateView);
    }

    @Override
    public void onResultError(int i) {

    }

    /* renamed from: com.slzhibo.library.ui.fragment.WearCenterSpeakMedalFragment$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    class AnonymousClass1 implements View.OnClickListener {
        AnonymousClass1() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SureCancelDialog.newInstance(WearCenterSpeakMedalFragment.this.getString(R.string.fq_achieve_cancel_wear), WearCenterSpeakMedalFragment.this.getString(R.string.fq_achieve_sure_remove_medal), R.color.fq_text_black, new View.OnClickListener() { // from class: com.slzhibo.library.ui.fragment.-$$Lambda$WearCenterSpeakMedalFragment$1$v60NZnhcaEi_4aH11sXPJne-KBA
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    WearCenterSpeakMedalFragment.AnonymousClass1.this.lambda$onClick$0$WearCenterSpeakMedalFragment$1(view2);
                }
            }).show(WearCenterSpeakMedalFragment.this.getChildFragmentManager());
        }

        public /* synthetic */ void lambda$onClick$0$WearCenterSpeakMedalFragment$1(View view) {
            ((WearCenterPresenter) ( WearCenterSpeakMedalFragment.this).mPresenter).cancelWearCenter("MEDAL_TYPE", WearCenterSpeakMedalFragment.this.curMedalId);
        }
    }

    /* renamed from: com.slzhibo.library.ui.fragment.WearCenterSpeakMedalFragment$2  reason: invalid class name */
    /* loaded from: classes3.dex */
    class AnonymousClass2 implements View.OnClickListener {
        AnonymousClass2() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SureCancelDialog.newInstance(WearCenterSpeakMedalFragment.this.getString(R.string.fq_achieve_cancel_wear), WearCenterSpeakMedalFragment.this.getString(R.string.fq_achieve_sure_remove_prefix), R.color.fq_text_black, new View.OnClickListener() { // from class: com.slzhibo.library.ui.fragment.-$$Lambda$WearCenterSpeakMedalFragment$2$MzZ8Lr2IBDHRjougf5WmdLUb9Jo
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    WearCenterSpeakMedalFragment.AnonymousClass2.this.lambda$onClick$0$WearCenterSpeakMedalFragment$2(view2);
                }
            }).show(WearCenterSpeakMedalFragment.this.getChildFragmentManager());
        }

        public /* synthetic */ void lambda$onClick$0$WearCenterSpeakMedalFragment$2(View view) {
            ((WearCenterPresenter) ( WearCenterSpeakMedalFragment.this).mPresenter).cancelWearCenter("PREFIX_TYPE", WearCenterSpeakMedalFragment.this.curPrefixId);
        }
    }

    @Override // com.slzhibo.library.ui.view.iview.IWearCenterView
    public void onAllDataSuccess(Map<String, Object> map) {
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            char c = 65535;
            switch (str.hashCode()) {
                case 49:
                    if (str.equals("1")) {
                        c = 0;
                        break;
                    }
                    break;
                case 50:
                    if (str.equals("2")) {
                        c = 1;
                        break;
                    }
                    break;
                case 51:
                    if (str.equals("3")) {
                        c = 2;
                        break;
                    }
                    break;
                case 52:
                    if (str.equals("4")) {
                        c = 3;
                        break;
                    }
                    break;
                case 53:
                    if (str.equals("5")) {
                        c = 4;
                        break;
                    }
                    break;
            }
            if (c != 0) {
                if (c != 1) {
                    if (c != 2) {
                        if (c != 3) {
                            if (c == 4 && (obj instanceof Collection)) {
                                onPrefixDataSuccess(2, (List) obj);
                            }
                        } else if (obj instanceof Collection) {
                            onPrefixDataSuccess(1, (List) obj);
                        }
                    } else if (obj instanceof Collection) {
                        onMedalDataSuccess(2, (List) obj);
                    }
                } else if (obj instanceof Collection) {
                    onMedalDataSuccess(1, (List) obj);
                }
            } else if (obj instanceof ChatPreviewEntity) {
                onChatPreviewSuccess((ChatPreviewEntity) obj);
            }
        }
    }

    @Override // com.slzhibo.library.ui.view.iview.IWearCenterView
    public void onChatPreviewSuccess(ChatPreviewEntity chatPreviewEntity) {
        this.name = chatPreviewEntity.name;
        this.expGrade = chatPreviewEntity.expGrade;
        this.marks = chatPreviewEntity.markUrls;
        setPreviewText();
    }

    public void onMedalDataSuccess(int i, List<MedalEntity> list) {
        if (i != 1) {
            if (i == 2) {
                if (list == null) {
                    onMedalDataFail(2);
                    return;
                }
                this.tvHaveSpeakMedal.setText(getString(R.string.fq_achieve_already_have, String.valueOf(list.size())));
                this.medalAdapter.setNewData(list);
            }
        } else if (list == null || list.isEmpty()) {
            onMedalDataFail(1);
        } else {
            this.currentUsedMedal = list.get(0);
            updateCurrentUsedMedalView(true);
        }
    }

    public void onMedalDataFail(int i) {
        if (i == 1) {
            updateCurrentUsedMedalView(false);
        } else if (i == 2) {
            this.tvHaveSpeakMedal.setText(getString(R.string.fq_achieve_already_have, "0"));
        }
    }

    public void onPrefixDataSuccess(int i, List<MedalEntity> list) {
        if (i != 1) {
            if (i == 2) {
                if (list == null) {
                    onPrefixDataFail(2);
                    return;
                }
                this.tvHaveSpeakPrefix.setText(getString(R.string.fq_achieve_already_have, String.valueOf(list.size())));
                this.prefixAdapter.setNewData(list);
            }
        } else if (list == null || list.isEmpty()) {
            onPrefixDataFail(1);
        } else {
            this.currentUsedPrefix = list.get(0);
            updateCurrentUsedPrefixView(true);
        }
    }

    public void onPrefixDataFail(int i) {
        if (i == 1) {
            updateCurrentUsedPrefixView(false);
        } else if (i == 2) {
            this.tvHaveSpeakPrefix.setText(getString(R.string.fq_achieve_already_have, "0"));
        }
    }

    @Override // com.slzhibo.library.ui.view.iview.IWearCenterView
    public void onEquipSuccess(String str, boolean z, MedalEntity medalEntity, int i) {
        MedalEntity medalEntity2;
        MedalEntity medalEntity3;
        showToast(z ? R.string.fq_achieve_wear_replace_success : R.string.fq_achieve_wear_success);
        char c = 65535;
        int hashCode = str.hashCode();
        if (hashCode != -701111097) {
            if (hashCode == -35620958 && str.equals("MEDAL_TYPE")) {
                c = 0;
            }
        } else if (str.equals("PREFIX_TYPE")) {
            c = 1;
        }
        if (c == 0) {
            this.medalAdapter.remove(i);
            if (z && (medalEntity2 = this.currentUsedMedal) != null) {
                this.medalAdapter.addData( medalEntity2);
            }
            this.currentUsedMedal = medalEntity;
            updateCurrentUsedMedalView(true);
            this.tvHaveSpeakMedal.setText(getString(R.string.fq_achieve_already_have, String.valueOf(this.medalAdapter.getData().size())));
        } else if (c == 1) {
            this.prefixAdapter.remove(i);
            if (z && (medalEntity3 = this.currentUsedPrefix) != null) {
                this.prefixAdapter.addData( medalEntity3);
            }
            this.currentUsedPrefix = medalEntity;
            updateCurrentUsedPrefixView(true);
            this.tvHaveSpeakPrefix.setText(getString(R.string.fq_achieve_already_have, String.valueOf(this.prefixAdapter.getData().size())));
        }
        ((WearCenterPresenter) this.mPresenter).getChatPreview();
    }

    @Override // com.slzhibo.library.ui.view.iview.IWearCenterView
    public void onEquipFail(boolean z) {
        showToast(z ? R.string.fq_achieve_wear_replace_fail : R.string.fq_achieve_wear_fail);
    }

    @Override // com.slzhibo.library.ui.view.iview.IWearCenterView
    public void onCancelWearCenterSuccess(String str) {
        char c;
        int hashCode = str.hashCode();
        if (hashCode != -701111097) {
            if (hashCode == -35620958 && str.equals("MEDAL_TYPE")) {
                c = 0;
            }
            c = 65535;
        } else {
            if (str.equals("PREFIX_TYPE")) {
                c = 1;
            }
            c = 65535;
        }
        if (c == 0) {
            updateCurrentUsedMedalView(false);
            MedalEntity medalEntity = this.currentUsedMedal;
            if (medalEntity != null) {
                this.medalAdapter.addData( medalEntity);
                this.tvHaveSpeakMedal.setText(getString(R.string.fq_achieve_already_have, String.valueOf(this.medalAdapter.getData().size())));
                this.currentUsedMedal = null;
            }
        } else if (c == 1) {
            updateCurrentUsedPrefixView(false);
            MedalEntity medalEntity2 = this.currentUsedPrefix;
            if (medalEntity2 != null) {
                this.prefixAdapter.addData( medalEntity2);
                this.tvHaveSpeakPrefix.setText(getString(R.string.fq_achieve_already_have, String.valueOf(this.prefixAdapter.getData().size())));
                this.currentUsedPrefix = null;
            }
        }
        ((WearCenterPresenter) this.mPresenter).getChatPreview();
    }

    @Override // com.slzhibo.library.ui.view.iview.IWearCenterView
    public void onCancelWearCenterFail() {
        showToast(R.string.fq_achieve_drop_wear_fail);
    }

    private void updateCurrentUsedMedalView(boolean z) {
        switchMedalForUsed(z);
        if (!z) {
            this.tvWearSpeakMedal.setText(Html.fromHtml(getString(R.string.fq_achieve_already_wear, "0")));
            return;
        }
        MedalEntity medalEntity = this.currentUsedMedal;
        if (medalEntity == null) {
            switchMedalForUsed(false);
            this.tvWearSpeakMedal.setText(Html.fromHtml(getString(R.string.fq_achieve_already_wear, "0")));
            return;
        }
        this.curMedalId = medalEntity.markId;
        this.tvWearSpeakMedal.setText(Html.fromHtml(getString(R.string.fq_achieve_already_wear, "1")));
        GlideUtils.loadImage(this.mContext, this.ivSpeakMedal, this.currentUsedMedal.markUrl, R.drawable.fq_ic_placeholder_avatar);
        this.tvMedalDesc.setText(this.currentUsedMedal.desc);
        if (TextUtils.isEmpty(this.currentUsedMedal.getEndTimeStr())) {
            this.tvMedalEndTime.setText(R.string.fq_achieve_get_achieve_forever_valid);
        } else {
            this.tvMedalEndTime.setText(getString(R.string.fq_achieve_wear_center_end_time_2, this.currentUsedMedal.getEndTimeStr()));
        }
    }

    private void updateCurrentUsedPrefixView(boolean z) {
        switchPrefixForUsed(z);
        if (!z) {
            this.tvWearSpeakPrefix.setText(Html.fromHtml(getString(R.string.fq_achieve_already_wear, "0")));
            return;
        }
        MedalEntity medalEntity = this.currentUsedPrefix;
        if (medalEntity == null) {
            switchPrefixForUsed(false);
            this.tvWearSpeakPrefix.setText(Html.fromHtml(getString(R.string.fq_achieve_already_wear, "0")));
            return;
        }
        this.curPrefixId = medalEntity.markId;
        this.tvWearSpeakPrefix.setText(Html.fromHtml(getString(R.string.fq_achieve_already_wear, "1")));
        GlideUtils.loadImage(this.mContext, this.ivSpeakPrefix, this.currentUsedPrefix.markUrl, R.drawable.fq_shape_default_cover_bg);
        this.tvPrefixDesc.setText(this.currentUsedPrefix.desc);
        if (TextUtils.isEmpty(this.currentUsedPrefix.getEndTimeStr())) {
            this.tvPrefixEndTime.setText(R.string.fq_achieve_get_achieve_forever_valid);
        } else {
            this.tvPrefixEndTime.setText(getString(R.string.fq_achieve_wear_center_end_time, this.currentUsedPrefix.getEndTimeStr()));
        }
    }

    @SuppressLint("WrongConstant")
    public void switchMedalForUsed(boolean z) {
        int i = 8;
        this.tvEmptyMedal.setVisibility(z ? View.GONE : View.VISIBLE);
        this.ivSpeakMedal.setVisibility(z ? View.VISIBLE : View.GONE);
        this.tvMedalDesc.setVisibility(z ? View.VISIBLE : View.GONE);
        TextView textView = this.tvMedalEndTime;
        if (z) {
            i = 0;
        }
        textView.setVisibility(i);
    }

    @SuppressLint("WrongConstant")
    public void switchPrefixForUsed(boolean z) {
        int i = 8;
        this.tvEmptyPrefix.setVisibility(z ? View.GONE : View.VISIBLE);
        this.ivSpeakPrefix.setVisibility(z ? View.VISIBLE : View.GONE);
        this.tvPrefixDesc.setVisibility(z ? View.VISIBLE : View.GONE);
        TextView textView = this.tvPrefixEndTime;
        if (z) {
            i = 0;
        }
        textView.setVisibility(i);
    }

    private void setIcon(IconEntity iconEntity, SpannableString spannableString) {
        List<String> list = iconEntity.urls;
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            String str = list.get(i2);
            int i3 = (i + 2) - 1;
            if (TextUtils.equals(str, ConstantUtils.EXP_GRADE_ICON_KEY)) {
                spannableString.setSpan(new VerticalImageSpan(iconEntity.userGradeDrawable), i, i3, 33);
            } else {
                TextView textView = this.tvPreview;
                if (textView != null) {
                    NetImageSpan netImageSpan = new NetImageSpan(textView);
                    netImageSpan.setUrl(str);
                    netImageSpan.setHeight(ConvertUtils.dp2px(22.0f));
                    spannableString.setSpan(netImageSpan, i, i3, 33);
                }
            }
            i = i3 + 1;
        }
    }

    private void setPreviewText() {
        IconEntity iconEntity = getIconEntity(this.userGradeView);
        int length = iconEntity.value.length();
        int length2 = this.name.length() + length + 3;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(iconEntity.value);
        stringBuffer.append(this.name);
        stringBuffer.append(" : 山川异域，风月同天！");
        iconEntity.value = stringBuffer.toString();
        SpannableString spannableString = new SpannableString(iconEntity.value);
        setIcon(iconEntity, spannableString);
        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.mContext, R.color.fq_live_msg_audience_color)), length, length2, 33);
        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.mContext, R.color.fq_live_msg_white_color)), length2, iconEntity.value.length(), 33);
        this.tvPreview.setText(spannableString);
    }

    private Drawable formatDrawableBounds(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
        return drawable;
    }

    private IconEntity getIconEntity(UserGradeView userGradeView) {
        IconEntity iconEntity = new IconEntity();
        iconEntity.urls = new ArrayList();
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < this.marks.size(); i++) {
            String str = this.marks.get(i);
            if (TextUtils.equals(str, ConstantUtils.EXP_GRADE_ICON_KEY)) {
                userGradeView.initUserGradeMsg(this.expGrade, true);
                Bitmap viewBitmap = getViewBitmap(userGradeView);
                if (viewBitmap != null) {
                    iconEntity.userGradeDrawable = formatDrawableBounds(ImageUtils.bitmap2Drawable(viewBitmap));
                    if (iconEntity.userGradeDrawable != null) {
                        stringBuffer.append(ConstantUtils.PLACEHOLDER_STR_TWO);
                        iconEntity.urls.add(str);
                    }
                }
            } else if (!TextUtils.isEmpty(str)) {
                stringBuffer.append(ConstantUtils.PLACEHOLDER_STR_TWO);
                iconEntity.urls.add(str);
            }
        }
        iconEntity.value = stringBuffer.toString();
        return iconEntity;
    }

    private Bitmap getViewBitmap(View view) {
        try {
            view.measure(View.MeasureSpec.makeMeasureSpec(0, View.MeasureSpec.UNSPECIFIED), View.MeasureSpec.makeMeasureSpec(0, View.MeasureSpec.UNSPECIFIED));
            view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
            view.buildDrawingCache();
            return Bitmap.createBitmap(view.getDrawingCache());
        } catch (Exception unused) {
            return null;
        }
    }
}

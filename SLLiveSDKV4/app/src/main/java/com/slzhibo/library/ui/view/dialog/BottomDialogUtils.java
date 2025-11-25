package com.slzhibo.library.ui.view.dialog;

import android.app.Dialog;
import android.content.Context;
import android.support.annotation.Nullable;
import androidx.core.content.ContextCompat;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$style;
import com.slzhibo.library.model.CountryCodeEntity;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import java.util.ArrayList;
import java.util.List;
import org.slf4j.Marker;

/* loaded from: classes3.dex */
public class BottomDialogUtils {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.slzhibo.library.ui.view.dialog.BottomDialogUtils$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 implements View.OnClickListener {
    }

    /* loaded from: classes3.dex */
    public interface CountryCodeListener {
        void onCountryCodeListener(CountryCodeEntity countryCodeEntity, int i);
    }

    /* loaded from: classes3.dex */
    public interface LiveBottomBannedMenuListener {
        void onLiveBottomBannedMenuListener(long j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long getBanndDuration(int i) {
        switch (i) {
            case 0:
                return 900L;
            case 1:
                return 1800L;
            case 2:
                return 3600L;
            case 3:
                return 28800L;
            case 4:
                return TbsDownloadConfig.DEFAULT_RETRY_INTERVAL_SEC;
            case 5:
                return 259200L;
            case 6:
                return 604800L;
            case 7:
                return 2592000L;
            default:
                return -1L;
        }
    }

    public static void showBannedDialog(Context context, final LiveBottomBannedMenuListener liveBottomBannedMenuListener) {
        final Dialog dialog = new Dialog(context, R$style.ActionSheet);
        View inflate = LayoutInflater.from(context).inflate(R$layout.fq_dialog_live_banned, (ViewGroup) new LinearLayout(context), false);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R$id.rv_operate);
        final BannedAdapter bannedAdapter = new BannedAdapter(R$layout.fq_item_list_banned_view, getBannedMenuList(context), null);
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        bannedAdapter.bindToRecyclerView(recyclerView);
        recyclerView.setAdapter(bannedAdapter);
        bannedAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.slzhibo.library.ui.view.dialog.BottomDialogUtils.3
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                BannedAdapter.this.setSelectedPosition(i);
            }
        });
        inflate.findViewById(R$id.tv_cancel).setOnClickListener(new View.OnClickListener() { // from class: com.slzhibo.library.ui.view.dialog.BottomDialogUtils.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                dialog.dismiss();
            }
        });
        inflate.findViewById(R$id.tv_submit).setOnClickListener(new View.OnClickListener() { // from class: com.slzhibo.library.ui.view.dialog.BottomDialogUtils.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MenuEntity selectedItem = BannedAdapter.this.getSelectedItem();
                if (selectedItem != null) {
                    dialog.dismiss();
                    LiveBottomBannedMenuListener liveBottomBannedMenuListener2 = liveBottomBannedMenuListener;
                    if (liveBottomBannedMenuListener2 != null) {
                        liveBottomBannedMenuListener2.onLiveBottomBannedMenuListener(BottomDialogUtils.getBanndDuration(selectedItem.position));
                    }
                }
            }
        });
        Window window = dialog.getWindow();
        if (window != null) {
            window.getDecorView().setPadding(0, 0, 0, 0);
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                attributes.height = -2;
                attributes.width = -1;
                attributes.dimAmount = 0.5f;
                attributes.gravity = 80;
                window.setAttributes(attributes);
            }
        }
        dialog.setCanceledOnTouchOutside(true);
        dialog.setContentView(inflate);
        dialog.show();
    }

    public static Dialog showPhoneCountryCodeDialog(Context context, List<CountryCodeEntity> list, final CountryCodeListener countryCodeListener) {
        final Dialog dialog = new Dialog(context, R$style.ActionSheet);
        View inflate = LayoutInflater.from(context).inflate(R$layout.fq_dialog_country_code, (ViewGroup) new LinearLayout(context), false);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R$id.rv_operate);
        final CountryCodeAdapter countryCodeAdapter = new CountryCodeAdapter(R$layout.fq_item_list_banned_view, list, null);
        inflate.findViewById(R$id.tv_dialog_title).setVisibility(4);
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        countryCodeAdapter.bindToRecyclerView(recyclerView);
        recyclerView.setAdapter(countryCodeAdapter);
        countryCodeAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.slzhibo.library.ui.view.dialog.BottomDialogUtils.6
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                CountryCodeAdapter.this.setSelectedPosition(i);
            }
        });
        inflate.findViewById(R$id.tv_cancel).setOnClickListener(new View.OnClickListener() { // from class: com.slzhibo.library.ui.view.dialog.BottomDialogUtils.7
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                dialog.dismiss();
            }
        });
        inflate.findViewById(R$id.tv_submit).setOnClickListener(new View.OnClickListener() { // from class: com.slzhibo.library.ui.view.dialog.BottomDialogUtils.8
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                CountryCodeEntity selectedItem = CountryCodeAdapter.this.getSelectedItem();
                if (selectedItem != null) {
                    dialog.dismiss();
                    CountryCodeListener countryCodeListener2 = countryCodeListener;
                    if (countryCodeListener2 != null) {
                        countryCodeListener2.onCountryCodeListener(selectedItem, CountryCodeAdapter.this.getSelectedPosition());
                    }
                }
            }
        });
        Window window = dialog.getWindow();
        if (window != null) {
            window.getDecorView().setPadding(0, 0, 0, 0);
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                attributes.height = -2;
                attributes.width = -1;
                attributes.dimAmount = 0.5f;
                attributes.gravity = 80;
                window.setAttributes(attributes);
            }
        }
        dialog.setCanceledOnTouchOutside(true);
        dialog.setContentView(inflate);
        dialog.show();
        return dialog;
    }

    private static List<MenuEntity> getBannedMenuList(Context context) {
        ArrayList arrayList = new ArrayList();
        String[] stringArray = context.getResources().getStringArray(R$array.banned_text);
        for (int i = 0; i < stringArray.length; i++) {
            MenuEntity menuEntity = new MenuEntity();
            menuEntity.menuTitle = stringArray[i];
            menuEntity.position = i;
            arrayList.add(menuEntity);
        }
        return arrayList;
    }

    /* loaded from: classes3.dex */
    private static class BannedAdapter extends BaseQuickAdapter<MenuEntity, BaseViewHolder> {
        private int selectedPosition;

        /* synthetic */ BannedAdapter(int i, List list, AnonymousClass1 r3) {
            this(i, list);
        }

        private BannedAdapter(int i, @Nullable List<MenuEntity> list) {
            super(i, list);
            this.selectedPosition = -1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSelectedPosition(int i) {
            this.selectedPosition = i;
            notifyDataSetChanged();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public MenuEntity getSelectedItem() {
            return getItem(this.selectedPosition);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public void convert(BaseViewHolder baseViewHolder, MenuEntity menuEntity) {
            boolean z = this.selectedPosition == baseViewHolder.getAdapterPosition();
            baseViewHolder.setText(R$id.tv_item_title, menuEntity.menuTitle).setBackgroundColor(R$id.tv_item_title, ContextCompat.getColor(this.mContext, z ? R$color.fq_list_item_bg_pressed : R$color.fq_list_item_bg_normal)).setTextColor(R$id.tv_item_title, ContextCompat.getColor(this.mContext, z ? R$color.fq_colorPrimary : R$color.fq_text_black));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public static class CountryCodeAdapter extends BaseQuickAdapter<CountryCodeEntity, BaseViewHolder> {
        private int selectedPosition;

        /* synthetic */ CountryCodeAdapter(int i, List list, AnonymousClass1 r3) {
            this(i, list);
        }

        private CountryCodeAdapter(int i, @Nullable List<CountryCodeEntity> list) {
            super(i, list);
            this.selectedPosition = -1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSelectedPosition(int i) {
            this.selectedPosition = i;
            notifyDataSetChanged();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int getSelectedPosition() {
            return this.selectedPosition;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public CountryCodeEntity getSelectedItem() {
            return getItem(this.selectedPosition);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public void convert(BaseViewHolder baseViewHolder, CountryCodeEntity countryCodeEntity) {
            boolean z = this.selectedPosition == baseViewHolder.getAdapterPosition();
            baseViewHolder.setText(R$id.tv_item_title, getCodeStr(countryCodeEntity)).setBackgroundColor(R$id.tv_item_title, ContextCompat.getColor(this.mContext, z ? R$color.fq_list_item_bg_pressed : R$color.fq_list_item_bg_normal)).setTextColor(R$id.tv_item_title, ContextCompat.getColor(this.mContext, z ? R$color.fq_colorPrimary : R$color.fq_text_black));
        }

        private String getCodeStr(CountryCodeEntity countryCodeEntity) {
            return countryCodeEntity.countryName + "(" + Marker.ANY_NON_NULL_MARKER + countryCodeEntity.countryCode + ")";
        }
    }
}

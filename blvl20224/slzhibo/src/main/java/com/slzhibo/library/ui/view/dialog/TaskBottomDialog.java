package com.slzhibo.library.ui.view.dialog;

import android.os.Bundle;
import android.support.annotation.LayoutRes;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.SimpleItemAnimator;
import android.view.View;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.model.TaskBoxEntity;
import com.slzhibo.library.ui.view.dialog.TaskBottomDialog;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.ui.view.task.TaskBoxAdapter;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.List;

/* loaded from: classes2.dex */
public class TaskBottomDialog extends BaseBottomDialogFragment {
    @LayoutRes

    /* renamed from: f  reason: collision with root package name */
    public int f4482f;

    /* renamed from: g  reason: collision with root package name */
    public List<TaskBoxEntity> f4483g;

    /* renamed from: h  reason: collision with root package name */
    public a f4484h;

    /* renamed from: i  reason: collision with root package name */
    public TaskBoxAdapter f4485i;

    /* loaded from: classes2.dex */
    public interface a {
        void a(TaskBoxEntity taskBoxEntity);
    }

    public static TaskBottomDialog b(a aVar) {
        TaskBottomDialog taskBottomDialog = new TaskBottomDialog();
        taskBottomDialog.a(aVar);
        return taskBottomDialog;
    }

    public /* synthetic */ void a(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        a aVar;
        TaskBoxEntity taskBoxEntity = (TaskBoxEntity) baseQuickAdapter.getItem(i2);
        if (taskBoxEntity != null && (aVar = this.f4484h) != null) {
            aVar.a(taskBoxEntity);
        }
    }

    public void d(TaskBoxEntity taskBoxEntity) {
        TaskBoxAdapter taskBoxAdapter = this.f4485i;
        if (taskBoxAdapter != null) {
            taskBoxAdapter.c(taskBoxEntity);
        }
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        this.f4482f = R$layout.fq_layout_task_view;
        return this.f4482f;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R$id.rl_content);
        ((SimpleItemAnimator) recyclerView.getItemAnimator()).setSupportsChangeAnimations(false);
        recyclerView.setLayoutManager(new GridLayoutManager(this.mContext, 3));
        this.f4485i = new TaskBoxAdapter(r());
        recyclerView.setAdapter(this.f4485i);
        this.f4485i.bindToRecyclerView(recyclerView);
        this.f4485i.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.f.b.x2
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view2, int i2) {
                TaskBottomDialog.this.a(baseQuickAdapter, view2, i2);
            }
        });
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment, com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment, com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.f4482f = bundle.getInt("bottom_layout_res");
        }
    }

    @Override // android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putInt("bottom_layout_res", this.f4482f);
        super.onSaveInstanceState(bundle);
    }

    public List<TaskBoxEntity> r() {
        return this.f4483g;
    }

    public void b(List<TaskBoxEntity> list) {
        this.f4483g = list;
    }

    public final void a(a aVar) {
        this.f4484h = aVar;
    }
}

package com.slzhibo.library.ui.view.custom;

import android.content.Context;
import android.support.annotation.Nullable;
import android.support.v4.content.ContextCompat;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.TaskBoxEntity;
import com.slzhibo.library.ui.view.custom.TaskBoxView;
import com.slzhibo.library.ui.view.widget.badgeView.QBadgeView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.NumberUtils;
import e.t.a.i.i;
import e.t.a.i.v;
import f.a.a0.h;
import f.a.m;
import f.a.r;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public class TaskBoxView extends RelativeLayout {

    /* renamed from: b  reason: collision with root package name */
    public RelativeLayout f3958b;

    /* renamed from: c  reason: collision with root package name */
    public TextView f3959c;

    /* renamed from: d  reason: collision with root package name */
    public TextView f3960d;

    /* renamed from: e  reason: collision with root package name */
    public QBadgeView f3961e;

    /* renamed from: f  reason: collision with root package name */
    public AtomicInteger f3962f;

    /* renamed from: g  reason: collision with root package name */
    public f.a.y.b f3963g;

    /* renamed from: h  reason: collision with root package name */
    public b f3964h;

    /* loaded from: classes2.dex */
    public class a implements r<Long> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ TaskBoxEntity f3965b;

        public a(TaskBoxEntity taskBoxEntity) {
            this.f3965b = taskBoxEntity;
        }

        /* renamed from: a */
        public void onNext(Long l) {
            String f2 = i.f(l.longValue() * 1000);
            TextView textView = TaskBoxView.this.f3960d;
            if (!AppUtils.isConsumptionPermissionUser()) {
                f2 = TaskBoxView.this.getContext().getString(R$string.fq_receive_task_box);
            }
            textView.setText(f2);
            if (TaskBoxView.this.f3964h != null) {
                this.f3965b.setOpenTime(String.valueOf(l));
                TaskBoxView.this.f3964h.b(this.f3965b);
            }
        }

        @Override // f.a.r
        public void onComplete() {
            TaskBoxView.this.f3963g.dispose();
            if (TaskBoxView.this.f3964h != null) {
                TaskBoxView.this.f3964h.a(this.f3965b);
            }
        }

        @Override // f.a.r
        public void onError(Throwable th) {
            TaskBoxView.this.f3963g.dispose();
        }

        @Override // f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            TaskBoxView.this.f3963g = bVar;
        }
    }

    /* loaded from: classes2.dex */
    public interface b {
        void a();

        void a(TaskBoxEntity taskBoxEntity);

        void b(TaskBoxEntity taskBoxEntity);
    }

    public TaskBoxView(Context context) {
        this(context, null);
    }

    public void d() {
        this.f3958b.setVisibility(0);
        for (TaskBoxEntity taskBoxEntity : e.t.a.h.f.j.a.e().c()) {
            if (taskBoxEntity.getStatus() == 1) {
                this.f3962f.getAndIncrement();
                this.f3960d.setText(getContext().getString(AppUtils.isConsumptionPermissionUser() ? R$string.fq_receive_task : R$string.fq_receive_task_box));
            }
            if (taskBoxEntity.getStatus() == 0) {
                String f2 = i.f(NumberUtils.string2long(taskBoxEntity.getOpenTime(), 1L) * 1000);
                TextView textView = this.f3960d;
                if (!AppUtils.isConsumptionPermissionUser()) {
                    f2 = getContext().getString(R$string.fq_receive_task_box);
                }
                textView.setText(f2);
            }
        }
        c();
        a();
    }

    public void e() {
        f.a.y.b bVar = this.f3963g;
        if (bVar != null && !bVar.isDisposed()) {
            this.f3963g.dispose();
            this.f3963g = null;
        }
        AtomicInteger atomicInteger = this.f3962f;
        if (atomicInteger != null) {
            atomicInteger.set(0);
        }
    }

    public void setOnRefreshTaskListener(b bVar) {
        this.f3964h = bVar;
    }

    public TaskBoxView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final void b() {
        v.a().a(this.f3958b, 500, new v.c() { // from class: e.t.a.h.f.a.b1
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                TaskBoxView.this.a(obj);
            }
        });
    }

    public final void c() {
        if (this.f3962f.get() > 0) {
            this.f3961e.setVisibility(0);
            this.f3961e.d(this.f3962f.get());
            return;
        }
        this.f3961e.setVisibility(8);
    }

    public TaskBoxView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f3962f = new AtomicInteger(0);
        a(context);
    }

    public final void a(Context context) {
        RelativeLayout.inflate(context, R$layout.fq_taskbox_layout, this);
        this.f3958b = (RelativeLayout) findViewById(R$id.rl_task_root);
        this.f3959c = (TextView) findViewById(R$id.task_receive);
        this.f3960d = (TextView) findViewById(R$id.task_countdown);
        this.f3958b.setVisibility(4);
        this.f3961e = new QBadgeView(context);
        this.f3961e.a(this.f3958b).a(-1).a(1.0f, true).b(8388661).c(ContextCompat.getColor(getContext(), R$color.fq_colorRed)).b(8.0f, true).a(-1, 1.0f, true);
        b();
    }

    public /* synthetic */ void a(Object obj) {
        b bVar = this.f3964h;
        if (bVar != null) {
            bVar.a();
        }
    }

    public void a(boolean z) {
        if (z) {
            this.f3962f.getAndIncrement();
        } else {
            this.f3962f.getAndDecrement();
        }
        c();
    }

    public void a() {
        f.a.y.b bVar;
        TaskBoxEntity a2 = a(e.t.a.h.f.j.a.e().c());
        if (this.f3962f.get() != 0) {
            if (a2 != null && ((bVar = this.f3963g) == null || bVar.isDisposed())) {
                a(a2);
            }
            this.f3960d.setVisibility(8);
            this.f3959c.setVisibility(0);
        } else if (a2 != null) {
            f.a.y.b bVar2 = this.f3963g;
            if (bVar2 == null || bVar2.isDisposed()) {
                a(a2);
            }
            this.f3960d.setVisibility(0);
            this.f3959c.setVisibility(8);
        } else {
            this.f3960d.setVisibility(8);
            this.f3959c.setVisibility(0);
        }
    }

    @Nullable
    public final TaskBoxEntity a(List<TaskBoxEntity> list) {
        for (TaskBoxEntity taskBoxEntity : list) {
            if (taskBoxEntity.getStatus() == 0) {
                return taskBoxEntity;
            }
        }
        return null;
    }

    public final void a(TaskBoxEntity taskBoxEntity) {
        final String openTime = taskBoxEntity.getOpenTime();
        if (!e.t.a.h.f.j.a.e().d()) {
            e.t.a.h.f.j.a.e().a(openTime);
        }
        m.d(1L, TimeUnit.SECONDS).c(new h() { // from class: e.t.a.h.f.a.c1
            @Override // f.a.a0.h
            public final Object apply(Object obj) {
                Long valueOf;
                valueOf = Long.valueOf(NumberUtils.string2long(openTime) - ((Long) obj).longValue());
                return valueOf;
            }
        }).d(Long.parseLong(openTime) + 1).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((r) new a(taskBoxEntity));
    }
}

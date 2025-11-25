package com.blmvl.blvl.activity;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.activity.PostVideoActivity;
import com.blmvl.blvl.bean.AppUser;
import com.blmvl.blvl.bean.PreUploadDataBean;
import com.blmvl.blvl.bean.UploadVideoBean;
import com.blmvl.blvl.bean.UploadVideoTaskBean;
import com.blmvl.blvl.bean.UserBean;
import com.blmvl.blvl.event.UpdateVideoEvent;
import com.blmvl.blvl.event.VideoMakerApplySuccessEvent;
import com.blmvl.blvl.service.UploadService;
import com.comod.baselib.view.tag.FlowLayout;
import com.comod.baselib.view.tag.TagFlowLayout;
import com.luck.picture.lib.PictureSelector;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.entity.LocalMedia;
import com.makeramen.roundedimageview.RoundedImageView;
import com.slzhibo.library.ui.view.widget.luban.Checker;
import e.c.a.f.k0;
import e.c.a.f.o0;
import e.c.a.i.d;
import e.c.a.k.b0;
import e.c.a.k.p;
import e.c.a.k.v;
import e.f.a.d.c0;
import e.f.a.d.e0;
import e.f.a.d.m0;
import e.f.a.d.n;
import e.f.a.d.q;
import e.f.a.d.s;
import h.a.a.l;
import java.util.List;
import me.pzyhe.gdlrup.R;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes.dex */
public class PostVideoActivity extends AbsActivity implements View.OnClickListener {
    public long A;
    public long B;
    public LinearLayout C;
    public TextView D;
    public TextView E;
    public TextView F;
    public FrameLayout G;
    public FrameLayout H;

    /* renamed from: b  reason: collision with root package name */
    public RoundedImageView f385b;

    /* renamed from: c  reason: collision with root package name */
    public TextView f386c;

    /* renamed from: d  reason: collision with root package name */
    public LinearLayout f387d;

    /* renamed from: e  reason: collision with root package name */
    public RoundedImageView f388e;

    /* renamed from: f  reason: collision with root package name */
    public TextView f389f;

    /* renamed from: g  reason: collision with root package name */
    public LinearLayout f390g;

    /* renamed from: h  reason: collision with root package name */
    public EditText f391h;

    /* renamed from: i  reason: collision with root package name */
    public EditText f392i;
    public TagFlowLayout j;
    public CheckBox k;
    public TextView l;
    public LinearLayout m;
    public TextView n;
    public TextView o;
    public TextView p;
    public c0 q;
    public String r;
    public String s;
    public ImageView t;
    public ImageView u;
    public UploadVideoBean v;
    public PreUploadDataBean y;
    public LinearLayout z;
    public String w = "";
    public boolean x = false;
    public Runnable I = new Runnable() { // from class: e.c.a.c.b
        @Override // java.lang.Runnable
        public final void run() {
            PostVideoActivity.this.U();
        }
    };
    public Runnable J = new Runnable() { // from class: e.c.a.c.c
        @Override // java.lang.Runnable
        public final void run() {
            PostVideoActivity.this.e0();
        }
    };

    /* loaded from: classes.dex */
    public class a extends e.c.a.i.a {

        /* renamed from: com.blmvl.blvl.activity.PostVideoActivity$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class C0009a implements o0.c {
            public C0009a() {
            }

            @Override // e.c.a.f.o0.c
            public void a() {
                PostVideoActivity.this.finish();
            }

            @Override // e.c.a.f.o0.c
            public void b() {
                s.a(PostVideoActivity.this, BecomeVideoMakerActivity.class);
                PostVideoActivity.this.finish();
            }
        }

        public a() {
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
            PostVideoActivity.this.finish();
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            if (!TextUtils.isEmpty(str)) {
                m0.c(PostVideoActivity.this, str);
            }
            PostVideoActivity.this.finish();
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
            PostVideoActivity.this.finish();
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                if (!TextUtils.isEmpty(str)) {
                    PostVideoActivity.this.y = (PreUploadDataBean) JSON.parseObject(str, PreUploadDataBean.class);
                    if (PostVideoActivity.this.y != null) {
                        PostVideoActivity.this.f392i.setHint(String.format("最高%s%s，不設置或者0為免費", String.valueOf(PostVideoActivity.this.y.getPrice_max()), "鑽石"));
                        String price_text = PostVideoActivity.this.y.getPrice_text();
                        if (!TextUtils.isEmpty(price_text)) {
                            int indexOf = price_text.indexOf("#txt#");
                            String price_strong = PostVideoActivity.this.y.getPrice_strong();
                            if (!TextUtils.isEmpty(price_strong)) {
                                String replaceAll = price_text.replaceAll("#txt#", price_strong);
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                spannableStringBuilder.append((CharSequence) replaceAll);
                                spannableStringBuilder.setSpan(new ForegroundColorSpan(-206539), indexOf, price_strong.length() + indexOf, 33);
                                PostVideoActivity.this.D.setText(spannableStringBuilder);
                            } else {
                                PostVideoActivity.this.D.setVisibility(8);
                            }
                        } else {
                            PostVideoActivity.this.D.setVisibility(8);
                        }
                        if (PostVideoActivity.this.y.getNew_rule() != null && PostVideoActivity.this.y.getNew_rule().getCan_release() != 1 && !TextUtils.isEmpty(PostVideoActivity.this.y.getNew_rule().getMsg_tips())) {
                            p.a(PostVideoActivity.this, new o0(PostVideoActivity.this, PostVideoActivity.this.y.getNew_rule().getMsg_tips(), new C0009a()));
                            return;
                        }
                        return;
                    }
                    PostVideoActivity.this.finish();
                    return;
                }
                PostVideoActivity.this.finish();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* loaded from: classes.dex */
    public class b extends e.f.a.e.g.a<String> {
        public b(List list) {
            super(list);
        }

        public View a(FlowLayout flowLayout, int i2, String str) {
            TextView textView = (TextView) LayoutInflater.from(PostVideoActivity.this).inflate(R.layout.item_tag_selected, (ViewGroup) PostVideoActivity.this.j, false);
            textView.setText(String.format("# %s", str));
            return textView;
        }
    }

    /* loaded from: classes.dex */
    public class c implements p.b {
        public c() {
        }

        @Override // e.c.a.k.p.d
        public void a(Dialog dialog, String str) {
            PostVideoActivity.this.f0();
        }

        @Override // e.c.a.k.p.b
        public void b() {
            PostVideoActivity postVideoActivity = PostVideoActivity.this;
            SelectVideoCoverActivity.a(postVideoActivity, postVideoActivity.s);
        }
    }

    public final void G() {
        try {
            if (!TextUtils.isEmpty(this.s)) {
                p.a(this, getString(R.string.please_choose_how_set_cover), getString(R.string.choose_from_video), getString(R.string.select_from_album), new c());
            } else {
                f0();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void N() {
        this.q.a(new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.CAMERA", "android.permission.RECORD_AUDIO", "android.permission.READ_PHONE_STATE"}, this.I);
    }

    public final void Q() {
        d.n(new a());
    }

    public final void R() {
        try {
            this.f385b = (RoundedImageView) findViewById(R.id.img_video);
            this.f386c = (TextView) findViewById(R.id.tv_upload_video);
            this.f387d = (LinearLayout) findViewById(R.id.layout_upload_video);
            this.f388e = (RoundedImageView) findViewById(R.id.img_cover);
            this.f389f = (TextView) findViewById(R.id.tv_add_cover);
            this.f390g = (LinearLayout) findViewById(R.id.layout_add_cover);
            this.f391h = (EditText) findViewById(R.id.et_title);
            this.f392i = (EditText) findViewById(R.id.et_price);
            this.D = (TextView) findViewById(R.id.tv_price_hint);
            this.j = (TagFlowLayout) findViewById(R.id.layout_tags);
            this.k = (CheckBox) findViewById(R.id.cb_agree);
            this.l = (TextView) findViewById(R.id.tv_upload_rule);
            this.m = (LinearLayout) findViewById(R.id.btn_post_video);
            this.n = (TextView) findViewById(R.id.tv_upload_video_hint_1);
            this.o = (TextView) findViewById(R.id.tv_upload_video_hint_2);
            this.p = (TextView) findViewById(R.id.tv_upload_cover_hint_1);
            this.f387d.setOnClickListener(this);
            this.f390g.setOnClickListener(this);
            this.m.setOnClickListener(this);
            this.l.setOnClickListener(this);
            this.k.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: e.c.a.c.n0
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    PostVideoActivity.this.a(compoundButton, z);
                }
            });
            this.t = (ImageView) findViewById(R.id.img_video_add);
            this.u = (ImageView) findViewById(R.id.img_img_add);
            LinearLayout linearLayout = (LinearLayout) findViewById(R.id.layout_price);
            this.z = (LinearLayout) findViewById(R.id.layout_tag);
            this.z.setOnClickListener(this);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "請同意並遵守《菠蘿直播上傳規範》");
            spannableStringBuilder.setSpan(new ForegroundColorSpan(-206539), 6, 16, 33);
            this.l.setText(spannableStringBuilder);
            String string = getString(R.string.str_upload_video_hint_1);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) string);
            spannableStringBuilder2.setSpan(new ForegroundColorSpan(-206539), 5, string.length(), 33);
            this.n.setText(spannableStringBuilder2);
            String string2 = getString(R.string.str_upload_video_hint_2);
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
            spannableStringBuilder3.append((CharSequence) string2);
            spannableStringBuilder3.setSpan(new ForegroundColorSpan(-206539), 5, 10, 33);
            this.o.setText(spannableStringBuilder3);
            String string3 = getString(R.string.str_upload_video_hint_3);
            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
            spannableStringBuilder4.append((CharSequence) string3);
            spannableStringBuilder4.setSpan(new ForegroundColorSpan(-206539), 3, 7, 33);
            this.p.setText(spannableStringBuilder4);
            this.C = (LinearLayout) findViewById(R.id.layout_become_video_maker);
            this.E = (TextView) findViewById(R.id.tv_mul);
            this.F = (TextView) findViewById(R.id.tv_level);
            UserBean user = AppUser.getInstance().getUser();
            if (user != null) {
                this.C.setVisibility(0);
                final int auth_status = user.getAuth_status();
                if (auth_status == 4) {
                    this.E.setText(String.format("您好，%s", user.getNickname()));
                    this.F.setText(String.format("UP主等級LV%s", Integer.valueOf(user.getAuth_level())));
                } else {
                    this.E.setText("成為菠蘿UP主，流量更多分成更高");
                    this.F.setText("");
                }
                this.C.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.o0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        PostVideoActivity.this.a(auth_status, view);
                    }
                });
            } else {
                this.C.setVisibility(8);
            }
            this.G = (FrameLayout) findViewById(R.id.layout_video);
            this.G.setOnClickListener(this);
            this.H = (FrameLayout) findViewById(R.id.layout_cover);
            int b2 = (e0.b(this) - n.a(this, 36)) / 2;
            ViewGroup.LayoutParams layoutParams = this.G.getLayoutParams();
            layoutParams.width = b2;
            int i2 = b2 * 9;
            layoutParams.height = i2 / 16;
            this.G.setLayoutParams(layoutParams);
            ViewGroup.LayoutParams layoutParams2 = this.H.getLayoutParams();
            layoutParams2.width = b2;
            layoutParams2.height = i2 / 16;
            this.H.setLayoutParams(layoutParams2);
            Q();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void U() {
        PictureSelector.create(this).openGallery(PictureMimeType.ofVideo()).theme(2131821110).maxSelectNum(1).minSelectNum(1).imageSpanCount(4).selectionMode(1).previewImage(true).previewVideo(true).isCamera(true).isZoomAnim(true).enableCrop(true).compress(true).synOrAsy(true).isGif(true).freeStyleCropEnabled(true).circleDimmedLayer(false).showCropFrame(false).showCropGrid(false).minimumCompressSize(100).videoMinSecond(10).forResult(1001);
    }

    public final void V() {
        try {
            if (this.y == null || this.y.getRule() == null || this.y.getRule().getStatus() == 1) {
                if (TextUtils.isEmpty(this.s)) {
                    m0.a(this, getString(R.string.str_add_video_hint));
                } else if (this.A > 100) {
                    m0.a(this, getString(R.string.str_video_too_big_hint));
                } else if (TextUtils.isEmpty(this.r)) {
                    m0.a(this, getString(R.string.str_add_cover_hint));
                } else {
                    String obj = this.f391h.getText().toString();
                    if (TextUtils.isEmpty(obj)) {
                        m0.a(this, getString(R.string.str_add_title_hint));
                    } else if (obj.length() < 6) {
                        m0.a(this, getString(R.string.str_add_more_title_hint));
                    } else {
                        String obj2 = this.f392i.getText().toString();
                        int i2 = 0;
                        if (!TextUtils.isEmpty(obj2) && this.y != null) {
                            if (Integer.parseInt(obj2) > 0 && this.y.getIs_fee() != 1) {
                                m0.a(this, String.format("您暫時還不能發布%s視頻～", "鑽石"));
                                return;
                            } else if (Integer.parseInt(obj2) > this.y.getPrice_max()) {
                                m0.a(this, getString(R.string.str_price_set_too_high_hint));
                                return;
                            } else {
                                i2 = Integer.parseInt(obj2);
                            }
                        }
                        if (TextUtils.isEmpty(this.w)) {
                            m0.a(this, getString(R.string.please_choose_right_label));
                        } else if (!this.x) {
                            m0.a(this, getString(R.string.please_read_agree_upload_rules));
                        } else {
                            this.v.title = obj;
                            this.v.tags = this.w;
                            this.v.coins = i2;
                            p.a(this, getResources().getString(R.string.str_uploading));
                            UploadVideoTaskBean uploadVideoTaskBean = new UploadVideoTaskBean();
                            long currentTimeMillis = System.currentTimeMillis();
                            uploadVideoTaskBean.setTaskId(currentTimeMillis);
                            uploadVideoTaskBean.setAddTime(currentTimeMillis);
                            uploadVideoTaskBean.setLocalCoverUrl(this.r);
                            uploadVideoTaskBean.setLocalVideoUrl(this.s);
                            uploadVideoTaskBean.setTitle(this.v.title);
                            uploadVideoTaskBean.setTags(this.v.tags);
                            uploadVideoTaskBean.setVideoPrice(this.v.coins);
                            uploadVideoTaskBean.setCoverHeight(this.v.thumbHeight);
                            uploadVideoTaskBean.setCoverWidth(this.v.thumbWidth);
                            uploadVideoTaskBean.setUserId(b0.D().i());
                            uploadVideoTaskBean.setDuration(this.B);
                            e.c.a.j.b a2 = UploadService.a();
                            if (a2 == null) {
                                startService(new Intent(this, UploadService.class));
                                return;
                            }
                            a2.a(uploadVideoTaskBean);
                            m0.b(this, getString(R.string.str_upload_task_executed));
                            UploadManageActivity.a(this);
                            finish();
                        }
                    }
                }
            } else if (!TextUtils.isEmpty(this.y.getRule().getMsg())) {
                m0.a(this, this.y.getRule().getMsg());
            } else {
                m0.a(this, getString(R.string.str_unable_upload_video_hint));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void a0() {
        e.c.a.k.s.c(this, this.r, this.f388e);
        b0();
    }

    public final void b0() {
        try {
            if (!TextUtils.isEmpty(this.r)) {
                this.u.setImageResource(R.mipmap.ic_plus_white);
                this.f389f.setTextColor(getResources().getColor(R.color.white));
                this.f389f.setText(getResources().getString(R.string.str_replace_cover));
                this.f390g.setBackgroundResource(R.drawable.bg_rectangle_color_80000_corner_5);
            } else {
                this.u.setImageResource(R.mipmap.ic_plus_black);
                this.f389f.setTextColor(getResources().getColor(R.color.primary_text_color));
                this.f389f.setText(getResources().getString(R.string.str_add_cover));
                this.f390g.setBackgroundColor(getResources().getColor(R.color.transparent));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void c0() {
        try {
            if (!TextUtils.isEmpty(this.s)) {
                this.t.setImageResource(R.mipmap.ic_plus_white);
                this.f386c.setTextColor(getResources().getColor(R.color.white));
                this.f386c.setText(getResources().getString(R.string.str_replace_video));
                this.f387d.setBackgroundResource(R.drawable.bg_rectangle_color_80000_corner_5);
            } else {
                this.t.setImageResource(R.mipmap.ic_plus_black);
                this.f386c.setTextColor(getResources().getColor(R.color.primary_text_color));
                this.f386c.setText(getResources().getString(R.string.str_upload_video));
                this.f387d.setBackgroundColor(getResources().getColor(R.color.transparent));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void d0() {
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(this, Uri.parse(this.s));
            Bitmap frameAtTime = mediaMetadataRetriever.getFrameAtTime();
            if (frameAtTime != null) {
                String a2 = e.f.a.d.b0.a(frameAtTime, e.c.a.b.f7936i, System.currentTimeMillis() + "_0" + Checker.JPEG);
                if (!frameAtTime.isRecycled()) {
                    frameAtTime.recycle();
                }
                String str = System.currentTimeMillis() + Checker.JPEG;
                q.a(a2, e.c.a.b.j, str);
                e.c.a.k.s.c(this, e.c.a.b.j + "/" + str, this.f385b);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void e0() {
        PictureSelector.create(this).openGallery(PictureMimeType.ofImage()).maxSelectNum(1).minSelectNum(1).imageSpanCount(4).selectionMode(1).previewImage(true).previewVideo(true).isCamera(true).isZoomAnim(true).enableCrop(true).compress(true).synOrAsy(true).isGif(false).freeStyleCropEnabled(true).circleDimmedLayer(false).showCropFrame(true).showCropGrid(true).minimumCompressSize(100).forResult(1002);
    }

    public final void f0() {
        this.q.a(new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.CAMERA", "android.permission.READ_PHONE_STATE"}, this.J);
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i3 != -1) {
            return;
        }
        if (i2 == 1001) {
            try {
                List<LocalMedia> obtainMultipleResult = PictureSelector.obtainMultipleResult(intent);
                if (obtainMultipleResult.size() != 0) {
                    this.s = obtainMultipleResult.get(0).getPath();
                    this.A = obtainMultipleResult.get(0).getDuration() / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
                    this.B = obtainMultipleResult.get(0).getDuration();
                    d0();
                    c0();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        } else if (i2 == 1002) {
            try {
                List<LocalMedia> obtainMultipleResult2 = PictureSelector.obtainMultipleResult(intent);
                this.r = obtainMultipleResult2.get(0).getCutPath();
                this.v.thumbWidth = obtainMultipleResult2.get(0).getWidth();
                this.v.thumbHeight = obtainMultipleResult2.get(0).getHeight();
                a0();
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.layout_upload_video) {
            N();
        } else if (view.getId() == R.id.layout_add_cover) {
            G();
        } else if (view.getId() == R.id.btn_post_video) {
            V();
        } else if (view.getId() == R.id.layout_tag) {
            try {
                if (this.y != null && this.y.getTags() != null && !this.y.getTags().isEmpty()) {
                    k0 k0Var = new k0(this, this.y.getTags());
                    k0Var.setConfirmListener(new k0.b() { // from class: e.c.a.c.m0
                        @Override // e.c.a.f.k0.b
                        public final void a(List list, String str) {
                            PostVideoActivity.this.b(list, str);
                        }
                    });
                    p.a(this, k0Var);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        } else if (view.getId() == R.id.tv_upload_rule) {
            try {
                if (this.y != null && !TextUtils.isEmpty(this.y.getRule_text())) {
                    PlainTextActivity.a(this, this.y.getRule_text(), getString(R.string.str_upload_rule));
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        } else if (view.getId() == R.id.layout_video && !TextUtils.isEmpty(this.s)) {
            VideoSimplePlayActivity.a(this, this.s);
        }
    }

    @l(threadMode = ThreadMode.MAIN)
    public void onCoverInfoChangeEvent(UpdateVideoEvent updateVideoEvent) {
        this.r = updateVideoEvent.thumbUrl;
        UploadVideoBean uploadVideoBean = this.v;
        uploadVideoBean.thumbWidth = updateVideoEvent.width;
        uploadVideoBean.thumbHeight = updateVideoEvent.height;
        a0();
    }

    @Override // com.blmvl.blvl.activity.AbsActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        h.a.a.c.d().d(this);
    }

    @l(threadMode = ThreadMode.MAIN)
    public void onVideoMakerApplySuccessEvent(VideoMakerApplySuccessEvent videoMakerApplySuccessEvent) {
        finish();
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.activity_post_video;
    }

    public /* synthetic */ void b(List list, String str) {
        c(list);
        this.w = str;
    }

    public final void c(List<String> list) {
        if (list != null && !list.isEmpty()) {
            this.j.setAdapter(new b(list));
        }
    }

    public static void a(Context context) {
        context.startActivity(new Intent(context, PostVideoActivity.class));
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        try {
            d(getString(R.string.str_post_video));
            h.a.a.c.d().c(this);
            this.v = new UploadVideoBean();
            R();
            b0();
            c0();
            this.q = new c0(this);
            v.a("BL_POST_VIDEO_PAGE");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public /* synthetic */ void a(CompoundButton compoundButton, boolean z) {
        this.x = z;
    }

    public /* synthetic */ void a(int i2, View view) {
        if (i2 == 4) {
            s.a(this, VideoMakerHomePageActivity.class);
        } else if (i2 == 0 || i2 == 2) {
            s.a(this, BecomeVideoMakerActivity.class);
        } else if (i2 == 1 || i2 == 3) {
            s.a(this, VideoMakerApplySubmitResultActivity.class);
        }
    }
}

package com.slzhibo.library.utils.live;

import android.content.Context;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

import io.agora.rtc.IRtcEngineEventHandler;
import io.agora.rtc.RtcEngine;
import io.agora.rtc.video.VideoCanvas;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.p507y.Disposable;
import io.reactivex.schedulers.Schedulers;
import com.slzhibo.library.ui.interfaces.RTCCallBack;
import com.slzhibo.library.utils.LogManager;
import com.slzhibo.library.utils.MainThreadUtils;

/* renamed from: e.t.a.i.k0.n */
/* loaded from: classes2.dex */
public class RTCController {

    /* renamed from: a */
    public RtcEngine f20239a;

    /* renamed from: b */
    public Context f20240b;

    /* renamed from: c */
    public RTCCallBack f20241c;

    /* renamed from: f */
    public Disposable f20244f;

    /* renamed from: g */
    public Disposable f20245g;

    /* renamed from: d */
    public List<Integer> f20242d = new ArrayList();

    /* renamed from: e */
    public int f20243e = -1;

    /* renamed from: h */
    public IRtcEngineEventHandler f20246h = new C6031a();

    public RTCController(Context context) {
        this.f20240b = context;
    }

    /* compiled from: RTCController.java */
    /* renamed from: e.t.a.i.k0.n$a */
    /* loaded from: classes2.dex */
    public class C6031a extends IRtcEngineEventHandler {
        public C6031a() {
        }

        /* renamed from: a */
        public /* synthetic */ void m1232a(Long l) throws Exception {
            if (RTCController.this.f20244f != null && RTCController.this.f20241c != null) {
                RTCController.this.f20241c.mo4266b();
            }
        }

        @Override // io.agora.rtc.IRtcEngineEventHandler
        public void onError(int i) {
            super.onError(i);
            LogManager.m1148b("rtc  onError ===> err = " + i);
            if (i != 0 && RTCController.this.f20241c != null) {
                RTCController.this.f20241c.mo4268a(i);
            }
        }

        @Override // io.agora.rtc.IRtcEngineEventHandler
        public void onJoinChannelSuccess(String str, int i, int i2) {
            super.onJoinChannelSuccess(str, i, i2);
            if (RTCController.this.f20241c != null) {
                RTCController.this.f20241c.mo4267a(str);
            }
            if (RTCController.this.f20243e == 1) {
                RTCController.this.f20244f = Observable.m485c(60L, TimeUnit.SECONDS, AndroidSchedulers.m453a()).m494b(new Consumer() { // from class: e.t.a.i.k0.e
                    @Override // p481f.p482a.p483a0.Consumer
                    public final void accept(Object obj) {
                        C6031a.this.m1232a((Long) obj);
                    }
                });
            }
        }

        @Override // io.agora.rtc.IRtcEngineEventHandler
        public void onUserJoined(final int i, int i2) {
            super.onUserJoined(i, i2);
            if (RTCController.this.f20243e == 1) {
                RTCController.this.m1241c();
                if (RTCController.this.m1254a(i)) {
                    RTCController.this.m1245b();
                } else {
                    MainThreadUtils.m1140a().m1139a(new MainThreadUtils.AbstractC6045a() { // from class: e.t.a.i.k0.c
                        @Override // p067e.p304t.p305a.p432i.MainThreadUtils.AbstractC6045a
                        /* renamed from: a */
                        public final void mo1137a() {
                            C6031a.this.m1234a(i);
                        }
                    });
                }
            }
        }

        @Override // io.agora.rtc.IRtcEngineEventHandler
        public void onUserOffline(final int i, int i2) {
            super.onUserOffline(i, i2);
            if (i2 != 0) {
                if (i2 == 1 && RTCController.this.f20243e == 1) {
                    RTCController.this.f20242d.add(Integer.valueOf(i));
                    RTCController.this.f20245g = Observable.m485c(60L, TimeUnit.SECONDS, AndroidSchedulers.m453a()).m494b(new Consumer() { // from class: e.t.a.i.k0.d
                        @Override // p481f.p482a.p483a0.Consumer
                        public final void accept(Object obj) {
                            C6031a.this.m1233a(i, (Long) obj);
                        }
                    });
                }
            } else if (RTCController.this.f20241c != null) {
                RTCController.this.f20241c.mo4265b(i);
            }
        }

        @Override // io.agora.rtc.IRtcEngineEventHandler
        public void onWarning(int i) {
            super.onWarning(i);
        }

        /* renamed from: a */
        public /* synthetic */ void m1234a(int i) {
            VideoCanvas c;
            if (RTCController.this.f20241c != null && (c = RTCController.this.f20241c.mo4264c(i)) != null && RTCController.this.f20239a != null) {
                RTCController.this.f20239a.setupRemoteVideo(c);
            }
        }

        /* renamed from: a */
        public /* synthetic */ void m1233a(int i, Long l) throws Exception {
            if (RTCController.this.f20245g != null && RTCController.this.f20241c != null) {
                RTCController.this.f20241c.mo4263d(i);
            }
        }
    }

    /* renamed from: c */
    public final void m1241c() {
        Disposable bVar = this.f20244f;
        if (bVar != null) {
            bVar.dispose();
            this.f20244f = null;
        }
    }

    /* renamed from: b */
    public void m1242b(boolean z) {
        RtcEngine rtcEngine = this.f20239a;
        if (rtcEngine != null) {
            rtcEngine.muteLocalAudioStream(z);
        }
    }

    /* renamed from: a */
    public void m1253a(RTCCallBack nVar) {
        this.f20241c = nVar;
    }

    /* renamed from: a */
    public void m1248a(final String str, final int i, final String str2, final String str3, final int i2) {
        Observable.m503a(true).m507a(Schedulers.m549b()).m489b(Schedulers.m549b()).m494b(new Consumer() { // from class: e.t.a.i.k0.g
            @Override // p481f.p482a.p483a0.Consumer
            public final void accept(Object obj) {
                RTCController.this.m1247a(str, i2, str3, str2, i, (Boolean) obj);
            }
        });
    }

    /* renamed from: b */
    public final void m1245b() {
        Disposable bVar = this.f20245g;
        if (bVar != null) {
            bVar.dispose();
            this.f20245g = null;
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m1247a(String str, int i, String str2, String str3, int i2, Boolean bool) throws Exception {
        if (this.f20239a == null) {
            try {
                this.f20239a = RtcEngine.create(this.f20240b.getApplicationContext(), str, this.f20246h);
                this.f20239a.setChannelProfile(1);
                this.f20239a.setClientRole(1);
                this.f20243e = i;
                if (this.f20243e == 1) {
                    this.f20239a.enableVideo();
                    this.f20239a.enableLocalVideo(false);
                } else if (this.f20243e == 2) {
                    this.f20239a.disableVideo();
                }
                if (this.f20239a.joinChannel(str2, str3, "yy", i2) != 0) {
                    this.f20239a.leaveChannel();
                    throw new Exception("ERR_REFUSED");
                }
            } catch (Exception e) {
                e.printStackTrace();
                RTCCallBack nVar = this.f20241c;
                if (nVar != null) {
                    nVar.mo4269a();
                }
            }
        }
    }

    /* renamed from: a */
    public void m1246a(boolean z) {
        RtcEngine rtcEngine = this.f20239a;
        if (rtcEngine != null) {
            rtcEngine.muteAllRemoteAudioStreams(z);
            this.f20239a.muteAllRemoteVideoStreams(z);
        }
    }

    /* renamed from: a */
    public void m1255a() {
        Observable.m503a(true).m507a(Schedulers.m549b()).m489b(Schedulers.m549b()).m494b(new Consumer() { // from class: e.t.a.i.k0.f
            @Override // p481f.p482a.p483a0.Consumer
            public final void accept(Object obj) {
                RTCController.this.m1249a((Boolean) obj);
            }
        });
    }

    /* renamed from: a */
    public /* synthetic */ void m1249a(Boolean bool) throws Exception {
        RtcEngine rtcEngine = this.f20239a;
        if (rtcEngine != null) {
            rtcEngine.leaveChannel();
        }
        RtcEngine.destroy();
        this.f20239a = null;
        this.f20241c = null;
    }

    /* renamed from: a */
    public final boolean m1254a(int i) {
        List<Integer> list;
        return this.f20245g != null && (list = this.f20242d) != null && !list.isEmpty() && this.f20242d.get(0).intValue() == i;
    }
}

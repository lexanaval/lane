package com.skiy.lane;

import android.app.Application;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import p000.AbstractC0694so;
import p000.C0066bp;
import p000.C0140dp;
import p000.a78;
import p000.bh1;
import p000.du4;
import p000.hc4;
import p000.j15;
import p000.jl2;
import p000.kc4;
import p000.kg1;
import p000.kl2;
import p000.lc4;
import p000.lg1;
import p000.ll2;
import p000.ml2;
import p000.nl2;
import p000.oi1;
import p000.ol2;
import p000.pl2;
import p000.pt3;
import p000.qu4;
import p000.sp8;
import p000.tt4;
import p000.uc7;
import p000.v84;
import p000.vi3;
import p000.z14;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class MainActivity extends kg1 {

    /* JADX INFO: renamed from: D */
    public static final /* synthetic */ int f4865D = 0;

    /* JADX INFO: renamed from: C */
    public C0140dp f4866C;

    @Override // p000.kg1, p000.jg1, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String dataString;
        byte b = 14;
        sp8 sp8Var = new sp8(0, 0, new a78(b));
        sp8 sp8Var2 = new sp8(-419430401, -2145707237, new a78(b));
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        ll2 ml2Var = j15.f15501H;
        if (ml2Var == null) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 35) {
                ml2Var = new pl2();
            } else if (i >= 30) {
                ml2Var = new ol2();
            } else if (i >= 29) {
                ml2Var = new nl2();
            } else {
                ml2Var = i >= 28 ? new ml2() : new ll2();
            }
            j15.f15501H = ml2Var;
        }
        ll2 ll2Var = ml2Var;
        jl2 jl2Var = new jl2(ll2Var, sp8Var, sp8Var2, this, decorView);
        ViewGroup viewGroup = (ViewGroup) decorView;
        int i2 = 0;
        while (true) {
            if (i2 >= viewGroup.getChildCount()) {
                kl2 kl2Var = new kl2(jl2Var, viewGroup.getContext());
                kl2Var.setTag(ll2Var);
                kl2Var.setVisibility(8);
                kl2Var.setWillNotDraw(true);
                viewGroup.addView(kl2Var);
                break;
            }
            int i3 = i2 + 1;
            View childAt = viewGroup.getChildAt(i2);
            if (childAt == null) {
                throw new IndexOutOfBoundsException();
            }
            if (childAt.getTag() instanceof ll2) {
                break;
            } else {
                i2 = i3;
            }
        }
        jl2Var.run();
        Window window = getWindow();
        window.getClass();
        ll2Var.mo6883a(window);
        super.onCreate(bundle);
        this.f4866C = new C0140dp(this);
        AbstractC0694so.m9908a(getIntent(), new v84(1, uc7.f35427a, uc7.class, "notificationOpened", "notificationOpened(Ljava/util/Map;)V", 0, (byte) 7));
        if (bundle == null) {
            Intent intent = getIntent();
            v84 v84Var = new v84(1, kc4.f17594a, kc4.class, "handleSystemUrl", "handleSystemUrl(Ljava/lang/String;)Z", 0, (byte) 8);
            if (z14.m12812k(intent != null ? intent.getAction() : null, "android.intent.action.VIEW") && (intent.getFlags() & 1048576) == 0 && (dataString = intent.getDataString()) != null && ((Boolean) v84Var.mo37c(dataString)).booleanValue()) {
                intent.setData(null);
            }
        }
        bh1 bh1Var = new bh1(378943187, true, new pt3((Object) this, (byte) 9));
        ViewGroup.LayoutParams layoutParams = lg1.f19712a;
        View childAt2 = ((ViewGroup) getWindow().getDecorView().findViewById(android.R.id.content)).getChildAt(0);
        oi1 oi1Var = childAt2 instanceof oi1 ? (oi1) childAt2 : null;
        if (oi1Var != null) {
            oi1Var.setParentCompositionContext(null);
            oi1Var.setContent(bh1Var);
            return;
        }
        oi1 oi1Var2 = new oi1(this);
        oi1Var2.setParentCompositionContext(null);
        oi1Var2.setContent(bh1Var);
        View decorView2 = getWindow().getDecorView();
        if (tt4.m10395u(decorView2) == null) {
            decorView2.setTag(R.id.view_tree_lifecycle_owner, this);
        }
        if (qu4.m8955k(decorView2) == null) {
            decorView2.setTag(R.id.view_tree_view_model_store_owner, this);
        }
        if (du4.m2563w(decorView2) == null) {
            decorView2.setTag(R.id.view_tree_saved_state_registry_owner, this);
        }
        setContentView(oi1Var2, lg1.f19712a);
    }

    @Override // p000.kg1, android.app.Activity
    public final void onNewIntent(Intent intent) {
        String dataString;
        boolean z;
        intent.getClass();
        super.onNewIntent(intent);
        setIntent(intent);
        AbstractC0694so.m9908a(intent, new v84(1, uc7.f35427a, uc7.class, "notificationOpened", "notificationOpened(Ljava/util/Map;)V", 0, (byte) 9));
        kc4 kc4Var = kc4.f17594a;
        if (z14.m12812k(intent.getAction(), "android.intent.action.VIEW") && (intent.getFlags() & 1048576) == 0 && (dataString = intent.getDataString()) != null) {
            hc4 hc4VarM6725a = lc4.m6725a(dataString);
            if (hc4VarM6725a == null) {
                z = false;
            } else {
                kc4.f17596c.m7896M(hc4VarM6725a, true);
                z = true;
            }
            if (z) {
                intent.setData(null);
            }
        }
    }

    @Override // android.app.Activity
    public final void onPause() {
        Application application = getApplication();
        application.getClass();
        C0066bp c0066bp = ((LaneApp) application).f4864i;
        if (c0066bp == null) {
            z14.m12800N("pushNotifications");
            throw null;
        }
        if (c0066bp.f3053d == this) {
            c0066bp.f3053d = null;
            c0066bp.f3054e = null;
        }
        super.onPause();
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        Application application = getApplication();
        application.getClass();
        C0066bp c0066bp = ((LaneApp) application).f4864i;
        if (c0066bp == null) {
            z14.m12800N("pushNotifications");
            throw null;
        }
        C0140dp c0140dp = this.f4866C;
        if (c0140dp == null) {
            z14.m12800N("pushPermission");
            throw null;
        }
        vi3 vi3Var = new vi3(0, c0140dp, C0140dp.class, "requestIfNeeded", "requestIfNeeded()V", 0, (byte) 16);
        c0066bp.f3053d = this;
        c0066bp.f3054e = vi3Var;
        if (c0066bp.f3055f) {
            c0066bp.f3055f = false;
            vi3Var.mo240b();
        }
        uc7 uc7Var = uc7.f35427a;
        uc7.m10672a();
    }
}

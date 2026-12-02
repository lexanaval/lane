package p000;

import com.google.android.filament.Engine;
import com.google.android.filament.SwapChain;

/* JADX INFO: renamed from: gi */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0244gi implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f11128i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ChoreographerFrameCallbackC0539oi f11129j;

    public /* synthetic */ C0244gi(ChoreographerFrameCallbackC0539oi choreographerFrameCallbackC0539oi, byte b) {
        this.f11128i = b;
        this.f11129j = choreographerFrameCallbackC0539oi;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f11128i;
        boolean z = true;
        ChoreographerFrameCallbackC0539oi choreographerFrameCallbackC0539oi = this.f11129j;
        switch (b) {
            case 0:
                choreographerFrameCallbackC0539oi.m8017c();
                break;
            case 1:
                nu0 nu0Var = choreographerFrameCallbackC0539oi.f25421i;
                choreographerFrameCallbackC0539oi.m8019e(nu0Var.getWidth(), nu0Var.getHeight());
                break;
            case 2:
                choreographerFrameCallbackC0539oi.f25434v.m2302E(false);
                choreographerFrameCallbackC0539oi.f25430r.unregisterDisplayListener(choreographerFrameCallbackC0539oi.f25420R);
                choreographerFrameCallbackC0539oi.f25436x = null;
                Engine engine = (Engine) choreographerFrameCallbackC0539oi.f25422j.f22520a.f31635j;
                SwapChain swapChain = choreographerFrameCallbackC0539oi.f25435w;
                if (swapChain != null) {
                    engine.m1853s(swapChain);
                    engine.m1857w();
                }
                choreographerFrameCallbackC0539oi.f25435w = null;
                break;
            case 3:
                choreographerFrameCallbackC0539oi.f25431s.m8147b();
                break;
            case 4:
                if (!choreographerFrameCallbackC0539oi.f25403A) {
                    choreographerFrameCallbackC0539oi.m8028n(false);
                    choreographerFrameCallbackC0539oi.f25423k.mo240b();
                }
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ou0 ou0Var = choreographerFrameCallbackC0539oi.f25431s;
                if (ou0Var.f26255c) {
                    if (!ou0Var.f26267o) {
                        ou0Var.f26253a = ou0Var.f26257e;
                        ou0Var.f26254b = ou0Var.f26258f;
                    }
                    ou0Var.f26255c = false;
                    ou0Var.f26257e = 0.0d;
                    ou0Var.f26258f = 0.0d;
                    double d = ou0Var.f26253a;
                    ou0Var.f26263k = d;
                    ou0Var.f26264l = ou0Var.f26254b;
                    ou0Var.f26268p = ou0.m8145c(d, ou0Var.f26265m);
                    ou0Var.f26269q = ou0.m8145c(ou0Var.f26254b, ou0Var.f26266n);
                    ou0Var.f26270r = 0.0d;
                    if (ou0Var.f26253a == 0.0d && ou0Var.f26254b == 0.0d) {
                        z = false;
                    }
                    ou0Var.f26271s = z;
                }
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                choreographerFrameCallbackC0539oi.f25434v.m2302E(choreographerFrameCallbackC0539oi.f25438z && choreographerFrameCallbackC0539oi.f25419Q > 0.0f && choreographerFrameCallbackC0539oi.f25435w != null);
                break;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                choreographerFrameCallbackC0539oi.f25431s.m8149e(0.0d, 0.0d);
                dc1 dc1Var = choreographerFrameCallbackC0539oi.f25434v;
                zi0 zi0Var = (zi0) dc1Var.f5827m;
                zi0Var.f43403b = 0.0d;
                zi0Var.f43404c = false;
                dc1Var.m2300C(0.0d);
                break;
            default:
                choreographerFrameCallbackC0539oi.f25431s.m8147b();
                break;
        }
        return dc9.f5870a;
    }
}

package p000;

import android.view.Display;
import android.view.Surface;
import com.google.android.filament.Engine;
import com.google.android.filament.SwapChain;

/* JADX INFO: renamed from: ca */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0087ca implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f3951i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f3952j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f3953k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f3954l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f3955m;

    /* JADX WARN: Type inference failed for: r2v1, types: [boolean, int] */
    public /* synthetic */ C0087ca(ChoreographerFrameCallbackC0539oi choreographerFrameCallbackC0539oi, Surface surface, long j, Display display) {
        this.f3951i = (byte) 1;
        this.f3953k = choreographerFrameCallbackC0539oi;
        this.f3954l = surface;
        this.f3952j = (int) j;
        this.f3955m = display;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        switch (this.f3951i) {
            case 0:
                boolean z = this.f3952j;
                bz0 bz0Var = (bz0) this.f3953k;
                w73 w73Var = (w73) this.f3954l;
                if (!((Boolean) ((ef5) this.f3955m).getValue()).booleanValue() && !z) {
                    bz0Var.m1381a(w73Var);
                }
                break;
            case 1:
                ChoreographerFrameCallbackC0539oi choreographerFrameCallbackC0539oi = (ChoreographerFrameCallbackC0539oi) this.f3953k;
                Surface surface = (Surface) this.f3954l;
                long j = this.f3952j ? 1L : 0L;
                Display display = (Display) this.f3955m;
                Engine engine = (Engine) choreographerFrameCallbackC0539oi.f25422j.f22520a.f31635j;
                SwapChain swapChain = choreographerFrameCallbackC0539oi.f25435w;
                if (swapChain != null) {
                    engine.m1853s(swapChain);
                }
                choreographerFrameCallbackC0539oi.f25435w = engine.m1844j(j, surface);
                choreographerFrameCallbackC0539oi.f25434v.m2302E(choreographerFrameCallbackC0539oi.f25438z && choreographerFrameCallbackC0539oi.f25419Q > 0.0f);
                choreographerFrameCallbackC0539oi.f25430r.unregisterDisplayListener(choreographerFrameCallbackC0539oi.f25420R);
                choreographerFrameCallbackC0539oi.f25436x = display;
                choreographerFrameCallbackC0539oi.f25430r.registerDisplayListener(choreographerFrameCallbackC0539oi.f25420R, choreographerFrameCallbackC0539oi.f25426n.f7703b);
                display.getClass();
                choreographerFrameCallbackC0539oi.m8031q(display);
                break;
            default:
                boolean z2 = this.f3952j;
                r39 r39Var = (r39) this.f3953k;
                j39 j39Var = (j39) this.f3954l;
                ef5 ef5Var = (ef5) this.f3955m;
                if (z2) {
                    ((w73) ef5Var.getValue()).mo240b();
                }
                e65.m2776G(r39Var.f29934l, null, null, new q39(r39Var, j39Var, null, (byte) 1), 3);
                break;
        }
        return dc9.f5870a;
    }

    public /* synthetic */ C0087ca(boolean z, Object obj, Object obj2, ef5 ef5Var, byte b) {
        this.f3951i = b;
        this.f3952j = z;
        this.f3953k = obj;
        this.f3954l = obj2;
        this.f3955m = ef5Var;
    }
}

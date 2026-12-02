package p000;

import android.window.OnBackInvokedDispatcher;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dr0 implements jn4 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f6545i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f6546j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f6547k;

    public /* synthetic */ dr0(qn4 qn4Var, C0400kr c0400kr) {
        this.f6545i = (byte) 2;
        this.f6547k = qn4Var;
        this.f6546j = c0400kr;
    }

    @Override // p000.jn4
    /* JADX INFO: renamed from: i */
    public final void mo1224i(mn4 mn4Var, dn4 dn4Var) {
        byte b = this.f6545i;
        en4 en4Var = en4.f8027m;
        Object obj = this.f6546j;
        Object obj2 = this.f6547k;
        switch (b) {
            case 0:
                ChoreographerFrameCallbackC0539oi choreographerFrameCallbackC0539oi = (ChoreographerFrameCallbackC0539oi) obj;
                qn4 qn4Var = (qn4) obj2;
                if (choreographerFrameCallbackC0539oi != null) {
                    choreographerFrameCallbackC0539oi.m8028n(qn4Var.f29073h.compareTo(en4Var) >= 0);
                }
                break;
            case 1:
                ur5 ur5Var = (ur5) obj;
                kg1 kg1Var = (kg1) obj2;
                if (dn4Var == dn4.ON_CREATE) {
                    OnBackInvokedDispatcher onBackInvokedDispatcher = kg1Var.getOnBackInvokedDispatcher();
                    onBackInvokedDispatcher.getClass();
                    ur5Var.m10792c(onBackInvokedDispatcher);
                }
                break;
            default:
                qn4 qn4Var2 = (qn4) obj2;
                C0400kr c0400kr = (C0400kr) obj;
                if (qn4Var2.f29073h != en4.f8023i) {
                    C0250go c0250go = c0400kr.f18502a;
                    if (c0250go != null) {
                        c0250go.setForeground(qn4Var2.f29073h.compareTo(en4Var) >= 0);
                    }
                } else {
                    C0250go c0250go2 = c0400kr.f18502a;
                    if (c0250go2 != null) {
                        c0250go2.m4213b();
                    }
                }
                break;
        }
    }

    public /* synthetic */ dr0(Object obj, Object obj2, byte b) {
        this.f6545i = b;
        this.f6546j = obj;
        this.f6547k = obj2;
    }
}

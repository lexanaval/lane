package p000;

import android.webkit.WebView;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i50 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f13774i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ w73 f13775j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ef5 f13776k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ ef5 f13777l;

    public /* synthetic */ i50(ef5 ef5Var, ef5 ef5Var2, w73 w73Var) {
        this.f13774i = (byte) 2;
        this.f13776k = ef5Var;
        this.f13777l = ef5Var2;
        this.f13775j = w73Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f13774i;
        dc9 dc9Var = dc9.f5870a;
        w73 w73Var = this.f13775j;
        ef5 ef5Var = this.f13777l;
        ef5 ef5Var2 = this.f13776k;
        switch (b) {
            case 0:
                ef5Var2.setValue(null);
                w73Var.mo240b();
                ef5Var.setValue(null);
                return dc9Var;
            case 1:
                if (!((bw3) ef5Var2.getValue()).f3338a || ((C0913yl) ef5Var.getValue()) == null) {
                    w73Var.mo240b();
                } else {
                    C0913yl c0913yl = (C0913yl) ef5Var.getValue();
                    if (c0913yl != null) {
                        WebView webView = c0913yl.f42002a;
                        if (!c0913yl.f42008g && c0913yl.f42009h != null && webView.canGoBack()) {
                            webView.goBack();
                            c0913yl.m12666c(null, true);
                        }
                    }
                }
                return dc9Var;
            default:
                return new rw5((o83) ef5Var2.getValue(), (y73) ef5Var.getValue(), ((Number) w73Var.mo240b()).intValue());
        }
    }

    public /* synthetic */ i50(w73 w73Var, ef5 ef5Var, ef5 ef5Var2, byte b) {
        this.f13774i = b;
        this.f13775j = w73Var;
        this.f13776k = ef5Var;
        this.f13777l = ef5Var2;
    }
}

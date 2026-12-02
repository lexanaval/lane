package p000;

import androidx.appcompat.widget.Toolbar;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xz8 implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f41089i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Toolbar f41090j;

    public /* synthetic */ xz8(Toolbar toolbar, byte b) {
        this.f41089i = b;
        this.f41090j = toolbar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.f41089i;
        Toolbar toolbar = this.f41090j;
        switch (b) {
            case 0:
                a09 a09Var = toolbar.f1274S;
                d95 d95Var = a09Var == null ? null : a09Var.f22j;
                if (d95Var != null) {
                    d95Var.collapseActionView();
                }
                break;
            default:
                toolbar.m469l();
                break;
        }
    }
}

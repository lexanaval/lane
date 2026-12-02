package p000;

import android.widget.AbsListView;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class np4 implements AbsListView.OnScrollListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ pp4 f24189a;

    public np4(pp4 pp4Var) {
        this.f24189a = pp4Var;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        pp4 pp4Var = this.f24189a;
        lp4 lp4Var = pp4Var.f27650v;
        C0814vx c0814vx = pp4Var.f27636D;
        if (i != 1 || c0814vx.getInputMethodMode() == 2 || c0814vx.getContentView() == null) {
            return;
        }
        pp4Var.f27654z.removeCallbacks(lp4Var);
        lp4Var.run();
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}

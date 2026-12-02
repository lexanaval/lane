package p000;

import android.widget.PopupWindow;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class h95 implements PopupWindow.OnDismissListener {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ i95 f12403i;

    public h95(i95 i95Var) {
        this.f12403i = i95Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f12403i.mo4919c();
    }
}

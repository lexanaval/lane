package p000;

import androidx.appcompat.widget.ActionBarOverlayLayout;

/* JADX INFO: renamed from: g4 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0230g4 implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f10456i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ActionBarOverlayLayout f10457j;

    public /* synthetic */ RunnableC0230g4(ActionBarOverlayLayout actionBarOverlayLayout, byte b) {
        this.f10456i = b;
        this.f10457j = actionBarOverlayLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.f10456i;
        ActionBarOverlayLayout actionBarOverlayLayout = this.f10457j;
        switch (b) {
            case 0:
                actionBarOverlayLayout.m443c();
                actionBarOverlayLayout.f1208B = actionBarOverlayLayout.f1216k.animate().translationY(0.0f).setListener(actionBarOverlayLayout.f1209C);
                break;
            default:
                actionBarOverlayLayout.m443c();
                actionBarOverlayLayout.f1208B = actionBarOverlayLayout.f1216k.animate().translationY(-actionBarOverlayLayout.f1216k.getHeight()).setListener(actionBarOverlayLayout.f1209C);
                break;
        }
    }
}

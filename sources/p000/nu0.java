package p000;

import android.view.TextureView;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nu0 extends TextureView {

    /* JADX INFO: renamed from: i */
    public fr0 f24371i;

    /* JADX INFO: renamed from: j */
    public C0244gi f24372j;

    /* JADX INFO: renamed from: k */
    public C0244gi f24373k;

    @Override // android.view.TextureView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        fr0 fr0Var = this.f24371i;
        if (fr0Var != null) {
            this.f24371i = null;
            fr0Var.mo240b();
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        C0244gi c0244gi = this.f24372j;
        if (c0244gi != null) {
            c0244gi.mo240b();
        }
        this.f24372j = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.TextureView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        C0244gi c0244gi = this.f24373k;
        if (c0244gi != null) {
            c0244gi.mo240b();
        }
    }
}

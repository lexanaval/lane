package p000;

import android.graphics.Canvas;
import android.graphics.Picture;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yd4 extends Picture {

    /* JADX INFO: renamed from: a */
    public final dd3 f41709a;

    public yd4(dd3 dd3Var) {
        this.f41709a = dd3Var;
    }

    @Override // android.graphics.Picture
    public final Canvas beginRecording(int i, int i2) {
        return new Canvas();
    }

    @Override // android.graphics.Picture
    public final void draw(Canvas canvas) {
        Canvas canvas2 = AbstractC0762ui.f35681a;
        C0725ti c0725ti = new C0725ti();
        c0725ti.f33971a = canvas;
        this.f41709a.m2336c(c0725ti, null);
    }

    @Override // android.graphics.Picture
    public final int getHeight() {
        return (int) (this.f41709a.f5909u & 4294967295L);
    }

    @Override // android.graphics.Picture
    public final int getWidth() {
        return (int) (this.f41709a.f5909u >> 32);
    }

    @Override // android.graphics.Picture
    public final boolean requiresHardwareAcceleration() {
        return true;
    }

    @Override // android.graphics.Picture
    public final void endRecording() {
    }
}

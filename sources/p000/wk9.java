package p000;

import android.media.VolumeProvider;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wk9 extends VolumeProvider {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ e75 f38886a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wk9(e75 e75Var, int i, int i2, int i3, String str) {
        super(i, i2, i3, str);
        this.f38886a = e75Var;
    }

    @Override // android.media.VolumeProvider
    public final void onAdjustVolume(int i) {
        e75 e75Var = this.f38886a;
        fh9.m3531f(e75Var.f7274f, new d75(e75Var.f7275g, i, (byte) 1));
    }

    @Override // android.media.VolumeProvider
    public final void onSetVolumeTo(int i) {
        e75 e75Var = this.f38886a;
        fh9.m3531f(e75Var.f7274f, new d75(e75Var.f7275g, i, (byte) 0));
    }
}

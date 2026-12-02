package p000;

import android.view.View;
import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class kn9 extends vz4 {

    /* JADX INFO: renamed from: a */
    public final Window f18329a;

    public kn9(Window window) {
        this.f18329a = window;
    }

    @Override // p000.vz4
    /* JADX INFO: renamed from: F */
    public final void mo6356F(boolean z) {
        Window window = this.f18329a;
        if (!z) {
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (-17));
        } else {
            window.clearFlags(134217728);
            window.addFlags(Integer.MIN_VALUE);
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() | 16);
        }
    }

    @Override // p000.vz4
    /* JADX INFO: renamed from: G */
    public final void mo6357G(boolean z) {
        Window window = this.f18329a;
        if (!z) {
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (-8193));
        } else {
            window.clearFlags(67108864);
            window.addFlags(Integer.MIN_VALUE);
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() | 8192);
        }
    }
}

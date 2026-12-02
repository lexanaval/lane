package p000;

import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class ln9 extends vz4 {

    /* JADX INFO: renamed from: a */
    public final WindowInsetsController f20101a;

    /* JADX INFO: renamed from: b */
    public final Window f20102b;

    public ln9(Window window) {
        this.f20101a = window.getInsetsController();
        this.f20102b = window;
    }

    @Override // p000.vz4
    /* JADX INFO: renamed from: F */
    public void mo6356F(boolean z) {
        m6922Z(16, 16, z);
    }

    @Override // p000.vz4
    /* JADX INFO: renamed from: G */
    public void mo6357G(boolean z) {
        m6922Z(8192, 8, z);
    }

    /* JADX INFO: renamed from: Z */
    public final void m6922Z(int i, int i2, boolean z) {
        Window window = this.f20102b;
        if (window == null) {
            WindowInsetsController windowInsetsController = this.f20101a;
            if (z) {
                windowInsetsController.setSystemBarsAppearance(i2, i2);
                return;
            } else {
                windowInsetsController.setSystemBarsAppearance(0, i2);
                return;
            }
        }
        if (z) {
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | i);
        } else {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (~i));
        }
    }
}

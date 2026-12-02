package p000;

import android.os.Build;
import android.view.View;
import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class ll2 {
    /* JADX INFO: renamed from: b */
    public void mo6884b(sp8 sp8Var, sp8 sp8Var2, Window window, View view, boolean z, boolean z2) {
        vz4 ln9Var;
        sp8Var.getClass();
        sp8Var2.getClass();
        window.getClass();
        view.getClass();
        yy4.m12768v(window, false);
        window.setStatusBarColor(z ? sp8Var.f32722b : sp8Var.f32721a);
        window.setNavigationBarColor(z2 ? sp8Var2.f32722b : sp8Var2.f32721a);
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            ln9Var = new mn9(window);
        } else {
            ln9Var = i >= 30 ? new ln9(window) : new kn9(window);
        }
        ln9Var.mo6357G(!z);
        ln9Var.mo6356F(!z2);
    }

    /* JADX INFO: renamed from: a */
    public void mo6883a(Window window) {
    }
}

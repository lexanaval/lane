package p000;

import android.app.Dialog;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class g82 extends e65 {

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ byte f10694v = 0;

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ j23 f10695w;

    public g82(h82 h82Var, g82 g82Var) {
        this.f10695w = h82Var;
    }

    @Override // p000.e65
    /* JADX INFO: renamed from: I */
    public final View mo2802I(int i) {
        byte b = this.f10694v;
        j23 j23Var = this.f10695w;
        switch (b) {
            case 0:
                Dialog dialog = ((h82) j23Var).f12358k0;
                if (dialog != null) {
                    return dialog.findViewById(i);
                }
                return null;
            default:
                throw new IllegalStateException("Fragment " + j23Var + " does not have a view");
        }
    }

    @Override // p000.e65
    /* JADX INFO: renamed from: J */
    public final boolean mo2803J() {
        switch (this.f10694v) {
            case 0:
                return ((h82) this.f10695w).f12362o0;
            default:
                return false;
        }
    }

    public g82(j23 j23Var) {
        this.f10695w = j23Var;
    }
}

package p000;

import android.content.ClipData;
import android.os.Build;

/* JADX INFO: renamed from: xi */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0873xi implements va1 {

    /* JADX INFO: renamed from: a */
    public final d65 f40340a;

    public C0873xi(d65 d65Var) {
        this.f40340a = d65Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m12176a(ta1 ta1Var) {
        d65 d65Var = this.f40340a;
        if (ta1Var != null) {
            d65Var.m2256k().setPrimaryClip(ta1Var.f33608a);
        } else if (Build.VERSION.SDK_INT >= 28) {
            d65Var.m2256k().clearPrimaryClip();
        } else {
            d65Var.m2256k().setPrimaryClip(ClipData.newPlainText("", ""));
        }
    }
}

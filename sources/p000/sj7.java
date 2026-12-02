package p000;

import android.os.Bundle;
import java.util.Arrays;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class sj7 implements lw7 {

    /* JADX INFO: renamed from: a */
    public final LinkedHashSet f32481a = new LinkedHashSet();

    public sj7(ep3 ep3Var) {
        ep3Var.m3109W("androidx.savedstate.Restarter", this);
    }

    @Override // p000.lw7
    /* JADX INFO: renamed from: a */
    public final Bundle mo2385a() {
        Bundle bundleM2493l = ds7.m2493l((ox5[]) Arrays.copyOf(new ox5[0], 0));
        fy4.m3784w0(bundleM2493l, "classes_to_restore", xb1.m12040T0(this.f32481a));
        return bundleM2493l;
    }
}

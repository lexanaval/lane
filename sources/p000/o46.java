package p000;

import android.view.View;
import android.widget.Magnifier;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class o46 implements k46 {

    /* JADX INFO: renamed from: a */
    public static final o46 f24826a = new o46();

    @Override // p000.k46
    /* JADX INFO: renamed from: a */
    public final boolean mo6019a() {
        return true;
    }

    @Override // p000.k46
    /* JADX INFO: renamed from: b */
    public final j46 mo6020b(View view, boolean z, long j, float f, float f2, boolean z2, e42 e42Var, float f3) {
        if (z) {
            return new n46(new Magnifier(view));
        }
        long jMo850P0 = e42Var.mo850P0(j);
        float fMo859r0 = e42Var.mo859r0(f);
        float fMo859r1 = e42Var.mo859r0(f2);
        Magnifier.Builder builder = new Magnifier.Builder(view);
        if (jMo850P0 != 9205357640488583168L) {
            builder.setSize(j15.m5435C(Float.intBitsToFloat((int) (jMo850P0 >> 32))), j15.m5435C(Float.intBitsToFloat((int) (jMo850P0 & 4294967295L))));
        }
        if (!Float.isNaN(fMo859r0)) {
            builder.setCornerRadius(fMo859r0);
        }
        if (!Float.isNaN(fMo859r1)) {
            builder.setElevation(fMo859r1);
        }
        if (!Float.isNaN(f3)) {
            builder.setInitialZoom(f3);
        }
        builder.setClippingEnabled(z2);
        return new n46(builder.build());
    }
}

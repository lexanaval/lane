package p000;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class b84 {

    /* JADX INFO: renamed from: a */
    public final dc1 f2259a = new dc1((byte) 10);

    /* JADX INFO: renamed from: a */
    public final void m932a(List list) {
        dc1 dc1Var = this.f2259a;
        yj4 yj4Var = (yj4) ((iv0) dc1Var.f5823i).f15247i;
        yj4 yj4Var2 = yj4.f41964j;
        if (yj4Var.compareTo(yj4Var2) > 0) {
            dc1Var.m2328z(list);
            return;
        }
        long jM10982b = vb5.m10982b();
        dc1Var.m2328z(list);
        long jM12773a = yy8.m12773a(jM10982b);
        int size = ((ConcurrentHashMap) ((oa1) dc1Var.f5826l).f25077k).size();
        iv0 iv0Var = (iv0) dc1Var.f5823i;
        StringBuilder sbM10175r = tc5.m10175r(size, "Started ", " definitions in ");
        C0769up c0769up = re2.f30351j;
        sbM10175r.append(re2.m9264j(jM12773a, ve2.MICROSECONDS) / 1000.0d);
        sbM10175r.append(" ms");
        iv0Var.mo4613Z0(yj4Var2, sbM10175r.toString());
    }
}

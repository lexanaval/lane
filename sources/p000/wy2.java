package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wy2 implements du7 {

    /* JADX INFO: renamed from: a */
    public static final wy2 f39443a = new wy2();

    @Override // p000.du7
    /* JADX INFO: renamed from: b */
    public final ob5 mo2574b(ob5 ob5Var, float f, boolean z) {
        if (f <= 0.0d) {
            qy3.m9032a("invalid weight; must be greater than zero");
        }
        if (f > Float.MAX_VALUE) {
            f = Float.MAX_VALUE;
        }
        return ob5Var.mo6714D(new if4(f, true));
    }
}

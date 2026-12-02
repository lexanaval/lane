package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h21 {

    /* JADX INFO: renamed from: a */
    public static final iw5 f12063a;

    /* JADX INFO: renamed from: b */
    public static final iw5 f12064b;

    /* JADX INFO: renamed from: c */
    public static final float f12065c;

    /* JADX INFO: renamed from: d */
    public static final float f12066d;

    static {
        float f = o99.f25034A;
        float f2 = o99.f25035B;
        f12063a = new iw5(f, 8.0f, f2, 8.0f);
        if (!(f2 >= 0.0f)) {
            qy3.m9032a("Padding must be non-negative");
        }
        f12064b = new iw5(12.0f, 8.0f, 12.0f, 8.0f);
        if (!((8.0f >= 0.0f) & (8.0f >= 0.0f))) {
            qy3.m9032a("Padding must be non-negative");
        }
        f12065c = 58.0f;
        ky5 ky5Var = uu6.f36150a;
        f12066d = ((Boolean) ky5Var.getValue()).booleanValue() ? 36.0f : 40.0f;
        ((Boolean) ky5Var.getValue()).booleanValue();
        ((Boolean) ky5Var.getValue()).booleanValue();
        ((Boolean) ky5Var.getValue()).booleanValue();
        ((Boolean) ky5Var.getValue()).booleanValue();
        ((Boolean) ky5Var.getValue()).getClass();
        ((Boolean) ky5Var.getValue()).getClass();
        ((Boolean) ky5Var.getValue()).getClass();
        ((Boolean) ky5Var.getValue()).getClass();
        ((Boolean) ky5Var.getValue()).getClass();
        ((Boolean) ky5Var.getValue()).getClass();
        ((Boolean) ky5Var.getValue()).booleanValue();
        ((Boolean) ky5Var.getValue()).booleanValue();
        ((Boolean) ky5Var.getValue()).booleanValue();
        ((Boolean) ky5Var.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: a */
    public static g21 m4358a(long j, long j2, long j3, long j4, k93 k93Var, int i) {
        return m4359b(((e15) k93Var.m6078j(h15.f12043a)).f7018a).m3911a(j, j2, (i & 4) != 0 ? bc1.f2455i : j3, (i & 8) != 0 ? bc1.f2455i : j4);
    }

    /* JADX INFO: renamed from: b */
    public static g21 m4359b(nc1 nc1Var) {
        g21 g21Var = nc1Var.f23581W;
        if (g21Var != null) {
            return g21Var;
        }
        g21 g21Var2 = new g21(pc1.m8381b(nc1Var, l14.f18923s), pc1.m8381b(nc1Var, l14.f18929y), bc1.m1005c(l14.f18925u, pc1.m8381b(nc1Var, l14.f18924t)), bc1.m1005c(l14.f18927w, pc1.m8381b(nc1Var, l14.f18926v)));
        nc1Var.f23581W = g21Var2;
        return g21Var2;
    }
}

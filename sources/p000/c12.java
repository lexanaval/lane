package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class c12 {

    /* JADX INFO: renamed from: a */
    public int f3526a;

    /* JADX INFO: renamed from: b */
    public boolean f3527b;

    /* JADX INFO: renamed from: c */
    public int f3528c;

    /* JADX INFO: renamed from: d */
    public float f3529d;

    /* JADX INFO: renamed from: e */
    public Object f3530e;

    /* JADX INFO: renamed from: a */
    public static int m1417a(ri4 ri4Var, boolean z) {
        return z ? ((si4) xb1.m12067r0(ri4Var.f30566l)).f32344a + 1 : ((si4) xb1.m12058i0(ri4Var.f30566l)).f32344a - 1;
    }

    /* JADX INFO: renamed from: b */
    public static int m1418b(cg4 cg4Var, boolean z) {
        bv5 bv5Var = bv5.f3294i;
        if (z) {
            dg4 dg4Var = (dg4) xb1.m12067r0(cg4Var.f4247n);
            return (cg4Var.f4251r == bv5Var ? dg4Var.f6130x : dg4Var.f6131y) + 1;
        }
        dg4 dg4Var2 = (dg4) xb1.m12058i0(cg4Var.f4247n);
        return (cg4Var.f4251r == bv5Var ? dg4Var2.f6130x : dg4Var2.f6131y) - 1;
    }
}

package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gm5 implements hm5 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [kf5] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [kf5] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r8v0, types: [nb5] */
    /* JADX WARN: Type inference failed for: r8v1, types: [nb5] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [nb5] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    @Override // p000.hm5
    /* JADX INFO: renamed from: e */
    public final boolean mo4150e(nb5 nb5Var) {
        ?? kf5Var = 0;
        while (nb5Var != 0) {
            if (nb5Var instanceof qt6) {
                ((qt6) nb5Var).mo8719Z();
            } else if ((nb5Var.f23503k & 16) != 0 && (nb5Var instanceof k32)) {
                nb5 nb5Var2 = ((k32) nb5Var).f17225x;
                int i = 0;
                kf5Var = kf5Var;
                nb5Var = nb5Var;
                while (nb5Var2 != null) {
                    if ((nb5Var2.f23503k & 16) != 0) {
                        i++;
                        kf5Var = kf5Var;
                        if (i == 1) {
                            nb5Var = nb5Var2;
                        } else {
                            if (kf5Var == 0) {
                                kf5Var = new kf5(0, new nb5[16]);
                            }
                            if (nb5Var != 0) {
                                kf5Var.m6248b(nb5Var);
                                nb5Var = 0;
                            }
                            kf5Var.m6248b(nb5Var2);
                        }
                    }
                    nb5Var2 = nb5Var2.f23506n;
                    kf5Var = kf5Var;
                    nb5Var = nb5Var;
                }
                if (i != 1) {
                }
            }
            nb5Var = C0823w5.m11348K(kf5Var);
        }
        return false;
    }

    @Override // p000.hm5
    /* JADX INFO: renamed from: f */
    public final int mo4151f() {
        return 16;
    }

    @Override // p000.hm5
    /* JADX INFO: renamed from: j */
    public final void mo4152j(te4 te4Var, long j, cg3 cg3Var, int i, boolean z) {
        te4Var.m10204B(j, cg3Var, i, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [nb5] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [nb5] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [kf5] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [kf5] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v4 */
    @Override // p000.hm5
    /* JADX INFO: renamed from: k */
    public final boolean mo4153k(cg3 cg3Var, te4 te4Var) {
        im5 im5Var = (im5) te4Var.f33828N.f13142e;
        im5Var.getClass();
        nb5 nb5VarM5178m1 = im5Var.m5178m1(jm5.m5755g(16));
        if (nb5VarM5178m1 != null && nb5VarM5178m1.f23514v) {
            if (!nb5VarM5178m1.f23501i.f23514v) {
                sy3.m9965b("visitLocalDescendants called on an unattached node");
            }
            nb5 nb5Var = nb5VarM5178m1.f23501i;
            if ((nb5Var.f23504l & 16) != 0) {
                while (nb5Var != null) {
                    if ((nb5Var.f23503k & 16) != 0) {
                        ?? M11348K = nb5Var;
                        ?? kf5Var = 0;
                        while (M11348K != 0) {
                            if (M11348K instanceof qt6) {
                                if (((qt6) M11348K).mo5244M0()) {
                                    cg3Var.f4233k = cg3Var.f4231i.f27194b - 1;
                                    return true;
                                }
                            } else if ((M11348K.f23503k & 16) != 0 && (M11348K instanceof k32)) {
                                nb5 nb5Var2 = ((k32) M11348K).f17225x;
                                int i = 0;
                                M11348K = M11348K;
                                kf5Var = kf5Var;
                                while (nb5Var2 != null) {
                                    if ((nb5Var2.f23503k & 16) != 0) {
                                        i++;
                                        kf5Var = kf5Var;
                                        if (i == 1) {
                                            M11348K = nb5Var2;
                                        } else {
                                            if (kf5Var == 0) {
                                                kf5Var = new kf5(0, new nb5[16]);
                                            }
                                            if (M11348K != 0) {
                                                kf5Var.m6248b(M11348K);
                                                M11348K = 0;
                                            }
                                            kf5Var.m6248b(nb5Var2);
                                        }
                                    }
                                    nb5Var2 = nb5Var2.f23506n;
                                    M11348K = M11348K;
                                    kf5Var = kf5Var;
                                }
                                if (i != 1) {
                                }
                            }
                            M11348K = C0823w5.m11348K(kf5Var);
                        }
                    }
                    nb5Var = nb5Var.f23506n;
                }
            }
        }
        return false;
    }

    @Override // p000.hm5
    /* JADX INFO: renamed from: l */
    public final boolean mo4154l(te4 te4Var) {
        return true;
    }
}

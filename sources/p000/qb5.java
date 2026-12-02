package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public interface qb5 extends j32 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [j32, qb5] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12, types: [nb5] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [nb5] */
    /* JADX WARN: Type inference failed for: r2v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [kf5] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [kf5] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX INFO: renamed from: i */
    default Object mo8691i() {
        C0288hp c0288hp;
        db7 db7Var = a25.f72h;
        nb5 nb5Var = (nb5) this;
        if (!nb5Var.f23501i.f23514v) {
            sy3.m9964a("ModifierLocal accessed from an unattached node");
        }
        if (!nb5Var.f23501i.f23514v) {
            sy3.m9965b("visitAncestors called on an unattached node");
        }
        nb5 nb5Var2 = nb5Var.f23501i.f23505m;
        te4 te4VarM11355R = C0823w5.m11355R(this);
        while (te4VarM11355R != null) {
            if ((((nb5) te4VarM11355R.f33828N.f13144g).f23504l & 32) != 0) {
                while (nb5Var2 != null) {
                    if ((nb5Var2.f23503k & 32) != 0) {
                        ?? M11348K = nb5Var2;
                        ?? kf5Var = 0;
                        while (M11348K != 0) {
                            if (M11348K instanceof qb5) {
                                qb5 qb5Var = (qb5) M11348K;
                                if (qb5Var.mo8692i0().mo6966i(db7Var)) {
                                    return qb5Var.mo8692i0().mo6967l(db7Var);
                                }
                            } else if ((M11348K.f23503k & 32) != 0 && (M11348K instanceof k32)) {
                                nb5 nb5Var3 = ((k32) M11348K).f17225x;
                                int i = 0;
                                M11348K = M11348K;
                                kf5Var = kf5Var;
                                while (nb5Var3 != null) {
                                    if ((nb5Var3.f23503k & 32) != 0) {
                                        i++;
                                        kf5Var = kf5Var;
                                        if (i == 1) {
                                            M11348K = nb5Var3;
                                        } else {
                                            if (kf5Var == 0) {
                                                kf5Var = new kf5(0, new nb5[16]);
                                            }
                                            if (M11348K != 0) {
                                                kf5Var.m6248b(M11348K);
                                                M11348K = 0;
                                            }
                                            kf5Var.m6248b(nb5Var3);
                                        }
                                    }
                                    nb5Var3 = nb5Var3.f23506n;
                                    M11348K = M11348K;
                                    kf5Var = kf5Var;
                                }
                                if (i != 1) {
                                }
                            }
                            M11348K = C0823w5.m11348K(kf5Var);
                        }
                    }
                    nb5Var2 = nb5Var2.f23505m;
                }
            }
            te4VarM11355R = te4VarM11355R.m10252u();
            nb5Var2 = (te4VarM11355R == null || (c0288hp = te4VarM11355R.f33828N) == null) ? null : (dq8) c0288hp.f13143f;
        }
        return db7Var.f5818a.mo240b();
    }

    /* JADX INFO: renamed from: i0 */
    default lq4 mo8692i0() {
        return yn2.f42092d;
    }
}

package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pb5 {

    /* JADX INFO: renamed from: a */
    public final ViewTreeObserverOnGlobalLayoutListenerC0429lj f27076a;

    /* JADX INFO: renamed from: b */
    public pe5 f27077b;

    /* JADX INFO: renamed from: c */
    public pe5 f27078c;

    /* JADX INFO: renamed from: d */
    public pe5 f27079d;

    /* JADX INFO: renamed from: e */
    public pe5 f27080e;

    /* JADX INFO: renamed from: f */
    public boolean f27081f;

    public pb5(ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj) {
        this.f27076a = viewTreeObserverOnGlobalLayoutListenerC0429lj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [nb5] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [nb5] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [kf5] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [kf5] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX INFO: renamed from: b */
    public static void m8377b(nb5 nb5Var, db7 db7Var) {
        if (!nb5Var.f23501i.f23514v) {
            sy3.m9965b("visitSubtreeIf called on an unattached node");
        }
        kf5 kf5Var = new kf5(0, new nb5[16]);
        nb5 nb5Var2 = nb5Var.f23501i;
        nb5 nb5Var3 = nb5Var2.f23506n;
        if (nb5Var3 == null) {
            C0823w5.m11371f(kf5Var, nb5Var2);
        } else {
            kf5Var.m6248b(nb5Var3);
        }
        while (true) {
            int i = kf5Var.f17778k;
            if (i == 0) {
                return;
            }
            nb5 nb5Var4 = (nb5) kf5Var.m6257k(i - 1);
            if ((nb5Var4.f23504l & 32) != 0) {
                nb5 nb5Var5 = nb5Var4;
                while (true) {
                    if (nb5Var5 != null && nb5Var5.f23514v) {
                        if ((nb5Var5.f23503k & 32) != 0) {
                            ?? M11348K = nb5Var5;
                            ?? kf5Var2 = 0;
                            while (M11348K != 0) {
                                if (M11348K instanceof qb5) {
                                    if (((qb5) M11348K).mo8692i0().mo6966i(db7Var)) {
                                        break;
                                    }
                                } else if ((M11348K.f23503k & 32) != 0 && (M11348K instanceof k32)) {
                                    nb5 nb5Var6 = ((k32) M11348K).f17225x;
                                    int i2 = 0;
                                    M11348K = M11348K;
                                    kf5Var2 = kf5Var2;
                                    while (nb5Var6 != null) {
                                        if ((nb5Var6.f23503k & 32) != 0) {
                                            i2++;
                                            kf5Var2 = kf5Var2;
                                            if (i2 == 1) {
                                                M11348K = nb5Var6;
                                            } else {
                                                if (kf5Var2 == 0) {
                                                    kf5Var2 = new kf5(0, new nb5[16]);
                                                }
                                                if (M11348K != 0) {
                                                    kf5Var2.m6248b(M11348K);
                                                    M11348K = 0;
                                                }
                                                kf5Var2.m6248b(nb5Var6);
                                            }
                                        }
                                        nb5Var6 = nb5Var6.f23506n;
                                        M11348K = M11348K;
                                        kf5Var2 = kf5Var2;
                                    }
                                    if (i2 != 1) {
                                    }
                                }
                                M11348K = C0823w5.m11348K(kf5Var2);
                            }
                        }
                        nb5Var5 = nb5Var5.f23506n;
                    }
                }
            }
            C0823w5.m11371f(kf5Var, nb5Var4);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m8378a() {
        if (this.f27081f) {
            return;
        }
        this.f27081f = true;
        xh2 xh2Var = new xh2(this, (byte) 26);
        pe5 pe5Var = this.f27076a.f19906y0;
        if (pe5Var.m8397e(xh2Var)) {
            return;
        }
        pe5Var.m8393a(xh2Var);
    }
}

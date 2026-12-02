package p000;

import android.os.Trace;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zz2 extends nb5 implements jj1, ip5, qb5, j32 {

    /* JADX INFO: renamed from: A */
    public final int f44126A;

    /* JADX INFO: renamed from: B */
    public kv7 f44127B;

    /* JADX INFO: renamed from: w */
    public final boolean f44128w;

    /* JADX INFO: renamed from: x */
    public final m83 f44129x;

    /* JADX INFO: renamed from: y */
    public boolean f44130y;

    /* JADX INFO: renamed from: z */
    public boolean f44131z;

    public zz2(int i, m83 m83Var, int i2) {
        i = (i2 & 1) != 0 ? 1 : i;
        boolean z = (i2 & 2) == 0;
        m83Var = (i2 & 4) != 0 ? null : m83Var;
        this.f44128w = z;
        this.f44129x = m83Var;
        this.f44126A = i;
    }

    /* JADX INFO: renamed from: w1 */
    public static boolean m13178w1(zz2 zz2Var) {
        return zz2Var.m13187v1(7);
    }

    @Override // p000.ip5
    /* JADX INFO: renamed from: B0 */
    public final void mo3222B0() {
        m13185t1();
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: c1 */
    public final boolean mo558c1() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0036  */
    /* JADX WARN: Code duplicated, block: B:18:0x004a  */
    @Override // p000.nb5
    /* JADX INFO: renamed from: g1 */
    public final void mo4g1() {
        mz2 mz2Var;
        int iOrdinal = m13184s1().ordinal();
        if (iOrdinal == 0) {
            mz2Var = (mz2) C0823w5.m11356S(this).getFocusOwner();
            mz2Var.m7372c(8, true, false);
            if (this.f44128w) {
                mz2Var.f23027a.m6839H();
            }
            mz2Var.f23030d.m5382a();
        } else if (iOrdinal == 1) {
            kz2 focusOwner = C0823w5.m11356S(this).getFocusOwner();
            zz2 zz2VarM6469q = l14.m6469q(this);
            if (zz2VarM6469q != null && zz2VarM6469q.f44128w) {
                mz2 mz2Var2 = (mz2) focusOwner;
                mz2Var2.f23027a.m6839H();
                mz2Var2.f23030d.m5382a();
            }
        } else if (iOrdinal == 2) {
            mz2Var = (mz2) C0823w5.m11356S(this).getFocusOwner();
            mz2Var.m7372c(8, true, false);
            if (this.f44128w) {
                mz2Var.f23027a.m6839H();
            }
            mz2Var.f23030d.m5382a();
        } else if (iOrdinal != 3) {
            fr2.m3615n();
            return;
        }
        kv7 kv7Var = this.f44127B;
        if (kv7Var != null) {
            ((j05) kv7Var).m5399D();
        }
        this.f44127B = null;
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: h1 */
    public final void mo3223h1() {
        if (m13184s1().m10836b()) {
            ((mz2) C0823w5.m11356S(this).getFocusOwner()).m7372c(8, true, true);
        }
    }

    /* JADX INFO: renamed from: n1 */
    public final boolean m13179n1(int i) {
        int iOrdinal = C0823w5.m11346I(this, i).ordinal();
        if (iOrdinal == 0) {
            return C0823w5.m11347J(this);
        }
        if (iOrdinal == 1) {
            return false;
        }
        if (iOrdinal == 2) {
            return true;
        }
        if (iOrdinal == 3) {
            return false;
        }
        fr2.m3615n();
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [nb5] */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [nb5] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [kf5] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [kf5] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX INFO: renamed from: o1 */
    public final void m13180o1(uz2 uz2Var, uz2 uz2Var2) {
        C0288hp c0288hp;
        m83 m83Var;
        mz2 mz2Var = (mz2) C0823w5.m11356S(this).getFocusOwner();
        zz2 zz2VarM7376g = mz2Var.m7376g();
        if (!uz2Var.equals(uz2Var2) && (m83Var = this.f44129x) != null) {
            m83Var.mo5o(uz2Var, uz2Var2);
        }
        nb5 nb5Var = this.f23501i;
        if (!nb5Var.f23514v) {
            sy3.m9965b("visitAncestors called on an unattached node");
        }
        nb5 nb5Var2 = this.f23501i;
        te4 te4VarM11355R = C0823w5.m11355R(this);
        while (te4VarM11355R != null) {
            if ((((nb5) te4VarM11355R.f33828N.f13144g).f23504l & 5120) != 0) {
                while (nb5Var2 != null) {
                    int i = nb5Var2.f23503k;
                    if ((i & 5120) != 0) {
                        if (nb5Var2 != nb5Var && (i & 1024) != 0) {
                            return;
                        }
                        if ((i & 4096) != 0) {
                            ?? M11348K = nb5Var2;
                            ?? kf5Var = 0;
                            while (M11348K != 0) {
                                if (M11348K instanceof bz2) {
                                    bz2 bz2Var = (bz2) M11348K;
                                    if (zz2VarM7376g == mz2Var.m7376g()) {
                                        bz2Var.mo1384P(uz2Var2);
                                    }
                                } else if ((M11348K.f23503k & 4096) != 0 && (M11348K instanceof k32)) {
                                    nb5 nb5Var3 = ((k32) M11348K).f17225x;
                                    int i2 = 0;
                                    M11348K = M11348K;
                                    kf5Var = kf5Var;
                                    while (nb5Var3 != null) {
                                        if ((nb5Var3.f23503k & 4096) != 0) {
                                            i2++;
                                            kf5Var = kf5Var;
                                            if (i2 == 1) {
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
                                    if (i2 != 1) {
                                    }
                                }
                                M11348K = C0823w5.m11348K(kf5Var);
                            }
                        }
                    }
                    nb5Var2 = nb5Var2.f23505m;
                }
            }
            te4VarM11355R = te4VarM11355R.m10252u();
            nb5Var2 = (te4VarM11355R == null || (c0288hp = te4VarM11355R.f33828N) == null) ? null : (dq8) c0288hp.f13143f;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11, types: [nb5] */
    /* JADX WARN: Type inference failed for: r6v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [nb5] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [kf5] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [kf5] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX INFO: renamed from: p1 */
    public final oz2 m13181p1() {
        boolean z;
        C0288hp c0288hp;
        oz2 oz2Var = new oz2();
        oz2Var.f26510a = true;
        qz2 qz2Var = qz2.f29583b;
        oz2Var.f26511b = qz2Var;
        oz2Var.f26512c = qz2Var;
        oz2Var.f26513d = qz2Var;
        oz2Var.f26514e = qz2Var;
        oz2Var.f26515f = qz2Var;
        oz2Var.f26516g = qz2Var;
        oz2Var.f26517h = qz2Var;
        oz2Var.f26518i = qz2Var;
        oz2Var.f26519j = new iq2((byte) 12);
        oz2Var.f26520k = new iq2((byte) 13);
        oz2Var.f26521l = hf3.f12696v;
        int i = this.f44126A;
        if (i == 1) {
            z = true;
        } else if (i == 0) {
            z = !(((fz3) ((hz3) ((gz3) z14.m12822v(this, oj1.f25530m))).f13540a.getValue()).f10261a == 1);
        } else {
            if (i != 2) {
                fr2.m3619r("Unknown Focusability");
                return null;
            }
            z = false;
        }
        oz2Var.f26510a = z;
        nb5 nb5Var = this.f23501i;
        if (!nb5Var.f23514v) {
            sy3.m9965b("visitAncestors called on an unattached node");
        }
        nb5 nb5Var2 = this.f23501i;
        te4 te4VarM11355R = C0823w5.m11355R(this);
        loop0: while (te4VarM11355R != null) {
            if ((((nb5) te4VarM11355R.f33828N.f13144g).f23504l & 3072) != 0) {
                while (nb5Var2 != null) {
                    int i2 = nb5Var2.f23503k;
                    if ((i2 & 3072) != 0) {
                        if (nb5Var2 != nb5Var && (i2 & 1024) != 0) {
                            break loop0;
                        }
                        if ((i2 & 2048) != 0) {
                            ?? kf5Var = 0;
                            ?? M11348K = nb5Var2;
                            while (M11348K != 0) {
                                if (M11348K instanceof pz2) {
                                    ((pz2) M11348K).mo736M(oz2Var);
                                } else if ((M11348K.f23503k & 2048) != 0 && (M11348K instanceof k32)) {
                                    nb5 nb5Var3 = ((k32) M11348K).f17225x;
                                    int i3 = 0;
                                    M11348K = M11348K;
                                    kf5Var = kf5Var;
                                    while (nb5Var3 != null) {
                                        if ((nb5Var3.f23503k & 2048) != 0) {
                                            i3++;
                                            kf5Var = kf5Var;
                                            if (i3 == 1) {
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
                                    if (i3 != 1) {
                                    }
                                }
                                M11348K = C0823w5.m11348K(kf5Var);
                            }
                        }
                    }
                    nb5Var2 = nb5Var2.f23505m;
                }
            }
            te4VarM11355R = te4VarM11355R.m10252u();
            nb5Var2 = (te4VarM11355R == null || (c0288hp = te4VarM11355R.f33828N) == null) ? null : (dq8) c0288hp.f13143f;
        }
        return oz2Var;
    }

    /* JADX INFO: renamed from: q1 */
    public final uj7 m13182q1(be4 be4Var) {
        uj7 uj7Var = m13181p1().f26521l;
        if (uj7Var != hf3.f12696v) {
            return be4Var == null ? uj7Var : uj7Var.m10739m(be4Var.mo634M(C0823w5.m11354Q(this), 0L));
        }
        return be4Var != null ? be4Var.mo635N(C0823w5.m11354Q(this), false) : s85.m9657d(0L, x11.m11778O(C0823w5.m11354Q(this).f19045k));
    }

    /* JADX INFO: renamed from: r1 */
    public final wg4 m13183r1() {
        C0288hp c0288hp;
        Object obj;
        if (!this.f23501i.f23514v) {
            sy3.m9965b("visitAncestors called on an unattached node");
        }
        nb5 nb5Var = this.f23501i.f23505m;
        te4 te4VarM11355R = C0823w5.m11355R(this);
        loop0: while (te4VarM11355R != null) {
            if ((((nb5) te4VarM11355R.f33828N.f13144g).f23504l & 8388640) != 0) {
                while (nb5Var != null) {
                    int i = nb5Var.f23503k;
                    if ((i & 8388640) != 0) {
                        if ((8388608 & i) != 0) {
                            if (!(nb5Var instanceof wg4)) {
                                if (nb5Var instanceof k32) {
                                    nb5Var = null;
                                    for (nb5 nb5Var2 = ((k32) nb5Var).f17225x; nb5Var2 != null; nb5Var2 = nb5Var2.f23506n) {
                                        if (nb5Var2 instanceof wg4) {
                                            nb5Var = nb5Var2;
                                        }
                                    }
                                } else {
                                    nb5Var = null;
                                }
                            }
                            wg4 wg4Var = (wg4) nb5Var;
                            if (wg4Var != null) {
                                return wg4Var;
                            }
                        } else if ((i & 32) == 0) {
                            continue;
                        } else {
                            if (nb5Var instanceof qb5) {
                                obj = nb5Var;
                            } else if (nb5Var instanceof k32) {
                                obj = null;
                                for (nb5 nb5Var3 = ((k32) nb5Var).f17225x; nb5Var3 != null; nb5Var3 = nb5Var3.f23506n) {
                                    if (nb5Var3 instanceof qb5) {
                                        obj = nb5Var3;
                                    }
                                }
                            } else {
                                obj = null;
                            }
                            qb5 qb5Var = (qb5) obj;
                            if (qb5Var != null) {
                                lq4 lq4VarMo8692i0 = qb5Var.mo8692i0();
                                db7 db7Var = j15.f15506a;
                                if (lq4VarMo8692i0.mo6966i(db7Var)) {
                                    return (wg4) qb5Var.mo8692i0().mo6967l(db7Var);
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                    nb5Var = nb5Var.f23505m;
                }
            }
            te4VarM11355R = te4VarM11355R.m10252u();
            nb5Var = (te4VarM11355R == null || (c0288hp = te4VarM11355R.f33828N) == null) ? null : (dq8) c0288hp.f13143f;
        }
        return null;
    }

    /* JADX INFO: renamed from: s1 */
    public final uz2 m13184s1() {
        zz2 zz2VarM7376g;
        C0288hp c0288hp;
        boolean z = this.f23514v;
        uz2 uz2Var = uz2.f36307k;
        if (!z || (zz2VarM7376g = ((mz2) C0823w5.m11356S(this).getFocusOwner()).m7376g()) == null) {
            return uz2Var;
        }
        if (this == zz2VarM7376g) {
            return uz2.f36305i;
        }
        if (zz2VarM7376g.f23514v) {
            if (!zz2VarM7376g.f23501i.f23514v) {
                sy3.m9965b("visitAncestors called on an unattached node");
            }
            nb5 nb5Var = zz2VarM7376g.f23501i.f23505m;
            te4 te4VarM11355R = C0823w5.m11355R(zz2VarM7376g);
            while (te4VarM11355R != null) {
                if ((((nb5) te4VarM11355R.f33828N.f13144g).f23504l & 1024) != 0) {
                    while (nb5Var != null) {
                        if ((nb5Var.f23503k & 1024) != 0) {
                            nb5 nb5VarM11348K = nb5Var;
                            kf5 kf5Var = null;
                            while (nb5VarM11348K != null) {
                                if (nb5VarM11348K instanceof zz2) {
                                    if (this == ((zz2) nb5VarM11348K)) {
                                        return uz2.f36306j;
                                    }
                                } else if ((nb5VarM11348K.f23503k & 1024) != 0 && (nb5VarM11348K instanceof k32)) {
                                    int i = 0;
                                    for (nb5 nb5Var2 = ((k32) nb5VarM11348K).f17225x; nb5Var2 != null; nb5Var2 = nb5Var2.f23506n) {
                                        if ((nb5Var2.f23503k & 1024) != 0) {
                                            i++;
                                            if (i == 1) {
                                                nb5VarM11348K = nb5Var2;
                                            } else {
                                                if (kf5Var == null) {
                                                    kf5Var = new kf5(0, new nb5[16]);
                                                }
                                                if (nb5VarM11348K != null) {
                                                    kf5Var.m6248b(nb5VarM11348K);
                                                    nb5VarM11348K = null;
                                                }
                                                kf5Var.m6248b(nb5Var2);
                                            }
                                        }
                                    }
                                    if (i != 1) {
                                    }
                                }
                                nb5VarM11348K = C0823w5.m11348K(kf5Var);
                            }
                        }
                        nb5Var = nb5Var.f23505m;
                    }
                }
                te4VarM11355R = te4VarM11355R.m10252u();
                nb5Var = (te4VarM11355R == null || (c0288hp = te4VarM11355R.f33828N) == null) ? null : (dq8) c0288hp.f13143f;
            }
        }
        return uz2Var;
    }

    /* JADX INFO: renamed from: t1 */
    public final void m13185t1() {
        int iOrdinal = m13184s1().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return;
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    fr2.m3615n();
                    return;
                }
                return;
            }
        }
        ck7 ck7Var = new ck7();
        bz4.m1402p(this, new ee1(ck7Var, this, (byte) 14));
        Object obj = ck7Var.f4584i;
        if (obj == null) {
            z14.m12800N("focusProperties");
            throw null;
        }
        if (((nz2) obj).mo4385a()) {
            return;
        }
        ((mz2) C0823w5.m11356S(this).getFocusOwner()).m7372c(8, true, true);
    }

    /* JADX INFO: renamed from: v1 */
    public final boolean m13187v1(int i) {
        Trace.beginSection("FocusTransactions:requestFocus");
        try {
            return m13181p1().f26510a ? m13179n1(i) : s85.m9665l(this, i, new xz2(i, (byte) 0));
        } finally {
            Trace.endSection();
        }
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: f1 */
    public final void mo3f1() {
    }

    /* JADX INFO: renamed from: u1 */
    public final void m13186u1() {
    }
}

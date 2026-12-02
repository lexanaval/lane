package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e44 {

    /* JADX INFO: renamed from: d */
    public static final d44 f7100d = new d44(new m44(false, false, false, false, true, "    ", "type", false, true, o91.f25016k, true), l14.f18903A);

    /* JADX INFO: renamed from: a */
    public final m44 f7101a;

    /* JADX INFO: renamed from: b */
    public final de7 f7102b;

    /* JADX INFO: renamed from: c */
    public final jl9 f7103c = new jl9((byte) 8);

    public e44(m44 m44Var, de7 de7Var) {
        this.f7101a = m44Var;
        this.f7102b = de7Var;
    }

    /* JADX INFO: renamed from: a */
    public final Object m2761a(a74 a74Var, b54 b54Var) {
        rz1 z54Var;
        a74Var.getClass();
        b54Var.getClass();
        if (b54Var instanceof u54) {
            z54Var = new f64(this, (u54) b54Var, (String) null, 12);
        } else if (b54Var instanceof g44) {
            z54Var = new g64(this, (g44) b54Var);
        } else {
            if (!(b54Var instanceof o54) && !b54Var.equals(r54.INSTANCE)) {
                fr2.m3615n();
                return null;
            }
            z54Var = new z54(this, (y54) b54Var, null);
        }
        return z54Var.mo9454h(a74Var);
    }

    /* JADX INFO: renamed from: b */
    public final Object m2762b(a74 a74Var, String str) {
        a74Var.getClass();
        str.getClass();
        al8 al8VarM1390d = bz4.m1390d(this, str);
        Object objMo9454h = new ui8(this, nq9.OBJ, al8VarM1390d, a74Var.mo24e(), null).mo9454h(a74Var);
        al8VarM1390d.m11744q();
        return objMo9454h;
    }

    /* JADX INFO: renamed from: c */
    public final b54 m2763c(a74 a74Var, Object obj) {
        a74Var.getClass();
        return i15.m4830H(this, obj, a74Var);
    }

    /* JADX INFO: renamed from: d */
    public final String m2764d(a74 a74Var, Object obj) {
        char[] cArr;
        a74Var.getClass();
        tf1 tf1Var = new tf1((byte) 3);
        m81 m81Var = m81.f21004c;
        synchronized (m81Var) {
            g00 g00Var = m81Var.f21005a;
            cArr = null;
            char[] cArr2 = (char[]) (g00Var.isEmpty() ? null : g00Var.removeLast());
            if (cArr2 != null) {
                m81Var.f21006b -= cArr2.length;
                cArr = cArr2;
            }
        }
        if (cArr == null) {
            cArr = new char[128];
        }
        tf1Var.f33881k = cArr;
        try {
            new vi8(new xa1(tf1Var), this, nq9.OBJ, new h54[nq9.f24247p.mo34a()]).mo152g(a74Var, obj);
            return tf1Var.toString();
        } finally {
            tf1Var.m10291v();
        }
    }

    /* JADX INFO: renamed from: e */
    public final b54 m2765e(String str) {
        str.getClass();
        return (b54) m2762b(f54.f8843a, str);
    }
}

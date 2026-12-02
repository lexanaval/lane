package p000;

import android.os.RemoteException;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class l65 implements zb6 {

    /* JADX INFO: renamed from: a */
    public final WeakReference f19213a;

    /* JADX INFO: renamed from: b */
    public final WeakReference f19214b;

    public l65(n65 n65Var, kh6 kh6Var) {
        this.f19213a = new WeakReference(n65Var);
        this.f19214b = new WeakReference(kh6Var);
    }

    @Override // p000.zb6
    /* JADX INFO: renamed from: A */
    public final void mo1449A() {
        n65 n65VarM6580J = m6580J();
        if (n65VarM6580J != null) {
            n65VarM6580J.m7445x();
            oa1 oa1Var = n65VarM6580J.f23344g.f28501e;
            ms3 ms3VarM7924w = oa1Var.m7924w();
            for (int i = 0; i < ms3VarM7924w.size(); i++) {
                o55 o55Var = (o55) ms3VarM7924w.get(i);
                oa1Var.m7909a0();
                n65VarM6580J.m7427d(o55Var, new x35((byte) 7));
            }
        }
    }

    @Override // p000.zb6
    /* JADX INFO: renamed from: D */
    public final void mo1452D(x86 x86Var) {
        n65 n65VarM6580J = m6580J();
        if (n65VarM6580J != null) {
            n65VarM6580J.m7445x();
            if (((kh6) this.f19214b.get()) == null) {
                return;
            }
            n65VarM6580J.f23356s = n65VarM6580J.f23356s.m2357e(x86Var);
            n65VarM6580J.f23340c.m6025a(true, true);
            try {
                h75 h75Var = (h75) n65VarM6580J.f23345h.f12312k.f6673m;
                n65 n65Var = h75Var.f12310i;
                n65Var.m7445x();
                h75Var.m4410Q(n65Var.f23357t);
            } catch (RemoteException e) {
                C0863x8.m11927B("MediaSessionImpl", "Exception in using media1 API", e);
            }
        }
    }

    @Override // p000.zb6
    /* JADX INFO: renamed from: E */
    public final void mo1453E(xb6 xb6Var) {
        n65 n65VarM6580J = m6580J();
        if (n65VarM6580J != null) {
            n65VarM6580J.m7445x();
            if (((kh6) this.f19214b.get()) == null) {
                return;
            }
            n65VarM6580J.m7430h(xb6Var);
        }
    }

    @Override // p000.zb6
    /* JADX INFO: renamed from: F */
    public final void mo1454F(f52 f52Var) {
        n65 n65VarM6580J = m6580J();
        if (n65VarM6580J != null) {
            n65VarM6580J.m7445x();
            if (((kh6) this.f19214b.get()) == null) {
                return;
            }
            de6 de6Var = n65VarM6580J.f23356s;
            t86 t86Var = de6Var.f5992a;
            int i = de6Var.f5993b;
            a68 a68Var = de6Var.f5994c;
            ac6 ac6Var = de6Var.f5995d;
            ac6 ac6Var2 = de6Var.f5996e;
            int i2 = de6Var.f5997f;
            x86 x86Var = de6Var.f5998g;
            int i3 = de6Var.f5999h;
            boolean z = de6Var.f6000i;
            kz8 kz8Var = de6Var.f6001j;
            int i4 = de6Var.f6002k;
            nj9 nj9Var = de6Var.f6003l;
            w45 w45Var = de6Var.f6004m;
            float f = de6Var.f6005n;
            float f2 = de6Var.f6006o;
            int i5 = de6Var.f6007p;
            k90 k90Var = de6Var.f6008q;
            rt1 rt1Var = de6Var.f6009r;
            int i6 = de6Var.f6011t;
            boolean z2 = de6Var.f6012u;
            boolean z3 = de6Var.f6013v;
            int i7 = de6Var.f6014w;
            boolean z4 = de6Var.f6015x;
            boolean z5 = de6Var.f6016y;
            int i8 = de6Var.f6017z;
            int i9 = de6Var.f5985A;
            w45 w45Var2 = de6Var.f5986B;
            long j = de6Var.f5987C;
            long j2 = de6Var.f5988D;
            long j3 = de6Var.f5989E;
            b79 b79Var = de6Var.f5990F;
            i69 i69Var = de6Var.f5991G;
            du4.m2560t(kz8Var.m6432l() || a68Var.f275a.f519b < kz8Var.mo4336k());
            n65VarM6580J.f23356s = new de6(t86Var, i, a68Var, ac6Var, ac6Var2, i2, x86Var, i3, z, nj9Var, kz8Var, i4, w45Var, f, f2, k90Var, i5, rt1Var, f52Var, i6, z2, z3, i7, i8, i9, z4, z5, w45Var2, j, j2, j3, b79Var, i69Var);
            n65VarM6580J.f23340c.m6025a(true, true);
            try {
                n65VarM6580J.f23345h.f12312k.m2515p();
            } catch (RemoteException e) {
                C0863x8.m11927B("MediaSessionImpl", "Exception in using media1 API", e);
            }
        }
    }

    @Override // p000.zb6
    /* JADX INFO: renamed from: G */
    public final void mo1455G(long j) {
        n65 n65VarM6580J = m6580J();
        if (n65VarM6580J != null) {
            n65VarM6580J.m7445x();
            if (((kh6) this.f19214b.get()) == null) {
                return;
            }
            de6 de6Var = n65VarM6580J.f23356s;
            t86 t86Var = de6Var.f5992a;
            int i = de6Var.f5993b;
            a68 a68Var = de6Var.f5994c;
            ac6 ac6Var = de6Var.f5995d;
            ac6 ac6Var2 = de6Var.f5996e;
            int i2 = de6Var.f5997f;
            x86 x86Var = de6Var.f5998g;
            int i3 = de6Var.f5999h;
            boolean z = de6Var.f6000i;
            kz8 kz8Var = de6Var.f6001j;
            int i4 = de6Var.f6002k;
            nj9 nj9Var = de6Var.f6003l;
            w45 w45Var = de6Var.f6004m;
            float f = de6Var.f6005n;
            float f2 = de6Var.f6006o;
            int i5 = de6Var.f6007p;
            k90 k90Var = de6Var.f6008q;
            rt1 rt1Var = de6Var.f6009r;
            f52 f52Var = de6Var.f6010s;
            int i6 = de6Var.f6011t;
            boolean z2 = de6Var.f6012u;
            boolean z3 = de6Var.f6013v;
            int i7 = de6Var.f6014w;
            boolean z4 = de6Var.f6015x;
            boolean z5 = de6Var.f6016y;
            int i8 = de6Var.f6017z;
            int i9 = de6Var.f5985A;
            w45 w45Var2 = de6Var.f5986B;
            long j2 = de6Var.f5987C;
            long j3 = de6Var.f5988D;
            b79 b79Var = de6Var.f5990F;
            i69 i69Var = de6Var.f5991G;
            du4.m2560t(kz8Var.m6432l() || a68Var.f275a.f519b < kz8Var.mo4336k());
            n65VarM6580J.f23356s = new de6(t86Var, i, a68Var, ac6Var, ac6Var2, i2, x86Var, i3, z, nj9Var, kz8Var, i4, w45Var, f, f2, k90Var, i5, rt1Var, f52Var, i6, z2, z3, i7, i8, i9, z4, z5, w45Var2, j2, j3, j, b79Var, i69Var);
            n65VarM6580J.f23340c.m6025a(true, true);
        }
    }

    @Override // p000.zb6
    /* JADX INFO: renamed from: H */
    public final void mo1456H(int i, int i2) {
        n65 n65VarM6580J = m6580J();
        if (n65VarM6580J != null) {
            n65VarM6580J.m7445x();
            if (((kh6) this.f19214b.get()) == null) {
                return;
            }
            n65VarM6580J.m7428e(new g35(i, i2, (byte) 2));
        }
    }

    @Override // p000.zb6
    /* JADX INFO: renamed from: I */
    public final void mo1457I(boolean z) {
        n65 n65VarM6580J = m6580J();
        if (n65VarM6580J != null) {
            n65VarM6580J.m7445x();
            if (((kh6) this.f19214b.get()) == null) {
                return;
            }
            de6 de6Var = n65VarM6580J.f23356s;
            t86 t86Var = de6Var.f5992a;
            int i = de6Var.f5993b;
            a68 a68Var = de6Var.f5994c;
            ac6 ac6Var = de6Var.f5995d;
            ac6 ac6Var2 = de6Var.f5996e;
            int i2 = de6Var.f5997f;
            x86 x86Var = de6Var.f5998g;
            int i3 = de6Var.f5999h;
            boolean z2 = de6Var.f6000i;
            kz8 kz8Var = de6Var.f6001j;
            int i4 = de6Var.f6002k;
            nj9 nj9Var = de6Var.f6003l;
            w45 w45Var = de6Var.f6004m;
            float f = de6Var.f6005n;
            float f2 = de6Var.f6006o;
            int i5 = de6Var.f6007p;
            k90 k90Var = de6Var.f6008q;
            rt1 rt1Var = de6Var.f6009r;
            f52 f52Var = de6Var.f6010s;
            int i6 = de6Var.f6011t;
            boolean z3 = de6Var.f6012u;
            boolean z4 = de6Var.f6013v;
            int i7 = de6Var.f6014w;
            boolean z5 = de6Var.f6016y;
            int i8 = de6Var.f6017z;
            int i9 = de6Var.f5985A;
            w45 w45Var2 = de6Var.f5986B;
            long j = de6Var.f5987C;
            long j2 = de6Var.f5988D;
            long j3 = de6Var.f5989E;
            b79 b79Var = de6Var.f5990F;
            i69 i69Var = de6Var.f5991G;
            du4.m2560t(kz8Var.m6432l() || a68Var.f275a.f519b < kz8Var.mo4336k());
            n65VarM6580J.f23356s = new de6(t86Var, i, a68Var, ac6Var, ac6Var2, i2, x86Var, i3, z2, nj9Var, kz8Var, i4, w45Var, f, f2, k90Var, i5, rt1Var, f52Var, i6, z3, z4, i7, i8, i9, z, z5, w45Var2, j, j2, j3, b79Var, i69Var);
            n65VarM6580J.f23340c.m6025a(true, true);
            try {
                h75 h75Var = (h75) n65VarM6580J.f23345h.f12312k.f6673m;
                n65 n65Var = h75Var.f12310i;
                n65Var.m7445x();
                h75Var.m4410Q(n65Var.f23357t);
            } catch (RemoteException e) {
                C0863x8.m11927B("MediaSessionImpl", "Exception in using media1 API", e);
            }
            n65VarM6580J.m7443v();
        }
    }

    /* JADX INFO: renamed from: J */
    public final n65 m6580J() {
        return (n65) this.f19213a.get();
    }

    @Override // p000.zb6
    /* JADX INFO: renamed from: a */
    public final void mo1458a(int i) {
        n65 n65VarM6580J = m6580J();
        if (n65VarM6580J != null) {
            n65VarM6580J.m7445x();
            if (((kh6) this.f19214b.get()) == null) {
                return;
            }
            de6 de6Var = n65VarM6580J.f23356s;
            n65VarM6580J.f23356s = de6Var.m2356d(de6Var.f6014w, i, de6Var.f6013v);
            n65VarM6580J.f23340c.m6025a(true, true);
            try {
                h75 h75Var = (h75) n65VarM6580J.f23345h.f12312k.f6673m;
                n65 n65Var = h75Var.f12310i;
                n65Var.m7445x();
                h75Var.m4410Q(n65Var.f23357t);
            } catch (RemoteException e) {
                C0863x8.m11927B("MediaSessionImpl", "Exception in using media1 API", e);
            }
        }
    }

    @Override // p000.zb6
    /* JADX INFO: renamed from: b */
    public final void mo1459b(int i) {
        n65 n65VarM6580J = m6580J();
        if (n65VarM6580J != null) {
            n65VarM6580J.m7445x();
            if (((kh6) this.f19214b.get()) == null) {
                return;
            }
            n65VarM6580J.f23356s = n65VarM6580J.f23356s.m2361i(i);
            n65VarM6580J.f23340c.m6025a(true, true);
            try {
                n65VarM6580J.f23345h.f12312k.m2519t(i);
            } catch (RemoteException e) {
                C0863x8.m11927B("MediaSessionImpl", "Exception in using media1 API", e);
            }
        }
    }

    @Override // p000.zb6
    /* JADX INFO: renamed from: f */
    public final void mo1463f(k90 k90Var) {
        n65 n65VarM6580J = m6580J();
        if (n65VarM6580J != null) {
            n65VarM6580J.m7445x();
            if (((kh6) this.f19214b.get()) != null) {
                n65VarM6580J.f23356s = n65VarM6580J.f23356s.m2353a(k90Var);
                n65VarM6580J.f23340c.m6025a(true, true);
                try {
                    h75 h75Var = (h75) n65VarM6580J.f23345h.f12312k.f6673m;
                    n65 n65Var = h75Var.f12310i;
                    n65Var.m7445x();
                    if (n65Var.f23357t.mo1104z().f8838a == 0) {
                        h75Var.f12316o.m2270z(k90Var);
                    }
                } catch (RemoteException e) {
                    C0863x8.m11927B("MediaSessionImpl", "Exception in using media1 API", e);
                }
            }
        }
    }

    @Override // p000.zb6
    /* JADX INFO: renamed from: g */
    public final void mo1464g(nj9 nj9Var) {
        n65 n65VarM6580J = m6580J();
        if (n65VarM6580J == null) {
            return;
        }
        n65VarM6580J.m7445x();
        de6 de6Var = n65VarM6580J.f23356s;
        t86 t86Var = de6Var.f5992a;
        int i = de6Var.f5993b;
        a68 a68Var = de6Var.f5994c;
        ac6 ac6Var = de6Var.f5995d;
        ac6 ac6Var2 = de6Var.f5996e;
        int i2 = de6Var.f5997f;
        x86 x86Var = de6Var.f5998g;
        int i3 = de6Var.f5999h;
        boolean z = de6Var.f6000i;
        kz8 kz8Var = de6Var.f6001j;
        int i4 = de6Var.f6002k;
        w45 w45Var = de6Var.f6004m;
        float f = de6Var.f6005n;
        float f2 = de6Var.f6006o;
        int i5 = de6Var.f6007p;
        k90 k90Var = de6Var.f6008q;
        rt1 rt1Var = de6Var.f6009r;
        f52 f52Var = de6Var.f6010s;
        int i6 = de6Var.f6011t;
        boolean z2 = de6Var.f6012u;
        boolean z3 = de6Var.f6013v;
        int i7 = de6Var.f6014w;
        boolean z4 = de6Var.f6015x;
        boolean z5 = de6Var.f6016y;
        int i8 = de6Var.f6017z;
        int i9 = de6Var.f5985A;
        w45 w45Var2 = de6Var.f5986B;
        long j = de6Var.f5987C;
        long j2 = de6Var.f5988D;
        long j3 = de6Var.f5989E;
        b79 b79Var = de6Var.f5990F;
        i69 i69Var = de6Var.f5991G;
        du4.m2560t(kz8Var.m6432l() || a68Var.f275a.f519b < kz8Var.mo4336k());
        n65VarM6580J.f23356s = new de6(t86Var, i, a68Var, ac6Var, ac6Var2, i2, x86Var, i3, z, nj9Var, kz8Var, i4, w45Var, f, f2, k90Var, i5, rt1Var, f52Var, i6, z2, z3, i7, i8, i9, z4, z5, w45Var2, j, j2, j3, b79Var, i69Var);
        n65VarM6580J.f23340c.m6025a(true, true);
        try {
            n65VarM6580J.f23345h.f12312k.getClass();
        } catch (RemoteException e) {
            C0863x8.m11927B("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    @Override // p000.zb6
    /* JADX INFO: renamed from: h */
    public final void mo1465h(i69 i69Var) {
        n65 n65VarM6580J = m6580J();
        if (n65VarM6580J != null) {
            n65VarM6580J.m7445x();
            if (((kh6) this.f19214b.get()) == null) {
                return;
            }
            n65VarM6580J.f23356s = n65VarM6580J.f23356s.m2366n(i69Var);
            n65VarM6580J.f23340c.m6025a(true, true);
            n65VarM6580J.m7428e(new x35((byte) 5));
        }
    }

    @Override // p000.zb6
    /* JADX INFO: renamed from: i */
    public final void mo1466i(boolean z) {
        n65 n65VarM6580J = m6580J();
        if (n65VarM6580J != null) {
            n65VarM6580J.m7445x();
            if (((kh6) this.f19214b.get()) == null) {
                return;
            }
            de6 de6Var = n65VarM6580J.f23356s;
            t86 t86Var = de6Var.f5992a;
            int i = de6Var.f5993b;
            a68 a68Var = de6Var.f5994c;
            ac6 ac6Var = de6Var.f5995d;
            ac6 ac6Var2 = de6Var.f5996e;
            int i2 = de6Var.f5997f;
            x86 x86Var = de6Var.f5998g;
            int i3 = de6Var.f5999h;
            boolean z2 = de6Var.f6000i;
            kz8 kz8Var = de6Var.f6001j;
            int i4 = de6Var.f6002k;
            nj9 nj9Var = de6Var.f6003l;
            w45 w45Var = de6Var.f6004m;
            float f = de6Var.f6005n;
            float f2 = de6Var.f6006o;
            int i5 = de6Var.f6007p;
            k90 k90Var = de6Var.f6008q;
            rt1 rt1Var = de6Var.f6009r;
            f52 f52Var = de6Var.f6010s;
            int i6 = de6Var.f6011t;
            boolean z3 = de6Var.f6012u;
            boolean z4 = de6Var.f6013v;
            int i7 = de6Var.f6014w;
            boolean z5 = de6Var.f6015x;
            int i8 = de6Var.f6017z;
            int i9 = de6Var.f5985A;
            w45 w45Var2 = de6Var.f5986B;
            long j = de6Var.f5987C;
            long j2 = de6Var.f5988D;
            long j3 = de6Var.f5989E;
            b79 b79Var = de6Var.f5990F;
            i69 i69Var = de6Var.f5991G;
            du4.m2560t(kz8Var.m6432l() || a68Var.f275a.f519b < kz8Var.mo4336k());
            n65VarM6580J.f23356s = new de6(t86Var, i, a68Var, ac6Var, ac6Var2, i2, x86Var, i3, z2, nj9Var, kz8Var, i4, w45Var, f, f2, k90Var, i5, rt1Var, f52Var, i6, z3, z4, i7, i8, i9, z5, z, w45Var2, j, j2, j3, b79Var, i69Var);
            n65VarM6580J.f23340c.m6025a(true, true);
            try {
                n65VarM6580J.f23345h.f12312k.getClass();
            } catch (RemoteException e) {
                C0863x8.m11927B("MediaSessionImpl", "Exception in using media1 API", e);
            }
            n65VarM6580J.m7443v();
        }
    }

    @Override // p000.zb6
    /* JADX INFO: renamed from: j */
    public final void mo1467j(int i, boolean z) {
        n65 n65VarM6580J = m6580J();
        if (n65VarM6580J != null) {
            n65VarM6580J.m7445x();
            if (((kh6) this.f19214b.get()) == null) {
                return;
            }
            de6 de6Var = n65VarM6580J.f23356s;
            n65VarM6580J.f23356s = de6Var.m2356d(i, de6Var.f6017z, z);
            n65VarM6580J.f23340c.m6025a(true, true);
            try {
                h75 h75Var = (h75) n65VarM6580J.f23345h.f12312k.f6673m;
                n65 n65Var = h75Var.f12310i;
                n65Var.m7445x();
                h75Var.m4410Q(n65Var.f23357t);
            } catch (RemoteException e) {
                C0863x8.m11927B("MediaSessionImpl", "Exception in using media1 API", e);
            }
        }
    }

    @Override // p000.zb6
    /* JADX INFO: renamed from: k */
    public final void mo1468k(float f) {
        n65 n65VarM6580J = m6580J();
        if (n65VarM6580J == null) {
            return;
        }
        n65VarM6580J.m7445x();
        n65VarM6580J.f23356s = n65VarM6580J.f23356s.m2367o(f);
        n65VarM6580J.f23340c.m6025a(true, true);
        try {
            n65VarM6580J.f23345h.f12312k.getClass();
        } catch (RemoteException e) {
            C0863x8.m11927B("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    @Override // p000.zb6
    /* JADX INFO: renamed from: l */
    public final void mo1469l(int i, s45 s45Var) {
        n65 n65VarM6580J = m6580J();
        if (n65VarM6580J != null) {
            n65VarM6580J.m7445x();
            if (((kh6) this.f19214b.get()) == null) {
                return;
            }
            de6 de6Var = n65VarM6580J.f23356s;
            t86 t86Var = de6Var.f5992a;
            a68 a68Var = de6Var.f5994c;
            ac6 ac6Var = de6Var.f5995d;
            ac6 ac6Var2 = de6Var.f5996e;
            int i2 = de6Var.f5997f;
            x86 x86Var = de6Var.f5998g;
            int i3 = de6Var.f5999h;
            boolean z = de6Var.f6000i;
            kz8 kz8Var = de6Var.f6001j;
            int i4 = de6Var.f6002k;
            nj9 nj9Var = de6Var.f6003l;
            w45 w45Var = de6Var.f6004m;
            float f = de6Var.f6005n;
            float f2 = de6Var.f6006o;
            int i5 = de6Var.f6007p;
            k90 k90Var = de6Var.f6008q;
            rt1 rt1Var = de6Var.f6009r;
            f52 f52Var = de6Var.f6010s;
            int i6 = de6Var.f6011t;
            boolean z2 = de6Var.f6012u;
            boolean z3 = de6Var.f6013v;
            int i7 = de6Var.f6014w;
            boolean z4 = de6Var.f6015x;
            boolean z5 = de6Var.f6016y;
            int i8 = de6Var.f6017z;
            int i9 = de6Var.f5985A;
            w45 w45Var2 = de6Var.f5986B;
            long j = de6Var.f5987C;
            long j2 = de6Var.f5988D;
            long j3 = de6Var.f5989E;
            b79 b79Var = de6Var.f5990F;
            i69 i69Var = de6Var.f5991G;
            du4.m2560t(kz8Var.m6432l() || a68Var.f275a.f519b < kz8Var.mo4336k());
            n65VarM6580J.f23356s = new de6(t86Var, i, a68Var, ac6Var, ac6Var2, i2, x86Var, i3, z, nj9Var, kz8Var, i4, w45Var, f, f2, k90Var, i5, rt1Var, f52Var, i6, z2, z3, i7, i8, i9, z4, z5, w45Var2, j, j2, j3, b79Var, i69Var);
            n65VarM6580J.f23340c.m6025a(true, true);
            try {
                n65VarM6580J.f23345h.f12312k.m2516q(s45Var);
            } catch (RemoteException e) {
                C0863x8.m11927B("MediaSessionImpl", "Exception in using media1 API", e);
            }
        }
    }

    @Override // p000.zb6
    /* JADX INFO: renamed from: m */
    public final void mo1470m(int i) {
        n65 n65VarM6580J = m6580J();
        if (n65VarM6580J != null) {
            n65VarM6580J.m7445x();
            if (((kh6) this.f19214b.get()) == null) {
                return;
            }
            de6 de6Var = n65VarM6580J.f23356s;
            t86 t86Var = de6Var.f5992a;
            int i2 = de6Var.f5993b;
            a68 a68Var = de6Var.f5994c;
            ac6 ac6Var = de6Var.f5995d;
            ac6 ac6Var2 = de6Var.f5996e;
            int i3 = de6Var.f5997f;
            x86 x86Var = de6Var.f5998g;
            int i4 = de6Var.f5999h;
            boolean z = de6Var.f6000i;
            kz8 kz8Var = de6Var.f6001j;
            int i5 = de6Var.f6002k;
            nj9 nj9Var = de6Var.f6003l;
            w45 w45Var = de6Var.f6004m;
            float f = de6Var.f6005n;
            float f2 = de6Var.f6006o;
            k90 k90Var = de6Var.f6008q;
            rt1 rt1Var = de6Var.f6009r;
            f52 f52Var = de6Var.f6010s;
            int i6 = de6Var.f6011t;
            boolean z2 = de6Var.f6012u;
            boolean z3 = de6Var.f6013v;
            int i7 = de6Var.f6014w;
            boolean z4 = de6Var.f6015x;
            boolean z5 = de6Var.f6016y;
            int i8 = de6Var.f6017z;
            int i9 = de6Var.f5985A;
            w45 w45Var2 = de6Var.f5986B;
            long j = de6Var.f5987C;
            long j2 = de6Var.f5988D;
            long j3 = de6Var.f5989E;
            b79 b79Var = de6Var.f5990F;
            i69 i69Var = de6Var.f5991G;
            du4.m2560t(kz8Var.m6432l() || a68Var.f275a.f519b < kz8Var.mo4336k());
            n65VarM6580J.f23356s = new de6(t86Var, i2, a68Var, ac6Var, ac6Var2, i3, x86Var, i4, z, nj9Var, kz8Var, i5, w45Var, f, f2, k90Var, i, rt1Var, f52Var, i6, z2, z3, i7, i8, i9, z4, z5, w45Var2, j, j2, j3, b79Var, i69Var);
            n65VarM6580J.f23340c.m6025a(true, true);
            try {
                n65VarM6580J.f23345h.f12312k.getClass();
            } catch (RemoteException e) {
                C0863x8.m11927B("MediaSessionImpl", "Exception in using media1 API", e);
            }
        }
    }

    @Override // p000.zb6
    /* JADX INFO: renamed from: n */
    public final void mo1471n(int i) {
        n65 n65VarM6580J = m6580J();
        if (n65VarM6580J != null) {
            n65VarM6580J.m7445x();
            kh6 kh6Var = (kh6) this.f19214b.get();
            if (kh6Var == null) {
                return;
            }
            n65VarM6580J.f23356s = n65VarM6580J.f23356s.m2358f(i, kh6Var.mo1042P());
            n65VarM6580J.f23340c.m6025a(true, true);
            try {
                dt2 dt2Var = n65VarM6580J.f23345h.f12312k;
                kh6Var.mo1042P();
                h75 h75Var = (h75) dt2Var.f6673m;
                n65 n65Var = h75Var.f12310i;
                n65Var.m7445x();
                h75Var.m4410Q(n65Var.f23357t);
            } catch (RemoteException e) {
                C0863x8.m11927B("MediaSessionImpl", "Exception in using media1 API", e);
            }
        }
    }

    @Override // p000.zb6
    /* JADX INFO: renamed from: o */
    public final void mo1472o(boolean z) {
        n65 n65VarM6580J = m6580J();
        if (n65VarM6580J != null) {
            n65VarM6580J.m7445x();
            if (((kh6) this.f19214b.get()) == null) {
                return;
            }
            n65VarM6580J.f23356s = n65VarM6580J.f23356s.m2363k(z);
            n65VarM6580J.f23340c.m6025a(true, true);
            try {
                n65VarM6580J.f23345h.f12312k.m2520u(z);
            } catch (RemoteException e) {
                C0863x8.m11927B("MediaSessionImpl", "Exception in using media1 API", e);
            }
        }
    }

    @Override // p000.zb6
    /* JADX INFO: renamed from: p */
    public final void mo1473p(rt1 rt1Var) {
        n65 n65VarM6580J = m6580J();
        if (n65VarM6580J != null) {
            n65VarM6580J.m7445x();
            if (((kh6) this.f19214b.get()) == null) {
                return;
            }
            de6 de6Var = n65VarM6580J.f23356s;
            t86 t86Var = de6Var.f5992a;
            int i = de6Var.f5993b;
            a68 a68Var = de6Var.f5994c;
            ac6 ac6Var = de6Var.f5995d;
            ac6 ac6Var2 = de6Var.f5996e;
            int i2 = de6Var.f5997f;
            x86 x86Var = de6Var.f5998g;
            int i3 = de6Var.f5999h;
            boolean z = de6Var.f6000i;
            kz8 kz8Var = de6Var.f6001j;
            int i4 = de6Var.f6002k;
            nj9 nj9Var = de6Var.f6003l;
            w45 w45Var = de6Var.f6004m;
            float f = de6Var.f6005n;
            float f2 = de6Var.f6006o;
            int i5 = de6Var.f6007p;
            k90 k90Var = de6Var.f6008q;
            f52 f52Var = de6Var.f6010s;
            int i6 = de6Var.f6011t;
            boolean z2 = de6Var.f6012u;
            boolean z3 = de6Var.f6013v;
            int i7 = de6Var.f6014w;
            boolean z4 = de6Var.f6015x;
            boolean z5 = de6Var.f6016y;
            int i8 = de6Var.f6017z;
            int i9 = de6Var.f5985A;
            w45 w45Var2 = de6Var.f5986B;
            long j = de6Var.f5987C;
            long j2 = de6Var.f5988D;
            long j3 = de6Var.f5989E;
            b79 b79Var = de6Var.f5990F;
            i69 i69Var = de6Var.f5991G;
            du4.m2560t(kz8Var.m6432l() || a68Var.f275a.f519b < kz8Var.mo4336k());
            n65VarM6580J.f23356s = new de6(t86Var, i, a68Var, ac6Var, ac6Var2, i2, x86Var, i3, z, nj9Var, kz8Var, i4, w45Var, f, f2, k90Var, i5, rt1Var, f52Var, i6, z2, z3, i7, i8, i9, z4, z5, w45Var2, j, j2, j3, b79Var, i69Var);
            n65VarM6580J.f23340c.m6025a(true, true);
        }
    }

    @Override // p000.zb6
    /* JADX INFO: renamed from: q */
    public final void mo1474q(t86 t86Var) {
        n65 n65VarM6580J = m6580J();
        if (n65VarM6580J != null) {
            n65VarM6580J.m7445x();
            if (((kh6) this.f19214b.get()) == null) {
                return;
            }
            de6 de6Var = n65VarM6580J.f23356s;
            int i = de6Var.f5993b;
            a68 a68Var = de6Var.f5994c;
            ac6 ac6Var = de6Var.f5995d;
            ac6 ac6Var2 = de6Var.f5996e;
            int i2 = de6Var.f5997f;
            x86 x86Var = de6Var.f5998g;
            int i3 = de6Var.f5999h;
            boolean z = de6Var.f6000i;
            kz8 kz8Var = de6Var.f6001j;
            int i4 = de6Var.f6002k;
            nj9 nj9Var = de6Var.f6003l;
            w45 w45Var = de6Var.f6004m;
            float f = de6Var.f6005n;
            float f2 = de6Var.f6006o;
            int i5 = de6Var.f6007p;
            k90 k90Var = de6Var.f6008q;
            rt1 rt1Var = de6Var.f6009r;
            f52 f52Var = de6Var.f6010s;
            int i6 = de6Var.f6011t;
            boolean z2 = de6Var.f6012u;
            boolean z3 = de6Var.f6013v;
            int i7 = de6Var.f6014w;
            boolean z4 = de6Var.f6015x;
            boolean z5 = de6Var.f6016y;
            int i8 = de6Var.f6017z;
            int i9 = de6Var.f5985A;
            w45 w45Var2 = de6Var.f5986B;
            long j = de6Var.f5987C;
            long j2 = de6Var.f5988D;
            long j3 = de6Var.f5989E;
            b79 b79Var = de6Var.f5990F;
            i69 i69Var = de6Var.f5991G;
            du4.m2560t(kz8Var.m6432l() || a68Var.f275a.f519b < kz8Var.mo4336k());
            n65VarM6580J.f23356s = new de6(t86Var, i, a68Var, ac6Var, ac6Var2, i2, x86Var, i3, z, nj9Var, kz8Var, i4, w45Var, f, f2, k90Var, i5, rt1Var, f52Var, i6, z2, z3, i7, i8, i9, z4, z5, w45Var2, j, j2, j3, b79Var, i69Var);
            n65VarM6580J.f23340c.m6025a(true, true);
            try {
                h75 h75Var = (h75) n65VarM6580J.f23345h.f12312k.f6673m;
                n65 n65Var = h75Var.f12310i;
                n65Var.m7445x();
                h75Var.m4410Q(n65Var.f23357t);
            } catch (RemoteException e) {
                C0863x8.m11927B("MediaSessionImpl", "Exception in using media1 API", e);
            }
        }
    }

    @Override // p000.zb6
    /* JADX INFO: renamed from: r */
    public final void mo1475r(b79 b79Var) {
        n65 n65VarM6580J = m6580J();
        if (n65VarM6580J != null) {
            n65VarM6580J.m7445x();
            if (((kh6) this.f19214b.get()) == null) {
                return;
            }
            n65VarM6580J.f23356s = n65VarM6580J.f23356s.m2354b(b79Var);
            n65VarM6580J.f23340c.m6025a(true, false);
            n65VarM6580J.m7428e(new x35((byte) 6));
        }
    }

    @Override // p000.zb6
    /* JADX INFO: renamed from: t */
    public final void mo1477t(int i, boolean z) {
        n65 n65VarM6580J = m6580J();
        if (n65VarM6580J != null) {
            n65VarM6580J.m7445x();
            if (((kh6) this.f19214b.get()) != null) {
                n65VarM6580J.f23356s = n65VarM6580J.f23356s.m2355c(i, z);
                n65VarM6580J.f23340c.m6025a(true, true);
                try {
                    e75 e75Var = ((h75) n65VarM6580J.f23345h.f12312k.f6673m).f12319r;
                    if (e75Var != null) {
                        if (z) {
                            i = 0;
                        }
                        e75Var.f7272d = i;
                        e75Var.m2833a().setCurrentVolume(i);
                    }
                } catch (RemoteException e) {
                    C0863x8.m11927B("MediaSessionImpl", "Exception in using media1 API", e);
                }
            }
        }
    }

    @Override // p000.zb6
    /* JADX INFO: renamed from: u */
    public final void mo1478u(long j) {
        n65 n65VarM6580J = m6580J();
        if (n65VarM6580J != null) {
            n65VarM6580J.m7445x();
            if (((kh6) this.f19214b.get()) == null) {
                return;
            }
            de6 de6Var = n65VarM6580J.f23356s;
            t86 t86Var = de6Var.f5992a;
            int i = de6Var.f5993b;
            a68 a68Var = de6Var.f5994c;
            ac6 ac6Var = de6Var.f5995d;
            ac6 ac6Var2 = de6Var.f5996e;
            int i2 = de6Var.f5997f;
            x86 x86Var = de6Var.f5998g;
            int i3 = de6Var.f5999h;
            boolean z = de6Var.f6000i;
            kz8 kz8Var = de6Var.f6001j;
            int i4 = de6Var.f6002k;
            nj9 nj9Var = de6Var.f6003l;
            w45 w45Var = de6Var.f6004m;
            float f = de6Var.f6005n;
            float f2 = de6Var.f6006o;
            int i5 = de6Var.f6007p;
            k90 k90Var = de6Var.f6008q;
            rt1 rt1Var = de6Var.f6009r;
            f52 f52Var = de6Var.f6010s;
            int i6 = de6Var.f6011t;
            boolean z2 = de6Var.f6012u;
            boolean z3 = de6Var.f6013v;
            int i7 = de6Var.f6014w;
            boolean z4 = de6Var.f6015x;
            boolean z5 = de6Var.f6016y;
            int i8 = de6Var.f6017z;
            int i9 = de6Var.f5985A;
            w45 w45Var2 = de6Var.f5986B;
            long j2 = de6Var.f5988D;
            long j3 = de6Var.f5989E;
            b79 b79Var = de6Var.f5990F;
            i69 i69Var = de6Var.f5991G;
            du4.m2560t(kz8Var.m6432l() || a68Var.f275a.f519b < kz8Var.mo4336k());
            n65VarM6580J.f23356s = new de6(t86Var, i, a68Var, ac6Var, ac6Var2, i2, x86Var, i3, z, nj9Var, kz8Var, i4, w45Var, f, f2, k90Var, i5, rt1Var, f52Var, i6, z2, z3, i7, i8, i9, z4, z5, w45Var2, j, j2, j3, b79Var, i69Var);
            n65VarM6580J.f23340c.m6025a(true, true);
            try {
                n65VarM6580J.f23345h.f12312k.getClass();
            } catch (RemoteException e) {
                C0863x8.m11927B("MediaSessionImpl", "Exception in using media1 API", e);
            }
        }
    }

    @Override // p000.zb6
    /* JADX INFO: renamed from: v */
    public final void mo1479v(int i, ac6 ac6Var, ac6 ac6Var2) {
        n65 n65VarM6580J = m6580J();
        if (n65VarM6580J != null) {
            n65VarM6580J.m7445x();
            if (((kh6) this.f19214b.get()) == null) {
                return;
            }
            n65VarM6580J.f23356s = n65VarM6580J.f23356s.m2360h(i, ac6Var, ac6Var2);
            n65VarM6580J.f23340c.m6025a(true, true);
            try {
                h75 h75Var = (h75) n65VarM6580J.f23345h.f12312k.f6673m;
                n65 n65Var = h75Var.f12310i;
                n65Var.m7445x();
                h75Var.m4410Q(n65Var.f23357t);
            } catch (RemoteException e) {
                C0863x8.m11927B("MediaSessionImpl", "Exception in using media1 API", e);
            }
        }
    }

    @Override // p000.zb6
    /* JADX INFO: renamed from: w */
    public final void mo1480w(w45 w45Var) {
        n65 n65VarM6580J = m6580J();
        if (n65VarM6580J != null) {
            n65VarM6580J.m7445x();
            if (((kh6) this.f19214b.get()) == null) {
                return;
            }
            de6 de6Var = n65VarM6580J.f23356s;
            t86 t86Var = de6Var.f5992a;
            int i = de6Var.f5993b;
            a68 a68Var = de6Var.f5994c;
            ac6 ac6Var = de6Var.f5995d;
            ac6 ac6Var2 = de6Var.f5996e;
            int i2 = de6Var.f5997f;
            x86 x86Var = de6Var.f5998g;
            int i3 = de6Var.f5999h;
            boolean z = de6Var.f6000i;
            kz8 kz8Var = de6Var.f6001j;
            int i4 = de6Var.f6002k;
            nj9 nj9Var = de6Var.f6003l;
            w45 w45Var2 = de6Var.f6004m;
            float f = de6Var.f6005n;
            float f2 = de6Var.f6006o;
            int i5 = de6Var.f6007p;
            k90 k90Var = de6Var.f6008q;
            rt1 rt1Var = de6Var.f6009r;
            f52 f52Var = de6Var.f6010s;
            int i6 = de6Var.f6011t;
            boolean z2 = de6Var.f6012u;
            boolean z3 = de6Var.f6013v;
            int i7 = de6Var.f6014w;
            boolean z4 = de6Var.f6015x;
            boolean z5 = de6Var.f6016y;
            int i8 = de6Var.f6017z;
            int i9 = de6Var.f5985A;
            long j = de6Var.f5987C;
            long j2 = de6Var.f5988D;
            long j3 = de6Var.f5989E;
            b79 b79Var = de6Var.f5990F;
            i69 i69Var = de6Var.f5991G;
            du4.m2560t(kz8Var.m6432l() || a68Var.f275a.f519b < kz8Var.mo4336k());
            n65VarM6580J.f23356s = new de6(t86Var, i, a68Var, ac6Var, ac6Var2, i2, x86Var, i3, z, nj9Var, kz8Var, i4, w45Var2, f, f2, k90Var, i5, rt1Var, f52Var, i6, z2, z3, i7, i8, i9, z4, z5, w45Var, j, j2, j3, b79Var, i69Var);
            n65VarM6580J.f23340c.m6025a(true, true);
            try {
                n65VarM6580J.f23345h.f12312k.m2522w();
            } catch (RemoteException e) {
                C0863x8.m11927B("MediaSessionImpl", "Exception in using media1 API", e);
            }
        }
    }

    @Override // p000.zb6
    /* JADX INFO: renamed from: x */
    public final void mo1481x(w45 w45Var) {
        n65 n65VarM6580J = m6580J();
        if (n65VarM6580J == null) {
            return;
        }
        n65VarM6580J.m7445x();
        n65VarM6580J.f23356s = n65VarM6580J.f23356s.m2359g(w45Var);
        n65VarM6580J.f23340c.m6025a(true, true);
        try {
            n65VarM6580J.f23345h.f12312k.m2518s(w45Var);
        } catch (RemoteException e) {
            C0863x8.m11927B("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    @Override // p000.zb6
    /* JADX INFO: renamed from: y */
    public final void mo1482y(long j) {
        n65 n65VarM6580J = m6580J();
        if (n65VarM6580J != null) {
            n65VarM6580J.m7445x();
            if (((kh6) this.f19214b.get()) == null) {
                return;
            }
            de6 de6Var = n65VarM6580J.f23356s;
            t86 t86Var = de6Var.f5992a;
            int i = de6Var.f5993b;
            a68 a68Var = de6Var.f5994c;
            ac6 ac6Var = de6Var.f5995d;
            ac6 ac6Var2 = de6Var.f5996e;
            int i2 = de6Var.f5997f;
            x86 x86Var = de6Var.f5998g;
            int i3 = de6Var.f5999h;
            boolean z = de6Var.f6000i;
            kz8 kz8Var = de6Var.f6001j;
            int i4 = de6Var.f6002k;
            nj9 nj9Var = de6Var.f6003l;
            w45 w45Var = de6Var.f6004m;
            float f = de6Var.f6005n;
            float f2 = de6Var.f6006o;
            int i5 = de6Var.f6007p;
            k90 k90Var = de6Var.f6008q;
            rt1 rt1Var = de6Var.f6009r;
            f52 f52Var = de6Var.f6010s;
            int i6 = de6Var.f6011t;
            boolean z2 = de6Var.f6012u;
            boolean z3 = de6Var.f6013v;
            int i7 = de6Var.f6014w;
            boolean z4 = de6Var.f6015x;
            boolean z5 = de6Var.f6016y;
            int i8 = de6Var.f6017z;
            int i9 = de6Var.f5985A;
            w45 w45Var2 = de6Var.f5986B;
            long j2 = de6Var.f5987C;
            long j3 = de6Var.f5989E;
            b79 b79Var = de6Var.f5990F;
            i69 i69Var = de6Var.f5991G;
            du4.m2560t(kz8Var.m6432l() || a68Var.f275a.f519b < kz8Var.mo4336k());
            n65VarM6580J.f23356s = new de6(t86Var, i, a68Var, ac6Var, ac6Var2, i2, x86Var, i3, z, nj9Var, kz8Var, i4, w45Var, f, f2, k90Var, i5, rt1Var, f52Var, i6, z2, z3, i7, i8, i9, z4, z5, w45Var2, j2, j, j3, b79Var, i69Var);
            n65VarM6580J.f23340c.m6025a(true, true);
            try {
                n65VarM6580J.f23345h.f12312k.getClass();
            } catch (RemoteException e) {
                C0863x8.m11927B("MediaSessionImpl", "Exception in using media1 API", e);
            }
        }
    }

    @Override // p000.zb6
    /* JADX INFO: renamed from: z */
    public final void mo1483z(kz8 kz8Var, int i) {
        i69 i69Var;
        n65 n65VarM6580J = m6580J();
        if (n65VarM6580J != null) {
            n65VarM6580J.m7445x();
            kh6 kh6Var = (kh6) this.f19214b.get();
            if (kh6Var == null) {
                return;
            }
            a68 a68VarM6311b1 = kh6Var.m6311b1();
            if (i == 0 && n65VarM6580J.f23356s.f6001j.m6432l()) {
                de6 de6Var = n65VarM6580J.f23356s;
                t86 t86Var = de6Var.f5992a;
                int i2 = de6Var.f5993b;
                a68 a68Var = de6Var.f5994c;
                int i3 = de6Var.f5997f;
                x86 x86Var = de6Var.f5998g;
                int i4 = de6Var.f5999h;
                boolean z = de6Var.f6000i;
                kz8 kz8Var2 = de6Var.f6001j;
                int i5 = de6Var.f6002k;
                nj9 nj9Var = de6Var.f6003l;
                w45 w45Var = de6Var.f6004m;
                float f = de6Var.f6005n;
                float f2 = de6Var.f6006o;
                int i6 = de6Var.f6007p;
                k90 k90Var = de6Var.f6008q;
                rt1 rt1Var = de6Var.f6009r;
                f52 f52Var = de6Var.f6010s;
                int i7 = de6Var.f6011t;
                boolean z2 = de6Var.f6012u;
                boolean z3 = de6Var.f6013v;
                int i8 = de6Var.f6014w;
                boolean z4 = de6Var.f6015x;
                boolean z5 = de6Var.f6016y;
                int i9 = de6Var.f6017z;
                int i10 = de6Var.f5985A;
                w45 w45Var2 = de6Var.f5986B;
                long j = de6Var.f5987C;
                long j2 = de6Var.f5988D;
                long j3 = de6Var.f5989E;
                b79 b79Var = de6Var.f5990F;
                i69 i69Var2 = de6Var.f5991G;
                ac6 ac6Var = de6Var.f5996e;
                ac6 ac6Var2 = a68VarM6311b1.f275a;
                if (kz8Var2.m6432l()) {
                    i69Var = i69Var2;
                } else {
                    i69Var = i69Var2;
                    boolean z6 = a68Var.f275a.f519b < kz8Var2.mo4336k();
                    du4.m2560t(z6);
                    n65VarM6580J.f23356s = new de6(t86Var, i2, a68Var, ac6Var, ac6Var2, i3, x86Var, i4, z, nj9Var, kz8Var2, i5, w45Var, f, f2, k90Var, i6, rt1Var, f52Var, i7, z2, z3, i8, i9, i10, z4, z5, w45Var2, j, j2, j3, b79Var, i69Var);
                }
                du4.m2560t(z6);
                n65VarM6580J.f23356s = new de6(t86Var, i2, a68Var, ac6Var, ac6Var2, i3, x86Var, i4, z, nj9Var, kz8Var2, i5, w45Var, f, f2, k90Var, i6, rt1Var, f52Var, i7, z2, z3, i8, i9, i10, z4, z5, w45Var2, j, j2, j3, b79Var, i69Var);
            }
            n65VarM6580J.f23356s = n65VarM6580J.f23356s.m2365m(kz8Var, a68VarM6311b1, i);
            n65VarM6580J.f23340c.m6025a(false, true);
            try {
                n65VarM6580J.f23345h.f12312k.m2521v(kz8Var);
            } catch (RemoteException e) {
                C0863x8.m11927B("MediaSessionImpl", "Exception in using media1 API", e);
            }
        }
    }
}

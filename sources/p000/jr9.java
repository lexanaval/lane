package p000;

import java.io.IOException;
import java.util.GregorianCalendar;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jr9 extends ku2 {

    /* JADX INFO: renamed from: n */
    public static final hz5 f16714n;

    /* JADX INFO: renamed from: k */
    public final hz5 f16715k;

    /* JADX INFO: renamed from: l */
    public final ku2 f16716l;

    /* JADX INFO: renamed from: m */
    public final LinkedHashMap f16717m;

    static {
        String str = hz5.f13543j;
        f16714n = C0431ll.m6871q("/");
    }

    public jr9(hz5 hz5Var, ku2 ku2Var, LinkedHashMap linkedHashMap) {
        ku2Var.getClass();
        this.f16715k = hz5Var;
        this.f16716l = ku2Var;
        this.f16717m = linkedHashMap;
    }

    /* JADX WARN: Code duplicated, block: B:60:0x010b  */
    @Override // p000.ku2
    /* JADX INFO: renamed from: B */
    public final au2 mo3974B(hz5 hz5Var) throws Throwable {
        Long lValueOf;
        Long lValueOf2;
        Long l;
        Long lValueOf3;
        Throwable th;
        Throwable th2;
        hz5Var.getClass();
        hz5 hz5Var2 = f16714n;
        hz5Var2.getClass();
        ir9 ir9VarM4223B = (ir9) this.f16717m.get(AbstractC0151e.m2712a(hz5Var2, hz5Var, true));
        if (ir9VarM4223B == null) {
            return null;
        }
        long j = ir9VarM4223B.f15086h;
        if (j != -1) {
            n64 n64VarMo3975H = this.f16716l.mo3975H(this.f16715k);
            try {
                ue7 ue7Var = new ue7(n64VarMo3975H.m7421g(j));
                try {
                    ir9VarM4223B = gp4.m4223B(ue7Var, ir9VarM4223B);
                    ir9VarM4223B.getClass();
                    try {
                        ue7Var.close();
                        th2 = null;
                    } catch (Throwable th3) {
                        th2 = th3;
                    }
                } catch (Throwable th4) {
                    try {
                        ue7Var.close();
                    } catch (Throwable th5) {
                        kf2.m6228h(th4, th5);
                    }
                    th2 = th4;
                    ir9VarM4223B = null;
                }
                if (th2 != null) {
                    throw th2;
                }
                try {
                    n64VarMo3975H.close();
                    th = null;
                } catch (Throwable th6) {
                    th = th6;
                }
            } catch (Throwable th7) {
                if (n64VarMo3975H != null) {
                    try {
                        n64VarMo3975H.close();
                    } catch (Throwable th8) {
                        kf2.m6228h(th7, th8);
                    }
                }
                th = th7;
                ir9VarM4223B = null;
            }
            if (th != null) {
                throw th;
            }
        }
        boolean z = ir9VarM4223B.f15080b;
        boolean z2 = !z;
        Long lValueOf4 = z ? null : Long.valueOf(ir9VarM4223B.f15084f);
        Long l2 = ir9VarM4223B.f15091m;
        if (l2 != null) {
            lValueOf = Long.valueOf((l2.longValue() / 10000) - 11644473600000L);
        } else {
            Integer num = ir9VarM4223B.f15094p;
            lValueOf = num != null ? Long.valueOf(((long) num.intValue()) * 1000) : null;
        }
        Long l3 = ir9VarM4223B.f15089k;
        if (l3 != null) {
            lValueOf2 = Long.valueOf((l3.longValue() / 10000) - 11644473600000L);
        } else {
            Integer num2 = ir9VarM4223B.f15092n;
            if (num2 != null) {
                lValueOf2 = Long.valueOf(((long) num2.intValue()) * 1000);
            } else {
                int i = ir9VarM4223B.f15088j;
                if (i != -1) {
                    int i2 = ir9VarM4223B.f15087i;
                    if (i != -1) {
                        int i3 = (i >> 11) & 31;
                        int i4 = (i >> 5) & 63;
                        int i5 = (i & 31) << 1;
                        GregorianCalendar gregorianCalendar = new GregorianCalendar();
                        gregorianCalendar.set(14, 0);
                        gregorianCalendar.set(((i2 >> 9) & 127) + 1980, ((i2 >> 5) & 15) - 1, i2 & 31, i3, i4, i5);
                        lValueOf2 = Long.valueOf(gregorianCalendar.getTime().getTime());
                    } else {
                        lValueOf2 = null;
                    }
                } else {
                    lValueOf2 = null;
                }
            }
        }
        Long l4 = ir9VarM4223B.f15090l;
        if (l4 == null) {
            Integer num3 = ir9VarM4223B.f15093o;
            if (num3 != null) {
                lValueOf3 = Long.valueOf(((long) num3.intValue()) * 1000);
            } else {
                l = null;
            }
            return new au2(z2, z, null, lValueOf4, lValueOf, lValueOf2, l);
        }
        lValueOf3 = Long.valueOf((l4.longValue() / 10000) - 11644473600000L);
        l = lValueOf3;
        return new au2(z2, z, null, lValueOf4, lValueOf, lValueOf2, l);
    }

    @Override // p000.ku2
    /* JADX INFO: renamed from: H */
    public final n64 mo3975H(hz5 hz5Var) {
        throw new UnsupportedOperationException("not implemented yet!");
    }

    @Override // p000.ku2
    /* JADX INFO: renamed from: J */
    public final fb8 mo3976J(hz5 hz5Var, boolean z) throws IOException {
        hz5Var.getClass();
        throw new IOException("zip file systems are read-only");
    }

    @Override // p000.ku2
    /* JADX INFO: renamed from: K */
    public final ze8 mo3977K(hz5 hz5Var) throws Throwable {
        Throwable th;
        ue7 ue7Var;
        hz5Var.getClass();
        hz5 hz5Var2 = f16714n;
        hz5Var2.getClass();
        ir9 ir9Var = (ir9) this.f16717m.get(AbstractC0151e.m2712a(hz5Var2, hz5Var, true));
        if (ir9Var == null) {
            bf2.m1143n(hz5Var, "no such file: ");
            return null;
        }
        long j = ir9Var.f15084f;
        n64 n64VarMo3975H = this.f16716l.mo3975H(this.f16715k);
        try {
            ue7Var = new ue7(n64VarMo3975H.m7421g(ir9Var.f15086h));
            try {
                n64VarMo3975H.close();
                th = null;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            if (n64VarMo3975H != null) {
                try {
                    n64VarMo3975H.close();
                } catch (Throwable th4) {
                    kf2.m6228h(th3, th4);
                }
            }
            th = th3;
            ue7Var = null;
        }
        if (th != null) {
            throw th;
        }
        ue7Var.getClass();
        gp4.m4223B(ue7Var, null);
        if (ir9Var.f15085g == 0) {
            return new fw2(ue7Var, j, true);
        }
        return new fw2(new dy3(new ue7(new fw2(ue7Var, ir9Var.f15083e, true)), new Inflater(true)), j, false);
    }

    /* JADX INFO: renamed from: O */
    public final List m5838O(hz5 hz5Var, boolean z) throws IOException {
        hz5 hz5Var2 = f16714n;
        hz5Var2.getClass();
        hz5Var.getClass();
        ir9 ir9Var = (ir9) this.f16717m.get(AbstractC0151e.m2712a(hz5Var2, hz5Var, true));
        if (ir9Var != null) {
            return xb1.m12040T0(ir9Var.f15095q);
        }
        if (!z) {
            return null;
        }
        px7.m8570g(hz5Var, "not a directory: ");
        return null;
    }

    @Override // p000.ku2
    /* JADX INFO: renamed from: f */
    public final void mo3978f(hz5 hz5Var, hz5 hz5Var2) throws IOException {
        hz5Var.getClass();
        hz5Var2.getClass();
        throw new IOException("zip file systems are read-only");
    }

    @Override // p000.ku2
    /* JADX INFO: renamed from: j */
    public final void mo3979j(hz5 hz5Var, boolean z) throws IOException {
        hz5Var.getClass();
        throw new IOException("zip file systems are read-only");
    }

    @Override // p000.ku2
    /* JADX INFO: renamed from: p */
    public final void mo3980p(hz5 hz5Var, boolean z) throws IOException {
        hz5Var.getClass();
        throw new IOException("zip file systems are read-only");
    }

    @Override // p000.ku2
    /* JADX INFO: renamed from: w */
    public final List mo3981w(hz5 hz5Var) throws IOException {
        hz5Var.getClass();
        List listM5838O = m5838O(hz5Var, true);
        listM5838O.getClass();
        return listM5838O;
    }

    @Override // p000.ku2
    /* JADX INFO: renamed from: y */
    public final List mo5839y(hz5 hz5Var) {
        hz5Var.getClass();
        return m5838O(hz5Var, false);
    }
}

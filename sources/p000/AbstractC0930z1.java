package p000;

import java.util.Arrays;

/* JADX INFO: renamed from: z1 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0930z1 {

    /* JADX INFO: renamed from: i */
    public AbstractC0003a2[] f42593i;

    /* JADX INFO: renamed from: j */
    public int f42594j;

    /* JADX INFO: renamed from: k */
    public int f42595k;

    /* JADX INFO: renamed from: l */
    public dn8 f42596l;

    /* JADX INFO: renamed from: c */
    public final AbstractC0003a2 m12784c() {
        AbstractC0003a2 abstractC0003a2Mo7177d;
        dn8 dn8Var;
        synchronized (this) {
            AbstractC0003a2[] abstractC0003a2ArrMo7178e = this.f42593i;
            if (abstractC0003a2ArrMo7178e == null) {
                abstractC0003a2ArrMo7178e = mo7178e();
                this.f42593i = abstractC0003a2ArrMo7178e;
            } else if (this.f42594j >= abstractC0003a2ArrMo7178e.length) {
                Object[] objArrCopyOf = Arrays.copyOf(abstractC0003a2ArrMo7178e, abstractC0003a2ArrMo7178e.length << 1);
                this.f42593i = (AbstractC0003a2[]) objArrCopyOf;
                abstractC0003a2ArrMo7178e = (AbstractC0003a2[]) objArrCopyOf;
            }
            int i = this.f42595k;
            do {
                abstractC0003a2Mo7177d = abstractC0003a2ArrMo7178e[i];
                if (abstractC0003a2Mo7177d == null) {
                    abstractC0003a2Mo7177d = mo7177d();
                    abstractC0003a2ArrMo7178e[i] = abstractC0003a2Mo7177d;
                }
                i++;
                if (i >= abstractC0003a2ArrMo7178e.length) {
                    i = 0;
                }
            } while (!abstractC0003a2Mo7177d.mo41a(this));
            this.f42595k = i;
            this.f42594j++;
            dn8Var = this.f42596l;
        }
        if (dn8Var != null) {
            dn8Var.m2433x(1);
        }
        return abstractC0003a2Mo7177d;
    }

    /* JADX INFO: renamed from: d */
    public AbstractC0003a2 mo7177d() {
        f88 f88Var = new f88();
        f88Var.f8987a = -1L;
        return f88Var;
    }

    /* JADX INFO: renamed from: e */
    public AbstractC0003a2[] mo7178e() {
        return new f88[2];
    }

    /* JADX INFO: renamed from: f */
    public final void m12785f(AbstractC0003a2 abstractC0003a2) {
        dn8 dn8Var;
        int i;
        nn1[] nn1VarArrMo42b;
        synchronized (this) {
            int i2 = this.f42594j - 1;
            this.f42594j = i2;
            dn8Var = this.f42596l;
            if (i2 == 0) {
                this.f42595k = 0;
            }
            abstractC0003a2.getClass();
            nn1VarArrMo42b = abstractC0003a2.mo42b(this);
        }
        for (nn1 nn1Var : nn1VarArrMo42b) {
            if (nn1Var != null) {
                nn1Var.mo913k(dc9.f5870a);
            }
        }
        if (dn8Var != null) {
            dn8Var.m2433x(-1);
        }
    }

    /* JADX INFO: renamed from: g */
    public final dn8 m12786g() {
        dn8 dn8Var;
        synchronized (this) {
            dn8Var = this.f42596l;
            if (dn8Var == null) {
                int i = this.f42594j;
                dn8Var = new dn8(1, Integer.MAX_VALUE, v01.f36343j);
                dn8Var.mo1154i(Integer.valueOf(i));
                this.f42596l = dn8Var;
            }
        }
        return dn8Var;
    }
}

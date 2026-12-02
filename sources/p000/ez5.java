package p000;

import android.database.SQLException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ez5 implements h79, ge7 {

    /* JADX INFO: renamed from: a */
    public final m83 f8623a;

    /* JADX INFO: renamed from: b */
    public final ku7 f8624b;

    /* JADX INFO: renamed from: c */
    public final AtomicInteger f8625c;

    /* JADX INFO: renamed from: d */
    public g79 f8626d;

    public ez5(m83 m83Var, ku7 ku7Var) {
        ku7Var.getClass();
        this.f8623a = m83Var;
        this.f8624b = ku7Var;
        this.f8625c = new AtomicInteger(0);
    }

    @Override // p000.h79
    /* JADX INFO: renamed from: a */
    public final Object mo3214a(g79 g79Var, m83 m83Var, zo8 zo8Var) {
        return this.f8623a.mo5o(new C0649rg(this, g79Var, m83Var, null, (byte) 10), zo8Var);
    }

    @Override // p000.h79
    /* JADX INFO: renamed from: b */
    public final Boolean mo3215b(nn1 nn1Var) {
        return Boolean.valueOf(this.f8626d != null || this.f8624b.mo2193M());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p000.cu6
    /* JADX INFO: renamed from: c */
    public final Object mo716c(String str, y73 y73Var, pn1 pn1Var) {
        cz5 cz5Var;
        if (pn1Var instanceof cz5) {
            cz5Var = (cz5) pn1Var;
            int i = cz5Var.f5299p;
            if ((i & Integer.MIN_VALUE) != 0) {
                cz5Var.f5299p = i - Integer.MIN_VALUE;
            } else {
                cz5Var = new cz5(this, pn1Var);
            }
        } else {
            cz5Var = new cz5(this, pn1Var);
        }
        Object objMo3215b = cz5Var.f5297n;
        int i2 = cz5Var.f5299p;
        Object obj = ap1.f1423i;
        if (i2 == 0) {
            yy4.m12769w(objMo3215b);
            cz5Var.f5295l = str;
            cz5Var.f5296m = y73Var;
            cz5Var.f5299p = 1;
            objMo3215b = mo3215b(cz5Var);
            if (objMo3215b != obj) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                yy4.m12769w(objMo3215b);
                return objMo3215b;
            }
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        y73Var = cz5Var.f5296m;
        str = cz5Var.f5295l;
        yy4.m12769w(objMo3215b);
        if (((Boolean) objMo3215b).booleanValue()) {
            dz5 dz5Var = new dz5(this, str, y73Var, null);
            cz5Var.f5295l = null;
            cz5Var.f5296m = null;
            cz5Var.f5299p = 2;
            Object objMo5o = this.f8623a.mo5o(dz5Var, cz5Var);
            return objMo5o == obj ? obj : objMo5o;
        }
        qu7 qu7VarMo2194W = this.f8624b.mo2194W(str);
        try {
            Object objMo37c = y73Var.mo37c(qu7VarMo2194W);
            kf2.m6232l(qu7VarMo2194W, null);
            return objMo37c;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                kf2.m6232l(qu7VarMo2194W, th);
                throw th2;
            }
        }
    }

    @Override // p000.ge7
    /* JADX INFO: renamed from: d */
    public final ku7 mo717d() {
        return this.f8624b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public final Object m3216e(g79 g79Var, m83 m83Var, pn1 pn1Var) {
        bz5 bz5Var;
        if (pn1Var instanceof bz5) {
            bz5Var = (bz5) pn1Var;
            int i = bz5Var.f3471o;
            if ((i & Integer.MIN_VALUE) != 0) {
                bz5Var.f3471o = i - Integer.MIN_VALUE;
            } else {
                bz5Var = new bz5(this, pn1Var);
            }
        } else {
            bz5Var = new bz5(this, pn1Var);
        }
        Object objMo5o = bz5Var.f3469m;
        int i2 = bz5Var.f3471o;
        AtomicInteger atomicInteger = this.f8625c;
        boolean z = true;
        ku7 ku7Var = this.f8624b;
        try {
            if (i2 == 0) {
                yy4.m12769w(objMo5o);
                int iOrdinal = g79Var.ordinal();
                if (iOrdinal == 0) {
                    cr4.m2073i(ku7Var, "BEGIN DEFERRED TRANSACTION");
                } else if (iOrdinal == 1) {
                    cr4.m2073i(ku7Var, "BEGIN IMMEDIATE TRANSACTION");
                } else {
                    if (iOrdinal != 2) {
                        fr2.m3615n();
                        return null;
                    }
                    cr4.m2073i(ku7Var, "BEGIN EXCLUSIVE TRANSACTION");
                }
                if (atomicInteger.incrementAndGet() > 0) {
                    this.f8626d = g79Var;
                }
                Object az5Var = new az5(this, (byte) 0);
                bz5Var.f3468l = true;
                bz5Var.f3471o = 1;
                objMo5o = m83Var.mo5o(az5Var, bz5Var);
                Object obj = ap1.f1423i;
                if (objMo5o == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                z = bz5Var.f3468l;
                yy4.m12769w(objMo5o);
            }
            if (atomicInteger.decrementAndGet() == 0) {
                this.f8626d = null;
            }
            if (z) {
                cr4.m2073i(ku7Var, "END TRANSACTION");
                return objMo5o;
            }
            cr4.m2073i(ku7Var, "ROLLBACK TRANSACTION");
            return objMo5o;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                try {
                    if (atomicInteger.decrementAndGet() == 0) {
                        this.f8626d = null;
                    }
                    cr4.m2073i(ku7Var, "ROLLBACK TRANSACTION");
                } catch (SQLException e) {
                    kf2.m6228h(th, e);
                }
                throw th2;
            }
        }
    }
}

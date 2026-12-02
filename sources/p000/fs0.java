package p000;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fs0 {

    /* JADX INFO: renamed from: a */
    public long f9903a;

    /* JADX INFO: renamed from: b */
    public boolean f9904b;

    /* JADX INFO: renamed from: c */
    public Object f9905c;

    /* JADX INFO: renamed from: d */
    public Object f9906d;

    /* JADX INFO: renamed from: e */
    public final Object f9907e;

    public fs0(zo1 zo1Var, m41 m41Var) {
        this.f9905c = m41Var;
        this.f9906d = iz1.m5358e(zo1Var.mo672f().mo88J(new co8((p34) zo1Var.mo672f().mo89O(ko3.f18367w))));
        this.f9907e = new LinkedHashMap();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final Object m3640a(C0095ci c0095ci, C0575ph c0575ph, pn1 pn1Var) {
        ds0 ds0Var;
        cs0 cs0VarM3642c;
        if (pn1Var instanceof ds0) {
            ds0Var = (ds0) pn1Var;
            int i = ds0Var.f6609o;
            if ((i & Integer.MIN_VALUE) != 0) {
                ds0Var.f6609o = i - Integer.MIN_VALUE;
            } else {
                ds0Var = new ds0(this, pn1Var);
            }
        } else {
            ds0Var = new ds0(this, pn1Var);
        }
        Object objM866C = ds0Var.f6607m;
        int i2 = ds0Var.f6609o;
        try {
            if (i2 == 0) {
                yy4.m12769w(objM866C);
                cs0VarM3642c = m3642c(c0095ci, c0575ph);
                cs0VarM3642c.f5021c++;
                m3645f();
                z22 z22Var = cs0VarM3642c.f5019a;
                if (z22Var == null) {
                    z14.m12800N("preparation");
                    throw null;
                }
                ds0Var.f6606l = cs0VarM3642c;
                ds0Var.f6609o = 1;
                objM866C = z22Var.m866C(ds0Var);
                ap1 ap1Var = ap1.f1423i;
                if (objM866C == ap1Var) {
                    return ap1Var;
                }
            } else {
                if (i2 != 1) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                cs0VarM3642c = ds0Var.f6606l;
                yy4.m12769w(objM866C);
            }
            qo1 qo1Var = ds0Var.f27540j;
            qo1Var.getClass();
            b04.m782t(qo1Var);
            if (this.f9904b) {
                throw new IllegalStateException("Badge model cache is closed");
            }
            return new gs0(objM866C, new C0058bh(this, cs0VarM3642c, (byte) 20));
        } catch (Throwable th) {
            m3644e(c0095ci);
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m3641b(cs0 cs0Var) {
        if (cs0Var.f5023e) {
            return;
        }
        cs0Var.f5023e = true;
        z22 z22Var = cs0Var.f5019a;
        if (z22Var == null) {
            z14.m12800N("preparation");
            throw null;
        }
        z22Var.mo895i(null);
        Object obj = cs0Var.f5020b;
        if (obj != null) {
            ((m41) this.f9905c).mo37c(obj);
        }
        cs0Var.f5020b = null;
    }

    /* JADX INFO: renamed from: c */
    public final cs0 m3642c(C0095ci c0095ci, y73 y73Var) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f9907e;
        if (this.f9904b) {
            fr2.m3619r("Badge model cache is closed");
            return null;
        }
        cs0 cs0Var = (cs0) linkedHashMap.get(c0095ci);
        long j = this.f9903a;
        if (cs0Var != null) {
            long j2 = j + 1;
            this.f9903a = j2;
            cs0Var.f5022d = j2;
            return cs0Var;
        }
        cs0 cs0Var2 = new cs0();
        long j3 = j + 1;
        this.f9903a = j3;
        cs0Var2.f5022d = j3;
        cs0Var2.f5019a = e65.m2788l((q41) this.f9906d, null, cp1.f4895j, new C0314ie(y73Var, this, c0095ci, cs0Var2, (nn1) null, (byte) 7), 1);
        linkedHashMap.put(c0095ci, cs0Var2);
        z22 z22Var = cs0Var2.f5019a;
        if (z22Var != null) {
            z22Var.start();
            return cs0Var2;
        }
        z14.m12800N("preparation");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public final Object m3643d(C0095ci c0095ci, C0575ph c0575ph, nn1 nn1Var) {
        es0 es0Var;
        if (nn1Var instanceof es0) {
            es0Var = (es0) nn1Var;
            int i = es0Var.f8326n;
            if ((i & Integer.MIN_VALUE) != 0) {
                es0Var.f8326n = i - Integer.MIN_VALUE;
            } else {
                es0Var = new es0(this, nn1Var);
            }
        } else {
            es0Var = new es0(this, nn1Var);
        }
        Object obj = es0Var.f8324l;
        int i2 = es0Var.f8326n;
        try {
            if (i2 == 0) {
                yy4.m12769w(obj);
                cs0 cs0VarM3642c = m3642c(c0095ci, c0575ph);
                m3645f();
                z22 z22Var = cs0VarM3642c.f5019a;
                if (z22Var == null) {
                    z14.m12800N("preparation");
                    throw null;
                }
                es0Var.f8326n = 1;
                Object objM866C = z22Var.m866C(es0Var);
                ap1 ap1Var = ap1.f1423i;
                if (objM866C == ap1Var) {
                    return ap1Var;
                }
            } else {
                if (i2 != 1) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
            }
            if (!this.f9904b) {
                m3645f();
            }
            return dc9.f5870a;
        } catch (Throwable th) {
            if (!this.f9904b) {
                m3645f();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m3644e(cs0 cs0Var) {
        int i = cs0Var.f5021c;
        if (i <= 0) {
            fr2.m3619r("Check failed.");
            return;
        }
        int i2 = i - 1;
        cs0Var.f5021c = i2;
        long j = this.f9903a + 1;
        this.f9903a = j;
        cs0Var.f5022d = j;
        if (!this.f9904b) {
            m3645f();
        } else if (i2 == 0) {
            m3641b(cs0Var);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m3645f() {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f9907e;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (((cs0) entry.getValue()).f5021c == 0) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry entry2 : xb1.m12053d0(xb1.m12032L0(linkedHashMap2.entrySet(), new c03((byte) 19)), 2)) {
            Object key = entry2.getKey();
            cs0 cs0Var = (cs0) entry2.getValue();
            linkedHashMap.remove(key);
            m3641b(cs0Var);
        }
    }

    public fs0() {
        this.f9903a = 0L;
        this.f9904b = false;
        this.f9907e = new a71();
    }
}

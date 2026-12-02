package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class w71 implements y83 {

    /* JADX INFO: renamed from: i */
    public final qo1 f38320i;

    /* JADX INFO: renamed from: j */
    public final int f38321j;

    /* JADX INFO: renamed from: k */
    public final v01 f38322k;

    public w71(qo1 qo1Var, int i, v01 v01Var) {
        this.f38320i = qo1Var;
        this.f38321j = i;
        this.f38322k = v01Var;
    }

    @Override // p000.ex2
    /* JADX INFO: renamed from: a */
    public Object mo418a(fx2 fx2Var, nn1 nn1Var) {
        Object objM5370t = iz1.m5370t(new C0594q(fx2Var, this, null, (byte) 22), nn1Var);
        return objM5370t == ap1.f1423i ? objM5370t : dc9.f5870a;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0018  */
    @Override // p000.y83
    /* JADX INFO: renamed from: b */
    public final ex2 mo2841b(qo1 qo1Var, int i, v01 v01Var) {
        qo1 qo1Var2 = this.f38320i;
        qo1 qo1VarMo88J = qo1Var.mo88J(qo1Var2);
        v01 v01Var2 = v01.f36342i;
        v01 v01Var3 = this.f38322k;
        int i2 = this.f38321j;
        if (v01Var == v01Var2) {
            if (i2 != -3) {
                if (i == -3) {
                    i = i2;
                } else if (i2 != -2) {
                    if (i == -2) {
                        i = i2;
                    } else {
                        i += i2;
                        if (i < 0) {
                            i = Integer.MAX_VALUE;
                        }
                    }
                }
            }
            v01Var = v01Var3;
        }
        return (z14.m12812k(qo1VarMo88J, qo1Var2) && i == i2 && v01Var == v01Var3) ? this : mo922e(qo1VarMo88J, i, v01Var);
    }

    /* JADX INFO: renamed from: c */
    public String mo10964c() {
        return null;
    }

    /* JADX INFO: renamed from: d */
    public abstract Object mo921d(y47 y47Var, nn1 nn1Var);

    /* JADX INFO: renamed from: e */
    public abstract w71 mo922e(qo1 qo1Var, int i, v01 v01Var);

    /* JADX INFO: renamed from: f */
    public ex2 mo10965f() {
        return null;
    }

    /* JADX INFO: renamed from: g */
    public u71 mo10966g(zo1 zo1Var) {
        int i = this.f38321j;
        if (i == -3) {
            i = -2;
        }
        m83 c0520o = new C0520o(this, null, (byte) 23);
        y47 y47Var = new y47(C0860x5.m11840I(zo1Var, this.f38320i), fy5.m3814c(i, 4, this.f38322k));
        y47Var.m2186s0(cp1.f4896k, y47Var, c0520o);
        return y47Var;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        String strMo10964c = mo10964c();
        if (strMo10964c != null) {
            arrayList.add(strMo10964c);
        }
        tn2 tn2Var = tn2.f34412i;
        qo1 qo1Var = this.f38320i;
        if (qo1Var != tn2Var) {
            arrayList.add("context=" + qo1Var);
        }
        int i = this.f38321j;
        if (i != -3) {
            arrayList.add("capacity=" + i);
        }
        v01 v01Var = v01.f36342i;
        v01 v01Var2 = this.f38322k;
        if (v01Var2 != v01Var) {
            arrayList.add("onBufferOverflow=" + v01Var2);
        }
        StringBuilder sb = new StringBuilder(getClass().getSimpleName());
        sb.append('[');
        return tc5.m10172o(sb, xb1.m12066q0(arrayList, ", ", null, null, null, 62), ']');
    }
}

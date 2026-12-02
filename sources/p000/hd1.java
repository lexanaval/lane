package p000;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hd1 implements qo1, Serializable {

    /* JADX INFO: renamed from: i */
    public final qo1 f12563i;

    /* JADX INFO: renamed from: j */
    public final oo1 f12564j;

    public hd1(oo1 oo1Var, qo1 qo1Var) {
        qo1Var.getClass();
        this.f12563i = qo1Var;
        this.f12564j = oo1Var;
    }

    @Override // p000.qo1
    /* JADX INFO: renamed from: A */
    public final qo1 mo87A(po1 po1Var) {
        po1Var.getClass();
        oo1 oo1Var = this.f12564j;
        oo1 oo1VarMo89O = oo1Var.mo89O(po1Var);
        qo1 qo1Var = this.f12563i;
        if (oo1VarMo89O != null) {
            return qo1Var;
        }
        qo1 qo1VarMo87A = qo1Var.mo87A(po1Var);
        if (qo1VarMo87A == qo1Var) {
            return this;
        }
        return qo1VarMo87A == tn2.f34412i ? oo1Var : new hd1(oo1Var, qo1VarMo87A);
    }

    @Override // p000.qo1
    /* JADX INFO: renamed from: J */
    public final qo1 mo88J(qo1 qo1Var) {
        qo1Var.getClass();
        return qo1Var == tn2.f34412i ? this : (qo1) qo1Var.mo90y(new qh1((byte) 10), this);
    }

    @Override // p000.qo1
    /* JADX INFO: renamed from: O */
    public final oo1 mo89O(po1 po1Var) {
        po1Var.getClass();
        while (true) {
            oo1 oo1VarMo89O = this.f12564j.mo89O(po1Var);
            if (oo1VarMo89O != null) {
                return oo1VarMo89O;
            }
            qo1 qo1Var = this.f12563i;
            if (!(qo1Var instanceof hd1)) {
                return qo1Var.mo89O(po1Var);
            }
            this = (hd1) qo1Var;
        }
    }

    public final boolean equals(Object obj) {
        boolean zM12812k;
        if (this == obj) {
            return true;
        }
        if (obj instanceof hd1) {
            hd1 hd1Var = (hd1) obj;
            int i = 2;
            hd1 hd1Var2 = hd1Var;
            int i2 = 2;
            while (true) {
                qo1 qo1Var = hd1Var2.f12563i;
                hd1Var2 = qo1Var instanceof hd1 ? (hd1) qo1Var : null;
                if (hd1Var2 == null) {
                    break;
                }
                i2++;
            }
            hd1 hd1Var3 = this;
            while (true) {
                qo1 qo1Var2 = hd1Var3.f12563i;
                hd1Var3 = qo1Var2 instanceof hd1 ? (hd1) qo1Var2 : null;
                if (hd1Var3 == null) {
                    break;
                }
                i++;
            }
            if (i2 == i) {
                while (true) {
                    oo1 oo1Var = this.f12564j;
                    if (!z14.m12812k(hd1Var.mo89O(oo1Var.getKey()), oo1Var)) {
                        zM12812k = false;
                        break;
                    }
                    qo1 qo1Var3 = this.f12563i;
                    if (!(qo1Var3 instanceof hd1)) {
                        qo1Var3.getClass();
                        oo1 oo1Var2 = (oo1) qo1Var3;
                        zM12812k = z14.m12812k(hd1Var.mo89O(oo1Var2.getKey()), oo1Var2);
                        break;
                    }
                    this = (hd1) qo1Var3;
                }
                if (zM12812k) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f12564j.hashCode() + this.f12563i.hashCode();
    }

    public final String toString() {
        return tc5.m10172o(new StringBuilder("["), (String) mo90y(new hm0((byte) 6), ""), ']');
    }

    @Override // p000.qo1
    /* JADX INFO: renamed from: y */
    public final Object mo90y(m83 m83Var, Object obj) {
        return m83Var.mo5o(this.f12563i.mo90y(m83Var, obj), this.f12564j);
    }
}

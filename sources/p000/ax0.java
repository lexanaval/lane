package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ax0 {

    /* JADX INFO: renamed from: a */
    public final rd7 f1793a;

    /* JADX INFO: renamed from: b */
    public final p91 f1794b;

    /* JADX INFO: renamed from: c */
    public final cl8 f1795c;

    /* JADX INFO: renamed from: d */
    public final m83 f1796d;

    /* JADX INFO: renamed from: e */
    public final z74 f1797e;

    /* JADX INFO: renamed from: f */
    public final ArrayList f1798f;

    public ax0(rd7 rd7Var, p91 p91Var, cl8 cl8Var, m83 m83Var, z74 z74Var) {
        rd7Var.getClass();
        this.f1793a = rd7Var;
        this.f1794b = p91Var;
        this.f1795c = cl8Var;
        this.f1796d = m83Var;
        this.f1797e = z74Var;
        this.f1798f = new ArrayList(wn2.f38991i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        obj.getClass();
        ax0 ax0Var = (ax0) obj;
        return this.f1794b.equals(ax0Var.f1794b) && z14.m12812k(this.f1795c, ax0Var.f1795c) && this.f1793a.equals(ax0Var.f1793a);
    }

    public final int hashCode() {
        cl8 cl8Var = this.f1795c;
        int iHashCode = cl8Var != null ? cl8Var.f4631a.hashCode() : 0;
        return this.f1793a.hashCode() + ((this.f1794b.hashCode() + (iHashCode * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        sb.append(this.f1797e);
        sb.append(": '");
        sb.append(q64.m8660a(this.f1794b));
        sb.append('\'');
        cl8 cl8Var = this.f1795c;
        if (cl8Var != null) {
            sb.append(",qualifier:");
            sb.append(cl8Var);
        }
        cl8 cl8Var2 = s58.f31633p;
        rd7 rd7Var = this.f1793a;
        if (!rd7Var.equals(cl8Var2)) {
            sb.append(",scope:");
            sb.append(rd7Var);
        }
        ArrayList arrayList = this.f1798f;
        if (!arrayList.isEmpty()) {
            sb.append(",binds:");
            xb1.m12065p0(arrayList, sb, ",", new op0((byte) 18), 60);
        }
        sb.append(']');
        return sb.toString();
    }
}

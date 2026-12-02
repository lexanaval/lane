package p000;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hh6 {

    /* JADX INFO: renamed from: a */
    public gh6 f12812a;

    /* JADX INFO: renamed from: b */
    public fh6 f12813b;

    public hh6(sa6 sa6Var) {
        sa6Var.getClass();
        j39 j39VarM9709c = sa6Var.m9709c();
        this.f12812a = j39VarM9709c != null ? new gh6(j39VarM9709c.f15651a, j39VarM9709c.f15652b) : null;
    }

    /* JADX INFO: renamed from: a */
    public final int m4528a(sa6 sa6Var) {
        sa6Var.getClass();
        List list = sa6Var.f32007a;
        int i = sa6Var.f32008b;
        j39 j39VarM9709c = sa6Var.m9709c();
        gh6 gh6Var = j39VarM9709c != null ? new gh6(j39VarM9709c.f15651a, j39VarM9709c.f15652b) : null;
        gh6 gh6Var2 = this.f12812a;
        if (!z14.m12812k(gh6Var, gh6Var2)) {
            this.f12812a = gh6Var;
            fh6 fh6Var = this.f12813b;
            this.f12813b = null;
            if (gh6Var2 != null && gh6Var != null) {
                if (fh6Var != null) {
                    int i2 = fh6Var.f9449c;
                    gh6 gh6Var3 = fh6Var.f9448b;
                    if (z14.m12812k(gh6Var3, gh6Var)) {
                        return i2;
                    }
                    if (gh6Var3 == null && fh6Var.f9447a.equals(gh6Var2) && i == 0 && sa6Var.f32015i == null) {
                        return i2;
                    }
                }
                Iterator it = list.iterator();
                int i3 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i3 = -1;
                        break;
                    }
                    j39 j39Var = (j39) it.next();
                    if (new gh6(j39Var.f15651a, j39Var.f15652b).equals(gh6Var2)) {
                        break;
                    }
                    i3++;
                }
                if (i3 >= 0) {
                    if (sa6Var.m9710d() && i3 == list.size() - 1 && i == 0) {
                        return 1;
                    }
                    return z14.m12820t(i, i3);
                }
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public final void m4529b(sa6 sa6Var, int i) {
        sa6Var.getClass();
        j39 j39VarM9709c = sa6Var.m9709c();
        if (j39VarM9709c != null) {
            gh6 gh6Var = new gh6(j39VarM9709c.f15651a, j39VarM9709c.f15652b);
            j39 j39Var = (j39) xb1.m12061l0(i, sa6Var.f32007a);
            if (j39Var != null) {
                gh6 gh6Var2 = new gh6(j39Var.f15651a, j39Var.f15652b);
                if (gh6Var2.equals(gh6Var)) {
                    return;
                }
                this.f12813b = new fh6(gh6Var, gh6Var2, z14.m12820t(i, sa6Var.f32008b));
            }
        }
    }
}

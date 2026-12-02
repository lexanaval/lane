package p000;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class ti5 extends qi5 implements Iterable, s64 {

    /* JADX INFO: renamed from: o */
    public static final /* synthetic */ int f33995o = 0;

    /* JADX INFO: renamed from: n */
    public final C0617qm f33996n;

    public ti5(wi5 wi5Var) {
        super(wi5Var);
        this.f33996n = new C0617qm(this);
    }

    @Override // p000.qi5
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ti5) || !super.equals(obj)) {
            return false;
        }
        C0617qm c0617qm = this.f33996n;
        int iM5694e = ((jf8) c0617qm.f28971c).m5694e();
        C0617qm c0617qm2 = ((ti5) obj).f33996n;
        if (iM5694e != ((jf8) c0617qm2.f28971c).m5694e() || c0617qm.f28969a != c0617qm2.f28969a) {
            return false;
        }
        for (qi5 qi5Var : (ll1) d48.m2222C0(new C0002a1((jf8) c0617qm.f28971c, (byte) 4))) {
            if (!qi5Var.equals(j15.m5455k((jf8) c0617qm2.f28971c, qi5Var.f28868j.f29492a))) {
                return false;
            }
        }
        return true;
    }

    @Override // p000.qi5
    /* JADX INFO: renamed from: g */
    public final pi5 mo8726g(j05 j05Var) {
        pi5 pi5VarMo8726g = super.mo8726g(j05Var);
        C0617qm c0617qm = this.f33996n;
        c0617qm.getClass();
        return c0617qm.m8756g(pi5VarMo8726g, j05Var, false, (ti5) c0617qm.f28970b);
    }

    /* JADX INFO: renamed from: h */
    public final pi5 m10319h(j05 j05Var, qi5 qi5Var) {
        return this.f33996n.m8756g(super.mo8726g(j05Var), j05Var, true, qi5Var);
    }

    @Override // p000.qi5
    public final int hashCode() {
        C0617qm c0617qm = this.f33996n;
        int iM5692c = c0617qm.f28969a;
        jf8 jf8Var = (jf8) c0617qm.f28971c;
        int iM5694e = jf8Var.m5694e();
        for (int i = 0; i < iM5694e; i++) {
            iM5692c = (((iM5692c * 31) + jf8Var.m5692c(i)) * 31) + ((qi5) jf8Var.m5695f(i)).hashCode();
        }
        return iM5692c;
    }

    /* JADX INFO: renamed from: i */
    public final pi5 m10320i(String str, boolean z, qi5 qi5Var) {
        pi5 pi5VarM10320i;
        C0617qm c0617qm = this.f33996n;
        c0617qm.getClass();
        ti5 ti5Var = (ti5) c0617qm.f28970b;
        pi5 pi5VarM9010c = ti5Var.f28868j.m9010c(str);
        ArrayList arrayList = new ArrayList();
        Iterator it = ti5Var.iterator();
        while (true) {
            vi5 vi5Var = (vi5) it;
            pi5VarM10320i = null;
            if (!vi5Var.hasNext()) {
                break;
            }
            qi5 qi5Var2 = (qi5) vi5Var.next();
            if (!z14.m12812k(qi5Var2, qi5Var)) {
                if (qi5Var2 instanceof ti5) {
                    pi5VarM10320i = ((ti5) qi5Var2).m10320i(str, false, ti5Var);
                } else {
                    qi5Var2.getClass();
                    pi5VarM10320i = qi5Var2.f28868j.m9010c(str);
                }
            }
            if (pi5VarM10320i != null) {
                arrayList.add(pi5VarM10320i);
            }
        }
        pi5 pi5Var = (pi5) xb1.m12069t0(arrayList);
        ti5 ti5Var2 = ti5Var.f28869k;
        if (ti5Var2 != null && z && !ti5Var2.equals(qi5Var)) {
            pi5VarM10320i = ti5Var2.m10320i(str, true, ti5Var);
        }
        return (pi5) xb1.m12069t0(r00.m9055G(new pi5[]{pi5VarM9010c, pi5Var, pi5VarM10320i}));
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        C0617qm c0617qm = this.f33996n;
        c0617qm.getClass();
        return new vi5(c0617qm);
    }

    @Override // p000.qi5
    public final String toString() {
        StringBuilder sb = new StringBuilder(super.toString());
        C0617qm c0617qm = this.f33996n;
        String str = (String) c0617qm.f28973e;
        c0617qm.getClass();
        qi5 qi5VarM8751b = (str == null || nl8.m7654p0(str)) ? null : c0617qm.m8751b(str, true);
        if (qi5VarM8751b == null) {
            qi5VarM8751b = c0617qm.m8750a(c0617qm.f28969a);
        }
        sb.append(" startDestination=");
        if (qi5VarM8751b == null) {
            String str2 = (String) c0617qm.f28973e;
            if (str2 != null) {
                sb.append(str2);
            } else {
                String str3 = (String) c0617qm.f28972d;
                if (str3 != null) {
                    sb.append(str3);
                } else {
                    sb.append("0x" + Integer.toHexString(c0617qm.f28969a));
                }
            }
        } else {
            sb.append("{");
            sb.append(qi5VarM8751b.toString());
            sb.append("}");
        }
        return sb.toString();
    }
}

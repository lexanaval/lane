package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class z69 extends u55 {

    /* JADX INFO: renamed from: f */
    public final f11 f42969f;

    /* JADX INFO: renamed from: g */
    public xf8 f42970g;

    public z69(zy7 zy7Var, ah1 ah1Var, e42 e42Var) {
        super(zy7Var, ah1Var, e42Var);
        this.f42969f = fy5.m3814c(Integer.MAX_VALUE, 6, null);
    }

    /* JADX INFO: renamed from: G */
    public static x69 m12895G(f11 f11Var) {
        x69 x69Var = null;
        b48 b48VarM3764m0 = fy4.m3764m0(new C0115d(new sc5(f11Var, (byte) 1), null));
        while (b48VarM3764m0.hasNext()) {
            x69 x69VarM11911a = (x69) b48VarM3764m0.next();
            if (x69Var != null) {
                x69VarM11911a = x69Var.m11911a(x69VarM11911a);
            }
            x69Var = x69VarM11911a;
        }
        return x69Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00d7, code lost:
    
        if (r0.mo5o(r3, r4) == r9) goto L23;
     */
    /* JADX INFO: renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m12896E(p000.zy7 r19, p000.x69 r20, p000.pn1 r21) {
        /*
            Method dump skipped, instruction units count: 221
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.z69.m12896E(zy7, x69, pn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: F */
    public final boolean m12897F(ft6 ft6Var) {
        boolean z;
        boolean z2;
        boolean z3;
        f11 f11Var;
        zy7 zy7Var = (zy7) this.f35129b;
        nt6 nt6Var = (nt6) xb1.m12060k0(ft6Var.f9983a);
        if (nt6Var != null) {
            List listM7708b = nt6Var.m7708b();
            int size = listM7708b.size();
            int i = 0;
            z3 = false;
            while (true) {
                f11Var = this.f42969f;
                if (i >= size) {
                    break;
                }
                uf3 uf3Var = (uf3) listM7708b.get(i);
                long j = uf3Var.f35600d ^ (-9223372034707292160L);
                if (!(zy7Var.m13175j(zy7Var.m13171f(j)) == 0.0f)) {
                    z3 = !(f11Var.mo3253d(new x69(j, uf3Var.f35597a, false)) instanceof f81) || z3;
                }
                i++;
            }
            z = true;
            z2 = false;
            long j2 = nt6Var.f24354l ^ (-9223372034707292160L);
            boolean z4 = ft6Var.f9988f == 12;
            if (!(zy7Var.m13175j(zy7Var.m13171f(j2)) == 0.0f) || z4) {
                if (!(f11Var.mo3253d(new x69(j2, nt6Var.f24344b, z4)) instanceof f81) || z3) {
                    z3 = true;
                }
            }
            return (!z3 || this.f35128a) ? z : z2;
        }
        z = true;
        z2 = false;
        z3 = z2;
        if (z3) {
        }
    }
}

package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class au7 {

    /* JADX INFO: renamed from: a */
    public static final cu7 f1700a = new cu7(r00.f29640a, fv7.f10114s);

    /* JADX INFO: renamed from: a */
    public static final cu7 m628a(InterfaceC0927yz interfaceC0927yz, lx0 lx0Var, k93 k93Var, int i) {
        if (interfaceC0927yz.equals(r00.f29640a) && z14.m12812k(lx0Var, fv7.f10114s)) {
            k93Var.m6065c0(-1073830487);
            k93Var.m6090p(false);
            return f1700a;
        }
        k93Var.m6065c0(-1073779616);
        boolean z = true;
        boolean z2 = (((i & 14) ^ 6) > 4 && k93Var.m6070f(interfaceC0927yz)) || (i & 6) == 4;
        if ((((i & 112) ^ 48) <= 32 || !k93Var.m6070f(lx0Var)) && (i & 48) != 32) {
            z = false;
        }
        boolean z3 = z2 | z;
        Object objM6051Q = k93Var.m6051Q();
        if (z3 || objM6051Q == ti1.f33974a) {
            objM6051Q = new cu7(interfaceC0927yz, lx0Var);
            k93Var.m6083l0(objM6051Q);
        }
        cu7 cu7Var = (cu7) objM6051Q;
        k93Var.m6090p(false);
        return cu7Var;
    }
}

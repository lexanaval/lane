package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class yx5 {

    /* JADX INFO: renamed from: a */
    public static final long f42495a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f42496b = 0;

    static {
        sx8[] sx8VarArr = rx8.f31289b;
        f42495a = rx8.f31290c;
    }

    /* JADX INFO: renamed from: a */
    public static final xx5 m12743a(xx5 xx5Var, int i, int i2, long j, hw8 hw8Var, t46 t46Var, lo4 lo4Var, int i3, int i4, bx8 bx8Var) {
        long j2;
        int i5 = i;
        int i6 = i2;
        long j3 = j;
        hw8 hw8Var2 = hw8Var;
        t46 t46Var2 = t46Var;
        lo4 lo4Var2 = lo4Var;
        int i7 = i3;
        int i8 = i4;
        bx8 bx8Var2 = bx8Var;
        if (i5 == 0 || i5 == xx5Var.f41016a) {
            sx8[] sx8VarArr = rx8.f31289b;
            if ((j3 & 1095216660480L) == 0) {
                j2 = 0;
            } else {
                j2 = 0;
                if (rx8.m9444a(j3, xx5Var.f41018c)) {
                }
            }
            if ((hw8Var2 == null || hw8Var2.equals(xx5Var.f41019d)) && ((i6 == 0 || i6 == xx5Var.f41017b) && ((t46Var2 == null || t46Var2.equals(xx5Var.f41020e)) && ((lo4Var2 == null || lo4Var2.equals(xx5Var.f41021f)) && ((i7 == 0 || i7 == xx5Var.f41022g) && ((i8 == 0 || i8 == xx5Var.f41023h) && (bx8Var2 == null || bx8Var2.equals(xx5Var.f41024i)))))))) {
                return xx5Var;
            }
        } else {
            j2 = 0;
        }
        sx8[] sx8VarArr2 = rx8.f31289b;
        if ((j3 & 1095216660480L) == j2) {
            j3 = xx5Var.f41018c;
        }
        if (hw8Var2 == null) {
            hw8Var2 = xx5Var.f41019d;
        }
        if (i5 == 0) {
            i5 = xx5Var.f41016a;
        }
        if (i6 == 0) {
            i6 = xx5Var.f41017b;
        }
        t46 t46Var3 = xx5Var.f41020e;
        if (t46Var3 != null && t46Var2 == null) {
            t46Var2 = t46Var3;
        }
        if (lo4Var2 == null) {
            lo4Var2 = xx5Var.f41021f;
        }
        if (i7 == 0) {
            i7 = xx5Var.f41022g;
        }
        if (i8 == 0) {
            i8 = xx5Var.f41023h;
        }
        if (bx8Var2 == null) {
            bx8Var2 = xx5Var.f41024i;
        }
        return new xx5(i5, i6, j3, hw8Var2, t46Var2, lo4Var2, i7, i8, bx8Var2);
    }
}

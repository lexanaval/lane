package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class kz8 {

    /* JADX INFO: renamed from: a */
    public static final gz8 f18868a = new gz8();

    /* JADX INFO: renamed from: b */
    public static final String f18869b;

    /* JADX INFO: renamed from: c */
    public static final String f18870c;

    /* JADX INFO: renamed from: d */
    public static final String f18871d;

    static {
        String str = fh9.f9454a;
        f18869b = "0";
        f18870c = "1";
        f18871d = "2";
    }

    /* JADX INFO: renamed from: a */
    public int mo5384a(boolean z) {
        return m6432l() ? -1 : 0;
    }

    /* JADX INFO: renamed from: b */
    public int mo4333b(Object obj) {
        return jh6.f16243j != obj ? -1 : 0;
    }

    /* JADX INFO: renamed from: c */
    public int mo5385c(boolean z) {
        if (m6432l()) {
            return -1;
        }
        return mo4336k() - 1;
    }

    /* JADX INFO: renamed from: d */
    public int mo5386d(int i, int i2, boolean z) {
        if (i2 != 0) {
            if (i2 == 1) {
                return i;
            }
            if (i2 != 2) {
                throw new IllegalStateException();
            }
            if (i == mo5385c(z)) {
                return mo5384a(z);
            }
        } else if (i == mo5385c(z)) {
            return -1;
        }
        return i + 1;
    }

    /* JADX INFO: renamed from: e */
    public hz8 mo5387e(int i, hz8 hz8Var, boolean z) {
        throw new IndexOutOfBoundsException();
    }

    public final boolean equals(Object obj) {
        int iMo5385c;
        if (this != obj) {
            if (obj instanceof kz8) {
                kz8 kz8Var = (kz8) obj;
                if (kz8Var.mo4336k() == mo4336k() && kz8Var.mo4334g() == mo4334g()) {
                    jz8 jz8Var = new jz8();
                    hz8 hz8Var = new hz8();
                    jz8 jz8Var2 = new jz8();
                    hz8 hz8Var2 = new hz8();
                    for (int i = 0; i < mo4336k(); i++) {
                        if (mo5389j(i, jz8Var).equals(kz8Var.mo5389j(i, jz8Var2))) {
                        }
                    }
                    for (int i2 = 0; i2 < mo4334g(); i2++) {
                        if (mo5387e(i2, hz8Var, true).equals(kz8Var.mo5387e(i2, hz8Var2, true))) {
                        }
                    }
                    int iMo5384a = mo5384a(true);
                    if (iMo5384a == kz8Var.mo5384a(true) && (iMo5385c = mo5385c(true)) == kz8Var.mo5385c(true)) {
                        while (iMo5384a != iMo5385c) {
                            int iMo5386d = mo5386d(iMo5384a, 0, true);
                            if (iMo5386d == kz8Var.mo5386d(iMo5384a, 0, true)) {
                                iMo5384a = iMo5386d;
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public hz8 mo6431f(Object obj, hz8 hz8Var) {
        return mo5387e(mo4333b(obj), hz8Var, true);
    }

    /* JADX INFO: renamed from: g */
    public int mo4334g() {
        return 1;
    }

    /* JADX INFO: renamed from: h */
    public int mo5388h(int i, int i2, boolean z) {
        if (i2 != 0) {
            if (i2 == 1) {
                return i;
            }
            if (i2 != 2) {
                throw new IllegalStateException();
            }
            if (i == mo5384a(z)) {
                return mo5385c(z);
            }
        } else if (i == mo5384a(z)) {
            return -1;
        }
        return i - 1;
    }

    public final int hashCode() {
        int i;
        jz8 jz8Var = new jz8();
        hz8 hz8Var = new hz8();
        int iMo4336k = mo4336k() + 217;
        int i2 = 0;
        while (true) {
            i = iMo4336k * 31;
            if (i2 >= mo4336k()) {
                break;
            }
            iMo4336k = i + mo5389j(i2, jz8Var).hashCode();
            i2++;
        }
        int iMo4334g = mo4334g() + i;
        for (int i3 = 0; i3 < mo4334g(); i3++) {
            iMo4334g = (iMo4334g * 31) + mo5387e(i3, hz8Var, true).hashCode();
        }
        int iMo5384a = mo5384a(true);
        while (iMo5384a != -1) {
            iMo4334g = (iMo4334g * 31) + iMo5384a;
            iMo5384a = mo5386d(iMo5384a, 0, true);
        }
        return iMo4334g;
    }

    /* JADX INFO: renamed from: i */
    public Object mo4335i(int i) {
        return jh6.f16243j;
    }

    /* JADX INFO: renamed from: j */
    public jz8 mo5389j(int i, jz8 jz8Var) {
        throw new IndexOutOfBoundsException();
    }

    /* JADX INFO: renamed from: k */
    public int mo4336k() {
        return 1;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m6432l() {
        return mo4336k() == 0;
    }
}

package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vm7 {

    /* JADX INFO: renamed from: a */
    public final db1 f37302a;

    /* JADX INFO: renamed from: b */
    public final zh6 f37303b;

    /* JADX INFO: renamed from: c */
    public final io5 f37304c;

    /* JADX INFO: renamed from: d */
    public final r60 f37305d;

    /* JADX INFO: renamed from: e */
    public final mg8 f37306e;

    /* JADX INFO: renamed from: f */
    public final se7 f37307f;

    /* JADX INFO: renamed from: g */
    public long f37308g;

    /* JADX INFO: renamed from: h */
    public ul6 f37309h;

    /* JADX INFO: renamed from: i */
    public List f37310i;

    /* JADX INFO: renamed from: j */
    public xf8 f37311j;

    /* JADX INFO: renamed from: k */
    public xf8 f37312k;

    /* JADX INFO: renamed from: l */
    public xf8 f37313l;

    /* JADX INFO: renamed from: m */
    public int f37314m;

    public vm7(db1 db1Var, zh6 zh6Var, io5 io5Var, r60 r60Var) {
        this.f37302a = db1Var;
        this.f37303b = zh6Var;
        this.f37304c = io5Var;
        this.f37305d = r60Var;
        mg8 mg8VarM51e = a25.m51e(new xm7(null, null, false, false, null, 8191));
        this.f37306e = mg8VarM51e;
        this.f37307f = ni0.m7572t(mg8VarM51e);
        this.f37310i = wn2.f38991i;
    }

    /* JADX INFO: renamed from: a */
    public final void m11085a() {
        jk4 jk4Var;
        String str;
        Object value;
        mg8 mg8Var = this.f37306e;
        xm7 xm7Var = (xm7) mg8Var.getValue();
        if (xm7Var.f40614e || xm7Var.f40615f || xm7Var.f40617h || !xm7Var.f40616g || xm7Var.f40620k || xm7Var.f40621l != null || (jk4Var = xm7Var.f40610a) == null || (str = jk4Var.f16351a) == null) {
            return;
        }
        long j = this.f37308g;
        int i = this.f37314m + 1;
        do {
            value = mg8Var.getValue();
        } while (!mg8Var.m7179k(value, xm7.m12240a((xm7) value, null, null, null, null, false, true, false, false, false, false, null, null, 8159)));
        this.f37312k = e65.m2776G(this.f37302a, null, null, new v60(this, str, i, j, null, (byte) 1), 3);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0120  */
    /* JADX WARN: Code duplicated, block: B:57:0x0127  */
    /* JADX WARN: Code duplicated, block: B:59:0x0132  */
    /* JADX WARN: Code duplicated, block: B:60:0x0139  */
    /* JADX WARN: Code duplicated, block: B:62:0x013d  */
    /* JADX WARN: Code duplicated, block: B:63:0x0146  */
    /* JADX WARN: Code duplicated, block: B:65:0x014a  */
    /* JADX WARN: Code duplicated, block: B:66:0x0153  */
    /* JADX WARN: Code duplicated, block: B:68:0x0157  */
    /* JADX WARN: Code duplicated, block: B:69:0x0160  */
    /* JADX WARN: Code duplicated, block: B:71:0x0164  */
    /* JADX WARN: Code duplicated, block: B:72:0x016d  */
    /* JADX WARN: Code duplicated, block: B:74:0x0171  */
    /* JADX WARN: Code duplicated, block: B:79:0x0185  */
    /* JADX INFO: renamed from: b */
    public final void m11086b(nr6 nr6Var) {
        Object value;
        xm7 xm7Var;
        boolean z;
        boolean z2;
        boolean zContains;
        int i;
        String strM5641b;
        kr6 kr6Var;
        Object value2;
        boolean z3 = (nr6Var instanceof kr6) && ((kr6) nr6Var).f18512l;
        ul6 ul6VarMo4700b = nr6Var.mo4700b();
        mg8 mg8Var = this.f37306e;
        if (!z3 && ul6VarMo4700b != null) {
            this.f37309h = ul6VarMo4700b;
            ArrayList arrayListM12042V0 = xb1.m12042V0(ul6VarMo4700b.f35865c);
            ArrayList arrayList = new ArrayList();
            for (qr6 qr6Var : nr6Var.mo4699a()) {
                String str = qr6Var.f29262a;
                String str2 = qr6Var.f29264c;
                String str3 = qr6Var.f29263b;
                if (z14.m12812k(str, "remove")) {
                    if (arrayListM12042V0.remove(str3)) {
                        arrayList.add(qr6Var);
                    }
                } else if (z14.m12812k(str, "move") && arrayListM12042V0.contains(str3) && (str2 == null || arrayListM12042V0.contains(str2))) {
                    arrayListM12042V0.remove(str3);
                    arrayListM12042V0.add(str2 != null ? arrayListM12042V0.indexOf(str2) : arrayListM12042V0.size(), str3);
                    arrayList.add(qr6Var);
                }
            }
            this.f37310i = arrayList;
            do {
                value2 = mg8Var.getValue();
            } while (!mg8Var.m7179k(value2, xm7.m12240a((xm7) value2, null, ul6VarMo4700b.f35865c, xb1.m12040T0(arrayListM12042V0), null, false, false, false, false, false, false, null, null, 8185)));
            xm7 xm7Var2 = (xm7) mg8Var.getValue();
            if (z14.m12812k(xm7Var2.f40612c, xm7Var2.f40611b)) {
                this.f37310i = wn2.f38991i;
            }
        }
        do {
            value = mg8Var.getValue();
            xm7Var = (xm7) value;
            boolean z4 = nr6Var instanceof kr6;
            z = z4 && !cr4.m2068d(((kr6) nr6Var).f18509i);
            if (z4) {
                zContains = cr4.m2068d(((kr6) nr6Var).f18509i);
            } else {
                if (nr6Var instanceof mr6) {
                    zContains = zl5.m13005E(401, 403, 404).contains(Integer.valueOf(((mr6) nr6Var).f22668i));
                } else {
                    z2 = nr6Var instanceof lr6;
                }
                if (z4) {
                    kr6Var = (kr6) nr6Var;
                    if (kr6Var.f18512l) {
                        strM5641b = jd4.m5641b(mc4.f21310H1, new Object[0]);
                    } else {
                        strM5641b = cr4.m2085v(kr6Var.f18509i);
                    }
                } else if (nr6Var instanceof ir6) {
                    strM5641b = jd4.m5641b(mc4.f21755kc, new Object[0]);
                } else if (nr6Var instanceof jr6) {
                    strM5641b = jd4.m5641b(mc4.f21771lc, new Object[0]);
                } else if (nr6Var instanceof hr6) {
                    strM5641b = jd4.m5641b(mc4.f21787mc, new Object[0]);
                } else if (nr6Var instanceof lr6) {
                    strM5641b = jd4.m5641b(mc4.f21424Oa, new Object[0]);
                } else {
                    if (nr6Var instanceof mr6) {
                        fr2.m3615n();
                        return;
                    }
                    i = ((mr6) nr6Var).f22668i;
                    if (i != 401 || i == 403 || i == 404) {
                        strM5641b = jd4.m5641b(mc4.f21622be, new Object[0]);
                    } else {
                        strM5641b = jd4.m5641b(mc4.f21342J3, new Object[0]);
                    }
                }
            }
            z2 = zContains;
            if (z4) {
                kr6Var = (kr6) nr6Var;
                if (kr6Var.f18512l) {
                    strM5641b = jd4.m5641b(mc4.f21310H1, new Object[0]);
                } else {
                    strM5641b = cr4.m2085v(kr6Var.f18509i);
                }
            } else if (nr6Var instanceof ir6) {
                strM5641b = jd4.m5641b(mc4.f21755kc, new Object[0]);
            } else if (nr6Var instanceof jr6) {
                strM5641b = jd4.m5641b(mc4.f21771lc, new Object[0]);
            } else if (nr6Var instanceof hr6) {
                strM5641b = jd4.m5641b(mc4.f21787mc, new Object[0]);
            } else if (nr6Var instanceof lr6) {
                strM5641b = jd4.m5641b(mc4.f21424Oa, new Object[0]);
            } else {
                if (nr6Var instanceof mr6) {
                    fr2.m3615n();
                    return;
                }
                i = ((mr6) nr6Var).f22668i;
                if (i != 401) {
                    strM5641b = jd4.m5641b(mc4.f21622be, new Object[0]);
                } else {
                    strM5641b = jd4.m5641b(mc4.f21622be, new Object[0]);
                }
            }
        } while (!mg8Var.m7179k(value, xm7.m12240a(xm7Var, null, null, null, null, false, false, false, false, z, z2, strM5641b, null, 4863)));
    }

    /* JADX INFO: renamed from: c */
    public final void m11087c(String str) {
        mg8 mg8Var;
        Object value;
        long j = this.f37308g;
        do {
            mg8Var = this.f37306e;
            value = mg8Var.getValue();
        } while (!mg8Var.m7179k(value, xm7.m12240a((xm7) value, null, null, null, null, true, false, false, false, false, false, null, null, 6127)));
        this.f37311j = e65.m2776G(this.f37302a, null, null, new C0082c5(this, str, j, (nn1) null, (byte) 24), 3);
    }

    /* JADX INFO: renamed from: d */
    public final void m11088d() {
        this.f37308g++;
        xf8 xf8Var = this.f37311j;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        xf8 xf8Var2 = this.f37312k;
        if (xf8Var2 != null) {
            xf8Var2.mo895i(null);
        }
        xf8 xf8Var3 = this.f37313l;
        if (xf8Var3 != null) {
            xf8Var3.mo895i(null);
        }
        this.f37309h = null;
        this.f37310i = wn2.f38991i;
        this.f37314m = 0;
        this.f37306e.m7181m(null, new xm7(null, null, false, false, null, 8191));
    }

    /* JADX INFO: renamed from: e */
    public final void m11089e() {
        jk4 jk4Var;
        String str;
        ul6 ul6Var;
        Object value;
        mg8 mg8Var = this.f37306e;
        xm7 xm7Var = (xm7) mg8Var.getValue();
        if (!xm7Var.m12242c() || (jk4Var = xm7Var.f40610a) == null || (str = jk4Var.f16351a) == null || (ul6Var = this.f37309h) == null) {
            return;
        }
        List listM12040T0 = xb1.m12040T0(this.f37310i);
        long j = this.f37308g;
        xf8 xf8Var = this.f37312k;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        do {
            value = mg8Var.getValue();
        } while (!mg8Var.m7179k(value, xm7.m12240a((xm7) value, null, null, null, null, false, false, false, true, false, false, null, null, 5471)));
        this.f37313l = e65.m2776G(this.f37302a, null, null, new C0455m8(this, str, ul6Var, listM12040T0, j, (nn1) null, (byte) 9), 3);
    }
}

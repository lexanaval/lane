package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class l26 {

    /* JADX INFO: renamed from: a */
    public final cs7 f19002a;

    /* JADX INFO: renamed from: b */
    public final ep3 f19003b = new ep3((Object) new C0823w5(5), (Object) new C0860x5(4), (byte) 11);

    public l26(cs7 cs7Var) {
        this.f19002a = cs7Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX INFO: renamed from: b */
    public static Object m6507b(l26 l26Var, s26 s26Var, long j, final long j2, pn1 pn1Var) {
        g26 g26Var;
        long j3;
        s26 s26Var2;
        boolean z;
        l26 l26Var2 = l26Var;
        final long j4 = j;
        if (pn1Var instanceof g26) {
            g26Var = (g26) pn1Var;
            int i = g26Var.f10395r;
            if ((i & Integer.MIN_VALUE) != 0) {
                g26Var.f10395r = i - Integer.MIN_VALUE;
            } else {
                g26Var = new g26(l26Var2, pn1Var);
            }
        } else {
            g26Var = new g26(l26Var2, pn1Var);
        }
        Object obj = g26Var.f10393p;
        int i2 = g26Var.f10395r;
        Object obj2 = dc9.f5870a;
        ap1 ap1Var = ap1.f1423i;
        if (i2 == 0) {
            yy4.m12769w(obj);
            g26Var.f10389l = l26Var2;
            g26Var.f10390m = s26Var;
            g26Var.f10391n = j4;
            g26Var.f10392o = j2;
            g26Var.f10395r = 1;
            Object objM2475Q = ds7.m2475Q(g26Var, new y73() { // from class: h26
                @Override // p000.y73
                /* JADX INFO: renamed from: c */
                public final Object mo37c(Object obj3) throws Exception {
                    long j5 = j4;
                    long j6 = j2;
                    ku7 ku7Var = (ku7) obj3;
                    ku7Var.getClass();
                    qu7 qu7VarMo2194W = ku7Var.mo2194W("DELETE FROM personal_wave_session WHERE (expiresAt IS NOT NULL AND expiresAt <= ?) OR (expiresAt IS NULL AND createdAt <= ?)");
                    try {
                        qu7VarMo2194W.mo2569d(1, j5);
                        qu7VarMo2194W.mo2569d(2, j6);
                        qu7VarMo2194W.mo2568U();
                        return dc9.f5870a;
                    } finally {
                        qu7VarMo2194W.close();
                    }
                }
            }, l26Var2.f19002a, false, true);
            if (objM2475Q != ap1Var) {
                objM2475Q = obj2;
            }
            if (objM2475Q != ap1Var) {
                j3 = j2;
                s26Var2 = s26Var;
            }
            return ap1Var;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                yy4.m12769w(obj);
                return obj;
            }
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        long j5 = g26Var.f10392o;
        long j6 = g26Var.f10391n;
        s26Var2 = g26Var.f10390m;
        l26 l26Var3 = g26Var.f10389l;
        yy4.m12769w(obj);
        j3 = j5;
        j4 = j6;
        l26Var2 = l26Var3;
        Long l = s26Var2.f31468f;
        if (l != null) {
            z = l.longValue() <= j4;
        } else {
            z = s26Var2.f31469g <= j3;
        }
        if (!z) {
            g26Var.f10389l = null;
            g26Var.f10390m = null;
            g26Var.f10391n = j4;
            g26Var.f10392o = j3;
            g26Var.f10395r = 2;
            Object objM2475Q2 = ds7.m2475Q(g26Var, new mw4(l26Var2, s26Var2, (byte) 22), l26Var2.f19002a, false, true);
            if (objM2475Q2 == ap1Var) {
                obj2 = objM2475Q2;
            }
            if (obj2 == ap1Var) {
                return ap1Var;
            }
        }
        return obj2;
    }

    /* JADX INFO: renamed from: a */
    public final Object m6508a(String str, String str2, zo8 zo8Var) {
        Object objM2475Q = ds7.m2475Q(zo8Var, new C0924yw(str, str2, (byte) 1), this.f19002a, false, true);
        return objM2475Q == ap1.f1423i ? objM2475Q : dc9.f5870a;
    }
}

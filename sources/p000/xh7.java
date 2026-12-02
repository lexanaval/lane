package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xh7 {

    /* JADX INFO: renamed from: a */
    public final tx9 f40312a;

    /* JADX INFO: renamed from: b */
    public final k77 f40313b;

    /* JADX INFO: renamed from: c */
    public final k77 f40314c;

    /* JADX INFO: renamed from: d */
    public final f84 f40315d;

    /* JADX INFO: renamed from: e */
    public final k77 f40316e;

    /* JADX INFO: renamed from: f */
    public final mg8 f40317f;

    public xh7(tx9 tx9Var, id0 id0Var, f84 f84Var) {
        k77 k77Var = new k77(id0Var, (byte) 5);
        k77 k77Var2 = new k77(id0Var, (byte) 6);
        k77 k77Var3 = new k77(id0Var, (byte) 7);
        this.f40312a = tx9Var;
        this.f40313b = k77Var;
        this.f40314c = k77Var2;
        this.f40315d = f84Var;
        this.f40316e = k77Var3;
        this.f40317f = a25.m51e(0L);
    }

    /* JADX INFO: renamed from: c */
    public static Object m12157c(xh7 xh7Var, zo8 zo8Var) {
        nn1 nn1Var = null;
        return xh7Var.m12160a(new th7(xh7Var, nn1Var, (byte) 0), new C0768uo(2, nn1Var, (byte) 7), zo8Var);
    }

    /* JADX INFO: renamed from: d */
    public static nq7 m12158d(String str) {
        return new nq7(new pk5(400, str, null, null, 12));
    }

    /* JADX INFO: renamed from: h */
    public static boolean m12159h(String str) {
        if (!nl8.m7654p0(str) && str.equals(nl8.m7639L0(str).toString()) && str.length() <= 512) {
            for (int i = 0; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                if (cCharAt >= ' ' && cCharAt != 127) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code duplicated, block: B:95:0x01a4  */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00f4, code lost:
    
        if (r1 != r13) goto L43;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m12160a(p000.m83 r23, p000.m83 r24, p000.nn1 r25) {
        /*
            Method dump skipped, instruction units count: 462
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.xh7.m12160a(m83, m83, nn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: b */
    public final void m12161b() {
        mg8 mg8Var;
        Object value;
        do {
            mg8Var = this.f40317f;
            value = mg8Var.getValue();
        } while (!mg8Var.m7179k(value, Long.valueOf(((Number) value).longValue() + 1)));
        this.f40315d.mo240b();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public final Object m12162e(EnumC0527o6 enumC0527o6, String str, nn1 nn1Var) {
        uh7 uh7Var;
        xh7 xh7Var;
        if (nn1Var instanceof uh7) {
            uh7Var = (uh7) nn1Var;
            int i = uh7Var.f35676n;
            if ((i & Integer.MIN_VALUE) != 0) {
                uh7Var.f35676n = i - Integer.MIN_VALUE;
            } else {
                uh7Var = new uh7(this, nn1Var);
            }
        } else {
            uh7Var = new uh7(this, nn1Var);
        }
        Object objM12160a = uh7Var.f35674l;
        int i2 = uh7Var.f35676n;
        if (i2 == 0) {
            yy4.m12769w(objM12160a);
            if (!m12159h(str)) {
                return m12158d("Invalid recommendation item ID");
            }
            nn1 nn1Var2 = null;
            xh7Var = this;
            rh6 rh6Var = new rh6(xh7Var, enumC0527o6, str, nn1Var2, (byte) 7);
            C0006a5 c0006a5 = new C0006a5(2, nn1Var2, (byte) 25);
            uh7Var.f35676n = 1;
            objM12160a = xh7Var.m12160a(rh6Var, c0006a5, uh7Var);
            ap1 ap1Var = ap1.f1423i;
            if (objM12160a == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(objM12160a);
            xh7Var = this;
        }
        if (((qq7) objM12160a) instanceof pq7) {
            xh7Var.m12161b();
        }
        return objM12160a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: f */
    public final Object m12163f(EnumC0527o6 enumC0527o6, String str, nh7 nh7Var, nn1 nn1Var) {
        vh7 vh7Var;
        xh7 xh7Var;
        if (nn1Var instanceof vh7) {
            vh7Var = (vh7) nn1Var;
            int i = vh7Var.f37103n;
            if ((i & Integer.MIN_VALUE) != 0) {
                vh7Var.f37103n = i - Integer.MIN_VALUE;
            } else {
                vh7Var = new vh7(this, nn1Var);
            }
        } else {
            vh7Var = new vh7(this, nn1Var);
        }
        Object objM12160a = vh7Var.f37101l;
        int i2 = vh7Var.f37103n;
        nn1 nn1Var2 = null;
        if (i2 == 0) {
            yy4.m12769w(objM12160a);
            if (!m12159h(str)) {
                return m12158d("Invalid recommendation item ID");
            }
            xh7Var = this;
            C0280hh c0280hh = new C0280hh(xh7Var, enumC0527o6, str, nh7Var, null, (byte) 25);
            C0768uo c0768uo = new C0768uo(2, nn1Var2, (byte) 9);
            vh7Var.f37103n = 1;
            objM12160a = xh7Var.m12160a(c0280hh, c0768uo, vh7Var);
            ap1 ap1Var = ap1.f1423i;
            if (objM12160a == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(objM12160a);
            xh7Var = this;
        }
        if (((qq7) objM12160a) instanceof pq7) {
            xh7Var.m12161b();
        }
        return objM12160a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: g */
    public final Object m12164g(nd9 nd9Var, nn1 nn1Var) {
        wh7 wh7Var;
        if (nn1Var instanceof wh7) {
            wh7Var = (wh7) nn1Var;
            int i = wh7Var.f38771n;
            if ((i & Integer.MIN_VALUE) != 0) {
                wh7Var.f38771n = i - Integer.MIN_VALUE;
            } else {
                wh7Var = new wh7(this, nn1Var);
            }
        } else {
            wh7Var = new wh7(this, nn1Var);
        }
        Object objM12160a = wh7Var.f38769l;
        int i2 = wh7Var.f38771n;
        xf7 xf7Var = null;
        byte b = 0;
        byte b2 = 0;
        if (i2 == 0) {
            yy4.m12769w(objM12160a);
            if (z14.m12812k(nd9Var, new nd9(xf7Var, 31))) {
                return m12158d("An update field is required");
            }
            List list = nd9Var.f23703b;
            if ((list != null ? list.size() : 0) <= 1000) {
                List list2 = nd9Var.f23704c;
                if ((list2 != null ? list2.size() : 0) <= 20) {
                    List list3 = nd9Var.f23705d;
                    if ((list3 != null ? list3.size() : 0) <= 50) {
                        m83 j27Var = new j27((Object) this, (Object) nd9Var, (nn1) (b2 == true ? 1 : 0), (byte) 6);
                        m83 c0768uo = new C0768uo(2, (nn1) (b == true ? 1 : 0), (byte) 10);
                        wh7Var.f38771n = 1;
                        objM12160a = m12160a(j27Var, c0768uo, wh7Var);
                        Object obj = ap1.f1423i;
                        if (objM12160a == obj) {
                            return obj;
                        }
                    }
                }
            }
            return m12158d("Recommendation settings exceed the supported limits");
        }
        if (i2 != 1) {
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy4.m12769w(objM12160a);
        if (((qq7) objM12160a) instanceof pq7) {
            this.f40315d.mo240b();
        }
        return objM12160a;
    }
}

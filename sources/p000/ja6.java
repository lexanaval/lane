package p000;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ja6 {

    /* JADX INFO: renamed from: a */
    public final fx1 f15961a;

    /* JADX INFO: renamed from: b */
    public final xf5 f15962b = new xf5();

    /* JADX INFO: renamed from: c */
    public final mg8 f15963c;

    /* JADX INFO: renamed from: d */
    public final se7 f15964d;

    public ja6(fx1 fx1Var) {
        this.f15961a = fx1Var;
        mg8 mg8VarM51e = a25.m51e(new oa6(null, 15));
        this.f15963c = mg8VarM51e;
        this.f15964d = ni0.m7572t(mg8VarM51e);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m5554a(pn1 pn1Var) throws Throwable {
        ga6 ga6Var;
        xf5 xf5Var;
        Throwable th;
        xf5 xf5Var2;
        if (pn1Var instanceof ga6) {
            ga6Var = (ga6) pn1Var;
            int i = ga6Var.f10762o;
            if ((i & Integer.MIN_VALUE) != 0) {
                ga6Var.f10762o = i - Integer.MIN_VALUE;
            } else {
                ga6Var = new ga6(this, pn1Var);
            }
        } else {
            ga6Var = new ga6(this, pn1Var);
        }
        Object obj = ga6Var.f10760m;
        int i2 = ga6Var.f10762o;
        Object obj2 = ap1.f1423i;
        try {
            if (i2 == 0) {
                yy4.m12769w(obj);
                xf5Var = this.f15962b;
                ga6Var.f10759l = xf5Var;
                ga6Var.f10762o = 1;
                if (xf5Var.mo11012f(ga6Var) != obj2) {
                }
                return obj2;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                xf5Var2 = ga6Var.f10759l;
                try {
                    yy4.m12769w(obj);
                    qq7 qq7Var = (qq7) obj;
                    xf5Var2.mo11013g(null);
                    return qq7Var;
                } catch (Throwable th2) {
                    th = th2;
                    xf5Var2.mo11013g(null);
                    throw th;
                }
            }
            xf5 xf5Var3 = ga6Var.f10759l;
            yy4.m12769w(obj);
            xf5Var = xf5Var3;
            ga6Var.f10759l = xf5Var;
            ga6Var.f10762o = 2;
            Object objM5555b = m5555b(ga6Var);
            if (objM5555b != obj2) {
                xf5 xf5Var4 = xf5Var;
                obj = objM5555b;
                xf5Var2 = xf5Var4;
                qq7 qq7Var2 = (qq7) obj;
                xf5Var2.mo11013g(null);
                return qq7Var2;
            }
            return obj2;
        } catch (Throwable th3) {
            xf5 xf5Var5 = xf5Var;
            th = th3;
            xf5Var2 = xf5Var5;
            xf5Var2.mo11013g(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m5555b(pn1 pn1Var) {
        ha6 ha6Var;
        Object value;
        fa6 fa6Var;
        if (pn1Var instanceof ha6) {
            ha6Var = (ha6) pn1Var;
            int i = ha6Var.f12451n;
            if ((i & Integer.MIN_VALUE) != 0) {
                ha6Var.f12451n = i - Integer.MIN_VALUE;
            } else {
                ha6Var = new ha6(this, pn1Var);
            }
        } else {
            ha6Var = new ha6(this, pn1Var);
        }
        Object objM6767t = ha6Var.f12449l;
        int i2 = ha6Var.f12451n;
        mg8 mg8Var = this.f15963c;
        try {
            if (i2 == 0) {
                yy4.m12769w(objM6767t);
                tv1 tv1Var = this.f15961a.f10186b;
                ha6Var.f12451n = 1;
                objM6767t = ld0.m6767t(tv1Var, ha6Var);
                ap1 ap1Var = ap1.f1423i;
                if (objM6767t == ap1Var) {
                    return ap1Var;
                }
            } else {
                if (i2 != 1) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(objM6767t);
            }
            v56 v56Var = (v56) objM6767t;
            mg8Var.m7181m(null, new oa6(v56Var, 12));
            return new pq7(v56Var);
        } catch (IOException unused) {
            do {
                value = mg8Var.getValue();
                fa6Var = fa6.f9079i;
            } while (!mg8Var.m7179k(value, oa6.m7928a((oa6) value, false, fa6Var, 7)));
            return new nq7(fa6Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0082  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ae A[Catch: all -> 0x00f6, LOOP:0: B:34:0x00ae->B:57:?, LOOP_START, TryCatch #1 {all -> 0x00f6, blocks: (B:19:0x0041, B:29:0x007c, B:32:0x0083, B:34:0x00ae, B:36:0x00c1, B:37:0x00c7, B:39:0x00d8, B:24:0x0061, B:26:0x006b), top: B:55:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00c7 A[Catch: all -> 0x00f6, LOOP:1: B:37:0x00c7->B:59:?, LOOP_START, TryCatch #1 {all -> 0x00f6, blocks: (B:19:0x0041, B:29:0x007c, B:32:0x0083, B:34:0x00ae, B:36:0x00c1, B:37:0x00c7, B:39:0x00d8, B:24:0x0061, B:26:0x006b), top: B:55:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r20v0, types: [ja6, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [vf5] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9, types: [xf5] */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v5, types: [vf5] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX INFO: renamed from: c */
    public final Object m5556c(y73 y73Var, pn1 pn1Var) {
        ia6 ia6Var;
        ?? r2;
        y73 y73Var2;
        xf5 xf5Var;
        y73 y73Var3;
        xf5 xf5Var2;
        v56 v56Var;
        v56 v56VarM10956a;
        Object value;
        Object value2;
        Object pq7Var;
        xf5 xf5Var3;
        ?? r3;
        if (pn1Var instanceof ia6) {
            ia6Var = (ia6) pn1Var;
            int i = ia6Var.f14138p;
            if ((i & Integer.MIN_VALUE) != 0) {
                ia6Var.f14138p = i - Integer.MIN_VALUE;
            } else {
                ia6Var = new ia6(this, pn1Var);
            }
        } else {
            ia6Var = new ia6(this, pn1Var);
        }
        Object objM2782O = ia6Var.f14136n;
        ?? r4 = ia6Var.f14138p;
        byte b = 2;
        mg8 mg8Var = this.f15963c;
        nn1 nn1Var = null;
        ap1 ap1Var = ap1.f1423i;
        try {
            if (r4 == 0) {
                yy4.m12769w(objM2782O);
                y73Var2 = y73Var;
                ia6Var.f14134l = y73Var2;
                xf5 xf5Var4 = this.f15962b;
                ia6Var.f14135m = xf5Var4;
                ia6Var.f14138p = 1;
                Object objMo11012f = xf5Var4.mo11012f(ia6Var);
                xf5Var = xf5Var4;
                if (objMo11012f != ap1Var) {
                }
                return ap1Var;
            }
            if (r4 != 1) {
                if (r4 != 2) {
                    if (r4 != 3) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    r2 = ia6Var.f14135m;
                    try {
                        yy4.m12769w(objM2782O);
                        r2 = r2;
                        pq7Var = (qq7) objM2782O;
                        r3 = r2;
                        r3.mo11013g(null);
                        return pq7Var;
                    } catch (Throwable th) {
                        th = th;
                        r2.mo11013g(null);
                        throw th;
                    }
                }
                xf5 xf5Var5 = ia6Var.f14135m;
                y73Var3 = ia6Var.f14134l;
                yy4.m12769w(objM2782O);
                xf5Var3 = xf5Var5;
                pq7Var = (qq7) objM2782O;
                r3 = xf5Var3;
                if (!(pq7Var instanceof nq7)) {
                    y73Var2 = y73Var3;
                    xf5Var2 = xf5Var3;
                    v56Var = ((oa6) mg8Var.getValue()).f25083a;
                    v56 v56Var2 = (v56) y73Var2.mo37c(v56Var);
                    v56VarM10956a = v56.m10956a(v56Var2, false, nv4.m7754m(v56Var2.f36624b, 0L, 12000L), false, false, null, 29);
                    if (!v56VarM10956a.equals(v56Var)) {
                        do {
                            value = mg8Var.getValue();
                        } while (!mg8Var.m7179k(value, oa6.m7928a((oa6) value, true, null, 3)));
                        om5 om5Var = om5.f25906j;
                        h86 h86Var = new h86((Object) this, v56VarM10956a, nn1Var, b);
                        ia6Var.f14134l = null;
                        ia6Var.f14135m = xf5Var2;
                        ia6Var.f14138p = 3;
                        objM2782O = e65.m2782O(om5Var, h86Var, ia6Var);
                        if (objM2782O != ap1Var) {
                            r2 = xf5Var2;
                            pq7Var = (qq7) objM2782O;
                            r3 = r2;
                        }
                        return ap1Var;
                    }
                    do {
                        value2 = mg8Var.getValue();
                    } while (!mg8Var.m7179k(value2, oa6.m7928a((oa6) value2, false, null, 7)));
                    pq7Var = new pq7(v56Var);
                    r3 = xf5Var2;
                }
                r3.mo11013g(null);
                return pq7Var;
            }
            xf5 xf5Var6 = ia6Var.f14135m;
            y73 y73Var4 = ia6Var.f14134l;
            yy4.m12769w(objM2782O);
            y73Var2 = y73Var4;
            xf5Var = xf5Var6;
            xf5Var2 = xf5Var;
            if (((oa6) mg8Var.getValue()).f25084b) {
                v56Var = ((oa6) mg8Var.getValue()).f25083a;
                v56 v56Var3 = (v56) y73Var2.mo37c(v56Var);
                v56VarM10956a = v56.m10956a(v56Var3, false, nv4.m7754m(v56Var3.f36624b, 0L, 12000L), false, false, null, 29);
                if (!v56VarM10956a.equals(v56Var)) {
                    do {
                        value2 = mg8Var.getValue();
                    } while (!mg8Var.m7179k(value2, oa6.m7928a((oa6) value2, false, null, 7)));
                    pq7Var = new pq7(v56Var);
                    r3 = xf5Var2;
                } else {
                    do {
                        value = mg8Var.getValue();
                    } while (!mg8Var.m7179k(value, oa6.m7928a((oa6) value, true, null, 3)));
                    om5 om5Var2 = om5.f25906j;
                    h86 h86Var2 = new h86((Object) this, v56VarM10956a, nn1Var, b);
                    ia6Var.f14134l = null;
                    ia6Var.f14135m = xf5Var2;
                    ia6Var.f14138p = 3;
                    objM2782O = e65.m2782O(om5Var2, h86Var2, ia6Var);
                    if (objM2782O != ap1Var) {
                        r2 = xf5Var2;
                        pq7Var = (qq7) objM2782O;
                        r3 = r2;
                    }
                }
                r3.mo11013g(null);
                return pq7Var;
            }
            ia6Var.f14134l = y73Var2;
            ia6Var.f14135m = xf5Var;
            ia6Var.f14138p = 2;
            Object objM5555b = m5555b(ia6Var);
            if (objM5555b != ap1Var) {
                y73Var3 = y73Var2;
                objM2782O = objM5555b;
                xf5Var3 = xf5Var;
                pq7Var = (qq7) objM2782O;
                r3 = xf5Var3;
                if (!(pq7Var instanceof nq7)) {
                    y73Var2 = y73Var3;
                    xf5Var2 = xf5Var3;
                    v56Var = ((oa6) mg8Var.getValue()).f25083a;
                    v56 v56Var4 = (v56) y73Var2.mo37c(v56Var);
                    v56VarM10956a = v56.m10956a(v56Var4, false, nv4.m7754m(v56Var4.f36624b, 0L, 12000L), false, false, null, 29);
                    if (!v56VarM10956a.equals(v56Var)) {
                        do {
                            value2 = mg8Var.getValue();
                        } while (!mg8Var.m7179k(value2, oa6.m7928a((oa6) value2, false, null, 7)));
                        pq7Var = new pq7(v56Var);
                        r3 = xf5Var2;
                    } else {
                        do {
                            value = mg8Var.getValue();
                        } while (!mg8Var.m7179k(value, oa6.m7928a((oa6) value, true, null, 3)));
                        om5 om5Var3 = om5.f25906j;
                        h86 h86Var3 = new h86((Object) this, v56VarM10956a, nn1Var, b);
                        ia6Var.f14134l = null;
                        ia6Var.f14135m = xf5Var2;
                        ia6Var.f14138p = 3;
                        objM2782O = e65.m2782O(om5Var3, h86Var3, ia6Var);
                        if (objM2782O != ap1Var) {
                            r2 = xf5Var2;
                            pq7Var = (qq7) objM2782O;
                            r3 = r2;
                        }
                    }
                }
                r3.mo11013g(null);
                return pq7Var;
            }
            return ap1Var;
        } catch (Throwable th2) {
            th = th2;
            r2 = r4;
        }
    }
}

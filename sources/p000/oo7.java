package p000;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class oo7 implements g14 {

    /* JADX INFO: renamed from: a */
    public final so1 f26015a;

    /* JADX INFO: renamed from: b */
    public final xf5 f26016b;

    /* JADX INFO: renamed from: c */
    public final LinkedHashMap f26017c;

    public oo7() {
        f22 f22Var = p92.f26968a;
        b12 b12Var = b12.f1947k;
        b12Var.getClass();
        this.f26015a = b12Var;
        this.f26016b = new xf5();
        this.f26017c = new LinkedHashMap();
    }

    @Override // p000.g14
    /* JADX INFO: renamed from: a */
    public final Object mo3899a(if7 if7Var, nn1 nn1Var) {
        br3 br3Var = (br3) if7Var.f14499e;
        String str = br3Var.f3161e;
        nn1 nn1Var2 = null;
        if (str == null) {
            String string = br3Var.f3158b.toString();
            str = (ul8.m10761Y(string, "https://", true) || ul8.m10761Y(string, "http://", true)) ? string : null;
            if (str == null) {
                return if7Var.m5050b((pn1) nn1Var);
            }
        }
        return m8094b(str, new C0934z5(if7Var, nn1Var2, (byte) 10), (pn1) nn1Var);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:48:0x010b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:63:0x0139  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0, types: [y73] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [y73] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX INFO: renamed from: b */
    public final Object m8094b(String str, y73 y73Var, pn1 pn1Var) throws Throwable {
        no7 no7Var;
        vf5 vf5Var;
        ?? r8;
        String str2;
        mo7 mo7Var;
        mo7 mo7Var2;
        String str3;
        vf5 vf5Var2;
        mo7 mo7Var3;
        ?? r7;
        String str4;
        mo7 mo7Var4;
        String str5;
        om5 om5Var;
        C0183ev c0183ev;
        om5 om5Var2;
        C0183ev c0183ev2;
        if (pn1Var instanceof no7) {
            no7Var = (no7) pn1Var;
            int i = no7Var.f24162r;
            if ((i & Integer.MIN_VALUE) != 0) {
                no7Var.f24162r = i - Integer.MIN_VALUE;
            } else {
                no7Var = new no7(this, pn1Var);
            }
        } else {
            no7Var = new no7(this, pn1Var);
        }
        Object objMo37c = no7Var.f24160p;
        int i2 = no7Var.f24162r;
        nn1 nn1Var = null;
        ap1 ap1Var = ap1.f1423i;
        try {
            try {
                if (i2 == 0) {
                    yy4.m12769w(objMo37c);
                    no7Var.f24156l = str;
                    no7Var.f24157m = (zo8) y73Var;
                    vf5Var = this.f26016b;
                    no7Var.f24158n = vf5Var;
                    no7Var.f24162r = 1;
                    if (vf5Var.mo11012f(no7Var) != ap1Var) {
                        r8 = y73Var;
                        str2 = str;
                    }
                    return ap1Var;
                }
                if (i2 == 1) {
                    vf5Var = (vf5) no7Var.f24158n;
                    y73 y73Var2 = (y73) no7Var.f24157m;
                    str2 = no7Var.f24156l;
                    yy4.m12769w(objMo37c);
                    r8 = y73Var2;
                } else {
                    if (i2 == 2) {
                        vf5Var2 = (vf5) no7Var.f24159o;
                        mo7Var3 = (mo7) no7Var.f24158n;
                        y73 y73Var3 = (y73) no7Var.f24157m;
                        str4 = no7Var.f24156l;
                        try {
                            yy4.m12769w(objMo37c);
                            r7 = y73Var3;
                            try {
                                no7Var.f24156l = str4;
                                no7Var.f24157m = null;
                                no7Var.f24158n = mo7Var3;
                                no7Var.f24159o = vf5Var2;
                                no7Var.f24162r = 3;
                                objMo37c = r7.mo37c(no7Var);
                                if (objMo37c != ap1Var) {
                                    mo7Var2 = mo7Var3;
                                    str3 = str4;
                                    vf5Var2.mo11013g(null);
                                    om5Var2 = om5.f25906j;
                                    c0183ev2 = new C0183ev(this, mo7Var2, str3, nn1Var, (byte) 11);
                                    no7Var.f24156l = null;
                                    no7Var.f24157m = null;
                                    no7Var.f24158n = null;
                                    no7Var.f24159o = objMo37c;
                                    no7Var.f24162r = 4;
                                    if (e65.m2782O(om5Var2, c0183ev2, no7Var) != ap1Var) {
                                        return objMo37c;
                                    }
                                }
                            } catch (Throwable th) {
                                th = th;
                                mo7Var4 = mo7Var3;
                                str5 = str4;
                                vf5Var2.mo11013g(null);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            mo7Var2 = mo7Var3;
                            str3 = str4;
                            om5Var = om5.f25906j;
                            c0183ev = new C0183ev(this, mo7Var2, str3, nn1Var, (byte) 11);
                            no7Var.f24156l = null;
                            no7Var.f24157m = null;
                            no7Var.f24158n = null;
                            no7Var.f24159o = th;
                            no7Var.f24162r = 5;
                            if (e65.m2782O(om5Var, c0183ev, no7Var) != ap1Var) {
                                throw th;
                            }
                            return ap1Var;
                        }
                        return ap1Var;
                    }
                    if (i2 != 3) {
                        if (i2 == 4) {
                            Object obj = no7Var.f24159o;
                            yy4.m12769w(objMo37c);
                            return obj;
                        }
                        if (i2 != 5) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        Throwable th3 = (Throwable) no7Var.f24159o;
                        yy4.m12769w(objMo37c);
                        throw th3;
                    }
                    vf5Var2 = (vf5) no7Var.f24159o;
                    mo7Var4 = (mo7) no7Var.f24158n;
                    str5 = no7Var.f24156l;
                    try {
                        yy4.m12769w(objMo37c);
                        mo7Var2 = mo7Var4;
                        str3 = str5;
                        try {
                            vf5Var2.mo11013g(null);
                            om5Var2 = om5.f25906j;
                            c0183ev2 = new C0183ev(this, mo7Var2, str3, nn1Var, (byte) 11);
                            no7Var.f24156l = null;
                            no7Var.f24157m = null;
                            no7Var.f24158n = null;
                            no7Var.f24159o = objMo37c;
                            no7Var.f24162r = 4;
                            if (e65.m2782O(om5Var2, c0183ev2, no7Var) != ap1Var) {
                                return objMo37c;
                            }
                            return ap1Var;
                        } catch (Throwable th4) {
                            th = th4;
                            om5Var = om5.f25906j;
                            c0183ev = new C0183ev(this, mo7Var2, str3, nn1Var, (byte) 11);
                            no7Var.f24156l = null;
                            no7Var.f24157m = null;
                            no7Var.f24158n = null;
                            no7Var.f24159o = th;
                            no7Var.f24162r = 5;
                            if (e65.m2782O(om5Var, c0183ev, no7Var) != ap1Var) {
                                throw th;
                            }
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        try {
                            vf5Var2.mo11013g(null);
                            throw th;
                        } catch (Throwable th6) {
                            th = th6;
                            mo7Var2 = mo7Var4;
                            str3 = str5;
                            om5Var = om5.f25906j;
                            c0183ev = new C0183ev(this, mo7Var2, str3, nn1Var, (byte) 11);
                            no7Var.f24156l = null;
                            no7Var.f24157m = null;
                            no7Var.f24158n = null;
                            no7Var.f24159o = th;
                            no7Var.f24162r = 5;
                            if (e65.m2782O(om5Var, c0183ev, no7Var) != ap1Var) {
                                throw th;
                            }
                            return ap1Var;
                        }
                    }
                }
                xf5 xf5Var = mo7Var.f22571a;
                no7Var.f24156l = str2;
                no7Var.f24157m = (zo8) r8;
                no7Var.f24158n = mo7Var;
                no7Var.f24159o = xf5Var;
                no7Var.f24162r = 2;
                if (xf5Var.mo11012f(no7Var) != ap1Var) {
                    vf5Var2 = xf5Var;
                    mo7Var3 = mo7Var;
                    r7 = r8;
                    str4 = str2;
                    no7Var.f24156l = str4;
                    no7Var.f24157m = null;
                    no7Var.f24158n = mo7Var3;
                    no7Var.f24159o = vf5Var2;
                    no7Var.f24162r = 3;
                    objMo37c = r7.mo37c(no7Var);
                    if (objMo37c != ap1Var) {
                        mo7Var2 = mo7Var3;
                        str3 = str4;
                        vf5Var2.mo11013g(null);
                        om5Var2 = om5.f25906j;
                        c0183ev2 = new C0183ev(this, mo7Var2, str3, nn1Var, (byte) 11);
                        no7Var.f24156l = null;
                        no7Var.f24157m = null;
                        no7Var.f24158n = null;
                        no7Var.f24159o = objMo37c;
                        no7Var.f24162r = 4;
                        if (e65.m2782O(om5Var2, c0183ev2, no7Var) != ap1Var) {
                            return objMo37c;
                        }
                    }
                }
            } catch (Throwable th7) {
                th = th7;
                mo7Var2 = mo7Var;
                str3 = str2;
                om5Var = om5.f25906j;
                c0183ev = new C0183ev(this, mo7Var2, str3, nn1Var, (byte) 11);
                no7Var.f24156l = null;
                no7Var.f24157m = null;
                no7Var.f24158n = null;
                no7Var.f24159o = th;
                no7Var.f24162r = 5;
                if (e65.m2782O(om5Var, c0183ev, no7Var) != ap1Var) {
                    throw th;
                }
                return ap1Var;
            }
            LinkedHashMap linkedHashMap = this.f26017c;
            Object mo7Var5 = linkedHashMap.get(str2);
            if (mo7Var5 == null) {
                mo7Var5 = new mo7();
                linkedHashMap.put(str2, mo7Var5);
            }
            ((mo7) mo7Var5).f22572b++;
            mo7Var = (mo7) mo7Var5;
            vf5Var.mo11013g(null);
            return ap1Var;
        } catch (Throwable th8) {
            vf5Var.mo11013g(null);
            throw th8;
        }
    }
}

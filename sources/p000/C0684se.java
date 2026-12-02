package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: renamed from: se */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0684se extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f32163m = 2;

    /* JADX INFO: renamed from: n */
    public byte f32164n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ boolean f32165o;

    /* JADX INFO: renamed from: p */
    public Object f32166p;

    /* JADX INFO: renamed from: q */
    public long f32167q;

    /* JADX INFO: renamed from: r */
    public Object f32168r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Object f32169s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0684se(C0795ve c0795ve, String str, long j, boolean z, ox5 ox5Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f32168r = c0795ve;
        this.f32166p = str;
        this.f32167q = j;
        this.f32165o = z;
        this.f32169s = ox5Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f32163m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
        }
        return ((C0684se) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f32163m;
        Object obj2 = this.f32169s;
        switch (b) {
            case 0:
                return new C0684se((C0795ve) this.f32168r, (String) this.f32166p, this.f32167q, this.f32165o, (ox5) obj2, nn1Var);
            case 1:
                long j = this.f32167q;
                return new C0684se(this.f32165o, (d10) this.f32168r, (String) this.f32166p, (String) obj2, j, nn1Var);
            case 2:
                return new C0684se((an4) obj2, this.f32165o, nn1Var);
            case 3:
                return new C0684se((y57) this.f32166p, this.f32167q, (t07) obj2, this.f32165o, nn1Var);
            default:
                long j2 = this.f32167q;
                return new C0684se((i77) this.f32168r, (String) this.f32166p, this.f32165o, (f77) obj2, j2, nn1Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x030a  */
    /* JADX WARN: Code duplicated, block: B:131:0x03ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:132:0x03af  */
    /* JADX WARN: Code duplicated, block: B:134:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:135:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:138:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:144:0x03ec A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:145:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:150:0x0405  */
    /* JADX WARN: Code duplicated, block: B:152:0x0409  */
    /* JADX WARN: Code duplicated, block: B:154:0x041a  */
    /* JADX WARN: Code duplicated, block: B:157:0x041f  */
    /* JADX WARN: Code duplicated, block: B:160:0x042b  */
    /* JADX WARN: Code duplicated, block: B:161:0x042d  */
    /* JADX WARN: Code duplicated, block: B:164:0x0434  */
    /* JADX WARN: Code duplicated, block: B:166:0x0438  */
    /* JADX WARN: Code duplicated, block: B:168:0x0444  */
    /* JADX WARN: Code duplicated, block: B:170:0x045e  */
    /* JADX WARN: Code duplicated, block: B:171:0x0462  */
    /* JADX WARN: Code duplicated, block: B:173:0x0465  */
    /* JADX WARN: Code duplicated, block: B:174:0x046d  */
    /* JADX WARN: Code duplicated, block: B:177:0x0474 A[LOOP:0: B:177:0x0474->B:298:?, LOOP_START] */
    /* JADX WARN: Code duplicated, block: B:179:0x0483  */
    /* JADX WARN: Code duplicated, block: B:180:0x048e  */
    /* JADX WARN: Code duplicated, block: B:184:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:185:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:204:0x0527  */
    /* JADX WARN: Code duplicated, block: B:206:0x052d  */
    /* JADX WARN: Code duplicated, block: B:208:0x0549  */
    /* JADX WARN: Code duplicated, block: B:210:0x054d  */
    /* JADX WARN: Code duplicated, block: B:212:0x056d  */
    /* JADX WARN: Code duplicated, block: B:281:0x06fd  */
    /* JADX WARN: Code duplicated, block: B:325:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:326:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:327:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:77:0x0200  */
    /* JADX WARN: Code duplicated, block: B:79:0x0204  */
    /* JADX WARN: Code duplicated, block: B:81:0x0214  */
    /* JADX WARN: Code duplicated, block: B:82:0x0252  */
    /* JADX WARN: Code duplicated, block: B:83:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:85:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:87:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:88:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:90:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:91:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:94:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:97:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:98:0x02d6  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v16, types: [byte] */
    /* JADX WARN: Type inference failed for: r14v17 */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        Object value;
        Object objM11005c;
        String str;
        ox5 ox5Var;
        Object value2;
        Object value3;
        Object value4;
        Object value5;
        Object value6;
        mg8 mg8Var;
        Object value7;
        Object objMo25g;
        qq7 qq7Var;
        e10 e10Var;
        long j;
        Object objM6767t;
        wm4 wm4VarM425u;
        Object objM7611b;
        Object value8;
        wl4 wl4Var;
        Object objM7613d;
        boolean z;
        qq7 qq7Var2;
        InterfaceC0518ny interfaceC0518ny;
        List listM13005E;
        pk5 pk5Var;
        Integer num;
        Object value9;
        vm4 vm4Var;
        String strM5641b;
        Object objM7611b2;
        qq7 qq7Var3;
        wl4 wl4Var2;
        boolean z2;
        Object objMo37c;
        C0561p3 c0561p3;
        Object objMo5o;
        qq7 qq7Var4;
        InterfaceC0518ny interfaceC0518ny2;
        pk5 pk5Var2;
        String str2;
        boolean zM12812k;
        String strM3734V;
        e57 e57Var;
        Object objM5099z;
        f77 f77Var;
        y73 h67Var;
        byte b = this.f32163m;
        qo1 qo1Var = this.f27540j;
        ap1 ap1Var = ap1.f1423i;
        boolean z3 = this.f32165o;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f32169s;
        switch (b) {
            case 0:
                long j2 = this.f32167q;
                String str3 = (String) this.f32166p;
                C0795ve c0795ve = (C0795ve) this.f32168r;
                byte b2 = this.f32164n;
                try {
                    if (b2 != 0) {
                        if (b2 == 1) {
                            yy4.m12769w(obj);
                            objM11005c = obj;
                        } else {
                            if (b2 != 2) {
                                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            yy4.m12769w(obj);
                        }
                        if (c0795ve.m11003a(j2, str3)) {
                            mg8Var = c0795ve.f36939f;
                            do {
                                value7 = mg8Var.getValue();
                            } while (!mg8Var.m7179k(value7, C0943ze.m12920a((C0943ze) value7, null, null, null, false, false, false, false, null, false, false, false, 3583)));
                        }
                        return dc9Var;
                    }
                    yy4.m12769w(obj);
                    this.f32164n = (byte) 1;
                    objM11005c = c0795ve.m11005c(str3, j2, this);
                    if (objM11005c == ap1Var) {
                        return ap1Var;
                    }
                    if (((Boolean) objM11005c).booleanValue()) {
                        boolean zM11003a = c0795ve.m11003a(j2, str3);
                        mg8 mg8Var2 = c0795ve.f36939f;
                        if (zM11003a) {
                            List listM12043W0 = ((C0943ze) mg8Var2.getValue()).f43205c;
                            if (listM12043W0.isEmpty()) {
                                do {
                                    value2 = mg8Var2.getValue();
                                } while (!mg8Var2.m7179k(value2, C0943ze.m12920a((C0943ze) value2, null, null, null, false, false, false, false, jd4.m5641b(mc4.f21377L8, new Object[0]), false, false, false, 3839)));
                                if (c0795ve.m11003a(j2, str3)) {
                                    do {
                                        value3 = mg8Var2.getValue();
                                    } while (!mg8Var2.m7179k(value3, C0943ze.m12920a((C0943ze) value3, null, null, null, false, false, false, false, null, false, false, false, 3583)));
                                }
                            } else {
                                int i = 0;
                                if (z3) {
                                    listM12043W0 = xb1.m12043W0(listM12043W0);
                                    Collections.shuffle(listM12043W0);
                                }
                                if (!z3 && (ox5Var = (ox5) obj2) != null) {
                                    Iterator it = listM12043W0.iterator();
                                    int i2 = 0;
                                    while (true) {
                                        if (!it.hasNext()) {
                                            i2 = -1;
                                        } else if (!o99.m7849T((j39) it.next()).equals(ox5Var)) {
                                            i2++;
                                        }
                                    }
                                    if (i2 >= 0) {
                                        i = i2;
                                    }
                                }
                                f11 f11Var = c0795ve.f36941h;
                                za4 za4Var = ((C0943ze) mg8Var2.getValue()).f43203a;
                                if (za4Var == null || (str = za4Var.f43073b) == null) {
                                    str = str3;
                                }
                                C0939za c0939za = new C0939za(i, str, listM12043W0);
                                this.f32164n = (byte) 2;
                                if (f11Var.mo3251b(this, c0939za) == ap1Var) {
                                    return ap1Var;
                                }
                                if (c0795ve.m11003a(j2, str3)) {
                                    mg8Var = c0795ve.f36939f;
                                    do {
                                        value7 = mg8Var.getValue();
                                    } while (!mg8Var.m7179k(value7, C0943ze.m12920a((C0943ze) value7, null, null, null, false, false, false, false, null, false, false, false, 3583)));
                                }
                            }
                        } else if (c0795ve.m11003a(j2, str3)) {
                            do {
                                value4 = mg8Var2.getValue();
                            } while (!mg8Var2.m7179k(value4, C0943ze.m12920a((C0943ze) value4, null, null, null, false, false, false, false, null, false, false, false, 3583)));
                        }
                    } else {
                        boolean zM11003a2 = c0795ve.m11003a(j2, str3);
                        mg8 mg8Var3 = c0795ve.f36939f;
                        if (zM11003a2) {
                            do {
                                value6 = mg8Var3.getValue();
                            } while (!mg8Var3.m7179k(value6, C0943ze.m12920a((C0943ze) value6, null, null, null, false, false, false, false, jd4.m5641b(mc4.f21745k2, new Object[0]), false, false, false, 3839)));
                        }
                        if (c0795ve.m11003a(j2, str3)) {
                            do {
                                value5 = mg8Var3.getValue();
                            } while (!mg8Var3.m7179k(value5, C0943ze.m12920a((C0943ze) value5, null, null, null, false, false, false, false, null, false, false, false, 3583)));
                        }
                    }
                    return dc9Var;
                } catch (Throwable th) {
                    if (c0795ve.m11003a(j2, str3)) {
                        mg8 mg8Var4 = c0795ve.f36939f;
                        do {
                            value = mg8Var4.getValue();
                        } while (!mg8Var4.m7179k(value, C0943ze.m12920a((C0943ze) value, null, null, null, false, false, false, false, null, false, false, false, 3583)));
                    }
                    throw th;
                }
            case 1:
                d10 d10Var = (d10) this.f32168r;
                byte b3 = this.f32164n;
                if (b3 != 0) {
                    if (b3 == 1) {
                        yy4.m12769w(obj);
                    } else {
                        if (b3 != 2) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        yy4.m12769w(obj);
                        objMo25g = obj;
                    }
                    qq7Var = (qq7) objMo25g;
                    qo1Var.getClass();
                    b04.m782t(qo1Var);
                    if (d10Var.f5337f == this.f32167q) {
                        mg8 mg8Var5 = d10Var.f5334c;
                        if (qq7Var instanceof pq7) {
                            e10Var = new e10((String) this.f32166p, (String) obj2, false, (c10) ((pq7) qq7Var).f27693a, null, 20);
                        } else {
                            if (qq7Var instanceof nq7) {
                                fr2.m3615n();
                                return null;
                            }
                            e10Var = new e10((String) this.f32166p, (String) obj2, false, null, jd4.m5641b(mc4.f21220B1, new Object[0]), 12);
                        }
                        mg8Var5.m7181m(null, e10Var);
                    }
                    return dc9Var;
                }
                yy4.m12769w(obj);
                if (!z3) {
                    this.f32164n = (byte) 1;
                    if (C0860x5.m11865s(300L, this) == ap1Var) {
                        return ap1Var;
                    }
                }
                this.f32164n = (byte) 2;
                objMo25g = d10Var.f5333b.mo25g((String) this.f32166p, (String) obj2, this);
                if (objMo25g == ap1Var) {
                    return ap1Var;
                }
                qq7Var = (qq7) objMo25g;
                qo1Var.getClass();
                b04.m782t(qo1Var);
                if (d10Var.f5337f == this.f32167q) {
                    mg8 mg8Var6 = d10Var.f5334c;
                    if (qq7Var instanceof pq7) {
                        e10Var = new e10((String) this.f32166p, (String) obj2, false, (c10) ((pq7) qq7Var).f27693a, null, 20);
                    } else {
                        if (qq7Var instanceof nq7) {
                            fr2.m3615n();
                            return null;
                        }
                        e10Var = new e10((String) this.f32166p, (String) obj2, false, null, jd4.m5641b(mc4.f21220B1, new Object[0]), 12);
                    }
                    mg8Var6.m7181m(null, e10Var);
                }
                return dc9Var;
            case 2:
                an4 an4Var = (an4) obj2;
                ig9 ig9Var = an4Var.f1093b;
                mg8 mg8Var7 = an4Var.f1096e;
                byte b4 = this.f32164n;
                am4 am4Var = am4.f1070k;
                if (b4 == 0) {
                    yy4.m12769w(obj);
                    if (!an4Var.f1103l) {
                        j = an4Var.f1104m;
                        iw1 iw1Var = an4Var.f1095d.f3384b;
                        this.f32167q = j;
                        this.f32164n = (byte) 1;
                        objM6767t = ld0.m6767t(iw1Var, this);
                        if (objM6767t == ap1Var) {
                            return ap1Var;
                        }
                    }
                    wm4VarM425u = an4Var.m425u();
                    this.f32168r = wm4VarM425u;
                    this.f32164n = (byte) 2;
                    objM7611b = ig9Var.f14560j.m7611b(this);
                    if (objM7611b == ap1Var) {
                        return ap1Var;
                    }
                    wl4Var = (wl4) objM7611b;
                    if (an4Var.m426v(wm4VarM425u)) {
                        if (wl4Var != null) {
                            zl4 zl4Var = wl4Var.f38933a;
                            if (wl4Var.f38934b == am4Var) {
                                z = true;
                            } else {
                                z = false;
                            }
                            an4Var.m428x(zl4Var, wm4VarM425u, z);
                        }
                        if (wl4Var == null) {
                            an4Var.f1102k = null;
                            mg8Var7.m7181m(null, new vm4((ArrayList) null, 0L, true, (String) null, ((vm4) mg8Var7.getValue()).f37283e, 43));
                        }
                        if (z3) {
                            an4Var.f1101j = true;
                        } else {
                            an4Var.f1101j = true;
                        }
                        this.f32168r = wm4VarM425u;
                        this.f32164n = (byte) 3;
                        objM7613d = ig9Var.f14560j.m7613d(z3, this);
                        if (objM7613d == ap1Var) {
                            return ap1Var;
                        }
                        qq7Var2 = (qq7) objM7613d;
                        if (an4Var.m426v(wm4VarM425u)) {
                            if (qq7Var2 instanceof pq7) {
                                this.f32168r = wm4VarM425u;
                                this.f32166p = (pq7) qq7Var2;
                                this.f32164n = (byte) 4;
                                objM7611b2 = ig9Var.f14560j.m7611b(this);
                                if (objM7611b2 != ap1Var) {
                                    return ap1Var;
                                }
                                qq7Var3 = qq7Var2;
                                wl4Var2 = (wl4) objM7611b2;
                                if (wl4Var2 == null) {
                                    wl4Var2 = (wl4) ((pq7) qq7Var3).f27693a;
                                }
                                zl4 zl4Var2 = wl4Var2.f38933a;
                                if (wl4Var2.f38934b == am4Var) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                an4Var.m428x(zl4Var2, wm4VarM425u, z2);
                            } else {
                                if (qq7Var2 instanceof nq7) {
                                    fr2.m3615n();
                                    return null;
                                }
                                interfaceC0518ny = ((nq7) qq7Var2).f24238a;
                                if (z14.m12812k(interfaceC0518ny, sk5.f32500i)) {
                                    an4Var.f1102k = null;
                                    vm4 vm4Var2 = new vm4((ArrayList) null, 0L, false, jd4.m5641b(mc4.f21356K2, new Object[0]), ((vm4) mg8Var7.getValue()).f37283e, 35);
                                    mg8Var7.getClass();
                                    mg8Var7.m7181m(null, vm4Var2);
                                } else {
                                    listM13005E = zl5.m13005E(new Integer(401), new Integer(403));
                                    if (interfaceC0518ny instanceof pk5) {
                                        pk5Var = (pk5) interfaceC0518ny;
                                    } else {
                                        pk5Var = null;
                                    }
                                    if (pk5Var != null) {
                                        num = new Integer(pk5Var.f27406i);
                                    } else {
                                        num = null;
                                    }
                                    if (xb1.m12051b0(listM13005E, num)) {
                                        an4Var.f1102k = null;
                                        vm4 vm4Var3 = new vm4((ArrayList) null, 0L, false, jd4.m5641b(mc4.f21356K2, new Object[0]), ((vm4) mg8Var7.getValue()).f37283e, 35);
                                        mg8Var7.getClass();
                                        mg8Var7.m7181m(null, vm4Var3);
                                    } else {
                                        do {
                                            value9 = mg8Var7.getValue();
                                            vm4Var = (vm4) value9;
                                            if (vm4Var.f37279a.isEmpty()) {
                                                strM5641b = jd4.m5641b(mc4.f21356K2, new Object[0]);
                                            } else {
                                                strM5641b = null;
                                            }
                                        } while (!mg8Var7.m7179k(value9, vm4.m11077a(vm4Var, null, strM5641b, null, z14.m12812k(interfaceC0518ny, qk5.f28926i), 19)));
                                    }
                                }
                            }
                        }
                    }
                    return dc9Var;
                }
                if (b4 != 1) {
                    if (b4 != 2) {
                        if (b4 != 3) {
                            if (b4 != 4) {
                                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            qq7Var3 = (pq7) this.f32166p;
                            wm4 wm4Var = (wm4) this.f32168r;
                            yy4.m12769w(obj);
                            wm4VarM425u = wm4Var;
                            objM7611b2 = obj;
                            wl4Var2 = (wl4) objM7611b2;
                            if (wl4Var2 == null) {
                                wl4Var2 = (wl4) ((pq7) qq7Var3).f27693a;
                            }
                            zl4 zl4Var3 = wl4Var2.f38933a;
                            if (wl4Var2.f38934b == am4Var) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            an4Var.m428x(zl4Var3, wm4VarM425u, z2);
                            return dc9Var;
                        }
                        wm4 wm4Var2 = (wm4) this.f32168r;
                        yy4.m12769w(obj);
                        wm4VarM425u = wm4Var2;
                        objM7613d = obj;
                        qq7Var2 = (qq7) objM7613d;
                        if (an4Var.m426v(wm4VarM425u)) {
                            if (qq7Var2 instanceof pq7) {
                                this.f32168r = wm4VarM425u;
                                this.f32166p = (pq7) qq7Var2;
                                this.f32164n = (byte) 4;
                                objM7611b2 = ig9Var.f14560j.m7611b(this);
                                if (objM7611b2 != ap1Var) {
                                    return ap1Var;
                                }
                                qq7Var3 = qq7Var2;
                                wl4Var2 = (wl4) objM7611b2;
                                if (wl4Var2 == null) {
                                    wl4Var2 = (wl4) ((pq7) qq7Var3).f27693a;
                                }
                                zl4 zl4Var4 = wl4Var2.f38933a;
                                if (wl4Var2.f38934b == am4Var) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                an4Var.m428x(zl4Var4, wm4VarM425u, z2);
                            } else {
                                if (qq7Var2 instanceof nq7) {
                                    fr2.m3615n();
                                    return null;
                                }
                                interfaceC0518ny = ((nq7) qq7Var2).f24238a;
                                if (z14.m12812k(interfaceC0518ny, sk5.f32500i)) {
                                    listM13005E = zl5.m13005E(new Integer(401), new Integer(403));
                                    if (interfaceC0518ny instanceof pk5) {
                                        pk5Var = (pk5) interfaceC0518ny;
                                    } else {
                                        pk5Var = null;
                                    }
                                    if (pk5Var != null) {
                                        num = new Integer(pk5Var.f27406i);
                                    } else {
                                        num = null;
                                    }
                                    if (xb1.m12051b0(listM13005E, num)) {
                                        do {
                                            value9 = mg8Var7.getValue();
                                            vm4Var = (vm4) value9;
                                            if (vm4Var.f37279a.isEmpty()) {
                                                strM5641b = jd4.m5641b(mc4.f21356K2, new Object[0]);
                                            } else {
                                                strM5641b = null;
                                            }
                                        } while (!mg8Var7.m7179k(value9, vm4.m11077a(vm4Var, null, strM5641b, null, z14.m12812k(interfaceC0518ny, qk5.f28926i), 19)));
                                    } else {
                                        an4Var.f1102k = null;
                                        vm4 vm4Var4 = new vm4((ArrayList) null, 0L, false, jd4.m5641b(mc4.f21356K2, new Object[0]), ((vm4) mg8Var7.getValue()).f37283e, 35);
                                        mg8Var7.getClass();
                                        mg8Var7.m7181m(null, vm4Var4);
                                    }
                                } else {
                                    an4Var.f1102k = null;
                                    vm4 vm4Var5 = new vm4((ArrayList) null, 0L, false, jd4.m5641b(mc4.f21356K2, new Object[0]), ((vm4) mg8Var7.getValue()).f37283e, 35);
                                    mg8Var7.getClass();
                                    mg8Var7.m7181m(null, vm4Var5);
                                }
                            }
                        }
                        return dc9Var;
                    }
                    wm4VarM425u = (wm4) this.f32168r;
                    yy4.m12769w(obj);
                    objM7611b = obj;
                    wl4Var = (wl4) objM7611b;
                    if (an4Var.m426v(wm4VarM425u)) {
                        if (wl4Var != null) {
                            zl4 zl4Var5 = wl4Var.f38933a;
                            if (wl4Var.f38934b == am4Var) {
                                z = true;
                            } else {
                                z = false;
                            }
                            an4Var.m428x(zl4Var5, wm4VarM425u, z);
                        }
                        if (wl4Var == null && (wm4VarM425u.f38962a == null || !z14.m12812k(an4Var.f1102k, wm4VarM425u))) {
                            an4Var.f1102k = null;
                            mg8Var7.m7181m(null, new vm4((ArrayList) null, 0L, true, (String) null, ((vm4) mg8Var7.getValue()).f37283e, 43));
                        }
                        if (z3 || wl4Var == null) {
                            an4Var.f1101j = true;
                        }
                        this.f32168r = wm4VarM425u;
                        this.f32164n = (byte) 3;
                        objM7613d = ig9Var.f14560j.m7613d(z3, this);
                        if (objM7613d == ap1Var) {
                            return ap1Var;
                        }
                        qq7Var2 = (qq7) objM7613d;
                        if (an4Var.m426v(wm4VarM425u)) {
                            if (qq7Var2 instanceof pq7) {
                                this.f32168r = wm4VarM425u;
                                this.f32166p = (pq7) qq7Var2;
                                this.f32164n = (byte) 4;
                                objM7611b2 = ig9Var.f14560j.m7611b(this);
                                if (objM7611b2 != ap1Var) {
                                    return ap1Var;
                                }
                                qq7Var3 = qq7Var2;
                                wl4Var2 = (wl4) objM7611b2;
                                if (wl4Var2 == null) {
                                    wl4Var2 = (wl4) ((pq7) qq7Var3).f27693a;
                                }
                                zl4 zl4Var6 = wl4Var2.f38933a;
                                if (wl4Var2.f38934b == am4Var) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                an4Var.m428x(zl4Var6, wm4VarM425u, z2);
                            } else {
                                if (qq7Var2 instanceof nq7) {
                                    fr2.m3615n();
                                    return null;
                                }
                                interfaceC0518ny = ((nq7) qq7Var2).f24238a;
                                if (z14.m12812k(interfaceC0518ny, sk5.f32500i)) {
                                    listM13005E = zl5.m13005E(new Integer(401), new Integer(403));
                                    if (interfaceC0518ny instanceof pk5) {
                                        pk5Var = (pk5) interfaceC0518ny;
                                    } else {
                                        pk5Var = null;
                                    }
                                    if (pk5Var != null) {
                                        num = new Integer(pk5Var.f27406i);
                                    } else {
                                        num = null;
                                    }
                                    if (xb1.m12051b0(listM13005E, num)) {
                                        do {
                                            value9 = mg8Var7.getValue();
                                            vm4Var = (vm4) value9;
                                            if (vm4Var.f37279a.isEmpty()) {
                                                strM5641b = jd4.m5641b(mc4.f21356K2, new Object[0]);
                                            } else {
                                                strM5641b = null;
                                            }
                                        } while (!mg8Var7.m7179k(value9, vm4.m11077a(vm4Var, null, strM5641b, null, z14.m12812k(interfaceC0518ny, qk5.f28926i), 19)));
                                    } else {
                                        an4Var.f1102k = null;
                                        vm4 vm4Var6 = new vm4((ArrayList) null, 0L, false, jd4.m5641b(mc4.f21356K2, new Object[0]), ((vm4) mg8Var7.getValue()).f37283e, 35);
                                        mg8Var7.getClass();
                                        mg8Var7.m7181m(null, vm4Var6);
                                    }
                                } else {
                                    an4Var.f1102k = null;
                                    vm4 vm4Var7 = new vm4((ArrayList) null, 0L, false, jd4.m5641b(mc4.f21356K2, new Object[0]), ((vm4) mg8Var7.getValue()).f37283e, 35);
                                    mg8Var7.getClass();
                                    mg8Var7.m7181m(null, vm4Var7);
                                }
                            }
                        }
                    }
                    return dc9Var;
                }
                j = this.f32167q;
                yy4.m12769w(obj);
                objM6767t = obj;
                sm4 sm4Var = (sm4) objM6767t;
                if (j == an4Var.f1104m) {
                    do {
                        value8 = mg8Var7.getValue();
                    } while (!mg8Var7.m7179k(value8, zl5.m13021U((vm4) value8, sm4Var)));
                }
                an4Var.f1103l = true;
                wm4VarM425u = an4Var.m425u();
                this.f32168r = wm4VarM425u;
                this.f32164n = (byte) 2;
                objM7611b = ig9Var.f14560j.m7611b(this);
                if (objM7611b == ap1Var) {
                    return ap1Var;
                }
                wl4Var = (wl4) objM7611b;
                if (an4Var.m426v(wm4VarM425u)) {
                    if (wl4Var != null) {
                        zl4 zl4Var7 = wl4Var.f38933a;
                        if (wl4Var.f38934b == am4Var) {
                            z = true;
                        } else {
                            z = false;
                        }
                        an4Var.m428x(zl4Var7, wm4VarM425u, z);
                    }
                    if (wl4Var == null) {
                        an4Var.f1102k = null;
                        mg8Var7.m7181m(null, new vm4((ArrayList) null, 0L, true, (String) null, ((vm4) mg8Var7.getValue()).f37283e, 43));
                    }
                    if (z3) {
                        an4Var.f1101j = true;
                    } else {
                        an4Var.f1101j = true;
                    }
                    this.f32168r = wm4VarM425u;
                    this.f32164n = (byte) 3;
                    objM7613d = ig9Var.f14560j.m7613d(z3, this);
                    if (objM7613d == ap1Var) {
                        return ap1Var;
                    }
                    qq7Var2 = (qq7) objM7613d;
                    if (an4Var.m426v(wm4VarM425u)) {
                        if (qq7Var2 instanceof pq7) {
                            this.f32168r = wm4VarM425u;
                            this.f32166p = (pq7) qq7Var2;
                            this.f32164n = (byte) 4;
                            objM7611b2 = ig9Var.f14560j.m7611b(this);
                            if (objM7611b2 != ap1Var) {
                                return ap1Var;
                            }
                            qq7Var3 = qq7Var2;
                            wl4Var2 = (wl4) objM7611b2;
                            if (wl4Var2 == null) {
                                wl4Var2 = (wl4) ((pq7) qq7Var3).f27693a;
                            }
                            zl4 zl4Var8 = wl4Var2.f38933a;
                            if (wl4Var2.f38934b == am4Var) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            an4Var.m428x(zl4Var8, wm4VarM425u, z2);
                        } else {
                            if (qq7Var2 instanceof nq7) {
                                fr2.m3615n();
                                return null;
                            }
                            interfaceC0518ny = ((nq7) qq7Var2).f24238a;
                            if (z14.m12812k(interfaceC0518ny, sk5.f32500i)) {
                                listM13005E = zl5.m13005E(new Integer(401), new Integer(403));
                                if (interfaceC0518ny instanceof pk5) {
                                    pk5Var = (pk5) interfaceC0518ny;
                                } else {
                                    pk5Var = null;
                                }
                                if (pk5Var != null) {
                                    num = new Integer(pk5Var.f27406i);
                                } else {
                                    num = null;
                                }
                                if (xb1.m12051b0(listM13005E, num)) {
                                    do {
                                        value9 = mg8Var7.getValue();
                                        vm4Var = (vm4) value9;
                                        if (vm4Var.f37279a.isEmpty()) {
                                            strM5641b = jd4.m5641b(mc4.f21356K2, new Object[0]);
                                        } else {
                                            strM5641b = null;
                                        }
                                    } while (!mg8Var7.m7179k(value9, vm4.m11077a(vm4Var, null, strM5641b, null, z14.m12812k(interfaceC0518ny, qk5.f28926i), 19)));
                                } else {
                                    an4Var.f1102k = null;
                                    vm4 vm4Var8 = new vm4((ArrayList) null, 0L, false, jd4.m5641b(mc4.f21356K2, new Object[0]), ((vm4) mg8Var7.getValue()).f37283e, 35);
                                    mg8Var7.getClass();
                                    mg8Var7.m7181m(null, vm4Var8);
                                }
                            } else {
                                an4Var.f1102k = null;
                                vm4 vm4Var9 = new vm4((ArrayList) null, 0L, false, jd4.m5641b(mc4.f21356K2, new Object[0]), ((vm4) mg8Var7.getValue()).f37283e, 35);
                                mg8Var7.getClass();
                                mg8Var7.m7181m(null, vm4Var9);
                            }
                        }
                    }
                }
                return dc9Var;
            case 3:
                t07 t07Var = (t07) obj2;
                long j3 = this.f32167q;
                y57 y57Var = (y57) this.f32166p;
                mg8 mg8Var8 = y57Var.f41359h;
                byte b5 = this.f32164n;
                if (b5 != 0) {
                    if (b5 == 1) {
                        yy4.m12769w(obj);
                        objMo37c = obj;
                    } else {
                        if (b5 != 2) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        C0561p3 c0561p4 = (C0561p3) this.f32168r;
                        yy4.m12769w(obj);
                        c0561p3 = c0561p4;
                        objMo5o = obj;
                    }
                    qq7Var4 = (qq7) objMo5o;
                    qo1Var.getClass();
                    b04.m782t(qo1Var);
                    if (y57Var.m12438c(j3, t07Var)) {
                        if (qq7Var4 instanceof pq7) {
                            e57Var = (e57) ((pq7) qq7Var4).f27693a;
                            if (z14.m12812k(e57Var.f7151a, c0561p3.f26708c)) {
                                y57Var.f41363l = e57Var;
                                y57Var.f41370s = null;
                                y57Var.f41372u = false;
                                y57Var.f41371t = false;
                                mg8Var8.m7181m(null, z57.m12890a((z57) mg8Var8.getValue(), false, false, null, null, null, false, e57Var.f7154d, xb1.m12032L0(e57Var.f7155e, new vk4((byte) 9)), null, 0, null, null, false, false, null, null, false, false, false, true, 458558));
                            } else {
                                mg8Var8.m7181m(null, z57.m12890a((z57) mg8Var8.getValue(), false, false, null, null, null, false, null, null, null, 0, null, null, false, false, null, jd4.m5641b(mc4.f21980z2, new Object[0]), false, false, false, false, 1015806));
                            }
                        } else {
                            if (!(qq7Var4 instanceof nq7)) {
                                fr2.m3615n();
                                return null;
                            }
                            interfaceC0518ny2 = ((nq7) qq7Var4).f24238a;
                            if (interfaceC0518ny2 instanceof pk5) {
                                pk5Var2 = (pk5) interfaceC0518ny2;
                            } else {
                                pk5Var2 = null;
                            }
                            if (pk5Var2 != null) {
                                str2 = pk5Var2.f27409l;
                            } else {
                                str2 = null;
                            }
                            zM12812k = z14.m12812k(str2, "APPEARANCE_UNSUPPORTED");
                            if (zM12812k) {
                                y57Var.f41363l = new e57(c0561p3.f26708c);
                            }
                            z57 z57Var = (z57) mg8Var8.getValue();
                            boolean z4 = !zM12812k;
                            if (zM12812k) {
                                strM3734V = null;
                            } else {
                                strM3734V = fy4.m3734V((uk5) interfaceC0518ny2);
                            }
                            mg8Var8.m7181m(null, z57.m12890a(z57Var, false, false, null, null, null, false, null, null, null, 0, null, null, false, false, null, strM3734V, false, false, false, z4, 491518));
                        }
                    }
                    return dc9Var;
                }
                yy4.m12769w(obj);
                q84 q84Var = y57Var.f41354c;
                this.f32164n = (byte) 1;
                objMo37c = q84Var.mo37c(this);
                if (objMo37c == ap1Var) {
                    return ap1Var;
                }
                qq7 qq7Var5 = (qq7) objMo37c;
                qo1Var.getClass();
                b04.m782t(qo1Var);
                if (y57Var.m12438c(j3, t07Var)) {
                    if (!(qq7Var5 instanceof nq7)) {
                        if (qq7Var5 instanceof pq7) {
                            C0561p3 c0561p5 = (C0561p3) ((pq7) qq7Var5).f27693a;
                            y57Var.f41364m = c0561p5.f26715j;
                            mg8Var8.m7181m(null, z57.m12890a((z57) mg8Var8.getValue(), false, false, c0561p5.f26708c, c0561p5.f26706a, c0561p5.f26709d, y57Var.f41364m > ((Number) y57Var.f41358g.mo240b()).longValue(), null, null, null, 0, null, null, false, false, null, null, false, false, false, false, 1048515));
                            d53 d53Var = y57Var.f41355d;
                            Boolean boolValueOf = Boolean.valueOf(z3);
                            c0561p3 = c0561p5;
                            this.f32168r = c0561p3;
                            this.f32164n = (byte) 2;
                            objMo5o = d53Var.mo5o(boolValueOf, this);
                            if (objMo5o == ap1Var) {
                                return ap1Var;
                            }
                            qq7Var4 = (qq7) objMo5o;
                            qo1Var.getClass();
                            b04.m782t(qo1Var);
                            if (y57Var.m12438c(j3, t07Var)) {
                                if (qq7Var4 instanceof pq7) {
                                    e57Var = (e57) ((pq7) qq7Var4).f27693a;
                                    if (z14.m12812k(e57Var.f7151a, c0561p3.f26708c)) {
                                        mg8Var8.m7181m(null, z57.m12890a((z57) mg8Var8.getValue(), false, false, null, null, null, false, null, null, null, 0, null, null, false, false, null, jd4.m5641b(mc4.f21980z2, new Object[0]), false, false, false, false, 1015806));
                                    } else {
                                        y57Var.f41363l = e57Var;
                                        y57Var.f41370s = null;
                                        y57Var.f41372u = false;
                                        y57Var.f41371t = false;
                                        mg8Var8.m7181m(null, z57.m12890a((z57) mg8Var8.getValue(), false, false, null, null, null, false, e57Var.f7154d, xb1.m12032L0(e57Var.f7155e, new vk4((byte) 9)), null, 0, null, null, false, false, null, null, false, false, false, true, 458558));
                                    }
                                } else if (!(qq7Var4 instanceof nq7)) {
                                    interfaceC0518ny2 = ((nq7) qq7Var4).f24238a;
                                    if (interfaceC0518ny2 instanceof pk5) {
                                        pk5Var2 = (pk5) interfaceC0518ny2;
                                    } else {
                                        pk5Var2 = null;
                                    }
                                    if (pk5Var2 != null) {
                                        str2 = pk5Var2.f27409l;
                                    } else {
                                        str2 = null;
                                    }
                                    zM12812k = z14.m12812k(str2, "APPEARANCE_UNSUPPORTED");
                                    if (zM12812k) {
                                        y57Var.f41363l = new e57(c0561p3.f26708c);
                                    }
                                    z57 z57Var2 = (z57) mg8Var8.getValue();
                                    boolean z5 = !zM12812k;
                                    if (zM12812k) {
                                        strM3734V = null;
                                    } else {
                                        strM3734V = fy4.m3734V((uk5) interfaceC0518ny2);
                                    }
                                    mg8Var8.m7181m(null, z57.m12890a(z57Var2, false, false, null, null, null, false, null, null, null, 0, null, null, false, false, null, strM3734V, false, false, false, z5, 491518));
                                } else {
                                    fr2.m3615n();
                                }
                            }
                        } else {
                            fr2.m3615n();
                        }
                        return null;
                    }
                    mg8Var8.m7181m(null, z57.m12890a((z57) mg8Var8.getValue(), false, false, null, null, null, false, null, null, null, 0, null, null, false, false, null, fy4.m3734V((uk5) ((nq7) qq7Var5).f24238a), false, false, false, false, 1015806));
                }
                return dc9Var;
            default:
                long j4 = this.f32167q;
                f77 f77Var2 = (f77) obj2;
                String str4 = (String) this.f32166p;
                i77 i77Var = (i77) this.f32168r;
                f77 f77Var3 = this.f32164n;
                try {
                    if (f77Var3 != 0) {
                        if (f77Var3 == 1) {
                            yy4.m12769w(obj);
                            objM5099z = obj;
                        } else {
                            if (f77Var3 != 2) {
                                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            yy4.m12769w(obj);
                            f77Var = f77Var2;
                        }
                        if (i77Var.m4899a(f77Var, j4)) {
                            h67Var = new h67((byte) 12);
                            i77Var.m4908j(str4, h67Var);
                            i77Var.f14019r.remove(str4);
                        }
                        return dc9Var;
                    }
                    yy4.m12769w(obj);
                    C0056bf c0056bf = i77Var.f14005d;
                    this.f32164n = (byte) 1;
                    objM5099z = ((ig9) c0056bf.f41330j).m5099z(str4, z3, this);
                    if (objM5099z == ap1Var) {
                        return ap1Var;
                    }
                    qq7 qq7Var6 = (qq7) objM5099z;
                    if (i77Var.m4899a(f77Var2, j4)) {
                        try {
                            if (qq7Var6 instanceof pq7) {
                                LinkedHashMap linkedHashMap = i77Var.f14023v;
                                f77Var = f77Var2;
                                long j5 = i77Var.f14022u + 1;
                                i77Var.f14022u = j5;
                                linkedHashMap.put(str4, new Long(j5));
                                i77Var.m4908j(str4, new uz6((byte) 3, z3));
                                h86 h86Var = i77Var.f14006e;
                                this.f32164n = (byte) 2;
                                if (h86Var.mo5o(str4, this) == ap1Var) {
                                    return ap1Var;
                                }
                            } else {
                                f77Var = f77Var2;
                                if (!(qq7Var6 instanceof nq7)) {
                                    throw new sf1();
                                }
                                if (bz4.m1397k((uk5) ((nq7) qq7Var6).f24238a)) {
                                    i77Var.m4907i((uk5) ((nq7) qq7Var6).f24238a);
                                } else {
                                    i77Var.m4908j(str4, new co5((nq7) qq7Var6, (byte) 2));
                                }
                            }
                            if (i77Var.m4899a(f77Var, j4)) {
                                h67Var = new h67((byte) 12);
                                i77Var.m4908j(str4, h67Var);
                                i77Var.f14019r.remove(str4);
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            if (i77Var.m4899a(f77Var3, j4)) {
                                i77Var.m4908j(str4, new h67((byte) 12));
                                i77Var.f14019r.remove(str4);
                            }
                            throw th;
                        }
                    } else if (i77Var.m4899a(f77Var2, j4)) {
                        h67Var = new h67((byte) 12);
                        i77Var.m4908j(str4, h67Var);
                        i77Var.f14019r.remove(str4);
                    }
                    return dc9Var;
                } catch (Throwable th3) {
                    th = th3;
                    f77Var3 = f77Var2;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0684se(an4 an4Var, boolean z, nn1 nn1Var) {
        super(2, nn1Var);
        this.f32169s = an4Var;
        this.f32165o = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0684se(y57 y57Var, long j, t07 t07Var, boolean z, nn1 nn1Var) {
        super(2, nn1Var);
        this.f32166p = y57Var;
        this.f32167q = j;
        this.f32169s = t07Var;
        this.f32165o = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0684se(i77 i77Var, String str, boolean z, f77 f77Var, long j, nn1 nn1Var) {
        super(2, nn1Var);
        this.f32168r = i77Var;
        this.f32166p = str;
        this.f32165o = z;
        this.f32169s = f77Var;
        this.f32167q = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0684se(boolean z, d10 d10Var, String str, String str2, long j, nn1 nn1Var) {
        super(2, nn1Var);
        this.f32165o = z;
        this.f32168r = d10Var;
        this.f32166p = str;
        this.f32169s = str2;
        this.f32167q = j;
    }
}

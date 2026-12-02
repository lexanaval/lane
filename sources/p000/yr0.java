package p000;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yr0 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f42263m = 1;

    /* JADX INFO: renamed from: n */
    public String f42264n;

    /* JADX INFO: renamed from: o */
    public byte f42265o;

    /* JADX INFO: renamed from: p */
    public boolean f42266p;

    /* JADX INFO: renamed from: q */
    public Object f42267q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ Object f42268r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Object f42269s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yr0(boolean z, zr0 zr0Var, String str, String str2, t07 t07Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f42266p = z;
        this.f42267q = zr0Var;
        this.f42264n = str;
        this.f42268r = str2;
        this.f42269s = t07Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f42263m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((yr0) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f42263m;
        Object obj2 = this.f42269s;
        Object obj3 = this.f42268r;
        switch (b) {
            case 0:
                return new yr0(this.f42266p, (zr0) this.f42267q, this.f42264n, (String) obj3, (t07) obj2, nn1Var);
            case 1:
                return new yr0((q12) obj3, (Set) obj2, this.f42266p, nn1Var);
            default:
                return new yr0((zg5) this.f42267q, this.f42265o, this.f42264n, (String) obj3, (y73) obj2, nn1Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:34:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:52:0x0117  */
    /* JADX WARN: Code duplicated, block: B:54:0x011c  */
    /* JADX WARN: Code duplicated, block: B:57:0x012f  */
    /* JADX WARN: Code duplicated, block: B:58:0x0132  */
    /* JADX WARN: Code duplicated, block: B:62:0x014e  */
    /* JADX WARN: Code duplicated, block: B:67:0x016c  */
    /* JADX WARN: Code duplicated, block: B:68:0x016e  */
    /* JADX WARN: Code duplicated, block: B:72:0x017f  */
    /* JADX WARN: Code duplicated, block: B:74:0x0183  */
    /* JADX WARN: Code duplicated, block: B:76:0x0191  */
    /* JADX WARN: Code duplicated, block: B:77:0x0194  */
    /* JADX WARN: Code duplicated, block: B:87:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:92:0x015d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x0148 A[SYNTHETIC] */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        Object objMo25g;
        qq7 qq7Var;
        zo0 zo0Var;
        mc4 mc4Var;
        Object value;
        or0 or0Var;
        Object value2;
        as0 as0Var;
        Iterable iterableM12073x0;
        HashSet hashSet;
        ArrayList arrayList;
        Integer num;
        boolean z;
        Object objMo37c;
        String str;
        Object objM1446k;
        qq7 qq7Var2;
        Object objMo37c2;
        qq7 qq7Var3;
        String str2;
        byte b = this.f42263m;
        qo1 qo1Var = this.f27540j;
        Object obj2 = this.f42269s;
        Object obj3 = this.f42268r;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                String str3 = (String) obj3;
                zr0 zr0Var = (zr0) this.f42267q;
                mg8 mg8Var = zr0Var.f43795d;
                byte b2 = this.f42265o;
                if (b2 != 0) {
                    if (b2 == 1) {
                        yy4.m12769w(obj);
                    } else {
                        if (b2 == 2) {
                            yy4.m12769w(obj);
                            objMo25g = obj;
                            qq7Var = (qq7) objMo25g;
                            qo1Var.getClass();
                            b04.m782t(qo1Var);
                            if (z14.m12812k(zr0Var.f43793b.f32186i.getValue(), (t07) obj2)) {
                                if (qq7Var instanceof pq7) {
                                    or0Var = (or0) ((pq7) qq7Var).f27693a;
                                    zr0Var.f43798g = or0Var.f26097c;
                                    do {
                                        value2 = mg8Var.getValue();
                                        as0Var = (as0) value2;
                                        if (str3 == null) {
                                            iterableM12073x0 = or0Var.f26095a;
                                        } else {
                                            iterableM12073x0 = xb1.m12073x0(as0Var.f1583b, or0Var.f26095a);
                                        }
                                        hashSet = new HashSet();
                                        arrayList = new ArrayList();
                                        for (Object obj4 : iterableM12073x0) {
                                            if (hashSet.add(((lr0) obj4).f20255a)) {
                                                arrayList.add(obj4);
                                            }
                                        }
                                        num = new Integer(or0Var.f26096b);
                                        if (zr0Var.f43798g != null) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                    } while (!mg8Var.m7179k(value2, as0.m579a(as0Var, arrayList, num, false, false, z, null, 65)));
                                } else if (!(qq7Var instanceof nq7)) {
                                    zo0Var = (zo0) ((nq7) qq7Var).f24238a;
                                    if (z14.m12812k(zo0Var, yo0.f42122i)) {
                                        mc4Var = mc4.f21802nb;
                                    } else {
                                        mc4Var = ((zo0Var instanceof vo0) && ((vo0) zo0Var).f37342i == 429) ? mc4.f21636cd : mc4.f21775m0;
                                    }
                                    do {
                                        value = mg8Var.getValue();
                                    } while (!mg8Var.m7179k(value, as0.m579a((as0) value, null, null, false, false, false, jd4.m5641b(mc4Var, new Object[0]), 39)));
                                } else {
                                    fr2.m3615n();
                                }
                            }
                            return dc9.f5870a;
                        }
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                if (this.f42266p) {
                    this.f42265o = (byte) 1;
                    if (C0860x5.m11865s(250L, this) == ap1Var) {
                        return ap1Var;
                    }
                }
                C0961zw c0961zw = zr0Var.f43794c;
                String str4 = this.f42264n;
                this.f42265o = (byte) 2;
                objMo25g = c0961zw.mo25g(str4, str3, this);
                if (objMo25g == ap1Var) {
                    return ap1Var;
                }
                qq7Var = (qq7) objMo25g;
                qo1Var.getClass();
                b04.m782t(qo1Var);
                if (z14.m12812k(zr0Var.f43793b.f32186i.getValue(), (t07) obj2)) {
                    if (qq7Var instanceof pq7) {
                        or0Var = (or0) ((pq7) qq7Var).f27693a;
                        zr0Var.f43798g = or0Var.f26097c;
                        do {
                            value2 = mg8Var.getValue();
                            as0Var = (as0) value2;
                            if (str3 == null) {
                                iterableM12073x0 = or0Var.f26095a;
                            } else {
                                iterableM12073x0 = xb1.m12073x0(as0Var.f1583b, or0Var.f26095a);
                            }
                            hashSet = new HashSet();
                            arrayList = new ArrayList();
                            while (r5.hasNext()) {
                                if (hashSet.add(((lr0) obj4).f20255a)) {
                                    arrayList.add(obj4);
                                }
                            }
                            num = new Integer(or0Var.f26096b);
                            if (zr0Var.f43798g != null) {
                                z = true;
                            } else {
                                z = false;
                            }
                        } while (!mg8Var.m7179k(value2, as0.m579a(as0Var, arrayList, num, false, false, z, null, 65)));
                    } else {
                        if (!(qq7Var instanceof nq7)) {
                            fr2.m3615n();
                            return null;
                        }
                        zo0Var = (zo0) ((nq7) qq7Var).f24238a;
                        if (z14.m12812k(zo0Var, yo0.f42122i)) {
                            mc4Var = mc4.f21802nb;
                        } else if (zo0Var instanceof vo0) {
                            mc4Var = mc4.f21775m0;
                        }
                        do {
                            value = mg8Var.getValue();
                        } while (!mg8Var.m7179k(value, as0.m579a((as0) value, null, null, false, false, false, jd4.m5641b(mc4Var, new Object[0]), 39)));
                    }
                }
                return dc9.f5870a;
            case 1:
                q12 q12Var = (q12) obj3;
                C0649rg c0649rg = q12Var.f28215c;
                byte b3 = this.f42265o;
                sk5 sk5Var = sk5.f32500i;
                if (b3 != 0) {
                    if (b3 == 1) {
                        yy4.m12769w(obj);
                        objMo37c = obj;
                    } else if (b3 == 2) {
                        String str5 = this.f42264n;
                        yy4.m12769w(obj);
                        str = str5;
                        objM1446k = obj;
                        qq7Var2 = (qq7) objM1446k;
                        qo1Var.getClass();
                        b04.m782t(qo1Var);
                        this.f42264n = str;
                        this.f42267q = qq7Var2;
                        this.f42265o = (byte) 3;
                        objMo37c2 = c0649rg.mo37c(this);
                        if (objMo37c2 != ap1Var) {
                            return ap1Var;
                        }
                        qq7Var3 = qq7Var2;
                        str2 = str;
                    } else {
                        if (b3 != 3) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        qq7 qq7Var4 = (qq7) this.f42267q;
                        str2 = this.f42264n;
                        yy4.m12769w(obj);
                        qq7Var3 = qq7Var4;
                        objMo37c2 = obj;
                    }
                    if (z14.m12812k(objMo37c2, str2)) {
                        return qq7Var3;
                    }
                    return new nq7(sk5Var);
                }
                yy4.m12769w(obj);
                this.f42265o = (byte) 1;
                objMo37c = c0649rg.mo37c(this);
                if (objMo37c == ap1Var) {
                    return ap1Var;
                }
                str = (String) objMo37c;
                if (str == null) {
                    return new nq7(sk5Var);
                }
                boolean z2 = this.f42266p;
                this.f42264n = str;
                this.f42265o = (byte) 2;
                objM1446k = q12Var.f28213a.m1446k(str, (Set) obj2, z2, this);
                if (objM1446k == ap1Var) {
                    return ap1Var;
                }
                qq7Var2 = (qq7) objM1446k;
                qo1Var.getClass();
                b04.m782t(qo1Var);
                this.f42264n = str;
                this.f42267q = qq7Var2;
                this.f42265o = (byte) 3;
                objMo37c2 = c0649rg.mo37c(this);
                if (objMo37c2 != ap1Var) {
                    return ap1Var;
                }
                qq7Var3 = qq7Var2;
                str2 = str;
                if (z14.m12812k(objMo37c2, str2)) {
                    return new nq7(sk5Var);
                }
                return qq7Var3;
            default:
                boolean z3 = this.f42266p;
                if (!z3) {
                    yy4.m12769w(obj);
                    this.f42266p = true;
                    Object objM12936q = zg5.m12936q((zg5) this.f42267q, this.f42265o, this.f42264n, (String) obj3, (y73) obj2, null, null, null, false, this, 240);
                    return objM12936q == ap1Var ? ap1Var : objM12936q;
                }
                if (z3) {
                    yy4.m12769w(obj);
                    return obj;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public yr0(zg5 zg5Var, int i, String str, String str2, y73 y73Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f42267q = zg5Var;
        this.f42265o = i;
        this.f42264n = str;
        this.f42268r = str2;
        this.f42269s = y73Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yr0(q12 q12Var, Set set, boolean z, nn1 nn1Var) {
        super(2, nn1Var);
        this.f42268r = q12Var;
        this.f42269s = set;
        this.f42266p = z;
    }
}

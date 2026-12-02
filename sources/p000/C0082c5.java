package p000;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: c5 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0082c5 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f3707m;

    /* JADX INFO: renamed from: n */
    public boolean f3708n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ long f3709o;

    /* JADX INFO: renamed from: p */
    public /* synthetic */ Object f3710p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Object f3711q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0082c5(long j, C0066bp c0066bp, String str, boolean z, nn1 nn1Var) {
        super(2, nn1Var);
        this.f3707m = (byte) 2;
        this.f3709o = j;
        this.f3710p = c0066bp;
        this.f3711q = str;
        this.f3708n = z;
    }

    /* JADX INFO: renamed from: A */
    private final Object m1570A(Object obj) {
        Object value;
        Object obj2 = this.f3711q;
        sx6 sx6Var = (sx6) obj2;
        vx6 vx6Var = (vx6) this.f3710p;
        boolean z = this.f3708n;
        long j = this.f3709o;
        if (!z) {
            yy4.m12769w(obj);
            if (vx6Var.m11153u(sx6Var, j)) {
                vh5 vh5Var = new vh5(vx6Var, (sx6) obj2, this.f3709o, null);
                this.f3708n = true;
                obj = s05.m9501P(10000L, vh5Var, this);
                ap1 ap1Var = ap1.f1423i;
                if (obj == ap1Var) {
                    return ap1Var;
                }
            }
            return dc9.f5870a;
        }
        if (!z) {
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy4.m12769w(obj);
        fx6 fx6Var = (fx6) obj;
        if (fx6Var == null) {
            fx6Var = new fx6(null, null, 7);
        }
        qo1 qo1Var = this.f27540j;
        qo1Var.getClass();
        b04.m782t(qo1Var);
        if (vx6Var.m11153u(sx6Var, j)) {
            mg8 mg8Var = vx6Var.f37791j;
            do {
                value = mg8Var.getValue();
            } while (!mg8Var.m7179k(value, rx6.m9442a((rx6) value, null, fx6Var, null, 5)));
        }
        return dc9.f5870a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x00fb, code lost:
    
        if (r2.f20564h != false) goto L9;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0035 -> B:12:0x0038). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.Object m1571B(java.lang.Object r23) {
        /*
            Method dump skipped, instruction units count: 256
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0082c5.m1571B(java.lang.Object):java.lang.Object");
    }

    /* JADX INFO: renamed from: C */
    private final Object m1572C(Object obj) {
        k47 k47Var = (k47) this.f3710p;
        boolean z = this.f3708n;
        if (!z) {
            yy4.m12769w(obj);
            tz6 tz6Var = k47Var.f17294b;
            this.f3708n = true;
            obj = tz6Var.mo37c(this);
            ap1 ap1Var = ap1.f1423i;
            if (obj == ap1Var) {
                return ap1Var;
            }
        } else {
            if (!z) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
        }
        qq7 qq7Var = (qq7) obj;
        boolean zM6021a = k47Var.m6021a((j47) this.f3711q, this.f3709o);
        mg8 mg8Var = k47Var.f17298f;
        dc9 dc9Var = dc9.f5870a;
        if (!zM6021a) {
            return dc9Var;
        }
        if (qq7Var instanceof pq7) {
            mg8Var.m7181m(null, new l47((af9) ((pq7) qq7Var).f27693a, null, 28));
            return dc9Var;
        }
        if (!(qq7Var instanceof nq7)) {
            fr2.m3615n();
            return null;
        }
        InterfaceC0518ny interfaceC0518ny = ((nq7) qq7Var).f24238a;
        if (z14.m12812k(interfaceC0518ny, sk5.f32500i)) {
            k47Var.m6024d();
            return dc9Var;
        }
        mg8Var.m7181m(null, new l47(null, qr4.m8916s((uk5) interfaceC0518ny, jd4.m5641b(mc4.f21211A7, new Object[0])), 22));
        return dc9Var;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00c3  */
    /* JADX INFO: renamed from: D */
    private final Object m1573D(Object obj) {
        Object objMo5o;
        Object value;
        Object value2;
        Object value3;
        uk5 uk5Var;
        String str = (String) this.f3711q;
        vm7 vm7Var = (vm7) this.f3710p;
        mg8 mg8Var = vm7Var.f37306e;
        boolean z = this.f3708n;
        if (!z) {
            yy4.m12769w(obj);
            zh6 zh6Var = vm7Var.f37303b;
            this.f3708n = true;
            objMo5o = zh6Var.mo5o(str, this);
            ap1 ap1Var = ap1.f1423i;
            if (objMo5o == ap1Var) {
                return ap1Var;
            }
        } else {
            if (!z) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
            objMo5o = obj;
        }
        qq7 qq7Var = (qq7) objMo5o;
        qo1 qo1Var = this.f27540j;
        qo1Var.getClass();
        b04.m782t(qo1Var);
        long j = vm7Var.f37308g;
        long j2 = this.f3709o;
        dc9 dc9Var = dc9.f5870a;
        if (j == j2) {
            if (qq7Var instanceof nq7) {
                do {
                    value3 = mg8Var.getValue();
                    uk5Var = (uk5) ((nq7) qq7Var).f24238a;
                } while (!mg8Var.m7179k(value3, xm7.m12240a((xm7) value3, null, null, null, null, false, false, false, false, false, cr4.m2068d(uk5Var), cr4.m2085v(uk5Var), null, 5103)));
            } else {
                if (!(qq7Var instanceof pq7)) {
                    fr2.m3615n();
                    return null;
                }
                ul6 ul6Var = (ul6) ((pq7) qq7Var).f27693a;
                String str2 = ul6Var.f35863a;
                List list = ul6Var.f35865c;
                if (z14.m12812k(str2, str) && ul6Var.f35864b >= 0) {
                    if (list == null || !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (nl8.m7654p0((String) it.next())) {
                                }
                            } else if (xb1.m12046Y0(list).size() == list.size()) {
                                vm7Var.f37309h = ul6Var;
                                vm7Var.f37310i = wn2.f38991i;
                                vm7Var.f37314m = 0;
                                do {
                                    value2 = mg8Var.getValue();
                                } while (!mg8Var.m7179k(value2, xm7.m12240a((xm7) value2, null, list, list, null, false, false, !list.isEmpty(), false, false, false, null, null, 8105)));
                                vm7Var.m11085a();
                                return dc9Var;
                            }
                        }
                    } else if (xb1.m12046Y0(list).size() == list.size()) {
                        vm7Var.f37309h = ul6Var;
                        vm7Var.f37310i = wn2.f38991i;
                        vm7Var.f37314m = 0;
                        do {
                            value2 = mg8Var.getValue();
                        } while (!mg8Var.m7179k(value2, xm7.m12240a((xm7) value2, null, list, list, null, false, false, !list.isEmpty(), false, false, false, null, null, 8105)));
                        vm7Var.m11085a();
                        return dc9Var;
                    }
                }
                do {
                    value = mg8Var.getValue();
                } while (!mg8Var.m7179k(value, xm7.m12240a((xm7) value, null, null, null, null, false, false, false, false, false, false, jd4.m5641b(mc4.f21476S2, new Object[0]), null, 6127)));
            }
        }
        return dc9Var;
    }

    /* JADX INFO: renamed from: y */
    private final Object m1574y(Object obj) {
        Object objMo5o;
        Object value;
        fm6 fm6Var;
        Object value2;
        fm6 fm6Var2;
        Map map;
        Object value3;
        fm6 fm6Var3;
        ArrayList arrayList;
        String str = (String) this.f3711q;
        em6 em6Var = (em6) this.f3710p;
        boolean z = this.f3708n;
        if (!z) {
            yy4.m12769w(obj);
            zh6 zh6Var = em6Var.f7992j;
            this.f3708n = true;
            objMo5o = zh6Var.mo5o(str, this);
            ap1 ap1Var = ap1.f1423i;
            if (objMo5o == ap1Var) {
                return ap1Var;
            }
        } else {
            if (!z) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
            objMo5o = obj;
        }
        qq7 qq7Var = (qq7) objMo5o;
        qo1 qo1Var = this.f27540j;
        qo1Var.getClass();
        b04.m782t(qo1Var);
        boolean zM3020a = em6Var.m3020a(this.f3709o);
        mg8 mg8Var = em6Var.f7993k;
        dc9 dc9Var = dc9.f5870a;
        if (zM3020a) {
            do {
                value = mg8Var.getValue();
                fm6Var = (fm6) value;
            } while (!mg8Var.m7179k(value, fm6.m3580c(fm6Var, null, null, null, false, false, null, null, null, false, null, i15.m4845o(fm6Var.f9613m, str), null, null, 28671)));
            if (qq7Var instanceof pq7) {
                do {
                    value3 = mg8Var.getValue();
                    fm6Var3 = (fm6) value3;
                    List list = fm6Var3.f9612l;
                    arrayList = new ArrayList();
                    for (Object obj2 : list) {
                        if (!z14.m12812k(((d16) obj2).f5358a, str)) {
                            arrayList.add(obj2);
                        }
                    }
                } while (!mg8Var.m7179k(value3, fm6.m3580c(fm6Var3, null, null, null, false, false, null, null, null, false, arrayList, null, null, s05.m9523v(str, fm6Var3.f9615o), 14335)));
            } else {
                if (!(qq7Var instanceof nq7)) {
                    fr2.m3615n();
                    return null;
                }
                InterfaceC0518ny interfaceC0518ny = ((nq7) qq7Var).f24238a;
                if (z14.m12812k(interfaceC0518ny, sk5.f32500i)) {
                    em6Var.m3026g();
                    return dc9Var;
                }
                String strM12585o = yb4.m12585o((uk5) interfaceC0518ny, jd4.m5641b(mc4.f21744k1, new Object[0]));
                do {
                    value2 = mg8Var.getValue();
                    fm6Var2 = (fm6) value2;
                    Map map2 = fm6Var2.f9615o;
                    map2.getClass();
                    if (map2.isEmpty()) {
                        Map mapSingletonMap = Collections.singletonMap(str, strM12585o);
                        mapSingletonMap.getClass();
                        map = mapSingletonMap;
                    } else {
                        LinkedHashMap linkedHashMap = new LinkedHashMap(map2);
                        linkedHashMap.put(str, strM12585o);
                        map = linkedHashMap;
                    }
                } while (!mg8Var.m7179k(value2, fm6.m3580c(fm6Var2, null, null, null, false, false, null, null, null, false, null, null, null, map, 16383)));
                if ((interfaceC0518ny instanceof pk5) && zl5.m13005E(new Integer(403), new Integer(404), new Integer(409)).contains(new Integer(((pk5) interfaceC0518ny).f27406i))) {
                    em6Var.m3025f();
                }
            }
        }
        return dc9Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f3707m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return ((C0082c5) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 1:
                return ((C0082c5) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 2:
                ((C0082c5) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            case 3:
                return ((C0082c5) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 4:
                return ((C0082c5) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return ((C0082c5) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return ((C0082c5) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ((C0082c5) mo6u((nn1) obj2, (te5) obj)).mo7w(dc9Var);
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return ((C0082c5) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 9:
                return ((C0082c5) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 10:
                return ((C0082c5) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 11:
                return ((C0082c5) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 12:
                return ((C0082c5) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 13:
                return ((C0082c5) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 14:
                return ((C0082c5) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 15:
                return ((C0082c5) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 16:
                return ((C0082c5) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 17:
                return ((C0082c5) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 18:
                return ((C0082c5) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 19:
                return ((C0082c5) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 20:
                return ((C0082c5) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 21:
                return ((C0082c5) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 22:
                return ((C0082c5) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 23:
                return ((C0082c5) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 24:
                return ((C0082c5) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            default:
                return ((C0082c5) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f3707m;
        Object obj2 = this.f3711q;
        switch (b) {
            case 0:
                return new C0082c5((C0194f5) this.f3710p, this.f3709o, (C0859x4) obj2, nn1Var, (byte) 0);
            case 1:
                return new C0082c5((C0795ve) this.f3710p, (String) obj2, this.f3709o, nn1Var, (byte) 1);
            case 2:
                boolean z = this.f3708n;
                return new C0082c5(this.f3709o, (C0066bp) this.f3710p, (String) obj2, z, nn1Var);
            case 3:
                return new C0082c5((y60) this.f3710p, this.f3709o, (i10) obj2, nn1Var, (byte) 3);
            case 4:
                return new C0082c5((C0133dh) this.f3710p, this.f3711q, this.f3709o, nn1Var, (byte) 4);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return new C0082c5((u52) this.f3710p, (t52) obj2, this.f3709o, nn1Var, (byte) 5);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                C0082c5 c0082c5 = new C0082c5((fd2) obj2, this.f3709o, nn1Var);
                c0082c5.f3710p = obj;
                return c0082c5;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                C0082c5 c0082c6 = new C0082c5((s58) obj2, this.f3708n, this.f3709o, nn1Var);
                c0082c6.f3710p = obj;
                return c0082c6;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return new C0082c5((x63) this.f3710p, (r96) obj2, this.f3709o, nn1Var, (byte) 8);
            case 9:
                return new C0082c5((x63) this.f3710p, (Integer) obj2, this.f3709o, nn1Var, (byte) 9);
            case 10:
                return new C0082c5((ya3) this.f3710p, this.f3709o, (ua3) obj2, nn1Var, (byte) 10);
            case 11:
                return new C0082c5((ej3) this.f3710p, this.f3709o, (String) obj2, nn1Var, (byte) 11);
            case 12:
                return new C0082c5((n83) this.f3710p, (t07) obj2, this.f3709o, nn1Var, (byte) 12);
            case 13:
                return new C0082c5((qw3) this.f3710p, (nw3) obj2, this.f3709o, nn1Var, (byte) 13);
            case 14:
                return new C0082c5((y24) this.f3710p, (z24) obj2, this.f3709o, nn1Var, (byte) 14);
            case 15:
                return new C0082c5((C0715t8) this.f3710p, this.f3709o, (ir4) obj2, nn1Var, (byte) 15);
            case 16:
                return new C0082c5((hq5) this.f3710p, (fq5) obj2, this.f3709o, nn1Var, (byte) 16);
            case 17:
                return new C0082c5((l86) this.f3710p, this.f3709o, (e86) obj2, nn1Var, (byte) 17);
            case 18:
                return new C0082c5((n83) this.f3710p, (kd6) obj2, this.f3709o, nn1Var, (byte) 18);
            case 19:
                return new C0082c5((bj6) this.f3710p, (ni6) obj2, this.f3709o, nn1Var, (byte) 19);
            case 20:
                return new C0082c5((em6) this.f3710p, (String) obj2, this.f3709o, nn1Var, (byte) 20);
            case 21:
                return new C0082c5((vx6) this.f3710p, (sx6) obj2, this.f3709o, nn1Var, (byte) 21);
            case 22:
                return new C0082c5((ly6) this.f3710p, (t07) obj2, this.f3709o, nn1Var, (byte) 22);
            case 23:
                return new C0082c5((k47) this.f3710p, (j47) obj2, this.f3709o, nn1Var, (byte) 23);
            case 24:
                return new C0082c5((vm7) this.f3710p, (String) obj2, this.f3709o, nn1Var, (byte) 24);
            default:
                return new C0082c5((kb8) this.f3710p, this.f3709o, (mb8) obj2, nn1Var, (byte) 25);
        }
    }

    /* JADX WARN: Code duplicated, block: B:117:0x0228  */
    /* JADX WARN: Code duplicated, block: B:261:0x0530  */
    /* JADX WARN: Code duplicated, block: B:269:0x0543  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        Object value;
        Object objM11005c;
        Object value2;
        Object value3;
        Object value4;
        Object objMo37c;
        Object objMo5o;
        j39 j39Var;
        String str;
        Object value5;
        Object value6;
        Object objMo37c2;
        za3 za3Var;
        Object objM2947f;
        Object value7;
        Long l;
        Object value8;
        Object objMo5o2;
        Object value9;
        Object value10;
        qq7 nq7Var;
        Object objMo37c3;
        Object objM8474b;
        byte b = this.f3707m;
        sk5 sk5Var = sk5.f32500i;
        boolean z = false;
        qo1 qo1Var = this.f27540j;
        long j = this.f3709o;
        ap1 ap1Var = ap1.f1423i;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f3711q;
        switch (b) {
            case 0:
                boolean z2 = this.f3708n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                C0194f5 c0194f5 = (C0194f5) this.f3710p;
                mg8 mg8Var = (mg8) c0194f5.f8828k;
                C0046b5 c0046b5 = new C0046b5(c0194f5, this.f3709o, (C0859x4) obj2, (nn1) null, (byte) 0);
                this.f3708n = true;
                Object objM6768u = ld0.m6768u(mg8Var, c0046b5, this);
                return objM6768u == ap1Var ? ap1Var : objM6768u;
            case 1:
                String str2 = (String) obj2;
                C0795ve c0795ve = (C0795ve) this.f3710p;
                boolean z3 = this.f3708n;
                try {
                    if (!z3) {
                        yy4.m12769w(obj);
                        this.f3708n = true;
                        objM11005c = c0795ve.m11005c(str2, j, this);
                        if (objM11005c == ap1Var) {
                            return ap1Var;
                        }
                    } else {
                        if (!z3) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        yy4.m12769w(obj);
                        objM11005c = obj;
                    }
                    ((Boolean) objM11005c).getClass();
                    if (c0795ve.m11003a(j, str2)) {
                        mg8 mg8Var2 = c0795ve.f36939f;
                        do {
                            value2 = mg8Var2.getValue();
                        } while (!mg8Var2.m7179k(value2, C0943ze.m12920a((C0943ze) value2, null, null, null, false, false, false, false, null, false, false, false, 4063)));
                    }
                    return dc9Var;
                } catch (Throwable th) {
                    if (c0795ve.m11003a(j, str2)) {
                        mg8 mg8Var3 = c0795ve.f36939f;
                        do {
                            value = mg8Var3.getValue();
                        } while (!mg8Var3.m7179k(value, C0943ze.m12920a((C0943ze) value, null, null, null, false, false, false, false, null, false, false, false, 4063)));
                    }
                    throw th;
                }
            case 2:
                yy4.m12769w(obj);
                C0066bp c0066bp = (C0066bp) this.f3710p;
                long j2 = c0066bp.f3056g;
                long j3 = this.f3709o;
                if (j3 >= j2) {
                    c0066bp.f3056g = j3;
                    String str3 = (String) obj2;
                    if (str3 == null || !this.f3708n) {
                        c0066bp.f3055f = false;
                    }
                    C0288hp c0288hp = c0066bp.f3057h;
                    e65.m2776G((zo1) c0288hp.f13139b, null, null, new C0792vb(c0288hp, str3, j3, this.f3708n, null), 3);
                }
                return dc9Var;
            case 3:
                y60 y60Var = (y60) this.f3710p;
                mg8 mg8Var4 = y60Var.f41396d;
                boolean z4 = this.f3708n;
                try {
                    if (!z4) {
                        yy4.m12769w(obj);
                        if (y60Var.m12450v(j)) {
                            this.f3708n = true;
                            if (y60Var.f41401i.mo3251b(this, (i10) obj2) == ap1Var) {
                                return ap1Var;
                            }
                        }
                    } else {
                        if (!z4) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        yy4.m12769w(obj);
                    }
                    if (y60Var.m12450v(j)) {
                        do {
                            value4 = mg8Var4.getValue();
                        } while (!mg8Var4.m7179k(value4, n60.m7419a((n60) value4, null, null, null, false, null, null, false, null, false, false, null, 0L, false, 8191)));
                    }
                    return dc9Var;
                } catch (Throwable th2) {
                    if (y60Var.m12450v(j)) {
                        do {
                            value3 = mg8Var4.getValue();
                        } while (!mg8Var4.m7179k(value3, n60.m7419a((n60) value3, null, null, null, false, null, null, false, null, false, false, null, 0L, false, 8191)));
                    }
                    throw th2;
                }
            case 4:
                C0133dh c0133dh = (C0133dh) this.f3710p;
                boolean z5 = this.f3708n;
                if (!z5) {
                    yy4.m12769w(obj);
                    qo1Var.getClass();
                    b04.m782t(qo1Var);
                    c0133dh.f6151a.m7914j(j, obj2);
                    b61 b61Var = new b61(new C0092cf(c0133dh, null, (byte) 2), tn2.f34412i, -2, v01.f36342i);
                    s10 s10Var = new s10(c0133dh, obj2, (byte) 2);
                    this.f3708n = true;
                    if (b61Var.mo418a(s10Var, this) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z5) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                u52 u52Var = (u52) this.f3710p;
                boolean z6 = this.f3708n;
                if (!z6) {
                    yy4.m12769w(obj);
                    w52 w52Var = u52Var.f35112b;
                    this.f3708n = true;
                    objMo37c = w52Var.mo37c(this);
                    if (objMo37c == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z6) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                    objMo37c = obj;
                }
                qq7 qq7Var = (qq7) objMo37c;
                if (u52Var.m10607a((t52) obj2, j)) {
                    u52Var.m10612f(qq7Var);
                }
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                boolean z7 = this.f3708n;
                if (!z7) {
                    yy4.m12769w(obj);
                    zo1 zo1Var = (zo1) this.f3710p;
                    n83 n83Var = ((fd2) obj2).f9224T;
                    nq5 nq5Var = new nq5(j);
                    this.f3708n = true;
                    if (n83Var.mo25g(zo1Var, nq5Var, this) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z7) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                te5 te5Var = (te5) this.f3710p;
                yy4.m12769w(obj);
                s58 s58Var = (s58) obj2;
                fv6 fv6Var = (fv6) s58Var.f31636k;
                String str4 = (String) s58Var.f31635j;
                te5Var.getClass();
                te5Var.m10262f(fv6Var, str4);
                fv6 fv6Var2 = (fv6) s58Var.f31637l;
                boolean z8 = this.f3708n;
                long j4 = 0;
                if (!z8) {
                    if (j < 0) {
                        j = 0;
                    }
                    j4 = j;
                }
                te5Var.m10262f(fv6Var2, new Long(j4));
                if (z8) {
                    te5Var.m10262f((fv6) s58Var.f31638m, Boolean.TRUE);
                }
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                r96 r96Var = (r96) obj2;
                x63 x63Var = (x63) this.f3710p;
                mg8 mg8Var5 = x63Var.f39809k;
                boolean z9 = this.f3708n;
                if (!z9) {
                    yy4.m12769w(obj);
                    m83 m83Var = x63Var.f39806h;
                    String str5 = r96Var.f30179a;
                    this.f3708n = true;
                    objMo5o = m83Var.mo5o(str5, this);
                    if (objMo5o == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z9) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                    objMo5o = obj;
                }
                qq7 qq7Var2 = (qq7) objMo5o;
                qo1Var.getClass();
                b04.m782t(qo1Var);
                if (x63Var.f39820v && j == x63Var.f39817s && z14.m12812k(x63Var.f39818t, r96Var) && (j39Var = ((i73) mg8Var5.getValue()).f13937a) != null && (str = j39Var.f15651a) != null && (!nl8.m7654p0(str))) {
                    do {
                        value5 = mg8Var5.getValue();
                    } while (!mg8Var5.m7179k(value5, i73.m4897a((i73) value5, null, null, false, null, false, false, null, (qq7Var2 instanceof pq7) && !((Boolean) ((pq7) qq7Var2).f27693a).booleanValue(), false, false, null, null, 0L, false, false, false, null, 130943)));
                }
                return dc9Var;
            case 9:
                x63 x63Var2 = (x63) this.f3710p;
                mg8 mg8Var6 = x63Var2.f39809k;
                boolean z10 = this.f3708n;
                if (!z10) {
                    yy4.m12769w(obj);
                    m83 m83Var2 = x63Var2.f39808j;
                    Long l2 = new Long(((long) ((Integer) obj2).intValue()) * 60000);
                    this.f3708n = true;
                    if (m83Var2.mo5o(l2, this) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z10) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                qo1Var.getClass();
                b04.m782t(qo1Var);
                if (j == x63Var2.f39816r && ((i73) mg8Var6.getValue()).f13937a != null) {
                    x63Var2.f39807i.mo240b();
                    do {
                        value6 = mg8Var6.getValue();
                    } while (!mg8Var6.m7179k(value6, i73.m4897a((i73) value6, null, null, false, null, false, false, null, false, false, false, null, null, 0L, false, false, false, null, 129023)));
                }
                return dc9Var;
            case 10:
                ua3 ua3Var = (ua3) obj2;
                ya3 ya3Var = (ya3) this.f3710p;
                boolean z11 = this.f3708n;
                if (!z11) {
                    yy4.m12769w(obj);
                    C0887xw c0887xw = ya3Var.f41602d;
                    this.f3708n = true;
                    objMo37c2 = c0887xw.mo37c(this);
                    if (objMo37c2 == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z11) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                    objMo37c2 = obj;
                }
                qq7 qq7Var3 = (qq7) objMo37c2;
                qo1Var.getClass();
                b04.m782t(qo1Var);
                boolean zM12559a = ya3Var.m12559a(j);
                mg8 mg8Var7 = ya3Var.f41603e;
                if (zM12559a && (qq7Var3 instanceof pq7) && (za3Var = (za3) mg8Var7.getValue()) != null) {
                    C0561p3 c0561p3 = (C0561p3) ((pq7) qq7Var3).f27693a;
                    ua3 ua3Var2 = za3Var.f43067a;
                    String str6 = ua3Var.f35336d;
                    if (nl8.m7654p0(str6)) {
                        str6 = null;
                    }
                    if (str6 == null) {
                        str6 = c0561p3.f26706a;
                        if (nl8.m7654p0(str6)) {
                            str6 = null;
                        }
                        if (str6 == null) {
                            str6 = c0561p3.f26707b;
                        }
                    }
                    String str7 = str6;
                    String str8 = ua3Var.f35337e;
                    if (str8 == null) {
                        str8 = c0561p3.f26709d;
                    } else {
                        if (nl8.m7654p0(str8)) {
                            str8 = null;
                        }
                        if (str8 == null) {
                            str8 = c0561p3.f26709d;
                        }
                    }
                    String str9 = str8;
                    String str10 = ua3Var.f35338f;
                    if (str10 == null) {
                        str10 = c0561p3.f26716k;
                    } else {
                        if (nl8.m7654p0(str10)) {
                            str10 = null;
                        }
                        if (str10 == null) {
                            str10 = c0561p3.f26716k;
                        }
                    }
                    String str11 = str10;
                    ab3 ab3Var = ua3Var2.f35333a;
                    b45 b45Var = ua3Var2.f35334b;
                    String str12 = ua3Var2.f35335c;
                    ab3Var.getClass();
                    str7.getClass();
                    za3 za3VarM12905a = za3.m12905a(za3Var, new ua3(ab3Var, b45Var, str12, str7, str9, str11), null, false, null, 14);
                    mg8Var7.getClass();
                    mg8Var7.m7181m(null, za3VarM12905a);
                }
                return dc9Var;
            case 11:
                String str13 = (String) obj2;
                ej3 ej3Var = (ej3) this.f3710p;
                mg8 mg8Var8 = ej3Var.f7829t;
                boolean z12 = this.f3708n;
                if (z12) {
                    if (z12) {
                        yy4.m12769w(obj);
                        objM2947f = obj;
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                zi3 zi3Var = new zi3(j, ej3Var, str13);
                y73 y73Var = ej3Var.f7818i;
                this.f3708n = true;
                objM2947f = ej3Var.m2947f(zi3Var, y73Var, this);
                if (objM2947f == ap1Var) {
                    return ap1Var;
                }
                qq7 qq7Var4 = (qq7) objM2947f;
                if (j == ej3Var.f7794B && z14.m12812k(ej3Var.f7812c.mo240b(), str13)) {
                    if (qq7Var4 instanceof pq7) {
                        ng3 ng3Var = (ng3) ej3Var.f7821l.mo240b();
                        if (ng3Var == null || (l = ng3Var.f23785d) == null) {
                            l = new Long(ej3Var.m2948g());
                        }
                        ej3Var.f7804L = l;
                        do {
                            value8 = mg8Var8.getValue();
                        } while (!mg8Var8.m7179k(value8, hj3.m4570a((hj3) value8, null, null, null, ((vf7) ((pq7) qq7Var4).f27693a).f37008a, false, false, false, false, false, null, null, null, null, 28127)));
                    } else {
                        if (!(qq7Var4 instanceof nq7)) {
                            fr2.m3615n();
                            return null;
                        }
                        uk5 uk5Var = (uk5) ((nq7) qq7Var4).f24238a;
                        if (z14.m12812k(uk5Var, qk5.f28926i) && ej3Var.f7804L == null) {
                            z = true;
                        }
                        ej3Var.f7809Q = z;
                        if (uk5Var instanceof pk5) {
                            pk5 pk5Var = (pk5) uk5Var;
                            if (pk5Var.f27406i == 429) {
                                Long l3 = pk5Var.f27408k;
                                long jLongValue = l3 != null ? l3.longValue() : 1000L;
                                ej3Var.f7802J = ej3Var.m2944b(jLongValue >= 1000 ? jLongValue : 1000L);
                            }
                        }
                        String strM11798t = x11.m11798t(uk5Var, ((Boolean) ej3Var.f7828s.mo240b()).booleanValue());
                        do {
                            value7 = mg8Var8.getValue();
                        } while (!mg8Var8.m7179k(value7, hj3.m4570a((hj3) value7, null, null, null, null, false, false, false, false, false, null, strM11798t, null, null, 28159)));
                    }
                }
                return dc9Var;
            case 12:
                boolean z13 = this.f3708n;
                if (!z13) {
                    yy4.m12769w(obj);
                    Long l4 = new Long(j);
                    this.f3708n = true;
                    if (((n83) this.f3710p).mo25g((t07) obj2, l4, this) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z13) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                return dc9Var;
            case 13:
                qw3 qw3Var = (qw3) this.f3710p;
                g00 g00Var = (g00) qw3Var.f29462w;
                boolean z14 = this.f3708n;
                if (!z14) {
                    yy4.m12769w(obj);
                    this.f3708n = true;
                    if (C0860x5.m11865s(250L, this) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z14) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                if (qw3Var.m8972a((nw3) obj2, j)) {
                    qw3Var.f29448i = null;
                    if (!g00Var.isEmpty()) {
                        qw3Var.m8989r((AbstractC0704sy) g00Var.removeFirst());
                    }
                }
                return dc9Var;
            case 14:
                y24 y24Var = (y24) this.f3710p;
                boolean z15 = this.f3708n;
                if (z15) {
                    if (z15) {
                        yy4.m12769w(obj);
                        objMo5o2 = obj;
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                d54 d54Var = y24Var.f41201k;
                String str14 = ((z24) obj2).f42740a;
                this.f3708n = true;
                objMo5o2 = d54Var.mo5o(str14, this);
                if (objMo5o2 == ap1Var) {
                    return ap1Var;
                }
                qq7 qq7Var5 = (qq7) objMo5o2;
                qo1Var.getClass();
                b04.m782t(qo1Var);
                boolean zM12399a = y24Var.m12399a(j);
                mg8 mg8Var9 = y24Var.f41202l;
                if (zM12399a) {
                    if (qq7Var5 instanceof pq7) {
                        do {
                            value10 = mg8Var9.getValue();
                        } while (!mg8Var9.m7179k(value10, z24.m12867b((z24) value10, null, null, null, null, null, null, null, false, false, false, false, null, null, null, null, null, null, false, ((xk6) ((pq7) qq7Var5).f27693a).f40520a, null, 2621439)));
                    } else {
                        if (!(qq7Var5 instanceof nq7)) {
                            fr2.m3615n();
                            return null;
                        }
                        InterfaceC0518ny interfaceC0518ny = ((nq7) qq7Var5).f24238a;
                        if (z14.m12812k(interfaceC0518ny, sk5Var)) {
                            y24Var.m12407i();
                        } else {
                            do {
                                value9 = mg8Var9.getValue();
                            } while (!mg8Var9.m7179k(value9, z24.m12867b((z24) value9, null, null, null, null, null, null, null, false, false, false, false, null, null, null, null, null, null, false, null, yb4.m12585o((uk5) interfaceC0518ny, jd4.m5641b(mc4.f21430P1, new Object[0])), 1572863)));
                        }
                    }
                }
                return dc9Var;
            case 15:
                boolean z16 = this.f3708n;
                if (z16) {
                    if (z16) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                se7 se7Var = ((C0715t8) this.f3710p).f33520u;
                C0418l8 c0418l8 = new C0418l8(j, null, (byte) 2);
                hr4 hr4Var = new hr4((ir4) obj2, (byte) 1);
                this.f3708n = true;
                se7Var.mo418a(new C0166ee((Serializable) new xj7(), (fx2) hr4Var, (Object) c0418l8, (byte) 7), this);
                return ap1Var;
            case 16:
                hq5 hq5Var = (hq5) this.f3710p;
                mg8 mg8Var10 = hq5Var.f13211f;
                boolean z17 = this.f3708n;
                try {
                    try {
                        if (!z17) {
                            yy4.m12769w(obj);
                            v84 v84Var = hq5Var.f13207b;
                            this.f3708n = true;
                            objMo37c3 = v84Var.mo37c(this);
                            if (objMo37c3 == ap1Var) {
                                return ap1Var;
                            }
                        } else {
                            if (!z17) {
                                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            yy4.m12769w(obj);
                            objMo37c3 = obj;
                        }
                        nq7Var = (qq7) objMo37c3;
                        break;
                    } catch (CancellationException e) {
                        throw e;
                    } catch (Exception e2) {
                        nq7Var = new nq7(new tk5(e2));
                    }
                    qo1Var.getClass();
                    b04.m782t(qo1Var);
                    fq5 fq5Var = (fq5) obj2;
                    if (!hq5Var.f13215j && hq5Var.f13214i && hq5Var.f13216k == j && z14.m12812k(hq5Var.m4659b(), fq5Var) && z14.m12812k(hq5Var.f13213h, fq5Var)) {
                        if (nq7Var instanceof pq7) {
                            hq5Var.f13220o = hq5Var.f13219n;
                            mg8Var10.m7181m(null, iq5.m5237a((iq5) mg8Var10.getValue(), ((dq5) ((pq7) nq7Var).f27693a).f6512a, ((dq5) ((pq7) nq7Var).f27693a).f6513b, false, null, null, null, null, 112));
                        } else {
                            if (!(nq7Var instanceof nq7)) {
                                throw new sf1();
                            }
                            iq5 iq5Var = z14.m12812k(((nq7) nq7Var).f24238a, sk5Var) ? new iq5(119, (uk5) ((nq7) nq7Var).f24238a) : iq5.m5237a((iq5) mg8Var10.getValue(), null, null, false, (uk5) ((nq7) nq7Var).f24238a, null, null, null, 115);
                            mg8Var10.getClass();
                            mg8Var10.m7181m(null, iq5Var);
                        }
                        if (hq5Var.f13216k == j) {
                            hq5Var.f13217l = null;
                        }
                    } else if (hq5Var.f13216k == j) {
                        hq5Var.f13217l = null;
                    }
                    return dc9Var;
                } catch (Throwable th3) {
                    if (hq5Var.f13216k == j) {
                        hq5Var.f13217l = null;
                    }
                    throw th3;
                }
            case 17:
                ko3 ko3Var = ko3.f18367w;
                l86 l86Var = (l86) this.f3710p;
                boolean z18 = this.f3708n;
                try {
                    if (!z18) {
                        yy4.m12769w(obj);
                        m83 m83Var3 = l86Var.f19365h;
                        Long l5 = new Long(j);
                        this.f3708n = true;
                        if (m83Var3.mo5o(l5, this) == ap1Var) {
                            return ap1Var;
                        }
                    } else {
                        if (!z18) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        yy4.m12769w(obj);
                    }
                    qo1Var.getClass();
                    b04.m782t(qo1Var);
                    if (((Boolean) ((e86) obj2).mo240b()).booleanValue() && l86Var.f19384q0 && ((sa6) l86Var.f19399y.f32186i.getValue()).f32009c == xa6.f40020m) {
                        l86Var.f19342V = null;
                        l86.m6604e0(l86Var, true, 2);
                        break;
                    }
                    if (l86Var.f19342V == qo1Var.mo89O(ko3Var)) {
                        l86Var.f19342V = null;
                    }
                    return dc9Var;
                } catch (Throwable th4) {
                    xf8 xf8Var = l86Var.f19342V;
                    qo1Var.getClass();
                    if (xf8Var == qo1Var.mo89O(ko3Var)) {
                        l86Var.f19342V = null;
                    }
                    throw th4;
                }
            case 18:
                boolean z19 = this.f3708n;
                if (!z19) {
                    yy4.m12769w(obj);
                    Long l6 = new Long(j);
                    this.f3708n = true;
                    if (((n83) this.f3710p).mo25g((kd6) obj2, l6, this) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z19) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                return dc9Var;
            case 19:
                ni6 ni6Var = (ni6) obj2;
                bj6 bj6Var = (bj6) this.f3710p;
                boolean z20 = this.f3708n;
                try {
                    if (!z20) {
                        yy4.m12769w(obj);
                        qi6 qi6Var = new qi6(j, bj6Var, (byte) 2);
                        this.f3708n = true;
                        Object objM1205o = bj6Var.m1205o(ni6Var, qi6Var, this);
                        bj6Var = objM1205o;
                        if (objM1205o == ap1Var) {
                            return ap1Var;
                        }
                    } else {
                        if (!z20) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        yy4.m12769w(obj);
                        bj6Var = bj6Var;
                    }
                    break;
                } catch (CancellationException e3) {
                    throw e3;
                } catch (Exception unused) {
                    if (bj6Var.m1192a(ni6Var) && j == bj6Var.f2730B) {
                        bj6Var.m1199i(jd4.m5641b(mc4.f21731j3, new Object[0]));
                    }
                }
                return dc9Var;
            case 20:
                return m1574y(obj);
            case 21:
                return m1570A(obj);
            case 22:
                return m1571B(obj);
            case 23:
                return m1572C(obj);
            case 24:
                return m1573D(obj);
            default:
                mb8 mb8Var = (mb8) obj2;
                kb8 kb8Var = (kb8) this.f3710p;
                boolean z21 = this.f3708n;
                if (!z21) {
                    yy4.m12769w(obj);
                    C0585pr c0585pr = kb8Var.f17572a;
                    x04 x04Var = new x04(j);
                    k99 k99Var = mb8Var.f21160w;
                    this.f3708n = true;
                    objM8474b = C0585pr.m8474b(c0585pr, x04Var, k99Var, null, null, this, 12);
                    if (objM8474b == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z21) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                    objM8474b = obj;
                }
                EnumC0033at enumC0033at = ((C0108ct) objM8474b).f5064b;
                return dc9Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0082c5(fd2 fd2Var, long j, nn1 nn1Var) {
        super(2, nn1Var);
        this.f3707m = (byte) 6;
        this.f3711q = fd2Var;
        this.f3709o = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0082c5(s58 s58Var, boolean z, long j, nn1 nn1Var) {
        super(2, nn1Var);
        this.f3707m = (byte) 7;
        this.f3711q = s58Var;
        this.f3708n = z;
        this.f3709o = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0082c5(Object obj, long j, Object obj2, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f3707m = b;
        this.f3710p = obj;
        this.f3709o = j;
        this.f3711q = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0082c5(Object obj, Object obj2, long j, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f3707m = b;
        this.f3710p = obj;
        this.f3711q = obj2;
        this.f3709o = j;
    }
}

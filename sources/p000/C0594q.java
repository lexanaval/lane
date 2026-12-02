package p000;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.security.Key;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;

/* JADX INFO: renamed from: q */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0594q extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f28173m;

    /* JADX INFO: renamed from: n */
    public boolean f28174n;

    /* JADX INFO: renamed from: o */
    public Object f28175o;

    /* JADX INFO: renamed from: p */
    public Object f28176p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Object f28177q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0594q(Object obj, Object obj2, Object obj3, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f28173m = b;
        this.f28175o = obj;
        this.f28176p = obj2;
        this.f28177q = obj3;
    }

    /* JADX INFO: renamed from: A */
    private final Object m8583A(Object obj) {
        Object objMo5o;
        Object value;
        rn0 rn0Var;
        Map mapM9527z;
        kl0 kl0Var;
        Map map;
        String str = (String) this.f28176p;
        qn0 qn0Var = (qn0) this.f28175o;
        mg8 mg8Var = qn0Var.f29045l;
        boolean z = this.f28174n;
        if (!z) {
            yy4.m12769w(obj);
            C0308i8 c0308i8 = qn0Var.f29041h;
            this.f28174n = true;
            objMo5o = c0308i8.mo5o(str, this);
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
        ox5 ox5Var = (ox5) objMo5o;
        kl0 kl0Var2 = (kl0) ox5Var.f26456i;
        Map map2 = (Map) ox5Var.f26457j;
        qo1 qo1Var = this.f27540j;
        qo1Var.getClass();
        b04.m782t(qo1Var);
        if (z14.m12812k(qn0Var.f29035b.f32186i.getValue(), (t07) this.f28177q) && z14.m12812k(((rn0) mg8Var.getValue()).f30777a, str)) {
            do {
                value = mg8Var.getValue();
                rn0Var = (rn0) value;
                boolean z2 = (map2.isEmpty() || rn0Var.f30791o.containsKey(str)) ? false : true;
                kl0 kl0Var3 = rn0Var.f30779c;
                mapM9527z = rn0Var.f30790n;
                kl0Var = kl0Var3 == null ? kl0Var2 : kl0Var3;
                map = rn0Var.f30791o;
                if (z2) {
                    List listM12040T0 = xb1.m12040T0(map2.values());
                    map.getClass();
                    if (map.isEmpty()) {
                        Map mapSingletonMap = Collections.singletonMap(str, listM12040T0);
                        mapSingletonMap.getClass();
                        map = mapSingletonMap;
                    } else {
                        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
                        linkedHashMap.put(str, listM12040T0);
                        map = linkedHashMap;
                    }
                    mapM9527z = s05.m9527z(map2, mapM9527z);
                }
            } while (!mg8Var.m7179k(value, rn0.m9332a(rn0Var, 0L, kl0Var, null, null, null, null, null, false, false, false, false, null, mapM9527z, map, null, 40955)));
        }
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: B */
    private final Object m8584B(Object obj) {
        String str = (String) this.f28175o;
        boolean z = this.f28174n;
        if (z) {
            if (z) {
                yy4.m12769w(obj);
                return obj;
            }
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy4.m12769w(obj);
        zt0 zt0Var = (zt0) this.f28176p;
        q12 q12Var = (q12) this.f28177q;
        this.f28175o = null;
        this.f28174n = true;
        Object objM13139s = zt0Var.m13139s(new at0(zt0Var, str, q12Var, null), this);
        ap1 ap1Var = ap1.f1423i;
        return objM13139s == ap1Var ? ap1Var : objM13139s;
    }

    /* JADX INFO: renamed from: C */
    private final Object m8585C(Object obj) {
        boolean z = this.f28174n;
        if (!z) {
            yy4.m12769w(obj);
            se7 se7Var = ((zt0) this.f28175o).f43876b;
            yt0 yt0Var = new yt0((t07) this.f28177q, null, (byte) 0);
            this.f28174n = true;
            Object objM6768u = ld0.m6768u(se7Var, yt0Var, this);
            ap1 ap1Var = ap1.f1423i;
            if (objM6768u == ap1Var) {
                return ap1Var;
            }
        } else {
            if (!z) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
        }
        ((z22) this.f28176p).mo895i(null);
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: D */
    private final Object m8586D(Object obj) {
        uz2 uz2Var = (uz2) this.f28175o;
        o09 o09Var = (o09) this.f28177q;
        ef5 ef5Var = (ef5) this.f28176p;
        boolean z = this.f28174n;
        if (!z) {
            yy4.m12769w(obj);
            if (uz2Var.m10836b()) {
                ef5Var.setValue(Boolean.TRUE);
                this.f28174n = true;
                Object objM7791c = o09Var.m7791c(nf5.f23755k, this);
                ap1 ap1Var = ap1.f1423i;
                if (objM7791c == ap1Var) {
                    return ap1Var;
                }
            }
        } else {
            if (!z) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
        }
        if (((Boolean) ef5Var.getValue()).booleanValue() && o09Var.m7790b() && !uz2Var.m10836b()) {
            ef5Var.setValue(Boolean.FALSE);
            o09Var.m7789a();
        }
        return dc9.f5870a;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00d7  */
    /* JADX INFO: renamed from: E */
    private final Object m8587E(Object obj) {
        Object objM10086t;
        h01 h01Var = (h01) this.f28175o;
        boolean z = this.f28174n;
        dc9 dc9Var = dc9.f5870a;
        if (z) {
            if (z) {
                yy4.m12769w(obj);
                return dc9Var;
            }
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy4.m12769w(obj);
        hm1 hm1Var = h01Var.f11981w;
        f01 f01Var = new f01(h01Var, (im5) this.f28176p, (C0058bh) this.f28177q);
        this.f28174n = true;
        hm1Var.getClass();
        uj7 uj7Var = (uj7) f01Var.mo240b();
        ap1 ap1Var = ap1.f1423i;
        if (uj7Var == null || hm1.m4614p1(hm1Var, uj7Var, 0L, 0L, 3)) {
            objM10086t = dc9Var;
        } else {
            t61 t61Var = new t61(1, iz1.m5335C(this));
            t61Var.m10088v();
            gm1 gm1Var = new gm1(f01Var, t61Var);
            vk1 vk1Var = hm1Var.f12995B;
            kf5 kf5Var = (kf5) vk1Var.f37208i;
            uj7 uj7Var2 = (uj7) f01Var.mo240b();
            if (uj7Var2 == null) {
                t61Var.mo913k(dc9Var);
            } else {
                t61Var.m10090x(new C0483n(vk1Var, gm1Var, (byte) 17));
                s04 s04VarM7740D = nv4.m7740D(0, kf5Var.f17778k);
                int i = s04VarM7740D.f28185i;
                int i2 = s04VarM7740D.f28186j;
                if (i > i2) {
                    kf5Var.m6247a(0, gm1Var);
                    break;
                }
                while (true) {
                    uj7 uj7Var3 = (uj7) ((gm1) kf5Var.f17776i[i2]).f11466a.mo240b();
                    if (uj7Var3 != null) {
                        uj7 uj7VarM10735i = uj7Var2.m10735i(uj7Var3);
                        if (!uj7VarM10735i.equals(uj7Var2)) {
                            if (!uj7VarM10735i.equals(uj7Var3)) {
                                CancellationException cancellationException = new CancellationException("bringIntoView call interrupted by a newer, non-overlapping call");
                                int i3 = kf5Var.f17778k - 1;
                                if (i3 <= i2) {
                                    while (true) {
                                        ((gm1) kf5Var.f17776i[i2]).f11467b.mo9633a(cancellationException);
                                        if (i3 == i2) {
                                            break;
                                        }
                                        i3++;
                                    }
                                }
                            }
                        } else {
                            kf5Var.m6247a(i2 + 1, gm1Var);
                            break;
                        }
                    }
                    if (i2 == i) {
                        kf5Var.m6247a(0, gm1Var);
                        break;
                    }
                    i2--;
                }
                if (!hm1Var.f12998E) {
                    hm1Var.m4617q1(0L);
                }
            }
            objM10086t = t61Var.m10086t();
            if (objM10086t != ap1Var) {
                objM10086t = dc9Var;
            }
        }
        return objM10086t == ap1Var ? ap1Var : dc9Var;
    }

    /* JADX INFO: renamed from: F */
    private final Object m8588F(Object obj) throws Throwable {
        zo1 zo1Var = (zo1) this.f28175o;
        boolean z = this.f28174n;
        dc9 dc9Var = dc9.f5870a;
        if (z) {
            if (z) {
                yy4.m12769w(obj);
                return dc9Var;
            }
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy4.m12769w(obj);
        fx2 fx2Var = (fx2) this.f28176p;
        u71 u71VarMo10966g = ((w71) this.f28177q).mo10966g(zo1Var);
        this.f28175o = null;
        this.f28174n = true;
        Object objM11129o = vv6.m11129o(fx2Var, u71VarMo10966g, true, this);
        ap1 ap1Var = ap1.f1423i;
        if (objM11129o != ap1Var) {
            objM11129o = dc9Var;
        }
        return objM11129o == ap1Var ? ap1Var : dc9Var;
    }

    /* JADX INFO: renamed from: G */
    private final Object m8589G(Object obj) {
        ak7 ak7Var;
        ox5 ox5Var = (ox5) this.f28176p;
        boolean z = this.f28174n;
        if (!z) {
            yy4.m12769w(obj);
            ak7Var = new ak7();
        } else {
            if (!z) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ak7Var = (ak7) this.f28175o;
            yy4.m12769w(obj);
        }
        while (ak7Var.f987i < ((List) ox5Var.f26457j).size()) {
            C0483n c0483n = new C0483n(ox5Var, ak7Var, (byte) 19);
            this.f28175o = ak7Var;
            this.f28174n = true;
            qo1 qo1Var = this.f27540j;
            qo1Var.getClass();
            Object objM10356a = rq4.m9396n(qo1Var).m10356a(this, c0483n);
            ap1 ap1Var = ap1.f1423i;
            if (objM10356a == ap1Var) {
                return ap1Var;
            }
        }
        ((ef5) this.f28177q).setValue((Map) ox5Var.f26456i);
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: H */
    private final Object m8590H(Object obj) throws Throwable {
        sw1 sw1Var = (sw1) this.f28176p;
        boolean z = this.f28174n;
        if (z) {
            if (z) {
                yy4.m12769w(obj);
                return obj;
            }
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy4.m12769w(obj);
        zo1 zo1Var = (zo1) this.f28175o;
        ff1 ff1VarM11369d = C0823w5.m11369d();
        ig8 ig8VarM2122n = sw1Var.f32963h.m2122n();
        if (ig8VarM2122n instanceof wu1) {
            ig8VarM2122n = new cm5(((wu1) ig8VarM2122n).f14550a);
        }
        t95 t95Var = new t95((m83) this.f28177q, ff1VarM11369d, ig8VarM2122n, zo1Var.mo672f());
        s58 s58Var = sw1Var.f32967l;
        Object objMo3253d = ((f11) s58Var.f31637l).mo3253d(t95Var);
        if (objMo3253d instanceof e81) {
            Throwable th = ((e81) objMo3253d).f7301a;
            if (th == null) {
                throw new ia1("Channel was closed normally", (byte) 1);
            }
            throw th;
        }
        if (objMo3253d instanceof f81) {
            fr2.m3619r("Check failed.");
            return null;
        }
        if (((AtomicInteger) ((b0a) s58Var.f31638m).f1944i).getAndIncrement() == 0) {
            e65.m2776G((zo1) s58Var.f31635j, null, null, new C0092cf(s58Var, null, (byte) 20), 3);
        }
        this.f28174n = true;
        Object objM866C = ff1VarM11369d.m866C(this);
        ap1 ap1Var = ap1.f1423i;
        return objM866C == ap1Var ? ap1Var : objM866C;
    }

    /* JADX INFO: renamed from: I */
    private final Object m8591I(Object obj) {
        String str = (String) this.f28175o;
        boolean z = this.f28174n;
        if (z) {
            if (z) {
                yy4.m12769w(obj);
                return obj;
            }
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy4.m12769w(obj);
        p12 p12Var = (p12) this.f28176p;
        C0649rg c0649rg = new C0649rg((zz4) this.f28177q, p12Var, str, null, (byte) 2);
        this.f28175o = null;
        this.f28174n = true;
        Set set = p12.f26591f;
        Object objM8251a = p12Var.m8251a(c0649rg, this);
        ap1 ap1Var = ap1.f1423i;
        return objM8251a == ap1Var ? ap1Var : objM8251a;
    }

    /* JADX INFO: renamed from: J */
    private final Object m8592J(Object obj) {
        boolean z = this.f28174n;
        if (!z) {
            yy4.m12769w(obj);
            i22 i22Var = (i22) this.f28175o;
            tf5 tf5Var = i22Var.f13641c;
            h22 h22Var = i22Var.f13640b;
            nf5 nf5Var = (nf5) this.f28176p;
            C0594q c0594q = new C0594q(i22Var, (m83) this.f28177q, null, (byte) 26);
            this.f28174n = true;
            tf5Var.getClass();
            Object objM5370t = iz1.m5370t(new sf5(nf5Var, tf5Var, c0594q, h22Var, null), this);
            ap1 ap1Var = ap1.f1423i;
            if (objM5370t == ap1Var) {
                return ap1Var;
            }
        } else {
            if (!z) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
        }
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: K */
    private final Object m8593K(Object obj) {
        ky5 ky5Var = ((i22) this.f28176p).f13642d;
        boolean z = this.f28174n;
        try {
            if (!z) {
                yy4.m12769w(obj);
                iy7 iy7Var = (iy7) this.f28175o;
                ky5Var.setValue(Boolean.TRUE);
                m83 m83Var = (m83) this.f28177q;
                this.f28174n = true;
                Object objMo5o = m83Var.mo5o(iy7Var, this);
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
            }
            ky5Var.setValue(Boolean.FALSE);
            return dc9.f5870a;
        } catch (Throwable th) {
            ky5Var.setValue(Boolean.FALSE);
            throw th;
        }
    }

    /* JADX INFO: renamed from: L */
    private final Object m8594L(Object obj) {
        v02 v02Var = (v02) this.f28177q;
        Object obj2 = this.f28176p;
        oq9 oq9Var = (oq9) this.f28175o;
        boolean z = this.f28174n;
        try {
            if (!z) {
                yy4.m12769w(obj);
                l41 l41Var = oq9Var.f26090i;
                this.f28175o = null;
                this.f28174n = true;
                Object objM7577y = ni0.m7577y((n31) obj2, l41Var, Long.MAX_VALUE, this);
                ap1 ap1Var = ap1.f1423i;
                if (objM7577y == ap1Var) {
                    return ap1Var;
                }
            } else {
                if (!z) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
            }
            n31 n31Var = (n31) obj2;
            n31Var.getClass();
            Throwable thMo1157b = n31Var.mo1157b();
            if (thMo1157b == null) {
                return dc9.f5870a;
            }
            throw thMo1157b;
        } catch (CancellationException e) {
            iz1.m5366m(v02Var, e);
            throw e;
        } catch (Throwable th) {
            iz1.m5366m(v02Var, e72.m2807a("Receive failed", th));
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:56:0x00cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x00b6 A[SYNTHETIC] */
    /* JADX INFO: renamed from: y */
    private final Object m8595y(Object obj) {
        l54 l54Var;
        HashSet hashSet;
        ArrayList arrayList;
        v02 v02Var = (v02) this.f28176p;
        boolean z = this.f28174n;
        if (!z) {
            yy4.m12769w(obj);
            l54 l54Var2 = ((td0) this.f28177q).f33738g;
            this.f28176p = null;
            this.f28175o = l54Var2;
            this.f28174n = true;
            Object objM6230j = kf2.m6230j(v02Var, z81.f43002a, this);
            ap1 ap1Var = ap1.f1423i;
            if (objM6230j == ap1Var) {
                return ap1Var;
            }
            obj = objM6230j;
            l54Var = l54Var2;
        } else {
            if (!z) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l54Var = (l54) this.f28175o;
            yy4.m12769w(obj);
        }
        l54Var.getClass();
        Object objM2762b = l54Var.m2762b(od0.Companion.serializer(), (String) obj);
        od0 od0Var = (od0) objM2762b;
        int i = od0Var.f25229a;
        String str = od0Var.f25230b;
        List<n52> list = od0Var.f25231c;
        if (i >= 1 && !nl8.m7654p0(str) && (list == null || !list.isEmpty())) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (z14.m12812k(((n52) it.next()).f23252a, str)) {
                    if (!list.isEmpty()) {
                        for (n52 n52Var : list) {
                            if (nl8.m7654p0(n52Var.f23252a) || nl8.m7654p0(n52Var.f23253b) || nl8.m7654p0(n52Var.f23254c)) {
                                break;
                            }
                        }
                        hashSet = new HashSet();
                        arrayList = new ArrayList();
                        for (Object obj2 : list) {
                            if (hashSet.add(((n52) obj2).f23252a)) {
                                arrayList.add(obj2);
                            }
                        }
                        if (arrayList.size() == list.size()) {
                            break;
                        }
                        return objM2762b;
                    }
                    hashSet = new HashSet();
                    arrayList = new ArrayList();
                    while (r3.hasNext()) {
                        if (hashSet.add(((n52) obj2).f23252a)) {
                            arrayList.add(obj2);
                        }
                    }
                    if (arrayList.size() == list.size()) {
                        break;
                    }
                    return objM2762b;
                }
            }
        }
        px7.m8574k("Invalid device session list");
        return null;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f28173m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return ((C0594q) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 1:
                return ((C0594q) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 2:
                return ((C0594q) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 3:
                return ((C0594q) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 4:
                return ((C0594q) mo6u((nn1) obj2, (d99) obj)).mo7w(dc9Var);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return ((C0594q) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return ((C0594q) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return ((C0594q) mo6u((nn1) obj2, (i02) obj)).mo7w(dc9Var);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return ((C0594q) mo6u((nn1) obj2, (ox5) obj)).mo7w(dc9Var);
            case 9:
                return ((C0594q) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 10:
                return ((C0594q) mo6u((nn1) obj2, (x47) obj)).mo7w(dc9Var);
            case 11:
                return ((C0594q) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 12:
                return ((C0594q) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 13:
                return ((C0594q) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 14:
                return ((C0594q) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 15:
                return ((C0594q) mo6u((nn1) obj2, (v02) obj)).mo7w(dc9Var);
            case 16:
                return ((C0594q) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
            case 17:
                return ((C0594q) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 18:
                return ((C0594q) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
            case 19:
                return ((C0594q) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 20:
                return ((C0594q) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 21:
                return ((C0594q) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 22:
                return ((C0594q) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 23:
                return ((C0594q) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 24:
                return ((C0594q) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 25:
                return ((C0594q) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
            case 26:
                return ((C0594q) mo6u((nn1) obj2, (iy7) obj)).mo7w(dc9Var);
            case 27:
                return ((C0594q) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 28:
                return ((C0594q) mo6u((nn1) obj2, (oq9) obj)).mo7w(dc9Var);
            default:
                return ((C0594q) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f28173m;
        Object obj2 = this.f28177q;
        switch (b) {
            case 0:
                return new C0594q((ee5) this.f28175o, (c37) this.f28176p, (z92) obj2, nn1Var, (byte) 0);
            case 1:
                return new C0594q((C0194f5) obj2, nn1Var, (byte) 1);
            case 2:
                return new C0594q((C0197f8) obj2, nn1Var, (byte) 2);
            case 3:
                C0594q c0594q = new C0594q((C0715t8) this.f28176p, (String) obj2, nn1Var, (byte) 3);
                c0594q.f28175o = obj;
                return c0594q;
            case 4:
                C0594q c0594q2 = new C0594q((ck7) this.f28176p, (C0715t8) obj2, nn1Var, (byte) 4);
                c0594q2.f28175o = obj;
                return c0594q2;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return new C0594q((m83) this.f28175o, this.f28176p, (zo1) obj2, nn1Var, (byte) 5);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                C0594q c0594q3 = new C0594q((w73) this.f28176p, (m83) obj2, nn1Var, (byte) 6);
                c0594q3.f28175o = obj;
                return c0594q3;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                C0594q c0594q4 = new C0594q((n83) this.f28176p, (C0723tg) obj2, nn1Var, (byte) 7);
                c0594q4.f28175o = obj;
                return c0594q4;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                C0594q c0594q5 = new C0594q((o83) this.f28176p, (C0723tg) obj2, nn1Var, (byte) 8);
                c0594q5.f28175o = obj;
                return c0594q5;
            case 9:
                return new C0594q((C0316ih) obj2, nn1Var, (byte) 9);
            case 10:
                C0594q c0594q6 = new C0594q((b89) this.f28176p, (ef5) obj2, nn1Var, (byte) 10);
                c0594q6.f28175o = obj;
                return c0594q6;
            case 11:
                return new C0594q((o20) this.f28175o, (yi4) this.f28176p, (w73) obj2, nn1Var, (byte) 11);
            case 12:
                return new C0594q((qn4) this.f28175o, (cb0) this.f28176p, (ef5) obj2, nn1Var, (byte) 12);
            case 13:
                return new C0594q((cb0) this.f28175o, (za0) this.f28176p, (mc5) obj2, nn1Var, (byte) 13);
            case 14:
                C0594q c0594q7 = new C0594q((id0) this.f28176p, (y73) obj2, nn1Var, (byte) 14);
                c0594q7.f28175o = obj;
                return c0594q7;
            case 15:
                C0594q c0594q8 = new C0594q((td0) obj2, nn1Var, (byte) 15);
                c0594q8.f28176p = obj;
                return c0594q8;
            case 16:
                C0594q c0594q9 = new C0594q((td0) this.f28176p, (String) obj2, nn1Var, (byte) 16);
                c0594q9.f28175o = obj;
                return c0594q9;
            case 17:
                return new C0594q((qn0) this.f28175o, (String) this.f28176p, (t07) obj2, nn1Var, (byte) 17);
            case 18:
                C0594q c0594q10 = new C0594q((zt0) this.f28176p, (q12) obj2, nn1Var, (byte) 18);
                c0594q10.f28175o = obj;
                return c0594q10;
            case 19:
                return new C0594q((zt0) this.f28175o, (z22) this.f28176p, (t07) obj2, nn1Var, (byte) 19);
            case 20:
                return new C0594q((uz2) this.f28175o, (ef5) this.f28176p, (o09) obj2, nn1Var, (byte) 20);
            case 21:
                return new C0594q((h01) this.f28175o, (im5) this.f28176p, (C0058bh) obj2, nn1Var, (byte) 21);
            case 22:
                C0594q c0594q11 = new C0594q((fx2) this.f28176p, (w71) obj2, nn1Var, (byte) 22);
                c0594q11.f28175o = obj;
                return c0594q11;
            case 23:
                return new C0594q((ox5) this.f28176p, (ef5) obj2, nn1Var, (byte) 23);
            case 24:
                C0594q c0594q12 = new C0594q((sw1) this.f28176p, (m83) obj2, nn1Var, (byte) 24);
                c0594q12.f28175o = obj;
                return c0594q12;
            case 25:
                C0594q c0594q13 = new C0594q((p12) this.f28176p, (zz4) obj2, nn1Var, (byte) 25);
                c0594q13.f28175o = obj;
                return c0594q13;
            case 26:
                C0594q c0594q14 = new C0594q((i22) this.f28176p, (m83) obj2, nn1Var, (byte) 26);
                c0594q14.f28175o = obj;
                return c0594q14;
            case 27:
                return new C0594q((i22) this.f28175o, (nf5) this.f28176p, (m83) obj2, nn1Var, (byte) 27);
            case 28:
                C0594q c0594q15 = new C0594q(this.f28176p, (v02) obj2, nn1Var, (byte) 28);
                c0594q15.f28175o = obj;
                return c0594q15;
            default:
                return new C0594q((c82) this.f28175o, (ef5) this.f28176p, (ef5) obj2, nn1Var, (byte) 29);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        C0194f5 c0194f5;
        xf5 xf5Var;
        Object value;
        C0197f8 c0197f8;
        xf5 xf5Var2;
        Object value2;
        C0316ih c0316ih;
        xf5 xf5Var3;
        rb0 rb0Var;
        String strM5641b;
        byte b = this.f28173m;
        int i = 0;
        dc9 dc9Var = dc9.f5870a;
        ap1 ap1Var = ap1.f1423i;
        Object obj2 = this.f28177q;
        switch (b) {
            case 0:
                boolean z = this.f28174n;
                if (!z) {
                    yy4.m12769w(obj);
                    ee5 ee5Var = (ee5) this.f28175o;
                    c37 c37Var = (c37) this.f28176p;
                    this.f28174n = true;
                    if (ee5Var.m2885a(c37Var, this) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                z92 z92Var = (z92) obj2;
                if (z92Var == null) {
                    return dc9Var;
                }
                z92Var.mo1627a();
                return dc9Var;
            case 1:
                boolean z2 = this.f28174n;
                if (!z2) {
                    yy4.m12769w(obj);
                    c0194f5 = (C0194f5) obj2;
                    xf5 xf5Var4 = (xf5) c0194f5.f8825h;
                    this.f28175o = xf5Var4;
                    this.f28176p = c0194f5;
                    this.f28174n = true;
                    if (xf5Var4.mo11012f(this) == ap1Var) {
                        return ap1Var;
                    }
                    xf5Var = xf5Var4;
                } else {
                    if (!z2) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    c0194f5 = (C0194f5) this.f28176p;
                    xf5Var = (xf5) this.f28175o;
                    yy4.m12769w(obj);
                }
                try {
                    Collection collectionValues = ((LinkedHashMap) c0194f5.f8826i).values();
                    collectionValues.getClass();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : collectionValues) {
                        if (((C0859x4) obj3).f39692d) {
                            arrayList.add(obj3);
                        }
                    }
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj4 = arrayList.get(i);
                        i++;
                        ((C0308i8) c0194f5.f8822e).mo5o("ACTIVITY_ADMISSION_CANCELLED", ((C0859x4) obj4).f39690b.mo7032b());
                    }
                    ((LinkedHashMap) c0194f5.f8826i).clear();
                    mg8 mg8Var = (mg8) c0194f5.f8828k;
                    do {
                        value = mg8Var.getValue();
                        break;
                    } while (!mg8Var.m7179k(value, new Long(((Number) value).longValue() + 1)));
                    return dc9Var;
                } finally {
                    xf5Var.mo11013g(null);
                }
            case 2:
                boolean z3 = this.f28174n;
                if (!z3) {
                    yy4.m12769w(obj);
                    c0197f8 = (C0197f8) obj2;
                    xf5 xf5Var5 = c0197f8.f8959i;
                    this.f28175o = xf5Var5;
                    this.f28176p = c0197f8;
                    this.f28174n = true;
                    if (xf5Var5.mo11012f(this) == ap1Var) {
                        return ap1Var;
                    }
                    xf5Var2 = xf5Var5;
                } else {
                    if (!z3) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    c0197f8 = (C0197f8) this.f28176p;
                    xf5Var2 = (xf5) this.f28175o;
                    yy4.m12769w(obj);
                }
                try {
                    Collection collectionValues2 = c0197f8.f8960j.values();
                    collectionValues2.getClass();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj5 : collectionValues2) {
                        if (obj5 instanceof C0788v7) {
                            arrayList2.add(obj5);
                        }
                    }
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        Object obj6 = arrayList2.get(i);
                        i++;
                        ((C0788v7) obj6).f36675c.m889d0(Boolean.FALSE);
                    }
                    c0197f8.f8960j.clear();
                    mg8 mg8Var2 = c0197f8.f8962l;
                    do {
                        value2 = mg8Var2.getValue();
                        break;
                    } while (!mg8Var2.m7179k(value2, new Long(((Number) value2).longValue() + 1)));
                    return dc9Var;
                } finally {
                    xf5Var2.mo11013g(null);
                }
            case 3:
                String str = (String) obj2;
                C0715t8 c0715t8 = (C0715t8) this.f28176p;
                zo1 zo1Var = (zo1) this.f28175o;
                boolean z4 = this.f28174n;
                if (z4) {
                    if (z4) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                e65.m2776G(zo1Var, null, null, new C0520o(c0715t8, str, null, (byte) 3), 3);
                this.f28175o = null;
                this.f28174n = true;
                return c0715t8.m10115r(str, this) == ap1Var ? ap1Var : dc9Var;
            case 4:
                ck7 ck7Var = (ck7) this.f28176p;
                C0715t8 c0715t9 = (C0715t8) obj2;
                d99 d99Var = (d99) this.f28175o;
                boolean z5 = this.f28174n;
                if (z5) {
                    if (z5) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                String str2 = (String) d99Var.f5746i;
                t07 t07Var = (t07) d99Var.f5748k;
                if (t07Var != null && !t07Var.equals(ck7Var.f4584i)) {
                    c0715t9.f33510k = null;
                }
                ck7Var.f4584i = t07Var;
                c0715t9.m10116s();
                if (str2 == null) {
                    c0715t9.f33510k = null;
                    return dc9Var;
                }
                String strM7106a = AbstractC0454m7.m7106a(str2);
                if (!z14.m12812k(c0715t9.f33510k, strM7106a)) {
                    c0715t9.f33510k = null;
                }
                if (!z14.m12812k(c0715t9.m10105h(), strM7106a)) {
                    return dc9Var;
                }
                C0594q c0594q = new C0594q(c0715t9, strM7106a, null, (byte) 3);
                this.f28175o = null;
                this.f28174n = true;
                return iz1.m5370t(c0594q, this) == ap1Var ? ap1Var : dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                boolean z6 = this.f28174n;
                if (!z6) {
                    yy4.m12769w(obj);
                    m83 m83Var = (m83) this.f28175o;
                    Object obj7 = this.f28176p;
                    this.f28174n = true;
                    if (m83Var.mo5o(obj7, this) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z6) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                iz1.m5366m((zo1) obj2, new C0168eg());
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                boolean z7 = this.f28174n;
                if (z7) {
                    if (z7) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                zo1 zo1Var2 = (zo1) this.f28175o;
                ck7 ck7Var2 = new ck7();
                iw1 iw1VarM9492G = s05.m9492G((w73) this.f28176p);
                C0166ee c0166ee = new C0166ee(ck7Var2, zo1Var2, (m83) obj2, (byte) 1);
                this.f28174n = true;
                return iw1VarM9492G.mo418a(c0166ee, this) == ap1Var ? ap1Var : dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                boolean z8 = this.f28174n;
                if (z8) {
                    if (z8) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                i02 i02Var = (i02) this.f28175o;
                n83 n83Var = (n83) this.f28176p;
                C0686sg c0686sg = ((C0723tg) obj2).f33912j;
                this.f28174n = true;
                return n83Var.mo25g(c0686sg, i02Var, this) == ap1Var ? ap1Var : dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                boolean z9 = this.f28174n;
                if (z9) {
                    if (z9) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                ox5 ox5Var = (ox5) this.f28175o;
                i02 i02Var2 = (i02) ox5Var.f26456i;
                Object obj8 = ox5Var.f26457j;
                o83 o83Var = (o83) this.f28176p;
                C0686sg c0686sg2 = ((C0723tg) obj2).f33912j;
                this.f28174n = true;
                return o83Var.mo272m(c0686sg2, i02Var2, obj8, this) == ap1Var ? ap1Var : dc9Var;
            case 9:
                boolean z10 = this.f28174n;
                if (!z10) {
                    yy4.m12769w(obj);
                    c0316ih = (C0316ih) obj2;
                    xf5 xf5Var6 = c0316ih.f14569c;
                    this.f28175o = xf5Var6;
                    this.f28176p = c0316ih;
                    this.f28174n = true;
                    if (xf5Var6.mo11012f(this) == ap1Var) {
                        return ap1Var;
                    }
                    xf5Var3 = xf5Var6;
                } else {
                    if (!z10) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    c0316ih = (C0316ih) this.f28176p;
                    xf5Var3 = (xf5) this.f28175o;
                    yy4.m12769w(obj);
                }
                try {
                    try {
                        try {
                            try {
                                FileInputStream fileInputStreamOpenRead = c0316ih.f14571e.openRead();
                                try {
                                    if (fileInputStreamOpenRead.getChannel().size() > 1048576) {
                                        throw new IOException("Credentials payload is too large");
                                    }
                                    byte[] bArrM11350M = C0823w5.m11350M(fileInputStreamOpenRead);
                                    b04.m775m(fileInputStreamOpenRead, null);
                                    if (bArrM11350M.length < 29 || bArrM11350M[0] != 1) {
                                        throw new IOException("Invalid encrypted credentials format");
                                    }
                                    Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                                    cipher.init(2, (Key) C0243gh.f11095p.mo37c(Boolean.FALSE), new GCMParameterSpec(128, bArrM11350M, 1, 12));
                                    cipher.updateAAD(AbstractC0352jh.f16230a);
                                    byte[] bArrDoFinal = cipher.doFinal(bArrM11350M, 13, bArrM11350M.length - 13);
                                    try {
                                        l54 l54Var = c0316ih.f14570d;
                                        bArrDoFinal.getClass();
                                        rb0 rb0Var2 = (rb0) l54Var.m2762b(rb0.Companion.serializer(), ul8.m10752P(bArrDoFinal, 0, 3));
                                        Arrays.fill(bArrDoFinal, 0, bArrDoFinal.length, (byte) 0);
                                        rb0Var = rb0Var2;
                                        xf5Var3.mo11013g(null);
                                        return rb0Var;
                                    } catch (Throwable th) {
                                        bArrDoFinal.getClass();
                                        Arrays.fill(bArrDoFinal, 0, bArrDoFinal.length, (byte) 0);
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    try {
                                        throw th2;
                                    } catch (Throwable th3) {
                                        b04.m775m(fileInputStreamOpenRead, th2);
                                        throw th3;
                                    }
                                }
                            } catch (CancellationException e) {
                                throw e;
                            } catch (Exception e2) {
                                throw new IOException("Protected credential storage failed", e2);
                            }
                        } catch (IOException e3) {
                            throw e3;
                        }
                    } catch (FileNotFoundException e4) {
                        if (!c0316ih.f14571e.getBaseFile().exists()) {
                            if (!new File(c0316ih.f14571e.getBaseFile().getPath() + ".bak").exists()) {
                                rb0Var = null;
                            }
                        }
                        throw e4;
                    }
                } catch (Throwable th4) {
                    xf5Var3.mo11013g(null);
                    throw th4;
                }
            case 10:
                b89 b89Var = (b89) this.f28176p;
                boolean z11 = this.f28174n;
                if (z11) {
                    if (z11) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                x47 x47Var = (x47) this.f28175o;
                iw1 iw1VarM9492G2 = s05.m9492G(new C0661rs(b89Var, (byte) 1));
                C0166ee c0166ee2 = new C0166ee(x47Var, b89Var, (ef5) obj2, (byte) 2);
                this.f28174n = true;
                return iw1VarM9492G2.mo418a(c0166ee2, this) == ap1Var ? ap1Var : dc9Var;
            case 11:
                o20 o20Var = (o20) this.f28175o;
                boolean z12 = this.f28174n;
                if (z12) {
                    if (z12) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                if (o20Var.f24715i == null || o20Var.f24713g || o20Var.f24721o != null) {
                    return dc9Var;
                }
                ex2 ex2VarM5373w = iz1.m5373w(s05.m9492G(new C0128dc((yi4) this.f28176p, (byte) 3)));
                s10 s10Var = new s10(o20Var, (w73) obj2, (byte) 0);
                this.f28174n = true;
                return ex2VarM5373w.mo418a(s10Var, this) == ap1Var ? ap1Var : dc9Var;
            case 12:
                boolean z13 = this.f28174n;
                if (z13) {
                    if (z13) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                qn4 qn4Var = (qn4) this.f28175o;
                C0520o c0520o = new C0520o((cb0) this.f28176p, (ef5) obj2, null, (byte) 14);
                this.f28174n = true;
                return jt4.m5870r(qn4Var, en4.f8026l, c0520o, this) == ap1Var ? ap1Var : dc9Var;
            case 13:
                boolean z14 = this.f28174n;
                if (z14) {
                    if (z14) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                cb0 cb0Var = (cb0) this.f28175o;
                za0 za0Var = (za0) this.f28176p;
                mc5 mc5Var = (mc5) obj2;
                C0058bh c0058bh = new C0058bh(cb0Var, mc5Var, (byte) 12);
                C0007a6 c0007a6 = new C0007a6(cb0Var, mc5Var, null, (byte) 4);
                this.f28174n = true;
                return cb0Var.m1654w(za0Var, c0058bh, c0007a6, this) == ap1Var ? ap1Var : dc9Var;
            case 14:
                zo1 zo1Var3 = (zo1) this.f28175o;
                boolean z15 = this.f28174n;
                if (!z15) {
                    yy4.m12769w(obj);
                    e65.m2776G(zo1Var3, null, null, new w70((byte) 1, null, (y73) obj2), 3);
                    C0434lo c0434lo = ((id0) this.f28176p).f14323q;
                    if (c0434lo != null) {
                        this.f28175o = null;
                        this.f28174n = true;
                        return c0434lo.mo37c(this) == ap1Var ? ap1Var : dc9Var;
                    }
                } else {
                    if (z15) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
            case 15:
                return m8595y(obj);
            case 16:
                String str3 = (String) this.f28175o;
                boolean z16 = this.f28174n;
                if (z16) {
                    if (z16) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                this.f28175o = null;
                this.f28174n = true;
                Object objM10564u1 = ((td0) this.f28176p).f33732a.m10564u1((String) obj2, str3, this);
                return objM10564u1 == ap1Var ? ap1Var : objM10564u1;
            case 17:
                return m8583A(obj);
            case 18:
                return m8584B(obj);
            case 19:
                return m8585C(obj);
            case 20:
                return m8586D(obj);
            case 21:
                return m8587E(obj);
            case 22:
                return m8588F(obj);
            case 23:
                return m8589G(obj);
            case 24:
                return m8590H(obj);
            case 25:
                return m8591I(obj);
            case 26:
                return m8593K(obj);
            case 27:
                return m8592J(obj);
            case 28:
                return m8594L(obj);
            default:
                ef5 ef5Var = (ef5) this.f28176p;
                ef5 ef5Var2 = (ef5) obj2;
                boolean z17 = this.f28174n;
                try {
                    try {
                        try {
                            if (!z17) {
                                yy4.m12769w(obj);
                                c82 c82Var = (c82) this.f28175o;
                                this.f28174n = true;
                                obj = c82Var.m1625y(this);
                                if (obj == ap1Var) {
                                    return ap1Var;
                                }
                            } else {
                                if (!z17) {
                                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                yy4.m12769w(obj);
                            }
                            c72 c72Var = (c72) obj;
                            switch (c72Var.f3796a.ordinal()) {
                                case 0:
                                    strM5641b = jd4.m5641b(mc4.f21403N4, c72Var.f3798c);
                                    break;
                                case 1:
                                    strM5641b = jd4.m5641b(mc4.f21257D8, new Object[0]);
                                    break;
                                case 2:
                                    strM5641b = jd4.m5641b(mc4.f21212A8, new Object[0]);
                                    break;
                                case 3:
                                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                                    strM5641b = jd4.m5641b(mc4.f21959xb, new Object[0]);
                                    break;
                                case 4:
                                    strM5641b = jd4.m5641b(mc4.f21388M4, new Object[0]);
                                    break;
                                case pv6.STRING_FIELD_NUMBER /* 5 */:
                                    strM5641b = jd4.m5641b(mc4.f21322Hd, new Object[0]);
                                    break;
                                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                                    strM5641b = jd4.m5641b(mc4.f21552X3, new Object[0]);
                                    break;
                                default:
                                    throw new sf1();
                            }
                            ef5Var.setValue(strM5641b);
                        } catch (CancellationException e5) {
                            throw e5;
                        }
                    } catch (Exception unused) {
                        ef5Var.setValue(jd4.m5641b(mc4.f21686g3, new Object[0]));
                    }
                    ef5Var2.setValue(Boolean.FALSE);
                    return dc9Var;
                } catch (Throwable th5) {
                    ef5Var2.setValue(Boolean.FALSE);
                    throw th5;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0594q(Object obj, Object obj2, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f28173m = b;
        this.f28176p = obj;
        this.f28177q = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0594q(Object obj, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f28173m = b;
        this.f28177q = obj;
    }
}

package p000;

import android.content.Context;
import android.database.SQLException;
import android.os.RemoteException;
import android.view.InputDevice;
import android.view.KeyEvent;
import android.view.View;
import java.io.IOException;
import java.time.DateTimeException;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s05 {
    /* JADX INFO: renamed from: A */
    public static ex6 m9486A(Long l, boolean z, long j, int i) throws Exception {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            j = c04.f3512a.mo6876m().m12c();
        }
        ex6 ex6Var = ex6.f8569i;
        ex6 ex6Var2 = ex6.f8570j;
        if (l == null) {
            return z ? ex6Var2 : ex6Var;
        }
        if (l.longValue() <= j) {
            return ex6Var;
        }
        a04 a04Var = a04.f11k;
        a04 a04VarM13112r = C0958zt.m13112r(l.longValue());
        a04 a04VarM13112r2 = C0958zt.m13112r(j);
        yy1.Companion.getClass();
        vy1 vy1Var = yy1.f42522c;
        dz8.Companion.getClass();
        hw2 hw2Var = dz8.f6955b;
        a04VarM13112r2.getClass();
        vy1Var.getClass();
        hw2Var.getClass();
        ZoneId zoneId = hw2Var.f6956a;
        try {
            try {
                Instant instantOfEpochSecond = Instant.ofEpochSecond(a04VarM13112r2.f13i, a04VarM13112r2.f14j);
                instantOfEpochSecond.getClass();
                ZonedDateTime zonedDateTimeAtZone = instantOfEpochSecond.atZone(zoneId);
                zonedDateTimeAtZone.getClass();
                Instant instant = zonedDateTimeAtZone.plusMonths(Math.multiplyExact(50L, vy1Var.f37809d)).toInstant();
                instant.getClass();
                return a04VarM13112r.compareTo(C0958zt.m13113s(instant.getEpochSecond(), (long) instant.getNano())) > 0 ? ex6.f8571k : ex6Var2;
            } catch (DateTimeException e) {
                throw new sf1(e);
            }
        } catch (Exception e2) {
            if (!(e2 instanceof DateTimeException) && !(e2 instanceof ArithmeticException)) {
                throw e2;
            }
            throw new sf1("Instant " + a04VarM13112r2 + " cannot be represented as local date when adding 50 " + vy1Var + " to it", e2);
        }
    }

    /* JADX INFO: renamed from: B */
    public static final void m9487B(HashMap map, ox5[] ox5VarArr) {
        for (ox5 ox5Var : ox5VarArr) {
            map.put(ox5Var.f26456i, ox5Var.f26457j);
        }
    }

    /* JADX INFO: renamed from: C */
    public static final List m9488C(qu7 qu7Var) {
        int iM6948g = lq4.m6948g(qu7Var, "id");
        int iM6948g2 = lq4.m6948g(qu7Var, "seq");
        int iM6948g3 = lq4.m6948g(qu7Var, "from");
        int iM6948g4 = lq4.m6948g(qu7Var, "to");
        bp4 bp4VarM13037p = zl5.m13037p();
        while (qu7Var.mo2568U()) {
            bp4VarM13037p.add(new t13((int) qu7Var.getLong(iM6948g), (int) qu7Var.getLong(iM6948g2), qu7Var.mo2567G(iM6948g3), qu7Var.mo2567G(iM6948g4)));
        }
        return xb1.m12031K0(zl5.m13034m(bp4VarM13037p));
    }

    /* JADX INFO: renamed from: D */
    public static final bq8 m9489D(ku7 ku7Var, String str, boolean z) {
        qu7 qu7VarMo2194W = ku7Var.mo2194W("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int iM6948g = lq4.m6948g(qu7VarMo2194W, "seqno");
            int iM6948g2 = lq4.m6948g(qu7VarMo2194W, "cid");
            int iM6948g3 = lq4.m6948g(qu7VarMo2194W, "name");
            int iM6948g4 = lq4.m6948g(qu7VarMo2194W, "desc");
            if (iM6948g == -1 || iM6948g2 == -1 || iM6948g3 == -1 || iM6948g4 == -1) {
                kf2.m6232l(qu7VarMo2194W, null);
                return null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            while (qu7VarMo2194W.mo2568U()) {
                if (((int) qu7VarMo2194W.getLong(iM6948g2)) >= 0) {
                    int i = (int) qu7VarMo2194W.getLong(iM6948g);
                    String strMo2567G = qu7VarMo2194W.mo2567G(iM6948g3);
                    String str2 = qu7VarMo2194W.getLong(iM6948g4) > 0 ? "DESC" : "ASC";
                    linkedHashMap.put(Integer.valueOf(i), strMo2567G);
                    linkedHashMap2.put(Integer.valueOf(i), str2);
                }
            }
            List listM12032L0 = xb1.m12032L0(linkedHashMap.entrySet(), new vk4((byte) 18));
            ArrayList arrayList = new ArrayList(yb1.m12566V(listM12032L0, 10));
            Iterator it = listM12032L0.iterator();
            while (it.hasNext()) {
                arrayList.add((String) ((Map.Entry) it.next()).getValue());
            }
            List listM12040T0 = xb1.m12040T0(arrayList);
            List listM12032L1 = xb1.m12032L0(linkedHashMap2.entrySet(), new vk4((byte) 19));
            ArrayList arrayList2 = new ArrayList(yb1.m12566V(listM12032L1, 10));
            Iterator it2 = listM12032L1.iterator();
            while (it2.hasNext()) {
                arrayList2.add((String) ((Map.Entry) it2.next()).getValue());
            }
            bq8 bq8Var = new bq8(str, z, listM12040T0, xb1.m12040T0(arrayList2));
            kf2.m6232l(qu7VarMo2194W, null);
            return bq8Var;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                kf2.m6232l(qu7VarMo2194W, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: E */
    public static final Object m9490E(e44 e44Var, String str, u54 u54Var, a74 a74Var) {
        e44Var.getClass();
        str.getClass();
        return new f64(e44Var, u54Var, str, a74Var.mo24e()).mo9454h(a74Var);
    }

    /* JADX INFO: renamed from: F */
    public static final Object m9491F(oz8 oz8Var, m83 m83Var) {
        b04.m741E(oz8Var, true, new ba2(C0860x5.m11871y(oz8Var.f31288m.mo914q()).mo3042f(oz8Var.f26540n, oz8Var, oz8Var.f5314l)));
        return rq4.m9404v(oz8Var, false, oz8Var, m83Var);
    }

    /* JADX INFO: renamed from: G */
    public static final iw1 m9492G(w73 w73Var) {
        return new iw1(new C0404kv(w73Var, null), (byte) 11);
    }

    /* JADX INFO: renamed from: H */
    public static final vy5 m9493H(Integer num, Integer num2, Integer num3, pa7 pa7Var, String str, boolean z) {
        int iIntValue;
        wn2 wn2Var;
        int iIntValue2 = num.intValue() + (z ? 1 : 0);
        if (num2 != null) {
            iIntValue = num2.intValue();
            if (z) {
                iIntValue++;
            }
        } else {
            iIntValue = Integer.MAX_VALUE;
        }
        int iIntValue3 = num3 != null ? num3.intValue() : 0;
        int iMin = Math.min(iIntValue, iIntValue3);
        if (iIntValue2 >= iMin) {
            return m9494I(z, pa7Var, str, iIntValue2, iIntValue);
        }
        vy5 vy5VarM9494I = m9494I(z, pa7Var, str, iIntValue2, iIntValue2);
        while (true) {
            wn2Var = wn2.f38991i;
            if (iIntValue2 >= iMin) {
                break;
            }
            iIntValue2++;
            vy5VarM9494I = new vy5(wn2Var, zl5.m13005E(m9494I(z, pa7Var, str, iIntValue2, iIntValue2), vz4.m11196j(zl5.m13005E(new vy5(zl5.m13004D(new p36(" ")), wn2Var), vy5VarM9494I))));
        }
        if (iIntValue3 > iIntValue) {
            return vz4.m11196j(zl5.m13005E(new vy5(zl5.m13004D(new p36(ul8.m10758V(iIntValue3 - iIntValue, " "))), wn2Var), vy5VarM9494I));
        }
        return iIntValue3 == iIntValue ? vy5VarM9494I : new vy5(wn2Var, zl5.m13005E(m9494I(z, pa7Var, str, iIntValue3 + 1, iIntValue), vy5VarM9494I));
    }

    /* JADX INFO: renamed from: I */
    public static final vy5 m9494I(boolean z, pa7 pa7Var, String str, int i, int i2) {
        if (i2 < (z ? 1 : 0) + 1) {
            fr2.m3619r("Check failed.");
            return null;
        }
        bp4 bp4VarM13037p = zl5.m13037p();
        if (z) {
            bp4VarM13037p.add(new p36("-"));
        }
        bp4VarM13037p.add(new wo5(zl5.m13004D(new wc9(Integer.valueOf(i - (z ? 1 : 0)), Integer.valueOf(i2 - (z ? 1 : 0)), pa7Var, str, z))));
        return new vy5(zl5.m13034m(bp4VarM13037p), wn2.f38991i);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: J */
    public static final Object m9495J(y73 y73Var, pn1 pn1Var) throws IOException {
        wr7 wr7Var;
        if (pn1Var instanceof wr7) {
            wr7Var = (wr7) pn1Var;
            int i = wr7Var.f39173m;
            if ((i & Integer.MIN_VALUE) != 0) {
                wr7Var.f39173m = i - Integer.MIN_VALUE;
            } else {
                wr7Var = new wr7(pn1Var);
            }
        } else {
            wr7Var = new wr7(pn1Var);
        }
        Object obj = wr7Var.f39172l;
        int i2 = wr7Var.f39173m;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    yy4.m12769w(obj);
                    return obj;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
            wr7Var.f39173m = 1;
            Object objMo37c = y73Var.mo37c(wr7Var);
            Object obj2 = ap1.f1423i;
            return objMo37c == obj2 ? obj2 : objMo37c;
        } catch (SQLException e) {
            throw new IOException("Activity storage unavailable", e);
        }
    }

    /* JADX INFO: renamed from: K */
    public static Map m9496K(ArrayList arrayList) {
        int size = arrayList.size();
        if (size == 0) {
            return xn2.f40641i;
        }
        int i = 0;
        if (size == 1) {
            ox5 ox5Var = (ox5) arrayList.get(0);
            ox5Var.getClass();
            Map mapSingletonMap = Collections.singletonMap(ox5Var.f26456i, ox5Var.f26457j);
            mapSingletonMap.getClass();
            return mapSingletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m9521t(arrayList.size()));
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            ox5 ox5Var2 = (ox5) obj;
            linkedHashMap.put(ox5Var2.f26456i, ox5Var2.f26457j);
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: L */
    public static Map m9497L(Map map) {
        map.getClass();
        int size = map.size();
        if (size == 0) {
            return xn2.f40641i;
        }
        if (size != 1) {
            return new LinkedHashMap(map);
        }
        Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
        Map mapSingletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        mapSingletonMap.getClass();
        return mapSingletonMap;
    }

    /* JADX INFO: renamed from: M */
    public static LinkedHashMap m9498M(Map map) {
        map.getClass();
        return new LinkedHashMap(map);
    }

    /* JADX INFO: renamed from: N */
    public static bi9 m9499N(int i, String str) {
        return new bi9(new wz3(0, 0, 0, 0), str);
    }

    /* JADX INFO: renamed from: O */
    public static final Object m9500O(long j, m83 m83Var, pn1 pn1Var) {
        if (j > 0) {
            return m9491F(new oz8(j, pn1Var), m83Var);
        }
        throw new nz8("Timed out immediately", null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: P */
    public static final Object m9501P(long j, m83 m83Var, nn1 nn1Var) {
        pz8 pz8Var;
        ck7 ck7Var;
        if (nn1Var instanceof pz8) {
            pz8Var = (pz8) nn1Var;
            int i = pz8Var.f28171n;
            if ((i & Integer.MIN_VALUE) != 0) {
                pz8Var.f28171n = i - Integer.MIN_VALUE;
            } else {
                pz8Var = new pz8(nn1Var);
            }
        } else {
            pz8Var = new pz8(nn1Var);
        }
        Object obj = pz8Var.f28170m;
        int i2 = pz8Var.f28171n;
        if (i2 == 0) {
            yy4.m12769w(obj);
            if (j > 0) {
                ck7 ck7Var2 = new ck7();
                try {
                    pz8Var.f28169l = ck7Var2;
                    pz8Var.f28171n = 1;
                    oz8 oz8Var = new oz8(j, pz8Var);
                    ck7Var2.f4584i = oz8Var;
                    Object objM9491F = m9491F(oz8Var, m83Var);
                    ap1 ap1Var = ap1.f1423i;
                    return objM9491F == ap1Var ? ap1Var : objM9491F;
                } catch (nz8 e) {
                    e = e;
                    ck7Var = ck7Var2;
                }
            }
            return null;
        }
        if (i2 != 1) {
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ck7Var = pz8Var.f28169l;
        try {
            yy4.m12769w(obj);
            return obj;
        } catch (nz8 e2) {
            e = e2;
        }
        if (e.f24612i != ck7Var.f4584i) {
            throw e;
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static final cr2 m9502a(br3 br3Var, Throwable th) {
        if (th instanceof oo5) {
            br3Var.getClass();
            zq3 zq3Var = br3Var.f3175s;
            zq3Var.getClass();
            zq3Var.getClass();
        } else {
            br3Var.f3175s.getClass();
        }
        return new cr2(null, br3Var, th);
    }

    /* JADX INFO: renamed from: b */
    public static final void m9503b(w73 w73Var, m83 m83Var, y73 y73Var, float f, rp5 rp5Var, id0 id0Var, l86 l86Var, kg8 kg8Var, k93 k93Var, int i) {
        rp5 rp5Var2;
        id0 id0Var2;
        l86 l86Var2;
        kg8 kg8Var2;
        rp5 rp5Var3;
        id0 id0Var3;
        l86 l86Var3;
        int i2;
        kg8 kg8Var3;
        Object x42Var;
        id0 id0Var4;
        jq5 jq5Var;
        hq5 hq5Var;
        Object objM12040T0;
        String str;
        ef5 ef5Var;
        id0 id0Var5;
        rp5 rp5Var4;
        l86 l86Var4;
        w73Var.getClass();
        m83Var.getClass();
        y73Var.getClass();
        k93Var.m6067d0(-934724260);
        int i3 = i | (k93Var.m6074h(w73Var) ? 4 : 2) | (k93Var.m6074h(m83Var) ? 32 : 16) | (k93Var.m6074h(y73Var) ? 256 : 128) | (k93Var.m6064c(f) ? 2048 : 1024) | 4792320;
        if (k93Var.m6053T(i3 & 1, (4793491 & i3) != 4793490)) {
            k93Var.m6058Y();
            int i4 = i & 1;
            C0769up c0769up = ti1.f33974a;
            if (i4 == 0 || k93Var.m6036B()) {
                qx7 qx7VarM1626a = c84.m1626a(k93Var);
                boolean zM6070f = k93Var.m6070f(null) | k93Var.m6070f(qx7VarM1626a);
                Object objM6051Q = k93Var.m6051Q();
                if (zM6070f || objM6051Q == c0769up) {
                    objM6051Q = ov6.m8183k(rp5.class, qx7VarM1626a, null, null, k93Var);
                }
                rp5Var3 = (rp5) objM6051Q;
                qx7 qx7VarM1626a2 = c84.m1626a(k93Var);
                boolean zM6070f2 = k93Var.m6070f(null) | k93Var.m6070f(qx7VarM1626a2);
                Object objM6051Q2 = k93Var.m6051Q();
                if (zM6070f2 || objM6051Q2 == c0769up) {
                    objM6051Q2 = ov6.m8183k(id0.class, qx7VarM1626a2, null, null, k93Var);
                }
                id0Var3 = (id0) objM6051Q2;
                qx7 qx7VarM1626a3 = c84.m1626a(k93Var);
                boolean zM6070f3 = k93Var.m6070f(null) | k93Var.m6070f(qx7VarM1626a3);
                Object objM6051Q3 = k93Var.m6051Q();
                if (zM6070f3 || objM6051Q3 == c0769up) {
                    objM6051Q3 = ov6.m8183k(l86.class, qx7VarM1626a3, null, null, k93Var);
                }
                l86Var3 = (l86) objM6051Q3;
                cl8 cl8Var = m94.f21066d;
                qx7 qx7VarM1626a4 = c84.m1626a(k93Var);
                boolean zM6070f4 = k93Var.m6070f(cl8Var) | k93Var.m6070f(qx7VarM1626a4);
                Object objM6051Q4 = k93Var.m6051Q();
                if (zM6070f4 || objM6051Q4 == c0769up) {
                    objM6051Q4 = ov6.m8183k(kg8.class, qx7VarM1626a4, cl8Var, null, k93Var);
                }
                i2 = i3 & (-33546241);
                kg8Var3 = (kg8) objM6051Q4;
            } else {
                k93Var.m6056W();
                rp5Var3 = rp5Var;
                id0Var3 = id0Var;
                l86Var3 = l86Var;
                i2 = i3 & (-33546241);
                kg8Var3 = kg8Var;
            }
            k93Var.m6091q();
            Object objM6051Q5 = k93Var.m6051Q();
            if (objM6051Q5 == c0769up) {
                objM6051Q5 = ni0.m7578z(k93Var);
                k93Var.m6083l0(objM6051Q5);
            }
            zo1 zo1Var = (zo1) objM6051Q5;
            boolean zM6070f5 = k93Var.m6070f(rp5Var3) | k93Var.m6070f(id0Var3) | k93Var.m6070f(zo1Var);
            Object objM6051Q6 = k93Var.m6051Q();
            if (zM6070f5 || objM6051Q6 == c0769up) {
                objM6051Q6 = new hq5(zo1Var, new v84(1, rp5Var3, rp5.class, "load", "load(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 28), new g84(id0Var3, (byte) 14), new g84(id0Var3, (byte) 15), new zj5(rp5Var3, (byte) 4));
                k93Var.m6083l0(objM6051Q6);
            }
            hq5 hq5Var2 = (hq5) objM6051Q6;
            ef5 ef5VarM3832u = fy5.m3832u(hq5Var2.f13212g, k93Var, 0);
            ef5 ef5VarM3832u2 = fy5.m3832u(kg8Var3, k93Var, 0);
            ef5 ef5VarM3832u3 = fy5.m3832u(id0Var3.f14322p, k93Var, 0);
            Object obj = (Context) k93Var.m6078j(AbstractC0097ck.f4513b);
            ef5 ef5VarM12515L = y95.m12515L(l86Var3, k93Var, 8);
            boolean zM6070f6 = k93Var.m6070f(hq5Var2);
            Object objM6051Q7 = k93Var.m6051Q();
            if (zM6070f6 || objM6051Q7 == c0769up) {
                objM6051Q7 = new jq5();
                k93Var.m6083l0(objM6051Q7);
            }
            jq5 jq5Var2 = (jq5) objM6051Q7;
            boolean zM6074h = k93Var.m6074h(jq5Var2) | k93Var.m6074h(hq5Var2);
            kg8 kg8Var4 = kg8Var3;
            Object objM6051Q8 = k93Var.m6051Q();
            if (zM6074h || objM6051Q8 == c0769up) {
                objM6051Q8 = new tp5(jq5Var2, hq5Var2, (byte) 0);
                k93Var.m6083l0(objM6051Q8);
            }
            ni0.m7542b(hq5Var2, (y73) objM6051Q8, k93Var);
            boolean zM6074h2 = k93Var.m6074h(id0Var3) | k93Var.m6074h(jq5Var2) | k93Var.m6074h(hq5Var2);
            Object objM6051Q9 = k93Var.m6051Q();
            if (zM6074h2 || objM6051Q9 == c0769up) {
                id0Var4 = id0Var3;
                x42Var = new x42(id0Var4, jq5Var2, hq5Var2, (nn1) null, (byte) 20);
                jq5Var = jq5Var2;
                hq5Var = hq5Var2;
                k93Var.m6083l0(x42Var);
            } else {
                id0 id0Var6 = id0Var3;
                jq5Var = jq5Var2;
                id0Var4 = id0Var6;
                hq5Var = hq5Var2;
                x42Var = objM6051Q9;
            }
            fv6 fv6Var = id0.f14298G;
            ni0.m7558l(id0Var4, hq5Var, (m83) x42Var, k93Var);
            boolean zM6074h3 = k93Var.m6074h(hq5Var) | k93Var.m6074h(jq5Var);
            Object objM6051Q10 = k93Var.m6051Q();
            if (zM6074h3 || objM6051Q10 == c0769up) {
                objM6051Q10 = new tp5(hq5Var, jq5Var);
                k93Var.m6083l0(objM6051Q10);
            }
            fy5.m3817f(hq5Var, null, (y73) objM6051Q10, k93Var, 8);
            boolean zM6070f7 = k93Var.m6070f(((iq5) ef5VarM3832u.getValue()).f15026a) | k93Var.m6070f(((iq5) ef5VarM3832u.getValue()).f15027b);
            Object objM6051Q11 = k93Var.m6051Q();
            if (zM6070f7 || objM6051Q11 == c0769up) {
                bp4 bp4VarM13037p = zl5.m13037p();
                Iterator it = ((iq5) ef5VarM3832u.getValue()).f15026a.iterator();
                while (it.hasNext()) {
                    bp4VarM13037p.addAll(mr9.m7308p((j39) it.next()));
                }
                Iterator it2 = ((iq5) ef5VarM3832u.getValue()).f15027b.iterator();
                while (it2.hasNext()) {
                    eb2 eb2Var = (eb2) it2.next();
                    Iterator it3 = it2;
                    za4 za4Var = eb2Var.f7414d;
                    if (za4Var == null || (str = za4Var.f43076e) == null) {
                        str = eb2Var.f7411a.f16352b;
                    }
                    bp4VarM13037p.add(str);
                    ArrayList arrayList = eb2Var.f7413c;
                    int size = arrayList.size();
                    for (int i5 = 0; i5 < size; i5++) {
                        bp4VarM13037p.addAll(mr9.m7308p((j39) arrayList.get(i5)));
                    }
                    it2 = it3;
                }
                bp4 bp4VarM13034m = zl5.m13034m(bp4VarM13037p);
                ArrayList arrayList2 = new ArrayList();
                ListIterator listIterator = bp4VarM13034m.listIterator(0);
                while (true) {
                    ag3 ag3Var = (ag3) listIterator;
                    if (!ag3Var.hasNext()) {
                        break;
                    }
                    Object next = ag3Var.next();
                    if (!nl8.m7654p0((String) next)) {
                        arrayList2.add(next);
                    }
                }
                objM12040T0 = xb1.m12040T0(xb1.m12044X0(arrayList2));
                k93Var.m6083l0(objM12040T0);
            } else {
                objM12040T0 = objM6051Q11;
            }
            Object obj2 = (List) objM12040T0;
            t07 t07Var = (t07) ef5VarM3832u3.getValue();
            Boolean bool = (Boolean) ef5VarM3832u2.getValue();
            bool.getClass();
            Object[] objArr = {hq5Var, t07Var, bool, obj2};
            boolean zM6074h4 = k93Var.m6074h(hq5Var) | k93Var.m6074h(obj2) | k93Var.m6074h(obj) | k93Var.m6070f(ef5VarM3832u2);
            Object objM6051Q12 = k93Var.m6051Q();
            if (zM6074h4 || objM6051Q12 == c0769up) {
                objM6051Q12 = new C0314ie((byte) 25, (nn1) null, ef5VarM3832u2, hq5Var, obj2, obj);
                ef5Var = ef5VarM3832u2;
                k93Var.m6083l0(objM6051Q12);
            } else {
                ef5Var = ef5VarM3832u2;
            }
            ni0.m7562n(objArr, (m83) objM6051Q12, k93Var);
            iq5 iq5Var = (iq5) ef5VarM3832u.getValue();
            boolean zM6074h5 = k93Var.m6074h(hq5Var);
            Object objM6051Q13 = k93Var.m6051Q();
            if (zM6074h5 || objM6051Q13 == c0769up) {
                objM6051Q13 = new v84(1, hq5Var, hq5.class, "setQuery", "setQuery(Ljava/lang/String;)V", 0, (byte) 26);
                k93Var.m6083l0(objM6051Q13);
            }
            y73 y73Var2 = (y73) ((x83) objM6051Q13);
            boolean zM6074h6 = k93Var.m6074h(hq5Var);
            Object objM6051Q14 = k93Var.m6051Q();
            if (zM6074h6 || objM6051Q14 == c0769up) {
                objM6051Q14 = new v84(1, hq5Var, hq5.class, "setFilter", "setFilter(Lcom/skiy/lane/ui/screens/offline/OfflineMusicFilter;)V", 0, (byte) 27);
                k93Var.m6083l0(objM6051Q14);
            }
            y73 y73Var3 = (y73) ((x83) objM6051Q14);
            boolean zM6074h7 = k93Var.m6074h(hq5Var) | k93Var.m6074h(id0Var4) | k93Var.m6074h(jq5Var) | k93Var.m6074h(zo1Var) | k93Var.m6074h(rp5Var3) | k93Var.m6074h(l86Var3);
            Object objM6051Q15 = k93Var.m6051Q();
            if (zM6074h7 || objM6051Q15 == c0769up) {
                objM6051Q15 = new sr0(hq5Var, id0Var4, jq5Var, zo1Var, rp5Var3, l86Var3, (byte) 9);
                k93Var.m6083l0(objM6051Q15);
            }
            y73 y73Var4 = (y73) objM6051Q15;
            ef5 ef5Var2 = ef5Var;
            boolean zM6074h8 = k93Var.m6074h(hq5Var) | ((i2 & 896) == 256) | ((i2 & 112) == 32);
            Object objM6051Q16 = k93Var.m6051Q();
            if (zM6074h8 || objM6051Q16 == c0769up) {
                objM6051Q16 = new kf3(hq5Var, y73Var, m83Var, (byte) 20);
                k93Var.m6083l0(objM6051Q16);
            }
            y73 y73Var5 = (y73) objM6051Q16;
            boolean zM6074h9 = k93Var.m6074h(hq5Var) | k93Var.m6074h(id0Var4) | k93Var.m6074h(jq5Var) | k93Var.m6074h(zo1Var) | k93Var.m6074h(rp5Var3) | k93Var.m6074h(l86Var3);
            Object objM6051Q17 = k93Var.m6051Q();
            if (zM6074h9 || objM6051Q17 == c0769up) {
                l86 l86Var5 = l86Var3;
                rp5 rp5Var5 = rp5Var3;
                id0 id0Var7 = id0Var4;
                objM6051Q17 = new vp1(hq5Var, id0Var7, jq5Var, zo1Var, rp5Var5, l86Var5);
                id0Var5 = id0Var7;
                rp5Var4 = rp5Var5;
                l86Var4 = l86Var5;
                k93Var.m6083l0(objM6051Q17);
            } else {
                l86Var4 = l86Var3;
                rp5Var4 = rp5Var3;
                id0Var5 = id0Var4;
            }
            w73 w73Var2 = (w73) objM6051Q17;
            boolean zM6074h10 = k93Var.m6074h(hq5Var);
            Object objM6051Q18 = k93Var.m6051Q();
            if (zM6074h10 || objM6051Q18 == c0769up) {
                objM6051Q18 = new dy4(0, hq5Var, hq5.class, "retry", "retry()V", 0, (byte) 15);
                k93Var.m6083l0(objM6051Q18);
            }
            w73 w73Var3 = (w73) ((x83) objM6051Q18);
            lh6 lh6Var = (lh6) ef5VarM12515L.getValue();
            boolean zBooleanValue = ((Boolean) ef5Var2.getValue()).booleanValue();
            boolean zM6074h11 = k93Var.m6074h(jq5Var) | k93Var.m6074h(hq5Var);
            Object objM6051Q19 = k93Var.m6051Q();
            if (zM6074h11 || objM6051Q19 == c0769up) {
                objM6051Q19 = new tp5(jq5Var, hq5Var, (byte) 2);
                k93Var.m6083l0(objM6051Q19);
            }
            cq5.m2055c(iq5Var, w73Var, y73Var2, y73Var3, y73Var4, y73Var5, w73Var2, w73Var3, f, null, lh6Var, zBooleanValue, (y73) objM6051Q19, k93Var, ((i2 << 3) & 112) | ((i2 << 15) & 234881024));
            kg8Var2 = kg8Var4;
            rp5Var2 = rp5Var4;
            id0Var2 = id0Var5;
            l86Var2 = l86Var4;
        } else {
            k93Var.m6056W();
            rp5Var2 = rp5Var;
            id0Var2 = id0Var;
            l86Var2 = l86Var;
            kg8Var2 = kg8Var;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new pq4(w73Var, m83Var, y73Var, f, rp5Var2, id0Var2, l86Var2, kg8Var2, i);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m9504c(hq5 hq5Var, id0 id0Var, jq5 jq5Var, zo1 zo1Var, rp5 rp5Var, l86 l86Var, j39 j39Var) {
        String strM5004m;
        if (!hq5Var.m4660c() || (strM5004m = id0Var.m5004m()) == null) {
            return;
        }
        long jM5005n = id0Var.m5005n();
        xf8 xf8Var = jq5Var.f16687a;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        jq5Var.f16687a = e65.m2776G(zo1Var, null, null, new uw3(id0Var, strM5004m, jM5005n, hq5Var, j39Var, rp5Var, l86Var, (nn1) null), 3);
    }

    /* JADX INFO: renamed from: d */
    public static final void m9505d(int i, w73 w73Var, k93 k93Var, boolean z) {
        w73Var.getClass();
        k93Var.m6067d0(-73066521);
        int i2 = (k93Var.m6072g(z) ? 4 : 2) | i | (k93Var.m6074h(w73Var) ? 32 : 16);
        if (k93Var.m6053T(i2 & 1, (i2 & 19) != 18)) {
            b04.m763a(i2 & 126, 0, w73Var, k93Var, z);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new ap0(z, w73Var, i, (byte) 3);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m9506e(w73 w73Var, ob5 ob5Var, w73 w73Var2, w73 w73Var3, k93 k93Var, int i) {
        float f;
        k93 k93Var2 = k93Var;
        w73Var.getClass();
        k93Var2.m6067d0(1894262106);
        int i2 = i | (k93Var2.m6074h(w73Var) ? 4 : 2) | (k93Var2.m6070f(ob5Var) ? 32 : 16) | (k93Var2.m6074h(w73Var2) ? 256 : 128) | (k93Var2.m6074h(w73Var3) ? 2048 : 1024);
        if (k93Var2.m6053T(i2 & 1, (i2 & 1171) != 1170)) {
            ob5 ob5VarM7531R = ni0.m7531R(ob8.m7962f(ob5Var, 1.0f), 28.0f, 0.0f, 2);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var2, 0);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7531R);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            boolean z = k93Var2.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            qh1 qh1Var = fv7.f10075F;
            tt4.m10372G(qh1Var, k93Var2, xc1VarM11457a);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var2, numValueOf);
            tt4.m10369D(k93Var2);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P);
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7533T = ni0.m7533T(ob8.m7962f(lb5Var, 1.0f), 0.0f, 22.0f, 0.0f, 30.0f, 5);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
            int iHashCode2 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l2 = k93Var2.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM7533T);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var2, s15VarM9036c);
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var2, qh1Var3, k93Var2);
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P2);
            qz0.m9034a(C0863x8.m11969p(e72.m2814h(ob8.m7971o(lb5Var, 36.0f, 3.0f), ot7.m8136b(2.0f)), jo7.m5801h(4285295724L), e65.f7205r), k93Var2, 0);
            k93Var2.m6090p(true);
            String strM2880a = ec4.m2880a((dl8) xj8.f40485t.getValue(), new Object[0], k93Var2);
            Object objM6051Q = k93Var2.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new h67((byte) 13);
                k93Var2.m6083l0(objM6051Q);
            }
            pw8.m8565b(strM2880a, e38.m2744b(lb5Var, false, (y73) objM6051Q), bc1.f2451e, qu4.m8959o(22), null, p13.f26603o, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(27), 0, false, 0, 0, null, null, k93Var, 1597824, 48, 259880);
            xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 26.0f));
            m9507f((i2 << 9) & 7168, w73Var, k93Var, ds7.m2465G(), ec4.m2880a((dl8) oj8.f25650f.getValue(), new Object[0], k93Var), ec4.m2880a((dl8) gj8.f11300y.getValue(), new Object[0], k93Var));
            k93Var2 = k93Var;
            if (w73Var3 != null) {
                tc5.m10179v(k93Var2, 1794374867, lb5Var, 18.0f, k93Var2);
                pr3 pr3VarM8125e = sd5.f32144a;
                if (pr3VarM8125e == null) {
                    or3 or3Var = new or3("Outlined.Palette", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i3 = hi9.f12865a;
                    long j = bc1.f2448b;
                    te8 te8Var = new te8(j);
                    vk1 vk1VarM7216d = ml1.m7216d(12.0f, 22.0f);
                    vk1VarM7216d.m11065x(6.49f, 22.0f, 2.0f, 17.51f, 2.0f, 12.0f);
                    vk1VarM7216d.m11055I(6.49f, 2.0f, 12.0f, 2.0f);
                    vk1VarM7216d.m11056J(10.0f, 4.04f, 10.0f, 9.0f);
                    vk1VarM7216d.m11066y(0.0f, 3.31f, -2.69f, 6.0f, -6.0f, 6.0f);
                    vk1VarM7216d.m11048B(-1.77f);
                    vk1VarM7216d.m11066y(-0.28f, 0.0f, -0.5f, 0.22f, -0.5f, 0.5f);
                    vk1VarM7216d.m11066y(0.0f, 0.12f, 0.05f, 0.23f, 0.13f, 0.33f);
                    vk1VarM7216d.m11066y(0.41f, 0.47f, 0.64f, 1.06f, 0.64f, 1.67f);
                    vk1VarM7216d.m11065x(14.5f, 20.88f, 13.38f, 22.0f, 12.0f, 22.0f);
                    vk1VarM7216d.m11064w();
                    vk1VarM7216d.m11052F(12.0f, 4.0f);
                    vk1VarM7216d.m11066y(-4.41f, 0.0f, -8.0f, 3.59f, -8.0f, 8.0f);
                    vk1VarM7216d.m11056J(3.59f, 8.0f, 8.0f, 8.0f);
                    vk1VarM7216d.m11066y(0.28f, 0.0f, 0.5f, -0.22f, 0.5f, -0.5f);
                    vk1VarM7216d.m11066y(0.0f, -0.16f, -0.08f, -0.28f, -0.14f, -0.35f);
                    vk1VarM7216d.m11066y(-0.41f, -0.46f, -0.63f, -1.05f, -0.63f, -1.65f);
                    vk1VarM7216d.m11066y(0.0f, -1.38f, 1.12f, -2.5f, 2.5f, -2.5f);
                    vk1VarM7216d.m11047A(16.0f);
                    vk1VarM7216d.m11066y(2.21f, 0.0f, 4.0f, -1.79f, 4.0f, -4.0f);
                    vk1VarM7216d.m11065x(20.0f, 7.14f, 16.41f, 4.0f, 12.0f, 4.0f);
                    vk1VarM7216d.m11064w();
                    or3.m8122d(or3Var, (ArrayList) vk1VarM7216d.f37208i, te8Var);
                    te8 te8Var2 = new te8(j);
                    ArrayList arrayList = new ArrayList(32);
                    arrayList.add(new oz5(6.5f, 11.5f));
                    arrayList.add(new wz5(-1.5f, 0.0f));
                    arrayList.add(new sz5(1.5f, 1.5f, 0.0f, true, true, 3.0f, 0.0f));
                    arrayList.add(new sz5(1.5f, 1.5f, 0.0f, true, true, -3.0f, 0.0f));
                    or3.m8122d(or3Var, arrayList, te8Var2);
                    te8 te8Var3 = new te8(j);
                    ArrayList arrayList2 = new ArrayList(32);
                    arrayList2.add(new oz5(9.5f, 7.5f));
                    arrayList2.add(new wz5(-1.5f, 0.0f));
                    arrayList2.add(new sz5(1.5f, 1.5f, 0.0f, true, true, 3.0f, 0.0f));
                    arrayList2.add(new sz5(1.5f, 1.5f, 0.0f, true, true, -3.0f, 0.0f));
                    or3.m8122d(or3Var, arrayList2, te8Var3);
                    te8 te8Var4 = new te8(j);
                    ArrayList arrayList3 = new ArrayList(32);
                    arrayList3.add(new oz5(14.5f, 7.5f));
                    arrayList3.add(new wz5(-1.5f, 0.0f));
                    arrayList3.add(new sz5(1.5f, 1.5f, 0.0f, true, true, 3.0f, 0.0f));
                    arrayList3.add(new sz5(1.5f, 1.5f, 0.0f, true, true, -3.0f, 0.0f));
                    or3.m8122d(or3Var, arrayList3, te8Var4);
                    te8 te8Var5 = new te8(j);
                    ArrayList arrayList4 = new ArrayList(32);
                    arrayList4.add(new oz5(17.5f, 11.5f));
                    arrayList4.add(new wz5(-1.5f, 0.0f));
                    arrayList4.add(new sz5(1.5f, 1.5f, 0.0f, true, true, 3.0f, 0.0f));
                    arrayList4.add(new sz5(1.5f, 1.5f, 0.0f, true, true, -3.0f, 0.0f));
                    or3.m8122d(or3Var, arrayList4, te8Var5);
                    pr3VarM8125e = or3Var.m8125e();
                    sd5.f32144a = pr3VarM8125e;
                }
                f = 18.0f;
                m9507f(i2 & 7168, w73Var3, k93Var2, pr3VarM8125e, ec4.m2880a((dl8) tk8.f34294n0.getValue(), new Object[0], k93Var2), ec4.m2880a((dl8) tj8.f34174z0.getValue(), new Object[0], k93Var2));
                k93Var2 = k93Var2;
                k93Var2.m6090p(false);
            } else {
                f = 18.0f;
                k93Var2.m6065c0(1794589170);
                k93Var2.m6090p(false);
            }
            if (w73Var2 != null) {
                tc5.m10179v(k93Var2, 1794630710, lb5Var, f, k93Var2);
                pr3 pr3VarM8125e2 = j15.f15502I;
                if (pr3VarM8125e2 == null) {
                    or3 or3Var2 = new or3("Outlined.FormatPaint", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i4 = hi9.f12865a;
                    te8 te8Var6 = new te8(bc1.f2448b);
                    vk1 vk1Var = new vk1((byte) 14);
                    vk1Var.m11052F(f, 4.0f);
                    vk1Var.m11049C(f, 3.0f);
                    vk1Var.m11066y(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
                    vk1Var.m11049C(5.0f, 2.0f);
                    vk1Var.m11066y(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                    vk1Var.m11061O(4.0f);
                    vk1Var.m11066y(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
                    vk1Var.m11048B(12.0f);
                    vk1Var.m11066y(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                    vk1Var.m11049C(f, 6.0f);
                    vk1Var.m11048B(1.0f);
                    vk1Var.m11061O(4.0f);
                    vk1Var.m11049C(9.0f, 10.0f);
                    vk1Var.m11061O(11.0f);
                    vk1Var.m11066y(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
                    vk1Var.m11048B(2.0f);
                    vk1Var.m11066y(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                    vk1Var.m11061O(-9.0f);
                    vk1Var.m11048B(8.0f);
                    vk1Var.m11049C(21.0f, 4.0f);
                    vk1Var.m11048B(-3.0f);
                    vk1Var.m11064w();
                    vk1Var.m11052F(16.0f, 6.0f);
                    vk1Var.m11049C(6.0f, 6.0f);
                    vk1Var.m11049C(6.0f, 4.0f);
                    vk1Var.m11048B(10.0f);
                    vk1Var.m11061O(2.0f);
                    vk1Var.m11064w();
                    or3.m8122d(or3Var2, (ArrayList) vk1Var.f37208i, te8Var6);
                    pr3VarM8125e2 = or3Var2.m8125e();
                    j15.f15502I = pr3VarM8125e2;
                }
                m9507f((i2 << 3) & 7168, w73Var2, k93Var2, pr3VarM8125e2, ec4.m2880a((dl8) xj8.f40413D0.getValue(), new Object[0], k93Var2), ec4.m2880a((dl8) xj8.f40415E0.getValue(), new Object[0], k93Var2));
                k93Var2.m6090p(false);
            } else {
                k93Var2.m6065c0(1794842130);
                k93Var2.m6090p(false);
            }
            wv8.m11689h(lb5Var, 28.0f, k93Var2, true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new f47(w73Var, (Object) ob5Var, (Object) w73Var2, w73Var3, i, (byte) 2);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m9507f(int i, w73 w73Var, k93 k93Var, pr3 pr3Var, String str, String str2) {
        int i2;
        w73 w73Var2;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(-99077188);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6070f(pr3Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var2.m6070f(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var2.m6070f(str2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            w73Var2 = w73Var;
            i2 |= k93Var2.m6074h(w73Var2) ? 2048 : 1024;
        } else {
            w73Var2 = w73Var;
        }
        if (k93Var2.m6053T(i2 & 1, (i2 & 1171) != 1170)) {
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM8834C = qp4.m8834C(e72.m2814h(ob8.m7966j(ob8.m7962f(lb5Var, 1.0f), 60.0f, 0.0f, 2), ot7.m8136b(14.0f)), 0.0f, false, null, new tr7(0), w73Var2, 7);
            Object objM6051Q = k93Var2.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new h67((byte) 14);
                k93Var2.m6083l0(objM6051Q);
            }
            ob5 ob5VarM7531R = ni0.m7531R(e38.m2744b(ob5VarM8834C, true, (y73) objM6051Q), 0.0f, 8.0f, 1);
            cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var2, 48);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7531R);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            boolean z = k93Var2.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            qh1 qh1Var = fv7.f10075F;
            tt4.m10372G(qh1Var, k93Var2, cu7VarM628a);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var2, numValueOf);
            tt4.m10369D(k93Var2);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P);
            ob5 ob5VarM7970n = ob8.m7970n(lb5Var, 23.0f);
            long j = bc1.f2451e;
            int i3 = i2;
            lq3.m6935a(pr3Var, null, ob5VarM7970n, j, k93Var2, (i2 & 14) | 3504, 0);
            if4 if4VarM10165h = tc5.m10165h(lb5Var, 18.0f, k93Var2, 1.0f, true);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var2, 0);
            int iHashCode2 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l2 = k93Var2.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, if4VarM10165h);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var2, xc1VarM11457a);
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var2, qh1Var3, k93Var2);
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P2);
            pw8.m8565b(str, null, j, qu4.m8959o(14), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var, ((i3 >> 3) & 14) | 24960, 48, 259946);
            xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 5.0f));
            pw8.m8565b(str2, null, jo7.m5801h(4287664272L), qu4.m8959o(11), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(16), 0, false, 0, 0, null, null, k93Var, ((i3 >> 6) & 14) | 24960, 48, 259946);
            k93Var2 = k93Var;
            k93Var2.m6090p(true);
            k93Var2.m6090p(true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0278hf((Object) pr3Var, (Object) str, (Object) str2, w73Var, i, (byte) 17);
        }
    }

    /* JADX INFO: renamed from: g */
    public static final void m9508g(w73 w73Var, w73 w73Var2, w73 w73Var3, k93 k93Var, int i) {
        w73Var.getClass();
        w73Var2.getClass();
        k93Var.m6067d0(489854291);
        int i2 = i | (k93Var.m6074h(w73Var) ? 4 : 2) | (k93Var.m6074h(w73Var2) ? 32 : 16) | (k93Var.m6074h(w73Var3) ? 256 : 128) | 3072;
        if (k93Var.m6053T(i2 & 1, (i2 & 1171) != 1170)) {
            c98 c98VarM4224C = gp4.m4224C(null, k93Var, 6, 2);
            bz0 bz0VarM5341K = iz1.m5341K(c98VarM4224C, k93Var, 0);
            iz1.m5362i(w73Var, c98VarM4224C, bz0VarM5341K, null, null, 0.0f, false, ot7.m8137c(32.0f, 32.0f, 12), jo7.m5801h(4279308561L), bc1.f2451e, bc1.m1005c(0.58f, bc1.f2448b), null, new ff6((byte) 17), null, e72.m2831y(-892640153, new kh4(w73Var3, bz0VarM5341K, w73Var, w73Var2, (byte) 14), k93Var), k93Var, (i2 & 14) | 905969664, 197040, 17528);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new rw6(w73Var, w73Var2, w73Var3, i, (byte) 3);
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m9509h(jc8 jc8Var, List list, hj1 hj1Var) {
        if (list.isEmpty()) {
            return;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            int iM5585c = jc8Var.m5585c((e93) list.get(i));
            int iM5575M = jc8Var.m5575M(jc8Var.f16031b, jc8Var.m5598q(iM5585c));
            Object obj = iM5575M < jc8Var.m5588f(jc8Var.f16031b, jc8Var.m5598q(iM5585c + 1)) ? jc8Var.f16032c[jc8Var.m5589g(iM5575M)] : ti1.f33974a;
            hj7 hj7Var = obj instanceof hj7 ? (hj7) obj : null;
            if (hj7Var != null) {
                hj7Var.f12917a = hj1Var;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public static int m9510i(int i, Context context, String str) {
        if (str == null) {
            return 1;
        }
        String[] packagesForUid = context.getPackageManager().getPackagesForUid(i);
        if (packagesForUid == null || packagesForUid.length == 0) {
            return 2;
        }
        for (String str2 : packagesForUid) {
            if (str2.equals(str)) {
                return 0;
            }
        }
        return 1;
    }

    /* JADX INFO: renamed from: j */
    public static final ef5 m9511j(b88 b88Var, Object obj, k93 k93Var, int i, int i2) {
        tn2 tn2Var = tn2.f34412i;
        boolean zM6074h = k93Var.m6074h(tn2Var) | k93Var.m6074h(b88Var);
        Object objM6051Q = k93Var.m6051Q();
        if (zM6074h || objM6051Q == ti1.f33974a) {
            objM6051Q = new C0092cf(b88Var, null, (byte) 21);
            k93Var.m6083l0(objM6051Q);
        }
        return vz4.m11209w(obj, b88Var, tn2Var, (m83) objM6051Q, k93Var, (i >> 3) & 14);
    }

    /* JADX INFO: renamed from: k */
    public static final ef5 m9512k(kg8 kg8Var, k93 k93Var) {
        return m9511j(kg8Var, kg8Var.getValue(), k93Var, 0, 0);
    }

    /* JADX INFO: renamed from: l */
    public static nn9 m9513l(k93 k93Var) {
        View view = (View) k93Var.m6078j(AbstractC0097ck.f4517f);
        nn9 nn9VarM9515n = m9515n(view);
        boolean zM6074h = k93Var.m6074h(nn9VarM9515n) | k93Var.m6074h(view);
        Object objM6051Q = k93Var.m6051Q();
        if (zM6074h || objM6051Q == ti1.f33974a) {
            objM6051Q = new xw7(nn9VarM9515n, view, (byte) 28);
            k93Var.m6083l0(objM6051Q);
        }
        ni0.m7542b(nn9VarM9515n, (y73) objM6051Q, k93Var);
        return nn9VarM9515n;
    }

    /* JADX INFO: renamed from: m */
    public static void m9514m(xp3 xp3Var) {
        if (xp3Var != null) {
            try {
                xp3Var.mo115d();
            } catch (RemoteException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public static nn9 m9515n(View view) {
        nn9 nn9Var;
        WeakHashMap weakHashMap = nn9.f24117w;
        synchronized (weakHashMap) {
            Object nn9Var2 = weakHashMap.get(view);
            if (nn9Var2 == null) {
                nn9Var2 = new nn9(view);
                weakHashMap.put(view, nn9Var2);
            }
            nn9Var = (nn9) nn9Var2;
        }
        return nn9Var;
    }

    /* JADX INFO: renamed from: o */
    public static Object m9516o(Object obj, Map map) {
        map.getClass();
        if (map instanceof q05) {
            return ((q05) map).m8596b();
        }
        Object obj2 = map.get(obj);
        if (obj2 != null || map.containsKey(obj)) {
            return obj2;
        }
        throw new NoSuchElementException("Key " + obj + " is missing in the map.");
    }

    /* JADX INFO: renamed from: p */
    public static final boolean m9517p(KeyEvent keyEvent) {
        InputDevice device = keyEvent.getDevice();
        return (device == null || device.isVirtual() || device.getKeyboardType() != 2 || (keyEvent.getFlags() & 2) == 2) ? false : true;
    }

    /* JADX INFO: renamed from: q */
    public static final boolean m9518q(KeyEvent keyEvent) {
        return (keyEvent.getFlags() & 2) == 2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: r */
    public static final Object m9519r(dl8 dl8Var, zz1 zz1Var, fo7 fo7Var, pn1 pn1Var) {
        el8 el8Var;
        if (pn1Var instanceof el8) {
            el8Var = (el8) pn1Var;
            int i = el8Var.f7958m;
            if ((i & Integer.MIN_VALUE) != 0) {
                el8Var.f7958m = i - Integer.MIN_VALUE;
            } else {
                el8Var = new el8(pn1Var);
            }
        } else {
            el8Var = new el8(pn1Var);
        }
        Object objM4148a = el8Var.f7957l;
        int i2 = el8Var.f7958m;
        if (i2 == 0) {
            yy4.m12769w(objM4148a);
            po7 po7VarM5232b = io7.m5232b(dl8Var, fo7Var);
            el8Var.f7958m = 1;
            objM4148a = gl8.m4148a(po7VarM5232b, zz1Var, el8Var);
            ap1 ap1Var = ap1.f1423i;
            if (objM4148a == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(objM4148a);
        }
        objM4148a.getClass();
        return ((zk8) objM4148a).f43513a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: s */
    public static final Object m9520s(dl8 dl8Var, ArrayList arrayList, zz1 zz1Var, fo7 fo7Var, pn1 pn1Var) {
        fl8 fl8Var;
        if (pn1Var instanceof fl8) {
            fl8Var = (fl8) pn1Var;
            int i = fl8Var.f9575n;
            if ((i & Integer.MIN_VALUE) != 0) {
                fl8Var.f9575n = i - Integer.MIN_VALUE;
            } else {
                fl8Var = new fl8(pn1Var);
            }
        } else {
            fl8Var = new fl8(pn1Var);
        }
        Object objM9519r = fl8Var.f9574m;
        int i2 = fl8Var.f9575n;
        if (i2 == 0) {
            yy4.m12769w(objM9519r);
            fl8Var.f9573l = arrayList;
            fl8Var.f9575n = 1;
            objM9519r = m9519r(dl8Var, zz1Var, fo7Var, fl8Var);
            ap1 ap1Var = ap1.f1423i;
            if (objM9519r == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            arrayList = fl8Var.f9573l;
            yy4.m12769w(objM9519r);
        }
        String str = (String) objM9519r;
        xk7 xk7Var = gl8.f11456a;
        str.getClass();
        arrayList.getClass();
        return gl8.f11456a.m12223e(str, new C0764uk(arrayList, (byte) 5));
    }

    /* JADX INFO: renamed from: t */
    public static int m9521t(int i) {
        if (i < 0) {
            return i;
        }
        if (i < 3) {
            return i + 1;
        }
        if (i < 1073741824) {
            return (int) ((i / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    /* JADX INFO: renamed from: u */
    public static Map m9522u(ox5... ox5VarArr) {
        if (ox5VarArr.length <= 0) {
            return xn2.f40641i;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m9521t(ox5VarArr.length));
        m9487B(linkedHashMap, ox5VarArr);
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: v */
    public static Map m9523v(Object obj, Map map) {
        map.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.remove(obj);
        return m9526y(linkedHashMap);
    }

    /* JADX INFO: renamed from: w */
    public static final ArrayList m9524w(Map map, y73 y73Var) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            ai5 ai5Var = (ai5) entry.getValue();
            Boolean boolValueOf = ai5Var != null ? Boolean.valueOf(ai5Var.f857b) : null;
            boolValueOf.getClass();
            if (!boolValueOf.booleanValue() && !ai5Var.f858c) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Set setKeySet = linkedHashMap.keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            if (((Boolean) y73Var.mo37c((String) obj)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0348  */
    /* JADX WARN: Code duplicated, block: B:104:0x0397  */
    /* JADX WARN: Code duplicated, block: B:107:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:109:0x03db  */
    /* JADX WARN: Code duplicated, block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v7, types: [java.lang.Long, v26] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:104:0x0397 -> B:105:0x03b0). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: x */
    public static final java.lang.Object m9525x(p000.yi4 r39, int r40, java.lang.Long r41, boolean r42, boolean r43, p000.v26 r44, p000.pn1 r45) {
        /*
            Method dump skipped, instruction units count: 1023
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.s05.m9525x(yi4, int, java.lang.Long, boolean, boolean, v26, pn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: y */
    public static final Map m9526y(LinkedHashMap linkedHashMap) {
        int size = linkedHashMap.size();
        if (size == 0) {
            return xn2.f40641i;
        }
        if (size != 1) {
            return linkedHashMap;
        }
        Map.Entry entry = (Map.Entry) linkedHashMap.entrySet().iterator().next();
        Map mapSingletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        mapSingletonMap.getClass();
        return mapSingletonMap;
    }

    /* JADX INFO: renamed from: z */
    public static LinkedHashMap m9527z(Map map, Map map2) {
        map.getClass();
        map2.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return linkedHashMap;
    }
}

package p000;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cg2 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f4217m = 1;

    /* JADX INFO: renamed from: n */
    public boolean f4218n;

    /* JADX INFO: renamed from: o */
    public Object f4219o;

    /* JADX INFO: renamed from: p */
    public Object f4220p;

    /* JADX INFO: renamed from: q */
    public Object f4221q;

    /* JADX INFO: renamed from: r */
    public Object f4222r;

    /* JADX INFO: renamed from: s */
    public Object f4223s;

    /* JADX INFO: renamed from: t */
    public Object f4224t;

    /* JADX INFO: renamed from: u */
    public /* synthetic */ Object f4225u;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ Object f4226v;

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ Object f4227w;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ Object f4228x;

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ Object f4229y;

    /* JADX INFO: renamed from: z */
    public final /* synthetic */ Object f4230z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cg2(qn4 qn4Var, C0552ov c0552ov, r42 r42Var, C0249gn c0249gn, it7 it7Var, id0 id0Var, C0133dh c0133dh, mp7 mp7Var, so1 so1Var, ff7 ff7Var, op7 op7Var, Context context, nn1 nn1Var) {
        super(2, nn1Var);
        this.f4219o = qn4Var;
        this.f4220p = c0552ov;
        this.f4221q = r42Var;
        this.f4222r = c0249gn;
        this.f4223s = it7Var;
        this.f4224t = id0Var;
        this.f4225u = c0133dh;
        this.f4226v = mp7Var;
        this.f4227w = so1Var;
        this.f4228x = ff7Var;
        this.f4229y = op7Var;
        this.f4230z = context;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f4217m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return ((cg2) mo6u((nn1) obj2, (hz5) obj)).mo7w(dc9Var);
            default:
                return ((cg2) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        switch (this.f4217m) {
            case 0:
                cg2 cg2Var = new cg2((w73) this.f4226v, (j07) this.f4227w, (fh2) this.f4228x, (t07) this.f4229y, (dg2) this.f4230z, nn1Var);
                cg2Var.f4225u = obj;
                return cg2Var;
            default:
                return new cg2((qn4) this.f4219o, (C0552ov) this.f4220p, (r42) this.f4221q, (C0249gn) this.f4222r, (it7) this.f4223s, (id0) this.f4224t, (C0133dh) this.f4225u, (mp7) this.f4226v, (so1) this.f4227w, (ff7) this.f4228x, (op7) this.f4229y, (Context) this.f4230z, nn1Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0349  */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        String strM2387b;
        LinkedHashMap linkedHashMap;
        fh2 fh2Var;
        w73 w73Var;
        hz5 hz5VarM4804e;
        boolean z;
        hz5 hz5Var;
        Throwable th;
        boolean z2;
        hz5 hz5Var2;
        String str;
        boolean z3;
        Throwable th2;
        Boolean bool;
        byte b = this.f4217m;
        Object obj2 = this.f4230z;
        Object obj3 = this.f4229y;
        Object obj4 = this.f4228x;
        Object obj5 = this.f4227w;
        Object obj6 = this.f4226v;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                t07 t07Var = (t07) obj3;
                w73 w73Var2 = (w73) obj6;
                fh2 fh2Var2 = (fh2) obj4;
                j07 j07Var = (j07) obj5;
                dg2 dg2Var = (dg2) obj2;
                hz5 hz5Var3 = (hz5) this.f4225u;
                boolean z4 = this.f4218n;
                if (!z4) {
                    yy4.m12769w(obj);
                    if (((Boolean) w73Var2.mo240b()).booleanValue()) {
                        long j = j07Var.f15469c;
                        Map map = j07Var.f15472f;
                        List list = j07Var.f15471e;
                        fh2Var2.getClass();
                        sh2 sh2Var = fh2Var2.f9421a;
                        t07Var.getClass();
                        if (z14.m12812k(j07Var.f15468b, t07Var) && j07Var.f15469c == j && j07Var.f15476j == sh2Var.f32274d && z14.m12812k(j07Var.f15477k, sh2Var.f32272b) && z14.m12812k(j07Var.f15478l, sh2Var.f32273c) && z14.m12812k(j07Var.f15475i, fh2Var2.f9423c) && kf2.m6245y(fh2Var2, sh2Var.f32274d) == null && !list.isEmpty()) {
                            ArrayList arrayList = new ArrayList(yb1.m12566V(list, 10));
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                arrayList.add(((vh2) it.next()).f37080b);
                            }
                            if (xb1.m12046Y0(arrayList).equals(map.keySet())) {
                                xk7 xk7Var = dg2.f6094i;
                                strM2387b = dg2Var.m2387b(t07Var);
                                ku2 ku2Var = dg2Var.f6098c;
                                linkedHashMap = new LinkedHashMap(s05.m9521t(map.size()));
                                for (Map.Entry entry : map.entrySet()) {
                                    Object key = entry.getKey();
                                    String str2 = (String) entry.getKey();
                                    w69 w69Var = (w69) entry.getValue();
                                    fh2 fh2Var3 = fh2Var2;
                                    String strM7224l = ml1.m7224l("lane-echo-cache:", strM2387b, "/");
                                    String str3 = w69Var.f38306b;
                                    w73 w73Var3 = w73Var2;
                                    String str4 = w69Var.f38305a;
                                    if (!z14.m12812k(str2, str3) || !ul8.m10761Y(str4, strM7224l, false) || w69Var.f38307c.length() > 0 || w69Var.f38313i != null) {
                                        return Boolean.FALSE;
                                    }
                                    String strM7661w0 = nl8.m7661w0(str4, strM7224l);
                                    if (!dg2.f6095j.m12222d(strM7661w0)) {
                                        return Boolean.FALSE;
                                    }
                                    long jM2386a = dg2Var.m2386a(hz5Var3.m4804e("echo").m4804e(strM2387b).m4804e(strM7661w0.concat(".audio")));
                                    if (jM2386a <= 0) {
                                        return Boolean.FALSE;
                                    }
                                    linkedHashMap.put(key, new mi8(strM7661w0, jM2386a, w69Var.f38311g, w69Var.f38312h, w69Var.f38309e, w69Var.f38310f, w69Var.f38315k));
                                    fh2Var2 = fh2Var3;
                                    w73Var2 = w73Var3;
                                }
                                fh2Var = fh2Var2;
                                w73Var = w73Var2;
                                hz5 hz5VarM4804e2 = hz5Var3.m4804e("echo-editions").m4804e(strM2387b).m4804e(String.valueOf(sh2Var.f32274d));
                                long jMo1131f = ce7.f4136j.mo1131f();
                                vv6.m11125k(16);
                                String strConcat = "art-".concat(jt4.m5874v(16, jMo1131f));
                                hz5VarM4804e = hz5VarM4804e2.m4804e(strConcat);
                                hz5 hz5VarM4804e3 = hz5VarM4804e2.m4804e("edition.tmp");
                                ku2Var.m6394i(hz5VarM4804e2);
                                ku2Var.mo3979j(hz5VarM4804e, true);
                                try {
                                    o83 o83Var = dg2Var.f6100e;
                                    oi8 oi8Var = j07Var.f15473g;
                                    th = null;
                                    this.f4225u = null;
                                    this.f4219o = strM2387b;
                                    this.f4221q = linkedHashMap;
                                    this.f4222r = hz5VarM4804e2;
                                    this.f4220p = strConcat;
                                    this.f4223s = hz5VarM4804e;
                                    this.f4224t = hz5VarM4804e3;
                                    z2 = true;
                                    this.f4218n = true;
                                    if (o83Var.mo272m(ku2Var, hz5VarM4804e, oi8Var, this) == ap1Var) {
                                        return ap1Var;
                                    }
                                    hz5Var2 = hz5VarM4804e2;
                                    str = strConcat;
                                    hz5Var = hz5VarM4804e3;
                                } catch (Throwable th3) {
                                    th = th3;
                                    z = false;
                                    hz5Var = hz5VarM4804e3;
                                    if (!z) {
                                        xk7 xk7Var2 = dg2.f6094i;
                                        dg2Var.m2388c(hz5VarM4804e);
                                    }
                                    xk7 xk7Var3 = dg2.f6094i;
                                    dg2Var.m2388c(hz5Var);
                                    throw th;
                                }
                            }
                        }
                    }
                    return Boolean.FALSE;
                }
                if (!z4) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hz5Var = (hz5) this.f4224t;
                hz5VarM4804e = (hz5) this.f4223s;
                String str5 = (String) this.f4220p;
                hz5Var2 = (hz5) this.f4222r;
                linkedHashMap = (LinkedHashMap) this.f4221q;
                strM2387b = (String) this.f4219o;
                try {
                    yy4.m12769w(obj);
                    str = str5;
                    fh2Var = fh2Var2;
                    w73Var = w73Var2;
                    z2 = true;
                    th = null;
                } catch (Throwable th4) {
                    th = th4;
                    z = false;
                    if (!z) {
                        xk7 xk7Var4 = dg2.f6094i;
                        dg2Var.m2388c(hz5VarM4804e);
                    }
                    xk7 xk7Var5 = dg2.f6094i;
                    dg2Var.m2388c(hz5Var);
                    throw th;
                }
                try {
                    vv7 vv7Var = new vv7(strM2387b, str, iz1.m5350T(fh2Var), j07Var.f15471e, linkedHashMap);
                    k41 k41Var = k41.f17258l;
                    k41 k41VarM10779s = C0769up.m10779s(dg2Var.f6103h.m2764d(vv7.Companion.serializer(), vv7Var));
                    if (k41VarM10779s.f17259i.length > 8388608) {
                        bool = Boolean.FALSE;
                        break;
                    } else {
                        z3 = false;
                        try {
                            te7 te7VarM10901l = v15.m10901l(dg2Var.f6098c.mo3976J(hz5Var, false));
                            try {
                                te7VarM10901l.m10268g(k41VarM10779s);
                                try {
                                    te7VarM10901l.close();
                                    th2 = th;
                                } catch (Throwable th5) {
                                    th2 = th5;
                                }
                            } catch (Throwable th6) {
                                th2 = th6;
                                try {
                                    te7VarM10901l.close();
                                } catch (Throwable th7) {
                                    kf2.m6228h(th2, th7);
                                }
                                break;
                            }
                            if (th2 != null) {
                                throw th2;
                            }
                            qo1 qo1Var = this.f27540j;
                            qo1Var.getClass();
                            b04.m782t(qo1Var);
                            if (((Boolean) w73Var.mo240b()).booleanValue()) {
                                dg2Var.f6098c.mo3978f(hz5Var, hz5Var2.m4804e("edition.json"));
                                try {
                                    List listMo5839y = dg2Var.f6098c.mo5839y(hz5Var2);
                                    if (listMo5839y == null) {
                                        listMo5839y = wn2.f38991i;
                                    }
                                    ArrayList arrayList2 = new ArrayList();
                                    for (Object obj7 : listMo5839y) {
                                        hz5 hz5Var4 = (hz5) obj7;
                                        if (!z14.m12812k(hz5Var4, hz5VarM4804e) && dg2.f6094i.m12222d(hz5Var4.m4801b())) {
                                            arrayList2.add(obj7);
                                        }
                                    }
                                    int size = arrayList2.size();
                                    int i = 0;
                                    while (i < size) {
                                        Object obj8 = arrayList2.get(i);
                                        i++;
                                        dg2Var.m2388c((hz5) obj8);
                                    }
                                    dg2Var.m2388c(hz5Var);
                                    return Boolean.TRUE;
                                } catch (Throwable th8) {
                                    th = th8;
                                    z = z2;
                                    if (!z) {
                                        xk7 xk7Var6 = dg2.f6094i;
                                        dg2Var.m2388c(hz5VarM4804e);
                                    }
                                    xk7 xk7Var7 = dg2.f6094i;
                                    dg2Var.m2388c(hz5Var);
                                    throw th;
                                }
                            }
                            bool = Boolean.FALSE;
                        } catch (Throwable th9) {
                            th = th9;
                            z = z3;
                            if (!z) {
                                xk7 xk7Var8 = dg2.f6094i;
                                dg2Var.m2388c(hz5VarM4804e);
                            }
                            xk7 xk7Var9 = dg2.f6094i;
                            dg2Var.m2388c(hz5Var);
                            throw th;
                        }
                    }
                    dg2Var.m2388c(hz5VarM4804e);
                    dg2Var.m2388c(hz5Var);
                    return bool;
                } catch (Throwable th10) {
                    th = th10;
                    z3 = false;
                }
                break;
            default:
                boolean z5 = this.f4218n;
                if (!z5) {
                    ck7 ck7VarM7217e = ml1.m7217e(obj);
                    qn4 qn4Var = (qn4) this.f4219o;
                    C0552ov c0552ov = (C0552ov) this.f4220p;
                    r42 r42Var = (r42) this.f4221q;
                    fn0 fn0Var = new fn0((C0133dh) this.f4225u, (C0249gn) this.f4222r, c0552ov, (id0) this.f4224t, null, (so1) obj5, r42Var, qn4Var, (ff7) obj4, ck7VarM7217e, (mp7) obj6, (op7) obj3, (it7) this.f4223s, (Context) obj2);
                    this.f4218n = true;
                    if (jt4.m5870r(qn4Var, en4.f8027m, fn0Var, this) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z5) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                return dc9.f5870a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cg2(w73 w73Var, j07 j07Var, fh2 fh2Var, t07 t07Var, dg2 dg2Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f4226v = w73Var;
        this.f4227w = j07Var;
        this.f4228x = fh2Var;
        this.f4229y = t07Var;
        this.f4230z = dg2Var;
    }
}

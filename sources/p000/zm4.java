package p000;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zm4 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f43587m = 0;

    /* JADX INFO: renamed from: n */
    public byte f43588n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ long f43589o;

    /* JADX INFO: renamed from: p */
    public Object f43590p;

    /* JADX INFO: renamed from: q */
    public Object f43591q;

    /* JADX INFO: renamed from: r */
    public Object f43592r;

    /* JADX INFO: renamed from: s */
    public Object f43593s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ Object f43594t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zm4(b45 b45Var, c39 c39Var, long j, m19 m19Var, String str, d39 d39Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f43590p = b45Var;
        this.f43591q = c39Var;
        this.f43589o = j;
        this.f43592r = m19Var;
        this.f43593s = str;
        this.f43594t = d39Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f43587m;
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
        }
        return ((zm4) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f43587m;
        Object obj2 = this.f43594t;
        switch (b) {
            case 0:
                return new zm4((an4) this.f43592r, this.f43589o, (sm4) obj2, nn1Var);
            case 1:
                return new zm4((em6) this.f43593s, this.f43589o, (String) obj2, nn1Var);
            case 2:
                return new zm4((wo6) this.f43590p, (String) this.f43591q, (en6) this.f43592r, (String) this.f43593s, this.f43589o, (cn6) obj2, nn1Var);
            default:
                return new zm4((b45) this.f43590p, (c39) this.f43591q, this.f43589o, (m19) this.f43592r, (String) this.f43593s, (d39) obj2, nn1Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0442  */
    /* JADX WARN: Code duplicated, block: B:108:0x0450  */
    /* JADX WARN: Code duplicated, block: B:110:0x0456  */
    /* JADX WARN: Code duplicated, block: B:111:0x0469  */
    /* JADX WARN: Code duplicated, block: B:198:0x0623  */
    /* JADX WARN: Code duplicated, block: B:200:0x0627  */
    /* JADX WARN: Code duplicated, block: B:201:0x0631  */
    /* JADX WARN: Code duplicated, block: B:203:0x0642  */
    /* JADX WARN: Code duplicated, block: B:204:0x064d  */
    /* JADX WARN: Code duplicated, block: B:206:0x0653  */
    /* JADX WARN: Code duplicated, block: B:207:0x065e  */
    /* JADX WARN: Code duplicated, block: B:209:0x066d  */
    /* JADX WARN: Code duplicated, block: B:213:0x0683  */
    /* JADX WARN: Code duplicated, block: B:215:0x0687  */
    /* JADX WARN: Code duplicated, block: B:216:0x0692  */
    /* JADX WARN: Code duplicated, block: B:218:0x0696  */
    /* JADX WARN: Code duplicated, block: B:221:0x06ab  */
    /* JADX WARN: Code duplicated, block: B:227:0x06d1  */
    /* JADX WARN: Code duplicated, block: B:229:0x06e4  */
    /* JADX WARN: Code duplicated, block: B:233:0x06ff  */
    /* JADX WARN: Code duplicated, block: B:235:0x0705  */
    /* JADX WARN: Code duplicated, block: B:238:0x070f  */
    /* JADX WARN: Code duplicated, block: B:248:0x074a  */
    /* JADX WARN: Code duplicated, block: B:251:0x0758  */
    /* JADX WARN: Code duplicated, block: B:252:0x075c  */
    /* JADX WARN: Code duplicated, block: B:254:0x075f  */
    /* JADX WARN: Code duplicated, block: B:255:0x0764  */
    /* JADX WARN: Code duplicated, block: B:257:0x0767  */
    /* JADX WARN: Code duplicated, block: B:258:0x076a  */
    /* JADX WARN: Code duplicated, block: B:261:0x0770  */
    /* JADX WARN: Code duplicated, block: B:262:0x0774  */
    /* JADX WARN: Code duplicated, block: B:264:0x0777  */
    /* JADX WARN: Code duplicated, block: B:267:0x078d  */
    /* JADX WARN: Code duplicated, block: B:271:0x07ad  */
    /* JADX WARN: Code duplicated, block: B:30:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:332:0x06ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:334:0x06a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:336:0x06ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:338:0x06e7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:339:0x071e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:340:0x072a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:341:? A[LOOP:6: B:236:0x0709->B:341:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:347:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:348:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:358:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:359:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x0138  */
    /* JADX WARN: Code duplicated, block: B:42:0x0150  */
    /* JADX WARN: Code duplicated, block: B:44:0x0154  */
    /* JADX WARN: Code duplicated, block: B:46:0x0162  */
    /* JADX WARN: Code duplicated, block: B:64:0x0277  */
    /* JADX WARN: Code duplicated, block: B:65:0x0285  */
    /* JADX WARN: Code duplicated, block: B:67:0x028a  */
    /* JADX WARN: Code duplicated, block: B:68:0x029d  */
    /* JADX WARN: Code duplicated, block: B:69:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:79:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:84:0x0304  */
    /* JADX WARN: Code duplicated, block: B:86:0x0308  */
    /* JADX WARN: Code duplicated, block: B:88:0x031a  */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        Object value;
        xf5 xf5Var;
        sm4 sm4Var;
        an4 an4Var;
        xf5 xf5Var2;
        Object obj2;
        Object objMo37c;
        String str;
        Object objMo5o;
        qq7 qq7Var;
        jk4 jk4Var;
        re9 re9VarM12595y;
        Object objMo5o2;
        String str2;
        jk4 jk4Var2;
        qq7 pq7Var;
        String str3;
        ArrayList arrayList;
        HashSet hashSet;
        ArrayList arrayList2;
        int size;
        int i;
        qo1 qo1Var;
        List listM12032L0;
        Object objMo5o3;
        qq7 pq7Var2;
        Iterator it;
        Object obj3;
        List list;
        jk4 jk4Var3;
        String str4;
        mg8 mg8Var;
        Object value2;
        fm6 fm6Var;
        pq7 pq7Var3;
        List list2;
        List list3;
        nq7 nq7Var;
        String strM12585o;
        uk5 uk5Var;
        Object objM6409a;
        Object objM6409a2;
        Object objM1524F;
        t29 t29Var;
        String str5;
        Object objM839a;
        Object objM839a2;
        qq7 qq7Var2;
        ar1 ar1Var;
        qq7 qq7Var3;
        String str6;
        String str7;
        byte b = this.f43587m;
        qo1 qo1Var2 = this.f27540j;
        ap1 ap1Var = ap1.f1423i;
        dc9 dc9Var = dc9.f5870a;
        long j = this.f43589o;
        Object obj4 = this.f43594t;
        switch (b) {
            case 0:
                an4 an4Var2 = (an4) this.f43592r;
                byte b2 = this.f43588n;
                try {
                    try {
                        if (b2 == 0) {
                            yy4.m12769w(obj);
                            xf5 xf5Var3 = an4Var2.f1105n;
                            sm4 sm4Var2 = (sm4) obj4;
                            this.f43590p = xf5Var3;
                            this.f43591q = an4Var2;
                            this.f43593s = sm4Var2;
                            this.f43588n = (byte) 1;
                            if (xf5Var3.mo11012f(this) == ap1Var) {
                                return ap1Var;
                            }
                            xf5Var = xf5Var3;
                            sm4Var = sm4Var2;
                            an4Var = an4Var2;
                        } else {
                            if (b2 != 1) {
                                if (b2 != 2) {
                                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                xf5Var2 = (xf5) this.f43590p;
                                try {
                                    yy4.m12769w(obj);
                                    obj2 = null;
                                    xf5Var2.mo11013g(obj2);
                                    return dc9Var;
                                } catch (Throwable th) {
                                    th = th;
                                    xf5Var2.mo11013g(null);
                                    throw th;
                                }
                            }
                            sm4Var = (sm4) this.f43593s;
                            an4Var = (an4) this.f43591q;
                            xf5Var = (xf5) this.f43590p;
                            yy4.m12769w(obj);
                        }
                        bx1 bx1Var = an4Var.f1095d;
                        this.f43590p = xf5Var;
                        obj2 = null;
                        this.f43591q = null;
                        this.f43593s = null;
                        this.f43588n = (byte) 2;
                        if (bx1Var.m1361a(sm4Var, this) == ap1Var) {
                            return ap1Var;
                        }
                        xf5Var2 = xf5Var;
                        xf5Var2.mo11013g(obj2);
                        return dc9Var;
                    } catch (Throwable th2) {
                        th = th2;
                        xf5Var2 = xf5Var;
                        xf5Var2.mo11013g(null);
                        throw th;
                    }
                } catch (IOException unused) {
                    if (an4Var2.f1104m == j) {
                        mg8 mg8Var2 = an4Var2.f1097f;
                        do {
                            value = mg8Var2.getValue();
                        } while (!mg8Var2.m7179k(value, new xk4(((xk4) value).f40513a, jd4.m5641b(mc4.f21402N3, new Object[0]))));
                    }
                }
                break;
            case 1:
                String str8 = (String) obj4;
                em6 em6Var = (em6) this.f43593s;
                byte b3 = this.f43588n;
                wn2 wn2Var = wn2.f38991i;
                if (b3 != 0) {
                    if (b3 == 1) {
                        yy4.m12769w(obj);
                        objMo37c = obj;
                    } else {
                        if (b3 == 2) {
                            str = (String) this.f43590p;
                            yy4.m12769w(obj);
                            objMo5o = obj;
                            qq7Var = (qq7) objMo5o;
                            qo1Var2.getClass();
                            b04.m782t(qo1Var2);
                            if (em6Var.m3020a(j)) {
                                if (qq7Var instanceof nq7) {
                                    em6Var.m3023d((uk5) ((nq7) qq7Var).f24238a);
                                } else {
                                    qq7Var.getClass();
                                    jk4Var = (jk4) ((pq7) qq7Var).f27693a;
                                    if (z14.m12812k(jk4Var.f16351a, str8)) {
                                        re9VarM12595y = yb4.m12595y(jk4Var);
                                        if (re9VarM12595y != null) {
                                            pq7Var = new pq7(zl5.m13004D(re9VarM12595y));
                                            str3 = str;
                                        } else {
                                            zh6 zh6Var = em6Var.f7985c;
                                            this.f43590p = str;
                                            this.f43591q = jk4Var;
                                            this.f43588n = (byte) 3;
                                            objMo5o2 = zh6Var.mo5o(str8, this);
                                            if (objMo5o2 != ap1Var) {
                                                return ap1Var;
                                            }
                                            str2 = str;
                                            jk4Var2 = jk4Var;
                                            pq7Var = (qq7) objMo5o2;
                                            str3 = str2;
                                            jk4Var = jk4Var2;
                                        }
                                        qo1Var2.getClass();
                                        b04.m782t(qo1Var2);
                                        if (em6Var.m3020a(j)) {
                                            if (pq7Var instanceof nq7) {
                                                em6Var.m3023d((uk5) ((nq7) pq7Var).f24238a);
                                            } else {
                                                if (!(pq7Var instanceof pq7)) {
                                                    fr2.m3615n();
                                                    return null;
                                                }
                                                Iterable iterable = (Iterable) ((pq7) pq7Var).f27693a;
                                                arrayList = new ArrayList();
                                                for (Object obj5 : iterable) {
                                                    if (!nl8.m7654p0(((re9) obj5).f30389g)) {
                                                        arrayList.add(obj5);
                                                    }
                                                }
                                                hashSet = new HashSet();
                                                arrayList2 = new ArrayList();
                                                size = arrayList.size();
                                                i = 0;
                                                while (true) {
                                                    qo1Var = qo1Var2;
                                                    if (i < size) {
                                                        obj3 = arrayList.get(i);
                                                        int i2 = i + 1;
                                                        if (hashSet.add(((re9) obj3).f30389g)) {
                                                            arrayList2.add(obj3);
                                                        }
                                                        i = i2;
                                                        qo1Var2 = qo1Var;
                                                    } else {
                                                        listM12032L0 = xb1.m12032L0(arrayList2, new j70(jk4Var, (byte) 18));
                                                        if (!z14.m12812k(str3, jk4Var.f16357g)) {
                                                            if (!listM12032L0.isEmpty()) {
                                                                it = listM12032L0.iterator();
                                                                while (true) {
                                                                    if (it.hasNext()) {
                                                                        if (z14.m12812k(((re9) it.next()).f30389g, str3)) {
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            pq7Var2 = new pq7(wn2Var);
                                                            list = listM12032L0;
                                                            jk4Var3 = jk4Var;
                                                            str4 = str3;
                                                            qo1Var.getClass();
                                                            b04.m782t(qo1Var);
                                                            if (em6Var.m3020a(j)) {
                                                                mg8Var = em6Var.f7993k;
                                                                do {
                                                                    value2 = mg8Var.getValue();
                                                                    fm6Var = (fm6) value2;
                                                                    if (pq7Var2 instanceof pq7) {
                                                                        pq7Var3 = (pq7) pq7Var2;
                                                                    } else {
                                                                        pq7Var3 = null;
                                                                    }
                                                                    if (pq7Var3 != null) {
                                                                        list2 = (List) pq7Var3.f27693a;
                                                                    } else {
                                                                        list2 = null;
                                                                    }
                                                                    if (list2 == null) {
                                                                        list3 = wn2Var;
                                                                    } else {
                                                                        list3 = list2;
                                                                    }
                                                                    if (pq7Var2 instanceof nq7) {
                                                                        nq7Var = (nq7) pq7Var2;
                                                                    } else {
                                                                        nq7Var = null;
                                                                    }
                                                                    if (nq7Var != null) {
                                                                        strM12585o = null;
                                                                    } else {
                                                                        strM12585o = null;
                                                                    }
                                                                } while (!mg8Var.m7179k(value2, fm6.m3580c(fm6Var, jk4Var3, str4, list, false, false, null, null, null, false, list3, null, strM12585o, xn2.f40641i, 4577)));
                                                            }
                                                        }
                                                        zh6 zh6Var2 = em6Var.f7991i;
                                                        this.f43590p = str3;
                                                        this.f43591q = jk4Var;
                                                        this.f43592r = listM12032L0;
                                                        this.f43588n = (byte) 4;
                                                        objMo5o3 = zh6Var2.mo5o(str8, this);
                                                        if (objMo5o3 == ap1Var) {
                                                            return ap1Var;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        em6Var.m3023d(new rk5("Unexpected playlist"));
                                    }
                                }
                            }
                            return dc9Var;
                        }
                        if (b3 == 3) {
                            jk4Var2 = (jk4) this.f43591q;
                            str2 = (String) this.f43590p;
                            yy4.m12769w(obj);
                            objMo5o2 = obj;
                            pq7Var = (qq7) objMo5o2;
                            str3 = str2;
                            jk4Var = jk4Var2;
                            qo1Var2.getClass();
                            b04.m782t(qo1Var2);
                            if (em6Var.m3020a(j)) {
                                if (pq7Var instanceof nq7) {
                                    em6Var.m3023d((uk5) ((nq7) pq7Var).f24238a);
                                } else {
                                    if (!(pq7Var instanceof pq7)) {
                                        fr2.m3615n();
                                        return null;
                                    }
                                    Iterable iterable2 = (Iterable) ((pq7) pq7Var).f27693a;
                                    arrayList = new ArrayList();
                                    while (r2.hasNext()) {
                                        if (!nl8.m7654p0(((re9) obj5).f30389g)) {
                                            arrayList.add(obj5);
                                        }
                                    }
                                    hashSet = new HashSet();
                                    arrayList2 = new ArrayList();
                                    size = arrayList.size();
                                    i = 0;
                                    while (true) {
                                        qo1Var = qo1Var2;
                                        if (i < size) {
                                            obj3 = arrayList.get(i);
                                            int i3 = i + 1;
                                            if (hashSet.add(((re9) obj3).f30389g)) {
                                                arrayList2.add(obj3);
                                            }
                                            i = i3;
                                            qo1Var2 = qo1Var;
                                        } else {
                                            listM12032L0 = xb1.m12032L0(arrayList2, new j70(jk4Var, (byte) 18));
                                            if (!z14.m12812k(str3, jk4Var.f16357g)) {
                                                if (!listM12032L0.isEmpty()) {
                                                    it = listM12032L0.iterator();
                                                    while (true) {
                                                        if (it.hasNext()) {
                                                            if (z14.m12812k(((re9) it.next()).f30389g, str3)) {
                                                            }
                                                        }
                                                    }
                                                }
                                                pq7Var2 = new pq7(wn2Var);
                                                list = listM12032L0;
                                                jk4Var3 = jk4Var;
                                                str4 = str3;
                                                qo1Var.getClass();
                                                b04.m782t(qo1Var);
                                                if (em6Var.m3020a(j)) {
                                                    mg8Var = em6Var.f7993k;
                                                    do {
                                                        value2 = mg8Var.getValue();
                                                        fm6Var = (fm6) value2;
                                                        if (pq7Var2 instanceof pq7) {
                                                            pq7Var3 = (pq7) pq7Var2;
                                                        } else {
                                                            pq7Var3 = null;
                                                        }
                                                        if (pq7Var3 != null) {
                                                            list2 = (List) pq7Var3.f27693a;
                                                        } else {
                                                            list2 = null;
                                                        }
                                                        if (list2 == null) {
                                                            list3 = wn2Var;
                                                        } else {
                                                            list3 = list2;
                                                        }
                                                        if (pq7Var2 instanceof nq7) {
                                                            nq7Var = (nq7) pq7Var2;
                                                        } else {
                                                            nq7Var = null;
                                                        }
                                                        if (nq7Var != null || (uk5Var = (uk5) nq7Var.f24238a) == null) {
                                                            strM12585o = null;
                                                        } else {
                                                            strM12585o = yb4.m12585o(uk5Var, jd4.m5641b(mc4.f21857r2, new Object[0]));
                                                        }
                                                    } while (!mg8Var.m7179k(value2, fm6.m3580c(fm6Var, jk4Var3, str4, list, false, false, null, null, null, false, list3, null, strM12585o, xn2.f40641i, 4577)));
                                                }
                                            }
                                            zh6 zh6Var3 = em6Var.f7991i;
                                            this.f43590p = str3;
                                            this.f43591q = jk4Var;
                                            this.f43592r = listM12032L0;
                                            this.f43588n = (byte) 4;
                                            objMo5o3 = zh6Var3.mo5o(str8, this);
                                            if (objMo5o3 == ap1Var) {
                                                return ap1Var;
                                            }
                                        }
                                    }
                                }
                            }
                            return dc9Var;
                        }
                        if (b3 != 4) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        listM12032L0 = (List) this.f43592r;
                        jk4Var = (jk4) this.f43591q;
                        str3 = (String) this.f43590p;
                        yy4.m12769w(obj);
                        qo1Var = qo1Var2;
                        objMo5o3 = obj;
                    }
                    pq7Var2 = (qq7) objMo5o3;
                    list = listM12032L0;
                    jk4Var3 = jk4Var;
                    str4 = str3;
                    qo1Var.getClass();
                    b04.m782t(qo1Var);
                    if (em6Var.m3020a(j)) {
                        mg8Var = em6Var.f7993k;
                        do {
                            value2 = mg8Var.getValue();
                            fm6Var = (fm6) value2;
                            if (pq7Var2 instanceof pq7) {
                                pq7Var3 = (pq7) pq7Var2;
                            } else {
                                pq7Var3 = null;
                            }
                            if (pq7Var3 != null) {
                                list2 = (List) pq7Var3.f27693a;
                            } else {
                                list2 = null;
                            }
                            if (list2 == null) {
                                list3 = wn2Var;
                            } else {
                                list3 = list2;
                            }
                            if (pq7Var2 instanceof nq7) {
                                nq7Var = (nq7) pq7Var2;
                            } else {
                                nq7Var = null;
                            }
                            if (nq7Var != null) {
                                strM12585o = null;
                            } else {
                                strM12585o = null;
                            }
                        } while (!mg8Var.m7179k(value2, fm6.m3580c(fm6Var, jk4Var3, str4, list, false, false, null, null, null, false, list3, null, strM12585o, xn2.f40641i, 4577)));
                    }
                    return dc9Var;
                }
                yy4.m12769w(obj);
                C0887xw c0887xw = em6Var.f7986d;
                this.f43588n = (byte) 1;
                objMo37c = c0887xw.mo37c(this);
                if (objMo37c == ap1Var) {
                    return ap1Var;
                }
                qq7 qq7Var4 = (qq7) objMo37c;
                qo1Var2.getClass();
                b04.m782t(qo1Var2);
                if (em6Var.m3020a(j)) {
                    if (qq7Var4 instanceof nq7) {
                        em6Var.m3023d((uk5) ((nq7) qq7Var4).f24238a);
                    } else {
                        qq7Var4.getClass();
                        Object obj6 = ((pq7) qq7Var4).f27693a;
                        if (nl8.m7654p0((String) obj6)) {
                            obj6 = null;
                        }
                        str = (String) obj6;
                        if (str == null) {
                            em6Var.m3023d(sk5.f32500i);
                        } else {
                            y36 y36Var = em6Var.f7984b;
                            this.f43590p = str;
                            this.f43588n = (byte) 2;
                            objMo5o = y36Var.mo5o(str8, this);
                            if (objMo5o == ap1Var) {
                                return ap1Var;
                            }
                            qq7Var = (qq7) objMo5o;
                            qo1Var2.getClass();
                            b04.m782t(qo1Var2);
                            if (em6Var.m3020a(j)) {
                                if (qq7Var instanceof nq7) {
                                    em6Var.m3023d((uk5) ((nq7) qq7Var).f24238a);
                                } else {
                                    qq7Var.getClass();
                                    jk4Var = (jk4) ((pq7) qq7Var).f27693a;
                                    if (z14.m12812k(jk4Var.f16351a, str8)) {
                                        em6Var.m3023d(new rk5("Unexpected playlist"));
                                    } else {
                                        re9VarM12595y = yb4.m12595y(jk4Var);
                                        if (re9VarM12595y != null) {
                                            pq7Var = new pq7(zl5.m13004D(re9VarM12595y));
                                            str3 = str;
                                        } else {
                                            zh6 zh6Var4 = em6Var.f7985c;
                                            this.f43590p = str;
                                            this.f43591q = jk4Var;
                                            this.f43588n = (byte) 3;
                                            objMo5o2 = zh6Var4.mo5o(str8, this);
                                            if (objMo5o2 != ap1Var) {
                                                return ap1Var;
                                            }
                                            str2 = str;
                                            jk4Var2 = jk4Var;
                                            pq7Var = (qq7) objMo5o2;
                                            str3 = str2;
                                            jk4Var = jk4Var2;
                                        }
                                        qo1Var2.getClass();
                                        b04.m782t(qo1Var2);
                                        if (em6Var.m3020a(j)) {
                                            if (pq7Var instanceof nq7) {
                                                em6Var.m3023d((uk5) ((nq7) pq7Var).f24238a);
                                            } else {
                                                if (!(pq7Var instanceof pq7)) {
                                                    fr2.m3615n();
                                                    return null;
                                                }
                                                Iterable iterable3 = (Iterable) ((pq7) pq7Var).f27693a;
                                                arrayList = new ArrayList();
                                                while (r2.hasNext()) {
                                                    if (!nl8.m7654p0(((re9) obj5).f30389g)) {
                                                        arrayList.add(obj5);
                                                    }
                                                }
                                                hashSet = new HashSet();
                                                arrayList2 = new ArrayList();
                                                size = arrayList.size();
                                                i = 0;
                                                while (true) {
                                                    qo1Var = qo1Var2;
                                                    if (i < size) {
                                                        obj3 = arrayList.get(i);
                                                        int i4 = i + 1;
                                                        if (hashSet.add(((re9) obj3).f30389g)) {
                                                            arrayList2.add(obj3);
                                                        }
                                                        i = i4;
                                                        qo1Var2 = qo1Var;
                                                    } else {
                                                        listM12032L0 = xb1.m12032L0(arrayList2, new j70(jk4Var, (byte) 18));
                                                        if (!z14.m12812k(str3, jk4Var.f16357g)) {
                                                            if (!listM12032L0.isEmpty()) {
                                                                it = listM12032L0.iterator();
                                                                while (true) {
                                                                    if (it.hasNext()) {
                                                                        if (z14.m12812k(((re9) it.next()).f30389g, str3)) {
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            pq7Var2 = new pq7(wn2Var);
                                                            list = listM12032L0;
                                                            jk4Var3 = jk4Var;
                                                            str4 = str3;
                                                            qo1Var.getClass();
                                                            b04.m782t(qo1Var);
                                                            if (em6Var.m3020a(j)) {
                                                                mg8Var = em6Var.f7993k;
                                                                do {
                                                                    value2 = mg8Var.getValue();
                                                                    fm6Var = (fm6) value2;
                                                                    if (pq7Var2 instanceof pq7) {
                                                                        pq7Var3 = (pq7) pq7Var2;
                                                                    } else {
                                                                        pq7Var3 = null;
                                                                    }
                                                                    if (pq7Var3 != null) {
                                                                        list2 = (List) pq7Var3.f27693a;
                                                                    } else {
                                                                        list2 = null;
                                                                    }
                                                                    if (list2 == null) {
                                                                        list3 = wn2Var;
                                                                    } else {
                                                                        list3 = list2;
                                                                    }
                                                                    if (pq7Var2 instanceof nq7) {
                                                                        nq7Var = (nq7) pq7Var2;
                                                                    } else {
                                                                        nq7Var = null;
                                                                    }
                                                                    if (nq7Var != null) {
                                                                        strM12585o = null;
                                                                    } else {
                                                                        strM12585o = null;
                                                                    }
                                                                } while (!mg8Var.m7179k(value2, fm6.m3580c(fm6Var, jk4Var3, str4, list, false, false, null, null, null, false, list3, null, strM12585o, xn2.f40641i, 4577)));
                                                            }
                                                        }
                                                        zh6 zh6Var5 = em6Var.f7991i;
                                                        this.f43590p = str3;
                                                        this.f43591q = jk4Var;
                                                        this.f43592r = listM12032L0;
                                                        this.f43588n = (byte) 4;
                                                        objMo5o3 = zh6Var5.mo5o(str8, this);
                                                        if (objMo5o3 == ap1Var) {
                                                            return ap1Var;
                                                        }
                                                        pq7Var2 = (qq7) objMo5o3;
                                                        list = listM12032L0;
                                                        jk4Var3 = jk4Var;
                                                        str4 = str3;
                                                        qo1Var.getClass();
                                                        b04.m782t(qo1Var);
                                                        if (em6Var.m3020a(j)) {
                                                            mg8Var = em6Var.f7993k;
                                                            do {
                                                                value2 = mg8Var.getValue();
                                                                fm6Var = (fm6) value2;
                                                                if (pq7Var2 instanceof pq7) {
                                                                    pq7Var3 = (pq7) pq7Var2;
                                                                } else {
                                                                    pq7Var3 = null;
                                                                }
                                                                if (pq7Var3 != null) {
                                                                    list2 = (List) pq7Var3.f27693a;
                                                                } else {
                                                                    list2 = null;
                                                                }
                                                                if (list2 == null) {
                                                                    list3 = wn2Var;
                                                                } else {
                                                                    list3 = list2;
                                                                }
                                                                if (pq7Var2 instanceof nq7) {
                                                                    nq7Var = (nq7) pq7Var2;
                                                                } else {
                                                                    nq7Var = null;
                                                                }
                                                                if (nq7Var != null) {
                                                                    strM12585o = null;
                                                                } else {
                                                                    strM12585o = null;
                                                                }
                                                            } while (!mg8Var.m7179k(value2, fm6.m3580c(fm6Var, jk4Var3, str4, list, false, false, null, null, null, false, list3, null, strM12585o, xn2.f40641i, 4577)));
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return dc9Var;
            case 2:
                String str9 = (String) this.f43591q;
                String str10 = (String) this.f43593s;
                wo6 wo6Var = (wo6) this.f43590p;
                byte b4 = this.f43588n;
                try {
                    try {
                        if (b4 != 0) {
                            if (b4 == 1) {
                                yy4.m12769w(obj);
                            } else {
                                if (b4 != 2) {
                                    if (b4 == 3) {
                                        yy4.m12769w(obj);
                                        objM6409a = obj;
                                        ((InterfaceC0518ny) objM6409a).getClass();
                                        return dc9Var;
                                    }
                                    if (b4 != 4) {
                                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    yy4.m12769w(obj);
                                    objM6409a2 = obj;
                                    ((InterfaceC0518ny) objM6409a2).getClass();
                                    return dc9Var;
                                }
                                yy4.m12769w(obj);
                            }
                            return dc9Var;
                        }
                        yy4.m12769w(obj);
                        ul6 ul6Var = ((en6) this.f43592r).f8032c;
                        String str11 = (String) this.f43593s;
                        this.f43588n = (byte) 1;
                        if (wo6Var.m11660q(str9, ul6Var, str11, this.f43589o, this) == ap1Var) {
                            return ap1Var;
                        }
                        if (str9.equals("lane_likes") && wo6Var.m11638Q(j, str10)) {
                            List list4 = ((cn6) obj4).f4672a.f39171c;
                            ArrayList arrayList3 = new ArrayList();
                            for (Object obj7 : list4) {
                                if (z14.m12812k(((qr6) obj7).f29262a, "remove")) {
                                    arrayList3.add(obj7);
                                }
                            }
                            ArrayList arrayList4 = new ArrayList(yb1.m12566V(arrayList3, 10));
                            int size2 = arrayList3.size();
                            int i5 = 0;
                            while (i5 < size2) {
                                Object obj8 = arrayList3.get(i5);
                                i5++;
                                arrayList4.add(((qr6) obj8).f29263b);
                            }
                            List listM12040T0 = xb1.m12040T0(xb1.m12044X0(arrayList4));
                            if (!listM12040T0.isEmpty()) {
                                s84 s84Var = wo6Var.f39061i;
                                Long l = new Long(j);
                                this.f43588n = (byte) 2;
                                if (s84Var.mo272m(listM12040T0, str10, l, this) == ap1Var) {
                                    return ap1Var;
                                }
                            }
                        }
                    } catch (CancellationException e) {
                        throw e;
                    } catch (kd0 e2) {
                        e2.f17620i.getClass();
                    } catch (m48 e3) {
                        e3.getMessage();
                    } catch (m58 e4) {
                        this.f43588n = (byte) 4;
                        objM6409a2 = AbstractC0405kw.m6409a(e4.f13224i, null, this);
                        if (objM6409a2 == ap1Var) {
                            return ap1Var;
                        }
                    } catch (qa1 e5) {
                        this.f43588n = (byte) 3;
                        objM6409a = AbstractC0405kw.m6409a(e5.f13224i, null, this);
                        if (objM6409a == ap1Var) {
                            return ap1Var;
                        }
                    }
                    break;
                } catch (IOException | Exception unused2) {
                }
                return dc9Var;
            default:
                d39 d39Var = (d39) obj4;
                String str12 = d39Var.f5458l;
                String str13 = (String) this.f43593s;
                b45 b45Var = (b45) this.f43590p;
                m19 m19Var = (m19) this.f43592r;
                c39 c39Var = (c39) this.f43591q;
                mg8 mg8Var3 = c39Var.f3658j;
                byte b5 = this.f43588n;
                if (b5 == 0) {
                    yy4.m12769w(obj);
                    if (b45Var != null) {
                        this.f43588n = (byte) 1;
                        objM1524F = c39Var.m1524F(j, this);
                        if (objM1524F == ap1Var) {
                            return ap1Var;
                        }
                    }
                    t29Var = c39Var.f3650b;
                    if (m19Var == null) {
                        String str14 = d39Var.f5462p;
                        this.f43588n = (byte) 2;
                        a29 a29Var = (a29) t29Var;
                        if (!nl8.m7654p0(str13) || (nl8.m7654p0(str12) && (str14 == null || nl8.m7654p0(str14)))) {
                            objM839a2 = b29.m839a();
                        } else {
                            objM839a2 = a29Var.m78d(new lq8(a29Var, str12, str13, str14, null, (byte) 1), new C0768uo(2, (nn1) null, (byte) 11), this);
                        }
                        if (objM839a2 == ap1Var) {
                            return ap1Var;
                        }
                        qq7Var2 = (qq7) objM839a2;
                        qo1Var2.getClass();
                        b04.m782t(qo1Var2);
                        if (c39Var.m1545w(j)) {
                            if (qq7Var2 instanceof pq7) {
                                ar1Var = (ar1) ((pq7) qq7Var2).f27693a;
                                if (z14.m12812k(ar1Var.f1504d, str13)) {
                                    c39Var.m1529K(jd4.m5641b(mc4.f21280F1, new Object[0]));
                                } else {
                                    c39Var.m1529K(jd4.m5641b(mc4.f21280F1, new Object[0]));
                                }
                            } else {
                                if (qq7Var2 instanceof nq7) {
                                    fr2.m3615n();
                                    return null;
                                }
                                c39Var.m1528J((uk5) ((nq7) qq7Var2).f24238a, jd4.m5641b(mc4.f21492T3, new Object[0]), b45Var);
                            }
                        }
                        return dc9Var;
                    }
                    str5 = m19Var.f20684a;
                    String str15 = m19Var.f20685b;
                    String str16 = d39Var.f5462p;
                    this.f43588n = (byte) 3;
                    a29 a29Var2 = (a29) t29Var;
                    if (!nl8.m7654p0(str5) || nl8.m7654p0(str15) || (nl8.m7654p0(str12) && (str16 == null || nl8.m7654p0(str16)))) {
                        objM839a = b29.m839a();
                    } else {
                        objM839a = a29Var2.m78d(new C0879xo(a29Var2, str5, str12, str16, str15, (nn1) null), new C0768uo(2, (nn1) null, (byte) 13), this);
                    }
                    if (objM839a == ap1Var) {
                        return ap1Var;
                    }
                    qq7Var3 = (qq7) objM839a;
                    qo1Var2.getClass();
                    b04.m782t(qo1Var2);
                    if (c39Var.m1545w(j)) {
                        if (qq7Var3 instanceof pq7) {
                            gr1 gr1Var = (gr1) ((pq7) qq7Var3).f27693a;
                            str6 = gr1Var.f11664b;
                            str7 = m19Var.f20684a;
                            String str17 = m19Var.f20684a;
                            if (z14.m12812k(str6, str7)) {
                                c39Var.m1529K(jd4.m5641b(mc4.f21295G1, new Object[0]));
                            } else {
                                c39Var.m1529K(jd4.m5641b(mc4.f21295G1, new Object[0]));
                            }
                        } else {
                            if (!(qq7Var3 instanceof nq7)) {
                                fr2.m3615n();
                                return null;
                            }
                            c39Var.m1528J((uk5) ((nq7) qq7Var3).f24238a, jd4.m5641b(mc4.f21522V3, new Object[0]), b45Var);
                        }
                    }
                    return dc9Var;
                }
                if (b5 != 1) {
                    if (b5 == 2) {
                        yy4.m12769w(obj);
                        objM839a2 = obj;
                        j = j;
                        str13 = str13;
                        qq7Var2 = (qq7) objM839a2;
                        qo1Var2.getClass();
                        b04.m782t(qo1Var2);
                        if (c39Var.m1545w(j)) {
                            if (qq7Var2 instanceof pq7) {
                                ar1Var = (ar1) ((pq7) qq7Var2).f27693a;
                                if (z14.m12812k(ar1Var.f1504d, str13) || nl8.m7654p0(ar1Var.f1501a)) {
                                    c39Var.m1529K(jd4.m5641b(mc4.f21280F1, new Object[0]));
                                } else {
                                    String str18 = ar1Var.f1501a;
                                    String strM5641b = ((d39) mg8Var3.getValue()).f5470x;
                                    if (strM5641b == null) {
                                        strM5641b = jd4.m5641b(mc4.f21517Ud, new Object[0]);
                                    }
                                    String str19 = strM5641b;
                                    String str20 = ((d39) mg8Var3.getValue()).f5468v;
                                    pd4 pd4Var = new pd4(str18, str19, str20 == null ? "" : str20, ar1Var.f1502b, ar1Var.f1503c, 0L, 0L, false, ar1Var.f1506f, ar1Var.f1505e, null, null, null, true, ar1Var.f1507g, ar1Var.f1508h);
                                    if (c39Var.m1546x(pd4Var)) {
                                        c39Var.m1541s();
                                    } else {
                                        c39Var.f3647Q.put(str18, pd4Var);
                                        d39 d39Var2 = (d39) mg8Var3.getValue();
                                        ArrayList arrayListM12073x0 = xb1.m12073x0(zl5.m13004D(pd4Var), ((d39) mg8Var3.getValue()).f5448b);
                                        HashSet hashSet2 = new HashSet();
                                        ArrayList arrayList5 = new ArrayList();
                                        int size3 = arrayListM12073x0.size();
                                        int i6 = 0;
                                        while (i6 < size3) {
                                            Object obj9 = arrayListM12073x0.get(i6);
                                            i6++;
                                            if (hashSet2.add(((pd4) obj9).f27138a)) {
                                                arrayList5.add(obj9);
                                            }
                                        }
                                        mg8Var3.m7181m(null, d39.m2214b(d39Var2, arrayList5, ((d39) mg8Var3.getValue()).f5449c + 1, ((d39) mg8Var3.getValue()).f5450d + 1, false, false, false, null, null, false, null, null, 0L, null, null, null, false, null, false, null, null, null, null, null, null, null, 0L, null, null, null, false, null, null, null, -15, 15));
                                        c39Var.m1530L(pd4Var.f27138a);
                                        c39Var.m1548z();
                                    }
                                }
                            } else if (qq7Var2 instanceof nq7) {
                                c39Var.m1528J((uk5) ((nq7) qq7Var2).f24238a, jd4.m5641b(mc4.f21492T3, new Object[0]), b45Var);
                            } else {
                                fr2.m3615n();
                            }
                        }
                        return dc9Var;
                    }
                    if (b5 == 3) {
                        yy4.m12769w(obj);
                        objM839a = obj;
                        qq7Var3 = (qq7) objM839a;
                        qo1Var2.getClass();
                        b04.m782t(qo1Var2);
                        if (c39Var.m1545w(j)) {
                            if (qq7Var3 instanceof pq7) {
                                gr1 gr1Var2 = (gr1) ((pq7) qq7Var3).f27693a;
                                str6 = gr1Var2.f11664b;
                                str7 = m19Var.f20684a;
                                String str110 = m19Var.f20684a;
                                if (z14.m12812k(str6, str7) || nl8.m7654p0(gr1Var2.f11663a)) {
                                    c39Var.m1529K(jd4.m5641b(mc4.f21295G1, new Object[0]));
                                } else {
                                    String str21 = gr1Var2.f11663a;
                                    String strM5641b2 = ((d39) mg8Var3.getValue()).f5470x;
                                    if (strM5641b2 == null) {
                                        strM5641b2 = jd4.m5641b(mc4.f21517Ud, new Object[0]);
                                    }
                                    String str22 = strM5641b2;
                                    String str23 = ((d39) mg8Var3.getValue()).f5468v;
                                    pd4 pd4Var2 = new pd4(str21, str22, str23 == null ? "" : str23, gr1Var2.f11665c, gr1Var2.f11666d, 0L, 0L, false, gr1Var2.f11668f, gr1Var2.f11667e, gr1Var2.f11664b, gr1Var2.f11669g, gr1Var2.f11670h, true, gr1Var2.f11671i, gr1Var2.f11672j);
                                    if (c39Var.m1546x(pd4Var2)) {
                                        c39Var.m1541s();
                                    } else {
                                        LinkedHashMap linkedHashMap = c39Var.f3648R;
                                        Object linkedHashMap2 = linkedHashMap.get(str110);
                                        if (linkedHashMap2 == null) {
                                            linkedHashMap2 = new LinkedHashMap();
                                            linkedHashMap.put(str110, linkedHashMap2);
                                        }
                                        ((Map) linkedHashMap2).put(str21, pd4Var2);
                                        l19 l19Var = (l19) ((d39) mg8Var3.getValue()).f5457k.get(str110);
                                        if (l19Var == null) {
                                            l19Var = new l19(63);
                                        }
                                        c39Var.m1521C(str110, l19.m6488a(l19Var, true, qp4.m8849h(xb1.m12074y0(l19Var.f18945b, pd4Var2)), false, false, null, false, 60));
                                        c39Var.m1535Q(str110, new nw8((byte) 19));
                                        mg8Var3.m7181m(null, d39.m2214b((d39) mg8Var3.getValue(), null, ((d39) mg8Var3.getValue()).f5449c + 1, 0L, false, false, false, null, null, false, null, null, 0L, null, null, null, false, null, false, null, null, null, null, null, null, null, 0L, null, null, null, false, null, null, null, -5, 15));
                                        c39Var.m1530L(str21);
                                        c39Var.m1519A(str110, true);
                                    }
                                }
                            } else {
                                if (!(qq7Var3 instanceof nq7)) {
                                    fr2.m3615n();
                                    return null;
                                }
                                c39Var.m1528J((uk5) ((nq7) qq7Var3).f24238a, jd4.m5641b(mc4.f21522V3, new Object[0]), b45Var);
                            }
                        }
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                objM1524F = obj;
                C0561p3 c0561p3 = (C0561p3) objM1524F;
                if (c39Var.m1545w(j)) {
                    if (c0561p3 == null) {
                        c39Var.m1529K(jd4.m5641b(mc4.f21891t4, new Object[0]));
                    } else if (c0561p3.f26715j <= ((Number) c39Var.f3655g.mo240b()).longValue()) {
                        c39Var.f3631A = null;
                        mg8Var3.m7181m(null, d39.m2214b((d39) mg8Var3.getValue(), null, 0L, 0L, false, false, false, null, null, false, null, null, 0L, null, null, null, false, null, false, null, null, null, null, null, null, null, 0L, null, null, null, false, null, null, null, -262145, 15));
                        c39Var.m1532N(b45Var);
                    } else {
                        t29Var = c39Var.f3650b;
                        if (m19Var == null) {
                            String str111 = d39Var.f5462p;
                            this.f43588n = (byte) 2;
                            a29 a29Var3 = (a29) t29Var;
                            if (nl8.m7654p0(str13)) {
                                objM839a2 = b29.m839a();
                            } else {
                                objM839a2 = b29.m839a();
                            }
                            if (objM839a2 == ap1Var) {
                                return ap1Var;
                            }
                            qq7Var2 = (qq7) objM839a2;
                            qo1Var2.getClass();
                            b04.m782t(qo1Var2);
                            if (c39Var.m1545w(j)) {
                                if (qq7Var2 instanceof pq7) {
                                    ar1Var = (ar1) ((pq7) qq7Var2).f27693a;
                                    if (z14.m12812k(ar1Var.f1504d, str13)) {
                                        c39Var.m1529K(jd4.m5641b(mc4.f21280F1, new Object[0]));
                                    } else {
                                        c39Var.m1529K(jd4.m5641b(mc4.f21280F1, new Object[0]));
                                    }
                                } else {
                                    if (qq7Var2 instanceof nq7) {
                                        fr2.m3615n();
                                        return null;
                                    }
                                    c39Var.m1528J((uk5) ((nq7) qq7Var2).f24238a, jd4.m5641b(mc4.f21492T3, new Object[0]), b45Var);
                                }
                            }
                        } else {
                            str5 = m19Var.f20684a;
                            String str112 = m19Var.f20685b;
                            String str113 = d39Var.f5462p;
                            this.f43588n = (byte) 3;
                            a29 a29Var4 = (a29) t29Var;
                            if (nl8.m7654p0(str5)) {
                                objM839a = b29.m839a();
                            } else {
                                objM839a = b29.m839a();
                            }
                            if (objM839a == ap1Var) {
                                return ap1Var;
                            }
                            qq7Var3 = (qq7) objM839a;
                            qo1Var2.getClass();
                            b04.m782t(qo1Var2);
                            if (c39Var.m1545w(j)) {
                                if (qq7Var3 instanceof pq7) {
                                    gr1 gr1Var3 = (gr1) ((pq7) qq7Var3).f27693a;
                                    str6 = gr1Var3.f11664b;
                                    str7 = m19Var.f20684a;
                                    String str114 = m19Var.f20684a;
                                    if (z14.m12812k(str6, str7)) {
                                        c39Var.m1529K(jd4.m5641b(mc4.f21295G1, new Object[0]));
                                    } else {
                                        c39Var.m1529K(jd4.m5641b(mc4.f21295G1, new Object[0]));
                                    }
                                } else {
                                    if (!(qq7Var3 instanceof nq7)) {
                                        fr2.m3615n();
                                        return null;
                                    }
                                    c39Var.m1528J((uk5) ((nq7) qq7Var3).f24238a, jd4.m5641b(mc4.f21522V3, new Object[0]), b45Var);
                                }
                            }
                        }
                    }
                }
                return dc9Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zm4(an4 an4Var, long j, sm4 sm4Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f43592r = an4Var;
        this.f43589o = j;
        this.f43594t = sm4Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zm4(em6 em6Var, long j, String str, nn1 nn1Var) {
        super(2, nn1Var);
        this.f43593s = em6Var;
        this.f43589o = j;
        this.f43594t = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zm4(wo6 wo6Var, String str, en6 en6Var, String str2, long j, cn6 cn6Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f43590p = wo6Var;
        this.f43591q = str;
        this.f43592r = en6Var;
        this.f43593s = str2;
        this.f43589o = j;
        this.f43594t = cn6Var;
    }
}

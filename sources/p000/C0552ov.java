package p000;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: ov */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0552ov {

    /* JADX INFO: renamed from: C */
    public static final Set f26300C = r00.m9108q0(new String[]{"Europe/Kyiv", "Europe/Kiev", "Europe/Uzhgorod", "Europe/Zaporozhye"});

    /* JADX INFO: renamed from: A */
    public final lo2 f26301A;

    /* JADX INFO: renamed from: B */
    public final lo2 f26302B;

    /* JADX INFO: renamed from: a */
    public final InterfaceC0626qv f26303a;

    /* JADX INFO: renamed from: b */
    public final zo1 f26304b;

    /* JADX INFO: renamed from: c */
    public final w73 f26305c;

    /* JADX INFO: renamed from: d */
    public final y73 f26306d;

    /* JADX INFO: renamed from: e */
    public final short f26307e;

    /* JADX INFO: renamed from: f */
    public final jv1 f26308f;

    /* JADX INFO: renamed from: g */
    public final w73 f26309g;

    /* JADX INFO: renamed from: h */
    public final ArrayList f26310h;

    /* JADX INFO: renamed from: i */
    public final ArrayList f26311i;

    /* JADX INFO: renamed from: j */
    public List f26312j;

    /* JADX INFO: renamed from: k */
    public List f26313k;

    /* JADX INFO: renamed from: l */
    public String f26314l;

    /* JADX INFO: renamed from: m */
    public final xf5 f26315m;

    /* JADX INFO: renamed from: n */
    public final xf5 f26316n;

    /* JADX INFO: renamed from: o */
    public final mg8 f26317o;

    /* JADX INFO: renamed from: p */
    public final mg8 f26318p;

    /* JADX INFO: renamed from: q */
    public final mg8 f26319q;

    /* JADX INFO: renamed from: r */
    public final mg8 f26320r;

    /* JADX INFO: renamed from: s */
    public final LinkedHashMap f26321s;

    /* JADX INFO: renamed from: t */
    public long f26322t;

    /* JADX INFO: renamed from: u */
    public long f26323u;

    /* JADX INFO: renamed from: v */
    public long f26324v;

    /* JADX INFO: renamed from: w */
    public C0811vu f26325w;

    /* JADX INFO: renamed from: x */
    public final mg8 f26326x;

    /* JADX INFO: renamed from: y */
    public final se7 f26327y;

    /* JADX INFO: renamed from: z */
    public final lo2 f26328z;

    /* JADX WARN: Code duplicated, block: B:20:0x00be  */
    public C0552ov(List list, InterfaceC0626qv interfaceC0626qv, zo1 zo1Var, jv1 jv1Var, v44 v44Var) {
        C0589pv c0589pv = new C0589pv((byte) 0, vb5.m10982b());
        C0099cm c0099cm = new C0099cm((byte) 11);
        this.f26303a = interfaceC0626qv;
        this.f26304b = zo1Var;
        this.f26305c = c0589pv;
        this.f26306d = c0099cm;
        this.f26307e = (short) 4500;
        this.f26308f = jv1Var;
        this.f26309g = v44Var;
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (hashSet.add(((C0663ru) obj).f31136a)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(yb1.m12566V(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            C0663ru c0663ru = (C0663ru) obj2;
            Set setM12046Y0 = xb1.m12046Y0(c0663ru.f31137b);
            String str = c0663ru.f31136a;
            boolean z = c0663ru.f31138c;
            str.getClass();
            arrayList2.add(new C0663ru(str, setM12046Y0, z));
        }
        this.f26310h = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj3 = arrayList2.get(i2);
            i2++;
            if (!((C0663ru) obj3).f31138c) {
                arrayList3.add(obj3);
            }
        }
        this.f26311i = arrayList3;
        int size3 = arrayList3.size();
        ArrayList arrayList4 = this.f26310h;
        if (size3 < arrayList4.size()) {
            arrayList3 = f26300C.contains(this.f26309g.mo240b()) ? arrayList3 : arrayList4;
        }
        this.f26312j = arrayList3;
        this.f26313k = arrayList3;
        this.f26315m = new xf5();
        this.f26316n = new xf5();
        this.f26317o = a25.m51e(new mo2(0L, null, null, 0L, null, 127));
        this.f26318p = a25.m51e(Boolean.FALSE);
        this.f26319q = a25.m51e(null);
        this.f26320r = a25.m51e(0L);
        this.f26321s = new LinkedHashMap();
        List list2 = this.f26312j;
        ArrayList arrayList5 = new ArrayList(yb1.m12566V(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList5.add(((C0663ru) it.next()).f31136a);
        }
        mg8 mg8VarM51e = a25.m51e(new C0259gx(null, arrayList5, this.f26308f == null, false, null));
        this.f26326x = mg8VarM51e;
        this.f26327y = ni0.m7572t(mg8VarM51e);
        this.f26328z = new lo2(this.f26317o, (byte) 2);
        this.f26301A = new lo2(this.f26317o, (byte) 1);
        this.f26302B = new lo2(this.f26317o, (byte) 0);
    }

    /* JADX INFO: renamed from: a */
    public final void m8151a(String str) {
        mg8 mg8Var;
        Object value;
        mg8 mg8Var2;
        Object value2;
        this.f26314l = str;
        m8169s();
        do {
            mg8Var = this.f26326x;
            value = mg8Var.getValue();
        } while (!mg8Var.m7179k(value, C0259gx.m4317a((C0259gx) value, null, null, false, null, 3)));
        do {
            mg8Var2 = this.f26320r;
            value2 = mg8Var2.getValue();
        } while (!mg8Var2.m7179k(value2, Long.valueOf(((Number) value2).longValue() + 1)));
    }

    /* JADX WARN: Code duplicated, block: B:77:0x015c A[Catch: all -> 0x0162, TRY_LEAVE, TryCatch #0 {all -> 0x0162, blocks: (B:26:0x0074, B:28:0x007d, B:30:0x0085, B:32:0x0091, B:35:0x00a0, B:37:0x00a8, B:39:0x00b0, B:42:0x00ba, B:68:0x0126, B:45:0x00cc, B:46:0x00d7, B:48:0x00dd, B:50:0x00e7, B:53:0x00ed, B:54:0x00ef, B:66:0x011c, B:57:0x00f7, B:59:0x00ff, B:64:0x0115, B:60:0x010c, B:62:0x0110, B:63:0x0113, B:67:0x0120, B:76:0x0159, B:77:0x015c), top: B:85:0x0074 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x014d, code lost:
    
        if (r12 == r3) goto L73;
     */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m8152b(long r13, p000.pn1 r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 362
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0552ov.m8152b(long, pn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: c */
    public final void m8153c() {
        mg8 mg8Var;
        Object value;
        mo2 mo2VarM7261b;
        C0811vu c0811vu = this.f26325w;
        if (c0811vu != null) {
            c0811vu.f37571c.m889d0(null);
            xf8 xf8Var = c0811vu.f37573e;
            if (xf8Var == null) {
                z14.m12800N("job");
                throw null;
            }
            xf8Var.mo895i(null);
        }
        this.f26325w = null;
        do {
            mg8Var = this.f26317o;
            value = mg8Var.getValue();
            mo2VarM7261b = (mo2) value;
            if (mo2VarM7261b.f22543a == this.f26322t) {
                mo2VarM7261b = mo2.m7261b(mo2VarM7261b, 0L, null, null, null, false, 0L, null, 111);
            }
        } while (!mg8Var.m7179k(value, mo2VarM7261b));
    }

    /* JADX INFO: renamed from: d */
    public final C0811vu m8154d(ArrayList arrayList) {
        mg8 mg8Var;
        Object value;
        mo2 mo2VarM7261b;
        C0811vu c0811vu = new C0811vu(this.f26322t, xb1.m12044X0(arrayList));
        xf8 xf8VarM2776G = e65.m2776G(this.f26304b, null, cp1.f4895j, new C0520o(this, c0811vu, null, (byte) 11), 1);
        c0811vu.f37573e = xf8VarM2776G;
        xf8VarM2776G.mo878S(new m41(c0811vu, (byte) 16));
        this.f26325w = c0811vu;
        do {
            mg8Var = this.f26317o;
            value = mg8Var.getValue();
            mo2VarM7261b = (mo2) value;
            if (mo2VarM7261b.f22543a == c0811vu.f37569a) {
                mo2VarM7261b = mo2.m7261b(mo2VarM7261b, 0L, null, null, null, true, 0L, null, 111);
            }
        } while (!mg8Var.m7179k(value, mo2VarM7261b));
        return c0811vu;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public final Object m8155e(nn1 nn1Var) throws Throwable {
        C0885xu c0885xu;
        if (nn1Var instanceof C0885xu) {
            c0885xu = (C0885xu) nn1Var;
            int i = c0885xu.f40888n;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0885xu.f40888n = i - Integer.MIN_VALUE;
            } else {
                c0885xu = new C0885xu(this, nn1Var);
            }
        } else {
            c0885xu = new C0885xu(this, nn1Var);
        }
        Object objM8157g = c0885xu.f40886l;
        int i2 = c0885xu.f40888n;
        boolean z = true;
        if (i2 == 0) {
            yy4.m12769w(objM8157g);
            if (!((C0259gx) this.f26326x.getValue()).f11892c) {
                c0885xu.f40888n = 1;
                objM8157g = m8157g(c0885xu);
                Object obj = ap1.f1423i;
                if (objM8157g == obj) {
                    return obj;
                }
            }
            return Boolean.valueOf(z);
        }
        if (i2 != 1) {
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy4.m12769w(objM8157g);
        if (!(objM8157g instanceof pq7)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX INFO: renamed from: f */
    public final void m8156f(C0811vu c0811vu, ArrayList arrayList) {
        mg8 mg8Var;
        Object value;
        mo2 mo2VarM7261b;
        if (arrayList.isEmpty()) {
            return;
        }
        if (c0811vu.f37571c.m887b0()) {
            c0811vu.f37571c = C0823w5.m11369d();
        }
        c0811vu.f37570b.addAll(arrayList);
        do {
            mg8Var = this.f26317o;
            value = mg8Var.getValue();
            mo2VarM7261b = (mo2) value;
            if (mo2VarM7261b.f22543a == c0811vu.f37569a) {
                mo2VarM7261b = mo2.m7261b(mo2VarM7261b, 0L, null, null, null, true, 0L, null, 111);
            }
        } while (!mg8Var.m7179k(value, mo2VarM7261b));
        zo1 zo1Var = c0811vu.f37572d;
        if (zo1Var != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                e65.m2776G(zo1Var, null, null, new C0922yu(this, (C0663ru) obj, c0811vu, null), 3);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: g */
    public final Object m8157g(nn1 nn1Var) throws Throwable {
        C0959zu c0959zu;
        xf5 xf5Var;
        Throwable th;
        xf5 xf5Var2;
        if (nn1Var instanceof C0959zu) {
            c0959zu = (C0959zu) nn1Var;
            int i = c0959zu.f43936o;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0959zu.f43936o = i - Integer.MIN_VALUE;
            } else {
                c0959zu = new C0959zu(this, nn1Var);
            }
        } else {
            c0959zu = new C0959zu(this, nn1Var);
        }
        Object obj = c0959zu.f43934m;
        int i2 = c0959zu.f43936o;
        Object obj2 = ap1.f1423i;
        try {
            if (i2 == 0) {
                yy4.m12769w(obj);
                xf5Var = this.f26316n;
                c0959zu.f43933l = xf5Var;
                c0959zu.f43936o = 1;
                if (xf5Var.mo11012f(c0959zu) != obj2) {
                }
                return obj2;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                xf5Var2 = c0959zu.f43933l;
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
            xf5 xf5Var3 = c0959zu.f43933l;
            yy4.m12769w(obj);
            xf5Var = xf5Var3;
            c0959zu.f43933l = xf5Var;
            c0959zu.f43936o = 2;
            Object objM8160j = m8160j(c0959zu);
            if (objM8160j != obj2) {
                xf5 xf5Var4 = xf5Var;
                obj = objM8160j;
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
    /* JADX INFO: renamed from: h */
    public final Object m8158h(C0663ru c0663ru, pn1 pn1Var) {
        C0035av c0035av;
        if (pn1Var instanceof C0035av) {
            c0035av = (C0035av) pn1Var;
            int i = c0035av.f1717n;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0035av.f1717n = i - Integer.MIN_VALUE;
            } else {
                c0035av = new C0035av(this, pn1Var);
            }
        } else {
            c0035av = new C0035av(this, pn1Var);
        }
        Object objM9501P = c0035av.f1715l;
        int i2 = c0035av.f1717n;
        try {
            if (i2 == 0) {
                yy4.m12769w(objM9501P);
                long j = this.f26307e;
                C0520o c0520o = new C0520o(this, c0663ru, null, (byte) 12);
                c0035av.f1717n = 1;
                objM9501P = s05.m9501P(j, c0520o, c0035av);
                ap1 ap1Var = ap1.f1423i;
                if (objM9501P == ap1Var) {
                    return ap1Var;
                }
            } else {
                if (i2 != 1) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(objM9501P);
            }
            InterfaceC0849wv interfaceC0849wv = (InterfaceC0849wv) objM9501P;
            if (interfaceC0849wv != null) {
                return interfaceC0849wv;
            }
        } catch (CancellationException unused) {
            qo1 qo1Var = c0035av.f27540j;
            qo1Var.getClass();
            b04.m782t(qo1Var);
        } catch (Exception unused2) {
        }
        return C0812vv.f37602a;
    }

    /* JADX INFO: renamed from: i */
    public final void m8159i(long j) {
        Object next;
        Object value;
        mo2 mo2VarM7261b;
        String str;
        C0737tu c0737tu;
        mg8 mg8Var = this.f26317o;
        C0663ru c0663ruM7263c = ((mo2) mg8Var.getValue()).m7263c();
        LinkedHashMap linkedHashMap = this.f26321s;
        if (c0663ruM7263c == null || (c0737tu = (C0737tu) linkedHashMap.get(c0663ruM7263c)) == null || !c0737tu.f34673a) {
            Iterator it = this.f26313k.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                C0737tu c0737tu2 = (C0737tu) linkedHashMap.get((C0663ru) next);
                if (c0737tu2 != null && c0737tu2.f34673a && j < c0737tu2.f34674b && j >= c0737tu2.f34675c) {
                    break;
                }
            }
            C0663ru c0663ru = (C0663ru) next;
            do {
                value = mg8Var.getValue();
                mo2VarM7261b = (mo2) value;
                long j2 = mo2VarM7261b.f22543a;
                long j3 = mo2VarM7261b.f22548f;
                String str2 = mo2VarM7261b.f22549g;
                if (j2 == this.f26322t) {
                    Boolean bool = c0663ru != null ? Boolean.TRUE : mo2VarM7261b.f22546d;
                    if (c0663ru != null && str2 != null && !z14.m12812k(c0663ru.f31136a, str2)) {
                        j3++;
                    }
                    mo2VarM7261b = mo2.m7261b(mo2VarM7261b, 0L, null, c0663ru, bool, false, j3, (c0663ru == null || (str = c0663ru.f31136a) == null) ? str2 : str, 19);
                }
            } while (!mg8Var.m7179k(value, mo2VarM7261b));
            if (c0663ru != null) {
                this.f26323u = Math.min(j + 30000, ((C0737tu) s05.m9516o(c0663ru, linkedHashMap)).f34674b);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00c0 A[EDGE_INSN: B:49:0x00c0->B:50:0x00c1 BREAK  A[LOOP:0: B:45:0x00ad->B:72:?]] */
    /* JADX WARN: Code duplicated, block: B:53:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0063, code lost:
    
        if (r15 != r9) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0098, code lost:
    
        if (r15 != r9) goto L38;
     */
    /* JADX INFO: renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m8160j(p000.nn1 r15) {
        /*
            Method dump skipped, instruction units count: 255
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0552ov.m8160j(nn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: k */
    public final void m8161k(C0663ru c0663ru, InterfaceC0849wv interfaceC0849wv, long j) {
        mg8 mg8Var;
        Object value;
        mo2 mo2VarM7261b;
        LinkedHashMap linkedHashMap = this.f26321s;
        C0737tu c0737tu = (C0737tu) linkedHashMap.get(c0663ru);
        int i = (c0737tu != null ? c0737tu.f34676d : 0) + 1;
        int i2 = i > 16 ? 16 : i;
        int i3 = i2 - 1;
        if (i3 > 6) {
            i3 = 6;
        }
        long j2 = 1000 << i3;
        long jM7754m = 60000;
        if (j2 > 60000) {
            j2 = 60000;
        }
        C0775uv c0775uv = interfaceC0849wv instanceof C0775uv ? (C0775uv) interfaceC0849wv : null;
        if (c0775uv != null) {
            Long l = c0775uv.f36157b;
            if (l != null) {
                jM7754m = nv4.m7754m(l.longValue(), 0L, 900000L);
            } else {
                int i4 = c0775uv.f36156a;
                if (400 > i4 || i4 >= 500 || i4 == 429) {
                    jM7754m = 30000;
                }
            }
        } else {
            jM7754m = 0;
        }
        long jMax = j + Math.max(jM7754m, j2 + nv4.m7754m(((Number) this.f26306d.mo37c(Long.valueOf(j2))).longValue(), 0L, j2 / 10));
        C0737tu c0737tu2 = (C0737tu) linkedHashMap.get(c0663ru);
        linkedHashMap.put(c0663ru, new C0737tu(0L, jMax, i2, c0737tu2 != null ? c0737tu2.f34677e : 0L, 3));
        do {
            mg8Var = this.f26317o;
            value = mg8Var.getValue();
            mo2VarM7261b = (mo2) value;
            if (mo2VarM7261b.f22543a == this.f26322t && z14.m12812k(mo2VarM7261b.m7263c(), c0663ru)) {
                mo2VarM7261b = mo2.m7261b(mo2VarM7261b, 0L, null, null, null, false, 0L, null, 123);
            }
        } while (!mg8Var.m7179k(value, mo2VarM7261b));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX INFO: renamed from: l */
    public final Object m8162l(String str, InterfaceC0849wv interfaceC0849wv, long j, Long l, nn1 nn1Var) {
        C0110cv c0110cv;
        String str2;
        InterfaceC0849wv interfaceC0849wv2;
        long j2;
        Long l2;
        xf5 xf5Var;
        Object next;
        C0737tu c0737tu;
        Object value;
        mo2 mo2VarM7261b;
        Object value2;
        LinkedHashMap linkedHashMap = this.f26321s;
        mg8 mg8Var = this.f26317o;
        if (nn1Var instanceof C0110cv) {
            c0110cv = (C0110cv) nn1Var;
            int i = c0110cv.f5128s;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0110cv.f5128s = i - Integer.MIN_VALUE;
            } else {
                c0110cv = new C0110cv(this, nn1Var);
            }
        } else {
            c0110cv = new C0110cv(this, nn1Var);
        }
        Object obj = c0110cv.f5126q;
        int i2 = c0110cv.f5128s;
        if (i2 == 0) {
            yy4.m12769w(obj);
            str2 = str;
            c0110cv.f5121l = str2;
            c0110cv.f5122m = interfaceC0849wv;
            c0110cv.f5123n = l;
            xf5 xf5Var2 = this.f26315m;
            c0110cv.f5124o = xf5Var2;
            c0110cv.f5125p = j;
            c0110cv.f5128s = 1;
            Object objMo11012f = xf5Var2.mo11012f(c0110cv);
            ap1 ap1Var = ap1.f1423i;
            if (objMo11012f == ap1Var) {
                return ap1Var;
            }
            interfaceC0849wv2 = interfaceC0849wv;
            j2 = j;
            l2 = l;
            xf5Var = xf5Var2;
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j2 = c0110cv.f5125p;
            xf5Var = c0110cv.f5124o;
            l2 = c0110cv.f5123n;
            interfaceC0849wv2 = c0110cv.f5122m;
            String str3 = c0110cv.f5121l;
            yy4.m12769w(obj);
            str2 = str3;
        }
        try {
            m8169s();
            if (j2 == ((mo2) mg8Var.getValue()).f22543a && z14.m12812k(interfaceC0849wv2, C0812vv.f37602a)) {
                Iterator it = this.f26313k.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!z14.m12812k(((C0663ru) next).f31136a, str2));
                C0663ru c0663ru = (C0663ru) next;
                if (c0663ru != null && (c0737tu = (C0737tu) linkedHashMap.get(c0663ru)) != null && c0737tu.f34673a && (l2 == null || c0737tu.f34677e == l2.longValue())) {
                    long jLongValue = ((Number) this.f26305c.mo240b()).longValue();
                    linkedHashMap.put(c0663ru, new C0737tu(false, c0737tu.f34674b, jLongValue + 1000, c0737tu.f34676d, c0737tu.f34677e));
                    do {
                        value = mg8Var.getValue();
                        mo2VarM7261b = (mo2) value;
                        if (mo2VarM7261b.f22543a == this.f26322t && z14.m12812k(mo2VarM7261b.m7263c(), c0663ru)) {
                            mo2VarM7261b = mo2.m7261b(mo2VarM7261b, 0L, null, null, null, false, 0L, null, 123);
                        }
                    } while (!mg8Var.m7179k(value, mo2VarM7261b));
                    m8159i(jLongValue);
                    mg8 mg8Var2 = this.f26320r;
                    do {
                        value2 = mg8Var2.getValue();
                    } while (!mg8Var2.m7179k(value2, new Long(((Number) value2).longValue() + 1)));
                }
            }
            return dc9.f5870a;
        } finally {
            xf5Var.mo11013g(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0061, code lost:
    
        if (r7 != r6) goto L25;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.Object] */
    /* JADX INFO: renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m8163m(p000.C0811vu r8, p000.pn1 r9) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r9 instanceof p000.C0146dv
            if (r0 == 0) goto L13
            r0 = r9
            dv r0 = (p000.C0146dv) r0
            int r1 = r0.f6733p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f6733p = r1
            goto L18
        L13:
            dv r0 = new dv
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.f6731n
            int r1 = r0.f6733p
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            ap1 r6 = p000.ap1.f1423i
            if (r1 == 0) goto L40
            if (r1 == r4) goto L3a
            if (r1 == r3) goto L36
            if (r1 == r2) goto L30
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r7)
            return r5
        L30:
            java.lang.Throwable r7 = r0.f6730m
            p000.yy4.m12769w(r9)
            goto L7c
        L36:
            p000.yy4.m12769w(r9)
            goto L63
        L3a:
            vu r8 = r0.f6729l
            p000.yy4.m12769w(r9)     // Catch: java.lang.Throwable -> L66
            goto L52
        L40:
            p000.yy4.m12769w(r9)
            ev r9 = new ev     // Catch: java.lang.Throwable -> L66
            r9.<init>(r7, r8, r5)     // Catch: java.lang.Throwable -> L66
            r0.f6729l = r8     // Catch: java.lang.Throwable -> L66
            r0.f6733p = r4     // Catch: java.lang.Throwable -> L66
            java.lang.Object r9 = p000.ka5.m6129R(r9, r0)     // Catch: java.lang.Throwable -> L66
            if (r9 == r6) goto L7a
        L52:
            om5 r9 = p000.om5.f25906j
            hh r1 = new hh
            r1.<init>(r7, r8, r5)
            r0.f6729l = r5
            r0.f6733p = r3
            java.lang.Object r7 = p000.e65.m2782O(r9, r1, r0)
            if (r7 == r6) goto L7a
        L63:
            dc9 r7 = p000.dc9.f5870a
            return r7
        L66:
            r9 = move-exception
            om5 r1 = p000.om5.f25906j
            hh r3 = new hh
            r3.<init>(r7, r8, r5)
            r0.f6729l = r5
            r0.f6730m = r9
            r0.f6733p = r2
            java.lang.Object r7 = p000.e65.m2782O(r1, r3, r0)
            if (r7 != r6) goto L7b
        L7a:
            return r6
        L7b:
            r7 = r9
        L7c:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0552ov.m8163m(vu, pn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0046  */
    /* JADX WARN: Code duplicated, block: B:21:0x0054  */
    /* JADX WARN: Code duplicated, block: B:56:0x0101  */
    /* JADX WARN: Code duplicated, block: B:60:0x0125  */
    /* JADX WARN: Code duplicated, block: B:61:0x0126 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0046, code lost:
    
        if (r14 != r4) goto L19;
     */
    /* JADX INFO: renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m8164n(p000.pn1 r14) {
        /*
            Method dump skipped, instruction units count: 303
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0552ov.m8164n(pn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:111:0x0229  */
    /* JADX WARN: Code duplicated, block: B:120:0x0289 A[Catch: all -> 0x0374, TRY_LEAVE, TryCatch #0 {all -> 0x0374, blocks: (B:30:0x008e, B:32:0x009d, B:34:0x00a7, B:36:0x00af, B:38:0x00ca, B:42:0x00d3, B:44:0x00d7, B:46:0x00db, B:48:0x00e1, B:49:0x00e4, B:50:0x00f1, B:52:0x00f7, B:54:0x010c, B:58:0x011b, B:67:0x0130, B:63:0x0126, B:65:0x012a, B:72:0x0146, B:74:0x0152, B:76:0x0163, B:77:0x0167, B:79:0x016c, B:83:0x0175, B:86:0x0181, B:90:0x0198, B:92:0x01a6, B:94:0x01b5, B:95:0x01b9, B:97:0x01c4, B:99:0x01dc, B:100:0x01e7, B:102:0x01ed, B:104:0x01fa, B:105:0x01fe, B:107:0x020a, B:109:0x021a, B:113:0x022c, B:114:0x0230, B:116:0x0253, B:118:0x0259, B:119:0x026d, B:120:0x0289), top: B:181:0x008e }] */
    /* JADX WARN: Code duplicated, block: B:124:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:126:0x02af  */
    /* JADX WARN: Code duplicated, block: B:127:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:131:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:133:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:141:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:143:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:148:0x0302  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x02ff, code lost:
    
        if (r3.m866C(r2) == r14) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x0311, code lost:
    
        if (p000.iz1.m5370t(r5, r2) != r14) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0313, code lost:
    
        r3 = r1;
     */
    /* JADX INFO: renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m8165o(p000.nn1 r36) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 893
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0552ov.m8165o(nn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0097  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: p */
    public final Object m8166p(nn1 nn1Var) throws Throwable {
        C0329iv c0329iv;
        xf5 xf5Var;
        C0663ru c0663ru;
        C0886xv c0886xv;
        if (nn1Var instanceof C0329iv) {
            c0329iv = (C0329iv) nn1Var;
            int i = c0329iv.f15246p;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0329iv.f15246p = i - Integer.MIN_VALUE;
            } else {
                c0329iv = new C0329iv(this, nn1Var);
            }
        } else {
            c0329iv = new C0329iv(this, nn1Var);
        }
        Object objM8165o = c0329iv.f15244n;
        int i2 = c0329iv.f15246p;
        Object obj = ap1.f1423i;
        if (i2 == 0) {
            yy4.m12769w(objM8165o);
            c0329iv.f15246p = 1;
            objM8165o = m8165o(c0329iv);
            if (objM8165o != obj) {
            }
            return obj;
        }
        if (i2 == 1) {
            yy4.m12769w(objM8165o);
        } else {
            if (i2 != 2) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            xf5Var = c0329iv.f15243m;
            C0663ru c0663ru2 = c0329iv.f15242l;
            yy4.m12769w(objM8165o);
            c0663ru = c0663ru2;
        }
        try {
            m8169s();
            mo2 mo2Var = (mo2) this.f26317o.getValue();
            C0737tu c0737tu = (C0737tu) this.f26321s.get(c0663ru);
            if (!iz1.m5336D(this.f26304b) && mo2Var.f22543a == this.f26322t && z14.m12812k(mo2Var.m7263c(), c0663ru) && c0737tu != null && c0737tu.f34673a) {
                c0886xv = new C0886xv(c0663ru, mo2Var.f22543a, c0737tu.f34677e);
            } else {
                c0886xv = null;
            }
            return c0886xv;
        } finally {
            xf5Var.mo11013g(null);
        }
        C0663ru c0663ru3 = (C0663ru) objM8165o;
        if (c0663ru3 == null) {
            return null;
        }
        c0329iv.f15242l = c0663ru3;
        xf5Var = this.f26315m;
        c0329iv.f15243m = xf5Var;
        c0329iv.f15246p = 2;
        if (xf5Var.mo11012f(c0329iv) != obj) {
            c0663ru = c0663ru3;
            m8169s();
            mo2 mo2Var2 = (mo2) this.f26317o.getValue();
            C0737tu c0737tu2 = (C0737tu) this.f26321s.get(c0663ru);
            if (!iz1.m5336D(this.f26304b)) {
                c0886xv = null;
            } else {
                c0886xv = null;
            }
            return c0886xv;
        }
        return obj;
    }

    /* JADX INFO: renamed from: q */
    public final void m8167q(boolean z) {
        Object value;
        p34 p34Var;
        Object value2;
        p34 p34Var2;
        Boolean bool = Boolean.FALSE;
        mg8 mg8Var = this.f26319q;
        mg8 mg8Var2 = this.f26318p;
        if (!z) {
            mg8Var2.getClass();
            mg8Var2.m7181m(null, bool);
            do {
                value2 = mg8Var.getValue();
                p34Var2 = (p34) value2;
            } while (!mg8Var.m7179k(value2, null));
            if (p34Var2 != null) {
                p34Var2.mo895i(null);
                return;
            }
            return;
        }
        if (mg8Var2.m7179k(bool, Boolean.TRUE)) {
            xf8 xf8VarM2776G = e65.m2776G(this.f26304b, null, cp1.f4895j, new C0045b4(this, null, (byte) 1), 1);
            do {
                value = mg8Var.getValue();
                p34Var = (p34) value;
            } while (!mg8Var.m7179k(value, xf8VarM2776G));
            if (p34Var != null) {
                p34Var.mo895i(null);
            }
            xf8VarM2776G.start();
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0098 A[Catch: all -> 0x016e, TryCatch #3 {all -> 0x016e, blocks: (B:35:0x0093, B:37:0x0098, B:39:0x009c, B:41:0x00a2, B:42:0x00a6, B:44:0x00ac), top: B:91:0x0093, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00a2 A[Catch: all -> 0x016e, TryCatch #3 {all -> 0x016e, blocks: (B:35:0x0093, B:37:0x0098, B:39:0x009c, B:41:0x00a2, B:42:0x00a6, B:44:0x00ac), top: B:91:0x0093, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00ac A[Catch: all -> 0x016e, TRY_LEAVE, TryCatch #3 {all -> 0x016e, blocks: (B:35:0x0093, B:37:0x0098, B:39:0x009c, B:41:0x00a2, B:42:0x00a6, B:44:0x00ac), top: B:91:0x0093, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00c1 A[Catch: all -> 0x0173, LOOP:3: B:50:0x00c1->B:103:?, LOOP_START, TryCatch #1 {all -> 0x0173, blocks: (B:57:0x00fa, B:60:0x0102, B:62:0x010a, B:64:0x0121, B:65:0x0129, B:66:0x0131, B:68:0x0149, B:48:0x00bc, B:50:0x00c1, B:52:0x00d9, B:53:0x00e0, B:55:0x00ea, B:80:0x016f, B:81:0x0172, B:32:0x0082, B:35:0x0093, B:37:0x0098, B:39:0x009c, B:41:0x00a2, B:42:0x00a6, B:44:0x00ac), top: B:88:0x0082, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00e0 A[Catch: all -> 0x0173, TryCatch #1 {all -> 0x0173, blocks: (B:57:0x00fa, B:60:0x0102, B:62:0x010a, B:64:0x0121, B:65:0x0129, B:66:0x0131, B:68:0x0149, B:48:0x00bc, B:50:0x00c1, B:52:0x00d9, B:53:0x00e0, B:55:0x00ea, B:80:0x016f, B:81:0x0172, B:32:0x0082, B:35:0x0093, B:37:0x0098, B:39:0x009c, B:41:0x00a2, B:42:0x00a6, B:44:0x00ac), top: B:88:0x0082, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00ea A[Catch: all -> 0x0173, TryCatch #1 {all -> 0x0173, blocks: (B:57:0x00fa, B:60:0x0102, B:62:0x010a, B:64:0x0121, B:65:0x0129, B:66:0x0131, B:68:0x0149, B:48:0x00bc, B:50:0x00c1, B:52:0x00d9, B:53:0x00e0, B:55:0x00ea, B:80:0x016f, B:81:0x0172, B:32:0x0082, B:35:0x0093, B:37:0x0098, B:39:0x009c, B:41:0x00a2, B:42:0x00a6, B:44:0x00ac), top: B:88:0x0082, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0102 A[Catch: all -> 0x0173, PHI: r3 r7 r9
  0x0102: PHI (r3v5 xf5) = (r3v4 xf5), (r3v6 xf5) binds: [B:54:0x00e8, B:58:0x00fe] A[DONT_GENERATE, DONT_INLINE]
  0x0102: PHI (r7v4 java.lang.String) = (r7v3 java.lang.String), (r7v5 java.lang.String) binds: [B:54:0x00e8, B:58:0x00fe] A[DONT_GENERATE, DONT_INLINE]
  0x0102: PHI (r9v3 boolean) = (r9v1 boolean), (r9v4 boolean) binds: [B:54:0x00e8, B:58:0x00fe] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x0173, blocks: (B:57:0x00fa, B:60:0x0102, B:62:0x010a, B:64:0x0121, B:65:0x0129, B:66:0x0131, B:68:0x0149, B:48:0x00bc, B:50:0x00c1, B:52:0x00d9, B:53:0x00e0, B:55:0x00ea, B:80:0x016f, B:81:0x0172, B:32:0x0082, B:35:0x0093, B:37:0x0098, B:39:0x009c, B:41:0x00a2, B:42:0x00a6, B:44:0x00ac), top: B:88:0x0082, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x010a A[Catch: all -> 0x0173, LOOP:0: B:62:0x010a->B:96:?, LOOP_START, TryCatch #1 {all -> 0x0173, blocks: (B:57:0x00fa, B:60:0x0102, B:62:0x010a, B:64:0x0121, B:65:0x0129, B:66:0x0131, B:68:0x0149, B:48:0x00bc, B:50:0x00c1, B:52:0x00d9, B:53:0x00e0, B:55:0x00ea, B:80:0x016f, B:81:0x0172, B:32:0x0082, B:35:0x0093, B:37:0x0098, B:39:0x009c, B:41:0x00a2, B:42:0x00a6, B:44:0x00ac), top: B:88:0x0082, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0129 A[Catch: all -> 0x0173, TryCatch #1 {all -> 0x0173, blocks: (B:57:0x00fa, B:60:0x0102, B:62:0x010a, B:64:0x0121, B:65:0x0129, B:66:0x0131, B:68:0x0149, B:48:0x00bc, B:50:0x00c1, B:52:0x00d9, B:53:0x00e0, B:55:0x00ea, B:80:0x016f, B:81:0x0172, B:32:0x0082, B:35:0x0093, B:37:0x0098, B:39:0x009c, B:41:0x00a2, B:42:0x00a6, B:44:0x00ac), top: B:88:0x0082, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0161  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:99:0x00bb A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00f8, code lost:
    
        if (r1 != r11) goto L57;
     */
    /* JADX INFO: renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m8168r(java.lang.String r20, p000.pn1 r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 377
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0552ov.m8168r(java.lang.String, pn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0064  */
    /* JADX WARN: Code duplicated, block: B:24:0x0068  */
    /* JADX WARN: Code duplicated, block: B:25:0x006a  */
    /* JADX WARN: Code duplicated, block: B:28:0x0076  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c6 A[LOOP:1: B:29:0x0078->B:39:0x00c6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:40:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:47:0x00eb A[LOOP:4: B:46:0x00e9->B:47:0x00eb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:61:0x00ac A[EDGE_INSN: B:61:0x00ac->B:36:0x00ac BREAK  A[LOOP:1: B:29:0x0078->B:39:0x00c6], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:6:0x001e  */
    /* JADX INFO: renamed from: s */
    public final void m8169s() {
        Object obj;
        List listM13004D;
        long j;
        Object value;
        C0259gx c0259gx;
        String str;
        ArrayList arrayList;
        int size;
        int i;
        Object value2;
        mo2 mo2Var;
        long j2;
        Boolean bool;
        Boolean bool2;
        mg8 mg8Var;
        Object value3;
        ArrayList arrayList2 = this.f26311i;
        int size2 = arrayList2.size();
        ArrayList arrayList3 = this.f26310h;
        if (size2 < arrayList3.size()) {
            if (!f26300C.contains(this.f26309g.mo240b())) {
                arrayList2 = arrayList3;
            }
        } else {
            arrayList2 = arrayList3;
        }
        int size3 = arrayList2.size();
        int i2 = 0;
        do {
            if (i2 >= size3) {
                obj = null;
                break;
            } else {
                obj = arrayList2.get(i2);
                i2++;
            }
        } while (!z14.m12812k(((C0663ru) obj).f31136a, this.f26314l));
        C0663ru c0663ru = (C0663ru) obj;
        boolean zEquals = arrayList2.equals(this.f26312j);
        mg8 mg8Var2 = this.f26317o;
        mg8 mg8Var3 = this.f26326x;
        long j3 = 1;
        if (zEquals) {
            if (z14.m12812k(c0663ru != null ? c0663ru.f31136a : null, ((C0259gx) mg8Var3.getValue()).f11890a)) {
                j = 1;
            } else {
                this.f26312j = arrayList2;
                if (c0663ru == null) {
                    listM13004D = arrayList2;
                } else {
                    listM13004D = zl5.m13004D(c0663ru);
                }
                if (listM13004D.equals(this.f26313k)) {
                    j = 1;
                } else {
                    this.f26313k = listM13004D;
                    while (true) {
                        value2 = mg8Var2.getValue();
                        mo2Var = (mo2) value2;
                        j2 = mo2Var.f22543a + j3;
                        bool = mo2Var.f22544b;
                        bool2 = Boolean.FALSE;
                        if (!z14.m12812k(bool, bool2)) {
                            bool2 = null;
                        }
                        j = j3;
                        if (mg8Var2.m7179k(value2, new mo2(j2, bool, bool2, mo2Var.f22548f + j, mo2Var.f22549g, 20))) {
                            break;
                            break;
                        }
                        j3 = j;
                    }
                    do {
                        mg8Var = this.f26320r;
                        value3 = mg8Var.getValue();
                    } while (!mg8Var.m7179k(value3, Long.valueOf(((Number) value3).longValue() + j)));
                }
                do {
                    value = mg8Var3.getValue();
                    c0259gx = (C0259gx) value;
                    if (c0663ru != null) {
                        str = c0663ru.f31136a;
                    } else {
                        str = null;
                    }
                    arrayList = new ArrayList(yb1.m12566V(arrayList2, 10));
                    size = arrayList2.size();
                    i = 0;
                    while (i < size) {
                        Object obj2 = arrayList2.get(i);
                        i++;
                        arrayList.add(((C0663ru) obj2).f31136a);
                    }
                } while (!mg8Var3.m7179k(value, C0259gx.m4317a(c0259gx, str, arrayList, false, null, 28)));
            }
        } else {
            this.f26312j = arrayList2;
            if (c0663ru == null) {
                listM13004D = arrayList2;
            } else {
                listM13004D = zl5.m13004D(c0663ru);
            }
            if (listM13004D.equals(this.f26313k)) {
                this.f26313k = listM13004D;
                while (true) {
                    value2 = mg8Var2.getValue();
                    mo2Var = (mo2) value2;
                    j2 = mo2Var.f22543a + j3;
                    bool = mo2Var.f22544b;
                    bool2 = Boolean.FALSE;
                    if (!z14.m12812k(bool, bool2) && !z14.m12812k(mo2Var.f22546d, bool2)) {
                        bool2 = null;
                    }
                    j = j3;
                    if (mg8Var2.m7179k(value2, new mo2(j2, bool, bool2, mo2Var.f22548f + j, mo2Var.f22549g, 20))) {
                        break;
                    } else {
                        j3 = j;
                    }
                }
                do {
                    mg8Var = this.f26320r;
                    value3 = mg8Var.getValue();
                } while (!mg8Var.m7179k(value3, Long.valueOf(((Number) value3).longValue() + j)));
            } else {
                j = 1;
            }
            do {
                value = mg8Var3.getValue();
                c0259gx = (C0259gx) value;
                if (c0663ru != null) {
                    str = c0663ru.f31136a;
                } else {
                    str = null;
                }
                arrayList = new ArrayList(yb1.m12566V(arrayList2, 10));
                size = arrayList2.size();
                i = 0;
                while (i < size) {
                    Object obj3 = arrayList2.get(i);
                    i++;
                    arrayList.add(((C0663ru) obj3).f31136a);
                }
            } while (!mg8Var3.m7179k(value, C0259gx.m4317a(c0259gx, str, arrayList, false, null, 28)));
        }
        mo2 mo2Var2 = (mo2) mg8Var2.getValue();
        if (mo2Var2.f22543a == this.f26322t) {
            return;
        }
        m8153c();
        LinkedHashMap linkedHashMap = this.f26321s;
        linkedHashMap.clear();
        this.f26323u = 0L;
        C0663ru c0663ruM7263c = mo2Var2.m7263c();
        if (c0663ruM7263c != null) {
            long j4 = this.f26324v + j;
            this.f26324v = j4;
            linkedHashMap.put(c0663ruM7263c, new C0737tu(0L, 0L, 0, j4, 14));
        }
        this.f26322t = mo2Var2.f22543a;
    }
}

package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class yh3 {

    /* JADX INFO: renamed from: a */
    public static final List f41879a = zl5.m13005E(new dl9(0.5f, 0.095f), new dl9(0.228f, 0.239f), new dl9(0.778f, 0.241f), new dl9(0.086f, 0.503f), new dl9(0.917f, 0.5f), new dl9(0.225f, 0.771f), new dl9(0.773f, 0.777f), new dl9(0.5f, 0.927f));

    /* JADX INFO: renamed from: b */
    public static final List f41880b = zl5.m13005E("M48 19 C61 19 72 0 86 4 C98 8 87 27 85 41 C82 55 95 60 92 75 C89 89 70 82 59 87 C49 93 40 100 32 94 C22 88 27 69 17 61 C3 50 0 43 9 35 C18 27 30 30 35 20 C39 9 39 12 48 19 Z", "M46 3 C63 4 62 24 73 30 C83 35 98 32 98 45 C99 60 77 61 70 72 C65 83 71 95 57 98 C43 101 35 78 23 78 C8 77 1 72 4 60 C6 48 22 40 27 28 C31 16 32 3 46 3 Z", "M32 5 C48 1 74 4 83 18 C92 32 101 60 94 76 C87 94 61 101 42 97 C25 94 6 78 4 62 C2 44 19 38 18 24 C18 13 21 7 32 5 Z", "M51 3 C76 2 93 21 96 45 C100 67 93 82 77 92 C59 103 35 98 18 89 C2 80 0 62 5 43 C12 20 27 4 51 3 Z", "M19 13 C34 1 62 2 78 9 C94 17 88 35 94 50 C102 64 98 78 83 84 C68 90 64 99 48 97 C31 96 30 85 19 73 C5 59 1 37 8 24 C10 19 14 16 19 13 Z", "M38 9 C51 0 67 17 75 17 C94 17 93 29 84 43 C78 52 96 57 95 69 C94 83 69 78 60 86 C49 98 44 101 34 91 C25 82 36 67 21 62 C6 56 0 39 12 35 C24 31 15 15 21 13 C26 10 31 14 38 9 Z", "M46 4 C62 8 85 6 90 20 C95 34 80 43 86 56 C92 69 99 84 83 89 C70 93 60 84 49 91 C38 100 23 98 20 82 C17 70 0 65 4 51 C8 39 22 34 28 22 C33 12 34 1 46 4 Z", "M22 3 C39 5 40 15 55 19 C74 25 99 19 96 35 C94 48 81 48 78 59 C75 74 97 95 78 97 C63 99 55 83 43 86 C25 88 3 90 4 74 C5 62 28 62 24 49 C21 36 8 30 10 16 C11 7 13 2 22 3 Z");

    /* JADX WARN: Code duplicated, block: B:101:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:102:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:105:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:106:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:109:0x033b  */
    /* JADX WARN: Code duplicated, block: B:110:0x033f  */
    /* JADX WARN: Code duplicated, block: B:113:0x0350  */
    /* JADX WARN: Code duplicated, block: B:114:0x0353  */
    /* JADX WARN: Code duplicated, block: B:116:0x0356  */
    /* JADX WARN: Code duplicated, block: B:122:0x039f  */
    /* JADX WARN: Code duplicated, block: B:124:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:126:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:129:0x0416  */
    /* JADX WARN: Code duplicated, block: B:131:0x0461 A[LOOP:3: B:83:0x01d9->B:131:0x0461, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:139:0x021e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:141:0x020b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:0x01f2 A[EDGE_INSN: B:144:0x01f2->B:85:0x01f2 BREAK  A[LOOP:3: B:83:0x01d9->B:131:0x0461], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:81:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:82:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:89:0x0211  */
    /* JADX WARN: Code duplicated, block: B:94:0x0232 A[LOOP:2: B:93:0x0230->B:94:0x0232, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:97:0x024d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final void m12636a(jh3 jh3Var, String str, boolean z, boolean z2, w73 w73Var, ob5 ob5Var, boolean z3, tj3 tj3Var, w73 w73Var2, k93 k93Var, int i) {
        k93 k93Var2;
        C0769up c0769up;
        boolean zM6070f;
        String string;
        Matcher matcher;
        ArrayList arrayList;
        int i2;
        int iEnd;
        List listM13004D;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int size;
        int i3;
        int size2;
        List listM13005E;
        Object obj;
        boolean z4;
        dc4 dc4Var;
        C0769up c0769up2;
        String str2;
        long j;
        k93 k93Var3;
        String str3;
        k93 k93Var4;
        Object objM6051Q;
        ob5 ob5Var2 = ob5Var;
        k93 k93Var5 = k93Var;
        jh3Var.getClass();
        String str4 = jh3Var.f16237b;
        w73Var.getClass();
        k93Var5.m6067d0(802848304);
        int i4 = i | (k93Var5.m6070f(jh3Var) ? 4 : 2) | (k93Var5.m6070f(str) ? 32 : 16) | (k93Var5.m6072g(z) ? 256 : 128) | (k93Var5.m6072g(z2) ? 2048 : 1024) | (k93Var5.m6074h(w73Var) ? 16384 : 8192) | (k93Var5.m6070f(ob5Var2) ? 131072 : 65536) | (k93Var5.m6072g(z3) ? 1048576 : 524288) | (k93Var5.m6074h(tj3Var) ? 8388608 : 4194304) | (k93Var5.m6074h(w73Var2) ? 67108864 : 33554432);
        if (k93Var5.m6053T(i4 & 1, (38347923 & i4) != 38347922)) {
            k93Var5.m6058Y();
            if ((i & 1) != 0 && !k93Var5.m6036B()) {
                k93Var5.m6056W();
            }
            k93Var5.m6091q();
            qh3 qh3Var = jh3Var.f16242g;
            boolean zM6070f2 = k93Var5.m6070f(qh3Var != null ? qh3Var.f28816i : null);
            Object objM6051Q2 = k93Var5.m6051Q();
            C0769up c0769up3 = ti1.f33974a;
            if (zM6070f2 || objM6051Q2 == c0769up3) {
                List list = qh3Var != null ? qh3Var.f28816i : null;
                if (list == null) {
                    list = wn2.f38991i;
                }
                objM6051Q2 = xb1.m12033M0(list, f41879a.size());
                k93Var5.m6083l0(objM6051Q2);
            }
            List list2 = (List) objM6051Q2;
            Object objM6051Q3 = k93Var5.m6051Q();
            Object obj2 = objM6051Q3;
            if (objM6051Q3 == c0769up3) {
                List list3 = f41880b;
                ArrayList arrayList4 = new ArrayList(yb1.m12566V(list3, 10));
                Iterator it = list3.iterator();
                while (it.hasNext()) {
                    arrayList4.add(new t51((String) it.next()));
                }
                k93Var5.m6083l0(arrayList4);
                obj2 = arrayList4;
            }
            List list4 = (List) obj2;
            int iM8695a = qc4.m8695a((EnumC0218ft) k93Var5.m6078j(qc4.f28609c), 1200);
            jg8 jg8VarM12565a = ya8.m12565a(((bc1) xb1.m12058i0(tj3Var.f34047b)).f2457a, x11.m11780Q(iM8695a, 0, null, 6), "wave-accent-start", k93Var5, 384, 8);
            jg8 jg8VarM12565a2 = ya8.m12565a(((bc1) xb1.m12067r0(tj3Var.f34047b)).f2457a, x11.m11780Q(iM8695a, 0, null, 6), "wave-accent-end", k93Var, 384, 8);
            boolean zM6070f3 = k93Var.m6070f(jg8VarM12565a) | k93Var.m6070f(jg8VarM12565a2);
            Object objM6051Q4 = k93Var.m6051Q();
            if (zM6070f3) {
                c0769up = c0769up3;
            } else {
                c0769up = c0769up3;
                if (objM6051Q4 == c0769up) {
                }
                jg8 jg8Var = (jg8) objM6051Q4;
                zM6070f = k93Var.m6070f(str4);
                Object objM6051Q5 = k93Var.m6051Q();
                obj = objM6051Q5;
                if (zM6070f || objM6051Q5 == c0769up) {
                    string = nl8.m7639L0(str4).toString();
                    Pattern patternCompile = Pattern.compile("\\s+");
                    patternCompile.getClass();
                    string.getClass();
                    matcher = patternCompile.matcher(string);
                    if (matcher.find()) {
                        i2 = 10;
                        arrayList = new ArrayList(10);
                        iEnd = 0;
                        while (true) {
                            arrayList.add(string.subSequence(iEnd, matcher.start()).toString());
                            iEnd = matcher.end();
                            if (!matcher.find()) {
                                break;
                            } else {
                                ob5Var2 = ob5Var;
                            }
                        }
                        arrayList.add(string.subSequence(iEnd, string.length()).toString());
                        listM13004D = arrayList;
                    } else {
                        listM13004D = zl5.m13004D(string.toString());
                        i2 = 10;
                    }
                    arrayList2 = new ArrayList();
                    for (Object obj3 : listM13004D) {
                        if (((String) obj3).length() > 0) {
                            arrayList2.add(obj3);
                        }
                    }
                    arrayList3 = new ArrayList(yb1.m12566V(arrayList2, i2));
                    size = arrayList2.size();
                    i3 = 0;
                    while (i3 < size) {
                        Object obj4 = arrayList2.get(i3);
                        i3++;
                        String upperCase = ((String) obj4).toUpperCase(Locale.ROOT);
                        upperCase.getClass();
                        arrayList3.add(upperCase);
                    }
                    size2 = arrayList3.size();
                    listM13005E = arrayList3;
                    if (size2 > 3) {
                        listM13005E = zl5.m13005E(xb1.m12058i0(arrayList3), xb1.m12066q0(arrayList3.subList(1, arrayList3.size() - 1), " ", null, null, null, 62), xb1.m12067r0(arrayList3));
                    }
                    List list5 = listM13005E;
                    k93Var.m6083l0(list5);
                    obj = list5;
                }
                List list6 = (List) obj;
                C0890xz c0890xz = r00.f29642c;
                kx0 kx0Var = fv7.f10117v;
                xc1 xc1VarM11457a = wc1.m11457a(c0890xz, kx0Var, k93Var, 0);
                int iHashCode = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l = k93Var.m6082l();
                ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5Var2);
                ni1.f23866d.getClass();
                k93Var.m6071f0();
                z4 = k93Var.f17469S;
                dc4Var = te4.f33812a0;
                if (z4) {
                    k93Var.m6080k(dc4Var);
                } else {
                    k93Var.m6089o0();
                }
                qh1 qh1Var = fv7.f10075F;
                tt4.m10372G(qh1Var, k93Var, xc1VarM11457a);
                qh1 qh1Var2 = fv7.f10074E;
                tt4.m10372G(qh1Var2, k93Var, n16VarM6082l);
                Integer numValueOf = Integer.valueOf(iHashCode);
                qh1 qh1Var3 = fv7.f10076G;
                tt4.m10372G(qh1Var3, k93Var, numValueOf);
                tt4.m10369D(k93Var);
                qh1 qh1Var4 = fv7.f10073D;
                tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P);
                lb5 lb5Var = lb5.f19503i;
                ob5 ob5VarM7964h = ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), 96.0f);
                s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
                c0769up2 = c0769up;
                int iHashCode2 = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l2 = k93Var.m6082l();
                ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarM7964h);
                k93Var.m6071f0();
                if (k93Var.f17469S) {
                    k93Var.m6080k(dc4Var);
                } else {
                    k93Var.m6089o0();
                }
                tt4.m10372G(qh1Var, k93Var, s15VarM9036c);
                tt4.m10372G(qh1Var2, k93Var, n16VarM6082l2);
                ml1.m7232t(iHashCode2, k93Var, qh1Var3, k93Var);
                tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P2);
                ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 0.66f);
                xc1 xc1VarM11457a2 = wc1.m11457a(new C0964zz(8.0f, true, new fr2((byte) 3)), kx0Var, k93Var, 6);
                int iHashCode3 = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l3 = k93Var.m6082l();
                ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var, ob5VarM7962f);
                k93Var.m6071f0();
                if (k93Var.f17469S) {
                    k93Var.m6080k(dc4Var);
                } else {
                    k93Var.m6089o0();
                }
                tt4.m10372G(qh1Var, k93Var, xc1VarM11457a2);
                tt4.m10372G(qh1Var2, k93Var, n16VarM6082l3);
                ml1.m7232t(iHashCode3, k93Var, qh1Var3, k93Var);
                tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P3);
                if (qh3Var != null) {
                    str2 = qh3Var.f28811d;
                } else {
                    str2 = null;
                }
                if (str2 == null) {
                    str2 = "";
                }
                j = bc1.f2451e;
                pw8.m8565b(str2, null, j, qu4.m8959o(24), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(32), 2, false, 1, 0, null, null, k93Var, 24960, 25008, 239466);
                k93Var3 = k93Var;
                if (str != null || nl8.m7654p0(str)) {
                    str3 = null;
                } else {
                    str3 = str;
                }
                if (str3 == null) {
                    k93Var3.m6065c0(-585015376);
                    k93Var3.m6090p(false);
                    k93Var4 = k93Var3;
                } else {
                    k93Var3.m6065c0(-585015375);
                    pw8.m8565b(str3, null, bc1.m1005c(0.47f, j), qu4.m8959o(16), null, null, cp4.m1997D(k93Var3), 0L, null, null, qu4.m8959o(22), 2, false, 1, 0, null, null, k93Var, 24960, 25008, 239466);
                    k93 k93Var6 = k93Var;
                    k93Var6.m6090p(false);
                    k93Var4 = k93Var6;
                }
                k93Var4.m6090p(true);
                ob5 ob5VarM7975s = ob8.m7975s(ni0.m7533T(uz0.f36301a.m10834b(lb5Var, fv7.f10107l), 0.0f, 24.0f, 0.0f, 0.0f, 13), 0.0f, 144.0f, 1);
                objM6051Q = k93Var4.m6051Q();
                if (objM6051Q == c0769up2) {
                    objM6051Q = new va3((byte) 15);
                    k93Var4.m6083l0(objM6051Q);
                }
                m12638c(list6, jg8Var, z14.m12788B(ob5VarM7975s, (y73) objM6051Q), k93Var4, 0);
                k93Var4.m6090p(true);
                k93 k93Var7 = k93Var4;
                m12637b(list2, list4, z, z2, z3, jg8Var, w73Var, w73Var2, k93Var7, (i4 & 8064) | ((i4 >> 6) & 57344) | ((i4 << 6) & 3670016) | ((i4 >> 3) & 29360128));
                k93 k93Var8 = k93Var7;
                k93Var8.m6090p(true);
                k93Var2 = k93Var8;
            }
            objM6051Q4 = ae8.m271b(new ee1(jg8VarM12565a, jg8VarM12565a2, (byte) 20));
            k93Var.m6083l0(objM6051Q4);
            jg8 jg8Var2 = (jg8) objM6051Q4;
            zM6070f = k93Var.m6070f(str4);
            Object objM6051Q6 = k93Var.m6051Q();
            obj = objM6051Q6;
            if (zM6070f) {
                string = nl8.m7639L0(str4).toString();
                Pattern patternCompile2 = Pattern.compile("\\s+");
                patternCompile2.getClass();
                string.getClass();
                matcher = patternCompile2.matcher(string);
                if (matcher.find()) {
                    listM13004D = zl5.m13004D(string.toString());
                    i2 = 10;
                } else {
                    i2 = 10;
                    arrayList = new ArrayList(10);
                    iEnd = 0;
                    while (true) {
                        arrayList.add(string.subSequence(iEnd, matcher.start()).toString());
                        iEnd = matcher.end();
                        if (!matcher.find()) {
                            break;
                            break;
                        }
                        ob5Var2 = ob5Var;
                    }
                    arrayList.add(string.subSequence(iEnd, string.length()).toString());
                    listM13004D = arrayList;
                }
                arrayList2 = new ArrayList();
                while (r0.hasNext()) {
                    if (((String) obj3).length() > 0) {
                        arrayList2.add(obj3);
                    }
                }
                arrayList3 = new ArrayList(yb1.m12566V(arrayList2, i2));
                size = arrayList2.size();
                i3 = 0;
                while (i3 < size) {
                    Object obj5 = arrayList2.get(i3);
                    i3++;
                    String upperCase2 = ((String) obj5).toUpperCase(Locale.ROOT);
                    upperCase2.getClass();
                    arrayList3.add(upperCase2);
                }
                size2 = arrayList3.size();
                listM13005E = arrayList3;
                if (size2 > 3) {
                    listM13005E = zl5.m13005E(xb1.m12058i0(arrayList3), xb1.m12066q0(arrayList3.subList(1, arrayList3.size() - 1), " ", null, null, null, 62), xb1.m12067r0(arrayList3));
                }
                List list7 = listM13005E;
                k93Var.m6083l0(list7);
                obj = list7;
            } else {
                string = nl8.m7639L0(str4).toString();
                Pattern patternCompile3 = Pattern.compile("\\s+");
                patternCompile3.getClass();
                string.getClass();
                matcher = patternCompile3.matcher(string);
                if (matcher.find()) {
                    listM13004D = zl5.m13004D(string.toString());
                    i2 = 10;
                } else {
                    i2 = 10;
                    arrayList = new ArrayList(10);
                    iEnd = 0;
                    while (true) {
                        arrayList.add(string.subSequence(iEnd, matcher.start()).toString());
                        iEnd = matcher.end();
                        if (!matcher.find()) {
                            break;
                            break;
                        }
                        ob5Var2 = ob5Var;
                    }
                    arrayList.add(string.subSequence(iEnd, string.length()).toString());
                    listM13004D = arrayList;
                }
                arrayList2 = new ArrayList();
                while (r0.hasNext()) {
                    if (((String) obj3).length() > 0) {
                        arrayList2.add(obj3);
                    }
                }
                arrayList3 = new ArrayList(yb1.m12566V(arrayList2, i2));
                size = arrayList2.size();
                i3 = 0;
                while (i3 < size) {
                    Object obj6 = arrayList2.get(i3);
                    i3++;
                    String upperCase3 = ((String) obj6).toUpperCase(Locale.ROOT);
                    upperCase3.getClass();
                    arrayList3.add(upperCase3);
                }
                size2 = arrayList3.size();
                listM13005E = arrayList3;
                if (size2 > 3) {
                    listM13005E = zl5.m13005E(xb1.m12058i0(arrayList3), xb1.m12066q0(arrayList3.subList(1, arrayList3.size() - 1), " ", null, null, null, 62), xb1.m12067r0(arrayList3));
                }
                List list8 = listM13005E;
                k93Var.m6083l0(list8);
                obj = list8;
            }
            List list9 = (List) obj;
            C0890xz c0890xz2 = r00.f29642c;
            kx0 kx0Var2 = fv7.f10117v;
            xc1 xc1VarM11457a3 = wc1.m11457a(c0890xz2, kx0Var2, k93Var, 0);
            int iHashCode4 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l4 = k93Var.m6082l();
            ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var, ob5Var2);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            z4 = k93Var.f17469S;
            dc4Var = te4.f33812a0;
            if (z4) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            qh1 qh1Var5 = fv7.f10075F;
            tt4.m10372G(qh1Var5, k93Var, xc1VarM11457a3);
            qh1 qh1Var6 = fv7.f10074E;
            tt4.m10372G(qh1Var6, k93Var, n16VarM6082l4);
            Integer numValueOf2 = Integer.valueOf(iHashCode4);
            qh1 qh1Var7 = fv7.f10076G;
            tt4.m10372G(qh1Var7, k93Var, numValueOf2);
            tt4.m10369D(k93Var);
            qh1 qh1Var8 = fv7.f10073D;
            tt4.m10372G(qh1Var8, k93Var, ob5VarM11941P4);
            lb5 lb5Var2 = lb5.f19503i;
            ob5 ob5VarM7964h2 = ob8.m7964h(ob8.m7962f(lb5Var2, 1.0f), 96.0f);
            s15 s15VarM9036c2 = qz0.m9036c(fv7.f10105j, false);
            c0769up2 = c0769up;
            int iHashCode5 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l5 = k93Var.m6082l();
            ob5 ob5VarM11941P5 = C0863x8.m11941P(k93Var, ob5VarM7964h2);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var5, k93Var, s15VarM9036c2);
            tt4.m10372G(qh1Var6, k93Var, n16VarM6082l5);
            ml1.m7232t(iHashCode5, k93Var, qh1Var7, k93Var);
            tt4.m10372G(qh1Var8, k93Var, ob5VarM11941P5);
            ob5 ob5VarM7962f2 = ob8.m7962f(lb5Var2, 0.66f);
            xc1 xc1VarM11457a4 = wc1.m11457a(new C0964zz(8.0f, true, new fr2((byte) 3)), kx0Var2, k93Var, 6);
            int iHashCode6 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l6 = k93Var.m6082l();
            ob5 ob5VarM11941P6 = C0863x8.m11941P(k93Var, ob5VarM7962f2);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var5, k93Var, xc1VarM11457a4);
            tt4.m10372G(qh1Var6, k93Var, n16VarM6082l6);
            ml1.m7232t(iHashCode6, k93Var, qh1Var7, k93Var);
            tt4.m10372G(qh1Var8, k93Var, ob5VarM11941P6);
            if (qh3Var != null) {
                str2 = qh3Var.f28811d;
            } else {
                str2 = null;
            }
            if (str2 == null) {
                str2 = "";
            }
            j = bc1.f2451e;
            pw8.m8565b(str2, null, j, qu4.m8959o(24), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(32), 2, false, 1, 0, null, null, k93Var, 24960, 25008, 239466);
            k93Var3 = k93Var;
            if (str != null) {
                str3 = null;
            } else {
                str3 = null;
            }
            if (str3 == null) {
                k93Var3.m6065c0(-585015376);
                k93Var3.m6090p(false);
                k93Var4 = k93Var3;
            } else {
                k93Var3.m6065c0(-585015375);
                pw8.m8565b(str3, null, bc1.m1005c(0.47f, j), qu4.m8959o(16), null, null, cp4.m1997D(k93Var3), 0L, null, null, qu4.m8959o(22), 2, false, 1, 0, null, null, k93Var, 24960, 25008, 239466);
                k93 k93Var9 = k93Var;
                k93Var9.m6090p(false);
                k93Var4 = k93Var9;
            }
            k93Var4.m6090p(true);
            ob5 ob5VarM7975s2 = ob8.m7975s(ni0.m7533T(uz0.f36301a.m10834b(lb5Var2, fv7.f10107l), 0.0f, 24.0f, 0.0f, 0.0f, 13), 0.0f, 144.0f, 1);
            objM6051Q = k93Var4.m6051Q();
            if (objM6051Q == c0769up2) {
                objM6051Q = new va3((byte) 15);
                k93Var4.m6083l0(objM6051Q);
            }
            m12638c(list9, jg8Var2, z14.m12788B(ob5VarM7975s2, (y73) objM6051Q), k93Var4, 0);
            k93Var4.m6090p(true);
            k93 k93Var10 = k93Var4;
            m12637b(list2, list4, z, z2, z3, jg8Var2, w73Var, w73Var2, k93Var10, (i4 & 8064) | ((i4 >> 6) & 57344) | ((i4 << 6) & 3670016) | ((i4 >> 3) & 29360128));
            k93 k93Var11 = k93Var10;
            k93Var11.m6090p(true);
            k93Var2 = k93Var11;
        } else {
            k93Var5.m6056W();
            k93Var2 = k93Var5;
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new tt8(jh3Var, str, z, z2, w73Var, ob5Var, z3, tj3Var, w73Var2, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static final void m12637b(List list, List list2, boolean z, boolean z2, boolean z3, jg8 jg8Var, w73 w73Var, w73 w73Var2, k93 k93Var, int i) {
        int i2;
        k93 k93Var2;
        int i3;
        String strM2880a;
        long j;
        int i4;
        k93 k93Var3;
        boolean z4;
        k93 k93Var4 = k93Var;
        qh1 qh1Var = fv7.f10073D;
        qh1 qh1Var2 = fv7.f10076G;
        qh1 qh1Var3 = fv7.f10074E;
        qh1 qh1Var4 = fv7.f10075F;
        mx0 mx0Var = fv7.f10105j;
        k93Var4.m6067d0(-1128576895);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var4.m6070f(list) : k93Var4.m6074h(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? k93Var4.m6070f(list2) : k93Var4.m6074h(list2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var4.m6072g(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var4.m6072g(z2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= k93Var4.m6072g(z3) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= k93Var4.m6070f(jg8Var) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i2 |= k93Var4.m6074h(w73Var) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i2 |= k93Var4.m6074h(w73Var2) ? 8388608 : 4194304;
        }
        int i5 = i2;
        if (k93Var4.m6053T(i5 & 1, (i5 & 4793491) != 4793490)) {
            int i6 = i5 >> 9;
            int i7 = (i6 & 14) | 3456 | (i6 & 112);
            Object objM6051Q = k93Var4.m6051Q();
            Object obj = ti1.f33974a;
            if (objM6051Q == obj) {
                objM6051Q = new fl9();
                k93Var4.m6083l0(objM6051Q);
            }
            fl9 fl9Var = (fl9) objM6051Q;
            C0585pr c0585pr = fl9Var.f9576a;
            Object objM6051Q2 = k93Var4.m6051Q();
            if (objM6051Q2 == obj) {
                objM6051Q2 = i15.m4847q(Boolean.FALSE);
                k93Var4.m6083l0(objM6051Q2);
            }
            ef5 ef5Var = (ef5) objM6051Q2;
            Object objM6051Q3 = k93Var4.m6051Q();
            byte b = 10;
            if (objM6051Q3 == obj) {
                objM6051Q3 = new a53(ef5Var, b);
                k93Var4.m6083l0(objM6051Q3);
            }
            fy5.m3817f(dc9.f5870a, null, (y73) objM6051Q3, k93Var4, 390);
            Boolean boolValueOf = Boolean.valueOf(z2);
            Boolean boolValueOf2 = Boolean.valueOf(z3);
            Boolean bool = (Boolean) ef5Var.getValue();
            bool.getClass();
            Object[] objArr = {boolValueOf, boolValueOf2, bool, 120000, Boolean.TRUE};
            boolean zM6074h = ((((i7 & 112) ^ 48) > 32 && k93Var4.m6072g(z3)) || (i7 & 48) == 32) | k93Var4.m6074h(fl9Var) | ((((i7 & 14) ^ 6) > 4 && k93Var4.m6072g(z2)) || (i7 & 6) == 4) | k93Var4.m6074h(c0585pr);
            Object objM6051Q4 = k93Var4.m6051Q();
            if (zM6074h || objM6051Q4 == obj) {
                i3 = 4;
                Object sj3Var = new sj3(z3, fl9Var, z2, c0585pr, ef5Var, null);
                k93Var4.m6083l0(sj3Var);
                objM6051Q4 = sj3Var;
            } else {
                i3 = 4;
            }
            ni0.m7562n(objArr, (m83) objM6051Q4, k93Var4);
            Object obj2 = c0585pr.f27702c;
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
            boolean zM6070f = ((i5 & 14) == i3 || ((i5 & 8) != 0 && k93Var4.m6074h(list))) | k93Var4.m6070f(obj2);
            Object objM6051Q5 = k93Var4.m6051Q();
            if (zM6070f || objM6051Q5 == obj) {
                objM6051Q5 = new C0693sn(list, obj2, (byte) 1);
                k93Var4.m6083l0(objM6051Q5);
            }
            s15 s15Var = (s15) objM6051Q5;
            int iHashCode = Long.hashCode(k93Var4.f17470T);
            n16 n16VarM6082l = k93Var4.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var4, ob5VarM7962f);
            ni1.f23866d.getClass();
            k93Var4.m6071f0();
            boolean z5 = k93Var4.f17469S;
            w73 w73Var3 = te4.f33812a0;
            if (z5) {
                k93Var4.m6080k(w73Var3);
            } else {
                k93Var4.m6089o0();
            }
            tt4.m10372G(
            /*  JADX ERROR: Method code generation error
                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x01fd: INVOKE (r24v1 ?? I:??[OBJECT, ARRAY]), (r12v0 'k93Var4' k93), (r7v7 's15Var' s15) STATIC call: tt4.G(m83, k93, java.lang.Object):void A[MD:(m83, k93, java.lang.Object):void (m)] (LINE:510) in method: yh3.b(java.util.List, java.util.List, boolean, boolean, boolean, jg8, w73, w73, k93, int):void, file: classes.dex
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r24v1 ??
                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                */
            /*
                Method dump skipped, instruction units count: 1337
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: p000.yh3.m12637b(java.util.List, java.util.List, boolean, boolean, boolean, jg8, w73, w73, k93, int):void");
        }

        /* JADX INFO: renamed from: c */
        public static final void m12638c(final List list, final jg8 jg8Var, final ob5 ob5Var, k93 k93Var, final int i) {
            k93 k93Var2;
            hj7 hj7VarM6095u;
            m83 m83Var;
            List list2;
            k93 k93Var3 = k93Var;
            k93Var3.m6067d0(-923743458);
            int i2 = i | (k93Var3.m6070f(list) ? 4 : 2) | (k93Var3.m6070f(jg8Var) ? 32 : 16) | (k93Var3.m6070f(ob5Var) ? 256 : 128);
            boolean z = false;
            if (k93Var3.m6053T(i2 & 1, (i2 & 147) != 146)) {
                if (list.isEmpty()) {
                    hj7VarM6095u = k93Var3.m6095u();
                    if (hj7VarM6095u == null) {
                        return;
                    }
                    final byte b = 0;
                    m83Var = new m83(list, jg8Var, ob5Var, i, b) { // from class: th3

                        /* JADX INFO: renamed from: i */
                        public final /* synthetic */ byte f33945i;

                        /* JADX INFO: renamed from: j */
                        public final /* synthetic */ List f33946j;

                        /* JADX INFO: renamed from: k */
                        public final /* synthetic */ jg8 f33947k;

                        /* JADX INFO: renamed from: l */
                        public final /* synthetic */ ob5 f33948l;

                        {
                            this.f33945i = b;
                        }

                        @Override // p000.m83
                        /* JADX INFO: renamed from: o */
                        public final Object mo5o(Object obj, Object obj2) {
                            byte b2 = this.f33945i;
                            dc9 dc9Var = dc9.f5870a;
                            ob5 ob5Var2 = this.f33948l;
                            jg8 jg8Var2 = this.f33947k;
                            List list3 = this.f33946j;
                            k93 k93Var4 = (k93) obj;
                            ((Integer) obj2).getClass();
                            switch (b2) {
                                case 0:
                                    yh3.m12638c(list3, jg8Var2, ob5Var2, k93Var4, i15.m4828F(1));
                                    break;
                                default:
                                    yh3.m12638c(list3, jg8Var2, ob5Var2, k93Var4, i15.m4828F(1));
                                    break;
                            }
                            return dc9Var;
                        }
                    };
                } else {
                    int i3 = i2 & 14;
                    boolean z2 = i3 == 4;
                    Object objM6051Q = k93Var3.m6051Q();
                    C0769up c0769up = ti1.f33974a;
                    if (z2 || objM6051Q == c0769up) {
                        list2 = list;
                        C0699st c0699st = new C0699st(xb1.m12066q0(list2, "\n", null, null, null, 62));
                        k93Var3.m6083l0(c0699st);
                        objM6051Q = c0699st;
                    } else {
                        list2 = list;
                    }
                    C0699st c0699st2 = (C0699st) objM6051Q;
                    o01 o01Var = (o01) jg8Var.getValue();
                    boolean zM6070f = (i3 == 4) | k93Var3.m6070f(o01Var);
                    Object objM6051Q2 = k93Var3.m6051Q();
                    Object obj = objM6051Q2;
                    if (zM6070f || objM6051Q2 == c0769up) {
                        ArrayList arrayList = new ArrayList(yb1.m12566V(list2, 10));
                        int i4 = 0;
                        for (Object obj2 : list2) {
                            int i5 = i4 + 1;
                            if (i4 < 0) {
                                zl5.m13018R();
                                throw null;
                            }
                            String str = (String) obj2;
                            C0624qt c0624qt = new C0624qt();
                            int iM8932d = c0624qt.m8932d(i4 == list2.size() - 1 ? new ff8(o01Var) : new ff8(bc1.f2451e, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534));
                            try {
                                c0624qt.m8930b(str);
                                c0624qt.m8931c(iM8932d);
                                arrayList.add(c0624qt.m8933e());
                                i4 = i5;
                            } catch (Throwable th) {
                                c0624qt.m8931c(iM8932d);
                                throw th;
                            }
                        }
                        k93Var3.m6083l0(arrayList);
                        obj = arrayList;
                    }
                    List list3 = (List) obj;
                    int iMo862z0 = ((e42) k93Var3.m6078j(oj1.f25525h)).mo862z0(qu4.m8959o(20));
                    boolean zM6070f2 = k93Var3.m6070f(c0699st2);
                    Object objM6051Q3 = k93Var3.m6051Q();
                    if (zM6070f2 || objM6051Q3 == c0769up) {
                        objM6051Q3 = new s11(c0699st2, (byte) 29);
                        k93Var3.m6083l0(objM6051Q3);
                    }
                    ob5 ob5VarM2743a = e38.m2743a(ob5Var, (y73) objM6051Q3);
                    boolean zM6066d = k93Var3.m6066d(iMo862z0);
                    Object objM6051Q4 = k93Var3.m6051Q();
                    if (zM6066d || objM6051Q4 == c0769up) {
                        objM6051Q4 = new xh3(iMo862z0);
                        k93Var3.m6083l0(objM6051Q4);
                    }
                    s15 s15Var = (s15) objM6051Q4;
                    int iHashCode = Long.hashCode(k93Var3.f17470T);
                    n16 n16VarM6082l = k93Var3.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var3, ob5VarM2743a);
                    ni1.f23866d.getClass();
                    k93Var3.m6071f0();
                    if (k93Var3.f17469S) {
                        k93Var3.m6080k(te4.f33812a0);
                    } else {
                        k93Var3.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var3, s15Var);
                    tt4.m10372G(fv7.f10074E, k93Var3, n16VarM6082l);
                    tt4.m10372G(fv7.f10076G, k93Var3, Integer.valueOf(iHashCode));
                    tt4.m10369D(k93Var3);
                    Iterator itM8190r = ov6.m8190r(k93Var3, ob5VarM11941P, fv7.f10073D, 660367124, list3);
                    k93 k93Var4 = k93Var3;
                    while (itM8190r.hasNext()) {
                        pw8.m8566c((C0699st) itM8190r.next(), null, 0L, qu4.m8959o(20), null, cp4.m1996C(k93Var4), 0L, new ir8(6), qu4.m8959o(20), 2, false, 1, 0, null, null, new lx8(0L, 0L, null, null, null, 0L, null, null, 0, 0, 0L, null, 16777215), k93Var, 24576, 100691376, 230254);
                        k93Var4 = k93Var;
                        z = false;
                    }
                    k93Var4.m6090p(z);
                    k93Var4.m6090p(true);
                    k93Var2 = k93Var4;
                }
                hj7VarM6095u.f12920d = m83Var;
            }
            k93Var3.m6056W();
            k93Var2 = k93Var3;
            hj7VarM6095u = k93Var2.m6095u();
            if (hj7VarM6095u != null) {
                final byte b2 = 1;
                m83Var = new m83(list, jg8Var, ob5Var, i, b2) { // from class: th3

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ byte f33945i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ List f33946j;

                    /* JADX INFO: renamed from: k */
                    public final /* synthetic */ jg8 f33947k;

                    /* JADX INFO: renamed from: l */
                    public final /* synthetic */ ob5 f33948l;

                    {
                        this.f33945i = b2;
                    }

                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj3, Object obj4) {
                        byte b3 = this.f33945i;
                        dc9 dc9Var = dc9.f5870a;
                        ob5 ob5Var2 = this.f33948l;
                        jg8 jg8Var2 = this.f33947k;
                        List list4 = this.f33946j;
                        k93 k93Var5 = (k93) obj3;
                        ((Integer) obj4).getClass();
                        switch (b3) {
                            case 0:
                                yh3.m12638c(list4, jg8Var2, ob5Var2, k93Var5, i15.m4828F(1));
                                break;
                            default:
                                yh3.m12638c(list4, jg8Var2, ob5Var2, k93Var5, i15.m4828F(1));
                                break;
                        }
                        return dc9Var;
                    }
                };
                hj7VarM6095u.f12920d = m83Var;
            }
        }
    }

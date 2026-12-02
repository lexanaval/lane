package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mf6 implements o83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ List f22152i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ w73 f22153j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ef5 f22154k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ pe6 f22155l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ y73 f22156m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ w73 f22157n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ String f22158o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ int f22159p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ yi4 f22160q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ jg8 f22161r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ jg8 f22162s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ jg8 f22163t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ ef5 f22164u;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ ef5 f22165v;

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ ef5 f22166w;

    public mf6(int i, w73 w73Var, w73 w73Var2, y73 y73Var, yi4 yi4Var, ef5 ef5Var, ef5 ef5Var2, ef5 ef5Var3, ef5 ef5Var4, pe6 pe6Var, jg8 jg8Var, jg8 jg8Var2, jg8 jg8Var3, String str, List list) {
        this.f22152i = list;
        this.f22153j = w73Var;
        this.f22154k = ef5Var;
        this.f22155l = pe6Var;
        this.f22156m = y73Var;
        this.f22157n = w73Var2;
        this.f22158o = str;
        this.f22159p = i;
        this.f22160q = yi4Var;
        this.f22161r = jg8Var;
        this.f22162s = jg8Var2;
        this.f22163t = jg8Var3;
        this.f22164u = ef5Var2;
        this.f22165v = ef5Var3;
        this.f22166w = ef5Var4;
    }

    /* JADX WARN: Code duplicated, block: B:114:0x02b7 A[PHI: r4
  0x02b7: PHI (r4v26 int) = (r4v9 int), (r4v27 int) binds: [B:113:0x02b5, B:109:0x02ae] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:120:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:123:0x02db  */
    /* JADX WARN: Code duplicated, block: B:124:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:128:0x02ea  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.o83
    /* JADX INFO: renamed from: m */
    public final Object mo272m(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        int i2;
        int i3;
        byte b;
        zf6 zf6Var;
        long j;
        long jLongValue;
        long jLongValue2;
        int i4;
        int i5;
        int i6;
        Object objM6051Q;
        byte b2;
        int i7;
        int iAbs;
        boolean z;
        boolean z2;
        pg4 pg4Var = (pg4) obj;
        int iIntValue = ((Number) obj2).intValue();
        k93 k93Var = (k93) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        if ((iIntValue2 & 6) == 0) {
            i = (k93Var.m6070f(pg4Var) ? 4 : 2) | iIntValue2;
        } else {
            i = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i |= k93Var.m6066d(iIntValue) ? 32 : 16;
        }
        byte b3 = 1;
        if (k93Var.m6053T(i & 1, (i & 147) != 146)) {
            qf6 qf6Var = (qf6) this.f22152i.get(iIntValue);
            k93Var.m6065c0(-1629260374);
            qe6 qe6Var = qf6Var.f28711b;
            lb5 lb5Var = lb5.f19503i;
            C0769up c0769up = ti1.f33974a;
            ef5 ef5Var = this.f22154k;
            if (qe6Var != null) {
                k93Var.m6065c0(-1629245960);
                boolean zM12812k = z14.m12812k((qe6) this.f22161r.getValue(), qe6Var);
                boolean zM6070f = k93Var.m6070f(ef5Var);
                if ((((i & 112) ^ 48) <= 32 || !k93Var.m6066d(iIntValue)) && (i & 48) != 32) {
                    b3 = 0;
                }
                int i8 = (zM6070f ? 1 : 0) | b3;
                Object objM6051Q2 = k93Var.m6051Q();
                if (i8 != 0 || objM6051Q2 == c0769up) {
                    objM6051Q2 = new jf6(ef5Var, iIntValue, (byte) 0);
                    k93Var.m6083l0(objM6051Q2);
                }
                ob5 ob5VarM12788B = z14.m12788B(lb5Var, (y73) objM6051Q2);
                ot1 ot1Var = af6.f704c;
                te6.m10263a(qe6Var, zM12812k, this.f22153j, ni0.m7533T(ob5VarM12788B, 12.0f, 0.0f, 0.0f, 0.0f, 14), k93Var, 0);
                k93Var.m6090p(false);
                z2 = false;
            } else {
                k93Var.m6065c0(-1628920181);
                int i9 = qf6Var.f28710a;
                pe6 pe6Var = this.f22155l;
                ue6 ue6Var = (ue6) pe6Var.f27196a.get(i9);
                ue6 ue6Var2 = (ue6) xb1.m12061l0(i9 + 1, pe6Var.f27196a);
                Long l = ue6Var2 != null ? ue6Var2.f35563b : null;
                boolean zM6070f2 = k93Var.m6070f(ue6Var) | k93Var.m6070f(l);
                Object objM6051Q3 = k93Var.m6051Q();
                if (zM6070f2 || objM6051Q3 == c0769up) {
                    ue6Var.getClass();
                    String str = ue6Var.f35562a;
                    List list = ue6Var.f35565d;
                    Long l2 = ue6Var.f35563b;
                    if (l2 == null || l2.longValue() < 0 || nl8.m7654p0(str) || list.isEmpty()) {
                        i2 = i;
                        i3 = iIntValue;
                        b = 1;
                    } else {
                        List listM2229J0 = d48.m2229J0(new q00(d48.m2223D0(new r79(new zu2(new q00(list, b3), true, new ec6((byte) 18)), new ec6((byte) 19))), (byte) 3));
                        ArrayList arrayList = new ArrayList(list.size());
                        Iterator it = list.iterator();
                        int i10 = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                i2 = i;
                                i3 = iIntValue;
                                b = b3;
                                if (i10 == str.length() && !arrayList.isEmpty()) {
                                    zf6Var = new zf6(arrayList);
                                    break;
                                }
                                break;
                            }
                            b = b3;
                            yf6 yf6Var = (yf6) it.next();
                            i2 = i;
                            String str2 = yf6Var.f41815a;
                            i3 = iIntValue;
                            long j2 = yf6Var.f41816b;
                            Long l3 = yf6Var.f41817c;
                            if (str2.length() != 0 && j2 >= 0 && ((l3 == null || l3.longValue() >= j2) && str2.length() <= str.length() - i10)) {
                                String str3 = yf6Var.f41815a;
                                Iterator it2 = it;
                                if (str.regionMatches(i10, str3, 0, str3.length())) {
                                    int length = str2.length() + i10;
                                    if (!nl8.m7654p0(str2)) {
                                        long j3 = yf6Var.f41816b;
                                        if (yf6Var.f41818d) {
                                            j = j3;
                                            jLongValue2 = j;
                                        } else if (l3 == null || l3.longValue() <= j3) {
                                            ArrayList arrayListM9055G = r00.m9055G(new Long[]{(Long) xb1.m12061l0(zl5.m13033l(listM2229J0, Long.valueOf(j3)) + 1, listM2229J0), ue6Var.f35564c, l});
                                            ArrayList arrayList2 = new ArrayList();
                                            j = j3;
                                            int size = arrayListM9055G.size();
                                            int i11 = 0;
                                            while (i11 < size) {
                                                int i12 = size;
                                                Object obj5 = arrayListM9055G.get(i11);
                                                i11++;
                                                if (((Number) obj5).longValue() > j) {
                                                    arrayList2.add(obj5);
                                                }
                                                size = i12;
                                            }
                                            Long l4 = (Long) xb1.m12070u0(arrayList2);
                                            if (l4 != null) {
                                                jLongValue = l4.longValue() - j;
                                                if (jLongValue > 900) {
                                                    jLongValue = 900;
                                                }
                                            } else {
                                                jLongValue = 320;
                                            }
                                            long j4 = Long.MAX_VALUE - j;
                                            if (jLongValue > j4) {
                                                jLongValue = j4;
                                            }
                                            jLongValue2 = j + jLongValue;
                                        } else {
                                            jLongValue2 = l3.longValue();
                                            j = j3;
                                        }
                                        arrayList.add(new wf6(j, i10, length, jLongValue2));
                                    }
                                    b3 = b;
                                    i = i2;
                                    iIntValue = i3;
                                    i10 = length;
                                    it = it2;
                                }
                            }
                        }
                        k93Var.m6083l0(zf6Var);
                        objM6051Q3 = zf6Var;
                    }
                    zf6Var = null;
                    k93Var.m6083l0(zf6Var);
                    objM6051Q3 = zf6Var;
                } else {
                    i2 = i;
                    i3 = iIntValue;
                    b = 1;
                }
                zf6 zf6Var2 = (zf6) objM6051Q3;
                boolean z3 = i9 == ((Number) this.f22162s.getValue()).intValue() ? b : 0;
                boolean zBooleanValue = ((Boolean) this.f22163t.getValue()).booleanValue();
                ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
                boolean zM6070f3 = k93Var.m6070f(ef5Var);
                if (((i2 & 112) ^ 48) > 32) {
                    i4 = i3;
                    if (k93Var.m6066d(i4)) {
                        i5 = b;
                    }
                    i6 = (zM6070f3 ? 1 : 0) | i5;
                    objM6051Q = k93Var.m6051Q();
                    if (i6 == 0 || objM6051Q == c0769up) {
                        b2 = b;
                        objM6051Q = new jf6(ef5Var, i4, b2);
                        k93Var.m6083l0(objM6051Q);
                    } else {
                        b2 = b;
                    }
                    ob5 ob5VarM12788B2 = z14.m12788B(ob5VarM7962f, (y73) objM6051Q);
                    i7 = this.f22159p;
                    if (i7 >= 0) {
                        iAbs = Math.abs(i7 - i4);
                    } else {
                        iAbs = b2;
                    }
                    if (i7 >= 0 || i4 >= i7) {
                        z = 0;
                    } else {
                        z = b2;
                    }
                    if (!((Boolean) this.f22164u.getValue()).booleanValue() && (((Boolean) this.f22165v.getValue()).booleanValue() || !this.f22160q.f41921j.mo2590a())) {
                        b2 = 0;
                    }
                    z2 = false;
                    af6.m281a(ue6Var, i9, z3, zBooleanValue, zf6Var2, this.f22153j, this.f22156m, this.f22157n, this.f22158o, ob5VarM12788B2, iAbs, z, b2, ((Boolean) this.f22166w.getValue()).booleanValue(), k93Var, 32776);
                    k93Var = k93Var;
                    k93Var.m6090p(false);
                } else {
                    i4 = i3;
                }
                if ((i2 & 48) == 32) {
                    i5 = b;
                } else {
                    i5 = 0;
                }
                i6 = (zM6070f3 ? 1 : 0) | i5;
                objM6051Q = k93Var.m6051Q();
                if (i6 == 0) {
                    b2 = b;
                    objM6051Q = new jf6(ef5Var, i4, b2);
                    k93Var.m6083l0(objM6051Q);
                } else {
                    b2 = b;
                    objM6051Q = new jf6(ef5Var, i4, b2);
                    k93Var.m6083l0(objM6051Q);
                }
                ob5 ob5VarM12788B3 = z14.m12788B(ob5VarM7962f, (y73) objM6051Q);
                i7 = this.f22159p;
                if (i7 >= 0) {
                    iAbs = Math.abs(i7 - i4);
                } else {
                    iAbs = b2;
                }
                if (i7 >= 0) {
                    z = 0;
                } else {
                    z = 0;
                }
                if (!((Boolean) this.f22164u.getValue()).booleanValue()) {
                    b2 = 0;
                }
                z2 = false;
                af6.m281a(ue6Var, i9, z3, zBooleanValue, zf6Var2, this.f22153j, this.f22156m, this.f22157n, this.f22158o, ob5VarM12788B3, iAbs, z, b2, ((Boolean) this.f22166w.getValue()).booleanValue(), k93Var, 32776);
                k93Var = k93Var;
                k93Var.m6090p(false);
            }
            k93Var.m6090p(z2);
        } else {
            k93Var.m6056W();
        }
        return dc9.f5870a;
    }
}

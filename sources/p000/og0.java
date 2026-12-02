package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class og0 {

    /* JADX INFO: renamed from: a */
    public static final xk7 f25333a = new xk7("[A-Za-z0-9_-]{1,128}");

    /* JADX INFO: renamed from: b */
    public static final xk7 f25334b = new xk7("#[0-9a-fA-F]{6}");

    /* JADX INFO: renamed from: a */
    public static final boolean m8005a(String str) {
        try {
            vd9 vd9VarM8844c = qp4.m8844c(str);
            if (!z14.m12812k(vd9VarM8844c.f36928r, eb9.f7441l) || nl8.m7654p0(vd9VarM8844c.f36919i)) {
                return false;
            }
            String str2 = vd9VarM8844c.f36923m;
            if (str2 != null && str2.length() != 0) {
                return false;
            }
            String str3 = vd9VarM8844c.f36924n;
            return str3 == null || str3.length() == 0;
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final ng0 m8006b(String str, ng0 ng0Var, e57 e57Var) {
        str.getClass();
        ng0 ng0VarM8007c = null;
        if (ng0Var == null || !m8009e(ng0Var, str)) {
            ng0Var = null;
        }
        if (e57Var != null) {
            if (!z14.m12812k(e57Var.f7151a, str)) {
                e57Var = null;
            }
            if (e57Var != null) {
                ng0VarM8007c = m8007c(e57Var);
            }
        }
        return (ng0VarM8007c == null || (ng0Var != null && ng0VarM8007c.f23774b < ng0Var.f23774b)) ? ng0Var : ng0VarM8007c;
    }

    /* JADX INFO: renamed from: c */
    public static final ng0 m8007c(e57 e57Var) {
        Object next;
        String str = e57Var.f7151a;
        List<wg0> list = e57Var.f7155e;
        ArrayList arrayList = new ArrayList(yb1.m12566V(list, 10));
        for (wg0 wg0Var : list) {
            yp0 yp0Var = wg0Var.f38652c;
            if (yp0Var != null) {
                oo0 oo0Var = yp0Var.f42176b;
                vp0 vp0Var = yp0Var.f42175a;
                if (z14.m12812k(vp0Var.f37399g, str) && z14.m12812k(vp0Var.f37404l, "owned") && z14.m12812k(vp0Var.f37394b, oo0Var.f25973a) && z14.m12812k(vp0Var.f37402j, oo0Var.f25982j)) {
                    String str2 = wg0Var.f38654e;
                    cj0 cj0Var = oo0Var.f25986n;
                    yu2 yu2Var = new yu2(new zu2(new q00(new String[]{str2, cj0Var != null ? cj0Var.f4382e : null, oo0Var.f25983k.f4382e}, (byte) 0), false, new sw7((byte) 19)));
                    do {
                        if (!yu2Var.hasNext()) {
                            next = null;
                            break;
                        }
                        next = yu2Var.next();
                    } while (!m8005a((String) next));
                    String str3 = (String) next;
                    if (str3 != null) {
                        arrayList.add(new tg0(wg0Var.f38653d, wg0Var.f38650a, vp0Var.f37393a, str3));
                    }
                }
            }
            return null;
        }
        ng0 ng0Var = new ng0(e57Var.f7151a, e57Var.f7152b, e57Var.f7153c, e57Var.f7154d, arrayList);
        if (m8009e(ng0Var, str)) {
            return ng0Var;
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m8008d(b54 b54Var) {
        Float fValueOf;
        if (b54Var instanceof y54) {
            y54 y54Var = (y54) b54Var;
            if (!y54Var.mo7800c()) {
                oy3 oy3Var = c54.f3730a;
                String strMo7799a = y54Var.mo7799a();
                strMo7799a.getClass();
                try {
                    fValueOf = tl8.m10337L(strMo7799a) ? Float.valueOf(Float.parseFloat(strMo7799a)) : null;
                } catch (NumberFormatException unused) {
                }
                if (fValueOf != null && Math.abs(fValueOf.floatValue()) <= Float.MAX_VALUE) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x008c  */
    /* JADX WARN: Code duplicated, block: B:40:0x008e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0090  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b1 A[LOOP:0: B:46:0x00ab->B:48:0x00b1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:51:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e2 A[LOOP:1: B:52:0x00dc->B:54:0x00e2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:57:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:63:0x010e  */
    /* JADX INFO: renamed from: e */
    public static final boolean m8009e(ng0 ng0Var, String str) {
        int iOrdinal;
        boolean zIsEmpty;
        ArrayList arrayList;
        Iterator it;
        ArrayList arrayList2;
        Iterator it2;
        int i;
        ng0Var.getClass();
        List<tg0> list = ng0Var.f23777e;
        str.getClass();
        String str2 = ng0Var.f23773a;
        if (z14.m12812k(str2, str)) {
            xk7 xk7Var = f25333a;
            if (xk7Var.m12222d(str2) && ng0Var.f23774b >= 0 && ng0Var.f23775c >= 0) {
                ch0 ch0Var = ng0Var.f23776d;
                float f = ch0Var.f4275c;
                List list2 = ch0Var.f4274b;
                if (Math.abs(f) <= Float.MAX_VALUE) {
                    float f2 = ch0Var.f4275c;
                    if (f2 >= 0.0f && f2 < 360.0f) {
                        if (list2 == null || !list2.isEmpty()) {
                            Iterator it3 = list2.iterator();
                            while (it3.hasNext()) {
                                if (!f25334b.m12222d((String) it3.next())) {
                                }
                            }
                            iOrdinal = ch0Var.f4273a.ordinal();
                            if (iOrdinal != 0 || iOrdinal == 1) {
                                zIsEmpty = list2.isEmpty();
                            } else if (iOrdinal != 2) {
                                if (iOrdinal != 3) {
                                    fr2.m3615n();
                                    return false;
                                }
                                int size = list2.size();
                                if (2 > size || size >= 4) {
                                    zIsEmpty = false;
                                } else {
                                    zIsEmpty = true;
                                }
                            } else if (list2.size() == 1) {
                                zIsEmpty = true;
                            } else {
                                zIsEmpty = false;
                            }
                            if (zIsEmpty && list.size() <= 2) {
                                arrayList = new ArrayList(yb1.m12566V(list, 10));
                                it = list.iterator();
                                while (it.hasNext()) {
                                    arrayList.add(Integer.valueOf(((tg0) it.next()).f33913a));
                                }
                                if (xb1.m12052c0(arrayList).size() == list.size()) {
                                    arrayList2 = new ArrayList(yb1.m12566V(list, 10));
                                    it2 = list.iterator();
                                    while (it2.hasNext()) {
                                        arrayList2.add(((tg0) it2.next()).f33914b);
                                    }
                                    if (xb1.m12052c0(arrayList2).size() == list.size()) {
                                        if (list != null || !list.isEmpty()) {
                                            for (tg0 tg0Var : list) {
                                                i = tg0Var.f33913a;
                                                float f3 = tg0Var.f33916d;
                                                if (1 <= i || i >= 3 || !xk7Var.m12222d(tg0Var.f33914b) || Math.abs(f3) > Float.MAX_VALUE || -180.0f > f3 || f3 > 180.0f || !m8005a(tg0Var.f33915c)) {
                                                }
                                            }
                                        }
                                        return true;
                                    }
                                }
                            }
                        } else {
                            iOrdinal = ch0Var.f4273a.ordinal();
                            if (iOrdinal != 0) {
                                zIsEmpty = list2.isEmpty();
                            } else {
                                zIsEmpty = list2.isEmpty();
                            }
                            if (zIsEmpty) {
                                arrayList = new ArrayList(yb1.m12566V(list, 10));
                                it = list.iterator();
                                while (it.hasNext()) {
                                    arrayList.add(Integer.valueOf(((tg0) it.next()).f33913a));
                                }
                                if (xb1.m12052c0(arrayList).size() == list.size()) {
                                    arrayList2 = new ArrayList(yb1.m12566V(list, 10));
                                    it2 = list.iterator();
                                    while (it2.hasNext()) {
                                        arrayList2.add(((tg0) it2.next()).f33914b);
                                    }
                                    if (xb1.m12052c0(arrayList2).size() == list.size()) {
                                        if (list != null) {
                                        }
                                        while (r8.hasNext()) {
                                            i = tg0Var.f33913a;
                                            float f4 = tg0Var.f33916d;
                                            if (1 <= i) {
                                            }
                                        }
                                        return true;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }
}

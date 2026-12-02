package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class j07 {

    /* JADX INFO: renamed from: m */
    public static final byte f15466m;

    /* JADX INFO: renamed from: a */
    public final fh2 f15467a;

    /* JADX INFO: renamed from: b */
    public final t07 f15468b;

    /* JADX INFO: renamed from: c */
    public final long f15469c;

    /* JADX INFO: renamed from: d */
    public final ci2 f15470d;

    /* JADX INFO: renamed from: e */
    public final List f15471e;

    /* JADX INFO: renamed from: f */
    public final Map f15472f;

    /* JADX INFO: renamed from: g */
    public final oi8 f15473g;

    /* JADX INFO: renamed from: h */
    public final List f15474h;

    /* JADX INFO: renamed from: i */
    public final ih2 f15475i;

    /* JADX INFO: renamed from: j */
    public final int f15476j;

    /* JADX INFO: renamed from: k */
    public final String f15477k;

    /* JADX INFO: renamed from: l */
    public final String f15478l;

    static {
        hh2 hh2Var = ih2.Companion;
        oi8 oi8Var = oi8.f25508f;
        f15466m = ci2.f4332g;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0113  */
    public j07(fh2 fh2Var, t07 t07Var, long j, ci2 ci2Var, List list, Map map, oi8 oi8Var) {
        List listM13034m;
        long jLongValue;
        long j2;
        fh2Var.getClass();
        t07Var.getClass();
        ci2Var.getClass();
        long j3 = ci2Var.f4335c;
        list.getClass();
        map.getClass();
        oi8Var.getClass();
        this.f15467a = fh2Var;
        this.f15468b = t07Var;
        this.f15469c = j;
        this.f15470d = ci2Var;
        this.f15471e = list;
        this.f15472f = map;
        this.f15473g = oi8Var;
        g05 g05Var = ci2Var.f4337e;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!nl8.m7654p0(((vh2) obj).f37080b)) {
                arrayList.add(obj);
            }
        }
        int iM9521t = s05.m9521t(yb1.m12566V(arrayList, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM9521t < 16 ? 16 : iM9521t);
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            linkedHashMap.put(((vh2) obj2).f37079a, obj2);
        }
        ArrayList<vh2> arrayList2 = new ArrayList();
        Iterator it = ci2Var.f4338f.iterator();
        while (it.hasNext()) {
            vh2 vh2Var = (vh2) linkedHashMap.get((String) it.next());
            if (vh2Var != null) {
                String str = vh2Var.f37080b;
                vh2 vh2Var2 = (vh2) xb1.m12068s0(arrayList2);
                if (!z14.m12812k(str, vh2Var2 != null ? vh2Var2.f37080b : null)) {
                    arrayList2.add(vh2Var);
                }
            }
        }
        if (arrayList2.isEmpty()) {
            listM13034m = zl5.m13004D(new bh2(null, 0L, ci2Var.f4335c, null));
        } else {
            bp4 bp4VarM13037p = zl5.m13037p();
            for (vh2 vh2Var3 : arrayList2) {
                int i3 = i + 1;
                vh2 vh2Var4 = (vh2) xb1.m12061l0(i3, arrayList2);
                String str2 = vh2Var4 != null ? vh2Var4.f37079a : null;
                if (str2 != null) {
                    jLongValue = ((Number) s05.m9516o(str2, g05Var)).longValue() + 2000;
                    jLongValue = jLongValue > j3 ? j3 : jLongValue;
                }
                Long l = vh2Var3.f37082d;
                l = (l == null || l.longValue() <= 0) ? null : l;
                long jLongValue2 = (i != 0 || l == null || l.longValue() < jLongValue) ? ((Number) s05.m9516o(vh2Var3.f37079a, g05Var)).longValue() : 0L;
                if (i != 0 || jLongValue2 <= 0) {
                    j2 = jLongValue2;
                } else {
                    long j4 = jLongValue2;
                    j2 = j4;
                    bp4VarM13037p.add(new bh2(null, 0L, j4, null));
                }
                long j5 = j3;
                long jMin = Math.min(jLongValue - j2, l != null ? l.longValue() : Long.MAX_VALUE) + j2;
                bp4VarM13037p.add(new bh2(vh2Var3.f37080b, j2, jMin, vh2Var3));
                long jLongValue3 = str2 != null ? ((Number) s05.m9516o(str2, g05Var)).longValue() : j5;
                if (jMin < jLongValue3) {
                    bp4VarM13037p.add(new bh2(null, jMin, jLongValue3, null));
                }
                i = i3;
                j3 = j5;
            }
            listM13034m = zl5.m13034m(bp4VarM13037p);
        }
        this.f15474h = listM13034m;
        fh2 fh2Var2 = this.f15467a;
        this.f15475i = fh2Var2.f9423c;
        sh2 sh2Var = fh2Var2.f9421a;
        this.f15476j = sh2Var.f32274d;
        this.f15477k = sh2Var.f32272b;
        this.f15478l = sh2Var.f32273c;
    }
}

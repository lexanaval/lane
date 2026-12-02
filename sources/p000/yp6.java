package p000;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yp6 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f42205m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f42206n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f42207o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f42208p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yp6(Object obj, Object obj2, Object obj3, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f42205m = b;
        this.f42206n = obj;
        this.f42207o = obj2;
        this.f42208p = obj3;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f42205m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                ((yp6) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return dc9Var;
            case 1:
                ((yp6) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return dc9Var;
            case 2:
                ((yp6) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return dc9Var;
            case 3:
                ((yp6) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return dc9Var;
            case 4:
                ((yp6) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ((yp6) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ((yp6) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ((yp6) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                ((yp6) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return dc9Var;
            case 9:
                return ((yp6) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
            default:
                ((yp6) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return dc9Var;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f42205m;
        Object obj2 = this.f42208p;
        Object obj3 = this.f42207o;
        switch (b) {
            case 0:
                return new yp6((ms6) this.f42206n, (String) obj3, (String) obj2, nn1Var, (byte) 0);
            case 1:
                return new yp6((jz6) this.f42206n, (ef5) obj3, (ef5) obj2, nn1Var, (byte) 1);
            case 2:
                return new yp6((y57) this.f42206n, (w73) obj3, (ef5) obj2, nn1Var, (byte) 2);
            case 3:
                return new yp6((l77) this.f42206n, (String) obj3, (x67) obj2, nn1Var, (byte) 3);
            case 4:
                return new yp6((m77) this.f42206n, (ca7) obj3, (ef5) obj2, nn1Var, (byte) 4);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return new yp6((zm7) this.f42206n, (jk4) obj3, (List) obj2, nn1Var, (byte) 5);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return new yp6((zm7) this.f42206n, (w73) obj3, (ef5) obj2, nn1Var, (byte) 6);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return new yp6((xm7) this.f42206n, (mm7) obj3, (ef5) obj2, nn1Var, (byte) 7);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                yp6 yp6Var = new yp6((ot8) obj3, (rt6) obj2, nn1Var, (byte) 8);
                yp6Var.f42206n = obj;
                return yp6Var;
            case 9:
                yp6 yp6Var2 = new yp6((pv8) obj3, (rt6) obj2, nn1Var, (byte) 9);
                yp6Var2.f42206n = obj;
                return yp6Var2;
            default:
                return new yp6((n19) this.f42206n, (jf5) obj3, (ef5) obj2, nn1Var, (byte) 10);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        m77 m77Var;
        byte b = this.f42205m;
        cp1 cp1Var = cp1.f4897l;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f42207o;
        Object obj3 = this.f42208p;
        switch (b) {
            case 0:
                yy4.m12769w(obj);
                ms6 ms6Var = (ms6) this.f42206n;
                String str = (String) obj2;
                str.getClass();
                ms6Var.f22710c.m3633h(str, (String) obj3, false);
                return dc9Var;
            case 1:
                ef5 ef5Var = (ef5) obj2;
                yy4.m12769w(obj);
                if (((jz6) this.f42206n) != null && ((az6) ef5Var.getValue()).f1879a != null) {
                    ((ef5) obj3).setValue((az6) ef5Var.getValue());
                }
                return dc9Var;
            case 2:
                yy4.m12769w(obj);
                if (((z57) ((ef5) obj3).getValue()).f42949s) {
                    mg8 mg8Var = ((y57) this.f42206n).f41359h;
                    mg8Var.m7181m(null, z57.m12890a((z57) mg8Var.getValue(), false, false, null, null, null, false, null, null, null, 0, null, null, false, false, null, null, false, false, false, false, 786431));
                    ((w73) obj2).mo240b();
                }
                return dc9Var;
            case 3:
                yy4.m12769w(obj);
                l77 l77Var = (l77) this.f42206n;
                String str2 = (String) obj2;
                x67 x67Var = (x67) obj3;
                str2.getClass();
                x67Var.getClass();
                i77 i77Var = l77Var.f19271b;
                i77Var.getClass();
                if (!i77Var.f14015n) {
                    g77 g77Var = new g77(nl8.m7639L0(str2).toString(), x67Var);
                    if (!z14.m12812k(i77Var.f14011j, g77Var) || !z14.m12812k(i77Var.m4902d(), i77Var.f14012k)) {
                        i77Var.m4907i(null);
                        i77Var.f14011j = g77Var;
                        i77Var.f14009h.m7181m(null, new j77(x67Var, i77Var.f14014m, null, 122));
                        if (i77Var.f14014m) {
                            i77Var.m4905g();
                        }
                    }
                }
                return dc9Var;
            case 4:
                yy4.m12769w(obj);
                float f = k97.f17504c;
                if (((Boolean) ((ef5) obj3).getValue()).booleanValue() && (m77Var = (m77) this.f42206n) != null) {
                    ca7 ca7Var = (ca7) obj2;
                    String str3 = m77Var.f20972a;
                    boolean z = m77Var.f20981j;
                    str3.getClass();
                    xf8 xf8Var = ca7Var.f3984d;
                    if (xf8Var != null) {
                        xf8Var.mo895i(null);
                    }
                    ca7Var.f3984d = e65.m2776G(r00.m9066R(ca7Var), null, null, new w60(ca7Var, str3, z, (nn1) null, (byte) 8), 3);
                }
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                yy4.m12769w(obj);
                zm7 zm7Var = (zm7) this.f42206n;
                jk4 jk4Var = (jk4) obj2;
                List list = (List) obj3;
                jk4Var.getClass();
                list.getClass();
                id0 id0Var = zm7Var.f43598b;
                zm7Var.f43599c = new ox5(id0Var.m5004m(), Long.valueOf(id0Var.m5005n()));
                vm7 vm7Var = zm7Var.f43600d;
                vm7Var.getClass();
                vm7Var.m11088d();
                String str4 = jk4Var.f16351a;
                if (str4 == null || nl8.m7654p0(str4)) {
                    str4 = null;
                }
                boolean zM12591u = yb4.m12591u(jk4Var);
                mg8 mg8Var2 = vm7Var.f37306e;
                ArrayList arrayList = new ArrayList();
                for (Object obj4 : list) {
                    if (!nl8.m7654p0(((j39) obj4).f15651a)) {
                        arrayList.add(obj4);
                    }
                }
                int iM9521t = s05.m9521t(yb1.m12566V(arrayList, 10));
                if (iM9521t < 16) {
                    iM9521t = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iM9521t);
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj5 = arrayList.get(i);
                    i++;
                    linkedHashMap.put(((j39) obj5).f15651a, obj5);
                }
                mg8Var2.m7181m(null, new xm7(jk4Var, linkedHashMap, zM12591u && str4 != null, !zM12591u || str4 == null, (!zM12591u || str4 == null) ? jd4.m5641b(mc4.f21456Qc, new Object[0]) : null, 5094));
                if (zM12591u && str4 != null) {
                    vm7Var.m11087c(str4);
                }
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                yy4.m12769w(obj);
                ef5 ef5Var2 = (ef5) obj3;
                if (((xm7) ef5Var2.getValue()).f40622m != null && !((xm7) ef5Var2.getValue()).f40617h) {
                    ((zm7) this.f42206n).f43600d.m11088d();
                    ((w73) obj2).mo240b();
                }
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                mm7 mm7Var = (mm7) obj2;
                yy4.m12769w(obj);
                if (!((xm7) this.f42206n).m12241b()) {
                    mm7Var.m7240b();
                    int i2 = um7.f35894d;
                    mm7Var.m7244f(((xm7) ((ef5) obj3).getValue()).f40612c);
                }
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                yy4.m12769w(obj);
                zo1 zo1Var = (zo1) this.f42206n;
                ot8 ot8Var = (ot8) obj2;
                pv8 pv8Var = ot8Var.f26219A;
                rt6 rt6Var = (rt6) obj3;
                my6 my6Var = new my6(pv8Var, ot8Var, (byte) 24);
                e65.m2776G(zo1Var, null, cp1Var, new mt8(pv8Var, rt6Var, null, (byte) 0), 1);
                e65.m2776G(zo1Var, null, cp1Var, new rh6(ot8Var, pv8Var, rt6Var, my6Var, null, (byte) 11), 1);
                e65.m2776G(zo1Var, null, cp1Var, new j27(pv8Var, rt6Var, my6Var, (nn1) null, (byte) 17), 1);
                return dc9Var;
            case 9:
                yy4.m12769w(obj);
                zo1 zo1Var2 = (zo1) this.f42206n;
                pv8 pv8Var2 = (pv8) obj2;
                rt6 rt6Var2 = (rt6) obj3;
                e65.m2776G(zo1Var2, null, cp1Var, new mt8(pv8Var2, rt6Var2, null, (byte) 1), 1);
                e65.m2776G(zo1Var2, null, cp1Var, new mt8(pv8Var2, rt6Var2, null, (byte) 2), 1);
                return e65.m2776G(zo1Var2, null, cp1Var, new mt8(rt6Var2, pv8Var2, null), 1);
            default:
                yy4.m12769w(obj);
                n19 n19Var = (n19) this.f42206n;
                if (n19Var != null) {
                    ((ef5) obj3).setValue(n19Var);
                }
                ((jf5) obj2).m5687H1(Boolean.valueOf(n19Var != null));
                return dc9Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yp6(Object obj, rt6 rt6Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f42205m = b;
        this.f42207o = obj;
        this.f42208p = rt6Var;
    }
}

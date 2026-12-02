package p000;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: bf */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0056bf extends x83 implements n83 {

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ byte f2569p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0056bf(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.f2569p = b;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        Object value;
        Object value2;
        byte b = this.f2569p;
        sk5 sk5Var = sk5.f32500i;
        boolean z = true;
        Object obj4 = this.f41330j;
        switch (b) {
            case 0:
                return ((C0866xb) obj4).m12019i((za4) obj, ((Boolean) obj2).booleanValue(), (nn1) obj3);
            case 1:
                return ((c50) obj4).m1582h((String) obj, (String) obj2, (nn1) obj3);
            case 2:
                return ((xh7) obj4).m12162e((EnumC0527o6) obj, (String) obj2, (nn1) obj3);
            case 3:
                ((f11) obj4).getClass();
                throw null;
            case 4:
                Object obj5 = ((g81) obj2).f10693a;
                ((f11) obj4).getClass();
                throw null;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return ((wo6) obj4).m11645a((String) obj, (List) obj2, (nn1) obj3);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return ((xh7) obj4).m12162e((EnumC0527o6) obj, (String) obj2, (nn1) obj3);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return ((l49) obj4).m6535b((String) obj, ((Boolean) obj2).booleanValue(), (nn1) obj3);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return ((id7) obj4).m5036d((t07) obj, (nc7) obj2, (nn1) obj3);
            case 9:
                return ((id7) obj4).m5038f((t07) obj, (String) obj2, (nn1) obj3);
            case 10:
                return ((nq4) obj4).m7688a((String) obj, ((Number) obj2).intValue(), (nn1) obj3);
            case 11:
                String str = (String) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                nn1 nn1Var = (nn1) obj3;
                rn5 rn5Var = (rn5) obj4;
                rn5Var.getClass();
                return !rn5.m9355d(str) ? new nq7(new pk5(400, "Invalid invitation ID", null, null, 12)) : rn5Var.m9356a(new bf1(rn5Var, str, zBooleanValue, null, (byte) 1), true, new C0006a5(2, null, (byte) 21), nn1Var);
            case 12:
                return ((md6) obj4).m7166y((kd6) obj, ((Number) obj2).longValue(), (nn1) obj3);
            case 13:
                return ((md6) obj4).m7166y((kd6) obj, ((Number) obj2).longValue(), (nn1) obj3);
            case 14:
                String str2 = (String) obj;
                nn1 nn1Var2 = (nn1) obj3;
                sh6 sh6Var = (sh6) obj4;
                sh6Var.getClass();
                List listM12052c0 = xb1.m12052c0((List) obj2);
                if (sh6.m9792h(str2) && !listM12052c0.isEmpty() && listM12052c0.size() <= 20) {
                    if (!listM12052c0.isEmpty()) {
                        Iterator it = listM12052c0.iterator();
                        while (it.hasNext()) {
                            if (!sh6.m9792h((String) it.next())) {
                            }
                        }
                    }
                    return sh6.m9789d(sh6Var, new C0314ie(sh6Var, str2, listM12052c0, (nn1) null, (byte) 29), null, new rh6(sh6Var, listM12052c0, (nn1) null, (byte) 0), nn1Var2, 2);
                }
                return sh6.m9791f("Invalid playlist invitation");
            case 15:
                String str3 = (String) obj;
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                nn1 nn1Var3 = (nn1) obj3;
                sh6 sh6Var2 = (sh6) obj4;
                sh6Var2.getClass();
                return !sh6.m9792h(str3) ? sh6.m9791f("Invalid playlist ID") : sh6.m9789d(sh6Var2, new bf1(sh6Var2, str3, zBooleanValue2, null, (byte) 2), str3, new rh6(sh6Var2, str3, (nn1) null, (byte) 2), nn1Var3, 4);
            case 16:
                String str4 = (String) obj;
                String str5 = (String) obj2;
                nn1 nn1Var4 = (nn1) obj3;
                sh6 sh6Var3 = (sh6) obj4;
                sh6Var3.getClass();
                return (sh6.m9792h(str4) && sh6.m9792h(str5)) ? sh6.m9789d(sh6Var3, new rh6(sh6Var3, str4, str5, (nn1) null), str4, new C0006a5(2, null, (byte) 24), nn1Var4, 4) : sh6.m9791f("Invalid playlist participant");
            case 17:
                jk4 jk4Var = (jk4) obj;
                boolean zBooleanValue3 = ((Boolean) obj2).booleanValue();
                nn1 nn1Var5 = (nn1) obj3;
                wo6 wo6Var = (wo6) obj4;
                id0 id0Var = wo6Var.f39054b;
                String str6 = jk4Var.f16351a;
                if (str6 == null) {
                    return new nq7(new pk5(400, "Playlist has no ID", null, null, 12));
                }
                if (nl8.m7654p0(str6) || jk4Var.f16365o == lk4.f19990k) {
                    return new nq7(new pk5(400, "Collection cannot be saved", null, null, 12));
                }
                String strM5004m = id0Var.m5004m();
                return strM5004m == null ? new nq7(sk5Var) : wo6Var.m11646a0(str6, new no6(wo6Var, strM5004m, id0Var.m5005n(), zBooleanValue3, jk4Var, str6, null), nn1Var5);
            case 18:
                jk4 jk4Var2 = (jk4) obj;
                String str7 = (String) obj2;
                nn1 nn1Var6 = (nn1) obj3;
                wo6 wo6Var2 = (wo6) obj4;
                id0 id0Var2 = wo6Var2.f39054b;
                String str8 = jk4Var2.f16351a;
                if (str8 != null) {
                    if (nl8.m7654p0(str8)) {
                        str8 = null;
                    }
                    if (str8 != null) {
                        if (!r00.m9108q0(new String[]{"public", "private"}).contains(str7)) {
                            return new nq7(new pk5(400, "Invalid playlist visibility", null, null, 12));
                        }
                        if (z14.m12812k(str8, "lane_likes") || jk4Var2.f16365o != lk4.f19989j || !jk4Var2.f16366p.f11329g) {
                            return new nq7(new pk5(403, "Playlist visibility cannot be changed", null, null, 12));
                        }
                        String strM5004m2 = id0Var2.m5004m();
                        return strM5004m2 == null ? new nq7(sk5Var) : wo6Var2.m11646a0(str8, new qo6(wo6Var2, str8, jk4Var2, str7, strM5004m2, id0Var2.m5005n(), null), nn1Var6);
                    }
                }
                return new nq7(new pk5(400, "Playlist has no ID", null, null, 12));
            case 19:
                return ((ig9) obj4).m5099z((String) obj, ((Boolean) obj2).booleanValue(), (nn1) obj3);
            case 20:
                return ((ig9) obj4).m5099z((String) obj, ((Boolean) obj2).booleanValue(), (nn1) obj3);
            case 21:
                String str9 = (String) obj;
                String str10 = (String) obj2;
                str9.getClass();
                str10.getClass();
                j18 j18Var = (j18) obj4;
                j18Var.getClass();
                l08 l08Var = j18Var.f15536b;
                o07 o07VarM6436d = l08Var.m6436d("playlist:".concat(str9), str10, (String) obj3);
                if (o07VarM6436d == null || (l08Var.m6435c(o07VarM6436d) instanceof nq7)) {
                    j18Var.m5473v();
                    z = false;
                } else {
                    mg8 mg8Var = j18Var.f15537c;
                    do {
                        value = mg8Var.getValue();
                    } while (!mg8Var.m7179k(value, e18.m2729a((e18) value, null, null, null, null, null, null, null, null, null, null, 1023)));
                }
                return Boolean.valueOf(z);
            default:
                wb4 wb4Var = (wb4) obj;
                String str11 = (String) obj2;
                wb4Var.getClass();
                str11.getClass();
                j18 j18Var2 = (j18) obj4;
                j18Var2.getClass();
                l08 l08Var2 = j18Var2.f15536b;
                o07 o07VarM6436d2 = l08Var2.m6436d(wb4Var.m11450a(), str11, (String) obj3);
                if (o07VarM6436d2 == null || (l08Var2.m6435c(o07VarM6436d2) instanceof nq7)) {
                    j18Var2.m5473v();
                    z = false;
                } else {
                    mg8 mg8Var2 = j18Var2.f15537c;
                    do {
                        value2 = mg8Var2.getValue();
                    } while (!mg8Var2.m7179k(value2, e18.m2729a((e18) value2, null, null, null, null, null, null, null, null, null, null, 1023)));
                    long j = j18Var2.f15539e + 1;
                    j18Var2.f15539e = j;
                    e65.m2776G(r00.m9066R(j18Var2), null, null, new C0631r(j18Var2, wb4Var, o07VarM6436d2, j, (nn1) null, (byte) 12), 3);
                }
                return Boolean.valueOf(z);
        }
    }
}

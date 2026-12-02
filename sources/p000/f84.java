package p000;

import com.skiy.lane.internal.C0103N;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f84 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f8966i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ qx7 f8967j;

    public /* synthetic */ f84(qx7 qx7Var, byte b) {
        this.f8966i = b;
        this.f8967j = qx7Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        String str;
        g44 g44Var;
        Long lValueOf;
        String strMo7799a;
        byte b = this.f8966i;
        dc9 dc9Var = dc9.f5870a;
        qx7 qx7Var = this.f8967j;
        switch (b) {
            case 0:
                ((rp5) qx7Var.m9028e(fk7.m3566a(rp5.class), null, null)).m9376b();
                r39 r39Var = (r39) qx7Var.m9028e(fk7.m3566a(r39.class), null, null);
                e65.m2776G(r39Var.f29934l, null, null, new C0935z6(r39Var, null, (byte) 26), 3);
                ((bj6) qx7Var.m9028e(fk7.m3566a(bj6.class), null, null)).m1201k();
                return dc9Var;
            case 1:
                r39 r39Var2 = (r39) qx7Var.m9028e(fk7.m3566a(r39.class), null, null);
                e65.m2776G(r39Var2.f29934l, null, null, new C0935z6(r39Var2, null, (byte) 26), 3);
                return dc9Var;
            case 2:
                ((rp5) qx7Var.m9028e(fk7.m3566a(rp5.class), null, null)).m9376b();
                return dc9Var;
            case 3:
                return (c82) qx7Var.m9028e(fk7.m3566a(c82.class), null, null);
            case 4:
                String language = Locale.getDefault().getLanguage();
                language.getClass();
                C0561p3 c0561p3M2970h = ((ig9) qx7Var.m9028e(fk7.m3566a(ig9.class), null, null)).f14558h.m2970h();
                if (c0561p3M2970h == null || (str = c0561p3M2970h.f26720o) == null) {
                    str = "XX";
                }
                return new mg3(language, str);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return C0249gn.m4162e();
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ((fh3) qx7Var.m9028e(fk7.m3566a(fh3.class), null, null)).m3509d();
                e65.m2776G((zo1) qx7Var.m9028e(fk7.m3566a(zo1.class), null, m94.f21063a), null, null, new r84(qx7Var, null, (byte) 0), 3);
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                Boolean bool = (Boolean) ((kg8) qx7Var.m9028e(fk7.m3566a(kg8.class), null, m94.f21066d)).getValue();
                bool.getClass();
                return bool;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                Boolean bool2 = (Boolean) ((kg8) qx7Var.m9028e(fk7.m3566a(kg8.class), null, m94.f21066d)).getValue();
                bool2.getClass();
                return bool2;
            case 9:
                Boolean bool3 = (Boolean) ((kg8) qx7Var.m9028e(fk7.m3566a(kg8.class), null, m94.f21066d)).getValue();
                bool3.getClass();
                return bool3;
            case 10:
                String strB04 = C0103N.f4874a.b04(0L, 5, 0L, 0L, "");
                strB04.getClass();
                int length = strB04.length();
                if (1 > length || length >= 129) {
                    return null;
                }
                try {
                    b54 b54VarM2765e = e44.f7100d.m2765e(strB04);
                    g44Var = b54VarM2765e instanceof g44 ? (g44) b54VarM2765e : null;
                    break;
                } catch (IllegalArgumentException unused) {
                }
                if (g44Var == null) {
                    return null;
                }
                List<b54> list = g44Var.f10486i;
                if (list.size() != 4) {
                    return null;
                }
                ArrayList arrayList = new ArrayList(yb1.m12566V(g44Var, 10));
                for (b54 b54Var : list) {
                    y54 y54Var = b54Var instanceof y54 ? (y54) b54Var : null;
                    if (y54Var == null || y54Var.mo7800c()) {
                        return null;
                    }
                    try {
                        lValueOf = Long.valueOf(c54.m1593i(y54Var));
                    } catch (u44 unused2) {
                        lValueOf = null;
                    }
                    if (lValueOf == null) {
                        return null;
                    }
                    long jLongValue = lValueOf.longValue();
                    if (0 > jLongValue || jLongValue >= 4294967296L) {
                        lValueOf = null;
                    }
                    if (lValueOf == null) {
                        return null;
                    }
                    arrayList.add(lValueOf);
                    break;
                }
                if (((Number) arrayList.get(0)).longValue() != 1) {
                    return null;
                }
                if (((Number) arrayList.get(1)).longValue() == 0 && ((Number) arrayList.get(2)).longValue() == 0) {
                    return null;
                }
                long jLongValue2 = ((Number) arrayList.get(1)).longValue();
                vv6.m11125k(16);
                String string = Long.toString(jLongValue2, 16);
                string.getClass();
                String strM7659u0 = nl8.m7659u0(8, string);
                long jLongValue3 = ((Number) arrayList.get(2)).longValue();
                vv6.m11125k(16);
                String string2 = Long.toString(jLongValue3, 16);
                string2.getClass();
                return new eg5(((Number) arrayList.get(3)).longValue(), strM7659u0 + nl8.m7659u0(8, string2));
            case 11:
                ((fh3) qx7Var.m9028e(fk7.m3566a(fh3.class), null, null)).m3510e();
                return dc9Var;
            case 12:
                Boolean bool4 = (Boolean) ((kg8) qx7Var.m9028e(fk7.m3566a(kg8.class), null, m94.f21066d)).getValue();
                bool4.getClass();
                return bool4;
            case 13:
                ((rp5) qx7Var.m9028e(fk7.m3566a(rp5.class), null, null)).m9376b();
                ((bj6) qx7Var.m9028e(fk7.m3566a(bj6.class), null, null)).m1201k();
                return dc9Var;
            case 14:
                String str2 = (String) ((id0) qx7Var.m9028e(fk7.m3566a(id0.class), null, null)).f14320n.f32186i.getValue();
                if (str2 == null || nl8.m7654p0(str2) || str2.length() > 16384) {
                    return null;
                }
                try {
                    List listM7664z0 = nl8.m7664z0(str2, new char[]{'.'});
                    if (listM7664z0.size() != 3) {
                        return null;
                    }
                    if (!listM7664z0.isEmpty()) {
                        Iterator it = listM7664z0.iterator();
                        while (it.hasNext()) {
                            if (nl8.m7654p0((String) it.next())) {
                                return null;
                            }
                        }
                    }
                    cv0.f5129e.getClass();
                    cv0 cv0Var = cv0.f5130f;
                    bv0 bv0Var = bv0.f3285k;
                    if (cv0Var.f5134d != bv0Var) {
                        cv0Var = new cv0(cv0Var.f5131a, cv0Var.f5132b, cv0Var.f5133c, bv0Var);
                    }
                    b54 b54VarM2765e2 = e44.f7100d.m2765e(ul8.m10752P(cv0.m2151a(cv0Var, (CharSequence) listM7664z0.get(1), 0, 6), 0, 3));
                    u54 u54Var = b54VarM2765e2 instanceof u54 ? (u54) b54VarM2765e2 : null;
                    b54 b54Var2 = u54Var != null ? (b54) u54Var.get("laneId") : null;
                    y54 y54Var2 = b54Var2 instanceof y54 ? (y54) b54Var2 : null;
                    if (y54Var2 == null) {
                        return null;
                    }
                    if (!y54Var2.mo7800c()) {
                        y54Var2 = null;
                    }
                    if (y54Var2 == null || (strMo7799a = y54Var2.mo7799a()) == null || nl8.m7654p0(strMo7799a) || strMo7799a.length() > 256) {
                        return null;
                    }
                    for (int i = 0; i < strMo7799a.length(); i++) {
                        if (Character.isISOControl(strMo7799a.charAt(i))) {
                            return null;
                        }
                        break;
                    }
                    return strMo7799a;
                } catch (Exception unused3) {
                    return null;
                }
            case 15:
                Boolean bool5 = (Boolean) ((kg8) qx7Var.m9028e(fk7.m3566a(kg8.class), null, m94.f21066d)).getValue();
                bool5.getClass();
                return bool5;
            case 16:
                return (wh2) qx7Var.m9028e(fk7.m3566a(wh2.class), null, null);
            case 17:
                c82 c82Var = (c82) qx7Var.m9028e(fk7.m3566a(c82.class), null, null);
                if (c82.m1600i(c82Var)) {
                    return new mi3(c82Var, (byte) 14);
                }
                return null;
            case 18:
                return (id0) qx7Var.m9028e(fk7.m3566a(id0.class), null, null);
            case 19:
                return Long.valueOf(((id0) qx7Var.m9028e(fk7.m3566a(id0.class), null, null)).m5005n());
            default:
                dg5 dg5Var = (dg5) qx7Var.m9028e(fk7.m3566a(dg5.class), null, null);
                zo1 zo1Var = (zo1) qx7Var.m9028e(fk7.m3566a(zo1.class), null, m94.f21063a);
                f22 f22Var = p92.f26968a;
                return new wh5(dg5Var, zo1Var, b12.f1947k, null, new q46(qx7Var, (byte) 1), 8);
        }
    }
}

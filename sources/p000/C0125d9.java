package p000;

import android.content.Context;
import android.os.Bundle;
import android.webkit.WebView;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: d9 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0125d9 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f5681i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f5682j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f5683k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f5684l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f5685m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f5686n;

    public /* synthetic */ C0125d9(id0 id0Var, t07 t07Var, uz4 uz4Var, id4 id4Var, String str) {
        this.f5681i = (byte) 8;
        this.f5682j = id0Var;
        this.f5683k = t07Var;
        this.f5685m = uz4Var;
        this.f5686n = id4Var;
        this.f5684l = str;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        String strM7224l;
        List listSubList;
        byte b = this.f5681i;
        final byte b2 = 2;
        boolean z = false;
        i = 0;
        i = 0;
        int i = 0;
        final byte b3 = 1;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f5686n;
        Object obj3 = this.f5685m;
        Object obj4 = this.f5683k;
        Object obj5 = this.f5682j;
        Object obj6 = this.f5684l;
        switch (b) {
            case 0:
                C0900y8 c0900y8 = (C0900y8) obj5;
                c0900y8.f41496a = ((ig1) obj4).m5058c((String) obj6, (C0863x8) obj3, new C0161e9((ef5) obj2, (byte) 0));
                return new C0198f9(c0900y8, (byte) 0);
            case 1:
                tj4 tj4Var = (tj4) obj;
                lj4 lj4Var = ((C0174em) obj4).f7966a;
                tj4Var.f34056h = (bw8) obj5;
                tj4Var.f34057i = (zr3) obj6;
                tj4Var.f34051c = (iv7) obj3;
                tj4Var.f34052d = (yn1) obj2;
                tj4Var.f34053e = lj4Var != null ? lj4Var.f19938x : null;
                tj4Var.f34054f = lj4Var != null ? lj4Var.f19939y : null;
                tj4Var.f34055g = lj4Var != null ? (zj9) z14.m12822v(lj4Var, oj1.f25537t) : null;
                return dc9Var;
            case 2:
                nu6 nu6Var = (nu6) obj5;
                nu6Var.f24406x.addView(nu6Var, nu6Var.f24407y);
                nu6Var.m7712o((w73) obj4, (ru6) obj3, (String) obj6, (ce4) obj2);
                return new C0198f9(nu6Var, (byte) 2);
            case 3:
                bk7 bk7Var = (bk7) obj5;
                rg2 rg2Var = (rg2) obj4;
                bk7 bk7Var2 = (bk7) obj6;
                ae6 ae6Var = (ae6) obj3;
                ep8 ep8Var = (ep8) obj2;
                nt6 nt6Var = (nt6) obj;
                if (!mt6.m7329a(bk7Var.f2804i, nt6Var.f24343a)) {
                    rg2Var.m9281v();
                }
                bk7Var.f2804i = nt6Var.f24343a;
                long j = nt6Var.f24344b;
                bk7Var2.f2804i = j;
                rg2Var.m9272h(j, nt6Var.f24345c);
                ae6Var.m266b(Float.intBitsToFloat((int) (cp4.m2003J(nt6Var, false) & 4294967295L)), (int) (ep8Var.f8176m.f9783G & 4294967295L));
                nt6Var.m7707a();
                return dc9Var;
            case 4:
                w73 w73Var = (w73) obj4;
                se7 se7Var = (se7) obj6;
                eh6 eh6Var = (eh6) obj3;
                ef5 ef5Var = (ef5) obj2;
                o38 o38Var = (o38) obj;
                o38Var.getClass();
                long jLongValue = ((Number) ((w73) obj5).mo240b()).longValue();
                m38.m7096n(o38Var, new da7(jLongValue > 0 ? nv4.m7751j(((Number) w73Var.mo240b()).longValue() / jLongValue, 0.0f, 1.0f) : 0.0f, new fb1(0.0f, 1.0f), 0));
                m38.m7095m(o38Var, new C0643ra(se7Var, eh6Var, ef5Var, (byte) 28));
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                jv3 jv3Var = (jv3) obj5;
                C0802vl c0802vl = (C0802vl) obj4;
                ef5 ef5Var2 = (ef5) obj2;
                ef5 ef5Var3 = (ef5) obj6;
                ef5 ef5Var4 = (ef5) obj3;
                Context context = (Context) obj;
                context.getClass();
                FrameLayout frameLayout = new FrameLayout(context);
                try {
                    WebView webView = new WebView(context);
                    C0913yl c0913yl = new C0913yl(webView, jv3Var, new a53(ef5Var2, (byte) 12), new a53(ef5Var3, (byte) 13), new a53(ef5Var4, (byte) 14));
                    c0802vl.f37232a = c0913yl;
                    frameLayout.addView(webView, new FrameLayout.LayoutParams(-1, -1));
                    c0913yl.m12669g();
                    break;
                } catch (RuntimeException unused) {
                    C0913yl c0913yl2 = c0802vl.f37232a;
                    if (c0913yl2 != null) {
                        c0913yl2.m12664a();
                    }
                    c0802vl.f37232a = null;
                    ((y73) ef5Var2.getValue()).mo37c(new bw3(1, jd4.m5641b(mc4.f21566Y2, new Object[0])));
                }
                return frameLayout;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                xi5 xi5Var = (xi5) obj5;
                ef5 ef5Var5 = (ef5) obj2;
                ef5 ef5Var6 = (ef5) obj4;
                C0715t8 c0715t8 = (C0715t8) obj6;
                ef5 ef5Var7 = (ef5) obj3;
                String str = (String) obj;
                str.getClass();
                if (((Boolean) ef5Var5.getValue()).booleanValue()) {
                    ef5Var5.setValue(Boolean.FALSE);
                    if (((Boolean) ef5Var6.getValue()).booleanValue()) {
                        xi5Var.m12194b(new gx4((byte) 27), new rk6(str, true));
                    } else {
                        fy4.m3725K(xi5Var, c0715t8, ef5Var7, str, new C0563p5(EnumC0309i9.f14085q));
                    }
                }
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                id4 id4Var = (id4) obj5;
                String str2 = (String) obj6;
                String str3 = (String) obj4;
                String str4 = (String) obj3;
                ef5 ef5Var8 = (ef5) obj2;
                n59 n59Var = (n59) obj;
                n59Var.getClass();
                String str5 = (String) xb1.m12030J0(n59Var.f23304b);
                t07 t07Var = n59Var.f23305c;
                if (str5 == null) {
                    strM7224l = null;
                } else {
                    str2 = str3 + " ";
                    strM7224l = ml1.m7224l("“", str5, "”");
                }
                id4Var.m5024a(new hd4(t07Var, str2, strM7224l, n59Var.f23303a.f15655e, new d65(str4, new C0511nr(ef5Var8, n59Var, null, (byte) 1))));
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                id0 id0Var = (id0) obj5;
                t07 t07Var2 = (t07) obj4;
                uz4 uz4Var = (uz4) obj3;
                id4 id4Var2 = (id4) obj2;
                String str6 = (String) obj6;
                j39 j39Var = (j39) obj;
                j39Var.getClass();
                if (z14.m12812k(id0Var.f14322p.f32186i.getValue(), t07Var2) && !id0Var.f14301A) {
                    uz4Var.getClass();
                    if (uz4Var.f36312d.m6657s(j39Var, true)) {
                        id4Var2.m5024a(new hd4(t07Var2, str6, j39Var.f15655e, (d65) null, 20));
                    }
                }
                return dc9Var;
            case 9:
                String str7 = (String) obj6;
                m83 m83Var = (m83) obj4;
                m83 m83Var2 = (m83) obj3;
                ((e80) obj).getClass();
                ((ef5) obj2).setValue(null);
                ((ef5) obj5).setValue(Boolean.FALSE);
                if (str7 != null) {
                    m83Var.mo5o(str7, null);
                    m83Var2.mo5o(str7, null);
                }
                return dc9Var;
            case 10:
                yc5 yc5Var = (yc5) obj5;
                ck7 ck7Var = (ck7) obj4;
                zj7 zj7Var = (zj7) obj6;
                zy7 zy7Var = (zy7) obj3;
                xj7 xj7Var = (xj7) obj2;
                float fFloatValue = ((Float) obj).floatValue();
                uc5 uc5VarM12603I = yc5.m12603I(yc5Var.f41680g);
                if (uc5VarM12603I != null) {
                    d65 d65Var = (d65) yc5Var.f35132e;
                    long j2 = uc5VarM12603I.f35413b;
                    long j3 = uc5VarM12603I.f35412a;
                    ((yi9) d65Var.f5580j).m12650a(Float.intBitsToFloat((int) (j3 >> 32)), j2);
                    ((yi9) d65Var.f5581k).m12650a(Float.intBitsToFloat((int) (j3 & 4294967295L)), j2);
                    uc5 uc5VarM10671a = ((uc5) ck7Var.f4584i).m10671a(uc5VarM12603I);
                    ck7Var.f4584i = uc5VarM10671a;
                    float fM13175j = zy7Var.m13175j(zy7Var.m13171f(uc5VarM10671a.f35412a));
                    zj7Var.f43474i = fM13175j;
                    xj7Var.f40405i = !bv4.m1357y(fM13175j - fFloatValue);
                    z = true;
                }
                return Boolean.valueOf(z);
            case 11:
                ArrayList arrayList = (ArrayList) obj4;
                ak7 ak7Var = (ak7) obj6;
                ii5 ii5Var = (ii5) obj3;
                Bundle bundle = (Bundle) obj2;
                bi5 bi5Var = (bi5) obj;
                bi5Var.getClass();
                ((xj7) obj5).f40405i = true;
                int iIndexOf = arrayList.indexOf(bi5Var);
                if (iIndexOf != -1) {
                    int i2 = iIndexOf + 1;
                    listSubList = arrayList.subList(ak7Var.f987i, i2);
                    ak7Var.f987i = i2;
                } else {
                    listSubList = wn2.f38991i;
                }
                ii5Var.m5109a(bi5Var.f2691j, bundle, bi5Var, listSubList);
                return dc9Var;
            case 12:
                u41 u41Var = (u41) obj;
                u41Var.getClass();
                uj7 uj7Var = (uj7) ((jg8) obj5).getValue();
                ((jg8) obj4).getValue();
                xj7 xj7Var2 = new xj7();
                xj7Var2.f40405i = !uj7Var.m10736j();
                return u41Var.m10605d(new C0125d9(xj7Var2, (dd3) obj6, (dd3) obj3, (w73) obj2, uj7Var, (byte) 13));
            case 13:
                xj7 xj7Var3 = (xj7) obj5;
                dd3 dd3Var = (dd3) obj4;
                dd3 dd3Var2 = (dd3) obj6;
                w73 w73Var2 = (w73) obj3;
                uj7 uj7Var2 = (uj7) obj2;
                ve4 ve4Var = (ve4) obj;
                ve4Var.getClass();
                if (xj7Var3.f40405i) {
                    xj7Var3.f40405i = false;
                    md2.m7141L0(ve4Var, dd3Var, new v05(ve4Var, (byte) 1));
                    b04.m781s(ve4Var, dd3Var);
                    ve4Var.mo7156x(103079215107L, new mw4(uj7Var2, dd3Var, (byte) 23), dd3Var2);
                    w73Var2.mo240b();
                } else {
                    ve4Var.m11009a();
                }
                return dc9Var;
            case 14:
                bk7 bk7Var3 = (bk7) obj5;
                rg2 rg2Var2 = (rg2) obj4;
                bk7 bk7Var4 = (bk7) obj6;
                tc6 tc6Var = (tc6) obj3;
                ep8 ep8Var2 = (ep8) obj2;
                nt6 nt6Var2 = (nt6) obj;
                if (!mt6.m7329a(bk7Var3.f2804i, nt6Var2.f24343a)) {
                    rg2Var2.m9281v();
                }
                bk7Var3.f2804i = nt6Var2.f24343a;
                long j4 = nt6Var2.f24344b;
                bk7Var4.f2804i = j4;
                rg2Var2.m9272h(j4, nt6Var2.f24345c);
                tc6Var.m10186c(Float.intBitsToFloat((int) (cp4.m2003J(nt6Var2, false) >> 32)), (int) (ep8Var2.f8176m.f9783G >> 32));
                nt6Var2.m7707a();
                return dc9Var;
            case 15:
                jo5 jo5Var = (jo5) obj5;
                nk6 nk6Var = (nk6) obj4;
                ef5 ef5Var9 = (ef5) obj2;
                ef5 ef5Var10 = (ef5) obj6;
                ef5 ef5Var11 = (ef5) obj3;
                ok6 ok6Var = (ok6) obj;
                ok6Var.getClass();
                if (ok6Var.f25719f) {
                    long j5 = ok6Var.f25715b;
                    id0 id0Var2 = jo5Var.f16514b;
                    if (id0Var2.m5004m() != null && id0Var2.m5005n() == j5) {
                        i = 1;
                    }
                }
                ef5Var9.setValue(Boolean.TRUE);
                jo5Var.m5775t(nk6Var.f23997a);
                ((w73) ef5Var10.getValue()).mo240b();
                if (i != 0) {
                    ((y73) ef5Var11.getValue()).mo37c(ok6Var.f25714a.f23998b);
                }
                return dc9Var;
            case 16:
                final j77 j77Var = (j77) obj5;
                f98 f98Var = (f98) obj4;
                w73 w73Var3 = (w73) obj6;
                y73 y73Var = (y73) obj3;
                y73 y73Var2 = (y73) obj2;
                mi4 mi4Var = (mi4) obj;
                mi4Var.getClass();
                final byte b4 = z ? (byte) 1 : (byte) 0;
                mi4Var.m7190R("connections-heading", "heading", new bh1(-503948923, true, new n83() { // from class: d77
                    @Override // p000.n83
                    /* JADX INFO: renamed from: g */
                    public final Object mo25g(Object obj7, Object obj8, Object obj9) {
                        dl8 dl8Var;
                        String strM2880a;
                        byte b5 = b4;
                        C0769up c0769up = ti1.f33974a;
                        dc9 dc9Var2 = dc9.f5870a;
                        j77 j77Var2 = j77Var;
                        switch (b5) {
                            case 0:
                                k93 k93Var = (k93) obj8;
                                int iIntValue = ((Integer) obj9).intValue();
                                ((pg4) obj7).getClass();
                                if (k93Var.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    String strM2880a2 = ec4.m2880a(j77Var2.f15864a.f39834i, new Object[0], k93Var);
                                    long j6 = bc1.f2451e;
                                    q03 q03VarM1997D = cp4.m1997D(k93Var);
                                    long jM8959o = qu4.m8959o(26);
                                    long jM8959o2 = qu4.m8959o(35);
                                    ob5 ob5VarM7533T = ni0.m7533T(lb5.f19503i, 0.0f, 0.0f, 0.0f, 16.0f, 7);
                                    Object objM6051Q = k93Var.m6051Q();
                                    if (objM6051Q == c0769up) {
                                        objM6051Q = new h67((byte) 3);
                                        k93Var.m6083l0(objM6051Q);
                                    }
                                    pw8.m8565b(strM2880a2, e38.m2744b(ob5VarM7533T, false, (y73) objM6051Q), j6, jM8959o, null, null, q03VarM1997D, 0L, null, null, jM8959o2, 0, false, 0, 0, null, null, k93Var, 24960, 48, 259944);
                                } else {
                                    k93Var.m6056W();
                                }
                                return dc9Var2;
                            case 1:
                                k93 k93Var2 = (k93) obj8;
                                int iIntValue2 = ((Integer) obj9).intValue();
                                ((pg4) obj7).getClass();
                                if (!k93Var2.m6053T(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                    k93Var2.m6056W();
                                    return dc9Var2;
                                }
                                int iOrdinal = j77Var2.f15864a.ordinal();
                                if (iOrdinal == 0) {
                                    dl8Var = (dl8) kk8.f18223y0.getValue();
                                } else {
                                    if (iOrdinal != 1) {
                                        fr2.m3615n();
                                        return null;
                                    }
                                    dl8Var = (dl8) kk8.f18225z0.getValue();
                                }
                                String strM2880a3 = ec4.m2880a(dl8Var, new Object[0], k93Var2);
                                long j7 = e77.f7280b;
                                q03 q03VarM1997D2 = cp4.m1997D(k93Var2);
                                long jM8959o3 = qu4.m8959o(14);
                                long jM8959o4 = qu4.m8959o(22);
                                ob5 ob5VarM7533T2 = ni0.m7533T(lb5.f19503i, 0.0f, 12.0f, 0.0f, 0.0f, 13);
                                Object objM6051Q2 = k93Var2.m6051Q();
                                if (objM6051Q2 == c0769up) {
                                    objM6051Q2 = new h67((byte) 5);
                                    k93Var2.m6083l0(objM6051Q2);
                                }
                                pw8.m8565b(strM2880a3, e38.m2744b(ob5VarM7533T2, false, (y73) objM6051Q2), j7, jM8959o3, null, null, q03VarM1997D2, 0L, null, null, jM8959o4, 0, false, 0, 0, null, null, k93Var2, 24960, 48, 259944);
                                return dc9Var2;
                            default:
                                k93 k93Var3 = (k93) obj8;
                                int iIntValue3 = ((Integer) obj9).intValue();
                                ((pg4) obj7).getClass();
                                if (k93Var3.m6053T(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                    if (j77Var2.f15864a == x67.Followers) {
                                        k93Var3.m6065c0(629134576);
                                        strM2880a = ec4.m2880a((dl8) gk8.f11344D0.getValue(), new Object[0], k93Var3);
                                    } else {
                                        k93Var3.m6065c0(629136280);
                                        strM2880a = ec4.m2880a((dl8) kk8.f18180d.getValue(), new Object[0], k93Var3);
                                    }
                                    k93Var3.m6090p(false);
                                    String str8 = strM2880a;
                                    pw8.m8565b(str8, ni0.m7533T(lb5.f19503i, 0.0f, 12.0f, 0.0f, 0.0f, 13), e77.f7280b, qu4.m8959o(14), null, null, cp4.m1997D(k93Var3), 0L, null, null, qu4.m8959o(22), 0, false, 0, 0, null, null, k93Var3, 25008, 48, 259944);
                                } else {
                                    k93Var3.m6056W();
                                }
                                return dc9Var2;
                        }
                    }
                }));
                List list = j77Var.f15865b;
                uk5 uk5Var = j77Var.f15869f;
                if (!list.isEmpty()) {
                    if (uk5Var != null) {
                        mi4Var.m7190R("connections-refresh-error", "status", new bh1(-1529773902, true, new sq4(uk5Var, w73Var3, (byte) 6)));
                    }
                    List list2 = j77Var.f15865b;
                    mi4Var.m7191T(list2.size(), new m67(new h67((byte) 9), list2, (byte) 2), new m67(new h67((byte) 10), list2, (byte) 3), new bh1(802480018, true, new ti3(list2, y73Var, y73Var2, (byte) 2)));
                    if (j77Var.f15867d) {
                        mi4Var.m7190R("connections-loading-more", "loading", new bh1(1924598020, true, new hi3(f98Var, (byte) 5)));
                    }
                    uk5 uk5Var2 = j77Var.f15870g;
                    if (uk5Var2 != null) {
                        mi4Var.m7190R("connections-more-error", "status", new bh1(-730875607, true, new sq4(uk5Var2, w73Var3, (byte) 5)));
                    }
                } else if (j77Var.f15866c) {
                    mi4Var.m7190R("connections-loading", "loading", new bh1(-242936488, true, new hi3(f98Var, (byte) 6)));
                } else if (uk5Var == null) {
                    mi4Var.m7190R("connections-empty", "status", new bh1(-1576997215, true, new n83() { // from class: d77
                        @Override // p000.n83
                        /* JADX INFO: renamed from: g */
                        public final Object mo25g(Object obj7, Object obj8, Object obj9) {
                            dl8 dl8Var;
                            String strM2880a;
                            byte b5 = b2;
                            C0769up c0769up = ti1.f33974a;
                            dc9 dc9Var2 = dc9.f5870a;
                            j77 j77Var2 = j77Var;
                            switch (b5) {
                                case 0:
                                    k93 k93Var = (k93) obj8;
                                    int iIntValue = ((Integer) obj9).intValue();
                                    ((pg4) obj7).getClass();
                                    if (k93Var.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
                                        String strM2880a2 = ec4.m2880a(j77Var2.f15864a.f39834i, new Object[0], k93Var);
                                        long j6 = bc1.f2451e;
                                        q03 q03VarM1997D = cp4.m1997D(k93Var);
                                        long jM8959o = qu4.m8959o(26);
                                        long jM8959o2 = qu4.m8959o(35);
                                        ob5 ob5VarM7533T = ni0.m7533T(lb5.f19503i, 0.0f, 0.0f, 0.0f, 16.0f, 7);
                                        Object objM6051Q = k93Var.m6051Q();
                                        if (objM6051Q == c0769up) {
                                            objM6051Q = new h67((byte) 3);
                                            k93Var.m6083l0(objM6051Q);
                                        }
                                        pw8.m8565b(strM2880a2, e38.m2744b(ob5VarM7533T, false, (y73) objM6051Q), j6, jM8959o, null, null, q03VarM1997D, 0L, null, null, jM8959o2, 0, false, 0, 0, null, null, k93Var, 24960, 48, 259944);
                                    } else {
                                        k93Var.m6056W();
                                    }
                                    return dc9Var2;
                                case 1:
                                    k93 k93Var2 = (k93) obj8;
                                    int iIntValue2 = ((Integer) obj9).intValue();
                                    ((pg4) obj7).getClass();
                                    if (!k93Var2.m6053T(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                        k93Var2.m6056W();
                                        return dc9Var2;
                                    }
                                    int iOrdinal = j77Var2.f15864a.ordinal();
                                    if (iOrdinal == 0) {
                                        dl8Var = (dl8) kk8.f18223y0.getValue();
                                    } else {
                                        if (iOrdinal != 1) {
                                            fr2.m3615n();
                                            return null;
                                        }
                                        dl8Var = (dl8) kk8.f18225z0.getValue();
                                    }
                                    String strM2880a3 = ec4.m2880a(dl8Var, new Object[0], k93Var2);
                                    long j7 = e77.f7280b;
                                    q03 q03VarM1997D2 = cp4.m1997D(k93Var2);
                                    long jM8959o3 = qu4.m8959o(14);
                                    long jM8959o4 = qu4.m8959o(22);
                                    ob5 ob5VarM7533T2 = ni0.m7533T(lb5.f19503i, 0.0f, 12.0f, 0.0f, 0.0f, 13);
                                    Object objM6051Q2 = k93Var2.m6051Q();
                                    if (objM6051Q2 == c0769up) {
                                        objM6051Q2 = new h67((byte) 5);
                                        k93Var2.m6083l0(objM6051Q2);
                                    }
                                    pw8.m8565b(strM2880a3, e38.m2744b(ob5VarM7533T2, false, (y73) objM6051Q2), j7, jM8959o3, null, null, q03VarM1997D2, 0L, null, null, jM8959o4, 0, false, 0, 0, null, null, k93Var2, 24960, 48, 259944);
                                    return dc9Var2;
                                default:
                                    k93 k93Var3 = (k93) obj8;
                                    int iIntValue3 = ((Integer) obj9).intValue();
                                    ((pg4) obj7).getClass();
                                    if (k93Var3.m6053T(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                        if (j77Var2.f15864a == x67.Followers) {
                                            k93Var3.m6065c0(629134576);
                                            strM2880a = ec4.m2880a((dl8) gk8.f11344D0.getValue(), new Object[0], k93Var3);
                                        } else {
                                            k93Var3.m6065c0(629136280);
                                            strM2880a = ec4.m2880a((dl8) kk8.f18180d.getValue(), new Object[0], k93Var3);
                                        }
                                        k93Var3.m6090p(false);
                                        String str8 = strM2880a;
                                        pw8.m8565b(str8, ni0.m7533T(lb5.f19503i, 0.0f, 12.0f, 0.0f, 0.0f, 13), e77.f7280b, qu4.m8959o(14), null, null, cp4.m1997D(k93Var3), 0L, null, null, qu4.m8959o(22), 0, false, 0, 0, null, null, k93Var3, 25008, 48, 259944);
                                    } else {
                                        k93Var3.m6056W();
                                    }
                                    return dc9Var2;
                            }
                        }
                    }));
                } else if (e72.m2824r(uk5Var)) {
                    mi4Var.m7190R("connections-hidden", "status", new bh1(-134110463, true, new n83() { // from class: d77
                        @Override // p000.n83
                        /* JADX INFO: renamed from: g */
                        public final Object mo25g(Object obj7, Object obj8, Object obj9) {
                            dl8 dl8Var;
                            String strM2880a;
                            byte b5 = b3;
                            C0769up c0769up = ti1.f33974a;
                            dc9 dc9Var2 = dc9.f5870a;
                            j77 j77Var2 = j77Var;
                            switch (b5) {
                                case 0:
                                    k93 k93Var = (k93) obj8;
                                    int iIntValue = ((Integer) obj9).intValue();
                                    ((pg4) obj7).getClass();
                                    if (k93Var.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
                                        String strM2880a2 = ec4.m2880a(j77Var2.f15864a.f39834i, new Object[0], k93Var);
                                        long j6 = bc1.f2451e;
                                        q03 q03VarM1997D = cp4.m1997D(k93Var);
                                        long jM8959o = qu4.m8959o(26);
                                        long jM8959o2 = qu4.m8959o(35);
                                        ob5 ob5VarM7533T = ni0.m7533T(lb5.f19503i, 0.0f, 0.0f, 0.0f, 16.0f, 7);
                                        Object objM6051Q = k93Var.m6051Q();
                                        if (objM6051Q == c0769up) {
                                            objM6051Q = new h67((byte) 3);
                                            k93Var.m6083l0(objM6051Q);
                                        }
                                        pw8.m8565b(strM2880a2, e38.m2744b(ob5VarM7533T, false, (y73) objM6051Q), j6, jM8959o, null, null, q03VarM1997D, 0L, null, null, jM8959o2, 0, false, 0, 0, null, null, k93Var, 24960, 48, 259944);
                                    } else {
                                        k93Var.m6056W();
                                    }
                                    return dc9Var2;
                                case 1:
                                    k93 k93Var2 = (k93) obj8;
                                    int iIntValue2 = ((Integer) obj9).intValue();
                                    ((pg4) obj7).getClass();
                                    if (!k93Var2.m6053T(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                        k93Var2.m6056W();
                                        return dc9Var2;
                                    }
                                    int iOrdinal = j77Var2.f15864a.ordinal();
                                    if (iOrdinal == 0) {
                                        dl8Var = (dl8) kk8.f18223y0.getValue();
                                    } else {
                                        if (iOrdinal != 1) {
                                            fr2.m3615n();
                                            return null;
                                        }
                                        dl8Var = (dl8) kk8.f18225z0.getValue();
                                    }
                                    String strM2880a3 = ec4.m2880a(dl8Var, new Object[0], k93Var2);
                                    long j7 = e77.f7280b;
                                    q03 q03VarM1997D2 = cp4.m1997D(k93Var2);
                                    long jM8959o3 = qu4.m8959o(14);
                                    long jM8959o4 = qu4.m8959o(22);
                                    ob5 ob5VarM7533T2 = ni0.m7533T(lb5.f19503i, 0.0f, 12.0f, 0.0f, 0.0f, 13);
                                    Object objM6051Q2 = k93Var2.m6051Q();
                                    if (objM6051Q2 == c0769up) {
                                        objM6051Q2 = new h67((byte) 5);
                                        k93Var2.m6083l0(objM6051Q2);
                                    }
                                    pw8.m8565b(strM2880a3, e38.m2744b(ob5VarM7533T2, false, (y73) objM6051Q2), j7, jM8959o3, null, null, q03VarM1997D2, 0L, null, null, jM8959o4, 0, false, 0, 0, null, null, k93Var2, 24960, 48, 259944);
                                    return dc9Var2;
                                default:
                                    k93 k93Var3 = (k93) obj8;
                                    int iIntValue3 = ((Integer) obj9).intValue();
                                    ((pg4) obj7).getClass();
                                    if (k93Var3.m6053T(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                        if (j77Var2.f15864a == x67.Followers) {
                                            k93Var3.m6065c0(629134576);
                                            strM2880a = ec4.m2880a((dl8) gk8.f11344D0.getValue(), new Object[0], k93Var3);
                                        } else {
                                            k93Var3.m6065c0(629136280);
                                            strM2880a = ec4.m2880a((dl8) kk8.f18180d.getValue(), new Object[0], k93Var3);
                                        }
                                        k93Var3.m6090p(false);
                                        String str8 = strM2880a;
                                        pw8.m8565b(str8, ni0.m7533T(lb5.f19503i, 0.0f, 12.0f, 0.0f, 0.0f, 13), e77.f7280b, qu4.m8959o(14), null, null, cp4.m1997D(k93Var3), 0L, null, null, qu4.m8959o(22), 0, false, 0, 0, null, null, k93Var3, 25008, 48, 259944);
                                    } else {
                                        k93Var3.m6056W();
                                    }
                                    return dc9Var2;
                            }
                        }
                    }));
                } else {
                    mi4Var.m7190R("connections-error", "status", new bh1(598064992, true, new C0821w3(j77Var, w73Var3, (byte) 29)));
                }
                return dc9Var;
            case 17:
                sn4 sn4Var = (sn4) obj;
                sn4Var.getClass();
                return new C0710t3(sn4Var, e65.m2776G((zo1) obj5, null, null, new C0404kv((t07) obj4, (id0) obj6, (ig9) obj3, (ef5) obj2, (nn1) null), 3), (byte) 8);
            case 18:
                wq5 wq5Var = (wq5) obj4;
                bw8 bw8Var = (bw8) obj6;
                sj4 sj4Var = (sj4) obj3;
                te8 te8Var = (te8) obj2;
                ve4 ve4Var2 = (ve4) obj;
                ve4Var2.m11009a();
                float fM4324h = ((hu1) obj5).f13324c.m4324h();
                if (fM4324h != 0.0f) {
                    long j6 = bw8Var.f3362b;
                    int i3 = dx8.f6869c;
                    int iMo10783l = wq5Var.mo10783l((int) (j6 >> 32));
                    tw8 tw8VarM9871d = sj4Var.m9871d();
                    uj7 uj7VarM9950c = tw8VarM9871d != null ? tw8VarM9871d.f34799a.m9950c(iMo10783l) : new uj7(0.0f, 0.0f, 0.0f, 0.0f);
                    float fFloor = (float) Math.floor(ve4Var2.mo859r0(2.0f));
                    float f = fFloor >= 1.0f ? fFloor : 1.0f;
                    float f2 = f / 2.0f;
                    float f3 = uj7VarM9950c.f35799a + f2;
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (ve4Var2.f36969i.mo7155h() >> 32)) - f2;
                    if (f3 > fIntBitsToFloat) {
                        f3 = fIntBitsToFloat;
                    }
                    if (f3 >= f2) {
                        f2 = f3;
                    }
                    float fFloor2 = ((int) f) % 2 == 1 ? ((float) Math.floor(f2)) + 0.5f : (float) Math.rint(f2);
                    md2.m7148a1(ve4Var2, te8Var, (((long) Float.floatToRawIntBits(fFloor2)) << 32) | (((long) Float.floatToRawIntBits(uj7VarM9950c.f35800b)) & 4294967295L), (((long) Float.floatToRawIntBits(fFloor2)) << 32) | (((long) Float.floatToRawIntBits(uj7VarM9950c.f35802d)) & 4294967295L), f, fM4324h, 432);
                }
                return dc9Var;
            case 19:
                String str8 = (String) obj6;
                String str9 = (String) obj5;
                String str10 = (String) obj4;
                String str11 = (String) obj3;
                Boolean bool = (Boolean) obj2;
                ho3 ho3Var = (ho3) obj;
                ho3Var.getClass();
                rn3 rn3Var = rn3.f30808b;
                ho3Var.f13109b = iz1.m5339G("GET");
                db9.m2295b(ho3Var.f13108a, "https://beta.laneapi.com/events");
                if (str8 != null) {
                    k15.m5961r(ho3Var, "sessionId", str8);
                }
                if (str9 != null) {
                    k15.m5961r(ho3Var, "watchLaneIds", str9);
                }
                if (str10 != null) {
                    k15.m5961r(ho3Var, "friendLaneIds", str10);
                }
                cf3 cf3Var = ho3Var.f13110c;
                if (str11 != null) {
                    cf3Var.m5282S0("X-Connection-Quality", str11);
                }
                if (bool != null) {
                    cf3Var.m5282S0("X-Is-Vpn", String.valueOf(bool.booleanValue()));
                }
                return dc9Var;
            default:
                String str12 = (String) obj5;
                String str13 = (String) obj4;
                String str14 = (String) obj3;
                String str15 = (String) obj2;
                ho3 ho3Var2 = (ho3) obj;
                ho3Var2.getClass();
                rn3 rn3Var2 = rn3.f30808b;
                ho3Var2.f13109b = iz1.m5339G("POST");
                wv8.m11692k("https://beta.laneapi.com/tracks/", kb1.m6164f(3, String.valueOf((String) obj6)), "/streams", ho3Var2.f13108a);
                if (str12 != null) {
                    k15.m5961r(ho3Var2, "refId", str12);
                }
                if (str13 != null) {
                    k15.m5961r(ho3Var2, "quality", str13);
                }
                cf3 cf3Var2 = ho3Var2.f13110c;
                if (str14 != null) {
                    cf3Var2.m5282S0("Authorization", str14);
                }
                if (str15 != null) {
                    cf3Var2.m5282S0("X-Playback-Checkpoints", str15);
                }
                return dc9Var;
        }
    }

    public /* synthetic */ C0125d9(id4 id4Var, String str, String str2, String str3, ef5 ef5Var) {
        this.f5681i = (byte) 7;
        this.f5682j = id4Var;
        this.f5684l = str;
        this.f5683k = str2;
        this.f5685m = str3;
        this.f5686n = ef5Var;
    }

    public /* synthetic */ C0125d9(xi5 xi5Var, ef5 ef5Var, ef5 ef5Var2, C0715t8 c0715t8, ef5 ef5Var3) {
        this.f5681i = (byte) 6;
        this.f5682j = xi5Var;
        this.f5686n = ef5Var;
        this.f5683k = ef5Var2;
        this.f5684l = c0715t8;
        this.f5685m = ef5Var3;
    }

    public /* synthetic */ C0125d9(nu6 nu6Var, w73 w73Var, ru6 ru6Var, String str, ce4 ce4Var) {
        this.f5681i = (byte) 2;
        this.f5682j = nu6Var;
        this.f5683k = w73Var;
        this.f5685m = ru6Var;
        this.f5684l = str;
        this.f5686n = ce4Var;
    }

    public /* synthetic */ C0125d9(tx9 tx9Var, String str, String str2, String str3, String str4, Object obj, byte b) {
        this.f5681i = b;
        this.f5684l = str;
        this.f5682j = str2;
        this.f5683k = str3;
        this.f5685m = str4;
        this.f5686n = obj;
    }

    public /* synthetic */ C0125d9(Object obj, Object obj2, ef5 ef5Var, ef5 ef5Var2, ef5 ef5Var3, byte b) {
        this.f5681i = b;
        this.f5682j = obj;
        this.f5683k = obj2;
        this.f5686n = ef5Var;
        this.f5684l = ef5Var2;
        this.f5685m = ef5Var3;
    }

    public /* synthetic */ C0125d9(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.f5681i = b;
        this.f5682j = obj;
        this.f5683k = obj2;
        this.f5684l = obj3;
        this.f5685m = obj4;
        this.f5686n = obj5;
    }

    public /* synthetic */ C0125d9(String str, ef5 ef5Var, ef5 ef5Var2, m83 m83Var, m83 m83Var2) {
        this.f5681i = (byte) 9;
        this.f5684l = str;
        this.f5686n = ef5Var;
        this.f5682j = ef5Var2;
        this.f5683k = m83Var;
        this.f5685m = m83Var2;
    }
}

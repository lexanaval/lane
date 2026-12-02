package p000;

import com.skiy.lane.internal.C0103N;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: renamed from: kg */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0389kg extends zo8 implements n83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f17794m;

    /* JADX INFO: renamed from: n */
    public boolean f17795n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f17796o;

    /* JADX INFO: renamed from: p */
    public /* synthetic */ Object f17797p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Object f17798q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0389kg(Object obj, Object obj2, nn1 nn1Var, byte b) {
        super(3, nn1Var);
        this.f17794m = b;
        this.f17797p = obj;
        this.f17798q = obj2;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        byte b = this.f17794m;
        dc9 dc9Var = dc9.f5870a;
        Object obj4 = this.f17798q;
        switch (b) {
            case 0:
                C0389kg c0389kg = new C0389kg((C0314ie) this.f17797p, (C0537og) obj4, (nn1) obj3, (byte) 0);
                c0389kg.f17796o = (C0686sg) obj;
                return c0389kg.mo7w(dc9Var);
            case 1:
                C0389kg c0389kg2 = new C0389kg((C0185ex) obj4, (nn1) obj3, (byte) 1);
                c0389kg2.f17796o = (String) obj;
                c0389kg2.f17797p = (String) obj2;
                return c0389kg2.mo7w(dc9Var);
            case 2:
                C0389kg c0389kg3 = new C0389kg((sh0) obj4, (nn1) obj3, (byte) 2);
                c0389kg3.f17796o = (b36) obj;
                c0389kg3.f17797p = obj2;
                return c0389kg3.mo7w(dc9Var);
            case 3:
                C0389kg c0389kg4 = new C0389kg((qx7) obj4, (nn1) obj3, (byte) 3);
                c0389kg4.f17796o = (String) obj;
                c0389kg4.f17797p = (String) obj2;
                return c0389kg4.mo7w(dc9Var);
            case 4:
                C0389kg c0389kg5 = new C0389kg((l58) obj4, (nn1) obj3, (byte) 4);
                c0389kg5.f17796o = (kb6) obj;
                c0389kg5.f17797p = (n83) obj2;
                return c0389kg5.mo7w(dc9Var);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                C0389kg c0389kg6 = new C0389kg((b46) this.f17797p, (qp1) obj4, (nn1) obj3, (byte) 5);
                c0389kg6.f17796o = (String) obj2;
                return c0389kg6.mo7w(dc9Var);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                C0389kg c0389kg7 = new C0389kg((b46) this.f17797p, (String) obj4, (nn1) obj3, (byte) 6);
                c0389kg7.f17796o = (String) obj2;
                return c0389kg7.mo7w(dc9Var);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                C0389kg c0389kg8 = new C0389kg((wo6) obj4, (nn1) obj3, (byte) 7);
                c0389kg8.f17796o = (String) obj;
                c0389kg8.f17797p = (String) obj2;
                return c0389kg8.mo7w(dc9Var);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                C0389kg c0389kg9 = new C0389kg((id7) obj4, (nn1) obj3, (byte) 8);
                c0389kg9.f17796o = (String) obj;
                c0389kg9.f17797p = (String) obj2;
                return c0389kg9.mo7w(dc9Var);
            default:
                C0389kg c0389kg10 = new C0389kg((it7) obj4, (nn1) obj3, (byte) 9);
                c0389kg10.f17796o = (b17) obj;
                c0389kg10.f17797p = (h17) obj2;
                return c0389kg10.mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Exception {
        Object obj2;
        Object objM3201a;
        String strM10751O;
        int iM7652n0;
        byte b = this.f17794m;
        dc9 dc9Var = dc9.f5870a;
        Object obj3 = this.f17798q;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f17795n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                C0686sg c0686sg = (C0686sg) this.f17796o;
                C0314ie c0314ie = (C0314ie) this.f17797p;
                C0483n c0483n = new C0483n((C0537og) obj3, c0686sg, (byte) 3);
                this.f17795n = true;
                return c0314ie.mo5o(c0483n, this) == ap1Var ? ap1Var : dc9Var;
            case 1:
                C0185ex c0185ex = (C0185ex) obj3;
                String str = (String) this.f17796o;
                String str2 = (String) this.f17797p;
                boolean z2 = this.f17795n;
                if (!z2) {
                    yy4.m12769w(obj);
                    obj2 = null;
                    C0007a6 c0007a6 = new C0007a6(c0185ex, str2, null, (byte) 3);
                    C0768uo c0768uo = new C0768uo(2, (nn1) null, (byte) 3);
                    C0712t5 c0712t5 = new C0712t5(c0185ex, str, (byte) 6);
                    this.f17796o = null;
                    this.f17797p = null;
                    this.f17795n = true;
                    Set set = C0185ex.f8511g;
                    objM3201a = c0185ex.m3201a(c0007a6, fp3.f9749k, c0768uo, c0712t5, this);
                    if (objM3201a == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z2) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                    objM3201a = obj;
                    obj2 = null;
                }
                qq7 qq7Var = (qq7) objM3201a;
                if (qq7Var instanceof nq7) {
                    return qq7Var;
                }
                if (qq7Var instanceof pq7) {
                    return new pq7(((qy6) ((pq7) qq7Var).f27693a).f29574a);
                }
                fr2.m3615n();
                return obj2;
            case 2:
                sh0 sh0Var = (sh0) obj3;
                b36 b36Var = (b36) this.f17796o;
                Object obj4 = this.f17797p;
                boolean z3 = this.f17795n;
                if (z3) {
                    if (z3) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                ho3 ho3Var = (ho3) b36Var.f2007i;
                C0813vw c0813vw = sh0Var.f32268c;
                ab9 ab9Var = ho3Var.f13108a;
                cf3 cf3Var = ho3Var.f13110c;
                if (!c0813vw.m11147a(ab9Var.m219b())) {
                    return dc9Var;
                }
                String lowerCase = ab9Var.f475a.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                cf3Var.m5313y1("X-Lane-Api-Host", lowerCase);
                String str3 = ho3Var.f13109b.f30818a;
                String strM4245n = gp4.m4245n(ab9Var);
                String strM12066q0 = xb1.m12066q0(xb1.m12032L0(ab9Var.f484j.mo5288a(), new c03((byte) 13)), "&", null, null, new x50((byte) 9), 30);
                byte[] bArrMo2578d = obj4 instanceof dv5 ? ((dv5) obj4).mo2578d() : new byte[0];
                if (sh0Var.f32266a != null) {
                    long j = c04.f3512a.mo6876m().f13i;
                }
                sh0Var.f32267b.getClass();
                str3.getClass();
                strM4245n.getClass();
                bArrMo2578d.getClass();
                List listM9104o0 = r00.m9104o0(C0103N.f4874a.b26(str3, strM4245n, strM12066q0, bArrMo2578d, 0L));
                if (listM9104o0.isEmpty()) {
                    throw new Exception("SCF Error: Security data is empty");
                }
                cf3Var.m5313y1("X-Accept-Red", "1");
                for (int i = 0; i < 3; i++) {
                    if (i < listM9104o0.size() && (iM7652n0 = nl8.m7652n0((strM10751O = ul8.m10751O((byte[]) listM9104o0.get(i))), ":", 0, false, 6)) > 0) {
                        cf3Var.m5313y1(nl8.m7639L0(strM10751O.substring(0, iM7652n0)).toString(), nl8.m7639L0(strM10751O.substring(iM7652n0 + 1)).toString());
                    }
                }
                if (listM9104o0.size() <= 3) {
                    return dc9Var;
                }
                byte[] bArr = (byte[]) listM9104o0.get(3);
                if (bArr.length == 0) {
                    return dc9Var;
                }
                Object obj5 = ho3Var.f13111d;
                c49 c49Var = obj5 instanceof c49 ? (c49) obj5 : null;
                Object qh0Var = (z14.m12812k(ho3Var.f13109b, rn3.f30809c) && ((c49Var != null ? c49Var.f3706b : null) != null || (obj5 instanceof q66) || v58.m10958b(strM4245n))) ? new qh0(bArr) : new p21(bArr, wm1.f38959a);
                this.f17796o = null;
                this.f17797p = null;
                this.f17795n = true;
                return b36Var.mo847d(this, qh0Var) == ap1Var ? ap1Var : dc9Var;
            case 3:
                String str4 = (String) this.f17796o;
                String str5 = (String) this.f17797p;
                boolean z4 = this.f17795n;
                if (z4) {
                    if (z4) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                bj6 bj6Var = (bj6) ((qx7) obj3).m9028e(fk7.m3566a(bj6.class), null, null);
                this.f17796o = null;
                this.f17797p = null;
                this.f17795n = true;
                Object objM2782O = e65.m2782O(bj6Var.f2749m, new x42(bj6Var, str4, str5, (nn1) null, (byte) 28), this);
                return objM2782O == ap1Var ? ap1Var : objM2782O;
            case 4:
                kb6 kb6Var = (kb6) this.f17796o;
                n83 n83Var = (n83) this.f17797p;
                boolean z5 = this.f17795n;
                if (z5) {
                    if (z5) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                this.f17796o = null;
                this.f17797p = null;
                this.f17795n = true;
                Object objM6560g = ((l58) obj3).m6560g(kb6Var, n83Var, this);
                return objM6560g == ap1Var ? ap1Var : objM6560g;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                String str6 = (String) this.f17796o;
                boolean z6 = this.f17795n;
                if (z6) {
                    if (z6) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                cc4 cc4Var = ((b46) this.f17797p).f2062a;
                qp1 qp1Var = (qp1) obj3;
                this.f17796o = null;
                this.f17795n = true;
                Object objM1667a = cc4Var.m1667a(new C0649rg(cc4Var, qp1Var, str6, null, (byte) 7), new sa3(cc4Var, qp1Var, (byte) 17), this);
                return objM1667a == ap1Var ? ap1Var : objM1667a;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                String str7 = (String) this.f17796o;
                boolean z7 = this.f17795n;
                if (z7) {
                    if (z7) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                cc4 cc4Var2 = ((b46) this.f17797p).f2062a;
                String str8 = (String) obj3;
                this.f17796o = null;
                this.f17795n = true;
                Object objM1667a2 = cc4Var2.m1667a(new C0649rg(cc4Var2, str8, str7, null, (byte) 8), new sa3(cc4Var2, str8, (byte) 18), this);
                return objM1667a2 == ap1Var ? ap1Var : objM1667a2;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                String str9 = (String) this.f17796o;
                String str10 = (String) this.f17797p;
                boolean z8 = this.f17795n;
                if (z8) {
                    if (z8) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                List listM13004D = zl5.m13004D(str10);
                this.f17796o = null;
                this.f17797p = null;
                this.f17795n = true;
                Object objM11645a = ((wo6) obj3).m11645a(str9, listM13004D, this);
                return objM11645a == ap1Var ? ap1Var : objM11645a;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                String str11 = (String) this.f17796o;
                String str12 = (String) this.f17797p;
                boolean z9 = this.f17795n;
                if (z9) {
                    if (z9) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                tx9 tx9Var = ((id7) obj3).f14398a;
                this.f17796o = null;
                this.f17797p = null;
                this.f17795n = true;
                Object objM10445E0 = tx9Var.m10445E0(str11, str12, this);
                return objM10445E0 == ap1Var ? ap1Var : objM10445E0;
            default:
                b17 b17Var = (b17) this.f17796o;
                h17 h17Var = (h17) this.f17797p;
                boolean z10 = this.f17795n;
                if (z10) {
                    if (z10) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                if (!(b17Var instanceof x07) || !z14.m12812k(((x07) b17Var).f39517j, "INVALID_PRESENCE_FRIEND_WATCH") || h17Var.f12051b.isEmpty()) {
                    return dc9Var;
                }
                t17 t17Var = ((it7) obj3).f15193d;
                this.f17796o = null;
                this.f17797p = null;
                this.f17795n = true;
                return t17Var.m10003b(null, false, this) == ap1Var ? ap1Var : dc9Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0389kg(Object obj, nn1 nn1Var, byte b) {
        super(3, nn1Var);
        this.f17794m = b;
        this.f17798q = obj;
    }
}

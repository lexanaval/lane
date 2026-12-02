package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: xw */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0887xw extends zo8 implements y73 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f40971m;

    /* JADX INFO: renamed from: n */
    public boolean f40972n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ ig9 f40973o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0887xw(ig9 ig9Var, nn1 nn1Var, byte b) {
        super(1, nn1Var);
        this.f40971m = b;
        this.f40973o = ig9Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f40971m;
        dc9 dc9Var = dc9.f5870a;
        nn1 nn1Var = (nn1) obj;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                break;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                break;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                break;
            case 9:
                break;
            case 10:
                break;
            case 11:
                break;
        }
        return ((C0887xw) mo38t(nn1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: t */
    public final nn1 mo38t(nn1 nn1Var) {
        byte b = this.f40971m;
        ig9 ig9Var = this.f40973o;
        switch (b) {
            case 0:
                return new C0887xw(ig9Var, nn1Var, (byte) 0);
            case 1:
                return new C0887xw(ig9Var, nn1Var, (byte) 1);
            case 2:
                return new C0887xw(ig9Var, nn1Var, (byte) 2);
            case 3:
                return new C0887xw(ig9Var, nn1Var, (byte) 3);
            case 4:
                return new C0887xw(ig9Var, nn1Var, (byte) 4);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return new C0887xw(ig9Var, nn1Var, (byte) 5);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return new C0887xw(ig9Var, nn1Var, (byte) 6);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return new C0887xw(ig9Var, nn1Var, (byte) 7);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return new C0887xw(ig9Var, nn1Var, (byte) 8);
            case 9:
                return new C0887xw(ig9Var, nn1Var, (byte) 9);
            case 10:
                return new C0887xw(ig9Var, nn1Var, (byte) 10);
            case 11:
                return new C0887xw(ig9Var, nn1Var, (byte) 11);
            default:
                return new C0887xw(ig9Var, nn1Var, (byte) 12);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f40971m;
        ig9 ig9Var = this.f40973o;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f40972n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                this.f40972n = true;
                obj = ig9Var.f14558h.m2967e(false, this);
                if (obj == ap1Var) {
                    return ap1Var;
                }
                qq7 qq7Var = (qq7) obj;
                if (qq7Var instanceof nq7) {
                    return qq7Var;
                }
                if (qq7Var instanceof pq7) {
                    return new pq7(((C0561p3) ((pq7) qq7Var).f27693a).f26708c);
                }
                fr2.m3615n();
                return null;
            case 1:
                boolean z2 = this.f40972n;
                if (!z2) {
                    yy4.m12769w(obj);
                    this.f40972n = true;
                    Object objM2967e = ig9Var.f14558h.m2967e(true, this);
                    return objM2967e == ap1Var ? ap1Var : objM2967e;
                }
                if (z2) {
                    yy4.m12769w(obj);
                    return obj;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                boolean z3 = this.f40972n;
                if (!z3) {
                    yy4.m12769w(obj);
                    this.f40972n = true;
                    Object objM2967e2 = ig9Var.f14558h.m2967e(true, this);
                    return objM2967e2 == ap1Var ? ap1Var : objM2967e2;
                }
                if (z3) {
                    yy4.m12769w(obj);
                    return obj;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                boolean z4 = this.f40972n;
                if (!z4) {
                    yy4.m12769w(obj);
                    this.f40972n = true;
                    Object objM5070h = ig9.m5070h(ig9Var, this);
                    return objM5070h == ap1Var ? ap1Var : objM5070h;
                }
                if (z4) {
                    yy4.m12769w(obj);
                    return obj;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                boolean z5 = this.f40972n;
                if (z5) {
                    if (z5) {
                        yy4.m12769w(obj);
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                this.f40972n = true;
                obj = ig9Var.f14558h.m2967e(true, this);
                if (obj == ap1Var) {
                    return ap1Var;
                }
                qq7 qq7Var2 = (qq7) obj;
                if (qq7Var2 instanceof pq7) {
                    return new pq7(Boolean.valueOf(((C0561p3) ((pq7) qq7Var2).f27693a).f26715j > c04.f3512a.mo6876m().m12c()));
                }
                if (qq7Var2 instanceof nq7) {
                    return qq7Var2;
                }
                fr2.m3615n();
                return null;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                boolean z6 = this.f40972n;
                if (z6) {
                    if (z6) {
                        yy4.m12769w(obj);
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                this.f40972n = true;
                obj = ig9Var.f14558h.m2967e(true, this);
                if (obj == ap1Var) {
                    return ap1Var;
                }
                qq7 qq7Var3 = (qq7) obj;
                if (qq7Var3 instanceof pq7) {
                    return new pq7(Boolean.valueOf(((C0561p3) ((pq7) qq7Var3).f27693a).f26715j > c04.f3512a.mo6876m().m12c()));
                }
                if (qq7Var3 instanceof nq7) {
                    return qq7Var3;
                }
                fr2.m3615n();
                return null;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                boolean z7 = this.f40972n;
                if (z7) {
                    if (z7) {
                        yy4.m12769w(obj);
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                this.f40972n = true;
                obj = ig9Var.f14558h.m2967e(false, this);
                if (obj == ap1Var) {
                    return ap1Var;
                }
                qq7 qq7Var4 = (qq7) obj;
                if (qq7Var4 instanceof pq7) {
                    return new pq7(((C0561p3) ((pq7) qq7Var4).f27693a).f26708c);
                }
                if (qq7Var4 instanceof nq7) {
                    return qq7Var4;
                }
                fr2.m3615n();
                return null;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                boolean z8 = this.f40972n;
                if (z8) {
                    if (z8) {
                        yy4.m12769w(obj);
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                this.f40972n = true;
                obj = ig9Var.f14558h.m2967e(false, this);
                if (obj == ap1Var) {
                    return ap1Var;
                }
                qq7 qq7Var5 = (qq7) obj;
                if (qq7Var5 instanceof pq7) {
                    return new pq7(((C0561p3) ((pq7) qq7Var5).f27693a).f26708c);
                }
                if (qq7Var5 instanceof nq7) {
                    return qq7Var5;
                }
                fr2.m3615n();
                return null;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                boolean z9 = this.f40972n;
                if (!z9) {
                    yy4.m12769w(obj);
                    this.f40972n = true;
                    Object objM2967e3 = ig9Var.f14558h.m2967e(true, this);
                    return objM2967e3 == ap1Var ? ap1Var : objM2967e3;
                }
                if (z9) {
                    yy4.m12769w(obj);
                    return obj;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 9:
                boolean z10 = this.f40972n;
                if (!z10) {
                    yy4.m12769w(obj);
                    this.f40972n = true;
                    Object objM2967e4 = ig9Var.f14558h.m2967e(false, this);
                    return objM2967e4 == ap1Var ? ap1Var : objM2967e4;
                }
                if (z10) {
                    yy4.m12769w(obj);
                    return obj;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 10:
                boolean z11 = this.f40972n;
                if (z11) {
                    if (z11) {
                        yy4.m12769w(obj);
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                this.f40972n = true;
                obj = ig9Var.f14560j.m7612c(true, this);
                if (obj == ap1Var) {
                    return ap1Var;
                }
                qq7 qq7Var6 = (qq7) obj;
                if (qq7Var6 instanceof nq7) {
                    return qq7Var6;
                }
                if (!(qq7Var6 instanceof pq7)) {
                    fr2.m3615n();
                    return null;
                }
                List list = ((zl4) ((pq7) qq7Var6).f27693a).f43537a;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    ul4 ul4Var = (ul4) obj2;
                    if (ul4Var.f35841a == fm4.f9596l && !z14.m12812k(ul4Var.f35842b, "lane_likes")) {
                        arrayList.add(obj2);
                    }
                }
                ArrayList arrayList2 = new ArrayList(yb1.m12566V(arrayList, 10));
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    ul4 ul4Var2 = (ul4) obj3;
                    String str = ul4Var2.f35842b;
                    String strM5641b = ul4Var2.f35843c;
                    if (nl8.m7654p0(strM5641b)) {
                        strM5641b = jd4.m5641b(mc4.f21916ud, new Object[0]);
                    }
                    arrayList2.add(new ei7(str, strM5641b));
                }
                return new pq7(arrayList2);
            case 11:
                boolean z12 = this.f40972n;
                if (!z12) {
                    yy4.m12769w(obj);
                    this.f40972n = true;
                    Object objM2967e5 = ig9Var.f14558h.m2967e(false, this);
                    return objM2967e5 == ap1Var ? ap1Var : objM2967e5;
                }
                if (z12) {
                    yy4.m12769w(obj);
                    return obj;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z13 = this.f40972n;
                if (!z13) {
                    yy4.m12769w(obj);
                    this.f40972n = true;
                    Object objM5086k = ig9Var.m5086k(true, this);
                    return objM5086k == ap1Var ? ap1Var : objM5086k;
                }
                if (z13) {
                    yy4.m12769w(obj);
                    return obj;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}

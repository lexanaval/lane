package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: y5 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0897y5 extends zo8 implements y73 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f41320m;

    /* JADX INFO: renamed from: n */
    public boolean f41321n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f41322o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f41323p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Object f41324q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ Object f41325r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Object f41326s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0897y5(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, nn1 nn1Var, byte b) {
        super(1, nn1Var);
        this.f41320m = b;
        this.f41324q = obj;
        this.f41322o = obj2;
        this.f41323p = obj3;
        this.f41325r = obj4;
        this.f41326s = obj5;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f41320m;
        dc9 dc9Var = dc9.f5870a;
        nn1 nn1Var = (nn1) obj;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return ((C0897y5) mo38t(nn1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: t */
    public final nn1 mo38t(nn1 nn1Var) {
        byte b = this.f41320m;
        Object obj = this.f41326s;
        Object obj2 = this.f41325r;
        Object obj3 = this.f41323p;
        Object obj4 = this.f41322o;
        Object obj5 = this.f41324q;
        switch (b) {
            case 0:
                return new C0897y5(obj5, (String) obj4, obj2, (String) obj3, obj, nn1Var, (byte) 0);
            case 1:
                return new C0897y5(obj5, obj4, obj3, obj2, obj, nn1Var, (byte) 1);
            case 2:
                return new C0897y5(obj5, (String) obj4, obj2, (String) obj3, obj, nn1Var, (byte) 2);
            default:
                return new C0897y5((ig9) obj5, (bg7) obj4, (id4) obj3, (t07) obj2, (ef5) obj, nn1Var, (byte) 3);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        Object objM11664v;
        Object objM5097v;
        byte b = this.f41320m;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f41326s;
        Object obj3 = this.f41325r;
        Object obj4 = this.f41323p;
        Object obj5 = this.f41322o;
        Object obj6 = this.f41324q;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f41321n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                C0047b6 c0047b6 = (C0047b6) obj6;
                this.f41321n = true;
                c0047b6.getClass();
                return C0047b6.m918a(c0047b6, (String) obj5, (List) obj3, (String) obj4, (ArrayList) obj2, this) == ap1Var ? ap1Var : dc9Var;
            case 1:
                boolean z2 = this.f41321n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                v07 v07Var = (v07) obj2;
                String str = v07Var.f36368a;
                Boolean bool = v07Var.f36369b;
                this.f41321n = true;
                Object objM10516e0 = ((ad4) obj6).f564a.m10516e0((String) obj5, (String) obj4, (String) obj3, str, bool, this);
                return objM10516e0 == ap1Var ? ap1Var : objM10516e0;
            case 2:
                boolean z3 = this.f41321n;
                if (!z3) {
                    yy4.m12769w(obj);
                    wo6 wo6Var = (wo6) obj6;
                    String str2 = (String) obj5;
                    String str3 = ((jk4) obj3).f16358h;
                    String str4 = (String) obj4;
                    if (nl8.m7654p0(str3)) {
                        str3 = str4 == null ? "" : str4;
                    }
                    this.f41321n = true;
                    objM11664v = wo6Var.m11664v(str2, str3, this);
                    if (objM11664v == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z3) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                    objM11664v = obj;
                }
                ms6 ms6Var = (ms6) obj2;
                if (((qq7) objM11664v) instanceof pq7) {
                    ms6Var.m7327v();
                }
                return objM11664v;
            default:
                boolean z4 = this.f41321n;
                if (!z4) {
                    yy4.m12769w(obj);
                    ig9 ig9Var = (ig9) obj6;
                    bg7 bg7Var = (bg7) obj5;
                    this.f41321n = true;
                    ig9Var.getClass();
                    objM5097v = ig9Var.m5097v(bg7Var.f2619a, bg7Var.f2620b, false, bg7Var.f2622d, this);
                    if (objM5097v == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z4) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                    objM5097v = obj;
                }
                qq7 qq7Var = (qq7) objM5097v;
                if (!(qq7Var instanceof nq7) || z14.m12812k(((nq7) qq7Var).f24238a, sk5.f32500i)) {
                    return dc9Var;
                }
                ((id4) obj4).m5024a(new hd4((t07) obj3, (String) ((ef5) obj2).getValue(), (String) null, (d65) null, 28));
                return dc9Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0897y5(Object obj, String str, Object obj2, String str2, Object obj3, nn1 nn1Var, byte b) {
        super(1, nn1Var);
        this.f41320m = b;
        this.f41324q = obj;
        this.f41322o = str;
        this.f41325r = obj2;
        this.f41323p = str2;
        this.f41326s = obj3;
    }
}

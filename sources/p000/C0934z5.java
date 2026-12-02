package p000;

import android.content.SharedPreferences;
import java.io.IOException;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: z5 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0934z5 extends zo8 implements y73 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f42905m;

    /* JADX INFO: renamed from: n */
    public boolean f42906n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f42907o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0934z5(Object obj, nn1 nn1Var, byte b) {
        super(1, nn1Var);
        this.f42905m = b;
        this.f42907o = obj;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f42905m;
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
            case 12:
                break;
            case 13:
                break;
            case 14:
                break;
        }
        return ((C0934z5) mo38t(nn1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: t */
    public final nn1 mo38t(nn1 nn1Var) {
        byte b = this.f42905m;
        Object obj = this.f42907o;
        switch (b) {
            case 0:
                return new C0934z5((C0047b6) obj, nn1Var, (byte) 0);
            case 1:
                return new C0934z5((C0066bp) obj, nn1Var, (byte) 1);
            case 2:
                return new C0934z5((i88) obj, nn1Var, (byte) 2);
            case 3:
                return new C0934z5((C0724th) obj, nn1Var, (byte) 3);
            case 4:
                return new C0934z5((nj3) obj, nn1Var, (byte) 4);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return new C0934z5((fh3) obj, nn1Var, (byte) 5);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return new C0934z5((ae6) obj, nn1Var, (byte) 6);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return new C0934z5((bj6) obj, nn1Var, (byte) 7);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return new C0934z5((ly6) obj, nn1Var, (byte) 8);
            case 9:
                return new C0934z5((ef5) obj, nn1Var, (byte) 9);
            case 10:
                return new C0934z5((if7) obj, nn1Var, (byte) 10);
            case 11:
                return new C0934z5((vr7) obj, nn1Var, (byte) 11);
            case 12:
                return new C0934z5((xh8) obj, nn1Var, (byte) 12);
            case 13:
                return new C0934z5((ai8) obj, nn1Var, (byte) 13);
            case 14:
                return new C0934z5((o09) obj, nn1Var, (byte) 14);
            default:
                return new C0934z5((r39) obj, nn1Var, (byte) 15);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws IOException {
        byte b = this.f42905m;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f42907o;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f42906n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                C0047b6 c0047b6 = (C0047b6) obj2;
                this.f42906n = true;
                c0047b6.getClass();
                return C0047b6.m919b(c0047b6, this) == ap1Var ? ap1Var : dc9Var;
            case 1:
                boolean z2 = this.f42906n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                f22 f22Var = p92.f26968a;
                b12 b12Var = b12.f1947k;
                C0935z6 c0935z6 = new C0935z6((C0066bp) obj2, null, (byte) 2);
                this.f42906n = true;
                Object objM2782O = e65.m2782O(b12Var, c0935z6, this);
                return objM2782O == ap1Var ? ap1Var : objM2782O;
            case 2:
                boolean z3 = this.f42906n;
                if (!z3) {
                    yy4.m12769w(obj);
                    i88 i88Var = (i88) obj2;
                    this.f42906n = true;
                    SharedPreferences.Editor editorEdit = ((SharedPreferences) i88Var.f14075e.getValue()).edit();
                    Set set = i88Var.f14076f;
                    if (set == null) {
                        editorEdit.clear();
                    } else {
                        Iterator it = set.iterator();
                        while (it.hasNext()) {
                            editorEdit.remove((String) it.next());
                        }
                    }
                    if (editorEdit.commit()) {
                        if (((SharedPreferences) i88Var.f14075e.getValue()).getAll().isEmpty()) {
                            i88Var.f14073c.deleteSharedPreferences(i88Var.f14074d);
                        }
                        if (set != null) {
                            set.clear();
                        }
                        return dc9Var == ap1Var ? ap1Var : dc9Var;
                    }
                    bf2.m1141l("Unable to delete migrated keys from SharedPreferences.");
                } else {
                    if (z3) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
            case 3:
                boolean z4 = this.f42906n;
                if (!z4) {
                    yy4.m12769w(obj);
                    this.f42906n = true;
                    Object objMo37c = ((C0724th) obj2).mo37c(this);
                    return objMo37c == ap1Var ? ap1Var : objMo37c;
                }
                if (z4) {
                    yy4.m12769w(obj);
                    return obj;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                boolean z5 = this.f42906n;
                if (z5) {
                    if (z5) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                fh3 fh3Var = ((nj3) obj2).f23902b;
                this.f42906n = true;
                Object objM3514i = fh3Var.m3514i(this);
                return objM3514i == ap1Var ? ap1Var : objM3514i;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                boolean z6 = this.f42906n;
                if (z6) {
                    if (z6) {
                        yy4.m12769w(obj);
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                this.f42906n = true;
                obj = ((fh3) obj2).m3511f(this);
                if (obj == ap1Var) {
                    return ap1Var;
                }
                qq7 qq7Var = (qq7) obj;
                if (qq7Var instanceof pq7) {
                    qh3 qh3Var = (qh3) ((pq7) qq7Var).f27693a;
                    return new pq7(new ob6(qh3Var.f28814g.f43446b, qh3Var.f28810c));
                }
                if (qq7Var instanceof nq7) {
                    return qq7Var;
                }
                fr2.m3615n();
                return null;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ae6 ae6Var = (ae6) obj2;
                boolean z7 = this.f42906n;
                if (z7) {
                    if (z7) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                ae6Var.m265a();
                iw1 iw1VarM9492G = s05.m9492G(new ux4(ae6Var, (byte) 2));
                C0566p8 c0566p8 = new C0566p8(2, null, (byte) 5);
                this.f42906n = true;
                return ld0.m6768u(iw1VarM9492G, c0566p8, this) == ap1Var ? ap1Var : dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                boolean z8 = this.f42906n;
                if (z8) {
                    if (z8) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                y73 y73Var = ((bj6) obj2).f2745i;
                this.f42906n = true;
                Object objMo37c2 = y73Var.mo37c(this);
                return objMo37c2 == ap1Var ? ap1Var : objMo37c2;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                boolean z9 = this.f42906n;
                if (z9) {
                    if (z9) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                kz6 kz6Var = ((ly6) obj2).f20559c;
                this.f42906n = true;
                C0185ex c0185ex = (C0185ex) kz6Var;
                Object objM3203e = c0185ex.m3203e(new C0389kg(c0185ex, null, (byte) 1), this);
                return objM3203e == ap1Var ? ap1Var : objM3203e;
            case 9:
                boolean z10 = this.f42906n;
                if (z10) {
                    if (z10) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                y73 y73Var2 = (y73) ((ef5) obj2).getValue();
                this.f42906n = true;
                Object objMo37c3 = y73Var2.mo37c(this);
                return objMo37c3 == ap1Var ? ap1Var : objMo37c3;
            case 10:
                boolean z11 = this.f42906n;
                if (!z11) {
                    yy4.m12769w(obj);
                    this.f42906n = true;
                    Object objM5050b = ((if7) obj2).m5050b(this);
                    return objM5050b == ap1Var ? ap1Var : objM5050b;
                }
                if (z11) {
                    yy4.m12769w(obj);
                    return obj;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 11:
                vr7 vr7Var = (vr7) obj2;
                boolean z12 = this.f42906n;
                if (!z12) {
                    yy4.m12769w(obj);
                    C0047b6 c0047b7 = vr7Var.f37487b;
                    this.f42906n = true;
                    Object objM2474P = ds7.m2474P(this, new C0934z5(c0047b7, null, (byte) 0), c0047b7.f2159a);
                    if (objM2474P != ap1Var) {
                        objM2474P = dc9Var;
                    }
                    if (objM2474P == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z12) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                vr7Var.f37489d = null;
                vr7Var.f37490e = null;
                return dc9Var;
            case 12:
                boolean z13 = this.f42906n;
                if (z13) {
                    if (z13) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                tz6 tz6Var = ((xh8) obj2).f40320c;
                this.f42906n = true;
                Object objMo37c4 = tz6Var.mo37c(this);
                return objMo37c4 == ap1Var ? ap1Var : objMo37c4;
            case 13:
                boolean z14 = this.f42906n;
                if (!z14) {
                    yy4.m12769w(obj);
                    ig9 ig9Var = ((ai8) obj2).f871b;
                    this.f42906n = true;
                    obj = ig9Var.m5082f(this);
                    if (obj == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z14) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                C0561p3 c0561p3 = (C0561p3) obj;
                return Boolean.valueOf((c0561p3 != null ? c0561p3.f26715j : 0L) > c04.f3512a.mo6876m().m12c());
            case 14:
                boolean z15 = this.f42906n;
                if (z15) {
                    if (z15) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                o09 o09Var = (o09) obj2;
                this.f42906n = true;
                t61 t61Var = new t61(1, iz1.m5335C(this));
                t61Var.m10088v();
                o09Var.f24649b.m5687H1(Boolean.TRUE);
                o09Var.f24650c = t61Var;
                return t61Var.m10086t() == ap1Var ? ap1Var : dc9Var;
            default:
                boolean z16 = this.f42906n;
                if (z16) {
                    if (z16) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                w52 w52Var = ((r39) obj2).f29930h;
                this.f42906n = true;
                Object objMo37c5 = w52Var.mo37c(this);
                return objMo37c5 == ap1Var ? ap1Var : objMo37c5;
        }
    }
}

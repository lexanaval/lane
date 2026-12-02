package p000;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class h86 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f12369m;

    /* JADX INFO: renamed from: n */
    public boolean f12370n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f12371o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f12372p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h86(boolean z, w73 w73Var, ef5 ef5Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f12369m = (byte) 10;
        this.f12370n = z;
        this.f12371o = w73Var;
        this.f12372p = ef5Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f12369m;
        ap1 ap1Var = ap1.f1423i;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return ((h86) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 1:
                return ((h86) mo6u((nn1) obj2, (qs7) obj)).mo7w(dc9Var);
            case 2:
                return ((h86) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 3:
                return ((h86) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 4:
                ((h86) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return ap1Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return ((h86) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ((h86) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return ap1Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return ((h86) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return ((h86) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 9:
                return ((h86) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 10:
                ((h86) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            case 11:
                return ((h86) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 12:
                return ((h86) mo6u((nn1) obj2, (qz6) obj)).mo7w(dc9Var);
            case 13:
                return ((h86) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 14:
                ((h86) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return ap1Var;
            case 15:
                return ((h86) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 16:
                ((h86) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return ap1Var;
            case 17:
                return ((h86) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 18:
                return ((h86) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 19:
                ((h86) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return ap1Var;
            case 20:
                return ((h86) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
            case 21:
                ((h86) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return ap1Var;
            case 22:
                return ((h86) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 23:
                ((h86) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return ap1Var;
            case 24:
                return ((h86) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 25:
                ((h86) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return ap1Var;
            case 26:
                return ((h86) mo6u((nn1) obj2, (b96) obj)).mo7w(dc9Var);
            case 27:
                return ((h86) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 28:
                return ((h86) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            default:
                return ((h86) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f12369m;
        Object obj2 = this.f12372p;
        switch (b) {
            case 0:
                return new h86((l86) this.f12371o, (cb6) obj2, nn1Var, (byte) 0);
            case 1:
                h86 h86Var = new h86((String) obj2, nn1Var, (byte) 1);
                h86Var.f12371o = obj;
                return h86Var;
            case 2:
                return new h86((ja6) this.f12371o, (v56) obj2, nn1Var, (byte) 2);
            case 3:
                return new h86((ct7) this.f12371o, (String) obj2, nn1Var, (byte) 3);
            case 4:
                return new h86((md6) this.f12371o, (ex2) obj2, nn1Var, (byte) 4);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                h86 h86Var2 = new h86((ke6) obj2, this.f12370n, nn1Var);
                h86Var2.f12371o = obj;
                return h86Var2;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return new h86((id0) this.f12371o, (ai6) obj2, nn1Var, (byte) 6);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return new h86((bj6) this.f12371o, (String) obj2, nn1Var, (byte) 7);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return new h86((sq6) this.f12371o, (rq6) obj2, nn1Var, (byte) 8);
            case 9:
                return new h86((sh6) this.f12371o, (ms6) obj2, nn1Var, (byte) 9);
            case 10:
                return new h86(this.f12370n, (w73) this.f12371o, (ef5) obj2, nn1Var);
            case 11:
                return new h86((zz6) this.f12371o, (xz6) obj2, nn1Var, (byte) 11);
            case 12:
                h86 h86Var3 = new h86((zz6) obj2, nn1Var, (byte) 12);
                h86Var3.f12371o = obj;
                return h86Var3;
            case 13:
                return new h86((t27) this.f12371o, (hd9) obj2, nn1Var, (byte) 13);
            case 14:
                return new h86((kg8) this.f12371o, (f11) obj2, nn1Var, (byte) 14);
            case 15:
                h86 h86Var4 = new h86((i37) obj2, nn1Var, (byte) 15);
                h86Var4.f12371o = obj;
                return h86Var4;
            case 16:
                return new h86((id0) this.f12371o, (n47) obj2, nn1Var, (byte) 16);
            case 17:
                return new h86((ig9) this.f12371o, (d67) obj2, nn1Var, (byte) 17);
            case 18:
                return new h86((u67) this.f12371o, (ij0) obj2, nn1Var, (byte) 18);
            case 19:
                return new h86((id0) this.f12371o, (l77) obj2, nn1Var, (byte) 19);
            case 20:
                h86 h86Var5 = new h86((t17) obj2, nn1Var, (byte) 20);
                h86Var5.f12371o = obj;
                return h86Var5;
            case 21:
                return new h86((id0) this.f12371o, (b87) obj2, nn1Var, (byte) 21);
            case 22:
                return new h86((ig9) this.f12371o, (ca7) obj2, nn1Var, (byte) 22);
            case 23:
                return new h86((t17) this.f12371o, (ca7) obj2, nn1Var, (byte) 23);
            case 24:
                return new h86((ff7) this.f12371o, (br3) obj2, nn1Var, (byte) 24);
            case 25:
                return new h86((id0) this.f12371o, (oi7) obj2, nn1Var, (byte) 25);
            case 26:
                h86 h86Var6 = new h86((C0866xb) obj2, nn1Var, (byte) 26);
                h86Var6.f12371o = obj;
                return h86Var6;
            case 27:
                h86 h86Var7 = new h86((C0361jp) obj2, nn1Var, (byte) 27);
                h86Var7.f12371o = obj;
                return h86Var7;
            case 28:
                return new h86((a16) this.f12371o, (it7) obj2, nn1Var, (byte) 28);
            default:
                return new h86((bc2) this.f12371o, (ty7) obj2, nn1Var, (byte) 29);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        Object value;
        Object value2;
        fa6 fa6Var;
        Object value3;
        Object value4;
        Object objMo37c;
        rq6 rq6VarM9409a;
        Object objM13195x;
        Object value5;
        Object objM12011c;
        byte b = this.f12369m;
        qo1 qo1Var = this.f27540j;
        dc9 dc9Var = dc9.f5870a;
        ap1 ap1Var = ap1.f1423i;
        Object obj2 = this.f12372p;
        switch (b) {
            case 0:
                boolean z = this.f12370n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                kg8 kg8Var = ((l86) this.f12371o).f19351a.f19175i;
                C0905yd c0905yd = new C0905yd((cb6) obj2, null, (byte) 25);
                this.f12370n = true;
                Object objM6768u = ld0.m6768u(kg8Var, c0905yd, this);
                return objM6768u == ap1Var ? ap1Var : objM6768u;
            case 1:
                qs7 qs7Var = (qs7) this.f12371o;
                boolean z2 = this.f12370n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                this.f12371o = null;
                this.f12370n = true;
                Object objM2782O = e65.m2782O(qs7Var.f29300a, new C0404kv(qs7Var, (String) obj2, null, (byte) 5), this);
                return objM2782O == ap1Var ? ap1Var : objM2782O;
            case 2:
                v56 v56Var = (v56) obj2;
                ja6 ja6Var = (ja6) this.f12371o;
                boolean z3 = this.f12370n;
                try {
                    try {
                        if (!z3) {
                            yy4.m12769w(obj);
                            fx1 fx1Var = ja6Var.f15961a;
                            this.f12370n = true;
                            if (fx1Var.m3708a(v56Var, this) == ap1Var) {
                                return ap1Var;
                            }
                        } else {
                            if (!z3) {
                                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            yy4.m12769w(obj);
                        }
                        ja6Var.f15963c.m7181m(null, new oa6(v56Var, 12));
                        pq7 pq7Var = new pq7(v56Var);
                        mg8 mg8Var = ja6Var.f15963c;
                        do {
                            value4 = mg8Var.getValue();
                        } while (!mg8Var.m7179k(value4, oa6.m7928a((oa6) value4, false, null, 11)));
                        return pq7Var;
                    } catch (IOException unused) {
                        mg8 mg8Var2 = ja6Var.f15963c;
                        do {
                            value2 = mg8Var2.getValue();
                            fa6Var = fa6.f9080j;
                        } while (!mg8Var2.m7179k(value2, oa6.m7928a((oa6) value2, false, fa6Var, 7)));
                        nq7 nq7Var = new nq7(fa6Var);
                        mg8 mg8Var3 = ja6Var.f15963c;
                        do {
                            value3 = mg8Var3.getValue();
                        } while (!mg8Var3.m7179k(value3, oa6.m7928a((oa6) value3, false, null, 11)));
                        return nq7Var;
                    }
                } catch (Throwable th) {
                    mg8 mg8Var4 = ja6Var.f15963c;
                    do {
                        value = mg8Var4.getValue();
                    } while (!mg8Var4.m7179k(value, oa6.m7928a((oa6) value, false, null, 11)));
                    throw th;
                }
            case 3:
                boolean z4 = this.f12370n;
                if (!z4) {
                    yy4.m12769w(obj);
                    this.f12370n = true;
                    return ((tw3) ((ct7) this.f12371o).f5083j).mo5o((String) obj2, this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z4) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                boolean z5 = this.f12370n;
                if (z5) {
                    if (!z5) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        yy4.m12769w(obj);
                    }
                    return null;
                }
                yy4.m12769w(obj);
                md6 md6Var = (md6) this.f12371o;
                se7 se7Var = md6Var.f22076c;
                x42 x42Var = new x42((ex2) obj2, md6Var, null, (byte) 24);
                se7Var.getClass();
                this.f12370n = true;
                if (jo7.m5810q(se7Var, x42Var, this) == ap1Var) {
                    return ap1Var;
                }
                fr2.m3619r("SharedFlow never completes, this call should never return.");
                return null;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                zo1 zo1Var = (zo1) this.f12371o;
                yy4.m12769w(obj);
                ke6 ke6Var = (ke6) obj2;
                e65.m2776G(zo1Var, null, null, new d53(ke6Var, this.f12370n, (nn1) null, (byte) 1), 3);
                e65.m2776G(zo1Var, null, null, new je6(ke6Var, null, (byte) 0), 3);
                return e65.m2776G(zo1Var, null, null, new je6(ke6Var, null, (byte) 1), 3);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                boolean z6 = this.f12370n;
                if (z6) {
                    if (z6) {
                        throw ov6.m8176d(obj);
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                se7 se7Var2 = ((id0) this.f12371o).f14322p;
                C0005a4 c0005a4 = new C0005a4((ai6) obj2, (byte) 26);
                this.f12370n = true;
                se7Var2.f32186i.mo418a(c0005a4, this);
                return ap1Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                boolean z7 = this.f12370n;
                if (z7) {
                    if (z7) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                bj6 bj6Var = (bj6) this.f12371o;
                li4 li4Var = new li4((String) obj2, (byte) 13);
                this.f12370n = true;
                Object objM1204n = bj6Var.m1204n(false, li4Var, this);
                return objM1204n == ap1Var ? ap1Var : objM1204n;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                rq6 rq6Var = (rq6) obj2;
                sq6 sq6Var = (sq6) this.f12371o;
                boolean z8 = this.f12370n;
                if (z8) {
                    if (z8) {
                        yy4.m12769w(obj);
                        objMo37c = obj;
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                lt0 lt0Var = sq6Var.f32736b;
                this.f12370n = true;
                objMo37c = lt0Var.mo37c(this);
                if (objMo37c == ap1Var) {
                    return ap1Var;
                }
                qq7 qq7Var = (qq7) objMo37c;
                qo1Var.getClass();
                b04.m782t(qo1Var);
                mg8 mg8Var5 = sq6Var.f32737c;
                if (qq7Var instanceof pq7) {
                    Iterable iterable = (Iterable) ((pq7) qq7Var).f27693a;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : iterable) {
                        if (!nl8.m7654p0((String) obj3)) {
                            arrayList.add(obj3);
                        }
                    }
                    Set setM12046Y0 = xb1.m12046Y0(arrayList);
                    sq6Var.f32740f = setM12046Y0;
                    rq6VarM9409a = rq6.m9409a(rq6Var, setM12046Y0, !setM12046Y0.isEmpty(), null, 57);
                } else {
                    if (!(qq7Var instanceof nq7)) {
                        fr2.m3615n();
                        return null;
                    }
                    rq6VarM9409a = rq6.m9409a(rq6Var, null, false, i15.m4854x((uk5) ((nq7) qq7Var).f24238a, jd4.m5641b(mc4.f21477S3, new Object[0])), 31);
                }
                mg8Var5.m7181m(null, rq6VarM9409a);
                return dc9Var;
            case 9:
                boolean z9 = this.f12370n;
                if (z9) {
                    if (z9) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                se7 se7Var3 = ((sh6) this.f12371o).f32307h;
                hs6 hs6Var = new hs6((ms6) obj2, (byte) 2);
                this.f12370n = true;
                se7Var3.mo418a(new s10(new ak7(), hs6Var, (byte) 3), this);
                return ap1Var;
            case 10:
                ef5 ef5Var = (ef5) obj2;
                yy4.m12769w(obj);
                if (this.f12370n && !((Boolean) ef5Var.getValue()).booleanValue()) {
                    ef5Var.setValue(Boolean.TRUE);
                    ((w73) this.f12371o).mo240b();
                }
                return dc9Var;
            case 11:
                xz6 xz6Var = (xz6) obj2;
                zz6 zz6Var = (zz6) this.f12371o;
                mg8 mg8Var6 = zz6Var.f44144g;
                boolean z10 = this.f12370n;
                if (!z10) {
                    yy4.m12769w(obj);
                    if (!zz6Var.m13193v(xz6Var)) {
                        return dc9Var;
                    }
                    y73 y73Var = zz6Var.f44140c;
                    this.f12370n = true;
                    objM13195x = zz6Var.m13195x(y73Var, this);
                    if (objM13195x == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z10) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                    objM13195x = obj;
                }
                qq7 qq7Var2 = (qq7) objM13195x;
                qo1Var.getClass();
                b04.m782t(qo1Var);
                if (!zz6Var.m13193v(xz6Var)) {
                    return dc9Var;
                }
                pq7 pq7Var2 = qq7Var2 instanceof pq7 ? (pq7) qq7Var2 : null;
                xe9 xe9Var = pq7Var2 != null ? (xe9) pq7Var2.f27693a : null;
                ArrayList arrayList2 = new ArrayList();
                cq2 cq2Var = qz6.f29611n;
                cq2Var.getClass();
                C0002a1 c0002a1 = new C0002a1(cq2Var, (byte) 0);
                while (c0002a1.hasNext()) {
                    Object next = c0002a1.next();
                    if (((qz6) next).m9040a(xe9Var)) {
                        arrayList2.add(next);
                    }
                }
                if (xe9Var == null || arrayList2.isEmpty()) {
                    do {
                        value5 = mg8Var6.getValue();
                    } while (!mg8Var6.m7179k(value5, wz6.m11730a((wz6) value5, false, null, null, false, jd4.m5641b(mc4.f21965y2, new Object[0]), 12)));
                    return dc9Var;
                }
                while (true) {
                    Object value6 = mg8Var6.getValue();
                    wz6 wz6Var = (wz6) value6;
                    qz6 qz6Var = wz6Var.f39480c;
                    if (!arrayList2.contains(qz6Var)) {
                        qz6Var = null;
                    }
                    if (qz6Var == null) {
                        qz6Var = (qz6) xb1.m12058i0(arrayList2);
                    }
                    xe9 xe9Var2 = xe9Var;
                    if (mg8Var6.m7179k(value6, wz6.m11730a(wz6Var, false, xe9Var2, qz6Var, false, null, 8))) {
                        return dc9Var;
                    }
                    xe9Var = xe9Var2;
                }
                break;
            case 12:
                qz6 qz6Var2 = (qz6) this.f12371o;
                boolean z11 = this.f12370n;
                if (z11) {
                    if (z11) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                m83 m83Var = ((zz6) obj2).f44141d;
                String str = qz6Var2.f29612i;
                this.f12371o = null;
                this.f12370n = true;
                Object objMo5o = m83Var.mo5o(str, this);
                return objMo5o == ap1Var ? ap1Var : objMo5o;
            case 13:
                boolean z12 = this.f12370n;
                if (z12) {
                    if (z12) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                i17 i17Var = ((t27) this.f12371o).f33282a;
                this.f12370n = true;
                ad4 ad4Var = (ad4) i17Var;
                Object objM246b = ad4Var.m246b(new C0007a6(ad4Var, (hd9) obj2, null, (byte) 16), new v84(1, ad4Var, ad4.class, "decodeUpdate", "decodeUpdate(Ljava/lang/String;)Lcom/skiy/lane/data/model/PresenceUpdateResponse;", 0, (byte) 3), this);
                return objM246b == ap1Var ? ap1Var : objM246b;
            case 14:
                boolean z13 = this.f12370n;
                if (z13) {
                    if (!z13) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        yy4.m12769w(obj);
                    }
                    return null;
                }
                yy4.m12769w(obj);
                kg8 kg8Var2 = (kg8) this.f12371o;
                o27 o27Var = new o27((f11) obj2, (byte) 1);
                this.f12370n = true;
                if (kg8Var2.mo418a(o27Var, this) == ap1Var) {
                    return ap1Var;
                }
                fr2.m3617p();
                return null;
            case 15:
                zo1 zo1Var2 = (zo1) this.f12371o;
                boolean z14 = this.f12370n;
                if (z14) {
                    if (z14) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                i37 i37Var = (i37) obj2;
                e88 e88Var = i37Var.f13693w.f7591a;
                s10 s10Var = new s10(i37Var, zo1Var2, (byte) 19);
                this.f12371o = null;
                this.f12370n = true;
                e88Var.mo418a(s10Var, this);
                return ap1Var;
            case 16:
                boolean z15 = this.f12370n;
                if (z15) {
                    if (z15) {
                        throw ov6.m8176d(obj);
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                se7 se7Var4 = ((id0) this.f12371o).f14322p;
                jy6 jy6Var = new jy6((n47) obj2, (byte) 2);
                this.f12370n = true;
                se7Var4.f32186i.mo418a(jy6Var, this);
                return ap1Var;
            case 17:
                boolean z16 = this.f12370n;
                if (z16) {
                    if (z16) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                ex2 ex2Var = ((ig9) this.f12371o).f14559i;
                jy6 jy6Var2 = new jy6((d67) obj2, (byte) 5);
                this.f12370n = true;
                return ex2Var.mo418a(jy6Var2, this) == ap1Var ? ap1Var : dc9Var;
            case 18:
                boolean z17 = this.f12370n;
                if (!z17) {
                    yy4.m12769w(obj);
                    this.f12370n = true;
                    Object objMo5o2 = ((u67) this.f12371o).f35196e.mo5o((ij0) obj2, this);
                    return objMo5o2 == ap1Var ? ap1Var : objMo5o2;
                }
                if (z17) {
                    yy4.m12769w(obj);
                    return obj;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 19:
                boolean z18 = this.f12370n;
                if (z18) {
                    if (z18) {
                        throw ov6.m8176d(obj);
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                se7 se7Var5 = ((id0) this.f12371o).f14322p;
                jy6 jy6Var3 = new jy6((l77) obj2, (byte) 7);
                this.f12370n = true;
                se7Var5.f32186i.mo418a(jy6Var3, this);
                return ap1Var;
            case 20:
                String str2 = (String) this.f12371o;
                boolean z19 = this.f12370n;
                if (!z19) {
                    yy4.m12769w(obj);
                    this.f12371o = null;
                    this.f12370n = true;
                    return ((t17) obj2).m10003b(str2, true, this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z19) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 21:
                boolean z20 = this.f12370n;
                if (z20) {
                    if (z20) {
                        throw ov6.m8176d(obj);
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                se7 se7Var6 = ((id0) this.f12371o).f14322p;
                jy6 jy6Var4 = new jy6((b87) obj2, (byte) 8);
                this.f12370n = true;
                se7Var6.f32186i.mo418a(jy6Var4, this);
                return ap1Var;
            case 22:
                ig9 ig9Var = (ig9) this.f12371o;
                boolean z21 = this.f12370n;
                if (z21) {
                    if (z21) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                se7 se7Var7 = ig9Var.f14555e;
                s10 s10Var2 = new s10(ig9Var, (ca7) obj2, (byte) 20);
                this.f12370n = true;
                se7Var7.mo418a(new s10(new ak7(), s10Var2, (byte) 3), this);
                return ap1Var;
            case 23:
                boolean z22 = this.f12370n;
                if (z22) {
                    if (z22) {
                        throw ov6.m8176d(obj);
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                qe7 qe7Var = ((t17) this.f12371o).f33239l;
                aa7 aa7Var = new aa7((ca7) obj2, (byte) 1);
                this.f12370n = true;
                qe7Var.f28695i.mo418a(aa7Var, this);
                return ap1Var;
            case 24:
                boolean z23 = this.f12370n;
                if (z23) {
                    if (z23) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                this.f12370n = true;
                int i = ff7.f9311e;
                Object objM3493a = ((ff7) this.f12371o).m3493a((br3) obj2, 1, this);
                return objM3493a == ap1Var ? ap1Var : objM3493a;
            case 25:
                boolean z24 = this.f12370n;
                if (z24) {
                    if (z24) {
                        throw ov6.m8176d(obj);
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                se7 se7Var8 = ((id0) this.f12371o).f14322p;
                jy6 jy6Var5 = new jy6((oi7) obj2, (byte) 10);
                this.f12370n = true;
                se7Var8.f32186i.mo418a(jy6Var5, this);
                return ap1Var;
            case 26:
                b96 b96Var = (b96) this.f12371o;
                boolean z25 = this.f12370n;
                if (z25) {
                    if (z25) {
                        yy4.m12769w(obj);
                        objM12011c = obj;
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                String str3 = (String) b96Var.f2338a.get(b96Var.f2339b);
                int i2 = b96Var.f2340c;
                int i3 = b96Var.f2341d;
                this.f12371o = null;
                this.f12370n = true;
                objM12011c = C0866xb.m12011c((C0866xb) obj2, str3, i2, i3, false, this, 8);
                if (objM12011c == ap1Var) {
                    return ap1Var;
                }
                qq7 qq7Var3 = (qq7) objM12011c;
                if (qq7Var3 instanceof nq7) {
                    return qq7Var3;
                }
                if (qq7Var3 instanceof pq7) {
                    return new pq7(((za4) ((pq7) qq7Var3).f27693a).f43083l);
                }
                fr2.m3615n();
                return null;
            case 27:
                boolean z26 = this.f12370n;
                if (z26) {
                    if (z26) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                zo1 zo1Var3 = (zo1) this.f12371o;
                C0361jp c0361jp = (C0361jp) obj2;
                e88 e88Var2 = c0361jp.f16570w.f7591a;
                s10 s10Var3 = new s10(c0361jp, zo1Var3, (byte) 21);
                this.f12370n = true;
                e88Var2.mo418a(s10Var3, this);
                return ap1Var;
            case 28:
                boolean z27 = this.f12370n;
                if (z27) {
                    if (z27) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                a16 a16Var = (a16) this.f12371o;
                oa1 oa1Var = kc4.f17596c;
                se7 se7Var9 = ((it7) obj2).f15207r;
                this.f12370n = true;
                return a16Var.m36a(oa1Var, se7Var9, this) == ap1Var ? ap1Var : dc9Var;
            default:
                boolean z28 = this.f12370n;
                if (z28) {
                    if (z28) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                bc2 bc2Var = (bc2) this.f12371o;
                float f = bc2Var.f2459b ? -1.0f : 1.0f;
                zy7 zy7Var = ((ty7) obj2).f34867Z;
                long jM11539f = wi9.m11539f(f, bc2Var.f2458a);
                this.f12370n = true;
                return zy7Var.m13168c(jM11539f, false, this) == ap1Var ? ap1Var : dc9Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h86(Object obj, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f12369m = b;
        this.f12372p = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h86(Object obj, Object obj2, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f12369m = b;
        this.f12371o = obj;
        this.f12372p = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h86(ke6 ke6Var, boolean z, nn1 nn1Var) {
        super(2, nn1Var);
        this.f12369m = (byte) 5;
        this.f12372p = ke6Var;
        this.f12370n = z;
    }
}

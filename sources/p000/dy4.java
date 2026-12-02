package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dy4 extends x83 implements w73 {

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ byte f6897p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dy4(uz4 uz4Var, byte b) {
        super(0, uz4Var, uz4.class, "skipNext", "skipNext()V", 0);
        this.f6897p = b;
        switch (b) {
            case 3:
                super(0, uz4Var, uz4.class, "skipPreviousFromSwipe", "skipPreviousFromSwipe()V", 0);
                break;
            default:
                break;
        }
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        xf8 xf8Var;
        xf8 xf8Var2;
        kd6 kd6Var;
        z24 z24Var;
        String str;
        Object value;
        z24 z24Var2;
        byte b = this.f6897p;
        boolean z = false;
        dc9 dc9Var = dc9.f5870a;
        Object obj = this.f41330j;
        switch (b) {
            case 0:
                ((dw6) obj).m2584c();
                break;
            case 1:
                ((dw6) obj).m2583b();
                break;
            case 2:
                uz4 uz4Var = (uz4) obj;
                uz4Var.getClass();
                uz4Var.m10843t();
                l86 l86Var = uz4Var.f36312d;
                l86Var.m6656r0(l86Var.m6665w() + 1);
                l86Var.m6626c(ra6.f30225j);
                break;
            case 3:
                uz4 uz4Var2 = (uz4) obj;
                uz4Var2.getClass();
                uz4Var2.m10843t();
                sa6 sa6Var = (sa6) uz4Var2.f36317i.f32186i.getValue();
                if (sa6Var.f32008b > 0) {
                    uz4Var2.f36312d.m6664v0(sa6Var.f32008b - 1);
                }
                break;
            case 4:
                ae6 ae6Var = (ae6) obj;
                ky5 ky5Var = ae6Var.f637d;
                Boolean bool = Boolean.TRUE;
                ky5Var.setValue(bool);
                ae6Var.f636c.setValue(bool);
                ae6Var.f644k = false;
                ae6Var.f646m = 0.0f;
                ae6Var.m269e(1.0f, 0.0f);
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ((wh5) obj).f38767z.mo240b();
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ((wh5) obj).f38732A.mo240b();
                break;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ((wh5) obj).f38734C.mo240b();
                break;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                wh5 wh5Var = (wh5) obj;
                if (wh5Var.f38737F) {
                    wh5Var.f38735D.mo240b();
                }
                break;
            case 9:
                wh5 wh5Var2 = (wh5) obj;
                if (wh5Var2.f38738G) {
                    wh5Var2.f38736E.mo240b();
                }
                break;
            case 10:
                ((wh5) obj).m11521f();
                break;
            case 11:
                ((wh5) obj).m11522g();
                break;
            case 12:
                ((wh5) obj).m11527l();
                break;
            case 13:
                eo5 eo5Var = ((jo5) obj).f16518f;
                if (!eo5Var.f8098o && eo5Var.f8097n && ((xf8Var = eo5Var.f8101r) == null || !xf8Var.mo892g())) {
                    fo5 fo5Var = (fo5) eo5Var.f8094k.getValue();
                    if (fo5Var.f9713e && fo5Var.f9714f == null && fo5Var.f9715g == null) {
                        eo5Var.m3057o(eo5Var.f8102s);
                    }
                }
                break;
            case 14:
                eo5 eo5Var2 = ((jo5) obj).f16518f;
                mg8 mg8Var = eo5Var2.f8094k;
                if (!eo5Var2.f8098o && eo5Var2.f8097n && ((xf8Var2 = eo5Var2.f8101r) == null || !xf8Var2.mo892g())) {
                    if (((fo5) mg8Var.getValue()).f9715g != null && ((fo5) mg8Var.getValue()).f9714f == null) {
                        eo5Var2.m3057o(eo5Var2.f8102s);
                    } else {
                        eo5Var2.m3056n();
                    }
                }
                break;
            case 15:
                hq5 hq5Var = (hq5) obj;
                mg8 mg8Var2 = hq5Var.f13211f;
                if (((iq5) mg8Var2.getValue()).f15026a.isEmpty() && ((iq5) mg8Var2.getValue()).f15027b.isEmpty()) {
                    z = true;
                }
                hq5Var.m4662e(z);
                break;
            case 16:
                ch5 ch5Var = ((j16) obj).f15532b;
                ch5Var.m1741f(((i16) ((mg8) ch5Var.f4314e).getValue()).f13609a, true);
                break;
            case 17:
                ch5 ch5Var2 = ((j16) obj).f15532b;
                if (((i16) ((mg8) ch5Var2.f4314e).getValue()).f13610b == h16.f12048m) {
                    ch5Var2.m1741f(((i16) ((mg8) ch5Var2.f4314e).getValue()).f13609a, true);
                }
                break;
            case 18:
                ((l86) obj).m6642k0();
                break;
            case 19:
                ((l86) obj).m6613F();
                break;
            case 20:
                l86 l86Var2 = (l86) obj;
                l86Var2.m6656r0(l86Var2.m6665w() + 1);
                l86Var2.m6645m(o86.f24994l, false);
                break;
            case 21:
                ((l86) obj).m6662u0();
                break;
            case 22:
                l86 l86Var3 = (l86) obj;
                l86Var3.m6656r0(l86Var3.m6665w() + 1);
                l86Var3.m6626c(ra6.f30225j);
                break;
            case 23:
                pa6 pa6Var = (pa6) ((ea6) obj);
                y73 y73Var = pa6Var.f27012d;
                if (y73Var != null) {
                    pa6Var.m8343t(y73Var);
                } else {
                    pa6Var.f27012d = null;
                    e65.m2776G(r00.m9066R(pa6Var), null, null, new w05(pa6Var, null, (byte) 7), 3);
                }
                break;
            case 24:
                pa6 pa6Var2 = (pa6) ((ea6) obj);
                y73 y73Var2 = pa6Var2.f27012d;
                if (y73Var2 != null) {
                    pa6Var2.m8343t(y73Var2);
                } else {
                    pa6Var2.f27012d = null;
                    e65.m2776G(r00.m9066R(pa6Var2), null, null, new w05(pa6Var2, null, (byte) 7), 3);
                }
                break;
            case 25:
                md6 md6Var = (md6) obj;
                hd6 hd6Var = (hd6) md6Var.f22079f.getValue();
                if (hd6Var != null && (kd6Var = md6Var.f22083j) != null && md6Var.m7164w() && !hd6Var.f12578e && md6Var.f22087n == null) {
                    bd6 bd6Var = new bd6(kd6Var.f17682a, kd6Var.f17683b, kd6Var.f17684c, kd6Var.f17685d);
                    md6Var.f22087n = bd6Var;
                    if (md6Var.f22081h.mo3253d(bd6Var) instanceof f81) {
                        md6Var.f22087n = null;
                    }
                }
                break;
            case 26:
                md6 md6Var2 = (md6) obj;
                mg8 mg8Var3 = md6Var2.f22079f;
                hd6 hd6Var2 = (hd6) mg8Var3.getValue();
                if (hd6Var2 != null && md6Var2.m7164w() && !hd6Var2.f12578e && !hd6Var2.f12577d) {
                    mg8Var3.m7181m(null, hd6.m4475a(hd6Var2, null, true, false, null, 179));
                    md6Var2.m7165x(new C0056bf(3, md6Var2, md6.class, "loadPrice", "loadPrice(Lcom/skiy/lane/ui/screens/player/PlayerEffectsPaywallViewModel$Target;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 12));
                }
                break;
            case 27:
                ((l86) obj).m6669y0();
                break;
            case 28:
                ((l86) obj).m6651p();
                break;
            default:
                y24 y24Var = ((ai6) obj).f861c;
                mg8 mg8Var4 = y24Var.f41202l;
                if (y24Var.m12402d() && (str = (z24Var = (z24) mg8Var4.getValue()).f42756q) != null && z24Var.f42755p.values().contains(str) && !z24Var.f42757r.contains(str)) {
                    long j = y24Var.f41205o;
                    do {
                        value = mg8Var4.getValue();
                        z24Var2 = (z24) value;
                    } while (!mg8Var4.m7179k(value, z24.m12867b(z24Var2, null, null, null, null, null, null, null, false, false, false, false, null, null, null, null, i15.m4849s(z24Var2.f42757r, str), null, false, null, null, 3801087)));
                    y24Var.f41211u = e65.m2776G(y24Var.f41191a, null, null, new x24(y24Var, str, j, z24Var, (nn1) null), 3);
                }
                break;
        }
        return dc9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dy4(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.f6897p = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dy4(ae6 ae6Var) {
        super(0, ae6Var, ae6.class, "open", "open()V", 0);
        this.f6897p = (byte) 4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dy4(dw6 dw6Var, byte b) {
        super(0, dw6Var, dw6.class, "markPaymentPending", "markPaymentPending()V", 0);
        this.f6897p = b;
        switch (b) {
            case 1:
                super(0, dw6Var, dw6.class, "dismissVerification", "dismissVerification()V", 0);
                break;
            default:
                break;
        }
    }
}

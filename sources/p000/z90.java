package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class z90 implements ex2 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f43035i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ se7 f43036j;

    public /* synthetic */ z90(se7 se7Var, byte b) {
        this.f43035i = b;
        this.f43036j = se7Var;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:113:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:126:0x021a  */
    /* JADX WARN: Code duplicated, block: B:139:0x0252  */
    /* JADX WARN: Code duplicated, block: B:152:0x028a  */
    /* JADX WARN: Code duplicated, block: B:165:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:178:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:191:0x0332  */
    /* JADX WARN: Code duplicated, block: B:204:0x036a  */
    /* JADX WARN: Code duplicated, block: B:217:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:22:0x005a  */
    /* JADX WARN: Code duplicated, block: B:35:0x0092  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:61:0x0102  */
    /* JADX WARN: Code duplicated, block: B:74:0x013a  */
    /* JADX WARN: Code duplicated, block: B:87:0x0172  */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // p000.ex2
    /* JADX INFO: renamed from: a */
    public final Object mo418a(fx2 fx2Var, nn1 nn1Var) {
        w90 w90Var;
        y53 y53Var;
        p63 p63Var;
        e73 e73Var;
        g73 g73Var;
        k73 k73Var;
        n73 n73Var;
        jj3 jj3Var;
        y84 y84Var;
        i94 i94Var;
        lz4 lz4Var;
        sz4 sz4Var;
        lc6 lc6Var;
        od6 od6Var;
        kf6 kf6Var;
        cg6 cg6Var;
        mh6 mh6Var;
        byte b = this.f43035i;
        se7 se7Var = this.f43036j;
        dc9 dc9Var = dc9.f5870a;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                if (nn1Var instanceof w90) {
                    w90Var = (w90) nn1Var;
                    int i = w90Var.f38382m;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        w90Var.f38382m = i - Integer.MIN_VALUE;
                    } else {
                        w90Var = new w90(this, nn1Var);
                    }
                } else {
                    w90Var = new w90(this, nn1Var);
                }
                Object obj = w90Var.f38381l;
                int i2 = w90Var.f38382m;
                if (i2 != 0) {
                    if (i2 == 1) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                y90 y90Var = new y90(fx2Var, (byte) 0);
                w90Var.f38382m = 1;
                se7Var.mo418a(y90Var, w90Var);
                return ap1Var;
            case 1:
                if (nn1Var instanceof y53) {
                    y53Var = (y53) nn1Var;
                    int i3 = y53Var.f41345m;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        y53Var.f41345m = i3 - Integer.MIN_VALUE;
                    } else {
                        y53Var = new y53(this, nn1Var);
                    }
                } else {
                    y53Var = new y53(this, nn1Var);
                }
                Object obj2 = y53Var.f41344l;
                int i4 = y53Var.f41345m;
                if (i4 != 0) {
                    if (i4 == 1) {
                        yy4.m12769w(obj2);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj2);
                y90 y90Var2 = new y90(fx2Var, (byte) 8);
                y53Var.f41345m = 1;
                se7Var.mo418a(y90Var2, y53Var);
                return ap1Var;
            case 2:
                if (nn1Var instanceof p63) {
                    p63Var = (p63) nn1Var;
                    int i5 = p63Var.f26873m;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        p63Var.f26873m = i5 - Integer.MIN_VALUE;
                    } else {
                        p63Var = new p63(this, nn1Var);
                    }
                } else {
                    p63Var = new p63(this, nn1Var);
                }
                Object obj3 = p63Var.f26872l;
                int i6 = p63Var.f26873m;
                if (i6 != 0) {
                    if (i6 == 1) {
                        yy4.m12769w(obj3);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj3);
                y90 y90Var3 = new y90(fx2Var, (byte) 9);
                p63Var.f26873m = 1;
                se7Var.mo418a(y90Var3, p63Var);
                return ap1Var;
            case 3:
                if (nn1Var instanceof e73) {
                    e73Var = (e73) nn1Var;
                    int i7 = e73Var.f7266m;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        e73Var.f7266m = i7 - Integer.MIN_VALUE;
                    } else {
                        e73Var = new e73(this, nn1Var);
                    }
                } else {
                    e73Var = new e73(this, nn1Var);
                }
                Object obj4 = e73Var.f7265l;
                int i8 = e73Var.f7266m;
                if (i8 != 0) {
                    if (i8 == 1) {
                        yy4.m12769w(obj4);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj4);
                y90 y90Var4 = new y90(fx2Var, (byte) 10);
                e73Var.f7266m = 1;
                se7Var.mo418a(y90Var4, e73Var);
                return ap1Var;
            case 4:
                if (nn1Var instanceof g73) {
                    g73Var = (g73) nn1Var;
                    int i9 = g73Var.f10674m;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        g73Var.f10674m = i9 - Integer.MIN_VALUE;
                    } else {
                        g73Var = new g73(this, nn1Var);
                    }
                } else {
                    g73Var = new g73(this, nn1Var);
                }
                Object obj5 = g73Var.f10673l;
                int i10 = g73Var.f10674m;
                if (i10 != 0) {
                    if (i10 == 1) {
                        yy4.m12769w(obj5);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj5);
                y90 y90Var5 = new y90(fx2Var, (byte) 11);
                g73Var.f10674m = 1;
                se7Var.mo418a(y90Var5, g73Var);
                return ap1Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                if (nn1Var instanceof k73) {
                    k73Var = (k73) nn1Var;
                    int i11 = k73Var.f17390m;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        k73Var.f17390m = i11 - Integer.MIN_VALUE;
                    } else {
                        k73Var = new k73(this, nn1Var);
                    }
                } else {
                    k73Var = new k73(this, nn1Var);
                }
                Object obj6 = k73Var.f17389l;
                int i12 = k73Var.f17390m;
                if (i12 != 0) {
                    if (i12 == 1) {
                        yy4.m12769w(obj6);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj6);
                y90 y90Var6 = new y90(fx2Var, (byte) 12);
                k73Var.f17390m = 1;
                se7Var.mo418a(y90Var6, k73Var);
                return ap1Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                if (nn1Var instanceof n73) {
                    n73Var = (n73) nn1Var;
                    int i13 = n73Var.f23384m;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        n73Var.f23384m = i13 - Integer.MIN_VALUE;
                    } else {
                        n73Var = new n73(this, nn1Var);
                    }
                } else {
                    n73Var = new n73(this, nn1Var);
                }
                Object obj7 = n73Var.f23383l;
                int i14 = n73Var.f23384m;
                if (i14 != 0) {
                    if (i14 == 1) {
                        yy4.m12769w(obj7);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj7);
                y90 y90Var7 = new y90(fx2Var, (byte) 13);
                n73Var.f23384m = 1;
                se7Var.mo418a(y90Var7, n73Var);
                return ap1Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                if (nn1Var instanceof jj3) {
                    jj3Var = (jj3) nn1Var;
                    int i15 = jj3Var.f16310m;
                    if ((i15 & Integer.MIN_VALUE) != 0) {
                        jj3Var.f16310m = i15 - Integer.MIN_VALUE;
                    } else {
                        jj3Var = new jj3(this, nn1Var);
                    }
                } else {
                    jj3Var = new jj3(this, nn1Var);
                }
                Object obj8 = jj3Var.f16309l;
                int i16 = jj3Var.f16310m;
                if (i16 != 0) {
                    if (i16 == 1) {
                        yy4.m12769w(obj8);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj8);
                y90 y90Var8 = new y90(fx2Var, (byte) 14);
                jj3Var.f16310m = 1;
                se7Var.mo418a(y90Var8, jj3Var);
                return ap1Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                if (nn1Var instanceof y84) {
                    y84Var = (y84) nn1Var;
                    int i17 = y84Var.f41514m;
                    if ((i17 & Integer.MIN_VALUE) != 0) {
                        y84Var.f41514m = i17 - Integer.MIN_VALUE;
                    } else {
                        y84Var = new y84(this, nn1Var);
                    }
                } else {
                    y84Var = new y84(this, nn1Var);
                }
                Object obj9 = y84Var.f41513l;
                int i18 = y84Var.f41514m;
                if (i18 != 0) {
                    if (i18 == 1) {
                        yy4.m12769w(obj9);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj9);
                y90 y90Var9 = new y90(fx2Var, (byte) 15);
                y84Var.f41514m = 1;
                se7Var.mo418a(y90Var9, y84Var);
                return ap1Var;
            case 9:
                if (nn1Var instanceof i94) {
                    i94Var = (i94) nn1Var;
                    int i19 = i94Var.f14099m;
                    if ((i19 & Integer.MIN_VALUE) != 0) {
                        i94Var.f14099m = i19 - Integer.MIN_VALUE;
                    } else {
                        i94Var = new i94(this, nn1Var);
                    }
                } else {
                    i94Var = new i94(this, nn1Var);
                }
                Object obj10 = i94Var.f14098l;
                int i20 = i94Var.f14099m;
                if (i20 != 0) {
                    if (i20 == 1) {
                        yy4.m12769w(obj10);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj10);
                y90 y90Var10 = new y90(fx2Var, (byte) 19);
                i94Var.f14099m = 1;
                se7Var.mo418a(y90Var10, i94Var);
                return ap1Var;
            case 10:
                if (nn1Var instanceof lz4) {
                    lz4Var = (lz4) nn1Var;
                    int i21 = lz4Var.f20595m;
                    if ((i21 & Integer.MIN_VALUE) != 0) {
                        lz4Var.f20595m = i21 - Integer.MIN_VALUE;
                    } else {
                        lz4Var = new lz4(this, nn1Var);
                    }
                } else {
                    lz4Var = new lz4(this, nn1Var);
                }
                Object obj11 = lz4Var.f20594l;
                int i22 = lz4Var.f20595m;
                if (i22 != 0) {
                    if (i22 == 1) {
                        yy4.m12769w(obj11);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj11);
                y90 y90Var11 = new y90(fx2Var, (byte) 21);
                lz4Var.f20595m = 1;
                se7Var.mo418a(y90Var11, lz4Var);
                return ap1Var;
            case 11:
                if (nn1Var instanceof sz4) {
                    sz4Var = (sz4) nn1Var;
                    int i23 = sz4Var.f33116m;
                    if ((i23 & Integer.MIN_VALUE) != 0) {
                        sz4Var.f33116m = i23 - Integer.MIN_VALUE;
                    } else {
                        sz4Var = new sz4(this, nn1Var);
                    }
                } else {
                    sz4Var = new sz4(this, nn1Var);
                }
                Object obj12 = sz4Var.f33115l;
                int i24 = sz4Var.f33116m;
                if (i24 != 0) {
                    if (i24 == 1) {
                        yy4.m12769w(obj12);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj12);
                y90 y90Var12 = new y90(fx2Var, (byte) 22);
                sz4Var.f33116m = 1;
                se7Var.mo418a(y90Var12, sz4Var);
                return ap1Var;
            case 12:
                if (nn1Var instanceof lc6) {
                    lc6Var = (lc6) nn1Var;
                    int i25 = lc6Var.f19536m;
                    if ((i25 & Integer.MIN_VALUE) != 0) {
                        lc6Var.f19536m = i25 - Integer.MIN_VALUE;
                    } else {
                        lc6Var = new lc6(this, nn1Var);
                    }
                } else {
                    lc6Var = new lc6(this, nn1Var);
                }
                Object obj13 = lc6Var.f19535l;
                int i26 = lc6Var.f19536m;
                if (i26 != 0) {
                    if (i26 == 1) {
                        yy4.m12769w(obj13);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj13);
                y90 y90Var13 = new y90(fx2Var, (byte) 23);
                lc6Var.f19536m = 1;
                se7Var.mo418a(y90Var13, lc6Var);
                return ap1Var;
            case 13:
                if (nn1Var instanceof od6) {
                    od6Var = (od6) nn1Var;
                    int i27 = od6Var.f25238m;
                    if ((i27 & Integer.MIN_VALUE) != 0) {
                        od6Var.f25238m = i27 - Integer.MIN_VALUE;
                    } else {
                        od6Var = new od6(this, nn1Var);
                    }
                } else {
                    od6Var = new od6(this, nn1Var);
                }
                Object obj14 = od6Var.f25237l;
                int i28 = od6Var.f25238m;
                if (i28 != 0) {
                    if (i28 == 1) {
                        yy4.m12769w(obj14);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj14);
                y90 y90Var14 = new y90(fx2Var, (byte) 24);
                od6Var.f25238m = 1;
                se7Var.mo418a(y90Var14, od6Var);
                return ap1Var;
            case 14:
                if (nn1Var instanceof kf6) {
                    kf6Var = (kf6) nn1Var;
                    int i29 = kf6Var.f17780m;
                    if ((i29 & Integer.MIN_VALUE) != 0) {
                        kf6Var.f17780m = i29 - Integer.MIN_VALUE;
                    } else {
                        kf6Var = new kf6(this, nn1Var);
                    }
                } else {
                    kf6Var = new kf6(this, nn1Var);
                }
                Object obj15 = kf6Var.f17779l;
                int i30 = kf6Var.f17780m;
                if (i30 != 0) {
                    if (i30 == 1) {
                        yy4.m12769w(obj15);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj15);
                y90 y90Var15 = new y90(fx2Var, (byte) 25);
                kf6Var.f17780m = 1;
                se7Var.mo418a(y90Var15, kf6Var);
                return ap1Var;
            case 15:
                if (nn1Var instanceof cg6) {
                    cg6Var = (cg6) nn1Var;
                    int i31 = cg6Var.f4257m;
                    if ((i31 & Integer.MIN_VALUE) != 0) {
                        cg6Var.f4257m = i31 - Integer.MIN_VALUE;
                    } else {
                        cg6Var = new cg6(this, nn1Var);
                    }
                } else {
                    cg6Var = new cg6(this, nn1Var);
                }
                Object obj16 = cg6Var.f4256l;
                int i32 = cg6Var.f4257m;
                if (i32 != 0) {
                    if (i32 == 1) {
                        yy4.m12769w(obj16);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj16);
                y90 y90Var16 = new y90(fx2Var, (byte) 26);
                cg6Var.f4257m = 1;
                se7Var.mo418a(y90Var16, cg6Var);
                return ap1Var;
            default:
                if (nn1Var instanceof mh6) {
                    mh6Var = (mh6) nn1Var;
                    int i33 = mh6Var.f22242m;
                    if ((i33 & Integer.MIN_VALUE) != 0) {
                        mh6Var.f22242m = i33 - Integer.MIN_VALUE;
                    } else {
                        mh6Var = new mh6(this, nn1Var);
                    }
                } else {
                    mh6Var = new mh6(this, nn1Var);
                }
                Object obj17 = mh6Var.f22241l;
                int i34 = mh6Var.f22242m;
                if (i34 != 0) {
                    if (i34 == 1) {
                        yy4.m12769w(obj17);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj17);
                y90 y90Var17 = new y90(fx2Var, (byte) 27);
                mh6Var.f22242m = 1;
                se7Var.mo418a(y90Var17, mh6Var);
                return ap1Var;
        }
    }
}

package p000;

import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: bc */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0053bc implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f2435i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f2436j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f2437k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f2438l;

    public /* synthetic */ C0053bc(k93 k93Var, q71 q71Var, fc8 fc8Var, ad5 ad5Var) {
        this.f2435i = (byte) 24;
        this.f2436j = k93Var;
        this.f2437k = q71Var;
        this.f2438l = fc8Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        String str;
        String str2;
        int i;
        hm1 hm1Var;
        uj7 uj7Var;
        boolean zM4614p1;
        byte b = this.f2435i;
        eo9 eo9VarM3060a = null;
        dc9 dc9Var = dc9.f5870a;
        Object obj = this.f2438l;
        Object obj2 = this.f2437k;
        Object obj3 = this.f2436j;
        switch (b) {
            case 0:
                bj6 bj6Var = (bj6) obj3;
                za4 za4Var = (za4) obj2;
                C0055be c0055be = new C0055be((C0866xb) obj, za4Var, null, (byte) 0);
                za4Var.getClass();
                e65.m2776G(bj6Var.f2751o, null, null, new g01(bj6Var, za4Var, cr4.m2062A(za4Var), null, new lt0(bj6Var, c0055be, za4Var, null, (byte) 6), null, (byte) 2), 3);
                return dc9Var;
            case 1:
                C0131df c0131df = (C0131df) obj3;
                String str3 = (String) obj2;
                l86 l86Var = (l86) obj;
                se7 se7Var = c0131df.f6028c;
                za4 za4Var2 = ((C0943ze) se7Var.f32186i.getValue()).f43203a;
                if (za4Var2 != null && (str = za4Var2.f43073b) != null) {
                    str3 = str;
                }
                int iOrdinal = jt4.m5872t(((C0943ze) se7Var.f32186i.getValue()).f43205c, (sa6) l86Var.f19399y.f32186i.getValue(), new k96(str3)).ordinal();
                if (iOrdinal == 0) {
                    c0131df.m2380t(0, false);
                } else {
                    if (iOrdinal != 1 && iOrdinal != 2) {
                        fr2.m3615n();
                        return null;
                    }
                    l86Var.m6667x0();
                }
                return dc9Var;
            case 2:
                AtomicReference atomicReference = (AtomicReference) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                try {
                    ((w73) obj3).mo240b();
                    break;
                } catch (Throwable th) {
                    try {
                        atomicReference.set(th);
                    } finally {
                        countDownLatch.countDown();
                    }
                    break;
                }
                return dc9Var;
            case 3:
                y60 y60Var = (y60) obj3;
                w73 w73Var = (w73) obj2;
                if (((o20) ((ef5) obj).getValue()).f24716j) {
                    y60Var.m12448t();
                } else {
                    w73Var.mo240b();
                }
                return dc9Var;
            case 4:
                o20 o20Var = (o20) obj3;
                w73 w73Var2 = (w73) obj2;
                ((ef5) obj).setValue(Boolean.TRUE);
                if (!o20Var.f24714h && !o20Var.f24713g) {
                    w73Var2.mo240b();
                }
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ((bz0) obj3).m1383c(true, new C0058bh((y73) obj2, (r30) obj, (byte) 10));
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                kz2.m6429a((kz2) obj3);
                ((y73) obj2).mo37c(((wa4) obj).f38438b);
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                y60 y60Var2 = (y60) obj3;
                l86 l86Var2 = (l86) obj2;
                n96 n96Var = (n96) obj;
                n60 n60Var = (n60) y60Var2.f41396d.getValue();
                List list = n60Var.f23309b;
                if (list.isEmpty()) {
                    fb4 fb4Var = n60Var.f23308a;
                    list = fb4Var != null ? fb4Var.f9159j : null;
                    if (list == null) {
                        list = wn2.f38991i;
                    }
                }
                if (list.isEmpty()) {
                    list = n60Var.f23310c.f31506a;
                }
                int iOrdinal2 = jt4.m5872t(list, (sa6) l86Var2.f19399y.f32186i.getValue(), n96Var).ordinal();
                if (iOrdinal2 == 0) {
                    y60Var2.m12453y(false);
                } else {
                    if (iOrdinal2 != 1 && iOrdinal2 != 2) {
                        fr2.m3615n();
                        return null;
                    }
                    l86Var2.m6667x0();
                }
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                y73 y73Var = (y73) obj2;
                ((y60) obj3).m12452x();
                fb4 fb4Var2 = ((n60) ((ef5) obj).getValue()).f23308a;
                if (fb4Var2 != null && (str2 = fb4Var2.f9151b) != null) {
                    y73Var.mo37c(str2);
                }
                return dc9Var;
            case 9:
                m83 m83Var = (m83) obj2;
                db0 db0Var = (db0) obj;
                if (((r90) obj3) != null) {
                    m83Var.mo5o(db0Var, null);
                }
                return dc9Var;
            case 10:
                mc5 mc5Var = (mc5) obj3;
                y73 y73Var2 = (y73) obj;
                if (mc5Var != ((s90) obj2).f31809e) {
                    y73Var2.mo37c(mc5Var);
                }
                return dc9Var;
            case 11:
                ((cb0) obj3).m1656y((db0) obj2, (r90) obj);
                return dc9Var;
            case 12:
                ((nh0) obj3).mo7390a();
                h90 h90Var = (h90) ((dc1) obj2).f5825k;
                int i2 = ((ak7) obj).f987i;
                do {
                    i = h90Var.get();
                } while (!h90Var.compareAndSet(i, ((i >>> 27) & 15) == i2 ? i - 1 : i));
                return dc9Var;
            case 13:
                w73 w73Var3 = (w73) obj3;
                w73 w73Var4 = (w73) obj2;
                if (((m71) ((ef5) obj).getValue()) == m71.f20953j) {
                    w73Var3.mo240b();
                } else {
                    w73Var4.mo240b();
                }
                return dc9Var;
            case 14:
                ((y73) obj3).mo37c(new C0058bh((y73) obj2, (hn0) obj, (byte) 17));
                return dc9Var;
            case 15:
                ((y73) obj3).mo37c(new C0058bh((y73) obj2, (fu0) obj, (byte) 15));
                return dc9Var;
            case 16:
                o09 o09Var = (o09) obj3;
                zo1 zo1Var = (zo1) obj2;
                ef5 ef5Var = (ef5) obj;
                if (o09Var.m7790b()) {
                    e65.m2776G(zo1Var, null, null, new C0935z6(o09Var, null, (byte) 5), 3);
                    ef5Var.setValue(Boolean.FALSE);
                }
                return dc9Var;
            case 17:
                h01 h01Var = (h01) obj3;
                uj7 uj7VarM4342n1 = h01.m4342n1(h01Var, (im5) obj2, (C0058bh) obj);
                if (uj7VarM4342n1 == null) {
                    return null;
                }
                hm1 hm1Var2 = h01Var.f11981w;
                if (x04.m11749a(hm1Var2.f12997D, -1L)) {
                    vy3.m11159c("Expected BringIntoViewRequester to not be used before parents are placed.");
                }
                return uj7VarM4342n1.m10739m(hm1Var2.m4618r1(uj7VarM4342n1, hm1Var2.m4616o1(), 0L) ^ (-9223372034707292160L));
            case 18:
                e65 e65Var = ((p71) obj3).f26896b;
                e65Var.getClass();
                return e65Var.mo2804q(((C0345ja) obj).f15950h.f22590d, ((ie3) obj2).m5042a());
            case 19:
                hm1 hm1Var3 = (hm1) obj3;
                bd9 bd9Var = (bd9) obj2;
                k01 k01Var = (k01) obj;
                vk1 vk1Var = hm1Var3.f12995B;
                while (true) {
                    kf5 kf5Var = (kf5) vk1Var.f37208i;
                    int i3 = kf5Var.f17778k;
                    if (i3 == 0) {
                        hm1Var = hm1Var3;
                    } else {
                        if (i3 == 0) {
                            px7.m8571h("MutableVector is empty.");
                            return null;
                        }
                        uj7 uj7Var2 = (uj7) ((gm1) kf5Var.f17776i[i3 - 1]).f11466a.mo240b();
                        if (uj7Var2 == null) {
                            hm1Var = hm1Var3;
                            zM4614p1 = true;
                        } else {
                            hm1Var = hm1Var3;
                            zM4614p1 = hm1.m4614p1(hm1Var, uj7Var2, 0L, 0L, 3);
                        }
                        if (zM4614p1) {
                            kf5 kf5Var2 = (kf5) vk1Var.f37208i;
                            ((gm1) kf5Var2.m6257k(kf5Var2.f17778k - 1)).f11467b.mo913k(dc9Var);
                            hm1Var3 = hm1Var;
                        }
                    }
                }
                if (hm1Var.f12996C && (uj7Var = (uj7) hm1Var.f12994A.mo240b()) != null && hm1.m4614p1(hm1Var, uj7Var, 0L, 0L, 3)) {
                    hm1Var.f12996C = false;
                }
                bd9Var.f2539e = hm1Var.m4615n1(k01Var, 0L);
                return dc9Var;
            case 20:
                eq1 eq1Var = (eq1) obj2;
                w73 w73Var5 = (w73) obj;
                if (((gs1) obj3).f11704b.f32186i.getValue() == null) {
                    eq1Var.f8193b.m2050f();
                    w73Var5.mo240b();
                }
                return dc9Var;
            case 21:
                zs1 zs1Var = (zs1) obj2;
                b45 b45Var = (b45) obj;
                fs1 fs1Var = (fs1) ((ef5) obj3).getValue();
                if (fs1Var != null) {
                    long j = fs1Var.f9908a;
                    uj7 uj7Var3 = fs1Var.f9909b;
                    float f = fs1Var.f9912e;
                    long j2 = fs1Var.f9913f;
                    float f2 = fs1Var.f9910c;
                    cs1 cs1Var = fs1Var.f9911d;
                    mg8 mg8Var = zs1Var.f43850j;
                    cs1Var.getClass();
                    if (zs1Var.f43845e.f32186i.getValue() == b45Var && !ib8.m4956e(j) && !uj7Var3.m10736j() && f2 == ((Number) zs1Var.f43846f.getValue()).floatValue() && cs1Var == zs1Var.f43848h.getValue() && !((Boolean) mg8Var.getValue()).booleanValue()) {
                        mg8 mg8Var2 = zs1Var.f43852l;
                        Boolean bool = Boolean.FALSE;
                        mg8Var2.getClass();
                        mg8Var2.m7181m(null, bool);
                        mg8Var.m7181m(null, Boolean.TRUE);
                        zs1Var.f43854n = e65.m2776G(r00.m9066R(zs1Var), null, null, new ys1(zs1Var, b45Var, uj7Var3, j, f, j2, f2, null), 3);
                    }
                }
                return dc9Var;
            case 22:
                y73 y73Var3 = (y73) obj;
                String str4 = ((b52) obj3).f2093c;
                String str5 = ((s42) obj2).f31552a;
                if (!z14.m12812k(str4, str5)) {
                    y73Var3.mo37c(str5);
                }
                return dc9Var;
            case 23:
                ij2 ij2Var = (ij2) obj2;
                dp2 dp2Var = (dp2) obj;
                ((hy5) obj3).m4727h();
                ij2Var.getClass();
                dp2Var.getClass();
                if (!dp2Var.f6482h) {
                    return ij2Var.m5130b(dp2Var.f6478d);
                }
                dn7 dn7VarM5130b = ij2Var.m5130b(dp2Var.m2437c());
                dn7 dn7VarM5130b2 = ij2Var.m5130b(dp2Var.f6480f);
                oa1 oa1Var = cp2.f4899a;
                float fM1992a = cp2.m1992a(dp2Var.f6481g, 0.0f, dp2Var.m2435a());
                float[] fArr = dn7VarM5130b.f6411b;
                ld0.m6761n(fArr, dn7VarM5130b2.f6411b, fM1992a, fArr);
                float[] fArr2 = dn7VarM5130b.f6412c;
                ld0.m6761n(fArr2, dn7VarM5130b2.f6412c, fM1992a, fArr2);
                float[] fArr3 = dn7VarM5130b.f6413d;
                ld0.m6761n(fArr3, dn7VarM5130b2.f6413d, fM1992a, fArr3);
                float[] fArr4 = dn7VarM5130b.f6414e;
                ld0.m6761n(fArr4, dn7VarM5130b2.f6414e, fM1992a, fArr4);
                float[] fArr5 = dn7VarM5130b.f6410a;
                ld0.m6761n(fArr5, dn7VarM5130b2.f6410a, fM1992a, fArr5);
                eo9 eo9Var = dn7VarM5130b2.f6417h;
                if (eo9Var != null) {
                    eo9VarM3060a = eo9.m3060a(eo9Var, fM1992a);
                } else {
                    eo9 eo9Var2 = dn7VarM5130b.f6417h;
                    if (eo9Var2 != null) {
                        eo9VarM3060a = eo9.m3060a(eo9Var2, 1.0f - fM1992a);
                    }
                }
                dn7VarM5130b.f6417h = eo9VarM3060a;
                return dn7VarM5130b;
            case 24:
                k93 k93Var = (k93) obj3;
                q71 q71Var = (q71) obj2;
                fc8 fc8Var = (fc8) obj;
                ui1 ui1Var = k93Var.f17463M;
                q71 q71Var2 = ui1Var.f35686b;
                try {
                    ui1Var.f35686b = q71Var;
                    fc8 fc8Var2 = k93Var.f17457G;
                    int[] iArr = k93Var.f17486o;
                    ce5 ce5Var = k93Var.f17493v;
                    k93Var.f17486o = null;
                    k93Var.f17493v = null;
                    try {
                        k93Var.f17457G = fc8Var;
                        boolean z = ui1Var.f35689e;
                        try {
                            ui1Var.f35689e = false;
                            k93Var.m6041G(null, null);
                            ui1Var.f35689e = z;
                            k93Var.f17457G = fc8Var2;
                            k93Var.f17486o = iArr;
                            k93Var.f17493v = ce5Var;
                            ui1Var.f35686b = q71Var2;
                            return dc9Var;
                        } catch (Throwable th2) {
                            ui1Var.f35689e = z;
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        k93Var.f17457G = fc8Var2;
                        k93Var.f17486o = iArr;
                        k93Var.f17493v = ce5Var;
                        throw th3;
                    }
                } catch (Throwable th4) {
                    ui1Var.f35686b = q71Var2;
                    throw th4;
                }
            case 25:
                w73 w73Var6 = (w73) obj3;
                qe8 qe8Var = (qe8) obj;
                kz2.m6429a((kz2) obj2);
                if (qe8Var != null) {
                    ((u32) qe8Var).m10600a();
                }
                w73Var6.mo240b();
                return dc9Var;
            case 26:
                yi4 yi4Var = (yi4) obj2;
                mi4 mi4Var = (mi4) ((q42) obj3).getValue();
                return new ni4(yi4Var, mi4Var, (pg4) obj, new C0950zl((s04) yi4Var.f41916e.f9358f.getValue(), mi4Var));
            case 27:
                kz2.m6429a((kz2) obj3);
                ((ef5) obj2).setValue("");
                ((ef5) obj).setValue(Boolean.FALSE);
                return dc9Var;
            case 28:
                ((y73) obj3).mo37c(new nt3((y73) obj2, (sm4) obj, (byte) 17));
                return dc9Var;
            default:
                m83 m83Var2 = (m83) obj3;
                lk3 lk3Var = (lk3) obj;
                xu4 xu4Var = (xu4) ((ck7) obj2).f4584i;
                xe5 xe5Var = xu4Var.f40906u;
                if (xe5Var == null) {
                    long[] jArr = gx7.f11914a;
                    xe5Var = new xe5();
                    xu4Var.f40906u = xe5Var;
                }
                Object objM12116g = xe5Var.m12116g(lk3Var);
                if (objM12116g == null) {
                    objM12116g = new vu4(xu4Var);
                    xe5Var.m12122m(lk3Var, objM12116g);
                }
                vu4 vu4Var = (vu4) objM12116g;
                vu4Var.f37589i = false;
                m83Var2.mo5o(vu4Var, lk3Var);
                return dc9Var;
        }
    }

    public /* synthetic */ C0053bc(Object obj, Object obj2, Object obj3, byte b) {
        this.f2435i = b;
        this.f2436j = obj;
        this.f2437k = obj2;
        this.f2438l = obj3;
    }
}

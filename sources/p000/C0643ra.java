package p000;

import android.app.RemoteAction;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.textclassifier.TextClassification;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: ra */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0643ra implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f30191i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f30192j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f30193k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f30194l;

    public /* synthetic */ C0643ra(hm1 hm1Var, bd9 bd9Var, p34 p34Var, xy7 xy7Var) {
        this.f30191i = (byte) 12;
        this.f30192j = hm1Var;
        this.f30193k = p34Var;
        this.f30194l = xy7Var;
    }

    /* JADX INFO: renamed from: a */
    private final Object m9217a(Object obj) {
        ur8 ur8Var = (ur8) this.f30192j;
        Context context = (Context) this.f30193k;
        is8 is8Var = (is8) this.f30194l;
        jn1 jn1Var = (jn1) obj;
        List list = ur8Var.f36059a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            tr8 tr8Var = (tr8) list.get(i);
            if (tr8Var instanceof cs8) {
                cs8 cs8Var = (cs8) tr8Var;
                jn1.m5768b(jn1Var, new C0928z(cs8Var, (byte) 17), cs8Var.f5058c != 0 ? new bh1(-1930700965, true, new bs8(cs8Var, (byte) 2)) : null, new ee1(cs8Var, is8Var, (byte) 5), 6);
            } else if (tr8Var instanceof js8) {
                if (Build.VERSION.SDK_INT >= 28) {
                    js8 js8Var = (js8) tr8Var;
                    if (context != null) {
                        int i2 = js8Var.f16748c;
                        TextClassification textClassification = js8Var.f16747b;
                        Drawable drawable = js8Var.f16749d;
                        if (i2 < 0) {
                            jn1.m5768b(jn1Var, new pt3(textClassification, (byte) 29), drawable != null ? new bh1(-1123224187, true, new bs8(drawable, (byte) 0)) : null, new my6(context, textClassification, (byte) 22), 6);
                        } else {
                            RemoteAction remoteAction = (RemoteAction) textClassification.getActions().get(i2);
                            jn1.m5768b(jn1Var, new as8(remoteAction, (byte) 0), drawable != null ? new bh1(1106162332, true, new bs8(drawable, (byte) 1)) : null, new mw7(remoteAction, (byte) 13), 6);
                        }
                    }
                }
            } else if (tr8Var instanceof hs8) {
                jn1Var.f16469a.add(ds7.f6620b);
            }
        }
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: e */
    private final Object m9218e(Object obj) throws C0760ug {
        u15 u15Var = (u15) this.f30192j;
        ad2 ad2Var = (ad2) this.f30193k;
        l36 l36Var = (l36) this.f30194l;
        k36 k36Var = (k36) obj;
        boolean zMo1151o0 = u15Var.mo1151o0();
        C0723tg c0723tg = ad2Var.f560w;
        float fM4813f = zMo1151o0 ? c0723tg.m10299c().m4813f(ad2Var.f560w.f33907e.getValue()) : c0723tg.f33908f.m4324h();
        boolean zMo1151o1 = u15Var.mo1151o0();
        if (Float.isNaN(fM4813f)) {
            throw new C0760ug(zMo1151o1, ad2Var.f563z, ad2Var.f560w.m10299c(), ad2Var.f560w.f33907e.getValue());
        }
        ce4 ce4Var = C0823w5.m11355R(ad2Var).f33822H;
        ce4 ce4Var2 = ce4.f4131j;
        bv5 bv5Var = bv5.f3295j;
        float f = (ce4Var == ce4Var2 && ad2Var.f562y == bv5Var) ? -1.0f : 1.0f;
        bv5 bv5Var2 = ad2Var.f562y;
        float f2 = bv5Var2 == bv5Var ? f * fM4813f : 0.0f;
        if (bv5Var2 != bv5.f3294i) {
            fM4813f = 0.0f;
        }
        k36Var.f17233i = true;
        k36Var.m6007f(l36Var, j15.m5435C(f2), j15.m5435C(fM4813f), 0.0f);
        k36Var.f17233i = false;
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: h */
    private final Object m9219h(Object obj) {
        cc8 cc8Var = (cc8) this.f30192j;
        fd2 fd2Var = (fd2) this.f30193k;
        bv5 bv5Var = (bv5) this.f30194l;
        long jM7696h = nq5.m7696h(fd2Var.f9226V ? -1.0f : 1.0f, ((zb2) obj).f43106a);
        dd2 dd2Var = ed2.f7532a;
        cc8Var.f4079a.m2332a(Float.intBitsToFloat((int) (bv5Var == bv5.f3294i ? jM7696h & 4294967295L : jM7696h >> 32)));
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: i */
    private final Object m9220i(Object obj) {
        boolean zBooleanValue;
        zz2 zz2Var = (zz2) this.f30192j;
        mz2 mz2Var = (mz2) this.f30193k;
        y73 y73Var = (y73) this.f30194l;
        zz2 zz2Var2 = (zz2) obj;
        if (z14.m12812k(zz2Var2, zz2Var)) {
            zBooleanValue = false;
        } else {
            if (z14.m12812k(zz2Var2, mz2Var.f23029c)) {
                fr2.m3619r("Focus search landed at the root.");
                return null;
            }
            zBooleanValue = ((Boolean) y73Var.mo37c(zz2Var2)).booleanValue();
        }
        return Boolean.valueOf(zBooleanValue);
    }

    /* JADX INFO: renamed from: j */
    private final Object m9221j(Object obj) {
        e53 e53Var = (e53) this.f30192j;
        ef5 ef5Var = (ef5) this.f30193k;
        ef5 ef5Var2 = (ef5) this.f30194l;
        sn4 sn4Var = (sn4) obj;
        sn4Var.getClass();
        ef5Var.setValue(Boolean.TRUE);
        e53Var.m2768t(true);
        return new c53(sn4Var, e53Var, ef5Var, ef5Var2, (byte) 0);
    }

    /* JADX INFO: renamed from: k */
    private final Object m9222k(Object obj) {
        se7 se7Var = (se7) this.f30192j;
        ef5 ef5Var = (ef5) this.f30193k;
        ef5 ef5Var2 = (ef5) this.f30194l;
        sn4 sn4Var = (sn4) obj;
        sn4Var.getClass();
        j39 j39VarM9709c = ((sa6) se7Var.f32186i.getValue()).m9709c();
        ox5 ox5Var = null;
        ox5 ox5Var2 = j39VarM9709c != null ? new ox5(j39VarM9709c.f15652b, j39VarM9709c.f15651a) : null;
        if (((ox5) ef5Var.getValue()) != null && !z14.m12812k((ox5) ef5Var.getValue(), ox5Var2)) {
            ox5Var = ox5Var2;
        }
        ef5Var2.setValue(ox5Var);
        return new om0(sn4Var, se7Var, ef5Var, (byte) 1);
    }

    /* JADX INFO: renamed from: n */
    private final Object m9223n(Object obj) {
        String str = (String) this.f30192j;
        i80 i80Var = (i80) this.f30193k;
        ef5 ef5Var = (ef5) this.f30194l;
        ((sn4) obj).getClass();
        if (!((Boolean) ef5Var.getValue()).booleanValue() && !nl8.m7654p0(str) && (i80Var.f14042B.f32186i.getValue() instanceof e80)) {
            if (i80Var.f14054y == null) {
                xf8 xf8Var = i80Var.f14047r;
                if (xf8Var != null) {
                    xf8Var.mo895i(null);
                }
                i80Var.f14047r = null;
            } else if (i80Var.f14046q) {
                i80Var.m4911l();
            }
        }
        return new ja0((byte) 1);
    }

    /* JADX INFO: renamed from: q */
    private final Object m9224q(Object obj) {
        Object next;
        List list = (List) this.f30192j;
        ef5 ef5Var = (ef5) this.f30193k;
        ef5 ef5Var2 = (ef5) this.f30194l;
        String str = (String) obj;
        str.getClass();
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!z14.m12812k(((C0568pa) next).f26978a, str));
        C0568pa c0568pa = (C0568pa) next;
        if (c0568pa != null) {
            ds7.m2486e(ef5Var, ef5Var2, c0568pa);
        }
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: r */
    private final Object m9225r(Object obj) {
        ae6 ae6Var = (ae6) this.f30192j;
        ef5 ef5Var = (ef5) this.f30193k;
        ef5 ef5Var2 = (ef5) this.f30194l;
        List list = (List) obj;
        list.getClass();
        if (list.size() == 1) {
            ds7.m2486e(ef5Var, ef5Var2, (C0568pa) xb1.m12058i0(list));
        } else if (ae6Var.m268d()) {
            ef5Var.setValue(list);
        }
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: t */
    private final Object m9226t(Object obj) {
        boolean z;
        se7 se7Var = (se7) this.f30192j;
        eh6 eh6Var = (eh6) this.f30193k;
        ef5 ef5Var = (ef5) this.f30194l;
        float fFloatValue = ((Float) obj).floatValue();
        mg8 mg8Var = se7Var.f32186i;
        sa6 sa6Var = (sa6) mg8Var.getValue();
        Long lM2897a = eh6Var.m2897a(sa6Var);
        if (lM2897a != null) {
            eh6Var.m2902f(lM2897a.longValue(), (long) (nv4.m7751j(fFloatValue, 0.0f, 1.0f) * sa6Var.f32013g));
            ch6 ch6VarM2898b = eh6Var.m2898b(lM2897a.longValue(), (sa6) mg8Var.getValue());
            if (ch6VarM2898b != null) {
                ((y73) ef5Var.getValue()).mo37c(Long.valueOf(ch6VarM2898b.f4318b));
            }
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v153 */
    /* JADX WARN: Type inference failed for: r0v154 */
    /* JADX WARN: Type inference failed for: r11v13, types: [long] */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6, types: [long] */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r3v7, types: [ef5] */
    /* JADX WARN: Type inference failed for: r6v30, types: [ef5] */
    /* JADX WARN: Type inference failed for: r6v57, types: [de8] */
    /* JADX WARN: Type inference failed for: r8v49, types: [long] */
    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) throws Throwable {
        long jFloatToRawIntBits;
        long jM10734h;
        nd2 vl8Var;
        long j;
        ?? r15;
        boolean z;
        float f;
        float f2;
        byte b = this.f30191i;
        float f3 = 1.0f;
        float f4 = 0.0f;
        int i = 1;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f30194l;
        Object obj3 = this.f30193k;
        Object obj4 = this.f30192j;
        switch (b) {
            case 0:
                List list = (List) obj4;
                mi4 mi4Var = (mi4) obj;
                mi4Var.getClass();
                mi4.m7188S(mi4Var, "heading", ld0.f19571f, 2);
                mi4Var.m7191T(list.size(), new C0236ga(new C0938z9((byte) 1), list, (byte) 1), new C0791va(list, (byte) 0), new bh1(2039820996, true, new C0828wa(list, (bz0) obj3, (y73) obj2, (byte) 0)));
                return dc9Var;
            case 1:
                ak9 ak9Var = (ak9) obj4;
                te4 te4Var = (te4) obj3;
                ak9 ak9Var2 = (ak9) obj2;
                x61 x61VarM7923v = ((md2) obj).mo194y0().m7923v();
                if (ak9Var.f8226j.getVisibility() != 8) {
                    ak9Var.f8223G = true;
                    ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj = te4Var.f33853v;
                    ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj2 = viewTreeObserverOnGlobalLayoutListenerC0429lj != null ? viewTreeObserverOnGlobalLayoutListenerC0429lj : null;
                    if (viewTreeObserverOnGlobalLayoutListenerC0429lj2 != null) {
                        Canvas canvasM10714b = AbstractC0762ui.m10714b(x61VarM7923v);
                        viewTreeObserverOnGlobalLayoutListenerC0429lj2.getAndroidViewsHandler$ui().getClass();
                        ak9Var2.draw(canvasM10714b);
                    }
                    ak9Var.f8223G = false;
                }
                return dc9Var;
            case 2:
                o20 o20Var = (o20) obj4;
                w73 w73Var = (w73) obj3;
                w73 w73Var2 = (w73) obj2;
                mi4 mi4Var2 = (mi4) obj;
                mi4Var2.getClass();
                mi4.m7188S(mi4Var2, "heading", C0860x5.f39737c, 2);
                List list2 = o20Var.f24712f;
                String str = o20Var.f24721o;
                mi4Var2.m7191T(list2.size(), new C0236ga(new C0099cm((byte) 15), list2, (byte) 7), new C0791va(list2, (byte) 3), new bh1(802480018, true, new t10(list2, (byte) 0)));
                if (o20Var.f24713g || (!o20Var.f24714h && str == null)) {
                    mi4.m7188S(mi4Var2, "loading", C0860x5.f39738d, 2);
                } else if (str != null) {
                    mi4.m7188S(mi4Var2, "error", new bh1(186521992, true, new C0821w3(o20Var, w73Var, (byte) 6)), 2);
                } else if (o20Var.f24712f.isEmpty()) {
                    mi4.m7188S(mi4Var2, "empty", C0860x5.f39739e, 2);
                } else if (o20Var.f24715i != null) {
                    mi4.m7188S(mi4Var2, "more", new bh1(597271178, true, new C0756uc(w73Var2, (byte) 2)), 2);
                }
                return dc9Var;
            case 3:
                yi4 yi4Var = (yi4) obj3;
                ?? r3 = (ef5) obj2;
                String str2 = (String) obj;
                str2.getClass();
                if (!z14.m12812k(nl8.m7639L0(str2).toString(), (String) obj4)) {
                    d65 d65Var = yi4.f41911y;
                    yi4Var.m12648l(0, 0);
                }
                r3.setValue(str2);
                return dc9Var;
            case 4:
                yi4 yi4Var2 = (yi4) obj4;
                m83 m83Var = (m83) obj3;
                ef5 ef5Var = (ef5) obj2;
                String str3 = (String) obj;
                str3.getClass();
                if (!z14.m12812k((String) ef5Var.getValue(), str3)) {
                    d65 d65Var2 = yi4.f41911y;
                    yi4Var2.m12648l(0, 0);
                }
                ef5Var.setValue(str3);
                m83Var.mo5o(str3, Boolean.FALSE);
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                final gy5 gy5Var = (gy5) obj2;
                u41 u41Var = (u41) obj;
                u41Var.getClass();
                final sw8 sw8VarM13149a = zw8.m13149a((zw8) obj4, "lane ", new lx8(bc1.m1005c(0.025f, jo7.m5801h(4290885788L)), qu4.m8959o(56), null, null, (q03) obj3, qu4.m8959o(-3), null, null, 0, 0, 0L, null, 16777052), 0L, null, null, 1012);
                int i2 = (int) (sw8VarM13149a.f32984c >> 32);
                if (i2 < 1) {
                    i2 = 1;
                }
                final float f5 = i2;
                final float fMo184b = u41Var.mo184b() * 76.0f;
                float fIntBitsToFloat = (float) ((((double) Float.intBitsToFloat((int) (u41Var.f35073i.mo4499h() & 4294967295L))) * 0.1908089953765448d) + (((double) Float.intBitsToFloat((int) (u41Var.f35073i.mo4499h() >> 32))) * 0.981627183447664d));
                float fIntBitsToFloat2 = (float) ((((double) Float.intBitsToFloat((int) (u41Var.f35073i.mo4499h() >> 32))) * 0.1908089953765448d) + (((double) Float.intBitsToFloat((int) (u41Var.f35073i.mo4499h() & 4294967295L))) * 0.981627183447664d));
                final float fIntBitsToFloat3 = (Float.intBitsToFloat((int) (u41Var.f35073i.mo4499h() >> 32)) - fIntBitsToFloat) / 2.0f;
                final float f6 = fIntBitsToFloat3 + fIntBitsToFloat;
                float fIntBitsToFloat4 = (Float.intBitsToFloat((int) (u41Var.f35073i.mo4499h() & 4294967295L)) - fIntBitsToFloat2) / 2.0f;
                final int iFloor = ((int) Math.floor(fIntBitsToFloat4 / fMo184b)) - 1;
                final int iCeil = ((int) Math.ceil((fIntBitsToFloat4 + fIntBitsToFloat2) / fMo184b)) + 1;
                return u41Var.m10604c(new y73() { // from class: gq0
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r11v0 */
                    /* JADX WARN: Type inference failed for: r11v1 */
                    /* JADX WARN: Type inference failed for: r1v0, types: [gy5] */
                    /* JADX WARN: Type inference failed for: r1v1 */
                    @Override // p000.y73
                    /* JADX INFO: renamed from: c */
                    public final Object mo37c(Object obj5) throws Throwable {
                        oa1 oa1Var;
                        oa1 oa1Var2;
                        oa1 oa1Var3;
                        long j2;
                        gq0 gq0Var = this;
                        oa1 oa1Var4 = gy5Var;
                        float f7 = fMo184b;
                        sw8 sw8Var = sw8VarM13149a;
                        md2 md2Var = (md2) obj5;
                        md2Var.getClass();
                        long j3 = 32;
                        byte b2 = 32;
                        float fIntBitsToFloat5 = Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32));
                        float fIntBitsToFloat6 = Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L));
                        oa1 oa1VarMo194y0 = md2Var.mo194y0();
                        long jM7889E = oa1VarMo194y0.m7889E();
                        oa1VarMo194y0.m7923v().mo9341i();
                        try {
                            try {
                                ((ct7) oa1VarMo194y0.f25076j).m2114d(0.0f, 0.0f, fIntBitsToFloat5, fIntBitsToFloat6, 1);
                                long jMo7154K0 = md2Var.mo7154K0();
                                oa1 oa1VarMo194y1 = md2Var.mo194y0();
                                long jM7889E2 = oa1VarMo194y1.m7889E();
                                oa1VarMo194y1.m7923v().mo9341i();
                                try {
                                    ((ct7) oa1VarMo194y1.f25076j).m2127t(-11.0f, jMo7154K0);
                                    float fM4324h = oa1Var4.m4324h();
                                    float f8 = f5;
                                    float f9 = fM4324h * f8;
                                    int i3 = iFloor;
                                    int i4 = iCeil;
                                    if (i3 <= i4) {
                                        while (true) {
                                            float f10 = i3 * f7;
                                            try {
                                                byte b3 = b2;
                                                oa1Var3 = oa1VarMo194y1;
                                                try {
                                                    float fIntBitsToFloat7 = Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L));
                                                    if (fIntBitsToFloat7 < 1.0f) {
                                                        fIntBitsToFloat7 = 1.0f;
                                                    }
                                                    float fM7751j = 1.0f - (nv4.m7751j(f10 / fIntBitsToFloat7, 0.0f, 1.0f) * 0.9f);
                                                    float f11 = f9;
                                                    float f12 = (fIntBitsToFloat3 - (2.0f * f8)) + (i3 % 2 != 0 ? (0.5f * f8) - f11 : f11);
                                                    while (f12 < f6 + f8) {
                                                        float f13 = f12;
                                                        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(f12)) << (b3 == true ? 1L : 0L)) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L);
                                                        oa1 oa1Var5 = oa1VarMo194y0;
                                                        long j4 = jM7889E;
                                                        int i5 = i3;
                                                        float f14 = f7;
                                                        int i6 = i4;
                                                        float f15 = fM7751j;
                                                        try {
                                                            rq4.m9394l(md2Var, sw8Var, 0L, jFloatToRawIntBits2, f15, 242);
                                                            oa1VarMo194y0 = oa1Var5;
                                                            f12 = f13 + f8;
                                                            i3 = i5;
                                                            jM7889E = j4;
                                                            gq0Var = this;
                                                            fM7751j = f15;
                                                            i4 = i6;
                                                            f7 = f14;
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            oa1Var = oa1Var3;
                                                            oa1Var.m7923v().mo9349q();
                                                            oa1Var.m7907Y(jM7889E2);
                                                            throw th;
                                                        }
                                                    }
                                                    float f16 = f7;
                                                    oa1Var2 = oa1VarMo194y0;
                                                    j2 = jM7889E;
                                                    int i7 = i3;
                                                    int i8 = i4;
                                                    if (i7 == i8) {
                                                        break;
                                                    }
                                                    i3 = i7 + 1;
                                                    gq0Var = this;
                                                    oa1VarMo194y0 = oa1Var2;
                                                    i4 = i8;
                                                    jM7889E = j2;
                                                    oa1VarMo194y1 = oa1Var3;
                                                    f9 = f11;
                                                    f7 = f16;
                                                    b2 = b3 == true ? 1 : 0;
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    oa1Var = oa1Var3;
                                                    oa1Var.m7923v().mo9349q();
                                                    oa1Var.m7907Y(jM7889E2);
                                                    throw th;
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                oa1Var3 = oa1VarMo194y1;
                                            }
                                        }
                                    } else {
                                        oa1Var2 = oa1VarMo194y0;
                                        oa1Var3 = oa1VarMo194y1;
                                        j2 = jM7889E;
                                    }
                                    oa1Var3.m7923v().mo9349q();
                                    oa1Var3.m7907Y(jM7889E2);
                                    ov6.m8194v(oa1Var2, j2);
                                    return dc9.f5870a;
                                } catch (Throwable th4) {
                                    th = th4;
                                    oa1Var = oa1VarMo194y1;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                oa1Var4 = oa1VarMo194y0;
                                j3 = jM7889E;
                                ov6.m8194v(oa1Var4, j3);
                                throw th;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            ov6.m8194v(oa1Var4, j3);
                            throw th;
                        }
                    }
                });
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                final ChoreographerFrameCallbackC0539oi choreographerFrameCallbackC0539oi = (ChoreographerFrameCallbackC0539oi) obj4;
                Float f7 = (Float) obj3;
                ep8 ep8Var = (ep8) obj2;
                nt6 nt6Var = (nt6) obj;
                long jM2003J = cp4.m2003J(nt6Var, false);
                final double dIntBitsToFloat = (((double) Float.intBitsToFloat((int) (jM2003J >> 32))) * ((double) f7.floatValue())) / ((double) ((int) (ep8Var.f8176m.f9783G >> 32)));
                final double dIntBitsToFloat2 = (((double) Float.intBitsToFloat((int) (jM2003J & 4294967295L))) * ((double) f7.floatValue())) / ((double) ((int) (ep8Var.f8176m.f9783G & 4294967295L)));
                choreographerFrameCallbackC0539oi.getClass();
                choreographerFrameCallbackC0539oi.m8022h(new w73() { // from class: ki
                    @Override // p000.w73
                    /* JADX INFO: renamed from: b */
                    public final Object mo240b() {
                        choreographerFrameCallbackC0539oi.f25431s.m8148d(dIntBitsToFloat, dIntBitsToFloat2, 1.0d, 1.0d);
                        return dc9.f5870a;
                    }
                });
                choreographerFrameCallbackC0539oi.m8023i();
                nt6Var.m7707a();
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                y73 y73Var = (y73) obj2;
                ef5 ef5Var2 = (ef5) obj3;
                bw8 bw8Var = (bw8) obj;
                ((ef5) obj4).setValue(bw8Var);
                boolean zM12812k = z14.m12812k((String) ef5Var2.getValue(), bw8Var.f3361a.f32825j);
                C0699st c0699st = bw8Var.f3361a;
                ef5Var2.setValue(c0699st.f32825j);
                if (!zM12812k) {
                    y73Var.mo37c(c0699st.f32825j);
                }
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                e65.m2776G((zo1) obj4, null, null, new C0594q((uz2) obj, (ef5) obj3, (o09) obj2, null, (byte) 20), 3);
                return dc9Var;
            case 9:
                m38.m7087e((o38) obj, (String) obj4, new C0058bh((zo1) obj3, (o09) obj2, (byte) 25));
                return dc9Var;
            case 10:
                jt7 jt7Var = (jt7) obj3;
                o01 o01Var = (o01) obj2;
                md2 md2Var = (md2) obj;
                fm8 fm8Var = (fm8) ((dc1) obj4).f5824j;
                fm8Var.getClass();
                float fFloatValue = Float.valueOf(fm8Var.f9616i).floatValue();
                float f8 = fFloatValue < 0.0f ? 0.0f : fFloatValue;
                float f9 = f8 / 2.0f;
                float f10 = f8 * 2.0f;
                float fMin = Math.min(Math.abs(jt7Var.m5881b()), Math.abs(jt7Var.m5880a()));
                float f11 = jt7Var.f16770a;
                float f12 = jt7Var.f16771b;
                boolean z2 = f10 > fMin;
                long j2 = jt7Var.f16774e;
                vl8 vl8Var2 = new vl8(f8, 0.0f, 0, 0, null, 30);
                if (z2) {
                    md2.m7145V(md2Var, o01Var, (((long) Float.floatToRawIntBits(f11)) << 32) | (((long) Float.floatToRawIntBits(f12)) & 4294967295L), (((long) Float.floatToRawIntBits(jt7Var.m5881b())) << 32) | (((long) Float.floatToRawIntBits(jt7Var.m5880a())) & 4294967295L), j2, 0.0f, null, null, 0, 240);
                } else if (Float.intBitsToFloat((int) (j2 >> 32)) < f9) {
                    float f13 = f11 + f8;
                    float f14 = f12 + f8;
                    float f15 = jt7Var.f16772c - f8;
                    float f16 = jt7Var.f16773d - f8;
                    oa1 oa1VarMo194y0 = md2Var.mo194y0();
                    long jM7889E = oa1VarMo194y0.m7889E();
                    oa1VarMo194y0.m7923v().mo9341i();
                    try {
                        ((ct7) oa1VarMo194y0.f25076j).m2114d(f13, f14, f15, f16, 0);
                        md2.m7145V(md2Var, o01Var, (((long) Float.floatToRawIntBits(f11)) << 32) | (((long) Float.floatToRawIntBits(f12)) & 4294967295L), (((long) Float.floatToRawIntBits(jt7Var.m5881b())) << 32) | (((long) Float.floatToRawIntBits(jt7Var.m5880a())) & 4294967295L), j2, 0.0f, null, null, 0, 240);
                    } finally {
                        ov6.m8194v(oa1VarMo194y0, jM7889E);
                    }
                } else {
                    md2.m7145V(md2Var, o01Var, (((long) Float.floatToRawIntBits(f11 + f9)) << 32) | (((long) Float.floatToRawIntBits(f12 + f9)) & 4294967295L), (((long) Float.floatToRawIntBits(jt7Var.m5881b() - f8)) << 32) | (((long) Float.floatToRawIntBits(jt7Var.m5880a() - f8)) & 4294967295L), r00.m9088g0(f9, j2), 0.0f, vl8Var2, null, 0, 208);
                }
                return dc9Var;
            case 11:
                uj7 uj7Var = (uj7) obj3;
                float f17 = uj7Var.f35800b;
                float f18 = uj7Var.f35802d;
                float f19 = uj7Var.f35799a;
                float f20 = uj7Var.f35801c;
                o01 o01Var2 = (o01) obj2;
                md2 md2Var2 = (md2) obj;
                fm8 fm8Var2 = (fm8) ((dc1) obj4).f5824j;
                fm8Var2.getClass();
                float fFloatValue2 = Float.valueOf(fm8Var2.f9616i).floatValue();
                float f21 = fFloatValue2 < 0.0f ? 0.0f : fFloatValue2;
                if (f21 * 2.0f > Math.min(Math.abs(f20 - f19), Math.abs(f18 - f17))) {
                    jM10734h = uj7Var.m10734h();
                    jFloatToRawIntBits = uj7Var.m10733g();
                    vl8Var = uu2.f36135a;
                } else {
                    float f22 = f21 / 2.0f;
                    long jFloatToRawIntBits2 = Float.floatToRawIntBits(f19 + f22);
                    long jFloatToRawIntBits3 = ((long) Float.floatToRawIntBits(f22 + f17)) & 4294967295L;
                    jFloatToRawIntBits = (((long) Float.floatToRawIntBits((f18 - f17) - f21)) & 4294967295L) | (((long) Float.floatToRawIntBits((f20 - f19) - f21)) << 32);
                    jM10734h = jFloatToRawIntBits3 | (jFloatToRawIntBits2 << 32);
                    vl8Var = new vl8(f21, 0.0f, 0, 0, null, 30);
                }
                md2.m7144Q0(md2Var2, o01Var2, jM10734h, jFloatToRawIntBits, 0.0f, vl8Var, null, 0, 104);
                return dc9Var;
            case 12:
                hm1 hm1Var = (hm1) obj4;
                p34 p34Var = (p34) obj3;
                xy7 xy7Var = (xy7) obj2;
                float fFloatValue3 = ((Float) obj).floatValue();
                float f23 = hm1Var.f13001y ? 1.0f : -1.0f;
                zy7 zy7Var = hm1Var.f13000x;
                long jM13171f = zy7Var.m13171f(zy7Var.m13174i(f23 * fFloatValue3));
                zy7 zy7Var2 = xy7Var.f41067a;
                float fM13173h = zy7Var.m13173h(zy7Var.m13171f(zy7Var2.m13169d(zy7Var2.f44116k, jM13171f, 1))) * f23;
                if (Math.abs(fM13173h) < Math.abs(fFloatValue3)) {
                    p34Var.mo895i(e72.m2807a("Scroll animation cancelled because scroll was not consumed (" + fM13173h + " < " + fFloatValue3 + ")", null));
                }
                return dc9Var;
            case 13:
                sj4 sj4Var = (sj4) obj4;
                long j3 = ((bw8) obj3).f3362b;
                wq5 wq5Var = (wq5) obj2;
                md2 md2Var3 = (md2) obj;
                tw8 tw8VarM9871d = sj4Var.m9871d();
                if (tw8VarM9871d != null) {
                    x61 x61VarM7923v2 = md2Var3.mo194y0().m7923v();
                    long j4 = ((dx8) sj4Var.f32445A.getValue()).f6870a;
                    long j5 = ((dx8) sj4Var.f32446B.getValue()).f6870a;
                    sw8 sw8Var = tw8VarM9871d.f34799a;
                    C0617qm c0617qm = sj4Var.f32471y;
                    long j6 = sj4Var.f32472z;
                    if (!dx8.m2611d(j4)) {
                        c0617qm.m8759j(j6);
                        int iMo10783l = wq5Var.mo10783l(dx8.m2614g(j4));
                        int iMo10783l2 = wq5Var.mo10783l(dx8.m2613f(j4));
                        if (iMo10783l != iMo10783l2) {
                            x61VarM7923v2.mo9337e(sw8Var.m9958k(iMo10783l, iMo10783l2), c0617qm);
                        }
                    } else if (!dx8.m2611d(j5)) {
                        long jM7014c = sw8Var.f32982a.f31252b.m7014c();
                        bc1 bc1Var = jM7014c != 16 ? new bc1(jM7014c) : null;
                        long j7 = bc1Var != null ? bc1Var.f2457a : bc1.f2448b;
                        c0617qm.m8759j(bc1.m1005c(bc1.m1006d(j7) * 0.2f, j7));
                        int iMo10783l3 = wq5Var.mo10783l(dx8.m2614g(j5));
                        int iMo10783l4 = wq5Var.mo10783l(dx8.m2613f(j5));
                        if (iMo10783l3 != iMo10783l4) {
                            x61VarM7923v2.mo9337e(sw8Var.m9958k(iMo10783l3, iMo10783l4), c0617qm);
                        }
                    } else if (!dx8.m2611d(j3)) {
                        c0617qm.m8759j(j6);
                        int iMo10783l5 = wq5Var.mo10783l(dx8.m2614g(j3));
                        int iMo10783l6 = wq5Var.mo10783l(dx8.m2613f(j3));
                        if (iMo10783l5 != iMo10783l6) {
                            x61VarM7923v2.mo9337e(sw8Var.m9958k(iMo10783l5, iMo10783l6), c0617qm);
                        }
                    }
                    lq4.m6958s(x61VarM7923v2, sw8Var);
                }
                return dc9Var;
            case 14:
                uj7 uj7Var2 = (uj7) obj4;
                float f24 = uj7Var2.f35800b;
                float f25 = uj7Var2.f35801c;
                jg8 jg8Var = (jg8) obj2;
                md2 md2Var4 = (md2) obj;
                md2Var4.getClass();
                long jM1005c = bc1.m1005c(((Number) ((jg8) obj3).getValue()).floatValue(), bc1.f2448b);
                long j8 = bc1.f2451e;
                float fMo859r0 = md2Var4.mo859r0(1.0f);
                C0951zm c0951zmM1818a = AbstractC0100cn.m1818a();
                float fIntBitsToFloat5 = Float.intBitsToFloat((int) (md2Var4.mo7155h() >> 32));
                float fIntBitsToFloat6 = Float.intBitsToFloat((int) (md2Var4.mo7155h() & 4294967295L));
                if (Float.isNaN(fIntBitsToFloat5) || Float.isNaN(fIntBitsToFloat6)) {
                    AbstractC0100cn.m1819b("Invalid rectangle, make sure no value is NaN");
                }
                RectF rectF = c0951zmM1818a.f43577b;
                if (rectF == null) {
                    rectF = new RectF();
                    c0951zmM1818a.f43577b = rectF;
                }
                rectF.set(0.0f, 0.0f, fIntBitsToFloat5, fIntBitsToFloat6);
                Path path = c0951zmM1818a.f43576a;
                RectF rectF2 = c0951zmM1818a.f43577b;
                rectF2.getClass();
                path.addRect(rectF2, Path.Direction.CCW);
                C0951zm.m13050b(c0951zmM1818a, uj7Var2);
                c0951zmM1818a.m13060l(1);
                md2.m7147Z0(md2Var4, c0951zmM1818a, jM1005c, 0.0f, null, 60);
                md2.m7146Y(md2Var4, j8, uj7Var2.m10734h(), uj7Var2.m10733g(), 0.0f, new vl8(fMo859r0, 0.0f, 0, 0, null, 30), null, 104);
                float f26 = uj7Var2.f35799a;
                float f27 = (f25 - f26) / 3.0f;
                float f28 = uj7Var2.f35802d;
                float f29 = (f28 - f24) / 3.0f;
                long jM1005c2 = bc1.m1005c(((Number) jg8Var.getValue()).floatValue() * 0.5f, j8);
                if (((Number) jg8Var.getValue()).floatValue() > 0.0f) {
                    float f30 = f26 + f27;
                    j = 4294967295L;
                    r15 = ' ';
                    md2.m7139F0(md2Var4, jM1005c2, (((long) Float.floatToRawIntBits(f30)) << 32) | (((long) Float.floatToRawIntBits(f24)) & 4294967295L), (((long) Float.floatToRawIntBits(f30)) << 32) | (((long) Float.floatToRawIntBits(f28)) & 4294967295L), fMo859r0, 0, 496);
                    float f31 = (f27 * 2.0f) + f26;
                    md2.m7139F0(md2Var4, jM1005c2, (((long) Float.floatToRawIntBits(f31)) << 32) | (((long) Float.floatToRawIntBits(f24)) & 4294967295L), (((long) Float.floatToRawIntBits(f31)) << 32) | (((long) Float.floatToRawIntBits(f28)) & 4294967295L), fMo859r0, 0, 496);
                    float f32 = f24 + f29;
                    md2.m7139F0(md2Var4, jM1005c2, (((long) Float.floatToRawIntBits(f26)) << 32) | (((long) Float.floatToRawIntBits(f32)) & 4294967295L), (((long) Float.floatToRawIntBits(f25)) << 32) | (((long) Float.floatToRawIntBits(f32)) & 4294967295L), fMo859r0, 0, 496);
                    float f33 = (f29 * 2.0f) + f24;
                    md2.m7139F0(md2Var4, jM1005c2, (((long) Float.floatToRawIntBits(f26)) << 32) | (((long) Float.floatToRawIntBits(f33)) & 4294967295L), (((long) Float.floatToRawIntBits(f25)) << 32) | (((long) Float.floatToRawIntBits(f33)) & 4294967295L), fMo859r0, 0, 496);
                } else {
                    j = 4294967295L;
                    r15 = ' ';
                }
                float fMo859r1 = md2Var4.mo859r0(6.0f);
                md2.m7150h0(md2Var4, j8, fMo859r1, uj7Var2.m10734h(), 0.0f, null, 120);
                md2.m7150h0(md2Var4, j8, fMo859r1, (((long) Float.floatToRawIntBits(f25)) << r15) | (((long) Float.floatToRawIntBits(f24)) & j), 0.0f, null, 120);
                md2.m7150h0(md2Var4, j8, fMo859r1, uj7Var2.m10730d(), 0.0f, null, 120);
                md2.m7150h0(md2Var4, j8, fMo859r1, uj7Var2.m10731e(), 0.0f, null, 120);
                float fMo859r2 = md2Var4.mo859r0(24.0f);
                float fMo859r3 = md2Var4.mo859r0(6.0f);
                float f34 = fMo859r2 / 2.0f;
                float f35 = fMo859r3 / 2.0f;
                md2.m7142N0(md2Var4, j8, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (uj7Var2.m10732f() >> r15)) - f34)) << r15) | (((long) Float.floatToRawIntBits(f24 - f35)) & j), (((long) Float.floatToRawIntBits(fMo859r2)) << r15) | (((long) Float.floatToRawIntBits(fMo859r3)) & j), 4812096202965778432L, null, 240);
                md2.m7142N0(md2Var4, j8, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (uj7Var2.m10732f() >> r15)) - f34)) << r15) | (((long) Float.floatToRawIntBits(f28 - f35)) & j), (((long) Float.floatToRawIntBits(fMo859r2)) << r15) | (((long) Float.floatToRawIntBits(fMo859r3)) & j), 4812096202965778432L, null, 240);
                md2.m7142N0(md2Var4, j8, (((long) Float.floatToRawIntBits(f26 - f35)) << r15) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (uj7Var2.m10732f() & j)) - f34)) & j), (((long) Float.floatToRawIntBits(fMo859r3)) << r15) | (((long) Float.floatToRawIntBits(fMo859r2)) & j), 4812096202965778432L, null, 240);
                md2.m7142N0(md2Var4, j8, (((long) Float.floatToRawIntBits(f25 - f35)) << r15) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (uj7Var2.m10732f() & j)) - f34)) & j), (((long) Float.floatToRawIntBits(fMo859r3)) << r15) | (((long) Float.floatToRawIntBits(fMo859r2)) & j), 4812096202965778432L, null, 240);
                return dc9Var;
            case 15:
                zj7 zj7Var = (zj7) obj4;
                C0144dt c0144dt = (C0144dt) obj;
                float fFloatValue4 = ((Number) c0144dt.f6650e.getValue()).floatValue() - zj7Var.f43474i;
                float fMo4360a = ((iy7) obj3).mo4360a(fFloatValue4);
                zj7Var.f43474i = ((Number) c0144dt.f6650e.getValue()).floatValue();
                ((zj7) obj2).f43474i = ((Number) c0144dt.f6646a.f19431b.mo37c(c0144dt.f6651f)).floatValue();
                if (Math.abs(fFloatValue4 - fMo4360a) > 0.5f) {
                    c0144dt.m2508a();
                }
                return dc9Var;
            case 16:
                return m9217a(obj);
            case 17:
                ?? r6 = (de8) obj4;
                bi5 bi5Var = (bi5) obj3;
                r6.add(bi5Var);
                return new C0882xr((n82) obj2, bi5Var, r6);
            case 18:
                lb2 lb2Var = (lb2) obj4;
                rb2 rb2Var = (rb2) obj3;
                xj7 xj7Var = (xj7) obj2;
                rb2 rb2Var2 = (rb2) obj;
                if (!rb2Var2.f23514v) {
                    return l89.f19406j;
                }
                if (rb2Var2.f30265y != null) {
                    sy3.m9965b("DragAndDropTarget self reference must be null at the start of a drag and drop session");
                }
                y73 y73Var2 = rb2Var2.f30263w;
                sb2 sb2Var = y73Var2 != null ? (sb2) y73Var2.mo37c(lb2Var) : null;
                rb2Var2.f30265y = sb2Var;
                boolean z3 = sb2Var != null;
                if (z3) {
                    ((ViewOnDragListenerC0912yk) C0823w5.m11356S(rb2Var).getDragAndDropManager()).f41975b.add(rb2Var2);
                }
                xj7Var.f40405i = xj7Var.f40405i || z3;
                return l89.f19405i;
            case 19:
                return m9218e(obj);
            case 20:
                return m9219h(obj);
            case 21:
                ((x92) obj).getClass();
                return new C0882xr((dp2) obj4, (ef5) obj3, (ef5) obj2, (byte) 3);
            case 22:
                return m9220i(obj);
            case 23:
                return m9221j(obj);
            case 24:
                return m9222k(obj);
            case 25:
                return m9223n(obj);
            case 26:
                return m9224q(obj);
            case 27:
                return m9225r(obj);
            case 28:
                return m9226t(obj);
            default:
                bk7 bk7Var = (bk7) obj4;
                vd3 vd3Var = (vd3) obj3;
                hy5 hy5Var = (hy5) obj2;
                long jLongValue = ((Long) obj).longValue();
                long j9 = bk7Var.f2804i;
                double d = 0.016666666666666666d;
                double d2 = j9 == 0 ? 0.016666666666666666d : (jLongValue - j9) / 1.0E9d;
                bk7Var.f2804i = jLongValue;
                if (vd3Var.f36882g) {
                    vd3Var.f36890o += nv4.m7750i(d2, 0.0d, 0.05d);
                    boolean z4 = false;
                    while (vd3Var.f36890o + 1.0E-9d >= d && vd3Var.f36882g) {
                        float f36 = vd3Var.f36877b;
                        float f37 = vd3Var.f36880e;
                        float f38 = vd3Var.f36884i - vd3Var.f36886k;
                        float f39 = vd3Var.f36885j - vd3Var.f36887l;
                        float f40 = vd3Var.f36888m;
                        vd3Var.f36888m = ov6.m8174b(f38, f40, 0.35f, f40);
                        float f41 = vd3Var.f36889n;
                        vd3Var.f36889n = ov6.m8174b(f39, f41, 0.35f, f41);
                        double d3 = d;
                        int iM7752k = vd3Var.f36883h ? nv4.m7752k((int) Math.ceil(((float) Math.hypot(f38, f39)) / Math.max(f36 * 0.2f, f3)), i, 12) : i;
                        int i3 = 0;
                        boolean z5 = false;
                        for (float[] fArr = vd3Var.f36876a.f15954a; i3 < fArr.length; fArr = fArr) {
                            if (vd3Var.f36891p < 900.0f) {
                                float f42 = fArr[i3 + 4] - f4;
                                float f43 = fArr[i3 + 5] - f4;
                                f = 0.001f;
                                float fHypot = (f37 * 0.001f) + ((float) Math.hypot(f42, f43));
                                float fMin2 = (f3 - (vd3Var.f36891p / 900.0f)) * (f3 - Math.min(f3, Math.abs(fHypot - ((vd3Var.f36891p * 0.9f) * f37)) / (26.0f * f37))) * 3.2f * f37;
                                int i4 = i3 + 2;
                                fArr[i4] = ((f42 / fHypot) * fMin2) + fArr[i4];
                                int i5 = i3 + 3;
                                fArr[i5] = ((f43 / fHypot) * fMin2) + fArr[i5];
                            } else {
                                f = 0.001f;
                            }
                            float f44 = vd3Var.f36884i;
                            float f45 = vd3Var.f36885j;
                            float f46 = vd3Var.f36883h ? f36 : f4;
                            g32 g32Var = vd3Var.f36878c;
                            float f47 = vd3Var.f36879d;
                            float f48 = vd3Var.f36888m;
                            float f49 = f3;
                            float f50 = vd3Var.f36889n;
                            float f51 = vd3Var.f36886k;
                            float f52 = vd3Var.f36887l;
                            int i6 = i3 + 2;
                            float f53 = fArr[i6];
                            int i7 = i3 + 3;
                            float f54 = fArr[i7];
                            float f55 = fArr[i3];
                            int i8 = i3 + 1;
                            float f56 = fArr[i8];
                            if (f46 > f4) {
                                f2 = f37;
                                int iM7752k2 = nv4.m7752k(iM7752k, 1, 12);
                                int i9 = 1;
                                while (i9 <= iM7752k2) {
                                    float f57 = i9;
                                    int i10 = i9;
                                    float f58 = iM7752k2;
                                    float f59 = f57 / f58;
                                    float f60 = f55 - (((f44 - f51) * f59) + f51);
                                    float f61 = f56 - (((f45 - f52) * f59) + f52);
                                    float f62 = f61 / g32Var.f10429e;
                                    float f63 = (f62 * f62) + (f60 * f60);
                                    if (f63 < f46 * f46) {
                                        float fSqrt = (f2 * f) + ((float) Math.sqrt(f63));
                                        float f64 = f49 - (fSqrt / f46);
                                        float f65 = (((g32Var.f10425a * f64) * f2) * f47) / f58;
                                        float f66 = (f60 / fSqrt) * f65 * g32Var.f10430f;
                                        float f67 = g32Var.f10428d;
                                        f54 = ((((f50 * f67) * f64) * f47) / f58) + ((f61 / fSqrt) * f65 * g32Var.f10431g) + f54;
                                        f53 = ((((f48 * f67) * f64) * f47) / f58) + f66 + f53;
                                    }
                                    i9 = i10 + 1;
                                }
                            } else {
                                f2 = f37;
                            }
                            int i11 = i3 + 4;
                            float f68 = fArr[i11] - f55;
                            float f69 = g32Var.f10426b;
                            float f70 = g32Var.f10427c;
                            float f71 = ((f68 * f69) + f53) * f70;
                            int i12 = i3 + 5;
                            float f72 = (((fArr[i12] - f56) * f69) + f54) * f70;
                            fArr[i3] = f55 + f71;
                            fArr[i8] = f56 + f72;
                            fArr[i6] = f71;
                            fArr[i7] = f72;
                            float fAbs = Math.abs(fArr[i8] - fArr[i12]) + Math.abs(fArr[i3] - fArr[i11]);
                            if (Math.abs(fArr[i7]) + Math.abs(fArr[i6]) > 0.02f * f2 || (!vd3Var.f36883h && fAbs > f2 * 0.05f)) {
                                z5 = true;
                            } else {
                                if (fAbs <= f2 * 0.05f) {
                                    fArr[i3] = fArr[i11];
                                    fArr[i8] = fArr[i12];
                                    fArr[i6] = f4;
                                    fArr[i7] = f4;
                                }
                                z5 = z5;
                            }
                            i3 += 7;
                            f4 = f4;
                            f3 = f49;
                            f37 = f2;
                            f36 = f36;
                        }
                        float f73 = f3;
                        float f74 = f4;
                        boolean z6 = z5;
                        vd3Var.f36886k = vd3Var.f36884i;
                        vd3Var.f36887l = vd3Var.f36885j;
                        vd3Var.f36888m *= 0.92f;
                        vd3Var.f36889n *= 0.92f;
                        float f75 = vd3Var.f36891p + 16.666666f;
                        vd3Var.f36891p = f75;
                        vd3Var.f36882g = z6 || f75 < 900.0f;
                        vd3Var.f36890o -= d3;
                        d = d3;
                        f4 = f74;
                        f3 = f73;
                        z4 = true;
                        i = 1;
                    }
                    z = z4;
                } else {
                    z = false;
                }
                if (z) {
                    hy5Var.m4728i(hy5Var.m4727h() + 1);
                }
                return dc9Var;
        }
    }

    public /* synthetic */ C0643ra(y73 y73Var, ef5 ef5Var, ef5 ef5Var2) {
        this.f30191i = (byte) 7;
        this.f30194l = y73Var;
        this.f30192j = ef5Var;
        this.f30193k = ef5Var2;
    }

    public /* synthetic */ C0643ra(zj7 zj7Var, iy7 iy7Var, zj7 zj7Var2, n02 n02Var) {
        this.f30191i = (byte) 15;
        this.f30192j = zj7Var;
        this.f30193k = iy7Var;
        this.f30194l = zj7Var2;
    }

    public /* synthetic */ C0643ra(Object obj, Object obj2, Object obj3, byte b) {
        this.f30191i = b;
        this.f30192j = obj;
        this.f30193k = obj2;
        this.f30194l = obj3;
    }
}

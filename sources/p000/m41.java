package p000;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import com.google.android.filament.Engine;
import com.google.android.filament.SwapChain;
import com.skiy.lane.internal.C0103N;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m41 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f20813i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f20814j;

    public /* synthetic */ m41(Object obj, byte b) {
        this.f20813i = b;
        this.f20814j = obj;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0194  */
    /* JADX WARN: Code duplicated, block: B:63:0x01e9  */
    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        ro0 ro0Var;
        final nd2 vl8Var;
        final long j;
        int i;
        yx0 yx0Var;
        boolean z;
        long j2;
        C0725ti c0725tiM10713a;
        a71 a71Var;
        oa1 oa1Var;
        float f;
        float f2;
        long jM7889E;
        switch (this.f20813i) {
            case 0:
                g31 g31Var = (g31) this.f20814j;
                Throwable th = (Throwable) obj;
                if (th != null && g31Var._closedCause == null) {
                    g31Var.mo1156a(th);
                }
                return dc9.f5870a;
            case 1:
                return obj == ((AbstractC0854x) this.f20814j) ? "(this Collection)" : String.valueOf(obj);
            case 2:
                a64 a64Var = (a64) this.f20814j;
                b54 b54Var = (b54) obj;
                b54Var.getClass();
                a64Var.mo145M(b54Var, (String) xb1.m12067r0(a64Var.f244i));
                return dc9.f5870a;
            case 3:
                o16 o16Var = (o16) this.f20814j;
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                Object key = entry.getKey();
                StringBuilder sb = new StringBuilder(key == o16Var ? "(this Map)" : String.valueOf(key));
                sb.append('=');
                Object value = entry.getValue();
                sb.append(value != o16Var ? String.valueOf(value) : "(this Map)");
                return sb.toString();
            case 4:
                C0120d4 c0120d4 = (C0120d4) this.f20814j;
                sn4 sn4Var = (sn4) obj;
                sn4Var.getClass();
                c0120d4.m2219u(true);
                return new C0710t3(sn4Var, c0120d4, (byte) 0);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                C0679s9 c0679s9 = (C0679s9) this.f20814j;
                c0679s9.f31804y.mo5o((sr8) obj, z14.m12822v(c0679s9, AbstractC0097ck.f4513b));
                return dc9.f5870a;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ue4 ue4Var = (ue4) this.f20814j;
                InterfaceC0870xf interfaceC0870xf = (InterfaceC0870xf) obj;
                dc9 dc9Var = dc9.f5870a;
                if (interfaceC0870xf.mo3188n() != Integer.MAX_VALUE) {
                    if (interfaceC0870xf.mo3182c().f35553b) {
                        interfaceC0870xf.mo3177I();
                    }
                    for (Map.Entry entry2 : interfaceC0870xf.mo3182c().f35560i.entrySet()) {
                        ue4Var.m10690a((AbstractC0685sf) entry2.getKey(), ((Number) entry2.getValue()).intValue(), interfaceC0870xf.mo3185e());
                    }
                    im5 im5Var = interfaceC0870xf.mo3185e().f14789E;
                    im5Var.getClass();
                    while (!im5Var.equals(ue4Var.f35552a.mo3185e())) {
                        for (AbstractC0685sf abstractC0685sf : ue4Var.m10691b(im5Var).keySet()) {
                            ue4Var.m10690a(abstractC0685sf, ue4Var.m10692c(im5Var, abstractC0685sf), im5Var);
                        }
                        im5Var = im5Var.f14789E;
                        im5Var.getClass();
                    }
                }
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                C0798vh c0798vh = (C0798vh) this.f20814j;
                C0471mo c0471mo = (C0471mo) obj;
                c0471mo.getClass();
                c0798vh.f37072c.m2906c(new C0673s3(0, c0471mo, C0471mo.class, "close", "close()V", 0, (byte) 8));
                return dc9.f5870a;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return Boolean.valueOf(((zz2) obj).m13187v1(((az2) this.f20814j).f1869a));
            case 9:
                vu4 vu4Var = (vu4) obj;
                ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj = ((C0208fj) this.f20814j).f9489x;
                if (viewTreeObserverOnGlobalLayoutListenerC0429lj.getInsetsListener().f29591o.m4727h() > 0) {
                    ce5 ce5Var = rn9.f30842a;
                    vu4Var.f37589i = true;
                    xu4 xu4Var = vu4Var.f37592l;
                    be4 be4VarMo5190x0 = xu4Var.mo5190x0();
                    if (p04.m8246b(vu4Var.f37590j, 9223372034707292159L)) {
                        vu4Var.f37590j = dz0.m2649d0(be4VarMo5190x0.mo643r(0L));
                        vu4Var.f37591k = be4VarMo5190x0.mo642k();
                    }
                    xu4Var.mo5149B0().f33829O.m12101b();
                    long jMo642k = be4VarMo5190x0.mo642k();
                    xe5 xe5Var = viewTreeObserverOnGlobalLayoutListenerC0429lj.getInsetsListener().f29590n;
                    int i2 = (int) (jMo642k >> 32);
                    int i3 = (int) (jMo642k & 4294967295L);
                    for (pn9 pn9Var : rn9.f30843b) {
                        Object objM12116g = xe5Var.m12116g(pn9Var);
                        objM12116g.getClass();
                        do9 do9Var = (do9) objM12116g;
                        rn9.m9370a(vu4Var, ((qn9) pn9Var).f29101c, do9Var.f6467h, i2, i3);
                        if (((Boolean) do9Var.f6461b.getValue()).booleanValue()) {
                            rn9.m9370a(vu4Var, do9Var.f6465f, do9Var.f6469j, i2, i3);
                            rn9.m9370a(vu4Var, do9Var.f6466g, do9Var.f6470k, i2, i3);
                        }
                        rn9.m9370a(vu4Var, ((qn9) pn9Var).f29102d, do9Var.f6468i, i2, i3);
                    }
                    pe5 pe5Var = viewTreeObserverOnGlobalLayoutListenerC0429lj.getInsetsListener().f29592p;
                    if (pe5Var.m8402j()) {
                        de8 de8Var = viewTreeObserverOnGlobalLayoutListenerC0429lj.getInsetsListener().f29593q;
                        Object[] objArr = pe5Var.f27193a;
                        int i4 = pe5Var.f27194b;
                        for (int i5 = 0; i5 < i4; i5++) {
                            ef5 ef5Var = (ef5) objArr[i5];
                            zy3 zy3Var = (zy3) de8Var.get(i5);
                            Rect rect = (Rect) ef5Var.getValue();
                            vu4Var.m11107a(zy3Var.m13157b(), rect.left);
                            vu4Var.m11107a(zy3Var.m13159d(), rect.top);
                            vu4Var.m11107a(zy3Var.m13158c(), rect.right);
                            vu4Var.m11107a(zy3Var.m13156a(), rect.bottom);
                        }
                    }
                }
                return dc9.f5870a;
            case 10:
                return Boolean.valueOf(((n04) this.f20814j).m7395a(((h38) obj).f12126f));
            case 11:
                return Boolean.valueOf(kg3.m6269D((h38) obj, (Resources) this.f20814j));
            case 12:
                ((o38) obj).mo1515a(w28.f38054a, new v28(ce3.f4126i, ((yq5) this.f20814j).mo3197a(), u28.f35025j, true));
                return dc9.f5870a;
            case 13:
                C0432lm c0432lm = (C0432lm) this.f20814j;
                v86 v86Var = (v86) obj;
                v86Var.getClass();
                Double d = v86Var.f36760i;
                Double d2 = v86Var.f36759h;
                boolean z2 = v86Var.f36766o;
                C0103N c0103n = C0103N.f4874a;
                AtomicLong atomicLong = c0432lm.f20036k;
                c0103n.b04(atomicLong.get(), 8, z2 ? 1L : 0L, 0L, "");
                long j3 = atomicLong.get();
                String str = v86Var.f36752a;
                String str2 = v86Var.f36753b;
                String str3 = v86Var.f36761j;
                String str4 = str3 == null ? "" : str3;
                q90 q90Var = v86Var.f36762k;
                String str5 = q90Var != null ? q90Var.f28530b : null;
                String str6 = str5 == null ? "" : str5;
                int i6 = q90Var != null ? q90Var.f28529a : 0;
                long j4 = v86Var.f36758g;
                long j5 = j4 < 0 ? 0L : j4;
                double dDoubleValue = d2 != null ? d2.doubleValue() : 0.0d;
                double dDoubleValue2 = d != null ? d.doubleValue() : 0.0d;
                boolean z3 = d2 != null;
                boolean z4 = d != null;
                String str7 = v86Var.f36765n;
                long jM10977b = v86Var.m10977b();
                u86 u86Var = v86Var.f36768q;
                return Boolean.valueOf(c0103n.b14(j3, str, str2, str4, str6, i6, j5, dDoubleValue, dDoubleValue2, z3, z4, str7, jM10977b, u86Var != null ? u86Var.f35280b : 0L, 0L) == 0);
            case 14:
                C0471mo c0471mo2 = (C0471mo) this.f20814j;
                SwapChain swapChain = (SwapChain) obj;
                swapChain.getClass();
                s58 s58Var = c0471mo2.f22520a;
                ((Engine) s58Var.f31635j).m1853s(swapChain);
                ((Engine) s58Var.f31635j).m1856v();
                return dc9.f5870a;
            case 15:
                ((te4) this.f20814j).m10229c0((e42) obj);
                return dc9.f5870a;
            case 16:
                ((C0811vu) this.f20814j).f37571c.m889d0(null);
                return dc9.f5870a;
            case 17:
                EnumC0629qy enumC0629qy = (EnumC0629qy) this.f20814j;
                te5 te5Var = (te5) obj;
                te5Var.getClass();
                String str8 = enumC0629qy.f29552i;
                fv6 fv6Var = C0039az.f1856j;
                if (str8 == null) {
                    te5Var.m10260d(fv6Var);
                } else {
                    te5Var.m10261e(fv6Var, str8);
                }
                return dc9.f5870a;
            case 18:
                cc6 cc6Var = (cc6) this.f20814j;
                te5 te5Var2 = (te5) obj;
                te5Var2.getClass();
                te5Var2.m10261e(C0039az.f1857k, cc6Var.name());
                return dc9.f5870a;
            case 19:
                fb4 fb4Var = (fb4) this.f20814j;
                o38 o38Var = (o38) obj;
                o38Var.getClass();
                m38.m7089g(o38Var, fb4Var.f9150a);
                return dc9.f5870a;
            case 20:
                bz0 bz0Var = (bz0) this.f20814j;
                w73 w73Var = (w73) obj;
                w73Var.getClass();
                bz0Var.m1383c(true, w73Var);
                return dc9.f5870a;
            case 21:
                mc5 mc5Var = (mc5) this.f20814j;
                s90 s90Var = (s90) obj;
                s90Var.getClass();
                return s90.m9704a(s90Var, null, null, null, null, mc5Var, 15);
            case 22:
                cb0 cb0Var = (cb0) this.f20814j;
                ((sn4) obj).getClass();
                cb0Var.f4008l = null;
                cb0Var.f4004h.m7180l(null);
                e65.m2776G(r00.m9066R(cb0Var), null, null, new ya0(cb0Var, null, (byte) 1), 3);
                return new ja0((byte) 0);
            case 23:
                List list = (List) this.f20814j;
                md2 md2Var = (md2) obj;
                sx0 sx0Var = (sx0) xb1.m12061l0(1, list);
                if (sx0Var != null) {
                    hl0.m4594b(md2Var, sx0Var, 0.09f, 0.33f, 0.54f, -18.0f, null);
                }
                sx0 sx0Var2 = (sx0) xb1.m12061l0(2, list);
                if (sx0Var2 != null) {
                    hl0.m4594b(md2Var, sx0Var2, 0.91f, 0.44f, 0.56f, 17.0f, null);
                }
                sx0 sx0Var3 = (sx0) xb1.m12060k0(list);
                if (sx0Var3 != null) {
                    hl0.m4594b(md2Var, sx0Var3, 0.51f, 0.2f, 0.7f, 8.0f, null);
                }
                return dc9.f5870a;
            case 24:
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.f20814j;
                lo0 lo0Var = (lo0) obj;
                lo0Var.getClass();
                lo0 lo0Var2 = (lo0) linkedHashMap.get(lo0Var.f20106a);
                return Boolean.valueOf(z14.m12812k((lo0Var2 == null || (ro0Var = lo0Var2.f20109d) == null) ? null : ro0Var.f30860n, lo0Var.f20109d.f30860n));
            case 25:
                sq0 sq0Var = (sq0) this.f20814j;
                ((x92) obj).getClass();
                return new C0198f9(sq0Var, (byte) 4);
            case 26:
                return new C0198f9((sv0) this.f20814j, (byte) 5);
            case 27:
                return new C0198f9((o09) this.f20814j, (byte) 7);
            case 28:
                uy0 uy0Var = (uy0) this.f20814j;
                u41 u41Var = (u41) obj;
                if (u41Var.mo184b() * uy0Var.f36273z < 0.0f || ib8.m4954c(u41Var.f35073i.mo4499h()) <= 0.0f) {
                    return u41Var.m10605d(new op0((byte) 20));
                }
                final float fMin = Math.min(gb2.m3991c(uy0Var.f36273z, 0.0f) ? 1.0f : (float) Math.ceil(u41Var.mo184b() * uy0Var.f36273z), (float) Math.ceil(ib8.m4954c(u41Var.f35073i.mo4499h()) / 2.0f));
                final float f3 = fMin / 2.0f;
                final long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L);
                final long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (u41Var.f35073i.mo4499h() >> 32)) - fMin)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (u41Var.f35073i.mo4499h() & 4294967295L)) - fMin)) & 4294967295L);
                float f4 = fMin * 2.0f;
                boolean z5 = f4 > ib8.m4954c(u41Var.f35073i.mo4499h());
                cr4 cr4VarMo6028a = uy0Var.f36270B.mo6028a(u41Var.f35073i.mo4499h(), u41Var.f35073i.getLayoutDirection(), u41Var);
                if (!(cr4VarMo6028a instanceof hv5)) {
                    if (!(cr4VarMo6028a instanceof jv5)) {
                        boolean z6 = z5;
                        if (!(cr4VarMo6028a instanceof iv5)) {
                            fr2.m3615n();
                            return null;
                        }
                        final o01 o01Var = uy0Var.f36269A;
                        if (z6) {
                            jFloatToRawIntBits2 = u41Var.f35073i.mo4499h();
                            vl8Var = uu2.f36135a;
                            j = 0;
                        } else {
                            vl8Var = new vl8(fMin, 0.0f, 0, 0, null, 30);
                            j = jFloatToRawIntBits;
                        }
                        final long j6 = jFloatToRawIntBits2;
                        return u41Var.m10605d(new y73() { // from class: py0
                            @Override // p000.y73
                            /* JADX INFO: renamed from: c */
                            public final Object mo37c(Object obj2) {
                                ve4 ve4Var = (ve4) obj2;
                                ve4Var.m11009a();
                                md2.m7144Q0(ve4Var, o01Var, j, j6, 0.0f, vl8Var, null, 0, 104);
                                return dc9.f5870a;
                            }
                        });
                    }
                    final o01 o01Var2 = uy0Var.f36269A;
                    jt7 jt7Var = ((jv5) cr4VarMo6028a).f16824b;
                    if (f95.m3352t(jt7Var)) {
                        final long j7 = jt7Var.f16774e;
                        final vl8 vl8Var2 = new vl8(fMin, 0.0f, 0, 0, null, 30);
                        final boolean z7 = z5;
                        return u41Var.m10605d(new y73() { // from class: sy0
                            @Override // p000.y73
                            /* JADX INFO: renamed from: c */
                            public final Object mo37c(Object obj2) throws Throwable {
                                long j8;
                                ve4 ve4Var = (ve4) obj2;
                                ve4Var.m11009a();
                                a71 a71Var2 = ve4Var.f36969i;
                                boolean z8 = z7;
                                o01 o01Var3 = o01Var2;
                                long j9 = j7;
                                if (z8) {
                                    md2.m7145V(ve4Var, o01Var3, 0L, 0L, j9, 0.0f, null, null, 0, 246);
                                } else {
                                    float fIntBitsToFloat = Float.intBitsToFloat((int) (j9 >> 32));
                                    float f5 = f3;
                                    if (fIntBitsToFloat < f5) {
                                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (a71Var2.mo7155h() >> 32));
                                        float f6 = fMin;
                                        float f7 = fIntBitsToFloat2 - f6;
                                        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (a71Var2.mo7155h() & 4294967295L)) - f6;
                                        oa1 oa1Var2 = a71Var2.f301j;
                                        long jM7889E2 = oa1Var2.m7889E();
                                        oa1Var2.m7923v().mo9341i();
                                        try {
                                            ((ct7) oa1Var2.f25076j).m2114d(f6, f6, f7, fIntBitsToFloat3, 0);
                                            try {
                                                md2.m7145V(ve4Var, o01Var3, 0L, 0L, j9, 0.0f, null, null, 0, 246);
                                                ov6.m8194v(oa1Var2, jM7889E2);
                                            } catch (Throwable th2) {
                                                th = th2;
                                                j8 = jM7889E2;
                                                ov6.m8194v(oa1Var2, j8);
                                                throw th;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            j8 = jM7889E2;
                                        }
                                    } else {
                                        md2.m7145V(ve4Var, o01Var3, jFloatToRawIntBits, jFloatToRawIntBits2, kg3.m6276M(f5, j9), 0.0f, vl8Var2, null, 0, 208);
                                    }
                                }
                                return dc9.f5870a;
                            }
                        });
                    }
                    boolean z8 = z5;
                    oy0 oy0Var = uy0Var.f36272y;
                    if (oy0Var == null) {
                        oy0Var = new oy0();
                        uy0Var.f36272y = oy0Var;
                    }
                    C0951zm c0951zmM1818a = oy0Var.f26480d;
                    if (c0951zmM1818a == null) {
                        c0951zmM1818a = AbstractC0100cn.m1818a();
                        oy0Var.f26480d = c0951zmM1818a;
                    }
                    c0951zmM1818a.m13058j();
                    C0951zm.m13051c(c0951zmM1818a, jt7Var);
                    if (!z8) {
                        C0951zm c0951zmM1818a2 = AbstractC0100cn.m1818a();
                        C0951zm.m13051c(c0951zmM1818a2, new jt7(fMin, fMin, jt7Var.m5881b() - fMin, jt7Var.m5880a() - fMin, kg3.m6276M(fMin, jt7Var.f16774e), kg3.m6276M(fMin, jt7Var.f16775f), kg3.m6276M(fMin, jt7Var.f16776g), kg3.m6276M(fMin, jt7Var.f16777h)));
                        c0951zmM1818a.m13057i(c0951zmM1818a, c0951zmM1818a2, 0);
                    }
                    return u41Var.m10605d(new C0483n(c0951zmM1818a, o01Var2, (byte) 15));
                }
                o01 o01Var3 = uy0Var.f36269A;
                hv5 hv5Var = (hv5) cr4VarMo6028a;
                C0951zm c0951zm = hv5Var.f13378b;
                if (z5) {
                    return u41Var.m10605d(new C0483n(hv5Var, o01Var3, (byte) 16));
                }
                if (o01Var3 instanceof te8) {
                    yx0Var = new yx0(bc1.m1005c(1.0f, ((te8) o01Var3).f33868a), 5);
                    i = 1;
                } else {
                    i = 0;
                    yx0Var = null;
                }
                uj7 uj7VarM13054f = c0951zm.m13054f();
                float f5 = uj7VarM13054f.f35800b;
                float f6 = uj7VarM13054f.f35799a;
                oy0 oy0Var2 = uy0Var.f36272y;
                if (oy0Var2 == null) {
                    oy0Var2 = new oy0();
                    uy0Var.f36272y = oy0Var2;
                }
                C0951zm c0951zmM1818a3 = oy0Var2.f26480d;
                if (c0951zmM1818a3 == null) {
                    c0951zmM1818a3 = AbstractC0100cn.m1818a();
                    oy0Var2.f26480d = c0951zmM1818a3;
                }
                c0951zmM1818a3.m13058j();
                C0951zm.m13050b(c0951zmM1818a3, uj7VarM13054f);
                c0951zmM1818a3.m13057i(c0951zmM1818a3, c0951zm, 0);
                ck7 ck7Var = new ck7();
                long jCeil = (((long) ((int) Math.ceil(uj7VarM13054f.f35801c - f6))) << 32) | (((long) ((int) Math.ceil(uj7VarM13054f.f35802d - f5))) & 4294967295L);
                oy0 oy0Var3 = uy0Var.f36272y;
                oy0Var3.getClass();
                C0765ul c0765ulM13025d = oy0Var3.f26477a;
                C0725ti c0725ti = oy0Var3.f26478b;
                qq3 qq3Var = c0765ulM13025d != null ? new qq3(c0765ulM13025d.m10743a()) : null;
                if (qq3Var == null || qq3Var.f29222a != 0) {
                    qq3 qq3Var2 = c0765ulM13025d != null ? new qq3(c0765ulM13025d.m10743a()) : null;
                    if (qq3Var2 == null || i != qq3Var2.f29222a) {
                        z = false;
                    } else {
                        z = true;
                    }
                } else {
                    z = true;
                }
                try {
                    try {
                        if (c0765ulM13025d != null && c0725ti != null) {
                            j2 = jCeil;
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (u41Var.f35073i.mo4499h() >> 32));
                            Bitmap bitmap = c0765ulM13025d.f35826a;
                            if (fIntBitsToFloat <= bitmap.getWidth() && Float.intBitsToFloat((int) (u41Var.f35073i.mo4499h() & 4294967295L)) <= bitmap.getHeight() && z) {
                                c0725tiM10713a = c0725ti;
                            }
                            a71Var = oy0Var3.f26479c;
                            if (a71Var == null) {
                                a71Var = new a71();
                                oy0Var3.f26479c = a71Var;
                            }
                            oa1Var = a71Var.f301j;
                            z61 z61Var = a71Var.f300i;
                            long jM11778O = x11.m11778O(j2);
                            ce4 layoutDirection = u41Var.f35073i.getLayoutDirection();
                            e42 e42Var = z61Var.f42957a;
                            a71 a71Var2 = a71Var;
                            ce4 ce4Var = z61Var.f42958b;
                            x61 x61Var = z61Var.f42959c;
                            long j8 = z61Var.f42960d;
                            z61Var.f42957a = u41Var;
                            z61Var.f42958b = layoutDirection;
                            z61Var.f42959c = c0725tiM10713a;
                            z61Var.f42960d = jM11778O;
                            c0725tiM10713a.mo9341i();
                            md2.m7146Y(a71Var2, bc1.f2448b, 0L, jM11778O, 0.0f, null, null, 58);
                            f = -f6;
                            f2 = -f5;
                            ((ct7) oa1Var.f25076j).m2131x(f, f2);
                            md2.m7153t(a71Var2, hv5Var.f13378b, o01Var3, 0.0f, new vl8(f4, 0.0f, 0, 0, null, 30), null, 0, 52);
                            float fIntBitsToFloat2 = (Float.intBitsToFloat((int) (a71Var2.mo7155h() >> 32)) + 1.0f) / Float.intBitsToFloat((int) (a71Var2.mo7155h() >> 32));
                            float fIntBitsToFloat3 = (Float.intBitsToFloat((int) (a71Var2.mo7155h() & 4294967295L)) + 1.0f) / Float.intBitsToFloat((int) (a71Var2.mo7155h() & 4294967295L));
                            long jMo7154K0 = a71Var2.mo7154K0();
                            C0765ul c0765ul = c0765ulM13025d;
                            C0725ti c0725ti2 = c0725tiM10713a;
                            jM7889E = oa1Var.m7889E();
                            oa1Var.m7923v().mo9341i();
                            C0951zm c0951zm2 = c0951zmM1818a3;
                            ((ct7) oa1Var.f25076j).m2128u(jMo7154K0, fIntBitsToFloat2, fIntBitsToFloat3);
                            md2.m7153t(a71Var2, c0951zm2, o01Var3, 0.0f, null, null, 0, 28);
                            oa1Var.m7923v().mo9349q();
                            oa1Var.m7907Y(jM7889E);
                            ((ct7) oa1Var.f25076j).m2131x(-f, -f2);
                            c0725ti2.mo9349q();
                            z61Var.f42957a = e42Var;
                            z61Var.f42958b = ce4Var;
                            z61Var.f42959c = x61Var;
                            z61Var.f42960d = j8;
                            c0765ul.f35826a.prepareToDraw();
                            ck7Var.f4584i = c0765ul;
                            return u41Var.m10605d(new ty0(uj7VarM13054f, ck7Var, j2, yx0Var, (byte) 0));
                        }
                        j2 = jCeil;
                        ((ct7) oa1Var.f25076j).m2128u(jMo7154K0, fIntBitsToFloat2, fIntBitsToFloat3);
                        md2.m7153t(a71Var2, c0951zm2, o01Var3, 0.0f, null, null, 0, 28);
                        oa1Var.m7923v().mo9349q();
                        oa1Var.m7907Y(jM7889E);
                        ((ct7) oa1Var.f25076j).m2131x(-f, -f2);
                        c0725ti2.mo9349q();
                        z61Var.f42957a = e42Var;
                        z61Var.f42958b = ce4Var;
                        z61Var.f42959c = x61Var;
                        z61Var.f42960d = j8;
                        c0765ul.f35826a.prepareToDraw();
                        ck7Var.f4584i = c0765ul;
                        return u41Var.m10605d(new ty0(uj7VarM13054f, ck7Var, j2, yx0Var, (byte) 0));
                    } catch (Throwable th2) {
                        oa1Var.m7923v().mo9349q();
                        oa1Var.m7907Y(jM7889E);
                        throw th2;
                    }
                    md2.m7153t(a71Var2, hv5Var.f13378b, o01Var3, 0.0f, new vl8(f4, 0.0f, 0, 0, null, 30), null, 0, 52);
                    float fIntBitsToFloat4 = (Float.intBitsToFloat((int) (a71Var2.mo7155h() >> 32)) + 1.0f) / Float.intBitsToFloat((int) (a71Var2.mo7155h() >> 32));
                    float fIntBitsToFloat5 = (Float.intBitsToFloat((int) (a71Var2.mo7155h() & 4294967295L)) + 1.0f) / Float.intBitsToFloat((int) (a71Var2.mo7155h() & 4294967295L));
                    long jMo7154K1 = a71Var2.mo7154K0();
                    C0765ul c0765ul2 = c0765ulM13025d;
                    C0725ti c0725ti3 = c0725tiM10713a;
                    jM7889E = oa1Var.m7889E();
                    oa1Var.m7923v().mo9341i();
                    C0951zm c0951zm3 = c0951zmM1818a3;
                } catch (Throwable th3) {
                    ((ct7) oa1Var.f25076j).m2131x(-f, -f2);
                    throw th3;
                }
                c0765ulM13025d = zl5.m13025d((int) (j2 >> 32), (int) (j2 & 4294967295L), i, 24);
                oy0Var3.f26477a = c0765ulM13025d;
                c0725tiM10713a = AbstractC0762ui.m10713a(c0765ulM13025d);
                oy0Var3.f26478b = c0725tiM10713a;
                a71Var = oy0Var3.f26479c;
                if (a71Var == null) {
                    a71Var = new a71();
                    oy0Var3.f26479c = a71Var;
                }
                oa1Var = a71Var.f301j;
                z61 z61Var2 = a71Var.f300i;
                long jM11778O2 = x11.m11778O(j2);
                ce4 layoutDirection2 = u41Var.f35073i.getLayoutDirection();
                e42 e42Var2 = z61Var2.f42957a;
                a71 a71Var3 = a71Var;
                ce4 ce4Var2 = z61Var2.f42958b;
                x61 x61Var2 = z61Var2.f42959c;
                long j9 = z61Var2.f42960d;
                z61Var2.f42957a = u41Var;
                z61Var2.f42958b = layoutDirection2;
                z61Var2.f42959c = c0725tiM10713a;
                z61Var2.f42960d = jM11778O2;
                c0725tiM10713a.mo9341i();
                md2.m7146Y(a71Var3, bc1.f2448b, 0L, jM11778O2, 0.0f, null, null, 58);
                f = -f6;
                f2 = -f5;
                ((ct7) oa1Var.f25076j).m2131x(f, f2);
                break;
            default:
                a01 a01Var = (a01) this.f20814j;
                uj7 uj7Var = (uj7) obj;
                if (a01Var.f23514v) {
                    e65.m2776G(a01Var.m7465b1(), null, null, new C0520o(a01Var, uj7Var, null, (byte) 18), 3);
                }
                return dc9.f5870a;
        }
    }
}

package p000;

import com.skiy.lane.player.NativeLaneMediaSessionService;
import java.lang.annotation.Annotation;
import java.lang.ref.WeakReference;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xr4 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f40806i;

    public /* synthetic */ xr4(byte b) {
        this.f40806i = b;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f40806i;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return l80.f19285a;
            case 1:
                cs4 cs4Var = new cs4(new C0333iz((byte) 0));
                hy1.m4725c(cs4Var);
                mr9.m7305m(cs4Var, '-');
                hy1.m4726f(cs4Var);
                mr9.m7305m(cs4Var, '-');
                fy1.m3712g(cs4Var);
                return new ds4(cs4Var.build());
            case 2:
                cs4 cs4Var2 = new cs4(new C0333iz((byte) 0));
                hy1.m4725c(cs4Var2);
                hy1.m4726f(cs4Var2);
                fy1.m3712g(cs4Var2);
                return new ds4(cs4Var2.build());
            case 3:
                C0333iz c0333iz = new C0333iz((byte) 0);
                ks4 ks4Var = new ks4(c0333iz);
                AbstractC0189f0 abstractC0189f0 = (AbstractC0189f0) es4.f8331a.getValue();
                abstractC0189f0.getClass();
                if (abstractC0189f0 instanceof ds4) {
                    c0333iz.m5331a(((ds4) abstractC0189f0).f6617a);
                }
                mr9.m7300h(ks4Var, new y73[]{new ui4((byte) 21)}, new ui4((byte) 22));
                ws4 ws4Var = (ws4) xs4.f40836a.getValue();
                ws4Var.getClass();
                c0333iz.m5331a(ws4Var.f39195a);
                return new ls4(ks4Var.build());
            case 4:
                throw new IllegalStateException("CompositionLocal LocalLifecycleOwner not present");
            case pv6.STRING_FIELD_NUMBER /* 5 */:
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return null;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                we2 we2Var = rs4.f31090a;
                return ko3.f18365u;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                throw new IllegalStateException("CompositionLocal LocalSavedStateRegistryOwner not present");
            case 9:
                C0333iz c0333iz2 = new C0333iz((byte) 0);
                vs4 vs4Var = new vs4(c0333iz2);
                dw5 dw5Var = dw5.f6782i;
                c0333iz2.m5331a(new nv0(new qk3(dw5Var)));
                mr9.m7305m(vs4Var, ':');
                c0333iz2.m5331a(new nv0(new xa5(dw5Var)));
                mr9.m7300h(vs4Var, new y73[]{new ui4((byte) 23)}, new ui4((byte) 24));
                return new ws4(vs4Var.build());
            case 10:
                return new dq2("com.skiy.lane.ui.navigation.LoginRoute", ut4.INSTANCE, new Annotation[0]);
            case 11:
                return new dq2("com.skiy.lane.ui.navigation.MainGraph", tv4.INSTANCE, new Annotation[0]);
            case 12:
                return null;
            case 13:
                return i15.m4847q(Boolean.FALSE);
            case 14:
                return i15.m4847q(null);
            case 15:
                return i15.m4847q(Boolean.FALSE);
            case 16:
                return i15.m4847q(Boolean.FALSE);
            case 17:
                return i15.m4847q(Boolean.FALSE);
            case 18:
                return i15.m4847q(null);
            case 19:
                return new hy5(zy4.Home.ordinal());
            case 20:
                return Boolean.FALSE;
            case 21:
                we2 we2Var2 = pc1.f27099a;
                long j = ic1.f14255z;
                nc1 nc1Var = new nc1(j, ic1.f14239j, ic1.f14209A, ic1.f14240k, ic1.f14234e, ic1.f14213E, ic1.f14243n, ic1.f14214F, ic1.f14244o, ic1.f14226R, ic1.f14249t, ic1.f14227S, ic1.f14250u, ic1.f14230a, ic1.f14236g, ic1.f14217I, ic1.f14247r, ic1.f14225Q, ic1.f14248s, j, ic1.f14235f, ic1.f14233d, ic1.f14231b, ic1.f14237h, ic1.f14232c, ic1.f14238i, ic1.f14253x, ic1.f14254y, ic1.f14212D, ic1.f14218J, ic1.f14224P, ic1.f14219K, ic1.f14220L, ic1.f14221M, ic1.f14222N, ic1.f14223O, ic1.f14210B, ic1.f14211C, ic1.f14241l, ic1.f14242m, ic1.f14215G, ic1.f14216H, ic1.f14245p, ic1.f14246q, ic1.f14228T, ic1.f14229U, ic1.f14251v, ic1.f14252w);
                fa9 fa9Var = new fa9();
                o78 o78Var = new o78();
                oc5 oc5Var = oc5.f25210a;
                return new e15(nc1Var, fa9Var, o78Var);
            case 22:
                return new dq2("com.skiy.lane.ui.navigation.MenuRoute", r95.INSTANCE, new Annotation[0]);
            case 23:
                return UUID.randomUUID();
            case 24:
                g48[] g48VarArr = new g48[0];
                if (nl8.m7654p0("kotlinx.datetime.MonthBased")) {
                    fr2.m3618q("Blank serial names are prohibited");
                    return null;
                }
                q91 q91Var = new q91("kotlinx.datetime.MonthBased");
                v04 v04Var = v04.f36362a;
                q91Var.m8686a("months", v04.f36363b);
                return new i48("kotlinx.datetime.MonthBased", wl8.f38939d, q91Var.f28533c.size(), r00.m9104o0(g48VarArr), q91Var);
            case 25:
                WeakReference weakReference = NativeLaneMediaSessionService.f4875B;
                dc1 dc1Var = fv7.f10085P;
                if (dc1Var != null) {
                    return (C0433ln) ((qx7) ((s58) dc1Var.f5825k).f31638m).m9025b(fk7.m3566a(C0433ln.class));
                }
                fr2.m3619r("KoinApplication has not been started");
                return null;
            case 26:
                WeakReference weakReference2 = NativeLaneMediaSessionService.f4875B;
                dc1 dc1Var2 = fv7.f10085P;
                if (dc1Var2 != null) {
                    return (C0432lm) ((qx7) ((s58) dc1Var2.f5825k).f31638m).m9025b(fk7.m3566a(C0432lm.class));
                }
                fr2.m3619r("KoinApplication has not been started");
                return null;
            case 27:
            case 28:
                return dc9Var;
            default:
                return new ow7();
        }
    }

    public /* synthetic */ xr4(NativeLaneMediaSessionService nativeLaneMediaSessionService, byte b) {
        this.f40806i = b;
    }
}

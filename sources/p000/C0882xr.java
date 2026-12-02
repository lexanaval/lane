package p000;

import java.util.Map;

/* JADX INFO: renamed from: xr */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0882xr implements w92 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f40794a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f40795b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f40796c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f40797d;

    public C0882xr(n82 n82Var, bi5 bi5Var, de8 de8Var) {
        this.f40794a = (byte) 2;
        this.f40796c = n82Var;
        this.f40797d = bi5Var;
        this.f40795b = de8Var;
    }

    @Override // p000.w92
    /* JADX INFO: renamed from: a */
    public final void mo2278a() {
        byte b = this.f40794a;
        Object obj = this.f40797d;
        Object obj2 = this.f40796c;
        Object obj3 = this.f40795b;
        switch (b) {
            case 0:
                ((de8) obj3).remove(obj2);
                ((C0401ks) obj).f18525d.m12120k(obj2);
                break;
            case 1:
                ((qn4) obj3).m8805f((dr0) obj2);
                ChoreographerFrameCallbackC0539oi choreographerFrameCallbackC0539oi = (ChoreographerFrameCallbackC0539oi) obj;
                if (choreographerFrameCallbackC0539oi != null) {
                    choreographerFrameCallbackC0539oi.m8028n(false);
                }
                break;
            case 2:
                bi5 bi5Var = (bi5) obj;
                ((n82) obj2).m10322b().m4107c(bi5Var);
                ((de8) obj3).remove(bi5Var);
                break;
            case 3:
                r00.m9079c((dp2) obj3, (ef5) obj2, (ef5) obj);
                break;
            case 4:
                xv4 xv4Var = (xv4) obj3;
                vv4 vv4Var = vv4.f37615j;
                if (xv4Var != null) {
                    yi4 yi4Var = (yi4) obj2;
                    yi4Var.getClass();
                    fe8 fe8Var = xv4Var.f40959a;
                    wv4 wv4Var = (wv4) fe8Var.get(vv4Var);
                    if ((wv4Var != null ? wv4Var.f39340a : null) == yi4Var) {
                        fe8Var.remove(vv4Var);
                    }
                }
                if (xv4Var != null) {
                    jy7 jy7Var = (jy7) obj;
                    jy7Var.getClass();
                    fe8 fe8Var2 = xv4Var.f40959a;
                    wv4 wv4Var2 = (wv4) fe8Var2.get(vv4Var);
                    if ((wv4Var2 != null ? wv4Var2.f39340a : null) == jy7Var) {
                        fe8Var2.remove(vv4Var);
                    }
                }
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ((mn4) obj3).mo1185g().m8805f((hn4) obj2);
                nn4 nn4Var = (nn4) ((ck7) obj).f4584i;
                if (nn4Var != null) {
                    nn4Var.mo1584a();
                }
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ((mn4) obj3).mo1185g().m8805f((hn4) obj2);
                ai0 ai0Var = (ai0) ((ck7) obj).f4584i;
                if (ai0Var != null) {
                    ai0Var.m306a();
                }
                break;
            default:
                jv7 jv7Var = (jv7) obj3;
                ov7 ov7Var = (ov7) obj;
                if (jv7Var.f16829j.m12120k(obj2) == ov7Var) {
                    Map map = jv7Var.f16828i;
                    Map mapMo207d = ov7Var.mo207d();
                    if (!mapMo207d.isEmpty()) {
                        map.put(obj2, mapMo207d);
                    } else {
                        map.remove(obj2);
                    }
                }
                break;
        }
    }

    public /* synthetic */ C0882xr(Object obj, Object obj2, Object obj3, byte b) {
        this.f40794a = b;
        this.f40795b = obj;
        this.f40796c = obj2;
        this.f40797d = obj3;
    }
}

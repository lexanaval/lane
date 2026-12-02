package p000;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fr0 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f9830i = 0;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ef5 f9831j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ef5 f9832k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ ef5 f9833l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f9834m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f9835n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f9836o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f9837p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Object f9838q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ Object f9839r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Object f9840s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ Object f9841t;

    public /* synthetic */ fr0(nu0 nu0Var, C0471mo c0471mo, Float f, ef5 ef5Var, ef5 ef5Var2, ef5 ef5Var3, ef5 ef5Var4, ef5 ef5Var5, ef5 ef5Var6, ef5 ef5Var7, ef5 ef5Var8) {
        this.f9834m = nu0Var;
        this.f9835n = c0471mo;
        this.f9836o = f;
        this.f9831j = ef5Var;
        this.f9832k = ef5Var2;
        this.f9833l = ef5Var3;
        this.f9837p = ef5Var4;
        this.f9838q = ef5Var5;
        this.f9839r = ef5Var6;
        this.f9840s = ef5Var7;
        this.f9841t = ef5Var8;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        switch (this.f9830i) {
            case 0:
                nu0 nu0Var = (nu0) this.f9834m;
                C0471mo c0471mo = (C0471mo) this.f9835n;
                Float f = (Float) this.f9836o;
                final ef5 ef5Var = this.f9831j;
                ef5 ef5Var2 = this.f9832k;
                ef5 ef5Var3 = this.f9833l;
                ef5 ef5Var4 = (ef5) this.f9837p;
                ef5 ef5Var5 = (ef5) this.f9838q;
                ef5 ef5Var6 = (ef5) this.f9839r;
                ef5 ef5Var7 = (ef5) this.f9840s;
                ef5 ef5Var8 = (ef5) this.f9841t;
                final byte b = 0;
                final byte b2 = 1;
                try {
                    ChoreographerFrameCallbackC0539oi choreographerFrameCallbackC0539oi = new ChoreographerFrameCallbackC0539oi(nu0Var, c0471mo, f == null, new C0126da(ef5Var, (byte) 29), new zq0(ef5Var2, (byte) 0));
                    choreographerFrameCallbackC0539oi.m8026l(((Boolean) ef5Var3.getValue()).booleanValue());
                    jg8 jg8Var = (jg8) ef5Var4.getValue();
                    choreographerFrameCallbackC0539oi.m8025k(jg8Var != null ? ((Number) jg8Var.getValue()).floatValue() : ((Boolean) ef5Var3.getValue()).booleanValue() ? 1.0f : 0.0f);
                    jg8 jg8Var2 = (jg8) ef5Var5.getValue();
                    choreographerFrameCallbackC0539oi.m8029o(jg8Var2 != null ? ((Number) jg8Var2.getValue()).floatValue() : 1.0f);
                    jg8 jg8Var3 = (jg8) ef5Var6.getValue();
                    choreographerFrameCallbackC0539oi.m8027m(jg8Var3 != null ? ((Number) jg8Var3.getValue()).floatValue() : 1.0f);
                    boolean zBooleanValue = ((Boolean) ef5Var7.getValue()).booleanValue();
                    if (!choreographerFrameCallbackC0539oi.f25403A && choreographerFrameCallbackC0539oi.f25418P != zBooleanValue) {
                        choreographerFrameCallbackC0539oi.f25418P = zBooleanValue;
                        choreographerFrameCallbackC0539oi.m8022h(new C0428li(choreographerFrameCallbackC0539oi, zBooleanValue, (byte) 1));
                        choreographerFrameCallbackC0539oi.m8023i();
                    }
                    ef5Var8.setValue(choreographerFrameCallbackC0539oi);
                } catch (Exception unused) {
                    nu0Var.post(new Runnable() { // from class: ar0
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b;
                            ef5 ef5Var9 = ef5Var;
                            switch (b3) {
                                case 0:
                                    ((y73) ef5Var9.getValue()).mo37c("Badge model is not supported");
                                    break;
                                default:
                                    ((y73) ef5Var9.getValue()).mo37c("Badge renderer is unavailable");
                                    break;
                            }
                        }
                    });
                } catch (LinkageError unused2) {
                    nu0Var.post(new Runnable() { // from class: ar0
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            ef5 ef5Var9 = ef5Var;
                            switch (b3) {
                                case 0:
                                    ((y73) ef5Var9.getValue()).mo37c("Badge model is not supported");
                                    break;
                                default:
                                    ((y73) ef5Var9.getValue()).mo37c("Badge renderer is unavailable");
                                    break;
                            }
                        }
                    });
                }
                break;
            default:
                zz6 zz6Var = (zz6) this.f9834m;
                id0 id0Var = (id0) this.f9835n;
                t07 t07Var = (t07) this.f9836o;
                Map map = (Map) this.f9837p;
                zo1 zo1Var = (zo1) this.f9838q;
                ef5 ef5Var9 = this.f9831j;
                ef5 ef5Var10 = this.f9832k;
                p12 p12Var = (p12) this.f9839r;
                h07 h07Var = (h07) this.f9840s;
                ig9 ig9Var = (ig9) this.f9841t;
                ef5 ef5Var11 = this.f9833l;
                if (!((Boolean) ef5Var9.getValue()).booleanValue() && !((wz6) zz6Var.f44145h.f32186i.getValue()).f39481d && z14.m12812k(id0Var.f14322p.f32186i.getValue(), t07Var)) {
                    ef5Var9.setValue(Boolean.TRUE);
                    ef5Var10.setValue(null);
                    Object string = map.get("cancel");
                    if (string == null) {
                        string = f95.m3330B().toString();
                        map.put("cancel", string);
                    }
                    e65.m2776G(zo1Var, null, null, new sf5(id0Var, t07Var, p12Var, h07Var, (String) string, ig9Var, ef5Var11, ef5Var10, ef5Var9, null, (byte) 4), 3);
                }
                break;
        }
        return dc9.f5870a;
    }

    public /* synthetic */ fr0(zz6 zz6Var, id0 id0Var, t07 t07Var, Map map, zo1 zo1Var, ef5 ef5Var, ef5 ef5Var2, p12 p12Var, h07 h07Var, ig9 ig9Var, ef5 ef5Var3) {
        this.f9834m = zz6Var;
        this.f9835n = id0Var;
        this.f9836o = t07Var;
        this.f9837p = map;
        this.f9838q = zo1Var;
        this.f9831j = ef5Var;
        this.f9832k = ef5Var2;
        this.f9839r = p12Var;
        this.f9840s = h07Var;
        this.f9841t = ig9Var;
        this.f9833l = ef5Var3;
    }
}

package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class py4 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f28130i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ xv4 f28131j;

    public /* synthetic */ py4(xv4 xv4Var, byte b) {
        this.f28130i = b;
        this.f28131j = xv4Var;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x004e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0058  */
    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        si4 si4Var;
        int i;
        byte b = this.f28130i;
        int iIntValue = 0;
        vv4 vv4Var = vv4.f37614i;
        xv4 xv4Var = this.f28131j;
        switch (b) {
            case 0:
                wv4 wv4Var = (wv4) xv4Var.f40959a.get(vv4Var);
                if (wv4Var != null) {
                    iIntValue = ((Number) wv4Var.f39341b.mo240b()).intValue();
                }
                break;
            case 1:
                wv4 wv4Var2 = (wv4) xv4Var.f40959a.get(vv4.f37615j);
                if (wv4Var2 != null) {
                    iIntValue = ((Number) wv4Var2.f39341b.mo240b()).intValue();
                }
                break;
            default:
                wv4 wv4Var3 = (wv4) xv4Var.f40959a.get(vv4Var);
                Object obj = null;
                Object obj2 = wv4Var3 != null ? wv4Var3.f39340a : null;
                yi4 yi4Var = obj2 instanceof yi4 ? (yi4) obj2 : null;
                float fM7751j = 1.0f;
                if (yi4Var != null) {
                    if (yi4Var.m12644h() > 0) {
                        fM7751j = 0.0f;
                    } else {
                        for (Object obj3 : yi4Var.m12646j().f30566l) {
                            if (((si4) obj3).f32344a == 0) {
                                obj = obj3;
                                si4Var = (si4) obj;
                                if (si4Var != null) {
                                    float fM12645i = yi4Var.m12645i();
                                    i = si4Var.f32359p;
                                    if (i < 1) {
                                        i = 1;
                                    }
                                    fM7751j = nv4.m7751j(1.0f - (fM12645i / i), 0.0f, 1.0f);
                                }
                            }
                        }
                        si4Var = (si4) obj;
                        if (si4Var != null) {
                            float fM12645i2 = yi4Var.m12645i();
                            i = si4Var.f32359p;
                            if (i < 1) {
                                i = 1;
                            }
                            fM7751j = nv4.m7751j(1.0f - (fM12645i2 / i), 0.0f, 1.0f);
                        }
                    }
                }
                return Float.valueOf(fM7751j);
        }
        return Integer.valueOf(iIntValue);
    }
}

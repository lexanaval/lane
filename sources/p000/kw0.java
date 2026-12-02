package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kw0 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f18623i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ww8 f18624j;

    public /* synthetic */ kw0(ww8 ww8Var, byte b) {
        this.f18623i = b;
        this.f18624j = ww8Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f18623i;
        boolean zBooleanValue = false;
        byte b2 = 2;
        ww8 ww8Var = this.f18624j;
        switch (b) {
            case 0:
                if (ww8Var != null) {
                    zBooleanValue = ((Boolean) new kw0(ww8Var, b2).mo240b()).booleanValue();
                }
                break;
            case 1:
                if (ww8Var != null) {
                    zBooleanValue = ((Boolean) new kw0(ww8Var, b2).mo240b()).booleanValue();
                }
                break;
            default:
                C0699st c0699st = ww8Var.f39370b;
                sw8 sw8Var = (sw8) ww8Var.f39369a.getValue();
                return Boolean.valueOf(c0699st.equals(sw8Var != null ? sw8Var.f32982a.f31251a : null));
        }
        return Boolean.valueOf(zBooleanValue);
    }
}

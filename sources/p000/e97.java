package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e97 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f7361i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ w73 f7362j;

    public /* synthetic */ e97(w73 w73Var, byte b) {
        this.f7361i = b;
        this.f7362j = w73Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f7361i;
        dc9 dc9Var = dc9.f5870a;
        w73 w73Var = this.f7362j;
        switch (b) {
            case 0:
                if (w73Var != null) {
                    w73Var.mo240b();
                }
                return dc9Var;
            case 1:
                float fFloatValue = ((Number) w73Var.mo240b()).floatValue();
                if (fFloatValue < 0.0f) {
                    fFloatValue = 0.0f;
                }
                if (fFloatValue > 1.0f) {
                    fFloatValue = 1.0f;
                }
                return Float.valueOf(fFloatValue);
            case 2:
                w73Var.mo240b();
                break;
            case 3:
                w73Var.mo240b();
                break;
            case 4:
                if (w73Var != null) {
                    w73Var.mo240b();
                }
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                if (w73Var != null) {
                    w73Var.mo240b();
                }
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                if (w73Var != null) {
                    w73Var.mo240b();
                }
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                if (w73Var != null) {
                    w73Var.mo240b();
                }
                return dc9Var;
            default:
                if (w73Var != null) {
                    w73Var.mo240b();
                }
                return dc9Var;
        }
        return Boolean.TRUE;
    }
}

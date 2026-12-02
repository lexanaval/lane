package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h50 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f12178i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ jg8 f12179j;

    public /* synthetic */ h50(jg8 jg8Var, byte b) {
        this.f12178i = b;
        this.f12179j = jg8Var;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0122  */
    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f12178i;
        boolean z = false;
        jg8 jg8Var = this.f12179j;
        switch (b) {
            case 0:
                return Float.valueOf(((Number) jg8Var.getValue()).floatValue());
            case 1:
                return Float.valueOf(((Number) jg8Var.getValue()).floatValue());
            case 2:
                return Float.valueOf(((Number) jg8Var.getValue()).floatValue());
            case 3:
                return Float.valueOf(((Number) jg8Var.getValue()).floatValue());
            case 4:
                return Float.valueOf(((Number) jg8Var.getValue()).floatValue());
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return Float.valueOf(((Number) jg8Var.getValue()).floatValue());
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                if (((Number) jg8Var.getValue()).floatValue() > 0.0f) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return Float.valueOf(((Number) jg8Var.getValue()).floatValue());
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                if (((Number) jg8Var.getValue()).floatValue() < 1.0f) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 9:
                if (((Number) jg8Var.getValue()).floatValue() > 0.08f) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 10:
                return Float.valueOf(((Number) jg8Var.getValue()).floatValue());
            case 11:
                return Float.valueOf(((Number) jg8Var.getValue()).floatValue());
            case 12:
                return Float.valueOf(((Number) jg8Var.getValue()).floatValue());
            case 13:
                if (((Number) jg8Var.getValue()).floatValue() > 0.0f) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 14:
                return Float.valueOf(((Number) jg8Var.getValue()).floatValue());
            case 15:
                return Integer.valueOf((int) (((Number) jg8Var.getValue()).floatValue() * 5.0f));
            case 16:
                if (((Number) jg8Var.getValue()).floatValue() < 0.75f) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 17:
                if (((Number) jg8Var.getValue()).floatValue() > 0.28f) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 18:
                if (((Number) jg8Var.getValue()).floatValue() >= 1.0f) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 19:
                return Float.valueOf(((Number) jg8Var.getValue()).floatValue());
            case 20:
                return Float.valueOf(((Number) jg8Var.getValue()).floatValue());
            case 21:
                nq5 nq5Var = (nq5) jg8Var.getValue();
                long j = nq5Var.f24231a;
                return nq5Var;
            case 22:
                return Float.valueOf(((Number) jg8Var.getValue()).floatValue());
            default:
                return Float.valueOf(((Number) jg8Var.getValue()).floatValue());
        }
    }
}

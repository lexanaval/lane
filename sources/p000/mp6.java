package p000;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mp6 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f22598i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ w73 f22599j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ef5 f22600k;

    public /* synthetic */ mp6(cu8 cu8Var, w73 w73Var, ef5 ef5Var) {
        this.f22598i = (byte) 2;
        this.f22599j = w73Var;
        this.f22600k = ef5Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f22598i;
        dc9 dc9Var = dc9.f5870a;
        ef5 ef5Var = this.f22600k;
        w73 w73Var = this.f22599j;
        switch (b) {
            case 0:
                ((Set) obj).getClass();
                ef5Var.setValue(Boolean.FALSE);
                w73Var.mo240b();
                break;
            case 1:
                j39 j39Var = (j39) obj;
                j39Var.getClass();
                w73Var.mo240b();
                ef5Var.setValue(j39Var);
                break;
            default:
                ib8 ib8Var = (ib8) obj;
                float fFloatValue = ((Number) w73Var.mo240b()).floatValue();
                float fIntBitsToFloat = Float.intBitsToFloat((int) (ib8Var.f14199a >> 32)) * fFloatValue;
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (ib8Var.f14199a & 4294967295L)) * fFloatValue;
                if (Float.intBitsToFloat((int) (((ib8) ef5Var.getValue()).f14199a >> 32)) != fIntBitsToFloat || Float.intBitsToFloat((int) (((ib8) ef5Var.getValue()).f14199a & 4294967295L)) != fIntBitsToFloat2) {
                    ef5Var.setValue(new ib8((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L)));
                }
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ mp6(w73 w73Var, ef5 ef5Var, byte b) {
        this.f22598i = b;
        this.f22599j = w73Var;
        this.f22600k = ef5Var;
    }
}

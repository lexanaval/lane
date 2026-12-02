package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c84 {

    /* JADX INFO: renamed from: a */
    public static final we2 f3871a;

    static {
        new ij4(new v44((byte) 6));
        new ij4(new v44((byte) 7));
        f3871a = new we2(new v44((byte) 8), (byte) 0);
        new ij4(new v44((byte) 9));
    }

    /* JADX INFO: renamed from: a */
    public static final qx7 m1626a(k93 k93Var) {
        we2 we2Var = f3871a;
        try {
            uh1 uh1Var = (uh1) k93Var.m6078j(we2Var);
            Object objMo240b = uh1Var.f35662b;
            if (objMo240b == null) {
                objMo240b = uh1Var.f35661a.mo240b();
                uh1Var.f35662b = objMo240b;
            }
            if (objMo240b != null) {
                return (qx7) objMo240b;
            }
            throw new IllegalStateException("Can't retrieve Koin context value. Ensure Koin is properly initialized with startKoin() or KoinApplication.");
        } catch (Exception e) {
            uh1 uh1Var2 = (uh1) k93Var.m6078j(we2Var);
            Object objMo240b2 = uh1Var2.f35661a.mo240b();
            uh1Var2.f35662b = objMo240b2;
            qx7 qx7Var = (qx7) objMo240b2;
            if (qx7Var != null) {
                return qx7Var;
            }
            fr2.m3613l(e, "Can't get Koin scope due to error: ");
            return null;
        }
    }
}

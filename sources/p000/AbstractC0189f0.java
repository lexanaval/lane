package p000;

/* JADX INFO: renamed from: f0 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0189f0 {
    /* JADX INFO: renamed from: a */
    public abstract d51 mo2457a();

    /* JADX INFO: renamed from: b */
    public tn1 mo3217b() {
        return es4.f8333c;
    }

    /* JADX INFO: renamed from: c */
    public final Object m3218c(String str) {
        String str2;
        try {
            vy5 vy5Var = mo2457a().f5525c;
            vy5Var.getClass();
            try {
                return mo3219d(bz4.m1401o(vy5Var, str, mo3217b()));
            } catch (IllegalArgumentException e) {
                String message = e.getMessage();
                if (message == null) {
                    str2 = "The value parsed from '" + ((Object) str) + "' is invalid";
                } else {
                    str2 = message + " (when parsing '" + ((Object) str) + "')";
                }
                throw new jy1(str2, e);
            }
        } catch (qy5 e2) {
            throw new jy1("Failed to parse value from '" + ((Object) str) + '\'', e2);
        }
    }

    /* JADX INFO: renamed from: d */
    public Object mo3219d(tn1 tn1Var) {
        zw3 zw3Var = (zw3) tn1Var;
        zw3Var.getClass();
        return zw3Var.m13147b();
    }
}

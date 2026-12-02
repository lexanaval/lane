package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class tm5 {

    /* JADX INFO: renamed from: a */
    public static final qt4 f34385a = st4.m9925b("io.ktor.util.random");

    /* JADX INFO: renamed from: b */
    public static final List f34386b = zl5.m13005E("NativePRNGNonBlocking", "WINDOWS-PRNG", "DRBG");

    /* JADX INFO: renamed from: c */
    public static final int f34387c = m10341a(30000, "reseed-period");

    /* JADX INFO: renamed from: d */
    public static final int f34388d = m10341a(64, "nonce.buffer-size");

    /* JADX INFO: renamed from: e */
    public static final int f34389e = m10341a(256, "reseed-bytes");

    /* JADX INFO: renamed from: f */
    public static final int f34390f = m10341a(4, "insecure-factor");

    /* JADX INFO: renamed from: g */
    public static final f11 f34391g = fy5.m3814c(m10341a(128, "nonce.channel-size"), 6, null);

    /* JADX INFO: renamed from: h */
    public static final xf8 f34392h;

    static {
        vo1 vo1Var = new vo1("nonce-generator");
        f22 f22Var = p92.f26968a;
        om5 om5Var = om5.f25906j;
        f22Var.getClass();
        f34392h = e65.m2775F(ub3.f35381i, x11.m11770E(f22Var, om5Var).mo88J(vo1Var), cp1.f4895j, new sm5(2, null));
    }

    /* JADX INFO: renamed from: a */
    public static final int m10341a(int i, String str) {
        String property = System.getProperty("io.ktor.random.secure.".concat(str), null);
        if (property != null) {
            try {
                return Integer.parseInt(property);
            } catch (NumberFormatException unused) {
                f34385a.mo7287g(tc5.m10170m("Invalid integer '", property, "' for property io.ktor.random.secure.", str, ", falling back to default"));
            }
        }
        return i;
    }
}

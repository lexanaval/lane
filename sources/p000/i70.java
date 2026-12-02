package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i70 {

    /* JADX INFO: renamed from: a */
    public static final double[] f13933a;

    static {
        double[] dArr = new double[256];
        for (int i = 0; i < 256; i++) {
            dArr[i] = m4895d(((double) i) / 255.0d);
        }
        f13933a = dArr;
    }

    /* JADX INFO: renamed from: a */
    public static final double m4892a(int i, int i2, int i3) {
        int i4 = (i >>> i3) & 255;
        if (i2 == 255) {
            return f13933a[i4];
        }
        return m4895d((((double) i2) / 255.0d) * (((double) i4) / 255.0d));
    }

    /* JADX INFO: renamed from: b */
    public static void m4893b(double d, double d2, double d3, double[] dArr, int i) {
        double dCbrt = Math.cbrt((0.0514459929d * d3) + (0.5363325363d * d2) + (0.4122214708d * d));
        double dCbrt2 = Math.cbrt((0.1073969566d * d3) + (0.6806995451d * d2) + (0.2119034982d * d));
        double d4 = d3 * 0.6299787005d;
        double dCbrt3 = Math.cbrt(d4 + (d2 * 0.2817188376d) + (d * 0.0883024619d));
        dArr[i] = ((0.793617785d * dCbrt2) + (0.2104542553d * dCbrt)) - (0.0040720468d * dCbrt3);
        dArr[i + 1] = (0.4505937099d * dCbrt3) + ((1.9779984951d * dCbrt) - (2.428592205d * dCbrt2));
        dArr[i + 2] = ((dCbrt2 * 0.7827717662d) + (dCbrt * 0.0259040371d)) - (dCbrt3 * 0.808675766d);
    }

    /* JADX INFO: renamed from: c */
    public static double[] m4894c(double d, double d2, double d3) {
        double d4 = 0.0d;
        double d5 = 1.0d;
        for (int i = 0; i < 12; i++) {
            double d6 = (d4 + d5) * 0.5d;
            double[] dArrM4896e = m4896e(d, d2 * d6, d3 * d6);
            int i2 = 0;
            while (true) {
                if (i2 >= 3) {
                    d4 = d6;
                    break;
                }
                double d7 = dArrM4896e[i2];
                if (0.0d > d7 || d7 > 1.0d) {
                    d5 = d6;
                    break;
                }
                i2++;
            }
        }
        return new double[]{d, d2 * d4, d3 * d4};
    }

    /* JADX INFO: renamed from: d */
    public static double m4895d(double d) {
        return d <= 0.04045d ? d / 12.92d : Math.pow((d + 0.055d) / 1.055d, 2.4d);
    }

    /* JADX INFO: renamed from: e */
    public static double[] m4896e(double d, double d2, double d3) {
        double dPow = Math.pow((0.2158037573d * d3) + (0.3963377774d * d2) + d, 3.0d);
        double dPow2 = Math.pow((d - (0.1055613458d * d2)) - (0.0638541728d * d3), 3.0d);
        double dPow3 = Math.pow((d - (d2 * 0.0894841775d)) - (d3 * 1.291485548d), 3.0d);
        return new double[]{(0.2309699292d * dPow3) + ((4.0767416621d * dPow) - (3.3077115913d * dPow2)), ((2.6097574011d * dPow2) + ((-1.2684380046d) * dPow)) - (0.3413193965d * dPow3), (dPow3 * 1.707614701d) + ((dPow * (-0.0041960863d)) - (dPow2 * 0.7034186147d))};
    }
}

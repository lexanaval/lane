package p000;

import java.io.PrintStream;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class mn7 {

    /* JADX INFO: renamed from: a */
    public static final int f22514a;

    /* JADX INFO: renamed from: b */
    public static final int f22515b;

    static {
        int i;
        String[] strArr = {"System.out", "stdout", "sysout"};
        String property = System.getProperty("slf4j.internal.report.stream");
        int i2 = 2;
        if (property != null && !property.isEmpty()) {
            int i3 = 0;
            while (true) {
                if (i3 >= 3) {
                    i = 1;
                    break;
                } else {
                    if (strArr[i3].equalsIgnoreCase(property)) {
                        i = 2;
                        break;
                    }
                    i3++;
                }
            }
        } else {
            i = 1;
            break;
        }
        f22514a = i;
        String property2 = System.getProperty("slf4j.internal.verbosity");
        if (property2 != null && !property2.isEmpty()) {
            if (property2.equalsIgnoreCase("DEBUG")) {
                i2 = 1;
            } else if (property2.equalsIgnoreCase("ERROR")) {
                i2 = 4;
            } else if (property2.equalsIgnoreCase("WARN")) {
                i2 = 3;
            }
        }
        f22515b = i2;
    }

    /* JADX INFO: renamed from: a */
    public static final void m7253a(String str, Throwable th) {
        m7254b().println("SLF4J(E): ".concat(str));
        m7254b().println("SLF4J(E): Reported exception:");
        th.printStackTrace(m7254b());
    }

    /* JADX INFO: renamed from: b */
    public static PrintStream m7254b() {
        return ov6.m8171B(f22514a) != 1 ? System.err : System.out;
    }

    /* JADX INFO: renamed from: c */
    public static final void m7255c(String str) {
        if (tc5.m10158a(3) >= tc5.m10158a(f22515b)) {
            m7254b().println("SLF4J(W): ".concat(str));
        }
    }
}

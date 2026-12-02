package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zz3 {

    /* JADX INFO: renamed from: a */
    public final ax0 f44132a;

    public zz3(ax0 ax0Var) {
        this.f44132a = ax0Var;
    }

    /* JADX INFO: renamed from: a */
    public Object mo10131a(dc1 dc1Var) throws ri0 {
        Iterable iterableM13004D;
        iv0 iv0Var = (iv0) dc1Var.f5823i;
        StringBuilder sb = new StringBuilder("| (+) '");
        ax0 ax0Var = this.f44132a;
        sb.append(ax0Var);
        sb.append('\'');
        String string = sb.toString();
        iv0Var.getClass();
        iv0Var.m5302n1(yj4.f41963i, string);
        try {
            by5 by5Var = (by5) dc1Var.f5827m;
            if (by5Var == null) {
                by5Var = new by5(3, null);
            }
            return ax0Var.f1796d.mo5o((qx7) dc1Var.f5824j, by5Var);
        } catch (Exception e) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(e);
            sb2.append("\n\t");
            StackTraceElement[] stackTrace = e.getStackTrace();
            stackTrace.getClass();
            int i = 0;
            while (i < stackTrace.length) {
                String className = stackTrace[i].getClassName();
                className.getClass();
                if (nl8.m7641c0(className, "sun.reflect", false)) {
                    break;
                }
                i++;
            }
            if (i == 0) {
                iterableM13004D = wn2.f38991i;
            } else if (i != 1) {
                iterableM13004D = Arrays.asList(r00.m9121z(stackTrace, 0, i));
                iterableM13004D.getClass();
            } else {
                iterableM13004D = zl5.m13004D(stackTrace[0]);
            }
            sb2.append(xb1.m12066q0(iterableM13004D, "\n\t", null, null, null, 62));
            iv0Var.m5302n1(yj4.f41966l, "* Instance creation error : could not create instance for '" + ax0Var + "': " + sb2.toString());
            throw new ri0("Could not create instance for '" + ax0Var + '\'', e);
        }
    }

    /* JADX INFO: renamed from: b */
    public Object mo10132b(dc1 dc1Var) {
        return mo10131a(dc1Var);
    }
}

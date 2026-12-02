package p000;

import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vw8 {

    /* JADX INFO: renamed from: a */
    public static final ThreadLocal f37743a = new ThreadLocal();

    /* JADX INFO: renamed from: b */
    public static final long f37744b = m11150a(0, 0);

    /* JADX INFO: renamed from: a */
    public static final long m11150a(int i, int i2) {
        return (((long) i) << 32) | (((long) i2) & 4294967295L);
    }

    /* JADX INFO: renamed from: b */
    public static final TextDirectionHeuristic m11151b(int i) {
        if (i == 0) {
            return TextDirectionHeuristics.LTR;
        }
        if (i == 1) {
            return TextDirectionHeuristics.RTL;
        }
        if (i == 2) {
            return TextDirectionHeuristics.FIRSTSTRONG_LTR;
        }
        if (i == 3) {
            return TextDirectionHeuristics.FIRSTSTRONG_RTL;
        }
        if (i != 4) {
            return i != 5 ? TextDirectionHeuristics.FIRSTSTRONG_LTR : TextDirectionHeuristics.LOCALE;
        }
        return TextDirectionHeuristics.ANYRTL_LTR;
    }
}

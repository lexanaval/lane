package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gx7 {

    /* JADX INFO: renamed from: a */
    public static final long[] f11914a = {-9187201950435737345L, -1};

    static {
        new xe5(0);
    }

    /* JADX INFO: renamed from: a */
    public static final int m4318a(int i) {
        if (i == 7) {
            return 6;
        }
        return i - (i / 8);
    }

    /* JADX INFO: renamed from: b */
    public static final int m4319b(int i) {
        if (i == 0) {
            return 6;
        }
        return (i << 1) + 1;
    }

    /* JADX INFO: renamed from: c */
    public static final int m4320c(int i) {
        if (i > 0) {
            return (-1) >>> Integer.numberOfLeadingZeros(i);
        }
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public static final int m4321d(int i) {
        if (i == 7) {
            return 8;
        }
        return ((i - 1) / 7) + i;
    }
}

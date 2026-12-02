package p000;

/* JADX INFO: renamed from: n2 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0486n2 extends AbstractC0375k2 {

    /* JADX INFO: renamed from: l */
    public static C0486n2 f23133l;

    @Override // p000.AbstractC0375k2
    /* JADX INFO: renamed from: Z0 */
    public final int[] mo5972Z0(int i) {
        int length = m5969S0().length();
        if (length <= 0 || i <= 0) {
            return null;
        }
        if (i > length) {
            i = length;
        }
        while (i > 0 && m5969S0().charAt(i - 1) == '\n' && !m7406a1(i)) {
            i--;
        }
        if (i <= 0) {
            return null;
        }
        int i2 = i - 1;
        while (i2 > 0 && (m5969S0().charAt(i2) == '\n' || (i2 != 0 && m5969S0().charAt(i2 - 1) != '\n'))) {
            i2--;
        }
        return m5974j0(i2, i);
    }

    @Override // p000.AbstractC0375k2
    /* JADX INFO: renamed from: a */
    public final int[] mo5973a(int i) {
        int length = m5969S0().length();
        if (length <= 0 || i >= length) {
            return null;
        }
        if (i < 0) {
            i = 0;
        }
        while (i < length && m5969S0().charAt(i) == '\n' && (m5969S0().charAt(i) == '\n' || (i != 0 && m5969S0().charAt(i - 1) != '\n'))) {
            i++;
        }
        if (i >= length) {
            return null;
        }
        int i2 = i + 1;
        while (i2 < length && !m7406a1(i2)) {
            i2++;
        }
        return m5974j0(i, i2);
    }

    /* JADX INFO: renamed from: a1 */
    public final boolean m7406a1(int i) {
        if (i <= 0 || m5969S0().charAt(i - 1) == '\n') {
            return false;
        }
        return i == m5969S0().length() || m5969S0().charAt(i) == '\n';
    }
}

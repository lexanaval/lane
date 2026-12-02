package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class he7 {

    /* JADX INFO: renamed from: a */
    public final t93 f12627a;

    /* JADX INFO: renamed from: b */
    public final String f12628b;

    /* JADX INFO: renamed from: c */
    public final Object[] f12629c;

    /* JADX INFO: renamed from: d */
    public final int f12630d;

    public he7(t93 t93Var, String str, Object[] objArr) {
        this.f12627a = t93Var;
        this.f12628b = str;
        this.f12629c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f12630d = cCharAt;
            return;
        }
        int i = cCharAt & 8191;
        int i2 = 13;
        int i3 = 1;
        while (true) {
            int i4 = i3 + 1;
            char cCharAt2 = str.charAt(i3);
            if (cCharAt2 < 55296) {
                this.f12630d = i | (cCharAt2 << i2);
                return;
            } else {
                i |= (cCharAt2 & 8191) << i2;
                i2 += 13;
                i3 = i4;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m4491a() {
        int i = this.f12630d;
        if ((i & 1) != 0) {
            return 1;
        }
        return (i & 4) == 4 ? 3 : 2;
    }
}

package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cc1 {

    /* JADX INFO: renamed from: a */
    public final int f4053a;

    /* JADX INFO: renamed from: b */
    public int f4054b;

    /* JADX INFO: renamed from: c */
    public int f4055c;

    /* JADX INFO: renamed from: d */
    public int f4056d;

    /* JADX INFO: renamed from: e */
    public int f4057e;

    /* JADX INFO: renamed from: f */
    public int f4058f;

    /* JADX INFO: renamed from: g */
    public int f4059g;

    /* JADX INFO: renamed from: h */
    public int f4060h;

    /* JADX INFO: renamed from: i */
    public int f4061i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ dc1 f4062j;

    public cc1(dc1 dc1Var, int i, int i2) {
        this.f4062j = dc1Var;
        this.f4053a = i;
        this.f4054b = i2;
        m1663a();
    }

    /* JADX INFO: renamed from: a */
    public final void m1663a() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        dc1 dc1Var = this.f4062j;
        int[] iArr = (int[]) dc1Var.f5823i;
        int[] iArr2 = (int[]) dc1Var.f5824j;
        int i7 = this.f4054b;
        int i8 = Integer.MAX_VALUE;
        int i9 = this.f4053a;
        if (i9 <= i7) {
            i2 = Integer.MIN_VALUE;
            i3 = Integer.MIN_VALUE;
            i4 = 0;
            int i10 = i9;
            i5 = Integer.MAX_VALUE;
            i6 = Integer.MAX_VALUE;
            i = Integer.MIN_VALUE;
            while (true) {
                int i11 = iArr[i10];
                i4 += iArr2[i11];
                int i12 = (i11 >> 10) & 31;
                int i13 = (i11 >> 5) & 31;
                int i14 = i11 & 31;
                if (i12 > i) {
                    i = i12;
                }
                if (i12 < i8) {
                    i8 = i12;
                }
                if (i13 > i2) {
                    i2 = i13;
                }
                if (i13 < i5) {
                    i5 = i13;
                }
                if (i14 > i3) {
                    i3 = i14;
                }
                if (i14 < i6) {
                    i6 = i14;
                }
                if (i10 == i7) {
                    break;
                } else {
                    i10++;
                }
            }
        } else {
            i = Integer.MIN_VALUE;
            i2 = Integer.MIN_VALUE;
            i3 = Integer.MIN_VALUE;
            i4 = 0;
            i5 = Integer.MAX_VALUE;
            i6 = Integer.MAX_VALUE;
        }
        this.f4056d = i8;
        this.f4057e = i;
        this.f4058f = i5;
        this.f4059g = i2;
        this.f4060h = i6;
        this.f4061i = i3;
        this.f4055c = i4;
    }

    /* JADX INFO: renamed from: b */
    public final int m1664b() {
        return ((this.f4061i - this.f4060h) + 1) * ((this.f4059g - this.f4058f) + 1) * ((this.f4057e - this.f4056d) + 1);
    }
}

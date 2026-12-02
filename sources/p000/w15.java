package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class w15 {

    /* JADX INFO: renamed from: a */
    public final int f37952a;

    /* JADX INFO: renamed from: b */
    public final List f37953b;

    /* JADX INFO: renamed from: c */
    public final long f37954c;

    /* JADX INFO: renamed from: d */
    public final Object f37955d;

    /* JADX INFO: renamed from: e */
    public final lx0 f37956e;

    /* JADX INFO: renamed from: f */
    public final ce4 f37957f;

    /* JADX INFO: renamed from: g */
    public final boolean f37958g = false;

    /* JADX INFO: renamed from: h */
    public final int f37959h;

    /* JADX INFO: renamed from: i */
    public final int[] f37960i;

    /* JADX INFO: renamed from: j */
    public int f37961j;

    /* JADX INFO: renamed from: k */
    public int f37962k;

    public w15(int i, int i2, List list, long j, Object obj, lx0 lx0Var, ce4 ce4Var) {
        this.f37952a = i;
        this.f37953b = list;
        this.f37954c = j;
        this.f37955d = obj;
        this.f37956e = lx0Var;
        this.f37957f = ce4Var;
        int size = list.size();
        int iMax = 0;
        for (int i3 = 0; i3 < size; i3++) {
            l36 l36Var = (l36) list.get(i3);
            iMax = Math.max(iMax, !this.f37958g ? l36Var.f19044j : l36Var.f19043i);
        }
        this.f37959h = iMax;
        this.f37960i = new int[this.f37953b.size() << 1];
        this.f37962k = Integer.MIN_VALUE;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0019  */
    /* JADX INFO: renamed from: a */
    public final void m11232a(int i) {
        this.f37961j += i;
        int[] iArr = this.f37960i;
        int length = iArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (this.f37958g) {
                if (i2 % 2 == 1) {
                    iArr[i2] = iArr[i2] + i;
                }
            } else if (i2 % 2 == 0) {
                iArr[i2] = iArr[i2] + i;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m11233b(int i, int i2, int i3) {
        int i4;
        this.f37961j = i;
        boolean z = this.f37958g;
        this.f37962k = z ? i3 : i2;
        List list = this.f37953b;
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            l36 l36Var = (l36) list.get(i5);
            int i6 = i5 << 1;
            int[] iArr = this.f37960i;
            if (z) {
                iArr[i6] = Math.round((1.0f + (this.f37957f != ce4.f4130i ? 0.0f * (-1.0f) : 0.0f)) * ((i2 - l36Var.f19043i) / 2.0f));
                iArr[i6 + 1] = i;
                i4 = l36Var.f19044j;
            } else {
                iArr[i6] = i;
                int i7 = i6 + 1;
                lx0 lx0Var = this.f37956e;
                if (lx0Var == null) {
                    throw ml1.m7215c("null verticalAlignment");
                }
                iArr[i7] = lx0Var.m6999a(l36Var.f19044j, i3);
                i4 = l36Var.f19043i;
            }
            i += i4;
        }
    }
}

package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fc8 {

    /* JADX INFO: renamed from: a */
    public final gc8 f9199a;

    /* JADX INFO: renamed from: b */
    public final int[] f9200b;

    /* JADX INFO: renamed from: c */
    public final int f9201c;

    /* JADX INFO: renamed from: d */
    public Object[] f9202d;

    /* JADX INFO: renamed from: e */
    public final int f9203e;

    /* JADX INFO: renamed from: f */
    public boolean f9204f;

    /* JADX INFO: renamed from: g */
    public int f9205g;

    /* JADX INFO: renamed from: h */
    public int f9206h;

    /* JADX INFO: renamed from: i */
    public int f9207i;

    /* JADX INFO: renamed from: j */
    public final y04 f9208j;

    /* JADX INFO: renamed from: k */
    public int f9209k;

    /* JADX INFO: renamed from: l */
    public int f9210l;

    /* JADX INFO: renamed from: m */
    public int f9211m;

    /* JADX INFO: renamed from: n */
    public boolean f9212n;

    public fc8(gc8 gc8Var) {
        this.f9199a = gc8Var;
        this.f9200b = gc8Var.f10862i;
        int i = gc8Var.f10863j;
        this.f9201c = i;
        this.f9202d = gc8Var.f10864k;
        this.f9203e = gc8Var.f10865l;
        this.f9206h = i;
        this.f9207i = -1;
        this.f9208j = new y04((byte) 1);
    }

    /* JADX INFO: renamed from: a */
    public final e93 m3386a(int i) {
        ArrayList arrayList = this.f9199a.f10870q;
        int iM4971c = ic8.m4971c(arrayList, i, this.f9201c);
        if (iM4971c >= 0) {
            return (e93) arrayList.get(iM4971c);
        }
        e93 e93Var = new e93(i);
        arrayList.add(-(iM4971c + 1), e93Var);
        return e93Var;
    }

    /* JADX INFO: renamed from: b */
    public final Object m3387b(int[] iArr, int i) {
        int i2 = i * 5;
        int i3 = iArr[i2 + 1];
        if ((268435456 & i3) != 0) {
            return this.f9202d[i2 >= iArr.length ? iArr.length : iArr[i2 + 4] + Integer.bitCount(i3 >> 29)];
        }
        return ti1.f33974a;
    }

    /* JADX INFO: renamed from: c */
    public final void m3388c() {
        this.f9204f = true;
        gc8 gc8Var = this.f9199a;
        if (gc8Var.f10866m <= 0) {
            xi1.m12177a("Unexpected reader close()");
        }
        gc8Var.f10866m--;
        this.f9202d = new Object[0];
    }

    /* JADX INFO: renamed from: d */
    public final boolean m3389d(int i) {
        return (this.f9200b[(i * 5) + 1] & 67108864) != 0;
    }

    /* JADX INFO: renamed from: e */
    public final void m3390e() {
        if (this.f9209k == 0) {
            if (this.f9205g != this.f9206h) {
                xi1.m12177a("endGroup() not called at the end of a group");
            }
            int i = (this.f9207i * 5) + 2;
            int[] iArr = this.f9200b;
            int i2 = iArr[i];
            this.f9207i = i2;
            int i3 = this.f9201c;
            this.f9206h = i2 < 0 ? i3 : iArr[(i2 * 5) + 3] + i2;
            int iM12375d = this.f9208j.m12375d();
            if (iM12375d < 0) {
                this.f9210l = 0;
                this.f9211m = 0;
            } else {
                this.f9210l = iM12375d;
                this.f9211m = i2 >= i3 + (-1) ? this.f9203e : iArr[((i2 + 1) * 5) + 4];
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final Object m3391f() {
        int i = this.f9205g;
        if (i < this.f9206h) {
            return m3387b(this.f9200b, i);
        }
        return 0;
    }

    /* JADX INFO: renamed from: g */
    public final int m3392g() {
        int i = this.f9205g;
        if (i >= this.f9206h) {
            return 0;
        }
        return this.f9200b[i * 5];
    }

    /* JADX INFO: renamed from: h */
    public final Object m3393h(int i, int i2) {
        int[] iArr = this.f9200b;
        int iM4972d = ic8.m4972d(iArr, i);
        int i3 = i + 1;
        int i4 = iM4972d + i2;
        return i4 < (i3 < this.f9201c ? iArr[(i3 * 5) + 4] : this.f9203e) ? this.f9202d[i4] : ti1.f33974a;
    }

    /* JADX INFO: renamed from: i */
    public final int m3394i(int i) {
        return this.f9200b[i * 5];
    }

    /* JADX INFO: renamed from: j */
    public final boolean m3395j(int i) {
        return (this.f9200b[(i * 5) + 1] & 134217728) != 0;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m3396k(int i) {
        return (this.f9200b[(i * 5) + 1] & 536870912) != 0;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m3397l(int i) {
        return (this.f9200b[(i * 5) + 1] & 1073741824) != 0;
    }

    /* JADX INFO: renamed from: m */
    public final Object m3398m() {
        int i;
        if (this.f9209k > 0 || (i = this.f9210l) >= this.f9211m) {
            this.f9212n = false;
            return ti1.f33974a;
        }
        this.f9212n = true;
        Object[] objArr = this.f9202d;
        this.f9210l = i + 1;
        return objArr[i];
    }

    /* JADX INFO: renamed from: n */
    public final Object m3399n(int i) {
        int i2 = i * 5;
        int[] iArr = this.f9200b;
        int i3 = iArr[i2 + 1] & 1073741824;
        if (i3 != 0) {
            return i3 != 0 ? this.f9202d[iArr[i2 + 4]] : ti1.f33974a;
        }
        return null;
    }

    /* JADX INFO: renamed from: o */
    public final int m3400o(int i) {
        return this.f9200b[(i * 5) + 1] & 67108863;
    }

    /* JADX INFO: renamed from: p */
    public final Object m3401p(int[] iArr, int i) {
        int i2 = i * 5;
        int i3 = iArr[i2 + 1];
        if ((536870912 & i3) == 0) {
            return null;
        }
        return this.f9202d[Integer.bitCount(i3 >> 30) + iArr[i2 + 4]];
    }

    /* JADX INFO: renamed from: q */
    public final int m3402q(int i) {
        return this.f9200b[(i * 5) + 2];
    }

    /* JADX INFO: renamed from: r */
    public final void m3403r(int i) {
        if (this.f9209k != 0) {
            xi1.m12177a("Cannot reposition while in an empty region");
        }
        this.f9205g = i;
        int[] iArr = this.f9200b;
        int i2 = this.f9201c;
        int i3 = i < i2 ? iArr[(i * 5) + 2] : -1;
        if (i3 != this.f9207i) {
            this.f9207i = i3;
            if (i3 < 0) {
                this.f9206h = i2;
            } else {
                this.f9206h = iArr[(i3 * 5) + 3] + i3;
            }
            this.f9210l = 0;
            this.f9211m = 0;
        }
    }

    /* JADX INFO: renamed from: s */
    public final int m3404s() {
        if (this.f9209k != 0) {
            xi1.m12177a("Cannot skip while in an empty region");
        }
        int i = this.f9205g;
        int i2 = i * 5;
        int[] iArr = this.f9200b;
        int i3 = iArr[i2 + 1];
        int i4 = (1073741824 & i3) != 0 ? 1 : i3 & 67108863;
        this.f9205g = iArr[i2 + 3] + i;
        return i4;
    }

    /* JADX INFO: renamed from: t */
    public final void m3405t() {
        if (!(this.f9209k == 0)) {
            xi1.m12177a("Cannot skip the enclosing group while in an empty region");
        }
        this.f9205g = this.f9206h;
        this.f9210l = 0;
        this.f9211m = 0;
    }

    public final String toString() {
        int i = this.f9205g;
        int iM3392g = m3392g();
        int i2 = this.f9207i;
        int i3 = this.f9206h;
        StringBuilder sbM10178u = tc5.m10178u("SlotReader(current=", i, ", key=", iM3392g, ", parent=");
        sbM10178u.append(i2);
        sbM10178u.append(", end=");
        sbM10178u.append(i3);
        sbM10178u.append(")");
        return sbM10178u.toString();
    }

    /* JADX INFO: renamed from: u */
    public final void m3406u() {
        if (this.f9209k <= 0) {
            int i = this.f9207i;
            int i2 = this.f9205g;
            int i3 = i2 * 5;
            int[] iArr = this.f9200b;
            if (iArr[i3 + 2] != i) {
                yu6.m12719a("Invalid slot table detected");
            }
            int i4 = this.f9210l;
            int i5 = this.f9211m;
            y04 y04Var = this.f9208j;
            if (i4 == 0 && i5 == 0) {
                y04Var.m12376e(-1);
            } else {
                y04Var.m12376e(i4);
            }
            this.f9207i = i2;
            this.f9206h = iArr[i3 + 3] + i2;
            int i6 = i2 + 1;
            this.f9205g = i6;
            this.f9210l = ic8.m4972d(iArr, i2);
            this.f9211m = i2 >= this.f9201c + (-1) ? this.f9203e : iArr[(i6 * 5) + 4];
        }
    }
}

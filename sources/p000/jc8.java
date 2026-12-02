package p000;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jc8 {

    /* JADX INFO: renamed from: a */
    public final gc8 f16030a;

    /* JADX INFO: renamed from: b */
    public int[] f16031b;

    /* JADX INFO: renamed from: c */
    public Object[] f16032c;

    /* JADX INFO: renamed from: d */
    public ArrayList f16033d;

    /* JADX INFO: renamed from: e */
    public HashMap f16034e;

    /* JADX INFO: renamed from: f */
    public ce5 f16035f;

    /* JADX INFO: renamed from: g */
    public int f16036g;

    /* JADX INFO: renamed from: h */
    public int f16037h;

    /* JADX INFO: renamed from: i */
    public int f16038i;

    /* JADX INFO: renamed from: j */
    public int f16039j;

    /* JADX INFO: renamed from: k */
    public int f16040k;

    /* JADX INFO: renamed from: l */
    public int f16041l;

    /* JADX INFO: renamed from: m */
    public int f16042m;

    /* JADX INFO: renamed from: n */
    public int f16043n;

    /* JADX INFO: renamed from: o */
    public int f16044o;

    /* JADX INFO: renamed from: p */
    public final y04 f16045p;

    /* JADX INFO: renamed from: q */
    public final y04 f16046q;

    /* JADX INFO: renamed from: r */
    public final y04 f16047r;

    /* JADX INFO: renamed from: s */
    public ce5 f16048s;

    /* JADX INFO: renamed from: t */
    public int f16049t;

    /* JADX INFO: renamed from: u */
    public int f16050u;

    /* JADX INFO: renamed from: v */
    public int f16051v;

    /* JADX INFO: renamed from: w */
    public boolean f16052w;

    /* JADX INFO: renamed from: x */
    public be5 f16053x;

    public jc8(gc8 gc8Var) {
        this.f16030a = gc8Var;
        int[] iArr = gc8Var.f10862i;
        this.f16031b = iArr;
        Object[] objArr = gc8Var.f10864k;
        this.f16032c = objArr;
        this.f16033d = gc8Var.f10870q;
        this.f16034e = gc8Var.f10871r;
        this.f16035f = gc8Var.f10872s;
        int i = gc8Var.f10863j;
        this.f16036g = i;
        this.f16037h = (iArr.length / 5) - i;
        int i2 = gc8Var.f10865l;
        this.f16040k = i2;
        this.f16041l = objArr.length - i2;
        this.f16042m = i;
        this.f16045p = new y04((byte) 1);
        this.f16046q = new y04((byte) 1);
        this.f16047r = new y04((byte) 1);
        this.f16050u = i;
        this.f16051v = -1;
    }

    /* JADX INFO: renamed from: h */
    public static int m5561h(int i, int i2, int i3, int i4) {
        return i > i2 ? -(((i4 - i3) - i) + 1) : i;
    }

    /* JADX INFO: renamed from: y */
    public static void m5562y(jc8 jc8Var) {
        int i = jc8Var.f16051v;
        int iM5598q = jc8Var.m5598q(i);
        int[] iArr = jc8Var.f16031b;
        int i2 = (iM5598q * 5) + 1;
        int i3 = iArr[i2];
        if ((i3 & 134217728) == 0) {
            int i4 = (i3 & (-134217729)) | 134217728;
            iArr[i2] = i4;
            if ((i4 & 67108864) != 0) {
                return;
            }
            jc8Var.m5581S(jc8Var.m5566D(iArr, i));
        }
    }

    /* JADX INFO: renamed from: A */
    public final void m5563A(int i) {
        e93 e93Var;
        int i2;
        e93 e93Var2;
        int i3;
        int i4;
        int i5 = this.f16037h;
        int i6 = this.f16036g;
        if (i6 != i) {
            if (!this.f16033d.isEmpty()) {
                int iM5595n = m5595n() - this.f16037h;
                ArrayList arrayList = this.f16033d;
                if (i6 < i) {
                    for (int iM4970b = ic8.m4970b(arrayList, i6, iM5595n); iM4970b < this.f16033d.size() && (i3 = (e93Var2 = (e93) this.f16033d.get(iM4970b)).f7356a) < 0 && (i4 = i3 + iM5595n) < i; iM4970b++) {
                        e93Var2.f7356a = i4;
                    }
                } else {
                    for (int iM4970b2 = ic8.m4970b(arrayList, i, iM5595n); iM4970b2 < this.f16033d.size() && (i2 = (e93Var = (e93) this.f16033d.get(iM4970b2)).f7356a) >= 0; iM4970b2++) {
                        e93Var.f7356a = -(iM5595n - i2);
                    }
                }
            }
            if (i5 > 0) {
                int[] iArr = this.f16031b;
                int i7 = i * 5;
                int i8 = i5 * 5;
                int i9 = i6 * 5;
                if (i < i6) {
                    r00.m9107q(i8 + i7, i7, i9, iArr, iArr);
                } else {
                    r00.m9107q(i9, i9 + i8, i7 + i8, iArr, iArr);
                }
            }
            if (i < i6) {
                i6 = i + i5;
            }
            int iM5595n2 = m5595n();
            if (i6 >= iM5595n2) {
                xi1.m12177a("Check failed");
            }
            while (i6 < iM5595n2) {
                int i10 = (i6 * 5) + 2;
                int i11 = this.f16031b[i10];
                int iM5596o = i11 > -2 ? i11 : (m5596o() + i11) - (-2);
                if (iM5596o >= i) {
                    iM5596o = -((m5596o() - iM5596o) - (-2));
                }
                if (iM5596o != i11) {
                    this.f16031b[i10] = iM5596o;
                }
                i6++;
                if (i6 == i) {
                    i6 += i5;
                }
            }
        }
        this.f16036g = i;
    }

    /* JADX INFO: renamed from: B */
    public final void m5564B(int i, int i2) {
        int i3 = this.f16041l;
        int i4 = this.f16040k;
        int i5 = this.f16042m;
        if (i4 != i) {
            Object[] objArr = this.f16032c;
            if (i < i4) {
                System.arraycopy(objArr, i, objArr, i + i3, i4 - i);
            } else {
                int i6 = i4 + i3;
                System.arraycopy(objArr, i6, objArr, i4, (i + i3) - i6);
            }
        }
        int iMin = Math.min(i2 + 1, m5596o());
        if (i5 != iMin) {
            int length = this.f16032c.length - i3;
            if (iMin < i5) {
                int iM5598q = m5598q(iMin);
                int iM5598q2 = m5598q(i5);
                int i7 = this.f16036g;
                while (iM5598q < iM5598q2) {
                    int i8 = (iM5598q * 5) + 4;
                    int i9 = this.f16031b[i8];
                    if (i9 < 0) {
                        xi1.m12177a("Unexpected anchor value, expected a positive anchor");
                    }
                    this.f16031b[i8] = -((length - i9) + 1);
                    iM5598q++;
                    if (iM5598q == i7) {
                        iM5598q += this.f16037h;
                    }
                }
            } else {
                int iM5598q3 = m5598q(i5);
                int iM5598q4 = m5598q(iMin);
                while (iM5598q3 < iM5598q4) {
                    int i10 = (iM5598q3 * 5) + 4;
                    int i11 = this.f16031b[i10];
                    if (i11 >= 0) {
                        xi1.m12177a("Unexpected anchor value, expected a negative anchor");
                    }
                    this.f16031b[i10] = i11 + length + 1;
                    iM5598q3++;
                    if (iM5598q3 == this.f16036g) {
                        iM5598q3 += this.f16037h;
                    }
                }
            }
            this.f16042m = iMin;
        }
        this.f16040k = i;
    }

    /* JADX INFO: renamed from: C */
    public final Object m5565C(int i) {
        int iM5598q = m5598q(i);
        int[] iArr = this.f16031b;
        if ((iArr[(iM5598q * 5) + 1] & 1073741824) != 0) {
            return this.f16032c[m5589g(m5588f(iArr, iM5598q))];
        }
        return null;
    }

    /* JADX INFO: renamed from: D */
    public final int m5566D(int[] iArr, int i) {
        int i2 = iArr[(m5598q(i) * 5) + 2];
        return i2 > -2 ? i2 : (m5596o() + i2) - (-2);
    }

    /* JADX INFO: renamed from: E */
    public final Object m5567E(Object obj) {
        if (this.f16043n > 0) {
            m5604w(1, this.f16051v);
        }
        Object[] objArr = this.f16032c;
        int i = this.f16038i;
        this.f16038i = i + 1;
        Object obj2 = objArr[m5589g(i)];
        if (this.f16038i > this.f16039j) {
            xi1.m12177a("Writing to an invalid slot");
        }
        this.f16032c[m5589g(this.f16038i - 1)] = obj;
        return obj2;
    }

    /* JADX INFO: renamed from: F */
    public final void m5568F() {
        int i;
        be5 be5Var = this.f16053x;
        if (be5Var != null) {
            while (be5Var.f2555b != 0) {
                int iM9405w = rq4.m9405w(be5Var);
                int iM5598q = m5598q(iM9405w);
                int iM5601t = iM9405w + 1;
                int iM5601t2 = m5601t(iM9405w) + iM9405w;
                while (true) {
                    if (iM5601t >= iM5601t2) {
                        i = 0;
                        break;
                    } else {
                        if ((this.f16031b[(m5598q(iM5601t) * 5) + 1] & 201326592) != 0) {
                            i = 1;
                            break;
                        }
                        iM5601t += m5601t(iM5601t);
                    }
                }
                int[] iArr = this.f16031b;
                int i2 = (iM5598q * 5) + 1;
                int i3 = iArr[i2];
                if (((67108864 & i3) != 0 ? 1 : 0) != i) {
                    iArr[i2] = (i3 & (-67108865)) | (i << 26);
                    int iM5566D = m5566D(iArr, iM9405w);
                    if (iM5566D >= 0) {
                        rq4.m9387e(be5Var, iM5566D);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: G */
    public final boolean m5569G() {
        if (this.f16043n != 0) {
            xi1.m12177a("Cannot remove group while inserting");
        }
        int i = this.f16049t;
        int i2 = this.f16038i;
        int iM5588f = m5588f(this.f16031b, m5598q(i));
        int iM5573K = m5573K();
        m5576N(this.f16051v);
        be5 be5Var = this.f16053x;
        if (be5Var != null) {
            while (true) {
                int i3 = be5Var.f2555b;
                if (i3 == 0) {
                    break;
                }
                if (i3 == 0) {
                    px7.m8571h("IntList is empty.");
                    return false;
                }
                if (be5Var.f2554a[0] < i) {
                    break;
                }
                rq4.m9405w(be5Var);
            }
        }
        boolean zM5570H = m5570H(i, this.f16049t - i);
        m5571I(iM5588f, this.f16038i - iM5588f, i - 1);
        this.f16049t = i;
        this.f16038i = i2;
        this.f16044o -= iM5573K;
        return zM5570H;
    }

    /* JADX INFO: renamed from: H */
    public final boolean m5570H(int i, int i2) {
        boolean z = false;
        if (i2 > 0) {
            ArrayList arrayList = this.f16033d;
            m5563A(i);
            if (!arrayList.isEmpty()) {
                HashMap map = this.f16034e;
                int i3 = i + i2;
                int iM4970b = ic8.m4970b(this.f16033d, i3, m5595n() - this.f16037h);
                if (iM4970b >= this.f16033d.size()) {
                    iM4970b--;
                }
                int i4 = iM4970b + 1;
                int i5 = 0;
                while (iM4970b >= 0) {
                    e93 e93Var = (e93) this.f16033d.get(iM4970b);
                    int iM5585c = m5585c(e93Var);
                    if (iM5585c < i) {
                        break;
                    }
                    if (iM5585c < i3) {
                        e93Var.f7356a = Integer.MIN_VALUE;
                        if (map != null) {
                        }
                        if (i5 == 0) {
                            i5 = iM4970b + 1;
                        }
                        i4 = iM4970b;
                    }
                    iM4970b--;
                }
                z = i4 < i5;
                if (z) {
                    this.f16033d.subList(i4, i5).clear();
                }
            }
            this.f16036g = i;
            this.f16037h += i2;
            int i6 = this.f16042m;
            if (i6 > i) {
                this.f16042m = Math.max(i, i6 - i2);
            }
            int i7 = this.f16050u;
            if (i7 >= this.f16036g) {
                this.f16050u = i7 - i2;
            }
            int i8 = this.f16051v;
            if (i8 >= 0 && (this.f16031b[(m5598q(i8) * 5) + 1] & 67108864) != 0) {
                m5581S(i8);
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: I */
    public final void m5571I(int i, int i2, int i3) {
        if (i2 > 0) {
            int i4 = this.f16041l;
            int i5 = i + i2;
            m5564B(i5, i3);
            this.f16040k = i;
            this.f16041l = i4 + i2;
            Arrays.fill(this.f16032c, i, i5, (Object) null);
            int i6 = this.f16039j;
            if (i6 >= i) {
                this.f16039j = i6 - i2;
            }
        }
    }

    /* JADX INFO: renamed from: J */
    public final Object m5572J(int i, int i2, Object obj) {
        int iM5575M = m5575M(this.f16031b, m5598q(i));
        int iM5588f = m5588f(this.f16031b, m5598q(i + 1));
        int i3 = iM5575M + i2;
        if (i3 < iM5575M || i3 >= iM5588f) {
            xi1.m12177a("Write to an invalid slot index " + i2 + " for group " + i);
        }
        int iM5589g = m5589g(i3);
        Object[] objArr = this.f16032c;
        Object obj2 = objArr[iM5589g];
        objArr[iM5589g] = obj;
        return obj2;
    }

    /* JADX INFO: renamed from: K */
    public final int m5573K() {
        int iM5598q = m5598q(this.f16049t);
        int i = this.f16049t;
        int[] iArr = this.f16031b;
        int i2 = iM5598q * 5;
        int i3 = iArr[i2 + 3] + i;
        this.f16049t = i3;
        this.f16038i = m5588f(iArr, m5598q(i3));
        int i4 = this.f16031b[i2 + 1];
        if ((1073741824 & i4) != 0) {
            return 1;
        }
        return i4 & 67108863;
    }

    /* JADX INFO: renamed from: L */
    public final void m5574L() {
        int i = this.f16050u;
        this.f16049t = i;
        this.f16038i = m5588f(this.f16031b, m5598q(i));
    }

    /* JADX INFO: renamed from: M */
    public final int m5575M(int[] iArr, int i) {
        if (i >= m5595n()) {
            return this.f16032c.length - this.f16041l;
        }
        int iM4972d = ic8.m4972d(iArr, i);
        return iM4972d < 0 ? (this.f16032c.length - this.f16041l) + iM4972d + 1 : iM4972d;
    }

    /* JADX INFO: renamed from: N */
    public final m93 m5576N(int i) {
        e93 e93VarM5579Q;
        HashMap map = this.f16034e;
        if (map == null || (e93VarM5579Q = m5579Q(i)) == null) {
            return null;
        }
        return (m93) map.get(e93VarM5579Q);
    }

    /* JADX INFO: renamed from: O */
    public final void m5577O() {
        if (this.f16043n != 0) {
            xi1.m12177a("Key must be supplied when inserting");
        }
        C0769up c0769up = ti1.f33974a;
        m5578P(0, c0769up, false, c0769up);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: P */
    public final void m5578P(int i, Object obj, boolean z, Object obj2) {
        int i2;
        int i3 = this.f16051v;
        byte b = this.f16043n > 0;
        this.f16047r.m12376e(this.f16044o);
        C0769up c0769up = ti1.f33974a;
        if (b == true) {
            int i4 = this.f16049t;
            int iM5588f = m5588f(this.f16031b, m5598q(i4));
            m5603v(1);
            this.f16038i = iM5588f;
            this.f16039j = iM5588f;
            int iM5598q = m5598q(i4);
            int i5 = obj != c0769up ? 1 : 0;
            int i6 = (z || obj2 == c0769up) ? 0 : 1;
            int iM5561h = m5561h(iM5588f, this.f16040k, this.f16041l, this.f16032c.length);
            if (iM5561h >= 0 && this.f16042m < i4) {
                iM5561h = -(((this.f16032c.length - this.f16041l) - iM5561h) + 1);
            }
            int[] iArr = this.f16031b;
            int i7 = this.f16051v;
            int i8 = iM5598q * 5;
            iArr[i8] = i;
            iArr[i8 + 1] = ((z ? 1 : 0) << 30) | (i5 << 29) | (i6 << 28);
            iArr[i8 + 2] = i7;
            iArr[i8 + 3] = 0;
            iArr[i8 + 4] = iM5561h;
            int i9 = (z ? 1 : 0) + i5 + i6;
            if (i9 > 0) {
                m5604w(i9, i4);
                Object[] objArr = this.f16032c;
                int i10 = this.f16038i;
                if (z) {
                    objArr[i10] = obj2;
                    i10++;
                }
                if (i5 != 0) {
                    objArr[i10] = obj;
                    i10++;
                }
                if (i6 != 0) {
                    objArr[i10] = obj2;
                    i10++;
                }
                this.f16038i = i10;
            }
            this.f16044o = 0;
            i2 = i4 + 1;
            this.f16051v = i4;
            this.f16049t = i2;
            if (i3 >= 0) {
                m5576N(i3);
            }
        } else {
            this.f16045p.m12376e(i3);
            this.f16046q.m12376e((m5595n() - this.f16037h) - this.f16050u);
            int i11 = this.f16049t;
            int iM5598q2 = m5598q(i11);
            if (!z14.m12812k(obj2, c0769up)) {
                if (z) {
                    m5582T(this.f16049t, obj2);
                } else {
                    m5580R(obj2);
                }
            }
            this.f16038i = m5575M(this.f16031b, iM5598q2);
            this.f16039j = m5588f(this.f16031b, m5598q(this.f16049t + 1));
            int[] iArr2 = this.f16031b;
            int i12 = iM5598q2 * 5;
            this.f16044o = iArr2[i12 + 1] & 67108863;
            this.f16051v = i11;
            this.f16049t = i11 + 1;
            i2 = i11 + iArr2[i12 + 3];
        }
        this.f16050u = i2;
    }

    /* JADX INFO: renamed from: Q */
    public final e93 m5579Q(int i) {
        ArrayList arrayList;
        int iM4971c;
        if (i < 0 || i >= m5596o() || (iM4971c = ic8.m4971c((arrayList = this.f16033d), i, m5596o())) < 0) {
            return null;
        }
        return (e93) arrayList.get(iM4971c);
    }

    /* JADX INFO: renamed from: R */
    public final void m5580R(Object obj) {
        int iM5598q = m5598q(this.f16049t);
        int i = (iM5598q * 5) + 1;
        if ((this.f16031b[i] & 268435456) == 0) {
            xi1.m12177a("Updating the data of a group that was not created with a data slot");
        }
        Object[] objArr = this.f16032c;
        int[] iArr = this.f16031b;
        objArr[m5589g(Integer.bitCount(iArr[i] >> 29) + m5588f(iArr, iM5598q))] = obj;
    }

    /* JADX INFO: renamed from: S */
    public final void m5581S(int i) {
        if (i >= 0) {
            be5 be5Var = this.f16053x;
            if (be5Var == null) {
                be5Var = new be5();
                this.f16053x = be5Var;
            }
            rq4.m9387e(be5Var, i);
        }
    }

    /* JADX INFO: renamed from: T */
    public final void m5582T(int i, Object obj) {
        int iM5598q = m5598q(i);
        int[] iArr = this.f16031b;
        if (iM5598q >= iArr.length || (iArr[(iM5598q * 5) + 1] & 1073741824) == 0) {
            xi1.m12177a("Updating the node of a group at " + i + " that was not created with as a node group");
        }
        this.f16032c[m5589g(m5588f(this.f16031b, iM5598q))] = obj;
    }

    /* JADX INFO: renamed from: a */
    public final void m5583a(int i) {
        if (i < 0) {
            xi1.m12177a("Cannot seek backwards");
        }
        if (this.f16043n > 0) {
            yu6.m12720b("Cannot call seek() while inserting");
        }
        if (i == 0) {
            return;
        }
        int i2 = this.f16049t + i;
        int i3 = this.f16051v;
        if (i2 < i3 || i2 > this.f16050u) {
            xi1.m12177a("Cannot seek outside the current group (" + i3 + "-" + this.f16050u + ")");
        }
        this.f16049t = i2;
        int iM5588f = m5588f(this.f16031b, m5598q(i2));
        this.f16038i = iM5588f;
        this.f16039j = iM5588f;
    }

    /* JADX INFO: renamed from: b */
    public final e93 m5584b(int i) {
        ArrayList arrayList = this.f16033d;
        int iM4971c = ic8.m4971c(arrayList, i, m5596o());
        if (iM4971c >= 0) {
            return (e93) arrayList.get(iM4971c);
        }
        if (i > this.f16036g) {
            i = -(m5596o() - i);
        }
        e93 e93Var = new e93(i);
        arrayList.add(-(iM4971c + 1), e93Var);
        return e93Var;
    }

    /* JADX INFO: renamed from: c */
    public final int m5585c(e93 e93Var) {
        int i = e93Var.f7356a;
        return i < 0 ? m5596o() + i : i;
    }

    /* JADX INFO: renamed from: d */
    public final void m5586d() {
        int i = this.f16043n;
        this.f16043n = i + 1;
        if (i == 0) {
            this.f16046q.m12376e((m5595n() - this.f16037h) - this.f16050u);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m5587e(boolean z) {
        this.f16052w = true;
        if (z && this.f16045p.f41105b == 0) {
            m5563A(m5596o());
            m5564B(this.f16032c.length - this.f16041l, this.f16036g);
            int i = this.f16040k;
            Arrays.fill(this.f16032c, i, this.f16041l + i, (Object) null);
            m5568F();
        }
        int[] iArr = this.f16031b;
        int i2 = this.f16036g;
        Object[] objArr = this.f16032c;
        int i3 = this.f16040k;
        ArrayList arrayList = this.f16033d;
        HashMap map = this.f16034e;
        ce5 ce5Var = this.f16035f;
        gc8 gc8Var = this.f16030a;
        if (!gc8Var.f10868o) {
            yu6.m12719a("Unexpected writer close()");
        }
        gc8Var.f10868o = false;
        gc8Var.f10862i = iArr;
        gc8Var.f10863j = i2;
        gc8Var.f10864k = objArr;
        gc8Var.f10865l = i3;
        gc8Var.f10870q = arrayList;
        gc8Var.f10871r = map;
        gc8Var.f10872s = ce5Var;
    }

    /* JADX INFO: renamed from: f */
    public final int m5588f(int[] iArr, int i) {
        if (i >= m5595n()) {
            return this.f16032c.length - this.f16041l;
        }
        int i2 = iArr[(i * 5) + 4];
        return i2 < 0 ? (this.f16032c.length - this.f16041l) + i2 + 1 : i2;
    }

    /* JADX INFO: renamed from: g */
    public final int m5589g(int i) {
        return (this.f16041l * (i < this.f16040k ? 0 : 1)) + i;
    }

    /* JADX INFO: renamed from: i */
    public final void m5590i() {
        pe5 pe5Var;
        boolean z = this.f16043n > 0;
        int i = this.f16049t;
        int i2 = this.f16050u;
        int i3 = this.f16051v;
        int iM5598q = m5598q(i3);
        int i4 = this.f16044o;
        int i5 = i - i3;
        int i6 = iM5598q * 5;
        int i7 = i6 + 1;
        boolean z2 = (this.f16031b[i7] & 1073741824) != 0;
        y04 y04Var = this.f16047r;
        if (z) {
            ce5 ce5Var = this.f16048s;
            if (ce5Var != null && (pe5Var = (pe5) ce5Var.m7396b(i3)) != null) {
                Object[] objArr = pe5Var.f27193a;
                int i8 = pe5Var.f27194b;
                for (int i9 = 0; i9 < i8; i9++) {
                    m5567E(objArr[i9]);
                }
            }
            int[] iArr = this.f16031b;
            iArr[i6 + 3] = i5;
            ic8.m4974f(iM5598q, i4, iArr);
            int iM12375d = y04Var.m12375d();
            if (z2) {
                i4 = 1;
            }
            this.f16044o = iM12375d + i4;
            int iM5566D = m5566D(this.f16031b, i3);
            this.f16051v = iM5566D;
            int iM5596o = iM5566D < 0 ? m5596o() : m5598q(iM5566D + 1);
            int iM5588f = iM5596o >= 0 ? m5588f(this.f16031b, iM5596o) : 0;
            this.f16038i = iM5588f;
            this.f16039j = iM5588f;
            return;
        }
        if (i != i2) {
            xi1.m12177a("Expected to be at the end of a group");
        }
        int[] iArr2 = this.f16031b;
        int i10 = i6 + 3;
        int i11 = iArr2[i10];
        int i12 = iArr2[i7] & 67108863;
        iArr2[i10] = i5;
        ic8.m4974f(iM5598q, i4, iArr2);
        int iM12375d2 = this.f16045p.m12375d();
        this.f16050u = (m5595n() - this.f16037h) - this.f16046q.m12375d();
        this.f16051v = iM12375d2;
        int iM5566D2 = m5566D(this.f16031b, i3);
        int iM12375d3 = y04Var.m12375d();
        this.f16044o = iM12375d3;
        if (iM5566D2 == iM12375d2) {
            this.f16044o = iM12375d3 + (z2 ? 0 : i4 - i12);
            return;
        }
        int i13 = i5 - i11;
        int i14 = z2 ? 0 : i4 - i12;
        if (i13 != 0 || i14 != 0) {
            while (iM5566D2 != 0 && iM5566D2 != iM12375d2 && (i14 != 0 || i13 != 0)) {
                int iM5598q2 = m5598q(iM5566D2);
                if (i13 != 0) {
                    int[] iArr3 = this.f16031b;
                    int i15 = (iM5598q2 * 5) + 3;
                    iArr3[i15] = iArr3[i15] + i13;
                }
                if (i14 != 0) {
                    int[] iArr4 = this.f16031b;
                    ic8.m4974f(iM5598q2, (iArr4[(iM5598q2 * 5) + 1] & 67108863) + i14, iArr4);
                }
                int[] iArr5 = this.f16031b;
                if ((iArr5[(iM5598q2 * 5) + 1] & 1073741824) != 0) {
                    i14 = 0;
                }
                iM5566D2 = m5566D(iArr5, iM5566D2);
            }
        }
        this.f16044o += i14;
    }

    /* JADX INFO: renamed from: j */
    public final void m5591j() {
        if (this.f16043n <= 0) {
            yu6.m12720b("Unbalanced begin/end insert");
        }
        int i = this.f16043n - 1;
        this.f16043n = i;
        if (i == 0) {
            if (this.f16047r.f41105b != this.f16045p.f41105b) {
                xi1.m12177a("startGroup/endGroup mismatch while inserting");
            }
            this.f16050u = (m5595n() - this.f16037h) - this.f16046q.m12375d();
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m5592k(int i) {
        boolean z = false;
        if (!(this.f16043n <= 0)) {
            xi1.m12177a("Cannot call ensureStarted() while inserting");
        }
        int i2 = this.f16051v;
        if (i2 != i) {
            if (i >= i2 && i < this.f16050u) {
                z = true;
            }
            if (!z) {
                xi1.m12177a("Started group at " + i + " must be a subgroup of the group at " + i2);
            }
            int i3 = this.f16049t;
            int i4 = this.f16038i;
            int i5 = this.f16039j;
            this.f16049t = i;
            m5577O();
            this.f16049t = i3;
            this.f16038i = i4;
            this.f16039j = i5;
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m5593l(int i, int i2, int i3) {
        if (i >= this.f16036g) {
            i = -((m5596o() - i) + 2);
        }
        while (i3 < i2) {
            this.f16031b[(m5598q(i3) * 5) + 2] = i;
            int i4 = this.f16031b[(m5598q(i3) * 5) + 3] + i3;
            m5593l(i3, i4, i3 + 1);
            i3 = i4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x009d  */
    /* JADX INFO: renamed from: m */
    public final void m5594m(int i, m83 m83Var) {
        int i2;
        int i3;
        int i4;
        int iM5566D = m5566D(this.f16031b, i);
        int iM5596o = m5596o();
        int iM5601t = m5601t(i) + i;
        int i5 = i;
        de5 de5Var = null;
        be5 be5Var = null;
        while (i5 < iM5601t) {
            int iM5588f = m5588f(this.f16031b, m5598q(i5));
            int i6 = i5 + 1;
            int iM5588f2 = m5588f(this.f16031b, m5598q(i6));
            while (iM5588f < iM5588f2) {
                Object obj = this.f16032c[m5589g(iM5588f)];
                if (obj instanceof o93) {
                    o93 o93Var = (o93) obj;
                    if (!(o93Var instanceof o93)) {
                        o93Var = null;
                    }
                    if (o93Var == null) {
                        xi1.m12178b("Inconsistent composition");
                        fr2.m3617p();
                        return;
                    }
                    int i7 = o93Var.f25020b;
                    if (i7 >= 0) {
                        int iM5601t2 = m5601t(i5) + i5;
                        int i8 = i6;
                        int i9 = 0;
                        while (i8 < iM5601t2 && i9 < i7) {
                            int iM5598q = m5598q(i8);
                            int i10 = iM5566D;
                            int[] iArr = this.f16031b;
                            int i11 = iM5598q * 5;
                            i8 = iArr[i11 + 3] + i8;
                            if (i8 < iM5601t2 && (iArr[i11 + 1] & 536870912) == 0) {
                                i9++;
                            }
                            iM5566D = i10;
                        }
                        i4 = iM5566D;
                        if (de5Var == null) {
                            int[] iArr2 = w04.f37897a;
                            de5Var = new de5();
                        }
                        if (be5Var == null) {
                            be5Var = new be5();
                        }
                        de5Var.m2345a(i8);
                        be5Var.m1122a(i8);
                        be5Var.m1122a(iM5588f);
                    } else {
                        i4 = iM5566D;
                        m83Var.mo5o(Integer.valueOf(iM5588f), obj);
                    }
                } else {
                    i4 = iM5566D;
                    m83Var.mo5o(Integer.valueOf(iM5588f), obj);
                }
                iM5588f++;
                iM5566D = i4;
            }
            int i12 = iM5566D;
            iM5566D = i6 < iM5596o ? m5566D(this.f16031b, i6) : -1;
            if (iM5566D != i5) {
                int iM5566D2 = i12;
                while (true) {
                    if (be5Var == null || de5Var == null || !de5Var.m2350f(i5)) {
                        i2 = iM5596o;
                    } else {
                        int i13 = be5Var.f2555b;
                        int i14 = i13 / 2;
                        int i15 = 0;
                        int i16 = 0;
                        while (i15 < i14) {
                            int i17 = i15 << 1;
                            int i18 = iM5596o;
                            int iM1124c = be5Var.m1124c(i17);
                            if (iM1124c == i5) {
                                int iM1124c2 = be5Var.m1124c(i17 + 1);
                                m83Var.mo5o(Integer.valueOf(iM1124c2), this.f16032c[m5589g(iM1124c2)]);
                            } else if (i17 != i16) {
                                int i19 = i16 + 1;
                                be5Var.m1127f(i16, iM1124c);
                                i16 += 2;
                                be5Var.m1127f(i19, be5Var.m1124c(i17 + 1));
                            } else {
                                i16 += 2;
                            }
                            i15++;
                            m83Var = m83Var;
                            iM5596o = i18;
                        }
                        i2 = iM5596o;
                        if (i16 != i13) {
                            if (i16 < 0 || i16 > (i3 = be5Var.f2555b) || i13 < 0 || i13 > i3) {
                                fr2.m3616o("Index must be between 0 and size");
                                return;
                            }
                            if (i13 < i16) {
                                fr2.m3618q("The end index must be < start index");
                                return;
                            } else if (i13 != i16) {
                                if (i13 < i3) {
                                    int[] iArr3 = be5Var.f2554a;
                                    r00.m9107q(i16, i13, i3, iArr3, iArr3);
                                }
                                be5Var.f2555b -= i13 - i16;
                            }
                        }
                    }
                    if (i5 == i || iM5566D2 == iM5566D) {
                        break;
                    }
                    i5 = iM5566D2;
                    iM5596o = i2;
                    iM5566D2 = m5566D(this.f16031b, iM5566D2);
                    m83Var = m83Var;
                }
            } else {
                i2 = iM5596o;
            }
            i5 = i6;
            iM5596o = i2;
        }
    }

    /* JADX INFO: renamed from: n */
    public final int m5595n() {
        return this.f16031b.length / 5;
    }

    /* JADX INFO: renamed from: o */
    public final int m5596o() {
        return m5595n() - this.f16037h;
    }

    /* JADX INFO: renamed from: p */
    public final Object m5597p(int i) {
        int iM5598q = m5598q(i);
        int[] iArr = this.f16031b;
        int i2 = (iM5598q * 5) + 1;
        if ((iArr[i2] & 268435456) == 0) {
            return ti1.f33974a;
        }
        return this.f16032c[Integer.bitCount(iArr[i2] >> 29) + m5588f(iArr, iM5598q)];
    }

    /* JADX INFO: renamed from: q */
    public final int m5598q(int i) {
        return (this.f16037h * (i < this.f16036g ? 0 : 1)) + i;
    }

    /* JADX INFO: renamed from: r */
    public final int m5599r(int i) {
        return this.f16031b[m5598q(i) * 5];
    }

    /* JADX INFO: renamed from: s */
    public final Object m5600s(int i) {
        int iM5598q = m5598q(i);
        int[] iArr = this.f16031b;
        int i2 = iM5598q * 5;
        int i3 = iArr[i2 + 1];
        if ((536870912 & i3) == 0) {
            return null;
        }
        return this.f16032c[Integer.bitCount(i3 >> 30) + iArr[i2 + 4]];
    }

    /* JADX INFO: renamed from: t */
    public final int m5601t(int i) {
        return this.f16031b[(m5598q(i) * 5) + 3];
    }

    public final String toString() {
        int i = this.f16049t;
        int i2 = this.f16050u;
        int iM5596o = m5596o();
        int i3 = this.f16036g;
        int i4 = this.f16037h + i3;
        StringBuilder sbM10178u = tc5.m10178u("SlotWriter(current = ", i, " end=", i2, " size = ");
        sbM10178u.append(iM5596o);
        sbM10178u.append(" gap=");
        sbM10178u.append(i3);
        sbM10178u.append("-");
        return tc5.m10171n(sbM10178u, i4, ")");
    }

    /* JADX INFO: renamed from: u */
    public final boolean m5602u(int i, int i2) {
        int iM5595n;
        int iM5601t;
        if (i2 == this.f16051v) {
            iM5595n = this.f16050u;
        } else {
            y04 y04Var = this.f16045p;
            if (i2 > y04Var.m12374c(0)) {
                iM5601t = m5601t(i2);
            } else {
                int[] iArr = y04Var.f41104a;
                int iMin = Math.min(iArr.length, y04Var.f41105b);
                int i3 = 0;
                while (true) {
                    if (i3 >= iMin) {
                        i3 = -1;
                        break;
                    }
                    if (iArr[i3] == i2) {
                        break;
                    }
                    i3++;
                }
                if (i3 < 0) {
                    iM5601t = m5601t(i2);
                } else {
                    iM5595n = (m5595n() - this.f16037h) - this.f16046q.f41104a[i3];
                }
            }
            iM5595n = iM5601t + i2;
        }
        return i > i2 && i < iM5595n;
    }

    /* JADX INFO: renamed from: v */
    public final void m5603v(int i) {
        if (i > 0) {
            int i2 = this.f16049t;
            m5563A(i2);
            int i3 = this.f16036g;
            int i4 = this.f16037h;
            int[] iArr = this.f16031b;
            int length = iArr.length / 5;
            int i5 = length - i4;
            if (i4 < i) {
                int iMax = Math.max(Math.max(length << 1, i5 + i), 32);
                int[] iArr2 = new int[iMax * 5];
                int i6 = iMax - i5;
                r00.m9107q(0, 0, i3 * 5, iArr, iArr2);
                r00.m9107q((i3 + i6) * 5, (i4 + i3) * 5, length * 5, iArr, iArr2);
                this.f16031b = iArr2;
                i4 = i6;
                iArr = iArr2;
            }
            int i7 = this.f16050u;
            if (i7 >= i3) {
                this.f16050u = i7 + i;
            }
            int i8 = i3 + i;
            this.f16036g = i8;
            this.f16037h = i4 - i;
            int iM5561h = m5561h(i5 > 0 ? m5588f(iArr, m5598q(i2 + i)) : 0, this.f16042m >= i3 ? this.f16040k : 0, this.f16041l, this.f16032c.length);
            for (int i9 = i3; i9 < i8; i9++) {
                this.f16031b[(i9 * 5) + 4] = iM5561h;
            }
            int i10 = this.f16042m;
            if (i10 >= i3) {
                this.f16042m = i10 + i;
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m5604w(int i, int i2) {
        if (i > 0) {
            m5564B(this.f16038i, i2);
            int i3 = this.f16040k;
            int i4 = this.f16041l;
            if (i4 < i) {
                Object[] objArr = this.f16032c;
                int length = objArr.length;
                int i5 = length - i4;
                int iMax = Math.max(Math.max(length << 1, i5 + i), 32);
                Object[] objArr2 = new Object[iMax];
                for (int i6 = 0; i6 < iMax; i6++) {
                    objArr2[i6] = null;
                }
                int i7 = iMax - i5;
                int i8 = i4 + i3;
                System.arraycopy(objArr, 0, objArr2, 0, i3);
                System.arraycopy(objArr, i8, objArr2, i3 + i7, length - i8);
                this.f16032c = objArr2;
                i4 = i7;
            }
            int i9 = this.f16039j;
            if (i9 >= i3) {
                this.f16039j = i9 + i;
            }
            this.f16040k = i3 + i;
            this.f16041l = i4 - i;
        }
    }

    /* JADX INFO: renamed from: x */
    public final boolean m5605x(int i) {
        return (this.f16031b[(m5598q(i) * 5) + 1] & 1073741824) != 0;
    }

    /* JADX INFO: renamed from: z */
    public final void m5606z(gc8 gc8Var, int i) {
        if (this.f16043n <= 0) {
            xi1.m12177a("Check failed");
        }
        boolean z = false;
        byte b = 0;
        byte b2 = 0;
        if (i == 0 && this.f16049t == 0 && this.f16030a.f10863j == 0) {
            int[] iArr = gc8Var.f10862i;
            int i2 = iArr[(i * 5) + 3];
            int i3 = gc8Var.f10863j;
            if (i2 == i3) {
                int[] iArr2 = this.f16031b;
                Object[] objArr = this.f16032c;
                ArrayList arrayList = this.f16033d;
                HashMap map = this.f16034e;
                ce5 ce5Var = this.f16035f;
                Object[] objArr2 = gc8Var.f10864k;
                int i4 = gc8Var.f10865l;
                HashMap map2 = gc8Var.f10871r;
                ce5 ce5Var2 = gc8Var.f10872s;
                this.f16031b = iArr;
                this.f16032c = objArr2;
                this.f16033d = gc8Var.f10870q;
                this.f16036g = i3;
                this.f16037h = (iArr.length / 5) - i3;
                this.f16040k = i4;
                this.f16041l = objArr2.length - i4;
                this.f16042m = i3;
                this.f16034e = map2;
                this.f16035f = ce5Var2;
                gc8Var.f10862i = iArr2;
                gc8Var.f10863j = b2 == true ? 1 : 0;
                gc8Var.f10864k = objArr;
                gc8Var.f10865l = b == true ? 1 : 0;
                gc8Var.f10870q = arrayList;
                gc8Var.f10871r = map;
                gc8Var.f10872s = ce5Var;
                return;
            }
        }
        jc8 jc8VarM4015g = gc8Var.m4015g();
        try {
            fy4.m3772q0(jc8VarM4015g, i, this, true, true, false);
            boolean z2 = true;
        } finally {
            jc8VarM4015g.m5587e(z);
        }
    }
}

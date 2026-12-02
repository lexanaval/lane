package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class s89 {

    /* JADX INFO: renamed from: e */
    public static final s89 f31799e = new s89(0, 0, new Object[0], null);

    /* JADX INFO: renamed from: a */
    public int f31800a;

    /* JADX INFO: renamed from: b */
    public int f31801b;

    /* JADX INFO: renamed from: c */
    public final C0431ll f31802c;

    /* JADX INFO: renamed from: d */
    public Object[] f31803d;

    public s89(int i, int i2, Object[] objArr, C0431ll c0431ll) {
        this.f31800a = i;
        this.f31801b = i2;
        this.f31802c = c0431ll;
        this.f31803d = objArr;
    }

    /* JADX INFO: renamed from: j */
    public static s89 m9680j(int i, Object obj, Object obj2, int i2, Object obj3, Object obj4, int i3, C0431ll c0431ll) {
        if (i3 > 30) {
            return new s89(0, 0, new Object[]{obj, obj2, obj3, obj4}, c0431ll);
        }
        int iM5956m = k15.m5956m(i, i3);
        int iM5956m2 = k15.m5956m(i2, i3);
        if (iM5956m != iM5956m2) {
            return new s89((1 << iM5956m) | (1 << iM5956m2), 0, iM5956m < iM5956m2 ? new Object[]{obj, obj2, obj3, obj4} : new Object[]{obj3, obj4, obj, obj2}, c0431ll);
        }
        return new s89(0, 1 << iM5956m, new Object[]{m9680j(i, obj, obj2, i2, obj3, obj4, i3 + 5, c0431ll)}, c0431ll);
    }

    /* JADX INFO: renamed from: a */
    public final Object[] m9681a(int i, int i2, int i3, Object obj, Object obj2, int i4, C0431ll c0431ll) {
        Object obj3 = this.f31803d[i];
        s89 s89VarM9680j = m9680j(obj3 != null ? obj3.hashCode() : 0, obj3, m9703x(i), i3, obj, obj2, i4 + 5, c0431ll);
        int iM9699t = m9699t(i2);
        int i5 = iM9699t + 1;
        Object[] objArr = this.f31803d;
        Object[] objArr2 = new Object[objArr.length - 1];
        r00.m9118w(0, i, 6, objArr, objArr2);
        r00.m9109r(i, i + 2, i5, objArr, objArr2);
        objArr2[iM9699t - 1] = s89VarM9680j;
        r00.m9109r(iM9699t, i5, objArr.length, objArr, objArr2);
        return objArr2;
    }

    /* JADX INFO: renamed from: b */
    public final int m9682b() {
        if (this.f31801b == 0) {
            return this.f31803d.length / 2;
        }
        int iBitCount = Integer.bitCount(this.f31800a);
        int length = this.f31803d.length;
        for (int i = iBitCount << 1; i < length; i++) {
            iBitCount += m9698s(i).m9682b();
        }
        return iBitCount;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m9683c(Object obj) {
        q04 q04VarM7739C = nv4.m7739C(2, nv4.m7740D(0, this.f31803d.length));
        int i = q04VarM7739C.f28185i;
        int i2 = q04VarM7739C.f28186j;
        int i3 = q04VarM7739C.f28187k;
        if ((i3 > 0 && i <= i2) || (i3 < 0 && i2 <= i)) {
            while (!z14.m12812k(obj, this.f31803d[i])) {
                if (i != i2) {
                    i += i3;
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m9684d(int i, int i2, Object obj) {
        int iM5956m = 1 << k15.m5956m(i, i2);
        if (m9688h(iM5956m)) {
            return z14.m12812k(obj, this.f31803d[m9686f(iM5956m)]);
        }
        if (!m9689i(iM5956m)) {
            return false;
        }
        s89 s89VarM9698s = m9698s(m9699t(iM5956m));
        return i2 == 30 ? s89VarM9698s.m9683c(obj) : s89VarM9698s.m9684d(i, i2 + 5, obj);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m9685e(s89 s89Var) {
        if (this == s89Var) {
            return true;
        }
        if (this.f31801b == s89Var.f31801b && this.f31800a == s89Var.f31800a) {
            int length = this.f31803d.length;
            for (int i = 0; i < length; i++) {
                if (this.f31803d[i] == s89Var.f31803d[i]) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final int m9686f(int i) {
        return Integer.bitCount(this.f31800a & (i - 1)) << 1;
    }

    /* JADX INFO: renamed from: g */
    public final Object m9687g(int i, int i2, Object obj) {
        int iM5956m = 1 << k15.m5956m(i, i2);
        if (m9688h(iM5956m)) {
            int iM9686f = m9686f(iM5956m);
            if (z14.m12812k(obj, this.f31803d[iM9686f])) {
                return m9703x(iM9686f);
            }
            return null;
        }
        if (!m9689i(iM5956m)) {
            return null;
        }
        s89 s89VarM9698s = m9698s(m9699t(iM5956m));
        if (i2 != 30) {
            return s89VarM9698s.m9687g(i, i2 + 5, obj);
        }
        q04 q04VarM7739C = nv4.m7739C(2, nv4.m7740D(0, s89VarM9698s.f31803d.length));
        int i3 = q04VarM7739C.f28185i;
        int i4 = q04VarM7739C.f28186j;
        int i5 = q04VarM7739C.f28187k;
        if ((i5 <= 0 || i3 > i4) && (i5 >= 0 || i4 > i3)) {
            return null;
        }
        while (!z14.m12812k(obj, s89VarM9698s.f31803d[i3])) {
            if (i3 == i4) {
                return null;
            }
            i3 += i5;
        }
        return s89VarM9698s.m9703x(i3);
    }

    /* JADX INFO: renamed from: h */
    public final boolean m9688h(int i) {
        return (this.f31800a & i) != 0;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m9689i(int i) {
        return (this.f31801b & i) != 0;
    }

    /* JADX INFO: renamed from: k */
    public final s89 m9690k(int i, q16 q16Var) {
        q16Var.m8598d(q16Var.f28224n - 1);
        q16Var.f28222l = m9703x(i);
        Object[] objArr = this.f31803d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.f31802c != q16Var.f28220j) {
            return new s89(0, 0, k15.m5962s(i, objArr), q16Var.f28220j);
        }
        this.f31803d = k15.m5962s(i, objArr);
        return this;
    }

    /* JADX INFO: renamed from: l */
    public final s89 m9691l(int i, Object obj, Object obj2, int i2, q16 q16Var) {
        q16 q16Var2;
        s89 s89VarM9691l;
        int iM5956m = 1 << k15.m5956m(i, i2);
        boolean zM9688h = m9688h(iM5956m);
        C0431ll c0431ll = this.f31802c;
        if (zM9688h) {
            int iM9686f = m9686f(iM5956m);
            if (!z14.m12812k(obj, this.f31803d[iM9686f])) {
                q16Var.m8598d(q16Var.f28224n + 1);
                C0431ll c0431ll2 = q16Var.f28220j;
                if (c0431ll != c0431ll2) {
                    return new s89(this.f31800a ^ iM5956m, this.f31801b | iM5956m, m9681a(iM9686f, iM5956m, i, obj, obj2, i2, c0431ll2), c0431ll2);
                }
                this.f31803d = m9681a(iM9686f, iM5956m, i, obj, obj2, i2, c0431ll2);
                this.f31800a ^= iM5956m;
                this.f31801b |= iM5956m;
                return this;
            }
            q16Var.f28222l = m9703x(iM9686f);
            if (m9703x(iM9686f) == obj2) {
                return this;
            }
            if (c0431ll == q16Var.f28220j) {
                this.f31803d[iM9686f + 1] = obj2;
                return this;
            }
            q16Var.f28223m++;
            Object[] objArr = this.f31803d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            objArrCopyOf[iM9686f + 1] = obj2;
            return new s89(this.f31800a, this.f31801b, objArrCopyOf, q16Var.f28220j);
        }
        if (!m9689i(iM5956m)) {
            q16Var.m8598d(q16Var.f28224n + 1);
            C0431ll c0431ll3 = q16Var.f28220j;
            int iM9686f2 = m9686f(iM5956m);
            Object[] objArr2 = this.f31803d;
            if (c0431ll != c0431ll3) {
                return new s89(this.f31800a | iM5956m, this.f31801b, k15.m5957n(objArr2, iM9686f2, obj, obj2), c0431ll3);
            }
            this.f31803d = k15.m5957n(objArr2, iM9686f2, obj, obj2);
            this.f31800a |= iM5956m;
            return this;
        }
        int iM9699t = m9699t(iM5956m);
        s89 s89VarM9698s = m9698s(iM9699t);
        if (i2 == 30) {
            q04 q04VarM7739C = nv4.m7739C(2, nv4.m7740D(0, s89VarM9698s.f31803d.length));
            int i3 = q04VarM7739C.f28185i;
            int i4 = q04VarM7739C.f28186j;
            int i5 = q04VarM7739C.f28187k;
            if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                while (true) {
                    if (!z14.m12812k(obj, s89VarM9698s.f31803d[i3])) {
                        if (i3 == i4) {
                            q16Var.m8598d(q16Var.f28224n + 1);
                            s89VarM9691l = new s89(0, 0, k15.m5957n(s89VarM9698s.f31803d, 0, obj, obj2), q16Var.f28220j);
                            break;
                        }
                        i3 += i5;
                    } else {
                        q16Var.f28222l = s89VarM9698s.m9703x(i3);
                        if (s89VarM9698s.f31802c != q16Var.f28220j) {
                            q16Var.f28223m++;
                            Object[] objArr3 = s89VarM9698s.f31803d;
                            Object[] objArrCopyOf2 = Arrays.copyOf(objArr3, objArr3.length);
                            objArrCopyOf2[i3 + 1] = obj2;
                            s89VarM9691l = new s89(0, 0, objArrCopyOf2, q16Var.f28220j);
                            break;
                        }
                        s89VarM9698s.f31803d[i3 + 1] = obj2;
                        s89VarM9691l = s89VarM9698s;
                        break;
                    }
                }
            } else {
                q16Var.m8598d(q16Var.f28224n + 1);
                s89VarM9691l = new s89(0, 0, k15.m5957n(s89VarM9698s.f31803d, 0, obj, obj2), q16Var.f28220j);
                break;
            }
            q16Var2 = q16Var;
        } else {
            q16Var2 = q16Var;
            s89VarM9691l = s89VarM9698s.m9691l(i, obj, obj2, i2 + 5, q16Var2);
        }
        return s89VarM9698s == s89VarM9691l ? this : m9697r(iM9699t, s89VarM9691l, q16Var2.f28220j);
    }

    /* JADX INFO: renamed from: m */
    public final s89 m9692m(s89 s89Var, int i, d42 d42Var, q16 q16Var) {
        s89 s89Var2;
        Object[] objArr;
        s89 s89VarM9680j;
        if (this == s89Var) {
            d42Var.f5496a += m9682b();
            return this;
        }
        int i2 = 0;
        if (i > 30) {
            C0431ll c0431ll = q16Var.f28220j;
            int i3 = s89Var.f31801b;
            Object[] objArr2 = this.f31803d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length + s89Var.f31803d.length);
            int length = this.f31803d.length;
            q04 q04VarM7739C = nv4.m7739C(2, nv4.m7740D(0, s89Var.f31803d.length));
            int i4 = q04VarM7739C.f28185i;
            int i5 = q04VarM7739C.f28186j;
            int i6 = q04VarM7739C.f28187k;
            if ((i6 > 0 && i4 <= i5) || (i6 < 0 && i5 <= i4)) {
                while (true) {
                    if (m9683c(s89Var.f31803d[i4])) {
                        d42Var.f5496a++;
                    } else {
                        Object[] objArr3 = s89Var.f31803d;
                        objArrCopyOf[length] = objArr3[i4];
                        objArrCopyOf[length + 1] = objArr3[i4 + 1];
                        length += 2;
                    }
                    if (i4 == i5) {
                        break;
                    }
                    i4 += i6;
                }
            }
            if (length != this.f31803d.length) {
                if (length == s89Var.f31803d.length) {
                    return s89Var;
                }
                return length == objArrCopyOf.length ? new s89(0, 0, objArrCopyOf, c0431ll) : new s89(0, 0, Arrays.copyOf(objArrCopyOf, length), c0431ll);
            }
        } else {
            int i7 = this.f31801b | s89Var.f31801b;
            int i8 = this.f31800a;
            int i9 = s89Var.f31800a;
            int i10 = (i8 ^ i9) & (~i7);
            int i11 = i8 & i9;
            int i12 = i10;
            while (i11 != 0) {
                int iLowestOneBit = Integer.lowestOneBit(i11);
                if (z14.m12812k(this.f31803d[m9686f(iLowestOneBit)], s89Var.f31803d[s89Var.m9686f(iLowestOneBit)])) {
                    i12 |= iLowestOneBit;
                } else {
                    i7 |= iLowestOneBit;
                }
                i11 ^= iLowestOneBit;
            }
            if ((i7 & i12) != 0) {
                yu6.m12720b("Check failed.");
            }
            if (z14.m12812k(this.f31802c, q16Var.f28220j) && this.f31800a == i12 && this.f31801b == i7) {
                s89Var2 = this;
            } else {
                s89Var2 = new s89(i12, i7, new Object[Integer.bitCount(i7) + (Integer.bitCount(i12) << 1)], null);
            }
            int i13 = i7;
            int i14 = 0;
            while (i13 != 0) {
                int iLowestOneBit2 = Integer.lowestOneBit(i13);
                Object[] objArr4 = s89Var2.f31803d;
                int length2 = (objArr4.length - 1) - i14;
                if (m9689i(iLowestOneBit2)) {
                    s89VarM9680j = m9698s(m9699t(iLowestOneBit2));
                    if (s89Var.m9689i(iLowestOneBit2)) {
                        s89VarM9680j = s89VarM9680j.m9692m(s89Var.m9698s(s89Var.m9699t(iLowestOneBit2)), i + 5, d42Var, q16Var);
                    } else if (s89Var.m9688h(iLowestOneBit2)) {
                        int iM9686f = s89Var.m9686f(iLowestOneBit2);
                        Object obj = s89Var.f31803d[iM9686f];
                        Object objM9703x = s89Var.m9703x(iM9686f);
                        int i15 = q16Var.f28224n;
                        objArr = objArr4;
                        s89VarM9680j = s89VarM9680j.m9691l(obj != null ? obj.hashCode() : i2, obj, objM9703x, i + 5, q16Var);
                        if (q16Var.f28224n == i15) {
                            d42Var.f5496a++;
                        }
                    }
                    objArr = objArr4;
                } else {
                    objArr = objArr4;
                    if (s89Var.m9689i(iLowestOneBit2)) {
                        s89 s89VarM9698s = s89Var.m9698s(s89Var.m9699t(iLowestOneBit2));
                        if (m9688h(iLowestOneBit2)) {
                            int iM9686f2 = m9686f(iLowestOneBit2);
                            Object obj2 = this.f31803d[iM9686f2];
                            int i16 = i + 5;
                            if (s89VarM9698s.m9684d(obj2 != null ? obj2.hashCode() : 0, i16, obj2)) {
                                d42Var.f5496a++;
                                s89VarM9680j = s89VarM9698s;
                            } else {
                                s89VarM9680j = s89VarM9698s.m9691l(obj2 != null ? obj2.hashCode() : 0, obj2, m9703x(iM9686f2), i16, q16Var);
                            }
                        } else {
                            s89VarM9680j = s89VarM9698s;
                        }
                    } else {
                        int iM9686f3 = m9686f(iLowestOneBit2);
                        Object obj3 = this.f31803d[iM9686f3];
                        Object objM9703x2 = m9703x(iM9686f3);
                        int iM9686f4 = s89Var.m9686f(iLowestOneBit2);
                        Object obj4 = s89Var.f31803d[iM9686f4];
                        s89VarM9680j = m9680j(obj3 != null ? obj3.hashCode() : 0, obj3, objM9703x2, obj4 != null ? obj4.hashCode() : 0, obj4, s89Var.m9703x(iM9686f4), i + 5, q16Var.f28220j);
                    }
                }
                objArr[length2] = s89VarM9680j;
                i14++;
                i13 ^= iLowestOneBit2;
                i2 = 0;
            }
            int i17 = 0;
            while (i12 != 0) {
                int iLowestOneBit3 = Integer.lowestOneBit(i12);
                int i18 = i17 << 1;
                boolean zM9688h = s89Var.m9688h(iLowestOneBit3);
                Object[] objArr5 = s89Var2.f31803d;
                if (zM9688h) {
                    int iM9686f5 = s89Var.m9686f(iLowestOneBit3);
                    objArr5[i18] = s89Var.f31803d[iM9686f5];
                    objArr5[i18 + 1] = s89Var.m9703x(iM9686f5);
                    if (m9688h(iLowestOneBit3)) {
                        d42Var.f5496a++;
                    }
                } else {
                    int iM9686f6 = m9686f(iLowestOneBit3);
                    objArr5[i18] = this.f31803d[iM9686f6];
                    objArr5[i18 + 1] = m9703x(iM9686f6);
                }
                i17++;
                i12 ^= iLowestOneBit3;
            }
            if (!m9685e(s89Var2)) {
                return s89Var.m9685e(s89Var2) ? s89Var : s89Var2;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: n */
    public final s89 m9693n(int i, Object obj, int i2, q16 q16Var) {
        s89 s89VarM9693n;
        int iM5956m = 1 << k15.m5956m(i, i2);
        if (m9688h(iM5956m)) {
            int iM9686f = m9686f(iM5956m);
            if (z14.m12812k(obj, this.f31803d[iM9686f])) {
                return m9695p(iM9686f, iM5956m, q16Var);
            }
        } else if (m9689i(iM5956m)) {
            int iM9699t = m9699t(iM5956m);
            s89 s89VarM9698s = m9698s(iM9699t);
            if (i2 == 30) {
                q04 q04VarM7739C = nv4.m7739C(2, nv4.m7740D(0, s89VarM9698s.f31803d.length));
                int i3 = q04VarM7739C.f28185i;
                int i4 = q04VarM7739C.f28186j;
                int i5 = q04VarM7739C.f28187k;
                if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                    while (true) {
                        if (!z14.m12812k(obj, s89VarM9698s.f31803d[i3])) {
                            if (i3 == i4) {
                                s89VarM9693n = s89VarM9698s;
                                break;
                            }
                            i3 += i5;
                        } else {
                            s89VarM9693n = s89VarM9698s.m9690k(i3, q16Var);
                            break;
                        }
                    }
                } else {
                    s89VarM9693n = s89VarM9698s;
                    break;
                }
            } else {
                s89VarM9693n = s89VarM9698s.m9693n(i, obj, i2 + 5, q16Var);
            }
            return m9696q(s89VarM9698s, s89VarM9693n, iM9699t, iM5956m, q16Var.f28220j);
        }
        return this;
    }

    /* JADX INFO: renamed from: o */
    public final s89 m9694o(int i, Object obj, Object obj2, int i2, q16 q16Var) {
        q16 q16Var2;
        s89 s89VarM9694o;
        int iM5956m = 1 << k15.m5956m(i, i2);
        if (m9688h(iM5956m)) {
            int iM9686f = m9686f(iM5956m);
            return (z14.m12812k(obj, this.f31803d[iM9686f]) && z14.m12812k(obj2, m9703x(iM9686f))) ? m9695p(iM9686f, iM5956m, q16Var) : this;
        }
        if (!m9689i(iM5956m)) {
            return this;
        }
        int iM9699t = m9699t(iM5956m);
        s89 s89VarM9698s = m9698s(iM9699t);
        if (i2 == 30) {
            q04 q04VarM7739C = nv4.m7739C(2, nv4.m7740D(0, s89VarM9698s.f31803d.length));
            int i3 = q04VarM7739C.f28185i;
            int i4 = q04VarM7739C.f28186j;
            int i5 = q04VarM7739C.f28187k;
            if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                while (true) {
                    if (!z14.m12812k(obj, s89VarM9698s.f31803d[i3]) || !z14.m12812k(obj2, s89VarM9698s.m9703x(i3))) {
                        if (i3 == i4) {
                            s89VarM9694o = s89VarM9698s;
                            break;
                        }
                        i3 += i5;
                    } else {
                        s89VarM9694o = s89VarM9698s.m9690k(i3, q16Var);
                        break;
                    }
                }
            } else {
                s89VarM9694o = s89VarM9698s;
                break;
            }
            q16Var2 = q16Var;
        } else {
            q16Var2 = q16Var;
            s89VarM9694o = s89VarM9698s.m9694o(i, obj, obj2, i2 + 5, q16Var2);
        }
        return m9696q(s89VarM9698s, s89VarM9694o, iM9699t, iM5956m, q16Var2.f28220j);
    }

    /* JADX INFO: renamed from: p */
    public final s89 m9695p(int i, int i2, q16 q16Var) {
        q16Var.m8598d(q16Var.f28224n - 1);
        q16Var.f28222l = m9703x(i);
        Object[] objArr = this.f31803d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.f31802c != q16Var.f28220j) {
            return new s89(this.f31800a ^ i2, this.f31801b, k15.m5962s(i, objArr), q16Var.f28220j);
        }
        this.f31803d = k15.m5962s(i, objArr);
        this.f31800a ^= i2;
        return this;
    }

    /* JADX INFO: renamed from: q */
    public final s89 m9696q(s89 s89Var, s89 s89Var2, int i, int i2, C0431ll c0431ll) {
        C0431ll c0431ll2 = this.f31802c;
        if (s89Var2 != null) {
            return (c0431ll2 == c0431ll || s89Var != s89Var2) ? m9697r(i, s89Var2, c0431ll) : this;
        }
        Object[] objArr = this.f31803d;
        if (objArr.length == 1) {
            return null;
        }
        if (c0431ll2 != c0431ll) {
            return new s89(this.f31800a, this.f31801b ^ i2, k15.m5963t(i, objArr), c0431ll);
        }
        this.f31803d = k15.m5963t(i, objArr);
        this.f31801b ^= i2;
        return this;
    }

    /* JADX INFO: renamed from: r */
    public final s89 m9697r(int i, s89 s89Var, C0431ll c0431ll) {
        Object[] objArr = this.f31803d;
        if (objArr.length == 1 && s89Var.f31803d.length == 2 && s89Var.f31801b == 0) {
            s89Var.f31800a = this.f31801b;
            return s89Var;
        }
        if (this.f31802c == c0431ll) {
            objArr[i] = s89Var;
            return this;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        objArrCopyOf[i] = s89Var;
        return new s89(this.f31800a, this.f31801b, objArrCopyOf, c0431ll);
    }

    /* JADX INFO: renamed from: s */
    public final s89 m9698s(int i) {
        Object obj = this.f31803d[i];
        obj.getClass();
        return (s89) obj;
    }

    /* JADX INFO: renamed from: t */
    public final int m9699t(int i) {
        return (this.f31803d.length - 1) - Integer.bitCount(this.f31801b & (i - 1));
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00c4, code lost:
    
        if (r13 == null) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00cd, code lost:
    
        if (r13 == null) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00d0, code lost:
    
        r13.f40004k = m9702w(r11, r4, (p000.s89) r13.f40004k);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00da, code lost:
    
        return r13;
     */
    /* JADX INFO: renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final p000.xa1 m9700u(int r12, int r13, java.lang.Object r14, java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 245
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.s89.m9700u(int, int, java.lang.Object, java.lang.Object):xa1");
    }

    /* JADX INFO: renamed from: v */
    public final s89 m9701v(int i, kj7 kj7Var, int i2) {
        s89 s89VarM9701v;
        int iM5956m = 1 << k15.m5956m(i, i2);
        if (m9688h(iM5956m)) {
            int iM9686f = m9686f(iM5956m);
            if (!z14.m12812k(kj7Var, this.f31803d[iM9686f])) {
                return this;
            }
            Object[] objArr = this.f31803d;
            if (objArr.length != 2) {
                return new s89(this.f31800a ^ iM5956m, this.f31801b, k15.m5962s(iM9686f, objArr), null);
            }
        } else {
            if (!m9689i(iM5956m)) {
                return this;
            }
            int iM9699t = m9699t(iM5956m);
            s89 s89VarM9698s = m9698s(iM9699t);
            if (i2 == 30) {
                q04 q04VarM7739C = nv4.m7739C(2, nv4.m7740D(0, s89VarM9698s.f31803d.length));
                int i3 = q04VarM7739C.f28185i;
                int i4 = q04VarM7739C.f28186j;
                int i5 = q04VarM7739C.f28187k;
                if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                    while (true) {
                        if (!z14.m12812k(kj7Var, s89VarM9698s.f31803d[i3])) {
                            if (i3 == i4) {
                                s89VarM9701v = s89VarM9698s;
                                break;
                            }
                            i3 += i5;
                        } else {
                            Object[] objArr2 = s89VarM9698s.f31803d;
                            if (objArr2.length != 2) {
                                s89VarM9701v = new s89(0, 0, k15.m5962s(i3, objArr2), null);
                                break;
                            }
                            s89VarM9701v = null;
                            break;
                        }
                    }
                } else {
                    s89VarM9701v = s89VarM9698s;
                    break;
                }
            } else {
                s89VarM9701v = s89VarM9698s.m9701v(i, kj7Var, i2 + 5);
            }
            if (s89VarM9701v != null) {
                return s89VarM9698s != s89VarM9701v ? m9702w(iM9699t, iM5956m, s89VarM9701v) : this;
            }
            Object[] objArr3 = this.f31803d;
            if (objArr3.length != 1) {
                return new s89(this.f31800a, this.f31801b ^ iM5956m, k15.m5963t(iM9699t, objArr3), null);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: w */
    public final s89 m9702w(int i, int i2, s89 s89Var) {
        Object[] objArr = s89Var.f31803d;
        if (objArr.length != 2 || s89Var.f31801b != 0) {
            Object[] objArr2 = this.f31803d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
            objArrCopyOf[i] = s89Var;
            return new s89(this.f31800a, this.f31801b, objArrCopyOf, null);
        }
        if (this.f31803d.length == 1) {
            s89Var.f31800a = this.f31801b;
            return s89Var;
        }
        int iM9686f = m9686f(i2);
        Object[] objArr3 = this.f31803d;
        Object obj = objArr[0];
        Object obj2 = objArr[1];
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr3, objArr3.length + 1);
        r00.m9109r(i + 2, i + 1, objArr3.length, objArrCopyOf2, objArrCopyOf2);
        r00.m9109r(iM9686f + 2, iM9686f, i, objArrCopyOf2, objArrCopyOf2);
        objArrCopyOf2[iM9686f] = obj;
        objArrCopyOf2[iM9686f + 1] = obj2;
        return new s89(this.f31800a ^ i2, this.f31801b ^ i2, objArrCopyOf2, null);
    }

    /* JADX INFO: renamed from: x */
    public final Object m9703x(int i) {
        return this.f31803d[i + 1];
    }
}

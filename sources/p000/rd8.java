package p000;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rd8 implements Iterable, s64 {

    /* JADX INFO: renamed from: m */
    public static final rd8 f30331m = new rd8(0, 0, 0, null);

    /* JADX INFO: renamed from: i */
    public final long f30332i;

    /* JADX INFO: renamed from: j */
    public final long f30333j;

    /* JADX INFO: renamed from: k */
    public final long f30334k;

    /* JADX INFO: renamed from: l */
    public final long[] f30335l;

    public rd8(long j, long j2, long j3, long[] jArr) {
        this.f30332i = j;
        this.f30333j = j2;
        this.f30334k = j3;
        this.f30335l = jArr;
    }

    /* JADX INFO: renamed from: a */
    public final rd8 m9250a(rd8 rd8Var) {
        long[] jArr;
        rd8 rd8VarM9251c = this;
        rd8 rd8Var2 = f30331m;
        if (rd8Var == rd8Var2) {
            return rd8VarM9251c;
        }
        if (rd8VarM9251c == rd8Var2) {
            return rd8Var2;
        }
        long j = rd8Var.f30334k;
        long j2 = rd8Var.f30334k;
        long[] jArr2 = rd8Var.f30335l;
        long j3 = rd8Var.f30333j;
        long j4 = rd8Var.f30332i;
        long j5 = rd8VarM9251c.f30334k;
        if (j == j5 && jArr2 == (jArr = rd8VarM9251c.f30335l)) {
            return new rd8(rd8VarM9251c.f30332i & (~j4), rd8VarM9251c.f30333j & (~j3), j5, jArr);
        }
        if (jArr2 != null) {
            for (long j6 : jArr2) {
                rd8VarM9251c = rd8VarM9251c.m9251c(j6);
            }
        }
        if (j3 != 0) {
            for (int i = 0; i < 64; i++) {
                if (((1 << i) & j3) != 0) {
                    rd8VarM9251c = rd8VarM9251c.m9251c(((long) i) + j2);
                }
            }
        }
        if (j4 != 0) {
            for (int i2 = 0; i2 < 64; i2++) {
                if (((1 << i2) & j4) != 0) {
                    rd8VarM9251c = rd8VarM9251c.m9251c(((long) i2) + j2 + 64);
                }
            }
        }
        return rd8VarM9251c;
    }

    /* JADX INFO: renamed from: c */
    public final rd8 m9251c(long j) {
        long[] jArr;
        int iM1392f;
        long[] jArr2;
        long j2 = j - this.f30334k;
        if (z14.m12821u(j2, 0L) >= 0 && z14.m12821u(j2, 64L) < 0) {
            long j3 = 1 << ((int) j2);
            long j4 = this.f30333j;
            if ((j4 & j3) != 0) {
                return new rd8(this.f30332i, j4 & (~j3), this.f30334k, this.f30335l);
            }
        } else if (z14.m12821u(j2, 64L) >= 0 && z14.m12821u(j2, 128L) < 0) {
            long j5 = 1 << (((int) j2) - 64);
            long j6 = this.f30332i;
            if ((j6 & j5) != 0) {
                return new rd8(j6 & (~j5), this.f30333j, this.f30334k, this.f30335l);
            }
        } else if (z14.m12821u(j2, 0L) < 0 && (jArr = this.f30335l) != null && (iM1392f = bz4.m1392f(jArr, j)) >= 0) {
            int length = jArr.length;
            int i = length - 1;
            if (i == 0) {
                jArr2 = null;
            } else {
                long[] jArr3 = new long[i];
                if (iM1392f > 0) {
                    r00.m9115u(jArr, jArr3, 0, 0, iM1392f);
                }
                if (iM1392f < i) {
                    r00.m9115u(jArr, jArr3, iM1392f, iM1392f + 1, length);
                }
                jArr2 = jArr3;
            }
            return new rd8(this.f30332i, this.f30333j, this.f30334k, jArr2);
        }
        return this;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m9252f(long j) {
        long[] jArr;
        long j2 = j - this.f30334k;
        if (z14.m12821u(j2, 0L) >= 0 && z14.m12821u(j2, 64L) < 0) {
            return ((1 << ((int) j2)) & this.f30333j) != 0;
        }
        if (z14.m12821u(j2, 64L) < 0 || z14.m12821u(j2, 128L) >= 0) {
            return z14.m12821u(j2, 0L) <= 0 && (jArr = this.f30335l) != null && bz4.m1392f(jArr, j) >= 0;
        }
        return ((1 << (((int) j2) + (-64))) & this.f30332i) != 0;
    }

    /* JADX INFO: renamed from: g */
    public final rd8 m9253g(rd8 rd8Var) {
        rd8 rd8VarM9254h;
        long[] jArr;
        rd8 rd8VarM9254h2 = this;
        rd8 rd8Var2 = f30331m;
        if (rd8Var == rd8Var2) {
            return rd8VarM9254h2;
        }
        if (rd8VarM9254h2 == rd8Var2) {
            return rd8Var;
        }
        long j = rd8Var.f30334k;
        long j2 = rd8Var.f30334k;
        long[] jArr2 = rd8Var.f30335l;
        long j3 = rd8Var.f30333j;
        long j4 = rd8Var.f30332i;
        long j5 = rd8VarM9254h2.f30334k;
        long j6 = rd8VarM9254h2.f30333j;
        long j7 = rd8VarM9254h2.f30332i;
        if (j == j5 && jArr2 == (jArr = rd8VarM9254h2.f30335l)) {
            return new rd8(j7 | j4, j6 | j3, j5, jArr);
        }
        long[] jArr3 = rd8VarM9254h2.f30335l;
        if (jArr3 != null) {
            if (jArr2 != null) {
                for (long j8 : jArr2) {
                    rd8VarM9254h2 = rd8VarM9254h2.m9254h(j8);
                }
            }
            if (j3 != 0) {
                for (int i = 0; i < 64; i++) {
                    if (((1 << i) & j3) != 0) {
                        rd8VarM9254h2 = rd8VarM9254h2.m9254h(((long) i) + j2);
                    }
                }
            }
            if (j4 != 0) {
                for (int i2 = 0; i2 < 64; i2++) {
                    if (((1 << i2) & j4) != 0) {
                        rd8VarM9254h2 = rd8VarM9254h2.m9254h(((long) i2) + j2 + 64);
                    }
                }
            }
            return rd8VarM9254h2;
        }
        if (jArr3 != null) {
            rd8VarM9254h = rd8Var;
            for (long j9 : jArr3) {
                rd8VarM9254h = rd8VarM9254h.m9254h(j9);
            }
        } else {
            rd8VarM9254h = rd8Var;
        }
        long j10 = rd8VarM9254h2.f30334k;
        if (j6 != 0) {
            for (int i3 = 0; i3 < 64; i3++) {
                if (((1 << i3) & j6) != 0) {
                    rd8VarM9254h = rd8VarM9254h.m9254h(((long) i3) + j10);
                }
            }
        }
        if (j7 != 0) {
            for (int i4 = 0; i4 < 64; i4++) {
                if (((1 << i4) & j7) != 0) {
                    rd8VarM9254h = rd8VarM9254h.m9254h(((long) i4) + j10 + 64);
                }
            }
        }
        return rd8VarM9254h;
    }

    /* JADX WARN: Code duplicated, block: B:70:0x013a  */
    /* JADX INFO: renamed from: h */
    public final rd8 m9254h(long j) {
        long[] jArr;
        long j2;
        long j3;
        long[] jArr2;
        long[] jArr3;
        int i;
        ge5 ge5Var;
        long j4 = this.f30334k;
        long j5 = j - j4;
        long j6 = 0;
        int iM12821u = z14.m12821u(j5, 0L);
        long j7 = this.f30333j;
        if (iM12821u < 0 || z14.m12821u(j5, 64L) >= 0) {
            int iM12821u2 = z14.m12821u(j5, 64L);
            long j8 = this.f30332i;
            int i2 = 64;
            if (iM12821u2 < 0 || z14.m12821u(j5, 128L) >= 0) {
                int iM12821u3 = z14.m12821u(j5, 128L);
                long[] jArr4 = this.f30335l;
                if (iM12821u3 < 0) {
                    if (jArr4 == null) {
                        return new rd8(this.f30332i, this.f30333j, this.f30334k, new long[]{j});
                    }
                    int iM1392f = bz4.m1392f(jArr4, j);
                    if (iM1392f < 0) {
                        int i3 = -(iM1392f + 1);
                        int length = jArr4.length;
                        long[] jArr5 = new long[length + 1];
                        r00.m9115u(jArr4, jArr5, 0, 0, i3);
                        r00.m9115u(jArr4, jArr5, i3 + 1, i3, length);
                        jArr5[i3] = j;
                        return new rd8(this.f30332i, this.f30333j, this.f30334k, jArr5);
                    }
                } else if (!m9252f(j)) {
                    long j9 = ((j + 1) / 64) << 6;
                    if (z14.m12821u(j9, 0L) < 0) {
                        j9 = 9223372036854775680L;
                    }
                    long j10 = j8;
                    b0a b0aVar = null;
                    while (true) {
                        if (z14.m12821u(j4, j9) >= 0) {
                            jArr = null;
                            j2 = j4;
                            j3 = j7;
                            break;
                        }
                        if (j7 != j6) {
                            if (b0aVar == null) {
                                b0aVar = new b0a();
                                if (jArr4 != null) {
                                    long[] jArrCopyOf = Arrays.copyOf(jArr4, jArr4.length);
                                    jArr = null;
                                    ge5Var = new ge5(jArrCopyOf.length);
                                    int i4 = ge5Var.f10967b;
                                    if (i4 < 0) {
                                        fr2.m3616o("");
                                        throw null;
                                    }
                                    j3 = j6;
                                    if (jArrCopyOf.length != 0) {
                                        ge5Var.m4051c(jArrCopyOf.length + i4);
                                        long[] jArr6 = ge5Var.f10966a;
                                        int i5 = ge5Var.f10967b;
                                        if (i4 != i5) {
                                            r00.m9115u(jArr6, jArr6, jArrCopyOf.length + i4, i4, i5);
                                        }
                                        r00.m9115u(jArrCopyOf, jArr6, i4, 0, jArrCopyOf.length);
                                        ge5Var.f10967b += jArrCopyOf.length;
                                    }
                                } else {
                                    j3 = j6;
                                    jArr = null;
                                    ge5Var = new ge5();
                                }
                                b0aVar.f1944i = ge5Var;
                            } else {
                                j3 = j6;
                                jArr = null;
                            }
                            i = i2;
                            for (int i6 = 0; i6 < i; i6++) {
                                if (((1 << i6) & j7) != j3) {
                                    ((ge5) b0aVar.f1944i).m4049a(((long) i6) + j4);
                                }
                            }
                        } else {
                            j3 = j6;
                            i = i2;
                            jArr = null;
                        }
                        if (j10 == j3) {
                            j2 = j9;
                            break;
                        }
                        j4 += 64;
                        i2 = i;
                        j7 = j10;
                        j6 = j3;
                        j10 = j6;
                    }
                    if (b0aVar == null) {
                        jArr2 = jArr4;
                    } else {
                        ge5 ge5Var2 = (ge5) b0aVar.f1944i;
                        int i7 = ge5Var2.f10967b;
                        if (i7 == 0) {
                            jArr3 = jArr;
                        } else {
                            long[] jArr7 = new long[i7];
                            long[] jArr8 = ge5Var2.f10966a;
                            for (int i8 = 0; i8 < i7; i8++) {
                                jArr7[i8] = jArr8[i8];
                            }
                            jArr3 = jArr7;
                        }
                        if (jArr3 != null) {
                            jArr2 = jArr3;
                        } else {
                            jArr2 = jArr4;
                        }
                    }
                    return new rd8(j10, j3, j2, jArr2).m9254h(j);
                }
            } else {
                long j11 = 1 << (((int) j5) - 64);
                if ((j8 & j11) == 0) {
                    return new rd8(j8 | j11, this.f30333j, this.f30334k, this.f30335l);
                }
            }
        } else {
            long j12 = 1 << ((int) j5);
            if ((j7 & j12) == 0) {
                return new rd8(this.f30332i, j7 | j12, this.f30334k, this.f30335l);
            }
        }
        return this;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return fy4.m3764m0(new qd8(this, null));
    }

    public final String toString() {
        String string = super.toString();
        ArrayList arrayList = new ArrayList(yb1.m12566V(this, 10));
        Iterator it = iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Number) it.next()).longValue()));
        }
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = arrayList.get(i2);
            i++;
            if (i > 1) {
                sb.append((CharSequence) ", ");
            }
            if (obj != null ? obj instanceof CharSequence : true) {
                sb.append((CharSequence) obj);
            } else if (obj instanceof Character) {
                sb.append(((Character) obj).charValue());
            } else {
                sb.append((CharSequence) obj.toString());
            }
        }
        sb.append((CharSequence) "");
        return string + " [" + sb.toString() + "]";
    }
}

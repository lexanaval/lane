package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ky1 {
    /* JADX WARN: Code duplicated, block: B:104:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:167:0x0282  */
    /* JADX WARN: Code duplicated, block: B:169:0x028a  */
    /* JADX WARN: Code duplicated, block: B:172:0x0291  */
    /* JADX WARN: Code duplicated, block: B:179:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:181:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:183:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:214:0x030e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:225:0x02f8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:226:0x02f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:227:0x02ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:228:0x02e8 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:179:0x02a6, please report this as an issue */
    /* JADX INFO: renamed from: a */
    public static ly1 m6419a(String str) {
        int i;
        int i2;
        char cCharAt;
        char c;
        long jAddExact;
        char upperCase;
        int i3;
        int i4;
        char cCharAt2;
        char c2;
        char cCharAt3;
        str.getClass();
        int i5 = 0;
        char c3 = 0;
        int i6 = 1;
        int iM6421c = 0;
        int iM6421c2 = 0;
        boolean z = false;
        int iM6421c3 = 0;
        int iM6421c4 = 0;
        int iM6421c5 = 0;
        int iM6421c6 = 0;
        int iM6421c7 = 0;
        int i7 = 0;
        while (i5 < str.length()) {
            if (c3 == 0) {
                int i8 = i5 + 1;
                if (i8 >= str.length() && (str.charAt(i5) == '+' || str.charAt(i5) == '-')) {
                    m6420b(i5, "Unexpected end of string; 'P' designator is required");
                    throw null;
                }
                char cCharAt4 = str.charAt(i5);
                int i9 = i6;
                if (cCharAt4 == '+' || cCharAt4 == '-') {
                    int i10 = str.charAt(i5) == '-' ? -1 : i9;
                    if (str.charAt(i8) != 'P') {
                        m6420b(i8, "Expected 'P', got '" + str.charAt(i8) + '\'');
                        throw null;
                    }
                    i5 += 2;
                    i6 = i10;
                } else {
                    if (cCharAt4 != 'P') {
                        m6420b(i5, "Expected '+', '-', 'P', got '" + str.charAt(i5) + '\'');
                        throw null;
                    }
                    i5 = i8;
                    i6 = i9;
                }
                c3 = 1;
            } else {
                int i11 = i6;
                char cCharAt5 = str.charAt(i5);
                if (cCharAt5 == '+' || cCharAt5 == '-') {
                    i = str.charAt(i5) == '-' ? i11 * (-1) : i11;
                    i2 = i5 + 1;
                    if (i2 < str.length() && '0' <= (cCharAt = str.charAt(i2))) {
                        c = ':';
                        if (cCharAt >= ':') {
                        }
                        jAddExact = 0;
                        while (i2 < str.length() && '0' <= (cCharAt3 = str.charAt(i2)) && cCharAt3 < c) {
                            int i12 = iM6421c;
                            int i13 = iM6421c2;
                            int i14 = iM6421c3;
                            try {
                                jAddExact = Math.addExact(Math.multiplyExact(jAddExact, 10L), str.charAt(i2) - '0');
                                i2++;
                                iM6421c = i12;
                                iM6421c3 = i14;
                                iM6421c2 = i13;
                                c = ':';
                            } catch (ArithmeticException unused) {
                                m6420b(i5, "The number is too large");
                                throw null;
                            }
                        }
                        int i15 = iM6421c;
                        int i16 = iM6421c2;
                        int i17 = iM6421c3;
                        long j = ((long) i) * jAddExact;
                        if (i2 != str.length()) {
                            m6420b(i2, "Expected a designator after the numerical value");
                            throw null;
                        }
                        upperCase = Character.toUpperCase(str.charAt(i2));
                        if (upperCase != ',' || upperCase == '.') {
                            i3 = i2 + 1;
                            if (i3 >= str.length()) {
                                m6420b(i3, "Expected designator 'S' after " + str.charAt(i2));
                                throw null;
                            }
                            i2 = i3;
                            while (i2 < str.length() && '0' <= (cCharAt2 = str.charAt(i2)) && cCharAt2 < ':') {
                                i2++;
                            }
                            i4 = i2 - i3;
                            if (i4 > 9) {
                                m6420b(i3, "Only the nanosecond fractions of a second are supported");
                                throw null;
                            }
                            String str2 = str.substring(i3, i2) + ul8.m10758V(9 - i4, "0");
                            vv6.m11125k(10);
                            int i18 = Integer.parseInt(str2, 10) * i;
                            if (str.charAt(i2) != 'S') {
                                m6420b(i2, "Expected the 'S' designator after a fraction");
                                throw null;
                            }
                            if (c3 < '\t' || c3 < 6) {
                                m6420b(i2, "Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'");
                                throw null;
                            }
                            i7 = i18;
                            iM6421c7 = m6421c(j, i5, 'S');
                            c3 = '\t';
                        } else {
                            if (upperCase != 'D') {
                                if (upperCase == 'H') {
                                    c2 = 7;
                                    if (c3 >= 7 || c3 < 6) {
                                        m6420b(i2, "Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'");
                                        throw null;
                                    }
                                    iM6421c5 = m6421c(j, i5, 'H');
                                } else if (upperCase != 'M') {
                                    if (upperCase != 'S') {
                                        if (upperCase != 'W') {
                                            if (upperCase != 'Y') {
                                                m6420b(i2, "Expected a designator after the numerical value");
                                                throw null;
                                            }
                                            if (c3 >= 2) {
                                                m6420b(i2, "Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'");
                                                throw null;
                                            }
                                            iM6421c3 = m6421c(j, i5, 'Y');
                                            c3 = 2;
                                            iM6421c2 = i16;
                                        } else {
                                            if (c3 >= 4) {
                                                m6420b(i2, "Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'");
                                                throw null;
                                            }
                                            iM6421c2 = m6421c(j, i5, 'W');
                                            c3 = 4;
                                            iM6421c3 = i17;
                                        }
                                        iM6421c = i15;
                                    } else {
                                        if (c3 >= '\t' || c3 < 6) {
                                            m6420b(i2, "Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'");
                                            throw null;
                                        }
                                        iM6421c7 = m6421c(j, i5, 'S');
                                        iM6421c3 = i17;
                                        iM6421c2 = i16;
                                        iM6421c = i15;
                                        c3 = '\t';
                                    }
                                } else if (c3 >= 6) {
                                    c2 = '\b';
                                    if (c3 >= '\b') {
                                        m6420b(i2, "Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'");
                                        throw null;
                                    }
                                    iM6421c6 = m6421c(j, i5, 'M');
                                } else {
                                    c2 = 3;
                                    if (c3 >= 3) {
                                        m6420b(i2, "Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'");
                                        throw null;
                                    }
                                    iM6421c4 = m6421c(j, i5, 'M');
                                }
                                c3 = c2;
                            } else {
                                if (c3 >= 5) {
                                    m6420b(i2, "Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'");
                                    throw null;
                                }
                                iM6421c = m6421c(j, i5, 'D');
                                c3 = 5;
                                iM6421c3 = i17;
                                iM6421c2 = i16;
                            }
                            i5 = i2 + 1;
                            z = true;
                            i6 = i11;
                        }
                        iM6421c3 = i17;
                        iM6421c2 = i16;
                        iM6421c = i15;
                        i5 = i2 + 1;
                        z = true;
                        i6 = i11;
                    }
                    m6420b(i2, "A number expected after '" + str.charAt(i2) + '\'');
                    throw null;
                }
                if (('0' <= cCharAt5 && cCharAt5 < ':') || cCharAt5 != 'T') {
                    i2 = i5;
                    i = i11;
                    c = ':';
                    jAddExact = 0;
                    while (i2 < str.length()) {
                        int i19 = iM6421c;
                        int i110 = iM6421c2;
                        int i111 = iM6421c3;
                        jAddExact = Math.addExact(Math.multiplyExact(jAddExact, 10L), str.charAt(i2) - '0');
                        i2++;
                        iM6421c = i19;
                        iM6421c3 = i111;
                        iM6421c2 = i110;
                        c = ':';
                    }
                    int i112 = iM6421c;
                    int i113 = iM6421c2;
                    int i114 = iM6421c3;
                    long j2 = ((long) i) * jAddExact;
                    if (i2 != str.length()) {
                        m6420b(i2, "Expected a designator after the numerical value");
                        throw null;
                    }
                    upperCase = Character.toUpperCase(str.charAt(i2));
                    if (upperCase != ',') {
                        i3 = i2 + 1;
                        if (i3 >= str.length()) {
                            m6420b(i3, "Expected designator 'S' after " + str.charAt(i2));
                            throw null;
                        }
                        i2 = i3;
                        while (i2 < str.length()) {
                            i2++;
                        }
                        i4 = i2 - i3;
                        if (i4 > 9) {
                            m6420b(i3, "Only the nanosecond fractions of a second are supported");
                            throw null;
                        }
                        String str3 = str.substring(i3, i2) + ul8.m10758V(9 - i4, "0");
                        vv6.m11125k(10);
                        int i115 = Integer.parseInt(str3, 10) * i;
                        if (str.charAt(i2) != 'S') {
                            m6420b(i2, "Expected the 'S' designator after a fraction");
                            throw null;
                        }
                        if (c3 < '\t') {
                        }
                        m6420b(i2, "Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'");
                        throw null;
                    }
                    i3 = i2 + 1;
                    if (i3 >= str.length()) {
                        m6420b(i3, "Expected designator 'S' after " + str.charAt(i2));
                        throw null;
                    }
                    i2 = i3;
                    while (i2 < str.length()) {
                        i2++;
                    }
                    i4 = i2 - i3;
                    if (i4 > 9) {
                        m6420b(i3, "Only the nanosecond fractions of a second are supported");
                        throw null;
                    }
                    String str4 = str.substring(i3, i2) + ul8.m10758V(9 - i4, "0");
                    vv6.m11125k(10);
                    int i116 = Integer.parseInt(str4, 10) * i;
                    if (str.charAt(i2) != 'S') {
                        m6420b(i2, "Expected the 'S' designator after a fraction");
                        throw null;
                    }
                    if (c3 < '\t') {
                    }
                    m6420b(i2, "Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'");
                    throw null;
                    i5 = i2 + 1;
                    z = true;
                    i6 = i11;
                } else {
                    if (c3 >= 6) {
                        m6420b(i5, "Only one 'T' designator is allowed");
                        throw null;
                    }
                    i5++;
                    i6 = i11;
                    c3 = 6;
                }
            }
        }
        if (c3 == 0) {
            m6420b(i5, "Unexpected end of input; 'P' designator is required");
            throw null;
        }
        if (c3 == 6) {
            m6420b(i5, "Unexpected end of input; at least one time component is required after 'T'");
            throw null;
        }
        long j3 = ((long) iM6421c) + ((long) (iM6421c2 * 7));
        if (-2147483648L > j3 || j3 > 2147483647L) {
            m6420b(0, "The total number of days under 'D' and 'W' designators should fit into an Int");
            throw null;
        }
        int i20 = (int) j3;
        if (!z) {
            m6420b(0, "At least one component is required, but none were found");
            throw null;
        }
        long j4 = i7;
        long jM329G = AbstractC0021ak.m329G(iM6421c3, iM6421c4);
        long j5 = (j4 / 1000000000) + (((((long) iM6421c5) * 60) + ((long) iM6421c6)) * 60) + ((long) iM6421c7);
        try {
            long j6 = j4 % 1000000000;
            if (j5 > 0 && j6 < 0) {
                j5--;
                j6 += 1000000000;
            } else if (j5 < 0 && j6 > 0) {
                j5++;
                j6 -= 1000000000;
            }
            long jAddExact2 = Math.addExact(Math.multiplyExact(j5, 1000000000L), j6);
            return jAddExact2 != 0 ? new my1(jM329G, i20, jAddExact2) : new cy1(jM329G, i20);
        } catch (ArithmeticException unused2) {
            StringBuilder sbM10178u = tc5.m10178u("The total number of nanoseconds in ", iM6421c5, " hours, ", iM6421c6, " minutes, ");
            sbM10178u.append(iM6421c7);
            sbM10178u.append(" seconds, and ");
            sbM10178u.append(j4);
            sbM10178u.append(" nanoseconds overflows a Long");
            throw new IllegalArgumentException(sbM10178u.toString());
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m6420b(int i, String str) {
        throw new jy1("Parse error at char " + i + ": " + str);
    }

    /* JADX INFO: renamed from: c */
    public static final int m6421c(long j, int i, char c) {
        if (j >= -2147483648L && j <= 2147483647L) {
            return (int) j;
        }
        m6420b(i, "Value " + j + " does not fit into an Int, which is required for component '" + c + '\'');
        throw null;
    }

    public final a74 serializer() {
        return oy1.f26481a;
    }
}

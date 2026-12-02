package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class f04 implements a74 {

    /* JADX INFO: renamed from: a */
    public static final f04 f8661a = new f04();

    /* JADX INFO: renamed from: b */
    public static final r37 f8662b = new r37("kotlin.time.Instant", p37.f26756l);

    /* JADX WARN: Code duplicated, block: B:189:0x045f  */
    /* JADX WARN: Code duplicated, block: B:190:0x0475  */
    /* JADX WARN: Instruction removed from duplicated block: B:190:0x0475, please report this as an issue */
    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        int i;
        e04 e04VarM2471M;
        int i2;
        int i3;
        int i4;
        char cCharAt;
        char cCharAt2;
        a04 a04Var = a04.f11k;
        String strMo2674t = rz1Var.mo2674t();
        strMo2674t.getClass();
        byte b = 13;
        if (strMo2674t.length() == 0) {
            e04VarM2471M = new ep3("An empty string is not a valid Instant", strMo2674t, b);
        } else {
            char cCharAt3 = strMo2674t.charAt(0);
            if (cCharAt3 == '+' || cCharAt3 == '-') {
                i = 1;
            } else {
                i = 0;
                cCharAt3 = ' ';
            }
            int iCharAt = 0;
            int i5 = i;
            while (i5 < strMo2674t.length() && '0' <= (cCharAt2 = strMo2674t.charAt(i5)) && cCharAt2 < ':') {
                iCharAt = (iCharAt * 10) + (strMo2674t.charAt(i5) - '0');
                i5++;
            }
            int i6 = i5 - i;
            if (i6 > 10) {
                e04VarM2471M = ds7.m2472N(strMo2674t, "Expected at most 10 digits for the year number, got " + i6 + " digits");
            } else if (i6 == 10 && strMo2674t.charAt(i) >= '2') {
                e04VarM2471M = ds7.m2472N(strMo2674t, "Expected at most 9 digits for the year number or year 1000000000, got " + i6 + " digits");
            } else if (i6 < 4) {
                e04VarM2471M = ds7.m2472N(strMo2674t, "The year number must be padded to 4 digits, got " + i6 + " digits");
            } else if (cCharAt3 == '+' && i6 == 4) {
                e04VarM2471M = ds7.m2472N(strMo2674t, "The '+' sign at the start is only valid for year numbers longer than 4 digits");
            } else if (cCharAt3 != ' ' || i6 == 4) {
                if (cCharAt3 == '-') {
                    iCharAt = -iCharAt;
                }
                int i7 = i5 + 16;
                if (strMo2674t.length() < i7) {
                    e04VarM2471M = ds7.m2472N(strMo2674t, "The input string is too short");
                } else {
                    ep3 ep3VarM2471M = ds7.m2471M(strMo2674t, "'-'", i5, new cn3((byte) 22));
                    if (ep3VarM2471M == null && (ep3VarM2471M = ds7.m2471M(strMo2674t, "'-'", i5 + 3, new cn3((byte) 23))) == null && (ep3VarM2471M = ds7.m2471M(strMo2674t, "'T' or 't'", i5 + 6, new cn3((byte) 24))) == null && (ep3VarM2471M = ds7.m2471M(strMo2674t, "':'", i5 + 9, new cn3((byte) 25))) == null) {
                        e04VarM2471M = ds7.m2471M(strMo2674t, "':'", i5 + 12, new cn3((byte) 26));
                        if (e04VarM2471M == null) {
                            int[] iArr = ds7.f6626h;
                            for (int i8 = 0; i8 < 10; i8++) {
                                ep3 ep3VarM2471M2 = ds7.m2471M(strMo2674t, "an ASCII digit", iArr[i8] + i5, new cn3((byte) 27));
                                if (ep3VarM2471M2 != null) {
                                    e04VarM2471M = ep3VarM2471M2;
                                }
                            }
                            int iM2473O = ds7.m2473O(i5 + 1, strMo2674t);
                            int iM2473O2 = ds7.m2473O(i5 + 4, strMo2674t);
                            int iM2473O3 = ds7.m2473O(i5 + 7, strMo2674t);
                            int iM2473O4 = ds7.m2473O(i5 + 10, strMo2674t);
                            int iM2473O5 = ds7.m2473O(i5 + 13, strMo2674t);
                            int i9 = i5 + 15;
                            if (strMo2674t.charAt(i9) == '.') {
                                i9 = i7;
                                int iCharAt2 = 0;
                                while (i9 < strMo2674t.length() && '0' <= (cCharAt = strMo2674t.charAt(i9)) && cCharAt < ':') {
                                    iCharAt2 = (iCharAt2 * 10) + (strMo2674t.charAt(i9) - '0');
                                    i9++;
                                }
                                int i10 = i9 - i7;
                                if (1 > i10 || i10 >= 10) {
                                    e04VarM2471M = ds7.m2472N(strMo2674t, "1..9 digits are supported for the fraction of the second, got " + i10 + " digits");
                                } else {
                                    i2 = iCharAt2 * ds7.f6625g[9 - i10];
                                }
                            } else {
                                i2 = 0;
                            }
                            if (i9 >= strMo2674t.length()) {
                                e04VarM2471M = ds7.m2472N(strMo2674t, "The UTC offset at the end of the string is missing");
                            } else {
                                char cCharAt4 = strMo2674t.charAt(i9);
                                if (cCharAt4 == '+' || cCharAt4 == '-') {
                                    int length = strMo2674t.length() - i9;
                                    if (length > 9) {
                                        e04VarM2471M = ds7.m2472N(strMo2674t, "The UTC offset string \"" + ds7.m2479U(16, strMo2674t.subSequence(i9, strMo2674t.length()).toString()) + "\" is too long");
                                    } else if (length % 3 != 0) {
                                        e04VarM2471M = ds7.m2472N(strMo2674t, "Invalid UTC offset string \"" + strMo2674t.subSequence(i9, strMo2674t.length()).toString() + '\"');
                                    } else {
                                        int[] iArr2 = ds7.f6627i;
                                        int i11 = 0;
                                        for (int i12 = 2; i11 < i12; i12 = 2) {
                                            int i13 = i9 + iArr2[i11];
                                            if (i13 >= strMo2674t.length()) {
                                                break;
                                            }
                                            if (strMo2674t.charAt(i13) != ':') {
                                                StringBuilder sbM10175r = tc5.m10175r(i13, "Expected ':' at index ", ", got '");
                                                sbM10175r.append(strMo2674t.charAt(i13));
                                                sbM10175r.append('\'');
                                                e04VarM2471M = ds7.m2472N(strMo2674t, sbM10175r.toString());
                                            } else {
                                                i11++;
                                            }
                                        }
                                        int[] iArr3 = ds7.f6628j;
                                        int i14 = 0;
                                        while (i14 < 6 && (i4 = iArr3[i14] + i9) < strMo2674t.length()) {
                                            char cCharAt5 = strMo2674t.charAt(i4);
                                            int[] iArr4 = iArr3;
                                            if ('0' > cCharAt5 || cCharAt5 >= ':') {
                                                StringBuilder sbM10175r2 = tc5.m10175r(i4, "Expected an ASCII digit at index ", ", got '");
                                                sbM10175r2.append(strMo2674t.charAt(i4));
                                                sbM10175r2.append('\'');
                                                e04VarM2471M = ds7.m2472N(strMo2674t, sbM10175r2.toString());
                                            } else {
                                                i14++;
                                                iArr3 = iArr4;
                                            }
                                        }
                                        int iM2473O6 = ds7.m2473O(i9 + 1, strMo2674t);
                                        int iM2473O7 = length > 3 ? ds7.m2473O(i9 + 4, strMo2674t) : 0;
                                        int iM2473O8 = length > 6 ? ds7.m2473O(i9 + 7, strMo2674t) : 0;
                                        if (iM2473O7 > 59) {
                                            e04VarM2471M = ds7.m2472N(strMo2674t, "Expected offset-minute-of-hour in 0..59, got " + iM2473O7);
                                        } else if (iM2473O8 > 59) {
                                            e04VarM2471M = ds7.m2472N(strMo2674t, "Expected offset-second-of-minute in 0..59, got " + iM2473O8);
                                        } else if (iM2473O6 <= 17 || (iM2473O6 == 18 && iM2473O7 == 0 && iM2473O8 == 0)) {
                                            i3 = ((iM2473O7 * 60) + (iM2473O6 * 3600) + iM2473O8) * (cCharAt4 == '-' ? -1 : 1);
                                            if (1 <= iM2473O || iM2473O >= 13) {
                                                e04VarM2471M = ds7.m2472N(strMo2674t, "Expected a month number in 1..12, got " + iM2473O);
                                            } else if (1 > iM2473O2) {
                                                StringBuilder sbM10178u = tc5.m10178u("Expected a valid day-of-month for month ", iM2473O, " of year ", iCharAt, ", got ");
                                                sbM10178u.append(iM2473O2);
                                                e04VarM2471M = ds7.m2472N(strMo2674t, sbM10178u.toString());
                                            } else {
                                                int i15 = iCharAt & 3;
                                                if (iM2473O2 > (iM2473O != 2 ? (iM2473O == 4 || iM2473O == 6 || iM2473O == 9 || iM2473O == 11) ? 30 : 31 : i15 == 0 && (iCharAt % 100 != 0 || iCharAt % 400 == 0) ? 29 : 28)) {
                                                    StringBuilder sbM10178u2 = tc5.m10178u("Expected a valid day-of-month for month ", iM2473O, " of year ", iCharAt, ", got ");
                                                    sbM10178u2.append(iM2473O2);
                                                    e04VarM2471M = ds7.m2472N(strMo2674t, sbM10178u2.toString());
                                                } else if (iM2473O3 > 23) {
                                                    e04VarM2471M = ds7.m2472N(strMo2674t, "Expected hour in 0..23, got " + iM2473O3);
                                                } else if (iM2473O4 > 59) {
                                                    e04VarM2471M = ds7.m2472N(strMo2674t, "Expected minute-of-hour in 0..59, got " + iM2473O4);
                                                } else if (iM2473O5 > 59) {
                                                    e04VarM2471M = ds7.m2472N(strMo2674t, "Expected second-of-minute in 0..59, got " + iM2473O5);
                                                } else {
                                                    long j = iCharAt;
                                                    long j2 = 365 * j;
                                                    long j3 = (j >= 0 ? ((j + 399) / 400) + (((j + 3) / 4) - ((j + 99) / 100)) + j2 : j2 - ((j / (-400)) + ((j / (-4)) - (j / (-100))))) + ((long) (((iM2473O * 367) - 362) / 12)) + ((long) (iM2473O2 - 1));
                                                    if (iM2473O > 2) {
                                                        j3 = (i15 != 0 || (iCharAt % 100 == 0 && iCharAt % 400 != 0)) ? j3 - 2 : (-1) + j3;
                                                    }
                                                    e04VarM2471M = new d04((((j3 - 719528) * 86400) + ((long) (((iM2473O4 * 60) + (iM2473O3 * 3600)) + iM2473O5))) - ((long) i3), i2);
                                                }
                                            }
                                        } else {
                                            e04VarM2471M = ds7.m2472N(strMo2674t, "Expected an offset in -18:00..+18:00, got " + strMo2674t.subSequence(i9, strMo2674t.length()).toString());
                                        }
                                    }
                                } else if (cCharAt4 == 'Z' || cCharAt4 == 'z') {
                                    int i16 = i9 + 1;
                                    if (strMo2674t.length() == i16) {
                                        i3 = 0;
                                        if (1 <= iM2473O) {
                                            e04VarM2471M = ds7.m2472N(strMo2674t, "Expected a month number in 1..12, got " + iM2473O);
                                        } else {
                                            e04VarM2471M = ds7.m2472N(strMo2674t, "Expected a month number in 1..12, got " + iM2473O);
                                        }
                                    } else {
                                        e04VarM2471M = ds7.m2472N(strMo2674t, "Extra text after the instant at position " + i16);
                                    }
                                } else {
                                    e04VarM2471M = ds7.m2472N(strMo2674t, "Expected the UTC offset at position " + i9 + ", got '" + cCharAt4 + '\'');
                                }
                            }
                        }
                    } else {
                        e04VarM2471M = ep3VarM2471M;
                    }
                }
            } else {
                e04VarM2471M = ds7.m2472N(strMo2674t, "A '+' or '-' sign is required for year numbers longer than 4 digits");
            }
        }
        return e04VarM2471M.toInstant();
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        a04 a04Var = (a04) obj;
        a04Var.getClass();
        eo2Var.mo138F(a04Var.toString());
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return f8662b;
    }
}

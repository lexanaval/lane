package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class cv0 {

    /* JADX INFO: renamed from: e */
    public static final av0 f5129e;

    /* JADX INFO: renamed from: f */
    public static final cv0 f5130f;

    /* JADX INFO: renamed from: a */
    public final boolean f5131a;

    /* JADX INFO: renamed from: b */
    public final boolean f5132b;

    /* JADX INFO: renamed from: c */
    public final int f5133c;

    /* JADX INFO: renamed from: d */
    public final bv0 f5134d;

    static {
        bv0 bv0Var = bv0.f3283i;
        f5129e = new av0(false, false, -1, bv0Var);
        f5130f = new cv0(true, false, -1, bv0Var);
        new cv0(false, true, 76, bv0Var);
        new cv0(false, true, 64, bv0Var);
    }

    public cv0(boolean z, boolean z2, int i, bv0 bv0Var) {
        this.f5131a = z;
        this.f5132b = z2;
        this.f5133c = i;
        this.f5134d = bv0Var;
        if (z && z2) {
            fr2.m3618q("Failed requirement.");
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:126:0x0180 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:0x0116 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:0x0140 A[EDGE_INSN: B:133:0x0140->B:73:0x0140 BREAK  A[LOOP:2: B:69:0x0131->B:72:0x013d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0113  */
    /* JADX WARN: Code duplicated, block: B:59:0x0119  */
    /* JADX WARN: Code duplicated, block: B:61:0x0120  */
    /* JADX WARN: Code duplicated, block: B:63:0x0123 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x0125  */
    /* JADX WARN: Code duplicated, block: B:66:0x012b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x012d  */
    /* JADX WARN: Code duplicated, block: B:69:0x0131 A[ADDED_TO_REGION, LOOP:2: B:69:0x0131->B:72:0x013d, LOOP_START, PHI: r14
  0x0131: PHI (r14v15 int) = (r14v12 int), (r14v16 int) binds: [B:68:0x012f, B:72:0x013d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:70:0x0133  */
    /* JADX WARN: Code duplicated, block: B:72:0x013d A[LOOP:2: B:69:0x0131->B:72:0x013d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:79:0x0155  */
    /* JADX WARN: Code duplicated, block: B:81:0x015d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x0165  */
    /* JADX WARN: Code duplicated, block: B:86:0x016d  */
    /* JADX WARN: Code duplicated, block: B:88:0x0177 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x0179  */
    /* JADX WARN: Code duplicated, block: B:93:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:95:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:96:0x01ca  */
    /* JADX INFO: renamed from: a */
    public static byte[] m2151a(cv0 cv0Var, CharSequence charSequence, int i, int i2) {
        byte[] bytes;
        int i3;
        int i4;
        int i5;
        int i6;
        int[] iArr;
        int i7;
        int i8;
        int i9;
        bv0 bv0Var;
        int i10;
        int i11 = 0;
        int i12 = (i2 & 2) != 0 ? 0 : i;
        int length = charSequence.length();
        cv0Var.getClass();
        bv0 bv0Var2 = cv0Var.f5134d;
        boolean z = cv0Var.f5132b;
        charSequence.getClass();
        if (charSequence instanceof String) {
            String str = (String) charSequence;
            C0823w5.m11377m(i12, length, str.length());
            bytes = str.substring(i12, length).getBytes(z81.f43003b);
            bytes.getClass();
        } else {
            C0823w5.m11377m(i12, length, charSequence.length());
            byte[] bArr = new byte[length - i12];
            int i13 = 0;
            while (i12 < length) {
                char cCharAt = charSequence.charAt(i12);
                if (cCharAt <= 255) {
                    bArr[i13] = (byte) cCharAt;
                    i13++;
                } else {
                    bArr[i13] = 63;
                    i13++;
                }
                i12++;
            }
            bytes = bArr;
        }
        int length2 = bytes.length;
        C0823w5.m11377m(0, length2, bytes.length);
        int i14 = 1;
        int i15 = -2;
        if (length2 == 0) {
            i4 = 0;
        } else {
            if (length2 == 1) {
                fr2.m3618q(ov6.m8185m(length2, "Input should have at least 2 symbols for Base64 decoding, startIndex: 0, endIndex: "));
                return null;
            }
            if (z) {
                i3 = length2;
                for (int i16 = 0; i16 < length2; i16++) {
                    int i17 = dv0.f6734a[bytes[i16] & 255];
                    if (i17 < 0) {
                        if (i17 == -2) {
                            i3 -= length2 - i16;
                            break;
                        }
                        i3--;
                    }
                }
            } else if (bytes[length2 - 1] == 61) {
                i3 = length2 - 1;
                if (bytes[length2 - 2] == 61) {
                    i3 = length2 - 2;
                }
            } else {
                i3 = length2;
            }
            i4 = (int) ((((long) i3) * 6) / 8);
        }
        byte[] bArr2 = new byte[i4];
        int[] iArr2 = cv0Var.f5131a ? dv0.f6735b : dv0.f6734a;
        int i18 = -8;
        int i19 = 0;
        int i20 = 0;
        int i21 = -8;
        while (true) {
            i14 = i14;
            if (i19 >= length2) {
                i5 = 0;
                break;
            }
            if (i21 == i18) {
                i6 = 8;
                int i22 = i19 + 3;
                if (i22 < length2) {
                    iArr = iArr2;
                    int i23 = i19 + 4;
                    int i24 = (iArr2[bytes[i19] & 255] << 18) | (iArr2[bytes[i19 + 1] & 255] << 12) | (iArr[bytes[i19 + 2] & 255] << 6) | iArr[bytes[i22] & 255];
                    if (i24 >= 0) {
                        bArr2[i11] = (byte) (i24 >> 16);
                        int i25 = i11 + 2;
                        bArr2[i11 + 1] = (byte) (i24 >> 8);
                        i11 += 3;
                        bArr2[i25] = (byte) i24;
                        i14 = i14;
                        iArr2 = iArr;
                        i19 = i23;
                    }
                    i15 = -2;
                    i18 = -8;
                }
                i7 = bytes[i19] & 255;
                i8 = iArr[i7];
                if (i8 < 0) {
                    i19++;
                    i20 = (i20 << 6) | i8;
                    i9 = i21 + 6;
                    if (i9 >= 0) {
                        bArr2[i11] = (byte) (i20 >>> i9);
                        i20 &= (i14 << i9) - 1;
                        i21 -= 2;
                        i11++;
                    } else {
                        i21 = i9;
                    }
                } else {
                    if (i8 == -2) {
                        if (i21 != -8) {
                            fr2.m3618q(ov6.m8185m(i19, "Redundant pad character at index "));
                            return null;
                        }
                        bv0Var = bv0.f3284j;
                        if (i21 != -6) {
                            if (i21 != -4) {
                                if (bv0Var2 != bv0Var) {
                                    fr2.m3618q(ov6.m8185m(i19, "The padding option is set to ABSENT, but the input has a pad character at index "));
                                    return null;
                                }
                                i10 = i19 + 1;
                                if (z) {
                                    while (i10 < length2) {
                                        if (dv0.f6734a[bytes[i10] & 255] == -1) {
                                            break;
                                        }
                                        i10++;
                                    }
                                }
                                if (i10 != length2 || bytes[i10] != 61) {
                                    fr2.m3618q(ov6.m8185m(i10, "Missing one pad character at index "));
                                    return null;
                                }
                                i19 = i10 + 1;
                            } else if (i21 != -2) {
                                fr2.m3619r("Unreachable");
                                return null;
                            }
                            i5 = i14;
                            i15 = -2;
                            break;
                        }
                        if (bv0Var2 == bv0Var) {
                            fr2.m3618q(ov6.m8185m(i19, "The padding option is set to ABSENT, but the input has a pad character at index "));
                            return null;
                        }
                        i19++;
                        i5 = i14;
                        i15 = -2;
                        break;
                    }
                    if (z) {
                        char c = (char) i7;
                        vv6.m11125k(i6);
                        String string = Integer.toString(i7, i6);
                        string.getClass();
                        throw new IllegalArgumentException("Invalid symbol '" + c + "'(" + string + ") at index " + i19);
                    }
                    i19++;
                }
                iArr2 = iArr;
                i15 = -2;
                i18 = -8;
            } else {
                i6 = 8;
            }
            iArr = iArr2;
            i7 = bytes[i19] & 255;
            i8 = iArr[i7];
            if (i8 < 0) {
                i19++;
                i20 = (i20 << 6) | i8;
                i9 = i21 + 6;
                if (i9 >= 0) {
                    bArr2[i11] = (byte) (i20 >>> i9);
                    i20 &= (i14 << i9) - 1;
                    i21 -= 2;
                    i11++;
                } else {
                    i21 = i9;
                }
            } else {
                if (i8 == -2) {
                    if (i21 != -8) {
                        fr2.m3618q(ov6.m8185m(i19, "Redundant pad character at index "));
                        return null;
                    }
                    bv0Var = bv0.f3284j;
                    if (i21 != -6) {
                        if (i21 != -4) {
                            if (bv0Var2 != bv0Var) {
                                fr2.m3618q(ov6.m8185m(i19, "The padding option is set to ABSENT, but the input has a pad character at index "));
                                return null;
                            }
                            i10 = i19 + 1;
                            if (z) {
                                while (i10 < length2) {
                                    if (dv0.f6734a[bytes[i10] & 255] == -1) {
                                        break;
                                        break;
                                    }
                                    i10++;
                                }
                            }
                            if (i10 != length2) {
                            }
                            fr2.m3618q(ov6.m8185m(i10, "Missing one pad character at index "));
                            return null;
                        }
                        if (i21 != -2) {
                            fr2.m3619r("Unreachable");
                            return null;
                        }
                        i5 = i14;
                        i15 = -2;
                        break;
                    }
                    if (bv0Var2 == bv0Var) {
                        fr2.m3618q(ov6.m8185m(i19, "The padding option is set to ABSENT, but the input has a pad character at index "));
                        return null;
                    }
                    i19++;
                    i5 = i14;
                    i15 = -2;
                    break;
                }
                if (z) {
                    char c2 = (char) i7;
                    vv6.m11125k(i6);
                    String string2 = Integer.toString(i7, i6);
                    string2.getClass();
                    throw new IllegalArgumentException("Invalid symbol '" + c2 + "'(" + string2 + ") at index " + i19);
                }
                i19++;
            }
            iArr2 = iArr;
            i15 = -2;
            i18 = -8;
        }
        if (i21 == i15) {
            fr2.m3618q("The last unit of input does not have enough bits");
            return null;
        }
        if (i21 != -8 && i5 == 0 && bv0Var2 == bv0.f3283i) {
            fr2.m3618q("The padding option is set to PRESENT, but the input is not properly padded");
            return null;
        }
        if (i20 != 0) {
            fr2.m3618q("The pad bits must be zeros");
            return null;
        }
        if (z) {
            while (i19 < length2) {
                if (dv0.f6734a[bytes[i19] & 255] != -1) {
                    break;
                }
                i19++;
            }
        }
        if (i19 >= length2) {
            if (i11 == i4) {
                return bArr2;
            }
            fr2.m3619r("Check failed.");
            return null;
        }
        int i26 = bytes[i19] & 255;
        StringBuilder sb = new StringBuilder("Symbol '");
        sb.append((char) i26);
        sb.append("'(");
        vv6.m11125k(8);
        String string3 = Integer.toString(i26, 8);
        string3.getClass();
        sb.append(string3);
        sb.append(") at index ");
        fr2.m3618q(tc5.m10171n(sb, i19 - 1, " is prohibited after the pad character"));
        return null;
    }
}

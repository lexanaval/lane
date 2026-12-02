package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class jm8 {

    /* JADX INFO: renamed from: a */
    public static final int[] f16443a;

    /* JADX INFO: renamed from: b */
    public static final long f16444b;

    /* JADX INFO: renamed from: c */
    public static final long f16445c;

    /* JADX INFO: renamed from: d */
    public static final long f16446d;

    /* JADX INFO: renamed from: e */
    public static final long f16447e;

    /* JADX INFO: renamed from: f */
    public static final long f16448f;

    /* JADX INFO: renamed from: g */
    public static final long f16449g;

    /* JADX INFO: renamed from: h */
    public static final int f16450h;

    /* JADX INFO: renamed from: i */
    public static final int f16451i;

    /* JADX INFO: renamed from: j */
    public static final int f16452j;

    /* JADX INFO: renamed from: k */
    public static final int f16453k;

    /* JADX INFO: renamed from: l */
    public static final int f16454l;

    /* JADX INFO: renamed from: m */
    public static final int f16455m;

    /* JADX INFO: renamed from: n */
    public static final im8 f16456n;

    static {
        int[] iArr = new int[61];
        f16443a = iArr;
        iArr[2] = iArr[2] | 1;
        iArr[3] = iArr[3] | 1;
        iArr[0] = iArr[0] | 1;
        iArr[1] = iArr[1] | 1;
        iArr[6] = iArr[6] | 8;
        iArr[7] = iArr[7] | 8;
        iArr[4] = iArr[4] | 8;
        iArr[5] = iArr[5] | 8;
        iArr[8] = iArr[8] | 3;
        iArr[35] = iArr[35] | 2;
        iArr[50] = iArr[50] | 2;
        iArr[9] = iArr[9] | 8;
        iArr[10] = iArr[10] | 8;
        iArr[11] = iArr[11] | 8;
        iArr[12] = iArr[12] | 8;
        iArr[13] = iArr[13] | 8;
        iArr[14] = iArr[14] | 8;
        iArr[15] = iArr[15] | 8;
        iArr[16] = iArr[16] | 8;
        iArr[17] = iArr[17] | 8;
        iArr[18] = iArr[18] | 8;
        iArr[19] = iArr[19] | 8;
        iArr[20] = iArr[20] | 8;
        iArr[21] = iArr[21] | 4;
        iArr[22] = iArr[22] | 4;
        iArr[23] = iArr[23] | 4;
        iArr[24] = iArr[24] | 4;
        iArr[25] = iArr[25] | 4;
        iArr[29] = iArr[29] | 4;
        iArr[30] = iArr[30] | 4;
        iArr[26] = iArr[26] | 4;
        iArr[27] = iArr[27] | 4;
        iArr[28] = iArr[28] | 4;
        iArr[32] = iArr[32] | 4;
        iArr[34] = iArr[34] | 2;
        iArr[51] = iArr[51] | 2;
        iArr[36] = iArr[36] | 2;
        iArr[52] = iArr[52] | 2;
        iArr[31] = iArr[31] | 4;
        iArr[53] = iArr[53] | 2;
        iArr[54] = iArr[54] | 4;
        iArr[55] = iArr[55] | 2;
        iArr[56] = iArr[56] | 2;
        iArr[37] = iArr[37] | 32;
        iArr[57] = iArr[57] | 32;
        iArr[58] = iArr[58] | 48;
        iArr[59] = iArr[59] | 48;
        iArr[60] = iArr[60] | 48;
        iArr[46] = iArr[46] | 48;
        iArr[47] = iArr[47] | 48;
        iArr[48] = iArr[48] | 48;
        iArr[43] = iArr[43] | 48;
        iArr[49] = iArr[49] | 48;
        iArr[39] = iArr[39] | 48;
        iArr[40] = iArr[40] | 48;
        iArr[41] = iArr[41] | 48;
        iArr[42] = iArr[42] | 48;
        iArr[44] = iArr[44] | 48;
        iArr[45] = iArr[45] | 48;
        iArr[38] = iArr[38] | 48;
        f16444b = m5762f(1);
        f16445c = m5762f(8);
        f16446d = m5762f(2);
        f16447e = m5762f(4);
        f16448f = m5762f(32);
        f16449g = m5762f(16);
        f16450h = m5760d(1);
        f16451i = m5760d(8);
        f16452j = m5760d(2);
        f16453k = m5760d(4);
        f16454l = m5760d(32);
        f16455m = m5760d(16);
        f16456n = new im8();
    }

    /* JADX WARN: Code duplicated, block: B:231:0x05a0  */
    /* JADX WARN: Code duplicated, block: B:232:0x05a2  */
    /* JADX WARN: Code duplicated, block: B:240:0x05b2  */
    /* JADX INFO: renamed from: a */
    public static final void m5757a(im8 im8Var, im8 im8Var2, ep3 ep3Var, long j, int i, im8 im8Var3) {
        float f;
        double d;
        long j2;
        long j3;
        long j4;
        Object objMo4656b;
        long jM5765i = m5765i(i, j);
        int iM5764h = (im8Var.f14846b | im8Var2.f14846b) & m5764h(i, j);
        long j5 = (im8Var.f14845a | im8Var2.f14845a) & jM5765i;
        if ((iM5764h & 135) != 0) {
            if ((iM5764h & 1) != 0) {
                j5 &= -34359738369L;
            }
            if ((iM5764h & 128) != 0) {
                j5 &= -137438953473L;
            }
            if ((iM5764h & 2) != 0) {
                j5 &= -17179869185L;
            }
            if ((iM5764h & 4) != 0) {
                j5 &= -68719476737L;
            }
        }
        long j6 = 0;
        if (j5 == 0 && iM5764h == 0) {
            return;
        }
        float f2 = 1.0f;
        if ((f16445c & j5) != 0) {
            if ((j5 & 16) != 0) {
                float fM3112Z = ep3Var.m3112Z(4);
                float f3 = im8Var.f14851g;
                float f4 = im8Var2.f14851g;
                boolean zIsNaN = Float.isNaN(f3);
                boolean zIsNaN2 = Float.isNaN(f4);
                float f5 = (fM3112Z * f4) + ((1.0f - fM3112Z) * f3);
                if (zIsNaN) {
                    f3 = f4;
                } else if (!zIsNaN2) {
                    f3 = f5;
                }
                im8Var3.f14845a |= 16;
                im8Var3.f14851g = f3;
            } else {
                j6 = 0;
            }
            if ((j5 & 32) != j6) {
                float fM3112Z2 = ep3Var.m3112Z(5);
                float f6 = im8Var.f14852h;
                float f7 = im8Var2.f14852h;
                boolean zIsNaN3 = Float.isNaN(f6);
                boolean zIsNaN4 = Float.isNaN(f7);
                float f8 = (fM3112Z2 * f7) + ((1.0f - fM3112Z2) * f6);
                if (zIsNaN3) {
                    f6 = f7;
                } else if (!zIsNaN4) {
                    f6 = f8;
                }
                im8Var3.f14845a |= 32;
                im8Var3.f14852h = f6;
            }
            if ((j5 & 64) != j6) {
                float fM3112Z3 = ep3Var.m3112Z(6);
                float f9 = im8Var.f14853i;
                float f10 = im8Var2.f14853i;
                boolean zIsNaN5 = Float.isNaN(f9);
                boolean zIsNaN6 = Float.isNaN(f10);
                float f11 = (fM3112Z3 * f10) + ((1.0f - fM3112Z3) * f9);
                if (zIsNaN5) {
                    f9 = f10;
                } else if (!zIsNaN6) {
                    f9 = f11;
                }
                im8Var3.f14845a |= 64;
                im8Var3.f14853i = f9;
            }
            if ((j5 & 128) != j6) {
                float fM3112Z4 = ep3Var.m3112Z(7);
                float f12 = im8Var.f14854j;
                float f13 = im8Var2.f14854j;
                boolean zIsNaN7 = Float.isNaN(f12);
                boolean zIsNaN8 = Float.isNaN(f13);
                float f14 = (fM3112Z4 * f13) + ((1.0f - fM3112Z4) * f12);
                if (zIsNaN7) {
                    f12 = f13;
                } else if (!zIsNaN8) {
                    f12 = f14;
                }
                im8Var3.f14845a |= 128;
                im8Var3.f14854j = f12;
            }
            if ((j5 & 8192) != j6) {
                float fM3112Z5 = ep3Var.m3112Z(13);
                float f15 = im8Var.f14860p;
                float f16 = im8Var2.f14860p;
                boolean zIsNaN9 = Float.isNaN(f15);
                boolean zIsNaN10 = Float.isNaN(f16);
                float f17 = (fM3112Z5 * f16) + ((1.0f - fM3112Z5) * f15);
                if (zIsNaN9) {
                    f15 = f16;
                } else if (!zIsNaN10) {
                    f15 = f17;
                }
                im8Var3.f14845a |= 8192;
                im8Var3.f14860p = f15;
            }
            if ((j5 & 16384) != j6) {
                float fM3112Z6 = ep3Var.m3112Z(14);
                float f18 = im8Var.f14861q;
                float f19 = im8Var2.f14861q;
                boolean zIsNaN11 = Float.isNaN(f18);
                boolean zIsNaN12 = Float.isNaN(f19);
                float f20 = (fM3112Z6 * f19) + ((1.0f - fM3112Z6) * f18);
                if (zIsNaN11) {
                    f18 = f19;
                } else if (!zIsNaN12) {
                    f18 = f20;
                }
                im8Var3.f14845a |= 16384;
                im8Var3.f14861q = f18;
            }
            if ((j5 & 32768) != j6) {
                float fM3112Z7 = ep3Var.m3112Z(15);
                float f21 = im8Var.f14862r;
                float f22 = im8Var2.f14862r;
                boolean zIsNaN13 = Float.isNaN(f21);
                boolean zIsNaN14 = Float.isNaN(f22);
                float f23 = (fM3112Z7 * f22) + ((1.0f - fM3112Z7) * f21);
                if (zIsNaN13) {
                    f21 = f22;
                } else if (!zIsNaN14) {
                    f21 = f23;
                }
                im8Var3.f14845a |= 32768;
                im8Var3.f14862r = f21;
            }
            if ((j5 & 65536) != j6) {
                float fM3112Z8 = ep3Var.m3112Z(16);
                float f24 = im8Var.f14863s;
                float f25 = im8Var2.f14863s;
                boolean zIsNaN15 = Float.isNaN(f24);
                boolean zIsNaN16 = Float.isNaN(f25);
                float f26 = (fM3112Z8 * f25) + ((1.0f - fM3112Z8) * f24);
                if (zIsNaN15) {
                    f24 = f25;
                } else if (!zIsNaN16) {
                    f24 = f26;
                }
                im8Var3.f14845a |= 65536;
                im8Var3.f14863s = f24;
            }
            if ((j5 & 512) != j6) {
                float fM3112Z9 = ep3Var.m3112Z(9);
                float f27 = im8Var.f14856l;
                float f28 = im8Var2.f14856l;
                boolean zIsNaN17 = Float.isNaN(f27);
                boolean zIsNaN18 = Float.isNaN(f28);
                float f29 = (fM3112Z9 * f28) + ((1.0f - fM3112Z9) * f27);
                if (zIsNaN17) {
                    f27 = f28;
                } else if (!zIsNaN18) {
                    f27 = f29;
                }
                im8Var3.f14845a = (im8Var3.f14845a | 512) & (-2049);
                im8Var3.f14856l = f27;
                im8Var3.f14858n = Float.NaN;
            }
            if ((j5 & 1024) != j6) {
                float fM3112Z10 = ep3Var.m3112Z(10);
                float f30 = im8Var.f14857m;
                float f31 = im8Var2.f14857m;
                boolean zIsNaN19 = Float.isNaN(f30);
                boolean zIsNaN20 = Float.isNaN(f31);
                float f32 = (fM3112Z10 * f31) + ((1.0f - fM3112Z10) * f30);
                if (zIsNaN19) {
                    f30 = f31;
                } else if (!zIsNaN20) {
                    f30 = f32;
                }
                im8Var3.f14845a = (im8Var3.f14845a | 1024) & (-4097);
                im8Var3.f14857m = f30;
                im8Var3.f14859o = Float.NaN;
            }
            if ((j5 & 2048) != j6) {
                float fM3112Z11 = ep3Var.m3112Z(11);
                float f33 = im8Var.f14858n;
                float f34 = im8Var2.f14858n;
                boolean zIsNaN21 = Float.isNaN(f33);
                boolean zIsNaN22 = Float.isNaN(f34);
                float f35 = (fM3112Z11 * f34) + ((1.0f - fM3112Z11) * f33);
                if (zIsNaN21) {
                    f33 = f34;
                } else if (!zIsNaN22) {
                    f33 = f35;
                }
                im8Var3.f14845a = (im8Var3.f14845a & (-513)) | 2048;
                im8Var3.f14858n = f33;
                im8Var3.f14856l = Float.NaN;
            }
            if ((j5 & 4096) != j6) {
                float fM3112Z12 = ep3Var.m3112Z(12);
                float f36 = im8Var.f14859o;
                float f37 = im8Var2.f14859o;
                boolean zIsNaN23 = Float.isNaN(f36);
                boolean zIsNaN24 = Float.isNaN(f37);
                float f38 = (fM3112Z12 * f37) + ((1.0f - fM3112Z12) * f36);
                if (zIsNaN23) {
                    f36 = f37;
                } else if (!zIsNaN24) {
                    f36 = f38;
                }
                im8Var3.f14845a = (im8Var3.f14845a & (-1025)) | 4096;
                im8Var3.f14859o = f36;
                im8Var3.f14857m = Float.NaN;
            }
            if ((j5 & 131072) != j6) {
                float fM3112Z13 = ep3Var.m3112Z(17);
                float f39 = im8Var.f14866v;
                float f40 = im8Var2.f14866v;
                boolean zIsNaN25 = Float.isNaN(f39);
                boolean zIsNaN26 = Float.isNaN(f40);
                float f41 = (fM3112Z13 * f40) + ((1.0f - fM3112Z13) * f39);
                if (zIsNaN25) {
                    f39 = f40;
                } else if (!zIsNaN26) {
                    f39 = f41;
                }
                im8Var3.f14845a |= 131072;
                im8Var3.f14866v = f39;
            }
            if ((j5 & 524288) != j6) {
                float fM3112Z14 = ep3Var.m3112Z(19);
                float f42 = im8Var.f14867w;
                float f43 = im8Var2.f14867w;
                boolean zIsNaN27 = Float.isNaN(f42);
                boolean zIsNaN28 = Float.isNaN(f43);
                float f44 = (fM3112Z14 * f43) + ((1.0f - fM3112Z14) * f42);
                if (zIsNaN27) {
                    f42 = f43;
                } else if (!zIsNaN28) {
                    f42 = f44;
                }
                im8Var3.f14845a |= 524288;
                im8Var3.f14867w = f42;
            }
            if ((j5 & 262144) != j6) {
                float fM3112Z15 = ep3Var.m3112Z(18);
                float f45 = im8Var.f14864t;
                float f46 = im8Var2.f14864t;
                boolean zIsNaN29 = Float.isNaN(f45);
                boolean zIsNaN30 = Float.isNaN(f46);
                float f47 = (fM3112Z15 * f46) + ((1.0f - fM3112Z15) * f45);
                if (zIsNaN29) {
                    f45 = f46;
                } else if (!zIsNaN30) {
                    f45 = f47;
                }
                im8Var3.f14845a |= 262144;
                im8Var3.f14864t = f45;
            }
            if ((j5 & 1048576) != j6) {
                float fM3112Z16 = ep3Var.m3112Z(20);
                float f48 = im8Var.f14865u;
                float f49 = im8Var2.f14865u;
                boolean zIsNaN31 = Float.isNaN(f48);
                boolean zIsNaN32 = Float.isNaN(f49);
                float f50 = (fM3112Z16 * f49) + ((1.0f - fM3112Z16) * f48);
                if (zIsNaN31) {
                    f48 = f49;
                } else if (!zIsNaN32) {
                    f48 = f50;
                }
                im8Var3.f14845a |= 1048576;
                im8Var3.f14865u = f48;
            }
        } else {
            j6 = 0;
        }
        if ((f16444b & j5) != j6) {
            if ((j5 & 1) != j6) {
                float fM4843m = i15.m4843m(im8Var.f14847c, im8Var2.f14847c, ep3Var.m3112Z(0));
                im8Var3.f14845a |= 1;
                im8Var3.f14847c = fM4843m;
            }
            if ((j5 & 2) != j6) {
                float fM4843m2 = i15.m4843m(im8Var.f14848d, im8Var2.f14848d, ep3Var.m3112Z(1));
                im8Var3.f14845a |= 2;
                im8Var3.f14848d = fM4843m2;
            }
            if ((j5 & 4) != j6) {
                float fM4843m3 = i15.m4843m(im8Var.f14849e, im8Var2.f14849e, ep3Var.m3112Z(2));
                im8Var3.f14845a |= 4;
                im8Var3.f14849e = fM4843m3;
            }
            if ((j5 & 8) != j6) {
                float fM4843m4 = i15.m4843m(im8Var.f14850f, im8Var2.f14850f, ep3Var.m3112Z(3));
                im8Var3.f14845a |= 8;
                im8Var3.f14850f = fM4843m4;
            }
        }
        char c = '\b';
        if ((f16446d & j5) != j6) {
            if ((j5 & 256) != j6) {
                float fM4843m5 = i15.m4843m(im8Var.f14855k, im8Var2.f14855k, ep3Var.m3112Z(8));
                im8Var3.f14845a |= 256;
                im8Var3.f14855k = fM4843m5;
            }
            if ((j5 & 34359738368L) != j6) {
                long jM5779B = jo7.m5779B(im8Var.f14868x, im8Var2.f14868x, ep3Var.m3112Z(50));
                im8Var3.f14845a |= 34359738368L;
                im8Var3.f14846b &= -2;
                im8Var3.f14868x = jM5779B;
                im8Var3.f14869y = null;
            }
            if ((j5 & 17179869184L) != j6) {
                long jM5779B2 = jo7.m5779B(im8Var.f14870z, im8Var2.f14870z, ep3Var.m3112Z(51));
                im8Var3.f14845a |= 17179869184L;
                im8Var3.f14846b &= -3;
                im8Var3.f14870z = jM5779B2;
                im8Var3.f14821A = null;
            }
            if ((j5 & 68719476736L) != j6) {
                long jM5779B3 = jo7.m5779B(im8Var.f14822B, im8Var2.f14822B, ep3Var.m3112Z(52));
                im8Var3.f14845a |= 68719476736L;
                im8Var3.f14846b &= -5;
                im8Var3.f14822B = jM5779B3;
                im8Var3.f14823C = null;
            }
        } else {
            j5 = j5;
            f2 = 1.0f;
            c = '\b';
        }
        if ((f16452j & iM5764h) != 0) {
            if ((iM5764h & 1) != 0) {
                f = 0.5f;
                d = 0.5d;
                im8Var3.m5195b(m5758b(im8Var.f14869y, im8Var.f14868x, im8Var2.f14869y, im8Var2.f14868x, ep3Var.m3112Z(50)));
            } else {
                f = 0.5f;
                d = 0.5d;
            }
            if ((iM5764h & 2) != 0) {
                im8Var3.m5194a(m5758b(im8Var.f14821A, im8Var.f14870z, im8Var2.f14821A, im8Var2.f14870z, ep3Var.m3112Z(51)));
            }
            if ((iM5764h & 4) != 0) {
                im8Var3.m5204k(m5758b(im8Var.f14823C, im8Var.f14822B, im8Var2.f14823C, im8Var2.f14822B, ep3Var.m3112Z(52)));
            }
            if ((iM5764h & 64) != 0) {
                Object objM5759c = m5759c(im8Var.f14826F, im8Var2.f14826F, ep3Var.m3112Z(56));
                int i2 = im8Var3.f14846b;
                im8Var3.f14846b = objM5759c != null ? i2 | 64 : i2 & (-65);
                im8Var3.f14826F = objM5759c;
            }
            if ((iM5764h & 32) != 0) {
                Object objM5759c2 = m5759c(im8Var.f14825E, im8Var2.f14825E, ep3Var.m3112Z(55));
                int i3 = im8Var3.f14846b;
                im8Var3.f14846b = objM5759c2 != null ? i3 | 32 : i3 & (-33);
                im8Var3.f14825E = objM5759c2;
            }
            if ((iM5764h & 8) != 0) {
                float fM3112Z17 = ep3Var.m3112Z(53);
                k78 k78Var = im8Var.f14824D;
                k78 k78Var2 = im8Var2.f14824D;
                if (fM3112Z17 != 0.0f) {
                    if (fM3112Z17 == f2) {
                        k78Var = k78Var2;
                    } else {
                        if (!k78Var.equals(k78Var2)) {
                            objMo4656b = k78Var instanceof q14 ? ((q14) k78Var).mo4656b(fM3112Z17, k78Var2) : null;
                            if (objMo4656b == null && (k78Var2 instanceof q14)) {
                                objMo4656b = ((q14) k78Var2).mo4656b(f2 - fM3112Z17, k78Var);
                            }
                            if (objMo4656b == null) {
                                if (fM3112Z17 < f) {
                                    objMo4656b = k78Var;
                                } else {
                                    objMo4656b = k78Var2;
                                }
                            }
                        } else if (fM3112Z17 < f) {
                            objMo4656b = k78Var;
                        } else {
                            objMo4656b = k78Var2;
                        }
                        k78 k78Var3 = objMo4656b instanceof k78 ? (k78) objMo4656b : null;
                        if (k78Var3 != null) {
                            k78Var = k78Var3;
                        } else if (fM3112Z17 >= d) {
                            k78Var = k78Var2;
                        }
                    }
                }
                im8Var3.f14846b |= 8;
                im8Var3.f14824D = k78Var;
            }
        } else {
            f = 0.5f;
            d = 0.5d;
        }
        if ((j5 & f16447e) != j6) {
            if ((j5 & 2097152) != j6) {
                float fM4843m6 = i15.m4843m(im8Var.f14827G, im8Var2.f14827G, ep3Var.m3112Z(21));
                im8Var3.f14845a |= 2097152;
                im8Var3.f14827G = fM4843m6;
            }
            if ((j5 & 4194304) != j6) {
                float fM4843m7 = i15.m4843m(im8Var.f14828H, im8Var2.f14828H, ep3Var.m3112Z(22));
                im8Var3.f14845a |= 4194304;
                im8Var3.f14828H = fM4843m7;
            }
            if ((j5 & 8388608) != j6) {
                float fM4843m8 = i15.m4843m(im8Var.f14829I, im8Var2.f14829I, ep3Var.m3112Z(23));
                im8Var3.f14845a |= 8388608;
                im8Var3.f14829I = fM4843m8;
            }
            if ((j5 & 16777216) != j6) {
                float fM4843m9 = i15.m4843m(im8Var.f14830J, im8Var2.f14830J, ep3Var.m3112Z(24));
                im8Var3.f14845a |= 16777216;
                im8Var3.f14830J = fM4843m9;
            }
            if ((j5 & 33554432) != j6) {
                float fM4843m10 = i15.m4843m(im8Var.f14831K, im8Var2.f14831K, ep3Var.m3112Z(25));
                im8Var3.f14845a |= 33554432;
                im8Var3.f14831K = fM4843m10;
            }
            if ((j5 & 67108864) != j6) {
                float fM4843m11 = i15.m4843m(im8Var.f14832L, im8Var2.f14832L, ep3Var.m3112Z(26));
                im8Var3.f14845a |= 67108864;
                im8Var3.f14832L = fM4843m11;
            }
            if ((j5 & 134217728) != j6) {
                float fM4843m12 = i15.m4843m(im8Var.f14833M, im8Var2.f14833M, ep3Var.m3112Z(27));
                im8Var3.f14845a |= 134217728;
                im8Var3.f14833M = fM4843m12;
            }
            if ((j5 & 268435456) != j6) {
                float fM4843m13 = i15.m4843m(im8Var.f14834N, im8Var2.f14834N, ep3Var.m3112Z(28));
                im8Var3.f14845a |= 268435456;
                im8Var3.f14834N = fM4843m13;
            }
            if ((j5 & 536870912) != j6) {
                float fM4843m14 = i15.m4843m(im8Var.f14835O, im8Var2.f14835O, ep3Var.m3112Z(29));
                im8Var3.f14845a |= 16777216;
                im8Var3.f14830J = fM4843m14;
            }
            if ((j5 & 1073741824) != j6) {
                float fM4843m15 = i15.m4843m(im8Var.f14836P, im8Var2.f14836P, ep3Var.m3112Z(30));
                im8Var3.f14845a |= 33554432;
                im8Var3.f14831K = fM4843m15;
            }
            if ((j5 & 4294967296L) != j6) {
                float fM4843m16 = i15.m4843m(im8Var.f14837Q, im8Var2.f14837Q, ep3Var.m3112Z(32));
                im8Var3.f14845a |= 4294967296L;
                im8Var3.f14837Q = fM4843m16;
            }
            if ((j5 & 2147483648L) != j6) {
                ep3Var.m3112Z(31);
                im8Var3.f14845a |= 2147483648L;
            }
        }
        if ((f16453k & iM5764h) != 0 && (iM5764h & 16) != 0) {
            float fM3112Z18 = ep3Var.m3112Z(54);
            fc1 bo4Var = im8Var.f14838R;
            fc1 fc1Var = im8Var2.f14838R;
            if ((bo4Var instanceof yx0) && (fc1Var instanceof yx0)) {
                yx0 yx0Var = (yx0) bo4Var;
                yx0 yx0Var2 = (yx0) fc1Var;
                bo4Var = new yx0(jo7.m5779B(yx0Var.f42487b, yx0Var2.f42487b, fM3112Z18), (fM3112Z18 <= f ? yx0Var : yx0Var2).f42488c);
            } else if ((bo4Var instanceof bo4) && (fc1Var instanceof bo4)) {
                bo4 bo4Var2 = (bo4) bo4Var;
                bo4 bo4Var3 = (bo4) fc1Var;
                bo4Var = new bo4(jo7.m5779B(bo4Var2.f3024b, bo4Var3.f3024b, fM3112Z18), jo7.m5779B(bo4Var2.f3025c, bo4Var3.f3025c, fM3112Z18));
            } else if (fM3112Z18 > f) {
                bo4Var = fc1Var;
            }
            im8Var3.f14846b |= 16;
            im8Var3.f14838R = bo4Var;
        }
        if ((j5 & 137438953472L) != j6) {
            long jM5779B4 = jo7.m5779B(im8Var.f14839S, im8Var2.f14839S, ep3Var.m3112Z(57));
            im8Var3.f14845a |= 137438953472L;
            im8Var3.f14846b &= -129;
            im8Var3.f14839S = jM5779B4;
            im8Var3.f14840T = null;
        }
        if ((iM5764h & 128) != 0) {
            im8Var3.m5196c(m5758b(im8Var.f14840T, im8Var.f14839S, im8Var2.f14840T, im8Var2.f14839S, ep3Var.m3112Z(57)));
        }
        if ((j5 & f16449g) != j6) {
            if ((j5 & 274877906944L) != j6) {
                im8Var3.m5217x(((im8Var.f14845a & 274877906944L) == j6 || ((im8Var2.f14845a & 274877906944L) != j6 && ((double) ep3Var.m3112Z(38)) >= d)) ? im8Var2.m5211r() : im8Var.m5211r());
            }
            if ((j5 & 70368744177664L) != j6) {
                if ((im8Var.f14845a & 70368744177664L) == j6) {
                    j4 = im8Var2.f14841U;
                } else if ((im8Var2.f14845a & 70368744177664L) != j6) {
                    j4 = (((double) ep3Var.m3112Z(46)) < d ? im8Var : im8Var2).f14841U;
                } else {
                    j4 = im8Var.f14841U;
                }
                im8Var3.f14845a |= 70368744177664L;
                im8Var3.f14841U = j4;
            }
            if ((j5 & 140737488355328L) != j6) {
                if ((im8Var.f14845a & 140737488355328L) == j6) {
                    j3 = im8Var2.f14842V;
                } else if ((im8Var2.f14845a & 140737488355328L) != j6) {
                    j3 = (((double) ep3Var.m3112Z(47)) < d ? im8Var : im8Var2).f14842V;
                } else {
                    j3 = im8Var.f14842V;
                }
                im8Var3.f14845a |= 140737488355328L;
                im8Var3.f14842V = j3;
            }
            if ((j5 & 281474976710656L) != j6) {
                if ((im8Var.f14845a & 281474976710656L) == j6) {
                    j2 = im8Var2.f14843W;
                } else if ((im8Var2.f14845a & 281474976710656L) != j6) {
                    j2 = (((double) ep3Var.m3112Z(48)) < d ? im8Var : im8Var2).f14843W;
                } else {
                    j2 = im8Var.f14843W;
                }
                im8Var3.f14845a |= 281474976710656L;
                im8Var3.f14843W = j2;
            }
            if ((j5 & 8796093022208L) != j6) {
                if ((im8Var.f14845a & 8796093022208L) != j6 && (im8Var2.f14845a & 8796093022208L) != j6) {
                    ep3Var.m3112Z(43);
                }
                im8Var3.f14845a |= 8796093022208L;
            }
            if ((j5 & 562949953421312L) != j6) {
                if ((im8Var.f14845a & 562949953421312L) != j6 && (im8Var2.f14845a & 562949953421312L) != j6) {
                    ep3Var.m3112Z(49);
                }
                im8Var3.f14845a |= 562949953421312L;
            }
            if ((j5 & 2199023255552L) != j6) {
                im8Var3.m5216w(((im8Var.f14845a & 2199023255552L) == j6 || ((im8Var2.f14845a & 2199023255552L) != j6 && ((double) ep3Var.m3112Z(41)) >= d)) ? im8Var2.m5210q() : im8Var.m5210q());
            }
            if ((j5 & 4398046511104L) != j6) {
                im8Var3.m5218y(((im8Var.f14845a & 4398046511104L) == j6 || ((im8Var2.f14845a & 4398046511104L) != j6 && ((double) ep3Var.m3112Z(42)) >= d)) ? im8Var2.m5212s() : im8Var.m5212s());
            }
            if ((j5 & 17592186044416L) != j6) {
                im8Var3.m5215v(((im8Var.f14845a & 17592186044416L) == j6 || ((im8Var2.f14845a & 17592186044416L) != j6 && ((double) ep3Var.m3112Z(44)) >= d)) ? im8Var2.m5208o() : im8Var.m5208o());
            }
            if ((j5 & 35184372088832L) != j6) {
                im8Var3.m5202i(((im8Var.f14845a & 35184372088832L) == j6 || ((im8Var2.f14845a & 35184372088832L) != j6 && ((double) ep3Var.m3112Z(45)) >= d)) ? im8Var2.m5206m() : im8Var.m5206m());
            }
            if ((j5 & 549755813888L) != j6) {
                im8Var3.m5203j(((im8Var.f14845a & 549755813888L) == j6 || ((im8Var2.f14845a & 549755813888L) != j6 && ((double) ep3Var.m3112Z(39)) >= d)) ? im8Var2.m5207n() : im8Var.m5207n());
            }
            if ((j5 & 1099511627776L) != j6) {
                im8Var3.m5201h(((im8Var.f14845a & 1099511627776L) == j6 || ((im8Var2.f14845a & 1099511627776L) != j6 && ((double) ep3Var.m3112Z(40)) >= d)) ? im8Var2.m5205l() : im8Var.m5205l());
            }
        }
        if ((f16455m & iM5764h) != 0) {
            if ((iM5764h & 256) != 0) {
                if ((im8Var.f14846b & 256) != 0 && (im8Var2.f14846b & 256) != 0) {
                    ep3Var.m3112Z(58);
                }
                im8Var3.f14846b |= 256;
            }
            if ((iM5764h & 512) != 0) {
                if ((im8Var.f14846b & 512) != 0 && (im8Var2.f14846b & 512) != 0) {
                    ep3Var.m3112Z(59);
                }
                im8Var3.f14846b |= 512;
            }
            if ((iM5764h & 1024) != 0) {
                if ((im8Var.f14846b & 1024) == 0 || (im8Var2.f14846b & 1024) == 0) {
                    throw null;
                }
                int i4 = (ep3Var.m3112Z(60) > d ? 1 : (ep3Var.m3112Z(60) == d ? 0 : -1));
                throw null;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0043  */
    /* JADX WARN: Code duplicated, block: B:26:0x0045  */
    /* JADX INFO: renamed from: b */
    public static final o01 m5758b(o01 o01Var, long j, o01 o01Var2, long j2, float f) {
        Object objMo4656b;
        if (o01Var == null) {
            if (o01Var2 == null) {
                return null;
            }
            o01Var = new te8(j);
        } else if (o01Var2 == null) {
            o01Var2 = new te8(j2);
        }
        if (!o01Var.equals(o01Var2)) {
            objMo4656b = o01Var instanceof q14 ? ((q14) o01Var).mo4656b(f, o01Var2) : null;
            if (objMo4656b == null && (o01Var2 instanceof q14)) {
                objMo4656b = ((q14) o01Var2).mo4656b(1.0f - f, o01Var);
            }
            if (objMo4656b == null) {
                if (f < 0.5f) {
                    objMo4656b = o01Var;
                } else {
                    objMo4656b = o01Var2;
                }
            }
        } else if (f < 0.5f) {
            objMo4656b = o01Var;
        } else {
            objMo4656b = o01Var2;
        }
        o01 o01Var3 = objMo4656b instanceof o01 ? (o01) objMo4656b : null;
        if (o01Var3 == null) {
            return ((double) f) < 0.5d ? o01Var : o01Var2;
        }
        return o01Var3;
    }

    /* JADX INFO: renamed from: c */
    public static final Object m5759c(Object obj, Object obj2, float f) {
        Object[] objArr;
        Object[] objArr2;
        f78 f78VarM3354v = null;
        if (obj == null && obj2 == null) {
            return null;
        }
        boolean z = obj2 instanceof Object[];
        int i = 0;
        if (obj instanceof Object[]) {
            objArr = (f78[]) obj;
        } else {
            if (!z) {
                f78 f78Var = obj instanceof f78 ? (f78) obj : null;
                f78 f78Var2 = obj2 instanceof f78 ? (f78) obj2 : null;
                if (f78Var != null) {
                    return f78Var2 == null ? f95.m3354v(f78Var, new f78(f78Var.f8940a, bc1.f2454h, f78Var.f8941b, f78Var.f8942c, f78Var.f8946g, f78Var.f8943d), f) : f95.m3354v(f78Var, f78Var2, f);
                }
                if (f78Var2 == null) {
                    return null;
                }
                return f95.m3354v(new f78(f78Var2.f8940a, bc1.f2454h, f78Var2.f8941b, f78Var2.f8942c, f78Var2.f8946g, f78Var2.f8943d), f78Var2, f);
            }
            obj.getClass();
            objArr = new f78[]{obj};
        }
        if (z) {
            objArr2 = (f78[]) obj2;
        } else {
            obj2.getClass();
            objArr2 = new f78[]{obj2};
        }
        int iMax = Math.max(objArr.length, objArr2.length);
        f78[] f78VarArr = new f78[iMax];
        for (int i2 = 0; i2 < iMax; i2++) {
            f78VarArr[i2] = null;
        }
        while (i < iMax) {
            f78 f78Var3 = (f78) r00.m9065Q(i, objArr);
            f78 f78Var4 = (f78) r00.m9065Q(i, objArr2);
            if (f78Var3 != null) {
                if (f78Var4 == null) {
                    f78Var4 = new f78(f78Var3.f8940a, bc1.f2454h, f78Var3.f8941b, f78Var3.f8942c, f78Var3.f8946g, f78Var3.f8943d);
                }
                f78VarM3354v = f95.m3354v(f78Var3, f78Var4, f);
            } else if (f78Var4 != null) {
                f78VarM3354v = f95.m3354v(new f78(f78Var4.f8940a, bc1.f2454h, f78Var4.f8941b, f78Var4.f8942c, f78Var4.f8946g, f78Var4.f8943d), f78Var4, f);
            }
            f78VarArr[i] = f78VarM3354v;
            i++;
            f78VarM3354v = null;
        }
        return f78VarArr;
    }

    /* JADX INFO: renamed from: d */
    public static final int m5760d(int i) {
        int i2 = 0;
        for (int i3 = 50; i3 < 61; i3++) {
            if ((f16443a[i3] & i) != 0) {
                i2 |= 1 << (i3 - 50);
            }
        }
        return i2;
    }

    /* JADX INFO: renamed from: e */
    public static final int m5761e(int i) {
        return ((f16450h & i) != 0 ? 1 : 0) | ((f16451i & i) != 0 ? 8 : 0) | ((f16452j & i) != 0 ? 2 : 0) | ((f16453k & i) != 0 ? 4 : 0) | ((f16454l & i) != 0 ? 32 : 0) | ((i & f16455m) != 0 ? 16 : 0);
    }

    /* JADX INFO: renamed from: f */
    public static final long m5762f(int i) {
        long j = 0;
        for (int i2 = 0; i2 < 50; i2++) {
            if ((f16443a[i2] & i) != 0) {
                j |= 1 << ((byte) i2);
            }
        }
        return j;
    }

    /* JADX INFO: renamed from: g */
    public static final int m5763g(long j) {
        return ((f16444b & j) != 0 ? 1 : 0) | ((f16445c & j) != 0 ? 8 : 0) | ((f16446d & j) != 0 ? 2 : 0) | ((f16447e & j) != 0 ? 4 : 0) | ((f16448f & j) != 0 ? 32 : 0) | ((j & f16449g) != 0 ? 16 : 0);
    }

    /* JADX INFO: renamed from: h */
    public static final int m5764h(int i, long j) {
        if ((257698037760L & j) == 0) {
            return i;
        }
        if ((34359738368L & j) != 0) {
            i |= 1;
        }
        if ((137438953472L & j) != 0) {
            i |= 128;
        }
        if ((17179869184L & j) != 0) {
            i |= 2;
        }
        return (j & 68719476736L) != 0 ? i | 4 : i;
    }

    /* JADX INFO: renamed from: i */
    public static final long m5765i(int i, long j) {
        if ((i & 135) == 0) {
            return j;
        }
        if ((i & 1) != 0) {
            j |= 34359738368L;
        }
        if ((i & 128) != 0) {
            j |= 137438953472L;
        }
        if ((i & 2) != 0) {
            j |= 17179869184L;
        }
        return (i & 4) != 0 ? j | 68719476736L : j;
    }
}

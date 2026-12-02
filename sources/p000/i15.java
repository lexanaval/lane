package p000;

import android.graphics.Path;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.compose.p002ui.input.pointer.PointerInputEventHandler;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i15 {

    /* JADX INFO: renamed from: a */
    public static pr3 f13607a = null;

    /* JADX INFO: renamed from: b */
    public static final int f13608b = 15;

    /* JADX INFO: renamed from: A */
    public static final String m4823A(String str) {
        String string = nl8.m7639L0(str).toString();
        if (string.length() <= 0) {
            string = null;
        }
        if (string == null) {
            return null;
        }
        String lowerCase = string.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return lowerCase;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: B */
    public static final Object m4824B(y73 y73Var, pn1 pn1Var) throws IOException {
        ps7 ps7Var;
        if (pn1Var instanceof ps7) {
            ps7Var = (ps7) pn1Var;
            int i = ps7Var.f27789m;
            if ((i & Integer.MIN_VALUE) != 0) {
                ps7Var.f27789m = i - Integer.MIN_VALUE;
            } else {
                ps7Var = new ps7(pn1Var);
            }
        } else {
            ps7Var = new ps7(pn1Var);
        }
        Object obj = ps7Var.f27788l;
        int i2 = ps7Var.f27789m;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    yy4.m12769w(obj);
                    return obj;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
            ps7Var.f27789m = 1;
            Object objMo37c = y73Var.mo37c(ps7Var);
            Object obj2 = ap1.f1423i;
            return objMo37c == obj2 ? obj2 : objMo37c;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            throw new IOException("Personal wave storage unavailable", e2);
        }
    }

    /* JADX INFO: renamed from: C */
    public static int m4825C(int i) {
        int i2 = i - 1;
        int i3 = i2 | (i2 >>> 1);
        int i4 = i3 | (i3 >>> 2);
        int i5 = i4 | (i4 >>> 4);
        int i6 = i5 | (i5 >>> 8);
        int i7 = i6 | (i6 >>> 16);
        if (i7 < 4) {
            return 4;
        }
        return i7 + 1;
    }

    /* JADX INFO: renamed from: D */
    public static final C0951zm m4826D(List list, C0951zm c0951zm) {
        Path path;
        c06 c06Var;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        List list2 = list;
        C0951zm c0951zm2 = c0951zm;
        Path path2 = c0951zm2.f43576a;
        Path path3 = c0951zm2.f43576a;
        int i = path2.getFillType() == Path.FillType.EVEN_ODD ? 1 : 0;
        c0951zm2.m13059k();
        c0951zm2.m13060l(i);
        c06 c06Var2 = list2.isEmpty() ? kz5.f18863c : (c06) list2.get(0);
        int size = list2.size();
        float f10 = 0.0f;
        int i2 = 0;
        float f11 = 0.0f;
        float f12 = 0.0f;
        float f13 = 0.0f;
        float f14 = 0.0f;
        float f15 = 0.0f;
        float f16 = 0.0f;
        while (i2 < size) {
            c06 c06Var3 = (c06) list2.get(i2);
            if (c06Var3 instanceof kz5) {
                c0951zm2.m13052d();
                path = path3;
                size = size;
                f10 = f10;
                i2 = i2;
                c06Var = c06Var3;
                f11 = f15;
                f13 = f11;
                f12 = f16;
                f14 = f12;
            } else {
                if (c06Var3 instanceof wz5) {
                    wz5 wz5Var = (wz5) c06Var3;
                    float f17 = wz5Var.f39476c;
                    f13 += f17;
                    float f18 = wz5Var.f39477d;
                    f14 += f18;
                    path3.rMoveTo(f17, f18);
                    path = path3;
                    f15 = f13;
                    f16 = f14;
                } else if (c06Var3 instanceof oz5) {
                    oz5 oz5Var = (oz5) c06Var3;
                    float f19 = oz5Var.f26528c;
                    float f20 = oz5Var.f26529d;
                    c0951zm2.m13056h(f19, f20);
                    f14 = f20;
                    f16 = f14;
                    path = path3;
                    f13 = f19;
                    f15 = f13;
                } else {
                    if (c06Var3 instanceof vz5) {
                        vz5 vz5Var = (vz5) c06Var3;
                        float f21 = vz5Var.f37849d;
                        float f22 = vz5Var.f37848c;
                        path3.rLineTo(f22, f21);
                        f13 += f22;
                        f14 += f21;
                    } else if (c06Var3 instanceof nz5) {
                        nz5 nz5Var = (nz5) c06Var3;
                        float f23 = nz5Var.f24605d;
                        float f24 = nz5Var.f24604c;
                        c0951zm2.m13055g(f24, f23);
                        f13 = f24;
                        path = path3;
                        f14 = f23;
                    } else if (c06Var3 instanceof uz5) {
                        float f25 = ((uz5) c06Var3).f36324c;
                        path3.rLineTo(f25, f10);
                        f13 += f25;
                    } else if (c06Var3 instanceof mz5) {
                        float f26 = ((mz5) c06Var3).f23038c;
                        c0951zm2.m13055g(f26, f14);
                        f13 = f26;
                    } else if (c06Var3 instanceof a06) {
                        float f27 = ((a06) c06Var3).f16c;
                        path3.rLineTo(f10, f27);
                        f14 += f27;
                    } else if (c06Var3 instanceof b06) {
                        float f28 = ((b06) c06Var3).f1933c;
                        c0951zm2.m13055g(f13, f28);
                        f14 = f28;
                    } else if (c06Var3 instanceof tz5) {
                        tz5 tz5Var = (tz5) c06Var3;
                        path3.rCubicTo(tz5Var.f34900c, tz5Var.f34901d, tz5Var.f34902e, tz5Var.f34903f, tz5Var.f34904g, tz5Var.f34905h);
                        Path path4 = path3;
                        float f29 = tz5Var.f34902e + f13;
                        float f30 = tz5Var.f34903f + f14;
                        f13 += tz5Var.f34904g;
                        f14 += tz5Var.f34905h;
                        f12 = f30;
                        path = path4;
                        size = size;
                        f10 = f10;
                        i2 = i2;
                        c06Var = c06Var3;
                        f11 = f29;
                    } else {
                        Path path5 = path3;
                        if (c06Var3 instanceof lz5) {
                            lz5 lz5Var = (lz5) c06Var3;
                            c0951zm2.m13053e(lz5Var.f20597c, lz5Var.f20598d, lz5Var.f20599e, lz5Var.f20600f, lz5Var.f20601g, lz5Var.f20602h);
                            f4 = lz5Var.f20599e;
                            f5 = lz5Var.f20600f;
                            f6 = lz5Var.f20601g;
                            f7 = lz5Var.f20602h;
                        } else {
                            if (c06Var3 instanceof yz5) {
                                if (c06Var2.f3514a) {
                                    f8 = f13 - f11;
                                    f9 = f14 - f12;
                                } else {
                                    f8 = f10;
                                    f9 = f8;
                                }
                                yz5 yz5Var = (yz5) c06Var3;
                                path5.rCubicTo(f8, f9, yz5Var.f42542c, yz5Var.f42543d, yz5Var.f42544e, yz5Var.f42545f);
                                path5 = path5;
                                float f31 = yz5Var.f42542c + f13;
                                float f32 = yz5Var.f42543d + f14;
                                f13 += yz5Var.f42544e;
                                f14 += yz5Var.f42545f;
                                f11 = f31;
                                f12 = f32;
                            } else if (c06Var3 instanceof qz5) {
                                if (c06Var2.f3514a) {
                                    f13 = (f13 * 2.0f) - f11;
                                    f14 = (2.0f * f14) - f12;
                                }
                                qz5 qz5Var = (qz5) c06Var3;
                                c0951zm.m13053e(f13, f14, qz5Var.f29603c, qz5Var.f29604d, qz5Var.f29605e, qz5Var.f29606f);
                                f4 = qz5Var.f29603c;
                                f5 = qz5Var.f29604d;
                                f6 = qz5Var.f29605e;
                                f7 = qz5Var.f29606f;
                            } else {
                                if (c06Var3 instanceof xz5) {
                                    xz5 xz5Var = (xz5) c06Var3;
                                    float f33 = xz5Var.f41085f;
                                    float f34 = xz5Var.f41084e;
                                    float f35 = xz5Var.f41083d;
                                    float f36 = xz5Var.f41082c;
                                    path5.rQuadTo(f36, f35, f34, f33);
                                    f4 = f36 + f13;
                                    f3 = f35 + f14;
                                    f13 += f34;
                                    f14 += f33;
                                } else if (c06Var3 instanceof pz5) {
                                    pz5 pz5Var = (pz5) c06Var3;
                                    float f37 = pz5Var.f28156f;
                                    float f38 = pz5Var.f28155e;
                                    f3 = pz5Var.f28154d;
                                    f4 = pz5Var.f28153c;
                                    path5.quadTo(f4, f3, f38, f37);
                                    f14 = f37;
                                    f13 = f38;
                                } else if (c06Var3 instanceof zz5) {
                                    if (c06Var2.f3515b) {
                                        f = f13 - f11;
                                        f2 = f14 - f12;
                                    } else {
                                        f = f10;
                                        f2 = f;
                                    }
                                    zz5 zz5Var = (zz5) c06Var3;
                                    float f39 = zz5Var.f44138d;
                                    float f40 = zz5Var.f44137c;
                                    path5.rQuadTo(f, f2, f40, f39);
                                    float f41 = f + f13;
                                    float f42 = f2 + f14;
                                    f13 += f40;
                                    f14 += f39;
                                    f11 = f41;
                                    f12 = f42;
                                } else if (c06Var3 instanceof rz5) {
                                    if (c06Var2.f3515b) {
                                        f13 = (f13 * 2.0f) - f11;
                                        f14 = (2.0f * f14) - f12;
                                    }
                                    rz5 rz5Var = (rz5) c06Var3;
                                    float f43 = rz5Var.f31351d;
                                    float f44 = rz5Var.f31350c;
                                    path5.quadTo(f13, f14, f44, f43);
                                    path = path5;
                                    size = size;
                                    f10 = f10;
                                    i2 = i2;
                                    f11 = f13;
                                    f12 = f14;
                                    c06Var = c06Var3;
                                    f13 = f44;
                                    f14 = f43;
                                } else if (c06Var3 instanceof sz5) {
                                    sz5 sz5Var = (sz5) c06Var3;
                                    float f45 = sz5Var.f33123h + f13;
                                    float f46 = sz5Var.f33124i + f14;
                                    size = size;
                                    i2 = i2;
                                    path = path5;
                                    f10 = 0.0f;
                                    m4840j(c0951zm, f13, f14, f45, f46, sz5Var.f33118c, sz5Var.f33119d, sz5Var.f33120e, sz5Var.f33121f, sz5Var.f33122g);
                                    f11 = f45;
                                    f13 = f11;
                                    f12 = f46;
                                    f14 = f12;
                                    c06Var = c06Var3;
                                } else {
                                    path = path5;
                                    size = size;
                                    f10 = f10;
                                    i2 = i2;
                                    if (!(c06Var3 instanceof jz5)) {
                                        fr2.m3615n();
                                        return null;
                                    }
                                    jz5 jz5Var = (jz5) c06Var3;
                                    float f47 = jz5Var.f17052i;
                                    float f48 = jz5Var.f17051h;
                                    c06Var = c06Var3;
                                    m4840j(c0951zm, f13, f14, f48, f47, jz5Var.f17046c, jz5Var.f17047d, jz5Var.f17048e, jz5Var.f17049f, jz5Var.f17050g);
                                    f12 = f47;
                                    f14 = f12;
                                    f11 = f48;
                                    f13 = f11;
                                }
                                f12 = f3;
                                path = path5;
                                size = size;
                                f10 = f10;
                                i2 = i2;
                                c06Var = c06Var3;
                                f11 = f4;
                            }
                            path = path5;
                        }
                        f12 = f5;
                        f13 = f6;
                        f14 = f7;
                        path = path5;
                        size = size;
                        f10 = f10;
                        i2 = i2;
                        c06Var = c06Var3;
                        f11 = f4;
                    }
                    path = path3;
                }
                c06Var = c06Var3;
            }
            i2++;
            list2 = list;
            c0951zm2 = c0951zm;
            path3 = path;
            size = size;
            c06Var2 = c06Var;
            f10 = f10;
        }
        return c0951zm;
    }

    /* JADX INFO: renamed from: E */
    public static final Object m4827E(bi5 bi5Var, p91 p91Var) {
        bi5Var.getClass();
        Bundle bundleM2931a = bi5Var.f2697p.m2931a();
        if (bundleM2931a == null) {
            bundleM2931a = ds7.m2493l((ox5[]) Arrays.copyOf(new ox5[0], 0));
        }
        Map mapM8724c = bi5Var.f2691j.m8724c();
        LinkedHashMap linkedHashMap = new LinkedHashMap(s05.m9521t(mapM8724c.size()));
        for (Map.Entry entry : mapM8724c.entrySet()) {
            linkedHashMap.put(entry.getKey(), ((ai5) entry.getValue()).f856a);
        }
        return vz4.m11164A(p91Var).mo22c(new tt7(bundleM2931a, linkedHashMap));
    }

    /* JADX INFO: renamed from: F */
    public static final int m4828F(int i) {
        int i2 = 306783378 & i;
        int i3 = 613566756 & i;
        return (i & (-920350135)) | (i3 >> 1) | i2 | ((i2 << 1) & i3);
    }

    /* JADX INFO: renamed from: G */
    public static final void m4829G(StringBuilder sb, String str) {
        if (sb.length() > 0) {
            sb.append('+');
        }
        sb.append(str);
    }

    /* JADX INFO: renamed from: H */
    public static final b54 m4830H(e44 e44Var, Object obj, a74 a74Var) {
        e44Var.getClass();
        a74Var.getClass();
        ck7 ck7Var = new ck7();
        new a64(e44Var, (y73) new C0020aj(ck7Var, (byte) 7), (byte) 1).mo152g(a74Var, obj);
        Object obj2 = ck7Var.f4584i;
        if (obj2 != null) {
            return (b54) obj2;
        }
        z14.m12800N("result");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:366:0x0687  */
    /* JADX WARN: Code duplicated, block: B:368:0x068d  */
    /* JADX WARN: Code duplicated, block: B:371:0x0696  */
    /* JADX WARN: Code duplicated, block: B:373:0x069b  */
    /* JADX WARN: Code duplicated, block: B:377:0x06a7  */
    /* JADX WARN: Code duplicated, block: B:378:0x06aa  */
    /* JADX WARN: Code duplicated, block: B:381:0x06b3  */
    /* JADX WARN: Code duplicated, block: B:382:0x06b6  */
    /* JADX WARN: Code duplicated, block: B:385:0x06be  */
    /* JADX WARN: Code duplicated, block: B:389:0x06c8  */
    /* JADX WARN: Code duplicated, block: B:392:0x06d2  */
    /* JADX WARN: Code duplicated, block: B:394:0x06d6  */
    /* JADX INFO: renamed from: a */
    public static final void m4831a(pe6 pe6Var, String str, String str2, se7 se7Var, ef5 ef5Var, y73 y73Var, final w73 w73Var, final String str3, ob5 ob5Var, k93 k93Var, int i) {
        int i2;
        qe6 qe6Var;
        Long lValueOf;
        int i3;
        int i4;
        boolean z;
        ef5 ef5Var2;
        ef5 ef5Var3;
        yi4 yi4Var;
        C0769up c0769up;
        k93 k93Var2;
        jg8 jg8Var;
        C0769up c0769up2;
        int i5;
        boolean z2;
        boolean z3;
        int i6;
        yi4 yi4Var2;
        ef5 ef5Var4;
        ef5 ef5Var5;
        ef5 ef5Var6;
        final pe6 pe6Var2;
        ef5 ef5VarM4851u;
        se7 se7Var2;
        int i7;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        Object objM6051Q;
        k93Var.m6067d0(-444878675);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var.m6070f(pe6Var) : k93Var.m6074h(pe6Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6070f(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6070f(str2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= (i & 4096) == 0 ? k93Var.m6070f(se7Var) : k93Var.m6074h(se7Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= k93Var.m6070f(ef5Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= k93Var.m6074h(y73Var) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= k93Var.m6074h(w73Var) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i2 |= k93Var.m6070f(str3) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i2 |= k93Var.m6070f(ob5Var) ? 67108864 : 33554432;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 38347923) != 38347922)) {
            int i8 = i2 & 14;
            boolean z8 = i8 == 4 || ((i2 & 8) != 0 && k93Var.m6070f(pe6Var));
            Object objM6051Q2 = k93Var.m6051Q();
            C0769up c0769up3 = ti1.f33974a;
            if (z8 || objM6051Q2 == c0769up3) {
                ot1 ot1Var = te6.f33860a;
                pe6Var.getClass();
                if (pe6Var.f27197b) {
                    bp4 bp4VarM13037p = zl5.m13037p();
                    ArrayList arrayList = pe6Var.f27196a;
                    qe6Var = null;
                    int size = arrayList.size();
                    long j = 0;
                    int i9 = 0;
                    boolean z9 = true;
                    int i10 = 0;
                    while (i9 < size) {
                        Object obj = arrayList.get(i9);
                        int i11 = i9 + 1;
                        int i12 = i10 + 1;
                        if (i10 < 0) {
                            zl5.m13018R();
                            throw null;
                        }
                        ue6 ue6Var = (ue6) obj;
                        Long l = ue6Var.f35563b;
                        Long l2 = ue6Var.f35564c;
                        List list = ue6Var.f35565d;
                        if (l == null) {
                            fr2.m3618q("Required value was null.");
                            return;
                        }
                        long jLongValue = l.longValue();
                        if (z9 && jLongValue - j >= 7000) {
                            bp4VarM13037p.add(new qe6(j, i10, jLongValue));
                        }
                        Iterator it = list.iterator();
                        if (it.hasNext()) {
                            yf6 yf6Var = (yf6) it.next();
                            Long l3 = yf6Var.f41817c;
                            lValueOf = Long.valueOf(l3 != null ? l3.longValue() : yf6Var.f41816b);
                            while (it.hasNext()) {
                                yf6 yf6Var2 = (yf6) it.next();
                                Long l4 = yf6Var2.f41817c;
                                Long lValueOf2 = Long.valueOf(l4 != null ? l4.longValue() : yf6Var2.f41816b);
                                if (lValueOf.compareTo(lValueOf2) < 0) {
                                    lValueOf = lValueOf2;
                                }
                            }
                        } else {
                            lValueOf = null;
                        }
                        long jLongValue2 = l2 != 0 ? l2.longValue() : jLongValue;
                        if (lValueOf != null) {
                            jLongValue = lValueOf.longValue();
                        }
                        long jMax = Math.max(j, Math.max(jLongValue2, jLongValue));
                        if (l2 != 0) {
                            z9 = true;
                        } else {
                            if (!list.isEmpty()) {
                                if (!list.isEmpty()) {
                                    Iterator it2 = list.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            if (((yf6) it2.next()).f41817c == null) {
                                            }
                                        }
                                    }
                                }
                                z9 = true;
                            }
                            z9 = false;
                        }
                        bp4VarM13037p = bp4VarM13037p;
                        i10 = i12;
                        j = jMax;
                        i9 = i11;
                    }
                    objM6051Q2 = zl5.m13034m(bp4VarM13037p);
                } else {
                    objM6051Q2 = wn2.f38991i;
                    qe6Var = null;
                }
                k93Var.m6083l0(objM6051Q2);
            } else {
                qe6Var = null;
            }
            List list2 = (List) objM6051Q2;
            int i13 = i2 & 57344;
            boolean zM6070f = k93Var.m6070f(list2) | (i13 == 16384);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6070f || objM6051Q3 == c0769up3) {
                objM6051Q3 = ae8.m271b(new qh5(ef5Var, list2, (byte) 16));
                k93Var.m6083l0(objM6051Q3);
            }
            final jg8 jg8Var2 = (jg8) objM6051Q3;
            boolean z10 = (i8 == 4 || ((i2 & 8) != 0 && k93Var.m6070f(pe6Var))) | (i13 == 16384);
            Object objM6051Q4 = k93Var.m6051Q();
            if (z10 || objM6051Q4 == c0769up3) {
                objM6051Q4 = ae8.m271b(new qw4((byte) 10, ef5Var, pe6Var, jg8Var2));
                k93Var.m6083l0(objM6051Q4);
            }
            jg8 jg8Var3 = (jg8) objM6051Q4;
            boolean zM6070f2 = (i8 == 4 || ((i2 & 8) != 0 && k93Var.m6070f(pe6Var))) | k93Var.m6070f((qe6) jg8Var2.getValue());
            Object objM6051Q5 = k93Var.m6051Q();
            if (zM6070f2 || objM6051Q5 == c0769up3) {
                bp4 bp4VarM13037p2 = zl5.m13037p();
                Iterator it3 = zl5.m13045x(pe6Var.f27196a).iterator();
                while (((r04) it3).f29677k) {
                    int iNextInt = ((l04) it3).nextInt();
                    qe6 qe6Var2 = (qe6) jg8Var2.getValue();
                    if (qe6Var2 != null) {
                        if (qe6Var2.f28692a != iNextInt) {
                            qe6Var2 = qe6Var;
                        }
                        if (qe6Var2 != null) {
                            bp4VarM13037p2.add(new qf6(iNextInt, qe6Var2));
                        }
                    }
                    bp4VarM13037p2.add(new qf6(iNextInt, qe6Var));
                    qe6Var = null;
                }
                objM6051Q5 = zl5.m13034m(bp4VarM13037p2);
                k93Var.m6083l0(objM6051Q5);
            }
            final List list3 = (List) objM6051Q5;
            boolean zM6070f3 = k93Var.m6070f(list3) | k93Var.m6066d(((Number) jg8Var3.getValue()).intValue()) | k93Var.m6070f((qe6) jg8Var2.getValue());
            Object objM6051Q6 = k93Var.m6051Q();
            if (zM6070f3 || objM6051Q6 == c0769up3) {
                if (((qe6) jg8Var2.getValue()) == null) {
                    i3 = -1;
                    if (((Number) jg8Var3.getValue()).intValue() < 0) {
                        i4 = i3;
                        break;
                    }
                    Iterator it4 = list3.iterator();
                    i4 = 0;
                    while (true) {
                        if (!it4.hasNext()) {
                            i4 = i3;
                            break;
                        }
                        qf6 qf6Var = (qf6) it4.next();
                        if (qf6Var.f28711b == null && qf6Var.f28710a == ((Number) jg8Var3.getValue()).intValue()) {
                            break;
                        } else {
                            i4++;
                        }
                    }
                } else {
                    Iterator it5 = list3.iterator();
                    i4 = 0;
                    while (true) {
                        if (!it5.hasNext()) {
                            i3 = -1;
                            i4 = i3;
                            break;
                        } else {
                            i3 = -1;
                            if (z14.m12812k(((qf6) it5.next()).f28711b, (qe6) jg8Var2.getValue())) {
                                break;
                            } else {
                                i4++;
                            }
                        }
                    }
                }
                objM6051Q6 = Integer.valueOf(i4);
                k93Var.m6083l0(objM6051Q6);
            } else {
                i3 = -1;
            }
            int iIntValue = ((Number) objM6051Q6).intValue();
            boolean z11 = (i8 == 4 || ((i2 & 8) != 0 && k93Var.m6070f(pe6Var))) | (i13 == 16384);
            Object objM6051Q7 = k93Var.m6051Q();
            if (z11 || objM6051Q7 == c0769up3) {
                objM6051Q7 = ae8.m271b(new qh5(pe6Var, ef5Var, (byte) 17));
                k93Var.m6083l0(objM6051Q7);
            }
            final jg8 jg8Var4 = (jg8) objM6051Q7;
            boolean z12 = i13 == 16384;
            Object objM6051Q8 = k93Var.m6051Q();
            if (z12 || objM6051Q8 == c0769up3) {
                objM6051Q8 = new lx4(ef5Var, (byte) 15);
                k93Var.m6083l0(objM6051Q8);
            }
            final w73 w73Var2 = (w73) objM6051Q8;
            int i14 = i2 & 7168;
            boolean z13 = i14 == 2048 || ((i2 & 4096) != 0 && k93Var.m6070f(se7Var));
            Object objM6051Q9 = k93Var.m6051Q();
            if (z13 || objM6051Q9 == c0769up3) {
                objM6051Q9 = iz1.m5373w(new z90(se7Var, (byte) 14));
                k93Var.m6083l0(objM6051Q9);
            }
            ef5 ef5VarM3830s = fy5.m3830s((ex2) objM6051Q9, Boolean.valueOf(((sa6) se7Var.f32186i.getValue()).f32010d), k93Var, 0);
            int i15 = i2;
            yi4 yi4VarM322a = aj4.m322a(iIntValue < 0 ? 0 : iIntValue, 0, 2, k93Var);
            ee5 ee5Var = yi4VarM322a.f41918g;
            Object objM6051Q10 = k93Var.m6051Q();
            if (objM6051Q10 == c0769up3) {
                objM6051Q10 = m4847q(Boolean.FALSE);
                k93Var.m6083l0(objM6051Q10);
            }
            ef5 ef5Var7 = (ef5) objM6051Q10;
            boolean zM6070f4 = k93Var.m6070f(ee5Var);
            Object objM6051Q11 = k93Var.m6051Q();
            if (zM6070f4 || objM6051Q11 == c0769up3) {
                z = true;
                objM6051Q11 = new pb2(ee5Var, ef5Var7, null, (byte) 1);
                k93Var.m6083l0(objM6051Q11);
            } else {
                z = true;
            }
            ni0.m7556k((m83) objM6051Q11, k93Var, ee5Var);
            boolean z14 = (i8 == 4 || ((i15 & 8) != 0 && k93Var.m6070f(pe6Var))) ? z : false;
            Object objM6051Q12 = k93Var.m6051Q();
            if (z14 || objM6051Q12 == c0769up3) {
                objM6051Q12 = m4847q(Boolean.TRUE);
                k93Var.m6083l0(objM6051Q12);
            }
            ef5 ef5Var8 = (ef5) objM6051Q12;
            boolean z15 = (i8 == 4 || ((i15 & 8) != 0 && k93Var.m6070f(pe6Var))) ? z : false;
            Object objM6051Q13 = k93Var.m6051Q();
            if (z15 || objM6051Q13 == c0769up3) {
                objM6051Q13 = m4847q(Boolean.FALSE);
                k93Var.m6083l0(objM6051Q13);
            }
            ef5 ef5Var9 = (ef5) objM6051Q13;
            boolean z16 = (i8 == 4 || ((i15 & 8) != 0 && k93Var.m6070f(pe6Var))) ? z : false;
            Object objM6051Q14 = k93Var.m6051Q();
            if (z16 || objM6051Q14 == c0769up3) {
                objM6051Q14 = m4847q(Boolean.FALSE);
                k93Var.m6083l0(objM6051Q14);
            }
            ef5 ef5Var10 = (ef5) objM6051Q14;
            boolean z17 = i8 == 4 || ((i15 & 8) != 0 && k93Var.m6070f(pe6Var));
            Object objM6051Q15 = k93Var.m6051Q();
            if (z17 || objM6051Q15 == c0769up3) {
                objM6051Q15 = m4847q(Integer.valueOf(i3));
                k93Var.m6083l0(objM6051Q15);
            }
            ef5 ef5Var11 = (ef5) objM6051Q15;
            boolean z18 = i8 == 4 || ((i15 & 8) != 0 && k93Var.m6070f(pe6Var));
            Object objM6051Q16 = k93Var.m6051Q();
            if (z18 || objM6051Q16 == c0769up3) {
                objM6051Q16 = m4847q(Boolean.FALSE);
                k93Var.m6083l0(objM6051Q16);
            }
            ef5 ef5Var12 = (ef5) objM6051Q16;
            boolean z19 = i8 == 4 || ((i15 & 8) != 0 && k93Var.m6070f(pe6Var));
            Object objM6051Q17 = k93Var.m6051Q();
            if (z19 || objM6051Q17 == c0769up3) {
                objM6051Q17 = m4847q(null);
                k93Var.m6083l0(objM6051Q17);
            }
            ef5 ef5Var13 = (ef5) objM6051Q17;
            Boolean bool = (Boolean) ef5Var7.getValue();
            bool.getClass();
            boolean zM6070f5 = k93Var.m6070f(ef5Var7) | k93Var.m6070f(ef5Var8) | k93Var.m6070f(ef5Var9) | k93Var.m6070f(yi4VarM322a);
            Object objM6051Q18 = k93Var.m6051Q();
            if (zM6070f5 || objM6051Q18 == c0769up3) {
                ef5Var2 = ef5Var9;
                ef5Var3 = ef5Var7;
                objM6051Q18 = new zs0(ef5Var3, ef5Var8, ef5Var2, yi4VarM322a, (nn1) null, (byte) 12);
                yi4Var = yi4VarM322a;
                k93Var.m6083l0(objM6051Q18);
            } else {
                ef5Var2 = ef5Var9;
                ef5Var3 = ef5Var7;
                yi4Var = yi4VarM322a;
            }
            ni0.m7558l(bool, pe6Var, (m83) objM6051Q18, k93Var);
            Integer numValueOf = Integer.valueOf(((Number) jg8Var3.getValue()).intValue());
            qe6 qe6Var3 = (qe6) jg8Var2.getValue();
            Integer numValueOf2 = Integer.valueOf(iIntValue);
            Boolean bool2 = (Boolean) ef5Var3.getValue();
            bool2.getClass();
            Boolean bool3 = (Boolean) ef5Var8.getValue();
            bool3.getClass();
            ef5 ef5Var14 = ef5Var3;
            ef5 ef5Var15 = ef5VarM3830s;
            ef5 ef5Var16 = ef5Var2;
            Object[] objArr = {pe6Var, numValueOf, qe6Var3, numValueOf2, bool2, bool3};
            ef5 ef5Var17 = ef5Var12;
            boolean zM6070f6 = k93Var.m6070f(ef5Var14) | (i8 == 4 || ((i15 & 8) != 0 && k93Var.m6074h(pe6Var))) | k93Var.m6066d(iIntValue) | k93Var.m6070f(ef5Var8) | k93Var.m6070f(yi4Var) | k93Var.m6070f(ef5Var16) | k93Var.m6070f(jg8Var3) | (i13 == 16384) | k93Var.m6070f(ef5Var15) | k93Var.m6070f(ef5Var17) | k93Var.m6070f(ef5Var11) | k93Var.m6070f(ef5Var10) | k93Var.m6070f(ef5Var13);
            Object objM6051Q19 = k93Var.m6051Q();
            if (zM6070f6) {
                c0769up = c0769up3;
            } else {
                c0769up = c0769up3;
                if (objM6051Q19 != c0769up) {
                    c0769up2 = c0769up;
                    ef5Var4 = ef5Var13;
                    yi4Var2 = yi4Var;
                    i6 = iIntValue;
                    ef5Var6 = ef5Var8;
                    i5 = i8;
                    ef5Var5 = ef5Var14;
                    z2 = false;
                    z3 = true;
                    pe6Var2 = pe6Var;
                    k93Var2 = k93Var;
                    jg8Var = jg8Var3;
                }
                ni0.m7562n(objArr, (m83) objM6051Q19, k93Var2);
                ef5VarM4851u = m4851u(y73Var, k93Var2);
                if (i14 != 2048) {
                    i7 = i15;
                    if ((i7 & 4096) != 0) {
                        se7Var2 = se7Var;
                        if (k93Var2.m6070f(se7Var2)) {
                        }
                        if ((i7 & 112) == 32) {
                            z5 = z3;
                        } else {
                            z5 = z2;
                        }
                        boolean z20 = z4 | z5;
                        if ((i7 & 896) == 256) {
                            z6 = z3;
                        } else {
                            z6 = z2;
                        }
                        boolean z21 = z20 | z6;
                        if (i5 != 4 || ((i7 & 8) != 0 && k93Var2.m6070f(pe6Var2))) {
                            z2 = z3;
                        }
                        z7 = z21 | z2;
                        objM6051Q = k93Var2.m6051Q();
                        if (z7 || objM6051Q == c0769up2) {
                            objM6051Q = new sr0(se7Var2, str, str2, ef5VarM4851u, ef5Var17, ef5Var6, (byte) 10);
                            k93Var2.m6083l0(objM6051Q);
                        }
                        final y73 y73Var2 = (y73) objM6051Q;
                        final ef5 ef5Var18 = ef5Var15;
                        final jg8 jg8Var5 = jg8Var;
                        final ef5 ef5Var19 = ef5Var5;
                        final ef5 ef5Var20 = ef5Var6;
                        final yi4 yi4Var3 = yi4Var2;
                        final int i16 = i6;
                        final ef5 ef5Var21 = ef5Var4;
                        C0863x8.m11953b(ld0.m6765r(z14.m12788B(ob5Var, new ec6((byte) 16)), new ec6((byte) 17)), null, e72.m2831y(1929939843, new n83() { // from class: hf6
                            @Override // p000.n83
                            /* JADX INFO: renamed from: g */
                            public final Object mo25g(Object obj2, Object obj3, Object obj4) {
                                final yi4 yi4Var4;
                                wz0 wz0Var = (wz0) obj2;
                                k93 k93Var3 = (k93) obj3;
                                int iIntValue2 = ((Integer) obj4).intValue();
                                wz0Var.getClass();
                                if ((iIntValue2 & 6) == 0) {
                                    iIntValue2 |= k93Var3.m6070f(wz0Var) ? 4 : 2;
                                }
                                if (k93Var3.m6053T(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                    final pe6 pe6Var3 = pe6Var2;
                                    float fM11728c = pe6Var3.f27197b ? wz0Var.m11728c() * 0.35f : 24.0f;
                                    float fM11728c2 = pe6Var3.f27197b ? wz0Var.m11728c() - fM11728c : 24.0f;
                                    e42 e42Var = (e42) k93Var3.m6078j(oj1.f25525h);
                                    ot1 ot1Var2 = af6.f704c;
                                    e42Var.getClass();
                                    gb2 gb2Var = new gb2(16.0f - ((e42Var.mo848G(af6.f702a) * 0.2f) * 2.0f));
                                    gb2 gb2Var2 = new gb2(0.0f);
                                    if (gb2Var.compareTo(gb2Var2) < 0) {
                                        gb2Var = gb2Var2;
                                    }
                                    ob5 ob5VarM2477S = ds7.m2477S(ob8.m7960d(lb5.f19503i, 1.0f), "player_lyrics_lines");
                                    iw5 iw5Var = new iw5(12.0f, fM11728c, 12.0f, fM11728c2);
                                    C0964zz c0964zz = new C0964zz(gb2Var.f10801i, true, new fr2((byte) 3));
                                    final List list4 = list3;
                                    boolean zM6074h = k93Var3.m6074h(list4);
                                    final jg8 jg8Var6 = jg8Var2;
                                    boolean zM6070f7 = zM6074h | k93Var3.m6070f(jg8Var6);
                                    final w73 w73Var3 = w73Var2;
                                    boolean zM6070f8 = zM6070f7 | k93Var3.m6070f(w73Var3);
                                    final ef5 ef5Var22 = ef5Var21;
                                    boolean zM6070f9 = zM6070f8 | k93Var3.m6070f(ef5Var22) | k93Var3.m6074h(pe6Var3);
                                    final jg8 jg8Var7 = jg8Var5;
                                    boolean zM6070f10 = zM6070f9 | k93Var3.m6070f(jg8Var7);
                                    final jg8 jg8Var8 = jg8Var4;
                                    boolean zM6070f11 = zM6070f10 | k93Var3.m6070f(jg8Var8);
                                    final y73 y73Var3 = y73Var2;
                                    boolean zM6070f12 = zM6070f11 | k93Var3.m6070f(y73Var3);
                                    final w73 w73Var4 = w73Var;
                                    boolean zM6070f13 = zM6070f12 | k93Var3.m6070f(w73Var4);
                                    final String str4 = str3;
                                    boolean zM6070f14 = zM6070f13 | k93Var3.m6070f(str4);
                                    final int i17 = i16;
                                    boolean zM6066d = zM6070f14 | k93Var3.m6066d(i17);
                                    final ef5 ef5Var23 = ef5Var19;
                                    boolean zM6070f15 = zM6066d | k93Var3.m6070f(ef5Var23);
                                    final ef5 ef5Var24 = ef5Var20;
                                    boolean zM6070f16 = zM6070f15 | k93Var3.m6070f(ef5Var24);
                                    yi4 yi4Var5 = yi4Var3;
                                    boolean zM6070f17 = zM6070f16 | k93Var3.m6070f(yi4Var5);
                                    final ef5 ef5Var25 = ef5Var18;
                                    boolean zM6070f18 = zM6070f17 | k93Var3.m6070f(ef5Var25);
                                    Object objM6051Q20 = k93Var3.m6051Q();
                                    if (zM6070f18 || objM6051Q20 == ti1.f33974a) {
                                        yi4Var4 = yi4Var5;
                                        y73 y73Var4 = new y73() { // from class: ef6
                                            @Override // p000.y73
                                            /* JADX INFO: renamed from: c */
                                            public final Object mo37c(Object obj5) {
                                                mi4 mi4Var = (mi4) obj5;
                                                mi4Var.getClass();
                                                ff6 ff6Var = new ff6((byte) 0);
                                                List list5 = list4;
                                                mi4Var.m7191T(list5.size(), new ov3(ff6Var, list5, (byte) 20), new C0791va(list5, (byte) 22), new bh1(2039820996, true, new mf6(i17, w73Var3, w73Var4, y73Var3, yi4Var4, ef5Var22, ef5Var23, ef5Var24, ef5Var25, pe6Var3, jg8Var6, jg8Var7, jg8Var8, str4, list5)));
                                                return dc9.f5870a;
                                            }
                                        };
                                        k93Var3.m6083l0(y73Var4);
                                        objM6051Q20 = y73Var4;
                                    } else {
                                        yi4Var4 = yi4Var5;
                                    }
                                    zl5.m13026e(ob5VarM2477S, yi4Var4, iw5Var, c0964zz, null, null, false, null, (y73) objM6051Q20, k93Var3, 6, 488);
                                } else {
                                    k93Var3.m6056W();
                                }
                                return dc9.f5870a;
                            }
                        }, k93Var), k93Var, 3072, 6);
                    } else {
                        se7Var2 = se7Var;
                    }
                    z4 = z2;
                    if ((i7 & 112) == 32) {
                        z5 = z3;
                    } else {
                        z5 = z2;
                    }
                    boolean z22 = z4 | z5;
                    if ((i7 & 896) == 256) {
                        z6 = z3;
                    } else {
                        z6 = z2;
                    }
                    boolean z23 = z22 | z6;
                    if (i5 != 4) {
                        z2 = z3;
                    } else {
                        z2 = z3;
                    }
                    z7 = z23 | z2;
                    objM6051Q = k93Var2.m6051Q();
                    if (z7) {
                        objM6051Q = new sr0(se7Var2, str, str2, ef5VarM4851u, ef5Var17, ef5Var6, (byte) 10);
                        k93Var2.m6083l0(objM6051Q);
                    } else {
                        objM6051Q = new sr0(se7Var2, str, str2, ef5VarM4851u, ef5Var17, ef5Var6, (byte) 10);
                        k93Var2.m6083l0(objM6051Q);
                    }
                    final y73 y73Var3 = (y73) objM6051Q;
                    final ef5 ef5Var110 = ef5Var15;
                    final jg8 jg8Var6 = jg8Var;
                    final ef5 ef5Var111 = ef5Var5;
                    final ef5 ef5Var22 = ef5Var6;
                    final yi4 yi4Var4 = yi4Var2;
                    final int i17 = i6;
                    final ef5 ef5Var23 = ef5Var4;
                    C0863x8.m11953b(ld0.m6765r(z14.m12788B(ob5Var, new ec6((byte) 16)), new ec6((byte) 17)), null, e72.m2831y(1929939843, new n83() { // from class: hf6
                        @Override // p000.n83
                        /* JADX INFO: renamed from: g */
                        public final Object mo25g(Object obj2, Object obj3, Object obj4) {
                            final yi4 yi4Var5;
                            wz0 wz0Var = (wz0) obj2;
                            k93 k93Var3 = (k93) obj3;
                            int iIntValue2 = ((Integer) obj4).intValue();
                            wz0Var.getClass();
                            if ((iIntValue2 & 6) == 0) {
                                iIntValue2 |= k93Var3.m6070f(wz0Var) ? 4 : 2;
                            }
                            if (k93Var3.m6053T(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                final pe6 pe6Var3 = pe6Var2;
                                float fM11728c = pe6Var3.f27197b ? wz0Var.m11728c() * 0.35f : 24.0f;
                                float fM11728c2 = pe6Var3.f27197b ? wz0Var.m11728c() - fM11728c : 24.0f;
                                e42 e42Var = (e42) k93Var3.m6078j(oj1.f25525h);
                                ot1 ot1Var2 = af6.f704c;
                                e42Var.getClass();
                                gb2 gb2Var = new gb2(16.0f - ((e42Var.mo848G(af6.f702a) * 0.2f) * 2.0f));
                                gb2 gb2Var2 = new gb2(0.0f);
                                if (gb2Var.compareTo(gb2Var2) < 0) {
                                    gb2Var = gb2Var2;
                                }
                                ob5 ob5VarM2477S = ds7.m2477S(ob8.m7960d(lb5.f19503i, 1.0f), "player_lyrics_lines");
                                iw5 iw5Var = new iw5(12.0f, fM11728c, 12.0f, fM11728c2);
                                C0964zz c0964zz = new C0964zz(gb2Var.f10801i, true, new fr2((byte) 3));
                                final List list4 = list3;
                                boolean zM6074h = k93Var3.m6074h(list4);
                                final jg8 jg8Var7 = jg8Var2;
                                boolean zM6070f7 = zM6074h | k93Var3.m6070f(jg8Var7);
                                final w73 w73Var3 = w73Var2;
                                boolean zM6070f8 = zM6070f7 | k93Var3.m6070f(w73Var3);
                                final ef5 ef5Var24 = ef5Var23;
                                boolean zM6070f9 = zM6070f8 | k93Var3.m6070f(ef5Var24) | k93Var3.m6074h(pe6Var3);
                                final jg8 jg8Var8 = jg8Var6;
                                boolean zM6070f10 = zM6070f9 | k93Var3.m6070f(jg8Var8);
                                final jg8 jg8Var9 = jg8Var4;
                                boolean zM6070f11 = zM6070f10 | k93Var3.m6070f(jg8Var9);
                                final y73 y73Var4 = y73Var3;
                                boolean zM6070f12 = zM6070f11 | k93Var3.m6070f(y73Var4);
                                final w73 w73Var4 = w73Var;
                                boolean zM6070f13 = zM6070f12 | k93Var3.m6070f(w73Var4);
                                final String str4 = str3;
                                boolean zM6070f14 = zM6070f13 | k93Var3.m6070f(str4);
                                final int i18 = i17;
                                boolean zM6066d = zM6070f14 | k93Var3.m6066d(i18);
                                final ef5 ef5Var25 = ef5Var111;
                                boolean zM6070f15 = zM6066d | k93Var3.m6070f(ef5Var25);
                                final ef5 ef5Var26 = ef5Var22;
                                boolean zM6070f16 = zM6070f15 | k93Var3.m6070f(ef5Var26);
                                yi4 yi4Var6 = yi4Var4;
                                boolean zM6070f17 = zM6070f16 | k93Var3.m6070f(yi4Var6);
                                final ef5 ef5Var27 = ef5Var110;
                                boolean zM6070f18 = zM6070f17 | k93Var3.m6070f(ef5Var27);
                                Object objM6051Q20 = k93Var3.m6051Q();
                                if (zM6070f18 || objM6051Q20 == ti1.f33974a) {
                                    yi4Var5 = yi4Var6;
                                    y73 y73Var5 = new y73() { // from class: ef6
                                        @Override // p000.y73
                                        /* JADX INFO: renamed from: c */
                                        public final Object mo37c(Object obj5) {
                                            mi4 mi4Var = (mi4) obj5;
                                            mi4Var.getClass();
                                            ff6 ff6Var = new ff6((byte) 0);
                                            List list5 = list4;
                                            mi4Var.m7191T(list5.size(), new ov3(ff6Var, list5, (byte) 20), new C0791va(list5, (byte) 22), new bh1(2039820996, true, new mf6(i18, w73Var3, w73Var4, y73Var4, yi4Var5, ef5Var24, ef5Var25, ef5Var26, ef5Var27, pe6Var3, jg8Var7, jg8Var8, jg8Var9, str4, list5)));
                                            return dc9.f5870a;
                                        }
                                    };
                                    k93Var3.m6083l0(y73Var5);
                                    objM6051Q20 = y73Var5;
                                } else {
                                    yi4Var5 = yi4Var6;
                                }
                                zl5.m13026e(ob5VarM2477S, yi4Var5, iw5Var, c0964zz, null, null, false, null, (y73) objM6051Q20, k93Var3, 6, 488);
                            } else {
                                k93Var3.m6056W();
                            }
                            return dc9.f5870a;
                        }
                    }, k93Var), k93Var, 3072, 6);
                } else {
                    se7Var2 = se7Var;
                    i7 = i15;
                }
                z4 = z3;
                if ((i7 & 112) == 32) {
                    z5 = z3;
                } else {
                    z5 = z2;
                }
                boolean z24 = z4 | z5;
                if ((i7 & 896) == 256) {
                    z6 = z3;
                } else {
                    z6 = z2;
                }
                boolean z25 = z24 | z6;
                if (i5 != 4) {
                    z2 = z3;
                } else {
                    z2 = z3;
                }
                z7 = z25 | z2;
                objM6051Q = k93Var2.m6051Q();
                if (z7) {
                    objM6051Q = new sr0(se7Var2, str, str2, ef5VarM4851u, ef5Var17, ef5Var6, (byte) 10);
                    k93Var2.m6083l0(objM6051Q);
                } else {
                    objM6051Q = new sr0(se7Var2, str, str2, ef5VarM4851u, ef5Var17, ef5Var6, (byte) 10);
                    k93Var2.m6083l0(objM6051Q);
                }
                final y73 y73Var4 = (y73) objM6051Q;
                final ef5 ef5Var112 = ef5Var15;
                final jg8 jg8Var7 = jg8Var;
                final ef5 ef5Var113 = ef5Var5;
                final ef5 ef5Var24 = ef5Var6;
                final yi4 yi4Var5 = yi4Var2;
                final int i18 = i6;
                final ef5 ef5Var25 = ef5Var4;
                C0863x8.m11953b(ld0.m6765r(z14.m12788B(ob5Var, new ec6((byte) 16)), new ec6((byte) 17)), null, e72.m2831y(1929939843, new n83() { // from class: hf6
                    @Override // p000.n83
                    /* JADX INFO: renamed from: g */
                    public final Object mo25g(Object obj2, Object obj3, Object obj4) {
                        final yi4 yi4Var6;
                        wz0 wz0Var = (wz0) obj2;
                        k93 k93Var3 = (k93) obj3;
                        int iIntValue2 = ((Integer) obj4).intValue();
                        wz0Var.getClass();
                        if ((iIntValue2 & 6) == 0) {
                            iIntValue2 |= k93Var3.m6070f(wz0Var) ? 4 : 2;
                        }
                        if (k93Var3.m6053T(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                            final pe6 pe6Var3 = pe6Var2;
                            float fM11728c = pe6Var3.f27197b ? wz0Var.m11728c() * 0.35f : 24.0f;
                            float fM11728c2 = pe6Var3.f27197b ? wz0Var.m11728c() - fM11728c : 24.0f;
                            e42 e42Var = (e42) k93Var3.m6078j(oj1.f25525h);
                            ot1 ot1Var2 = af6.f704c;
                            e42Var.getClass();
                            gb2 gb2Var = new gb2(16.0f - ((e42Var.mo848G(af6.f702a) * 0.2f) * 2.0f));
                            gb2 gb2Var2 = new gb2(0.0f);
                            if (gb2Var.compareTo(gb2Var2) < 0) {
                                gb2Var = gb2Var2;
                            }
                            ob5 ob5VarM2477S = ds7.m2477S(ob8.m7960d(lb5.f19503i, 1.0f), "player_lyrics_lines");
                            iw5 iw5Var = new iw5(12.0f, fM11728c, 12.0f, fM11728c2);
                            C0964zz c0964zz = new C0964zz(gb2Var.f10801i, true, new fr2((byte) 3));
                            final List list4 = list3;
                            boolean zM6074h = k93Var3.m6074h(list4);
                            final jg8 jg8Var8 = jg8Var2;
                            boolean zM6070f7 = zM6074h | k93Var3.m6070f(jg8Var8);
                            final w73 w73Var3 = w73Var2;
                            boolean zM6070f8 = zM6070f7 | k93Var3.m6070f(w73Var3);
                            final ef5 ef5Var26 = ef5Var25;
                            boolean zM6070f9 = zM6070f8 | k93Var3.m6070f(ef5Var26) | k93Var3.m6074h(pe6Var3);
                            final jg8 jg8Var9 = jg8Var7;
                            boolean zM6070f10 = zM6070f9 | k93Var3.m6070f(jg8Var9);
                            final jg8 jg8Var10 = jg8Var4;
                            boolean zM6070f11 = zM6070f10 | k93Var3.m6070f(jg8Var10);
                            final y73 y73Var5 = y73Var4;
                            boolean zM6070f12 = zM6070f11 | k93Var3.m6070f(y73Var5);
                            final w73 w73Var4 = w73Var;
                            boolean zM6070f13 = zM6070f12 | k93Var3.m6070f(w73Var4);
                            final String str4 = str3;
                            boolean zM6070f14 = zM6070f13 | k93Var3.m6070f(str4);
                            final int i19 = i18;
                            boolean zM6066d = zM6070f14 | k93Var3.m6066d(i19);
                            final ef5 ef5Var27 = ef5Var113;
                            boolean zM6070f15 = zM6066d | k93Var3.m6070f(ef5Var27);
                            final ef5 ef5Var28 = ef5Var24;
                            boolean zM6070f16 = zM6070f15 | k93Var3.m6070f(ef5Var28);
                            yi4 yi4Var7 = yi4Var5;
                            boolean zM6070f17 = zM6070f16 | k93Var3.m6070f(yi4Var7);
                            final ef5 ef5Var29 = ef5Var112;
                            boolean zM6070f18 = zM6070f17 | k93Var3.m6070f(ef5Var29);
                            Object objM6051Q20 = k93Var3.m6051Q();
                            if (zM6070f18 || objM6051Q20 == ti1.f33974a) {
                                yi4Var6 = yi4Var7;
                                y73 y73Var6 = new y73() { // from class: ef6
                                    @Override // p000.y73
                                    /* JADX INFO: renamed from: c */
                                    public final Object mo37c(Object obj5) {
                                        mi4 mi4Var = (mi4) obj5;
                                        mi4Var.getClass();
                                        ff6 ff6Var = new ff6((byte) 0);
                                        List list5 = list4;
                                        mi4Var.m7191T(list5.size(), new ov3(ff6Var, list5, (byte) 20), new C0791va(list5, (byte) 22), new bh1(2039820996, true, new mf6(i19, w73Var3, w73Var4, y73Var5, yi4Var6, ef5Var26, ef5Var27, ef5Var28, ef5Var29, pe6Var3, jg8Var8, jg8Var9, jg8Var10, str4, list5)));
                                        return dc9.f5870a;
                                    }
                                };
                                k93Var3.m6083l0(y73Var6);
                                objM6051Q20 = y73Var6;
                            } else {
                                yi4Var6 = yi4Var7;
                            }
                            zl5.m13026e(ob5VarM2477S, yi4Var6, iw5Var, c0964zz, null, null, false, null, (y73) objM6051Q20, k93Var3, 6, 488);
                        } else {
                            k93Var3.m6056W();
                        }
                        return dc9.f5870a;
                    }
                }, k93Var), k93Var, 3072, 6);
            }
            yi4 yi4Var6 = yi4Var;
            k93Var2 = k93Var;
            jg8Var = jg8Var3;
            c0769up2 = c0769up;
            i5 = i8;
            z2 = false;
            z3 = true;
            objM6051Q19 = new if6(pe6Var, iIntValue, yi4Var6, ef5Var, ef5Var13, ef5Var14, ef5Var8, ef5Var16, jg8Var, ef5Var15, ef5Var17, ef5Var11, ef5Var10, null);
            i6 = iIntValue;
            yi4Var2 = yi4Var6;
            ef5Var4 = ef5Var13;
            ef5Var5 = ef5Var14;
            ef5Var6 = ef5Var8;
            ef5Var15 = ef5Var15;
            ef5Var17 = ef5Var17;
            pe6Var2 = pe6Var;
            k93Var2.m6083l0(objM6051Q19);
            ni0.m7562n(objArr, (m83) objM6051Q19, k93Var2);
            ef5VarM4851u = m4851u(y73Var, k93Var2);
            if (i14 != 2048) {
                i7 = i15;
                if ((i7 & 4096) != 0) {
                    se7Var2 = se7Var;
                    if (k93Var2.m6070f(se7Var2)) {
                    }
                    if ((i7 & 112) == 32) {
                        z5 = z3;
                    } else {
                        z5 = z2;
                    }
                    boolean z26 = z4 | z5;
                    if ((i7 & 896) == 256) {
                        z6 = z3;
                    } else {
                        z6 = z2;
                    }
                    boolean z27 = z26 | z6;
                    if (i5 != 4) {
                        z2 = z3;
                    } else {
                        z2 = z3;
                    }
                    z7 = z27 | z2;
                    objM6051Q = k93Var2.m6051Q();
                    if (z7) {
                        objM6051Q = new sr0(se7Var2, str, str2, ef5VarM4851u, ef5Var17, ef5Var6, (byte) 10);
                        k93Var2.m6083l0(objM6051Q);
                    } else {
                        objM6051Q = new sr0(se7Var2, str, str2, ef5VarM4851u, ef5Var17, ef5Var6, (byte) 10);
                        k93Var2.m6083l0(objM6051Q);
                    }
                    final y73 y73Var5 = (y73) objM6051Q;
                    final ef5 ef5Var114 = ef5Var15;
                    final jg8 jg8Var8 = jg8Var;
                    final ef5 ef5Var115 = ef5Var5;
                    final ef5 ef5Var26 = ef5Var6;
                    final yi4 yi4Var7 = yi4Var2;
                    final int i19 = i6;
                    final ef5 ef5Var27 = ef5Var4;
                    C0863x8.m11953b(ld0.m6765r(z14.m12788B(ob5Var, new ec6((byte) 16)), new ec6((byte) 17)), null, e72.m2831y(1929939843, new n83() { // from class: hf6
                        @Override // p000.n83
                        /* JADX INFO: renamed from: g */
                        public final Object mo25g(Object obj2, Object obj3, Object obj4) {
                            final yi4 yi4Var8;
                            wz0 wz0Var = (wz0) obj2;
                            k93 k93Var3 = (k93) obj3;
                            int iIntValue2 = ((Integer) obj4).intValue();
                            wz0Var.getClass();
                            if ((iIntValue2 & 6) == 0) {
                                iIntValue2 |= k93Var3.m6070f(wz0Var) ? 4 : 2;
                            }
                            if (k93Var3.m6053T(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                final pe6 pe6Var3 = pe6Var2;
                                float fM11728c = pe6Var3.f27197b ? wz0Var.m11728c() * 0.35f : 24.0f;
                                float fM11728c2 = pe6Var3.f27197b ? wz0Var.m11728c() - fM11728c : 24.0f;
                                e42 e42Var = (e42) k93Var3.m6078j(oj1.f25525h);
                                ot1 ot1Var2 = af6.f704c;
                                e42Var.getClass();
                                gb2 gb2Var = new gb2(16.0f - ((e42Var.mo848G(af6.f702a) * 0.2f) * 2.0f));
                                gb2 gb2Var2 = new gb2(0.0f);
                                if (gb2Var.compareTo(gb2Var2) < 0) {
                                    gb2Var = gb2Var2;
                                }
                                ob5 ob5VarM2477S = ds7.m2477S(ob8.m7960d(lb5.f19503i, 1.0f), "player_lyrics_lines");
                                iw5 iw5Var = new iw5(12.0f, fM11728c, 12.0f, fM11728c2);
                                C0964zz c0964zz = new C0964zz(gb2Var.f10801i, true, new fr2((byte) 3));
                                final List list4 = list3;
                                boolean zM6074h = k93Var3.m6074h(list4);
                                final jg8 jg8Var9 = jg8Var2;
                                boolean zM6070f7 = zM6074h | k93Var3.m6070f(jg8Var9);
                                final w73 w73Var3 = w73Var2;
                                boolean zM6070f8 = zM6070f7 | k93Var3.m6070f(w73Var3);
                                final ef5 ef5Var28 = ef5Var27;
                                boolean zM6070f9 = zM6070f8 | k93Var3.m6070f(ef5Var28) | k93Var3.m6074h(pe6Var3);
                                final jg8 jg8Var10 = jg8Var8;
                                boolean zM6070f10 = zM6070f9 | k93Var3.m6070f(jg8Var10);
                                final jg8 jg8Var11 = jg8Var4;
                                boolean zM6070f11 = zM6070f10 | k93Var3.m6070f(jg8Var11);
                                final y73 y73Var6 = y73Var5;
                                boolean zM6070f12 = zM6070f11 | k93Var3.m6070f(y73Var6);
                                final w73 w73Var4 = w73Var;
                                boolean zM6070f13 = zM6070f12 | k93Var3.m6070f(w73Var4);
                                final String str4 = str3;
                                boolean zM6070f14 = zM6070f13 | k93Var3.m6070f(str4);
                                final int i110 = i19;
                                boolean zM6066d = zM6070f14 | k93Var3.m6066d(i110);
                                final ef5 ef5Var29 = ef5Var115;
                                boolean zM6070f15 = zM6066d | k93Var3.m6070f(ef5Var29);
                                final ef5 ef5Var210 = ef5Var26;
                                boolean zM6070f16 = zM6070f15 | k93Var3.m6070f(ef5Var210);
                                yi4 yi4Var9 = yi4Var7;
                                boolean zM6070f17 = zM6070f16 | k93Var3.m6070f(yi4Var9);
                                final ef5 ef5Var211 = ef5Var114;
                                boolean zM6070f18 = zM6070f17 | k93Var3.m6070f(ef5Var211);
                                Object objM6051Q20 = k93Var3.m6051Q();
                                if (zM6070f18 || objM6051Q20 == ti1.f33974a) {
                                    yi4Var8 = yi4Var9;
                                    y73 y73Var7 = new y73() { // from class: ef6
                                        @Override // p000.y73
                                        /* JADX INFO: renamed from: c */
                                        public final Object mo37c(Object obj5) {
                                            mi4 mi4Var = (mi4) obj5;
                                            mi4Var.getClass();
                                            ff6 ff6Var = new ff6((byte) 0);
                                            List list5 = list4;
                                            mi4Var.m7191T(list5.size(), new ov3(ff6Var, list5, (byte) 20), new C0791va(list5, (byte) 22), new bh1(2039820996, true, new mf6(i110, w73Var3, w73Var4, y73Var6, yi4Var8, ef5Var28, ef5Var29, ef5Var210, ef5Var211, pe6Var3, jg8Var9, jg8Var10, jg8Var11, str4, list5)));
                                            return dc9.f5870a;
                                        }
                                    };
                                    k93Var3.m6083l0(y73Var7);
                                    objM6051Q20 = y73Var7;
                                } else {
                                    yi4Var8 = yi4Var9;
                                }
                                zl5.m13026e(ob5VarM2477S, yi4Var8, iw5Var, c0964zz, null, null, false, null, (y73) objM6051Q20, k93Var3, 6, 488);
                            } else {
                                k93Var3.m6056W();
                            }
                            return dc9.f5870a;
                        }
                    }, k93Var), k93Var, 3072, 6);
                } else {
                    se7Var2 = se7Var;
                }
                z4 = z2;
                if ((i7 & 112) == 32) {
                    z5 = z3;
                } else {
                    z5 = z2;
                }
                boolean z28 = z4 | z5;
                if ((i7 & 896) == 256) {
                    z6 = z3;
                } else {
                    z6 = z2;
                }
                boolean z29 = z28 | z6;
                if (i5 != 4) {
                    z2 = z3;
                } else {
                    z2 = z3;
                }
                z7 = z29 | z2;
                objM6051Q = k93Var2.m6051Q();
                if (z7) {
                    objM6051Q = new sr0(se7Var2, str, str2, ef5VarM4851u, ef5Var17, ef5Var6, (byte) 10);
                    k93Var2.m6083l0(objM6051Q);
                } else {
                    objM6051Q = new sr0(se7Var2, str, str2, ef5VarM4851u, ef5Var17, ef5Var6, (byte) 10);
                    k93Var2.m6083l0(objM6051Q);
                }
                final y73 y73Var6 = (y73) objM6051Q;
                final ef5 ef5Var116 = ef5Var15;
                final jg8 jg8Var9 = jg8Var;
                final ef5 ef5Var117 = ef5Var5;
                final ef5 ef5Var28 = ef5Var6;
                final yi4 yi4Var8 = yi4Var2;
                final int i110 = i6;
                final ef5 ef5Var29 = ef5Var4;
                C0863x8.m11953b(ld0.m6765r(z14.m12788B(ob5Var, new ec6((byte) 16)), new ec6((byte) 17)), null, e72.m2831y(1929939843, new n83() { // from class: hf6
                    @Override // p000.n83
                    /* JADX INFO: renamed from: g */
                    public final Object mo25g(Object obj2, Object obj3, Object obj4) {
                        final yi4 yi4Var9;
                        wz0 wz0Var = (wz0) obj2;
                        k93 k93Var3 = (k93) obj3;
                        int iIntValue2 = ((Integer) obj4).intValue();
                        wz0Var.getClass();
                        if ((iIntValue2 & 6) == 0) {
                            iIntValue2 |= k93Var3.m6070f(wz0Var) ? 4 : 2;
                        }
                        if (k93Var3.m6053T(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                            final pe6 pe6Var3 = pe6Var2;
                            float fM11728c = pe6Var3.f27197b ? wz0Var.m11728c() * 0.35f : 24.0f;
                            float fM11728c2 = pe6Var3.f27197b ? wz0Var.m11728c() - fM11728c : 24.0f;
                            e42 e42Var = (e42) k93Var3.m6078j(oj1.f25525h);
                            ot1 ot1Var2 = af6.f704c;
                            e42Var.getClass();
                            gb2 gb2Var = new gb2(16.0f - ((e42Var.mo848G(af6.f702a) * 0.2f) * 2.0f));
                            gb2 gb2Var2 = new gb2(0.0f);
                            if (gb2Var.compareTo(gb2Var2) < 0) {
                                gb2Var = gb2Var2;
                            }
                            ob5 ob5VarM2477S = ds7.m2477S(ob8.m7960d(lb5.f19503i, 1.0f), "player_lyrics_lines");
                            iw5 iw5Var = new iw5(12.0f, fM11728c, 12.0f, fM11728c2);
                            C0964zz c0964zz = new C0964zz(gb2Var.f10801i, true, new fr2((byte) 3));
                            final List list4 = list3;
                            boolean zM6074h = k93Var3.m6074h(list4);
                            final jg8 jg8Var10 = jg8Var2;
                            boolean zM6070f7 = zM6074h | k93Var3.m6070f(jg8Var10);
                            final w73 w73Var3 = w73Var2;
                            boolean zM6070f8 = zM6070f7 | k93Var3.m6070f(w73Var3);
                            final ef5 ef5Var210 = ef5Var29;
                            boolean zM6070f9 = zM6070f8 | k93Var3.m6070f(ef5Var210) | k93Var3.m6074h(pe6Var3);
                            final jg8 jg8Var11 = jg8Var9;
                            boolean zM6070f10 = zM6070f9 | k93Var3.m6070f(jg8Var11);
                            final jg8 jg8Var12 = jg8Var4;
                            boolean zM6070f11 = zM6070f10 | k93Var3.m6070f(jg8Var12);
                            final y73 y73Var7 = y73Var6;
                            boolean zM6070f12 = zM6070f11 | k93Var3.m6070f(y73Var7);
                            final w73 w73Var4 = w73Var;
                            boolean zM6070f13 = zM6070f12 | k93Var3.m6070f(w73Var4);
                            final String str4 = str3;
                            boolean zM6070f14 = zM6070f13 | k93Var3.m6070f(str4);
                            final int i111 = i110;
                            boolean zM6066d = zM6070f14 | k93Var3.m6066d(i111);
                            final ef5 ef5Var211 = ef5Var117;
                            boolean zM6070f15 = zM6066d | k93Var3.m6070f(ef5Var211);
                            final ef5 ef5Var212 = ef5Var28;
                            boolean zM6070f16 = zM6070f15 | k93Var3.m6070f(ef5Var212);
                            yi4 yi4Var10 = yi4Var8;
                            boolean zM6070f17 = zM6070f16 | k93Var3.m6070f(yi4Var10);
                            final ef5 ef5Var213 = ef5Var116;
                            boolean zM6070f18 = zM6070f17 | k93Var3.m6070f(ef5Var213);
                            Object objM6051Q20 = k93Var3.m6051Q();
                            if (zM6070f18 || objM6051Q20 == ti1.f33974a) {
                                yi4Var9 = yi4Var10;
                                y73 y73Var8 = new y73() { // from class: ef6
                                    @Override // p000.y73
                                    /* JADX INFO: renamed from: c */
                                    public final Object mo37c(Object obj5) {
                                        mi4 mi4Var = (mi4) obj5;
                                        mi4Var.getClass();
                                        ff6 ff6Var = new ff6((byte) 0);
                                        List list5 = list4;
                                        mi4Var.m7191T(list5.size(), new ov3(ff6Var, list5, (byte) 20), new C0791va(list5, (byte) 22), new bh1(2039820996, true, new mf6(i111, w73Var3, w73Var4, y73Var7, yi4Var9, ef5Var210, ef5Var211, ef5Var212, ef5Var213, pe6Var3, jg8Var10, jg8Var11, jg8Var12, str4, list5)));
                                        return dc9.f5870a;
                                    }
                                };
                                k93Var3.m6083l0(y73Var8);
                                objM6051Q20 = y73Var8;
                            } else {
                                yi4Var9 = yi4Var10;
                            }
                            zl5.m13026e(ob5VarM2477S, yi4Var9, iw5Var, c0964zz, null, null, false, null, (y73) objM6051Q20, k93Var3, 6, 488);
                        } else {
                            k93Var3.m6056W();
                        }
                        return dc9.f5870a;
                    }
                }, k93Var), k93Var, 3072, 6);
            } else {
                se7Var2 = se7Var;
                i7 = i15;
            }
            z4 = z3;
            if ((i7 & 112) == 32) {
                z5 = z3;
            } else {
                z5 = z2;
            }
            boolean z210 = z4 | z5;
            if ((i7 & 896) == 256) {
                z6 = z3;
            } else {
                z6 = z2;
            }
            boolean z211 = z210 | z6;
            if (i5 != 4) {
                z2 = z3;
            } else {
                z2 = z3;
            }
            z7 = z211 | z2;
            objM6051Q = k93Var2.m6051Q();
            if (z7) {
                objM6051Q = new sr0(se7Var2, str, str2, ef5VarM4851u, ef5Var17, ef5Var6, (byte) 10);
                k93Var2.m6083l0(objM6051Q);
            } else {
                objM6051Q = new sr0(se7Var2, str, str2, ef5VarM4851u, ef5Var17, ef5Var6, (byte) 10);
                k93Var2.m6083l0(objM6051Q);
            }
            final y73 y73Var7 = (y73) objM6051Q;
            final ef5 ef5Var118 = ef5Var15;
            final jg8 jg8Var10 = jg8Var;
            final ef5 ef5Var119 = ef5Var5;
            final ef5 ef5Var210 = ef5Var6;
            final yi4 yi4Var9 = yi4Var2;
            final int i111 = i6;
            final ef5 ef5Var211 = ef5Var4;
            C0863x8.m11953b(ld0.m6765r(z14.m12788B(ob5Var, new ec6((byte) 16)), new ec6((byte) 17)), null, e72.m2831y(1929939843, new n83() { // from class: hf6
                @Override // p000.n83
                /* JADX INFO: renamed from: g */
                public final Object mo25g(Object obj2, Object obj3, Object obj4) {
                    final yi4 yi4Var10;
                    wz0 wz0Var = (wz0) obj2;
                    k93 k93Var3 = (k93) obj3;
                    int iIntValue2 = ((Integer) obj4).intValue();
                    wz0Var.getClass();
                    if ((iIntValue2 & 6) == 0) {
                        iIntValue2 |= k93Var3.m6070f(wz0Var) ? 4 : 2;
                    }
                    if (k93Var3.m6053T(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                        final pe6 pe6Var3 = pe6Var2;
                        float fM11728c = pe6Var3.f27197b ? wz0Var.m11728c() * 0.35f : 24.0f;
                        float fM11728c2 = pe6Var3.f27197b ? wz0Var.m11728c() - fM11728c : 24.0f;
                        e42 e42Var = (e42) k93Var3.m6078j(oj1.f25525h);
                        ot1 ot1Var2 = af6.f704c;
                        e42Var.getClass();
                        gb2 gb2Var = new gb2(16.0f - ((e42Var.mo848G(af6.f702a) * 0.2f) * 2.0f));
                        gb2 gb2Var2 = new gb2(0.0f);
                        if (gb2Var.compareTo(gb2Var2) < 0) {
                            gb2Var = gb2Var2;
                        }
                        ob5 ob5VarM2477S = ds7.m2477S(ob8.m7960d(lb5.f19503i, 1.0f), "player_lyrics_lines");
                        iw5 iw5Var = new iw5(12.0f, fM11728c, 12.0f, fM11728c2);
                        C0964zz c0964zz = new C0964zz(gb2Var.f10801i, true, new fr2((byte) 3));
                        final List list4 = list3;
                        boolean zM6074h = k93Var3.m6074h(list4);
                        final jg8 jg8Var11 = jg8Var2;
                        boolean zM6070f7 = zM6074h | k93Var3.m6070f(jg8Var11);
                        final w73 w73Var3 = w73Var2;
                        boolean zM6070f8 = zM6070f7 | k93Var3.m6070f(w73Var3);
                        final ef5 ef5Var212 = ef5Var211;
                        boolean zM6070f9 = zM6070f8 | k93Var3.m6070f(ef5Var212) | k93Var3.m6074h(pe6Var3);
                        final jg8 jg8Var12 = jg8Var10;
                        boolean zM6070f10 = zM6070f9 | k93Var3.m6070f(jg8Var12);
                        final jg8 jg8Var13 = jg8Var4;
                        boolean zM6070f11 = zM6070f10 | k93Var3.m6070f(jg8Var13);
                        final y73 y73Var8 = y73Var7;
                        boolean zM6070f12 = zM6070f11 | k93Var3.m6070f(y73Var8);
                        final w73 w73Var4 = w73Var;
                        boolean zM6070f13 = zM6070f12 | k93Var3.m6070f(w73Var4);
                        final String str4 = str3;
                        boolean zM6070f14 = zM6070f13 | k93Var3.m6070f(str4);
                        final int i112 = i111;
                        boolean zM6066d = zM6070f14 | k93Var3.m6066d(i112);
                        final ef5 ef5Var213 = ef5Var119;
                        boolean zM6070f15 = zM6066d | k93Var3.m6070f(ef5Var213);
                        final ef5 ef5Var214 = ef5Var210;
                        boolean zM6070f16 = zM6070f15 | k93Var3.m6070f(ef5Var214);
                        yi4 yi4Var11 = yi4Var9;
                        boolean zM6070f17 = zM6070f16 | k93Var3.m6070f(yi4Var11);
                        final ef5 ef5Var215 = ef5Var118;
                        boolean zM6070f18 = zM6070f17 | k93Var3.m6070f(ef5Var215);
                        Object objM6051Q20 = k93Var3.m6051Q();
                        if (zM6070f18 || objM6051Q20 == ti1.f33974a) {
                            yi4Var10 = yi4Var11;
                            y73 y73Var9 = new y73() { // from class: ef6
                                @Override // p000.y73
                                /* JADX INFO: renamed from: c */
                                public final Object mo37c(Object obj5) {
                                    mi4 mi4Var = (mi4) obj5;
                                    mi4Var.getClass();
                                    ff6 ff6Var = new ff6((byte) 0);
                                    List list5 = list4;
                                    mi4Var.m7191T(list5.size(), new ov3(ff6Var, list5, (byte) 20), new C0791va(list5, (byte) 22), new bh1(2039820996, true, new mf6(i112, w73Var3, w73Var4, y73Var8, yi4Var10, ef5Var212, ef5Var213, ef5Var214, ef5Var215, pe6Var3, jg8Var11, jg8Var12, jg8Var13, str4, list5)));
                                    return dc9.f5870a;
                                }
                            };
                            k93Var3.m6083l0(y73Var9);
                            objM6051Q20 = y73Var9;
                        } else {
                            yi4Var10 = yi4Var11;
                        }
                        zl5.m13026e(ob5VarM2477S, yi4Var10, iw5Var, c0964zz, null, null, false, null, (y73) objM6051Q20, k93Var3, 6, 488);
                    } else {
                        k93Var3.m6056W();
                    }
                    return dc9.f5870a;
                }
            }, k93Var), k93Var, 3072, 6);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new df6(pe6Var, str, str2, se7Var, ef5Var, y73Var, w73Var, str3, ob5Var, i);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m4832b(ob5 ob5Var, k93 k93Var, int i) {
        ob5 ob5VarM6216A;
        k93Var.m6067d0(-1830356614);
        if (k93Var.m6053T(i & 1, (i & 3) != 2)) {
            f98 f98VarM6961v = null;
            if (((en4) vv6.m11127m(((mn4) k93Var.m6078j(os4.f26174a)).mo1185g(), k93Var).getValue()).compareTo(en4.f8027m) >= 0) {
                k93Var.m6065c0(1963892253);
                f98VarM6961v = lq4.m6961v(null, k93Var, 2);
            } else {
                k93Var.m6065c0(751157411);
            }
            k93Var.m6090p(false);
            ob5 ob5VarM7533T = ni0.m7533T(ni0.m7531R(ob5Var, 24.0f, 0.0f, 2), 0.0f, 24.0f, 0.0f, 0.0f, 13);
            lb5 lb5Var = lb5.f19503i;
            if (f98VarM6961v != null) {
                k93Var.m6065c0(1963897322);
                ob5VarM6216A = kf2.m6216A(lb5Var, f98VarM6961v, k93Var, 70, 0);
                k93Var.m6090p(false);
            } else {
                k93Var.m6065c0(1963898018);
                k93Var.m6090p(false);
                ob5VarM6216A = lb5Var;
            }
            ob5 ob5VarMo6714D = ob5VarM7533T.mo6714D(ob5VarM6216A);
            Object objM6051Q = k93Var.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new ec6((byte) 15);
                k93Var.m6083l0(objM6051Q);
            }
            ob5 ob5VarM2743a = e38.m2743a(ob5VarMo6714D, (y73) objM6051Q);
            xc1 xc1VarM11457a = wc1.m11457a(new C0964zz(24.0f, true, new fr2((byte) 3)), fv7.f10117v, k93Var, 6);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM2743a);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(te4.f33812a0);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var, xc1VarM11457a);
            tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var);
            tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
            k93Var.m6065c0(-816082287);
            Iterator it = zl5.m13005E(Float.valueOf(0.87f), Float.valueOf(0.68f), Float.valueOf(0.96f), Float.valueOf(0.79f), Float.valueOf(0.86f)).iterator();
            while (it.hasNext()) {
                xo4.m12268c(k93Var, C0863x8.m11969p(ob8.m7964h(ob8.m7962f(lb5Var, ((Number) it.next()).floatValue()), 22.0f), bc1.m1005c(0.12f, bc1.f2451e), ot7.m8136b(5.0f)));
            }
            k93Var.m6090p(false);
            k93Var.m6090p(true);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0129dd(ob5Var, i, (byte) 5);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m4833c(xf6 xf6Var, se7 se7Var, ef5 ef5Var, y73 y73Var, w73 w73Var, w73 w73Var2, ob5 ob5Var, k93 k93Var, int i) {
        String strM2880a;
        boolean z;
        k93 k93Var2 = k93Var;
        ef5Var.getClass();
        y73Var.getClass();
        w73Var.getClass();
        w73Var2.getClass();
        k93Var2.m6067d0(247369883);
        int i2 = i | (k93Var2.m6074h(xf6Var) ? 4 : 2) | (k93Var2.m6070f(se7Var) ? 32 : 16) | (k93Var2.m6070f(ef5Var) ? 256 : 128) | (k93Var2.m6074h(y73Var) ? 2048 : 1024) | (k93Var2.m6074h(w73Var) ? 16384 : 8192) | (k93Var2.m6074h(w73Var2) ? 131072 : 65536) | (k93Var2.m6070f(ob5Var) ? 1048576 : 524288);
        if (k93Var2.m6053T(i2 & 1, (599187 & i2) != 599186)) {
            ef5 ef5VarM4851u = m4851u(w73Var, k93Var2);
            me3 me3Var = (me3) k93Var2.m6078j(oj1.f25529l);
            if (xf6Var.f40242a == bf6.f2587k) {
                k93Var2.m6065c0(1499270217);
                strM2880a = ec4.m2880a((dl8) oj8.f25661k0.getValue(), new Object[0], k93Var2);
            } else {
                k93Var2.m6065c0(1499271879);
                strM2880a = ec4.m2880a((dl8) xj8.f40456e0.getValue(), new Object[0], k93Var2);
            }
            k93Var2.m6090p(false);
            String str = strM2880a;
            boolean zM6070f = k93Var2.m6070f(me3Var);
            Object objM6051Q = k93Var2.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (zM6070f || objM6051Q == c0769up) {
                objM6051Q = new qh5(me3Var, ef5VarM4851u, (byte) 15);
                k93Var2.m6083l0(objM6051Q);
            }
            w73 w73Var3 = (w73) objM6051Q;
            ob5 ob5VarM2477S = ds7.m2477S(ob5Var, "player_lyrics_panel");
            boolean zM6070f2 = k93Var2.m6070f(str) | k93Var2.m6070f(w73Var3);
            Object objM6051Q2 = k93Var2.m6051Q();
            if (zM6070f2 || objM6051Q2 == c0769up) {
                objM6051Q2 = new gf6(str, w73Var3, (byte) 0);
                k93Var2.m6083l0(objM6051Q2);
            }
            ob5 ob5VarM2744b = e38.m2744b(ob5VarM2477S, false, (y73) objM6051Q2);
            boolean zM6070f3 = k93Var2.m6070f(w73Var3);
            Object objM6051Q3 = k93Var2.m6051Q();
            if (zM6070f3 || objM6051Q3 == c0769up) {
                objM6051Q3 = new nf6(w73Var3, (byte) 0);
                k93Var2.m6083l0(objM6051Q3);
            }
            ob5 ob5VarM1243a = bp8.m1243a(ob5VarM2744b, w73Var3, (PointerInputEventHandler) objM6051Q3);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM1243a);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            boolean z2 = k93Var2.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z2) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            qh1 qh1Var = fv7.f10075F;
            tt4.m10372G(qh1Var, k93Var2, s15VarM9036c);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var2, numValueOf);
            tt4.m10369D(k93Var2);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P);
            boolean z3 = xf6Var.f40246e;
            lb5 lb5Var = lb5.f19503i;
            if (z3) {
                k93Var2.m6065c0(2002178060);
                m4832b(ob8.m7960d(lb5Var, 1.0f), k93Var2, 6);
                k93Var2.m6090p(false);
                z = true;
            } else if (xf6Var.f40247f != null) {
                k93Var2.m6065c0(2002181239);
                ob5 ob5VarM7531R = ni0.m7531R(ob8.m7960d(lb5Var, 1.0f), 24.0f, 0.0f, 2);
                xc1 xc1VarM11457a = wc1.m11457a(r00.f29643d, fv7.f10117v, k93Var2, 54);
                int iHashCode2 = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l2 = k93Var2.m6082l();
                ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM7531R);
                k93Var2.m6071f0();
                if (k93Var2.f17469S) {
                    k93Var2.m6080k(dc4Var);
                } else {
                    k93Var2.m6089o0();
                }
                tt4.m10372G(qh1Var, k93Var2, xc1VarM11457a);
                tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l2);
                ml1.m7232t(iHashCode2, k93Var2, qh1Var3, k93Var2);
                tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P2);
                z = true;
                pw8.m8565b(ec4.m2880a((dl8) oj8.f25626P0.getValue(), new Object[0], k93Var2), null, bc1.m1005c(0.56f, bc1.f2451e), qu4.m8959o(16), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261994);
                k93Var2 = k93Var;
                qp4.m8843b(w73Var2, null, false, null, null, l14.f18919o, k93Var2, ((i2 >> 15) & 14) | 196608, 30);
                k93Var2.m6090p(true);
                k93Var2.m6090p(false);
            } else {
                z = true;
                if (xf6Var.f40248g != null) {
                    k93Var2.m6065c0(2002204418);
                    pe6 pe6Var = xf6Var.f40248g;
                    String str2 = xf6Var.f40243b;
                    String str3 = xf6Var.f40244c;
                    ob5 ob5VarM7960d = ob8.m7960d(lb5Var, 1.0f);
                    int i3 = i2 << 6;
                    m4831a(pe6Var, str2, str3, se7Var, ef5Var, y73Var, w73Var3, str, ob5VarM7960d, k93Var2, 100663304 | (i3 & 7168) | (57344 & i3) | (i3 & 458752));
                    k93Var2 = k93Var2;
                    k93Var2.m6090p(false);
                } else {
                    k93Var2.m6065c0(2002218311);
                    ob5 ob5VarM7531R2 = ni0.m7531R(ob8.m7960d(lb5Var, 1.0f), 24.0f, 0.0f, 2);
                    s15 s15VarM9036c2 = qz0.m9036c(fv7.f10108m, false);
                    int iHashCode3 = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l3 = k93Var2.m6082l();
                    ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var2, ob5VarM7531R2);
                    k93Var2.m6071f0();
                    if (k93Var2.f17469S) {
                        k93Var2.m6080k(dc4Var);
                    } else {
                        k93Var2.m6089o0();
                    }
                    tt4.m10372G(qh1Var, k93Var2, s15VarM9036c2);
                    tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l3);
                    ml1.m7232t(iHashCode3, k93Var2, qh1Var3, k93Var2);
                    tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P3);
                    pw8.m8565b(ec4.m2880a((dl8) gk8.f11424u.getValue(), new Object[0], k93Var2), null, bc1.m1005c(0.56f, bc1.f2451e), qu4.m8959o(18), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261994);
                    k93Var2 = k93Var;
                    z = true;
                    k93Var2.m6090p(true);
                    k93Var2.m6090p(false);
                }
            }
            k93Var2.m6090p(z);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new t11(xf6Var, se7Var, ef5Var, y73Var, w73Var, w73Var2, ob5Var, i);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m4834d(w73 w73Var, b87 b87Var, gs1 gs1Var, w73 w73Var2, k93 k93Var, int i) {
        w73 w73Var3;
        Object obj;
        gs1 gs1Var2;
        b87 b87Var2;
        gs1 gs1Var3;
        int i2;
        Object obj2;
        Object obj3;
        w73Var.getClass();
        k93Var.m6067d0(748143445);
        int i3 = i | (k93Var.m6074h(w73Var) ? 4 : 2) | 144 | (k93Var.m6074h(w73Var2) ? 2048 : 1024);
        if (k93Var.m6053T(i3 & 1, (i3 & 1171) != 1170)) {
            k93Var.m6058Y();
            int i4 = i & 1;
            Object obj4 = ti1.f33974a;
            if (i4 == 0 || k93Var.m6036B()) {
                pk9 pk9VarM13103a = zs4.m13103a(k93Var);
                if (pk9VarM13103a == null) {
                    fr2.m3619r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                b87Var2 = (b87) x11.m11772I(fk7.m3566a(b87.class), pk9VarM13103a.mo1183e(), null, kf2.m6234n(pk9VarM13103a), c84.m1626a(k93Var), null);
                qx7 qx7VarM1626a = c84.m1626a(k93Var);
                boolean zM6070f = k93Var.m6070f(null) | k93Var.m6070f(qx7VarM1626a);
                Object objM6051Q = k93Var.m6051Q();
                if (zM6070f || objM6051Q == obj4) {
                    objM6051Q = ov6.m8183k(gs1.class, qx7VarM1626a, null, null, k93Var);
                }
                gs1Var3 = (gs1) objM6051Q;
                i2 = i3 & (-1009);
            } else {
                k93Var.m6056W();
                i2 = i3 & (-1009);
                b87Var2 = b87Var;
                gs1Var3 = gs1Var;
            }
            k93Var.m6091q();
            ef5 ef5VarM3832u = fy5.m3832u(b87Var2.f2273c, k93Var, 0);
            boolean zM6074h = k93Var.m6074h(b87Var2);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6074h || objM6051Q2 == obj4) {
                objM6051Q2 = new C0935z6(b87Var2, null, (byte) 22);
                k93Var.m6083l0(objM6051Q2);
            }
            int i5 = i2 >> 3;
            ni0.m7556k((m83) objM6051Q2, k93Var, b87Var2);
            Boolean boolValueOf = Boolean.valueOf(((y77) ef5VarM3832u.getValue()).f41475q);
            int i6 = i2 & 14;
            boolean zM6070f2 = k93Var.m6070f(ef5VarM3832u) | (i6 == 4);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6070f2 || objM6051Q3 == obj4) {
                objM6051Q3 = new yk6(w73Var, ef5VarM3832u, null, (byte) 6);
                k93Var.m6083l0(objM6051Q3);
            }
            ni0.m7556k((m83) objM6051Q3, k93Var, boolValueOf);
            boolean zM6074h2 = k93Var.m6074h(b87Var2);
            Object objM6051Q4 = k93Var.m6051Q();
            if (zM6074h2 || objM6051Q4 == obj4) {
                objM6051Q4 = new tz6(1, b87Var2, b87.class, "setAvatar", "setAvatar(Lcom/skiy/lane/ui/components/cropper/MediaData;)V", 0, (byte) 3);
                k93Var.m6083l0(objM6051Q4);
            }
            y73 y73Var = (y73) ((x83) objM6051Q4);
            boolean zM6074h3 = k93Var.m6074h(b87Var2);
            Object objM6051Q5 = k93Var.m6051Q();
            if (zM6074h3 || objM6051Q5 == obj4) {
                objM6051Q5 = new v57(0, b87Var2, b87.class, "showImageError", "showImageError()V", 0, (byte) 6);
                k93Var.m6083l0(objM6051Q5);
            }
            w73 w73VarM5533a = j87.m5533a(gs1Var3, cs1.SQUARE_1_1, y73Var, (w73) ((x83) objM6051Q5), Long.valueOf(((y77) ef5VarM3832u.getValue()).f41477s), k93Var, 56);
            boolean zM6074h4 = k93Var.m6074h(b87Var2);
            Object objM6051Q6 = k93Var.m6051Q();
            if (zM6074h4 || objM6051Q6 == obj4) {
                objM6051Q6 = new tz6(1, b87Var2, b87.class, "setHeader", "setHeader(Lcom/skiy/lane/ui/components/cropper/MediaData;)V", 0, (byte) 4);
                k93Var.m6083l0(objM6051Q6);
            }
            y73 y73Var2 = (y73) ((x83) objM6051Q6);
            boolean zM6074h5 = k93Var.m6074h(b87Var2);
            Object objM6051Q7 = k93Var.m6051Q();
            if (zM6074h5 || objM6051Q7 == obj4) {
                objM6051Q7 = new v57(0, b87Var2, b87.class, "showImageError", "showImageError()V", 0, (byte) 7);
                k93Var.m6083l0(objM6051Q7);
            }
            w73 w73VarM5533a2 = j87.m5533a(gs1Var3, cs1.RATIO_16_9, y73Var2, (w73) ((x83) objM6051Q7), Long.valueOf(((y77) ef5VarM3832u.getValue()).f41477s), k93Var, 56);
            boolean zM6074h6 = k93Var.m6074h(gs1Var3) | k93Var.m6074h(b87Var2) | (i6 == 4);
            Object objM6051Q8 = k93Var.m6051Q();
            if (zM6074h6 || objM6051Q8 == obj4) {
                objM6051Q8 = new qw4(gs1Var3, b87Var2, w73Var, (byte) 19);
                k93Var.m6083l0(objM6051Q8);
            }
            w73 w73Var4 = (w73) objM6051Q8;
            vz4.m11192f(0, w73Var4, k93Var);
            boolean zM6070f3 = k93Var.m6070f(b87Var2) | k93Var.m6070f(w73VarM5533a) | k93Var.m6070f(w73VarM5533a2) | (i6 == 4);
            Object objM6051Q9 = k93Var.m6051Q();
            if (zM6070f3 || objM6051Q9 == obj4) {
                b87 b87Var3 = b87Var2;
                objM6051Q9 = new o77(w73Var4, b87Var3, w73VarM5533a, w73VarM5533a2, w73Var);
                obj2 = b87Var3;
                k93Var.m6083l0(objM6051Q9);
            } else {
                obj2 = b87Var2;
            }
            u77.m10656g((y77) ef5VarM3832u.getValue(), (o77) objM6051Q9, null, null, k93Var, y77.f41458v);
            ua3 ua3Var = ((y77) ef5VarM3832u.getValue()).f41479u;
            boolean zM6074h7 = k93Var.m6074h(obj2);
            Object objM6051Q10 = k93Var.m6051Q();
            if (zM6074h7 || objM6051Q10 == obj4) {
                obj3 = obj2;
                objM6051Q10 = new v57(0, obj3, b87.class, "dismissGifPaywall", "dismissGifPaywall()V", 0, (byte) 5);
                k93Var.m6083l0(objM6051Q10);
            } else {
                obj3 = obj2;
            }
            w73Var3 = w73Var2;
            C0860x5.m11851d(ua3Var, (w73) ((x83) objM6051Q10), w73Var3, k93Var, 8 | (i5 & 896));
            gs1Var2 = gs1Var3;
            obj = obj3;
        } else {
            w73Var3 = w73Var2;
            k93Var.m6056W();
            obj = b87Var;
            gs1Var2 = gs1Var;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new f47(w73Var, obj, (Object) gs1Var2, w73Var3, i, (byte) 3);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m4835e(xe5 xe5Var, Object obj, Object obj2) {
        int iM12115f = xe5Var.m12115f(obj);
        boolean z = iM12115f < 0;
        Object obj3 = z ? null : xe5Var.f40202c[iM12115f];
        if (obj3 != null) {
            if (obj3 instanceof ye5) {
                ((ye5) obj3).m12610a(obj2);
            } else if (obj3 != obj2) {
                ye5 ye5Var = new ye5();
                ye5Var.m12610a(obj3);
                ye5Var.m12610a(obj2);
                obj2 = ye5Var;
            }
            obj2 = obj3;
        }
        if (!z) {
            xe5Var.f40202c[iM12115f] = obj2;
            return;
        }
        int i = ~iM12115f;
        xe5Var.f40201b[i] = obj;
        xe5Var.f40202c[i] = obj2;
    }

    /* JADX INFO: renamed from: f */
    public static e68 m4836f(e68 e68Var) {
        g05 g05Var = e68Var.f7224i;
        g05Var.m3887c();
        return g05Var.f10312q > 0 ? e68Var : e68.f7223j;
    }

    /* JADX INFO: renamed from: g */
    public static final void m4837g(Long l, long j, rn3 rn3Var) {
        rn3Var.getClass();
        if (l == null || l.longValue() < 0 || rn3Var.equals(rn3.f30813g) || l.longValue() == j) {
            return;
        }
        throw new IllegalStateException(("Content-Length mismatch: expected " + l.longValue() + " bytes, but received " + j + " bytes").toString());
    }

    /* JADX INFO: renamed from: h */
    public static final int m4838h(Comparable comparable, Comparable comparable2, boolean z) {
        if (comparable == null) {
            return comparable2 == null ? 0 : 1;
        }
        if (comparable2 == null) {
            return -1;
        }
        return z ? comparable2.compareTo(comparable) : comparable.compareTo(comparable2);
    }

    /* JADX INFO: renamed from: i */
    public static xe5 m4839i() {
        long[] jArr = gx7.f11914a;
        return new xe5();
    }

    /* JADX INFO: renamed from: j */
    public static final void m4840j(C0951zm c0951zm, double d, double d2, double d3, double d4, double d5, double d6, double d7, boolean z, boolean z2) {
        double d8;
        double d9;
        double d10 = d5;
        double d11 = (d7 / 180.0d) * 3.141592653589793d;
        double dCos = Math.cos(d11);
        double dSin = Math.sin(d11);
        double d12 = ((d2 * dSin) + (d * dCos)) / d10;
        double d13 = ((d2 * dCos) + ((-d) * dSin)) / d6;
        double d14 = ((d4 * dSin) + (d3 * dCos)) / d10;
        double d15 = ((d4 * dCos) + ((-d3) * dSin)) / d6;
        double d16 = d12 - d14;
        double d17 = d13 - d15;
        double d18 = (d12 + d14) / 2.0d;
        double d19 = (d13 + d15) / 2.0d;
        double d20 = (d17 * d17) + (d16 * d16);
        if (d20 != 0.0d) {
            double d21 = (1.0d / d20) - 0.25d;
            if (d21 < 0.0d) {
                double dSqrt = (float) (Math.sqrt(d20) / 1.99999d);
                m4840j(c0951zm, d, d2, d3, d4, d10 * dSqrt, d6 * dSqrt, d7, z, z2);
                return;
            }
            double dSqrt2 = Math.sqrt(d21);
            double d22 = d16 * dSqrt2;
            double d23 = dSqrt2 * d17;
            if (z == z2) {
                d8 = d18 - d23;
                d9 = d19 + d22;
            } else {
                d8 = d18 + d23;
                d9 = d19 - d22;
            }
            double dAtan2 = Math.atan2(d13 - d9, d12 - d8);
            double dAtan3 = Math.atan2(d15 - d9, d14 - d8) - dAtan2;
            if (z2 != (dAtan3 >= 0.0d)) {
                dAtan3 = dAtan3 > 0.0d ? dAtan3 - 6.283185307179586d : dAtan3 + 6.283185307179586d;
            }
            double d24 = d8 * d10;
            double d25 = d9 * d6;
            double d26 = (d24 * dCos) - (d25 * dSin);
            double d27 = (d25 * dCos) + (d24 * dSin);
            int iCeil = (int) Math.ceil(Math.abs((dAtan3 * 4.0d) / 3.141592653589793d));
            double dCos2 = Math.cos(d11);
            double dSin2 = Math.sin(d11);
            double dCos3 = Math.cos(dAtan2);
            double dSin3 = Math.sin(dAtan2);
            double d28 = -d10;
            double d29 = d28 * dCos2;
            double d30 = d6 * dSin2;
            double d31 = (d29 * dSin3) - (d30 * dCos3);
            double d32 = d28 * dSin2;
            double d33 = d6 * dCos2;
            double d34 = (dCos3 * d33) + (dSin3 * d32);
            double d35 = dAtan3 / ((double) iCeil);
            double d36 = dAtan2;
            double d37 = d31;
            int i = 0;
            double d38 = d34;
            double d39 = d2;
            while (i < iCeil) {
                double d40 = d36 + d35;
                double dSin4 = Math.sin(d40);
                double dCos4 = Math.cos(d40);
                int i2 = iCeil;
                double d41 = (((d10 * dCos2) * dCos4) + d26) - (d30 * dSin4);
                double d42 = (d33 * dSin4) + (d10 * dSin2 * dCos4) + d27;
                double d43 = (d29 * dSin4) - (d30 * dCos4);
                double d44 = (dCos4 * d33) + (dSin4 * d32);
                double d45 = d40 - d36;
                double dTan = Math.tan(d45 / 2.0d);
                double dSqrt3 = ((Math.sqrt(((dTan * 3.0d) * dTan) + 4.0d) - 1.0d) * Math.sin(d45)) / 3.0d;
                c0951zm.m13053e((float) ((d37 * dSqrt3) + d), (float) ((d38 * dSqrt3) + d39), (float) (d41 - (dSqrt3 * d43)), (float) (d42 - (dSqrt3 * d44)), (float) d41, (float) d42);
                d35 = d35;
                d = d41;
                i++;
                d32 = d32;
                dSin2 = dSin2;
                d26 = d26;
                d36 = d40;
                d38 = d44;
                d37 = d43;
                iCeil = i2;
                d39 = d42;
                d10 = d5;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public static final float m4841k(float f) {
        float fIntBitsToFloat = Float.intBitsToFloat(((int) ((((long) Float.floatToRawIntBits(f)) & 8589934591L) / 3)) + 709952852);
        float f2 = fIntBitsToFloat - ((fIntBitsToFloat - (f / (fIntBitsToFloat * fIntBitsToFloat))) * 0.33333334f);
        return f2 - ((f2 - (f / (f2 * f2))) * 0.33333334f);
    }

    /* JADX INFO: renamed from: l */
    public static final boolean m4842l(KeyEvent keyEvent) {
        return keyEvent.getAction() == 0 && !Character.isISOControl(keyEvent.getUnicodeChar());
    }

    /* JADX INFO: renamed from: m */
    public static final float m4843m(float f, float f2, float f3) {
        return (f3 * f2) + ((1.0f - f3) * f);
    }

    /* JADX INFO: renamed from: n */
    public static final int m4844n(float f, int i, int i2) {
        return i + ((int) Math.round(((double) (i2 - i)) * ((double) f)));
    }

    /* JADX INFO: renamed from: o */
    public static LinkedHashSet m4845o(Set set, Object obj) {
        set.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet(s05.m9521t(set.size()));
        boolean z = false;
        for (Object obj2 : set) {
            boolean z2 = true;
            if (!z && z14.m12812k(obj2, obj)) {
                z = true;
                z2 = false;
            }
            if (z2) {
                linkedHashSet.add(obj2);
            }
        }
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: p */
    public static Set m4846p(Set set, Iterable iterable) {
        set.getClass();
        iterable.getClass();
        Collection<?> collectionM12040T0 = iterable instanceof Collection ? (Collection) iterable : xb1.m12040T0(iterable);
        if (collectionM12040T0.isEmpty()) {
            return xb1.m12046Y0(set);
        }
        if (!(collectionM12040T0 instanceof Set)) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(set);
            linkedHashSet.removeAll(collectionM12040T0);
            return linkedHashSet;
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        for (Object obj : set) {
            if (!((Set) collectionM12040T0).contains(obj)) {
                linkedHashSet2.add(obj);
            }
        }
        return linkedHashSet2;
    }

    /* JADX INFO: renamed from: q */
    public static ky5 m4847q(Object obj) {
        return new ky5(obj, fv7.f10100e0);
    }

    /* JADX INFO: renamed from: r */
    public static LinkedHashSet m4848r(Set set, Iterable iterable) {
        int size;
        set.getClass();
        iterable.getClass();
        Integer numValueOf = iterable instanceof Collection ? Integer.valueOf(((Collection) iterable).size()) : null;
        if (numValueOf != null) {
            size = set.size() + numValueOf.intValue();
        } else {
            size = set.size() << 1;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(s05.m9521t(size));
        linkedHashSet.addAll(set);
        xb1.m12045Y(linkedHashSet, iterable);
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: s */
    public static LinkedHashSet m4849s(Set set, Object obj) {
        set.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet(s05.m9521t(set.size() + 1));
        linkedHashSet.addAll(set);
        linkedHashSet.add(obj);
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: t */
    public static final o82 m4850t() {
        return new o82(false, false, false, false, 229);
    }

    /* JADX INFO: renamed from: u */
    public static final ef5 m4851u(Object obj, k93 k93Var) {
        Object objM6051Q = k93Var.m6051Q();
        if (objM6051Q == ti1.f33974a) {
            objM6051Q = m4847q(obj);
            k93Var.m6083l0(objM6051Q);
        }
        ef5 ef5Var = (ef5) objM6051Q;
        ef5Var.setValue(obj);
        return ef5Var;
    }

    /* JADX INFO: renamed from: v */
    public static final boolean m4852v(xe5 xe5Var, Object obj, Object obj2) {
        Object objM12116g = xe5Var.m12116g(obj);
        if (objM12116g == null) {
            return false;
        }
        if (!(objM12116g instanceof ye5)) {
            if (!objM12116g.equals(obj2)) {
                return false;
            }
            xe5Var.m12120k(obj);
            return true;
        }
        ye5 ye5Var = (ye5) objM12116g;
        boolean zM12621l = ye5Var.m12621l(obj2);
        if (zM12621l && ye5Var.m12616g()) {
            xe5Var.m12120k(obj);
        }
        return zM12621l;
    }

    /* JADX INFO: renamed from: w */
    public static final void m4853w(xe5 xe5Var, Object obj) {
        boolean zM12616g;
        long[] jArr = xe5Var.f40200a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        Object obj2 = xe5Var.f40201b[i4];
                        Object obj3 = xe5Var.f40202c[i4];
                        if (obj3 instanceof ye5) {
                            ye5 ye5Var = (ye5) obj3;
                            ye5Var.m12621l(obj);
                            zM12616g = ye5Var.m12616g();
                        } else {
                            zM12616g = obj3 == obj;
                        }
                        if (zM12616g) {
                            xe5Var.m12121l(i4);
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public static final String m4854x(uk5 uk5Var, String str) {
        if (z14.m12812k(uk5Var, qk5.f28926i)) {
            return jd4.m5641b(mc4.f21332I8, new Object[0]);
        }
        return z14.m12812k(uk5Var, sk5.f32500i) ? jd4.m5641b(mc4.f21975yc, new Object[0]) : str;
    }

    /* JADX INFO: renamed from: y */
    public static Set m4855y(Object obj) {
        Set setSingleton = Collections.singleton(obj);
        setSingleton.getClass();
        return setSingleton;
    }

    /* JADX INFO: renamed from: z */
    public static final Long m4856z(String str) {
        Long lM10763a0;
        String string = nl8.m7639L0(str).toString();
        Long lM10764b0 = ul8.m10764b0(string);
        if (lM10764b0 != null) {
            long jLongValue = lM10764b0.longValue();
            Long lValueOf = Long.valueOf(jLongValue);
            if (jLongValue >= 0) {
                return lValueOf;
            }
            return null;
        }
        int iM7651m0 = nl8.m7651m0(string, ':', 0, 6);
        if (iM7651m0 <= 0 || iM7651m0 != nl8.m7657s0(string, ':', 0, 6) || (lM10763a0 = ul8.m10763a0(10, string.substring(0, iM7651m0))) == null) {
            return null;
        }
        long jLongValue2 = lM10763a0.longValue();
        Long lM10763a1 = ul8.m10763a0(10, string.substring(iM7651m0 + 1));
        if (lM10763a1 == null) {
            return null;
        }
        long jLongValue3 = lM10763a1.longValue();
        if (jLongValue2 < 0 || 0 > jLongValue3 || jLongValue3 >= 60 || jLongValue2 > (Long.MAX_VALUE - jLongValue3) / 60) {
            return null;
        }
        return Long.valueOf((jLongValue2 * 60) + jLongValue3);
    }
}

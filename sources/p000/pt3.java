package p000;

import android.view.textclassifier.TextClassification;
import com.skiy.lane.MainActivity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pt3 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f27850i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f27851j;

    public /* synthetic */ pt3(od3 od3Var, InterfaceC0927yz interfaceC0927yz) {
        this.f27850i = (byte) 6;
        this.f27851j = interfaceC0927yz;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0219 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:107:0x021b  */
    /* JADX WARN: Code duplicated, block: B:110:0x0222  */
    /* JADX WARN: Code duplicated, block: B:239:0x0537 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:240:0x0539 A[Catch: all -> 0x055a, LOOP:9: B:230:0x050d->B:240:0x0539, LOOP_END, TryCatch #1 {, blocks: (B:227:0x04f8, B:230:0x050d, B:232:0x0519, B:234:0x0523, B:236:0x0529, B:237:0x0531, B:240:0x0539, B:241:0x053c, B:243:0x0542, B:245:0x0548), top: B:366:0x04f8 }] */
    /* JADX WARN: Code duplicated, block: B:377:0x0128 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:405:0x053c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0123 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x0125 A[LOOP:2: B:43:0x00ef->B:56:0x0125, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:88:0x01bb  */
    /* JADX WARN: Instruction removed from duplicated block: B:110:0x0222, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        String strM2880a;
        dl8 dl8Var;
        lv7 lv7Var;
        char c;
        char c2;
        Object objM12073x0;
        char c3 = 7;
        s61 s61VarM8059y = null;
        u71Var = null;
        u71Var = null;
        u71Var = null;
        u71 u71Var = null;
        p34 p34Var = null;
        z = false;
        z = false;
        boolean z = false;
        switch (this.f27850i) {
            case 0:
                pv3 pv3Var = (pv3) this.f27851j;
                k93 k93Var = (k93) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (k93Var.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                    lb5 lb5Var = lb5.f19503i;
                    xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var, 0);
                    int iHashCode = Long.hashCode(k93Var.f17470T);
                    n16 n16VarM6082l = k93Var.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, lb5Var);
                    ni1.f23866d.getClass();
                    dc4 dc4Var = te4.f33812a0;
                    k93Var.m6071f0();
                    if (k93Var.f17469S) {
                        k93Var.m6080k(dc4Var);
                    } else {
                        k93Var.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var, xc1VarM11457a);
                    tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
                    tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
                    tt4.m10369D(k93Var);
                    tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
                    if (pv3Var.f27938t || pv3Var.f27939u != null) {
                        k93Var.m6065c0(-1836378500);
                        strM2880a = ec4.m2880a((dl8) tk8.f34284i0.getValue(), new Object[0], k93Var);
                        k93Var.m6090p(false);
                    } else if (pv3Var.m8513b()) {
                        k93Var.m6065c0(-1836374148);
                        strM2880a = ec4.m2880a((dl8) tk8.f34286j0.getValue(), new Object[0], k93Var);
                        k93Var.m6090p(false);
                    } else {
                        k93Var.m6065c0(-1836370821);
                        strM2880a = ec4.m2880a((dl8) tk8.f34288k0.getValue(), new Object[0], k93Var);
                        k93Var.m6090p(false);
                    }
                    pw8.m8565b(strM2880a, null, nv3.f24433a, 0L, null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 0, 0, 262010);
                    String str = pv3Var.f27925g;
                    if (str == null) {
                        k93Var.m6065c0(-1092731440);
                        k93Var.m6090p(false);
                    } else {
                        tc5.m10179v(k93Var, -1092731439, lb5Var, 12.0f, k93Var);
                        pw8.m8565b(str, null, jo7.m5801h(4294091426L), 0L, null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 384, 0, 262010);
                        k93Var.m6090p(false);
                    }
                    k93Var.m6090p(true);
                } else {
                    k93Var.m6056W();
                }
                return dc9.f5870a;
            case 1:
                ((Integer) obj2).getClass();
                kg3.m6289l((h46) this.f27851j, (k93) obj, i15.m4828F(1));
                return dc9.f5870a;
            case 2:
                ((Integer) obj2).getClass();
                kv3.m6400a((jv3) this.f27851j, (k93) obj, i15.m4828F(1));
                return dc9.f5870a;
            case 3:
                uk5 uk5Var = (uk5) this.f27851j;
                k93 k93Var2 = (k93) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (k93Var2.m6053T(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    lx0 lx0Var = fv7.f10115t;
                    C0964zz c0964zz = new C0964zz(12.0f, true, new fr2((byte) 3));
                    lb5 lb5Var2 = lb5.f19503i;
                    cu7 cu7VarM628a = au7.m628a(c0964zz, lx0Var, k93Var2, 54);
                    int iHashCode2 = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l2 = k93Var2.m6082l();
                    ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, lb5Var2);
                    ni1.f23866d.getClass();
                    dc4 dc4Var2 = te4.f33812a0;
                    k93Var2.m6071f0();
                    if (k93Var2.f17469S) {
                        k93Var2.m6080k(dc4Var2);
                    } else {
                        k93Var2.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var2, cu7VarM628a);
                    tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l2);
                    tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode2));
                    tt4.m10369D(k93Var2);
                    tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P2);
                    if (uk5Var == null) {
                        k93Var2.m6065c0(1154961933);
                        la7.m6675a(ob8.m7970n(lb5Var2, 20.0f), bc1.f2451e, 2.0f, 0L, 0, 0.0f, k93Var2, 438, 56);
                        k93Var2.m6090p(false);
                        dl8Var = (dl8) ok8.f25739J0.getValue();
                    } else {
                        k93Var2.m6065c0(1155046501);
                        k93Var2.m6090p(false);
                        dl8Var = uk5Var.equals(qk5.f28926i) ? (dl8) gk8.f11350G0.getValue() : ((uk5Var instanceof rk5) || ((uk5Var instanceof pk5) && r00.m9108q0(new Integer[]{403, 404, 410, 502}).contains(Integer.valueOf(((pk5) uk5Var).f27406i)))) ? (dl8) ok8.f25735H0.getValue() : (dl8) tj8.f34157r.getValue();
                    }
                    pw8.m8565b(ec4.m2880a(dl8Var, new Object[0], k93Var2), null, bc1.f2451e, 0L, null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var2, 384, 0, 262010);
                    k93Var2.m6090p(true);
                } else {
                    k93Var2.m6056W();
                }
                return dc9.f5870a;
            case 4:
                ((Integer) obj2).getClass();
                ((cy3) this.f27851j).m2163a(i15.m4828F(1), (k93) obj);
                return dc9.f5870a;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                f11 f11Var = (f11) this.f27851j;
                s86 s86Var = (s86) obj;
                s86Var.getClass();
                f11Var.mo3253d(new mq2(s86Var, (r86) obj2));
                return dc9.f5870a;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                InterfaceC0927yz interfaceC0927yz = (InterfaceC0927yz) this.f27851j;
                e42 e42Var = (e42) obj;
                nl1 nl1Var = (nl1) obj2;
                if (nl1.m7603h(nl1Var.f24018a) == Integer.MAX_VALUE) {
                    vy3.m11157a("LazyVerticalGrid's width should be bound by parent.");
                }
                int iM7603h = nl1.m7603h(nl1Var.f24018a);
                int iMo849H0 = iM7603h - (e42Var.mo849H0(interfaceC0927yz.mo734a()) << 1);
                int i = iMo849H0 / 3;
                int i2 = iMo849H0 % 3;
                ArrayList arrayList = new ArrayList(3);
                int i3 = 0;
                while (i3 < 3) {
                    arrayList.add(Integer.valueOf((i3 < i2 ? 1 : 0) + i));
                    i3++;
                }
                int[] iArrM12039S0 = xb1.m12039S0(arrayList);
                int[] iArr = new int[iArrM12039S0.length];
                interfaceC0927yz.mo6875i(e42Var, iM7603h, iArrM12039S0, ce4.f4130i, iArr);
                return new d65(iArrM12039S0, iArr, (byte) 14);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                gv7 gv7Var = (gv7) obj;
                List list = (List) ((m83) this.f27851j).mo5o(gv7Var, obj2);
                int size = list.size();
                for (int i4 = 0; i4 < size; i4++) {
                    Object obj3 = list.get(i4);
                    if (obj3 != null && (lv7Var = gv7Var.f11850j) != null && !lv7Var.mo206c(obj3)) {
                        throw new IllegalArgumentException(("item at index " + i4 + " can't be saved: " + obj3).toString());
                    }
                }
                if (list.isEmpty()) {
                    return null;
                }
                return new ArrayList(list);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                ((rs8) this.f27851j).mo4310e(((nq5) obj2).f24231a);
                return dc9.f5870a;
            case 9:
                MainActivity mainActivity = (MainActivity) this.f27851j;
                k93 k93Var3 = (k93) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                int i5 = MainActivity.f4865D;
                if (k93Var3.m6053T(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    boolean zM6070f = k93Var3.m6070f(mainActivity);
                    Object objM6051Q = k93Var3.m6051Q();
                    if (zM6070f || objM6051Q == ti1.f33974a) {
                        objM6051Q = new C0616ql(mainActivity);
                        k93Var3.m6083l0(objM6051Q);
                    }
                    kf2.m6221a((C0616ql) objM6051Q, k93Var3, 8);
                } else {
                    k93Var3.m6056W();
                }
                return dc9.f5870a;
            case 10:
                ae6 ae6Var = (ae6) this.f27851j;
                String str2 = (String) obj;
                str2.getClass();
                ae6Var.f640g.setValue(str2);
                ae6Var.f641h.setValue((lx5) obj2);
                return dc9.f5870a;
            case 11:
                ta5 ta5Var = (ta5) this.f27851j;
                float fFloatValue = ((Float) obj).floatValue();
                ((Float) obj2).getClass();
                ta5Var.f33614b.m4325i(fFloatValue);
                return dc9.f5870a;
            case 12:
                ((Integer) obj2).getClass();
                ((ab5) this.f27851j).mo214a(i15.m4828F(1), (k93) obj);
                return dc9.f5870a;
            case 13:
                pd5 pd5Var = (pd5) this.f27851j;
                Set set = (Set) obj;
                ck7 ck7Var = new ck7();
                synchronized (pd5Var.f15247i) {
                    xe5 xe5Var = pd5Var.f27154j;
                    kf3 kf3Var = new kf3(set, pd5Var, ck7Var, (byte) 18);
                    o99.m7877w(1, kf3Var);
                    Object[] objArr = xe5Var.f40201b;
                    long[] jArr = xe5Var.f40200a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i6 = 0;
                        while (true) {
                            long j = jArr[i6];
                            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i7 = 8 - ((~(i6 - length)) >>> 31);
                                for (int i8 = 0; i8 < i7; i8++) {
                                    if ((j & 255) < 128) {
                                        kf3Var.mo37c(objArr[(i6 << 3) + i8]);
                                    }
                                    j >>= 8;
                                }
                                if (i7 == 8) {
                                    if (i6 != length) {
                                        i6++;
                                    }
                                }
                            } else if (i6 != length) {
                                i6++;
                            }
                        }
                    }
                    List list2 = (List) ck7Var.f4584i;
                    if (list2 != null) {
                        int size2 = list2.size();
                        for (int i9 = 0; i9 < size2; i9++) {
                            ((x38) list2.get(i9)).mo3253d(dc9.f5870a);
                        }
                    }
                }
                return dc9.f5870a;
            case 14:
                lb5 lb5Var3 = lb5.f19503i;
                pg9 pg9Var = (pg9) this.f27851j;
                k93 k93Var4 = (k93) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (!k93Var4.m6053T(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    k93Var4.m6056W();
                } else if (pg9Var instanceof lg9) {
                    k93Var4.m6065c0(1944829985);
                    la7.m6675a(ob8.m7970n(lb5Var3, 20.0f), bc1.f2451e, 2.0f, 0L, 0, 0.0f, k93Var4, 438, 56);
                    k93Var4.m6090p(false);
                } else if (pg9Var instanceof kg9) {
                    k93Var4.m6065c0(1945199195);
                    lq3.m6935a(hz0.m4781o0(), ec4.m2880a((dl8) cj8.f4424G0.getValue(), new Object[0], k93Var4), ob8.m7970n(lb5Var3, 20.0f), jo7.m5801h(4286695300L), k93Var4, 3456, 0);
                    k93Var4.m6090p(false);
                } else if ((pg9Var instanceof og9) || (pg9Var instanceof mg9)) {
                    k93Var4.m6065c0(1945655391);
                    lq3.m6935a(r00.m9058J(), ec4.m2880a((dl8) xj8.f40448a0.getValue(), new Object[0], k93Var4), ob8.m7970n(lb5Var3, 20.0f), jo7.m5801h(4293227379L), k93Var4, 3456, 0);
                    k93Var4.m6090p(false);
                } else {
                    k93Var4.m6065c0(1946016696);
                    k93Var4.m6090p(false);
                }
                return dc9.f5870a;
            case 15:
                fs6 fs6Var = (fs6) this.f27851j;
                k93 k93Var5 = (k93) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (!k93Var5.m6053T(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    k93Var5.m6056W();
                } else if (fs6Var.f9928f) {
                    k93Var5.m6065c0(-1832333681);
                    la7.m6675a(ob8.m7970n(lb5.f19503i, 20.0f), bc1.f2451e, 2.0f, 0L, 0, 0.0f, k93Var5, 438, 56);
                    k93Var5.m6090p(false);
                } else {
                    k93Var5.m6065c0(1187821851);
                    lq3.m6935a(rq4.m9399q(), null, null, 0L, k93Var5, 48, 12);
                    k93Var5.m6090p(false);
                }
                return dc9.f5870a;
            case 16:
                ((Integer) obj2).getClass();
                ((nu6) this.f27851j).mo214a(i15.m4828F(1), (k93) obj);
                return dc9.f5870a;
            case 17:
                Boolean bool = (Boolean) this.f27851j;
                k93 k93Var6 = (k93) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                if (k93Var6.m6053T(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    Boolean bool2 = Boolean.TRUE;
                    lx5 lx5VarM4698b = hr3.m4698b(z14.m12812k(bool, bool2) ? (ae2) ud2.f35484z.getValue() : (ae2) ud2.f35442A.getValue(), k93Var6, 0);
                    String strM2880a2 = ec4.m2880a((dl8) gj8.f11288s.getValue(), new Object[0], k93Var6);
                    long j2 = bc1.f2451e;
                    boolean zM12812k = z14.m12812k(bool, bool2);
                    lb5 lb5Var4 = lb5.f19503i;
                    lq3.m6936b(lx5VarM4698b, strM2880a2, zM12812k ? ob8.m7971o(lb5Var4, 16.0f, 24.0f) : ob8.m7970n(lb5Var4, 28.0f), j2, k93Var6, 3080, 0);
                } else {
                    k93Var6.m6056W();
                }
                return dc9.f5870a;
            case 18:
                ad7 ad7Var = (ad7) this.f27851j;
                t07 t07Var = (t07) obj;
                String str3 = (String) obj2;
                t07Var.getClass();
                str3.getClass();
                if (ad7Var.m250a(t07Var) && !ad7Var.f591n && z14.m12812k(ad7Var.f584g.mo240b(), str3)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 19:
                oj7 oj7Var = (oj7) this.f27851j;
                Set set2 = (Set) obj;
                synchronized (oj7Var.f25572c) {
                    if (((lj7) oj7Var.f25590u.getValue()).compareTo(lj7.f19953m) >= 0) {
                        ye5 ye5Var = oj7Var.f25577h;
                        if (set2 instanceof ix7) {
                            ye5 ye5Var2 = ((ix7) set2).f15347i;
                            Object[] objArr2 = ye5Var2.f41744b;
                            long[] jArr2 = ye5Var2.f41743a;
                            int length2 = jArr2.length - 2;
                            if (length2 >= 0) {
                                int i10 = 0;
                                while (true) {
                                    long j3 = jArr2[i10];
                                    if ((((~j3) << c3) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i11 = 8 - ((~(i10 - length2)) >>> 31);
                                        int i12 = 0;
                                        while (i12 < i11) {
                                            if ((j3 & 255) < 128) {
                                                Object obj4 = objArr2[(i10 << 3) + i12];
                                                c2 = c3;
                                                if (!(obj4 instanceof tg8) || ((tg8) obj4).m10303e(1)) {
                                                    ye5Var.m12610a(obj4);
                                                }
                                            } else {
                                                c2 = c3;
                                            }
                                            j3 >>= 8;
                                            i12++;
                                            c3 = c2;
                                        }
                                        c = c3;
                                        if (i11 == 8) {
                                        }
                                    } else {
                                        c = c3;
                                    }
                                    if (i10 != length2) {
                                        i10++;
                                        c3 = c;
                                    }
                                }
                            }
                        } else {
                            for (Object obj5 : set2) {
                                if (!(obj5 instanceof tg8) || ((tg8) obj5).m10303e(1)) {
                                    ye5Var.m12610a(obj5);
                                }
                            }
                        }
                        s61VarM8059y = oj7Var.m8059y();
                    }
                    break;
                }
                if (s61VarM8059y != null) {
                    ((t61) s61VarM8059y).mo913k(dc9.f5870a);
                }
                return dc9.f5870a;
            case 20:
                su7 su7Var = (su7) this.f27851j;
                int iIntValue7 = ((Integer) obj).intValue();
                oo1 oo1Var = (oo1) obj2;
                po1 key = oo1Var.getKey();
                oo1 oo1VarMo89O = su7Var.f32895m.mo89O(key);
                if (key == ko3.f18367w) {
                    p34 p34Var2 = (p34) oo1VarMo89O;
                    p34 parent = (p34) oo1Var;
                    while (parent != null) {
                        if (parent == p34Var2 || !(parent instanceof rx7)) {
                            p34Var = parent;
                            if (p34Var == p34Var2) {
                                throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + p34Var + ", expected child of " + p34Var2 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                            }
                            if (p34Var2 != null) {
                                iIntValue7++;
                            }
                        } else {
                            h91 h91Var = (h91) t00.f33165a.getObjectVolatile((rx7) parent, b44.f2056i);
                            parent = h91Var != null ? h91Var.getParent() : null;
                        }
                    }
                    if (p34Var == p34Var2) {
                        throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + p34Var + ", expected child of " + p34Var2 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                    }
                    if (p34Var2 != null) {
                        iIntValue7++;
                    }
                } else if (oo1Var != oo1VarMo89O) {
                    iIntValue7 = Integer.MIN_VALUE;
                } else {
                    iIntValue7++;
                }
                return Integer.valueOf(iIntValue7);
            case 21:
                ((Integer) obj2).getClass();
                c18.m1432n((f08) this.f27851j, (k93) obj, i15.m4828F(1));
                return dc9.f5870a;
            case 22:
                bk7 bk7Var = (bk7) this.f27851j;
                ((nt6) obj).m7707a();
                bk7Var.f2804i = ((nq5) obj2).f24231a;
                return dc9.f5870a;
            case 23:
                d98 d98Var = d98.f5743j;
                d98 d98Var2 = d98.f5742i;
                c98 c98Var = (c98) this.f27851j;
                i02 i02VarM4758P = hz0.m4758P(new C0578pk(nl1.m7602g(((nl1) obj2).f24018a), (x04) obj, c98Var, (byte) 7));
                int iOrdinal = ((d98) c98Var.f3936d.getValue()).ordinal();
                if (iOrdinal == 0) {
                    d98Var = d98Var2;
                } else if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        fr2.m3615n();
                        return null;
                    }
                    d98 d98Var3 = d98.f5744k;
                    if (i02VarM4758P.m4810c(d98Var3)) {
                        d98Var = d98Var3;
                    } else if (!i02VarM4758P.m4810c(d98Var)) {
                        d98Var = d98Var2;
                    }
                } else if (!i02VarM4758P.m4810c(d98Var)) {
                    d98Var = d98Var2;
                }
                return new ox5(i02VarM4758P, d98Var);
            case 24:
                da8 da8Var = (da8) this.f27851j;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                for (sq5 sq5Var : da8Var.f5785b) {
                    sq5Var.f32734a.m8344a(obj, Boolean.valueOf(zBooleanValue != z14.m12812k(sq5Var.f32734a.f27013a.mo8463k(obj), Boolean.TRUE)));
                }
                return dc9.f5870a;
            case 25:
                xa8 xa8Var = (xa8) this.f27851j;
                Set set3 = (Set) obj;
                synchronized (xa8Var.f15247i) {
                    ye5 ye5Var3 = xa8Var.f40028l;
                    if (ye5Var3 != null) {
                        Object[] objArr3 = ye5Var3.f41744b;
                        long[] jArr3 = ye5Var3.f41743a;
                        int length3 = jArr3.length - 2;
                        if (length3 >= 0) {
                            int i13 = 0;
                            while (true) {
                                long j4 = jArr3[i13];
                                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i14 = 8 - ((~(i13 - length3)) >>> 31);
                                    int i15 = 0;
                                    while (true) {
                                        if (i15 < i14) {
                                            if ((j4 & 255) >= 128 || !set3.contains(objArr3[(i13 << 3) + i15])) {
                                                j4 >>= 8;
                                                i15++;
                                            } else {
                                                u71Var = xa8Var.f40030n;
                                            }
                                        } else if (i14 == 8) {
                                            if (i13 != length3) {
                                                i13++;
                                            }
                                        }
                                    }
                                } else if (i13 != length3) {
                                    i13++;
                                }
                            }
                        }
                    } else if (xb1.m12051b0(set3, xa8Var.f40026j)) {
                        u71Var = xa8Var.f40030n;
                    }
                }
                if (u71Var != null) {
                    u71Var.mo3253d(dc9.f5870a);
                }
                return dc9.f5870a;
            case 26:
                he8 he8Var = (he8) this.f27851j;
                Set set4 = (Set) obj;
                AtomicReference atomicReference = he8Var.f12632b;
                while (true) {
                    Object obj6 = atomicReference.get();
                    if (obj6 == null) {
                        objM12073x0 = set4;
                    } else if (obj6 instanceof Set) {
                        objM12073x0 = zl5.m13005E(obj6, set4);
                    } else {
                        if (!(obj6 instanceof List)) {
                            xi1.m12178b("Unexpected notification");
                            fr2.m3617p();
                            return null;
                        }
                        objM12073x0 = xb1.m12073x0((Collection) obj6, zl5.m13004D(set4));
                    }
                    do {
                        if (atomicReference.compareAndSet(obj6, objM12073x0)) {
                            if (he8Var.m4494c()) {
                                he8Var.f12631a.mo37c(new mw7(he8Var, (byte) 8));
                            }
                            return dc9.f5870a;
                        }
                    } while (atomicReference.get() == obj6);
                }
                break;
            case 27:
                iv0 iv0Var = (iv0) this.f27851j;
                String str4 = (String) obj;
                List list3 = (List) obj2;
                str4.getClass();
                list3.getClass();
                iv0Var.mo5297j0(str4, list3);
                return dc9.f5870a;
            case 28:
                char[] cArr = (char[]) this.f27851j;
                CharSequence charSequence = (CharSequence) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                charSequence.getClass();
                int iM7653o0 = nl8.m7653o0(charSequence, cArr, iIntValue8, false);
                if (iM7653o0 >= 0) {
                    return new ox5(Integer.valueOf(iM7653o0), 1);
                }
                return null;
            default:
                TextClassification textClassification = (TextClassification) this.f27851j;
                k93 k93Var7 = (k93) obj;
                ((Integer) obj2).intValue();
                k93Var7.m6065c0(950061013);
                String strValueOf = String.valueOf(textClassification.getLabel());
                k93Var7.m6090p(false);
                return strValueOf;
        }
    }

    public /* synthetic */ pt3(Object obj, byte b) {
        this.f27850i = b;
        this.f27851j = obj;
    }

    public /* synthetic */ pt3(Object obj, int i, byte b) {
        this.f27850i = b;
        this.f27851j = obj;
    }
}

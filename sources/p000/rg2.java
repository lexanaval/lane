package p000;

import android.content.Context;
import android.os.Parcel;
import android.util.Log;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class rg2 implements hb7, InterfaceC0789v8, bt8, et6, ww2, InterfaceC0674s4, kl8, fm7 {

    /* JADX INFO: renamed from: k */
    public static final rg2 f30431k = new rg2(new rh1((byte) 2), (byte) 0);

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f30432i;

    /* JADX INFO: renamed from: j */
    public Object f30433j;

    public rg2(byte b) {
        this.f30432i = b;
        switch (b) {
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                this.f30433j = new ue8(fy5.f10223h);
                break;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                this.f30433j = new sn1();
                break;
            case 10:
                this.f30433j = new LinkedHashMap();
                break;
            case 12:
                this.f30433j = new kf5(0, new sg4[16]);
                break;
            case 14:
                break;
            case 25:
                this.f30433j = new hv4();
                break;
            default:
                this.f30433j = new ArrayList();
                break;
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m9269t(rg2 rg2Var, qg2 qg2Var, uk5 uk5Var, Long l, int i) {
        if ((i & 2) != 0) {
            uk5Var = null;
        }
        if ((i & 4) != 0) {
            l = null;
        }
        rg2Var.getClass();
        qg2Var.getClass();
        ((n83) rg2Var.f30433j).mo25g(qg2Var, uk5Var, l);
    }

    @Override // p000.kl8
    /* JADX INFO: renamed from: a */
    public final Set mo5288a() {
        return ((ll8) qu4.m8954j((cf3) this.f30433j)).mo5729a();
    }

    @Override // p000.fm7
    public final void accept(Object obj, Object obj2) {
        oz9 oz9Var = (oz9) this.f30433j;
        nz9 nz9Var = new nz9((vq8) obj2);
        e0a e0aVar = (e0a) ((pz9) obj).m1946h();
        String str = oz9Var.f26542l;
        Parcel parcelM12347k = e0aVar.m12347k();
        int i = tz9.f34915a;
        parcelM12347k.writeStrongBinder(nz9Var);
        parcelM12347k.writeString(str);
        e0aVar.m12346P(parcelM12347k, 2);
    }

    @Override // p000.ww2
    /* JADX INFO: renamed from: b */
    public final float mo3690b() {
        return 0.0f;
    }

    @Override // p000.et6
    /* JADX INFO: renamed from: c */
    public final long mo3165c(float f, float f2) {
        long jM6481b = l15.m6481b((((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L), (float[]) this.f30433j);
        return xw2.m12326a(Float.intBitsToFloat((int) (jM6481b >> 32)), Float.intBitsToFloat((int) (jM6481b & 4294967295L)));
    }

    /* JADX INFO: renamed from: d */
    public final void m9270d(te4 te4Var) {
        if (!te4Var.m10213K()) {
            sy3.m9965b("DepthSortedSet.add called on an unattached node");
        }
        ((ue8) this.f30433j).add(te4Var);
    }

    @Override // p000.ww2
    /* JADX INFO: renamed from: e */
    public final float mo3692e(float f, long j) {
        long j2 = j / 1000000;
        rw2 rw2VarM9455a = ((s00) this.f30433j).m9455a(f);
        long j3 = rw2VarM9455a.f31239c;
        return (((Math.signum(rw2VarM9455a.f31237a) * AbstractC0284hl.m4592a(j3 > 0 ? j2 / j3 : 1.0f).f11438b) * rw2VarM9455a.f31238b) / j3) * 1000.0f;
    }

    /* JADX INFO: renamed from: f */
    public final void m9271f(p91 p91Var, y73 y73Var) {
        y73Var.getClass();
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f30433j;
        if (linkedHashMap.containsKey(p91Var)) {
            bf2.m1142m("A `initializer` with the same `clazz` has already been added: ", p91Var.m8337c(), 46);
        } else {
            linkedHashMap.put(p91Var, new ik9(p91Var, y73Var));
        }
    }

    @Override // p000.InterfaceC0789v8
    /* JADX INFO: renamed from: g */
    public final void mo2117g(Object obj) {
        C0752u8 c0752u8 = (C0752u8) obj;
        w23 w23Var = (w23) this.f30433j;
        s23 s23Var = (s23) w23Var.f37992F.pollFirst();
        if (s23Var == null) {
            Log.w("FragmentManager", "No IntentSenders were started for " + this);
            return;
        }
        String str = s23Var.f31455i;
        int i = s23Var.f31456j;
        j23 j23VarM9597E = w23Var.f38005c.m9597E(str);
        if (j23VarM9597E != null) {
            j23VarM9597E.m5496o(i, c0752u8.f35264i, c0752u8.f35265j);
            return;
        }
        Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
    }

    @Override // p000.hb7
    public final Object get() {
        return new oa1((Context) ((ct7) this.f30433j).f5083j, new de7((byte) 12), new gm7((byte) 10), (byte) 20);
    }

    /* JADX INFO: renamed from: h */
    public final void m9272h(long j, long j2) {
        ((hv4) this.f30433j).m4717a(j, j2);
    }

    @Override // p000.bt8
    /* JADX INFO: renamed from: i */
    public final void mo803i(bh1 bh1Var, k93 k93Var, int i) {
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(1223689972);
        int i2 = i | (k93Var2.m6070f(this) ? 32 : 16);
        if (k93Var2.m6053T(i2 & 1, (i2 & 19) != 18)) {
            vv8 vv8Var = (vv8) this.f30433j;
            s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, lb5.f19503i);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(te4.f33812a0);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var2, s15VarM9036c);
            tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var2);
            tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
            if (vv8Var.m11142b().f37527k.length() == 0) {
                k93Var2.m6065c0(-619443014);
                pw8.m8565b(ec4.m2880a((dl8) gj8.f11291t0.getValue(), new Object[0], k93Var2), null, zy6.f44099a, qu4.m8959o(14), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(22), 0, false, 0, 0, null, null, k93Var, 24960, 48, 259946);
                k93Var2 = k93Var;
                k93Var2.m6090p(false);
            } else {
                k93Var2.m6065c0(-619275800);
                k93Var2.m6090p(false);
            }
            ml1.m7230r(6, bh1Var, k93Var2, true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new iw3(this, bh1Var, i, (byte) 20);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m9273j(String str, String str2) {
        str.getClass();
        str2.getClass();
        ((cf3) this.f30433j).m5282S0(kb1.m6163e(str, false), kb1.m6163e(str2, true));
    }

    @Override // p000.kl8
    /* JADX INFO: renamed from: j0 */
    public final void mo5297j0(String str, Iterable iterable) {
        str.getClass();
        iterable.getClass();
        cf3 cf3Var = (cf3) this.f30433j;
        String strM6163e = kb1.m6163e(str, false);
        ArrayList arrayList = new ArrayList(yb1.m12566V(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            str2.getClass();
            arrayList.add(kb1.m6163e(str2, true));
        }
        cf3Var.mo5297j0(strM6163e, arrayList);
    }

    @Override // p000.ww2
    /* JADX INFO: renamed from: k */
    public final long mo3694k(float f) {
        return ((long) (Math.exp(((s00) this.f30433j).m9456b(f) / 1.3582017421722412d) * 1000.0d)) * 1000000;
    }

    @Override // p000.ww2
    /* JADX INFO: renamed from: l */
    public final float mo3695l(float f, float f2) {
        s00 s00Var = (s00) this.f30433j;
        double dM9456b = s00Var.m9456b(f2);
        return (Math.signum(f2) * ((float) (Math.exp(1.7362676463664735d * dM9456b) * ((double) (s00Var.f31371a * s00Var.f31372b))))) + f;
    }

    @Override // p000.ww2
    /* JADX INFO: renamed from: m */
    public final float mo3696m(long j, float f, float f2) {
        long j2 = j / 1000000;
        rw2 rw2VarM9455a = ((s00) this.f30433j).m9455a(f2);
        long j3 = rw2VarM9455a.f31239c;
        return (Math.signum(rw2VarM9455a.f31237a) * rw2VarM9455a.f31238b * AbstractC0284hl.m4592a(j3 > 0 ? j2 / j3 : 1.0f).f11437a) + f;
    }

    /* JADX INFO: renamed from: n */
    public final ny3 m9274n() {
        Collection collectionValues = ((LinkedHashMap) this.f30433j).values();
        collectionValues.getClass();
        ik9[] ik9VarArr = (ik9[]) collectionValues.toArray(new ik9[0]);
        return new ny3((ik9[]) Arrays.copyOf(ik9VarArr, ik9VarArr.length));
    }

    /* JADX INFO: renamed from: o */
    public final long m9275o(long j) {
        hv4 hv4Var = (hv4) this.f30433j;
        if (wi9.m11535b(j) <= 0.0f || wi9.m11536c(j) <= 0.0f) {
            sy3.m9965b("maximumVelocity should be a positive value. You specified=".concat(wi9.m11540g(j)));
        }
        return cp4.m2029l(((yi9) hv4Var.f13376b).m12652c(wi9.m11535b(j)), ((yi9) hv4Var.f13377c).m12652c(wi9.m11536c(j)));
    }

    /* JADX INFO: renamed from: p */
    public final bf7 m9276p() {
        f92 f92VarM4460i;
        d92 d92Var = (d92) this.f30433j;
        h92 h92Var = (h92) d92Var.f5696d;
        synchronized (h92Var.f12389p) {
            d92Var.m2279a(true);
            f92VarM4460i = h92Var.m4460i(((e92) d92Var.f5694b).f7347a);
        }
        if (f92VarM4460i != null) {
            return new bf7(f92VarM4460i);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: q */
    public final Object m9277q(s58 s58Var, pn1 pn1Var) {
        nf2 nf2Var;
        boolean zM12812k;
        if (pn1Var instanceof nf2) {
            nf2Var = (nf2) pn1Var;
            int i = nf2Var.f23748o;
            if ((i & Integer.MIN_VALUE) != 0) {
                nf2Var.f23748o = i - Integer.MIN_VALUE;
            } else {
                nf2Var = new nf2(this, pn1Var);
            }
        } else {
            nf2Var = new nf2(this, pn1Var);
        }
        Object objM6767t = nf2Var.f23746m;
        int i2 = nf2Var.f23748o;
        try {
            if (i2 == 0) {
                yy4.m12769w(objM6767t);
                ex2 data = ((gv1) this.f30433j).getData();
                nf2Var.f23745l = s58Var;
                nf2Var.f23748o = 1;
                objM6767t = ld0.m6767t(data, nf2Var);
                ap1 ap1Var = ap1.f1423i;
                if (objM6767t == ap1Var) {
                    return ap1Var;
                }
            } else {
                if (i2 != 1) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                s58Var = nf2Var.f23745l;
                yy4.m12769w(objM6767t);
            }
            zM12812k = z14.m12812k(((te5) objM6767t).m10259c((fv6) s58Var.f31638m), Boolean.TRUE);
        } catch (IOException unused) {
            zM12812k = false;
        }
        return Boolean.valueOf(zM12812k);
    }

    /* JADX INFO: renamed from: r */
    public final void m9278r(C0431ll c0431ll) {
        c0431ll.getClass();
        ml1.m7233u(((sn1) this.f30433j).m9906a(c0431ll));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: s */
    public final Object m9279s(s58 s58Var, pn1 pn1Var) {
        of2 of2Var;
        Long l;
        if (pn1Var instanceof of2) {
            of2Var = (of2) pn1Var;
            int i = of2Var.f25293o;
            if ((i & Integer.MIN_VALUE) != 0) {
                of2Var.f25293o = i - Integer.MIN_VALUE;
            } else {
                of2Var = new of2(this, pn1Var);
            }
        } else {
            of2Var = new of2(this, pn1Var);
        }
        Object objM6767t = of2Var.f25291m;
        int i2 = of2Var.f25293o;
        long jLongValue = 0;
        try {
            if (i2 == 0) {
                yy4.m12769w(objM6767t);
                ex2 data = ((gv1) this.f30433j).getData();
                of2Var.f25290l = s58Var;
                of2Var.f25293o = 1;
                objM6767t = ld0.m6767t(data, of2Var);
                ap1 ap1Var = ap1.f1423i;
                if (objM6767t == ap1Var) {
                    return ap1Var;
                }
            } else {
                if (i2 != 1) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                s58Var = of2Var.f25290l;
                yy4.m12769w(objM6767t);
            }
            te5 te5Var = (te5) objM6767t;
            if (z14.m12812k(te5Var.m10259c((fv6) s58Var.f31636k), (String) s58Var.f31635j) && (l = (Long) te5Var.m10259c((fv6) s58Var.f31637l)) != null) {
                jLongValue = l.longValue();
            }
        } catch (IOException unused) {
        }
        return new Long(jLongValue);
    }

    public final String toString() {
        switch (this.f30432i) {
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return ((ue8) this.f30433j).toString();
            default:
                return super.toString();
        }
    }

    /* JADX INFO: renamed from: u */
    public final boolean m9280u(te4 te4Var) {
        if (!te4Var.m10213K()) {
            sy3.m9965b("DepthSortedSet.remove called on an unattached node");
        }
        return ((ue8) this.f30433j).remove(te4Var);
    }

    /* JADX INFO: renamed from: v */
    public final void m9281v() {
        hv4 hv4Var = (hv4) this.f30433j;
        yi9 yi9Var = (yi9) hv4Var.f13376b;
        zu1[] zu1VarArr = yi9Var.f41951d;
        r00.m9052D(0, zu1VarArr.length, null, zu1VarArr);
        yi9Var.f41952e = 0;
        yi9 yi9Var2 = (yi9) hv4Var.f13377c;
        zu1[] zu1VarArr2 = yi9Var2.f41951d;
        r00.m9052D(0, zu1VarArr2.length, null, zu1VarArr2);
        yi9Var2.f41952e = 0;
        hv4Var.f13375a = 0L;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: w */
    public final Object m9282w(s58 s58Var, long j, boolean z, pn1 pn1Var) {
        pf2 pf2Var;
        if (pn1Var instanceof pf2) {
            pf2Var = (pf2) pn1Var;
            int i = pf2Var.f27218n;
            if ((i & Integer.MIN_VALUE) != 0) {
                pf2Var.f27218n = i - Integer.MIN_VALUE;
            } else {
                pf2Var = new pf2(this, pn1Var);
            }
        } else {
            pf2Var = new pf2(this, pn1Var);
        }
        Object obj = pf2Var.f27216l;
        int i2 = pf2Var.f27218n;
        try {
            if (i2 == 0) {
                yy4.m12769w(obj);
                gv1 gv1Var = (gv1) this.f30433j;
                C0082c5 c0082c5 = new C0082c5(s58Var, z, j, null);
                pf2Var.f27218n = 1;
                Object objM3733T = fy4.m3733T(gv1Var, c0082c5, pf2Var);
                ap1 ap1Var = ap1.f1423i;
                if (objM3733T == ap1Var) {
                    return ap1Var;
                }
            } else {
                if (i2 != 1) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
            }
        } catch (IOException unused) {
        }
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: x */
    public void mo6887x() {
        ((WebSettingsBoundaryInterface) this.f30433j).setAlgorithmicDarkeningAllowed(false);
    }

    /* JADX INFO: renamed from: y */
    public void mo6888y() {
        ((WebSettingsBoundaryInterface) this.f30433j).setForceDark(0);
    }

    /* JADX INFO: renamed from: z */
    public final void m9283z(int i, Object obj, lx7 lx7Var) {
        pb1 pb1Var = (pb1) this.f30433j;
        pb1Var.m8350A(i, 3);
        lx7Var.mo7003b((AbstractC0190f1) obj, pb1Var.f27058a);
        pb1Var.m8350A(i, 4);
    }

    public rg2(e42 e42Var) {
        this.f30432i = (byte) 21;
        this.f30433j = new s00(nf8.f23762a, e42Var);
    }

    public rg2(pb1 pb1Var) {
        this.f30432i = (byte) 4;
        Charset charset = i14.f13605a;
        this.f30433j = pb1Var;
        pb1Var.f27058a = this;
    }

    public /* synthetic */ rg2(Object obj, byte b) {
        this.f30432i = b;
        this.f30433j = obj;
    }

    public rg2(fy0 fy0Var) {
        this.f30432i = (byte) 11;
        this.f30433j = new y81(fy0Var, z81.f43002a);
    }

    public rg2(int i) {
        this.f30432i = (byte) 16;
        this.f30433j = a25.m51e(new int[i]);
    }
}

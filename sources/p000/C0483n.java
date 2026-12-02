package p000;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import androidx.credentials.playservices.controllers.identityauth.HiddenActivity;
import com.google.android.filament.Renderer;
import com.google.android.filament.SwapChain;
import com.google.android.filament.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: n */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0483n implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f23060i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f23061j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f23062k;

    public /* synthetic */ C0483n(Object obj, Object obj2, byte b) {
        this.f23060i = b;
        this.f23061j = obj;
        this.f23062k = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00bf  */
    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        z51 z51Var;
        z51 z51Var2;
        Object value;
        C0739tw c0739tw;
        long jM12773a;
        Typeface typefaceMo6539f;
        byte b = this.f23060i;
        boolean z = false;
        final byte b2 = 1;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f23062k;
        Object obj3 = this.f23061j;
        switch (b) {
            case 0:
                ((ee5) obj3).m2886b((c37) obj2);
                return dc9Var;
            case 1:
                ku7 ku7Var = (ku7) obj;
                ku7Var.getClass();
                ((C0047b6) obj3).f2160b.m11391x(ku7Var, (ArrayList) obj2);
                return dc9Var;
            case 2:
                ku7 ku7Var2 = (ku7) obj;
                ku7Var2.getClass();
                ((C0047b6) obj3).f2161c.m3115c0(ku7Var2, (C0452m5) obj2);
                return dc9Var;
            case 3:
                C0537og c0537og = (C0537og) obj3;
                C0686sg c0686sg = (C0686sg) obj2;
                long j = ((zb2) obj).f43106a;
                long jM7696h = c0537og.m8003J1() ? nq5.m7696h(-1.0f, j) : nq5.m7696h(1.0f, j);
                c0686sg.m9784a(c0537og.f25329R.m10300d(Float.intBitsToFloat((int) (c0537og.f33696y == bv5.f3294i ? jM7696h & 4294967295L : jM7696h >> 32))), 0.0f);
                return dc9Var;
            case 4:
                return new ez3((d56) obj3, new C0083c6((C0322in) obj2, (byte) 5));
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                nu6 nu6Var = (nu6) obj3;
                nu6Var.setPositionProvider((qu6) obj2);
                nu6Var.m7715r();
                return new C0730tn((byte) 0);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                View view = (View) obj2;
                SwapChain swapChain = (SwapChain) obj;
                swapChain.getClass();
                Renderer renderer = ((C0471mo) obj3).f22524e;
                if (renderer == null) {
                    fr2.m3619r("Required value was null.");
                    return null;
                }
                if (renderer.m1877a(swapChain, System.nanoTime())) {
                    try {
                        renderer.m1880d(view);
                        renderer.m1878b();
                        z = true;
                    } catch (Throwable th) {
                        renderer.m1878b();
                        throw th;
                    }
                }
                return Boolean.valueOf(z);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ((te4) obj3).m10237g0(((ob5) obj).mo6714D((ob5) obj2));
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                r90 r90Var = (r90) obj2;
                s90 s90Var = (s90) obj;
                s90Var.getClass();
                int iOrdinal = ((db0) obj3).ordinal();
                if (iOrdinal == 0) {
                    return s90.m9704a(s90Var, r90Var, null, null, null, null, 30);
                }
                if (iOrdinal == 1) {
                    return s90.m9704a(s90Var, null, r90Var, null, null, null, 29);
                }
                if (iOrdinal == 2) {
                    return s90.m9704a(s90Var, null, null, r90Var, null, null, 27);
                }
                if (iOrdinal == 3) {
                    return s90.m9704a(s90Var, null, null, null, r90Var, null, 23);
                }
                fr2.m3615n();
                return null;
            case 9:
                kh0 kh0Var = (kh0) obj3;
                lh0 lh0Var = (lh0) obj2;
                gy8 gy8Var = kh0Var.f17894w;
                if (gy8Var != null) {
                    gy8Var.m4331b();
                }
                kh0Var.f17894w = null;
                ff1 ff1Var = lh0Var.f19755j;
                if (ff1Var != null) {
                    ff1Var.m889d0(dc9Var);
                }
                lh0Var.f19755j = null;
                return dc9Var;
            case 10:
                xh0 xh0Var = (xh0) obj3;
                sh1 sh1Var = (sh1) obj2;
                xh0Var.m12142a(sh1Var);
                return new f90(xh0Var, sh1Var, (byte) 1);
            case 11:
                List list = (List) obj3;
                yx0 yx0Var = (yx0) obj2;
                md2 md2Var = (md2) obj;
                for (vl0 vl0Var : gl0.f11442d) {
                    byte b3 = vl0Var.f37233a;
                    float f = vl0Var.f37234b;
                    float f2 = vl0Var.f37235c;
                    float f3 = vl0Var.f37236d;
                    float f4 = vl0Var.f37237e;
                    sx0 sx0Var = (sx0) xb1.m12061l0(b3, list);
                    if (sx0Var != null) {
                        hl0.m4594b(md2Var, sx0Var, f2, f3, f, f4, yx0Var);
                    }
                }
                return dc9Var;
            case 12:
                final bp0 bp0Var = (bp0) obj3;
                y73 y73Var = (y73) obj2;
                mi4 mi4Var = (mi4) obj;
                mi4Var.getClass();
                final byte b4 = z ? (byte) 1 : (byte) 0;
                mi4.m7188S(mi4Var, "heading", new bh1(-2091322392, true, new n83() { // from class: jp0
                    @Override // p000.n83
                    /* JADX INFO: renamed from: g */
                    public final Object mo25g(Object obj4, Object obj5, Object obj6) {
                        byte b5 = b4;
                        dc9 dc9Var2 = dc9.f5870a;
                        lb5 lb5Var = lb5.f19503i;
                        bp0 bp0Var2 = bp0Var;
                        switch (b5) {
                            case 0:
                                k93 k93Var = (k93) obj5;
                                int iIntValue = ((Integer) obj6).intValue();
                                ((pg4) obj4).getClass();
                                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    k93Var.m6056W();
                                } else {
                                    qp0.m8826d(ec4.m2880a(bp0Var2.f3058a, new Object[0], k93Var), ni0.m7533T(ni0.m7531R(lb5Var, 22.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 22.0f, 7), qu4.m8959o(22), qu4.m8959o(32), k93Var, 3504, 0);
                                }
                                break;
                            default:
                                k93 k93Var2 = (k93) obj5;
                                int iIntValue2 = ((Integer) obj6).intValue();
                                ((pg4) obj4).getClass();
                                if (!k93Var2.m6053T(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                    k93Var2.m6056W();
                                } else {
                                    qp0.m8828f(bp0Var2.f3060c, ni0.m7533T(ni0.m7531R(lb5Var, 22.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 24.0f, 7), k93Var2, 48, 0);
                                }
                                break;
                        }
                        return dc9Var2;
                    }
                }), 2);
                if (!bp0Var.f3060c.isEmpty()) {
                    mi4.m7188S(mi4Var, "introduction", new bh1(-1420816147, true, new n83() { // from class: jp0
                        @Override // p000.n83
                        /* JADX INFO: renamed from: g */
                        public final Object mo25g(Object obj4, Object obj5, Object obj6) {
                            byte b5 = b2;
                            dc9 dc9Var2 = dc9.f5870a;
                            lb5 lb5Var = lb5.f19503i;
                            bp0 bp0Var2 = bp0Var;
                            switch (b5) {
                                case 0:
                                    k93 k93Var = (k93) obj5;
                                    int iIntValue = ((Integer) obj6).intValue();
                                    ((pg4) obj4).getClass();
                                    if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
                                        k93Var.m6056W();
                                    } else {
                                        qp0.m8826d(ec4.m2880a(bp0Var2.f3058a, new Object[0], k93Var), ni0.m7533T(ni0.m7531R(lb5Var, 22.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 22.0f, 7), qu4.m8959o(22), qu4.m8959o(32), k93Var, 3504, 0);
                                    }
                                    break;
                                default:
                                    k93 k93Var2 = (k93) obj5;
                                    int iIntValue2 = ((Integer) obj6).intValue();
                                    ((pg4) obj4).getClass();
                                    if (!k93Var2.m6053T(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                        k93Var2.m6056W();
                                    } else {
                                        qp0.m8828f(bp0Var2.f3060c, ni0.m7533T(ni0.m7531R(lb5Var, 22.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 24.0f, 7), k93Var2, 48, 0);
                                    }
                                    break;
                            }
                            return dc9Var2;
                        }
                    }), 2);
                }
                List list2 = bp0Var.f3061d;
                mi4Var.m7191T(list2.size(), new C0236ga(new hm0((byte) 2), list2, (byte) 16), new C0791va(list2, (byte) 12), new bh1(2039820996, true, new pp0(list2, bp0Var, (byte) 0)));
                sp0 sp0Var = bp0Var.f3062e;
                if (sp0Var != null) {
                    mi4.m7188S(mi4Var, "next-topic", new bh1(234213527, true, new C0821w3(y73Var, sp0Var, (byte) 8)), 2);
                }
                return dc9Var;
            case 13:
                qn4 qn4Var = (qn4) obj3;
                ((x92) obj).getClass();
                ChoreographerFrameCallbackC0539oi choreographerFrameCallbackC0539oi = (ChoreographerFrameCallbackC0539oi) ((ef5) obj2).getValue();
                dr0 dr0Var = new dr0(choreographerFrameCallbackC0539oi, qn4Var, (byte) 0);
                qn4Var.m8800a(dr0Var);
                if (choreographerFrameCallbackC0539oi != null) {
                    choreographerFrameCallbackC0539oi.m8028n(qn4Var.f29073h.compareTo(en4.f8027m) >= 0);
                }
                return new C0882xr(qn4Var, dr0Var, choreographerFrameCallbackC0539oi, (byte) 1);
            case 14:
                k36.m6001n((k36) obj, (l36) obj3, 0, 0, ((by0) obj2).f3426w, 4);
                return dc9Var;
            case 15:
                o01 o01Var = (o01) obj2;
                ve4 ve4Var = (ve4) obj;
                ve4Var.m11009a();
                md2.m7153t(ve4Var, (C0951zm) obj3, o01Var, 0.0f, null, null, 0, 60);
                return dc9Var;
            case 16:
                ve4 ve4Var2 = (ve4) obj;
                ve4Var2.m11009a();
                md2.m7153t(ve4Var2, ((hv5) obj3).f13378b, (o01) obj2, 0.0f, null, null, 0, 60);
                return dc9Var;
            case 17:
                ((kf5) ((vk1) obj3).f37208i).m6256j((gm1) obj2);
                return dc9Var;
            case 18:
                C0133dh c0133dh = (C0133dh) obj3;
                b0a b0aVar = (b0a) obj2;
                mg8 mg8Var = c0133dh.f6152b;
                do {
                    z51Var = (z51) mg8Var.getValue();
                    if (z51Var.f42917a == b0aVar) {
                        z51Var2 = new z51(z51Var.f42918b + 1, 1);
                    }
                    return dc9Var;
                } while (!mg8Var.m7179k(z51Var, z51Var2));
                oa1 oa1Var = c0133dh.f6151a;
                mg8 mg8Var2 = (mg8) oa1Var.f25077k;
                do {
                    value = mg8Var2.getValue();
                    c0739tw = (C0739tw) value;
                    long j2 = c0739tw.f34752c;
                    long j3 = z51Var2.f42918b;
                    if (j3 > j2) {
                        c0739tw = new C0739tw((Object) null, j3, c0739tw.f34753d + 1, 3);
                    }
                } while (!mg8Var2.m7179k(value, c0739tw));
                oa1Var.m7898O(c0739tw);
                return dc9Var;
            case 19:
                ox5 ox5Var = (ox5) obj3;
                ak7 ak7Var = (ak7) obj2;
                ((Long) obj).getClass();
                long jM10982b = vb5.m10982b();
                do {
                    List list3 = (List) ox5Var.f26457j;
                    int i = ak7Var.f987i;
                    ak7Var.f987i = i + 1;
                    ((w73) list3.get(i)).mo240b();
                    if (ak7Var.f987i < ((List) ox5Var.f26457j).size()) {
                        jM12773a = yy8.m12773a(jM10982b);
                        C0769up c0769up = re2.f30351j;
                    }
                    return dc9Var;
                } while (re2.m9264j(jM12773a, ve2.MICROSECONDS) < 1500);
                return dc9Var;
            case 20:
                sj4 sj4Var = (sj4) obj3;
                o01 o01Var2 = (o01) obj2;
                ve4 ve4Var3 = (ve4) obj;
                ve4Var3.m11009a();
                if (((Boolean) sj4Var.f32465s.getValue()).booleanValue() || ((Boolean) sj4Var.f32466t.getValue()).booleanValue()) {
                    md2.m7144Q0(ve4Var3, o01Var2, 0L, 0L, 0.0f, null, null, 0, 126);
                }
                return dc9Var;
            case 21:
                ((x92) obj).getClass();
                return new f90((ef5) obj3, (eq1) obj2, (byte) 2);
            case 22:
                CancellationSignal cancellationSignal = (CancellationSignal) obj3;
                qr1 qr1Var = (qr1) obj2;
                Context context = qr1Var.f29247c;
                gx0 gx0Var = (gx0) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!as1.m580a(cancellationSignal)) {
                    Intent intent = new Intent(context, (Class<?>) HiddenActivity.class);
                    rr1.m9413a(qr1Var.f29251g, intent, "BEGIN_SIGN_IN");
                    intent.putExtra("EXTRA_FLOW_PENDING_INTENT", gx0Var.f11895i);
                    try {
                        context.startActivity(intent);
                    } catch (Exception unused) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!as1.m580a(cancellationSignal)) {
                            qr1Var.m8877d().execute(new RunnableC0001a0(qr1Var, (byte) 11));
                        }
                    }
                    break;
                }
                return dc9Var;
            case 23:
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj3;
                vr1 vr1Var = (vr1) obj2;
                Context context2 = vr1Var.f37473c;
                PendingIntent pendingIntent = (PendingIntent) obj;
                pendingIntent.getClass();
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!as1.m580a(cancellationSignal2)) {
                    Intent intent2 = new Intent(context2, (Class<?>) HiddenActivity.class);
                    rr1.m9413a(vr1Var.f37477g, intent2, "SIGN_IN_INTENT");
                    intent2.putExtra("EXTRA_FLOW_PENDING_INTENT", pendingIntent);
                    try {
                        context2.startActivity(intent2);
                    } catch (Exception unused2) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!as1.m580a(cancellationSignal2)) {
                            vr1Var.m11099d().execute(new RunnableC0001a0(vr1Var, (byte) 12));
                        }
                    }
                    break;
                }
                return dc9Var;
            case 24:
                qt8 qt8Var = (qt8) obj2;
                if (((Boolean) ((es8) obj3).mo37c((lb2) obj)).booleanValue()) {
                    return qt8Var;
                }
                return null;
            case 25:
                jg8 jg8Var = (jg8) obj2;
                ar7 ar7Var = (ar7) obj;
                ar7Var.getClass();
                ar7Var.m562c(((Boolean) ((ef5) obj3).getValue()).booleanValue() ? ((Number) jg8Var.getValue()).floatValue() : 1.0f);
                return dc9Var;
            case 26:
                ((ee5) obj3).m2886b((a14) obj2);
                return dc9Var;
            case 27:
                n03 n03Var = (n03) obj3;
                aa9 aa9Var = (aa9) obj2;
                da9 da9VarM9122a = n03Var.f23078d.m9122a(aa9Var, n03Var.f23075a, (y73) obj, n03Var.f23080f);
                if (da9VarM9122a == null) {
                    l56 l56Var = (l56) n03Var.f23079e.f16407j;
                    k03 k03Var = aa9Var.f440a;
                    int i2 = aa9Var.f442c;
                    p13 p13Var = aa9Var.f441b;
                    if (k03Var == null || (k03Var instanceof o02)) {
                        typefaceMo6539f = l56Var.mo6539f(p13Var, i2);
                    } else if (k03Var instanceof x93) {
                        typefaceMo6539f = l56Var.mo6540k((x93) k03Var, p13Var, i2);
                    } else {
                        if (k03Var instanceof rr4) {
                            typefaceMo6539f = (Typeface) ((rr4) k03Var).f31055n.f30433j;
                        } else {
                            da9VarM9122a = null;
                        }
                        if (da9VarM9122a == null) {
                            fr2.m3619r("Could not load font");
                            return null;
                        }
                    }
                    da9VarM9122a = new ca9(typefaceMo6539f, true);
                    if (da9VarM9122a == null) {
                        fr2.m3619r("Could not load font");
                        return null;
                    }
                }
                return da9VarM9122a;
            case 28:
                be4 be4Var = (be4) obj3;
                ef5 ef5Var = (ef5) obj2;
                be4 be4Var2 = (be4) obj;
                be4Var2.getClass();
                if (be4Var.mo639g() && ((int) (be4Var2.mo642k() >> 32)) > 0 && ((int) (be4Var2.mo642k() & 4294967295L)) > 0) {
                    ef5Var.setValue(hz0.m4762T(dz0.m2649d0(be4Var.mo632J(be4Var2, 0L)), be4Var2.mo642k()));
                }
                return dc9Var;
            default:
                l86 l86Var = (l86) obj2;
                int iIntValue = ((Integer) obj).intValue();
                ((hh6) obj3).m4529b((sa6) l86Var.f19399y.f32186i.getValue(), iIntValue);
                l86Var.m6664v0(iIntValue);
                return dc9Var;
        }
    }
}

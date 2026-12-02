package p000;

import android.content.Context;
import android.view.inputmethod.InputConnection;
import com.skiy.lane.LaneApp;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Element;
import org.xml.sax.InputSource;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mi3 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f22270i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f22271j;

    public /* synthetic */ mi3(C0143ds c0143ds, sd9 sd9Var) {
        this.f22270i = (byte) 27;
        this.f22271j = sd9Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        r48 r48Var;
        cg4 cg4Var;
        byte b = this.f22270i;
        float f = 0.0f;
        cg4 cg4Var2 = null;
        int i = 0;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f22271j;
        switch (b) {
            case 0:
                o38 o38Var = (o38) obj;
                o38Var.getClass();
                m38.m7089g(o38Var, ((rg3) obj2).f30436c);
                return dc9Var;
            case 1:
                return (Integer) ((vg3) obj2).f37017a.get(((si4) obj).f32354k);
            case 2:
                xj7 xj7Var = (xj7) obj2;
                if (!((rk3) obj).f30678y) {
                    return l89.f19405i;
                }
                xj7Var.f40405i = false;
                return l89.f19407k;
            case 3:
                ir5 ir5Var = (ir5) obj2;
                Throwable th = (Throwable) obj;
                if (tm3.f34379k.decrementAndGet(ir5Var) <= 0) {
                    if (th == null) {
                        ir5Var.close();
                    } else {
                        CancellationException cancellationExceptionM2807a = th instanceof CancellationException ? (CancellationException) th : null;
                        if (cancellationExceptionM2807a == null) {
                            cancellationExceptionM2807a = e72.m2807a("Client scope is canceled", th);
                        }
                        iz1.m5366m(ir5Var, cancellationExceptionM2807a);
                    }
                }
                return dc9Var;
            case 4:
                zm3 zm3Var = (zm3) obj2;
                km3 km3Var = (km3) obj;
                km3Var.getClass();
                xj1 xj1Var = (xj1) km3Var.f18271p.m12201a(an3.f1092a, new zh3((byte) 2));
                Object obj3 = km3Var.f18273r.f27496b.get(zm3Var.getKey());
                obj3.getClass();
                Object objMo6321n = zm3Var.mo6321n((y73) obj3);
                zm3Var.mo6320h(objMo6321n, km3Var);
                xj1Var.m12205e(zm3Var.getKey(), objMo6321n);
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                km3 km3Var2 = (km3) obj2;
                if (((Throwable) obj) != null) {
                    km3Var2.f18272q.m9278r(o99.f25043e);
                }
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                co8 co8Var = (co8) obj2;
                Throwable th2 = (Throwable) obj;
                qt4 qt4Var = jo3.f16511a;
                if (th2 != null) {
                    qt4Var.mo7288h("Cancelling request because engine Job failed with error: " + th2);
                    co8Var.mo895i(e72.m2807a("Engine failed", th2));
                } else {
                    qt4Var.mo7288h("Cancelling request because engine Job completed");
                    co8Var.m9145q0();
                }
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ((z92) obj2).mo1627a();
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                ((xf8) obj2).mo895i(null);
                return dc9Var;
            case 9:
                e42 e42Var = (e42) obj2;
                byte[] bArr = (byte[]) obj;
                bArr.getClass();
                DocumentBuilderFactory documentBuilderFactoryNewInstance = DocumentBuilderFactory.newInstance();
                documentBuilderFactoryNewInstance.setNamespaceAware(true);
                Element documentElement = documentBuilderFactoryNewInstance.newDocumentBuilder().parse(new InputSource(new ByteArrayInputStream(bArr))).getDocumentElement();
                documentElement.getClass();
                nm2 nm2Var = new nm2(documentElement);
                e42Var.getClass();
                rg2 rg2Var = new rg2((byte) 3);
                float fM6116E = ka5.m6116E(ka5.m6136f(nm2Var, "width"), e42Var);
                float fM6116E2 = ka5.m6116E(ka5.m6136f(nm2Var, "height"), e42Var);
                String strM6136f = ka5.m6136f(nm2Var, "viewportWidth");
                float f2 = strM6136f != null ? Float.parseFloat(strM6136f) : 0.0f;
                String strM6136f2 = ka5.m6136f(nm2Var, "viewportHeight");
                or3 or3Var = new or3(null, fM6116E, fM6116E2, f2, strM6136f2 != null ? Float.parseFloat(strM6136f2) : 0.0f, 0L, 0, z14.m12812k(ka5.m6136f(nm2Var, "autoMirrored"), "true"), 97);
                ka5.m6119H(nm2Var, or3Var, rg2Var);
                return new sq3(or3Var.m8125e());
            case 10:
                fj5 fj5Var = (fj5) obj;
                fj5Var.getClass();
                fj5Var.m3545a(((bi5) obj2).f2691j.f28868j.f29492a);
                fj5Var.f9512e = true;
                fj5Var.f9513f = false;
                fj5Var.f9509b = true;
                return dc9Var;
            case 11:
                lw3 lw3Var = (lw3) obj2;
                o38 o38Var2 = (o38) obj;
                o38Var2.getClass();
                if (lw3Var == lw3.f20477i || lw3Var == lw3.f20479k) {
                    m38.m7100r(o38Var2, jd4.m5641b(mc4.f21226B7, new Object[0]));
                }
                return dc9Var;
            case 12:
                ((x92) obj).getClass();
                return new C0198f9((t42) obj2, (byte) 14);
            case 13:
                ez3 ez3Var = (ez3) obj2;
                qo5 qo5Var = (qo5) obj;
                InputConnection inputConnection = qo5Var.f29132b;
                if (inputConnection != null) {
                    inputConnection.closeConnection();
                    qo5Var.f29132b = null;
                }
                kf5 kf5Var = ez3Var.f8615d;
                Object[] objArr = kf5Var.f17776i;
                int i2 = kf5Var.f17778k;
                while (true) {
                    if (i >= i2) {
                        i = -1;
                    } else if (!z14.m12812k((hl9) objArr[i], qo5Var)) {
                        i++;
                    }
                }
                if (i >= 0) {
                    kf5Var.m6257k(i);
                }
                if (kf5Var.f17778k == 0) {
                    ez3Var.f8613b.mo240b();
                }
                return dc9Var;
            case 14:
                c82 c82Var = (c82) obj2;
                s62 s62Var = (s62) obj;
                s62Var.getClass();
                c82Var.m1614n(s62Var, (u62) c82Var.f3847c.mo240b());
                return dc9Var;
            case 15:
                LaneApp laneApp = (LaneApp) obj2;
                b84 b84Var = (b84) obj;
                int i3 = LaneApp.f4863j;
                b84Var.getClass();
                dc1 dc1Var = b84Var.f2259a;
                C0285hm c0285hm = new C0285hm((byte) 0);
                yj4 yj4Var = yj4.f41964j;
                c0285hm.f15247i = yj4Var;
                dc1Var.f5823i = c0285hm;
                if (yj4Var.compareTo(yj4Var) <= 0) {
                    iv0 iv0Var = (iv0) dc1Var.f5823i;
                    iv0Var.getClass();
                    iv0Var.m5302n1(yj4Var, "[init] declare Android Context");
                }
                d84 d84Var = new d84(laneApp, (byte) 0);
                ub5 ub5Var = new ub5();
                d84Var.mo37c(ub5Var);
                dc1Var.m2328z(zl5.m13004D(ub5Var));
                ub5 ub5Var2 = new ub5();
                int i4 = LaneApp.f4863j;
                ub5Var2.m10670a(new ta8(new ax0(s58.f31633p, fk7.m3566a(ph0.class), null, new m84((byte) 19), z74.f42983i)));
                b84Var.m932a(zl5.m13004D(ub5Var2));
                return dc9Var;
            case 16:
                String str = (String) obj;
                str.getClass();
                l54 l54Var = ((ad4) obj2).f567d;
                b54 b54VarM2765e = l54Var.m2765e(str);
                oy3 oy3Var = c54.f3730a;
                b54VarM2765e.getClass();
                g44 g44Var = b54VarM2765e instanceof g44 ? (g44) b54VarM2765e : null;
                if (g44Var == null) {
                    c54.m1588d(b54VarM2765e, "JsonArray");
                    throw null;
                }
                ArrayList arrayList = new ArrayList();
                Iterator it = g44Var.f10486i.iterator();
                while (it.hasNext()) {
                    try {
                        r48Var = (r48) l54Var.m2761a(r48.Companion.serializer(), (b54) it.next());
                    } catch (m48 | IllegalArgumentException unused) {
                        r48Var = null;
                    }
                    if (r48Var != null) {
                        arrayList.add(r48Var);
                    }
                    break;
                }
                return arrayList;
            case 17:
                b15 b15Var = (b15) obj;
                b15Var.getClass();
                return String.valueOf(((Object[]) obj2)[Integer.parseInt((String) ((z05) b15Var.m822a()).get(1)) - 1]);
            case 18:
                return Integer.valueOf(((ig4) obj2).m5066d(((Integer) obj).intValue()));
            case 19:
                mg4 mg4Var = (mg4) obj2;
                float f3 = -((Float) obj).floatValue();
                if ((f3 >= 0.0f || mg4Var.mo2593d()) && (f3 <= 0.0f || mg4Var.mo2592c())) {
                    if (Math.abs(mg4Var.f22185g) > 0.5f) {
                        vy3.m11159c("entered drag with non-zero pending scroll");
                    }
                    float f4 = mg4Var.f22185g + f3;
                    mg4Var.f22185g = f4;
                    if (Math.abs(f4) > 0.5f) {
                        float f5 = mg4Var.f22185g;
                        int iM5435C = j15.m5435C(f5);
                        cg4 cg4VarM1725h = ((cg4) mg4Var.f22183e.getValue()).m1725h(iM5435C, !mg4Var.f22180b);
                        if (cg4VarM1725h == null || (cg4Var = mg4Var.f22181c) == null) {
                            cg4Var2 = cg4VarM1725h;
                        } else {
                            cg4 cg4VarM1725h2 = cg4Var.m1725h(iM5435C, true);
                            if (cg4VarM1725h2 != null) {
                                mg4Var.f22181c = cg4VarM1725h2;
                                cg4Var2 = cg4VarM1725h;
                            }
                        }
                        if (cg4Var2 != null) {
                            mg4Var.m7174f(cg4Var2, mg4Var.f22180b, true);
                            mg4Var.f22196r.setValue(dc9Var);
                            mg4Var.m7176h(f5 - mg4Var.f22185g, cg4Var2);
                        } else {
                            te4 te4Var = mg4Var.f22188j;
                            if (te4Var != null) {
                                te4Var.m10242k();
                            }
                            mg4Var.m7176h(f5 - mg4Var.f22185g, mg4Var.m7175g());
                        }
                    }
                    if (Math.abs(mg4Var.f22185g) > 0.5f) {
                        f3 -= mg4Var.f22185g;
                        mg4Var.f22185g = 0.0f;
                    }
                    f = f3;
                }
                return Float.valueOf(-f);
            case 20:
                return new C0198f9((hh4) obj2, (byte) 15);
            case 21:
                return new C0198f9((th4) obj2, (byte) 17);
            case 22:
                pi4 pi4Var = (pi4) obj2;
                return pi4Var.m8433G1(((Integer) obj).intValue(), pi4Var.f27332l);
            case 23:
                lv7 lv7Var = (lv7) obj2;
                return Boolean.valueOf(lv7Var != null ? lv7Var.mo206c(obj) : true);
            case 24:
                Context context = (Context) obj;
                context.getClass();
                ao4 ao4Var = new ao4(context);
                ((ao4[]) obj2)[0] = ao4Var;
                return ao4Var;
            case 25:
                an4 an4Var = (an4) obj2;
                ((sn4) obj).getClass();
                xf8 xf8Var = an4Var.f1099h;
                if (xf8Var != null) {
                    xf8Var.mo895i(null);
                }
                boolean z = !an4Var.f1100i;
                an4Var.f1100i = true;
                xf8 xf8Var2 = an4Var.f1098g;
                if (xf8Var2 == null || !xf8Var2.mo892g()) {
                    xf8Var2 = null;
                }
                an4Var.f1099h = e65.m2776G(r00.m9066R(an4Var), null, null, new bh4(xf8Var2, an4Var, z, (nn1) null), 3);
                return new ja0((byte) 2);
            case 26:
                be4 be4Var = (be4) obj;
                be4Var.getClass();
                ((lm4) obj2).f20052a = be4Var;
                return dc9Var;
            case 27:
                sd9 sd9Var = (sd9) obj2;
                String str2 = (String) obj;
                str2.getClass();
                if (!nl8.m7654p0(str2)) {
                    try {
                        sd9Var.mo8697a(str2);
                        break;
                    } catch (Throwable unused2) {
                    }
                }
                return dc9Var;
            case 28:
                ((sn4) obj).getClass();
                rn5 rn5Var = ((uz4) obj2).f36314f;
                if (rn5Var != null) {
                    rn5Var.m9357b();
                }
                return new ja0((byte) 4);
            default:
                aw3 aw3Var = (aw3) obj2;
                sn4 sn4Var = (sn4) obj;
                sn4Var.getClass();
                aw3Var.f1758n.m7181m(null, Boolean.TRUE);
                return new ey4(sn4Var, aw3Var, (byte) 0);
        }
    }

    public /* synthetic */ mi3(km3 km3Var, v02 v02Var) {
        this.f22270i = (byte) 5;
        this.f22271j = km3Var;
    }

    public /* synthetic */ mi3(Object obj, byte b) {
        this.f22270i = b;
        this.f22271j = obj;
    }
}

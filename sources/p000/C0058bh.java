package p000;

import android.graphics.ImageDecoder;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import com.google.android.filament.Engine;
import com.google.android.filament.View;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: bh */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0058bh implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f2633i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f2634j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f2635k;

    public /* synthetic */ C0058bh(Object obj, Object obj2, byte b) {
        this.f2633i = b;
        this.f2634j = obj;
        this.f2635k = obj2;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        h38 h38Var;
        te4 te4Var;
        Object value;
        rn0 rn0Var;
        cm0 cm0Var;
        ro0 ro0Var;
        ij0 ij0Var;
        uj7 uj7Var;
        Object value2;
        Object value3;
        boolean z = false;
        int i = 0;
        z = false;
        switch (this.f2633i) {
            case 0:
                try {
                    ((C0133dh) this.f2634j).f6154d.unregisterNetworkCallback((C0094ch) this.f2635k);
                    break;
                } catch (IllegalArgumentException unused) {
                }
                return dc9.f5870a;
            case 1:
                ChoreographerFrameCallbackC0539oi choreographerFrameCallbackC0539oi = (ChoreographerFrameCallbackC0539oi) this.f2634j;
                w73 w73Var = (w73) this.f2635k;
                if (!choreographerFrameCallbackC0539oi.f25403A) {
                    try {
                        w73Var.mo240b();
                    } catch (Exception unused2) {
                        choreographerFrameCallbackC0539oi.f25426n.f7704c.post(new RunnableC0134di(new C0244gi(choreographerFrameCallbackC0539oi, (byte) 4), (byte) 1));
                    }
                    break;
                }
                return dc9.f5870a;
            case 2:
                ChoreographerFrameCallbackC0539oi choreographerFrameCallbackC0539oi2 = (ChoreographerFrameCallbackC0539oi) this.f2634j;
                C0651ri c0651ri = (C0651ri) this.f2635k;
                C0471mo c0471mo = choreographerFrameCallbackC0539oi2.f25422j;
                View view = c0471mo.f22526g;
                if (view != null) {
                    view.m1904e(new xs2(c0651ri.f30514a, c0651ri.f30515b, (byte) 4));
                }
                choreographerFrameCallbackC0539oi2.m8030p();
                ((Engine) c0471mo.f22520a.f31635j).m1857w();
                return dc9.f5870a;
            case 3:
                return Boolean.valueOf(ViewTreeObserverOnGlobalLayoutListenerC0429lj.m6828h((ViewTreeObserverOnGlobalLayoutListenerC0429lj) this.f2634j, (KeyEvent) this.f2635k));
            case 4:
                hy7 hy7Var = (hy7) this.f2634j;
                ViewOnAttachStateChangeListenerC0689sj viewOnAttachStateChangeListenerC0689sj = (ViewOnAttachStateChangeListenerC0689sj) this.f2635k;
                ux7 ux7Var = hy7Var.f13497m;
                ux7 ux7Var2 = hy7Var.f13498n;
                Float f = hy7Var.f13495k;
                Float f2 = hy7Var.f13496l;
                float fFloatValue = (ux7Var == null || f == null) ? 0.0f : ((Number) ux7Var.f36261a.mo240b()).floatValue() - f.floatValue();
                float fFloatValue2 = (ux7Var2 == null || f2 == null) ? 0.0f : ((Number) ux7Var2.f36261a.mo240b()).floatValue() - f2.floatValue();
                if (fFloatValue != 0.0f || fFloatValue2 != 0.0f) {
                    int iM9864v = viewOnAttachStateChangeListenerC0689sj.m9864v(hy7Var.f13493i);
                    j38 j38Var = (j38) viewOnAttachStateChangeListenerC0689sj.m9860n().m7396b(viewOnAttachStateChangeListenerC0689sj.f32414s);
                    if (j38Var != null) {
                        try {
                            C0931z2 c0931z2 = viewOnAttachStateChangeListenerC0689sj.f32416u;
                            if (c0931z2 != null) {
                                c0931z2.f42726a.setBoundsInScreen(viewOnAttachStateChangeListenerC0689sj.m9852f(j38Var));
                            }
                            break;
                        } catch (IllegalStateException unused3) {
                        }
                    }
                    j38 j38Var2 = (j38) viewOnAttachStateChangeListenerC0689sj.m9860n().m7396b(viewOnAttachStateChangeListenerC0689sj.f32415t);
                    if (j38Var2 != null) {
                        try {
                            C0931z2 c0931z3 = viewOnAttachStateChangeListenerC0689sj.f32417v;
                            if (c0931z3 != null) {
                                c0931z3.f42726a.setBoundsInScreen(viewOnAttachStateChangeListenerC0689sj.m9852f(j38Var2));
                            }
                            break;
                        } catch (IllegalStateException unused4) {
                        }
                    }
                    viewOnAttachStateChangeListenerC0689sj.f32407l.invalidate();
                    j38 j38Var3 = (j38) viewOnAttachStateChangeListenerC0689sj.m9860n().m7396b(iM9864v);
                    if (j38Var3 != null && (h38Var = j38Var3.f15647a) != null && (te4Var = h38Var.f12123c) != null) {
                        if (ux7Var != null) {
                            viewOnAttachStateChangeListenerC0689sj.f32419x.m1685i(iM9864v, ux7Var);
                        }
                        if (ux7Var2 != null) {
                            viewOnAttachStateChangeListenerC0689sj.f32420y.m1685i(iM9864v, ux7Var2);
                        }
                        viewOnAttachStateChangeListenerC0689sj.m9863r(te4Var);
                    }
                }
                if (ux7Var != null) {
                    hy7Var.f13495k = (Float) ux7Var.f36261a.mo240b();
                }
                if (ux7Var2 != null) {
                    hy7Var.f13496l = (Float) ux7Var2.f36261a.mo240b();
                }
                return dc9.f5870a;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ((ck7) this.f2634j).f4584i = ((w73) this.f2635k).mo240b();
                return dc9.f5870a;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ((u71) this.f2634j).mo3253d(this.f2635k);
                return dc9.f5870a;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                C0623qs c0623qs = (C0623qs) this.f2634j;
                xj7 xj7Var = (xj7) this.f2635k;
                jr3 jr3VarM13009I = zl5.m13009I(c0623qs.f29277a, c0623qs.f29279c);
                try {
                    ImageDecoder.Source sourceM2063B = cr4.m2063B(jr3VarM13009I, c0623qs.f29278b, true);
                    if (sourceM2063B == null) {
                        j11 j11VarMo2382T = jr3VarM13009I.mo2382T();
                        try {
                            j11VarMo2382T.mo5430e(Long.MAX_VALUE);
                            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect((int) j11VarMo2382T.mo5429b().f31374j);
                            while (!j11VarMo2382T.mo5429b().m9479r()) {
                                j11VarMo2382T.mo5429b().read(byteBufferAllocateDirect);
                            }
                            byteBufferAllocateDirect.flip();
                            j11VarMo2382T.close();
                            sourceM2063B = ImageDecoder.createSource(byteBufferAllocateDirect);
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                b04.m775m(j11VarMo2382T, th);
                                throw th2;
                            }
                        }
                    }
                    Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(sourceM2063B, new C0549os(c0623qs, xj7Var, (byte) 0));
                    kf2.m6232l(jr3VarM13009I, null);
                    return drawableDecodeDrawable;
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        kf2.m6232l(jr3VarM13009I, th3);
                        throw th4;
                    }
                }
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                ((y60) this.f2634j).m12451w((String) this.f2635k, true);
                return dc9.f5870a;
            case 9:
                ((y73) this.f2634j).mo37c(new m41((bz0) this.f2635k, (byte) 20));
                return dc9.f5870a;
            case 10:
                ((y73) this.f2634j).mo37c((r30) this.f2635k);
                return dc9.f5870a;
            case 11:
                ((y73) this.f2634j).mo37c(((rl7) this.f2635k).f30707a);
                return dc9.f5870a;
            case 12:
                ((cb0) this.f2634j).m1655x((mc5) this.f2635k);
                return dc9.f5870a;
            case 13:
                ((sh1) this.f2634j).f32269l = (w73) this.f2635k;
                return dc9.f5870a;
            case 14:
                oi0 oi0Var = (oi0) this.f2634j;
                ve4 ve4Var = (ve4) this.f2635k;
                oi0Var.f25443E = oi0Var.f25447z.mo6028a(ve4Var.f36969i.mo7155h(), ve4Var.getLayoutDirection(), ve4Var);
                return dc9.f5870a;
            case 15:
                ((y73) this.f2634j).mo37c((fu0) this.f2635k);
                return dc9.f5870a;
            case 16:
                ((y73) this.f2634j).mo37c((ul0) this.f2635k);
                return dc9.f5870a;
            case 17:
                ((y73) this.f2634j).mo37c((hn0) this.f2635k);
                return dc9.f5870a;
            case 18:
                un0 un0Var = (un0) this.f2634j;
                long j = ((cm0) this.f2635k).f4637b;
                qn0 qn0Var = un0Var.f35913d;
                mg8 mg8Var = qn0Var.f29045l;
                cm0 cm0Var2 = ((rn0) mg8Var.getValue()).f30792p;
                if (cm0Var2 != null && cm0Var2.f4637b == j) {
                    cm0 cm0Var3 = ((rn0) mg8Var.getValue()).f30792p;
                    if (cm0Var3 != null && (ro0Var = cm0Var3.f4636a.f20109d) != null && (ij0Var = ro0Var.f30860n) != null) {
                    }
                    do {
                        value = mg8Var.getValue();
                        rn0Var = (rn0) value;
                        cm0Var = rn0Var.f30792p;
                    } while (!mg8Var.m7179k(value, rn0.m9332a(rn0Var, 0L, null, null, null, null, null, null, false, false, false, false, null, null, null, cm0Var != null ? cm0.m1815a(cm0Var, null, null, jd4.m5641b(mc4.f21521V2, new Object[0]), null, 199) : null, 32767)));
                }
                return dc9.f5870a;
            case 19:
                ((y73) this.f2634j).mo37c(((lr0) this.f2635k).f20255a);
                return dc9.f5870a;
            case 20:
                ((fs0) this.f2634j).m3644e((cs0) this.f2635k);
                return dc9.f5870a;
            case 21:
                C0585pr c0585pr = (C0585pr) this.f2634j;
                jg8 jg8Var = (jg8) this.f2635k;
                return Float.valueOf(Math.min(((Number) c0585pr.m8478e()).floatValue(), jg8Var != null ? ((Number) jg8Var.getValue()).floatValue() : 1.0f));
            case 22:
                dm9 dm9Var = (dm9) this.f2634j;
                if (((Boolean) ((ef5) this.f2635k).getValue()).booleanValue() && ((jj4) dm9Var).m5719b()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 23:
                bw8 bw8Var = (bw8) this.f2634j;
                ef5 ef5Var = (ef5) this.f2635k;
                if (!dx8.m2610c(bw8Var.f3362b, ((bw8) ef5Var.getValue()).f3362b) || !z14.m12812k(bw8Var.f3363c, ((bw8) ef5Var.getValue()).f3363c)) {
                    ef5Var.setValue(bw8Var);
                }
                return dc9.f5870a;
            case 24:
                ww8 ww8Var = (ww8) this.f2634j;
                C0699st c0699st = (C0699st) this.f2635k;
                if (ww8Var != null) {
                    de8 de8Var = ww8Var.f39371c;
                    boolean zIsEmpty = de8Var.isEmpty();
                    C0699st c0699st2 = ww8Var.f39370b;
                    if (zIsEmpty) {
                        c0699st = c0699st2;
                    } else {
                        pr8 pr8Var = new pr8(c0699st2);
                        int size = de8Var.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            ((y73) de8Var.get(i2)).mo37c(pr8Var);
                        }
                        c0699st = pr8Var.f27747b;
                    }
                    ww8Var.f39370b = c0699st;
                }
                return c0699st;
            case 25:
                e65.m2776G((zo1) this.f2634j, null, null, new rw0((o09) this.f2635k, null, (byte) 0), 3);
                return Boolean.TRUE;
            case 26:
                w73 w73Var2 = (w73) this.f2634j;
                im5 im5Var = (im5) this.f2635k;
                if (w73Var2 != null && (uj7Var = (uj7) w73Var2.mo240b()) != null) {
                    return uj7Var;
                }
                if (!im5Var.mo5175j1().f23514v) {
                    im5Var = null;
                }
                if (im5Var != null) {
                    return s85.m9657d(0L, x11.m11778O(im5Var.f19045k));
                }
                return null;
            case 27:
                ArrayList arrayList = (ArrayList) this.f2634j;
                v11 v11Var = (v11) this.f2635k;
                if (arrayList.isEmpty()) {
                    v11Var.m10868c();
                } else {
                    mg8 mg8Var2 = v11Var.f36391h;
                    if (!v11Var.f36394k && v11Var.m10866a()) {
                        w11 w11Var = (w11) mg8Var2.getValue();
                        boolean z2 = w11Var.f37930e;
                        Set set = w11Var.f37927b;
                        if (!z2 && !w11Var.f37931f && !w11Var.f37932g && !w11Var.f37934i) {
                            if (set.isEmpty()) {
                                do {
                                    value3 = mg8Var2.getValue();
                                } while (!mg8Var2.m7179k(value3, w11.m11231a((w11) value3, null, null, null, null, false, false, false, true, null, 895)));
                            } else {
                                List list = w11Var.f37926a;
                                ArrayList arrayList2 = new ArrayList();
                                Iterator it = list.iterator();
                                while (it.hasNext()) {
                                    String str = ((jk4) it.next()).f16351a;
                                    if (str != null) {
                                        arrayList2.add(str);
                                    }
                                }
                                ArrayList arrayList3 = new ArrayList();
                                int size2 = arrayList2.size();
                                while (i < size2) {
                                    Object obj = arrayList2.get(i);
                                    i++;
                                    String str2 = (String) obj;
                                    if (!z14.m12812k(str2, v11Var.f36388e) && set.contains(str2) && !w11Var.f37928c.contains(str2)) {
                                        arrayList3.add(obj);
                                    }
                                }
                                do {
                                    value2 = mg8Var2.getValue();
                                } while (!mg8Var2.m7179k(value2, w11.m11231a((w11) value2, null, null, null, null, false, true, false, false, null, 351)));
                                ck7 ck7Var = new ck7();
                                xf8 xf8VarM2776G = e65.m2776G(v11Var.f36384a, null, cp1.f4895j, new C0879xo(arrayList3, v11Var, ck7Var, (nn1) null), 1);
                                ck7Var.f4584i = xf8VarM2776G;
                                v11Var.f36393j = xf8VarM2776G;
                                xf8VarM2776G.start();
                            }
                        }
                    }
                }
                return dc9.f5870a;
            case 28:
                ((t41) this.f2634j).f33334z.mo37c((u41) this.f2635k);
                return dc9.f5870a;
            default:
                ((y73) this.f2634j).mo37c((yd1) this.f2635k);
                return dc9.f5870a;
        }
    }
}

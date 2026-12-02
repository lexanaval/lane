package p000;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ue4 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC0870xf f35552a;

    /* JADX INFO: renamed from: c */
    public boolean f35554c;

    /* JADX INFO: renamed from: d */
    public boolean f35555d;

    /* JADX INFO: renamed from: e */
    public boolean f35556e;

    /* JADX INFO: renamed from: f */
    public boolean f35557f;

    /* JADX INFO: renamed from: g */
    public boolean f35558g;

    /* JADX INFO: renamed from: h */
    public InterfaceC0870xf f35559h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ byte f35561j;

    /* JADX INFO: renamed from: b */
    public boolean f35553b = true;

    /* JADX INFO: renamed from: i */
    public final HashMap f35560i = new HashMap();

    public ue4(InterfaceC0870xf interfaceC0870xf, byte b) {
        this.f35561j = b;
        this.f35552a = interfaceC0870xf;
    }

    /* JADX INFO: renamed from: a */
    public final void m10690a(AbstractC0685sf abstractC0685sf, int i, im5 im5Var) {
        float f = i;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L);
        while (true) {
            switch (this.f35561j) {
                case 0:
                    zv5 zv5Var = im5Var.f14812b0;
                    if (zv5Var != null) {
                        gd3 gd3Var = (gd3) zv5Var;
                        float[] fArrM4031b = gd3Var.m4031b();
                        if (!gd3Var.f10911A) {
                            jFloatToRawIntBits = l15.m6481b(jFloatToRawIntBits, fArrM4031b);
                        }
                    }
                    jFloatToRawIntBits = dz0.m2648c0(jFloatToRawIntBits, im5Var.f14798N);
                    break;
                default:
                    zu4 zu4VarMo5173h1 = im5Var.mo5173h1();
                    zu4VarMo5173h1.getClass();
                    long j = zu4VarMo5173h1.f43946D;
                    jFloatToRawIntBits = nq5.m7695g((((long) Float.floatToRawIntBits((int) (j >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (j & 4294967295L))) & 4294967295L), jFloatToRawIntBits);
                    break;
            }
            im5Var = im5Var.f14789E;
            im5Var.getClass();
            if (im5Var.equals(this.f35552a.mo3185e())) {
                int iRound = Math.round(abstractC0685sf instanceof ik3 ? Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)) : Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)));
                HashMap map = this.f35560i;
                if (map.containsKey(abstractC0685sf)) {
                    int iIntValue = ((Number) s05.m9516o(abstractC0685sf, map)).intValue();
                    ik3 ik3Var = AbstractC0796vf.f36988a;
                    iRound = ((Number) abstractC0685sf.f32189a.mo5o(Integer.valueOf(iIntValue), Integer.valueOf(iRound))).intValue();
                }
                map.put(abstractC0685sf, Integer.valueOf(iRound));
                return;
            }
            if (m10691b(im5Var).containsKey(abstractC0685sf)) {
                float fM10692c = m10692c(im5Var, abstractC0685sf);
                jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fM10692c)) << 32) | (((long) Float.floatToRawIntBits(fM10692c)) & 4294967295L);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final Map m10691b(im5 im5Var) {
        switch (this.f35561j) {
            case 0:
                return im5Var.mo5151C0().mo278c();
            default:
                zu4 zu4VarMo5173h1 = im5Var.mo5173h1();
                zu4VarMo5173h1.getClass();
                return zu4VarMo5173h1.mo5151C0().mo278c();
        }
    }

    /* JADX INFO: renamed from: c */
    public final int m10692c(im5 im5Var, AbstractC0685sf abstractC0685sf) {
        switch (this.f35561j) {
            case 0:
                return im5Var.mo3179W(abstractC0685sf);
            default:
                zu4 zu4VarMo5173h1 = im5Var.mo5173h1();
                zu4VarMo5173h1.getClass();
                return zu4VarMo5173h1.mo3179W(abstractC0685sf);
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m10693d() {
        return this.f35554c || this.f35556e || this.f35557f || this.f35558g;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m10694e() {
        m10697h();
        return this.f35559h != null;
    }

    /* JADX INFO: renamed from: f */
    public final void m10695f() {
        this.f35553b = true;
        InterfaceC0870xf interfaceC0870xf = this.f35552a;
        InterfaceC0870xf interfaceC0870xfMo3186f = interfaceC0870xf.mo3186f();
        if (interfaceC0870xfMo3186f == null) {
            return;
        }
        if (this.f35554c) {
            interfaceC0870xfMo3186f.mo3178R();
        } else if (this.f35556e || this.f35555d) {
            interfaceC0870xfMo3186f.requestLayout();
        }
        if (this.f35557f) {
            interfaceC0870xf.mo3178R();
        }
        if (this.f35558g) {
            interfaceC0870xf.requestLayout();
        }
        interfaceC0870xfMo3186f.mo3182c().m10695f();
    }

    /* JADX INFO: renamed from: g */
    public final void m10696g() {
        HashMap map = this.f35560i;
        map.clear();
        m41 m41Var = new m41(this, (byte) 6);
        InterfaceC0870xf interfaceC0870xf = this.f35552a;
        interfaceC0870xf.mo3176F(m41Var);
        map.putAll(m10691b(interfaceC0870xf.mo3185e()));
        this.f35553b = false;
    }

    /* JADX INFO: renamed from: h */
    public final void m10697h() {
        ue4 ue4VarMo3182c;
        ue4 ue4VarMo3182c2;
        boolean zM10693d = m10693d();
        InterfaceC0870xf interfaceC0870xf = this.f35552a;
        if (!zM10693d) {
            InterfaceC0870xf interfaceC0870xfMo3186f = interfaceC0870xf.mo3186f();
            if (interfaceC0870xfMo3186f == null) {
                return;
            }
            interfaceC0870xf = interfaceC0870xfMo3186f.mo3182c().f35559h;
            if (interfaceC0870xf == null || !interfaceC0870xf.mo3182c().m10693d()) {
                InterfaceC0870xf interfaceC0870xf2 = this.f35559h;
                if (interfaceC0870xf2 == null || interfaceC0870xf2.mo3182c().m10693d()) {
                    return;
                }
                InterfaceC0870xf interfaceC0870xfMo3186f2 = interfaceC0870xf2.mo3186f();
                if (interfaceC0870xfMo3186f2 != null && (ue4VarMo3182c2 = interfaceC0870xfMo3186f2.mo3182c()) != null) {
                    ue4VarMo3182c2.m10697h();
                }
                InterfaceC0870xf interfaceC0870xfMo3186f3 = interfaceC0870xf2.mo3186f();
                interfaceC0870xf = (interfaceC0870xfMo3186f3 == null || (ue4VarMo3182c = interfaceC0870xfMo3186f3.mo3182c()) == null) ? null : ue4VarMo3182c.f35559h;
            }
        }
        this.f35559h = interfaceC0870xf;
    }
}

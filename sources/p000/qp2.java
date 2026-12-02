package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qp2 extends qa4 implements y73 {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ byte f29180j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ sp2 f29181k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ long f29182l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qp2(sp2 sp2Var, long j, byte b) {
        super(1);
        this.f29180j = b;
        this.f29181k = sp2Var;
        this.f29182l = j;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        y73 y73Var;
        y73 y73Var2;
        y73 y73Var3;
        y73 y73Var4;
        int iOrdinal;
        byte b = this.f29180j;
        long j = this.f29182l;
        long jM8247c = 0;
        sp2 sp2Var = this.f29181k;
        switch (b) {
            case 0:
                int iOrdinal2 = ((ep2) obj).ordinal();
                if (iOrdinal2 == 0) {
                    r71 r71Var = sp2Var.f32670A.f34483a.f371c;
                    if (r71Var != null && (y73Var = r71Var.f30070b) != null) {
                        j = ((x04) y73Var.mo37c(new x04(j))).f39501a;
                    }
                } else if (iOrdinal2 != 1) {
                    if (iOrdinal2 != 2) {
                        fr2.m3615n();
                        return null;
                    }
                    r71 r71Var2 = sp2Var.f32671B.f18531a.f371c;
                    if (r71Var2 != null && (y73Var2 = r71Var2.f30070b) != null) {
                        j = ((x04) y73Var2.mo37c(new x04(j))).f39501a;
                    }
                }
                return new x04(j);
            case 1:
                ep2 ep2Var = (ep2) obj;
                if (ep2Var == ep2.f8161k && sp2Var.f32671B.f18531a.f370b == null) {
                    jM8247c = sp2Var.f32672C.f10720i;
                } else {
                    sb8 sb8Var = sp2Var.f32670A.f34483a.f370b;
                    long j2 = (sb8Var == null || (y73Var4 = sb8Var.f32062a) == null) ? 0L : ((p04) y73Var4.mo37c(new x04(j))).f26552a;
                    sb8 sb8Var2 = sp2Var.f32671B.f18531a.f370b;
                    long j3 = (sb8Var2 == null || (y73Var3 = sb8Var2.f32062a) == null) ? 0L : ((p04) y73Var3.mo37c(new x04(j))).f26552a;
                    int iOrdinal3 = ep2Var.ordinal();
                    if (iOrdinal3 == 0) {
                        jM8247c = j2;
                    } else if (iOrdinal3 != 1) {
                        if (iOrdinal3 != 2) {
                            fr2.m3615n();
                            return null;
                        }
                        jM8247c = j3;
                    }
                }
                return new p04(jM8247c);
            default:
                ep2 ep2Var2 = (ep2) obj;
                if (sp2Var.f32676G != null && sp2Var.m9910n1() != null && !z14.m12812k(sp2Var.f32676G, sp2Var.m9910n1()) && (iOrdinal = ep2Var2.ordinal()) != 0 && iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        fr2.m3615n();
                        return null;
                    }
                    r71 r71Var3 = sp2Var.f32671B.f18531a.f371c;
                    if (r71Var3 != null) {
                        y73 y73Var5 = r71Var3.f30070b;
                        long j4 = this.f29182l;
                        long j5 = ((x04) y73Var5.mo37c(new x04(j4))).f39501a;
                        InterfaceC0648rf interfaceC0648rfM9910n1 = sp2Var.m9910n1();
                        interfaceC0648rfM9910n1.getClass();
                        ce4 ce4Var = ce4.f4130i;
                        long jMo5889a = ((mx0) interfaceC0648rfM9910n1).mo5889a(j4, j5, ce4Var);
                        InterfaceC0648rf interfaceC0648rf = sp2Var.f32676G;
                        interfaceC0648rf.getClass();
                        jM8247c = p04.m8247c(jMo5889a, interfaceC0648rf.mo5889a(j4, j5, ce4Var));
                    }
                }
                return new p04(jM8247c);
        }
    }
}

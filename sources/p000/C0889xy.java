package p000;

/* JADX INFO: renamed from: xy */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0889xy implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f41048i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ EnumC0218ft f41049j;

    public /* synthetic */ C0889xy(EnumC0218ft enumC0218ft, byte b) {
        this.f41048i = b;
        this.f41049j = enumC0218ft;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f41048i;
        EnumC0218ft enumC0218ft = this.f41049j;
        switch (b) {
            case 0:
                te5 te5Var = (te5) obj;
                te5Var.getClass();
                te5Var.m10261e(C0039az.f1855i, enumC0218ft.name());
                return dc9.f5870a;
            case 1:
                InterfaceC0180es interfaceC0180es = (InterfaceC0180es) obj;
                interfaceC0180es.getClass();
                return fy4.m3790z0(interfaceC0180es, enumC0218ft, false);
            case 2:
                InterfaceC0180es interfaceC0180es2 = (InterfaceC0180es) obj;
                interfaceC0180es2.getClass();
                return fy4.m3714A0(interfaceC0180es2, enumC0218ft, false);
            case 3:
                InterfaceC0180es interfaceC0180es3 = (InterfaceC0180es) obj;
                interfaceC0180es3.getClass();
                return fy4.m3790z0(interfaceC0180es3, enumC0218ft, true);
            case 4:
                InterfaceC0180es interfaceC0180es4 = (InterfaceC0180es) obj;
                interfaceC0180es4.getClass();
                return fy4.m3714A0(interfaceC0180es4, enumC0218ft, true);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                InterfaceC0180es interfaceC0180es5 = (InterfaceC0180es) obj;
                interfaceC0180es5.getClass();
                int i = ((Boolean) interfaceC0180es5.mo6383d()).booleanValue() ? 1 : -1;
                final int iM8695a = qc4.m8695a(enumC0218ft, 260);
                int iM8695a2 = qc4.m8695a(enumC0218ft, 200);
                ot1 ot1Var = cf2.f4164a;
                return interfaceC0180es5.mo3159a(iz1.m5348R(op2.m8102g(x11.m11780Q(iM8695a, 0, ot1Var, 2), new xz2(i, (byte) 9)).m10355a(op2.m8099d(x11.m11780Q(iM8695a, 0, null, 6), 2)), op2.m8104i(x11.m11780Q(iM8695a2, 0, ot1Var, 2), new xz2(i, (byte) 10)).m6384a(op2.m8100e(x11.m11780Q(qc4.m8695a(enumC0218ft, 180), 0, null, 6), 2))), new rb8(true, new m83() { // from class: rd6
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj2, Object obj3) {
                        return x11.m11780Q(iM8695a, 0, cf2.f4164a, 2);
                    }
                }));
            default:
                InterfaceC0180es interfaceC0180es6 = (InterfaceC0180es) obj;
                interfaceC0180es6.getClass();
                return (z14.m12812k(interfaceC0180es6.mo6382b(), Boolean.FALSE) && z14.m12812k(interfaceC0180es6.mo6383d(), Boolean.TRUE)) ? iz1.m5348R(op2.m8099d(x11.m11780Q(qc4.m8695a(enumC0218ft, 400), 0, null, 6), 2).m10355a(op2.m8103h(x11.m11780Q(qc4.m8695a(enumC0218ft, 400), 0, qc4.f28607a, 2), new bt7((byte) 0))), op2.m8100e(x11.m11780Q(qc4.m8695a(enumC0218ft, 200), 0, null, 6), 2)) : iz1.m5348R(op2.m8099d(x11.m11780Q(qc4.m8695a(enumC0218ft, 300), 0, null, 6), 2), op2.m8100e(x11.m11780Q(qc4.m8695a(enumC0218ft, 200), 0, null, 6), 2));
        }
    }
}

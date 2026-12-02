package p000;

import com.google.firebase.datatransport.TransportRegistrar;
import java.io.IOException;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class px7 implements yp4, do8, qg1 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f28110i;

    public /* synthetic */ px7(xh5 xh5Var) {
        this.f28110i = (byte) 9;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m8567c() {
        throw new ClassCastException();
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m8568d(int i, String str) {
        throw new IllegalStateException((str + i).toString());
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m8569e(int i, StringBuilder sb) {
        sb.append(i);
        sb.append(')');
        throw new IllegalArgumentException(sb.toString().toString());
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ void m8570g(Object obj, String str) throws IOException {
        throw new IOException(str + obj);
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m8571h(String str) {
        throw new NoSuchElementException(str);
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m8572i() {
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ void m8573j(Object obj, String str) {
        throw new IllegalArgumentException((str + obj).toString());
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ void m8574k(String str) {
        throw new m48(str);
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ void m8575l(String str) {
        throw new UnsupportedOperationException(str);
    }

    /* JADX INFO: renamed from: a */
    public final m28 m8576a(h12 h12Var) {
        l28 l28VarM8839H;
        l28 l28Var;
        l28 l28Var2;
        byte b = this.f28110i;
        boolean z = true;
        dt1 dt1Var = dt1.f6665i;
        switch (b) {
            case 4:
                ob1 ob1Var = (ob1) h12Var.f12039l;
                return new m28(ob1Var.m7931a(ob1Var.f25131b), ob1Var.m7931a(ob1Var.f25132c), h12Var.m4348h() == dt1Var);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ob1 ob1Var2 = (ob1) h12Var.f12039l;
                return qp4.m8855n(new m28(ob1Var2.m7931a(ob1Var2.f25131b), ob1Var2.m7931a(ob1Var2.f25132c), h12Var.m4348h() == dt1Var), h12Var);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return qp4.m8845d(h12Var, ko3.f18346F);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return qp4.m8845d(h12Var, hf3.f12676G);
            default:
                m28 m28Var = (m28) h12Var.f12038k;
                ob1 ob1Var3 = (ob1) h12Var.f12039l;
                if (m28Var == null) {
                    return qp4.m8845d(h12Var, ko3.f18346F);
                }
                l28 l28Var3 = m28Var.f20751b;
                l28 l28Var4 = m28Var.f20750a;
                if (h12Var.f12037j) {
                    l28VarM8839H = qp4.m8839H(h12Var, ob1Var3, l28Var4);
                    l28Var2 = l28Var3;
                    l28Var3 = l28Var4;
                    l28Var = l28VarM8839H;
                } else {
                    l28VarM8839H = qp4.m8839H(h12Var, ob1Var3, l28Var3);
                    l28Var = l28Var4;
                    l28Var2 = l28VarM8839H;
                }
                if (z14.m12812k(l28VarM8839H, l28Var3)) {
                    return m28Var;
                }
                if (h12Var.m4348h() != dt1Var && (h12Var.m4348h() != dt1.f6667k || l28Var.f19024b <= l28Var2.f19024b)) {
                    z = false;
                }
                return qp4.m8855n(new m28(l28Var, l28Var2, z), h12Var);
        }
    }

    @Override // p000.yp4
    /* JADX INFO: renamed from: b */
    public final void mo1147b(Object obj, mw2 mw2Var) {
        ((zb6) obj).mo1460c(new yb6(mw2Var));
    }

    @Override // p000.qg1
    /* JADX INFO: renamed from: f */
    public final Object mo1149f(dc1 dc1Var) {
        switch (this.f28110i) {
            case 16:
                return TransportRegistrar.lambda$getComponents$0(dc1Var);
            case 17:
                return TransportRegistrar.lambda$getComponents$1(dc1Var);
            default:
                return TransportRegistrar.lambda$getComponents$2(dc1Var);
        }
    }

    @Override // p000.do8
    public final Object get() {
        throw new IllegalStateException();
    }

    public /* synthetic */ px7(byte b) {
        this.f28110i = b;
    }
}

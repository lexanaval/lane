package p000;

import android.view.autofill.AutofillValue;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ko1 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f18336i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ lo1 f18337j;

    public /* synthetic */ ko1(lo1 lo1Var, o38 o38Var) {
        this.f18336i = (byte) 3;
        this.f18337j = lo1Var;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x00c5  */
    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f18336i;
        StringBuilder sb = null;
        boolean z = true;
        lo1 lo1Var = this.f18337j;
        switch (b) {
            case 0:
                ky5 ky5Var = lo1Var.f20121A.f32466t;
                Boolean bool = Boolean.TRUE;
                ky5Var.setValue(bool);
                lo1Var.f20121A.f32465s.setValue(bool);
                sj4 sj4Var = lo1Var.f20121A;
                AutofillValue autofillValue = ((C0210fl) obj).f9544a;
                CharSequence textValue = autofillValue.isText() ? autofillValue.getTextValue() : null;
                textValue.getClass();
                lo1.m6923q1(sj4Var, (String) textValue, lo1Var.f20122B);
                return bool;
            case 1:
                List list = (List) obj;
                if (lo1Var.f20121A.m9871d() != null) {
                    tw8 tw8VarM9871d = lo1Var.f20121A.m9871d();
                    tw8VarM9871d.getClass();
                    list.add(tw8VarM9871d.f34799a);
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 2:
                lo1.m6923q1(lo1Var.f20121A, ((C0699st) obj).f32825j, lo1Var.f20122B);
                return Boolean.TRUE;
            default:
                C0699st c0699st = (C0699st) obj;
                if (lo1Var.f20122B) {
                    lw8 lw8Var = lo1Var.f20121A.f32451e;
                    if (lw8Var != null) {
                        List listM13005E = zl5.m13005E(new dv2(), new pe1(c0699st, 1));
                        sj4 sj4Var2 = lo1Var.f20121A;
                        ep3 ep3Var = sj4Var2.f32450d;
                        yn1 yn1Var = sj4Var2.f32468v;
                        bw8 bw8VarM3124n = ep3Var.m3124n(listM13005E);
                        lw8Var.m6998a(null, bw8VarM3124n);
                        yn1Var.mo37c(bw8VarM3124n);
                    } else {
                        bw8 bw8Var = lo1Var.f20128z;
                        String str = bw8Var.f3361a.f32825j;
                        long j = bw8Var.f3362b;
                        int i = dx8.f6869c;
                        int i2 = (int) (j >> 32);
                        int i3 = (int) (j & 4294967295L);
                        str.getClass();
                        c0699st.getClass();
                        if (i3 >= i2) {
                            sb = new StringBuilder();
                            sb.append((CharSequence) str, 0, i2);
                            sb.append((CharSequence) c0699st);
                            sb.append((CharSequence) str, i3, str.length());
                        } else {
                            fr2.m3616o(tc5.m10169l("End index (", i3, ") is less than start index (", i2, ")."));
                        }
                        String string = sb.toString();
                        int length = c0699st.f32825j.length() + ((int) (lo1Var.f20128z.f3362b >> 32));
                        lo1Var.f20121A.f32468v.mo37c(new bw8(qr4.m8900c(length, length), 4, string));
                    }
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
        }
    }

    public /* synthetic */ ko1(lo1 lo1Var, byte b) {
        this.f18336i = b;
        this.f18337j = lo1Var;
    }
}

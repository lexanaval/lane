package p000;

import android.view.autofill.AutofillValue;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j91 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f15911i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ o38 f15912j;

    public /* synthetic */ j91(o38 o38Var, byte b) {
        this.f15911i = b;
        this.f15912j = o38Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) throws Throwable {
        Boolean boolValueOf;
        byte b = this.f15911i;
        boolean z = false;
        vz8 vz8Var = vz8.f37859j;
        vz8 vz8Var2 = vz8.f37858i;
        o38 o38Var = this.f15912j;
        switch (b) {
            case 0:
                m89 m89Var = (m89) obj;
                m89Var.getClass();
                ny5 ny5Var = (ny5) m89Var;
                ny5Var.f24566x = true;
                ny5Var.f24565w.mo37c(o38Var);
                tt4.m10367B(ny5Var);
                return Boolean.FALSE;
            case 1:
                AutofillValue autofillValue = ((C0210fl) obj).f9544a;
                boolValueOf = autofillValue.isToggle() ? Boolean.valueOf(autofillValue.getToggleValue()) : null;
                if (boolValueOf != null) {
                    if (boolValueOf.booleanValue()) {
                        vz8Var = vz8Var2;
                    }
                    m38.m7101s(o38Var, vz8Var);
                    break;
                }
                return Boolean.valueOf(z);
            default:
                AutofillValue autofillValue2 = ((C0210fl) obj).f9544a;
                boolValueOf = autofillValue2.isToggle() ? Boolean.valueOf(autofillValue2.getToggleValue()) : null;
                if (boolValueOf != null) {
                    if (boolValueOf.booleanValue()) {
                        vz8Var = vz8Var2;
                    }
                    m38.m7101s(o38Var, vz8Var);
                    break;
                }
                return Boolean.valueOf(z);
        }
        z = true;
        return Boolean.valueOf(z);
    }
}

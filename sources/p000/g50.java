package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g50 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f10503i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ jy7 f10504j;

    public /* synthetic */ g50(jy7 jy7Var, byte b) {
        this.f10503i = b;
        this.f10504j = jy7Var;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003b  */
    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        int iM4727h;
        byte b = this.f10503i;
        boolean z = false;
        jy7 jy7Var = this.f10504j;
        switch (b) {
            case 0:
                iM4727h = jy7Var.f17010a.m4727h();
                return Integer.valueOf(iM4727h);
            case 1:
                iM4727h = jy7Var.f17010a.m4727h();
                return Integer.valueOf(iM4727h);
            case 2:
                iM4727h = jy7Var.f17010a.m4727h();
                return Integer.valueOf(iM4727h);
            case 3:
                iM4727h = jy7Var.f17010a.m4727h();
                return Integer.valueOf(iM4727h);
            case 4:
                iM4727h = jy7Var.f17010a.m4727h();
                return Integer.valueOf(iM4727h);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                iM4727h = jy7Var.f17010a.m4727h();
                return Integer.valueOf(iM4727h);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                iM4727h = jy7Var.f17010a.m4727h();
                return Integer.valueOf(iM4727h);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                if (jy7Var.f17010a.m4727h() < jy7Var.f17015f.m4727h()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                if (jy7Var.f17010a.m4727h() > 0) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 9:
                if (jy7Var.f17010a.m4727h() > 0) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 10:
                iM4727h = jy7Var.f17010a.m4727h();
                return Integer.valueOf(iM4727h);
            default:
                iM4727h = jy7Var.f17010a.m4727h();
                return Integer.valueOf(iM4727h);
        }
    }
}

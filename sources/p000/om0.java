package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class om0 implements nn4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f25871a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f25872b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f25873c;

    public /* synthetic */ om0(sn4 sn4Var, Object obj, Object obj2, byte b) {
        this.f25871a = b;
        this.f25873c = obj;
        this.f25872b = obj2;
    }

    @Override // p000.nn4
    /* JADX INFO: renamed from: a */
    public final void mo1584a() {
        byte b = this.f25871a;
        Object obj = this.f25873c;
        Object obj2 = this.f25872b;
        switch (b) {
            case 0:
                ((ef5) obj2).setValue(Boolean.FALSE);
                ((un0) obj).m10770t(false);
                break;
            case 1:
                ef5 ef5Var = (ef5) obj2;
                j39 j39VarM9709c = ((sa6) ((se7) obj).f32186i.getValue()).m9709c();
                ef5Var.setValue(j39VarM9709c != null ? new ox5(j39VarM9709c.f15652b, j39VarM9709c.f15651a) : null);
                break;
            case 2:
                ((ef5) obj2).setValue(Boolean.FALSE);
                ((jo5) obj).m5777v(false);
                break;
            case 3:
                xf8 xf8Var = ((jq5) obj).f16687a;
                if (xf8Var != null) {
                    xf8Var.mo895i(null);
                }
                ((hq5) obj2).m4663f(false);
                break;
            case 4:
                ((ms6) obj).m7326u((String) obj2, false);
                break;
            default:
                ((ef5) obj2).setValue(Boolean.FALSE);
                ((l77) obj).m6584t(false);
                break;
        }
    }
}

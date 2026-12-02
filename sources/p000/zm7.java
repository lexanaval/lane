package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zm7 extends gk9 {

    /* JADX INFO: renamed from: b */
    public final id0 f43598b;

    /* JADX INFO: renamed from: c */
    public ox5 f43599c;

    /* JADX INFO: renamed from: d */
    public final vm7 f43600d;

    /* JADX INFO: renamed from: e */
    public final se7 f43601e;

    public zm7(wo6 wo6Var, id0 id0Var) {
        this.f43598b = id0Var;
        vm7 vm7Var = new vm7(r00.m9066R(this), new zh6(2, wo6Var, wo6.class, "loadOrder", "loadOrder(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 25), new io5(wo6Var, null, (byte) 3), new r60(4, wo6Var, wo6.class, "saveTrackEdits", "saveTrackEdits(Ljava/lang/String;Lcom/skiy/lane/data/model/PlaylistOrderSnapshot;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 7));
        this.f43600d = vm7Var;
        this.f43601e = vm7Var.f37307f;
    }

    /* JADX INFO: renamed from: t */
    public final void m13062t(w73 w73Var) {
        Object value;
        ox5 ox5Var = this.f43599c;
        id0 id0Var = this.f43598b;
        if (z14.m12812k(ox5Var, new ox5(id0Var.m5004m(), Long.valueOf(id0Var.m5005n())))) {
            w73Var.mo240b();
            return;
        }
        vm7 vm7Var = this.f43600d;
        vm7Var.f37308g++;
        xf8 xf8Var = vm7Var.f37311j;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        xf8 xf8Var2 = vm7Var.f37312k;
        if (xf8Var2 != null) {
            xf8Var2.mo895i(null);
        }
        xf8 xf8Var3 = vm7Var.f37313l;
        if (xf8Var3 != null) {
            xf8Var3.mo895i(null);
        }
        mg8 mg8Var = vm7Var.f37306e;
        do {
            value = mg8Var.getValue();
        } while (!mg8Var.m7179k(value, xm7.m12240a((xm7) value, null, null, null, null, false, false, false, false, false, true, jd4.m5641b(mc4.f21470Rb, new Object[0]), null, 4943)));
    }
}

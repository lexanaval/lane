package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xx4 extends x83 implements w73 {

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ byte f41013p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Object f41014q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ Object f41015r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xx4(xi5 xi5Var, ef5 ef5Var, byte b) {
        super(0, C0863x8.class, "openImport", "MainRoute$openImport(Landroidx/navigation/NavHostController;Landroidx/compose/runtime/State;)V", 0);
        this.f41013p = b;
        switch (b) {
            case 1:
                this.f41014q = xi5Var;
                this.f41015r = ef5Var;
                super(0, C0863x8.class, "openImport", "MainRoute$openImport(Landroidx/navigation/NavHostController;Landroidx/compose/runtime/State;)V", 0);
                break;
            default:
                this.f41014q = xi5Var;
                this.f41015r = ef5Var;
                break;
        }
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f41013p;
        dc9 dc9Var = dc9.f5870a;
        Object obj = this.f41015r;
        Object obj2 = this.f41014q;
        switch (b) {
            case 0:
                fy4.m3723I((xi5) obj2, (ef5) obj);
                break;
            case 1:
                fy4.m3723I((xi5) obj2, (ef5) obj);
                break;
            default:
                qe8 qe8Var = (qe8) obj;
                kz2.m6429a((kz2) obj2);
                if (qe8Var != null) {
                    ((u32) qe8Var).m10600a();
                }
                break;
        }
        return dc9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xx4(kz2 kz2Var, qe8 qe8Var) {
        super(0, C0863x8.class, "dismissKeyboard", "ImportPlaylistUrlScreen$dismissKeyboard(Landroidx/compose/ui/focus/FocusManager;Landroidx/compose/ui/platform/SoftwareKeyboardController;)V", 0);
        this.f41013p = (byte) 2;
        this.f41014q = kz2Var;
        this.f41015r = qe8Var;
    }
}
